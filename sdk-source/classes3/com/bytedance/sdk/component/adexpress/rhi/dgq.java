package com.bytedance.sdk.component.adexpress.rhi;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq extends View {
    private final RectF bob;
    private Paint csi;
    private Paint fou;
    private int kq;
    private int oq;
    private int rhi;
    private Paint rjo;
    private int syt;

    public dgq(Context context) {
        super(context);
        this.bob = new RectF();
        kq();
    }

    private void kq() {
        Paint paint = new Paint();
        this.fou = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.rjo = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.csi = paint3;
        paint3.setAntiAlias(true);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.bob;
        int i = this.rhi;
        canvas.drawRoundRect(rectF, i, i, this.csi);
        RectF rectF2 = this.bob;
        int i2 = this.rhi;
        canvas.drawRoundRect(rectF2, i2, i2, this.fou);
        int i3 = this.kq;
        int i4 = this.oq;
        canvas.drawLine(i3 * 0.3f, i4 * 0.3f, i3 * 0.7f, i4 * 0.7f, this.rjo);
        int i5 = this.kq;
        int i6 = this.oq;
        canvas.drawLine(i5 * 0.7f, i6 * 0.3f, i5 * 0.3f, i6 * 0.7f, this.rjo);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.kq = i;
        this.oq = i2;
        RectF rectF = this.bob;
        int i5 = this.syt;
        rectF.set(i5, i5, i - i5, i2 - i5);
    }

    public void setBgColor(int i) {
        this.csi.setStyle(Paint.Style.FILL);
        this.csi.setColor(i);
    }

    public void setDislikeColor(int i) {
        this.rjo.setColor(i);
    }

    public void setDislikeWidth(int i) {
        this.rjo.setStrokeWidth(i);
    }

    public void setRadius(int i) {
        this.rhi = i;
    }

    public void setStrokeColor(int i) {
        this.fou.setStyle(Paint.Style.STROKE);
        this.fou.setColor(i);
    }

    public void setStrokeWidth(int i) {
        this.fou.setStrokeWidth(i);
        this.syt = i;
    }
}
