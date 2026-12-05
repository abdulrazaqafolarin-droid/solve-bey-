package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.uml;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou {
    private final String bob;
    private final com.bytedance.sdk.openadsdk.component.reward.kq.kq csi;
    private boolean fou;
    com.bytedance.sdk.openadsdk.fax.kq.kq.bob kq;
    private final uml oq;

    public interface kq {
        void kq(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray, int i, int i2, int i3);

        void kq(String str, JSONObject jSONObject);
    }

    public fou(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        this.csi = kqVar;
        this.oq = kqVar.oq;
        this.bob = kqVar.csi;
    }

    private void fou() {
        if (!com.bytedance.sdk.openadsdk.multipro.oq.bob() && this.oq.wqw() == 4) {
            this.kq = com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(this.csi.bss, this.bob);
        }
        if (this.kq == null) {
            this.kq = com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(this.csi.yyl, this.bob);
        }
    }

    public com.bytedance.sdk.openadsdk.fax.kq.kq.bob bob() {
        return this.kq;
    }

    public void kq() {
        if (this.fou) {
            return;
        }
        this.fou = true;
        fou();
    }

    public void oq() {
        com.bytedance.sdk.openadsdk.fax.kq.kq.bob bobVar = this.kq;
        if (bobVar != null) {
            bobVar.kq(this.oq);
        }
    }

    public void kq(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray, int i, int i2, int i3, kq kqVar) {
        if (this.kq != null) {
            int id = view.getId();
            if (id == com.bytedance.sdk.openadsdk.utils.mxq.rjo) {
                kqVar.kq("click_play_star_level", null);
                return;
            }
            if (id == com.bytedance.sdk.openadsdk.utils.mxq.rhi) {
                kqVar.kq("click_play_star_nums", null);
                return;
            } else if (id == com.bytedance.sdk.openadsdk.utils.mxq.csi) {
                kqVar.kq("click_play_source", null);
                return;
            } else {
                if (id == com.bytedance.sdk.openadsdk.utils.mxq.fou) {
                    kqVar.kq("click_play_logo", null);
                    return;
                }
                return;
            }
        }
        kqVar.kq(view, f, f2, f3, f4, sparseArray, i, i2, i3);
    }
}
