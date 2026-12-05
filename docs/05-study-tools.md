# Solvely APK — Study Tools Report (Study Sets, Exam Prep, Calculator, AI Tutor, AppWeb)

Scope: `ui/studyset`, `ui/examprep`, `ui/calculator`, `ui/main/aitutor`, `ui/appweb`, home tool registry, H5 assets.
Target: Solvely v3.0.6 (126), package `com.solvely.photo.math.solver.calculator.ai`, codename `panda`.
All file paths below are relative to `C:\Users\HP\AppData\Local\Temp\opencode\solvely-src\sources\com\mathsolvenow\panda\` unless noted. "H5 assets" paths are under `C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\assets\`.

---

## 1. STUDY SETS

### 1.1 Architecture overview (OBSERVED)

Study Sets is a **hybrid native + H5** feature:

- **List/detail/generation viewer** = packaged H5 page (`solvely_h5/study_set/page/study-set.html`) hosted in `ui/studyset/StudySetActivity.java` via `PackagedH5Page` (line 95: `public PackagedH5Page page;`, D() creates page at lines 430-478, `addView` into `webContainer` line 460).
- **Material acquisition (camera/photos/PDF picker/upload)** = fully native activity `ui/studyset/StudySetCreationActivity.java` (1,856 lines), driven by `StudySetCreationViewModel.java`.
- A JS↔native message bus defined in `ui/studyset/StudySetHostPolicy.java` (object singleton).

### 1.2 StudySetActivity — the H5 host (OBSERVED)

`ui/studyset/StudySetActivity.java`:

- Launch: `Companion.start(context, deckId)` (lines 162-165) puts `deckId` extra.
- Hosts `PackagedH5Page` with two JS interface channels: `StudySetHostPolicy.CHANNEL` ("SolvelyHostAndroid") and `"StudySetNativeV1"` (line 463: `MapsKt.mapOf(Pair(StudySetHostPolicy.CHANNEL, ...), Pair("StudySetNativeV1", ...))`).
- Page background color `2131099817`, loading ProgressBar + retry Button in layout `ActivityStudySetBinding` (lines 284-299, 814-819).
- `onResume`: if no valid session → `finish()`; else sends `"resume"` event to H5 (lines 982-992, via `L(...)` → `K("resume", {})`).
- Theme: `onConfigurationChanged` sends `themeChanged` event with `{theme: dark|light}` (lines 955-973).
- Back press: evaluates JS `back` event; H5 returns "true" (handled internally) or changes `documentGeneration`, else activity finishes (AnonymousClass3, lines 236-268).
- State restoration: `onSaveInstanceState` stores `studySetUrl` only if `StudySetHostPolicy.trustedPage(url)` (lines 994-1008); restored in `initView` (lines 929-935).
- On H5 load failure: retry button; on fatal init failure → toast `please_try_again_later` + finish (lines 470-477).

### 1.3 StudySetHostPolicy — the H5 contract (OBSERVED)

`ui/studyset/StudySetHostPolicy.java`:

- `ASSET = "solvely_h5/study_set/page/study-set.html"` (line 53)
- `CHANNEL = "SolvelyHostAndroid"` (line 56)
- `ORIGIN = "https://appassets.androidplatform.net"` (line 59); URL line 62.
- **H5→native requests** (need id + response): `auth.requireLogin`, `nav.open`, `paywall.request`, `share.system`, `share.print`, `file.download` (line 81 `requests` set).
- **H5→native notifications** (no id): `nav.close`, `analytics.log`, `haptic` (line 85 `notifications` set).
- **Capabilities advertised to H5**: `["haptic", "studySet.native.v1", "studySet.generateContent.v1"]` (line 89).
- Bootstrap payload (lines 586-615): `{platform:"android", appVersion, env ("prod"/"test"), language, theme, safeArea{top,bottom,left,right=0}, user:{uid, isLoggedIn:true}, auth:{idToken:null, expiresAt:null}, entitlement:{isMember}, capabilities}`. Injected as `window.__SOLVELY_HOST_BOOTSTRAP__` via document-start script only when `location.origin+pathname` matches exactly (lines 697-701). Note: **no auth token is passed to H5** (`idToken: null`) — auth is enforced natively.
- Message framing: responses/events are delivered by evaluating `window.SolvelyH5.receive(<json>) === true` (line 523). Parse limits: raw ≤ 2,100,000 chars; non-`share.print` methods ≤ 65,536 chars else `invalid_params` (lines 851-892).
- Param validation (`d(method, params)` lines 631-694):
  - `analytics.log`: `name` must match `^[A-Za-z][A-Za-z0-9_]{0,39}$`; params filtered to 25 entries, values stringified/truncated to 100 chars (lines 534-569).
  - `haptic`: `style` ∈ {light, medium, heavy, selection, success, warning, error}.
  - `share.print`: `html` ≤ 2,000,000 chars.
  - `share.system`: at least one of title/text/url/fileRef; text ≤ 16,384; url must be https.
  - `paywall.request`: `source` matches `^[A-Za-z0-9_.-]{1,64}$`.
  - `file.download`: url https; `fileName` must pass `safeFileName` (no control chars, no `/\<>:"|?*`, not starting with '.', ≤128 chars) (lines 961-974).
  - `nav.open`: `target` length 1..64.
