package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzhya implements zzhbs {
    static final zzhiu zza;
    private static final byte[] zzb;
    private static final byte[] zzc;

    static {
        zzhit zzhitVarZza = zzhiu.zza();
        zzhitVarZza.zza(zzhxn.SHA256, zzhui.zza);
        zzhitVarZza.zza(zzhxn.SHA384, zzhui.zzb);
        zzhitVarZza.zza(zzhxn.SHA512, zzhui.zzc);
        zza = zzhitVarZza.zzb();
        zzb = new byte[0];
        zzc = new byte[]{0};
    }

    public static zzhbs zzb(zzhuo zzhuoVar) throws GeneralSecurityException {
        try {
            return zzhwi.zze(zzhuoVar);
        } catch (NoSuchProviderException unused) {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) ((KeyFactory) zzhxe.zzf.zzb("RSA")).generatePublic(new RSAPublicKeySpec(zzhuoVar.zzd(), zzhuoVar.zzf().zzd()));
            zzhuk zzhukVarZzf = zzhuoVar.zzf();
            zzhiu zzhiuVar = zza;
            return new zzhxz(rSAPublicKey, (zzhxn) zzhiuVar.zzb(zzhukVarZzf.zzf()), (zzhxn) zzhiuVar.zzb(zzhukVarZzf.zzg()), zzhukVarZzf.zzh(), zzhuoVar.zze().zzc(), zzhuoVar.zzf().zze().equals(zzhuj.zzc) ? zzc : zzb, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }
}
