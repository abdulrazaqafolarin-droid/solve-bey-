package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzxt {
    private final zzxr zza;

    private zzxt(zzxr zzxrVar) {
        this.zza = zzxrVar;
    }

    public final int zza() {
        return this.zza.zza();
    }

    public static zzxt zza(byte[] bArr, zzct zzctVar) {
        if (zzctVar != null) {
            return new zzxt(zzxr.zza(bArr));
        }
        throw new NullPointerException("SecretKeyAccess required");
    }

    public static zzxt zza(int i) {
        return new zzxt(zzxr.zza(zzov.zza(i)));
    }

    public final byte[] zza(zzct zzctVar) {
        if (zzctVar != null) {
            return this.zza.zzb();
        }
        throw new NullPointerException("SecretKeyAccess required");
    }
}
