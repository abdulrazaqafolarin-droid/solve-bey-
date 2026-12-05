package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzbor implements com.google.android.gms.ads.internal.overlay.zzaa {
    final /* synthetic */ zzbou zza;

    public zzbor(zzbou zzbouVar) {
        Objects.requireNonNull(zzbouVar);
        this.zza = zzbouVar;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzaa
    public final void zzb(int i) {
        this.zza.zzg(i);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzaa
    public final void zza(boolean z) {
    }
}
