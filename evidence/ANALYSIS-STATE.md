# Solvely APK — Shared Analysis State (for subagents)

## Target
- File: C:\Users\HP\Downloads\Solvely.apk (SHA-256 60f3f35c92d1e96beb7e795e54721a29064285dac9e32e3e00341851544792a1)
- App: Solvely — AI photo/math solver ("com.solvely.photo.math.solver.calculator.ai"), versionName 3.0.6 (126)
- minSdk 26, targetSdk 36. Native Android (Kotlin), NO Flutter/RN. 8 multidex DEX.
- Internal brand package: com.mathsolvenow.panda (product codename "panda")

## Decompiled app source (READ-ONLY for you)
- Location: C:\Users\HP\AppData\Local\Temp\opencode\solvely-src\sources\com\mathsolvenow\
- subpackages: panda/ui (713 files), panda/app (249), panda/data (96), panda/viewmodel (45), panda/config (16), panda/dokit (20 debug kits), libbase (122), libbaseimpl (83), web (129)
- Decompiled from classes6.dex (app code only). SDK code (Firebase, ads) NOT decompiled — infer SDK behavior from usage.
- jadx INFO headers may say "loaded from classes6.dex". Kotlin @Metadata d2 arrays contain original symbol names — useful.

## Extracted APK (READ-ONLY)
- C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\
  - AndroidManifest.decoded.xml (readable XML)
  - assets/solvely_h5/ — H5 bundle (exam_prep/page/exam-prep.html, study_set/page/study-set.html, Shared/design-tokens.css, Shared/mathpix/bundle.js, libs: chart.js 4.5.1, jsxgraph, lottie.js, mermaid 11.16.1, plotly 2.27.1, p5 2.3.2; KaTeX fonts)
  - assets/lottie/ — 11 Lottie files (ask_message_loading, finalanswer_loading[_dark], followup_unlock, loading, multi_model_verification_[black|light], onboarding, solve_loading (700 frames, 211 layers, 7s), start_shining, vip_offer)
  - assets/tflite/ — full_page_float16.tflite (5.5MB), single_float32.tflite (10.7MB) — on-device question detection
  - assets/onboarding/ — exam_prep_catalog.json, logo rows, multi-model verification lottie
  - assets/fonts, assets/html, assets/bridge, assets/appweb, assets/ad-viewer, adjust*.js, qonversion_android_fallbacks.json
- Strings (all locales, tab-separated name<TAB>value): C:\Users\HP\AppData\Local\Temp\opencode\solvely-evidence\strings_en.txt (26,949 entries, ~18 locales)
- App classes list: C:\Users\HP\AppData\Local\Temp\opencode\solvely-evidence\app_classes.txt

## Manifest facts
- 109 activities, 22 services, 20 receivers, 16 providers
- Launcher: com.mathsolvenow.panda.ui.welcome.WelcomeActivity
- App class: com.mathsolvenow.panda.app.App
- Key app activities: WelcomeActivity, OnBoardingActivity, NewOnboardingActivity, SelectGuideActivity, VipModeContrastActivity, LoginActivity/QrLoginActivity/EmailLoginActivity/EmailLinkLoginActivity, MainActivity (deep link solvelyapp://), NewOnboardingActivity, HomeHistoryChatActivity, HistorySelectionActivity, StudySetCreationActivity, StudySetActivity, ExamPrepActivity, AppWebActivity, GraphActivity, ChartFullscreenActivity, TableFullscreenActivity, AnimatedVideoFullscreenActivity, QuestionVideoFullscreenActivity, ImageGalleryFullscreenActivity, VisualAnnotationFullscreenActivity, SolveAskActivity, SolveyStreamDetailActivityV2/V9, SolveyDetailActivity, OcrActivityV9, MultiPhotoActivity, CalculatorActivity, FeedbackActivity, AboutMEActivity, VipPurchasedActivity, VipBuySuccessActivity, VipBuyMoreAIActivity, NativeFullActivity
- Permissions: CAMERA, RECORD_AUDIO, POST_NOTIFICATIONS, BILLING, AD_ID, foreground service, JPush custom, storage
- Push: JPush (Aurora) + Firebase FCM. Billing: Play Billing + Qonversion. Ads: AdMob, Mintegral (mbridge), Meta Audience Network, InMobi, IAB OMID. Attribution: Adjust + Facebook. Speech: Microsoft Cognitive Services (provider in manifest). Crash: custom Bugtags (ai.solvely.bugtags). Debug: DoKit.

## Report format expected
Return a structured markdown report. For every feature/screen/flow claim, cite the class/file you read it from (path under solvely-src). Distinguish observed (code) vs inferred. Note UI components, states, animations (incl. which Lottie asset), and transitions. List concrete UX logic (gates, experiments, permission handling). Do NOT modify any file.
