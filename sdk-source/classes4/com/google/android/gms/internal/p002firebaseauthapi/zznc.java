package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zznc extends zzbu {
    private final zzot zza;

    public zznc(zzot zzotVar, @Nullable zzct zzctVar) throws GeneralSecurityException {
        zza(zzotVar, zzctVar);
        this.zza = zzotVar;
    }

    public final zzot zza(@Nullable zzct zzctVar) throws GeneralSecurityException {
        zza(this.zza, zzctVar);
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbu
    @Nullable
    public final Integer zza() {
        return this.zza.zze();
    }

    private static void zza(zzot zzotVar, @Nullable zzct zzctVar) throws GeneralSecurityException {
        int i = zznf.zza[zzotVar.zza().ordinal()];
        if (i == 1 || i == 2) {
            zzct.zza(zzctVar);
        }
    }
}
