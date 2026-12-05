package com.bytedance.adsdk.ugeno.rhi.oq;

import android.view.View;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq implements com.bytedance.adsdk.ugeno.syt.bob.csi {
    @Override // com.bytedance.adsdk.ugeno.syt.bob.csi
    public void kq(View view, float f) {
        float width = f < 0.0f ? view.getWidth() : 0.0f;
        float height = view.getHeight() * 0.5f;
        view.setPivotX(width);
        view.setPivotY(height);
        view.setRotationY(f * 90.0f);
    }
}
