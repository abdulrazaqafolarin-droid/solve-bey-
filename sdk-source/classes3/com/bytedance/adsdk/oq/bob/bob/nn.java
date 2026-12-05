package com.bytedance.adsdk.oq.bob.bob;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import com.blankj.utilcode.constant.MemoryConstants;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nn extends fou {
    private int dgq;
    private int nn;
    private Path syt;

    public nn(com.bytedance.adsdk.oq.dgq dgqVar, csi csiVar, Context context) {
        super(dgqVar, csiVar);
        this.syt = null;
        this.dgq = -1;
        this.nn = -1;
        if (((fou) this).rjo != null) {
            float fKq = com.bytedance.adsdk.oq.rhi.rhi.kq();
            this.dgq = (int) (((fou) this).rjo.kq() * fKq);
            this.nn = (int) (((fou) this).rjo.oq() * fKq);
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, this.dgq, this.nn);
            Path path = new Path();
            this.syt = path;
            float f = fKq * 40.0f;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        }
    }

    private static void kq(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, MemoryConstants.GB), View.MeasureSpec.makeMeasureSpec(i2, MemoryConstants.GB));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.fou, com.bytedance.adsdk.oq.bob.bob.kq
    public void oq(Canvas canvas, Matrix matrix, int i) {
        View viewKq = this.oq.kq();
        if (this.dgq <= 0 || viewKq == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        kq(i);
        float fRhi = rhi();
        kq(viewKq, this.dgq, this.nn);
        viewKq.setAlpha(fRhi);
        canvas.clipPath(this.syt);
        viewKq.draw(canvas);
        canvas.restore();
    }
}
