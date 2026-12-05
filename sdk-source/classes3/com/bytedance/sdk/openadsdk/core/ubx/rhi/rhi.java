package com.bytedance.sdk.openadsdk.core.ubx.rhi;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.wcx;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi {
    private final String kq = "UGenV3OpenLinks";
    private final String oq = "landingStyle";
    private final String bob = "url";
    private final String fou = "fallbackUrl";

    public void kq(Context context, boolean z2, uml umlVar, String str, Map<String, String> map, com.bytedance.sdk.openadsdk.core.widget.csi csiVar) {
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            if (kq(Integer.parseInt(map.get("landingStyle")), map.get("url"), map.get("fallbackUrl"))) {
                wcx.kq(context, z2, kq(map), umlVar, str, wol.kq(str), null, csiVar);
            }
        } catch (Throwable th) {
            fax.bob("UGenV3OpenLinks", th.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x001f  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    private boolean kq(int i, String str, String str2) {
        if (i == 1) {
            if (!com.bytedance.sdk.component.utils.wcx.kq(str)) {
                return false;
            }
        } else if (i != 2) {
            if (i == 3) {
                if (!com.bytedance.sdk.component.utils.wcx.kq(str)) {
                    return false;
                }
            }
        } else if ((TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || !com.bytedance.sdk.component.utils.wcx.kq(str2)) {
            return false;
        }
        return true;
    }

    private JSONObject kq(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }
}