- `trustedPage(url)`: exact URL `https://appassets.androidplatform.net/assets/solvely_h5/study_set/page/study-set.html` (lines 976-998). Native→H5 `evaluateJavascript` only if trusted + valid session (StudySetActivity.h0 lines 872-877).
- `allowedAsset(path)`: only `/assets/solvely_h5/study_set/**` and `/assets/solvely_h5/Shared/**`, no `..`, `%`, `\` (lines 526-531).
- Page URL modes (`pageUrl` lines 834-842):
  - `?page=create&entrance=flashcards|quiz|guide&appScope=ep-home-v1`
  - `?page=list&appScope=ep-home-v1`
  - `?page=detail&deckId=<0-15 digits>&entry=home&appScope=ep-home-v1`
- `examPrepRoute(call)`: for H5 `nav.open` with target `examPrep.detail`|`examPrep.generating` and `params.epId` (1-15 digits), builds `ExamPrepRoute` entry="plan", maps `planTitle`→`title`, `examCodeTitle`→`examCode`, passes through optional `experimentGroup` (validated `[A-Za-z0-9_-]{1,100}`) (lines 722-774).

### 1.4 Native methods handled by StudySetActivity (OBSERVED, StudySetActivity.T() lines 535-646)

| Method | Behavior |
|---|---|
| `auth.requireLogin` | replies `{loggedIn: validSession()}` |
| `analytics.log` | forwards to `FirebaseLogger.logEvent(name, params)` |
| `haptic` | `webView.performHapticFeedback(3)` (only when foregrounded) |
| `share.print` | `StudySetPrinter.print(html, title default "Study Set", webView, callback)`; sets `AppOpenAdHotStartHandler.setSkipNextShow("StudySet 打印返回")` (line 836); replies `{completed: bool}` |
| `nav.close` | `finish()` |
| `share.system` | Android share sheet (`ACTION_SEND`), downloads `fileRef` first via `viewModel.downloaded(fileRef)`, FileProvider authority `<pkg>.epfiles`; sets skip-ad flag "StudySet 分享返回" (line 911) |
| `paywall.request` | stores `PendingPaywall(requestId, deckId from params.extra.deckId, documentGeneration)`; opens `VipBuyMoreAIActivity` with source `"study_set_"+params.source` (lines 605-617). On return "purchased": `grantStudySetContent(deckId)` + H5 event `entitlementChanged {entitlement:{isMember:true}}` + response `{unlocked:true}` (lines 353-391) |
| `file.download` | coroutine job per download (tracked in `downloads` set, cancelled in X()) |
| `nav.open` | if target is ExamPrep route → `ExamPrepActivity.start`; replies `{handled: bool}` |
| `openCreation` (channel v1, U() lines 651-770) | validates `id` regex `[A-Za-z0-9_.:-]{1,96}`, entrance ∈ {flashcards, quiz, guide}; shows `StudySetSourceSheet` (fragment result → opens `StudySetCreationActivity` with `createEntrance` + `source` extras, lines 315-321); replies true/false |
| `openPrivacyPolicy` (v1) | opens `https://solvely.ai/privacy-policy` in browser |

