package com.tiktok.appevents;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.tiktok.util.TTConst;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.math.BigDecimal;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class TTInAppPurchaseManager {
    public static final String a = "com.tiktok.appevents.TTInAppPurchaseManager";

    public static JSONObject a(String str, JSONObject jSONObject) throws JSONException {
        double dDoubleValue;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObjectPut = new JSONObject().put(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENT_ID, str);
        if (jSONObject != null) {
            jSONObjectPut.put(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENT_TYPE, c(jSONObject, "type"));
            jSONObject2.put("currency", c(jSONObject, "price_currency_code"));
            jSONObjectPut.put("quantity", 1);
            try {
                dDoubleValue = new BigDecimal(jSONObject.optLong("price_amount_micros", 0L) / 1000000.0d).doubleValue();
            } catch (Exception unused) {
                dDoubleValue = 0.0d;
            }
            jSONObjectPut.put(InAppPurchaseMetaData.KEY_PRICE, dDoubleValue);
            jSONObject2.put(TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, dDoubleValue);
        }
        jSONObject2.put(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENTS, new JSONArray().put(jSONObjectPut));
        return jSONObject2;
    }

    public static JSONObject b(TTPurchaseInfo tTPurchaseInfo) {
        try {
            JSONObject jSONObjectA = a(tTPurchaseInfo.getPurchase().getString(InAppPurchaseMetaData.KEY_PRODUCT_ID), tTPurchaseInfo.getSkuDetails());
            if (tTPurchaseInfo.isAutoTrack() && jSONObjectA != null) {
                jSONObjectA.putOpt("type", TTConst.TRACK_TYPE_AUTO);
                jSONObjectA.putOpt(TTContentsEventConstants.Params.EVENT_PROPERTY_ORDER_ID, tTPurchaseInfo.getPurchase().optString("orderId"));
            }
            return jSONObjectA;
        } catch (JSONException e) {
            TTCrashHandler.handleCrash(a, e, 2);
            return null;
        }
    }

    public static String c(JSONObject jSONObject, String str) {
        try {
            return jSONObject.get(str).toString();
        } catch (JSONException unused) {
            return "";
        }
    }
}
