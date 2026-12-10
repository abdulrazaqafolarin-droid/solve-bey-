# Backend contracts — Whiteboard Tutor

Three independent backends are involved. They are **not** the same host:

| Backend | Host (prod) | Host (gray/test) | Used by |
|---|---|---|---|
| H5 Tutor service | `https://api-web.solvely.ai` | build-time override (`VITE_TUTOR_API_URL`) | Whiteboard Tutor SPA (REST + WS) |
| Native Solvely API | `https://a-api.justsolvely.com` | `https://api-gray-android.justsolvely.com` (gray) / `https://api-test-android.justsolvely.com` (test) | AI Tutor chat, question APIs |
| Purchase/media API | `https://api.justsolvely.com` | `https://api-gray-ios.justsolvely.com` (gray) | STT fallback, membership, uploads |

`AppUrlConfig` (prod):

```java
BASE_API_URL           = "https://a-api.justsolvely.com";
PURCHASE_INFO_API_URL  = "https://api.justsolvely.com";
FLASHCARDS_API_URL     = "https://flashcards-api.solvely.ai/";
```

`NetworkApi` builds Retrofit/OkHttp against `BASE_API_URL`; `SolveStreamHelper` prefixes `CHAT_QUESTION_URL` with the same base.

---

## 1. H5 Tutor REST API

Base: `https://api-web.solvely.ai/tutor`

### 1.1 Headers

| Header | Value |
|---|---|
| `authorization` | `Bearer <solvelyWebT>` (omitted for anonymous material prep only) |
| `x-solvely-device-id` | `solvelyWebUid` / injected `uid` |
| `x-solvely-request-id` | optional client request id (safe retries) |
| `x-solvely-platform` | `android` (WS also) |
| `content-type` | `application/json` (JSON endpoints) |
| `accept` | `application/x-ndjson` (material preparation) |
| `X-Lesson-Draft` | `true` for drafts |
| `X-Operation-ID` | idempotency for board/material ops |

Auth is refreshed by `fetchWithAuthRefresh`; quota responses are converted to `onQuotaExceeded` and normally end in `openPaywall`.

### 1.2 Sessions

| Method | Path | Body / query | Response |
|---|---|---|---|
| POST | `/api/sessions` | `{question_id}` or `{ep_id}`, `lesson_languages?` | `{session_id, ...}` |
| POST | `/api/sessions/start` | `{session_id, files:[{url,filename}], lesson_languages?}` | `{session_id, ...}` |
| GET | `/lookup` | `questionId` or `deckId` or `epId` | session or 404 |
| GET | `/entry-resources` | `questionId` / `epId` | `{data:{files:[...]}}` |
| GET | `/api/sessions/{id}` | — | full session (`board_objects`, `messages`, …) |
| GET | `/api/sessions` | `limit`, `offset` | history list |
| PATCH | `/api/sessions/{id}` | `{title, title_source}` | updated |
| GET | `/api/sessions/{id}/messages` | — | message array |
| GET | `/api/sessions/{id}/diagnostics` | — | ZIP (feature-flagged) |

### 1.3 Lesson / topics / exam

| Method | Path | Body |
|---|---|---|
| POST | `/api/lesson-intent` | lesson intent payload |
| POST | `/api/sessions/{id}/lesson-setup/plan` | plan request |
| POST | `/api/sessions/{id}/lesson-setup/reply` | setup answer |
| POST | `/api/sessions/{id}/topics/{topic}/cover-illustration` | — |
| POST | `/api/sessions/{id}/materials/{material}/topics/retry` | — |
| GET | `/api/sessions/{id}/mock-exam` | — |
| POST | `/api/sessions/{id}/mock-exam` | — |
| POST | `/api/sessions/{id}/mock-exam/actions` | exam action |
| GET | `/api/sessions/{id}/interactive-lessons/{lesson}` | — |

### 1.4 Board / images

| Method | Path | Body |
|---|---|---|
| POST | `/api/sessions/{id}/board/turn-context` | `{question, turn_id}` |
| POST | `/api/sessions/{id}/pages/{page}/detect` | — |
| POST | `/api/sessions/{id}/board/images` | `{operation_id, source_page_id, ...}` |
| DELETE | `/api/sessions/{id}/board/{object}` | `X-Operation-ID` |

### 1.5 Materials / uploads

