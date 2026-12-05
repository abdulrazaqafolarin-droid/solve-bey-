package com.bytedance.sdk.openadsdk.fax.kq.kq;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.nz;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.fou.suf;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    public static boolean kq(Context context, String str, uml umlVar, int i, Map<String, Object> map, boolean z2) {
        String strKq = wol.kq(umlVar);
        com.bytedance.sdk.openadsdk.core.fou.kq(umlVar, strKq, 1, null);
        Intent intentKq = kq(context, str, umlVar);
        if (TextUtils.isEmpty(str) || intentKq == null) {
            com.bytedance.sdk.openadsdk.core.fou.kq(umlVar, strKq, -2, umlVar.ne().fou());
            return false;
        }
        boolean zFou = wol.fou(context);
        if (map == null) {
            map = new HashMap<>();
        }
        if (umlVar != null && umlVar.ty() == 0) {
            map.put("auto_click", Boolean.valueOf(!umlVar.gm()));
        }
        map.put("can_query_install", Integer.valueOf(zFou ? 1 : 0));
        map.put("url", str);
        if (zFou) {
            wol.oq oqVarKq = wol.kq(context, intentKq);
            if (oqVarKq.oq <= 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(SDKConstants.PARAM_INTENT, intentKq.toString());
                    jSONObject.put("can_query_install", 1);
                } catch (Exception unused) {
                }
                com.bytedance.sdk.openadsdk.core.fou.kq(umlVar, strKq, -3, jSONObject);
                return false;
            }
            try {
                kq(context, umlVar, map);
                map.put("matched_count", Integer.valueOf(oqVarKq.oq));
                ComponentName componentName = oqVarKq.kq;
                if (componentName != null) {
                    intentKq.setComponent(componentName);
                }
            } catch (Throwable th) {
                fax.bob("DeepLinkUtils", th.getMessage());
            }
        }
        if (sns.fou().nn()) {
            wol.kq(umlVar, strKq);
        }
        try {
            com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, strKq, "open_url_app", map);
            context.startActivity(intentKq);
            suf.kq().kq(map).kq(umlVar, strKq);
            com.bytedance.sdk.openadsdk.fou.bob.kq("dp_start_act_success", umlVar, strKq, map);
            return true;
        } catch (Throwable th2) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("exception", th2.getMessage());
                jSONObject2.put(SDKConstants.PARAM_INTENT, intentKq.toString());
                jSONObject2.put("can_query_install", zFou ? 1 : 0);
            } catch (Exception unused2) {
            }
            com.bytedance.sdk.openadsdk.core.fou.kq(umlVar, strKq, -4, jSONObject2);
            if (zFou && !sns.fou().nn()) {
                nz.kq(context, umlVar.ze(), umlVar, i, strKq, z2);
            }
            return false;
        }
    }

    private static Intent kq(Context context, String str, uml umlVar) {
        try {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            if (umlVar != null && umlVar.we() != null && !TextUtils.isEmpty(umlVar.we().fou())) {
                intent.setPackage(umlVar.we().fou());
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            return intent;
        } catch (Throwable th) {
            fax.bob("DeepLinkUtils", th.getMessage());
            return null;
        }
    }

    private static void kq(Context context, uml umlVar, Map<String, Object> map) {
        if (umlVar != null && umlVar.ty() == 0) {
            map.put("auto_click", Boolean.valueOf(!umlVar.gm()));
        }
        map.put("can_query_install", Integer.valueOf(wol.fou(context) ? 1 : 0));
    }
}
