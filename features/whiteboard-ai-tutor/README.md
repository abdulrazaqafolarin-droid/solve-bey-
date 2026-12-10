# Whiteboard AI Tutor — complete feature archive

Solvely Android **v3.0.6 (126)** · package `com.solvely.photo.math.solver.calculator.ai` · codename `panda` · SHA-256 `60f3f35c92d1e96beb7e795e54721a29064285dac9e32e3e00341851544792a1`

This folder reconstructs **everything** needed to understand, reuse, or rebuild the "Whiteboard Tutor" feature:

| Layer | What is archived | Where |
|---|---|---|
| Native Android container | Activity, Fragment, WebView engine, bridge, payload, sessions, prefetch, voice, image picker, paywall, back handling | `frontend/native/` |
| Shipped H5 frontend | The production Vue 3 SPA shell + the full lazy-loaded tutor module graph, character videos, posters, icons, language CSS, design tokens | `frontend/h5/live/` |
| Backend contracts | Native REST + streaming endpoints, H5 Tutor REST + WebSocket protocol, speech token + STT fallback, upload/CDN | `backend/api/README.md`, `backend/api/acl/` (gate code) |
| Database | Room v14 `AiTutor` entity/DAO/generated SQL, migration 13→14, `AppDatabase` | `backend/database/` |
| Resources | Manifest excerpt, English strings, endpoint tables, bridge contract | `resources/` |
| Evidence | REA package + class-search evidence, decompilation hashes, limitations | `evidence/` |

> Everything in this folder except `frontend/h5/live/` was decompiled from the APK with JADX (the same engine REA wraps). The H5 code is not inside the APK — it is fetched at runtime from `https://solvely.ai`. The copy here was captured from production on 2026-12-10. See `evidence/README.md` for provenance and the one failed REA step.

---

## 1. There are two different "AI Tutor" surfaces

Do not confuse them — they share branding and icons but not code.

| | **Whiteboard Tutor** (this feature) | **Native AI Tutor chat** |
|---|---|---|
| Type | Remote H5/Vue SPA inside a native WebView | 100% native Android screen |
| Entry | Home card `new_home_tutor` | Bottom tab index 2 / `HomeHistoryChatActivity` |
| Native route | `AppWebDestination.TUTOR` → `AppWebActivity` | `panda/ui/main/aitutor/` |
| Backend | `https://api-web.solvely.ai/tutor/...` + WebSocket | `https://a-api.justsolvely.com/solveNowServer/question/AITutor/v1.2` + `v1.3` stream |
| Local DB | none (server-side sessions) | Room `AiTutor` table (v14) |
| Status | The "whiteboard" product, subscription/limit gated inside the SPA | Legacy chat, also still shipped |

Both are archived here because the user asked for the "Whiteboard AI Tutor" feature and both are reachable from the same home/onboarding surfaces.

---

## 2. Entry points and gating

### 2.1 Home card

`panda/ui/main/home/NewHomeFragment.java` inflates `ViewNewHomeTutorBinding`:

```java
public final class ViewNewHomeTutorBinding implements ViewBinding {
    public final ShapeFrameLayout a;   // root card
    public final FrameLayout artwork;  // Solvi/fox artwork
    public final LinearLayout copy;    // title + subtitle
}
```

Strings (`resources/strings-tutor-en.tsv`):

| key | English |
|---|---|
| `new_home_tutor` | **Whiteboard Tutor** |
| `new_home_tutor_subtitle` | **Your AI tutor talks, draws,** … |
| `aitutor` | AI Tutor (activity title) |
| `ob_onboarding_title` | Meet Your 1:1 Whiteboard Tutor |

The card does not open immediately. It constructs a `HomeEntryContinuation` and defers until login/uid restoration finishes (`NewHomeFragment.java:1054`):

```java
new HomeEntryContinuation(
    Entry.TUTOR,
    new AnonymousClass4(this)   // "openGrantedEntry(Entry)"
)
```

`openGrantedEntry` (`NewHomeFragment.g0`) dispatches by enum:

```java
case 1:
    AppWebActivity.Companion.start$default(
        AppWebActivity.INSTANCE, requireContext(),
        AppWebDestination.TUTOR, null, null, 12, null);
```

### 2.2 Gate key `remote_tutor`

`AppWebDestination.TUTOR` is declared as:

```java
TUTOR = new AppWebDestination(
    "TUTOR", 3,
    "home/app/whiteboard-tutor",   // path
    R.string.aitutor,              // title
    "remote_tutor",                // gateKey
    false,                         // isWriting
    "",                            // defaultEntry
    false,                         // requiresSubscription
    true                           // injectsAppData
);
```

`requiresSubscription=false` means the native gate is **login only** (Firebase auth/uid restoration through `StudyAccessGate`). It is not a VIP gate. The SPA itself asks for payment when the daily free limit is hit.

`StudyAccessGate` (archived in `backend/api/acl/`) resolves the `remote_tutor` key, opens `LoginActivity` when unauthenticated, and only calls the success continuation when the account/uid is ready.

### 2.3 Onboarding

The first-run onboarding includes a dedicated whiteboard tutor page:

