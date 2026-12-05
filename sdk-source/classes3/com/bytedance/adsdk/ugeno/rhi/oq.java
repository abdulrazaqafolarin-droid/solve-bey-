package com.bytedance.adsdk.ugeno.rhi;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends kq<com.bytedance.adsdk.ugeno.oq.bob> {
    private com.bytedance.adsdk.ugeno.fou fou;

    public oq(Context context) {
        super(context);
    }

    public void kq(com.bytedance.adsdk.ugeno.fou fouVar) {
        this.fou = fouVar;
    }

    @Override // com.bytedance.adsdk.ugeno.rhi.kq
    public View nn(int i) {
        return ((com.bytedance.adsdk.ugeno.oq.bob) this.kq.get(i)).ubx();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.fou fouVar = this.fou;
        if (fouVar != null) {
            fouVar.rjo();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.fou fouVar = this.fou;
        if (fouVar != null) {
            fouVar.syt();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.fou fouVar = this.fou;
        if (fouVar != null) {
            fouVar.rhi();
        }
        super.onLayout(z2, i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.fou fouVar2 = this.fou;
        if (fouVar2 != null) {
            fouVar2.kq(i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        com.bytedance.adsdk.ugeno.fou fouVar = this.fou;
        if (fouVar != null) {
            int[] iArrKq = fouVar.kq(i, i2);
            super.onMeasure(iArrKq[0], iArrKq[1]);
        } else {
            super.onMeasure(i, i2);
        }
        com.bytedance.adsdk.ugeno.fou fouVar2 = this.fou;
        if (fouVar2 != null) {
            fouVar2.csi();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.fou fouVar = this.fou;
        if (fouVar != null) {
            fouVar.oq(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
    }
}
