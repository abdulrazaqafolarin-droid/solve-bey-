package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt extends View {
    private static final int[] kq = {Color.parseColor("#1AFFFFFF"), Color.parseColor("#4DFFFFFF"), Color.parseColor("#99FFFFFF")};
    private final RectF bob;
    private final Paint csi;
    private int dgq;
    private final ArrayList<kq> fou;
    private final RectF oq;
    private final Paint rhi;
    private int rjo;
    private int syt;

    public static final class kq {
        float bob;
        float fou;
        public Paint kq;
        public float oq;

        public kq(Paint paint, float f, float f2, float f3) {
            this.kq = paint;
            this.oq = f;
            this.bob = f2;
            this.fou = f3;
        }
    }

    public syt(Context context) {
        super(context);
        this.oq = new RectF();
        this.bob = new RectF();
        this.fou = new ArrayList<>();
        this.rhi = new Paint();
        Paint paint = new Paint();
        this.csi = paint;
        paint.setColor(Color.parseColor("#D9D9D9"));
    }

    private void kq() {
        if (this.rjo <= 0) {
            return;
        }
        this.bob.right = Math.max(this.dgq, (int) (((this.syt * 1.0f) / 100.0f) * getWidth()));
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.oq;
        int i = this.rjo;
        canvas.drawRoundRect(rectF, i, i, this.csi);
        RectF rectF2 = this.bob;
        int i2 = this.rjo;
        canvas.drawRoundRect(rectF2, i2, i2, this.rhi);
        int iSave = canvas.save();
        canvas.translate(this.bob.right - this.dgq, 0.0f);
        for (kq kqVar : this.fou) {
            canvas.drawCircle(kqVar.bob, kqVar.fou, kqVar.oq, kqVar.kq);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = i2 / 2;
        this.rjo = i5;
        this.dgq = i5 * 5;
        float f = i;
        float f2 = i2;
        this.oq.set(0.0f, 0.0f, f, f2);
        this.bob.set(0.0f, 0.0f, 0.0f, f2);
        this.rhi.setShader(new LinearGradient(0.0f, 0.0f, f, f2, new int[]{Color.parseColor("#90C0FF"), Color.parseColor("#196BE4")}, (float[]) null, Shader.TileMode.CLAMP));
        this.fou.clear();
        float f3 = this.rjo / 4.0f;
        for (int i6 : kq) {
            Paint paint = new Paint();
            paint.setColor(i6);
            this.fou.add(new kq(paint, this.rjo / 2.0f, f3, f2 / 2.0f));
            f3 += (this.rjo / 2.0f) * 3.0f;
        }
        kq();
    }

    public void setProgress(int i) {
        int i2 = this.syt;
        if (i2 == i) {
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        if (i2 == i) {
            return;
        }
        this.syt = i;
        kq();
    }
}
