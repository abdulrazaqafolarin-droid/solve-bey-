package com.android.billingclient.api;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzij;
import org.json.JSONException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class zzbk extends com.google.android.gms.internal.play_billing.zzy {
    public final ExternalOfferReportingDetailsListener a;
    public final zzck b;
    public final int c;

    public /* synthetic */ zzbk(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener, zzck zzckVar, int i2, zzbs zzbsVar) {
        this.a = externalOfferReportingDetailsListener;
        this.b = zzckVar;
        this.c = i2;
    }

    public final void zza(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            zzck zzckVar = this.b;
            zzic zzicVar = zzic.zzaG;
            BillingResult billingResult = zzcm.f653h;
            int i2 = zzcj.zza;
            zzckVar.f(zzcj.zzb(zzicVar, 24, billingResult, null, zzij.zza), this.c);
            this.a.onExternalOfferReportingDetailsResponse(billingResult, null);
            return;
        }
        int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundle, "BillingClient");
        BillingResult billingResultA = zzcm.a(iZzb, com.google.android.gms.internal.play_billing.zzc.zzk(bundle, "BillingClient"));
        if (iZzb != 0) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "createExternalOfferReportingDetailsAsync() failed. Response code: " + iZzb);
            zzck zzckVar2 = this.b;
            zzic zzicVar2 = zzic.zzw;
            int i3 = zzcj.zza;
            zzckVar2.f(zzcj.zzb(zzicVar2, 24, billingResultA, null, zzij.zza), this.c);
            this.a.onExternalOfferReportingDetailsResponse(billingResultA, null);
            return;
        }
        try {
            this.a.onExternalOfferReportingDetailsResponse(billingResultA, new ExternalOfferReportingDetails(bundle.getString("CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS")));
        } catch (JSONException e) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Error when parsing invalid external offer reporting details. \n Exception: ", e);
            zzck zzckVar3 = this.b;
            zzic zzicVar3 = zzic.zzaH;
            BillingResult billingResult2 = zzcm.f653h;
            int i4 = zzcj.zza;
            zzckVar3.f(zzcj.zzb(zzicVar3, 24, billingResult2, null, zzij.zza), this.c);
            this.a.onExternalOfferReportingDetailsResponse(billingResult2, null);
        }
    }
}
