package com.android.billingclient.api;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzij;
import org.json.JSONException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class zzbj extends com.google.android.gms.internal.play_billing.zzw {
    public final AlternativeBillingOnlyReportingDetailsListener a;
    public final zzck b;
    public final int c;

    public /* synthetic */ zzbj(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener, zzck zzckVar, int i2, zzbs zzbsVar) {
        this.a = alternativeBillingOnlyReportingDetailsListener;
        this.b = zzckVar;
        this.c = i2;
    }

    public final void zza(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            zzck zzckVar = this.b;
            zzic zzicVar = zzic.zzas;
            BillingResult billingResult = zzcm.f653h;
            int i2 = zzcj.zza;
            zzckVar.f(zzcj.zzb(zzicVar, 15, billingResult, null, zzij.zza), this.c);
            this.a.onAlternativeBillingOnlyTokenResponse(billingResult, null);
            return;
        }
        int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundle, "BillingClient");
        BillingResult billingResultA = zzcm.a(iZzb, com.google.android.gms.internal.play_billing.zzc.zzk(bundle, "BillingClient"));
        if (iZzb != 0) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "createAlternativeBillingOnlyReportingDetailsAsync() failed. Response code: " + iZzb);
            zzck zzckVar2 = this.b;
            zzic zzicVar2 = zzic.zzw;
            int i3 = zzcj.zza;
            zzckVar2.f(zzcj.zzb(zzicVar2, 15, billingResultA, null, zzij.zza), this.c);
            this.a.onAlternativeBillingOnlyTokenResponse(billingResultA, null);
            return;
        }
        try {
            this.a.onAlternativeBillingOnlyTokenResponse(billingResultA, new AlternativeBillingOnlyReportingDetails(bundle.getString("CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS")));
        } catch (JSONException e) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error when parsing invalid alternative billing only reporting details. \n Exception: ", e);
            zzck zzckVar3 = this.b;
            zzic zzicVar3 = zzic.zzat;
            BillingResult billingResult2 = zzcm.f653h;
            int i4 = zzcj.zza;
            zzckVar3.f(zzcj.zzb(zzicVar3, 15, billingResult2, null, zzij.zza), this.c);
            this.a.onAlternativeBillingOnlyTokenResponse(billingResult2, null);
        }
    }
}
