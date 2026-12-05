package com.bytedance.adsdk.ugeno.dgq.rhi;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.Log;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.fou;
import com.bytedance.adsdk.ugeno.kq.rjo;
import com.bytedance.adsdk.ugeno.kq.syt;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends TextView implements IAnimation, rjo {
    private syt bob;
    private float csi;
    private float fou;
    private fou kq;
    private float oq;
    private float rhi;
    private float rjo;

    public kq(Context context) {
        super(context);
        this.fou = -1.0f;
        this.rhi = 1.0f;
        this.rjo = 0.0f;
        this.bob = new syt(this);
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        fou fouVar = this.kq;
        if (fouVar != null) {
            fouVar.oq(canvas);
        }
    }

    public float getBorderRadius() {
        return this.bob.kq();
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation, com.bytedance.adsdk.ugeno.kq.rjo
    public float getRipple() {
        return this.oq;
    }

    @Override // com.bytedance.adsdk.ugeno.kq.rjo
    public float getRubIn() {
        return this.bob.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.kq.rjo
    public float getShine() {
        return this.bob.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.kq.rjo
    public float getStretch() {
        return this.bob.getStretch();
    }

    public void kq(fou fouVar) {
        this.kq = fouVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        fou fouVar = this.kq;
        if (fouVar != null) {
            fouVar.rjo();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fou fouVar = this.kq;
        if (fouVar != null) {
            fouVar.syt();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        fou fouVar = this.kq;
        if (fouVar != null) {
            fouVar.kq(canvas, this);
            this.kq.kq(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        fou fouVar = this.kq;
        if (fouVar != null) {
            fouVar.kq(i, i2, i3, i4);
        }
        if (z2 && this.fou > 0.0f) {
            kq(((i3 - i) - getCompoundPaddingLeft()) - getCompoundPaddingRight(), ((i4 - i2) - getCompoundPaddingBottom()) - getCompoundPaddingTop());
        }
        super.onLayout(z2, i, i2, i3, i4);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        fou fouVar = this.kq;
        if (fouVar == null) {
            super.onMeasure(i, i2);
        } else {
            int[] iArrKq = fouVar.kq(i, i2);
            super.onMeasure(iArrKq[0], iArrKq[1]);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        fou fouVar = this.kq;
        if (fouVar != null) {
            fouVar.oq(i, i2, i3, i3);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.bob.kq(i);
    }

    public void setBorderRadius(float f) {
        syt sytVar = this.bob;
        if (sytVar != null) {
            sytVar.kq(f);
        }
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.rhi = f2;
        this.rjo = f;
    }

    public void setMinTextSize(float f) {
        this.fou = f;
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float f) {
        this.oq = f;
        syt sytVar = this.bob;
        if (sytVar != null) {
            sytVar.oq(f);
        }
        postInvalidate();
    }

    public void setRubIn(float f) {
        syt sytVar = this.bob;
        if (sytVar != null) {
            sytVar.csi(f);
        }
    }

    public void setShine(float f) {
        syt sytVar = this.bob;
        if (sytVar != null) {
            sytVar.bob(f);
        }
    }

    public void setStretch(float f) {
        syt sytVar = this.bob;
        if (sytVar != null) {
            sytVar.fou(f);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
        this.csi = getTextSize();
    }

    private void kq(int i, int i2) {
        CharSequence text = getText();
        if (text == null || text.length() == 0 || i2 <= 0 || i <= 0 || this.csi == 0.0f) {
            return;
        }
        TextPaint paint = getPaint();
        float fMax = this.csi;
        int iKq = kq(text, paint, i, fMax);
        while (iKq > i2 && fMax > this.fou) {
            Log.d("UGTextView", "resizeText: targetSize=" + fMax + "; mMinTextSize=" + this.fou);
            fMax = Math.max(fMax - 1.0f, this.fou);
            iKq = kq(text, paint, i, fMax);
        }
        Log.d("UGTextView", "resizeText: targetSize: ".concat(String.valueOf(fMax)));
        setTextSize(0, fMax);
        setLineSpacing(this.rjo, this.rhi);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        this.csi = getTextSize();
    }

    private int kq(CharSequence charSequence, TextPaint textPaint, int i, float f) {
        TextPaint textPaint2 = new TextPaint(textPaint);
        textPaint2.setTextSize(f);
        return new StaticLayout(charSequence, textPaint2, i, Layout.Alignment.ALIGN_NORMAL, this.rhi, this.rjo, true).getHeight();
    }
}
