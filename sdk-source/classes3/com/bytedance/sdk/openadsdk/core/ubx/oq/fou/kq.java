package com.bytedance.sdk.openadsdk.core.ubx.oq.fou;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bytedance.adsdk.ugeno.fou;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends View {
    private RectF bob;
    private int csi;
    private int dgq;
    private int fou;
    private Paint kq;
    private String nn;
    private Paint oq;
    private float rhi;
    private float rjo;
    private float suf;
    private int syt;
    private fou ubx;
    private ValueAnimator vvw;
    private int wki;

    public kq(Context context) {
        super(context);
        this.fou = com.bytedance.adsdk.ugeno.rjo.kq.kq("#FFD813");
        this.csi = com.bytedance.adsdk.ugeno.rjo.kq.kq("rgba(0, 0, 0, 0.5)");
        this.rhi = 3.0f;
        this.rjo = 0.0f;
        this.syt = 0;
        this.dgq = 100;
        this.nn = "line";
        this.wki = 1000;
        setBackgroundColor(0);
        kq();
    }

    private void oq(Canvas canvas) {
        Paint paint = this.kq;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        float width = getWidth();
        float f = this.rhi;
        float f2 = this.rjo;
        canvas.drawRoundRect(0.0f, 0.0f, width, f, f2, f2, this.kq);
        float width2 = (getWidth() * this.suf) / this.dgq;
        this.oq.setStyle(style);
        if (!TextUtils.equals(this.nn, "line_reverse")) {
            float f3 = this.rhi;
            float f4 = this.rjo;
            canvas.drawRoundRect(0.0f, 0.0f, width2, f3, f4, f4, this.oq);
        } else {
            float width3 = getWidth() - width2;
            float width4 = getWidth();
            float f5 = this.rhi;
            float f6 = this.rjo;
            canvas.drawRoundRect(width3, 0.0f, width4, f5, f6, f6, this.oq);
        }
    }

    public int getMaxProgress() {
        return this.dgq;
    }

    public int getProgress() {
        return this.syt;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.vvw;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (TextUtils.equals(this.nn, "ring") || TextUtils.equals(this.nn, "ring_reverse")) {
            kq(canvas);
        } else {
            oq(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        fou fouVar = this.ubx;
        if (fouVar != null) {
            int[] iArrKq = fouVar.kq(i, i2);
            super.onMeasure(iArrKq[0], iArrKq[1]);
        } else {
            super.onMeasure(i, i2);
        }
        if (TextUtils.equals(this.nn, "ring") || TextUtils.equals(this.nn, "ring_reverse")) {
            int iMin = Math.min(getMeasuredWidth(), getMeasuredHeight());
            setMeasuredDimension(iMin, iMin);
        } else {
            setMeasuredDimension(getMeasuredWidth(), (int) this.rhi);
        }
        fou fouVar2 = this.ubx;
        if (fouVar2 != null) {
            fouVar2.csi();
        }
    }

    public void setAnimationDuration(int i) {
        this.wki = i;
        this.vvw.setDuration(i);
    }

    public void setMaxProgress(int i) {
        this.dgq = i;
        invalidate();
    }

    public void setProgress(int i) {
        int iMin = Math.min(i, this.dgq);
        this.syt = iMin;
        if (iMin < 0) {
            this.syt = 0;
        }
        ValueAnimator valueAnimator = this.vvw;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.vvw.setFloatValues(this.suf, this.syt);
            Log.d("UGenRender", "setProgress: animatedProgress=" + this.suf + " progress=" + i);
            this.vvw.start();
        }
    }

    private void kq() {
        Paint paint = new Paint(1);
        this.kq = paint;
        paint.setColor(this.csi);
        Paint paint2 = this.kq;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        Paint paint3 = new Paint(1);
        this.oq = paint3;
        paint3.setColor(this.fou);
        this.oq.setStyle(style);
        this.bob = new RectF();
        this.suf = this.syt;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(new float[0]);
        this.vvw = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.wki);
        this.vvw.setInterpolator(new LinearInterpolator());
        this.vvw.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.ubx.oq.fou.kq.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                kq.this.suf = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kq.this.invalidate();
            }
        });
    }

    public kq oq(int i) {
        this.kq.setColor(i);
        return this;
    }

    public kq oq(float f) {
        this.rjo = f;
        return this;
    }

    private void kq(Canvas canvas) {
        float f;
        int i;
        float f2 = this.rhi / 2.0f;
        this.bob.set(f2, f2, getWidth() - f2, getHeight() - f2);
        Paint paint = this.kq;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.kq.setStrokeWidth(this.rhi);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, (getWidth() / 2.0f) - f2, this.kq);
        if (TextUtils.equals(this.nn, "ring_reverse")) {
            f = this.suf * (-360.0f);
            i = this.dgq;
        } else {
            f = this.suf * 360.0f;
            i = this.dgq;
        }
        float f3 = f / i;
        this.oq.setStyle(style);
        this.oq.setStrokeWidth(this.rhi);
        if (this.rjo <= 0.0f) {
            this.oq.setStrokeCap(Paint.Cap.SQUARE);
        } else {
            this.oq.setStrokeCap(Paint.Cap.ROUND);
        }
        canvas.drawArc(this.bob, -90.0f, f3, false, this.oq);
    }

    public kq kq(int i) {
        this.oq.setColor(i);
        return this;
    }

    public kq kq(float f) {
        this.rhi = f;
        invalidate();
        return this;
    }

    public kq kq(String str) {
        this.nn = str;
        return this;
    }

    public void kq(fou fouVar) {
        this.ubx = fouVar;
    }
}
