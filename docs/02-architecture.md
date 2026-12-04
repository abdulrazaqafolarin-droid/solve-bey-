# 02 — Architecture & Startup

## Application class (`App.kt` → `app/App.java`, 588 lines)

`App extends Application implements ViewModelStoreOwner, LifecycleObserver`. Holds app-scoped singletons:

```java
public static AppResolveDetailViewModelV2 appResolveDetailViewModelV2;  // shared solve-detail VM
public static AppResolveDetailViewModelV3 solveVMV3;                    // V3 solve VM
public static FlutterMethodViewModel flutterMethodViewModel;            // legacy diamond/user/push VM
public static AppViewModel appViewModelInstance;                        // global app events
public static ActivityTracker e;                                        // foreground activity tracking
public static ViewModelStore mAppViewModelStore;                        // app-level VM store
```

> *Observed in `decompiled-source/com/mathsolvenow/panda/app/App.java`*

The pattern of **app-owned static ViewModels** lets any screen observe the current solve state (e.g., a solve completing while the user is on another tab).

## Startup pipeline (Alpha scheduler)

`App.onCreate` builds an **Alibaba Alpha** `Project` — a DAG of init tasks (observed imports):

| Task | Responsibility |
|---|---|
| `CrashParamsTask` | Installs in-house **Bugtags** crash reporter with device/AB params |
| `LoginTask` | Restores session, guest login fallback, Qonversion user IDs |
| `BillingTask` | Play Billing + Qonversion SDK init, entitlement pre-fetch |
| `ADMobTask` | AdMob + partner ad SDK warm-up (Pangle, Mintegral, InMobi, FAN) |
| `JPushTask` | JPush/FCM registration, token upload (`user/pushToken/v1.0`) |
| `OtherSdkInitTask` | MMKV, UMP consent, DoKit kits (debug builds) |

Alpha reports per-task timing via `OnGetMonitorRecordCallback` — startup performance is actively monitored. `TimeMonitorUtil` tracks key screen launch times.

Support systems initialized: **MMKV** (KV storage), **LanguageUtils** (in-app locale override), **AppearanceManager** (dark mode), **LoadSir** (loading/empty/error states: `LoadingCallback`, `EmptyCallback`, `ErrorCallback`), `AppWebSessions` (WebView session pool), `FirebaseConfigManager` (Remote Config).

## State & data architecture

- **MVVM**: `BaseViewModel` (libbase) + LiveData/Flow; cross-screen events via **LiveEventBus** (`com.jeremyliao.liveeventbus`)
- **Room v14** (`data/AppDatabase.java`):

```java
@Database(entities = {SolvedProblem.class, AiTutor.class, ProblemConversation.class,
                      ProblemMessage.class, AnswerAttemptEntity.class},
          version = 14)
```

  - `SolvedProblem` — one solved question: `answer`, `api_version` (migrated to `'v10'`), `image_path`, `picture_key`, `question_text`, `stream_content`, `graph_desc`, `is_graph`, `is_code_graph`, `html_images/html_video_url/html_video_cover_url` (+`*_status`), `multi_photo_count/local_paths/image_urls`, `question_id`, `request_id`, `question_tag`, `question_render_protocol`, `auto_rotate_degrees`
  - `ProblemConversation` / `ProblemMessage` (+`ProblemMsgType`, `ProblemMsgCommand`) — follow-up chat threads per problem
  - `AnswerAttemptEntity` / `AttemptKey` — practice attempts
  - `AiTutor` — tutor sessions
  - DAOs are Room-compiled (`SolvedProblemDao_Impl` 3,729 lines — heavy query surface: history, recents, summaries)

- **MMKV** for lightweight prefs (AB flags, UI state, onboarding completion)
- **Repositories** bridge DAO + network (`RecentLearningRepository`, `LocalRecentLearningCache`)

## Network stack (`libbase/network` + `panda/app/network`)

- Retrofit + OkHttp, `CoroutineCallAdapterFactory`, unified `ExceptionHandle`
- Hosts: **prod** `https://api.justsolvely.com`, **gray** `api-gray-android…`, **test** `api-test-android…`, alt `a-api…`; **flashcards** `https://flashcards-api.solvely.ai/`; **STT token** proxy on Google Cloud Run (`solvely-web-stt-server-android-*.us-west1.run.app`); Firebase project **`solvely-a3b82`** (Auth, Functions `us-central1-solvely-a3b82.cloudfunctions.net`, dynamic links `solvely.page.link`)
- Image upload = presigned URL flow: `v10/question/buildPreUploadUrl` → direct `PUT` to storage (observed in `AppResolveDetailViewModelV2$uploadOnePresigned$2`)
- DNS resilience: `dns.google/resolve` + `1.1.1.1/dns-query` fallback + `pro.ip-api.com` geo lookup (region routing)

## In-house WebView framework (`com.mathsolvenow.web`, ~40 classes)

A complete, layered web container — unusual sophistication for a solver app:

| Layer | Classes | Role |
|---|---|---|
| **engine** | `WebEngine`, `SystemWebEngine`, `WebEngineClient/ChromeClient/Settings/Capabilities/Requirements/Observer/DownloadListener` | Abstracts WebView; standardized settings & capabilities |
| **bridge** | `BridgeRuntime`, `CapabilityRegistry`, `BridgeScheduler`, `BridgeResult`, `BridgeCancellation`, `BridgeReadiness` | **Capability-scoped JS bridge** — pages only reach declared native capabilities; request/response + streaming + cancellation semantics |
| **page** | `WebPageContainer`, `WebPageSupervisor`, `WebPageState`, `WebPageMonitoring`, `RenderHealthSession`, `DocumentMessageGate`, `MessageBridgeMounter`, `BridgeMounter`, `RemotePageProtocol`, `WebSurfaceProbe` | Page lifecycle supervision, **render-health watchdogs** (detect blank/frozen render), message gating, remote-page protocol |
| **network** | `NativeResourceProxy`, `NativeResourceRequest/Response`, `NativeNetworkConfig` | Serves local assets through `WebViewAssetLoader` domain `appassets.androidplatform.net` (H5 apps + `study-set-print/document.html` print pipeline + `study-material/`) |
| **enhance/business** | business hooks | Feature-specific extensions |

**JS bridge contract** (iOS-compatible, SOL-536): H5 calls `window.webkit.messageHandlers.<Handler>.postMessage(msg)`; Android injects `webkit_message_handlers_shim.js` which forwards JSON to the injected Java object. Native replies via `evaluateJavascript` into `window.__nativeBridgeResolvers.<Handler>(message)`. Message kinds: `nativeOperationRequest` (requestId), legacy `nativeCall` (id), **stream chunks** (`message.stream && !message.done` → accumulate), fire-and-forget actions. Reference: `app-assets/bridge/`.

## The "Flutter" naming fossil

`FlutterMethodViewModel` (523 lines) is legacy naming: it manages **diamond (coin) balance**, user info, JPush/FCM token upload, and diamond-consumption rules over the old bridge — predating the current H5 framework. `assets/flutter_tex` (26 MB) is the **flutter_tex math-rendering web runtime** vendored into the Android app for TeX rendering inside WebViews (`TeXViewV4`).

## Debug tooling (DoKit)

`panda/dokit/`: `ABTestChangeKit` + `RemoteABTestChangeActivity` (flip experiments), `H5DevServerKit`/`H5DevServerActivity` (point H5 at a dev server), `AdMobCheckKit`, `CXbidDebugKit` (ad bidding), `NetChangeKit` (env switch), `StudyFoundationKit`, `StudySetQaKit`, `AppWebContainerKit`.
