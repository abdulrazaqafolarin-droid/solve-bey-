package com.bytedance.adsdk.oq.bob.bob;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends kq {
    private final Rect dgq;
    private final Rect nn;
    protected final com.bytedance.adsdk.oq.nn rjo;
    private final Paint syt;
    private com.bytedance.adsdk.oq.kq.oq.kq<ColorFilter, ColorFilter> ubx;
    private com.bytedance.adsdk.oq.kq.oq.kq<Bitmap, Bitmap> vvw;

    public fou(com.bytedance.adsdk.oq.dgq dgqVar, csi csiVar) {
        super(dgqVar, csiVar);
        this.syt = new com.bytedance.adsdk.oq.kq.kq(3);
        this.dgq = new Rect();
        this.nn = new Rect();
        this.rjo = dgqVar.rhi(csiVar.rjo());
    }

    private Bitmap vvw() {
        Bitmap bitmapRjo;
        com.bytedance.adsdk.oq.kq.oq.kq<Bitmap, Bitmap> kqVar = this.vvw;
        if (kqVar != null && (bitmapRjo = kqVar.rjo()) != null) {
            return bitmapRjo;
        }
        Bitmap bitmapCsi = this.oq.csi(this.bob.rjo());
        if (bitmapCsi != null) {
            return bitmapCsi;
        }
        com.bytedance.adsdk.oq.nn nnVar = this.rjo;
        if (nnVar != null) {
            return nnVar.ubx();
        }
        return null;
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq, com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(RectF rectF, Matrix matrix, boolean z2) {
        super.kq(rectF, matrix, z2);
        if (this.rjo != null) {
            float fKq = com.bytedance.adsdk.oq.rhi.rhi.kq();
            rectF.set(0.0f, 0.0f, this.rjo.kq() * fKq, this.rjo.oq() * fKq);
            this.kq.mapRect(rectF);
        }
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq
    public void oq(Canvas canvas, Matrix matrix, int i) {
        super.oq(canvas, matrix, i);
        Bitmap bitmapVvw = vvw();
        if (bitmapVvw == null || bitmapVvw.isRecycled() || this.rjo == null) {
            return;
        }
        float fKq = com.bytedance.adsdk.oq.rhi.rhi.kq();
        this.syt.setAlpha(i);
        com.bytedance.adsdk.oq.kq.oq.kq<ColorFilter, ColorFilter> kqVar = this.ubx;
        if (kqVar != null) {
            this.syt.setColorFilter(kqVar.rjo());
        }
        canvas.save();
        canvas.concat(matrix);
        this.dgq.set(0, 0, bitmapVvw.getWidth(), bitmapVvw.getHeight());
        if (this.oq.csi()) {
            this.nn.set(0, 0, (int) (this.rjo.kq() * fKq), (int) (this.rjo.oq() * fKq));
        } else {
            this.nn.set(0, 0, (int) (bitmapVvw.getWidth() * fKq), (int) (bitmapVvw.getHeight() * fKq));
        }
        canvas.drawBitmap(bitmapVvw, this.dgq, this.nn, this.syt);
        canvas.restore();
    }
}