* title `ob_onboarding_title` = "Meet Your 1:1 Whiteboard Tutor"
* videos `ob_aitutor_ob_dark.mp4` / `ob_aitutor_ob_light.mp4` (see `app-assets/character/onboarding-videos/`)
* uses the same Solvi mascot assets as the rest of onboarding (`docs/12-mascot-solvi.md`)

### 2.4 Manifest

`resources/AndroidManifest-excerpt.xml`:

```xml
<uses-permission android:name="android.permission.CAMERA"/>
<uses-permission android:name="android.permission.RECORD_AUDIO"/>
<uses-permission android:name="android.permission.POST_NOTIFICATIONS"/>

<activity
    android:name="com.mathsolvenow.panda.ui.appweb.AppWebActivity"
    android:exported="false"
    android:screenOrientation="1"
    android:configChanges="0x00000FB0"
    android:windowSoftInputMode="0x00000010"
    android:theme="@7F14007C"/>
```

Portrait-only, not exported, `adjustResize` (the SPA draws under the status bar and consumes `safeAreaInsets`), config changes handled in-process so the WebView is not recreated on rotation/keyboard.

`CAMERA` + `RECORD_AUDIO` power `takeTutorPhoto` / `pickTutorImages` and `tutorVoice`.

---

## 3. URL construction and `__SOLVELY_APP_DATA__`

### 3.1 Route URL

`AppWebUrls`:

```java
public static final String H5_ORIGIN_PROD = "https://solvely.ai";
public static final String H5_ORIGIN_DEV  = "https://dev.solvely.ai";
public static final String APP_CONTAINER_PARAM    = "app_container";
public static final String APP_PRESENTATION_PARAM = "app_presentation";
public static final String TRUSTED_SITE = "solvely.ai";
```

`AppWebFragment` builds:

```
https://solvely.ai/home/app/whiteboard-tutor
  ?app_container=android_app
  &app_presentation=page          (or tab when embedded)
  &app_bootstrap=1
```

* `destination.getContainer()` returns `"tutor"` for `TUTOR`.
* `destination.getPath()` is `home/app/whiteboard-tutor`.
* In gray/debug builds the origin is `https://dev.solvely.ai`; native REST host is `https://api-gray-android.justsolvely.com` (gray) / `https://api-test-android.justsolvely.com` (test) instead of the production `https://a-api.justsolvely.com`.

### 3.2 Injected global

Before the page loads, native injects `window.__SOLVELY_APP_DATA__` via `AppWebPayload.build(Input)`:

```json
{
  "env": "android_webview",
  "platform": "android",
  "container": "tutor",
  "bridgeProtocolVersion": 1,
  "nativeFileSaveAvailable": true,
  "uid": "<session uid>",
  "pointParams": { "...": "..." },
  "nativePaymentEnabled": true,
  "presentationMode": "page",
  "topInsetOwner": "native",
  "uiTheme": "light",
  "uiLanguage": "en",
  "safeAreaInsets": { "top": 24 },
  "tabBarOverlap": 0,
  "nativeKeyboard": false,
  "isVisible": true,
  "tutorEntry": { "source": "tutor_home", "questionId": "", "entryId": "" },
  "nativeTutorHistoryAvailable": true
}
```

Field notes (verified against the shipped JS reader `appWebviewContext-Cr30DWzM.js`):

* `env` must be `android-webview` for the H5 bridge to bind.
* `container` is `tutor`; `presentationMode` ∈ `tab | page`.
* `nativeFileSaveAvailable` is true for tutor (PDF export can call native save).
* `tutorEntry.source` ∈ `tutor_home | scan | solver`.
* `pointParams` carries attribution (`app_container`, `x-solvely-app-version`, experiment params); the bridge drops `authorization`, `cookie`, `writing_*` keys.
* `uiTheme`/`uiLanguage`/`safeAreaInsets`/`tabBarOverlap` drive the H5 layout (see §6.6).

---

## 4. Native container architecture

```
NewHomeFragment / MainActivity / deeplink
        │
        ▼
AppWebActivity  (portrait, exported=false)
        │  Intent extras: destination, url?, entry?
        ▼
AppWebFragment
        ├── AppWebViewModel        (state, destination, uid, commands)
        ├── WebPageContainer       (com.mathsolvenow.web engine)
        │     ├── WebEngine        (WebView + settings + clients)
        │     ├── MessageBridgeMounter(origin=solvely.ai, channel="pocHybridCall")
        │     ├── RemotePageProtocol (JS injection / eval)
        │     └── AppWebRenderHealth (render monitoring)
        ├── AppWebBridge           (JS→native method table + validation)
        ├── TutorVoiceViewModel    (STT/TTS)
        ├── AppWebPendingSave      (staged file/image saves)
        ├── AppWebSessions         (cookies + WebStorage, sign-out wipe)
        └── AppHomePrefetcher      (prefetch /home/app-home-prefetch.html)
```

Key files (full source in `frontend/native/`):

