# Solvely Solve Pipeline — Subagent Report (camera/OCR/upload/streaming/detail)

Scope: core solve pipeline — ScanFragment camera UX, on-device TFLite question detection, OCR launch, multi-photo, solve request/streaming, Answer Detail V9/V2, follow-up chat, SolveAsk, fullscreen viewers. All paths relative to `C:\Users\HP\AppData\Local\Temp\opencode\solvely-src\sources\com\mathsolvenow\panda\` unless noted. "Observed" = read directly in decompiled code; "Inferred" = reasoning from names/constants.

---

## 1. Camera capture UX (ScanFragment)

Entry point is `ui/main/scan/ScanFragment.java` (Kotlin `ScanFragment.kt`, 952 lines decompiled), hosted inside `MainActivity` (calls `MainActivity.closeSolvePage()`, `syncBottomOverlayHeights`, `showRequestPermissionDialog` — ScanFragment.java:244-249, 261-267, 308-313).

### 1.1 Layout / components (observed, `FragmentScanBinding` fields)
- `previewView` (CameraX `PreviewView`) — ScanFragment.java:102, 639.
- `maskedNewSelectView` (`com.mathsolvenow.panda.ui.view.SelectView`) — draggable crop/mask overlay with corner+edge lines, gesture-enabled, default `verticalPositionRatio 0.45f` (ScanFragment.java:373-376, 493). Emits `OnSelectClickListener` (`scan_click_masked_select` analytics, ScanFragment.java:724-729) and `OnModeSwitchListener` (ScanFragment.java:450-460).
- `gridOverlayView` (`ui.view.GridOverlayView`) — multiple-question mode overlay, also has `OnModeSwitchListener` (ScanFragment.java:461-471, 889-895).
- `ocrTensorFlow` — a view shown only in cropTest==3 variant (ScanFragment.java:504-512).
- Buttons: `btnSave` (shutter, `AppCompatImageButton`), `btnSaveLoading` (rotating loading ring), `btnPhoto` (gallery upload), `btnQ` (help), `btnS` (calculator in old UI), `btnCalculator` (flashlight toggle in new UI), `tvVip` (VIP upsell pill), `tvModeSingle`/`tvModeMultiple` (mode switcher), `tvPhotoHint` (multiple mode hint = string `auto_solve_all_questions`), `solveToolbar` + `solveClose`/`solveHistory`/`solveChat`/`solveCalculator` (new home experiment toolbar) (ScanFragment.java:375-345, 496-519, 598-631, 672-747, 861-896).
- VIP pill: hidden for plus users (`CacheUtil.isPlusUser()`), shown otherwise and opens `VipBuyMoreAIActivity` with `Home_Plus_Entry_Click` (`isMarketingOffer=false`) (ScanFragment.java:563-568, 751-761). Refreshes on LiveEventBus `QSViewModel.VIP_BUY_STATUS` (ScanFragment.java:293-305).

### 1.2 Two capture modes (single vs multiple/multi-question)
- `isMultipleMode` toggled by `tvModeMultiple`/`tvModeSingle` and by overlay listeners; every switch logs `FirebaseEvent.Photo_Phototype_Click` with `photoType=single|multiple` (+ `source` when from overlay drag) (ScanFragment.java:147-165, 450-471, 861-896).
- Single mode: `maskedNewSelectView` visible, `gridOverlayView`+`ocrTensorFlow` hidden (ScanFragment.java:872-877).
- Multiple mode: hint text `R.string.auto_solve_all_questions`, grid + TFLite views visible (ScanFragment.java:880-895).
- `croupTest` (an int experiment field) switches layout: 1 → AI-crop mode (mask visible, gestures disabled, gets `ScaleGestureDetector`); 3 → `ocrTensorFlow` visible, mask hidden, touch on preview; default → mask visible, gesture enabled (ScanFragment.java:490-520; logged as "初始化ocr识别模型" = initialize OCR recognition model). `croupTest` value source not found in this fragment (likely a debug/experiment setter) — remaining unknown.
- `NewHomeExperiment.initialize()` swaps in the `solveToolbar` UI (close/history/chat/calculator buttons, insets handling) (ScanFragment.java:672-717).

### 1.3 Camera + zoom + flash (observed)
- `CameraManager` (`ui/main/scan/CameraManager.java`, CameraX) started on resume after permission check `XXPermissions.isGranted(context, "android.permission.CAMERA")` (ScanFragment.java:378-387, 911-921).
- Pinch-zoom via `ScaleGestureDetector` clamped to `cameraManager.minZoomRatio..maxZoomRatio` (ScanFragment.java:523-561).
- Flashlight toggle: `cameraManager.toggleFlashlight()` tints `icBottomRight` yellow `c_fec300` when on (ScanFragment.java:223-236); tint reset on resume (ScanFragment.java:816).
- Take-photo: `PhotoProcessor.createPhotoFile()` → `cameraManager.takePhoto(file, onSuccess, onError)`; success logs "拍照耗时" (photo time) and calls `G(path, startPhotoTime)`; failure shows `R.string.try_again` toast (ScanFragment.java:347-360, 768-794).

### 1.4 Permission handling (observed)
- On shutter click: if `hasPermission` → proceed (`h0()` loading animation + `m0()` takePhoto) + log `Photograph_TakePhoto_Click` with `QNumber=single|multiple`, `isTryMultiplePhoto=true`, `FreeLimit=""`; else delegate to `MainActivity.showRequestPermissionDialog()` (ScanFragment.java:238-250).
- Permission re-checked every `onResume` (ScanFragment.java:812-834).

### 1.5 Capture-time animations (observed)
- Shutter loading: `btnSave` hides, `btnSaveLoading` shows and spins via `ValueAnimator 0→360°`, 1000 ms, `LinearInterpolator`, infinite repeat (ScanFragment.java:598-631); cancelled + hidden in `I()` (ScanFragment.java:434-443) and on `onDestroyView` (ScanFragment.java:796-808).
- Gallery: `ActivityResultContracts.PickVisualMedia` (ImageOnly). If the system photo picker is unavailable, sets `AppOpenAdHotStartHandler.setSkipNextShow("去相册选取照片，回来不用展示")` (skip app-open ad on return) then launches; logs `Photograph_Upload_Click` and `Question_PhotoSubmit` (ScanFragment.java:252-257, 322-327, 581-590).
- On return from OCR (`isToOcrActivity`), crop mask resets `resetToOriginalSize()` (ScanFragment.java:817-819, 593-595).

### 1.6 Hand-off to OCR (observed)
`dispatchJump(oPath, cPath, isPhoto, cropRect)` → `OcrActivityV9.launch(activity, oPath, cPath, true, cropRect, isMultipleMode)` + analytics `V9_OCR_Launch` + **`SolveStreamHelper.INSTANCE.preRequestHost()`** (DNS/TLS pre-warm for the solve stream, observed call at ScanFragment.java:850-858).

---

## 2. On-device question detection (TFLite) — `ScanAIUtil`

File: `ui/main/scan/ScanAIUtil.java` (Kotlin `ScanAIUtil.kt`, object). All observed.

### 2.1 Models
- `tflite/single_float32.tflite` — used by `startAICrop()` (single-question mode) (ScanAIUtil.java:458).
- `tflite/full_page_float16.tflite` — used by `detectFullPageFloat16()` (multiple-question "whole-page" mode) (ScanAIUtil.java:323-327).
- `tflite/single_float16.tflite` — referenced only by `startAICropFor16()` (a float16 A/B test path; also dumps the 640×640 preprocessed bitmap as `<name>_flite16.png` next to the source file for debugging) (ScanAIUtil.java:590-620). This file is NOT in assets/tflite per ANALYSIS-STATE.md (only full_page_float16 + single_float32), so this path would fail — inferred test-only.

### 2.2 Inference details (observed, identical structure in both paths)
- Input bitmap: `BitmapFactory.decodeFile` → `createScaledBitmap(640, 640, true)`.
- Byte buffer: direct, `4915200` bytes = 640×640×3×4 (float32 RGB), pixel loop `y` outer, `x` inner, channels R,G,B each `pixel/255.0f`, `ByteOrder.nativeOrder()` (ScanAIUtil.java:165-188, 435-452).
- Output tensor: `float[1][300][6]` — per-detection `[x1, y1, x2, y2, confidence, classId]` (ScanAIUtil.java:189-197, 453-461). (The API layer converts to `DetectionBox{x,y,w,h,confidence,classId}` center-format: x=(x1+x2)/2, y=(y1+y2)/2, w=x2-x1, h=y2-y1 — ScanAIUtil.java:471.)
- Confidence thresholds: `>= 0.2f` for full-page model, `> 0.2f` for single model (ScanAIUtil.java:204, 466).
- Model load: memory-mapped from assets via `AssetFileDescriptor` (`d(context, modelPath)`) (ScanAIUtil.java:282-319).

### 2.3 DetectionBox + NMS ("optimize_boxes") (observed)
- `DetectionBox(float x, float y, float w, float h, float confidence, int classId)`; `g()` returns corner format `[x-w/2, y-h/2, x+w/2, y+h/2]`; `a()` = area `w*h` (ScanAIUtil.java:48-135).
- NMS `e(List<DetectionBox>)` (ScanAIUtil.java:329-414): for each surviving box, gathers boxes where **either** (a) small box fully contained in big box (`c()`: all 4 corners inside, ScanAIUtil.java:278-280) **or** (b) `IoU-like overlap / smallBoxArea > 0.5`. Then survivor-vs-challenger keeps the **higher-confidence** box and suppresses the other(s). Note this is overlap-area-over-small-area, not classic symmetric IoU — observed at ScanAIUtil.java:359.
- Full-page model: NO NMS — simply picks the single best-confidence box among detections `conf>=0.2`, coerced to `[0,640]`, multiplied by 640 to pixel coords, then scaled back to original bitmap coordinates via `origWidth/640`, `origHeight/640` (ScanAIUtil.java:201-244). Returns `null` + log "未检测到任何框" (no box detected) if none.
- Single model: raw detections → NMS → best-confidence box → mapped to original coordinates (ScanAIUtil.java:461-553). Extensive debug logging ("最佳框(归一化)" = best box normalized, "640坐标", "原图坐标" = original-image coords) (ScanAIUtil.java:505-550).

### 2.4 Photo pre-processing (PhotoProcessor) (observed)
File: `ui/main/scan/PhotoProcessor.java`.
- Constants: `MAX_IMAGE_SIZE = 2400`, `MAX_CROPPED_SIZE = 1280` (PhotoProcessor.java:42-43). Cache dir `<filesDir>/solvely/crop` (PhotoProcessor.java:57-64).
- `processAndResizeImage(path, maxSide=2400)`: decode bounds, downscale to ≤2400 (`inSampleSize` power-of-2 + scale), save as `resized_*.jpg` JPEG q90, delete original; failures log `Ocr_Fail_Process_Image` (PhotoProcessor.java:475-589).
- `ensurePortraitOrientation(path, expectPortrait)`: reads EXIF orientation; rotates 90° when actual orientation ≠ expected (expected = `previewWidth > previewHeight` → landscape expectation, ScanFragment.java:245-251), saves `rotated_*.jpg`, sets EXIF `Orientation=1`, deletes original; failure analytics `Ocr_Fail_Ensure_Orientation` (PhotoProcessor.java:329-394).
- `getCropRectF(path, viewRect, viewW, viewH, maxSide=1280)`: maps the user's crop rect from preview coordinates to image pixels; failure analytics `Ocr_Fail_Crop_RectF` (PhotoProcessor.java:398-471).
- `cropAndResizeImage(path, rect, viewW, viewH, maxSide=1280)`: crops + resizes to ≤1280, saves `cropped_*.jpg` JPEG q90, returns `(croppedPath, cropRectInImagePixels)` (PhotoProcessor.java:203-326).

### 2.5 Post-capture pipeline (ScanFragment$handlerPhotoV1$1) (observed)
Coroutine flow (ScanFragment$handlerPhotoV1$1.java:202-623):
1. `PhotoConfig.getPhotoSize()` (default 2400) → `processAndResizeImage`.
2. Re-decode bounds; **if still >2400×2400 → toast `try_again` + analytics `Ocr_Fail_Over_Size`, abort** (lines 230-335).
3. `ensurePortraitOrientation`.
4. If `isMultipleMode` (整页拍 = whole-page shot): log `Multiple_Photo_Submit`; on IO dispatcher run `ScanAIUtil.detectFullPageFloat16` (cropRect$1.java:41); then on main: log `photo_submit_time` with `mode=multiple, detection_time, box_count ("1" if box else "0")` and `dispatchJump(orientedPath, "", isPhoto=true, cropRect)` (AnonymousClass1, lines 74-84).
5. If single mode: run `ScanAIUtil.startAICrop` (cropRectF$1.java:41); log `photo_submit_time` `mode=single`. **On `null` (no detection): fallback "降级到使用裁剪框" (degrade to crop frame) → `PhotoProcessor.getCropRectF(path, frameBounds, previewW, previewH)` using the user's on-screen crop box** (lines 299-321).
6. Any exception: analytics `Ocr_Fail_Handler_Photo` + hide shutter spinner + toast `try_again` (lines 609-622).
- Note: in single mode the **full-size** oriented image is passed as `oPath` with the detection rect as `cropRect`; the actual crop (`cropAndResizeImage`) happens downstream in OcrActivityV9 (inferred from signature; confirmed below once OcrActivityV9 read).

---

## 3. OCR screen — `ui/ocr/v9/OcrActivityV9.java` + ViewModels

### 3.1 OcrActivityV9 (activity, 811 lines decompiled; Kotlin 547 lines) — observed
- Launch gate: if `UserManager.getUserInfo() == null` → `LoginManager.jumpToLoginPage(LoginInFrom.HOME)` instead of OCR (OcrActivityV9.java:129-135).
- Intent extras (Companion.launch, OcrActivityV9.java:129-150): `oPath` (oriented image), `cPath` (optional pre-cropped), `fromScan`, `isMultipleMode` (optional), `cropRect` as `float[4]` (left/top/right/bottom — the detection box in original-image pixels from ScanFragment).
- `initView`: **preloads `TeXViewPreloader` types V4 and V3** during OCR (math renderer warm-up, OcrActivityV9.java:736-742); `initArgs` → if `originalPath` empty → toast `solvely_fail` + finish; else `b0()` sets up the crop page and logs `photo_crop_confirm_page` (OcrActivityV9.java:758-684).
- Crop UI: `ActivityOcrBinding` with `groupOldOcr` hidden and `multiPhotoOcrCropView` (`ui.view.MultiPhotoOcrUCropView`) visible. Input URI = original file, output URI = `<nameWithoutExt>` + `OcrUCropView.CROP_LAST_NAME` sibling file (OcrActivityV9.java:664-724). Callbacks: `onAddMoreClick` → `X()`; `onCancel` → finish; `onConfirmCrop(path)` → `viewModel.onCropConfirmed(path, solveVMV3)`; `onConfirmCropFail` → toast `solvely_fail` + "裁剪失败" log (OcrActivityV9.java:690-713).
- AI model selection in crop view: `setOnAISelectCallback(isAvailable, modelName)` → if model locked and `modelName != MoreAIType.Solvely` → `VipBuyMoreAIActivity(FROM_OCR_MODEL_LIST)` (OcrActivityV9.java:714-718, 385-391). `setOnLockedClickCallback` → `VipBuyMoreAIActivity(FROM_OCR_MULTIPLE_LIMIT)` (OcrActivityV9.java:719-723, 394-397). `multiPhotoOcrCropView.setMultiplePhotoLocked(false)` unlock fn `O()` (OcrActivityV9.java:643-645), `setBuyStatus` on VIP purchase LiveEventBus (OcrActivityV9.java:350-353, 770-774).
- Add-more (multi-photo): `X()` logs `Photograph_Add_More_Click`, reads `originalPath`, `cropRectInImage`, `isGuideTextHidden` from crop view, then `cropForAddMore { croppedPath -> MultiPhotoActivity.createIntent(this, originalPath, croppedPath, fromScan, isMultipleMode, cropRectInImage, guideTextHidden) }` via `multiPhotoLauncher`; MultiPhotoActivity returns result code **100** → OcrActivityV9 finishes (OcrActivityV9.java:348-371, 647-661).

### 3.2 OCR success → ad/VIP gate → detail (observed)
`UiEvent.OcrSuccess` handler `Q()` (OcrActivityV9.java:196-207, 263-307):
1. `dismissLoading()`, generate random UUID session id.
2. **Plus user → straight to `a0()`** (no ad).
3. Non-plus: `UpgradePopupManager.shouldShowUpgradePopup()`; if eligible and NOT US region (`App.getQsViewModel().isUS()`) → show upgrade popup (callbacks: buy → `VipBuyMoreAIActivity("ocr")` + `OCR_Plus_Entry_Click`; watch-ad → `OCR_Plus_Entry_Ad_Solve_Click`; dismiss → if not watchAdClick log `OCR_Plus_Entry_Close_Click` then show interstitial; show → `isShowVipDialog=true`) + `OCR_Plus_Entry_Show` (OcrActivityV9.java:270-305).
4. US / not eligible → `ads_int_scan_finished` + `Intmode_Int_Scan_Finished(sessionId)` → `f0(sessionId)` shows `OcrAdExperimentHelper` interstitial (AdPosition.Ocr, AdType.INTERSTITIAL; BidSession decorated params; full funnel `Intmode_Int_Request_Sent / Load_Fail / Load_Success / Show_Success / Clicked / Show_Fail / Closed / show_to_close_time / Show_Reject(Freq_30s)`), then navigates on close/fail (OcrActivityV9.java:322-488).
5. `SolveBackAdHelper.loadAds()` preloads the back-ad regardless (OcrActivityV9.java:306).
- `a0()` (OcrActivityV9.java:374-382): requires `activeQuestionId` + `activeAnswerId` → `SolveyStreamDetailActivityV9.launch(this, questionId, answerId, croppedPath, fromScan, isMultipleMode)` + finish. On `onResume`, if `isShowVipDialog && isBuySuccess` → `a0()` too (OcrActivityV9.java:805-810).

### 3.3 UiEvent state machine (observed)
`OcrActivityV9ViewModel.UiEvent` sealed class (OcrActivityV9ViewModel.java:78-405): `ShowToast(resId)`, `OcrSuccess(questionText?)`, `OcrError(Throwable)`, `ShowOcrFailDialog`, `ShowOcrFuzzyEditor(questionText, suggestions)`, `ShowOcrSupplementSheet`, `ShowNetworkErrorDialog`. Emitted via `MutableSharedFlow` (extraBufferCapacity 0) collected `collectLatest` in `createObserver` (OcrActivityV9.java:156-256). Activity handlers (OcrActivityV9.java:196-219): OcrSuccess→Q(), OcrError→dismissLoading, ShowOcrFailDialog→MaterialDialog (`R.string.no_valid_content` message + `R.string.retake_photo` button; dismiss → `deleteCurrentOcrData` + finish; analytics `ocr_fail_pop`, `ocr_fail_pop_up_retake_click`, `Photograph_OCR_Fail_Retake`) (OcrActivityV9.java:507-561), ShowOcrFuzzyEditor→`OcrFuzzyEditorDialog.newInstance(questionText, suggestions)` tag "ocrFuzzyEditor" → Solve → `retryWithFuzzyQuestion` (OcrActivityV9.java:563-582), ShowOcrSupplementSheet→`OcrSupplementSheetFragment` tag "ocrSupplementSheet" (analytics `incomplete_popup_show`; Solve → `resumeWithInstructions(instructions)` + `incomplete_solve_click` with `has_instruction`; Skip → `resumeWithInstructions(null)` + `incomplete_skip_click`) (OcrActivityV9.java:584-635), ShowNetworkErrorDialog→`OcrFailDialog` ("disconnected"/"you_are_currently_offline"/"try_again", Next→`retryOcrRequest`, Back→dismiss; tag "ocrNetFailDialog") (OcrActivityV9.java:778-798).

### 3.4 Solve start (`OcrActivityV9ViewModel`) (observed)
- `onCropConfirmed(cropPath, solveVM)` (OcrActivityV9ViewModel.java:718-726): validates file exists else toast `solvely_fail`; `updateCroppedPath` → `q(solveVM)`.
- `q()` = start solve (OcrActivityV9ViewModel.java:752-768): `solveViewModel.cleanup()`; **`questionId = AppResolveDetailViewModelV3.generateQuestionId()`; `answerId = questionId + "#" + System.currentTimeMillis()`**; log `Question_RequestOCR(questionId, answerId)`; launch `startSolveInternal` on IO.
- `startSolveInternal` (OcrActivityV9ViewModel$startSolveInternal$1.java:107-181): `renderProtocol = SolveAIModelConfig.renderProtocolForNewSolve()` → `setCurrentRenderProtocol`; insert Room `SolvedProblem` (version tag "v9", renderProtocol, isLocal=true flags); pick AI type: plus → `SolveAIModelConfig.normalizeRememberedModel(Preferences KEY_USER_SELECT_AI_TYPE, shouldEnableMultiModelForRenderProtocol)`, non-plus → `MoreAIType.Solvely`; insert `AnswerAttemptEntity` (status flags 1/0, model=value, timestamps); then on main: if `fromScan` show "analyzing" loading → `solveViewModel.streamSolveV9Data(imagePath, null, buildRequestBean(questionId, answerId, aiType))` → `startObserveSolveEventsBase`. Exceptions → `p(CLIENT_ERROR, message)`.
- `buildRequestBean` (OcrSolveBaseViewModel.java:639-654) constructs `SolveV9RequestBean(questionId, answerId, preferredSolveLanguage?, "standard", plus? "unlimited" : "ad", …, "false", MoreAIType.toRealValue(aiType), …, language, …, systemLanguage, …, currentRenderProtocol)`; attaches Adjust `adid` and user `deviceId=userId`. Fields: source="standard", ai_limit="unlimited"/"ad", renderProtocol (routes server output format).
- Solve events: `SolveDetailV9Event` `InitEvent` (logs `Photograph_Upload_Submit` + `Photograph_TakePhoto_sublit` if fromScan else `Photograph_Upload_Submit_new` — OcrActivityV9ViewModel.java:620-628), `OcrEvent` (sets currentQuestionText, logs `OCR_recognition_time(use_time)` + `OCR_recognition_success`, cancels prior solveEventJob, relaunches handler — OcrActivityV9ViewModel.java:570-581, 710-716), `ErrorEvent` (cancels job; non-SERVER_ERROR → `p(errorType, contentSection ?: statusCode)`; SERVER_ERROR → if `shouldHandleFineGrainedOcrError()` (renderProtocol==COMPAT_V1 && CompatRenderRouteConfig.shouldUseCompatRenderer) map `OcrErrorCode.FUZZY` → fuzzy-editor flow, `OcrErrorCode.INCOMPLETE` → supplement sheet; else `p(...)`; `p()` also `reportSolveFail` (SNAnalytics `solveFailWithUserConnect` for CLIENT_ERROR / `solveFailWithGPTTimeOut`), `handleOcrFail` analytics (`Photograph_OCR_Fail` errorType=netError|serverError + `Purchase_TryToPurchase trigger=Photograph PurchaseStatus=OcrFail` — an OCR-failure→VIP-purchase-trigger funnel), `deleteCurrentOcrData`, nulls out IDs, resets render protocol 

---

## 4. Answer Detail Screen V9 — `SolveyStreamDetailActivityV9` + `AnswerAttemptFragmentV9`

*Observed from class metadata (full Kotlin symbol tables), field declarations, and targeted code reads. Layout: `ActivitySolveyStreamDetailV9Binding`; base `BaseActivity<SolveDetailV9ViewModel, …>`; implements `SolveDetailHelper`.*

### 4.1 Screen architecture

- **One activity, one attempt per page**: `AnswersPagerAdapterV9` (ViewPager2) hosts one `AnswerAttemptFragmentV9` per solve attempt ("attempt" = each model answer/re-answer). `getAttemptCount()`, `updatePagerHeightForCurrentPage`, `setPagerHeightWrap` — pager height is measured per page via `heightCalculationObserver` (OnGlobalLayoutListener) with a `heightCalculationTimeoutRunnable` guard.
- **Multi-photo**: `MultiPhotoImageAdapter` + `multiPhotoPageChangeCallback` — multi-question scans render multiple source images; `loadMultiPhotoImages`; `isMore3Question` flag for >3 questions.
- **Header/collapse**: AppBarLayout with `appBarExpandWaitListener` (OnOffsetChangedListener) — collapsing toolbar pattern.
- **Auto-scroll**: during streaming the content auto-scrolls (`autoScrollEnabled`, `addScrollBottomListener`, `scrollOuterToBottom`); user touch disables it (`dispatchTouchEvent`, `touchStartX/Y`, `SCROLL_THRESHOLD`, `isScrolling`).
- **Bottom ask bar**: `showBottomAsk` / `disableBottomAsk` — the follow-up input entry (`SolvelyInputView` in layout); `layoutSendAskWasVisibleBeforeExpand` preserves state when the thinking card expands.
- **Render monitoring**: `monitor/SolveRenderMonitoringCoordinator` + `RenderProcessGoneParams` + `SolvePageLeaveParams` — the activity reports render health (WebView process gone, page leave timing: `mPageCrateTime`, `backTime`, `foregroundTime`, `mPageShowFinalTime`). `onCompatWebViewRenderProcessGone(didCrash)` handles renderer crashes.
- A `GLSurfaceView` field exists (legacy graph surface).

### 4.2 Streaming state machine (`SolveDetailV9Event` sealed class)

Events emitted by `AppResolveDetailViewModelV3` (which owns `streamSolveV9Data`/`streamReSolveV9Data`, `parseAndEmitV9Event`, `persistEvent`, `saveStreamingDataToDatabase`, `uploadLastToken`):

| Event | Meaning / UI reaction |
|---|---|
| `InitEvent` | Request started (logs `Photograph_Upload_Submit`) |
| `OcrEvent` | OCR text arrived → sets question text, logs `OCR_recognition_time` |
| `QuestionTypeEvent` | Question classified (single/multiple choice, etc.) → `handleQuestionTypeEventInternal` |
| `ThinkingEvent` | Reasoning stream → `ThinkingView` shows/updates (`appendThinkingContent`) |
| `SolvingEvent` | Main solution stream; **sub-events**: `SolvingGraphEvent`, `SolvingQuestionSingleEvent`, `SolvingQuestionMultipleEvent`, `SolvingChartStepsEvent`, `SolvingMarkdownEvent` |
| `DoneEvent(timestamp)` | Solve complete → `onSolvingCompleteEvent`, `syncThinkingViewForAnswer` |
| `ErrorEvent` | `handleErrorEvent` → retry/fail UI |

### 4.3 Content data model (`V9StreamResponse` component tree)

`V9StreamData`/`V9SolvingData` decompose into typed components (all observed as classes):
`V9Question` (with `V9QuestionSingle`/`V9QuestionMultiple` + `*Data`; option-style data mapped to `ArtSingleSelectAnswerInfo`/`ArtMoreSelectAnswerInfo`), `V9ThinkingComponent(s)` (reasoning cards), `V9Step` + `V9QuestionsStepStyle` (solution steps with style variants), `V9FinalAnswer(Data)`, `V9Explanation`, `V9MisExplanation` (why a chosen option is wrong — MCQ explanations), `V9ImageGallery`, `V9AnimatedIllustration`, `V9AnswerChemistryPic(Data)` (chemistry structure images), `V9VideoEntry` (explainer video entries), `V9OthersData`, plus `V9MultipleQuestion` (page-of-questions). `V9EventType` enumerates content sections (e.g. `ContentSection.QUESTION_TYPE`).

### 4.4 The dual render engine (native web TeX + compat H5)

`AnswerAttemptFragmentV9` fields expose a **strategy-based render pipeline**:
- `texViewV4` (`app/util/TeXViewV4`, 1,358 lines) — the primary math renderer: a WebView-based TeX engine (flutter_tex runtime) with a `texBridgeAdapter` (render/bridge) and a **`monitoringTexBridgeAdapter`** (render health wired into every TeX callback).
- **Render strategies** (`render/strategy/RenderStrategy`, chosen by `q0(problem)`) with `CompatRenderWhitelist`, `CompatRenderRouteConfig` — a **"compat" H5 renderer** (route/strategy/mapper/adapter packages: `CompatSolveContentMapper`, `CompatRenderMeta`, `CompatRenderMedia`, `HistoryCompatPayloadRoute`, `HistoryCompatPayloadDecision`, `StreamingSolvingRenderAdapter`, `SolvingEventRenderAdapter`, `HistoryPayloadRenderAdapter`). Streaming content is mapped to H5 payloads (`p0(...)` builds `JSONObject` payloads per `ContentSection`) and dispatched (`onCompatRealPayloadDispatched`), with per-section analytics (`onCompatH5Analytics`).
- Legacy path still present: `renderLegacyStemSolvingResult`, `renderLegacyHistoryMarkdownOrGraphQuestion` — history items render either as markdown or interactive graph (RawGraphData → `graphMarkdownContentBuilder`, `markdownContentBuilder` StringBuilders stream-incrementally).
- `TeXViewV4` features: `showFinalAnswerBreathingLight()` / `stopFinalAnswerBreathingLight()` — a **breathing glow animation on the final answer** (shown once per attempt, `hasShownBreathingLight` guard), typing-complete callbacks (`onTypingComplete`), chemistry copy, step-ask buttons (`onStepAskClick`, `onH5StepAsk`), ask-history (`onAskHistoryClick`).

### 4.5 ThinkingView (the "reasoning" card — custom `ConstraintLayout`)

- Collapsible card with **expand/collapse listeners** that disable outer scrolling while expanded (`expandedScrollDeltaPx`).
- Rotating **title ticker** (`titleList`, `tickerRunnable`, `tickerIndex`) + elapsed **thinking timer** (`elapsedSeconds`, `timerRunnable`, `setThinkingTime`).
- **`lottieThinkingTitle` Lottie** plays an infinite animation in the title (`thinkingTitleLottieAsset`, `setRepeatCount(-1)`); rotate animator (`rotateAnimator`, ObjectAnimator+LinearInterpolator) spins the thinking icon.
- Multi-model variant: `isMultiModelThinkingTitle` switches title set/Lottie.
- Thinking content rendered in `TeXViewV3` (`texViewThinking`) with **debounced streaming** (`renderDebounceDelay`, `pendingRenderRunnable`, `lastSentLength`) — renders only every N ms while tokens stream.
- `showWaitState(onComplete, maxWaitTime)` — waiting-for-server state with timeout; `ThinkingStatus` enum drives force-transitions.

### 4.6 Multi-model answer comparison & paywall

- `multiModelOptions: List<ModelOption>`, `selectedModelIndex`, `currentSolvingModel`, `SolveModelSelectorPopup` (bottom popup to switch AI model), `MoreAIType` enum maps model IDs (`B0/A0`).
- Gating: `performReAnswerForMoreAI` + `pendingModelAfterPaywall` — selecting a premium model without VIP routes to `VipBuyMoreAIActivity` (`vipBuyMoreLauncher`) and remembers the choice; `FreeUserWatchAdDialog` offers watch-ad-as-alternative; `G0(...)` decides.
- `loggedMultiModelResultAnswerIds` dedupes the "multi-model success" analytics per answer.
- **US answer occlusion**: `isUSOcclusion` (set from `QSViewModel.isUS()`), `isNeedShowAnswerOcclusion`, `setLayoutAnswerOcclusion(visible)` — for free US users the final answer region is covered by `layoutAnswerOcclusion` (blur/lock overlay) with `occlusionAdjustListener` repositioning on layout changes and `pendingOcclusionRestore` after purchase. Non-US free users get ads instead.

### 4.7 Feedback, re-answer, review

- `AnswerFeedbackButtonsView` (`answerFeedbackButtons` binding): thumbs per attempt → `setFeedback(attemptNo, selectedTags, userInput, imageUris, isHaveSubmit)`; `uploadUserFeedBack`; feedback state synced (`syncFeedbackState`).
- **Re-answer**: `ReAnswerDialog` (`onReAnswer(questionId, selectedTags, userInput, imageUris)`, `onSubmitAndReAnswer`, `onSubmitOnly`) — users can add text and *images* to refine the answer; creates a new attempt (same question, new answerId).
- Review cadence: `showReviewDialog` (GoodReviewDialogV2 wired from MainViewModel: after 3 solves / 7 days / 30 days).

### 4.8 Media attachments on answers

- `AnswerAttemptV9ViewModel` drives **server-generated media**: `requestQuestionVideoGeneration` + `applyQuestionVideoGeneratorResult` + `requestQuestionVideoCoverGeneration` (`html/video/generator`, `html/cover/generator`), `requestQuestionVisualsGeneration` (`visuals/generator`), `requestVisualAnnotationGeneration`, `updateQuestionImageStatus`, `updateQuestionVideoGeneratingStatus` — all async with status flags in Room (`html_video_status`, `html_image_status`).
- Fullscreen viewers (`ui/detail/v9/media/`): `AnimatedVideoFullscreenActivity`, `QuestionVideoFullscreenActivity` (with `IllustrationVideoHelper`, `StudyGuideVideoViewModel`), `ImageGalleryFullscreenActivity` + adapter + `ImageGalleryItem` + `ZoomableImageView`, `VisualAnnotationFullscreenActivity` (+ `VisualAnnotationParser`, `VisualAnnotationItem`, `VisualAnnotationBoundingBox`, `VisualAnnotationPhotoView` — annotated image with tappable boxes; `openVisualAnnotationFullscreen`, `visualAnnotationLauncher`), `ChartFullscreenActivity`, `TableFullscreenActivity`, legacy `GraphActivity` (JSXGraph via H5).
- `scheduleQuestionMediaPrefetch` pre-downloads media while the user reads.

### 4.9 Follow-up chat & history

- `toAskForMsg(msg)` / `jumpToSolveAskWithCommand(command, from)` — hand off to `SolveAskActivity` with context (question + attempt); `checkAndShowAskHistory` restores prior conversation.
- `compatShowFollowUpHistory` renders past follow-ups inline in compat mode; `HomeHistoryChatActivity` (main tab) lists chat-style history.
- Follow-up unlock: `followup_unlock.json` Lottie (see docs/08) plays when the free-tier follow-up becomes available.

### 4.10 SolveAskActivity (chat screen, 1,336 lines + VM 2,076)

- Conversation list from Room (`ProblemConversation`/`ProblemMessage`, `ConversationWithMessages`), ViewHolder cache, incremental `renderedMessageCount`, `autoScrollEnabled` with touch-detection (same pattern as detail).
- Streaming latency analytics: first-token/last-token tracking (`isReportFirstToken`, `isReportLastToken`, `startRequestTime`) — TTFT/TTLT measurement.
- `adPosition` — the ask screen hosts ads (for free users, under the composer).
- Fast-mode actions from string resources: `ask_fast_explain_step` ("Explain step"), `ask_fast_wrong_step` ("Wrong step") — one-tap follow-up chips on step cards; `hasRecordedFollowupUsage` tracks the per-solution follow-up quota.

### 4.11 Known remaining unknowns (solve pipeline)

- Exact SSE frame format of `v10/question/status` (client parses via `AppResolveDetailViewModelV3.parseAndEmitV9Event`; raw wire format not dumped).
- `croupTest` experiment values (ScanFragment crop-UI variants).
- RenderStrategy selection details per renderProtocol value (COMPAT_V1 vs v9 JSON).
