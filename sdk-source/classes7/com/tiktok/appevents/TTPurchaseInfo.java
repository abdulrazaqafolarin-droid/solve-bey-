package com.tiktok.appevents;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TTPurchaseInfo {
    public final JSONObject a;
    public final JSONObject b;
    public String c;
    public boolean d;

    public static class InvalidTTPurchaseInfoException extends Exception {
        public InvalidTTPurchaseInfoException(String str) {
            super(str);
        }
    }

    public TTPurchaseInfo(JSONObject jSONObject, JSONObject jSONObject2) throws InvalidTTPurchaseInfoException {
        if (!a(jSONObject)) {
            throw new InvalidTTPurchaseInfoException("Not a valid purchase object");
        }
        if (!b(jSONObject2)) {
            throw new InvalidTTPurchaseInfoException("Not a valid skuDetails Object");
        }
        if (!jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID).equals(jSONObject2.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID))) {
            throw new InvalidTTPurchaseInfoException("Product Id does not match");
        }
        this.a = jSONObject;
        this.b = jSONObject2;
    }

    public final boolean a(JSONObject jSONObject) {
        return (jSONObject.isNull("orderId") || jSONObject.isNull(InAppPurchaseMetaData.KEY_PRODUCT_ID)) ? false : true;
    }

    public final boolean b(JSONObject jSONObject) {
        return (jSONObject.isNull(InAppPurchaseMetaData.KEY_PRICE) || jSONObject.isNull(InAppPurchaseMetaData.KEY_PRODUCT_ID)) ? false : true;
    }

    public String getEventId() {
        return this.c;
    }

    public JSONObject getPurchase() {
        return this.a;
    }

    public JSONObject getSkuDetails() {
        return this.b;
    }

    public boolean isAutoTrack() {
        return this.d;
    }

    public void setAutoTrack(boolean z) {
        this.d = z;
    }

    public TTPurchaseInfo(JSONObject jSONObject, JSONObject jSONObject2, String str) throws InvalidTTPurchaseInfoException {
        this(jSONObject, jSONObject2);
        this.c = str;
    }
}
