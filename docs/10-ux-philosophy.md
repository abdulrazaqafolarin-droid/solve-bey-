# 10 — UI/UX Design Philosophy (synthesis)

*Derived from `design-tokens.css`, string resources, screen code, and animation inventory. This is interpretation grounded in cited evidence.*

## 1. "Calm study companion" — iOS-grade neutrality on Android

The brand base is **Apple system blue `#007AFF`** (both light `--foundation-color_bg_brand` and dark `#007AFF`), iOS system grays (`rgba(120,120,128,…)` masks, `rgba(56,56,56,0.85)` toasts), Inter as the native font, and a token vocabulary that mirrors Apple's: `text_primary/secondary/tertiary`, `bg_primary/secondary/panel`, semantic `success/warning/error`. The H5 tokens even reuse iOS semantic naming (`--special-text_button_background: rgba(120,120,128,0.12)` is literally iOS `tertiarySystemFill`). **Philosophy: make Android look native-iOS-familiar to a Gen-Z study audience** — clean, rounded, low-chroma surfaces where the only saturated color is the brand blue and status colors.

## 2. Content is the interface; chrome disappears

- White cards on `#F6F8FA` (light) / `#222A38` on `#1B212D` (dark); 1px dividers `#E6E8EA`; no heavy shadows except the blue primary button (`--background-btn_shadow: #0060C8`) and exam-prep selected-option glow (`#B6D5FA`)
- The solve screen is a **single scrolling answer document**: question → steps → final answer → actions; everything else (menus, history, tools) hides behind sheets and bottom bars
- Fullscreen "reading modes" for every media type (chart, table, video, gallery, visual annotation) — one tap to escape the layout into pure content

## 3. Motion = state honesty, not decoration

Every animation maps to a *real* processing state:
- The **7-second, 211-layer `solve_loading`** tells the user "this is worth waiting for" during multi-second LLM streaming
- **`multi_model_verification`** visualizes the *actual* multi-LLM cross-check backend step
- **`finalanswer_loading`** is a thin progress strip — a speed bump before the money shot (the final answer reveal)
- **`followup_unlock`** celebrates *permission*, not achievement — gating rendered as delight
- Milestone/confetti/celebrate-sound system in flashcards converts spaced repetition into a game
Dark-mode animation parity (every loading lottie ships a `_dark` twin) shows motion treated as *design-system material*, not garnish.

## 4. Progressive disclosure & gentle monetization

- Free users hit **gates, not walls**: `*Gate` classes in code (`examPrepGate`, `quizGate`, `flashcardsGate`, `tutorGate`, `guideGate`, `miniGamesGate`, `recentGate` in `NewHomeFragment`) — each premium feature gets a contextual, animated upsell rather than a hard lock
- The paywall speaks in **comparison** (`VipModeContrastActivity` — free vs Plus table) and **identity** (`VipModeContrast`, `SelectGuideActivity` ties plan to declared identity `UserIdentityType`/`UserGuideType`)
- **Coins as psychology**: expensive modes cost diamonds (GPT-3.5 scan = 10 coins), and the app *teaches* earning — watch-an-ad rewards, comment rewards (`commentRewards`), bonus toasts (`here_your_10_coins_bonus`). The coin UI keeps scarcity visible (`insufficient_coins`, `get_more_coins_by_watching…`)

## 5. First-run as product tour *and* data capture

Onboarding is a **multi-stage funnel** (`Welcome → OnBoarding/NewOnboarding → SelectGuide → VipModeContrast → Login`): identity selection (student type), subject guide selection, VIP comparison, then auth — with A/B gates on every step (`ABTest`, `RemoteABTestManager`) so the funnel itself is an experiment platform. Login methods are ordered by friction: **QR (scan-to-login from web), Google, Facebook, email-link (passwordless), email+password**.

## 6. Hybrid architecture with native feel

H5 screens (Study Sets, Exam Prep, mini-games, AI writing/humanizer) run in the in-house `WebPageContainer` at `appassets.androidplatform.net` (zero network for UI chrome), using the **same design tokens CSS** as native, with iOS-style bridge semantics so one H5 codebase serves iOS+Android identically. Native handles camera, ML, chat streaming; H5 handles rich document-like UIs (print pipeline included: `study-set-print/document.html`).

## 7. Trust engineering

- Wrong crop? A dedicated report endpoint (`report/question/picture/cut`) — the OCR is *correctable*, which builds trust in automation
- Multi-model verification displayed to users ("your answer was cross-checked")
- Feedback micro-widgets everywhere: thumbs per message, happy/angry on rendered TeX, per-solution rating
- Status honesty: distinct toasts for warning/error/success with paired backgrounds (`toast_bg_*` tokens)

## 8. Global-first details

18 locales, localized legal pages per locale on Google Sites (`TERM_OF_SERVICE/JP|FR|ES|PT…`), RTL support declared (`supportsRtl`), locale-aware plan catalogs (AP courses for US, Abitur for DE, university admissions ES), 100-fps Lotties (frame-budget on low-end Android), Baseline Profiles for entry-level devices.
