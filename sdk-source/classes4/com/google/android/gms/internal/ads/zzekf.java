package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzekf implements zzikg {
    private final zzikp zza;

    private zzekf(zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzekf zzc(zzikp zzikpVar) {
        return new zzekf(zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeke zzb() {
        return new zzeke(((zzcmj) this.zza).zza());
    }
}
