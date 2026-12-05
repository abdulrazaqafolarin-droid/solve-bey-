package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class BillingResult {
    public int a;
    public int b;
    public String c;

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    public static class Builder {
        public int a;
        public int b = 0;
        public String c = "";

        public Builder() {
        }

        @NonNull
        public BillingResult build() {
            BillingResult billingResult = new BillingResult();
            billingResult.a = this.a;
            billingResult.b = this.b;
            billingResult.c = this.c;
            return billingResult;
        }

        @NonNull
        public Builder setDebugMessage(@NonNull String str) {
            this.c = str;
            return this;
        }

        @NonNull
        @zzk
        public Builder setOnPurchasesUpdatedSubResponseCode(int i2) {
            this.b = i2;
            return this;
        }

        @NonNull
        public Builder setResponseCode(int i2) {
            this.a = i2;
            return this;
        }

        public /* synthetic */ Builder(zzcl zzclVar) {
        }
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder(null);
    }

    @NonNull
    public String getDebugMessage() {
        return this.c;
    }

    @zzk
    public int getOnPurchasesUpdatedSubResponseCode() {
        return this.b;
    }

    public int getResponseCode() {
        return this.a;
    }

    @NonNull
    public String toString() {
        return "Response Code: " + com.google.android.gms.internal.play_billing.zzc.zzl(this.a) + ", Debug Message: " + this.c;
    }
}
