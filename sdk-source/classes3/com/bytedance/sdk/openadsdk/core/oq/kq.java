package com.bytedance.sdk.openadsdk.core.oq;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.jhe;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.bytedance.sdk.openadsdk.wcx.bob;
import com.bytedance.sdk.openadsdk.wcx.fou;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq implements jhe.kq {
    private final boolean bob;
    private final jhe.kq kq;
    private final AdSlot oq;

    public kq(jhe.kq kqVar, AdSlot adSlot, boolean z2) {
        this.kq = kqVar;
        this.oq = adSlot;
        this.bob = z2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
    public void kq(final int i, final String str) {
        AdSlot adSlot;
        if (this.kq != null) {
            if (nz.rhi() || !((adSlot = this.oq) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.jhe.kq.kq("getads_callback_async", 0) != 1)) {
                this.kq.kq(i, str);
            } else {
                nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.oq.kq.1
                    @Override // java.lang.Runnable
                    public void run() {
                        kq.this.kq.kq(i, str);
                    }
                });
            }
            if (!this.bob || this.oq == null) {
                return;
            }
            bob.bob(new fou() { // from class: com.bytedance.sdk.openadsdk.core.oq.kq.2
                @Override // com.bytedance.sdk.openadsdk.wcx.fou
                public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                    com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                    kqVar.oq("load_ad");
                    kqVar.bob(kq.this.oq.getCodeId());
                    kqVar.fou(wol.bob(kq.this.oq.getDurationSlotType()));
                    kqVar.kq(BuildConfig.VERSION_NAME);
                    kqVar.rjo(wol.kq(kq.this.oq).toString());
                    return kqVar;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
    public void kq(final com.bytedance.sdk.openadsdk.core.model.kq kqVar, final com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
        AdSlot adSlot;
        if (this.kq != null) {
            if (!nz.rhi() && ((adSlot = this.oq) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.jhe.kq.kq("getads_callback_async", 0) != 1)) {
                nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.oq.kq.3
                    @Override // java.lang.Runnable
                    public void run() {
                        kq.this.kq.kq(kqVar, bobVar);
                    }
                });
            } else {
                this.kq.kq(kqVar, bobVar);
            }
            if (!this.bob || this.oq == null) {
                return;
            }
            bob.oq(new fou() { // from class: com.bytedance.sdk.openadsdk.core.oq.kq.4
                @Override // com.bytedance.sdk.openadsdk.wcx.fou
                public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                    com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar2 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                    kqVar2.oq("load_ad");
                    kqVar2.bob(kq.this.oq.getCodeId());
                    kqVar2.fou(wol.bob(kq.this.oq.getDurationSlotType()));
                    kqVar2.kq(BuildConfig.VERSION_NAME);
                    kqVar2.rjo(wol.kq(kq.this.oq).toString());
                    return kqVar2;
                }
            });
        }
    }
}
