package com.flyjingfish.openimagelib.photoview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
interface ImageRegionDecoder {
    @NonNull
    Point a(Context context, @NonNull Uri uri) throws Exception;

    @NonNull
    Bitmap b(@NonNull Rect rect, int i);

    boolean isReady();
}
