package com.android.billingclient.api;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class QueryProductDetailsParams {
    public final com.google.android.gms.internal.play_billing.zzbs a;

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    public static class Builder {
        public com.google.android.gms.internal.play_billing.zzbs a;

        public Builder() {
            throw null;
        }

        @NonNull
        public QueryProductDetailsParams build() {
            if (this.a != null) {
                return new QueryProductDetailsParams(this, null);
            }
            throw new IllegalArgumentException("Product list must be set to a non empty list.");
        }

        @NonNull
        public Builder setProductList(@NonNull List<Product> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Product list cannot be empty.");
            }
            HashSet hashSet = new HashSet();
            for (Product product : list) {
                if (!"play_pass_subs".equals(product.zzb())) {
                    hashSet.add(product.zzb());
                }
            }
            if (hashSet.size() > 1) {
                throw new IllegalArgumentException("All products should be of the same product type.");
            }
            this.a = com.google.android.gms.internal.play_billing.zzbs.zzj(list);
            return this;
        }

        public /* synthetic */ Builder(zzdd zzddVar) {
        }
    }

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    public static class Product {
        public final String a;
        public final String b;

        /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
        public static class Builder {
            public String a;
            public String b;

            public Builder() {
                throw null;
            }

            @NonNull
            public Product build() {
                String str = this.b;
                if ("first_party".equals(str)) {
                    throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
                }
                if (this.a == null) {
                    throw new IllegalArgumentException("Product id must be provided.");
                }
                if (str != null) {
                    return new Product(this, null);
                }
                throw new IllegalArgumentException("Product type must be provided.");
            }

            @NonNull
            public Builder setProductId(@NonNull String str) {
                this.a = str;
                return this;
            }

            @NonNull
            public Builder setProductType(@NonNull String str) {
                this.b = str;
                return this;
            }

            public /* synthetic */ Builder(zzdd zzddVar) {
            }
        }

        public /* synthetic */ Product(Builder builder, zzdd zzddVar) {
            this.a = builder.a;
            this.b = builder.b;
        }

        @NonNull
        public static Builder newBuilder() {
            return new Builder(null);
        }

        @NonNull
        public final String zza() {
            return this.a;
        }

        @NonNull
        public final String zzb() {
            return this.b;
        }
    }

    public /* synthetic */ QueryProductDetailsParams(Builder builder, zzdd zzddVar) {
        this.a = builder.a;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    public final com.google.android.gms.internal.play_billing.zzbs zza() {
        return this.a;
    }

    @NonNull
    public final String zzb() {
        return ((Product) this.a.get(0)).zzb();
    }
}