### 1.5 Creation flow — StudySetCreationActivity (OBSERVED)

`ui/studyset/StudySetCreationActivity.java`; state machine in `ui/studyset/StudySetCreationViewModel.java` (`Stage` enum with at least PICKING, EDIT, UPLOAD, UNKNOWN — lines 876-877, 1736-1751 of the activity).

- **Entry extras** (initView lines 1300-1315): `createEntrance` ("" default), `source` ("files" default), `photoSelectionOnly` (bool), `tutorPhoto` (bool).
  - `Companion.photoSelectionIntent` = source "photos" + photoSelectionOnly → used by **AI Tutor photo pick** (`tutorPhotoIntent` adds `tutorPhoto:true`) (Companion lines 205-219). This is a cross-feature entry: the AI Tutor reuses the Study Set camera/photo crop UI to take a question photo.
- **Sources observed natively**: camera ("photos" source → camera layer with PreviewView, shutter, flash, add-photos), photo picker (`PickMultipleVisualMedia(30)` — max 30 photos, lines 176-180), single photo picker, and `ACTION_OPEN_DOCUMENT` with MIME types pdf/msword/docx/mspowerpoint/pptx/octet-stream/zip (line 1680). `source=="drive"` checks Google Drive app installed (`com.google.android.apps.docs`), else toast `ss_create_drive_unavailable` + finish (lines 1658-1671) — i.e., **Google Drive import = SAF picker via Drive document provider** (the Drive app check is observed; actual file transfer through SAF is inferred).
- Max photos from `viewModel.getMaxPhotos()`; photo limit toast `ss_create_photo_limit` (line 1639). Shutter disabled (alpha 0.4) at max (line 1788).
- **PDF flow**: `StudySetPdfDocument` parsed by VM; page grid (`GridLayoutManager`, columns = width/120dp min 2, line 1323); select pages (max 50 — `pdfLimit` shown when pageCount > 50; select-all caps at `min(pageCount, 50)` line 1799); full-page preview (`previewPdf` coroutine `StudySetCreationActivity$previewPdf$1`).
- **Photo editing**: uCrop (`GestureCropImageView`, freestyle crop mode, rotate button, JPEG 90% quality save) (lines 848-863, 1031). Crop files under `cacheDir/ep_camera/study-edit-<uuid>.jpg`.
- **AI consent**: `StudySetAIConsentDialog` shown before generation when `state.consent` (lines 1811-1813, 1623-1629); fragment result `allowed` bool → `analytics.consentDecided` + `create(consent=true)` or `declineConsent` (lines 587-598).
- **Purposes**: `R.array.ss_create_purposes` strings + 6 icons `ss_create_purpose_1..6`; toggled via `togglePurpose` (lines 1501-1526); list from `StudySetCreationPolicy.getPurposes()`.
- **Errors** (switch at lines 1413-1444): FILE_TOO_LARGE, PDF_PASSWORD_REQUIRED, UPLOAD_OR_PREVIEW_FAILED, EXCEED_LIMIT, CREATION_STORAGE_UNAVAILABLE (offers AlertDialog retry → restoreCreation), UNSUPPORTED_TYPE, CREATION_UNKNOWN → mapped to localized strings `ss_create_*`.
- **Paywall in creation**: `state.paywall` → opens `VipBuyMoreAIActivity` source `"study_set_create"` (lines 1807-1810); result → `purchaseReturned()`.
- **Completion**: `state.deckId` → opens `StudySetActivity` with `deckId` + `createdEntrance` extra, sets RESULT_OK (lines 1616-1621).
- Leave confirmation: `ActionConfirmationSheet` fragment "studySetLeave" with `ss_create_leave_title`/`ss_create_leave_photos`/`ss_create_leave_message` (lines 1382-1401).
- **"photos" mode as a picker**: when photoSelectionOnly, selected photos are delivered back via `setResult` with ClipData of URIs (G0() lines 1007-1021) — used by AI Tutor.

