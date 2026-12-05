package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nze extends com.bytedance.sdk.openadsdk.core.rhi.syt {
    private int bob;
    private Paint kq;
    private RectF oq;

    public nze(Context context) {
        this(context, null);
    }

    private void kq() {
        setTextColor(-1);
        Paint paint = new Paint();
        this.kq = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.kq.setColor(Color.parseColor("#99333333"));
        this.kq.setAntiAlias(true);
        this.kq.setStrokeWidth(0.0f);
        this.oq = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.oq;
        float f = rectF.bottom;
        canvas.drawRoundRect(rectF, f / 2.0f, f / 2.0f, this.kq);
        canvas.translate((this.oq.right / 2.0f) - (getPaint().measureText(getText().toString()) / 2.0f), 0.0f);
        super.onDraw(canvas);
    }

    @Override // com.bytedance.sdk.openadsdk.core.rhi.syt, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            this.oq.set(0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        int iMeasureText = (int) getPaint().measureText("00");
        this.bob = iMeasureText;
        if (measuredWidth < iMeasureText) {
            measuredWidth = iMeasureText;
        }
        int i3 = measuredWidth + ((measuredHeight / 2) * 2);
        setMeasuredDimension(i3, measuredHeight);
        this.oq.set(0.0f, 0.0f, i3, measuredHeight);
    }

    public nze(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public nze(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.bob = 0;
        kq();
    }
}
