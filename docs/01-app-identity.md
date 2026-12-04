# 01 — App Identity, Signing & Tech Stack

## Identity

| Field | Value | Source |
|---|---|---|
| Display name | **Solvely** | Manifest `application@label`; ARSC |
| Package | `com.solvely.photo.math.solver.calculator.ai` | Manifest |
| versionName / Code | **3.0.6 / 126** | Manifest |
| Build tag | `Solvely-v3.0.6-11.27.00.41_release` | Kotlin `@Metadata` of `FlutterMethodViewModel.kt` |
| First-party namespace | `com.mathsolvenow.*` (product codename **panda**) | All decompiled classes |
| APK SHA-256 | `60f3f35c92d1e96beb7e795e54721a29064285dac9e32e3e00341851544792a1` | REA `inspect_artifact` |
| APK size | 132,960,652 bytes (133 MB), 2,661 ZIP entries | REA inventory |
| Distribution | **Google Play** (Play App Signing; `com.android.vending.derived.apk.id = 3`, `splits.required = true`) | Manifest meta-data |

## Signing (REA `inspect-apk-signature`, evidence `ev_c963c85e…`)

- **Scheme v2 ✓ and v3 ✓ present** (no v1 JAR signing)
- Signer cert: `CN=Android, OU=Android, O=Google Inc., C=US/California/Mountain View` — the **Play App Signing** release cert; serial `7933046C408A29D1B457EC4711E3177841E281D6`; valid 2023-10-18 → 2053-10-18; RSA
- Cert SHA-256 fingerprint: `1cd2f91842be8c8702db1117aa0ee3980ea1843723588f5ee61120c7c7111360`
- v2 digest: SHA-512, `matches_apk: true` → the file is intact, unmodified after signing
- Source stamp cert present (`stamp-cert-sha256`)

## Platform envelope

- **minSdk 26 (Android 8.0) · targetSdk 36 (Android 16)** — `uses-sdk`
- **8 multidex DEX files** (66 MB bytecode total); app code concentrated in `classes6.dex` (4,902 classes incl. SDKs bundled there; 4,665 first-party classes)
- **No native `.so` libraries** — pure managed code; **not Flutter, not React Native** (REA `identify-flutter-build` N/A; no `libflutter.so`, no `index.android.bundle`)
- Baseline Profiles shipped (`assets/dexopt/baseline.prof[m]`) for startup acceleration
- App declared components: **109 activities · 22 services · 20 receivers · 16 providers**; launcher `com.mathsolvenow.panda.ui.welcome.WelcomeActivity`; Application class `com.mathsolvenow.panda.app.App`

## Permissions (24 declared)

`CAMERA`, `RECORD_AUDIO`, `POST_NOTIFICATIONS`, `INTERNET`, `ACCESS_NETWORK_STATE`, `ACCESS_WIFI_STATE`, `VIBRATE`, `WAKE_LOCK`, `FOREGROUND_SERVICE`, `READ/WRITE_EXTERNAL_STORAGE`, `READ_PHONE_STATE`, `READ_BASIC_PHONE_STATE`, `BILLING`, `CHECK_LICENSE` (Play licensing), `AD_ID` + `ACCESS_ADSERVICES_*` (Privacy Sandbox: topics/attribution/ad_id), install-referrer, GSF, C2DM (FCM), JPush custom permission, Amazon Privacy Pass attestation.

## First-party module map (decompiled-source/com/mathsolvenow/)

| Module | Files | Role |
|---|---|---|
| `panda/ui` | **713** | All screens: `detail/v9` (153), `studyset` (67), `detail` (60), `appweb` (51), `examprep` (48), `view` (47 custom views), `main/home` (35), `main/aitutor` (24), `login/qr` (24), `welcome/onboarding` (23), `dialog` (22), `ocr/v9` (18), `multiphoto` (17), `welcome` (14), `vip` (14), `ask` (13), `login` (12), `main/scan` (11), `main` (10), `calculator` (21 incl. backend/widgets/keyboard), `main/history` (9), `main/me` (5), `feedback` (2), `coins` (2), `gift` (1) |
| `panda/app` | 249 | Application, init tasks, services (JPush/FCM), managers (Qonversion sync), network (`ApiService`), speech (Azure STT), analytics, util (TeXView, ABTest, AppearanceManager) |
| `panda/data` | 96 | Room DB v14 (DAOs + entities), repositories, bean models |
| `panda/viewmodel` | 45 | Shared VMs: `AppResolveDetailViewModelV2/V3`, `QSViewModel` (Qonversion billing), `AppWebViewModel`, `FlutterMethodViewModel` (legacy diamond/user/push bridge) |
| `panda/config` | 16 | Firebase Remote Config managers |
| `panda/dokit` | 20 | DoKit debug kits (AB-test switcher, H5 dev server, ad checkers) |
| `web` | ~40 | **In-house WebView framework**: bridge, engine, enhance, network, page |
| `libbase` / `libbaseimpl` | 122 / 83 | MVVM base classes, network stack, LoadSir callbacks, widgets |
| `ai.solvely.bugtags` | 20 | In-house crash reporting ("Bugtags") |

## Third-party SDK census (from manifest components + properties files + code refs)

| Domain | SDKs |
|---|---|
| Analytics/Attribution | Firebase Analytics, **Adjust** (`adjust*.js` configs), Facebook/Meta SDK (app events) |
| Push | **JPush/Aurora** (appkey `3ff744b2cff8de17f93ebebc`) + Firebase FCM; JPush OEM receivers (Asus) |
| Ads | **AdMob/GAdMob**, **Pangle/ByteDance 7.8.5.9**, **Mintegral (mbridge)**, **Meta Audience Network**, **InMobi**, IAB **OMID** viewability, user-messaging-platform (UMP consent) |
| Billing | **Play Billing 8.1.0** + **Qonversion** (`api-eu.qonversion.io`) |
| Speech | **Microsoft Cognitive Services Speech** (content provider; STT token proxy on Cloud Run) |
| Auth | Firebase Auth (email-link, google, facebook, qr) |
| Infra | OkHttp3, Retrofit, Picasso, Glide (via OpenImage), Coroutines/LiveData, LiveEventBus, MMKV (Tencent), Alpha (Alibaba init scheduler), DoKit (Didi), LoadSir, BRVAH (recycler adapter), RoundedImageView |
| Media | ExoPlayer (via mbridge playercommon), ijk-style players in ads SDKs |

## Security posture (observed)

- Cleartext traffic policy via `networkSecurityConfig` resource (`@7F160007`) — resolved in design docs
- API hosts: production `api.justsolvely.com`; gray/canary `api-gray-android.justsolvely.com`; test `api-test-android.justsolvely.com`; `a-api.justsolvely.com` (alt); DoKit NetChangeKit can switch environments at runtime (debug only)
- In-house crash reporter `ai.solvely.bugtags` posts to own backend; crash params enriched by `CrashParamsTask`
