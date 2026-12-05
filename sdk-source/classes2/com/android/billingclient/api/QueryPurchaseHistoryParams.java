package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class QueryPurchaseHistoryParams {

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    public static class Builder {
        public String a;

        public Builder() {
            throw null;
        }

        @NonNull
        public QueryPurchaseHistoryParams build() {
            if (this.a != null) {
                return new QueryPurchaseHistoryParams(this, null);
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        @NonNull
        public Builder setProductType(@NonNull String str) {
            this.a = str;
            return this;
        }

        public /* synthetic */ Builder(zzde zzdeVar) {
        }
    }

    public /* synthetic */ QueryPurchaseHistoryParams(Builder builder, zzde zzdeVar) {
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }
}
