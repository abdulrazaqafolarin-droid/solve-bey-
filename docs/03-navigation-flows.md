# Solvely 3.0.6 — App Entry, Onboarding, Login & Main Navigation (Scope Report)

Subagent scope: `app\*`, `app\task\*`, `ui\welcome\*`, `ui\login\*`, `ui\main\MainActivity/MainViewModel`, tab fragments, `AppearanceManager`, `LanguageUtil`, `ABTest`/`RemoteABTestManager`.
All paths are relative to `C:\Users\HP\AppData\Local\Temp\opencode\solvely-src\sources\com\mathsolvenow\panda\` unless noted. "Observed" = read directly in decompiled code; "Inferred" = reasoning from that code.

---

## 1. App startup sequence

### 1.1 Application class `App` (app/App.java)
- `attachBaseContext` (App.java:361-366): records `attachTime`, `MultiDex.install`, `MMKV.initialize` (persistence layer).
- `onCreate` (App.java:547-559): sets `App.instance`; only initializes if `p()` confirms the current process equals the main package process (App.java:577-579, `g()` reads process name). Guards against multi-process (push service runs in `:pushcore`, manifest line 162).
- Main init `n()` (App.java:461-504), timed by `TimeMonitorUtil.measureTime("app初始化时间")`:
  1. `AppConstantInfo.init(isDebug=false, BuildType.RELEASE)` — build type parsed from value "release" (App.java:461-475); debug builds can override `NetEnvironment` (LOCAL/RELEASE_TEST/RELEASE) from CacheUtil (App.java:476-478, enum mapping at 298-332).
  2. `LogUtils.init`, `s()` registers `ActivityTracker` (App.java:479-481, 581-587).
  3. `ProcessLifecycleOwner` observer — this App object publishes `moveToForegroundLiveData` ( MutableLiveData<Boolean> `f`) on ON_START/ON_STOP (App.java:561-575).
  4. App-scoped ViewModels created eagerly: `AppViewModel`, `FlutterMethodViewModel`, `QSViewModel` (lazy), `AppResolveDetailViewModelV2`, `AppResolveDetailViewModelV3` (App.java:483-488). `AppKt` exposes them as top-level lazy getters (app/AppKt.java:40-65).
  5. Analytics: `FirebaseLogger.initialize`, `AdjustLogger.initialize`, `FacebookLogger.initialize`, then `solve_app_launch` event (App.java:489-493).
  6. `FirebaseConfigManager.initialize()` + `RemoteABTestManager.onAppStart()` (applies pending "推全"/rollout groups) (App.java:494-495; abtest/RemoteABTestManager.java:586-616).
  7. `LoadSir` global callbacks: LoadingCallback (default), ErrorCallback, EmptyCallback (App.java:496).
  8. `CacheUtil.cleanQuestionAnswerMap()`, `ABTest.groupLoginTest()` (initializes local A/B configs) (App.java:497-498).
  9. Debug-only `j()`: `Bugtags.start` (custom SDK `ai.solvely.bugtags`, crash params = network env / uid/email/loggedIn / AB params) + DoKit with 10 custom kits (BugtagsKit, AppWebContainerKit, NetChangeKit, ABTestChangeKit, RemoteABTestChangeKit, AdMobCheckKit, CXbidDebugKit, H5DevServerKit, StudyFoundationKit, StudySetQaKit) (App.java:442-459).
  10. `AppWebSessions.observeSignOut()`, `o()` (Alpha tasks), `i()` (dark-mode start log), `h()` (language start log) (App.java:500-503).

### 1.2 Alpha startup projects — exact order (App.java:506-544)
`Project.Builder` adds tasks in this order and `AlphaManager.start()` (Alibaba alpha scheduler; observed call order — actual concurrency of alpha not visible in app code):
1. `CrashParamsTask` ("dokit") — on IO dispatcher sets Firebase Crashlytics custom keys: device model/brand/manufacturer, Android version+SDK, app version+code 126, total/avail memory, storage, CPU ABIs, `device_id` = user id, `GL_MAX_SIZE` pref (app/task/CrashParamsTask.java:27-29; inner class `CrashParamsTask$initCrashParams$1.java:40-105`).
2. `JPushTask` ("jPush") — `JPushInterface.init`, debug forces `testCountryCode("us")`, then fetches FCM token via `FirebaseMessaging.getToken()`, saves to pref `fcm_token`, uploads both tokens ("双通道" dual-channel push) only when `UserManager.isLoggedIn()` (app/task/JPushTask.java:157-177, 84-151).
3. `ADMobTask` ("adMob") — IO coroutine: `AdMobHandler.initAdMob`, plus `CloudXHandler.initCloudX` + `OcrFloorPriceConfig.reload()` gated by `ABTest.isCloudXExperiment()` (not low-end device && !`isCloseCloudX` Firebase flag) (app/task/ADMobTask.java:28-31; ADMobTask$initAdMob$1.java:41-45; ABTest.java:122-124).
4. `LoginTask` ("login") — **anonymous sign-in**: `new AuthManager(...).signInAnonymously()` (app/task/LoginTask.java:17-20).
5. `BillingTask` ("BillingTask") — `AppKt.getQsViewModel().initBilling()` (Play Billing + Qonversion via QSViewModel) (app/task/BillingTask.java:18-21).
6. `OtherSdkInitTask` — `DevicePerformanceDetector.detectAndCache()` (app/task/OtherSdkInitTask.java:19-22).
Monitor callbacks log per-task durations (App.java:520-543).

### 1.3 Crash handling
- Production crash SDK is the in-house "Bugtags" fork (`ai.solvely.bugtags`) — only *started* in debug builds (App.java:443-456), but crash params task always runs (Crashlytics keys). Observed; whether Bugtags is active in release is not visible from app code (inferred: started with `Options` in debug only, release relies on Crashlytics keys + JPush/crash receiver in manifest).
- `AppStatusManager`: `APP_FORCE_KILLED=0` default; first foreground activity sets `APP_NORMAL=1`; ActivityTracker logs `solve_app_foreground` with `isForceKilled` flag (app/AppStatusManager.java:9-26; app/ActivityTracker.java:147-169).

### 1.4 ActivityTracker (app/ActivityTracker.java)
- Keeps `mActivityStack` (SoftReference list), `mForegroundActivity`, cold-launch flag, `Adjust.onPause/onResume` pairing (ActivityTracker.java:222-267).
- Foreground: logs `solve_app_foreground`; if not cold launch also `app_start_hot`, then filters ad-free activities and triggers hot-start app-open ad: `AppOpenAdHotStartHandler.handleHotStart` (ActivityTracker.java:159-166, 134-141). Skip list for open ads (ActivityTracker.java:114-118): ImagePickerActivity, AdActivity, WelcomeActivity, LoginActivity, FacebookActivity, EmailLoginActivity, EmailLinkLoginActivity, QrLoginActivity, OnBoardingActivity, VipBuyMoreAIActivity, VipPurchasedActivity, VipBuySuccessActivity, NativeFullActivity.
- Background: logs `solve_app_background` with `appDuration` + uuid; optional delayed `Runtime.exit(0)` when `mPendingTerminate` (ActivityTracker.java:191-220).
- AdActivity gets layout tweaks (layoutInDisplayCutoutMode, API-35 insets) (ActivityTracker.java:94-112, 245-260).

### 1.5 Deep links (manifest: AndroidManifest.decoded.xml)
- Launcher activity: `WelcomeActivity` (manifest:138-143).
- `MainActivity` exported, `launchMode=2` (singleTask), filters: custom action `cn.jiguang.myaction` (JPush push routing) and VIEW/BROWSABLE `solvelyapp://` scheme (manifest:144-155). Handler inside MainActivity for `solvelyapp://` payload was not in the scope files read (see unknowns).
- `EmailLinkLoginActivity` exported, singleTop, `autoVerify` https filters: `solvely-a3b82.firebaseapp.com/__/auth/links`, `/__/auth/action`, `/email-login`, and `solvely.page.link` (manifest:116-125) — email-link sign-in return path.
- Facebook `fbconnect`, Firebase `genericidp`/`recaptcha` idp activities present (manifest:234-263).

