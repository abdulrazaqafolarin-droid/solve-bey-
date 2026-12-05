package com.bytedance.sdk.component.adexpress.rhi;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.flexbox.FlexItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends View {
    private float bob;
    private float csi;
    private List<Integer> dgq;
    private int fou;
    private int kq;
    private Paint nn;
    private int oq;
    private int rhi;
    private boolean rjo;
    private int suf;
    private List<Integer> syt;
    private Paint ubx;
    private float vvw;
    private float wki;

    public fou(Context context) {
        this(context, null);
    }

    private void bob() {
        Paint paint = new Paint();
        this.nn = paint;
        paint.setAntiAlias(true);
        this.nn.setStrokeWidth(this.suf);
        this.syt.add(255);
        this.dgq.add(0);
        Paint paint2 = new Paint();
        this.ubx = paint2;
        paint2.setAntiAlias(true);
        this.ubx.setColor(Color.parseColor("#0FFFFFFF"));
        this.ubx.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    public void kq() {
        this.rjo = true;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.nn.setShader(new LinearGradient(this.vvw, 0.0f, this.wki, getMeasuredHeight(), -1, FlexItem.MAX_SIZE, Shader.TileMode.CLAMP));
        int i = 0;
        while (true) {
            if (i >= this.syt.size()) {
                break;
            }
            Integer num = this.syt.get(i);
            this.nn.setAlpha(num.intValue());
            Integer num2 = this.dgq.get(i);
            if (this.bob + num2.intValue() < this.csi) {
                canvas.drawCircle(this.vvw, this.wki, this.bob + num2.intValue(), this.nn);
            }
            if (num.intValue() > 0 && num2.intValue() < this.csi) {
                this.syt.set(i, Integer.valueOf(num.intValue() - this.rhi > 0 ? num.intValue() - (this.rhi * 3) : 1));
                this.dgq.set(i, Integer.valueOf(num2.intValue() + this.rhi));
            }
            i++;
        }
        List<Integer> list = this.dgq;
        if (list.get(list.size() - 1).intValue() >= this.csi / this.fou) {
            this.syt.add(255);
            this.dgq.add(0);
        }
        if (this.dgq.size() >= 3) {
            this.dgq.remove(0);
            this.syt.remove(0);
        }
        this.nn.setAlpha(255);
        this.nn.setColor(this.oq);
        canvas.drawCircle(this.vvw, this.wki, this.bob, this.ubx);
        if (this.rjo) {
            invalidate();
        }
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
        float f = i / 2.0f;
        this.vvw = f;
        this.wki = i2 / 2.0f;
        float f2 = f - (this.suf / 2.0f);
        this.csi = f2;
        this.bob = f2 / 4.0f;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (z2) {
            invalidate();
        }
    }

    public void oq() {
        this.rjo = false;
        this.dgq.clear();
        this.syt.clear();
        this.syt.add(255);
        this.dgq.add(0);
        invalidate();
    }

    public void setColor(int i) {
        this.kq = i;
    }

    public void setCoreColor(int i) {
        this.oq = i;
    }

    public void setCoreRadius(int i) {
        this.bob = i;
    }

    public void setDiffuseSpeed(int i) {
        this.rhi = i;
    }

    public void setDiffuseWidth(int i) {
        this.fou = i;
    }

    public void setMaxWidth(int i) {
        this.csi = i;
    }

    public fou(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public fou(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.kq = -1;
        this.oq = -65536;
        this.bob = 18.0f;
        this.fou = 3;
        this.csi = 50.0f;
        this.rhi = 2;
        this.rjo = false;
        this.syt = new ArrayList();
        this.dgq = new ArrayList();
        this.suf = 24;
        bob();
    }
}
