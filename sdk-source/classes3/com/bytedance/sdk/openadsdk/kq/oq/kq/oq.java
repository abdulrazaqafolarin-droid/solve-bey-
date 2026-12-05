package com.bytedance.sdk.openadsdk.kq.oq.kq;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.dgq.fax;
import com.bytedance.sdk.openadsdk.core.dgq.gm;
import com.bytedance.sdk.openadsdk.core.model.uml;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends bob {
    public oq(@NonNull Context context, uml umlVar, AdSlot adSlot) {
        super(context, umlVar, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.kq.oq.kq.bob
    public void kq() {
        gm gmVar = new gm(((bob) this).syt, this.oq, ((bob) this).dgq, this.ubx, false);
        this.nn = gmVar;
        this.kq.kq(gmVar.getVideoController());
        bob();
    }

    public com.bytedance.sdk.openadsdk.multipro.oq.kq oq() {
        fax faxVar = this.nn;
        if (faxVar != null) {
            return ((gm) faxVar).getVideoModel();
        }
        return null;
    }
}