---

## 2. First-launch flow

### 2.1 Splash / WelcomeActivity (ui/welcome/WelcomeActivity.java)
- `onCreate` (lines 78-103): sets `AppStatusManager=1`, installs AndroidX `SplashScreen` (splashscreen API), `setupEdgeToEdge`, `hideSystemBars`, inflates `ActivityWelcomeBinding`, logs `app_start`; on cold start logs `app_start_cold` with time since App attach, sets `AppLunchTime=-1`.
- Routing `k()` (lines 64-75), guarded by `isStartMain` AtomicBoolean:
  - If pref `IsShowBoarding == true` → `MainActivity.start()` (flags 268468224) + finish.
  - Else → `NewHomeExperiment.INSTANCE.initialize()` ? **NewOnboardingActivity** : **OnBoardingActivity**, then finish.
- `NewHomeExperiment.initialize()` = RemoteABTest group of key **`androidNewHome`** == 1 (ui/main/home/NewHomeExperiment.java:15-17; NewHomeNavigation.isEnabled `group==1`, NewHomeNavigation.java:37-39).
- WelcomeViewModel is empty (ui/welcome/WelcomeViewModel.java:9-10). No interstitial ad is shown in the decompiled WelcomeActivity itself — the `AD_TYPE_INTERSTITIAL`/TAG fields exist (lines 42-46) but no ad-display call remains in this method (observed). Splash/hot-start ads are handled by `AppOpenAd*` classes outside this scope.

### 2.2 Old onboarding — OnBoardingActivity (ui/welcome/OnBoardingActivity.java)
- Sets pref **`IsShowBoarding=true` immediately on create** (line 291) — the whole old funnel runs once per install regardless of where the user drops out.
- **Pages**: 3 `OnboardPage` entries (s(), lines 249-265): #1 `ic_onboarding_step1` + "snap_solve_succeed"/"no_need_for_typing"; #2 and #3 both `ic_onboarding_step2` + "step_by_step_solution"/"meet_solvi". The 3rd (last) fragment is created with `isLast=true` and **hidden** (`setVisibility(INVISIBLE)`, OnboardFragment.java:70-72) — effectively 2 visible pages, with the last index only driving background/CTA styling (page change callback, lines 361-394: last page → `bg_onboarding_step_last` + gradient CTA `#007AFF→#A620FF`; other pages → `bg_onboarding_step_first`, solid `#007AFF` button).
- ViewPager2 + TabLayoutMediator with custom pill/dot indicator (item_tab, 16×6dp pill vs 6×6dp dot) (lines 212-237, 484-538).
- Analytics: `onboarding_scan_solve_page`/`onboarding_step_solve_page`/`onboarding_subjes_page_page` (+ `_next` on click) deduped by `selectStep`/`clickStep` lists (w(), x(), lines 540-568).
- Skip / back / any key press → `onboarding_identity_page_skip` + straight to `MainActivity` (lines 244-247, 418-436).
- Finish (`t()` last page → `u()`): `startActivity(SelectGuideActivity)` + finish (lines 438-482).

OnboardFragment (ui/welcome/OnboardFragment.java): args `arg_img/arg_title/arg_desc/is_last_item`; layout `fragment_onboard_page`.

