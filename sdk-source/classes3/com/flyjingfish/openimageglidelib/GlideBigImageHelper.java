package com.flyjingfish.openimageglidelib;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.flyjingfish.openimagelib.listener.BigImageHelper;
import com.flyjingfish.openimagelib.listener.OnLoadBigImageListener;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class GlideBigImageHelper implements BigImageHelper {
    @Override // com.flyjingfish.openimagelib.listener.BigImageHelper
    public void loadImage(final Context context, final String str, final OnLoadBigImageListener onLoadBigImageListener) {
        LoadImageUtils.INSTANCE.k(context, str, new OnLocalRealFinishListener() { // from class: com.flyjingfish.openimageglidelib.GlideBigImageHelper.1
            @Override // com.flyjingfish.openimageglidelib.OnLocalRealFinishListener
            public void a(final String str2, int[] iArr, boolean z2, int i) {
                if (z2) {
                    LoadImageUtils.INSTANCE.l(context, str, onLoadBigImageListener, this);
                    return;
                }
                RequestOptions requestOptionsDiskCacheStrategy = new RequestOptions().diskCacheStrategy(DiskCacheStrategy.ALL);
                if (i == 90 || i == 270) {
                    requestOptionsDiskCacheStrategy.override(iArr[1], iArr[0]);
                } else {
                    requestOptionsDiskCacheStrategy.override(iArr[0], iArr[1]);
                }
                Glide.with(context).m16load(str2).apply((BaseRequestOptions<?>) requestOptionsDiskCacheStrategy).into(new CustomTarget<Drawable>() { // from class: com.flyjingfish.openimageglidelib.GlideBigImageHelper.1.1
                    @Override // com.bumptech.glide.request.target.Target
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                        onLoadBigImageListener.onLoadImageSuccess(drawable, str2);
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
        });
    }
}
