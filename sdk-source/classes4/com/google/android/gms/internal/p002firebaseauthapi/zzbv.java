package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzbv {

    @Nullable
    private final zzvd zza = null;

    @Nullable
    private final zzci zzb;

    private zzbv(zzci zzciVar) {
        this.zzb = zzciVar;
    }

    public static zzbv zza(zzci zzciVar) throws GeneralSecurityException {
        return new zzbv(zzciVar);
    }

    public final zzvd zza() throws GeneralSecurityException {
        zzci zzciVar = this.zzb;
        return zzciVar instanceof zzne ? ((zzne) zzciVar).zzb().zza() : ((zzos) zznv.zza().zza(this.zzb, zzos.class)).zza();
    }
}
