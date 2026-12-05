package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.google.android.gms.internal.play_billing.zzic;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class zzaz implements Callable {
    public final /* synthetic */ PurchasesResponseListener a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ BillingClientImpl d;

    public zzaz(BillingClientImpl billingClientImpl, PurchasesResponseListener purchasesResponseListener, String str, boolean z) {
        this.a = purchasesResponseListener;
        this.b = str;
        this.c = z;
        Objects.requireNonNull(billingClientImpl);
        this.d = billingClientImpl;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        BillingClientImpl billingClientImpl = this.d;
        if (!billingClientImpl.a0(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
            zzic zzicVar = zzic.zzb;
            BillingResult billingResult = zzcm.f655j;
            billingClientImpl.I0(zzicVar, 9, billingResult);
            this.a.onQueryPurchasesResponse(billingResult, com.google.android.gms.internal.play_billing.zzbs.zzk());
            return null;
        }
        String str = this.b;
        if (TextUtils.isEmpty(str)) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "Please provide a valid product type.");
            zzic zzicVar2 = zzic.zzX;
            BillingResult billingResult2 = zzcm.e;
            billingClientImpl.I0(zzicVar2, 9, billingResult2);
            this.a.onQueryPurchasesResponse(billingResult2, com.google.android.gms.internal.play_billing.zzbs.zzk());
            return null;
        }
        zzdb zzdbVarG0 = billingClientImpl.G0(str, this.c, 9);
        if (zzdbVarG0.zzb() != null) {
            this.a.onQueryPurchasesResponse(zzdbVarG0.zza(), zzdbVarG0.zzb());
            return null;
        }
        this.a.onQueryPurchasesResponse(zzdbVarG0.zza(), com.google.android.gms.internal.play_billing.zzbs.zzk());
        return null;
    }
}
