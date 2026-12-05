# 07 — Native Design System (themes, color, type, motion, components)

*Evidence: ARSC resource dump (1,076 colors, 1,316 styles, 908 dimens, 487 layouts, 838 drawables, 1,259 strings, 8 fonts, 72 anims, 38 animators, 18 interpolators), decompiled code, and manifest. Data extracted via `androguard` ARSC config resolution (`evidence/native-ui/`).*

## 1. Theme architecture

- Manifest application theme `@7F14007C` = **`Base.Theme.Solvely.NoActionBar`** (AppCompat `Theme.AppCompat.Light.NoActionBar` lineage; 1,316 styles total with `AppBaseTheme` root, `HomeBottomSheetDialog`, `CustomBottomSheetDialogTheme`, `ActivityTranslucent`, `AlertTheme`, `DatePicker` family, `ColorChooser` family, `EPHomeTabLabel`, `JPushDialogStyle`).
- **No `values-night/`** qualifier folder — dark mode instead uses:
  - `color-night-v8/`, `drawable-night-xxhdpi-v8/`, `mipmap-night-v8/` resource qualifiers (API 26+ `-night` configs), **plus**
  - runtime theming: `AppearanceManager` (`appearance_mode` pref: −1 system / 1 light / 2 dark → `AppCompatDelegate.setDefaultNightMode`), `ChangeAppearanceDialog`, `WebSettingsCompat.setAlgorithmicDarkeningAllowed` for all WebViews.
- `navigationBarContrastEnforced=false` overridden in the V9 detail activity (edge-to-edge with custom insets).

## 2. Color system (native)

Light core (from ARSC): `color_bg_brand #007AFF`, `primary_color #111111`, `new_home_page #F1F4F8`, `new_home_card #FFFFFF`, `new_home_text #202321`, `new_home_secondary #696D68`.
**Pastel chip palette for the new home tool grid**: blue `#DCE7F4`/text `#3566A3`, green `#D9E9DB`/`#3A7052`, orange `#F3D8CC`/`#924D38` (exam-prep yellow, mini-games orange per `HomeTool`), tutor `#E4EFFF` → tutor-secondary `#617085`, calculator card `#FFFEF9`, progress `#202321` on track `#E4E7DE`, inactive dots `#C4C8CE`.

**Night palette** (from `color-night-v8` configs — mirrors the H5 dark tokens): bg `#1B212D`, card `#222A38`, `#252D3E` panel, `#2F3543` disabled, success `#65D435`, error `#FF6269`, brand-text `#51A9FE`. **Notable divergence:** native `color_bg_brand` in night config resolves to **`#FF007A` (pink)** while the H5 design tokens keep `#007AFF` — evidence of two theming systems (native palette revision vs H5 token file) coexisting; the new-home FAB/tabs use the blue selector while some native night surfaces pick the pink brand.

Status colors: `alert_default_error_background`, `alerter_default_success_background`, toast backgrounds per semantic status (matches H5 `status_color_toast_bg_*`).

## 3. Typography

- Native `R.font`: **Inter** (regular/medium/semibold/bold) + **Poppins** (medium/regular/semibold + `ob_poppins_bold` for onboarding). Font-family XMLs wire weight selectors.
- H5 fonts: Inter (UI), **Poppins/Raleway/Kanit** (display), **KaTeX** (math, 20 woff2). Latin display faces paired with per-locale fallbacks.
- Text scale in dimens (`_dimens.txt`, 908 entries) with named size tokens; `SecondLineIndentSpan`, `TypewriterTextView` for custom text effects.

## 4. Icon & illustration system

- 838 drawables + 190 mipmaps; conventions: `ic_<name>` icons, `bg_<name>` surfaces, `new_home_tool_*` grid icons, `ob_logo_row_1..3` onboarding marquees, `@3x`-suffix PNGs on the H5 side; **every UI icon ships a `-night`/`_dark` twin** (drawable-night-xxhdpi-v8).
- Illustrations: Lottie (11 files) + onboarding **raw videos** (`R.raw.ob_onboarding_snap/aio/aio_writing/aitutor/visual_answer/subject_business_v2/subject_medicine` × dark+light = 14 mp4s).

