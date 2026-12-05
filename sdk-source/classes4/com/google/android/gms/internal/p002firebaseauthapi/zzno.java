package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzno {
    private static final zzno zza = new zzno();
    private static final zznr zzb = new zznr();
    private final AtomicReference<zzrq> zzc = new AtomicReference<>();

    public static zzno zza() {
        return zza;
    }

    public final zzrq zzb() {
        zzrq zzrqVar = this.zzc.get();
        return zzrqVar == null ? zzb : zzrqVar;
    }
}
