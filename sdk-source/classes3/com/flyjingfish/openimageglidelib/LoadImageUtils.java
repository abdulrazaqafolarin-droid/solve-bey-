package com.flyjingfish.openimageglidelib;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.flyjingfish.openimagelib.listener.OnLoadBigImageListener;
import com.flyjingfish.openimagelib.utils.ExifHelper;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public enum LoadImageUtils {
    INSTANCE;

    private final ExecutorService cThreadPool = Executors.newFixedThreadPool(5);
    private final Handler handler = new Handler(Looper.getMainLooper());
    private OkHttpClient okHttpClient;

    LoadImageUtils() {
    }

    public static /* synthetic */ void i(Context context, OnLocalRealFinishListener onLocalRealFinishListener, String str, int[] iArr, int i) {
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

    public synchronized void g() {
        this.okHttpClient = ProgressManager.d().j(new OkHttpClient.Builder()).build();
    }

    public OkHttpClient getOkHttpClient() {
        if (this.okHttpClient == null) {
            g();
        }
        return this.okHttpClient;
    }

    public boolean h() {
        return this.okHttpClient != null;
    }

    public final /* synthetic */ void j(final Context context, final String str, final OnLocalRealFinishListener onLocalRealFinishListener) throws Throwable {
        int[] iArrC = BitmapUtils.c(context, str);
        int i = 0;
        final int[] iArrD = BitmapUtils.d(iArrC[0], iArrC[1]);
        int attributeInt = ExifHelper.getExifInterface(context, str).getAttributeInt("Orientation", 1);
        if (attributeInt == 3) {
            i = 180;
        } else if (attributeInt == 6) {
            i = 90;
        } else if (attributeInt == 8) {
            i = 270;
        }
        final int i2 = i;
        this.handler.post(new Runnable() { // from class: com.flyjingfish.openimageglidelib.c
            @Override // java.lang.Runnable
            public final void run() {
                LoadImageUtils.i(context, onLocalRealFinishListener, str, iArrD, i2);
            }
        });
    }

    public void k(final Context context, final String str, final OnLocalRealFinishListener onLocalRealFinishListener) {
        if (BitmapUtils.h(str)) {
            onLocalRealFinishListener.a(str, new int[]{Target.SIZE_ORIGINAL, Target.SIZE_ORIGINAL}, true, 0);
        } else {
            this.cThreadPool.submit(new Runnable() { // from class: com.flyjingfish.openimageglidelib.b
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.a.j(context, str, onLocalRealFinishListener);
                }
            });
        }
    }

    public void l(final Context context, String str, final OnLoadBigImageListener onLoadBigImageListener, final OnLocalRealFinishListener onLocalRealFinishListener) {
        Glide.with(context).asFile().m7load(str).apply((BaseRequestOptions<?>) new RequestOptions().diskCacheStrategy(DiskCacheStrategy.DATA).override(Target.SIZE_ORIGINAL, Target.SIZE_ORIGINAL)).into(new CustomTarget<File>() { // from class: com.flyjingfish.openimageglidelib.LoadImageUtils.1
            @Override // com.bumptech.glide.request.target.Target
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
                LoadImageUtils.this.k(context, file.getPath(), onLocalRealFinishListener);
            }

            @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
            public void onLoadFailed(@Nullable Drawable drawable) {
                super.onLoadFailed(drawable);
                onLoadBigImageListener.onLoadImageFailed();
            }

            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(@Nullable Drawable drawable) {
            }
        });
    }
}
