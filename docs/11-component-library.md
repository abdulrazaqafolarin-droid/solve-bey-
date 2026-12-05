# 11 — Component Library (quick reference)

## Native custom views — see docs/07 §6 (44 components, `ui/view/`)

## H5 shared components (`solvely_h5/Shared/`)

| Asset | Purpose |
|---|---|
| `design-tokens.css` | Full token system (light+dark) — text/divider/status/foundation/background/special/solution/pop-quiz/plugin_web/table groups |
| `libs/lottie.min.js` | Shared Lottie player |
| `libs/chart-4.5.1.umd.min.js` | Chart.js — answer charts |
| `libs/jsxgraph{core.js,.css}` | Interactive geometry graphs (GraphActivity) |
| `libs/plotly-2.27.1.min.js` | Scientific plots |
| `libs/mermaid-11.16.1.min.js` | Diagrams from text |
| `libs/p5-2.3.2.min.js` | Creative coding / physics illustrations |
| `fonts/katex/*` (20 woff2) | Math typesetting |
| `mathpix/bundle.js` | In-webview OCR math renderer + step interaction (ask/copy/feedback icons) |

## Bridge method contracts (summary; full detail in docs/02, 05, 06)

- **StudySet H5** (`SolvelyHostAndroid` + `StudySetNativeV1`): `auth.requireLogin`, `nav.open/close`, `paywall.request`, `share.system`, `share.print`, `file.download`, `analytics.log`, `haptic`, `openCreation`, `openPrivacyPolicy`, `generate-content` streaming (`studySet.generateContent.v1`).
- **ExamPrep H5**: typed `Action(type,payload,page,id)` + nonce replay guard.
- **AppWeb** (`pocHybridCall`): 20 message types (paywall, save file/image, copy, tutor voice/images, auth-expired…).
- **Legacy/compat** (`webkit_message_handlers_shim.js`): iOS-identical `postMessage` + `__nativeBridgeResolvers` callbacks with stream chunks.
