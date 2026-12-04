package com.mathsolvenow.panda.ui.multiphoto;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.LinearLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.camera.view.PreviewView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogBehavior;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.lifecycle.LifecycleExtKt;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.Glide;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.ad.ADShowRejectReason;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdType;
import com.mathsolvenow.panda.app.ad.OcrAdExperimentHelper;
import com.mathsolvenow.panda.app.ad.SolveBackAdHelper;
import com.mathsolvenow.panda.app.ad.cloudx.bid.BidSession;
import com.mathsolvenow.panda.app.ad.manager.AdCallbacks;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.databinding.ActivityMultiPhotoBinding;
import com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.ui.main.MainActivity;
import com.mathsolvenow.panda.ui.main.scan.CameraManager;
import com.mathsolvenow.panda.ui.main.scan.PhotoProcessor;
import com.mathsolvenow.panda.ui.ocr.v9.OcrFuzzyEditorDialog;
import com.mathsolvenow.panda.ui.ocr.v9.OcrSupplementSheetFragment;
import com.mathsolvenow.panda.ui.vip.UpgradePopupManager;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.UCropView;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MultiPhotoActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 g2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001gB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0005J'\u0010+\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010#2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020#0)H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010.\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010\u0005J\u000f\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020\u000bH\u0014¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\u00062\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0006H\u0014¢\u0006\u0004\b6\u0010\u0005J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0005J\u000f\u00108\u001a\u00020\u0006H\u0014¢\u0006\u0004\b8\u0010\u0005R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R \u0010E\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020B0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010\"R\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u001e\u0010W\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010\"R\u0016\u0010[\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010\"R\u0016\u0010]\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010\"R\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020c0b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010e¨\u0006h"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityMultiPhotoBinding;", "<init>", "()V", "", "v0", "l0", "i0", "W0", "", "selected", "X0", "(Z)V", "R0", "Landroid/net/Uri;", "uri", "e0", "(Landroid/net/Uri;)V", "", "index", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoItem;", "item", "z0", "(ILcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoItem;)V", "y0", "k0", "W", "X", "P0", "j0", "Y", "A0", "Z", "", "sessionId", "C0", "(Ljava/lang/String;)Z", "g0", "questionText", "", "suggestions", "K0", "(Ljava/lang/String;Ljava/util/List;)V", "M0", "I0", "Y0", "navigationBarContrastEnforced", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "onResume", "createObserver", "onDestroy", "Lcom/mathsolvenow/panda/ui/multiphoto/PhotoThumbnailAdapter;", "a", "Lcom/mathsolvenow/panda/ui/multiphoto/PhotoThumbnailAdapter;", "thumbnailAdapter", "Lcom/mathsolvenow/panda/ui/main/scan/CameraManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/main/scan/CameraManager;", "cameraManager", "", "Lcom/yalantis/ucrop/view/UCropView$CropState;", "c", "Ljava/util/Map;", "cropStates", "Landroid/graphics/RectF;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/graphics/RectF;", "firstCropRect", "e", "firstGuideTextHidden", "Landroid/os/Handler;", "f", "Landroid/os/Handler;", "mainHandler", "Ljava/util/concurrent/atomic/AtomicInteger;", "g", "Ljava/util/concurrent/atomic/AtomicInteger;", "pendingCropJobs", "Lkotlin/Function0;", "h", "Lkotlin/jvm/functions/Function0;", "onAllCropsComplete", "i", "isBuySuccess", "j", "isShowVipDialog", CampaignEx.JSON_KEY_AD_K, "isWatchAdClick", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$NavigateToDetail;", "l", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent$NavigateToDetail;", "pendingNavigateEvent", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/PickVisualMediaRequest;", "m", "Landroidx/activity/result/ActivityResultLauncher;", "pickImageLauncher", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiPhotoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiPhotoActivity.kt\ncom/mathsolvenow/panda/ui/multiphoto/MultiPhotoActivity\n+ 2 MaterialDialog.kt\ncom/afollestad/materialdialogs/MaterialDialog\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,914:1\n362#2,4:915\n1#3:919\n*S KotlinDebug\n*F\n+ 1 MultiPhotoActivity.kt\ncom/mathsolvenow/panda/ui/multiphoto/MultiPhotoActivity\n*L\n882#1:915,4\n*E\n"})
public final class MultiPhotoActivity extends BaseActivity<MultiPhotoViewModel, ActivityMultiPhotoBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int RESULT_SOLVE_STARTED = 100;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public PhotoThumbnailAdapter thumbnailAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public CameraManager cameraManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public RectF firstCropRect;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean firstGuideTextHidden;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onAllCropsComplete;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean isBuySuccess;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isShowVipDialog;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isWatchAdClick;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public MultiPhotoViewModel.UiEvent.NavigateToDetail pendingNavigateEvent;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, UCropView.CropState> cropStates = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger pendingCropJobs = new AtomicInteger(0);

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<PickVisualMediaRequest> pickImageLauncher = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.multiphoto.e
        public final void onActivityResult(Object obj) {
            MultiPhotoActivity.h0(this.a, (Uri) obj);
        }
    });

    /* JADX INFO: compiled from: MultiPhotoActivity.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0014¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoActivity$Companion;", "", "<init>", "()V", "EXTRA_ORIGINAL_PATH", "", "EXTRA_FIRST_CROP_PATH", "EXTRA_FROM_SCAN", "EXTRA_IS_MULTIPLE_MODE", "EXTRA_FIRST_CROP_RECT", "EXTRA_FIRST_GUIDE_TEXT_HIDDEN", "RESULT_SOLVE_STARTED", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "originalPath", "firstCropPath", "fromScan", "", "isMultipleMode", "firstCropRect", "Landroid/graphics/RectF;", "firstGuideTextHidden", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Landroid/graphics/RectF;Z)Landroid/content/Intent;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMultiPhotoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiPhotoActivity.kt\ncom/mathsolvenow/panda/ui/multiphoto/MultiPhotoActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,914:1\n1#2:915\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull String originalPath, @NotNull String firstCropPath, boolean fromScan, @Nullable Boolean isMultipleMode, @Nullable RectF firstCropRect, boolean firstGuideTextHidden) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(originalPath, "originalPath");
            Intrinsics.checkNotNullParameter(firstCropPath, "firstCropPath");
            Intent intent = new Intent(context, (Class<?>) MultiPhotoActivity.class);
            intent.putExtra("original_path", originalPath);
            intent.putExtra("first_crop_path", firstCropPath);
            intent.putExtra("from_scan", fromScan);
            if (isMultipleMode != null) {
                intent.putExtra("is_multiple_mode", isMultipleMode.booleanValue());
            }
            if (firstCropRect != null) {
                intent.putExtra("first_crop_rect", firstCropRect);
            }
            intent.putExtra("first_guide_text_hidden", firstGuideTextHidden);
            return intent;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoActivity$createObserver$1, reason: invalid class name */
    /* JADX INFO: compiled from: MultiPhotoActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoActivity$createObserver$1", f = "MultiPhotoActivity.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoActivity$createObserver$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MultiPhotoActivity.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoActivity$createObserver$1$1", f = "MultiPhotoActivity.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ MultiPhotoActivity this$0;

            /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoActivity$createObserver$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: MultiPhotoActivity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$UiEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoActivity$createObserver$1$1$1", f = "MultiPhotoActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C00531 extends SuspendLambda implements Function2<MultiPhotoViewModel.UiEvent, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ MultiPhotoActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00531(MultiPhotoActivity multiPhotoActivity, Continuation<? super C00531> continuation) {
                    super(2, continuation);
                    this.this$0 = multiPhotoActivity;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static final void d(MultiPhotoActivity multiPhotoActivity, int i) {
                    ((ActivityMultiPhotoBinding) multiPhotoActivity.getMDatabind()).rvThumbnails.scrollToPosition(i - 1);
                }

                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object invoke(MultiPhotoViewModel.UiEvent uiEvent, Continuation<? super Unit> continuation) {
                    return create(uiEvent, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00531 c00531 = new C00531(this.this$0, continuation);
                    c00531.L$0 = obj;
                    return c00531;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX WARN: Multi-variable type inference failed */
                public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                    final int size;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    MultiPhotoViewModel.UiEvent uiEvent = (MultiPhotoViewModel.UiEvent) this.L$0;
                    if (uiEvent instanceof MultiPhotoViewModel.UiEvent.RefreshThumbnails) {
                        this.this$0.i0();
                        if (((MultiPhotoViewModel.UiEvent.RefreshThumbnails) uiEvent).getScrollToEnd() && (size = ((MultiPhotoViewModel) this.this$0.getMViewModel()).getPhotoList().size() - 1) > 0) {
                            RecyclerView recyclerView = ((ActivityMultiPhotoBinding) this.this$0.getMDatabind()).rvThumbnails;
                            final MultiPhotoActivity multiPhotoActivity = this.this$0;
                            recyclerView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.multiphoto.j0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MultiPhotoActivity.AnonymousClass1.C00521.C00531.d(multiPhotoActivity, size);
                                }
                            });
                        }
                    } else if (uiEvent instanceof MultiPhotoViewModel.UiEvent.EnterEditMode) {
                        MultiPhotoViewModel.UiEvent.EnterEditMode enterEditMode = (MultiPhotoViewModel.UiEvent.EnterEditMode) uiEvent;
                        this.this$0.z0(enterEditMode.getIndex(), enterEditMode.getItem());
                    } else if (uiEvent instanceof MultiPhotoViewModel.UiEvent.ExitEditMode) {
                        this.this$0.y0();
                    } else if (uiEvent instanceof MultiPhotoViewModel.UiEvent.NavigateToDetail) {
                        this.this$0.pendingNavigateEvent = (MultiPhotoViewModel.UiEvent.NavigateToDetail) uiEvent;
                        this.this$0.Z();
                    } else if (uiEvent instanceof MultiPhotoViewModel.UiEvent.SolveFailed) {
                        ToastUtils.showShort(R.string.solvely_fail);
                    } else if (uiEvent instanceof MultiPhotoViewModel.UiEvent.ShowExitDialog) {
                        this.this$0.A0();
                    } else if (uiEvent instanceof MultiPhotoViewModel.UiEvent.FinishCanceled) {
                        this.this$0.setResult(0);
                        this.this$0.finish();
                    } else if (uiEvent instanceof MultiPhotoViewModel.UiEvent.PhotoLimitReached) {
                        ToastUtils.showShort(R.string.photo_limit_toast);
                    } else if (uiEvent instanceof MultiPhotoViewModel.UiEvent.ShowOcrFailDialog) {
                        this.this$0.I0();
                    } else if (uiEvent instanceof MultiPhotoViewModel.UiEvent.ShowNetworkErrorDialog) {
                        ToastUtils.showShort(R.string.solvely_fail);
                    } else if (uiEvent instanceof MultiPhotoViewModel.UiEvent.ShowOcrFuzzyEditor) {
                        MultiPhotoViewModel.UiEvent.ShowOcrFuzzyEditor showOcrFuzzyEditor = (MultiPhotoViewModel.UiEvent.ShowOcrFuzzyEditor) uiEvent;
                        this.this$0.K0(showOcrFuzzyEditor.getQuestionText(), showOcrFuzzyEditor.getSuggestions());
                    } else {
                        if (!(uiEvent instanceof MultiPhotoViewModel.UiEvent.ShowOcrSupplementSheet)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.this$0.M0();
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00521(MultiPhotoActivity multiPhotoActivity, Continuation<? super C00521> continuation) {
                super(2, continuation);
                this.this$0 = multiPhotoActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00521(this.this$0, continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SharedFlow<MultiPhotoViewModel.UiEvent> uiEvent = ((MultiPhotoViewModel) this.this$0.getMViewModel()).getUiEvent();
                    C00531 c00531 = new C00531(this.this$0, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(uiEvent, c00531, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MultiPhotoActivity.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MultiPhotoActivity multiPhotoActivity = MultiPhotoActivity.this;
                Lifecycle.State state = Lifecycle.State.STARTED;
                C00521 c00521 = new C00521(multiPhotoActivity, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(multiPhotoActivity, state, c00521, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit B0(MultiPhotoActivity multiPhotoActivity) {
        multiPhotoActivity.setResult(0);
        multiPhotoActivity.finish();
        return Unit.INSTANCE;
    }

    public static final Unit D0(Map map, Ref.LongRef longRef, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        map.put(FirebaseEvent.PARAMS_AD_ID, str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Success, map);
        longRef.element = System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    public static final Unit E0(Map map, Ref.LongRef longRef, MultiPhotoActivity multiPhotoActivity, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Closed, map);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.put("time", Long.valueOf(System.currentTimeMillis() - longRef.element));
        linkedHashMap.put(FirebaseEvent.PARAMS_AD_ID, str);
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_show_to_close_time, linkedHashMap);
        multiPhotoActivity.g0();
        OcrAdExperimentHelper.INSTANCE.loadAds();
        return Unit.INSTANCE;
    }

    public static final Unit F0(Map map, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        map.put(FirebaseEvent.PARAMS_AD_ID, str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Clicked, map);
        return Unit.INSTANCE;
    }

    public static final Unit G0(Map map, MultiPhotoActivity multiPhotoActivity, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "msg");
        Intrinsics.checkNotNullParameter(str2, "adUid");
        map.put("errorMsg", str);
        map.put(FirebaseEvent.PARAMS_AD_ID, str2);
        map.put(FirebaseEvent.PARAMS_Error_Msg, str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Fail, map);
        multiPhotoActivity.g0();
        return Unit.INSTANCE;
    }

    public static final Unit H0(Map map, MultiPhotoActivity multiPhotoActivity) {
        map.put(FirebaseEvent.PARAMS_Reject_Reason, ADShowRejectReason.Freq_30s.getValue());
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Reject, map);
        multiPhotoActivity.g0();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit J0(MultiPhotoActivity multiPhotoActivity, MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(materialDialog, "it");
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String activeQuestionId = ((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).getActiveQuestionId();
        if (activeQuestionId == null) {
            activeQuestionId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.ocr_fail_pop_up_retake_click, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, activeQuestionId)));
        firebaseLogger.logEvent("Photograph_OCR_Fail_Retake");
        ((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).deleteCurrentOcrData(((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).getActiveQuestionId(), ((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).getActiveAnswerId());
        MainActivity.INSTANCE.start(multiPhotoActivity, 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit L0(MultiPhotoActivity multiPhotoActivity, String str) {
        Intrinsics.checkNotNullParameter(str, "editedText");
        String string = StringUtils.getString(R.string.analyzing);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        multiPhotoActivity.showLoading(string, false);
        ((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).retryWithFuzzyQuestion(App.INSTANCE.getSolveVMV3(), str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit N0(MultiPhotoActivity multiPhotoActivity, String str) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String activeQuestionId = ((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).getActiveQuestionId();
        if (activeQuestionId == null) {
            activeQuestionId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.incomplete_solve_click, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, activeQuestionId), TuplesKt.to("has_instruction", Boolean.valueOf(true ^ (str == null || StringsKt.isBlank(str))))}));
        String string = StringUtils.getString(R.string.analyzing);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        multiPhotoActivity.showLoading(string, false);
        ((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).resumeWithInstructions(App.INSTANCE.getSolveVMV3(), str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit O0(MultiPhotoActivity multiPhotoActivity) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String activeQuestionId = ((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).getActiveQuestionId();
        if (activeQuestionId == null) {
            activeQuestionId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.incomplete_skip_click, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, activeQuestionId)));
        String string = StringUtils.getString(R.string.analyzing);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        multiPhotoActivity.showLoading(string, false);
        ((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).resumeWithInstructions(App.INSTANCE.getSolveVMV3(), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit Q0(MultiPhotoActivity multiPhotoActivity) {
        ((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).startSolve();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void S0(final MultiPhotoActivity multiPhotoActivity) {
        ((ActivityMultiPhotoBinding) multiPhotoActivity.getMDatabind()).previewView.setAlpha(0.0f);
        ((ActivityMultiPhotoBinding) multiPhotoActivity.getMDatabind()).previewView.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.multiphoto.b0
            @Override // java.lang.Runnable
            public final void run() {
                MultiPhotoActivity.T0(this.a);
            }
        }, 50L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void T0(MultiPhotoActivity multiPhotoActivity) {
        ((ActivityMultiPhotoBinding) multiPhotoActivity.getMDatabind()).previewView.setAlpha(1.0f);
    }

    public static final Unit U0(MultiPhotoActivity multiPhotoActivity, String str) {
        Intrinsics.checkNotNullParameter(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(multiPhotoActivity), (CoroutineContext) null, (CoroutineStart) null, new MultiPhotoActivity$takePhoto$2$1(multiPhotoActivity, str, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public static final Unit V0(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "it");
        ToastUtils.showShort(R.string.try_again);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit a0(MultiPhotoActivity multiPhotoActivity) {
        VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) multiPhotoActivity, "ocr", false, false, 12, (Object) null);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.OCR_Plus_Entry_Click);
        return Unit.INSTANCE;
    }

    public static final Unit b0(MultiPhotoActivity multiPhotoActivity) {
        multiPhotoActivity.isWatchAdClick = true;
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.OCR_Plus_Entry_Ad_Solve_Click);
        return Unit.INSTANCE;
    }

    public static final Unit c0(MultiPhotoActivity multiPhotoActivity, String str) {
        if (!multiPhotoActivity.isBuySuccess) {
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            firebaseLogger.logEvent(FirebaseEvent.ads_int_scan_finished);
            firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Scan_Finished, MapsKt.mapOf(TuplesKt.to(FirebaseEvent.PARAMS_SESSION_ID, str)));
            if (!multiPhotoActivity.C0(str)) {
                multiPhotoActivity.g0();
            }
            if (!multiPhotoActivity.isWatchAdClick) {
                firebaseLogger.logEvent(FirebaseEvent.OCR_Plus_Entry_Close_Click);
            }
        }
        multiPhotoActivity.isShowVipDialog = false;
        return Unit.INSTANCE;
    }

    public static final Unit d0(MultiPhotoActivity multiPhotoActivity) {
        multiPhotoActivity.isShowVipDialog = true;
        return Unit.INSTANCE;
    }

    public static final void f0(MultiPhotoActivity multiPhotoActivity, Boolean bool) {
        multiPhotoActivity.isBuySuccess = bool.booleanValue();
    }

    public static final void h0(MultiPhotoActivity multiPhotoActivity, Uri uri) {
        if (uri != null) {
            multiPhotoActivity.e0(uri);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m0(MultiPhotoActivity multiPhotoActivity, View view) {
        if (!((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).getIsEditMode() || ((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).getSelectedIndex() < 0) {
            return;
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photograph_Add_More_Select_Delete);
        MultiPhotoItem multiPhotoItemDeletePhoto = ((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).deletePhoto(((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).getSelectedIndex());
        if (multiPhotoItemDeletePhoto != null) {
            multiPhotoActivity.cropStates.remove(multiPhotoItemDeletePhoto.getId());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void n0(MultiPhotoActivity multiPhotoActivity, View view) {
        if (!((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).canAddMore()) {
            ToastUtils.showShort(R.string.photo_limit_toast);
        } else {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photograph_Add_More_Click_Photos);
            multiPhotoActivity.pickImageLauncher.launch(PickVisualMediaRequestKt.PickVisualMediaRequest$default(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE, 0, false, (ActivityResultContracts.PickVisualMedia.DefaultTab) null, 14, (Object) null));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o0(MultiPhotoActivity multiPhotoActivity, View view) {
        if (((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).getIsEditMode()) {
            multiPhotoActivity.j0();
        } else if (!((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).canAddMore()) {
            ToastUtils.showShort(R.string.photo_limit_toast);
        } else {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photograph_TakePhoto_Click);
            multiPhotoActivity.R0();
        }
    }

    public static final void p0(MultiPhotoActivity multiPhotoActivity, View view) {
        multiPhotoActivity.j0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q0(MultiPhotoActivity multiPhotoActivity, View view) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photograph_Add_More_Solve_Click, MapsKt.mapOf(TuplesKt.to("picCount", String.valueOf(((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).getPhotoList().size()))));
        multiPhotoActivity.X();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void r0(MultiPhotoActivity multiPhotoActivity, View view) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photograph_Add_More_Select);
        multiPhotoActivity.W();
        ((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).selectPhoto(0);
    }

    public static final void s0(MultiPhotoActivity multiPhotoActivity, View view) {
        multiPhotoActivity.Y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void t0(MultiPhotoActivity multiPhotoActivity, View view) {
        CameraManager cameraManager = multiPhotoActivity.cameraManager;
        if (cameraManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraManager");
            cameraManager = null;
        }
        ((ActivityMultiPhotoBinding) multiPhotoActivity.getMDatabind()).btnFlash.setImageResource(cameraManager.toggleFlashlight() ? R.mipmap.ic_home_s_open : R.mipmap.ic_home_s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void u0(MultiPhotoActivity multiPhotoActivity, View view) {
        ((ActivityMultiPhotoBinding) multiPhotoActivity.getMDatabind()).editCropView.rotateImage(90.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit w0(MultiPhotoActivity multiPhotoActivity, int i) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photograph_Add_More_Select);
        multiPhotoActivity.W();
        ((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).selectPhoto(i + 1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit x0(MultiPhotoActivity multiPhotoActivity, int i) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photograph_Add_More_Delete);
        MultiPhotoItem multiPhotoItemDeletePhoto = ((MultiPhotoViewModel) multiPhotoActivity.getMViewModel()).deletePhoto(i + 1);
        if (multiPhotoItemDeletePhoto != null) {
            multiPhotoActivity.cropStates.remove(multiPhotoItemDeletePhoto.getId());
        }
        return Unit.INSTANCE;
    }

    public final void A0() {
        ExitMultiPhotoDialog exitMultiPhotoDialogFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("exit_multi_photo");
        ExitMultiPhotoDialog exitMultiPhotoDialog = exitMultiPhotoDialogFindFragmentByTag instanceof ExitMultiPhotoDialog ? exitMultiPhotoDialogFindFragmentByTag : null;
        if (exitMultiPhotoDialog == null) {
            exitMultiPhotoDialog = new ExitMultiPhotoDialog();
        }
        exitMultiPhotoDialog.setOnExitClick(new Function0() { // from class: com.mathsolvenow.panda.ui.multiphoto.i0
            public final Object invoke() {
                return MultiPhotoActivity.B0(this.a);
            }
        });
        if (exitMultiPhotoDialog.isAdded()) {
            return;
        }
        exitMultiPhotoDialog.show(getSupportFragmentManager(), "exit_multi_photo");
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photograph_Add_More_Exit_Dialog_Show);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean C0(String sessionId) {
        final Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_SESSION_ID, sessionId), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, AdPosition.Ocr.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, AdType.INTERSTITIAL.getTypeName())});
        LogUtils logUtils = LogUtils.INSTANCE;
        OcrAdExperimentHelper ocrAdExperimentHelper = OcrAdExperimentHelper.INSTANCE;
        logUtils.debugInfo("InterstitialAd", "showInterstitialAd :" + ocrAdExperimentHelper.isReadyToShowAd());
        BidSession.INSTANCE.decorate(mapMutableMapOf);
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Request_Sent, mapMutableMapOf);
        if (!ocrAdExperimentHelper.isReadyToShowAd()) {
            firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Load_Fail, mapMutableMapOf);
            return false;
        }
        final Ref.LongRef longRef = new Ref.LongRef();
        mapMutableMapOf.put(FirebaseEvent.PARAMS_AD_ID, ocrAdExperimentHelper.getReadyAdId());
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Load_Success, mapMutableMapOf);
        ocrAdExperimentHelper.showAd(this, new AdCallbacks(new Function1() { // from class: com.mathsolvenow.panda.ui.multiphoto.q
            public final Object invoke(Object obj) {
                return MultiPhotoActivity.D0(mapMutableMapOf, longRef, (String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.multiphoto.r
            public final Object invoke(Object obj) {
                return MultiPhotoActivity.E0(mapMutableMapOf, longRef, this, (String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.multiphoto.s
            public final Object invoke(Object obj) {
                return MultiPhotoActivity.F0(mapMutableMapOf, (String) obj);
            }
        }, new Function2() { // from class: com.mathsolvenow.panda.ui.multiphoto.t
            public final Object invoke(Object obj, Object obj2) {
                return MultiPhotoActivity.G0(mapMutableMapOf, this, (String) obj, (String) obj2);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.multiphoto.u
            public final Object invoke() {
                return MultiPhotoActivity.H0(mapMutableMapOf, this);
            }
        }));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I0() {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String activeQuestionId = ((MultiPhotoViewModel) getMViewModel()).getActiveQuestionId();
        if (activeQuestionId == null) {
            activeQuestionId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.ocr_fail_pop, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, activeQuestionId)));
        MaterialDialog materialDialog = new MaterialDialog(this, (DialogBehavior) null, 2, (DefaultConstructorMarker) null);
        MaterialDialog.message$default(materialDialog, Integer.valueOf(R.string.no_valid_content), (CharSequence) null, (Function1) null, 6, (Object) null);
        MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(R.string.retake_photo), (CharSequence) null, new Function1() { // from class: com.mathsolvenow.panda.ui.multiphoto.f0
            public final Object invoke(Object obj) {
                return MultiPhotoActivity.J0(this.a, (MaterialDialog) obj);
            }
        }, 2, (Object) null);
        LifecycleExtKt.lifecycleOwner(materialDialog, this);
        materialDialog.show();
    }

    public final void K0(String questionText, List<String> suggestions) {
        OcrFuzzyEditorDialog ocrFuzzyEditorDialogNewInstance = OcrFuzzyEditorDialog.INSTANCE.newInstance(questionText, suggestions);
        ocrFuzzyEditorDialogNewInstance.setOnSolveClick(new Function1() { // from class: com.mathsolvenow.panda.ui.multiphoto.h0
            public final Object invoke(Object obj) {
                return MultiPhotoActivity.L0(this.a, (String) obj);
            }
        });
        ocrFuzzyEditorDialogNewInstance.show(getSupportFragmentManager(), "ocrFuzzyEditor");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M0() {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String activeQuestionId = ((MultiPhotoViewModel) getMViewModel()).getActiveQuestionId();
        if (activeQuestionId == null) {
            activeQuestionId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.incomplete_popup_show, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, activeQuestionId)));
        OcrSupplementSheetFragment ocrSupplementSheetFragmentNewInstance = OcrSupplementSheetFragment.INSTANCE.newInstance();
        ocrSupplementSheetFragmentNewInstance.setOnSolve(new Function1() { // from class: com.mathsolvenow.panda.ui.multiphoto.d0
            public final Object invoke(Object obj) {
                return MultiPhotoActivity.N0(this.a, (String) obj);
            }
        });
        ocrSupplementSheetFragmentNewInstance.setOnSkip(new Function0() { // from class: com.mathsolvenow.panda.ui.multiphoto.e0
            public final Object invoke() {
                return MultiPhotoActivity.O0(this.a);
            }
        });
        ocrSupplementSheetFragmentNewInstance.show(getSupportFragmentManager(), "ocrSupplementSheet");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0() {
        if (this.pendingCropJobs.get() <= 0) {
            ((MultiPhotoViewModel) getMViewModel()).startSolve();
        } else {
            this.onAllCropsComplete = new Function0() { // from class: com.mathsolvenow.panda.ui.multiphoto.f
                public final Object invoke() {
                    return MultiPhotoActivity.Q0(this.a);
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R0() {
        File file = new File(PhotoProcessor.INSTANCE.getCacheDir(), "multi_" + System.currentTimeMillis() + ".jpg");
        ((ActivityMultiPhotoBinding) getMDatabind()).previewView.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.multiphoto.x
            @Override // java.lang.Runnable
            public final void run() {
                MultiPhotoActivity.S0(this.a);
            }
        }, 0L);
        CameraManager cameraManager = this.cameraManager;
        if (cameraManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraManager");
            cameraManager = null;
        }
        cameraManager.takePhoto(file, new Function1() { // from class: com.mathsolvenow.panda.ui.multiphoto.y
            public final Object invoke(Object obj) {
                return MultiPhotoActivity.U0(this.a, (String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.multiphoto.a0
            public final Object invoke(Object obj) {
                return MultiPhotoActivity.V0((Exception) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W() {
        if (!((MultiPhotoViewModel) getMViewModel()).getIsEditMode() || ((MultiPhotoViewModel) getMViewModel()).getSelectedIndex() < 0) {
            return;
        }
        k0();
        int selectedIndex = ((MultiPhotoViewModel) getMViewModel()).getSelectedIndex();
        this.pendingCropJobs.incrementAndGet();
        ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.getCropImageView().cropAndSaveImage(Bitmap.CompressFormat.JPEG, 90, new MultiPhotoActivity$cropCurrentPhotoInBackground$1(this, selectedIndex));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W0() {
        if (((MultiPhotoViewModel) getMViewModel()).getPhotoList().isEmpty()) {
            ((ActivityMultiPhotoBinding) getMDatabind()).firstPhotoContainer.setVisibility(8);
            return;
        }
        ((ActivityMultiPhotoBinding) getMDatabind()).firstPhotoContainer.setVisibility(0);
        Glide.with(((ActivityMultiPhotoBinding) getMDatabind()).ivFirstThumbnail).load(new File(((MultiPhotoViewModel) getMViewModel()).getPhotoList().get(0).getDisplayPath())).centerCrop().into(((ActivityMultiPhotoBinding) getMDatabind()).ivFirstThumbnail);
        ((ActivityMultiPhotoBinding) getMDatabind()).viewFirstSeparator.setVisibility(((MultiPhotoViewModel) getMViewModel()).getPhotoList().size() > 1 ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X() {
        if (!((MultiPhotoViewModel) getMViewModel()).getIsEditMode() || ((MultiPhotoViewModel) getMViewModel()).getSelectedIndex() < 0) {
            P0();
            return;
        }
        k0();
        final int selectedIndex = ((MultiPhotoViewModel) getMViewModel()).getSelectedIndex();
        ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.getCropImageView().cropAndSaveImage(Bitmap.CompressFormat.JPEG, 90, new BitmapCropCallback() { // from class: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoActivity$cropCurrentPhotoThenSolve$1
            /* JADX WARN: Multi-variable type inference failed */
            public void onBitmapCropped(Uri resultUri, int offsetX, int offsetY, int imageWidth, int imageHeight) {
                Intrinsics.checkNotNullParameter(resultUri, "resultUri");
                ((MultiPhotoViewModel) this.a.getMViewModel()).updateCroppedPath(selectedIndex, resultUri.getPath());
                this.a.P0();
            }

            public void onCropFailure(Throwable t) {
                Intrinsics.checkNotNullParameter(t, "t");
                LogUtils.INSTANCE.debugInfo("MultiPhoto", "Solve前裁剪失败: " + t);
                this.a.P0();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X0(boolean selected) {
        float f = getResources().getDisplayMetrics().density;
        int i = (int) ((2 * f) + 0.5f);
        float f2 = 12 * f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f2);
        gradientDrawable.setStroke(i, selected ? -1 : 0);
        ((ActivityMultiPhotoBinding) getMDatabind()).layoutFirstThumbnail.setBackground(gradientDrawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y() {
        if (((MultiPhotoViewModel) getMViewModel()).getIsEditMode()) {
            j0();
        } else {
            ((MultiPhotoViewModel) getMViewModel()).handleClose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y0() {
        boolean z = ((MultiPhotoViewModel) getMViewModel()).getPhotoList().size() >= 5;
        ((ActivityMultiPhotoBinding) getMDatabind()).btnShutter.setAlpha(z ? 0.4f : 1.0f);
        if (((MultiPhotoViewModel) getMViewModel()).getIsEditMode()) {
            return;
        }
        ((ActivityMultiPhotoBinding) getMDatabind()).btnPhotos.setVisibility(z ? 4 : 0);
        ((ActivityMultiPhotoBinding) getMDatabind()).btnPhotos.setClickable(!z);
    }

    public final void Z() {
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo("MultiPhotoActivity", "OCR成功");
        dismissLoading();
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (CacheUtil.INSTANCE.isPlusUser()) {
            g0();
            return;
        }
        UpgradePopupManager upgradePopupManager = UpgradePopupManager.INSTANCE;
        boolean zShouldShowUpgradePopup = upgradePopupManager.shouldShowUpgradePopup();
        boolean zIsUS = zShouldShowUpgradePopup ? App.INSTANCE.getQsViewModel().isUS() : false;
        if (!zShouldShowUpgradePopup || zIsUS) {
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            firebaseLogger.logEvent(FirebaseEvent.ads_int_scan_finished);
            firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Scan_Finished, MapsKt.mapOf(TuplesKt.to(FirebaseEvent.PARAMS_SESSION_ID, string)));
            if (!C0(string)) {
                g0();
                OcrAdExperimentHelper.INSTANCE.loadAds();
            }
        } else {
            logUtils.debugInfo("MultiPhotoActivity", "显示升级弹窗");
            upgradePopupManager.showUpgradePopup(this, new Function0() { // from class: com.mathsolvenow.panda.ui.multiphoto.d
                public final Object invoke() {
                    return MultiPhotoActivity.a0(this.a);
                }
            }, new Function0() { // from class: com.mathsolvenow.panda.ui.multiphoto.o
                public final Object invoke() {
                    return MultiPhotoActivity.b0(this.a);
                }
            }, new Function0() { // from class: com.mathsolvenow.panda.ui.multiphoto.z
                public final Object invoke() {
                    return MultiPhotoActivity.c0(this.a, string);
                }
            }, new Function0() { // from class: com.mathsolvenow.panda.ui.multiphoto.c0
                public final Object invoke() {
                    return MultiPhotoActivity.d0(this.a);
                }
            });
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.OCR_Plus_Entry_Show);
        }
        SolveBackAdHelper.INSTANCE.loadAds();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void createObserver() {
        if (isFinishing()) {
            return;
        }
        if (!((MultiPhotoViewModel) getMViewModel()).getPhotoList().isEmpty()) {
            i0();
        }
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void e0(Uri uri) {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new MultiPhotoActivity$handlePickedImage$1(this, uri, null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g0() {
        MultiPhotoViewModel.UiEvent.NavigateToDetail navigateToDetail = this.pendingNavigateEvent;
        if (navigateToDetail == null) {
            return;
        }
        this.pendingNavigateEvent = null;
        SolveyStreamDetailActivityV9.INSTANCE.launch(this, navigateToDetail.getQuestionId(), navigateToDetail.getAnswerId(), navigateToDetail.getCropPath(), navigateToDetail.getFromScan(), navigateToDetail.isMultipleMode());
        setResult(100);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0() {
        PhotoThumbnailAdapter photoThumbnailAdapter = this.thumbnailAdapter;
        if (photoThumbnailAdapter == null) {
            return;
        }
        W0();
        List<MultiPhotoItem> list = ((MultiPhotoViewModel) getMViewModel()).getPhotoList().size() > 1 ? CollectionsKt.toList(((MultiPhotoViewModel) getMViewModel()).getPhotoList().subList(1, ((MultiPhotoViewModel) getMViewModel()).getPhotoList().size())) : CollectionsKt.emptyList();
        photoThumbnailAdapter.setSelectedIndex(((MultiPhotoViewModel) getMViewModel()).getSelectedIndex() > 0 ? ((MultiPhotoViewModel) getMViewModel()).getSelectedIndex() - 1 : -1);
        photoThumbnailAdapter.submitList(list);
        Y0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            finish();
            return;
        }
        EdgeToEdgeExtKt.setAppearanceLightStatusBars(this, false);
        LinearLayout linearLayout = ((ActivityMultiPhotoBinding) getMDatabind()).bottomRow;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "bottomRow");
        EdgeToEdgeExtKt.applySystemBarsInsets$default(linearLayout, false, false, false, true, false, false, false, 112, null);
        String stringExtra = getIntent().getStringExtra("original_path");
        String stringExtra2 = getIntent().getStringExtra("first_crop_path");
        boolean booleanExtra = getIntent().getBooleanExtra("from_scan", false);
        CameraManager cameraManager = null;
        Boolean boolValueOf = getIntent().hasExtra("is_multiple_mode") ? Boolean.valueOf(getIntent().getBooleanExtra("is_multiple_mode", false)) : null;
        this.firstCropRect = (RectF) getIntent().getParcelableExtra("first_crop_rect");
        this.firstGuideTextHidden = getIntent().getBooleanExtra("first_guide_text_hidden", false);
        ((MultiPhotoViewModel) getMViewModel()).initArgs(stringExtra, stringExtra2, booleanExtra, boolValueOf);
        if (stringExtra == null) {
            finish();
            return;
        }
        PreviewView previewView = ((ActivityMultiPhotoBinding) getMDatabind()).previewView;
        Intrinsics.checkNotNullExpressionValue(previewView, "previewView");
        this.cameraManager = new CameraManager(this, this, previewView);
        v0();
        CameraManager cameraManager2 = this.cameraManager;
        if (cameraManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraManager");
        } else {
            cameraManager = cameraManager2;
        }
        cameraManager.startCamera();
        l0();
        LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, Boolean.TYPE).observe(this, new Observer() { // from class: com.mathsolvenow.panda.ui.multiphoto.g0
            public final void onChanged(Object obj) {
                MultiPhotoActivity.f0(this.a, (Boolean) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0() {
        if (!((MultiPhotoViewModel) getMViewModel()).getIsEditMode() || ((MultiPhotoViewModel) getMViewModel()).getSelectedIndex() < 0) {
            ((MultiPhotoViewModel) getMViewModel()).exitEditMode();
        } else {
            k0();
            ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.getCropImageView().cropAndSaveImage(Bitmap.CompressFormat.JPEG, 90, new BitmapCropCallback() { // from class: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoActivity$saveCropAndExitEditMode$1
                /* JADX WARN: Multi-variable type inference failed */
                public void onBitmapCropped(Uri resultUri, int offsetX, int offsetY, int imageWidth, int imageHeight) {
                    Intrinsics.checkNotNullParameter(resultUri, "resultUri");
                    LogUtils.INSTANCE.debugInfo("OCR识别", "裁剪完成:" + resultUri.getPath());
                    ((MultiPhotoViewModel) this.a.getMViewModel()).updateCroppedPath(((MultiPhotoViewModel) this.a.getMViewModel()).getSelectedIndex(), resultUri.getPath());
                    ((MultiPhotoViewModel) this.a.getMViewModel()).exitEditMode();
                }

                /* JADX WARN: Multi-variable type inference failed */
                public void onCropFailure(Throwable t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                    ((MultiPhotoViewModel) this.a.getMViewModel()).exitEditMode();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0() {
        MultiPhotoItem multiPhotoItem;
        UCropView.CropState cropStateSaveCropState;
        if (!((MultiPhotoViewModel) getMViewModel()).getIsEditMode() || ((MultiPhotoViewModel) getMViewModel()).getSelectedIndex() < 0 || (multiPhotoItem = (MultiPhotoItem) CollectionsKt.getOrNull(((MultiPhotoViewModel) getMViewModel()).getPhotoList(), ((MultiPhotoViewModel) getMViewModel()).getSelectedIndex())) == null || (cropStateSaveCropState = ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.saveCropState()) == null) {
            return;
        }
        this.cropStates.put(multiPhotoItem.getId(), cropStateSaveCropState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l0() {
        ((ActivityMultiPhotoBinding) getMDatabind()).btnClose.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.multiphoto.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiPhotoActivity.s0(this.a, view);
            }
        });
        ((ActivityMultiPhotoBinding) getMDatabind()).btnFlash.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.multiphoto.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiPhotoActivity.t0(this.a, view);
            }
        });
        ((ActivityMultiPhotoBinding) getMDatabind()).btnRotate.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.multiphoto.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiPhotoActivity.u0(this.a, view);
            }
        });
        ((ActivityMultiPhotoBinding) getMDatabind()).btnEditDelete.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.multiphoto.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiPhotoActivity.m0(this.a, view);
            }
        });
        ((ActivityMultiPhotoBinding) getMDatabind()).btnPhotos.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.multiphoto.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiPhotoActivity.n0(this.a, view);
            }
        });
        ((ActivityMultiPhotoBinding) getMDatabind()).btnShutter.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.multiphoto.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiPhotoActivity.o0(this.a, view);
            }
        });
        ((ActivityMultiPhotoBinding) getMDatabind()).btnShutterCrop.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.multiphoto.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiPhotoActivity.p0(this.a, view);
            }
        });
        ((ActivityMultiPhotoBinding) getMDatabind()).btnSolve.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.multiphoto.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiPhotoActivity.q0(this.a, view);
            }
        });
        ((ActivityMultiPhotoBinding) getMDatabind()).firstPhotoContainer.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.multiphoto.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiPhotoActivity.r0(this.a, view);
            }
        });
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoActivity$setupListeners$10
            {
                super(true);
            }

            public void handleOnBackPressed() {
                this.a.Y();
            }
        });
    }

    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public boolean navigationBarContrastEnforced() {
        return false;
    }

    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity
    public void onDestroy() {
        this.mainHandler.removeCallbacksAndMessages(null);
        this.cropStates.clear();
        super.onDestroy();
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (this.isShowVipDialog && this.isBuySuccess) {
            g0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v0() {
        this.thumbnailAdapter = new PhotoThumbnailAdapter(new Function1() { // from class: com.mathsolvenow.panda.ui.multiphoto.v
            public final Object invoke(Object obj) {
                return MultiPhotoActivity.w0(this.a, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.multiphoto.w
            public final Object invoke(Object obj) {
                return MultiPhotoActivity.x0(this.a, ((Integer) obj).intValue());
            }
        });
        ((ActivityMultiPhotoBinding) getMDatabind()).rvThumbnails.setLayoutManager(new LinearLayoutManager(this, 0, false));
        ((ActivityMultiPhotoBinding) getMDatabind()).rvThumbnails.setAdapter(this.thumbnailAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y0() {
        X0(false);
        PhotoThumbnailAdapter photoThumbnailAdapter = this.thumbnailAdapter;
        if (photoThumbnailAdapter != null) {
            photoThumbnailAdapter.setSelectedIndex(-1);
        }
        ((ActivityMultiPhotoBinding) getMDatabind()).previewView.setVisibility(0);
        ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.setVisibility(8);
        ((ActivityMultiPhotoBinding) getMDatabind()).btnFlash.setVisibility(0);
        ((ActivityMultiPhotoBinding) getMDatabind()).btnRotate.setVisibility(8);
        ((ActivityMultiPhotoBinding) getMDatabind()).btnEditDelete.setVisibility(8);
        ((ActivityMultiPhotoBinding) getMDatabind()).btnShutterCrop.setVisibility(8);
        boolean z = ((MultiPhotoViewModel) getMViewModel()).getPhotoList().size() >= 5;
        ((ActivityMultiPhotoBinding) getMDatabind()).btnPhotos.setVisibility(z ? 4 : 0);
        ((ActivityMultiPhotoBinding) getMDatabind()).btnPhotos.setClickable(!z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(int index, MultiPhotoItem item) {
        if (index == 0) {
            X0(true);
            PhotoThumbnailAdapter photoThumbnailAdapter = this.thumbnailAdapter;
            if (photoThumbnailAdapter != null) {
                photoThumbnailAdapter.setSelectedIndex(-1);
            }
        } else {
            X0(false);
            PhotoThumbnailAdapter photoThumbnailAdapter2 = this.thumbnailAdapter;
            if (photoThumbnailAdapter2 != null) {
                photoThumbnailAdapter2.setSelectedIndex(index - 1);
            }
        }
        ((ActivityMultiPhotoBinding) getMDatabind()).previewView.setVisibility(8);
        ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.setVisibility(0);
        ((ActivityMultiPhotoBinding) getMDatabind()).btnFlash.setVisibility(8);
        ((ActivityMultiPhotoBinding) getMDatabind()).btnRotate.setVisibility(0);
        ((ActivityMultiPhotoBinding) getMDatabind()).btnEditDelete.setVisibility(item.isFirstPhoto() ? 8 : 0);
        ((ActivityMultiPhotoBinding) getMDatabind()).btnShutterCrop.setVisibility(0);
        ((ActivityMultiPhotoBinding) getMDatabind()).btnPhotos.setVisibility(4);
        ((ActivityMultiPhotoBinding) getMDatabind()).btnPhotos.setClickable(false);
        Uri uriFromFile = Uri.fromFile(new File(item.getOriginalPath()));
        Uri uriFromFile2 = Uri.fromFile(new File(PhotoProcessor.INSTANCE.getCacheDir(), "crop_" + item.getId() + ".jpg"));
        ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.getCropImageView().resetTargetAspectRatio();
        UCropView.CropState cropState = this.cropStates.get(item.getId());
        boolean z = (cropState != null && cropState.isGuideTextHidden()) || (item.isFirstPhoto() && this.cropStates.get(item.getId()) == null && this.firstGuideTextHidden);
        if (!z) {
            String string = getString(R.string.make_sure_the_full_question);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.setGuideText(string, string, 1, true);
        }
        ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.getCropImageView().setImageUri(uriFromFile, uriFromFile2);
        ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.getCropImageView().setScaleEnabled(true);
        ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.getCropImageView().setRotateEnabled(false);
        ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.getOverlayView().setCenterDragEnabled(true);
        ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.getOverlayView().setShowCropGrid(false);
        ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.getOverlayView().setDimmedColor(-2146365167);
        ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.getOverlayView().setCropRectMoveListener(new OverlayView.CropRectMoveListener() { // from class: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoActivity$showEditMode$1
            public void onCropRectMovingEnd() {
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photograph_Add_More_CropFrame_Adjust);
            }

            public void onCropRectMovingStart() {
            }

            public void onCropRectMoving(RectF cropRect) {
            }
        });
        ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.getCropImageView().setMaxBitmapSize(1024);
        ((ActivityMultiPhotoBinding) getMDatabind()).editCropView.getCropImageView().setTransformImageListener(new MultiPhotoActivity$showEditMode$2(this, item, z));
    }
}
