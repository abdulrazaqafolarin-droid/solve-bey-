# Solvely APK — Monetization, Engagement & Platform Services Report
(Subagent scope: VIP/subscription, coins, ads, push, speech, feedback, analytics, experiments, free-tier gating. v3.0.6 build 126, decompiled from classes6.dex. All paths under `C:\Users\HP\AppData\Local\Temp\opencode\solvely-src\sources\com\mathsolvenow\panda\` unless noted. Complete report.)

## 1. Subscription model (Qonversion + Play Billing)

### 1.1 Billing engine — `viewmodel/QSViewModel.java` (1816 lines)

**Observed constants** (QSViewModel.java lines 112–182):
| Constant | Value | Meaning |
|---|---|---|
| `SOLVELY_BILLING` | `"solvely_billing"` | The single Qonversion **entitlement ID** checked for VIP |
| `OFFERING_PLUS_ID` | `"solvely_plus"` | Qonversion offering holding the subscription products |
| `OFFERING_MORE_AI_PRICE_ID` | `"solvely_more_ai_price"` | Separate offering for the "More AI" upsell price product |
| `MONTHLY_ID` / `MONTHLY_PRODUCT_ID` | `"8000005"` / `"solvely_plus_monthly_premium"` | Monthly base plan |
| `QUARTERLY_ID` / `QUARTERLY_PRODUCT_ID` | `"8000006"` / `"solvely_plus_quarterly_premium"` | Quarterly base plan |
| `ANNUAL_ID` / `ANNUAL_PRODUCT_ID` | `"8000018"` / `"solvely_plus_annual_premium"` | Annual base plan |
| `ANNUAL_TRYOUT` | `"annual-tryout"` | Play offer ID (free-trial/intro phase) shown for annual |
| `MONTHLY_FIRST_DISCOUNT` | `"monthly-first-discount"` | Play offer ID for first-time monthly discount |
| `MONTHLY_DISCOUNT`, `QUARTERLY_DISCOUNT`, `ANNUAL_DISCOUNT`, `ANNUAL_DISCOUNT_NORMAL` | offer-id strings | Other discount phases |
| `US_ANNUAL_PRICE` | `"$46.99"` | Sentinel price used to detect US storefront (line 1204: checks annual formattedPrice contains `"$46.99"`) |
| `QS_API_KEY` | `"YM1qmklntBz4z30sd2EEC3IvWjHWS-gg"` | Qonversion project API key (line 221) |
| `MM_KV_BILLING_ID` | `"billingData"` | MMKV store for billing prefs; `SAVE_KEY_QS_PRODUCT`=`"qsProductInfo"` caches products, `KEY_SAVE_QON_VERSION_ID`=`"userQonversionId"`, `KEY_IS_TRIAL_PERIOD`=`"isTrialPeriod"` |
| `VIP_BUY_STATUS` / `VIP_TRIAL_STATUS` | LiveEventBus keys | Broadcast buy/trial status changes app-wide |

**Init** — `initBilling()` (line 1145): `QonversionConfig.Builder(ctx, QS_API_KEY, QLaunchMode.SubscriptionManagement)`, environment `Sandbox` when debug; **proxy URL `https://api-eu.qonversion.io`** (EU Qonversion endpoint). Immediately: `checkEntitlements`, `refreshRemotePurchaseInfo("init_billing")`, `queryInAppPurchases`, `initUserId`, `initThreeIds`.

**Purchase flow** — `purchase(activity, basePlanId, offerId, unitMonth, price, currency, …)` (line 1452):
1. Finds the `QProduct` whose `basePlanId` matches; error callback if missing ("Product not found").
2. If an offerId is present, wraps it in `QPurchaseOptions.Builder().setOfferId(offerId)`; otherwise `.removeOffer()` (line 1775).
3. Calls `Qonversion.purchase(...)`; on success: processes entitlements via `n(...)` (line 1397), sets `isPlusUser=true`, `CacheUtil.setIsPlusUser(true)`, posts `VIP_BUY_STATUS=true` on LiveEventBus, clears the cached product JSON, invokes success callback with the entitlements map.
4. On failure: maps `isCanceledByUser`→`PurchaseCanceled`, `isPending`→`PurchasePending`; logs Firebase event `Google_Play_Pay_Cancel` when user cancels (line 1808).

**Entitlement processing** — `n(entitlements, sessionVersion)` (line 1397): reads entitlement `solvely_billing`; `isPlusUser = entitlement.isActive()`; maps productId → months (annual→12, quarterly→3, else 1); records `trialStartDate`/`expirationDate` via `handlerBuyStatus`; logs `Subscrib_Error_User_isActive` when plus-state flips (with `renewState`, `qonUserId`); triggers backend refresh with trigger `"qonversion_update"` unless Remote Config `googleEntitlementSyncDis` is true. When entitlement absent → `isPlusUser=false`, posts `VIP_BUY_STATUS=false`.

**Trials** — `queryInAppPurchases` (line 1518): fetches `offerings`, picks offering `solvely_plus` into `availableProducts` and first product of offering `solvely_more_ai_price` into `moreAIPriceProduct`; then determines `isTrialPeriod` by scanning each product's `findTargetOffer(...).getHasTrial()`; persists to MMKV and posts `VIP_TRIAL_STATUS`. `findTargetOffer(product, isFirstTimeUser)` (line 644): first-time users of the monthly plan get the `monthly-first-discount` offer; everyone else gets the `annual-tryout` offer for the annual plan; falls back to `basePlanSubscriptionOfferDetails`.

**User status** — `r()` (line 1634) sets `userStatus` from `FirebaseEvent.plus_Status_Subscribed` / `plus_Status_Unsubscribed` / `plus_Status_Expired` (subscribed / trial-eligible / expired respectively — tri-state user property).

**Restore** — two paths: `restore()` (line 1646, plain Qonversion restore → `n(...)`) and `restorePurchase(callbacks)` (line 1663, additionally calls `QonversionSyncManager.rememberEntitlements` and refreshes remote purchase info with trigger `"restore_purchase_success"`).

**Storefront/geo** — `isUS()` (line ~1175): true if annual base plan price contains `$46.99`, else country code from user profile or `DeviceUtil.getCountryFromLocation`.

**Qonversion user linkage** — `z()` (line 1757): sets Qonversion custom user properties `firebase_login` (`0`/`1`), `firebase_uid`, `auth_state_version` (via `QonversionSyncManager.updateLoginProperties`) and `QUserPropertyKey.CustomUserId` = app userID. `initThreeIds()` (line 1171): sends Adjust AdID to Qonversion as `QUserPropertyKey.AdjustAdId` and triggers `MetaAppDataCollector.refresh("init_billing")`. `setFirebasePseudoId` (line 1709) pushes GA pseudoId as custom property `pseudoId`.

**A/B attach to Qonversion** — `y(experimentId, groupId)` (line 1739): attaches user to a Qonversion experiment once (MMKV flag `save_<experimentId>`); currently used by `o()` (line 1433) with experiment `51072e29-1d0c-40a1-9da0-48cff253f82e` and group ids `df5c5159`/`7e458da4` selected by `ABTest.KEY_HIGHLIGHT_ANNOTATION_TEST` value (0 → `df5c5159`, >0 → `7e458da4`).

**Local product cache** — `SavedProductData` list serialized to MMKV (`s()`, line 1684) as offline fallback for paywall price display.

### 1.2 Entitlement reconciliation — `app/manager/QonversionSyncManager.java` (1625 lines)

Purpose: pushes client-side Play Store entitlements (via Qonversion SDK) to Solvely's own backend so web/backend services share the same VIP state. **Observed:**

- Tracked entitlement ids: `solvely_billing` + `"solvely_billing_us"` (line 117).
- Reads active Play-Store-sourced entitlements from the Qonversion SDK (`QEntitlementSource.PlayStore`, line 568), picks the most recent transaction (by `getTransactionDate`), builds `QonversionSyncRequest(requestId, qonversionId, entitlementId, transactionId, originalTransactionId, firebaseIdToken, reconcile)` and POSTs to `QonversionSyncApi.sync` with `Bearer <Firebase ID token>` (lines 764, 965).
- Auth anchor: Firebase Auth non-anonymous UID matching local `UserManager.isRealLoggedIn()` (method `b()`, line 369); the Firebase ID token is fetched ad hoc (`c()`, line 389).
- Kill switch: Firebase Remote Config boolean `googleEntitlementSyncDis` (lines 1272, 1400).
- Modes: `"reconcile"` when backend `paymentMethod == "androidGoogle"`, else `"client"` (line 1288); if backend already has an active entitlement under another payment method, sync is skipped (line 1290).
- Outcomes (`QonversionSyncResult`): `SYNCED`, `ALREADY_SYNCED`, `BACKEND_ENTITLEMENT_PRESENT` (all → refresh purchase info with trigger `"google_sync_complete"`, then 20s cooldown via `nextSyncAt`), `BOUND_TO_OTHER_ACCOUNT` → 6-hour per-fingerprint block (`global.putLong(key+".until", now+21600000)` line 442, fingerprint = SHA-256 of `uid|transactionId|reconcile`).
- Retries: up to 3 attempts, `retryAfterSeconds` coerced to 30–600 s (line 1080); in-memory `Attempt` registry with `requestId`, 24h TTL, 30s initial spacing (lines 742–758).
- Whole sync wrapped in `withTimeout(120000L)` per-UID Mutex (line 1378).
- Telemetry: Firebase event **`google_entitlement_sync`** with `flow_id`, `account_uid`, `app_user_id`, `trigger`, `stage`, `result`, `attempt`, `request_ms`, `retryable`, `binding_ref`, `retry_after_seconds`, `request_id`, `qonversion_id`, `entitlement_id`, `sdk_product_id`, `sdk_active_count`, `backend_source`, `backend_active`, `mode` (SyncTrace, lines 183–244).
- Custom user properties on login/logout: `firebase_login`, `firebase_uid`, `auth_state_version` (line 1530).

*(inferred)*: `solvely_billing_us` is presumably a second entitlement for US-price products; client code only checks `solvely_billing` directly.


## 2. Coin (diamond) economy

- **Balance/rules API** (see docs/09): `diamondBalance`, `coinsInfo`, `diamondRule` (what each action costs — string evidence: "Each Scan (GPT-3.5) = 10"), `coinsModel` ("Coin Mode (GPT-3.5)"), `buyDiamonds`.
- **Earning by ads**: `CoinsScene` enum — `REWARDED(10, "rewardedAds")` and `REWARDED_DOUBLE(20, "rewardedAdsDouble")`: watching a **rewarded video** grants 10 coins, doubled offer 20 (strings: `get_more_coins_by_watching_ads…`, `here_your_10_coins_bonus`).
- **Comment rewards**: `consume/commentRewards` GET+POST — users earn coins for leaving feedback/comments (strings `click_the_right_feedback`).
- **Spending**: premium solve modes and multi-model answers consume diamonds; `insufficient_coins` toast + `get_coins` CTA; `CoinsViewModel`/`CoinsScene` drive the earn sheet; `FreeUserWatchAdDialog` offers **watch-a rewarded-ad-instead-of-pay** in the solve flow.
- `ui/gift/FlashDealViewModel` — limited-time "flash deal" purchase offers.

## 3. Ad strategy (`app/ad/`, ~30 files + cloudx/)

**Ad types** (`AdType`): `APP_OPEN`, `INTERSTITIAL`, `NATIVE_AD`, `REWARDED`. Networks: **AdMob** (primary, `AdMobHandler` with init-time reporting), **CloudX** (header-bidding interstitials: `CloudXInterstitialAdManager/Helper`, `OcrCXbidHelper`; enabled by `ABTest.isCloudXExperiment()` and skipped on low-end devices or `isCloseCloudX`), plus Pangle/Mintegral/InMobi/FAN via AdMob mediation and `NativeFullActivity` (full-screen native ad page) and IAB OMID viewability.

**Placements** (helper classes + call sites):
| Placement | Class | Trigger |
|---|---|---|
| App open (cold) | `InterstitialColdStartAdHelper` | app launch |
| App open (hot) | `AppOpenAdHotStartHandler` + `AppOpenAdPreloader` + `AppOpenPaulHelper` ("Paul" test) | background→foreground, **skipped for 13 activities** (Welcome, login, onboarding, Vip*, NativeFull) and when returning from gallery/print/share (`setSkipNextShow` markers) |
| OCR finished | `OcrAdExperimentHelper` + `OcrAdExperimentHelper` bid session | after scan, before opening the solution (non-plus, full funnel analytics `Intmode_Int_*`, 30s frequency cap `Show_Reject(Freq_30s)`) |
| Solve back | `InterstitialSolveBackAdHelper` / `SolveBackAdHelper` (preloaded during OCR) | leaving the solution screen |
| History | `InterstitialHistoryAdHelper` | entering history |
| Follow-up back | `InterstitialFollowUpBackAdHelper` | closing a follow-up chat |
| In-chat/ask | `adPosition` field in SolveAskActivity | free users |
| Rewarded | CoinsScene (earn), FreeUserWatchAdDialog (代替 paywall) | user-initiated |

**Controls**: `AdPosition` enum (named slots), `AdStatus`, `ADShowRejectReason` (rejection telemetry), `AdRetryConfigManager` (retry/backoff), `AdLocal` (local frequency state), `GoogleMobileAdsConsentManager` (**UMP/GDPR consent flow**), `UpgradePopupManager` (`shouldShowUpgradePopup()` gates the OCR upgrade popup; non-US only). Plus users see **no ads** (`CacheUtil.isPlusUser()` checks throughout; `ads_free` string).

## 4. Push & local notifications (`app/service/`)

- **Dual channel**: JPush (`JPushService`, `JPushReceiver`, `JPushMessageDispatcher`) + FCM (`FirebaseFCMService`); tokens uploaded when logged in (`user/pushToken`).
- **Solve-result pushes**: `JPushSolveDataRepository` + `SolvePushHandler` — when a long-running generation finishes in the background, the server pushes; the app shows **in-app banners** via `PushBannerPresenter`:
  - `showVisualAnnotationBanner` — "your visual annotation is ready" (`VisualAnnotationBannerPayload`, `annotation_success_banner_click`),
  - `showQuestionVideoBannerIfReady` — "your explainer video is ready" (`video_success_banner_click`),
  - chemistry banner with 🧬 emoji (`push_chem_banner_title`), shown via Alerter-style overlay.
- `VisualAnnotationAutoTriggerTracker` — auto-opens the annotation viewer on click; `CustomMessageType`/`SolvedProblemStatus` payload typing; deep-link routing via `PushNavigationHandler` into `MainActivity` (JPush action `cn.jiguang.myaction`).
- Notification channels: `jg_channel_name_p_high/default/low` (HIGH/NORMAL/LOW).

## 5. Voice input (`app/speech/`, 1,753-line manager)

- `SpeechRecognitionManager` — **Azure Cognitive Services Speech SDK** (`com.microsoft.cognitiveservices.speech` provider in manifest).
- Token flow: `SpeechTokenManager` → GET `api/v1/stt-token` on Solvely's **Cloud Run STT proxy** (`solvely-web-stt-server-android-*.us-west1.run.app`) → `SpeechConfig.fromAuthorizationToken(token)`.
- Locale: `LanguageUtil.getSpeechLocale()` per app language; used by **Tutor voice** (`TutorVoiceViewModel`) and streaming recognition (`SimpleSpeechRecognitionListener`).

## 6. Feedback & settings

- `FeedbackActivity` + `/user/feedback` + `/user/feedbackImg` (screenshot attachment upload); feedback types with tag chips (reused by per-answer feedback `selectedTags`).
- `AboutMEActivity` (Me tab): app version, terms/privacy links (localized Google Sites URLs), rate, cache, language, appearance.
- Per-answer feedback: `AnswerFeedbackButtonsView` → `/question/feedback` + `/question/askMore/feedback`; wrong-crop report `/report/question/picture/cut`.

## 7. Analytics & attribution

- **Firebase Analytics** is the spine: `FirebaseEvent` declares **373 named events** (phoenix constants: app lifecycle, photo/OCR funnel, solve funnel, ad funnel, VIP funnel, onboarding steps, review prompts, entitlement sync…). `FirebaseLogger` wraps with params; `SNAnalytics` adds custom server-side analytics (`solveFailWithUserConnect`, `solveFailWithGPTTimeOut`, `solve_app_launch/foreground/background`, `photo_submit_time` with detection timing).
- **Adjust** (`AdjustLogger` + assets `adjust*.js` configs): attribution; Adjust AdID is sent to Qonversion (`QUserPropertyKey.AdjustAdId`) and attached to solve requests (`adid` field) — ads and attribution are joined per-solve.
- **Meta**: `FacebookLogger` (app events) + `MetaAppDataCollector`/`MetaAppDataRefresher` (Advanced Matching data, refresh triggers).
- Timers: `ActiveDurationTracker` (real usage duration), `TimeMonitorUtil` (screen launch times), `RecentDeleteAnalytics`.
- A/B exposure: per-group Firebase events from `RemoteABTestManager`; Qonversion experiment mirroring (`y()` with experiment UUIDs).

## 8. Experiments (observed flags)

**Local ABTest keys**: `KEY_GEMINI_2_5_FLASH_PREVIEW` (+ `androidGemini25FlashArtTest`) — Gemini model variants; `KEY_HIGHLIGHT_ANNOTATION_TEST` — visual-annotation highlight (mirrored into Qonversion experiment `51072e29-…`); `KEY_LOCALIZATION_SOLVE_TRANS_TEST` — solve translation; `KEY_NEW_USER_AD_ID_TEST` (V2) — ad behavior for new users; `KEY_OPEN_AD_PAUL_TEST` (V2) — app-open ad strategy; `groupLoginTest` — login flow variant; `registerTest`; `isSubscribeOn`/`subscribeOnStr` — subscription entry visibility; `isCloudXExperiment`/`isCloseCloudX` — CloudX bidding.

**Remote** (`RemoteABTestManager`): Firebase-Remote-Config-driven JSON tests (`testKey`/`testConfig`/`version`), weighted random assignment persisted in MMKV (`mmkvABTestId`), min-app-version gating (126), new-user-only tests, pending rollouts applied at next start, DoKit debug override UI (`RemoteABTestChangeActivity`). Named remote keys observed: `androidNewHome` (7-page main), onboarding funnel tests, `googleEntitlementSyncDis` kill-switch, OCR interstitial experiments.

## 9. Free-tier gating (observed surfaces)

| Surface | Free behavior | Gate class |
|---|---|---|
| Scan | Interstitial ad after OCR (`OcrAdExperimentHelper`), VIP pill on camera | `UpgradePopupManager` |
| Models | Only `MoreAIType.Solvely`; other models → paywall/watch-ad | `SolveModelSelectorPopup`, `FreeUserWatchAdDialog` |
| US answers | **Answer occlusion** over final answer region | `setLayoutAnswerOcclusion`, `isUSOcclusion` |
| Follow-ups | Quota per solution (`hasRecordedFollowupUsage`, `followup_unlock` celebration) | Ask/Detail VMs |
| Study Sets | `generate-content` requires membership (server 403 + native pre-check) | `StudySetNetworkPolicy.requiresMembership`, `StudySetPurchaseAccess` |
| Exam Prep | Action-level paywall gate | `ExamPrepStudyAccess`, `mayOpenPaywall` |
| Writing tools | `StudyAccessGate("home_exam_prep")`-style entitlement checks | MainActivity gates |
| Ads | Ads shown everywhere except plus; rewarded ads replace some paywalls | `AdMobHandler` + helpers |

## 10. Remaining unknowns (monetization)

- Concrete price strings are Qonversion-served at runtime (only the US annual sentinel `$46.99` is hardcoded).
- `AdPosition` enum slot names elided by jadx (constants partially recoverable from analytics params).
- JPush payload schema beyond observed types (visual annotation, video, chem) — server-defined.
