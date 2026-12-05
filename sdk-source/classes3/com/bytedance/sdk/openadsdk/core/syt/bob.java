package com.bytedance.sdk.openadsdk.core.syt;

import com.bytedance.sdk.component.rjo.oq.fou;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.jhe;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    public static void kq(String str, long j) {
        JSONObject jSONObjectOq = oq(str, j);
        fou fouVarOq = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().oq();
        fouVarOq.oq(wol.fou("/api/ad/union/sdk/stats/"));
        fouVarOq.fou(jSONObjectOq.toString());
        fouVarOq.kq(6);
        fouVarOq.kq("uploadFrequentEvent");
        fouVarOq.kq(new com.bytedance.sdk.component.rjo.kq.kq() { // from class: com.bytedance.sdk.openadsdk.core.syt.bob.1
            @Override // com.bytedance.sdk.component.rjo.kq.kq
            public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, com.bytedance.sdk.component.rjo.oq oqVar) {
            }

            @Override // com.bytedance.sdk.component.rjo.kq.kq
            public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, IOException iOException) {
                iOException.getMessage();
                if (bobVar != null) {
                    jhe.kq(bobVar.fou());
                }
            }
        });
    }

    private static JSONObject oq(String str, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "over_freq");
            jSONObject.put("rit", str);
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put(SDKConstants.PARAM_DEBUG_MESSAGE_TIMESTAMP, j);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
