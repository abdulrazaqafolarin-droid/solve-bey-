# solve-bey — Solvely Android App: Complete Reverse-Engineering Archive

> **A full architectural, feature, UI/UX, motion and asset archive of the Solvely Android app**, reconstructed from the shipped Play Store APK (`Solvely.apk`, v3.0.6 / versionCode 126, build tag `Solvely-v3.0.6-11.27.00.41_release`).
>
> Built to be **usable by humans and AI agents**: every claim is traceable to a decompiled class, a decoded resource, or an extracted asset, and every artifact is laid out so a model can grep, cite and rebuild from it directly.

---


- `decompiled-source/` is decompiled bytecode 
- `sdk-source/` contains decompiled reusable upgradable code, archived for completeness and dependency archaeology. 
- `app-assets/` contains app-authored assets (original art, animation and code). 
- Facts, measurements, architecture summaries and the written analysis in `docs/` are original work from this study; cite this repo if you build on them.

**What you *can* do:** learn from the architecture, study the flows, benchmark UX patterns, audit an app's SDK surface, train on the structural knowledge, and reuse , fine tune and upgrade into a far more better code and ui ux tailored to what you are building 
---

## TL;DR for AI agents

1. **Read `docs/` first** — 12 documents (≈1,300 lines) cover identity, architecture, flows, solve pipeline, study tools, monetization, design system, animations, API, UX philosophy, components, and the **Solvi mascot**. Each cites exact classes.
2. **Source truth** lives in `decompiled-source/com/mathsolvenow/` — 1,558 Java files of first-party code (package root `panda`, plus `web`, `libbase`, `libbaseimpl`). Grep it by fully-qualified class name or by string resource.
3. **Third-party code** lives in `sdk-source/<dex>/` — one folder per original DEX file (`classes`, `classes2` … `classes8`). Use it to resolve imports, understand SDK behaviour, or find library versions — not app logic.
4. **Resources** in `resources/` are plain text: decoded `AndroidManifest.decoded.xml`, `strings_en.txt` (26,949 entries), locale TSVs, and the DEX class inventory (`app_classes.txt`).
5. **Assets** in `app-assets/` are the real shipped bytes: H5 bundles, 11 Lottie JSONs, the Solvi mascot set + onboarding videos, 176 H5 images, 8 native fonts, 12 H5 fonts, 2 TFLite models, the JS bridge, and the subscription catalogue.
6. **Design system facts**: single-activity shell, `panda` package, custom `libbase` MVVM, Room v14, MMKV, in-house WebView bridge (`com.mathsolvenow.web`), TFLite question detection, Mathpix OCR + streaming LLM backend at `api.justsolvely.com`.
7. **The mascot is "Solvi"** — see `docs/12-mascot-solvi.md` and `app-assets/character/`.
8. **Nothing is generated at runtime here** — the repo is static evidence. When rebuilding, use the docs as spec and the source as reusable , fine tunable and upgrade assets/ code; do not compile the decompiled tree as-is (it will not build without reconstructed resources).

**How to search efficiently:**

```bash
rg -n "SearchActivity|SolveDetailV9" decompiled-source/    # by class
rg -n "hi_im_solvi|meet_solvi" decompiled-source/          # by string resource id
rg -n "justsolvely" docs/ decompiled-source/                # by endpoint / keyword
rg -n "ConstraintLayout|MotionLayout" docs/08-animations.md # by topic
```

---

## What Solvely is

**Solvely** (`com.solvely.photo.math.solver.calculator.ai`) is an **AI photo-based study solver**: you point the camera at homework (math, science, any subject), an on-device neural detector crops each question, cloud OCR transcribes it (Mathpix), and a streaming LLM pipeline produces step-by-step solutions with interactive graphs, tables, explainer videos, and visual annotations — wrapped in a study system (AI Tutor, Study Sets, Flashcards, Quizzes, Exam Prep, Podcasts) with a subscription (Solvely Plus) plus a coin economy.

