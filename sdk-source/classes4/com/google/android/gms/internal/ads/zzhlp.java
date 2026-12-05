package com.google.android.gms.internal.ads;

import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzhlp extends zzhmm {
    private final zzhlw zza;
    private final zzhyg zzb;
    private final zzhye zzc;

    @Nullable
    private final Integer zzd;

    public /* synthetic */ zzhlp(zzhlw zzhlwVar, zzhyg zzhygVar, zzhye zzhyeVar, Integer num, byte[] bArr) {
        this.zza = zzhlwVar;
        this.zzb = zzhygVar;
        this.zzc = zzhyeVar;
        this.zzd = num;
    }

    public static zzhlo zzc() {
        return new zzhlo(null);
    }

    @Override // com.google.android.gms.internal.ads.zzhmm, com.google.android.gms.internal.ads.zzhaz
    public final /* synthetic */ zzhbp zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhaz
    @Nullable
    public final Integer zzb() {
        return this.zzd;
    }

    public final zzhyg zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhmm
    public final zzhye zze() {
        return this.zzc;
    }

    public final zzhlw zzf() {
        return this.zza;
    }
}
