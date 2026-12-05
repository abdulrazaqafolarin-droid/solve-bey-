package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzcuk implements zzikg {
    private final zzcue zza;
    private final zzikp zzb;

    private zzcuk(zzcue zzcueVar, zzikp zzikpVar) {
        this.zza = zzcueVar;
        this.zzb = zzikpVar;
    }

    public static zzcuk zzc(zzcue zzcueVar, zzikp zzikpVar) {
        return new zzcuk(zzcueVar, zzikpVar);
    }

    public static zzctx zzd(zzcue zzcueVar, Object obj) {
        return (zzcua) obj;
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzctx zzb() {
        return ((zzcub) this.zzb).zzb();
    }
}
