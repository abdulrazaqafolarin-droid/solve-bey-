package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class jhe {
    public static final String[] bob = {"api16-access-ttp.tiktokpangle.us", "api16-access-ttp-b.tiktokpangle.us", "api16-access-ttp.tiktokpangle-b.us", "api16-access-ttp-b.tiktokpangle-b.us"};
    public static int kq = Integer.MIN_VALUE;
    public static int oq = Integer.MIN_VALUE;

    public static String kq() {
        if (kq == Integer.MIN_VALUE) {
            kq = com.bytedance.sdk.openadsdk.core.dgq.csi();
        }
        if (kq < 0) {
            kq = 0;
        }
        String[] strArr = bob;
        try {
            return strArr[kq % strArr.length];
        } catch (Throwable unused) {
            return strArr[0];
        }
    }

    public static synchronized void oq() {
        if (oq == 0) {
            return;
        }
        oq = 0;
        com.bytedance.sdk.openadsdk.core.dgq.oq(0);
    }

    public static synchronized void kq(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        while (true) {
            try {
                try {
                    String[] strArr = bob;
                    if (i >= strArr.length) {
                        break;
                    }
                    if (str.contains(strArr[i])) {
                        int i2 = kq + 1;
                        kq = i2;
                        com.bytedance.sdk.openadsdk.core.dgq.kq(i2);
                        break;
                    }
                    i++;
                } catch (Throwable th) {
                    th.getMessage();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (str.contains("/api/ad/union/sdk/settings/") || str.contains("/api/ad/union/sdk/strategies/adn")) {
            if (oq == Integer.MIN_VALUE) {
                oq = com.bytedance.sdk.openadsdk.core.dgq.rhi();
            }
            int i3 = oq + 1;
            oq = i3;
            if (i3 >= 3) {
                final String strWee = com.bytedance.sdk.openadsdk.core.settings.ubx.bob().wee();
                final int i4 = oq;
                com.bytedance.sdk.openadsdk.core.settings.ubx.bob().rxz();
                oq = 0;
                com.bytedance.sdk.openadsdk.mxq.bob.kq();
                com.bytedance.sdk.openadsdk.mxq.bob.kq("clear_domain", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.utils.jhe.1
                    @Override // com.bytedance.sdk.openadsdk.mxq.oq
                    public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("domain", strWee);
                            jSONObject.put("times", i4);
                        } catch (Exception unused) {
                        }
                        return com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().kq("clear_domain").oq(jSONObject.toString());
                    }
                });
            }
            com.bytedance.sdk.openadsdk.core.dgq.oq(oq);
        }
    }

    public static void kq(com.bytedance.sdk.component.dgq.rhi rhiVar, String str) {
        HashMap map = new HashMap();
        map.put("Referer", TTAdConstant.REQUEST_HEAD_REFERER);
        rhiVar.kq(str, map);
    }
}