*Inferred (H5 evidence below)*: additional sources Quizlet, YouTube link, audio are handled **inside the H5 page** (source_* icons in study-set.html), not in this native activity — native activity handles camera/photos/PDF/Word/PPT/Drive only.



### 1.6 Creation ViewModel internals (OBSERVED)

`ui/studyset/StudySetCreationViewModel.java`:

- `Stage` enum: PICKING, CAMERA, UPLOAD, PDF, EDIT, UNKNOWN, DONE (lines 82-89).
- `State` fields: stage, busy, progress (float 0..1, upload aggregate), materials, resources, name, purposes, pages (selected PDF indices), pageCount, ready, error, consent, paywall, deckId, photoEdits, editHandle, selectedPhotos (lines 101-414).
- `getMaxPhotos()` = **30 normally, 1 when tutorPhoto** (lines 761-763).
- Consent stored in preferences key `"solvely.ai.providerConsent.v1"` (lines 626-631) — a per-app AI provider consent gate before generation.
- Name limited to 62 code points (`StudySetCreationPolicy.limitedName`, lines 336-341 of policy).
- Draft persistence: `StudySetCreationStore.saveDraft(input)` on every edit (i() lines 813-830); `attempt()` non-null → Stage.UNKNOWN sheet with "checkAgain" (`reconcile`) button; CREATION_STORAGE_UNAVAILABLE → AlertDialog retry with `restoreCreation`.
- Upload progress: aggregate = average of per-file `loaded/total` events prefixed `upload-<handle>` (repository lines 536-549).
- Upload concurrency: `Semaphore(3)` parallel PUTs (repository lines 408, 419).
- Photo export for picker mode: files copied to `cache/ep_camera/selection-<uuid>/photo-N.<ext>`, dirs older than 24h purged (repository AnonymousClass2 lines 131-228); returned as FileProvider URIs.

### 1.7 Study set backend API (OBSERVED)

- **Base URL**: `AppUrlConfig.FLASHCARDS_API_URL` — prod `https://flashcards-api.solvely.ai/`, dev `https://dev-flashcards-api.solvely.ai/` (`app/util/AppUrlConfig.java` lines 16-19). All study-set REST traffic goes through `AppBusinessNetwork.getClient()` (`ui/studyset/StudySetTransfer.java` line 779).
- **Auth**: Firebase ID token per uid via `FirebaseIdTokenProvider.getIdToken(uid, forceRefresh)` (`ui/studyset/StudySetViewModel.java` lines 317-364); attached natively by the shared business HTTP layer (`BusinessHttpIdentity` tag, StudySetTransfer line 720). **The token is never handed to the H5 page** (bootstrap `auth.idToken` = null).
- **Route allow-list** (`ui/studyset/StudySetNetworkPolicy.java` routes map, line 36) — the full flashcards API surface the H5 may call via the native proxy:
  - GET: `v8/decks/list`, `v6/decks/{id}`, `v2/cards`, `v1/resources/extensions`, `v4/quizzes/{id}/list`, `v1/decks/{id}/allowed/quiz`, `v5/quizzes/{id}`, `v1/podcasts`
  - POST: `v5/decks` (create deck), `v1/upload/batch-presigned-url`, `v1/resources/retry`, `v4/decks/save-to-me`, `v1/decks/{id}/study-guide`, `v1/decks/{id}/generate-content`, `v5/quizzes`, `v2/decks/share/short-link`
  - PUT: `v1/decks`, `v4/quizzes`, `v4/decks/{id}/share`
  - PATCH: `v1/cards/{id}/status`, `v1/decks/{id}/tag`
  - DELETE: `v1/decks/{id}`, `v1/quizzes/{id}`, `v1/exam-predictions/pub/{id}`