### 2.3 SelectGuideActivity — grade selection + VIP interstitial (ui/welcome/SelectGuideActivity.java)
- Title depends on `UserIdentityType` (STUDENT=1 → "what_grade_are_you_in", else parent phrasing) (initView, lines 286-296). `UserIdentityType` enum: STUDENT(1,"全日制学生"), PARENT(2,"家长"), TEACHER(3,"教育工作者"), OTHER(4,"其他") (UserIdentityType.java:11-26) — Chinese labels in metadata; UI strings are localized.
- Grade list `GradeItem` → **UserGuideType**: PRIMARY(1), MIDDLE(2), HIGH(3), UNIVERSITY(4), NOT_SCHOOL(5) with icons ic_guide_* (initView lines 297-319; UserGuideType.java:11-16).
- Selection: highlight `#007AFF`, then 1000 ms delay before callback (GradeAdapter.c/d, lines 131-148); logs `onboarding_grade_page_next` + `onboarding_grade_page_select{guide}` and saves **`KEY_USER_GRADE`** (y(), lines 360-366).
- `u(item)` → showLoading + `SelectGuideActivity$setNextVip$1` (loads Qonversion products; files `SelectGuideActivity$setNextVip$1.java` etc.). Outcomes (from w()/x(), lines 348-358): `w(isUs,isGradeAllowed)` → **VipBuyMoreAIActivity.start(ctx,"onBoarding",isUs,isGradeAllowed)** + finish; `x()` → `MainActivity.start` + finish. Skip (`v()`) = `onboarding_identity_page_skip` + `u(null)` (lines 342-345).
- `z(type)` logs `onboarding_grade_page` with role students/parents (lines 368-372).
- `VipModeContrastActivity` (VipModeContrastActivity.java): standalone VIP-vs-free comparison page used in onboarding; receives `isUS`/`isGradeAdult` extras (Companion.start, lines 68-78); any tap (title back, bottom button, back press, key) logs `onboarding_Intro_Model_Free_Trial_Click` and opens `VipBuyMoreAIActivity("onBoarding")`; shows `onboarding_Intro_Model_Show` on create (lines 80-137).

### 2.4 New onboarding (A/B gated) — NewOnboardingActivity + ViewModel (ui/welcome/onboarding/)
State machine defined by `OnboardingStep` enum (OnboardingStep.java:11-27): WELCOME, ROLE, EDUCATION, SOURCE, SUBJECTS, GOAL, EXAM, DATE, EP_VALUE, SOCIAL, SNAP, MODELS, TUTOR, AIO, SUBJECT_VALUE, WRITING.

**Flow construction** (`OnboardingState.flow(multiModelEnabled)`, OnboardingState.java:236-241):
```
WELCOME → ROLE → EDUCATION → SOURCE → SUBJECTS
→ [GOAL  (skipped when country == "US")]
→ [EXAM → DATE → EP_VALUE  (only when goal == "exam_prep" AND country != "US")]
→ SOCIAL → SNAP → [MODELS (only when multiModelEnabled)] → TUTOR
→ [AIO → EP_VALUE (when NOT (exam_prep && non-US), i.e. default path)]
→ SUBJECT_VALUE → WRITING
```
- `multiModelEnabled` = `SolveAIModelConfig.shouldEnableMultiModelForNewSolve()` (NewOnboardingViewModel.java:379-388).
- **US shortcut**: selecting Continue on SUBJECTS while country=="US" force-sets goal="daily_study" (NewOnboardingViewModel.next(), lines 651-653) — US users never see GOAL/EXAM/DATE/EP_VALUE-first variant.
- Country from `DeviceUtil.getCountryFromLocation` (uppercase), language from `LanguageUtil.getLanguage` (NewOnboardingViewModel.java:382-387).
- **Persistence**: `OnboardingStore` serializes full state to MMKV pref **`new_onboarding_v1`** (JSON via Gson); on completion sets `IsShowBoarding=true` (OnboardingStore.java:85-109). Resume: `restoreStep` falls back MODELS→TUTOR if multi-model flag turned off (OnboardingState.java:342-344).
- **Welcome step**: full-screen with 3 horizontal marquee rows of app logos — `OnboardingWelcomeAnimation` drives 3 `ObjectAnimator` translationX loops (LinearInterpolator, repeat forever; durations 10s/10s/18s over drawable strips ob_logo_row_1..3, distances 630/694/1134dp relative to 393dp viewport) (OnboardingWelcomeAnimation.java:206-216, 170-203). CTA "ob_welcome_get_started" (NewOnboardingActivity.java:1352).
- **ROLE step**: 2×2 cards — Full-time student(0), Parent(1), Educator(2), Part-time learner(3) with ob_onboarding_role_* images; role==1 (Parent) changes later content (R() case 1, NewOnboardingActivity.java:709-731).
- **EDUCATION step**: options university/communityCollege/highSchool/middleSchool (+elementarySchool only for parents) + others, emoji-prefixed (case 2, lines 733-745; educationOptions() OnboardingState.java:218-222).
- **SOURCE step**: 8 acquisition options (news/blog, friends/family, Google, App Store, YouTube, Instagram, TikTok, other) (case 3, lines 746-753).
- **SUBJECTS step**: 7 multi-select subjects (math, business_economics, medicine_health, science_engineering, social_science_humanities, arts_media, general_studies) with emoji; selection order normalized to that list (case 4, lines 755-762; select() sorting NewOnboardingViewModel.java:711-719).
- **GOAL step**: 2 cards — daily_study 📚 / exam_prep 🎯 (case 5, lines 764-772).
- **EXAM step**: recommendations from bundled asset **`onboarding/exam_prep_catalog.json`** filtered by country+language+grade (OnboardingRepository.recommendations → takes 10; AnonymousClass2, OnboardingRepository.java:103-213), plus live search against flashcards API `GET {FLASHCARDS_API_URL}/v3/exam-predictions/course/search?keywords=` with Bearer Firebase ID token, 500 ms debounce, `searching`/`searchFailed`/no-results states (NewOnboardingViewModel.search + AnonymousClass1, lines 252-330, 668-684; NewOnboardingActivity.B0(), 477-516). Exam name truncated to 100 chars (selectExam, line 765-772).
- **DATE step**: quick options tomorrow/+2/+3/+7 days (ISO strings as keys) + "pick date" → `OnboardingCalendarSheet` (HomeBottomSheet, fragment-result API `RESULT_KEY="onboardingCalendarResult"`, `DATE_KEY="date"`; NewOnboardingActivity.u0()/o0(), lines 1212-1218, 436-443; OnboardingCalendarSheet.java:70-104, 364). Summary card shows localized date + "days left" (y0(), lines 1409-1433). Validation: date must be > today (canContinue case 6, NewOnboardingViewModel.java:569-576).
- **Media steps (SNAP, MODELS, TUTOR, AIO, SUBJECT_VALUE, default/WRITING)**: full-bleed video/animation with captions (N(), lines 623-704):
  - Titles/subtitles: SNAP=`ob_scan_subject_*` (video "onboarding_snap"); MODELS=`ob_accuracy_*`; TUTOR=`ob_onboarding_*` (video "aitutor_ob"); AIO=`ob_aio_*` (or `ob_study_tool_*_parent` when role==parent) (video "onboarding_aio"); SUBJECT_VALUE branches by `category()` → general (`ob_general_value_*` / "visual_answer"), business (`ob_business_value_*` / "subject_business_v2"), medicine (`ob_medicine_value_*` / "subject_medicine") (category() OnboardingState.java:75-109).
  - MODELS plays **Lottie** `onboarding/multi_model_verification_{black|light}.json`; all other media steps play **VideoView** with `android.resource://…/raw ob_<name>_<dark|light>` looping muted (setLooping true, volume 0) (lines 671-694).
  - MODELS uses Inter Bold 14pt caption; other steps Poppins Semibold 16pt (lines 662-666).
