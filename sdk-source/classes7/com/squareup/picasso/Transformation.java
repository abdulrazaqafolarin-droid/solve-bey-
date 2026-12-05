package com.squareup.picasso;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public interface Transformation {
    String key();

    Bitmap transform(Bitmap bitmap);
}
