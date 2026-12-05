package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzakc<K, V> {
    public static <K, V> int zza(zzakf<K, V> zzakfVar, K k, V v) {
        return zzais.zza(zzakfVar.zza, 1, k) + zzais.zza(zzakfVar.zzc, 2, v);
    }

    public static <K, V> void zza(zzaii zzaiiVar, zzakf<K, V> zzakfVar, K k, V v) throws IOException {
        zzais.zza(zzaiiVar, zzakfVar.zza, 1, k);
        zzais.zza(zzaiiVar, zzakfVar.zzc, 2, v);
    }
}
