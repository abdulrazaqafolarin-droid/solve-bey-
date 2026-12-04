package com.mathsolvenow.panda.ui.multiphoto;

import android.net.Uri;
import android.os.Handler;
import com.mathsolvenow.libbase.util.LogUtils;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiPhotoActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"com/mathsolvenow/panda/ui/multiphoto/MultiPhotoActivity$cropCurrentPhotoInBackground$1", "Lcom/yalantis/ucrop/callback/BitmapCropCallback;", "onBitmapCropped", "", "resultUri", "Landroid/net/Uri;", "offsetX", "", "offsetY", "imageWidth", "imageHeight", "onCropFailure", "t", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MultiPhotoActivity$cropCurrentPhotoInBackground$1 implements BitmapCropCallback {
    public final /* synthetic */ MultiPhotoActivity a;
    public final /* synthetic */ int b;

    public MultiPhotoActivity$cropCurrentPhotoInBackground$1(MultiPhotoActivity multiPhotoActivity, int i) {
        this.a = multiPhotoActivity;
        this.b = i;
    }

    public static final void c(MultiPhotoActivity multiPhotoActivity) {
        Function0 function0 = multiPhotoActivity.onAllCropsComplete;
        if (function0 != null) {
            function0.invoke();
        }
        multiPhotoActivity.onAllCropsComplete = null;
    }

    public static final void d(MultiPhotoActivity multiPhotoActivity) {
        Function0 function0 = multiPhotoActivity.onAllCropsComplete;
        if (function0 != null) {
            function0.invoke();
        }
        multiPhotoActivity.onAllCropsComplete = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBitmapCropped(Uri resultUri, int offsetX, int offsetY, int imageWidth, int imageHeight) {
        Intrinsics.checkNotNullParameter(resultUri, "resultUri");
        ((MultiPhotoViewModel) this.a.getMViewModel()).updateCroppedPath(this.b, resultUri.getPath());
        if (this.a.pendingCropJobs.decrementAndGet() <= 0) {
            Handler handler = this.a.mainHandler;
            final MultiPhotoActivity multiPhotoActivity = this.a;
            handler.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.multiphoto.k0
                @Override // java.lang.Runnable
                public final void run() {
                    MultiPhotoActivity$cropCurrentPhotoInBackground$1.c(multiPhotoActivity);
                }
            });
        }
    }

    public void onCropFailure(Throwable t) {
        Intrinsics.checkNotNullParameter(t, "t");
        LogUtils.INSTANCE.debugInfo("MultiPhoto", "后台裁剪失败: " + t);
        if (this.a.pendingCropJobs.decrementAndGet() <= 0) {
            Handler handler = this.a.mainHandler;
            final MultiPhotoActivity multiPhotoActivity = this.a;
            handler.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.multiphoto.l0
                @Override // java.lang.Runnable
                public final void run() {
                    MultiPhotoActivity$cropCurrentPhotoInBackground$1.d(multiPhotoActivity);
                }
            });
        }
    }
}
