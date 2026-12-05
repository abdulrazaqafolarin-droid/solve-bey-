package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzfnx implements zzikg {
    private final zzikp zza;

    private zzfnx(zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzfnx zzc(zzikp zzikpVar) {
        return new zzfnx(zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfnt zzb() {
        return new zzfnt(((zziks) this.zza).zzb());
    }
}