| File | Role |
|---|---|
| `AppWebActivity.java` | host activity, args, back dispatcher |
| `AppWebFragment.java` | 2,577 lines: WebView creation, bridge wiring, voice, images, paywall, saves |
| `AppWebBridge.java` | 1,846 lines: method registry, validation, script generation |
| `AppWebPayload.java` | `__SOLVELY_APP_DATA__` builder |
| `AppWebUrls.java` | origin/params/trusted URL checks |
| `AppWebDestination.java` | enum of routes: mini-games, humanizer, detector, **tutor**, link |
| `AppWebViewModel.java` | commands (`OpenTutorPaywall`, `TutorVoice`, `PickTutorImages`, `SaveImage`, `ResolveTutorBack`, …) |
| `TutorVoiceViewModel.java` | Azure STT + WAV fallback |
| `TutorNativeBridge.java` | injected back/payment scripts |
| `TutorBackRequest.java` / `TutorPaymentReturn.java` | in-flight back/payment correlation |
| `AppHomePrefetcher.java` | warms the H5 shell before the user taps |
| `web-engine/**` | `com.mathsolvenow.web` engine used by all H5 screens |

### 4.1 WebView settings

`AppWebFragment.createWebView()`:

```java
new WebEngineSettings(
    AppConstantInfo.INSTANCE.isDebug(),   // debuggingEnabled
    /* JS, DOM storage: Kotlin defaults (enabled) */,
    destination != AppWebDestination.TUTOR, // mediaRequiresGesture
    /* cacheMode default */,
    /* blockNetworkLoads default */,
    ContextCompat.getColor(requireContext(), 0x7F0B0B29)
);
```

The important tutor-specific bit: **`mediaRequiresGesture = false` for TUTOR**, so the avatar videos and TTS audio can autoplay. Writing tools keep the gesture requirement.

### 4.2 Sessions and sign-out

`AppWebSessions` keeps a `CookieManager` + `WebStorage` for `https://solvely.ai` and exposes `currentUid()`. On sign-out it flushes cookies and clears WebStorage so the next account does not inherit the previous tutor session. `AppWebFragment` also observes account/membership changes and refreshes the page.

### 4.3 Prefetch

`AppHomePrefetcher` preloads:

```
https://solvely.ai/home/app-home-prefetch.html
```

writes a small status flag, and uses the result to decide whether the tutor route can open instantly. The prefetch is best-effort; failure only costs first-paint time.

### 4.4 Render health

`AppWebRenderHealth.monitoring(container, origin, callback)` watches first paint / main-frame failure. On failure `AppWebFragment.mainFrameFailed` blocks tutor image completion and shows the retry UI.

---

## 5. JS ↔ native bridge (the exact contract)

Channel: **`pocHybridCall`** (mounted only for `https://solvely.ai`). Protocol version **1**.

### 5.1 Envelope

JS → native (Android):

```json
{
  "channel": "pocHybridCall",
  "method": "openPaywall",
  "params": { "source": "tutor_pdf_export" },
  "requestId": "native-m8x1-3",
  "documentNonce": "0123456789abcdef0123456789abcdef"
}
```

* `documentNonce` must be 32 lowercase hex chars; native rejects the whole document otherwise.
* `requestId` must match `^[A-Za-z0-9_.:-]{1,128}$` and be unique while in flight.
* No `requestId` = fire-and-forget.
* Max raw payload: `max(13981016, 13981080) + 8192` bytes.
* In-flight queue: 64; overflow → `QUEUE_FULL`.
* JS-side timeout: 60 s (`appWebviewContext`), native call sites use 3–600 s depending on method.

Native → JS responses arrive on channel `nativeResponse`:

```json
{ "channel": "nativeResponse", "requestId": "...", "result": { "success": true, "data": {...} } }
{ "channel": "nativeResponse", "requestId": "...", "result": { "success": false, "error": { "code": "TIMEOUT", "message": "TIMEOUT" } } }
```

Native → JS requests use `AppWebBridge.nativeRequestScript(requestId, method, params)`; JS answers with `window.__solvelyNativeResolve(requestId, result)`.

Open-window requests use channel `openWindow` with a validated `https?://` URL.

### 5.2 Native methods

| Method | Params | Native handling | Response |
|---|---|---|---|
| `openPaywall` | `{source}`; `source ∈ {tutor_daily_free_limit, tutor_pdf_export}` (empty/missing = generic) | `Message.TutorPaywall(source)` → `AppWebFragment.A0` → `VipBuyMoreAIActivity.startForTutor(...)`; one in-flight `TutorPaymentReturn` | payment result via `solvely:paywall-result`; `dismissed` if activity fails |
| `tutorVoice` | `{id, type}`; `type ∈ {startRecording, stopRecording, cancelRecording}` | permission → `TutorVoiceViewModel` → Azure STT or WAV fallback | `{text}` / `{error, errorCode, status, stage}` |
| `pickTutorImages` | `{id, maxCount?}` | photo picker, multi-select, `Message.PickTutorImages` | `{id, images:[{base64, mimeType, width, height}]}` |
| `takeTutorPhoto` | `{id}` | camera capture + rotate/confirm dialog (`tutor_photo_confirm`, `tutor_photo_rotate`) | same image envelope |
| `resolveTutorBack` | `{requestId, handled}` | H5 acknowledges the native back event; native pops only on `handled=false` (500 ms timeout) | — |
| `saveFile` | `{fileName, mimeType, base64}` | validates name/mime/size (≤10 MiB), SAF `ACTION_CREATE_DOCUMENT` | `{saved:true, uri}` |
| `saveImage` | `{base64, filename}` | MediaStore image save | `{saved:true}` |
| `openExternalUrl` | `{url}` | trusted `https?` only, Custom Tabs / browser | — |
| `copyText` | `{text}` | clipboard | — |
| `close` | — | `AppWebActivity.finish()` | — |
| `goBack` | — | `finishAfterTransition()` | — |
| `closeTutor` | — | finish + optional navigation callback | — |
| `authExpired` | — | clears session and relaunches login | — |
| `pageReady` | — | hides native loading, records first content | — |
| `bridgeReady` | `{protocolVersion}` | marks bridge live, sends pending commands | — |
| `markExperimentReported` | `{experiment}` | analytics dedupe | — |

