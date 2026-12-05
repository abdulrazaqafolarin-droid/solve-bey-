package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzfmi implements zzikg {
    public static zzfmi zza() {
        return zzfmh.zza;
    }

    public static zzgzy zzc() {
        zzgzy zzgzyVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzgJ)).booleanValue()) {
            zzgzyVar = zzcei.zzc;
        } else {
            zzgzyVar = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzgI)).booleanValue() ? zzcei.zza : zzcei.zzf;
        }
        zziko.zzb(zzgzyVar);
        return zzgzyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return zzc();
    }
}