## 5. Motion system (native XML)

- 72 `res/anim`: app-relevant = `alerter_*` (push banners slide/pulse), `wel_none` (welcome no-op), `ucrop_loader_*`, `popup_enter/exit`; the rest are SDK (m3 bottom sheet slides, mbridge/tt ad SDKs).
- 38 `res/animator` (fragment open/close/fade — androidx defaults), `m3_sys_motion_easing_*` interpolator family + `fast_out_slow_in` — Material 3 easing is the house standard (matches the code-side `PathInterpolator(0.16,1,0.3,1)` scan transition).
- Window transitions: **no custom `overridePendingTransition` anywhere** — navigation uses fragment/ViewPager mechanics; motion happens *inside* screens (object animators, Lottie, marquee, ticker).

## 6. Custom component library (`ui/view/`, 44 classes)

| Component | Role |
|---|---|
| `SolvelyInputView` (1,327 lines) | The universal input bar: text + mic + image-attach + send, expand/collapse, used in Ask/Tutor/follow-up |
| `FollowupInputView` | Follow-up composer variant with quota/lock states |
| `SelectView` | Draggable crop mask (corner+edge handles) on camera preview |
| `GridOverlayView` | Multi-question grid overlay (multiple mode) |
| `OcrUCropView` / `MultiPhotoOcrUCropView` | Crop+confirm sheet w/ AI model selector & multi-photo strip |
| `AnswerFeedbackButtonsView` | Thumbs + tag chips per answer |
| `SolutionFeedbackDialog` | Structured feedback with reasons |
| `TypewriterTextView` | Streaming text typewriter effect |
| `WaveformView` | Voice input waveform |
| `DotProgressBar` / `DotView` / `CustomProgressBar` | Progress indicators |
| `SubmitButton` | CTA with loading state |
| `StarRatingView` | Rating input |
| `TitleView` / `StatusBarHolderLinearLayout` / `TopRoundedClipLayout` | Chrome primitives |
| `TextFlexboxLayout` + `FlexTagData` | Wrapping tag chips |
| `FaqAreaView/FaqItemView/FaqSubItemView` + `Faq*` models | Expandable FAQ list (Help screen) |
| `UpgradeVipView` / `VipAIContrastView` / `VipPurchasedView` / `PriceContrastView` / `AIModeContrastView` | Paywall building blocks (plan cards, before/after contrast tables, purchase success view) |
| `GoodReviewDialog` / `GoodReviewDialogV2` | Rating prompts (3-solves/7-day/30-day cadence) |
| `DoubleSelectDialog` + `DoubleSelectConfig` | Two-option dialogs |
| `ChangeAppearanceDialog` / `ChangeLanguageDialog` | Settings sheets |
| `MeMoreItemView` | Me-tab list rows |
| `WelcomePackScreen` | Splash pack screen |
| `NoConflictEditText` / `InterceptScrollEditText` | Scroll-safe inputs |
| `RoundCornerImageView`, `CustomToastPopup`, `SecondLineIndentSpan` | Primitives |

Plus `libbaseimpl` LoadSir callbacks (`LoadingCallback`, `EmptyCallback`, `ErrorCallback`) standardize every screen's loading/empty/error states.

## 7. Layout patterns

487 layouts; dominant patterns observed in bindings: **ConstraintLayout root + AppBarLayout collapsing headers** (detail V9), **ViewPager2 + FragmentStateAdapter** (main tabs, answers pager), **bottom sheets** for all pickers/sheets (CustomBottomSheetDialogTheme), **CameraX PreviewView + overlay views** (scan), **WebView containers** (`webContainer` in StudySet/ExamPrep/AppWeb fragments) with ProgressBar+retry chrome, `LoadSir`-wrapped content frames.
