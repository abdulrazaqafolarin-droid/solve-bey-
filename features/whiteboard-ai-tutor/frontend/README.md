# Frontend — Whiteboard Tutor

Two layers, both archived:

1. `native/` — the Android WebView container that hosts the SPA (Java, decompiled with JADX).
2. `h5/live/` — the production Vue 3 SPA captured from `https://solvely.ai` on 2026-12-10.

---

## 1. Native container

### Launch path

```
NewHomeFragment (ViewNewHomeTutorBinding)
  → HomeEntryContinuation(Entry.TUTOR)
  → StudyAccessGate("remote_tutor")
  → AppWebActivity.start(context, AppWebDestination.TUTOR)
  → AppWebFragment(destination=TUTOR)
```

### Files

| Path | Notes |
|---|---|
| `native/AppWebActivity.java` | host, `destination`/`url`/`entry` extras, back dispatch |
| `native/AppWebFragment.java` | WebView lifecycle, bridge, voice, images, paywall, saves, back |
| `native/AppWebBridge.java` | method registry + validation + script generation |
| `native/AppWebPayload.java` | `__SOLVELY_APP_DATA__` |
| `native/AppWebUrls.java` | origins, query params, trusted URL checks |
| `native/AppWebDestination.java` | route enum including `TUTOR` |
| `native/AppWebViewModel.java` | commands and state |
| `native/TutorVoiceViewModel.java` | Azure STT + WAV fallback |
| `native/TutorNativeBridge.java` | injected back/payment scripts |
| `native/TutorBackRequest.java`, `native/TutorPaymentReturn.java` | correlation objects |
| `native/AppWebSessions.java` | cookies/WebStorage per uid |
| `native/AppHomePrefetcher.java` | `/home/app-home-prefetch.html` warmup |
| `native/web-engine/**` | `com.mathsolvenow.web` engine |
| `native/viewmodel/`, `native/paywall/`, `native/speech/`, `native/databinding/` | supporting code |

### WebView configuration

```java
new WebEngineSettings(
    AppConstantInfo.INSTANCE.isDebug(),
    /* javaScriptEnabled: default true */,
    /* domStorageEnabled: default true */,
    destination != AppWebDestination.TUTOR,  // mediaRequiresGesture
    /* cacheMode */,
    /* blockNetworkLoads */,
    ContextCompat.getColor(context, 0x7F0B0B29)
);
```

TUTOR gets `mediaRequiresGesture=false` so avatar videos and TTS autoplay. Everything is origin-scoped to `https://solvely.ai`; the bridge is only mounted for that origin.

### `__SOLVELY_APP_DATA__`

Built before page load. Fields the SPA actually reads:

| Field | Tutor value |
|---|---|
| `env` | `android-webview` |
| `platform` | `android` |
| `container` | `tutor` |
| `bridgeProtocolVersion` | `1` |
| `nativeFileSaveAvailable` | `true` |
| `uid` | current uid |
| `pointParams` | attribution map |
| `nativePaymentEnabled` | `true` |
| `presentationMode` | `page` or `tab` |
| `topInsetOwner` | `native` |
| `uiTheme` | `light` / `dark` |
| `uiLanguage` | BCP-47 |
| `safeAreaInsets.top` | px |
| `tabBarOverlap` | px |
| `nativeKeyboard` | bool |
| `isVisible` | bool |
| `tutorEntry` | `{source, questionId, entryId}` |
| `nativeTutorHistoryAvailable` | bool |

### Bridge

Method table in `../resources/bridge-contract.md`. Envelope and validation rules in `../README.md` §5.

Back behaviour: H5 gets `solvely:back`, must answer `resolveTutorBack({requestId, handled})` within 500 ms; otherwise native pops.

### Voice

`TutorVoiceViewModel`:

* token: `GET {stt-base}/api/v1/stt-token`, `x-api-key: BuildConfig.SPEECH_API_KEY`
* prod: `https://solvely-web-stt-server-android-824859577044.us-west1.run.app/`
* gray: `https://solvely-web-stt-server-android-490675215294.us-west1.run.app/`
* fallback: WAV → `POST {PURCHASE_INFO_API_URL}/solveNowServer/tutor/stt`
  `{"audioBase64":"…","mimeType":"audio/wav"}`
* 25 s timeout, 256 KiB response cap, error codes in `../README.md` §8

---

## 2. H5 SPA

### What was captured

| Item | Size |
|---|---|
| `h5/live/page.html` | 24 KB |
| `h5/live/assets/*.js|*.css` | 35 MB, 283 chunks |
| `h5/live/whiteboard-tutor/**` | 12 MB (videos, posters, icons, language CSS) |

`urls.txt` = initial modulepreload graph; `wb-assets.txt` = whiteboard media; `wb-video-urls.txt` = skipped preview MP4s.

### Entry graph

```
page.html
 └── assets/main-9gHkrpfY.js            (boot)
     └── assets/index-DTAEcBGX.js       (1.7 MB shared app)
         └── assets/tutor-entry-*.js    (route glue)
             └── assets/WhiteboardTutorHost-B8icN2BZ.js
                 └── assets/AgentTutorSession-CLlqTzE0.js   (1.9 MB core)
                     ├── client-DN2VaTGT.js                 (TutorApiClient)
                     ├── index-B9bMQFa_.js                  (WebSocket session)
                     ├── board-capture-*.js
                     ├── material-upload-*.js
                     ├── topic-preparation-*.js
                     ├── pdf-*.js / html-to-image / html2canvas
                     └── locale chunks (30 languages)
```

### API + WS

```js
VITE_BASE_URL      = "https://api-web.solvely.ai"
TUTOR_API_URL      = "https://api-web.solvely.ai/tutor"
TUTOR_WS_URL       = "wss://api-web.solvely.ai/tutor/ws/tutor/<sessionId>"
```

Full REST list in `../backend/api/README.md`; WS messages in `../README.md` §6.4.

Auth: `buildV9Headers()` + Firebase token refresh + `x-solvely-device-id` (`solvelyWebUid`).

### Characters

* `senior` (default): `solvely-tutor-avatar*.mp4` (speaking/thinking/idle)
* `fox`: `fox/{speaking,thinking,idle,rage,normal-to-rage}.webm`
* state machine and reduced-motion handling in `../README.md` §6.5
* posters are base64 WebP data URIs inside `AgentTutorSession`

### Design tokens

`assets/design-tokens-B4GepSm9.css` and the two app CSS bundles are the source of truth for spacing, color, radius and typography. Semantic palette: `#2F80ED` blue, `#D96C64` coral, `#38B993` mint.

### What is minified

All H5 files are production Vite output: no source maps, no `.vue` files. Use the export names at the bottom of each chunk and the module graph above to navigate. `AgentTutorSession` is the main board/session engine; `WhiteboardTutorHost` is the page shell.
