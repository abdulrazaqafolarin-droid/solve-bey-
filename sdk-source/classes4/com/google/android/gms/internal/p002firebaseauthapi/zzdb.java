package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzdb implements zzcq<zzbh, zzbh> {
    private static final zzdb zza = new zzdb();

    public static void zzc() throws GeneralSecurityException {
        zzcu.zza(zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcq
    public final Class<zzbh> zza() {
        return zzbh.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcq
    public final Class<zzbh> zzb() {
        return zzbh.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzcq
    public final /* synthetic */ zzbh zza(zzch<zzbh> zzchVar) throws GeneralSecurityException {
        return new zzde(zzchVar);
    }
}
