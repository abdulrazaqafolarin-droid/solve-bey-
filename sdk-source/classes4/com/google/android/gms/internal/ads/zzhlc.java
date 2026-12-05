package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzhlc implements zzhlg {
    private final zzhye zza;
    private final zzhqf zzb;

    private zzhlc(zzhqf zzhqfVar, zzhye zzhyeVar) {
        this.zzb = zzhqfVar;
        this.zza = zzhyeVar;
    }

    public static zzhlc zza(zzhqf zzhqfVar) {
        return new zzhlc(zzhqfVar, zzhln.zza(zzhqfVar.zza()));
    }

    public static zzhlc zzb(zzhqf zzhqfVar) throws GeneralSecurityException {
        return new zzhlc(zzhqfVar, zzhln.zzb(zzhqfVar.zza()));
    }

    public final zzhqf zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final zzhye zzf() {
        return this.zza;
    }
}
