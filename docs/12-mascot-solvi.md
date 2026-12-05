# 12 — "Solvi", the Solvely Mascot: Complete Character Study

**Solvi** is the app's AI study companion character — the face of the solver in onboarding, greetings, push notifications, history, and the study-set H5 app. Everything below is observed from the APK's assets and decompiled code.

## 1. Identity & naming

- Name: **Solvi** (portmanteau of "Solvely" + "-i" companion suffix; also the app's `solvi_avatar` in H5).
- Introduced in onboarding page 2 with the literal string **`meet_solvi`** — *"Step-by-step solution / Meet Solvi"* (`ui/welcome/OnBoardingActivity.java:257-262`, string `meet_solvi`).
- Speaks in first person: the home greeting string **`hi_im_solvi`** — *"Hi %1$s, I'm Solvi. Great day to solve problems! I'm already working on it. Let's start together"* (18 localized variants) — a personalized greeting that also tells the user Solvi is *already processing* their request (the assistant persona = the solve pipeline itself).
- Tagline roles (strings): `specialized_solvely_ai_problem_solving`, `show_solving_steps`, `solving_modes`, `start_solving`, `unlock_ad_free_smarter_solving`.

## 2. Every visual asset (all in `app-assets/character/`)

| File | Size | Where it appears (evidence) |
|---|---|---|
| `ic_solvi.webp` | 2.9 KB | The mascot mark — app iconography/headers (`R.mipmap.ic_solvi`) |
| `ic_solvi_text.webp` | 1.9 KB | "Solvi" wordmark lockup (`R.mipmap.ic_solvi_text`) |
| `ic_alert_solvi_success.webp` | 2.0 KB | Push banner: solve finished successfully (`PushBannerPresenter.java:98`) |
| `ic_alert_solvi_fail.webp` | 1.3 KB | Push banner: solve failed (`PushBannerPresenter.java:100`) |
| `ic_alert_solvi_unsolved.webp` | 0.7 KB | Push banner: still processing/unsolved (`PushBannerPresenter.java:100`) |
| `ic_refresh_solvi.webp` | 1.0 KB | Retry button in History list (`HistoryFragment.java:246`) |
| `solvi_avatar@3x.png` | 2.7 KB | Study-set H5 avatar (chat/companion presence in the deck UI) |
| `ic_onboarding_step2.png` | 34 KB | "Meet Solvi" onboarding hero illustration (localized ×18) |
| `solving_retry_icon.png` (+`_dark`) | 0.5 KB | Retry affordance inside the TeX/answer WebView (`solvely_h5/Shared/mathpix/images/`, duplicated into the flutter_tex runtime) |

> The character renders as a **small round avatar** (avatar-style art at @3x) rather than a full-body mascot — presence through a face icon everywhere. Dark-mode twins exist for the H5-side icons.

## 3. Where Solvi "acts" in the product (behavioral inventory)

1. **Onboarding** — page 2 is the character's introduction ("Meet Solvi": the app shows a solved step-by-step example next to the character). The old 2-page funnel's second page *is* the Solvi reveal.
2. **Home greeting** — `hi_im_solvi` personalized morning-style greeting ("I'm already working on it").
3. **Push notifications** — every background solve result banner is *from Solvi*: success/fail/unsolved avatar states (`SolvePushHandler` → `PushBannerPresenter.showVisualAnnotationBanner` / `showQuestionVideoBannerIfReady`); chemistry pushes even get a 🧬 emoji title.
4. **History** — the retry button is Solvi's face (`ic_refresh_solvi`), i.e., *Solvi retries the problem for you*.
5. **Solve flow** — the 7-second `solve_loading.json` Lottie (211 layers) is the character's "thinking" moment; `multi_model_verification` visualizes Solvi cross-checking answers with other AIs.
6. **Study Sets (H5)** — `solvi_avatar` sits in the deck interface as the assistant presence; H5 strings speak as Solvi (`SOLVIDA`, "Solvi cevabı", "Solvi puede entender…" — the character name is localized product vocabulary).
7. **Error states** — `ic_alert_solvi_fail`/`unsolved` double as inline error glyphs; retry = asking Solvi again.

## 4. Animation inventory tied to the character

| Asset | Type | Role |
|---|---|---|
| `solve_loading.json` (7 s, 211 layers, 100 fps) | Lottie | Solvi "solving" — the hero animation of the entire app |
| `multi_model_verification_light/black.json` (0.83 s loop) | Lottie | Solvi verifying with multiple models |
| `finalanswer_loading[_dark].json` (1.75 s strip) | Lottie | Solvi about to reveal the final answer |
| `followup_unlock.json` (3.68 s) | Lottie | Solvi unlocks your follow-up question |
| `ask_message_loading.json` (1 s) | Lottie | Solvi reading your chat message |
| `start_shining.json` (0.5 s burst) | Lottie | Solvi's "go" sparkle |
| `onboarding.json` (4.2 s, 9 layers) | Lottie | Onboarding hero (character-adjacent product tour) |
| `ob_*.mp4` raw videos (14, dark+light) | Video | Onboarding steps featuring the solving experience (`R.raw.ob_onboarding_snap/aio/aio_writing/aitutor/visual_answer/subject_*`) — **all 14 included in `app-assets/character/onboarding-videos/`** |

*(None of the Lottie compositions embed raster images of the character — they are pure vector compositions, so Solvi's Lottie appearances are abstract "thinking" visuals rather than the avatar itself.)*

## 5. Design notes (observed)

- The mascot system is **icon-first**: 0.5–3 KB webp/png assets at a single xxhdpi size — extremely lightweight, always crisp, and re-colored per state (success/fail/unsolved) rather than re-illustrated.
- The character never speaks with a speech bubble UI; its "voice" is the **greeting copy** (`hi_im_solvi`) plus **push banners**, which builds the companion persona with zero custom UI components.
- Solvi = the personification of the solve pipeline: every async backend state (uploading, OCR, thinking, verifying, done, failed) has a Solvi-facing surface, so the user always feels the character is working.
- Creator avatars (`ob_avatar_alex_straighta`, `avatar_medstudent_chloe`, `avatar_usmle_crusher`, … 9 total) are a **separate system** — fictional study-influencer personas for the social-proof review carousel in onboarding (`OnboardingReviews.java`), styled like Quizlet/StudyTok profiles.

## 6. What we could not recover

- No Lottie/embedded high-res art of Solvi beyond the 9 assets above (the character likely also appears in marketing/web, which is outside the APK).
- Source art (AI/Figma) is obviously not shipped; all assets are compiled webp/png.
