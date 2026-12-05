package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzxj implements zzrv {
    private static final zzic.zza zza = zzic.zza.zza;
    private final SecretKey zzb;
    private byte[] zzc;
    private byte[] zzd;

    public zzxj(byte[] bArr) throws GeneralSecurityException {
        zzxq.zza(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.zzb = secretKeySpec;
        Cipher cipherZza = zza();
        cipherZza.init(1, secretKeySpec);
        byte[] bArrZzb = zzrb.zzb(cipherZza.doFinal(new byte[16]));
        this.zzc = bArrZzb;
        this.zzd = zzrb.zzb(bArrZzb);
    }

    private static Cipher zza() throws GeneralSecurityException {
        if (zza.zza()) {
            return zzwr.zza.zza("AES/ECB/NoPadding");
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrv
    public final byte[] zza(byte[] bArr, int i) throws GeneralSecurityException {
        byte[] bArrZza;
        if (i <= 16) {
            Cipher cipherZza = zza();
            cipherZza.init(1, this.zzb);
            int iMax = Math.max(1, (int) Math.ceil(((double) bArr.length) / 16.0d));
            if ((iMax << 4) == bArr.length) {
                bArrZza = zzwi.zza(bArr, (iMax - 1) << 4, this.zzc, 0, 16);
            } else {
                bArrZza = zzwi.zza(zzrb.zza(Arrays.copyOfRange(bArr, (iMax - 1) << 4, bArr.length)), this.zzd);
            }
            byte[] bArrDoFinal = new byte[16];
            for (int i2 = 0; i2 < iMax - 1; i2++) {
                bArrDoFinal = cipherZza.doFinal(zzwi.zza(bArrDoFinal, 0, bArr, i2 << 4, 16));
            }
            return Arrays.copyOf(cipherZza.doFinal(zzwi.zza(bArrZza, bArrDoFinal)), i);
        }
        throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
    }
}
