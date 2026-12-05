package com.flyjingfish.openimagelib;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.flyjingfish.openimagelib.beans.OpenImageUrl;
import com.flyjingfish.openimagelib.listener.DownloadMediaHelper;
import com.flyjingfish.openimagelib.listener.OnDownloadMediaListener;
import com.flyjingfish.openimagelib.listener.OnLoadBigImageListener;
import com.flyjingfish.openimagelib.utils.ActivityCompatHelper;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
enum NetworkHelper {
    INSTANCE;

    public void e(FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner, OpenImageUrl openImageUrl, OnDownloadMediaListener onDownloadMediaListener) {
        DownloadMediaHelper downloadMediaHelper = OpenImageConfig.getInstance().getDownloadMediaHelper();
        if (downloadMediaHelper == null) {
            if (ImageLoadUtils.z().O()) {
                throw new IllegalArgumentException("DownloadMediaHelper 不可为null 请调用 OpenImageConfig 的 setDownloadMediaHelper 来设置");
            }
            return;
        }
        final String string = UUID.randomUUID().toString();
        final HashMap map = new HashMap();
        map.put(string, onDownloadMediaListener);
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.flyjingfish.openimagelib.NetworkHelper.3
            public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner2, @NonNull Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    map.clear();
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                }
            }
        };
        downloadMediaHelper.download(fragmentActivity, lifecycleOwner, openImageUrl, new OnDownloadMediaListener() { // from class: com.flyjingfish.openimagelib.NetworkHelper.4
            @Override // com.flyjingfish.openimagelib.listener.OnDownloadMediaListener
            public void onDownloadFailed() {
                if (!ActivityCompatHelper.isMainThread() && ImageLoadUtils.z().O()) {
                    throw new RuntimeException("必须在主线程回调 onDownloadFailed");
                }
                OnDownloadMediaListener onDownloadMediaListener2 = (OnDownloadMediaListener) map.get(string);
                if (onDownloadMediaListener2 != null) {
                    onDownloadMediaListener2.onDownloadFailed();
                }
            }

            @Override // com.flyjingfish.openimagelib.listener.OnDownloadMediaListener
            public void onDownloadProgress(int i) {
                if (!ActivityCompatHelper.isMainThread() && ImageLoadUtils.z().O()) {
                    throw new RuntimeException("必须在主线程回调 onDownloadProgress");
                }
                OnDownloadMediaListener onDownloadMediaListener2 = (OnDownloadMediaListener) map.get(string);
                if (onDownloadMediaListener2 != null) {
                    onDownloadMediaListener2.onDownloadProgress(i);
                }
            }

            @Override // com.flyjingfish.openimagelib.listener.OnDownloadMediaListener
            public void onDownloadStart(boolean z2) {
                if (!ActivityCompatHelper.isMainThread() && ImageLoadUtils.z().O()) {
                    throw new RuntimeException("必须在主线程回调 onDownloadStart");
                }
                OnDownloadMediaListener onDownloadMediaListener2 = (OnDownloadMediaListener) map.get(string);
                if (onDownloadMediaListener2 != null) {
                    onDownloadMediaListener2.onDownloadStart(z2);
                }
            }

            @Override // com.flyjingfish.openimagelib.listener.OnDownloadMediaListener
            public void onDownloadSuccess(String str) {
                if (!ActivityCompatHelper.isMainThread() && ImageLoadUtils.z().O()) {
                    throw new RuntimeException("必须在主线程回调 onDownloadSuccess");
                }
                OnDownloadMediaListener onDownloadMediaListener2 = (OnDownloadMediaListener) map.get(string);
                if (onDownloadMediaListener2 != null) {
                    onDownloadMediaListener2.onDownloadSuccess(str);
                }
            }
        });
        lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
    }

    public void f(Context context, String str, OnLoadBigImageListener onLoadBigImageListener, LifecycleOwner lifecycleOwner) {
        final String string = UUID.randomUUID().toString();
        final HashMap map = new HashMap();
        map.put(string, onLoadBigImageListener);
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.flyjingfish.openimagelib.NetworkHelper.1
            public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner2, @NonNull Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    map.clear();
                    lifecycleOwner2.getLifecycle().removeObserver(this);
                }
            }
        };
        OpenImageConfig.getInstance().getBigImageHelper().loadImage(context, str, new OnLoadBigImageListener() { // from class: com.flyjingfish.openimagelib.NetworkHelper.2
            @Override // com.flyjingfish.openimagelib.listener.OnLoadBigImageListener
            public void onLoadImageFailed() {
                OnLoadBigImageListener onLoadBigImageListener2 = (OnLoadBigImageListener) map.get(string);
                if (onLoadBigImageListener2 != null) {
                    onLoadBigImageListener2.onLoadImageFailed();
                }
            }

            @Override // com.flyjingfish.openimagelib.listener.OnLoadBigImageListener
            public void onLoadImageSuccess(Drawable drawable, String str2) {
                OnLoadBigImageListener onLoadBigImageListener2 = (OnLoadBigImageListener) map.get(string);
                if (onLoadBigImageListener2 != null) {
                    onLoadBigImageListener2.onLoadImageSuccess(drawable, str2);
                }
            }
        });
        lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
    }
}