- **EP_VALUE step** (exam-prep value intro): 3 metric cards — plan/mock-practice/review icons + copy (V(), lines 872-892).
- **SOCIAL step**: social proof — laurel stat tiles ("30,000+ ratings", plus "290,000+ exam plans" only for exam_prep goal, plus "200,000,000+ questions") and an **auto-scrolling review carousel**: ReviewAdapter (itemCount = reviews×1000), start position `reviews.size()*300`, custom `PageTransformer` (NewOnboardingActivity$layoutReviewCarousel$2$1), ViewPager2 width 0.78×page (289dp for examPrep variant), computed height via StaticLayout, page dots (M()/p0(), lines 592-620, 814-869, 1137-1186). Reviews come from `OnboardingReviews.forState(context,state)` (role/examPrep dependent).
- **WRITING (final)**: `complete()` = `b()` in ViewModel (lines 411-447): persists `KEY_USER_ROLE` (role+1) and `KEY_USER_GRADE` (education mapped: elementary=1, middle=2, highSchool=3, university/communityCollege=4, else=5), marks state completed+pendingUpload(+pendingPlan when goal=exam_prep), then two coroutines:
  - `complete$1` → OnboardingRepository.uploadPending (POST role/grade/subject/exam to backend with Firebase token; marks uploaded) (OnboardingRepository.java:523-627).
  - `complete$2` (`NewOnboardingViewModel$complete$2.java`): fetch Qonversion products with **2 s timeout**, find `ANNUAL_ID` base plan, check formatted price contains `US_ANNUAL_PRICE` → emits `Destination(showPaywall = product!=null && !isPlusUser, isUsPrice, gradeAllowed = isUsPrice && grade∈{4,5})`.
- **Destination routing** (a0(), NewOnboardingActivity.java:362-373): `showPaywall` → `VipBuyMoreAIActivity.start(ctx,"onBoarding",isUsPrice,gradeAllowed)`; else `MainActivity.start()`; then finish. This is the VIP interstitial gate for the new funnel (mirrors old SelectGuideActivity w()).
- **Analytics** `c(action,state)` (NewOnboardingViewModel.java:478-551): `Onboarding_Welcome_Viewed/Clicked`, `Onboarding_Role_Select{role}`, `tutor_onboarding_view/continue_click{scene=global_pre_app}`, and per-step `<Step_Page>_Show/Click` with role/goal/subject/category/entrance params. Steps: Role_Page, EducationLevel_Page, Onboarding_Source, Onboarding_Subject, Onboarding_Study_Goal, Onboarding_Exam_Date, Onboarding_Exam_Select, Onboarding_Welcome_Page, Onboarding_ExamPrep_Value_Intro, Onboarding_Social_Proof, Onboarding_Snap_Page, Multi_Model_Page, Onboarding_AITutor, Onboarding_AIO_Page, Onboarding_Value, Onboarding_Writing.
- **Progress bar**: ShapeFrameLayout width = track width × fraction; ROLE 0.25, EDUCATION 0.5, SOURCE 0.75, SUBJECTS 1.0, GOAL 0.333, EXAM 0.667, others hidden (w0() lines 1366-1398).
- Auto-advance: selecting ROLE or EDUCATION schedules `next()` after 200 ms (select(), lines 733-739). Back press → `back()` (prev step in flow; WELCOME → finish) (back(), lines 450-475).
- OnboardingSync (onboarding/OnboardingSync.java): observes `UserManager.userEventFlow` and retries `uploadPending` on each user event (e.g., after login) — observed in observe() (lines 68-135) and registered from MainActivity.initView (MainActivity.java:1192).

---

## 3. Login system

