package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ConsumeParams {
    public String a;

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    public static final class Builder {
        public String a;

        public Builder() {
            throw null;
        }

        @NonNull
        public ConsumeParams build() {
            String str = this.a;
            if (str == null) {
                throw new IllegalArgumentException("Purchase token must be set");
            }
            ConsumeParams consumeParams = new ConsumeParams(null);
            consumeParams.a = str;
            return consumeParams;
        }

        @NonNull
        public Builder setPurchaseToken(@NonNull String str) {
            this.a = str;
            return this;
        }

        public /* synthetic */ Builder(zzcn zzcnVar) {
        }
    }

    public ConsumeParams() {
        throw null;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    @NonNull
    public String getPurchaseToken() {
        return this.a;
    }

    public /* synthetic */ ConsumeParams(zzcn zzcnVar) {
    }
}