| Fact | Value |
|---|---|
| Package | `com.solvely.photo.math.solver.calculator.ai` |
| Internal codename | `panda` — first-party code under `com.mathsolvenow.*` (MathSolveNow, Inc.) |
| Version | 3.0.6 (versionCode 126), build tag `Solvely-v3.0.6-11.27.00.41_release` |
| APK SHA-256 | `60f3f35c92d1e96beb7e795e54721a29064285dac9e32e3e00341851544792a1` |
| Signing | Play App Signing, APK Signature Scheme v2 + v3, RSA-4096 (verified) |
| Size / SDKs | 133 MB APK, minSdk 26, targetSdk 36, 8 multidex files |
| Locales | ~18 (EN, ES, PT, FR, DE, TR, ID, JA, KO, VI, TL, HI, BN, TH, RU, IT, ZH…) |
| Stack | Kotlin, ViewBinding/DataBinding, MVVM (`libbase`), Room v14, MMKV, WebView-H5 hybrid, TFLite, ~25 third-party SDKs |
| Backend | `api.justsolvely.com` (rest + streaming SSE), Mathpix OCR, Qonversion billing |

---

## Repository anatomy (every path, in detail)

```
solve-bey/
├── README.md                  ← you are here
├── .gitignore
├── docs/                      ← the written analysis (start here)
│   ├── 01-app-identity.md
│   ├── 02-architecture.md
│   ├── 03-navigation-flows.md
│   ├── 04-solve-pipeline.md
│   ├── 05-study-tools.md
│   ├── 06-monetization.md
│   ├── 07-design-system.md
│   ├── 08-animations.md
│   ├── 09-api-reference.md
│   ├── 10-ux-philosophy.md
│   ├── 11-component-library.md
│   └── 12-mascot-solvi.md
├── decompiled-source/         ← 1,558 files of first-party decompiled Java
│   └── com/mathsolvenow/
│       ├── panda/             ← the app (1,408 files)
│       ├── web/               ← in-house WebView framework (52 files)
│       ├── libbase/           ← base MVVM framework (67 files)
│       └── libbaseimpl/       ← framework implementation (31 files)
├── sdk-source/                ← decompiled third-party SDK code, per DEX
│   ├── classes/               ← DEX #1
│   ├── classes2/              ← DEX #2
│   ├── classes3/              ← DEX #3
│   ├── classes4/              ← DEX #4
│   ├── classes5/              ← DEX #5
│   ├── classes7/              ← DEX #7
│   └── classes8/              ← DEX #8
├── app-assets/                ← real bytes extracted from the APK
│   ├── h5/                    ← 4 app-authored H5 files
│   ├── lottie/                ← 11 Lottie animation JSONs
│   ├── character/             ← 9 Solvi mascot images + 14 onboarding videos
│   ├── tflite/                ← 2 on-device ML models
│   ├── fonts-native/          ← 8 native fonts
│   ├── h5-fonts/              ← 12 H5 typefaces
│   ├── h5-images/             ← 176 H5 UI images
│   ├── bridge/                ← JS bridge shim + demo page
│   └── qonversion_android_fallbacks.json  ← subscription catalogue
├── resources/                 ← decoded Android resources as text
│   ├── AndroidManifest.decoded.xml
│   ├── strings_en.txt         ← 26,949 English strings
│   ├── strings.{de,en,ja,pt}.tsv
│   ├── strings_first_en.tsv
│   ├── app_classes.txt        ← DEX class inventory
│   └── top_files.txt          ← largest decompiled files
└── evidence/                  ← working evidence + methodology
    ├── ANALYSIS-STATE.md
    └── native-ui/             ← raw ARSC dumps (colors, styles, dimens…)
```

---

## 1. `docs/` — the written analysis

These are the most reusable artifact in the repo: original prose that distils the decompiled code and resources into a spec. Each doc is self-contained and cites exact classes/strings.

