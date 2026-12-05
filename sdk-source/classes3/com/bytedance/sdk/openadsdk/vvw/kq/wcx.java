package com.bytedance.sdk.openadsdk.vvw.kq;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.yyl;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wcx extends com.bytedance.sdk.component.kq.wcx<JSONObject, JSONObject> {
    public static final HashSet<String> kq = new HashSet<>(Arrays.asList("setStorageItem", "getStorageItem", "removeAllStorage", "removeStorageItem"));
    private uml oq;

    public wcx(uml umlVar) {
        this.oq = umlVar;
    }

    public static void kq(com.bytedance.sdk.component.kq.nze nzeVar, uml umlVar) {
        nzeVar.kq(kq, new wcx(umlVar));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.component.kq.fou
    public JSONObject kq(String str, JSONObject jSONObject, com.bytedance.sdk.component.kq.csi csiVar) throws Exception {
        String strNu;
        uml umlVar = this.oq;
        if (umlVar == null || (strNu = umlVar.nu()) == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        str.hashCode();
        String str2 = AppEventsConstants.EVENT_PARAM_VALUE_YES;
        switch (str) {
            case "getStorageItem":
                String strOptString = jSONObject.optString(SDKConstants.PARAM_KEY);
                if (!TextUtils.isEmpty(strOptString) && yyl.kq().oq(strNu, strOptString)) {
                    jSONObject2.put(SDKConstants.PARAM_VALUE, yyl.kq().kq(strNu, strOptString));
                    jSONObject2.put("code", AppEventsConstants.EVENT_PARAM_VALUE_NO);
                } else {
                    jSONObject2.put("code", AppEventsConstants.EVENT_PARAM_VALUE_YES);
                }
                return jSONObject2;
            case "removeAllStorage":
                yyl.kq().kq(strNu);
                jSONObject2.put("code", AppEventsConstants.EVENT_PARAM_VALUE_NO);
                return jSONObject2;
            case "setStorageItem":
                String strOptString2 = jSONObject.optString(SDKConstants.PARAM_KEY);
                String strOptString3 = jSONObject.optString(SDKConstants.PARAM_VALUE);
                if (strOptString2 != null) {
                    yyl.kq().kq(strNu, strOptString2, strOptString3);
                    jSONObject2.put("code", AppEventsConstants.EVENT_PARAM_VALUE_NO);
                } else {
                    jSONObject2.put("code", AppEventsConstants.EVENT_PARAM_VALUE_YES);
                }
                return jSONObject2;
            case "removeStorageItem":
                String strOptString4 = jSONObject.optString(SDKConstants.PARAM_KEY);
                if (!TextUtils.isEmpty(strOptString4)) {
                    if (yyl.kq().bob(strNu, strOptString4)) {
                        str2 = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                    }
                    jSONObject2.put("code", str2);
                } else {
                    jSONObject2.put("code", AppEventsConstants.EVENT_PARAM_VALUE_YES);
                }
                return jSONObject2;
            default:
                return jSONObject2;
        }
    }
}
