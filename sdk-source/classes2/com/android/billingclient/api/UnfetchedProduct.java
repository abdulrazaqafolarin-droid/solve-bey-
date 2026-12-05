package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.azure.core.implementation.logging.LoggingKeys;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@zzp
public final class UnfetchedProduct {
    public final String a;
    public final String b;
    public final String c;
    public final int d;

    @Nullable
    public final String e;

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface StatusCode {

        @zzp
        public static final int INVALID_PRODUCT_ID_FORMAT = 2;

        @zzp
        public static final int NO_ELIGIBLE_OFFER = 4;

        @zzp
        public static final int PRODUCT_NOT_FOUND = 3;

        @zzp
        public static final int UNKNOWN = 0;
    }

    public UnfetchedProduct(String str) throws JSONException {
        this.a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.b = jSONObject.optString("productId");
        String strOptString = jSONObject.optString("type");
        this.c = strOptString;
        this.d = jSONObject.has(LoggingKeys.STATUS_CODE_KEY) ? jSONObject.optInt(LoggingKeys.STATUS_CODE_KEY) : 0;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.e = jSONObject.optString("serializedDocid");
    }

    @NonNull
    @VisibleForTesting
    public static UnfetchedProduct fromJson(@NonNull String str) throws JSONException {
        return new UnfetchedProduct(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UnfetchedProduct) {
            return TextUtils.equals(this.a, ((UnfetchedProduct) obj).a);
        }
        return false;
    }

    @NonNull
    @zzp
    public String getProductId() {
        return this.b;
    }

    @NonNull
    @zzp
    public String getProductType() {
        return this.c;
    }

    @Nullable
    public String getSerializedDocid() {
        return this.e;
    }

    @zzp
    public int getStatusCode() {
        return this.d;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NonNull
    public String toString() {
        return "UnfetchedProduct{productId='" + this.b + "', productType='" + this.c + "', statusCode=" + this.d + "}";
    }
}