| Doc | What it gives you | Best for |
|---|---|---|
| [01-app-identity.md](docs/01-app-identity.md) | Package, version, signing chain, build tag, technology stack, third-party inventory | Identifying an APK; understanding the vendor |
| [02-architecture.md](docs/02-architecture.md) | Module layout, single-activity shell, DI/event patterns, startup sequence, Room DB, MMKV usage, WebView framework | Rebuilding the app skeleton |
| [03-navigation-flows.md](docs/03-navigation-flows.md) | Every entry point: splash → onboarding (new 9-step tour), login (email/QR/social), main tabs, deep links, dialogs; page-by-page UI inventory | Map of the entire UX funnel |
| [04-solve-pipeline.md](docs/04-solve-pipeline.md) | Camera → TFLite crop → Mathpix OCR → streaming answer → V9 detail screen; thinking-view state machine, multi-model verification, occlusion, follow-ups | The core product loop |
| [05-study-tools.md](docs/05-study-tools.md) | Study Sets, Flashcards, Quizzes, Exam Prep, Calculator, AI Tutor, Podcasts; H5 vs native split | The "study system" half of the app |
| [06-monetization.md](docs/06-monetization.md) | Solvely Plus tiers, Qonversion, coin economy, ad mediation and placements, push banners, Azure TTS, analytics taxonomy, A/B experiments, free-tier gates | Business logic and paywall design |
| [07-design-system.md](docs/07-design-system.md) | Native themes (light/night), full color token tables, typography scale, spacing, component inventory, motion constants | Pixel-accurate restyling |
| [08-animations.md](docs/08-animations.md) | All Lottie files with durations/layers/fps, MotionLayout/transition usage, view animation inventory, timing/easing philosophy | Recreating motion |
| [09-api-reference.md](docs/09-api-reference.md) | Endpoint map for `api.justsolvely.com`, request/response shapes observed in code, auth headers, SSE streaming contract | Backend contract / mock server |
| [10-ux-philosophy.md](docs/10-ux-philosophy.md) | The design logic: progressive disclosure, "AI as companion", camera-first minimalism, trust & error handling, motion as feedback | Product/UX critique and inspiration |
| [11-component-library.md](docs/11-component-library.md) | Reusable native components (buttons, cards, sheets, chips, banners, answer blocks) with style rules and behaviour | Building a clone's component kit |
| [12-mascot-solvi.md](docs/12-mascot-solvi.md) | **Solvi, the mascot character**: identity, every visual asset, where it appears, animation tie-ins, icon-first design logic, creator-avatar system | Anything about the character |

---

## 2. `decompiled-source/` — first-party code (1,558 files)

Decompiled with JADX from the app-owned DEX (`classes6.dex`, 4,902 classes). Package root `com.mathsolvenow`.

### Package map

| Package | Files | What's inside |
|---|---|---|
| `panda/` | 1,408 | The entire app: activities, fragments, UI, data, viewmodels, services, ads, auth, experiments |
| `panda/ui/` | 713 | Screen-level code: `welcome`, `login`, `main` (home/history/me), `detail` (solve result incl. `v9`), `ocr`, `studyset`, `examprep`, `calculator`, `ask`, `coins`, `vip`, `gift`, `feedback`, `dialog`, `view`, `appweb`, `manager` |
| `panda/app/` | — | `App` class, network layer, services (`service/` incl. `PushBannerPresenter`), auth, event bus, ad layer, speech, gates, tasks, utilities |
| `panda/data/` | — | Room `AppDatabase` (+ generated `_Impl`), `dao/` (e.g. `SolvedProblemDao_Impl`), `model/`, `repository/` |
| `panda/viewmodel/` | — | Streaming answer viewmodels (`AppResolveDetailViewModelV2/V3`, `SolveDetailV9ViewModel`, `AppWebViewModel`, `QSViewModel`) |
| `panda/dokit/` | — | In-app debug/test activities (AB tests, CXbid debug, H5 dev server, study-set QA) — useful to see internal tooling |
| `panda/analytics/`, `panda/config/`, `panda/preference/`, `panda/user/`, `panda/databinding/` | — | Telemetry, remote config, prefs, user state, view-binding glue |
| `web/` | 52 | In-house WebView framework: `bridge/`, `engine/`, `enhance/`, `network/`, `page/` — the JS↔native contract |
| `libbase/` + `libbaseimpl/` | 98 | Home-grown MVVM base: activities, fragments, callbacks, extensions, network, viewmodel plumbing |

### Landmark classes (for orientation)

