package com.bytedance.sdk.component.adexpress.oq;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq implements nn {
    private ThemeStatusBroadcastReceiver bob;
    private wki csi;
    private syt fou;
    private Context kq;
    private com.bytedance.sdk.component.adexpress.dynamic.kq.kq oq;
    private int rhi;

    public oq(Context context, wki wkiVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z2, com.bytedance.sdk.component.adexpress.dynamic.csi.syt sytVar, syt sytVar2, com.bytedance.sdk.component.adexpress.dynamic.rhi.kq kqVar, com.bytedance.sdk.component.adexpress.dynamic.kq.kq kqVar2) {
        this.kq = context;
        this.csi = wkiVar;
        this.bob = themeStatusBroadcastReceiver;
        this.fou = sytVar2;
        if (kqVar2 != null) {
            this.oq = kqVar2;
        } else {
            this.oq = new com.bytedance.sdk.component.adexpress.dynamic.kq.kq(context, themeStatusBroadcastReceiver, z2, sytVar, wkiVar, kqVar);
        }
        this.oq.kq(this.fou);
        if (sytVar instanceof com.bytedance.sdk.component.adexpress.dynamic.csi.rjo) {
            this.rhi = 3;
        } else {
            this.rhi = 2;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.nn
    public boolean kq(final nn.kq kqVar) {
        this.csi.csi().kq(this.rhi);
        this.oq.kq(new rjo() { // from class: com.bytedance.sdk.component.adexpress.oq.oq.1
            @Override // com.bytedance.sdk.component.adexpress.oq.rjo
            public void kq(View view, suf sufVar) {
                if (kqVar.bob()) {
                    return;
                }
                oq.this.csi.csi().csi(oq.this.rhi);
                oq.this.csi.csi().rhi(oq.this.rhi);
                oq.this.csi.csi().nn();
                nze nzeVarOq = kqVar.oq();
                if (nzeVarOq == null) {
                    return;
                }
                nzeVarOq.kq(oq.this.oq, sufVar);
                kqVar.kq(true);
            }

            @Override // com.bytedance.sdk.component.adexpress.oq.rjo
            public void kq(int i, String str) {
                oq.this.csi.csi().kq(oq.this.rhi, i, str, kqVar.oq(oq.this));
                if (kqVar.oq(oq.this)) {
                    kqVar.kq(oq.this);
                    return;
                }
                nze nzeVarOq = kqVar.oq();
                if (nzeVarOq == null) {
                    return;
                }
                nzeVarOq.a_(i);
            }
        });
        return true;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.fou oq() {
        com.bytedance.sdk.component.adexpress.dynamic.kq.kq kqVar = this.oq;
        if (kqVar != null) {
            return kqVar.fou();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.nn
    public void kq() {
        com.bytedance.sdk.component.adexpress.dynamic.kq.kq kqVar = this.oq;
        if (kqVar != null) {
            kqVar.oq();
        }
    }
}
