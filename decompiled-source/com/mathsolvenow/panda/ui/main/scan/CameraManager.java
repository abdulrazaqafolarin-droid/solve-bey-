package com.mathsolvenow.panda.ui.main.scan;

import android.content.Context;
import android.util.Rational;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCaseGroup;
import androidx.camera.core.ViewPort;
import androidx.camera.core.ZoomState;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.google.common.util.concurrent.ListenableFuture;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CameraManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 V2\u00020\u0001:\u0001VB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0012J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0017JP\u0010$\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\n0\u001b2\u0016\u0010#\u001a\u0012\u0012\b\u0012\u00060!j\u0002`\"\u0012\u0004\u0012\u00020\n0\u001b¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0015¢\u0006\u0004\b/\u0010\u0017J\u000f\u00100\u001a\u00020\nH\u0002¢\u0006\u0004\b0\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010E\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR$\u0010U\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010T¨\u0006W"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/scan/CameraManager;", "Landroidx/lifecycle/LifecycleObserver;", "Landroid/content/Context;", "context", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroidx/camera/view/PreviewView;", "previewView", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleOwner;Landroidx/camera/view/PreviewView;)V", "", "startCamera", "()V", "", "ratio", "setZoomRatio", "(F)V", "getCurrentZoomRatio", "()F", "getMinZoomRatio", "getMaxZoomRatio", "", "toggleFlashlight", "()Z", "getFlashlight", "Ljava/io/File;", "outputFile", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", RewardPlus.NAME, MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "onImageSaved", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onError", "takePhoto", "(Ljava/io/File;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroidx/camera/core/CameraControl;", "getCameraControl", "()Landroidx/camera/core/CameraControl;", "Landroidx/camera/core/CameraInfo;", "getCameraInfo", "()Landroidx/camera/core/CameraInfo;", "Landroidx/camera/core/ImageCapture;", "getImageCapture", "()Landroidx/camera/core/ImageCapture;", "isInitialized", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/lifecycle/LifecycleOwner;", "c", "Landroidx/camera/view/PreviewView;", "Landroidx/camera/core/CameraControl;", "cameraControl", "e", "Landroidx/camera/core/CameraInfo;", "cameraInfo", "f", "Landroidx/camera/core/ImageCapture;", "imageCapture", "Ljava/util/concurrent/Executor;", "g", "Ljava/util/concurrent/Executor;", "mainExecutor", "h", "F", "currentZoomRatio", "", "i", "J", "initStartTime", "Ljava/util/concurrent/atomic/AtomicBoolean;", "j", "Ljava/util/concurrent/atomic/AtomicBoolean;", "firstFrameReceived", "Landroidx/camera/core/ImageAnalysis;", CampaignEx.JSON_KEY_AD_K, "Landroidx/camera/core/ImageAnalysis;", "getImageAnalysis", "()Landroidx/camera/core/ImageAnalysis;", "setImageAnalysis", "(Landroidx/camera/core/ImageAnalysis;)V", "imageAnalysis", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CameraManager implements LifecycleObserver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LifecycleOwner lifecycleOwner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final PreviewView previewView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public CameraControl cameraControl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public CameraInfo cameraInfo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public ImageCapture imageCapture;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Executor mainExecutor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public float currentZoomRatio;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public long initStartTime;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public AtomicBoolean firstFrameReceived;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public ImageAnalysis imageAnalysis;

    public CameraManager(@NotNull Context context, @NotNull LifecycleOwner lifecycleOwner, @NotNull PreviewView previewView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        this.context = context;
        this.lifecycleOwner = lifecycleOwner;
        this.previewView = previewView;
        Executor mainExecutor = ContextCompat.getMainExecutor(context);
        Intrinsics.checkNotNullExpressionValue(mainExecutor, "getMainExecutor(...)");
        this.mainExecutor = mainExecutor;
        this.currentZoomRatio = 1.0f;
        this.firstFrameReceived = new AtomicBoolean(false);
    }

    public static final void e(final CameraManager cameraManager) {
        final ListenableFuture companion = ProcessCameraProvider.Companion.getInstance(cameraManager.context);
        LogUtils.INSTANCE.debugInfo("CameraManager", "initCameraV1调用，id:" + companion.hashCode());
        companion.addListener(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.scan.b
            @Override // java.lang.Runnable
            public final void run() {
                CameraManager.f(companion, cameraManager);
            }
        }, cameraManager.mainExecutor);
    }

    public static final void f(ListenableFuture listenableFuture, final CameraManager cameraManager) {
        try {
            LogUtils.INSTANCE.debugInfo("CameraManager", "initCameraV1 addListener 调用");
            ProcessCameraProvider processCameraProvider = (ProcessCameraProvider) listenableFuture.get();
            CameraSelector cameraSelectorBuild = new CameraSelector.Builder().requireLensFacing(1).build();
            Intrinsics.checkNotNullExpressionValue(cameraSelectorBuild, "build(...)");
            ViewPort viewPortBuild = new ViewPort.Builder(new Rational(cameraManager.previewView.getMeasuredWidth(), cameraManager.previewView.getMeasuredHeight()), cameraManager.previewView.getDisplay().getRotation()).build();
            Intrinsics.checkNotNullExpressionValue(viewPortBuild, "build(...)");
            Preview previewBuild = new Preview.Builder().setTargetAspectRatio(1).setTargetRotation(cameraManager.previewView.getDisplay().getRotation()).build();
            previewBuild.setSurfaceProvider(cameraManager.previewView.getSurfaceProvider());
            Intrinsics.checkNotNullExpressionValue(previewBuild, "also(...)");
            ImageCapture imageCaptureBuild = new ImageCapture.Builder().setTargetAspectRatio(1).setCaptureMode(0).setTargetRotation(cameraManager.previewView.getDisplay().getRotation()).build();
            Intrinsics.checkNotNullExpressionValue(imageCaptureBuild, "build(...)");
            ImageAnalysis imageAnalysisBuild = new ImageAnalysis.Builder().setBackpressureStrategy(0).build();
            imageAnalysisBuild.setAnalyzer(cameraManager.mainExecutor, new ImageAnalysis.Analyzer() { // from class: com.mathsolvenow.panda.ui.main.scan.c
                public final void analyze(ImageProxy imageProxy) {
                    CameraManager.g(this.a, imageProxy);
                }
            });
            cameraManager.imageAnalysis = imageAnalysisBuild;
            UseCaseGroup.Builder builderAddUseCase = new UseCaseGroup.Builder().addUseCase(previewBuild).addUseCase(imageCaptureBuild);
            ImageAnalysis imageAnalysis = cameraManager.imageAnalysis;
            Intrinsics.checkNotNull(imageAnalysis);
            UseCaseGroup useCaseGroupBuild = builderAddUseCase.addUseCase(imageAnalysis).setViewPort(viewPortBuild).build();
            Intrinsics.checkNotNullExpressionValue(useCaseGroupBuild, "build(...)");
            processCameraProvider.unbindAll();
            Camera cameraBindToLifecycle = processCameraProvider.bindToLifecycle(cameraManager.lifecycleOwner, cameraSelectorBuild, useCaseGroupBuild);
            cameraManager.cameraControl = cameraBindToLifecycle.getCameraControl();
            cameraManager.cameraInfo = cameraBindToLifecycle.getCameraInfo();
            cameraManager.imageCapture = imageCaptureBuild;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("CameraManager", "相机初始化失败：" + e);
        }
    }

    public static final void g(CameraManager cameraManager, ImageProxy imageProxy) {
        Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
        try {
            try {
                if (!cameraManager.firstFrameReceived.get()) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - cameraManager.initStartTime;
                    LogUtils.INSTANCE.debugInfo("CameraManager", "首帧耗时: " + jCurrentTimeMillis + "ms");
                    cameraManager.firstFrameReceived.set(true);
                    ImageAnalysis imageAnalysis = cameraManager.imageAnalysis;
                    if (imageAnalysis != null) {
                        imageAnalysis.clearAnalyzer();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            imageProxy.close();
        }
    }

    public final void d() {
        this.initStartTime = System.currentTimeMillis();
        this.firstFrameReceived.set(false);
        this.previewView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.scan.a
            @Override // java.lang.Runnable
            public final void run() {
                CameraManager.e(this.a);
            }
        });
    }

    @Nullable
    public final CameraControl getCameraControl() {
        CameraControl cameraControl = this.cameraControl;
        if (cameraControl != null) {
            if (cameraControl != null) {
                return cameraControl;
            }
            Intrinsics.throwUninitializedPropertyAccessException("cameraControl");
        }
        return null;
    }

    @Nullable
    public final CameraInfo getCameraInfo() {
        CameraInfo cameraInfo = this.cameraInfo;
        if (cameraInfo != null) {
            return cameraInfo;
        }
        return null;
    }

    public final float getCurrentZoomRatio() {
        return this.currentZoomRatio;
    }

    public final boolean getFlashlight() {
        CameraInfo cameraInfo;
        LiveData torchState;
        Integer num;
        return (this.cameraControl == null || (cameraInfo = this.cameraInfo) == null || (torchState = cameraInfo.getTorchState()) == null || (num = (Integer) torchState.getValue()) == null || num.intValue() != 1) ? false : true;
    }

    @Nullable
    public final ImageAnalysis getImageAnalysis() {
        return this.imageAnalysis;
    }

    @Nullable
    public final ImageCapture getImageCapture() {
        return this.imageCapture;
    }

    public final float getMaxZoomRatio() {
        LiveData zoomState;
        ZoomState zoomState2;
        CameraInfo cameraInfo = this.cameraInfo;
        if (cameraInfo == null || (zoomState = cameraInfo.getZoomState()) == null || (zoomState2 = (ZoomState) zoomState.getValue()) == null) {
            return 1.0f;
        }
        return zoomState2.getMaxZoomRatio();
    }

    public final float getMinZoomRatio() {
        LiveData zoomState;
        ZoomState zoomState2;
        CameraInfo cameraInfo = this.cameraInfo;
        if (cameraInfo == null || (zoomState = cameraInfo.getZoomState()) == null || (zoomState2 = (ZoomState) zoomState.getValue()) == null) {
            return 1.0f;
        }
        return zoomState2.getMinZoomRatio();
    }

    public final boolean isInitialized() {
        return (this.cameraControl == null || this.cameraInfo == null || this.imageCapture == null) ? false : true;
    }

    public final void setImageAnalysis(@Nullable ImageAnalysis imageAnalysis) {
        this.imageAnalysis = imageAnalysis;
    }

    public final void setZoomRatio(float ratio) {
        CameraControl cameraControl = this.cameraControl;
        if (cameraControl != null) {
            if (cameraControl == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraControl");
                cameraControl = null;
            }
            cameraControl.setZoomRatio(ratio);
            this.currentZoomRatio = ratio;
        }
    }

    public final void startCamera() {
        d();
    }

    public final void takePhoto(@NotNull final File outputFile, @NotNull final Function1<? super String, Unit> onImageSaved, @NotNull final Function1<? super Exception, Unit> onError) {
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        Intrinsics.checkNotNullParameter(onImageSaved, "onImageSaved");
        Intrinsics.checkNotNullParameter(onError, "onError");
        ImageCapture imageCapture = this.imageCapture;
        if (imageCapture == null) {
            onError.invoke(new Exception("相机未初始化"));
            return;
        }
        ImageCapture.OutputFileOptions outputFileOptionsBuild = new ImageCapture.OutputFileOptions.Builder(outputFile).build();
        Intrinsics.checkNotNullExpressionValue(outputFileOptionsBuild, "build(...)");
        imageCapture.takePicture(outputFileOptionsBuild, this.mainExecutor, new ImageCapture.OnImageSavedCallback() { // from class: com.mathsolvenow.panda.ui.main.scan.CameraManager.takePhoto.1
            public void onError(ImageCaptureException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                LogUtils.INSTANCE.debugInfo("CameraManager", "拍照失败: " + exception.getMessage());
                onError.invoke(exception);
            }

            public void onImageSaved(ImageCapture.OutputFileResults outputFileResults) {
                Intrinsics.checkNotNullParameter(outputFileResults, "outputFileResults");
                Function1<String, Unit> function1 = onImageSaved;
                String absolutePath = outputFile.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                function1.invoke(absolutePath);
            }
        });
    }

    public final boolean toggleFlashlight() {
        LiveData torchState;
        if (this.cameraControl == null) {
            return false;
        }
        CameraInfo cameraInfo = this.cameraInfo;
        CameraControl cameraControl = null;
        Integer num = (cameraInfo == null || (torchState = cameraInfo.getTorchState()) == null) ? null : (Integer) torchState.getValue();
        boolean z = num == null || num.intValue() != 1;
        CameraControl cameraControl2 = this.cameraControl;
        if (cameraControl2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraControl");
        } else {
            cameraControl = cameraControl2;
        }
        cameraControl.enableTorch(z);
        return z;
    }
}
