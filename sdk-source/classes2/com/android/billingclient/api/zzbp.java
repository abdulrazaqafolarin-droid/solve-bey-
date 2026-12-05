package com.android.billingclient.api;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzij;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class zzbp extends com.google.android.gms.internal.play_billing.zzai {
    public final ExternalOfferAvailabilityListener a;
    public final zzck b;
    public final int c;

    public /* synthetic */ zzbp(ExternalOfferAvailabilityListener externalOfferAvailabilityListener, zzck zzckVar, int i2, zzbs zzbsVar) {
        this.a = externalOfferAvailabilityListener;
        this.b = zzckVar;
        this.c = i2;
    }

    public final void zza(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            zzck zzckVar = this.b;
            zzic zzicVar = zzic.zzaD;
            BillingResult billingResult = zzcm.f653h;
            int i2 = zzcj.zza;
            zzckVar.f(zzcj.zzb(zzicVar, 23, billingResult, null, zzij.zza), this.c);
            this.a.onExternalOfferAvailabilityResponse(billingResult);
            return;
        }
        int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundle, "BillingClient");
        BillingResult billingResultA = zzcm.a(iZzb, com.google.android.gms.internal.play_billing.zzc.zzk(bundle, "BillingClient"));
        if (iZzb != 0) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "isExternalOfferAvailableAsync() failed. Response code: " + iZzb);
            zzck zzckVar2 = this.b;
            zzic zzicVar2 = zzic.zzw;
            int i3 = zzcj.zza;
            zzckVar2.f(zzcj.zzb(zzicVar2, 23, billingResultA, null, zzij.zza), this.c);
        }
        this.a.onExternalOfferAvailabilityResponse(billingResultA);
    }
}