| Class | Why it matters |
|---|---|
| `panda.ui.welcome.onboarding.NewOnboardingActivity` | **Launcher** — the current 9-step onboarding tour |
| `panda.ui.welcome.OnBoardingActivity` | Legacy 2-page onboarding ("Meet Solvi" page 2) |
| `panda.ui.welcome.WelcomeActivity` / `SelectGuideActivity` | Entry funnel, grade/subject selection |
| `panda.ui.main.MainActivity` | Single-activity shell, bottom tabs (Home / History / Study / Me) |
| `panda.ui.main.home.HomeHistoryChatActivity` | Combined home + chat history screen |
| `panda.ui.ocr.v9.OcrActivityV9` | Camera → crop → OCR flow (V9) |
| `panda.ui.detail.v9.SolveyStreamDetailActivityV9` | The streaming answer detail screen (3,403 lines) |
| `panda.ui.detail.v9.AnswerAttemptFragmentV9` | Per-attempt answer UI, steps, media blocks |
| `panda.viewmodel.AppResolveDetailViewModelV3` / `SolveDetailV9ViewModel` | SSE consumption + answer state machine |
| `panda.ui.appweb.AppWebBridge` / `AppWebViewModel` | Native↔H5 bridge used by Study Sets/Exam Prep |
| `panda.ui.studyset.StudySetCreationActivity` / `StudySetActivity` | Study Set system |
| `panda.ui.examprep.ExamPrepActivity` / `ExamPrepFragment` | Exam Prep system |
| `panda.ui.ask.SolveAskActivity` / `SolveAskViewModel` | Typed "ask a question" flow |
| `panda.ui.calculator.CalculatorActivity` | Scientific calculator |
| `panda.app.service.PushBannerPresenter` | Solvi push banners (success/fail/unsolved) |
| `web.bridge.*` | The bridge contract mirrored by the H5 bundles |

### Reading JADX output safely for an AI agent

- JADX variables are `p0`, `p1`, `string2`, `string4`… — rename mentally from context; don't assume semantics from names alone.
- Lambdas become synthetic classes; use call sites + string resources to identify them.
- `R.java` is a giant constant map (13,357 lines) — use it to translate `R.string.x` / `R.drawable.x` to names, then `resources/strings_en.txt` / the ARSC dumps for values.
- Generated code (`DataBinderMapperImpl`, `*_Impl` Room classes, `BR`) understand and study binding/DB behaviour.
- Decompiled text is evidence, not a buildable project — resources, XML layouts and Gradle files are not fully recovered (layouts are compiled binary XML in the APK; `docs/07` + `libbase` reconstruct the design system instead).

---

## 3. `sdk-source/` — third-party code, one folder per DEX

Each subfolder holds the JADX `sources/` tree for one original dex file. The classes are the *same names you'll meet as imports* in `decompiled-source/`, so use these folders to resolve third-party behaviour and versions.

| Folder | Original DEX | Representative contents (observed top-level packages) |
|---|---|---|
| `sdk-source/classes/` | `classes.dex` | AndroidX (appcompat, fragment, compose runtime, constraintlayout, camera, media3/ExoPlayer, datastore, room, work, webkit…), Kotlin stdlib/coroutines, Azure JSON, Google Play core, Bugtags (`ai.solvely.bugtags`) |
| `sdk-source/classes2/` | `classes2.dex` | Adjust, AppLovin, Airbnb Lottie, Afollestad dialogs, Alibaba ARouter, Tencent Bugly (`com.apm.insight`), Google Play Billing + Install Referrer, Azure core, JPush (`cn.jiguang`, `cn.jcore`), AndroidX media3/room, obfuscated `g/i/j` |
| `sdk-source/classes3/` | `classes3.dex` | Pangle/ByteDance (`com.bykv`, `com.bytedance`), Mintegral (`com.mbridge`), Facebook SDK, Glide (`com.bumptech`), Jackson (`com.fasterxml`), Blankj AndroidUtilCode, PersistentCookieJar (`com.franmontiel`), Azure, Google ads, Didi DoKit (`com.didichuxing`), obfuscated `l` |
| `sdk-source/classes4/` | `classes4.dex` | Google Play services/ads (`com.google.android`), Mintegral (`com.mbridge`) |
| `sdk-source/classes5/` | `classes5.dex` | gRPC/protobuf stack (`com.google.protobuf`, `api`, `rpc`, `longrunning`…), Gson, Firebase, ZXing, geo/cloud, XXPermissions + ShapeView (`com.hjq`) |
| `sdk-source/classes7/` | `classes7.dex` | Qonversion billing, Vungle, Unity Ads, TikTok SDK, Tencent, Mintegral, Microsoft Cognitive Services (Azure Speech), Dagger, Firebase, BlurView (`eightbitlab`), CloudX (`io.cloudx`), Pangle SSDK (`com.pgl`), Squareup, Tapadoo, Yalantis, YanZhenjie |
| `sdk-source/classes8/` | `classes8.dex` | Networking & reactive support: OkHttp3, Okio, Retrofit2, Reactor (+reactor-netty), kotlinx coroutines/android/parcelize, TensorFlow Java API (`org.tensorflow`), SLF4J, JetBrains annotations, AutoSize (`me.jessyan`), AutoFitTextView (`me.grantland`), Luban (`top.zibin`), LoadingIndicator (`net.lucode`) |

