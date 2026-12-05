package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public class zzacn {
    final zzacv zza;
    private final String zzb;

    public zzacn(String str, zzacv zzacvVar) {
        this.zzb = str;
        this.zza = zzacvVar;
    }

    public final String zza(String str, String str2) {
        return this.zzb + str + "?key=" + str2;
    }
}
