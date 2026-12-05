package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface DrawingContent extends Content {
    void draw(Canvas canvas, Matrix matrix, int i2);

    void getBounds(RectF rectF, Matrix matrix, boolean z);
}
