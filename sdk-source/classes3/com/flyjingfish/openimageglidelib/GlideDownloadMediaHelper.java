package com.flyjingfish.openimageglidelib;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.flyjingfish.openimagelib.beans.OpenImageUrl;
import com.flyjingfish.openimagelib.enums.MediaType;
import com.flyjingfish.openimagelib.listener.DownloadMediaHelper;
import com.flyjingfish.openimagelib.listener.OnDownloadMediaListener;
import com.flyjingfish.openimagelib.utils.SaveImageUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class GlideDownloadMediaHelper implements DownloadMediaHelper {
    @Override // com.flyjingfish.openimagelib.listener.DownloadMediaHelper
    public void download(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, OpenImageUrl openImageUrl, OnDownloadMediaListener onDownloadMediaListener) {
        final String videoUrl = openImageUrl.getType() == MediaType.VIDEO ? openImageUrl.getVideoUrl() : openImageUrl.getImageUrl();
        boolean zH = LoadImageUtils.INSTANCE.h();
        if (onDownloadMediaListener != null) {
            onDownloadMediaListener.onDownloadStart(zH);
        }
        Context applicationContext = fragmentActivity.getApplicationContext();
        final String string = UUID.randomUUID().toString();
        final HashMap map = new HashMap();
        map.put(string, onDownloadMediaListener);
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.flyjingfish.openimageglidelib.GlideDownloadMediaHelper.1
            public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner2, @NonNull Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    map.clear();
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                    ProgressManager.d().h(videoUrl);
                }
            }
        });
        if (zH) {
            ProgressManager.d().b(videoUrl, new ProgressListener() { // from class: com.flyjingfish.openimageglidelib.GlideDownloadMediaHelper.2
                @Override // com.flyjingfish.openimageglidelib.ProgressListener
                public void b(ProgressInfo progressInfo) {
                    OnDownloadMediaListener onDownloadMediaListener2 = (OnDownloadMediaListener) map.get(string);
                    if (onDownloadMediaListener2 != null) {
                        onDownloadMediaListener2.onDownloadProgress(progressInfo.e());
                    }
                }

                @Override // com.flyjingfish.openimageglidelib.ProgressListener
                public void a(long j, Exception exc) {
                }
            });
        }
        Glide.with(fragmentActivity).downloadOnly().skipMemoryCache(true).m7load(videoUrl).into(new AnonymousClass3(map, string, applicationContext, openImageUrl));
    }

    /* JADX INFO: renamed from: com.flyjingfish.openimageglidelib.GlideDownloadMediaHelper$3, reason: invalid class name */
    public class AnonymousClass3 extends CustomTarget<File> {
        public final /* synthetic */ Map d;
        public final /* synthetic */ String e;
        public final /* synthetic */ Context f;
        public final /* synthetic */ OpenImageUrl g;

        public AnonymousClass3(Map map, String str, Context context, OpenImageUrl openImageUrl) {
            this.d = map;
            this.e = str;
            this.f = context;
            this.g = openImageUrl;
        }

        public static /* synthetic */ void b(Map map, String str, String str2) {
            OnDownloadMediaListener onDownloadMediaListener = (OnDownloadMediaListener) map.get(str);
            if (onDownloadMediaListener != null) {
                if (TextUtils.isEmpty(str2)) {
                    onDownloadMediaListener.onDownloadFailed();
                } else {
                    onDownloadMediaListener.onDownloadSuccess(str2);
                }
            }
        }

        @Override // com.bumptech.glide.request.target.Target
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
            if (this.d.get(this.e) != null) {
                SaveImageUtils saveImageUtils = SaveImageUtils.INSTANCE;
                Context context = this.f;
                boolean z2 = this.g.getType() == MediaType.VIDEO;
                final Map map = this.d;
                final String str = this.e;
                saveImageUtils.saveFile(context, file, z2, new SaveImageUtils.OnSaveFinish() { // from class: com.flyjingfish.openimageglidelib.a
                    @Override // com.flyjingfish.openimagelib.utils.SaveImageUtils.OnSaveFinish
                    public final void onFinish(String str2) {
                        GlideDownloadMediaHelper.AnonymousClass3.b(map, str, str2);
                    }
                });
            }
        }

        @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
        public void onLoadFailed(@Nullable Drawable drawable) {
            super.onLoadFailed(drawable);
            OnDownloadMediaListener onDownloadMediaListener = (OnDownloadMediaListener) this.d.get(this.e);
            if (onDownloadMediaListener != null) {
                onDownloadMediaListener.onDownloadFailed();
            }
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onLoadCleared(@Nullable Drawable drawable) {
        }
    }
}
