package com.flyjingfish.openimagelib.listener;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public interface OnLoadBigImageListener {
    void onLoadImageFailed();

    void onLoadImageSuccess(Drawable drawable, String str);
}
