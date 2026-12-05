package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzfdd implements zzikg {
    private final zzfdc zza;

    private zzfdd(zzfdc zzfdcVar) {
        this.zza = zzfdcVar;
    }

    public static zzfdd zzc(zzfdc zzfdcVar) {
        return new zzfdd(zzfdcVar);
    }

    public static String zzd(zzfdc zzfdcVar) {
        String strZza = zzfdcVar.zza();
        zziko.zzb(strZza);
        return strZza;
    }

    public final String zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
