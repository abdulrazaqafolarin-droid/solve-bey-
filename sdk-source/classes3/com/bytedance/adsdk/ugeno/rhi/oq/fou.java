package com.bytedance.adsdk.ugeno.rhi.oq;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou implements com.bytedance.adsdk.ugeno.syt.bob.csi {
    private String kq;

    public void kq(String str) {
        this.kq = str;
    }

    @Override // com.bytedance.adsdk.ugeno.syt.bob.csi
    public void kq(View view, float f) {
        if (f < -1.0f || f > 1.0f) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(1.0f);
            view.setTranslationX(view.getWidth() * (-f));
            view.setTranslationY(view.getHeight() * f);
        }
        if (TextUtils.equals(this.kq, "cube")) {
            float height = f < 0.0f ? view.getHeight() : 0.0f;
            view.setPivotX(view.getWidth() * 0.5f);
            view.setPivotY(height);
            view.setRotationX(f * (-90.0f));
        }
    }
}
