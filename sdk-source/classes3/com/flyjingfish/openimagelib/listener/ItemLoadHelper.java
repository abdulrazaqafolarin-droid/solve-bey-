package com.flyjingfish.openimagelib.listener;

import android.content.Context;
import android.widget.ImageView;
import com.flyjingfish.openimagelib.beans.OpenImageUrl;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Deprecated
public interface ItemLoadHelper {
    void loadImage(Context context, OpenImageUrl openImageUrl, String str, ImageView imageView, int i, int i2, OnLoadCoverImageListener onLoadCoverImageListener);
}
