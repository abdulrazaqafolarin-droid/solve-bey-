package com.android.billingclient.api;

import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class zzbf implements BillingClientStateListener {
    public final /* synthetic */ com.google.android.gms.internal.play_billing.zzp a;
    public final /* synthetic */ BillingClientImpl b;

    public zzbf(BillingClientImpl billingClientImpl, com.google.android.gms.internal.play_billing.zzp zzpVar) {
        this.a = zzpVar;
        Objects.requireNonNull(billingClientImpl);
        this.b = billingClientImpl;
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public final void onBillingServiceDisconnected() {
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Reconnection attempt failed.");
        try {
            this.a.zzb(zzcm.f655j);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception setting completer.", th);
        }
        BillingClientImpl billingClientImpl = this.b;
        if (billingClientImpl.G != null) {
            billingClientImpl.j0(new Runnable() { // from class: com.android.billingclient.api.zzbd
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.zza.b.G.onBillingServiceDisconnected();
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception calling onBillingServiceDisconnected.", th2);
                    }
                }
            });
        }
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public final void onBillingSetupFinished(final BillingResult billingResult) {
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClient", "Reconnection finished with result: " + billingResult.getResponseCode());
        try {
            this.a.zzb(billingResult);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception setting completer.", th);
        }
        BillingClientImpl billingClientImpl = this.b;
        if (billingClientImpl.G != null) {
            billingClientImpl.j0(new Runnable() { // from class: com.android.billingclient.api.zzbe
                @Override // java.lang.Runnable
                public final void run() {
                    zzbf zzbfVar = this.zza;
                    try {
                        zzbfVar.b.G.onBillingSetupFinished(billingResult);
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.zzc.zzp("BillingClient", "Exception calling onBillingSetupFinished.", th2);
                    }
                }
            });
        }
    }
}
