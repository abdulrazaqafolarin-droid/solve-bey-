package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzkn implements zzbs {
    private final zzch<zzbs> zza;
    private final zzrp zzb;

    public zzkn(zzch<zzbs> zzchVar) {
        this.zza = zzchVar;
        if (zzchVar.zzf()) {
            this.zzb = zzno.zza().zzb().zza(zzng.zza(zzchVar), "hybrid_encrypt", "encrypt");
        } else {
            this.zzb = zzng.zza;
        }
    }
}
