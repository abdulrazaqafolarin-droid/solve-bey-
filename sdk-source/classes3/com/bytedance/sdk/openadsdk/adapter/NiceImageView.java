package com.bytedance.sdk.openadsdk.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.rhi.fou;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class NiceImageView extends fou {
    private boolean bob;
    private int csi;
    private int dgq;
    private RectF fax;
    private int fou;
    private final float[] gm;
    private final Paint jhe;
    private final Context kq;
    private final RectF mq;
    private int mxq;
    private Path nb;
    private int nn;
    private int nze;
    private boolean oq;
    private int rhi;
    private int rjo;
    private float sns;
    private final Xfermode suf;
    private int syt;
    private int ubx;
    private final Path uml;
    private int vvw;
    private final float[] wcx;
    private int wki;

    public NiceImageView(Context context) {
        this(context, null);
    }

    private void bob() {
        if (this.oq) {
            return;
        }
        int i = 0;
        if (this.syt <= 0) {
            float[] fArr = this.wcx;
            int i2 = this.dgq;
            float f = i2;
            fArr[1] = f;
            fArr[0] = f;
            int i3 = this.nn;
            float f2 = i3;
            fArr[3] = f2;
            fArr[2] = f2;
            int i4 = this.vvw;
            float f3 = i4;
            fArr[5] = f3;
            fArr[4] = f3;
            int i5 = this.ubx;
            float f4 = i5;
            fArr[7] = f4;
            fArr[6] = f4;
            float[] fArr2 = this.gm;
            int i6 = this.fou;
            float f5 = i2 - (i6 / 2.0f);
            fArr2[1] = f5;
            fArr2[0] = f5;
            float f6 = i3 - (i6 / 2.0f);
            fArr2[3] = f6;
            fArr2[2] = f6;
            float f7 = i4 - (i6 / 2.0f);
            fArr2[5] = f7;
            fArr2[4] = f7;
            float f8 = i5 - (i6 / 2.0f);
            fArr2[7] = f8;
            fArr2[6] = f8;
            return;
        }
        while (true) {
            float[] fArr3 = this.wcx;
            if (i >= fArr3.length) {
                return;
            }
            int i7 = this.syt;
            fArr3[i] = i7;
            this.gm[i] = i7 - (this.fou / 2.0f);
            i++;
        }
    }

    private void fou() {
        if (this.oq) {
            return;
        }
        this.rhi = 0;
    }

    private void kq(Canvas canvas) {
        if (!this.oq) {
            int i = this.fou;
            if (i > 0) {
                kq(canvas, i, this.csi, this.mq, this.wcx);
                return;
            }
            return;
        }
        int i2 = this.fou;
        if (i2 > 0) {
            kq(canvas, i2, this.csi, this.sns - (i2 / 2.0f));
        }
        int i3 = this.rhi;
        if (i3 > 0) {
            kq(canvas, i3, this.rjo, (this.sns - this.fou) - (i3 / 2.0f));
        }
    }

    private void oq() {
        if (!this.oq) {
            this.fax.set(0.0f, 0.0f, this.nze, this.mxq);
            if (this.bob) {
                this.fax = this.mq;
                return;
            }
            return;
        }
        float fMin = Math.min(this.nze, this.mxq) / 2.0f;
        this.sns = fMin;
        RectF rectF = this.fax;
        int i = this.nze;
        int i2 = this.mxq;
        rectF.set((i / 2.0f) - fMin, (i2 / 2.0f) - fMin, (i / 2.0f) + fMin, (i2 / 2.0f) + fMin);
    }

    public void isCircle(boolean z2) {
        this.oq = z2;
        fou();
        oq();
        invalidate();
    }

    public void isCoverSrc(boolean z2) {
        this.bob = z2;
        oq();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.saveLayer(this.fax, null, 31);
        if (!this.bob) {
            int i = this.nze;
            int i2 = this.fou;
            int i3 = this.rhi;
            int i4 = this.mxq;
            canvas.scale((((i - (i2 * 2)) - (i3 * 2)) * 1.0f) / i, (((i4 - (i2 * 2)) - (i3 * 2)) * 1.0f) / i4, i / 2.0f, i4 / 2.0f);
        }
        super.onDraw(canvas);
        this.jhe.reset();
        this.uml.reset();
        if (this.oq) {
            this.uml.addCircle(this.nze / 2.0f, this.mxq / 2.0f, this.sns, Path.Direction.CCW);
        } else {
            this.uml.addRoundRect(this.fax, this.gm, Path.Direction.CCW);
        }
        this.jhe.setAntiAlias(true);
        this.jhe.setStyle(Paint.Style.FILL);
        this.jhe.setXfermode(this.suf);
        if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.uml, this.jhe);
        } else {
            this.nb.addRect(this.fax, Path.Direction.CCW);
            this.nb.op(this.uml, Path.Op.DIFFERENCE);
            canvas.drawPath(this.nb, this.jhe);
        }
        this.jhe.setXfermode(null);
        int i5 = this.wki;
        if (i5 != 0) {
            this.jhe.setColor(i5);
            canvas.drawPath(this.uml, this.jhe);
        }
        canvas.restore();
        kq(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.nze = i;
        this.mxq = i2;
        kq();
        oq();
    }

    public void setBorderColor(@ColorInt int i) {
        this.csi = i;
        invalidate();
    }

    public void setBorderWidth(int i) {
        this.fou = bss.oq(this.kq, i);
        kq(false);
    }

    public void setCornerBottomLeftRadius(int i) {
        this.ubx = bss.oq(this.kq, i);
        kq(true);
    }

    public void setCornerBottomRightRadius(int i) {
        this.vvw = bss.oq(this.kq, i);
        kq(true);
    }

    public void setCornerRadius(int i) {
        this.syt = bss.oq(this.kq, i);
        kq(false);
    }

    public void setCornerTopLeftRadius(int i) {
        this.dgq = bss.oq(this.kq, i);
        kq(true);
    }

    public void setCornerTopRightRadius(int i) {
        this.nn = bss.oq(this.kq, i);
        kq(true);
    }

    public void setInnerBorderColor(@ColorInt int i) {
        this.rjo = i;
        invalidate();
    }

    public void setInnerBorderWidth(int i) {
        this.rhi = bss.oq(this.kq, i);
        fou();
        invalidate();
    }

    public void setMaskColor(@ColorInt int i) {
        this.wki = i;
        invalidate();
    }

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.csi = -1;
        this.rjo = -1;
        this.kq = context;
        this.syt = bss.oq(context, 10.0f);
        this.wcx = new float[8];
        this.gm = new float[8];
        this.mq = new RectF();
        this.fax = new RectF();
        this.jhe = new Paint();
        this.uml = new Path();
        if (Build.VERSION.SDK_INT <= 27) {
            this.suf = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        } else {
            this.suf = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            this.nb = new Path();
        }
        bob();
        fou();
    }

    private void kq(Canvas canvas, int i, int i2, float f) {
        kq(i, i2);
        this.uml.addCircle(this.nze / 2.0f, this.mxq / 2.0f, f, Path.Direction.CCW);
        canvas.drawPath(this.uml, this.jhe);
    }

    private void kq(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        kq(i, i2);
        this.uml.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.uml, this.jhe);
    }

    private void kq(int i, int i2) {
        this.uml.reset();
        this.jhe.setStrokeWidth(i);
        this.jhe.setColor(i2);
        this.jhe.setStyle(Paint.Style.STROKE);
    }

    private void kq() {
        if (this.oq) {
            return;
        }
        RectF rectF = this.mq;
        int i = this.fou;
        rectF.set(i / 2.0f, i / 2.0f, this.nze - (i / 2.0f), this.mxq - (i / 2.0f));
    }

    private void kq(boolean z2) {
        if (z2) {
            this.syt = 0;
        }
        bob();
        kq();
        invalidate();
    }
}
