package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzfdg implements zzikg {
    private final zzfdc zza;

    private zzfdg(zzfdc zzfdcVar) {
        this.zza = zzfdcVar;
    }

    public static zzfdg zzc(zzfdc zzfdcVar) {
        return new zzfdg(zzfdcVar);
    }

    public static boolean zzd(zzfdc zzfdcVar) {
        return zzfdcVar.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Boolean zzb() {
        return Boolean.valueOf(this.zza.zzg());
    }
}