| Method | Path | Notes |
|---|---|---|
| POST | `/api/materials` | `{files:[{url,filename}], ...}` |
| POST | `/api/sessions/{id}/materials` | `{files, source_visible}`, `X-Operation-ID` |
| POST | `/api/sessions/{id}/material-preparations?retry=1` | NDJSON progress stream |
| DELETE | `/api/sessions/{id}/material-preparations/{prep}` | — |

Upload flow (client `material-upload-B2fO_mk1.js`):

1. `getUploadurl` / `getGuestFileUploadurl` (shared app bundle) with `{deviceId, files:[{fileName, contentMD5}]}`.
2. `PUT` the bytes to the returned URL (`Content-MD5`), or to `/s3-upload/...` for S3 presigns.
3. Use the returned CDN URL (`https://img.justsolvely.com/...`) in `/api/materials`.
4. Client-side compression via `h5ImageCompress` for images; PDFs split into images if needed.

### 1.6 Export / share / telemetry

| Method | Path | Notes |
|---|---|---|
| POST | `/api/sessions/{id}/pdf-exports` | register export |
| POST | `/api/pdf-footer` | footer metadata |
| POST | `/api/shares/actions` | share action |
| POST | `/api/shares/summary` | share summary |
| POST | `/api/logs` | `{type, level, session_id, ts, detail, context}`, `keepalive` |
| GET | `/api/sessions/{id}/assets/{asset}` | asset proxy |
| GET | `/tutor/lookup` | alternate lookup |
| GET | `/tutor/usage` | quota / free-limit state |

---

## 2. H5 Tutor WebSocket

```
wss://api-web.solvely.ai/tutor/ws/tutor/{sessionId}?device_id={uid}&x-solvely-platform=android
```

Built by `material-upload-B2fO_mk1.js`:

```js
const base = VITE_TUTOR_API_URL || `${VITE_BASE_URL}/tutor`;
const wsUrl = `${base.replace(/\/$/,'').replace(/^http/,'ws')}/ws/tutor/${encodeURIComponent(sessionId)}`;
```

### 2.1 Client → server (confirmed)

| Message | When | Payload |
|---|---|---|
| `set_voice` | on open | `{type, enabled}` |
| `set_tutor_character` | on open | `{type, character:"senior"\|"fox"}` |
| `send_context` | on open / reconnect | `{type}` |
| `stream_applied_ack` | after applying a segment | `{type, session_id, segment_id, chunk_sequence, checksum, client_received_at_ms, client_received_perf_ms}` |
| heartbeat ping | every ~15 s | transport-level |

### 2.2 Server → client

JSON events. The client keys on `type` and applies board/chat deltas. Stream segments carry:

```json
{
  "stream_segment_id": "…",
  "chunk_sequence": 12,
  "chunk_checksum": "…",
  "…": "board / text payload"
}
```

Ack state is persisted (`interactive-tutor-stream-ack-v1`), max 64 receipts, flush debounce 100 ms, first-event/first-text metrics. Reconnect resumes from the last acked `(segment_id, chunk_sequence)`.

### 2.3 Resilience

* `createSocket` injectable for tests
* heartbeat watchdog with max-gap tracking
* intentional close vs network close
* pagehide closes; pageshow reconnects (if persisted)
* auth failure → `authExpired` bridge call

---

## 3. Native AI Tutor chat

Base: `BASE_API_URL` (`https://a-api.justsolvely.com` prod).

### 3.1 Endpoints

| Method | Path | Notes |
|---|---|---|
| POST | `/solveNowServer/question/AITutor/v1.2` | non-streaming answer |
| POST | `/solveNowServer/question/AITutorStatus/v1.0` | `List<AiTutor>` status sync |
| POST | `/solveNowServer/question/AITutor/v1.3` | streaming (NDJSON lines) |

`SolveStreamHelper`:

```java
public static final String CHAT_QUESTION_URL = "/solveNowServer/question/AITutor/v1.3";
```

### 3.2 Headers

* `Authorization: Bearer <token>` via `V9HeaderInterceptor`
* `x-solvely-device-id`, `deviceId`
* `Content-Type: application/json; charset=utf-8`
* Firebase Performance attaches to the OkHttp client

### 3.3 Request body (`AiTutorViewModel.f`)

```json
{
  "deviceId": "…",
  "sessionId": "…",
  "dialogueText": "…",
  "askTime": 1699999999999,
  "pushToken": "…",
  "system": "Android",
  "experimental": { "…": "…" }
}
```