**How to use:** `rg -n "class InMobiInterstitial" sdk-source/`; follow imports from first-party code into these trees to understand SDK contracts. `resources/app_classes.txt` lists every class across all DEX files (including obfuscated single-letter packages).

> Note: on the build machine, the large decompiled SDK folders are excluded from the local working copy via `git sparse-checkout` to survive a nearly-full disk — **they are fully present on GitHub**. To materialise them locally: `git sparse-checkout disable && git checkout -- sdk-source/`.

---

## 4. `app-assets/` — the shipped bytes

### 4.1 `app-assets/h5/` — the app-authored H5 apps (4 files)

| File | Contents / reuse |
|---|---|
| `design-tokens.css` | **The complete light + dark design-token system** (colors, spacing, radii, type, shadows) shared by both H5 apps — the single best artifact for cloning the visual language |
| `study-set.html` | The bundled Study Set SPA (flashcards, quiz, match, learn modes, progress) |
| `exam-prep.html` | The bundled Exam Prep SPA (practice tests, diagnostics) |
| `mathpix/bundle.js` | The Mathpix OCR/render client embedded in the WebView answer view |

All four are minified/bundled production code; the tokens file is readable and directly reusable as a design reference.

### 4.2 `app-assets/lottie/` — 11 animation sources

| File | Duration / structure | Where it plays |
|---|---|---|
| `solve_loading.json` | ~7 s, 211 layers, ~100 fps | The hero "Solvi is solving" animation |
| `multi_model_verification_light.json` / `_black.json` | ~0.83 s loop | Multi-model cross-checking indicator |
| `finalanswer_loading.json` / `_dark.json` | ~1.75 s strip | Final-answer reveal lead-in |
| `followup_unlock.json` | ~3.68 s | Follow-up question unlock |
| `ask_message_loading.json` | ~1 s | Typed-question processing |
| `start_shining.json` | ~0.5 s burst | Success sparkle |
| `loading.json` | short loop | Generic loading |
| `onboarding.json` | ~4.2 s, 9 layers | Onboarding hero |
| `vip_offer.json` | short | Paywall/VIP offer accent |

Lottie JSONs are directly playable (lottie-web / lottie-android / lottie-ios) — fine tune to a better motion 

### 4.3 `app-assets/character/` — the Solvi mascot (23 files)

Nine images + fourteen videos. See [docs/12-mascot-solvi.md](docs/12-mascot-solvi.md) for the full behavioural inventory.

| File | Role |
|---|---|
| `ic_solvi.webp` | Mascot mark (app iconography/headers) |
| `ic_solvi_text.webp` | "Solvi" wordmark lockup |
| `ic_alert_solvi_success.webp` / `_fail` / `_unsolved` | Push-banner states — every background solve result is "from Solvi" |
| `ic_refresh_solvi.webp` | History retry button ("Solvi retries for you") |
| `solvi_avatar@3x.png` | H5 study-set companion avatar |
| `ic_onboarding_step1.webp`, `ic_onboarding_step2.png` | "Meet Solvi" onboarding hero (step 2 is the character reveal) |
| `onboarding-videos/ob_*.mp4` (14) | Light/dark onboarding clips: snap, aio, aio-writing, ai-tutor, visual-answer, subject-business, subject-medicine |

### 4.4 `app-assets/tflite/` — on-device ML (2 models)

| Model | Size | Role |
|---|---|---|
| `full_page_float16.tflite` | 5.2 MB | Full-page question detector (finds question regions in the photo) |
| `single_float32.tflite` | 10.2 MB | Single-question crop detector (640×640 input, the "snap" crop) |

Load with the TFLite interpreter; inspect tensors with `flatc`/Netron. Useful to study on-device document analysis under tight latency constraints.

### 4.5 Fonts

