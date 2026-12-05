package com.bytedance.sdk.openadsdk.common;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.ibd;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.common.kq$kq, reason: collision with other inner class name */
    public interface InterfaceC0053kq {
        void kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar, View view);
    }

    public interface oq {
        void kq();

        void kq(boolean z2, int i);
    }

    private static com.bytedance.sdk.openadsdk.component.reward.top.oq bob(final suf sufVar) {
        final com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVarKq = sufVar.kq();
        final String strOq = sufVar.oq();
        final oq oqVarFou = sufVar.fou();
        final mxq mxqVarRhi = sufVar.rhi();
        final boolean zCsi = sufVar.csi();
        return new com.bytedance.sdk.openadsdk.component.reward.top.oq() { // from class: com.bytedance.sdk.openadsdk.common.kq.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void bob(View view) {
                com.bytedance.sdk.openadsdk.component.reward.view.ubx ubxVar;
                View viewNn;
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = kqVarKq;
                if (kqVar == null || (ubxVar = kqVar.xn) == null || (viewNn = ubxVar.nn()) == null) {
                    return;
                }
                viewNn.performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void fou(View view) {
                if (sufVar.kq() == null || sufVar.rjo() == null) {
                    return;
                }
                sufVar.rjo().kq(sufVar.kq(), view);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void kq(View view) {
                if (kq.oq(mxqVarRhi, kqVarKq, false, strOq)) {
                    return;
                }
                if (zCsi && kq.oq(kqVarKq, strOq, oqVarFou)) {
                    return;
                }
                kq.kq(kqVarKq);
                kq.kq(kqVarKq, oqVarFou);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void oq(View view) {
                com.bytedance.sdk.openadsdk.component.reward.kq.bob bobVar;
                com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar;
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = kqVarKq;
                if (kqVar == null || (bobVar = kqVar.rs) == null || (oqVar = kqVar.xk) == null) {
                    return;
                }
                bobVar.kq(oqVar);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void kq(View view, String str) {
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = kqVarKq;
                if (kqVar == null) {
                    return;
                }
                kq.kq(kqVar, kqVar.xk, str);
            }
        };
    }

    public static void oq(suf sufVar) {
        kq(sufVar);
        sufVar.kq().ktb.kq(bob(sufVar));
    }

    public static void kq(final suf sufVar) {
        com.bytedance.sdk.openadsdk.component.reward.view.ubx ubxVar;
        final View viewNn;
        final com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVarKq = sufVar.kq();
        if (kqVarKq == null || (ubxVar = kqVarKq.xn) == null || (viewNn = ubxVar.nn()) == null) {
            return;
        }
        final String strOq = sufVar.oq();
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.kq.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (kq.oq(kqVarKq, viewNn)) {
                    return;
                }
                kqVarKq.fgm.mq();
                kqVarKq.zfx.ubx();
                kqVarKq.ebt.rhi();
                mxq mxqVarRhi = sufVar.rhi();
                if (mxqVarRhi == null || !ha.fou(kqVarKq.oq)) {
                    sufVar.bob().run();
                    return;
                }
                boolean zOq = kq.oq(mxqVarRhi, kqVarKq, true, strOq);
                if (!(kqVarKq.aq instanceof com.bytedance.sdk.openadsdk.activity.csi) || zOq) {
                    return;
                }
                sufVar.bob().run();
            }
        };
        viewNn.setOnClickListener(onClickListener);
        viewNn.setTag(viewNn.getId(), onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean oq(mxq mxqVar, com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar, boolean z2, String str) {
        if (mxqVar == null) {
            return false;
        }
        if (!mxqVar.kq(ha.bob(kqVar.oq), z2, null) && (kqVar.aq instanceof com.bytedance.sdk.openadsdk.activity.csi)) {
            return ((com.bytedance.sdk.openadsdk.activity.csi) kqVar.aq).syt();
        }
        return true;
    }

    private static void bob(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        uml umlVar;
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs;
        if (kqVar == null || (umlVar = kqVar.oq) == null || (fouVarOvs = umlVar.ovs()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq = fouVarOvs.kq();
        long jVvw = kqVar.mq.vvw();
        if (kqVar.syw) {
            fouVarKq.syt(jVvw);
        } else {
            fouVarKq.dgq(jVvw);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean oq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar, String str, oq oqVar) {
        if (kqVar.aq instanceof com.bytedance.sdk.openadsdk.activity.csi) {
            oqVar.kq();
            return true;
        }
        boolean zSyt = ha.syt(kqVar.oq);
        boolean zRhi = ha.rhi(kqVar.oq);
        boolean zCsi = ha.csi(kqVar.oq);
        if (!zRhi && (!zCsi || !kqVar.uml.fou(com.bytedance.sdk.openadsdk.component.reward.kq.syt.oq))) {
            if (com.bytedance.sdk.openadsdk.core.model.fax.kq(kqVar.oq) && !kqVar.wki.get()) {
                oqVar.kq();
                return true;
            }
            kqVar.ktb.fou(false);
            return false;
        }
        if (zSyt) {
            kqVar.uml.dgq();
        } else {
            View viewNn = kqVar.xn.nn();
            if (viewNn != null) {
                viewNn.performClick();
            } else {
                oqVar.kq();
            }
        }
        return true;
    }

    public static void kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        if (kqVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.fou.csi.oq.nze.kq kqVar2 = new com.bytedance.sdk.openadsdk.fou.csi.oq.nze.kq();
        kqVar2.oq(kqVar.mq.vvw());
        kqVar2.fou(kqVar.mq.ou());
        kqVar2.bob(kqVar.mq.mxq());
        kqVar2.bob(3);
        kqVar2.fou(kqVar.mq.nb());
        kqVar2.kq(kqVar.mq.oq());
        com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(kqVar.mq.syt(), kqVar2, kqVar.mq.csi());
        ibd.bob(kqVar.rhi);
        kqVar.mq.kq("skip", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean oq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar, View view) {
        if (!kqVar.fgm.fax() || (!kqVar.hlh && !kqVar.dgq.get())) {
            return false;
        }
        boolean zWki = kqVar.zfx.wki();
        kqVar.fgm.rhi(zWki);
        kqVar.xn.rhi(8);
        if (view instanceof com.bytedance.sdk.openadsdk.core.rhi.fou) {
            ((com.bytedance.sdk.openadsdk.core.rhi.fou) view).setImageResource(com.bytedance.sdk.component.utils.uml.fou(kqVar.bss, "tt_close_btn"));
        }
        kqVar.wee.sendEmptyMessageDelayed(600, 5000L);
        return !uml.bob(kqVar.oq) || zWki;
    }

    public static void kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar, oq oqVar) {
        com.bytedance.sdk.openadsdk.component.reward.view.bob bobVarKq;
        if (kqVar.bob && (!com.bytedance.sdk.openadsdk.core.model.fax.bob(kqVar.oq) || (bobVarKq = kqVar.nb.kq()) == null || bobVarKq.fou != 0)) {
            oqVar.kq(true, 4);
        } else {
            oqVar.kq();
        }
        oq(kqVar);
    }

    public static void kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar, com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar, String str) {
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar;
        if (kqVar == null || kqVar.xk == null) {
            return;
        }
        kqVar.syw = !kqVar.syw;
        boolean z2 = kqVar.aq instanceof com.bytedance.sdk.openadsdk.activity.csi;
        if (kqVar.hlh && !z2 && (dgqVar = kqVar.nb) != null && dgqVar.kq() != null) {
            kqVar.nb.kq().setSoundMute(kqVar.syw);
        }
        kqVar.mq.kq(kqVar.syw, str);
        kqVar.fgm.csi(kqVar.syw);
        kqVar.uml.oq(kqVar.syw);
        if (z2) {
            return;
        }
        bob(kqVar);
    }

    public static void oq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs;
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
        if (kqVar == null) {
            return;
        }
        uml umlVar = kqVar.oq;
        if (umlVar != null && (fouVarOvs = umlVar.ovs()) != null && (fouVarKq = fouVarOvs.kq()) != null) {
            long jVvw = kqVar.mq.vvw();
            fouVarKq.rhi(jVvw);
            fouVarKq.csi(jVvw);
        }
        com.bytedance.sdk.openadsdk.ou.oq.csi.kq(kqVar.oq, 5);
    }
}
