package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.RequestConfiguration;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public class zzbio {
    private final String zza;
    private final Object zzb;
    private final int zzc;

    public zzbio(String str, Object obj, int i) {
        this.zza = str;
        this.zzb = obj;
        this.zzc = i;
    }

    public static zzbio zza(String str, boolean z) {
        return new zzbio(str, Boolean.valueOf(z), 1);
    }

    public static zzbio zzb(String str, long j) {
        return new zzbio(str, Long.valueOf(j), 2);
    }

    public static zzbio zzc(String str, double d) {
        return new zzbio(str, Double.valueOf(d), 3);
    }

    public static zzbio zzd(String str, String str2) {
        return new zzbio("gad:dynamite_module:experiment_id", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, 4);
    }

    public final Object zze() {
        zzbju zzbjuVarZza = zzbjw.zza();
        if (zzbjuVarZza == null) {
            if (zzbjw.zzb() != null) {
                zzbjw.zzb().zza();
            }
            return this.zzb;
        }
        int i = this.zzc - 1;
        if (i == 0) {
            return zzbjuVarZza.zza(this.zza, ((Boolean) this.zzb).booleanValue());
        }
        if (i != 1) {
            return i != 2 ? zzbjuVarZza.zzd(this.zza, (String) this.zzb) : zzbjuVarZza.zzc(this.zza, ((Double) this.zzb).doubleValue());
        }
        return zzbjuVarZza.zzb(this.zza, ((Long) this.zzb).longValue());
    }
}