### 3.1 Methods & entry (ui/login/LoginActivity.java)
- Buttons wired in `E()` (lines 169-186): btnGp=google, btnFb=facebook, btnEmail, btnEmailLink, btnQr. All route through `K(type)` (F(), lines 110-126): email→EmailLoginActivity, email_link→EmailLinkLoginActivity (both via `emailLoginLauncher`, result RESULT_OK closes LoginActivity), qrcode→QrLoginActivity, else `LoginViewModel.login()` (google/facebook native flows).
- Terms strip links open `AppUrlConfig.privacyPolicyURL` / `termsOfServiceURL` externally (G()/K(), lines 189-216).
- Completion: `loginResult` observer → toast `login_toast_loginfailed` on failure; if `UserManager.isRealLoggedIn()` → finish (z(), lines 152-159). Also observes LiveEventBus `KEY_USER_LOGIN` (closes on non-anonymous user) and re-checks in onResume (A(), lines 94-99; 255-260).

### 3.2 LoginViewModel (ui/login/LoginViewModel.java)
- AuthManager wraps Google/Facebook (`GoogleAuth`/`FacebookAuth` weak refs, `startAuth`, `handleOnActivityResult`) (AuthManager.java:159-181, 256-269).
- Success path `g(AuthResult,method)` (lines 476-506): builds user dict via `o(FirebaseUser)` (provider mapping google.com/apple.com/facebook.com/password → google/apple/facebook/email; isAnonymous, userID, userName, email, loginType, role=0) then `AuthManager.handleSignInSuccess` → `UserManager.handleSignInEvent` + Firebase events `User_Login_ThirdParty/Email/EmailLink/Qrcode`, `User_Login_Success`, `User_Register_Success` (AuthManager.java:183-218).
- **Account linking (guest → real)**: `linkWithCredential(method, credential, email, password)` (lines 643-771): if a Firebase user already exists (the startup anonymous user) → `currentUser.linkWithCredential(credential)`; on failure or no user → fallback `signInWithCredential` (n(), lines 797-834) for social, or `signInWithEmailAndPassword` for email.
- **Email+password**: `onEmailLogin` → password regex `^[a-zA-Z0-9]{6,32}$`; `signInWithEmailAndPassword` (lines 899-1177) actually **creates** the account (`createUserWithEmailAndPassword`), auto-generates a random 6-char display name (`generateRandomString`, lines 509-518) and calls `updateProfile`; `ERROR_EMAIL_ALREADY_IN_USE` falls back to sign-in with same credentials; error mapping `e(FirebaseAuthException)` → localized toasts (invalid credential/wrong password, network, user not found/disabled, too many requests, invalid email, weak password) (lines 449-470, 1037-1115).
- **Email link (passwordless)**: `sendEmailLink` (lines 326-410): `ActionCodeSettings(url=https://solvely-a3b82.firebaseapp.com/email-login, handleCodeInApp=true, androidPackage=com.solvely.photo.math.solver.calculator.ai, minimumVersion="21")`; stores pending email in pref `pendingEmailLinkEmail`; toast `login_email_link_sent` + "waiting" hint (EmailLinkLoginActivity.x(), lines 80-86). Return path: `EmailLinkLoginActivity` (exported, autoVerify manifest) receives intent in createObserver(A(getIntent())) and `onNewIntent` → `handleEmailLink(uri)` (EmailLinkLoginActivity.java:106-115, 180-186): extracts `?link=` param, validates `isSignInWithEmailLink`, reads pending email, `signInWithEmailLink` on IO dispatcher, clears pending pref, success → `g(...)`, failures log `logLoginFailure(email_link, …)` + toasts (invalid link / missing email) (LoginViewModel.handleEmailLink, lines 544-583).
- PII care: emails are masked in logs (`j()`, lines 616-625).

### 3.3 QR login (ui/login/qr/*)
- `QrLoginActivity`: CameraX Preview + ImageAnalysis on back camera, single-thread executor, custom `QrFrameDecoder`; animated scan line (ObjectAnimator translationY, 2000 ms, LinearInterpolator, infinite) (QrLoginActivity.java:417-512). Camera permission via XXPermissions with permanent-deny handling → settings screen (H(), lines 389-397; L(), 629-654). Bottom-sheet guide `QrGuideSheet` shown via tag "qrGuide" (F(), lines 373-380); camera rebind waits until the sheet detaches (AnonymousClass3, lines 328-357).
- State machine `QrLoginStage`: SCANNING, LOADING, LOGIN_REQUIRED, SIGNING_IN, SUCCESS, SAME_ACCOUNT, ERROR (QrLoginStage.java:11-18); errors INVALID/EXPIRED/SESSION/AUTH/NETWORK (QrLoginError; mapping at QrLoginActivity.java:602-614).
- `QrLoginFlow.scan()` (QrLoginFlow.java:305-475): parses link (`QrLoginLink.parse`), guards `gateway.canSignIn()` (session integrity: `QrLoginViewModel.b()` throws `QrLoginSessionChanged` if uid changed mid-flow — QrLoginViewModel.java:127-151), then `gateway.exchange(id)`:
  - HTTP 200: if already logged-in → acknowledge + SUCCESS(state.mobileToWeb, email from `iosAccount` or current account) — i.e. **same-account path** (`e()`→ SAME_ACCOUNT stage, lines 192-240); if not logged in: no webAccount data → LOGIN_REQUIRED (device must log in first; UI shows "login on mobile" card + button to LoginActivity when opened from Me, `qr_from_me` extra, QrLoginActivity.java:561-566, 739-745, 400-405); with webAccount → `f()` sign-in with `customToken` (lines 242-261).
  - HTTP 201: loginType 1 → webAccount custom-token sign-in; loginType 2 → same-account acknowledge.
  - HTTP 202 → same-account acknowledge.
  - 505 EXPIRED, 506 SESSION, 507 INVALID, else NETWORK.
