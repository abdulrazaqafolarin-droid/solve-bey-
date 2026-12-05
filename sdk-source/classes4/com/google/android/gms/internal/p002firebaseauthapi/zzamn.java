package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
abstract class zzamn {
    public abstract int zza(int i, byte[] bArr, int i2, int i3);

    public abstract int zza(String str, byte[] bArr, int i, int i2);

    public abstract String zza(byte[] bArr, int i, int i2) throws zzajj;

    public final boolean zzb(byte[] bArr, int i, int i2) {
        return zza(0, bArr, i, i2) == 0;
    }
}
