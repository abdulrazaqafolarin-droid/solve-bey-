package com.tiktok.appevents.contents;

import android.text.TextUtils;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TTContentParams {
    public float a;
    public int b;
    public String c;
    public String d;
    public String e;
    public String f;
    public boolean g = false;
    public boolean h = false;

    public static class Builder {
        public String c;
        public String d;
        public String e;
        public String f;
        public float a = Float.NaN;
        public int b = -1;
        public boolean g = false;
        public boolean h = false;

        public TTContentParams build() {
            TTContentParams tTContentParams = new TTContentParams();
            tTContentParams.a = this.a;
            tTContentParams.g = this.g;
            tTContentParams.b = this.b;
            tTContentParams.h = this.h;
            tTContentParams.c = this.c;
            tTContentParams.d = this.d;
            tTContentParams.e = this.e;
            tTContentParams.f = this.f;
            return tTContentParams;
        }

        public Builder setBrand(String str) {
            this.f = str;
            return this;
        }

        public Builder setContentCategory(String str) {
            this.d = str;
            return this;
        }

        public Builder setContentId(String str) {
            this.c = str;
            return this;
        }

        public Builder setContentName(String str) {
            this.e = str;
            return this;
        }

        public Builder setPrice(float f) {
            this.a = f;
            this.g = true;
            return this;
        }

        public Builder setQuantity(int i) {
            this.b = i;
            this.h = true;
            return this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public JSONObject toJSONObject() {
        JSONObject jSONObject;
        Throwable th;
        try {
            jSONObject = new JSONObject();
            try {
                if (this.h) {
                    jSONObject.put("quantity", this.b);
                }
                if (!TextUtils.isEmpty(this.c)) {
                    jSONObject.put(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENT_ID, this.c);
                }
                if (!TextUtils.isEmpty(this.d)) {
                    jSONObject.put("content_category", this.d);
                }
                if (!TextUtils.isEmpty(this.e)) {
                    jSONObject.put("content_name", this.e);
                }
                if (!TextUtils.isEmpty(this.f)) {
                    jSONObject.put("brand", this.f);
                }
                if (this.g) {
                    float f = this.a;
                    if (f != Float.NaN) {
                        jSONObject.put(InAppPurchaseMetaData.KEY_PRICE, String.valueOf(f));
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
            }
        } catch (Throwable th3) {
            jSONObject = null;
            th = th3;
        }
        return jSONObject;
    }
}