- Acknowledge called before SUCCESS (`a()`→gateway.acknowledge, lines 79-116); SUCCESS panel shows email + "web/mobile" copy (K(), lines 619-620). Analytics: `QRcode_Scan_Page_Viewed{source=home|login}` (line 754). Success/error auto-finish after 2 s (createObserver coroutine, lines 224-252). `QrLoginApiFactory`/`QrLoginApi` build the HTTP calls (files present, not read in detail).
- On SUCCESS: `setResult(RESULT_OK)` → parent LoginActivity/MeFragment closes; QR sign-in events `User_Login_Qrcode` (AuthManager.java:191-196).

### 3.4 Guest users (anonymous)
- Startup `LoginTask` → `AuthManager.signInAnonymously()` (LoginTask.java:17-20): if a user already exists only refreshes country code; otherwise creates **`UserManager.handleSignInEvent({isAnonymous:true, isSigned:1, loginType:"custom", userID: generateGoogleLikeAnonymousId()})`** (AuthManager.java:240-254) — a Google-UID-shaped anonymous id, no Firebase anonymous auth call visible in this method (observed; the "custom" type suggests backend-side anonymous account).
- UI distinguishes `UserManager.isLoggedIn()` (any user incl. anonymous) vs `isRealLoggedIn()` (LoginActivity.z(), WelcomeActivity flows). MeFragment shows `btnLogin`/`tvUserName`/`itemLogout` based on login state changes (MeFragment.N(), lines 147-161). Guests get ads (`AppOpenAdPreloader` skipped only for Plus users, MainActivity.h0(), lines 436-441) and the onboarding paywall gates.
- Logging in from a guest session **links** the anonymous account via `linkWithCredential` (3.2) — observed behavior; data migration result handled by UserManager (outside scope).

---

## 4. Main screen architecture (ui/main/MainActivity.java)

### 4.1 Two layouts selected by the same A/B flag
`d0()` = `NewHomeExperiment.initialize()` (MainActivity.java:1124-1126, q0() line 556). `NewHomeNavigation` page ids: SCAN=0, HISTORY=1, TUTOR=2, ME=3, HOME=4, WRITING=5, EXAM_PREP=6; `initialPage(enabled, requested)`: valid requested page else (enabled?4:0); `isValidPage`: 0..6 when enabled else 0..3 (NewHomeNavigation.java:13-46).

### 4.2 Old layout (experiment off)
- `ViewPager2` (setUserInputEnabled=false — no swiping) + FragmentStateAdapter with exactly **4 fragments** (initView, lines 1289-1307):
  - 0 `ScanFragment` (camera scan screen, `FragmentScanBinding`; camera, photo picker, AI crop, routes to OcrActivityV9/SolveAsk etc.; ScanFragment.java:95-130)
  - 1 `HistoryFragment` (`FragmentHistoryBinding`; BaseQuickAdapter of `SolvedProblemWithMessageSummary`, item layout fragment_history_item, empty view fragment_history_empty, status color map SUCCESS green / ANALYZING orange / RECOGNIZE_FAIL+FAIL red / REFUND blue, retry & ask actions, ad tag "广告服务-历史记录") (HistoryFragment.java:58-177, 274, 375)
  - 2 `AITutorFragment` (`FragmentAiTutorBinding`; chat with web/`ChatWebView`, streaming states) (AITutorFragment.java:75; StreamingState.java)
  - 3 `MeFragment` (`FragmentMeBinding`; login state, VIP entry → VipBuyMoreAIActivity("my")/VipPurchasedActivity, feedback, about, scan button, appearance/language settings via MeMoreItemView rows) (MeFragment.java:83-232)
- BottomNavigationView menu item ids: scan, history, aitutor, me (m0(), lines 491-514). Tab clicks log `Home_Record`, `Recode_History_PageEnter`, `Home_AITutor`, `Home_ME` (onPageSelected, lines 1363-1384); every page change calls `refreshPurchaseInfo(position)` (RemotePurchaseInfoManager "me_refresh") (MainViewModel.java:328-333).
- History unread badge: red `c_f30a34` BadgeDrawable on history item, visible only in old layout (`!d0() && count>0`) driven by `MainViewModel.observeUnreadCount()` (Room `SolvedProblemWithMessageSummary` DAO) (initView lines 1274-1281, 1393-1397; p0() 546-554).

### 4.3 New home layout (experiment on) — 7 logical pages
- Menu replaced at runtime with **`R.menu.bottom_navigation_new_home`** (items: scan, newHome, newWriting, newExamPrep, history, aitutor, me; click mapping in m0()/t0()) (initView lines 1203-1267; m0() 476-514; t0() 1554-1586). Scan menu icon is a transparent ColorDrawable; a separate floating camera button `newHomeCamera` is shown instead (press feedback alpha 0.7, l0() lines 462-473).
- Pages are **manual fragments** added into `homeTabsHost` FragmentContainerView with tag `newHomeTab:<index>` (f0(), line 1153):
  - 0 → `ScanFragment` (full-screen scan "solve" page; bottom nav hidden while on it, R0() lines 852-883)
  - 1 → **HomeHistoryChatActivity** (history index opens activity with tab index 1; M0() lines 755-761)
  - 2 → **HomeHistoryChatActivity** tab index 2 (AITutor equivalent)
  - 3 → `MeFragment`
  - 4 → `NewHomeFragment` (`FragmentNewHomeBinding`; home hub with tool entries incl. AppWebDestination.TUTOR and MINI_GAMES AppWebActivity launches, recent-learning cards, ExamPrepLocation deep entries) (NewHomeFragment.java:104, 605-611, 980-986)
  - 5 → Writing/Humanizer: pre-created hidden **AppWebFragment(AppWebDestination.WRITING_HUMANIDE…)** H5 page with `tabUid` argument; gated by `StudyAccessGate(WRITING_HUMANIZER)`; recreation/removal managed by `O0()`/`closeWritingTab()` per-uid (O0() lines 802-831; Z() 415-426) — uid-gated per-account H5 sessions.
  - 6 → `ExamPrepHomeFragment` (`FragmentExamPrepHomeBinding`; course/filter/group lists + recent items; requires logged-in uid `a0()`; gated by `StudyAccessGate("home_exam_prep")`; otherwise opens gate flow that lands on ExamPrep) (H0() case 6, lines 644-654; N0() 783-799; s0() 1467-1474).
