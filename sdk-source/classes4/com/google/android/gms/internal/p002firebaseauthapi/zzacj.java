package com.google.android.gms.internal.p002firebaseauthapi;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzacj {

    @Nullable
    private String zza;

    @Nullable
    private String zzb;

    private zzacj() {
    }

    public static zzacj zza(String str) {
        zzacj zzacjVar = new zzacj();
        zzacjVar.zza = str;
        return zzacjVar;
    }

    public static zzacj zzb(String str) {
        zzacj zzacjVar = new zzacj();
        zzacjVar.zzb = str;
        return zzacjVar;
    }

    @Nullable
    public final String zza() {
        return this.zza;
    }

    @Nullable
    public final String zzb() {
        return this.zzb;
    }
}