`openPaywall` source mapping (JS side): `tutor_pdf_download` is normalized to `tutor_pdf_export`.

### 5.3 Back handling (H5 owns the gesture)

Native back does **not** immediately pop. `AppWebFragment` calls `AppWebBridge.nativeRequestScript(newRequestId, "solvely:back", {})`:

1. H5 listens on `window.addEventListener("solvely:back")`.
2. It calls `resolveTutorBack({requestId, handled})` after running its own router/layer logic.
3. Native waits **500 ms**; if no answer or `handled=false`, it pops the fragment.
4. `AppWebFragment` also calls the injected `TutorNativeBridge.backScript(requestId)` for pages that do not use the context module.

This makes in-page lesson/board/dialog navigation win over activity exit.

### 5.4 Payment return

`TutorPaymentReturn(requestId, source, uid, destination, startedAt)` is stored while the paywall is open. On `onActivityResult`:

* result → H5 event `solvely:paywall-result` with `{source, result ∈ purchased | dismissed | failed}`
* membership is refreshed (`refreshMembership`) before the event
* `openPaywall` is guarded: a second call while `tutorPayment != null` returns silently

### 5.5 Injected scripts

`TutorNativeBridge`:

```java
public final String backScript(String requestId)        // dispatches solvely:back
public final String paymentScript(String requestId, String source, String result)
```

`AppWebBridge.nativeRequestScript(...)` wraps a `window.__solvelyNativeRequest` call with the nonce and a timeout; `replyScript(...)` resolves the JS promise.

---

## 6. H5 frontend (the real Whiteboard Tutor)

Captured from production into `frontend/h5/live/`:

* `page.html` — the server-rendered shell (23,996 B, ad-onboarding redirect, modulepreload graph)
* `assets/` — 283 JS/CSS chunks (35 MB) reachable from the tutor route, including the 1.9 MB `AgentTutorSession` core and `WhiteboardTutorHost`
* `whiteboard-tutor/` — character videos, posters, icons, language CSS, lesson-preview posters (12 MB)
* `urls.txt`, `wb-assets.txt`, `wb-video-urls.txt` — capture manifests

### 6.1 Framework and boot

* Vue 3 (`vue-DzQHIzwz.js`), Vite module graph, Pinia-style stores, vue-i18n.
* Route key `whiteboard-tutor` maps to `whiteboardTutor`; the host chunk is `WhiteboardTutorHost-B8icN2BZ.js`.
* `WhiteboardTutorHost` mounts `AgentTutorSession-CLlqTzE0.js` (board, chat, voice, PDF, topics).
* The shell checks `app_container` / `__SOLVELY_APP_DATA__`; when `env=android-webview` it registers the bridge, sends `bridgeReady`, and waits for `app-data-ready` before mounting authenticated UI.

### 6.2 API client (exact)

`client-DN2VaTGT.js` exports `TutorApiClient`:

```js
baseUrl = VITE_TUTOR_API_URL || `${VITE_BASE_URL}/tutor`
VITE_BASE_URL = "https://api-web.solvely.ai"   // inlined at build
=> https://api-web.solvely.ai/tutor
```

Every request:

* `cache: "no-store"`
* auth headers from `buildV9Headers()` + `fetchWithAuthRefresh` (Firebase/`solvelyWebT` token)
* `x-solvely-device-id` = `solvelyWebUid` (or uid from injected app data)
* optional `x-solvely-request-id`
* quota detection (`integration-BTw5jqXf.js`) turns 402/quota into `onQuotaExceeded`

Local storage keys: `solvelyWebT` (token), `solvelyWebUid` (uid).

### 6.3 REST surface

All paths are relative to `https://api-web.solvely.ai/tutor`:

