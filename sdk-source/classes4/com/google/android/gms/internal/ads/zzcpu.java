package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzcpu implements zzikg {
    private final zzikp zza;

    private zzcpu(zzcpl zzcplVar, zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzcpu zzc(zzcpl zzcplVar, zzikp zzikpVar) {
        return new zzcpu(zzcplVar, zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfkg zzb() {
        zzfkg zzfkgVarZza = zzfkg.zza(((zzcmj) this.zza).zza());
        zziko.zzb(zzfkgVarZza);
        return zzfkgVarZza;
    }
}
