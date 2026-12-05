package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.RequestConfiguration;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public abstract class zzfxq {
    public static final zzfxq zza;

    static {
        zzfxj zzfxjVar = new zzfxj();
        zzfxjVar.zza(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        zzfxjVar.zzb(false);
        zzfxjVar.zzd(1);
        zzfxjVar.zze(1);
        zza = zzfxjVar.zzc();
        zzfxj zzfxjVar2 = new zzfxj();
        zzfxjVar2.zza(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        zzfxjVar2.zzb(false);
        zzfxjVar2.zzd(4);
        zzfxjVar2.zze(1);
        zzfxjVar2.zzc();
        zzfxj zzfxjVar3 = new zzfxj();
        zzfxjVar3.zza(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        zzfxjVar3.zzb(false);
        zzfxjVar3.zzd(2);
        zzfxjVar3.zze(1);
        zzfxjVar3.zzc();
    }

    public abstract String zza();

    public abstract boolean zzb();

    public abstract zzfxi zzc();

    public abstract int zzd();

    public abstract int zze();
}
