package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class QueryPurchasesParams {
    public final String a;
    public final boolean b;

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    public static class Builder {
        public String a;
        public boolean b = false;

        public Builder() {
        }

        @NonNull
        public QueryPurchasesParams build() {
            String str = this.a;
            if (str == null) {
                throw new IllegalArgumentException("Product type must be set");
            }
            if (!this.b || str.equals("subs")) {
                return new QueryPurchasesParams(this, null);
            }
            throw new IllegalArgumentException("includeSuspendedSubscriptions is only supported for subscription purchases");
        }

        @NonNull
        public Builder includeSuspendedSubscriptions(boolean z) {
            this.b = z;
            return this;
        }

        @NonNull
        public Builder setProductType(@NonNull String str) {
            this.a = str;
            return this;
        }

        public /* synthetic */ Builder(zzdf zzdfVar) {
        }
    }

    public /* synthetic */ QueryPurchasesParams(Builder builder, zzdf zzdfVar) {
        this.a = builder.a;
        this.b = builder.b;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    public boolean getIncludeSuspendedSubscriptions() {
        return this.b;
    }

    @NonNull
    public final String zza() {
        return this.a;
    }
}