- `StudyAccessGate` denial reasons toast `please_try_again_later` for SESSION_INVALID/ENTITLEMENT_UNAVAILABLE (G0(), lines 609-613) — entitlement-checked entry to Writing/ExamPrep.
- **Transitions**: entering the scan tab from another tab slides the incoming fragment up from nav-bar height with `translationY` animation, 350 ms, `PathInterpolator(0.16,1,0.3,1)` (H0() z-branch, lines 708-717). Closing the solve page (`closeSolvePage`, lines 1073-1111) animates the ScanFragment view down by 250 ms and then removes it, restoring the `solveSourceTab` (remembered origin tab, defaults 4; valid set {3,4,5,6}). Hidden tabs are `hide()+setMaxLifecycle(STARTED)`; ScanFragment is removed outright (lines 672-704).
- Back handling: homeBackCallback — tab 0 → `closeSolvePage()`, else → page 4 (constructor, lines 308-325).
- State: `onSaveInstanceState` stores `key_tab_index`, `key_solve_source_tab` (1432-1437); restore path o0() (516-537).
- Review prompts (MainViewModel.checkAndShowReview + MainViewModelKt constants): when returning from a detail activity, three dialog types: 0 = after ≥3 unique solved questions, 1 = 7–30 days after install, 2 = ≥30 days (each shown once, min 30-day gap, not if feedback already given / GP review API called) (MainViewModel.java:72-118, 242-244; MainViewModelKt.java:9-16). Dialog = `GoodReviewDialogV2` with tags+feedback submit → `MainViewModel.feedback` API (scene "solve"); on rating 5 → launches Play in-app review via AppReviewManager (z0()/D0(), MainActivity.java:1624-1642, 595-607).
- Other startup side effects in initView: `OnboardingSync.observe(this)` (flush pending onboarding), `SNAnalytics.logAppFirstOpen()`, LiveEventBus `switchMainTabIndex` for cross-screen tab switching, `AppOpenAdPreloader.preloadAds()` for non-Plus (g0()/h0(), lines 1157-1163, 1409, 1392, 1403).
- Camera permission: first check on main triggers XXPermissions CAMERA request; deny-forever → MaterialDialog "enable now" → settings; grant → ScanFragment.startCamera(); analytics `Camera_Request*` (W()/X()/showRequestPermissionDialog, lines 984-1031, 1477-1498).
- Insets: bottom nav consumes navigation-bar insets itself and re-broadcasts height via `syncBottomOverlayHeights(reason)` to pad viewPager/homeTabsHost (w0()/x0()/u0(), lines 1507-1552, 1588-1621).

---

## 5. Dark mode & language

### 5.1 AppearanceManager (app/util/AppearanceManager.java)
- Modes persisted in pref **`appearance_mode`**: `-1` = "Default" (follow system), `1` = Light, `2` = Dark (getSavedMode lines 57-59; getCurModeType 99-107).
- `initDefaultNightMode()` → `AppCompatDelegate.setDefaultNightMode(savedMode)` called from App.n() (AppearanceManager.java:61-63; App.java:429-440). `applyMode` saves + applies (settings UI outside scope).
- `isDarkMode(context)`: saved==2, else falls back to system `uiMode & 48 == 32` (lines 65-72).
- App startup logs `ColorMode_Start{ColorMode,isDark}` whenever the (mode,isDark) pair changed since last run (App.i(), App.java:429-440).
- Consumers observed: MainActivity status-bar appearance when NewHome on (Q0(): light status bars only when not scan tab and not dark, lines 845-849); NewOnboardingActivity picks `ob_*_dark/light` videos and `multi_model_verification_{black,light}.json` from `uiMode` (N(), NewOnboardingActivity.java:671-694); QR login has no dark variants in scope files.

### 5.2 LanguageUtil (app/util/LanguageUtil.java)
- 17 supported languages with display names + speech locales (c(), lines 43-45): en, ko, es, es-es, pt, fr, de, it, ja, ru, th, tr, vi, id, bn, tl(Filipino), hi.
- `getLanguage()` resolves current activity context locale → "lang-country" key, falls back to bare lang (legacy `in`→`id`), default "en" (lines 62-88). Applied per-activity via `LanguageUtils.attachBaseContext` (App.h() line 418; WelcomeActivity.attachBaseContext 56-61; NewOnboardingActivity.attachBaseContext 949-952).
- App startup logs `User_Language{appLanguage,systemLanguage}` when the pair changed (App.h(), App.java:417-427).
- Separate user-chosen **solve language** pref `user_preferred_solve_language` with save/clear (lines 58-60, 97-103, 147-150) — used by solver, distinct from UI language.
- `getSpeechLocale()` feeds Microsoft speech recognition (lines 106-110).