- `app-assets/fonts-native/` — 8 native fonts (the app's in-APK typefaces).
- `app-assets/h5-fonts/` — 12 H5 typefaces: Inter (4 weights), Poppins (5), Raleway (2), Kanit (1) — the web design system's typography.

### 4.6 `app-assets/h5-images/` — 176 H5 UI images

Organised by feature: `study-set/` (deck covers, creator avatars, mode icons, quiz art), `ep-flashcards/` (result celebration, icons), `ep-quiz/` (explanation bulbs, states), `ep-create-loading/`, `anatomy-practice-covers/`. Includes light/dark twins where the H5 app themes itself. This is the best reference for the illustrated, flat, rounded-corner visual style of the study tools.

### 4.7 `app-assets/bridge/`

- `webkit_message_handlers_shim.js` — the JS shim exposing an iOS-compatible `webkit.messageHandlers` API inside Android WebViews.
- `bridge_demo.html` — a minimal demo page exercising the bridge.

Reusable as a pattern for building a cross-platform JS↔native bridge.

### 4.8 `app-assets/qonversion_android_fallbacks.json`

The subscription product catalogue: Solvely Plus monthly/quarterly/annual, with fallback pricing. Reuse to understand the paywall SKU structure.

---

## 5. `resources/` — decoded resources as text

| File | Contents | Reuse |
|---|---|---|
| `AndroidManifest.decoded.xml` | Full decoded manifest: activities, services, receivers, permissions, deep links, SDK registrations | Attack-surface / feature map; find every screen and integration |
| `strings_en.txt` | **26,949 English string resources** (name → value) | Copy tone of voice, find feature names, resolve `R.string.*` |
| `strings.de/en/ja/pt.tsv` | Locale string tables (tab-separated) | Localisation study; compare copy across markets |
| `strings_first_en.tsv` | First-party strings only (filtered) | Faster search of app-authored copy |
| `app_classes.txt` | Complete class inventory across all DEX files | Find where a class lives before grepping source |
| `top_files.txt` | Largest decompiled files (LOC-ranked) | Jump straight to the most complex code (V9 detail, ViewModels, DAOs) |

The string catalog is a goldmine: onboarding copy, paywall copy, error messages, Solvi greetings (`hi_im_solvi`, `meet_solvi`), study-tool labels, push titles.

---

## 6. `evidence/` — working evidence & methodology

| File | Contents |
|---|---|
| `ANALYSIS-STATE.md` | The live analysis log: APK identity, decompile strategy, coverage notes, open questions |
| `native-ui/_colors.txt` / `_colors_night.txt` | 1,076 color resources, light + night (raw ARSC) |
| `native-ui/_styles.txt` | 1,316 style resources |
| `native-ui/_dimens.txt` | 908 dimension resources (spacing/size evidence) |
| `native-ui/_arrays.txt`, `_bools.txt`, `_integers.txt` | Other typed resource tables |
| `native-ui/_rnames.json` | Full resource-name map (id ↔ name) for every type |

These are the primary evidence behind `docs/07-design-system.md`. Use them when you need an exact token value rather than a summary.

---

## 6b. `features/` — per-feature deep archives

The top-level folders above are the *whole-app* view. `features/` holds **exhaustive, runnable-level reconstructions of one product feature at a time**: the native code, the shipped H5 frontend, the backend contract, the database, the assets, the UI/UX logic and the evidence, all in one place.

| Feature | Folder | Contents |
|---|---|---|
| Whiteboard AI Tutor | `features/whiteboard-ai-tutor/` | native `AppWebActivity`/`AppWebFragment` container + `pocHybridCall` bridge + voice/paywall/images; the production Vue 3 SPA captured from `solvely.ai` (283 chunks, 35 MB) and its `whiteboard-tutor/` character media; the full `/tutor` REST + WebSocket contract; Room v14 `AiTutor` schema; manifest/string/endpoint evidence |

Each feature folder has its own `README.md` written as an agent manual: what the feature is, every entry point, exact URLs and payloads, sequence diagrams, the asset inventory, what is missing and why, and step-by-step reuse instructions.

**Rule for agents:** read the feature README *first* when the task is about that feature; fall back to `docs/` and `decompiled-source/` only when the feature folder points you there. Feature folders are self-contained and can be copied out of this repo as a starting point for a reimplementation.

Start here:

```
features/whiteboard-ai-tutor/README.md          # full feature manual
features/whiteboard-ai-tutor/frontend/README.md # container + H5 walkthrough
features/whiteboard-ai-tutor/backend/api/README.md
features/whiteboard-ai-tutor/backend/database/README.md
features/whiteboard-ai-tutor/evidence/README.md # provenance + limitations
```

---

## 7. Task → where to look (some routing matrix for agents )

| Goal | Start here | Then |
|---|---|---|
| Understand the product end-to-end | `docs/01` → `docs/03` → `docs/04` | `docs/05`, `docs/06` |
| Rebuild the onboarding funnel | `docs/03`, `docs/12` | `panda/ui/welcome/**`, `app-assets/character/*onboarding*`, `app-assets/lottie/onboarding.json` |
| Rebuild the solve screen | `docs/04` | `panda/ui/detail/v9/**`, `panda/viewmodel/**`, `app-assets/lottie/solve_loading.json` |
| Clone the design system | `docs/07` | `app-assets/h5/design-tokens.css`, `evidence/native-ui/*`, `app-assets/fonts-native/`, `app-assets/h5-fonts/` |
| Reproduce the motion | `docs/08` | `app-assets/lottie/`, `panda/ui/**` (MotionLayout/animator usage) |
| Build the study tools | `docs/05` | `app-assets/h5/study-set.html`, `exam-prep.html`, `app-assets/h5-images/`, `panda/ui/studyset/**`, `panda/ui/examprep/**` |
| Model the backend API | `docs/09` | `panda/app/network/**`, `panda/data/repository/**` |
| Understand monetisation | `docs/06` | `app-assets/qonversion_android_fallbacks.json`, `panda/ui/vip/**`, `panda/ui/coins/**` |
| Study the WebView bridge | `docs/02` | `com/mathsolvenow/web/**`, `app-assets/bridge/` |
| Rebuild the Whiteboard AI Tutor | `features/whiteboard-ai-tutor/README.md` | `frontend/native/`, `frontend/h5/live/`, `backend/api/`, `backend/database/` |
| Work with the mascot | `docs/12` | `app-assets/character/**`, `panda/app/service/PushBannerPresenter.java`, string `hi_im_solvi` |
| Audit third-party SDKs | `resources/AndroidManifest.decoded.xml` | `sdk-source/**`, `resources/app_classes.txt` |
| Find a UI component's real styling | `docs/11` | `evidence/native-ui/_styles.txt`, `_dimens.txt` |

---

## 8. Key system facts (condensed)

**Shell & navigation.** Single-activity architecture (`MainActivity`) hosting fragments/tabs (Home, History, Study, Me), with separate activities for camera/OCR (`OcrActivityV9`), detail (`SolveyStreamDetailActivityV9`), onboarding, login, study-set, exam-prep, calculator, WebView (`AppWebActivity`). DataBinding-heavy.

**Startup.** `App` → splash → new onboarding (9 steps) if fresh install → login/guest → main shell. Remote config + A/B gates choose which onboarding/home variant to show.

**Solve pipeline.** Camera → TFLite full-page detector → crop detector (640×640) → Mathpix OCR → `api.justsolvely.com` streaming answer (SSE) → V9 detail screen renders thinking states, steps, tables, charts, videos, annotations; multi-model verification cross-checks; follow-ups unlock after the answer.

**Data.** Room DB v14 (solved-problem history, DAOs, repositories), MMKV for fast prefs, DataStore for settings.

**H5 hybrid.** In-house `web` framework: `AppWebFragment` + `AppWebBridge` expose native capabilities; H5 bundles ship in assets (Study Set, Exam Prep, Mathpix renderer). Design tokens shared as CSS custom properties.

**Monetisation.** Solvely Plus subscriptions via Qonversion (monthly/quarterly/annual fallbacks), coin economy (earn/spend on solves and tools), ad mediation (InMobi, Pangle, Mintegral, Vungle, AppLovin…), free-tier gates, push banners with Solvi states.

**Design.** Light/night themes with distinct tokens (night brand resolves to pink `#FF007A` in some configs vs `#007AFF` light/H5 token — documented divergence), rounded cards, generous spacing, soft shadows, Poppins/Inter type, minimal camera-first UI, motion as feedback (Lottie + MotionLayout).

**Mascot.** "Solvi" — personified solve pipeline: onboarding reveal, personalized greetings, all push banners, history retries, H5 study companion. Icon-first asset system (small webp/png states, dark twins), no speech-bubble UI.

---

## 9. Rebuilding / reuse playbook

If you want to build something **inspired by** this study:

1. **Spec first:** turn `docs/01–06` into your PRD; use `docs/09` for the backend contract and `docs/03` for the flow map.
2. **Design tokens:** port `app-assets/h5/design-tokens.css` (and `evidence/native-ui/_colors*.txt` for the native variants) into your token layer.
3. **Motion:** start from `app-assets/lottie/*.json` as reference timings; re-illustrate rather than copying brand art.
4. **Components:** build from `docs/11` + `docs/07`; use `evidence/native-ui/_styles.txt` / `_dimens.txt` for exact values where useful.
5. **Core loop:** implement camera capture + on-device crop (optionally your own detector) → OCR service → streaming answer UI with explicit thinking states (cite `docs/04` for the state machine).
6. **Study tools:** the H5 SPAs and their image sets show a complete gamified learning UX — reimplement, don't republish.
7. **Bridge:** if mixing native + web, use the `webkit_messageHandlers` shim pattern from `app-assets/bridge/`.
8. **Mascot:** design your own companion; use `docs/12` for the *system* (state-driven small icons, presence in async states, first-person copy).

**Transferable vs proprietary:** architecture patterns, UX flows, state machines, token structures, animation timings and the written analysis are transferable knowledge. The decompiled code, original illustrations, fonts' brand pairing, and Solvely trademarks can be upgraged and fine tuned  to better ones

---

## 10. Reproducibility & methodology

- **APK:** `Solvely.apk`, SHA-256 `60f3f35c…4792a1`, signature verified v2+v3 (Play App Signing).
- **Manifest:** AXML-decoded.
- **Resources:** ARSC parsed for strings (26,949 entries × 18 locales), colors/styles/dimens/arrays/bools/integers dumped raw (`evidence/native-ui/`).
- **DEX:** eight multidex files. First-party code came from `classes6.dex` (4,902 classes); the other seven were decompiled separately into `sdk-source/`.
- **Decompiler:** JADX engine driven through a small API driver (custom `JadxDriver`), one DEX at a time with a 1.4 GB heap to fit a 3.8 GB-RAM machine; output copied into the repo and committed per DEX.
- **Assets:** APK ZIP inventory; Lottie JSON parsed for duration/layer/fps; TFLite tensor shapes inspected; H5 bundles and image trees extracted byte-for-byte.
- **Re-running:** `unzip` the APK, run JADX per DEX (`jadx --single-class` or the API), decode resources with `apkanalyzer`/`aapt2 dump`, re-extract assets with `unzip -j`.

---

## 11. Glossary

- **Panda** — internal codename; also the root package for all app code.
- **V9** — the current generation of the solve-result UI (`ui/detail/v9`, `SolveyStreamDetailActivityV9`).
- **V2** — the previous generation of the detail screen (`SolveyStreamDetailActivityV2`).
- **Solvi** — the mascot/AI companion character.
- **AppWeb** — the native shell that hosts H5 features (study set, exam prep) with a JS bridge.
- **Attempt** — one answer attempt for a question (multi-model verification produces several).
- **Follow-up** — the unlocked chat question after the initial answer.
- **AIO** — "all-in-one" onboarding clip variant; also "AI Tutor" in some copy.
- **Dokit** — in-app debugging toolkit (AB test overrides, H5 dev server, QA screens).

---

## 12. Archive status

- **Docs:** 12 / 12 complete (≈1,300 lines).
- **First-party source:** complete (1,558 files / ~90k lines).
- **SDK source:** one commit per DEX; see `git log --oneline -- sdk-source` for the full batch list.
- **Assets:** H5 bundles, 11 Lottie, 9 mascot images + 14 onboarding videos, 2 TFLite models, 8 native fonts, 12 H5 fonts, 176 H5 images, bridge, catalogue — all committed.
- **Resources & evidence:** manifest, strings (EN + 4 locale TSVs + all-locale catalog), class inventory, raw ARSC dumps.

Everything is on `main`. Each artifact class has its own commit, so you can inspect provenance with `git log --stat -- <path>`.
