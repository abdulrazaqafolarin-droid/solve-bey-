package com.bytedance.sdk.openadsdk.core.ubx.bob;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.dgq.nze;
import com.bytedance.sdk.openadsdk.core.model.sns;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.wf;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    private uml bob;
    private final boolean csi;
    private com.bytedance.sdk.openadsdk.core.ubx.bob.kq fou;
    private bob kq;
    private Context oq;

    public static class kq {
        public static bob kq(Context context, uml umlVar, boolean z2) {
            if (sns.kq(umlVar, z2)) {
                return new fou(context, umlVar, z2);
            }
            return null;
        }
    }

    public oq(Context context, uml umlVar) {
        this(context, umlVar, false);
    }

    public View bob() {
        bob bobVar = this.kq;
        if (bobVar != null) {
            return bobVar.fou();
        }
        return null;
    }

    public void fou() {
        bob bobVar = this.kq;
        if (bobVar != null) {
            bobVar.bob();
        }
    }

    public void kq(nze nzeVar) {
        bob bobVarKq = kq.kq(this.oq, this.bob, this.csi);
        this.kq = bobVarKq;
        if (bobVarKq != null) {
            bobVarKq.kq();
            this.kq.kq(nzeVar);
        }
    }

    public void oq() {
        bob bobVar = this.kq;
        if (bobVar != null) {
            bobVar.oq();
        }
    }

    public oq(Context context, uml umlVar, boolean z2) {
        this.oq = context;
        this.bob = umlVar;
        this.csi = z2;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.ubx.bob.kq kqVar) {
        this.fou = kqVar;
        bob bobVar = this.kq;
        if (bobVar != null) {
            bobVar.kq(kqVar);
        }
    }

    public void kq(int i) {
        wf wfVarCsi;
        bob bobVar = this.kq;
        if (!(bobVar instanceof fou) || (wfVarCsi = ((fou) bobVar).csi()) == null || wfVarCsi.kq() == null) {
            return;
        }
        wfVarCsi.kq().kq(i);
    }

    public bob kq() {
        return this.kq;
    }
}
