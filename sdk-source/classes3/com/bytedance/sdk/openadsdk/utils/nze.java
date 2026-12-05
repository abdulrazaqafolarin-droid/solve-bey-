package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nze implements com.bytedance.sdk.openadsdk.oem.kq {
    private static boolean bob;
    private static final nze kq = new nze();
    private static com.bytedance.sdk.openadsdk.component.reward.kq.kq oq;

    public static void kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        com.bytedance.sdk.openadsdk.core.model.rs rsVarWe = kqVar.oq.we();
        if (rsVarWe != null) {
            if (rsVarWe.rjo() || rsVarWe.syt()) {
                oq = kqVar;
                IPBroadcastReceiver iPBroadcastReceiverKq = IPBroadcastReceiver.kq(kqVar.bss, kqVar.oq);
                if (iPBroadcastReceiverKq != null) {
                    iPBroadcastReceiverKq.kq(kq);
                }
            }
        }
    }

    public static void oq() {
        bob = true;
    }

    public static void kq() {
        if (oq == null) {
            return;
        }
        IPBroadcastReceiver iPBroadcastReceiverKq = IPBroadcastReceiver.kq(com.bytedance.sdk.openadsdk.core.sns.kq(), oq.oq);
        if (iPBroadcastReceiverKq != null) {
            iPBroadcastReceiverKq.kq();
        }
        oq = null;
        bob = false;
    }

    @Override // com.bytedance.sdk.openadsdk.oem.kq
    public void kq(String str, final int i) {
        com.bytedance.sdk.openadsdk.core.model.rhi rhiVarXo;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = oq;
        if (kqVar == null || (rhiVarXo = kqVar.oq.xo()) == null) {
            return;
        }
        String strBob = rhiVarXo.bob();
        if (TextUtils.isEmpty(strBob) || !strBob.equals(str)) {
            return;
        }
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.nze.1
            @Override // java.lang.Runnable
            public void run() {
                int i2;
                if (nze.oq == null || (i2 = i) <= 0 || i2 > 5) {
                    return;
                }
                boolean z2 = true;
                boolean z3 = i2 == 1;
                if (nze.bob) {
                    nze.oq.wol.qip();
                    HashMap map = new HashMap();
                    map.put("click_scence", 4);
                    com.bytedance.sdk.openadsdk.fou.bob.kq("click", nze.oq.oq, new com.bytedance.sdk.openadsdk.core.model.vvw.kq().kq(), nze.oq.csi, true, (Map<String, Object>) map, 1);
                } else {
                    z2 = z3;
                }
                if (z2) {
                    nze.kq();
                }
            }
        });
    }
}