| Method | Path | Purpose |
|---|---|---|
| POST | `/api/sessions` | create session (`question_id` / `ep_id`, `lesson_languages`, `X-Lesson-Draft`) |
| POST | `/api/sessions/start` | start with materials (`files`, `session_id`, `lesson_languages`) |
| GET | `/lookup?questionId=…` / `?deckId=…` / `?epId=…` | find session for a source |
| GET | `/entry-resources?questionId=…` | files attached to an entry |
| GET | `/api/sessions/{id}` | session snapshot |
| GET | `/api/sessions/{id}/diagnostics` | ZIP diagnostics (feature-flagged) |
| POST | `/api/sessions/{id}/lesson-setup/plan` | lesson plan |
| POST | `/api/sessions/{id}/lesson-setup/reply` | lesson setup answer |
| POST | `/api/sessions/{id}/topics/{topic}/cover-illustration` | topic art |
| POST | `/api/sessions/{id}/materials/{material}/topics/retry` | retry topic extraction |
| GET/POST | `/api/sessions/{id}/mock-exam` | read/create mock exam |
| POST | `/api/sessions/{id}/mock-exam/actions` | mock-exam action |
| GET | `/api/sessions?limit=&offset=` | history |
| GET | `/api/sessions/{id}/messages` | chat history |
| PATCH | `/api/sessions/{id}` | title (`title`, `title_source`) |
| POST | `/api/sessions/{id}/board/turn-context` | board turn context (`question`, `turn_id`) |
| POST | `/api/logs` | client playback/telemetry |
| POST | `/api/sessions/{id}/pages/{page}/detect` | detect illustrations on a page |
| POST | `/api/sessions/{id}/board/images` | create board image |
| DELETE | `/api/sessions/{id}/board/{object}` | delete board object (`X-Operation-ID`) |
| POST | `/api/sessions/{id}/material-preparations?retry=1` | NDJSON material preparation |
| DELETE | `/api/sessions/{id}/material-preparations/{id}` | drop prepared material |
| POST | `/api/materials` | upload material (JSON file descriptors) |
| POST | `/api/sessions/{id}/materials` | append materials (`source_visible`, `X-Operation-ID`) |
| GET | `/api/sessions/{id}/assets/{asset}` | asset proxy |
| GET | `/api/sessions/{id}/interactive-lessons/{id}` | interactive lesson |
| POST | `/api/sessions/{id}/pdf-exports` | PDF export |
| POST | `/api/pdf-footer` | PDF footer |
| POST | `/api/shares/actions`, `/api/shares/summary` | share sheet |
| POST | `/api/lesson-intent` | classify lesson intent |
| GET | `/tutor/usage` | quota/usage (native paywall trigger) |

### 6.4 WebSocket protocol

`index-B9bMQFa_.js` + `material-upload-B2fO_mk1.js`:

```js
wsUrl = `${tutorBase}/ws/tutor/${encodeURIComponent(sessionId)}`
        + `?device_id=${uid}`
        + `&x-solvely-platform=android`
```

So production:

```
wss://api-web.solvely.ai/tutor/ws/tutor/<sessionId>?device_id=<uid>&x-solvely-platform=android
```

On open the client sends:

```json
{"type":"set_voice","enabled":true}
{"type":"set_tutor_character","character":"senior"}   // or "fox"
{"type":"send_context"}
```

It then heartbeats, receives JSON stream events, and acknowledges applied chunks:

```json
{"type":"stream_applied_ack","session_id":"…","segment_id":"…","chunk_sequence":N,
 "checksum":"…","client_received_at_ms":…,"client_received_perf_ms":…}
```

Ack state is persisted in `localStorage["interactive-tutor-stream-ack-v1"]`, capped at 64 entries, with exponential-ish retry timers (8 / 15 s constants) and first-event/first-text bookkeeping. Reconnect re-sends context and resumes from the ack cursor.

### 6.5 Characters, avatars, motion

Two selectable tutor characters (persisted in localStorage; default `senior`):

| Character | State | Asset |
|---|---|---|
| `senior` (default) | speaking | `/whiteboard-tutor/solvely-tutor-avatar.mp4` (207 KB) |
| | thinking | `/whiteboard-tutor/solvely-tutor-avatar-thinking.mp4` (50 KB) |
| | idle | `/whiteboard-tutor/solvely-tutor-avatar-idle.mp4` (59 KB) |
| | transparent idle | `/whiteboard-tutor/solvely-tutor-avatar-idle-transparent.webm` (465 KB) + `.webp` poster |
| `fox` | speaking | `/whiteboard-tutor/fox/speaking.webm` (1.8 MB) |
| | thinking | `/whiteboard-tutor/fox/thinking.webm` (1.2 MB) |
| | idle | `/whiteboard-tutor/fox/idle.webm` (1.5 MB) |
| | rage | `/whiteboard-tutor/fox/rage.webm` (1.7 MB) |
| | transition | `/whiteboard-tutor/fox/normal-to-rage.webm` (2.2 MB) |

Behaviour:

* state = explicit `motion` || speaking ? `speaking` : thinking ? `thinking` : `idle`
* `prefers-reduced-motion: reduce` is honoured (`hk` media query): videos pause and posters are shown
* posters for the senior character are embedded as base64 WebP data URIs in `AgentTutorSession` (keeps first paint instant)
* UI copy: `tutor_character_options`, `tutor_character_senior`, `tutor_character_fox`, descriptions "Calm, clear, and encouraging." / "A little chaos. A lot of character."
* the fox `rage` state is a deliberate product joke, triggered by repeated wrong answers / frustration detection

### 6.6 Adaptive shell behaviour

`appWebviewContext-Cr30DWzM.js` implements:

