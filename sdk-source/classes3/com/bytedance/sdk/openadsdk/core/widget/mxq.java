package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.blankj.utilcode.constant.MemoryConstants;
import com.bytedance.sdk.component.utils.uml;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class mxq extends View {
    private int bob;
    private Drawable csi;
    private Drawable fou;
    private final Path kq;
    private final boolean oq;
    private float rhi;

    public mxq(Context context) {
        this(context, false);
    }

    private void kq() {
        Context context = getContext();
        this.fou = uml.bob(context, this.oq ? "tt_star_thick_dark" : "tt_star_thick");
        this.csi = uml.bob(context, "tt_star");
    }

    private void oq() {
        int width = getWidth();
        int height = getHeight();
        if (this.rhi <= 0.0f || width <= 0 || height <= 0) {
            return;
        }
        this.kq.reset();
        this.kq.addRect(new RectF(0.0f, 0.0f, width * this.rhi, height), Path.Direction.CCW);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.bob <= 0) {
            return;
        }
        int iSave = canvas.save();
        for (int i = 0; i < 5; i++) {
            this.fou.draw(canvas);
            canvas.translate(this.bob, 0.0f);
        }
        canvas.restoreToCount(iSave);
        canvas.clipPath(this.kq);
        for (int i2 = 0; i2 < 5; i2++) {
            this.csi.draw(canvas);
            canvas.translate(this.bob, 0.0f);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.bob * 5, MemoryConstants.GB), View.MeasureSpec.makeMeasureSpec(this.bob, MemoryConstants.GB));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        oq();
    }

    public mxq(Context context, boolean z2) {
        super(context);
        this.kq = new Path();
        this.oq = z2;
        kq();
    }

    public void kq(double d, int i) {
        int iKq = (int) bss.kq(getContext(), i, false);
        this.bob = iKq;
        this.fou.setBounds(0, 0, iKq, iKq);
        Drawable drawable = this.csi;
        int i2 = this.bob;
        drawable.setBounds(0, 0, i2, i2);
        this.rhi = ((float) d) / 5.0f;
        oq();
        requestLayout();
    }
}
