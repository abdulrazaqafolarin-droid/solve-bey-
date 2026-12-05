package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final /* synthetic */ class zzhco implements zzhjb {
    static final /* synthetic */ zzhco zza = new zzhco();

    private /* synthetic */ zzhco() {
    }

    @Override // com.google.android.gms.internal.ads.zzhjb
    public final /* synthetic */ zzhaz zza(zzhbp zzhbpVar, Integer num) throws GeneralSecurityException {
        zzhcv zzhcvVar = (zzhcv) zzhbpVar;
        int i = zzhcr.zza;
        if (zzhcvVar.zzc() != 16 && zzhcvVar.zzc() != 32) {
            throw new GeneralSecurityException("AES key size must be 16 or 32 bytes");
        }
        zzhcm zzhcmVar = new zzhcm(null);
        zzhcmVar.zza(zzhcvVar);
        zzhcmVar.zzd(num);
        zzhcmVar.zzb(zzhyg.zzb(zzhcvVar.zzc()));
        zzhcmVar.zzc(zzhyg.zzb(zzhcvVar.zzd()));
        return zzhcmVar.zze();
    }
}
