package com.android.billingclient.api;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzij;
import org.json.JSONException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class zzbm extends com.google.android.gms.internal.play_billing.zzac {
    public final BillingConfigResponseListener a;
    public final zzck b;
    public final int c;

    public /* synthetic */ zzbm(BillingConfigResponseListener billingConfigResponseListener, zzck zzckVar, int i2, zzbs zzbsVar) {
        this.a = billingConfigResponseListener;
        this.b = zzckVar;
        this.c = i2;
    }

    public final void zza(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            zzck zzckVar = this.b;
            zzic zzicVar = zzic.zzak;
            BillingResult billingResult = zzcm.f653h;
            int i2 = zzcj.zza;
            zzckVar.f(zzcj.zzb(zzicVar, 13, billingResult, null, zzij.zza), this.c);
            this.a.onBillingConfigResponse(billingResult, null);
            return;
        }
        int iZzb = com.google.android.gms.internal.play_billing.zzc.zzb(bundle, "BillingClient");
        String strZzk = com.google.android.gms.internal.play_billing.zzc.zzk(bundle, "BillingClient");
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(iZzb);
        builderNewBuilder.setDebugMessage(strZzk);
        if (iZzb != 0) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "getBillingConfig() failed. Response code: " + iZzb);
            BillingResult billingResultBuild = builderNewBuilder.build();
            zzck zzckVar2 = this.b;
            zzic zzicVar2 = zzic.zzw;
            int i3 = zzcj.zza;
            zzckVar2.f(zzcj.zzb(zzicVar2, 13, billingResultBuild, null, zzij.zza), this.c);
            this.a.onBillingConfigResponse(billingResultBuild, null);
            return;
        }
        if (!bundle.containsKey("BILLING_CONFIG")) {
            com.google.android.gms.internal.play_billing.zzc.zzo("BillingClient", "getBillingConfig() returned a bundle with neither an error nor a billing config response");
            builderNewBuilder.setResponseCode(6);
            BillingResult billingResultBuild2 = builderNewBuilder.build();
            zzck zzckVar3 = this.b;
            zzic zzicVar3 = zzic.zzal;
            int i4 = zzcj.zza;
            zzckVar3.f(zzcj.zzb(zzicVar3, 13, billingResultBuild2, null, zzij.zza), this.c);
            this.a.onBillingConfigResponse(billingResultBuild2, null);
            return;
        }
        try {
            this.a.onBillingConfigResponse(builderNewBuilder.build(), new BillingConfig(bundle.getString("BILLING_CONFIG")));
        } catch (JSONException e) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e);
            zzck zzckVar4 = this.b;
            zzic zzicVar4 = zzic.zzam;
            BillingResult billingResult2 = zzcm.f653h;
            int i5 = zzcj.zza;
            zzckVar4.f(zzcj.zzb(zzicVar4, 13, billingResult2, null, zzij.zza), this.c);
            this.a.onBillingConfigResponse(billingResult2, null);
        }
    }
}
