package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzcuu implements zzikg {
    private final zzikp zza;

    private zzcuu(zzcue zzcueVar, zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzcuu zza(zzcue zzcueVar, zzikp zzikpVar) {
        return new zzcuu(zzcueVar, zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        final zzdeg zzdegVarZza = ((zzcwa) this.zza).zza();
        return new zzdje(new zzdgc() { // from class: com.google.android.gms.internal.ads.zzcuc
            @Override // com.google.android.gms.internal.ads.zzdgc
            public final /* synthetic */ void zza() {
                zzdegVarZza.zzc();
            }
        }, zzcei.zzg);
    }
}
