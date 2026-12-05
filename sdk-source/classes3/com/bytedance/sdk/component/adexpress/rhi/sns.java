package com.bytedance.sdk.component.adexpress.rhi;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class sns extends View {
    private RectF bob;
    private ValueAnimator csi;
    private float fou;
    private Context kq;
    private Paint oq;
    private int rhi;
    private boolean rjo;

    public sns(Context context) {
        super(context);
        this.rhi = TTAdConstant.STYLE_SIZE_RADIO_3_2;
        this.kq = context;
        Paint paint = new Paint();
        this.oq = paint;
        paint.setAntiAlias(true);
        this.oq.setStyle(Paint.Style.STROKE);
        this.oq.setStrokeWidth(10.0f);
        this.oq.setColor(Color.parseColor("#80FFFFFF"));
        this.bob = new RectF();
    }

    public void bob() {
        this.rjo = true;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.rjo) {
            return;
        }
        canvas.drawArc(this.bob, 270.0f, this.fou, false, this.oq);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.bob.set(5.0f, 5.0f, i - 5, i2 - 5);
    }

    public void oq() {
        ValueAnimator valueAnimator = this.csi;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void setDuration(int i) {
        this.rhi = i;
    }

    public void kq() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.csi = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.rhi);
        this.csi.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.rhi.sns.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                sns.this.fou = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sns.this.requestLayout();
            }
        });
        this.csi.start();
    }
}