* safe-area CSS variable `--app-safe-area-top` from `safeAreaInsets.top` / query / `env(safe-area-inset-top)`
* theme observer (`solvely:theme-change`) and visibility observer (`solvely:visibility-change`, `solvely:tutor-visibility`)
* tab-bar overlap (`solvely:tab-bar-change`)
* keyboard height/duration (`solvely:keyboard-change`)
* page-ready (`notifyAppWebviewPageReady`), auth-expired (`authExpired`), payment result
* native file save (10 MiB limit, filename/mime validation)
* native image save, share sheet, clipboard, external URL

### 6.7 Other H5 modules shipped for the tutor

`lesson-*`, `topic-preparation`, `material-upload`/`material-config`, `board-capture`, `html-to-image`/`html2canvas`, `pdf`, `native-voice`, `telemetry`, `postPaymentAccess`, `useAppToast`, `LessonLanguageSettings`, `MedicalModelAttribution`, plus the locale chunks (30 languages, 150–800 KB each) reachable from the tutor route.

### 6.8 Design tokens

`assets/design-tokens-B4GepSm9.css` (64 KB) + `index-uNDvQiml.css` / `main-CwJoKGfO.css` are archived verbatim. The tutor uses the same blue/coral/mint semantic palette (`#2F80ED`, `#D96C64`, `#38B993`) and the shared Solvely type scale.

---

## 7. Native AI Tutor chat (second surface)

### 7.1 Screen

* `panda/ui/main/aitutor/` — `AiTutorFragment`, `AiTutorViewModel`, adapter, input bar.
* Reachable from `MainActivity` tab index 2 and `HomeHistoryChatActivity`.
* Uses `FragmentAiTutorBinding` (archived).

### 7.2 Request body (`AiTutorViewModel.f`)

```json
{
  "deviceId": "<uid>",
  "sessionId": "<session>",
  "dialogueText": "<user text>",
  "askTime": 1699999999999,
  "pushToken": "<JPush registration id>",
  "system": "Android",
  "experimental": { "<ABTest params>": "..." }
}
```

`Content-Type: application/json; charset=utf-8`, bearer auth via `V9HeaderInterceptor`, plus `x-solvely-device-id` / `deviceId`.

### 7.3 Endpoints

| Method | URL | Notes |
|---|---|---|
| POST | `https://a-api.justsolvely.com/solveNowServer/question/AITutor/v1.2` | non-streaming answer |
| POST | `https://a-api.justsolvely.com/solveNowServer/question/AITutorStatus/v1.0` | returns `List<AiTutor>` (pending answers / status sync) |
| POST | `https://a-api.justsolvely.com/solveNowServer/question/AITutor/v1.3` | streaming (`SolveStreamHelper.CHAT_QUESTION_URL`) |

Stream lines are parsed as `StreamResponseDataV2`:

```java
StreamResponseDataV2 data = GsonUtils.fromJson(line, StreamResponseDataV2.class);
if (!data.isSuccess()) { /* statusCode + data.message */ }
StreamDataInfoV2 info = data.getData();   // text deltas, done flag, emoji, ...
```

Handlers accumulate deltas into the current `AiTutor` row, persist on completion, and mark `nativeStatus`/`requestStatus`.

### 7.4 Persistence

Room v14, table `AiTutor`:

```sql
CREATE TABLE IF NOT EXISTS `AiTutor` (
  `messageType`   INTEGER NOT NULL,
  `askTime`       INTEGER NOT NULL,
  `requestStatus` INTEGER NOT NULL,
  `nativeStatus`  INTEGER NOT NULL,
  `title`         TEXT    NOT NULL,
  `dialogueText`  TEXT    NOT NULL,
  `answer`        TEXT    NOT NULL,
  `emoji`         TEXT    NOT NULL,
  `responseTime`  INTEGER NOT NULL,
  `requestTime`   INTEGER NOT NULL,
  PRIMARY KEY(`askTime`, `messageType`)
);
```

DAO (`AiTutorDao`):

| Method | SQL |
|---|---|
| `insert` (`@Insert(onConflict = REPLACE)`) | `INSERT OR REPLACE INTO AiTutor (...) VALUES (...)` |
| `findAiTutor(askTime, messageType)` | `SELECT * FROM AiTutor WHERE messageType = ? and askTime = ?` |
| `findPendingAnswers()` | `SELECT * FROM AiTutor WHERE messageType = 2 and nativeStatus = 0` |
| `getAllAiTutors()` | `SELECT * FROM AiTutor ORDER BY askTime` |
| `observeData()` | `LiveData<List<AiTutor>> SELECT * FROM AiTutor order by askTime` |

`messageType=2` = assistant answer; `nativeStatus=0` = not yet rendered/synced. `AiTutorRepository` wraps the DAO and is the single write point for stream completion and push-sync.

Migration 13→14 is unrelated to `AiTutor` (adds `html_video_*` / `html_image_*` columns to `SolvedProblem`), but it is archived for completeness.

Push: `JPushReceiver`/`JPushService` (manifest excerpt) route custom messages; tutor pushes use `CustomMessageType` and call `AITutorStatus/v1.0` to reconcile answers that arrived while the app was dead.

---

## 8. Voice pipeline (native, shared by H5 tutor)

`AppWebFragment.f0(Message.TutorVoice)`:

