package com.android.billingclient.api;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Deprecated
public class SkuDetailsParams {
    public String a;
    public List b;

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    public static class Builder {
        public String a;
        public List b;

        public Builder() {
            throw null;
        }

        @NonNull
        public SkuDetailsParams build() {
            String str = this.a;
            if (str == null) {
                throw new IllegalArgumentException("SKU type must be set");
            }
            if (this.b == null) {
                throw new IllegalArgumentException("SKU list must be set");
            }
            SkuDetailsParams skuDetailsParams = new SkuDetailsParams();
            skuDetailsParams.a = str;
            skuDetailsParams.b = this.b;
            return skuDetailsParams;
        }

        @NonNull
        public Builder setSkusList(@NonNull List<String> list) {
            this.b = new ArrayList(list);
            return this;
        }

        @NonNull
        public Builder setType(@NonNull String str) {
            this.a = str;
            return this;
        }

        public /* synthetic */ Builder(zzdg zzdgVar) {
        }
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    @NonNull
    public String getSkuType() {
        return this.a;
    }

    @NonNull
    public List<String> getSkusList() {
        return this.b;
    }
}
