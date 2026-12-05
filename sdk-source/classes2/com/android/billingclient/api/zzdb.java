package com.android.billingclient.api;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class zzdb {

    @Nullable
    public final List a;
    public final BillingResult b;

    public zzdb(BillingResult billingResult, @Nullable List list) {
        this.a = list;
        this.b = billingResult;
    }

    public final BillingResult zza() {
        return this.b;
    }

    @Nullable
    public final List zzb() {
        return this.a;
    }
}
