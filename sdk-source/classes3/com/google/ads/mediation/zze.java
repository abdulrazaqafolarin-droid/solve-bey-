package com.google.ads.mediation;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.ads.formats.zzg;
import com.google.android.gms.ads.mediation.MediationNativeListener;
import com.google.android.gms.internal.ads.zzbln;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@VisibleForTesting
final class zze extends AdListener implements zzg, com.google.android.gms.ads.formats.zze, com.google.android.gms.ads.formats.zzd {

    @VisibleForTesting
    public final AbstractAdViewAdapter a;

    @VisibleForTesting
    public final MediationNativeListener b;

    public zze(AbstractAdViewAdapter abstractAdViewAdapter, MediationNativeListener mediationNativeListener) {
        this.a = abstractAdViewAdapter;
        this.b = mediationNativeListener;
    }

    public final void onAdClicked() {
        this.b.onAdClicked(this.a);
    }

    public final void onAdClosed() {
        this.b.onAdClosed(this.a);
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        this.b.onAdFailedToLoad(this.a, loadAdError);
    }

    public final void onAdImpression() {
        this.b.onAdImpression(this.a);
    }

    public final void onAdOpened() {
        this.b.onAdOpened(this.a);
    }

    public final void zza(UnifiedNativeAd unifiedNativeAd) {
        this.b.onAdLoaded(this.a, new zza(unifiedNativeAd));
    }

    public final void zzb(zzbln zzblnVar) {
        this.b.zzc(this.a, zzblnVar);
    }

    public final void zzc(zzbln zzblnVar, String str) {
        this.b.zzd(this.a, zzblnVar, str);
    }

    public final void onAdLoaded() {
    }
}
