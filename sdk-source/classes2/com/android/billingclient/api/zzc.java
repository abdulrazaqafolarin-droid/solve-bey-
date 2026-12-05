package com.android.billingclient.api;

import androidx.annotation.Nullable;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class zzc {
    public final String a;
    public final String b;

    @Nullable
    public final String c;

    public /* synthetic */ zzc(JSONObject jSONObject, zzd zzdVar) {
        this.a = jSONObject.optString("productId");
        this.b = jSONObject.optString("productType");
        String strOptString = jSONObject.optString("offerToken");
        this.c = true == strOptString.isEmpty() ? null : strOptString;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzc)) {
            return false;
        }
        zzc zzcVar = (zzc) obj;
        return this.a.equals(zzcVar.a) && this.b.equals(zzcVar.b) && Objects.equals(this.c, zzcVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }

    public final String toString() {
        return String.format("{id: %s, type: %s, offer token: %s}", this.a, this.b, this.c);
    }
}
