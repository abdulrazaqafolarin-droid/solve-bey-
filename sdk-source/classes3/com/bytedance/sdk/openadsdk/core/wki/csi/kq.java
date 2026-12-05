package com.bytedance.sdk.openadsdk.core.wki.csi;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.kq.kq.kq.bob.bob;
import com.bytedance.sdk.component.oq.kq.rjo;
import com.bytedance.sdk.component.syt.syt;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.fou.csi.oq.dgq;
import com.bytedance.sdk.openadsdk.fou.csi.oq.nn;
import com.bytedance.sdk.openadsdk.fou.csi.oq.ubx;
import com.bytedance.sdk.openadsdk.fou.csi.oq.vvw;
import com.bytedance.sdk.openadsdk.utils.nz;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    public static final com.bykv.vk.openvk.kq.kq.kq.csi.kq kq = new com.bykv.vk.openvk.kq.kq.oq.kq.oq.kq();

    /* JADX INFO: Access modifiers changed from: private */
    public static void bob(bob bobVar, uml umlVar, AdSlot adSlot) {
        if (kq(bobVar)) {
            com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVarKq = com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(umlVar, (String) null, -1, bobVar);
            kqVarKq.kq(new dgq(bobVar.mxq(), bobVar.rhi()));
            com.bytedance.sdk.openadsdk.fou.csi.kq.kq.oq(kqVarKq);
        }
    }

    private static boolean kq(bob bobVar) {
        return true;
    }

    private static void oq(bob bobVar, uml umlVar, AdSlot adSlot) {
        if (kq(bobVar)) {
            long jVvw = bobVar.wki() ? bobVar.vvw() : bobVar.rhi();
            com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVarKq = com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(umlVar, (String) null, -1, bobVar);
            kqVarKq.kq(new ubx(bobVar.mxq(), jVvw));
            com.bytedance.sdk.openadsdk.mxq.bob.kq("load_video_start", kqVarKq);
        }
    }

    public static void kq(final bob bobVar, final com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq interfaceC0004kq) {
        uml umlVar;
        AdSlot adSlot;
        if ((bobVar.rhi() > 0 || bobVar.wki()) && bobVar.wcx() != -2) {
            if (bobVar.wcx() != 1) {
                bobVar.csi(6000);
                bobVar.rhi(6000);
                bobVar.rjo(6000);
                boolean z2 = bobVar.csi("material_meta") != null && (bobVar.csi("material_meta") instanceof uml);
                boolean z3 = bobVar.csi("ad_slot") != null && (bobVar.csi("ad_slot") instanceof AdSlot);
                if (z2 && z3) {
                    umlVar = (uml) bobVar.csi("material_meta");
                    AdSlot adSlot2 = (AdSlot) bobVar.csi("ad_slot");
                    oq(bobVar, umlVar, adSlot2);
                    adSlot = adSlot2;
                } else {
                    umlVar = null;
                    adSlot = null;
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                final uml umlVar2 = umlVar;
                final AdSlot adSlot3 = adSlot;
                final com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq interfaceC0004kq2 = new com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq() { // from class: com.bytedance.sdk.openadsdk.core.wki.csi.kq.1
                    @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                    public void kq(bob bobVar2, int i) {
                        com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq interfaceC0004kq3 = interfaceC0004kq;
                        if (interfaceC0004kq3 != null) {
                            interfaceC0004kq3.kq(bobVar2, i);
                        }
                        if (umlVar2 == null || adSlot3 == null) {
                            return;
                        }
                        kq.oq(bobVar, umlVar2, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime);
                    }

                    @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                    public void oq(bob bobVar2, int i) {
                        AdSlot adSlot4;
                        com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq interfaceC0004kq3 = interfaceC0004kq;
                        if (interfaceC0004kq3 != null) {
                            interfaceC0004kq3.kq(bobVar2, i);
                        }
                        uml umlVar3 = umlVar2;
                        if (umlVar3 != null && (adSlot4 = adSlot3) != null) {
                            kq.bob(bobVar, umlVar3, adSlot4);
                        }
                        bobVar.sns();
                    }

                    @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                    public void kq(bob bobVar2, int i, String str) {
                        com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq interfaceC0004kq3 = interfaceC0004kq;
                        if (interfaceC0004kq3 != null) {
                            interfaceC0004kq3.kq(bobVar2, i, str);
                        }
                        if (umlVar2 == null || adSlot3 == null) {
                            return;
                        }
                        kq.oq(bobVar, umlVar2, adSlot3, SystemClock.elapsedRealtime() - jElapsedRealtime, i, str);
                    }
                };
                if (!kq(bobVar.mxq())) {
                    if (interfaceC0004kq != null) {
                        interfaceC0004kq.kq(bobVar, TTAdConstant.DEEPLINK_FALLBACK_CODE, "unexpected url: " + bobVar.mxq());
                    }
                    oq(bobVar, umlVar, adSlot, SystemClock.elapsedRealtime() - jElapsedRealtime, -1, "video url is invalid");
                    return;
                }
                syt sytVar = new syt("VideoPreload") { // from class: com.bytedance.sdk.openadsdk.core.wki.csi.kq.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            kq.kq.kq(sns.kq(), bobVar, interfaceC0004kq2);
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                    }
                };
                if (nz.rhi()) {
                    nz.oq(sytVar);
                    return;
                } else {
                    sytVar.run();
                    return;
                }
            }
        }
        if (interfaceC0004kq != null) {
            interfaceC0004kq.kq(bobVar, 100);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void oq(bob bobVar, uml umlVar, AdSlot adSlot, long j, int i, String str) {
        if (kq(bobVar)) {
            com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVarKq = com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(umlVar, (String) null, -1, bobVar);
            nn nnVar = new nn();
            nnVar.kq(bobVar.mxq());
            nnVar.kq(bobVar.rhi());
            nnVar.oq(j);
            nnVar.kq(i);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            nnVar.oq(str);
            nnVar.bob("");
            kqVarKq.kq(nnVar);
            com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(kqVarKq);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void oq(bob bobVar, uml umlVar, AdSlot adSlot, long j) {
        if (kq(bobVar)) {
            com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVarKq = com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(umlVar, (String) null, -1, bobVar);
            vvw vvwVar = new vvw();
            vvwVar.kq(bobVar.mxq());
            vvwVar.kq(bobVar.rhi());
            vvwVar.oq(j);
            if (bobVar.jhe() == 1) {
                vvwVar.bob(1L);
            } else {
                vvwVar.bob(0L);
            }
            kqVarKq.kq(vvwVar);
            com.bytedance.sdk.openadsdk.mxq.bob.kq("load_video_success", kqVarKq);
        }
    }

    public static boolean kq(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.regionMatches(true, 0, "ws:", 0, 3)) {
            str = "http:" + str.substring(3);
        } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
            str = "https:" + str.substring(4);
        }
        return rjo.bob(str) != null;
    }
}
