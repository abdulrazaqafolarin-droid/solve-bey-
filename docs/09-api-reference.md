# 09 — API Reference

All first-party endpoints live under **`/solveNowServer/`** on `https://api.justsolvely.com` (gray: `api-gray-android.justsolvely.com`, test: `api-test-android.justsolvely.com`, alt: `a-api.justsolvely.com`).
*Source: `decompiled-source/com/mathsolvenow/panda/app/network/ApiService.java`, `PurchaseInfoApiService.java`, `QonversionSyncApi.java`, `speech/api/SpeechApiService.java`, `ui/login/qr/QrLoginApi.java`, `app/network/flashcards/FlashcardsApiService.java`.*

## Solve pipeline

| Method | Path | Purpose |
|---|---|---|
| POST | `/v10/question/buildPreUploadUrl` | Get presigned upload URLs for captured images (then direct `PUT`) |
| PUT | *(presigned target)* | Upload photo(s); `MultiPhotoViewModel` / `AppResolveDetailViewModelV2` drive it |
| POST | `/question/questionScan/v1.0` | Submit scan → server-side OCR/question extraction |
| POST | `/v10/question/status` | Poll/stream solve status (`stream_content` accumulates in DB) |
| POST | `/question/checkQuestionComplete/v1.0` | Completion check |
| POST | `/question/questionAnwser/v1.3` | Fetch the structured answer (steps, final answer, graphs) |
| POST | `/question/info/v2.0` | Problem metadata |
| GET  | `/v1/question/fast/references` | "Fast mode" reference material |
| POST | `/question/moreQuestionSolvelyClass/v1.0` | Related questions ("Solvely Class") |
| POST | `/report/question/picture/cut/v1.0` | User reports a wrong auto-crop box |

## AI-generated media (answer enrichment)

| Method | Path | Purpose |
|---|---|---|
| POST | `/question/html/video/generator` | Animated explainer **video** generation (renders in `AnimatedVideoFullscreenActivity`) |
| POST | `/question/html/cover/generator` | Video cover/thumbnail generation |
| POST | `/question/visuals/generator` | **Visual annotations** (diagram overlays; `VisualAnnotationFullscreenActivity`) |
| — | `graph_desc`, `is_graph`, `is_code_graph` | Graph payload stored per problem; rendered via JSXGraph/Plotly/Chart.js/p5/Mermaid on H5 (`GraphActivity`, `ChartFullscreenActivity`) |

## AI Tutor

| Method | Path | Purpose |
|---|---|---|
| POST | `/question/AITutor/v1.2` | Tutor turn (chat with context) |
| POST | `/question/AITutorStatus/v1.0` | Async tutor status polling |

## Follow-ups & feedback

| Method | Path | Purpose |
|---|---|---|
| POST | `/question/askMore/feedback/v1.0` | Rate a follow-up answer |
| POST | `/question/feedback/v1.0` | Rate the solution (thumbs up/down; happy/angry icons in Mathpix bundle) |

## Economy — diamonds/coins

| Method | Path | Purpose |
|---|---|---|
| GET | `/balance/diamondBalance/v1.0` | Diamond balance |
| GET | `/balance/coins/v1.0` (POST) | Coin balance |
| GET | `/consume/diamondRule/v1.0` | What costs what (e.g., "Each Scan (GPT-3.5) = 10") |
| GET | `/user/coinsModel/v1.0` | Coin model config ("Coin Mode (GPT-3.5)") |
| POST | `/purch/buyDiamonds/v1.0` | Buy diamonds |
| GET | `/purch/checkIsClaimable/v1.0` | Claimable rewards check |
| GET+POST | `/consume/commentRewards/v1.0` | Earn coins by leaving a comment/review |
| GET | `/consume/userPurchList/v1.0` | Purchase history |

## User & account

| Method | Path | Purpose |
|---|---|---|
| GET | `/user/userInfo/v1.0` | Profile |
| POST | `/user/info/v1.1` | Update user info |
| POST | `/user/pushToken/v1.0` | Register JPush + FCM tokens |
| POST | `/user/feedback/v1.0`, `/user/feedbackImg/v1.0` | App feedback (+ screenshots) |
| POST | `/login/success/v1.0` | Login completion hook (after QR/email link) |
| GET+POST | `login/qrData` (QrLoginApi) | QR login: fetch QR payload, poll for approval |

## Subscriptions (Solvely Plus)

| Method | Path | Purpose |
|---|---|---|
| POST | `/purch/verify/v1.0` | Verify a Play purchase |
| POST | `/purch/purchaseInfo/v2.0` | Purchase state (PurchaseInfoApiService) |
| POST | `/sp/subscription/cancel/v1.0` | Cancel (keeps period) |
| POST | `/sp/subscription/reactivate/v1.0` | Reactivate |
| POST | `/v1.0/purch/qonversion/sync` (QonversionSyncApi) | Sync Qonversion entitlements to backend |

## Speech

| Method | Path | Purpose |
|---|---|---|
| GET | `api/v1/stt-token` (SpeechApiService, Cloud Run host) | Mint Azure Speech STT token ( SpeechRecognitionManager + SpeechTokenManager) |

## Flashcards / Exam service (`https://flashcards-api.solvely.ai/`)

| Method | Path | Purpose |
|---|---|---|
| GET | `v8/decks/list` | Deck list |
| DELETE | `v1/decks/{id}` | Delete deck |
| DELETE | `v1/exam-predictions/pub/{id}` | Delete an **exam prediction** (AI-predicted score) |

## Image uploads (presigned PUT)

`buildPreUploadUrl` returns presigned URLs; the app uploads raw bytes directly (no auth header on the PUT). Observed call sites: `AppResolveDetailViewModelV2$uploadOnePresigned$2`, `MultiPhotoViewModel$uploadOnePresigned$2`.

## DNS / region resilience

`dns.google/resolve`, `1.1.1.1/dns-query` (DoH), `pro.ip-api.com/json/` (country detection for routing/compliance), plus OkHttp-level fallbacks.
