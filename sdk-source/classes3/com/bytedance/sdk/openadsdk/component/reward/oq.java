package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.nz;
import com.bytedance.sdk.openadsdk.core.rs;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    public static void kq(final uml umlVar, final boolean z2, final boolean z3) {
        com.bytedance.sdk.openadsdk.core.suf.oq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.oq.1
            @Override // java.lang.Runnable
            public void run() {
                uml umlVar2 = umlVar;
                if (umlVar2 == null || umlVar2.fhf()) {
                    return;
                }
                try {
                    Context contextKq = com.bytedance.sdk.openadsdk.core.sns.kq();
                    AdSlot adSlotClh = umlVar.clh();
                    if (adSlotClh != null) {
                        boolean zOq = com.bytedance.sdk.openadsdk.utils.oq.oq();
                        if (zOq) {
                            if (z3) {
                                sns.kq(contextKq).kq(adSlotClh.getCodeId(), umlVar);
                            } else {
                                rjo.kq(contextKq).kq(adSlotClh.getCodeId(), umlVar);
                            }
                        } else if (z3) {
                            mxq.kq(contextKq).kq(adSlotClh.getCodeId(), umlVar);
                        } else {
                            rhi.kq(contextKq).kq(adSlotClh.getCodeId(), umlVar);
                        }
                        if (z2) {
                            if (zOq) {
                                if (z3) {
                                    sns.kq(contextKq).kq(adSlotClh);
                                    return;
                                } else {
                                    rjo.kq(contextKq).kq(adSlotClh);
                                    return;
                                }
                            }
                            if (z3) {
                                mxq.kq(contextKq).kq(adSlotClh);
                            } else {
                                rhi.kq(contextKq).kq(adSlotClh);
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static boolean kq(final com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        com.bytedance.sdk.openadsdk.activity.oq oqVarTvh;
        int iZfx = 0;
        if (kqVar == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.activity.syt sytVar = kqVar.aq;
        if (sytVar == null || sytVar.tvh() == null) {
            oqVarTvh = null;
        } else {
            oqVarTvh = kqVar.aq.tvh();
            if (oqVarTvh != null) {
                iZfx = oqVarTvh.zfx();
            }
        }
        boolean zKq = nz.kq(kqVar.yyl, kqVar.oq, kqVar.csi, kqVar.fou ? 7 : 5, iZfx);
        if (zKq) {
            if (kqVar.oq != null) {
                rs.kq().kq(kqVar.oq, new rs.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.oq.2
                    @Override // com.bytedance.sdk.openadsdk.core.rs.oq
                    public void kq() {
                        com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar;
                        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = kqVar;
                        if (kqVar2 == null || (oqVar = kqVar2.wol) == null) {
                            return;
                        }
                        oqVar.qip();
                    }
                });
            }
            if (oqVarTvh != null && oqVarTvh.ou()) {
                oqVarTvh.rs();
            }
        }
        return zKq;
    }
}