- **Membership gate**: only `POST /v1/decks/{id}/generate-content` requires membership (`requiresMembership` lines 92-96); enforced in `StudySetTransfer.beforeHttp` — refreshes membership via `RemotePurchaseInfoManager.confirmedMembership(uid, "study_set_paywall_return", ...)`, else fabricates HTTP 403 `{"code":403,"message":"Membership required"}` (lines 868-915). Bypass list via `StudySetPurchaseAccess.allows` (granted deckIds after purchase).
- **Deck create body** (`StudySetCreationPolicy.body` lines 88-197): `{name (≤62 code points, trimmed), style: "{\"color\":\"#007AFF\"}", purposes: [...] (from exam_prep|homework|understand|memorization|general_review|other), createEntrance: flashcards|quiz (omitted when "guide"), resources: [{name, type: PDF|WORD|PPT|QUIZLET|IMAGE, url (https), selectedPageIndex:[...] (PDF only, 1..50 valid indices)}]}`. Requires 1..30 resources.
- **File type mapping + size caps** (`StudySetCreationPolicy.fileType`, lines 240-323): pdf→PDF, doc/docx→WORD, ppt/pptx→PPT, **apkg→QUIZLET** (Anki package treated as a "Quizlet" resource); caps: pdf/ppt/pptx = 500 MB, doc/docx/apkg = 10 MB; anything else throws UNSUPPORTED_TYPE.
- **Upload pipeline** (`StudySetCreationRepository` + `StudySetTransfer`):
  1. `POST /v1/upload/batch-presigned-url` with `{files:[{fileName, fileType}]}` → `data.urls[]` each `{uploadUrl, fileUrl, handle?}` (repository lines 606-666; transfer grant map lines 917-942).
  2. Validate `uploadUrl` host: https, port 443/none, no userinfo/fragment, host not numeric-IP, host endswith `.amazonaws.com` OR equals `storage.googleapis.com` OR endswith `.solvely.ai` (`StudySetNetworkPolicy.uploadUrl` lines 98-133).
  3. `PUT uploadUrl` with raw file (mime typed), 10-min timeout, progress events every 150 ms → `{"loaded","total"}` to UI (transfer lines 620-765).
  4. Return `fileUrl` per handle; these become `resources[].url` in deck create body.
- **Streaming**: responses with `Content-Type: text/event-stream` are consumed as a stream and forwarded chunk-by-chunk to the H5 page (`StudySetTransfer.AnonymousClass7` lines 496-511 + `StudySetTransfer$api$7$2$1`); non-stream responses capped at 8 MB (lines 491, 546).
- **Generation diagnostics**: `deck_detail` and `resource_status` operations logged with card counts and generation summary/extensions (`StudySetGenerationDiagnostics`) (transfer lines 368-385).
- **QA fault injection**: `StudySetQaFaults.interceptorFor(method, path, uid)` can inject failures in debug (transfer line 290; also `ui/studyset/StudySetQaFaults.java`).

### 1.8 Deck data + sessions + file downloads (OBSERVED)

- `ui/studyset/StudySetViewModel.java`: session = `AppWebSessions.isCurrentUser(uid)` (line 366-368) — same session store as AppWeb (section 5). `uid` snapshot at construction from `AppWebSessions.currentUid()`.
- Downloads (`file.download` bridge call): OKHttp GET with no redirects (`followRedirects(false)`), 120s call timeout, response ≤ 50 MB (`MAX_DOWNLOAD = 52428800`), saved into `cache/study_set_files/<safeFileName>`, files older than 24 h purged; unsafe names replaced with `Solvely-<timestamp>` (lines 59-60, 100-206, 283-294).
- `bootstrap(dark)` builds the H5 bootstrap with `isMember = CacheUtil.isPlusUser()` (lines 267-270).


## 2. EXAM PREP (`ui/examprep/`, 48 files)

Another **H5-hosted feature**: `ExamPrepFragment` (BaseVbFragment) embeds `PackagedH5Page` loading `solvely_h5/exam_prep/page/exam-prep.html` via `ExamPrepHostPolicy` (URL `https://appassets.androidplatform.net/assets/solvely_h5/exam_prep/page/exam-prep.html`).

