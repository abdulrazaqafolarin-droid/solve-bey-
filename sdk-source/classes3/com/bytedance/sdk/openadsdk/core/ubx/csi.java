package com.bytedance.sdk.openadsdk.core.ubx;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.dgq;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.vvw;
import com.facebook.internal.NativeProtocol;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi {
    private static String kq = "";

    private static JSONArray bob(uml umlVar) {
        try {
            uml.kq kqVarZp = umlVar.zp();
            if (kqVarZp == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(kqVarZp.dgq());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("original_price", Double.valueOf(jSONObject.optDouble("original_price", 0.0d)));
            jSONObject2.putOpt("price_unit", jSONObject.optString("price_unit"));
            jSONObject2.putOpt("discount", Double.valueOf(jSONObject.optDouble("discount", 0.0d)));
            jSONObject2.putOpt("product_name", jSONObject.optString("dpa_product_name"));
            jSONObject2.putOpt("description", jSONObject.optString("dpa_description"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dpa_images");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                jSONObject2.putOpt("image", jSONArrayOptJSONArray.get(0));
            }
            jSONObject2.putOpt("brand_name", jSONObject.optString("dpa_brand_name"));
            jSONObject2.putOpt("sale_price_i18n", Integer.valueOf(jSONObject.optInt("sale_price_i18n")));
            jSONObject2.putOpt("real_price", Double.valueOf(jSONObject.optDouble("real_price", 0.0d)));
            jSONObject2.put("button_text", umlVar.jqv());
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("dpa_related_products");
            if (jSONArrayOptJSONArray2 != null) {
                jSONArray.put(jSONObject2);
                for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                    try {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i);
                        jSONObject3.put("button_text", umlVar.jqv());
                        jSONArray.put(jSONObject3);
                    } catch (Throwable unused) {
                    }
                }
            }
            return jSONArray;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static boolean kq(int i) {
        return i == 10 || i == 9;
    }

    public static boolean oq(uml umlVar) {
        return umlVar != null && umlVar.mz() == 10;
    }

    public static JSONObject kq(uml umlVar, String str) {
        JSONObject jSONObjectEzl = umlVar.ezl();
        try {
            jSONObjectEzl.put("show_dislike", umlVar.bnx());
            jSONObjectEzl.put("language", vvw.oq());
            if ("open_ad".equals(str)) {
                JSONObject jSONObject = new JSONObject();
                String strSyt = dgq.oq().syt();
                int iDgq = dgq.oq().dgq();
                jSONObject.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, strSyt);
                jSONObject.put("app_icon_id", "@".concat(String.valueOf(iDgq)));
                jSONObjectEzl.put("open_app_info", jSONObject);
            }
            jSONObjectEzl.put("os", "Android");
            JSONArray jSONArrayBob = bob(umlVar);
            if (jSONArrayBob != null) {
                jSONObjectEzl.put("dpa_data", jSONArrayBob);
            }
        } catch (Throwable th) {
            fax.bob("UgenUtils", "parseUGenDataInfo exception", th.getMessage());
        }
        return jSONObjectEzl;
    }

    public static boolean kq(uml umlVar) {
        return umlVar != null && umlVar.mz() == 7;
    }

    public static String kq() {
        return kq;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static JSONObject kq(uml umlVar, com.bytedance.sdk.openadsdk.core.ubx.rjo.bob bobVar) {
        bobVar.kq("ad");
        String strNze = "";
        kq = "";
        JSONObject jSONObject = 0;
        try {
            uml.kq kqVarZp = umlVar.zp();
            if (kqVarZp != null) {
                strNze = kqVarZp.nze();
                if (TextUtils.isEmpty(strNze) && !TextUtils.isEmpty(kqVarZp.suf()) && !TextUtils.isEmpty(kqVarZp.fou())) {
                    strNze = com.bytedance.sdk.openadsdk.core.ubx.kq.oq.kq().kq("ad", kqVarZp.fou(), kqVarZp.suf());
                }
            }
            try {
                if (!TextUtils.isEmpty(strNze)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(strNze);
                        try {
                            kq = "getTemplate success";
                            bobVar.oq("local");
                            return jSONObject2;
                        } catch (JSONException unused) {
                            String strConcat = "parse json exception data is ".concat(String.valueOf(strNze));
                            kq = strConcat;
                            bobVar.kq(2, strConcat, "local");
                            return null;
                        }
                    } catch (JSONException unused2) {
                    }
                } else {
                    String str = "local data is null id is " + kqVarZp.fou() + " md5 is " + kqVarZp.suf();
                    kq = str;
                    bobVar.kq(3, str, "net");
                    return null;
                }
            } catch (Throwable th) {
                jSONObject = kqVarZp;
                th = th;
                String str2 = "get template error " + th.getMessage();
                kq = str2;
                bobVar.kq(2, str2, "local");
                return jSONObject;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
