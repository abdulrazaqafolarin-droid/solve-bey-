package com.bytedance.sdk.openadsdk.nze;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends View {
    private float bob;
    private final Paint kq;
    private float oq;

    public kq(Context context) {
        super(context);
        setBackgroundColor(Color.parseColor("#8A8A8A"));
        Paint paint = new Paint();
        this.kq = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.bob;
        if (f > 0.0f) {
            float f2 = this.oq;
            canvas.drawLine(0.0f, f2, f, f2, this.kq);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i2;
        this.oq = (1.0f * f) / 2.0f;
        this.kq.setStrokeWidth(f);
    }

    public void setProgress(float f) {
        this.bob = getWidth() * f;
        invalidate();
    }
}