- **Bridge contract** (`ExamPrepHostPolicy`): typed `Action(type, payload, page, id)` parsing with a nonce/replay guard (`parse(raw, nonce, page, pendingNavigationId)`), `allowedAsset(path)` path-traversal protection, `trustedPage(url)` exact-match, action grant/reply helpers (`grant`, `studyResult(action, allowed)`, `requestMessage`).
- **Backend**: catalog at `/ep/packages/catalog` (on `solvingApiBase`, `ExamPrepCatalogRequestKt`); plan lifecycle handled by `ExamPrepRequests.execute` — request bodies streamed with **progress sink** (`execute$requestBody$1$writeTo$progressSink$1`) for material uploads; `ExamPrepMaterials` tracks selected materials; `ExamPrepPending` covers async generation states (`CommonGenerationState`).
- **Entitlement**: `ExamPrepStudyAccess` + `mayOpenPaywall(action)` coroutine — paywall gate per action, opening `VipBuyMoreAIActivity` (`FROM_HOME`); denied toasts for `SESSION_INVALID`/`ENTITLEMENT_UNAVAILABLE`.
- **Home tab**: `ExamPrepHomeFragment` + `ExamPrepHomeViewModel.refreshAll` (parallel catalog + recent-plan refresh); subject grid (strings: AP courses, university admissions, math/science/arts/business/engineering/language/other, "Abitur & other exams"), plan cards with progress `%1$d%% completado`, `+ Create` CTA.
- **Export**: exam plans export to PDF through the **Android print framework** (`PrintDocumentAdapter`, doc name `"Exam.pdf"`, `ExamPrepFragment$export$1`); `ExamPrepFileProvider` shares files.
- **History reuse**: `HistorySelectionActivity` integration — select past solved questions (`ep_history_select`, limit `%1$d`) and convert them into exam-prep practice (`ep_history_use_cta`), with a `historyPicker` ActivityResultLauncher and `consumedSelections` dedup.
- **Theming**: `onConfigurationChanged` → status color updates (dark/light) pushed to H5.

## 3. CALCULATOR (`ui/calculator/`, 21 files)

A **hybrid scientific calculator**: native keyboard + WebView-rendered math.

- **Input**: `MathBox` (FrameLayout hosting a **WebView**; `setupWebView` + dark-mode via `WebSettingsCompat.setAlgorithmicDarkeningAllowed`/`setForceDark` fallback) renders editable math (assets `html/homepage.html` + **MathQuill** `mathquill.js/css` + jQuery 3.6.4) — WYSIWYG equation editing; `MathBoxController` bridges keystrokes → JS.
- **Keyboard**: `MathKeyBoard` + `MathKeyboardFragment` + `KeyboardPageAdapter` (paged keyboard: basic/functions — strings `calculate_btn_basic`, `calculate_btn_functions`) with `MyButton` custom buttons and `GridDividerDecoration`.
- **Backend**: `Parser`/`LaTexParser` (MathQuill LaTeX → AST), `MathModel` (expression), `MatrixModel`/`MatrixParser`/`Matrix` (matrix ops), `FunctionModel` (plotting), `Mode` enum via `CalculationMode.changeMode`.
- **Result**: `CalResult` widget with `setupAnimation` (result reveal) and `ClearAnimation`; results feed into solving (Send-to-solve intent flows to OCR/solve pipeline).
- Toggle chips in `MyTogglesView` (deg/rad, modes).

## 4. AI TUTOR (`ui/main/aitutor/` 24 files + `AppWebFragment` tutor)

Two tutor experiences:

- **Native chat tab (old layout)**: `AITutorFragment` with `ChatWebView` (H5 streaming composer) + RecyclerView (`AITutorAdapter`, `MessageSentViewHolder`/`MessageReceivedViewHolder`/`DateViewHolder`, `AiTutorDiffCallback`). `AiTutorViewModel.startStreamChatData` streams responses (`handlerStreamChatData`), `interruptCurrentStreamingOnMain` (stop button), `StreamingState` state machine, `requestAiTutorForPush` (deep-entry from push notification). Persistence in Room `AiTutor` entity (`AiTutorDao`).
- **H5 tutor (new home)**: runs inside `AppWebFragment` with voice — `TutorVoiceViewModel` mints an **Azure Speech** token (`SpeechTokenManager` → `stt-token` endpoint), builds `SpeechConfig.fromAuthorizationToken(token)`, sets `SpeechRecognitionLanguage` from `LanguageUtil.getSpeechLocale()`; `SimpleSpeechRecognitionListener` streams recognized text into the tutor chat. Bridge messages `TutorVoice`, `CloseTutor`, `ResolveTutorBack`, `PickTutorImages` (tutor can request photos — reuses StudySet creation picker, see §1.5).