1. `startRecording` → check `RECORD_AUDIO`; request if needed.
2. `TutorVoiceViewModel.prepare()` fetches an Azure token in parallel:
   * `SpeechTokenManager` → `GET {stt-base}/api/v1/stt-token`, header `x-api-key = BuildConfig.SPEECH_API_KEY`
   * prod base `https://solvely-web-stt-server-android-824859577044.us-west1.run.app/`
   * gray/debug base `https://solvely-web-stt-server-android-490675215294.us-west1.run.app/`
   * response `{token, region, expiresAt}`; refreshed when expiring soon
3. `SpeechRecognizer` with `LanguageUtil.getSpeechLocale()`, partial results streamed to H5.
4. `stopRecording` → final text, or fallback:
   * record 16 kHz mono WAV locally (`SpeechFallbackRecording`)
   * `POST {PURCHASE_INFO_API_URL}/solveNowServer/tutor/stt`
   * headers: `Authorization: Bearer <token>`, `x-solvely-device-id`, `deviceId`
   * body `{"audioBase64":"<base64>","mimeType":"audio/wav"}`
   * 25 s call timeout, response capped at 256 KiB (262145 probe), JSON `{text}` parsed by `TutorSttResponse`
5. Errors are surfaced as `{error, errorCode, status, stage}`; codes include `audio_capture_failed`, `stt_timeout`, `stt_empty_response`, `stt_response_too_large`, `stt_invalid_response`, `recorder_start_failed`.
6. `cancelRecording` → stop + discard; `interrupt()` on page close.

TTS is requested by the SPA (`set_voice` over WS / `native-voice` chunk); native only owns capture + transcription.

---

## 9. Images, files, PDF

