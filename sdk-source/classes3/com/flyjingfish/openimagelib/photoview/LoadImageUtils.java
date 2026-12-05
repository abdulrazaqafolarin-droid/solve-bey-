package com.flyjingfish.openimagelib.photoview;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.flyjingfish.openimagelib.utils.BitmapUtils;
import com.flyjingfish.openimagelib.utils.ExifHelper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
enum LoadImageUtils {
    INSTANCE;

    private final ExecutorService cThreadPool = Executors.newFixedThreadPool(5);
    private final Handler handler = new Handler(Looper.getMainLooper());

    LoadImageUtils() {
    }

    public static /* synthetic */ void e(Context context, OnLocalRealFinishListener onLocalRealFinishListener, String str, int[] iArr, int i) {
        if (context instanceof LifecycleOwner) {
            if (((LifecycleOwner) context).getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                onLocalRealFinishListener.a(str, iArr, false, i);
            }
        } else if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            onLocalRealFinishListener.a(str, iArr, false, i);
        }
    }

    public final /* synthetic */ void f(final Context context, final String str, final OnLocalRealFinishListener onLocalRealFinishListener) throws Throwable {
        int i;
        final int[] imageSize = BitmapUtils.getImageSize(context, str);
        int attributeInt = ExifHelper.getExifInterface(context, str).getAttributeInt("Orientation", 1);
        if (attributeInt == 3) {
            i = 180;
        } else if (attributeInt != 6) {
            i = attributeInt != 8 ? 0 : 270;
        } else {
            i = 90;
        }
        final int i2 = i;
        this.handler.post(new Runnable() { // from class: com.flyjingfish.openimagelib.photoview.b
            @Override // java.lang.Runnable
            public final void run() {
                LoadImageUtils.e(context, onLocalRealFinishListener, str, imageSize, i2);
            }
        });
    }

    public void g(final Context context, final String str, final OnLocalRealFinishListener onLocalRealFinishListener) {
        if (BitmapUtils.isWeb(str)) {
            onLocalRealFinishListener.a(str, null, true, 0);
        } else {
            this.cThreadPool.submit(new Runnable() { // from class: com.flyjingfish.openimagelib.photoview.a
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.a.f(context, str, onLocalRealFinishListener);
                }
            });
        }
    }
}