## 5. APPWEB — the general H5 container (`ui/appweb/` 51 files)

`AppWebActivity`/`AppWebFragment` host **remote trusted H5 apps** on `*.solvely.ai` (`AppWebUrls`: `H5_ORIGIN_PROD`/`H5_ORIGIN_DEV`, `TRUSTED_SITE` `.solvely.ai`, `WRITING_TOOL_PATHS`).

- **Writing toolkit web apps** (paths): `/home/ai-detector`, `/home/ai-humanizer`, `/home/ai-paraphraser`, `/home/plagiarism-checker` — the "newWriting" bottom tab (`AppWebFragment(WRITING_HUMANIZER)`, per-uid session, `StudyAccessGate`).
- **Bridge** (`AppWebBridge`, handler `pocHybridCall`): 20 message types — `BridgeReady`, `PageReady`, `NativeResponse`, `Invalid`, `Unsupported`, `GoBack`, `Close`, `CloseTutor`, `CopyText`, `SaveFile`, `SaveImage`, `OpenWindow`, `OpenExternalUrl`, **`OpenPaywall`/`TutorPaywall`** (H5→native paywall), `AuthExpired` (session invalidation push), `MarkExperimentReported`, `TutorVoice`, `PickTutorImages`, `ResolveTutorBack`.
- **Bootstrap**: `AppWebViewModel` builds `APP_BOOTSTRAP_PARAM` (`app_bootstrap`/`app_container`/`app_presentation` URL params) with user/session/entitlement; sessions managed by `AppWebSessions` (uid-scoped, sign-out observer).
- `AppWebPayload` defines presentation pages; `web/enhance/business` hooks add feature-specific native handlers.

## 6. HOME TOOL REGISTRY (`ui/main/home/HomeTool.java`)

The new-home tool grid enum (label, icon, route key, accent colors):

| Tool | Route key | Accent |
|---|---|---|
| FLASHCARDS | `flashcards` | — |
| QUIZ | `quiz` | — |
| STUDY_GUIDE | `study_guide` | — |
| EXAM_PREP | `exam_prep` | yellow (`new_home_yellow`/`new_home_yellow_text`) |
| MINI_GAMES | `mini_games` | orange (`new_home_orange`/`new_home_orange_text`) |

(+ TUTOR as an AppWebActivity entry from `NewHomeFragment` gates; recents row via `RecentLearningRepository`.) Each tool is gated by a `*Gate` experiment (`quizGate`, `flashcardsGate`, `tutorGate`, `miniGamesGate`, `examPrepGate`).

## 7. Animations referenced in study tools

- Study set generation: H5 Lottie `exam-loading[-dark].json`; flashcard milestones `blue/red/green/yellow_milestone.json`, `quiz_confetti.json`, `dailyRefresher[-dark].json` + celebrate/correct/incorrect sounds.
- Calculator: `CalResult.setupAnimation` (result entrance), `ClearAnimation`.
- Sheets: `StudySetSourceSheet`, `ExamPrepSheet`, `ActionConfirmationSheet` (standard bottom-sheet slide), `OnboardingCalendarSheet`.
- Haptics: H5 `haptic` bridge (styles light/medium/heavy/selection/success/warning/error) → `performHapticFeedback(3)`.
- Camera (study-set creation): same shutter/flash patterns as ScanFragment; uCrop rotate/freestyle gestures.

## 8. Remaining unknowns (study tools)

- Study-set H5 internals (deck/flashcard UI) are inside the minified `study-set.html` bundle — behavior documented from the native contract side.
- Podcast generation UX details (player UI) live in H5; native exposes `v1/podcasts` route only.
- Quizlet/YouTube/audio import flows are H5-side (source icons in bundle); native handles PDF/Word/PPT/photos/Drive only.
- `Mode` enum values (exact calculator modes list) — enum constants elided by jadx.
