package com.bytedance.sdk.openadsdk.core.rjo.kq;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.adexpress.oq.ubx;
import com.bytedance.sdk.openadsdk.core.bob.bob;
import com.bytedance.sdk.openadsdk.core.model.mxq;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends bob implements com.bytedance.sdk.component.adexpress.dynamic.rhi.kq {
    protected WeakReference<View> kq;
    private ubx oq;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.rhi.kq
    public void kq(ubx ubxVar) {
        this.oq = ubxVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.rhi.kq
    public void kq(View view) {
        this.kq = new WeakReference<>(view);
    }

    @Override // com.bytedance.sdk.openadsdk.core.bob.bob
    public void kq(View view, float f, float f2, float f3, float f4, SparseArray<bob.kq> sparseArray, boolean z2) {
        kq(view, ((Integer) view.getTag()).intValue(), f, f2, f3, f4, sparseArray);
    }

    private void kq(View view, int i, float f, float f2, float f3, float f4, SparseArray<bob.kq> sparseArray) {
        if (this.oq != null) {
            String strValueOf = "";
            try {
                int i2 = com.bytedance.sdk.component.adexpress.dynamic.kq.mq;
                if (view.getTag(i2) != null) {
                    strValueOf = String.valueOf(view.getTag(i2));
                }
            } catch (Exception unused) {
            }
            this.oq.kq(view, i, new mxq.kq().fou(f).bob(f2).oq(f3).kq(f4).oq(this.nb).kq(this.ou).kq(sparseArray).kq(this.fgm).kq(strValueOf).kq());
        }
    }
}
