# solve-bey — Solvely Android App: Complete Reverse-Engineering Archive

> **A full architectural, feature, UI/UX and motion archive of the Solvely Android app**, reconstructed from the shipped Play Store APK (`Solvely.apk`, v3.0.6 / versionCode 126, build tag `Solvely-v3.0.6-11.27.00.41_release`).

---

## ⚠️ Disclaimer

This repository is an **independent reverse-engineering study** of a publicly distributed APK, produced for educational and architectural-reference purposes only. It is **not affiliated with, endorsed by, or connected to Solvely** or its developers. All trademarks, product names, and original code belong to their respective owners. The decompiled code in [`decompiled-source/`](decompiled-source/) was obtained by decompiling the shipped DEX bytecode with JADX and is included **solely as analysis evidence** — do not redistribute it as your own work or use it to ship derivative products.

---

## What Solvely is

**Solvely** (`com.solvely.photo.math.solver.calculator.ai`) is an **AI photo-based study solver**: you point the camera at homework (math, science, any subject), an on-device neural detector crops each question, cloud OCR transcribes it (Mathpix), and a streaming LLM pipeline produces step-by-step solutions with interactive graphs, tables, explainer videos, and visual annotations — wrapped in a study system (AI Tutor, Study Sets, Flashcards, Quizzes, Exam Prep, Podcasts) with a subscription (Solvely Plus) plus a coin economy.

- **Package**: `com.solvely.photo.math.solver.calculator.ai`
- **Internal codename**: `panda` — all first-party code lives under `com.mathsolvenow.*` (MathSolveNow, Inc.)
- **Tech stack**: Native Android (Kotlin, 8× multidex), ViewBinding/DataBinding, MVVM (custom `libbase` framework), Room v14, MMKV, WebView-H5 hybrid (in-house bridge framework), TFLite on-device ML, ~25 third-party SDKs
- **Size**: 133 MB APK, minSdk 26, targetSdk 36
- **Locales**: ~18 (EN, ES, PT, FR, DE, TR, ID, JA, KO, VI, TL, HI, BN, TH, RU, IT, ZH…)

---

## Repository map

| Path | Contents |
|---|---|
| [`docs/`](docs/) | **The analysis** — feature, flow, UI/UX, animation and API documentation, all cited to decompiled classes |
| [`decompiled-source/com/mathsolvenow/`](decompiled-source/) | Complete decompiled first-party source: `panda/ui` (713 files), `panda/app`, `panda/data`, `panda/viewmodel`, `web` (in-house WebView framework), `libbase`, `libbaseimpl` — 1,558 files, ~90k lines |
| [`app-assets/h5/`](app-assets/h5/) | App-authored H5 code: `design-tokens.css` (full light+dark token system), `exam-prep.html` + `study-set.html` (bundled H5 apps), `mathpix/bundle.js` |
| [`app-assets/lottie/`](app-assets/lottie/) | All 11 Lottie animation source JSONs |
| [`app-assets/bridge/`](app-assets/bridge/) | JS bridge shim + demo page (iOS-compatible `webkit.messageHandlers` contract) |
| [`app-assets/character/`](app-assets/character/) | **Every "Solvi" mascot asset** — mascot mark, wordmark, 3 push-banner states, History retry, H5 deck avatar, "Meet Solvi" onboarding hero |
| [`app-assets/tflite/`](app-assets/tflite/) | The two on-device TFLite models (`full_page_float16` question detector, `single_float32` crop detector) |
| [`app-assets/fonts-native/`](app-assets/fonts-native/) + [`h5-fonts/`](app-assets/h5-fonts/) | Native font set + the H5 typefaces (Inter, Poppins, Raleway, Kanit) |
| [`app-assets/h5-images/`](app-assets/h5-images/) | All 176 H5 UI images: study-set art, flashcard, quiz and celebration illustrations |
| [`app-assets/qonversion_android_fallbacks.json`](app-assets/qonversion_android_fallbacks.json) | Subscription product catalog (Solvely Plus monthly/quarterly/annual) |
| [`resources/`](resources/) | Decoded AndroidManifest.xml, full string-resource catalog (26,949 entries), class inventory |
| [`sdk-source/`](sdk-source/) | Decompiled **third-party SDK** bytecode from the remaining 7 DEX files (AndroidX, Firebase, ExoPlayer, InMobi, AppLovin, Pangle, JPush, Mintegral…) — one directory per DEX, kept for completeness |
| [`evidence/`](evidence/) | Analysis working state & methodology |

## Documentation index

1. [App identity, signing & tech stack](docs/01-app-identity.md)
2. [Architecture & startup](docs/02-architecture.md)
3. [Entry, onboarding, login & navigation flows](docs/03-navigation-flows.md)
4. [Camera → OCR → Solve pipeline & answer UI](docs/04-solve-pipeline.md)
5. [Study tools: Study Sets, Exam Prep, Calculator, AI Tutor](docs/05-study-tools.md)
6. [Monetization: subscriptions, coins, ads, push](docs/06-monetization.md)
7. [Native design system: themes, color, type, components](docs/07-design-system.md)
8. [Animation & motion catalog](docs/08-animations.md)
9. [API reference (`api.justsolvely.com`)](docs/09-api-reference.md)
10. [UI/UX design philosophy](docs/10-ux-philosophy.md)
11. [Component library](docs/11-component-library.md)
12. [**"Solvi" — the mascot character, complete study**](docs/12-mascot-solvi.md) — every asset, behavioral appearance, animation tie-in and design logic

## Methodology

- **Decompilation**: JADX (bundled engine of the REA toolchain) on all 8 DEX files — app-owned code in `classes6.dex` (4,902 classes) and third-party SDK code in the other seven (archived under `sdk-source/`)
- **Manifest**: AXML-decoded (androguard)
- **Resources**: ARSC string tables extracted (26,949 entries × 18 locales)
- **Assets**: APK ZIP inventory + direct analysis (Lottie JSON metadata, TFLite tensor shapes, H5 bundles)
- **Identity**: APK Signature Scheme v2+v3 verified (Play App Signing, RSA-4096, SHA-512 digests match)
- Every claim in `docs/` cites the decompiled class or extracted asset it came from.
