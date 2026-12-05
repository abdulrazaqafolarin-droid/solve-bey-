package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@SuppressLint({"AppCompatCustomView"})
public class suf extends com.bytedance.sdk.openadsdk.core.rhi.fou {
    private Paint kq;
    private RectF oq;

    public suf(Context context) {
        super(context);
        kq();
    }

    private void kq() {
        Paint paint = new Paint();
        this.kq = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.kq.setColor(Color.parseColor("#99333333"));
        this.kq.setAntiAlias(true);
        this.kq.setStrokeWidth(0.0f);
        this.oq = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.oq;
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, rectF.bottom / 2.0f, this.kq);
        super.onDraw(canvas);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rhi.fou, android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.oq.right == getMeasuredWidth() && this.oq.bottom == getMeasuredHeight()) {
            return;
        }
        this.oq.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }
}
