package com.bytedance.sdk.openadsdk.ubx;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.model.rhi;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.GraphResponse;
import com.facebook.internal.AnalyticsEvents;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq implements bob {
    private final Map<String, com.bytedance.sdk.openadsdk.fax.kq.kq.bob> bob = new HashMap();
    private final uml kq;
    private final oq oq;

    private kq(oq oqVar, uml umlVar) {
        this.oq = oqVar;
        this.kq = umlVar;
    }

    public static kq kq(oq oqVar, uml umlVar) {
        return new kq(oqVar, umlVar);
    }

    @Override // com.bytedance.sdk.openadsdk.ubx.bob
    public void kq() {
        this.bob.clear();
    }

    private uml kq(JSONObject jSONObject, String str) {
        String strKq;
        if (jSONObject == null) {
            return null;
        }
        uml umlVar = new uml();
        umlVar.csi(jSONObject);
        if (!TextUtils.isEmpty(str)) {
            umlVar.ebt(str);
        }
        if (this.kq == null) {
            return umlVar;
        }
        String strKq2 = umlVar.xo() != null ? umlVar.xo().kq() : null;
        if (TextUtils.isEmpty(strKq2)) {
            return this.kq;
        }
        rhi rhiVarXo = this.kq.xo();
        if (rhiVarXo != null && strKq2.equals(rhiVarXo.kq())) {
            return this.kq;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (rhiVarXo != null) {
            try {
                strKq = rhiVarXo.kq();
            } catch (JSONException unused) {
            }
        } else {
            strKq = "null";
        }
        jSONObject2.put("lu", strKq);
        jSONObject2.put("ju", strKq2);
        uml umlVar2 = this.kq;
        com.bytedance.sdk.openadsdk.core.fou.kq(umlVar2, wol.kq(umlVar2), -5, jSONObject2);
        if (rhiVarXo != null && strKq2.contains("play.google.com/store") && !strKq2.contains("referrer")) {
            umlVar.xo().kq(rhiVarXo.kq());
        }
        return umlVar;
    }

    @Override // com.bytedance.sdk.openadsdk.ubx.bob
    public void kq(Context context, JSONObject jSONObject, String str, int i, boolean z2) {
        JSONObject jSONObjectOptJSONObject;
        if (context == null || jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        kq(context, kq(jSONObjectOptJSONObject, str), jSONObjectOptJSONObject, i, z2);
    }

    private void kq(Context context, uml umlVar, JSONObject jSONObject, int i, boolean z2) {
        if (context == null || umlVar == null || umlVar.xo() == null || jSONObject == null || this.oq == null || this.bob.get(umlVar.xo().kq()) != null) {
            return;
        }
        String strOq = wol.oq(i);
        if (TextUtils.isEmpty(strOq)) {
            return;
        }
        this.bob.put(umlVar.xo().kq(), kq(context, strOq));
    }

    @Override // com.bytedance.sdk.openadsdk.ubx.bob
    public void kq(Context context, JSONObject jSONObject, String str) {
        if (context == null || this.kq == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(context, str).kq(this.kq);
    }

    @Override // com.bytedance.sdk.openadsdk.ubx.bob
    public void kq(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        kq(kq(jSONObjectOptJSONObject, (String) null), jSONObjectOptJSONObject);
    }

    private void kq(uml umlVar, JSONObject jSONObject) {
        if (this.oq == null || umlVar == null || umlVar.xo() == null) {
            return;
        }
        String strKq = umlVar.xo().kq();
        if (this.bob.containsKey(strKq)) {
            this.bob.remove(strKq);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", GraphResponse.SUCCESS_KEY);
                jSONObject2.put(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_STATUS, "unsubscribed");
                jSONObject2.put("appad", jSONObject);
                this.oq.kq("app_ad_event", jSONObject2);
            } catch (JSONException e) {
                fax.bob("JsAppAdDownloadManager", e.getMessage());
            }
        }
    }

    private com.bytedance.sdk.openadsdk.fax.kq.kq.bob kq(@NonNull Context context, @NonNull String str) {
        return com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(context, str);
    }
}
