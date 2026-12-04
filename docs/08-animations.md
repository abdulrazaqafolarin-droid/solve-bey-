# 08 — Animation & Motion Catalog

Solvely uses three motion systems: **Lottie compositions** (hero moments), **native Android animators** (`ObjectAnimator`/`ValueAnimator`/`MotionLayout` in code, `res/anim` XMLs for transitions), and **H5/CSS motion** inside WebView screens (design tokens + lottie.min.js).

## A. Lottie compositions (`app-assets/lottie/`)

Measured from each JSON (`fr` fps, `op-ip` frames, layer count, viewport):

| File | fps | Frames | Duration | Layers | Size | Where it plays (evidence) |
|---|---|---|---|---|---|---|
| `solve_loading.json` | 100 | 700 | **7.0 s** | **211** | 4.0 MB | The main solve screen while the AI streams a solution — the app's signature "thinking" animation |
| `onboarding.json` | 100 | 420 | 4.2 s | 9 (4 precomps) | 981 KB | Onboarding hero animation |
| `multi_model_verification_light.json` / `_black.json` | 30 | 25 | 0.83 s | 25 | 86/88 KB | "Multi-model verification" — shown while multiple LLMs cross-check the answer (paired with `multi_model_verification_[black|light]` in `assets/onboarding/`) |
| `vip_offer.json` | 30 | 62 | 2.07 s | 8 (1 precomp) | 49 KB | Paywall/VIP offer moment |
| `followup_unlock.json` | 100 | 368 | 3.68 s | 2 | 6 KB | Follow-up question unlock celebration |
| `finalanswer_loading.json` / `_dark` | 100 | 175 | 1.75 s | 2 | 6 KB | "Final answer" reveal loading (983×86 / 327×24 — a wide progress strip) |
| `ask_message_loading.json` | 30 | 30 | 1.0 s | 4 | 8 KB | Chat message pending indicator (Ask/Tutor) |
| `loading.json` | 25 | 38 | 1.52 s | 12 | 29 KB | Generic loading spinner (50×50) |
| `start_shining.json` | 100 | 50 | 0.5 s | 1 | 11 KB | "Start" shine burst (60×60) |

**H5-side Lottie set** (`solvely_h5/Shared/images/`, played via `Shared/libs/lottie.min.js`):
- `ep-create-loading/exam-loading[-dark].json` — exam-plan generation
- `ep-flashcards/`: `blue/red/green/yellow_milestone.json` (mastery milestones), `dailyRefresher[-dark].json`, `quiz_confetti.json`
- Sounds ship with them: `celebrate_0001…0007.mp3`, `correct.mp3`, `incorrect.mp3` (audio-tied feedback)

> Dark-mode parity is systematic: loading/verification/refresher animations ship **light and dark pairs**.

## B. Native animation assets

`res/anim/` XMLs (activity/fragment transitions & view tweens) are inventoried in `07-design-system.md` (decoded with names+interpolators). Code-side motion observed in classes:

- `RecentSwipeLayout` (`ui/main/home`) — swipe gestures on recent-learning cards
- `NewHomeTutorLayout` — tutor card layout with motion states
- `ObjectAnimator`/`ValueAnimator` usages across `detail/v9` (progress strips, step reveal), `ocr/v9` (scan frame, crop box scaling), `vip` (price flip, button pulse)
- `AppWebFragment` render-health driven fade-ins (WebPageMonitoring)

## C. Motion semantics (what plays when — user journey)

1. **Launch** → baseline-profile fast start, no splash Lottie (WelcomeActivity is static brand + routing)
2. **Onboarding** → `onboarding.json` hero + card shadows (`--special-onboarding_card_shadow`)
3. **Camera scan** → live frame UI, capture flash, crop-box tweens; TFLite boxes drawn per frame
4. **Solve** → `solve_loading.json` (7s, 211 layers) fills the wait; **multi-model verification** cross-check moment (`multi_model_verification_*`); `finalanswer_loading` strip immediately before final answer reveal
5. **Follow-up unlock** → `followup_unlock.json` + input expansion (`SolvelyInputView`)
6. **Chat ask** → `ask_message_loading.json` bubble
7. **Study set / exam prep generation** → `exam-loading` H5 lottie; flashcard milestones with confetti + celebrate sounds
8. **Paywall** → `vip_offer.json` entrance
9. **Answer media** → fullscreen viewers (`AnimatedVideoFullscreenActivity`, `ImageGalleryFullscreenActivity`, `VisualAnnotationFullscreenActivity`) with standard activity transitions from `res/anim`

## D. Performance choices (observed)

- Hero Lotties use **100 fps compositions** (hardware-decoded, no per-frame Java objects) — `solve_loading` is 4 MB but plays once per solve
- Verification/onboarding loops capped ≤ 0.9s/4.2s cycles
- H5 keeps one shared `lottie.min.js` for all web screens
- Baseline Profiles ensure first frame + jank-free capture→scan entry