### 3.4 Streaming response

One JSON object per line (`StreamResponseDataV2`):

```json
{
  "statusCode": 0,
  "data": {
    "message": "…",
    "text": "delta",
    "done": false,
    "emoji": "…",
    "…": "…"
  }
}
```

Handling:

* `!isSuccess()` → log `statusCode` + `data.message`, fail the pending row
* append `text` deltas
* on done: persist `answer`, `emoji`, `responseTime`, set `nativeStatus=1`
* cold start: `findPendingAnswers()` (`messageType=2 AND nativeStatus=0`) then `AITutorStatus/v1.0`

---

## 4. Speech

### 4.1 Token

`SpeechTokenManager` → `SpeechApiService`:

```
GET https://solvely-web-stt-server-android-824859577044.us-west1.run.app/api/v1/stt-token
Header: x-api-key: <BuildConfig.SPEECH_API_KEY>
```

Gray host: `https://solvely-web-stt-server-android-490675215294.us-west1.run.app/`.

Response: `{token, region, expiresAt}` (cached; refreshed when expiring).

### 4.2 Fallback transcription

```
POST {PURCHASE_INFO_API_URL}/solveNowServer/tutor/stt
Authorization: Bearer <token>
x-solvely-device-id: <uid>
deviceId: <uid>
Content-Type: application/json

{"audioBase64":"<base64 WAV>","mimeType":"audio/wav"}
```

* 16 kHz mono WAV (`SpeechFallbackRecording`)
* `callTimeout(25s)`, no redirects
* response limit 256 KiB (probe 262145)
* success: JSON text payload parsed by `TutorSttResponse.text(...)`
* failure codes: `audio_capture_failed`, `stt_timeout`, `stt_empty_response`, `stt_response_too_large`, `stt_invalid_response`, `networkFailure`, `httpFailure(code)`

### 4.3 TTS

TTS is driven by the SPA (`set_voice`); native does not synthesize the tutor voice. The H5 `native-voice` module posts voice state to the WS and plays audio segments returned by the server.

---

## 5. Push

`JPushService` / `JPushReceiver` (manifest excerpt) receive `cn.jpush.android.intent.RECEIVER_MESSAGE`. Tutor pushes are identified by `CustomMessageType`; the receiver calls `AITutorStatus/v1.0` to reconcile answers produced while the app was dead, then upserts into Room.

Registration id is read from JPush and sent as `pushToken` in every `AITutor` request.

---

## 6. Paywall / membership

The H5 asks native to open the paywall (`openPaywall`), and native opens `VipBuyMoreAIActivity` with the destination's `paywallFrom`.

* sources: `tutor_daily_free_limit`, `tutor_pdf_export`
* one in-flight payment per screen (`TutorPaymentReturn`)
* result event: `solvely:paywall-result` `{source, result: purchased|dismissed|failed}`
* membership refresh happens before the event is dispatched
* server-side truth is the H5 `/tutor/usage` + quota responses; native never grants entitlements itself

---

## 7. Error model

| Layer | Shape |
|---|---|
| H5 REST | HTTP status + `{detail}` or `{data:{message}}`; `TutorApiError(status, body)` |
| H5 WS | socket close code/reason + client status `connecting|open|closed|error` |
| Native chat | `StreamResponseDataV2.statusCode`, `data.message` |
| Bridge | `{success:false, error:{code,message}}` with codes `UNSUPPORTED_METHOD`, `INVALID_METHOD`, `TIMEOUT`, `JS_ERROR`, `QUEUE_FULL`, `BRIDGE_UNAVAILABLE`, `PAGE_CLOSED` |
| Voice | `TutorVoiceFailure(code)` + status/stage |

---

## 8. Reimplementation checklist

1. Serve the SPA at `/home/app/whiteboard-tutor` and accept `app_container`, `app_presentation`, `app_bootstrap`.
2. Implement `/tutor/api/sessions*`, `/tutor/api/materials*`, `/tutor/ws/tutor/{id}`.
3. Issue bearer tokens accepted by both REST and WS (`device_id` query).
4. Serve/presign uploads to a CDN host you control; return absolute HTTPS URLs.
5. Emit NDJSON for material preparation (one `{type:"progress"|"result"|"error"}` per line).
6. Keep `stream_segment_id` + `chunk_sequence` + checksum stable for resume.
7. Return quota as a distinguishable error so the client can call `openPaywall`.
