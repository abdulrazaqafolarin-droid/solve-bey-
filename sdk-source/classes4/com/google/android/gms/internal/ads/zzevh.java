package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzevh implements zzikg {
    private final zzikp zza;

    private zzevh(zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzevh zzc(zzikp zzikpVar) {
        return new zzevh(zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzevg zzb() {
        return new zzevg((zzffr) this.zza.zzb());
    }
}
