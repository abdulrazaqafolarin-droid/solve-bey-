package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzqi extends zzoi<zzcf, zzue> {
    public zzqi(Class cls) {
        super(cls);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzoi
    public final /* synthetic */ zzcf zza(zzakk zzakkVar) throws GeneralSecurityException {
        zzue zzueVar = (zzue) zzakkVar;
        zzuc zzucVarZzb = zzueVar.zze().zzb();
        SecretKeySpec secretKeySpec = new SecretKeySpec(zzueVar.zzf().zzg(), "HMAC");
        int iZza = zzueVar.zze().zza();
        int i = zzqk.zza[zzucVarZzb.ordinal()];
        if (i == 1) {
            return new zzxo(new zzxm("HMACSHA1", secretKeySpec), iZza);
        }
        if (i == 2) {
            return new zzxo(new zzxm("HMACSHA224", secretKeySpec), iZza);
        }
        if (i == 3) {
            return new zzxo(new zzxm("HMACSHA256", secretKeySpec), iZza);
        }
        if (i == 4) {
            return new zzxo(new zzxm("HMACSHA384", secretKeySpec), iZza);
        }
        if (i == 5) {
            return new zzxo(new zzxm("HMACSHA512", secretKeySpec), iZza);
        }
        throw new GeneralSecurityException("unknown hash");
    }
}