### 5.3 A/B testing (app/util/ABTest.java + abtest/RemoteABTestManager.java)
- Two systems: (a) **local config-driven tests** registered in ABTest static init: OpenAdPaulConfig, LocalizationV2Config, GeminiFlashLitePreviewConfig, HighlightAnnotationConfig (ABTest.java:56-69); keys include `openAdPaulTestV2`, `localizationSolveTransTest`, `androidGemini25FlashArtTest`, `highlightAnnotationTest`, `newUserAdIdTestV2` (constants lines 38-50). `groupLoginTest()` = initializeAllTests (called at startup, App.java:498).
- (b) **RemoteABTestManager**: Firebase-backed `android_ab_test_local` JSON + remote config fetch → per-test weighted random group assignment (0-100 roll; over-100 proportions normalized; users can remain unassigned = -1), persisted in dedicated MMKV store `mmkvABTestId` (`remote_ab_test_<key>`, `_version_`, `pending_force_group_*`, `debug_override_*`), respects `minAppVersion` (hardcoded current 126, d() line 213) and `isNewUser` gating (has_performed_remote_ab_test flag), "force group"/rollout support applied on next app start (onAppStart, lines 586-616), group assignment fires Firebase event per group, and new assignments are synced to backend via FlutterMethodViewModel.postUserInfo (onRemoteConfigReceived, lines 618-666). `getABTestParams()` concatenates group names for crash/bugtags metadata (ABTest.java:72-111; App.l() 334-344).
- The consumer for this scope: `NewHomeExperiment` reads `RemoteABTest.getCurrentGroup("androidNewHome") == 1` — one flag drives BOTH the new onboarding and the new main layout (WelcomeActivity.k() line 72; MainActivity.d0()).
- DoKit kits allow live overriding AB groups and remote AB groups in debug (App.java:457; ABTestChangeKit/RemoteABTestChangeKit).

---

## 6. Navigation & transition animations (observed)

| Where | Animation | Source |
|---|---|---|
| Onboarding (new) welcome step | 3 infinite horizontal marquee logo rows (ObjectAnimator translationX, LinearInterpolator, 10s/10s/18s, drawable strips ob_logo_row_1..3) | onboarding/OnboardingWelcomeAnimation.java:206-216, 170-203 |
| Onboarding social step | Auto-scrolling review carousel: ViewPager2 + custom PageTransformer, seeded at `size*300`, offscreenPageLimit 1, pager dots | NewOnboardingActivity.java:851-868, 1137-1186 (transformer class `NewOnboardingActivity$layoutReviewCarousel$2$1.java`) |
| Onboarding media steps | Looping muted VideoView (`raw/ob_*_{dark,light}`) or Lottie `onboarding/multi_model_verification_{black,light}.json`; pause/resume with lifecycle | NewOnboardingActivity.java:671-694, 1119-1134; assets/onboarding + assets/lottie |
| Old onboarding pages | ViewPager2 horizontal swipe + custom pill/dot TabLayout indicators; last page background swap + gradient CTA | OnBoardingActivity.java:212-237, 361-394 |
| Main: enter scan tab | Incoming fragment slides up 350 ms PathInterpolator(0.16,1,0.3,1); ScanFragment can also animate out (closingSolve) | MainActivity.java:708-717, 1073-1111 |
| Main: scan line (old tab) | ValueAnimator `rotateAnimator` (ScanFragment) + camera rotation; QR login scan line ObjectAnimator 2000 ms loop | ScanFragment.java:120-122; QrLoginActivity.java:499-512 |
| Main: camera FAB | Press feedback alpha 0.7 | MainActivity.java:462-473 |
| Grade selection | 1000 ms delayed commit after highlight | SelectGuideActivity.java:131-148 |
| **Not found** | No `overridePendingTransition`, `setCustomAnimations`, or shared-element transitions anywhere in `panda/**` (grep across package returned only the PageTransformer above) | grep result |

---

## 7. Remaining unknowns
1. **`solvelyapp://` deep-link payload handling**: MainActivity is the manifest target (manifest:149-154), but the intent parsing code was not in the files read (likely in a method of MainActivity not decompiled into the readable set, or handled in BaseActivity/JPush routing). Needs a targeted grep of MainActivity/BaseActivity + JPush `cn.jiguang.myaction`.
2. **WelcomeActivity interstitial**: `AD_TYPE_INTERSTITIAL`/`Welcom_AD` fields and `mainHandler` exist but no ad call survives in decompiled WelcomeActivity; whether a cold-start interstitial exists (via AppOpenAdPreloader/AdMobHandler splash ad) is outside this scope.
3. **Bugtags in release**: `Bugtags.start` is debug-only in App; unclear if the custom SDK auto-initializes via ContentProvider in release.
4. **ScanFragment / NewHomeFragment / ExamPrepHomeFragment / MeFragment internals**: only headers and key methods read (they are large); tool list content of NewHomeFragment, ScanFragment solve pipeline, MeFragment settings rows (appearance/language switching UI) need their own pass (likely assigned to other subagents).
5. **QrLoginApi endpoints**: `QrLoginApi`/`QrLoginApiFactory`/`QrLoginGateway` implementations (URLs, request signing) not read.
6. **UserManager internals** (`generateGoogleLikeAnonymousId`, `handleSignInEvent`, `isRealLoggedIn` definition, `KEY_USER_LOGIN` event) — referenced heavily but outside scope files.
7. **bottom_navigation_new_home menu XML**: item order/labels confirmed indirectly via id mapping; exact XML file not read (binary res).
8. **OnboardingReviews content**: review copy/avatar source (hardcoded vs remote) not read.
9. **H5 side of the main tabs** (AppWebFragment WRITING_HUMANIZER session bootstrap, AppHomePrefetcher scheduling) — out of scope.
10. Whether the **old** OnBoardingActivity/SelectGuideActivity funnel can still be reached (flag `androidNewHome` fully controls selection; no observed fallback config source other than RemoteABTest local default).
