package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzdlo implements zzikg {
    private final zzdkr zza;

    private zzdlo(zzdkr zzdkrVar) {
        this.zza = zzdkrVar;
    }

    public static zzdlo zza(zzdkr zzdkrVar) {
        return new zzdlo(zzdkrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zzc();
    }
}
