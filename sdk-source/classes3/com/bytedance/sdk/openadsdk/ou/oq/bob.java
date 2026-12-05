package com.bytedance.sdk.openadsdk.ou.oq;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.uml;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends oq {
    private int fou;

    public bob(Integer num, View view, uml umlVar, csi.kq kqVar) {
        super(num, view, umlVar, 1000, kqVar);
        this.fou = -1;
        oq(view);
    }

    @Override // com.bytedance.sdk.openadsdk.ou.oq.oq
    public boolean bob() {
        WeakReference<View> weakReference = this.kq;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        View view = this.kq.get();
        if (this.fou == -1) {
            oq(view);
        }
        return rhi.kq(view, this.fou == 1, this.oq.uc());
    }

    @Override // com.bytedance.sdk.openadsdk.ou.oq.oq
    public void fou() {
        super.fou();
    }

    @Override // com.bytedance.sdk.openadsdk.ou.oq.oq
    public void oq(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.ou.oq.oq
    public int rhi() {
        uml umlVar = this.oq;
        return (umlVar != null && umlVar.ls() && this.oq.ain() == 1) ? 1000 : 100;
    }

    private void oq(View view) {
        if (view != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            this.fou = width * height >= 242500 ? 1 : 0;
        }
    }
}
