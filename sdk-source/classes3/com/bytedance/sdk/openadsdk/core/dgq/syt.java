package com.bytedance.sdk.openadsdk.core.dgq;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.bss;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt extends com.bytedance.sdk.openadsdk.core.bob.kq {
    public syt(@NonNull Context context, @NonNull com.bytedance.sdk.openadsdk.core.model.uml umlVar, @NonNull String str, int i) {
        super(context, umlVar, str, i);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0043  */
    @Override // com.bytedance.sdk.openadsdk.core.bob.oq
    public com.bytedance.sdk.openadsdk.core.model.vvw kq(float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray, long j, long j2, View view, String str, float f5, int i, float f6, int i2, JSONObject jSONObject, JSONObject jSONObject2) {
        float fOq;
        float fOq2;
        float fOq3;
        float fOq4;
        long j3;
        long j4;
        int[] iArrKq = bss.kq(view);
        if (iArrKq == null || iArrKq.length != 2) {
            fOq = f;
            fOq2 = f2;
            fOq3 = f3;
            fOq4 = f4;
        } else {
            int i3 = iArrKq[0];
            int i4 = iArrKq[1];
            if (this.gm == 0) {
                fOq = (bss.oq(this.fou, f) + i3) - 0.5f;
                fOq2 = (bss.oq(this.fou, f2) + i4) - 0.5f;
                fOq3 = (bss.oq(this.fou, f3) + i3) - 0.5f;
                fOq4 = (bss.oq(this.fou, f4) + i4) - 0.5f;
            } else {
                fOq = f;
                fOq2 = f2;
                fOq3 = f3;
                fOq4 = f4;
            }
        }
        com.bytedance.sdk.openadsdk.core.model.mxq mxqVar = this.csi;
        if (mxqVar != null) {
            j3 = mxqVar.csi;
            j4 = mxqVar.rhi;
        } else {
            j3 = j;
            j4 = j2;
        }
        this.gm = 0;
        return new com.bytedance.sdk.openadsdk.core.model.vvw.kq().rhi(fOq).csi(fOq2).fou(fOq3).bob(fOq4).oq(j3).kq(j4).kq(iArrKq).oq(bss.bob(view)).fou(this.ebt).csi(this.ibd).rhi(this.rs).oq(com.bytedance.sdk.openadsdk.core.dgq.oq().kq() ? 1 : 2).kq(sparseArray).kq(str).kq(f5).bob(i).oq(f6).kq(i2).kq(jSONObject).oq(jSONObject2).kq();
    }

    public void kq(com.bytedance.sdk.openadsdk.core.model.mxq mxqVar) {
        this.csi = mxqVar;
    }
}
