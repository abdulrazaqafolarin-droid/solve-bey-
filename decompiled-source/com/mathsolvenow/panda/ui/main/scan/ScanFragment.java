package com.mathsolvenow.panda.ui.main.scan;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.blankj.utilcode.util.ColorUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.hjq.permissions.XXPermissions;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseFragment;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.app.ad.AppOpenAdHotStartHandler;
import com.mathsolvenow.panda.app.network.SolveStreamHelper;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.databinding.FragmentScanBinding;
import com.mathsolvenow.panda.ui.calculator.CalculatorActivity;
import com.mathsolvenow.panda.ui.gift.FlashDealViewModel;
import com.mathsolvenow.panda.ui.main.MainActivity;
import com.mathsolvenow.panda.ui.main.home.HomeHistoryChatActivity;
import com.mathsolvenow.panda.ui.main.home.NewHomeExperiment;
import com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9;
import com.mathsolvenow.panda.ui.view.GridOverlayView;
import com.mathsolvenow.panda.ui.view.SelectView;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mathsolvenow.panda.ui.welcome.HelpActivity;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ScanFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0005J\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0005J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\bH\u0003¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\u0005J\u000f\u0010-\u001a\u00020\bH\u0003¢\u0006\u0004\b-\u0010\u0005J\u000f\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\u0005J\u000f\u0010/\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020\u0018H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u001aH\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u0010\u0005J\u001f\u00108\u001a\u00020\b2\u0006\u00105\u001a\u00020\u00132\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J \u0010;\u001a\u00020\b2\u0006\u00105\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\u0005J7\u0010?\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\u0005R\u0014\u0010D\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010[\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010ZR\"\u0010g\u001a\u0010\u0012\f\u0012\n d*\u0004\u0018\u00010c0c0b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010i\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bh\u0010+R\u0016\u0010>\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010Z¨\u0006k"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/scan/ScanFragment;", "Lcom/mathsolvenow/libbaseimpl/base/BaseFragment;", "Lcom/mathsolvenow/panda/ui/main/scan/ScanViewModel;", "Lcom/mathsolvenow/panda/databinding/FragmentScanBinding;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "", "bottomNavHeight", "updateBottomMargin", "(I)V", "onResume", "startCamera", "Landroid/graphics/Bitmap;", "bitmap", "", "saveBitmapToInternalStorage", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "oPath", "cPath", "", "isPhoto", "Landroid/graphics/RectF;", "cropRect", "dispatchJump", "(Ljava/lang/String;Ljava/lang/String;ZLandroid/graphics/RectF;)V", "onDestroyView", "M", "J", "C", "s0", "Landroid/net/Uri;", "uri", "p0", "(Landroid/net/Uri;)V", "a0", "c0", "j0", "H", "I", "h0", "O", "g0", "D", "E", "()Z", "F", "()Landroid/graphics/RectF;", "m0", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "", "startPhotoTime", "G", "(Ljava/lang/String;J)V", "isScan", "l0", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q0", "isMultipleMode", "r0", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/RectF;Ljava/lang/Boolean;)V", "e0", "a", "Ljava/lang/String;", "TAG", "Landroidx/camera/view/PreviewView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/camera/view/PreviewView;", "previewView", "Lcom/mathsolvenow/panda/ui/gift/FlashDealViewModel;", "c", "Lcom/mathsolvenow/panda/ui/gift/FlashDealViewModel;", "flashDealViewModel", "Lcom/mathsolvenow/panda/ui/main/scan/CameraManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/ui/main/scan/CameraManager;", "cameraManager", "Lcom/mathsolvenow/panda/ui/main/scan/PhotoProcessor;", "e", "Lcom/mathsolvenow/panda/ui/main/scan/PhotoProcessor;", "photoProcessor", "Landroid/view/ScaleGestureDetector;", "f", "Landroid/view/ScaleGestureDetector;", "scaleGestureDetector", "g", "Z", "hasPermission", "Landroid/animation/ValueAnimator;", "h", "Landroid/animation/ValueAnimator;", "rotateAnimator", "i", "isToOcrActivity", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/PickVisualMediaRequest;", "kotlin.jvm.PlatformType", "j", "Landroidx/activity/result/ActivityResultLauncher;", "pickSingleImageLauncher", CampaignEx.JSON_KEY_AD_K, "croupTest", "l", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanFragment.kt\ncom/mathsolvenow/panda/ui/main/scan/ScanFragment\n+ 2 MaterialDialog.kt\ncom/afollestad/materialdialogs/MaterialDialog\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,963:1\n362#2,4:964\n326#3,4:968\n326#3,4:972\n1#4:976\n*S KotlinDebug\n*F\n+ 1 ScanFragment.kt\ncom/mathsolvenow/panda/ui/main/scan/ScanFragment\n*L\n938#1:964,4\n162#1:968,4\n165#1:972,4\n*E\n"})
public final class ScanFragment extends BaseFragment<ScanViewModel, FragmentScanBinding> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "ScanFragment";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PreviewView previewView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public FlashDealViewModel flashDealViewModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public CameraManager cameraManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public PhotoProcessor photoProcessor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public ScaleGestureDetector scaleGestureDetector;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean hasPermission;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public ValueAnimator rotateAnimator;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean isToOcrActivity;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<PickVisualMediaRequest> pickSingleImageLauncher;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final int croupTest;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean isMultipleMode;

    public ScanFragment() {
        ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.main.scan.f
            public final void onActivityResult(Object obj) {
                ScanFragment.f0(this.a, (Uri) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.pickSingleImageLauncher = activityResultLauncherRegisterForActivityResult;
    }

    public static final Unit K(ScanFragment scanFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        if (!scanFragment.isMultipleMode) {
            scanFragment.isMultipleMode = true;
            scanFragment.s0();
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photo_Phototype_Click, MapsKt.mapOf(TuplesKt.to("photoType", "multiple")));
        }
        return Unit.INSTANCE;
    }

    public static final Unit L(ScanFragment scanFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        if (scanFragment.isMultipleMode) {
            scanFragment.isMultipleMode = false;
            scanFragment.s0();
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photo_Phototype_Click, MapsKt.mapOf(TuplesKt.to("photoType", "single")));
        }
        return Unit.INSTANCE;
    }

    public static final boolean N(ScanFragment scanFragment, View view, MotionEvent motionEvent) {
        ScaleGestureDetector scaleGestureDetector = scanFragment.scaleGestureDetector;
        if (scaleGestureDetector == null) {
            return true;
        }
        scaleGestureDetector.onTouchEvent(motionEvent);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final WindowInsetsCompat P(ScanFragment scanFragment, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "toolbar");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        int i = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.displayCutout()).top;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = ((int) (4 * scanFragment.getResources().getDisplayMetrics().density)) + i;
        view.setLayoutParams(layoutParams2);
        ShapeTextView shapeTextView = ((FragmentScanBinding) scanFragment.getMDatabind()).tvVip;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "tvVip");
        ViewGroup.LayoutParams layoutParams3 = shapeTextView.getLayoutParams();
        if (layoutParams3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        layoutParams4.topMargin = i + ((int) (56 * scanFragment.getResources().getDisplayMetrics().density));
        shapeTextView.setLayoutParams(layoutParams4);
        return windowInsetsCompat;
    }

    public static final WindowInsetsCompat Q(ScanFragment scanFragment, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        MainActivity activity = scanFragment.getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? activity : null;
        if (mainActivity != null) {
            scanFragment.updateBottomMargin(mainActivity.getBottomNavigationHeight());
        }
        return windowInsetsCompat;
    }

    public static final void R(ScanFragment scanFragment, View view) {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.home_scan_help_click);
        scanFragment.startActivity(new Intent((Context) scanFragment.requireActivity(), (Class<?>) HelpActivity.class));
    }

    public static final Unit S(ScanFragment scanFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        scanFragment.q0();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit T(ScanFragment scanFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        CameraManager cameraManager = scanFragment.cameraManager;
        if (cameraManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraManager");
            cameraManager = null;
        }
        if (cameraManager.toggleFlashlight()) {
            ((FragmentScanBinding) scanFragment.getMDatabind()).icBottomRight.setColorFilter(ColorUtils.getColor(R.color.c_fec300));
        } else {
            ((FragmentScanBinding) scanFragment.getMDatabind()).icBottomRight.setColorFilter(ColorUtils.getColor(2131100715));
        }
        return Unit.INSTANCE;
    }

    public static final Unit U(ScanFragment scanFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        if (scanFragment.hasPermission) {
            scanFragment.h0();
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photograph_TakePhoto_Click, MapsKt.mapOf(new Pair[]{TuplesKt.to(FirebaseEvent.QNumber, scanFragment.isMultipleMode ? FirebaseEvent.Multiple : FirebaseEvent.Single), TuplesKt.to("isTryMultiplePhoto", Boolean.TRUE), TuplesKt.to("FreeLimit", "")}));
            scanFragment.m0();
        } else if (scanFragment.isAdded() && scanFragment.getActivity() != null && (scanFragment.getActivity() instanceof MainActivity)) {
            MainActivity activity = scanFragment.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.mathsolvenow.panda.ui.main.MainActivity");
            activity.showRequestPermissionDialog();
        }
        return Unit.INSTANCE;
    }

    public static final Unit V(ScanFragment scanFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photograph_Upload_Click);
        scanFragment.e0();
        return Unit.INSTANCE;
    }

    public static final Unit W(ScanFragment scanFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        MainActivity activity = scanFragment.getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? activity : null;
        if (mainActivity != null) {
            mainActivity.closeSolvePage();
        }
        return Unit.INSTANCE;
    }

    public static final Unit X(ScanFragment scanFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        HomeHistoryChatActivity.Companion companion = HomeHistoryChatActivity.INSTANCE;
        Context contextRequireContext = scanFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext, 1);
        return Unit.INSTANCE;
    }

    public static final Unit Y(ScanFragment scanFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        HomeHistoryChatActivity.Companion companion = HomeHistoryChatActivity.INSTANCE;
        Context contextRequireContext = scanFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        companion.start(contextRequireContext, 2);
        return Unit.INSTANCE;
    }

    public static final Unit Z(ScanFragment scanFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        scanFragment.q0();
        return Unit.INSTANCE;
    }

    private final void a0() {
        LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, Boolean.TYPE).observe(getViewLifecycleOwner(), new Observer() { // from class: com.mathsolvenow.panda.ui.main.scan.l
            public final void onChanged(Object obj) {
                ScanFragment.b0(this.a, (Boolean) obj);
            }
        });
        c0();
    }

    public static final void b0(ScanFragment scanFragment, Boolean bool) {
        LogUtils.INSTANCE.debugInfo("收到购买产品完成的消息");
        scanFragment.c0();
    }

    public static final void d0(ScanFragment scanFragment) {
        MainActivity activity = scanFragment.getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? activity : null;
        if (mainActivity != null) {
            mainActivity.syncBottomOverlayHeights("scanPost");
        }
    }

    public static /* synthetic */ void dispatchJump$default(ScanFragment scanFragment, String str, String str2, boolean z, RectF rectF, int i, Object obj) {
        if ((i & 8) != 0) {
            rectF = null;
        }
        scanFragment.dispatchJump(str, str2, z, rectF);
    }

    public static final void f0(ScanFragment scanFragment, Uri uri) {
        if (uri != null) {
            FirebaseLogger.INSTANCE.logEvent("Question_PhotoSubmit");
            scanFragment.p0(uri);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void i0(ScanFragment scanFragment, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        ((FragmentScanBinding) scanFragment.getMDatabind()).btnSaveLoading.setRotation(((Float) animatedValue).floatValue());
    }

    public static final Unit k0(ScanFragment scanFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        FragmentActivity activity = scanFragment.getActivity();
        if (activity != null) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Home_Plus_Entry_Click, MapsKt.mapOf(TuplesKt.to("isMarketingOffer", Boolean.FALSE)));
            VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) activity, VipBuyMoreAIActivity.FROM_HOME, false, false, 8, (Object) null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit n0(ScanFragment scanFragment, LifecycleOwner lifecycleOwner, long j, String str) {
        Intrinsics.checkNotNullParameter(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        if (!scanFragment.isActive() || scanFragment.getViewLifecycleOwnerLiveData().getValue() != lifecycleOwner) {
            return Unit.INSTANCE;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            LogUtils.INSTANCE.debugInfo("OCR识别", "拍照耗时：" + jCurrentTimeMillis);
            scanFragment.G(str, j);
        } catch (Exception unused) {
            ToastUtils.showShort(R.string.try_again);
        }
        return Unit.INSTANCE;
    }

    public static final Unit o0(ScanFragment scanFragment, LifecycleOwner lifecycleOwner, Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "exception");
        if (!scanFragment.isActive() || scanFragment.getViewLifecycleOwnerLiveData().getValue() != lifecycleOwner) {
            return Unit.INSTANCE;
        }
        ToastUtils.showShort(R.string.try_again);
        Log.e(scanFragment.TAG, "拍照失败", exc);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() {
        ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setGestureEnabled(true);
        ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setCornerAndEdgeLinesVisible(true);
    }

    public final void D() {
        Context context = getContext();
        if (context != null) {
            boolean zIsGranted = XXPermissions.isGranted(context, new String[]{"android.permission.CAMERA"});
            this.hasPermission = zIsGranted;
            if (zIsGranted) {
                startCamera();
            }
        }
    }

    public final boolean E() {
        return isActive();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RectF F() {
        return ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.getSelectedRect();
    }

    public final void G(String path, long startPhotoTime) {
        PhotoProcessor photoProcessor;
        if (isActive()) {
            View view = this.previewView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewView");
                view = null;
            }
            int width = view.getWidth();
            View view2 = this.previewView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewView");
                view2 = null;
            }
            int height = view2.getHeight();
            RectF rectFF = F();
            PhotoProcessor photoProcessor2 = this.photoProcessor;
            if (photoProcessor2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoProcessor");
                photoProcessor = null;
            } else {
                photoProcessor = photoProcessor2;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getDefault(), (CoroutineStart) null, new ScanFragment$handlerPhotoV1$1(photoProcessor, path, width, height, this, jCurrentTimeMillis, rectFF, startPhotoTime, null), 2, (Object) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H() {
        ((FragmentScanBinding) getMDatabind()).tvVip.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I() {
        ValueAnimator valueAnimator;
        ((FragmentScanBinding) getMDatabind()).btnSave.setVisibility(0);
        ((FragmentScanBinding) getMDatabind()).btnSaveLoading.setVisibility(8);
        ValueAnimator valueAnimator2 = this.rotateAnimator;
        if (valueAnimator2 == null || !valueAnimator2.isRunning() || (valueAnimator = this.rotateAnimator) == null) {
            return;
        }
        valueAnimator.cancel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J() {
        ((FragmentScanBinding) getMDatabind()).layoutModeSwitch.setVisibility(0);
        this.isMultipleMode = false;
        s0();
        ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setOnModeSwitchListener(new SelectView.OnModeSwitchListener() { // from class: com.mathsolvenow.panda.ui.main.scan.ScanFragment$initMultipleOcrExperiment$1
            @Override // com.mathsolvenow.panda.ui.view.SelectView.OnModeSwitchListener
            public void onModeSwitch(boolean toMultiple, String source) {
                Intrinsics.checkNotNullParameter(source, "source");
                if (this.a.isMultipleMode != toMultiple) {
                    this.a.isMultipleMode = toMultiple;
                    this.a.s0();
                    FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photo_Phototype_Click, MapsKt.mapOf(new Pair[]{TuplesKt.to("photoType", toMultiple ? "multiple" : "single"), TuplesKt.to("source", source)}));
                }
            }
        });
        ((FragmentScanBinding) getMDatabind()).gridOverlayView.setOnModeSwitchListener(new GridOverlayView.OnModeSwitchListener() { // from class: com.mathsolvenow.panda.ui.main.scan.ScanFragment$initMultipleOcrExperiment$2
            @Override // com.mathsolvenow.panda.ui.view.GridOverlayView.OnModeSwitchListener
            public void onModeSwitch(boolean toMultiple, String source) {
                Intrinsics.checkNotNullParameter(source, "source");
                if (this.a.isMultipleMode != toMultiple) {
                    this.a.isMultipleMode = toMultiple;
                    this.a.s0();
                    FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photo_Phototype_Click, MapsKt.mapOf(new Pair[]{TuplesKt.to("photoType", toMultiple ? "multiple" : "single"), TuplesKt.to("source", source)}));
                }
            }
        });
        ShapeTextView shapeTextView = ((FragmentScanBinding) getMDatabind()).tvModeMultiple;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "tvModeMultiple");
        ViewExtKt.clickNoRepeat$default(shapeTextView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.j
            public final Object invoke(Object obj) {
                return ScanFragment.K(this.a, (View) obj);
            }
        }, 1, null);
        ShapeTextView shapeTextView2 = ((FragmentScanBinding) getMDatabind()).tvModeSingle;
        Intrinsics.checkNotNullExpressionValue(shapeTextView2, "tvModeSingle");
        ViewExtKt.clickNoRepeat$default(shapeTextView2, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.k
            public final Object invoke(Object obj) {
                return ScanFragment.L(this.a, (View) obj);
            }
        }, 1, null);
        C();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public final void M() {
        LogUtils.INSTANCE.debugInfo("OCR识别", "初始化ocr识别模型:" + this.croupTest);
        ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setVerticalPositionRatio(0.45f);
        int i = this.croupTest;
        if (i == 1) {
            ((FragmentScanBinding) getMDatabind()).ocrTensorFlow.setVisibility(8);
            ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setVisibility(0);
            ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setGestureEnabled(false);
            ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setCornerAndEdgeLinesVisible(false);
            ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setCameraScaleGestureDetector(this.scaleGestureDetector);
            ((FragmentScanBinding) getMDatabind()).previewView.setOnTouchListener(null);
            return;
        }
        if (i == 3) {
            ((FragmentScanBinding) getMDatabind()).ocrTensorFlow.setVisibility(0);
            ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setVisibility(8);
            ((FragmentScanBinding) getMDatabind()).previewView.setOnTouchListener(new View.OnTouchListener() { // from class: com.mathsolvenow.panda.ui.main.scan.m
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return ScanFragment.N(this.a, view, motionEvent);
                }
            });
        } else {
            ((FragmentScanBinding) getMDatabind()).ocrTensorFlow.setVisibility(8);
            ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setVisibility(0);
            ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setGestureEnabled(true);
            ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setCameraScaleGestureDetector(this.scaleGestureDetector);
            ((FragmentScanBinding) getMDatabind()).previewView.setOnTouchListener(null);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void O() {
        Context context;
        if (this.scaleGestureDetector == null && (context = getContext()) != null) {
            this.scaleGestureDetector = new ScaleGestureDetector(context, new ScaleGestureDetector.SimpleOnScaleGestureListener() { // from class: com.mathsolvenow.panda.ui.main.scan.ScanFragment$initScaleGesture$1$1
                @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
                public boolean onScale(ScaleGestureDetector detector) {
                    Intrinsics.checkNotNullParameter(detector, "detector");
                    float scaleFactor = detector.getScaleFactor();
                    CameraManager cameraManager = this.a.cameraManager;
                    CameraManager cameraManager2 = null;
                    if (cameraManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cameraManager");
                        cameraManager = null;
                    }
                    float currentZoomRatio = cameraManager.getCurrentZoomRatio();
                    CameraManager cameraManager3 = this.a.cameraManager;
                    if (cameraManager3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cameraManager");
                        cameraManager3 = null;
                    }
                    float minZoomRatio = cameraManager3.getMinZoomRatio();
                    CameraManager cameraManager4 = this.a.cameraManager;
                    if (cameraManager4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cameraManager");
                        cameraManager4 = null;
                    }
                    float fCoerceIn = RangesKt.coerceIn(currentZoomRatio * scaleFactor, minZoomRatio, cameraManager4.getMaxZoomRatio());
                    CameraManager cameraManager5 = this.a.cameraManager;
                    if (cameraManager5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cameraManager");
                    } else {
                        cameraManager2 = cameraManager5;
                    }
                    cameraManager2.setZoomRatio(fCoerceIn);
                    return true;
                }
            });
        }
    }

    public final void c0() {
        if (CacheUtil.INSTANCE.isPlusUser()) {
            H();
        } else {
            j0();
        }
    }

    public final void dispatchJump(@NotNull String oPath, @NotNull String cPath, boolean isPhoto, @Nullable RectF cropRect) {
        Intrinsics.checkNotNullParameter(oPath, "oPath");
        Intrinsics.checkNotNullParameter(cPath, "cPath");
        if (isActive()) {
            LogUtils.INSTANCE.debugInfo("dispatchJump");
            I();
            r0(oPath, cPath, cropRect, isPhoto ? Boolean.valueOf(this.isMultipleMode) : null);
        }
    }

    public final void e0() {
        if (!ActivityResultContracts.PickVisualMedia.Companion.isPhotoPickerAvailable(KtxKt.getAppContext())) {
            AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("去相册选取照片，回来不用展示");
        }
        try {
            this.pickSingleImageLauncher.launch(new PickVisualMediaRequest.Builder().setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE).build());
        } catch (Exception unused) {
            ToastUtils.showShort(R.string.try_again);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g0() {
        ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.resetToOriginalSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0() {
        ValueAnimator valueAnimator;
        ((FragmentScanBinding) getMDatabind()).btnSave.setVisibility(8);
        ((FragmentScanBinding) getMDatabind()).btnSaveLoading.setVisibility(0);
        if (this.rotateAnimator == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
            this.rotateAnimator = valueAnimatorOfFloat;
            if (valueAnimatorOfFloat != null) {
                valueAnimatorOfFloat.setDuration(1000L);
            }
            ValueAnimator valueAnimator2 = this.rotateAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.setRepeatCount(-1);
            }
            ValueAnimator valueAnimator3 = this.rotateAnimator;
            if (valueAnimator3 != null) {
                valueAnimator3.setInterpolator(new LinearInterpolator());
            }
            ValueAnimator valueAnimator4 = this.rotateAnimator;
            if (valueAnimator4 != null) {
                valueAnimator4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mathsolvenow.panda.ui.main.scan.n
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator5) {
                        ScanFragment.i0(this.a, valueAnimator5);
                    }
                });
            }
        }
        ValueAnimator valueAnimator5 = this.rotateAnimator;
        if (valueAnimator5 == null || valueAnimator5.isRunning() || (valueAnimator = this.rotateAnimator) == null) {
            return;
        }
        valueAnimator.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseFragment, com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void initView(@Nullable Bundle savedInstanceState) {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.flashDealViewModel = (FlashDealViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(FlashDealViewModel.class);
        this.previewView = ((FragmentScanBinding) getMDatabind()).previewView;
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent("Photograph_CropFrame_Show");
        String userStatus = AppKt.getQsViewModel().getUserStatus();
        if (userStatus == null) {
            userStatus = FirebaseEvent.INSTANCE.getPlus_Status_Unsubscribed();
        }
        firebaseLogger.logEvent("photograph_show", MapsKt.mapOf(TuplesKt.to("status", userStatus)));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.photoProcessor = new PhotoProcessor(contextRequireContext);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        PreviewView previewView = this.previewView;
        if (previewView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewView");
            previewView = null;
        }
        this.cameraManager = new CameraManager(contextRequireContext2, this, previewView);
        AppCompatImageButton appCompatImageButton = ((FragmentScanBinding) getMDatabind()).btnSave;
        Intrinsics.checkNotNullExpressionValue(appCompatImageButton, "btnSave");
        ViewExtKt.clickNoRepeat(appCompatImageButton, 2400L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.d
            public final Object invoke(Object obj) {
                return ScanFragment.U(this.a, (View) obj);
            }
        });
        ImageView imageView = ((FragmentScanBinding) getMDatabind()).btnPhoto;
        Intrinsics.checkNotNullExpressionValue(imageView, "btnPhoto");
        ViewExtKt.clickNoRepeat(imageView, 1500L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.q
            public final Object invoke(Object obj) {
                return ScanFragment.V(this.a, (View) obj);
            }
        });
        if (NewHomeExperiment.INSTANCE.initialize()) {
            ((FragmentScanBinding) getMDatabind()).btnQ.setVisibility(8);
            ((FragmentScanBinding) getMDatabind()).btnS.setVisibility(8);
            ((FragmentScanBinding) getMDatabind()).btnCalculator.setVisibility(0);
            ((FragmentScanBinding) getMDatabind()).solveToolbar.setVisibility(0);
            ShapeFrameLayout shapeFrameLayout = ((FragmentScanBinding) getMDatabind()).solveClose;
            Intrinsics.checkNotNullExpressionValue(shapeFrameLayout, "solveClose");
            ViewExtKt.clickNoRepeat$default(shapeFrameLayout, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.r
                public final Object invoke(Object obj) {
                    return ScanFragment.W(this.a, (View) obj);
                }
            }, 1, null);
            AppCompatImageButton appCompatImageButton2 = ((FragmentScanBinding) getMDatabind()).solveHistory;
            Intrinsics.checkNotNullExpressionValue(appCompatImageButton2, "solveHistory");
            ViewExtKt.clickNoRepeat$default(appCompatImageButton2, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.s
                public final Object invoke(Object obj) {
                    return ScanFragment.X(this.a, (View) obj);
                }
            }, 1, null);
            AppCompatImageButton appCompatImageButton3 = ((FragmentScanBinding) getMDatabind()).solveChat;
            Intrinsics.checkNotNullExpressionValue(appCompatImageButton3, "solveChat");
            ViewExtKt.clickNoRepeat$default(appCompatImageButton3, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.t
                public final Object invoke(Object obj) {
                    return ScanFragment.Y(this.a, (View) obj);
                }
            }, 1, null);
            AppCompatImageButton appCompatImageButton4 = ((FragmentScanBinding) getMDatabind()).solveCalculator;
            Intrinsics.checkNotNullExpressionValue(appCompatImageButton4, "solveCalculator");
            ViewExtKt.clickNoRepeat$default(appCompatImageButton4, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.u
                public final Object invoke(Object obj) {
                    return ScanFragment.Z(this.a, (View) obj);
                }
            }, 1, null);
            ViewCompat.setOnApplyWindowInsetsListener(((FragmentScanBinding) getMDatabind()).solveToolbar, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.main.scan.v
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return ScanFragment.P(this.a, view, windowInsetsCompat);
                }
            });
            ViewCompat.requestApplyInsets(((FragmentScanBinding) getMDatabind()).solveToolbar);
            ViewCompat.setOnApplyWindowInsetsListener(((FragmentScanBinding) getMDatabind()).lyBottomButton, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.main.scan.w
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return ScanFragment.Q(this.a, view, windowInsetsCompat);
                }
            });
            ViewCompat.requestApplyInsets(((FragmentScanBinding) getMDatabind()).lyBottomButton);
        }
        ((FragmentScanBinding) getMDatabind()).btnQ.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.scan.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScanFragment.R(this.a, view);
            }
        });
        ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setOnSelectClickListener(new SelectView.OnSelectClickListener() { // from class: com.mathsolvenow.panda.ui.main.scan.ScanFragment.initView.10
            @Override // com.mathsolvenow.panda.ui.view.SelectView.OnSelectClickListener
            public void onSelectClick() {
                FirebaseLogger.INSTANCE.logEvent("scan_click_masked_select");
            }
        });
        AppCompatImageView appCompatImageView = ((FragmentScanBinding) getMDatabind()).btnS;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "btnS");
        ViewExtKt.clickNoRepeat(appCompatImageView, 3000L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.e
            public final Object invoke(Object obj) {
                return ScanFragment.S(this.a, (View) obj);
            }
        });
        LinearLayout linearLayout = ((FragmentScanBinding) getMDatabind()).btnCalculator;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "btnCalculator");
        ViewExtKt.clickNoRepeat$default(linearLayout, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.o
            public final Object invoke(Object obj) {
                return ScanFragment.T(this.a, (View) obj);
            }
        }, 1, null);
        a0();
        O();
        M();
        J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0() {
        ((FragmentScanBinding) getMDatabind()).tvVip.setVisibility(0);
        ShapeTextView shapeTextView = ((FragmentScanBinding) getMDatabind()).tvVip;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "tvVip");
        ViewExtKt.clickNoRepeat$default(shapeTextView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.p
            public final Object invoke(Object obj) {
                return ScanFragment.k0(this.a, (View) obj);
            }
        }, 1, null);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Home_Plus_Entry_Show, MapsKt.mapOf(TuplesKt.to("isMarketingOffer", Boolean.FALSE)));
    }

    public final Object l0(String str, boolean z, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new ScanFragment$startAICrop$2(this, str, z, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void m0() {
        final LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        PhotoProcessor photoProcessor = this.photoProcessor;
        CameraManager cameraManager = null;
        if (photoProcessor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoProcessor");
            photoProcessor = null;
        }
        File fileCreatePhotoFile = photoProcessor.createPhotoFile();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        CameraManager cameraManager2 = this.cameraManager;
        if (cameraManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraManager");
        } else {
            cameraManager = cameraManager2;
        }
        cameraManager.takePhoto(fileCreatePhotoFile, new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.h
            public final Object invoke(Object obj) {
                return ScanFragment.n0(this.a, viewLifecycleOwner, jCurrentTimeMillis, (String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.i
            public final Object invoke(Object obj) {
                return ScanFragment.o0(this.a, viewLifecycleOwner, (Exception) obj);
            }
        });
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmDbFragment
    public void onDestroyView() {
        ValueAnimator valueAnimator = this.rotateAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.rotateAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
        this.rotateAnimator = null;
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void onResume() {
        super.onResume();
        LogUtils.INSTANCE.debugInfo("ScanFragment onResume");
        D();
        ((FragmentScanBinding) getMDatabind()).icBottomRight.setColorFilter(ColorUtils.getColor(2131100715));
        if (this.isToOcrActivity) {
            g0();
        }
        MainActivity activity = getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? activity : null;
        if (mainActivity != null) {
            mainActivity.syncBottomOverlayHeights("scanResume");
        }
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.scan.g
                @Override // java.lang.Runnable
                public final void run() {
                    ScanFragment.d0(this.a);
                }
            });
        }
    }

    public final void p0(Uri uri) {
        if (isActive()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), Dispatchers.getIO(), (CoroutineStart) null, new ScanFragment$startProgressUri$1(uri, jCurrentTimeMillis, this, null), 2, (Object) null);
        }
    }

    public final void q0() {
        startActivity(new Intent((Context) requireActivity(), (Class<?>) CalculatorActivity.class));
        FirebaseLogger.INSTANCE.logEvent("Home_Caculator");
    }

    public final void r0(String oPath, String cPath, RectF cropRect, Boolean isMultipleMode) {
        Context activity = getActivity();
        if (activity != null) {
            OcrActivityV9.INSTANCE.launch(activity, oPath, cPath, true, cropRect, isMultipleMode);
            FirebaseLogger.INSTANCE.logEvent("V9_OCR_Launch");
            this.isToOcrActivity = true;
            SolveStreamHelper.INSTANCE.preRequestHost();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0() {
        int i = (int) (getResources().getDisplayMetrics().density * 0.5f);
        if (!this.isMultipleMode) {
            ShapeTextView shapeTextView = ((FragmentScanBinding) getMDatabind()).tvModeSingle;
            shapeTextView.setTextColor(-15658735);
            shapeTextView.getShapeDrawableBuilder().setSolidColor(-419430401).setStrokeColor(-1).setStrokeSize(i).intoBackground();
            shapeTextView.setTypeface(Typeface.DEFAULT_BOLD);
            ShapeTextView shapeTextView2 = ((FragmentScanBinding) getMDatabind()).tvModeMultiple;
            shapeTextView2.setTextColor(-1711276033);
            shapeTextView2.getShapeDrawableBuilder().setSolidColor(0).setStrokeSize(0).intoBackground();
            shapeTextView2.setTypeface(Typeface.DEFAULT);
            ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setVisibility(0);
            ((FragmentScanBinding) getMDatabind()).gridOverlayView.setVisibility(8);
            ((FragmentScanBinding) getMDatabind()).ocrTensorFlow.setVisibility(8);
            C();
            ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setCameraScaleGestureDetector(this.scaleGestureDetector);
            ((FragmentScanBinding) getMDatabind()).previewView.setOnTouchListener(null);
            return;
        }
        ShapeTextView shapeTextView3 = ((FragmentScanBinding) getMDatabind()).tvModeMultiple;
        shapeTextView3.setTextColor(-15658735);
        shapeTextView3.getShapeDrawableBuilder().setSolidColor(-419430401).setStrokeColor(-1).setStrokeSize(i).intoBackground();
        shapeTextView3.setTypeface(Typeface.DEFAULT_BOLD);
        ShapeTextView shapeTextView4 = ((FragmentScanBinding) getMDatabind()).tvModeSingle;
        shapeTextView4.setTextColor(-1711276033);
        shapeTextView4.getShapeDrawableBuilder().setSolidColor(0).setStrokeSize(0).intoBackground();
        shapeTextView4.setTypeface(Typeface.DEFAULT);
        ((FragmentScanBinding) getMDatabind()).maskedNewSelectView.setVisibility(8);
        ((FragmentScanBinding) getMDatabind()).gridOverlayView.setVisibility(0);
        ((FragmentScanBinding) getMDatabind()).ocrTensorFlow.setVisibility(0);
        ((FragmentScanBinding) getMDatabind()).tvPhotoHint.setText(getString(R.string.auto_solve_all_questions));
        ((FragmentScanBinding) getMDatabind()).gridOverlayView.setClickable(true);
        ((FragmentScanBinding) getMDatabind()).gridOverlayView.setFocusable(true);
        ((FragmentScanBinding) getMDatabind()).gridOverlayView.setCameraScaleGestureDetector(this.scaleGestureDetector);
        ((FragmentScanBinding) getMDatabind()).previewView.setOnTouchListener(null);
    }

    @NotNull
    public final String saveBitmapToInternalStorage(@NotNull Bitmap bitmap) throws IOException {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        File file = new File(PhotoProcessor.INSTANCE.getCacheDir(), System.currentTimeMillis() + ".jpg");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
        fileOutputStream.flush();
        fileOutputStream.close();
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }

    public final void startCamera() {
        if (E()) {
            CameraManager cameraManager = this.cameraManager;
            if (cameraManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraManager");
                cameraManager = null;
            }
            cameraManager.startCamera();
            O();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateBottomMargin(int bottomNavHeight) {
        WindowInsetsCompat rootWindowInsets;
        Insets insets;
        if (!isAdded() || getView() == null || getActivity() == null) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "Fragment 未 attached，延迟更新");
            return;
        }
        if (bottomNavHeight < 0) {
            return;
        }
        int i = 0;
        if (bottomNavHeight == 0 && (rootWindowInsets = ViewCompat.getRootWindowInsets(((FragmentScanBinding) getMDatabind()).getRoot())) != null && (insets = rootWindowInsets.getInsets(WindowInsetsCompat.Type.navigationBars() | WindowInsetsCompat.Type.displayCutout())) != null) {
            i = insets.bottom;
        }
        int i2 = ((int) (TsExtractor.TS_STREAM_TYPE_HDMV_DTS * getResources().getDisplayMetrics().density)) + i;
        ViewGroup.LayoutParams layoutParams = ((FragmentScanBinding) getMDatabind()).lyBottomButton.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            if (((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin == bottomNavHeight && ((ViewGroup.MarginLayoutParams) layoutParams2).height == i2 && ((FragmentScanBinding) getMDatabind()).lyBottomButton.getPaddingBottom() == i) {
                return;
            }
            LogUtils.INSTANCE.debugInfo(this.TAG, "更新 ly_bottom_button margin: " + bottomNavHeight);
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = bottomNavHeight;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = i2;
            ((FragmentScanBinding) getMDatabind()).lyBottomButton.setPadding(((FragmentScanBinding) getMDatabind()).lyBottomButton.getPaddingLeft(), ((FragmentScanBinding) getMDatabind()).lyBottomButton.getPaddingTop(), ((FragmentScanBinding) getMDatabind()).lyBottomButton.getPaddingRight(), i);
            ((FragmentScanBinding) getMDatabind()).lyBottomButton.setLayoutParams(layoutParams);
        }
    }
}