* `pickTutorImages`: Android photo picker (multiple), downscaled to base64 JPEG/PNG, returned with `id` correlation. `AppWebFragment.I(List<Uri>)` completes the staged `TutorImageRequest` if `generation` still matches and the main frame has not failed.
* `takeTutorPhoto`: camera intent → rotate/confirm bottom sheet (`tutor_photo_rotate`, `tutor_photo_confirm`) → same envelope.
* `saveImage`: MediaStore, returns `{saved:true}`.
* `saveFile`: SAF create-document; enforces 10 MiB, 128-char filename, no leading dot, no `/\<>:"|?*`, no control chars, mime pattern `^[a-z0-9!#$%&'*+.^_`{|}~-]+/[a-z0-9!#$%&'*+.^_`{|}~-]+$`.
* PDF export: H5 builds the PDF (`pdf-R77UoRIv.js`, `html2canvas`), optionally uploads it (`/api/sessions/{id}/pdf-exports`), then calls `saveFile`. The paywall source `tutor_pdf_export` is raised before export when the free quota is exhausted.
* Board snapshots: `board-capture-1ci1jiBX.js` + `html-to-image` produce PNG/WebP for share/save.

---

## 10. End-to-end flows

### 10.1 Open from home

```mermaid
sequenceDiagram
  participant U as User
  participant H as NewHomeFragment
  participant G as StudyAccessGate
  participant A as AppWebActivity
  participant W as WebView (solvely.ai)
  participant B as AppWebBridge
  U->>H: tap "Whiteboard Tutor"
  H->>G: launch(remote_tutor)
  G-->>H: granted(TUTOR) after login/uid ready
  H->>A: start(destination=TUTOR)
  A->>W: load /home/app/whiteboard-tutor?app_container=android_app&app_presentation=page&app_bootstrap=1
  Note over A,W: inject __SOLVELY_APP_DATA__ before load
  W->>B: bridgeReady {protocolVersion:1}
  W->>B: pageReady
  B-->>W: pending commands (theme, safe area, visibility)
```

### 10.2 Voice turn

```mermaid
sequenceDiagram
  participant W as H5
  participant F as AppWebFragment
  participant V as TutorVoiceViewModel
  participant S as Azure STT / Solvely STT
  W->>F: tutorVoice {id, type:startRecording}
  F->>V: start + token prepare
  V-->>W: partial text events
  W->>F: tutorVoice {id, type:stopRecording}
  V->>S: recognize (Azure) OR POST /solveNowServer/tutor/stt (WAV)
  S-->>V: text
  V-->>W: {text}
```

### 10.3 Paywall

```mermaid
sequenceDiagram
  participant W as H5
  participant F as AppWebFragment
  participant P as VipBuyMoreAIActivity
  W->>F: openPaywall {source:tutor_daily_free_limit}
  F->>F: guard tutorPayment == null
  F->>P: startForTutor(paywallFrom)
  P-->>F: onActivityResult
  F->>F: refreshMembership()
  F-->>W: solvely:paywall-result {source, result}
```

### 10.4 Chat streaming

```mermaid
sequenceDiagram
  participant UI as AiTutorFragment
  participant VM as AiTutorViewModel
  participant API as a-api.justsolvely.com
  UI->>VM: send(text)
  VM->>API: POST /AITutor/v1.3 (NDJSON)
  loop each line
    API-->>VM: StreamResponseDataV2
    VM->>VM: append delta, persist AiTutor
  end
  VM-->>UI: final answer + emoji
```

---

## 11. Assets inventory (character + UI)

`frontend/h5/live/whiteboard-tutor/`:

```
app-home/tutor-header-avatar.png
fox/idle.webm  speaking.webm  thinking.webm  rage.webm  normal-to-rage.webm
solvely-tutor-avatar.mp4  solvely-tutor-avatar-thinking.mp4
solvely-tutor-avatar-idle.mp4  solvely-tutor-avatar-idle-transparent.webm/.webp
icons/topic-play.svg  topic-pause.svg  topic-completed-check.svg
icons/topic-selection/{close,search}.svg
lesson-previews/*.webp  (posters)
sharing/cards/fallback-v4.webp
solvely-feedback-tutor.webp  solvely-feedback-tutor-hd.webp
solvely-trustpilot-tutor-side.webp
fonts/languages/*.css  (ar, base, bn, he, ja, ko, my, ta, th, zh)
pdf-footer-wordmark.svg
```

Native mascot assets remain in the repo root: `app-assets/character/` (9 images, 14 onboarding videos) and `docs/12-mascot-solvi.md`.

---

## 12. Database

See `backend/database/README.md` for the full schema, DAO, migration and generated Room implementation. Summary:

* `AppDatabase` version **14**
* entities: `SolvedProblem`, `AiTutor`, `ProblemConversation`, `ProblemMessage`, `AnswerAttemptEntity`
* `AiTutor` composite key `(askTime, messageType)`
* streaming writes are upserts; pending answers are recovered on cold start via `findPendingAnswers()` and `AITutorStatus/v1.0`

---

## 13. Limitations / what is not here

1. **The H5 source is minified production JavaScript, not original source.** There are no `.vue`/`.ts` files. Read it through the module graph in `frontend/h5/live/assets/`; `AgentTutorSession-CLlqTzE0.js` and `WhiteboardTutorHost-B8icN2BZ.js` are the entry points.
2. **Tutor media previews (5 MP4s, 34 MB) were not downloaded** to keep the archive pushable. URLs are recorded in `frontend/h5/live/wb-video-urls.txt`; the posters are included.
3. **Language font binaries (woff2) were not downloaded** (CJK fonts are large). The CSS files that reference them are included; fetch the woff2 from the same `/whiteboard-tutor/fonts/languages/` path if needed.
4. **REA method-level evidence failed with `ENOSPC`** on the 3.8 GB / nearly-full analysis machine. Package- and class-level REA evidence succeeded; all source in this folder came from JADX decompilation of the same APK. See `evidence/README.md`.
5. **No live authenticated API capture.** The production SPA redirects unauthenticated users; the REST/WS contract above was read from the shipped JS, not from a logged-in session.
6. **The native AI Tutor chat is a separate legacy surface** and may not be shown on every account/experiment.

---

## 14. Reuse guide

### Rebuild the native container only
1. Copy `frontend/native/` into `com.mathsolvenow.panda.ui.appweb` (+ `com.mathsolvenow.web` engine).
2. Keep `AppWebDestination`, `AppWebPayload`, `AppWebUrls`, `AppWebBridge`, `AppWebViewModel`, `AppWebActivity`, `AppWebFragment`.
3. Keep `TutorVoiceViewModel`, `SpeechTokenManager`, `SpeechApiService` if voice is wanted.
4. Add the activity + `CAMERA`/`RECORD_AUDIO` to the manifest.
5. Point `H5_ORIGIN_PROD` / `VITE_BASE_URL` at your own hosts.

### Reuse the H5 tutor
1. Serve `frontend/h5/live/page.html` + `assets/` + `whiteboard-tutor/` from your CDN.
2. Implement the `/tutor` REST + WS contract (`backend/api/README.md`).
3. Provide the injected `__SOLVELY_APP_DATA__` and the `pocHybridCall` bridge (see §5).
4. If you do not need native features, delete the bridge calls; the SPA degrades to web mode.

### Reuse the character
* The senior/fox avatars are plain `<video>` loops; drop them into any UI.
* State machine: `speaking | thinking | idle | rage`.
* Respect `prefers-reduced-motion` and show the poster instead.
* Keep the fox transition (`normal-to-rage`) for the rage gag.

### Reuse the database layer
* Copy `backend/database/` (`AiTutor`, `AiTutorDao`, `AiTutorRepository`, `AppDatabase`).
* Keep the composite key; streaming deltas upsert on `(askTime, messageType)`.

---

## 15. File map

```
features/whiteboard-ai-tutor/
├── README.md                     ← this file
├── frontend/
│   ├── README.md                 ← container + H5 walkthrough
│   ├── native/                   ← decompiled Java (container, bridge, voice, paywall, engine)
│   └── h5/live/                  ← production SPA shell + tutor module graph + character assets
├── backend/
│   ├── api/README.md             ← every endpoint, header, payload
│   ├── api/acl/                  ← StudyAccessGate / DenyReason
│   └── database/                 ← Room v14 schema, DAO, generated impl, migration
├── resources/
│   ├── AndroidManifest-excerpt.xml
│   ├── strings-tutor-en.tsv
│   ├── endpoints.tsv
│   └── bridge-contract.md
└── evidence/
    ├── README.md
    ├── rea-package.json / -summary.json
    └── rea-search-tutor.json
```
