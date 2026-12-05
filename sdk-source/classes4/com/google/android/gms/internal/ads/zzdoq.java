package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzdoq {
    zzblt zza;
    zzblq zzb;
    zzbmg zzc;
    zzbmd zzd;
    zzbrb zze;
    final SimpleArrayMap zzf = new SimpleArrayMap();
    final SimpleArrayMap zzg = new SimpleArrayMap();

    public final zzdoq zza(zzblt zzbltVar) {
        this.zza = zzbltVar;
        return this;
    }

    public final zzdoq zzb(zzblq zzblqVar) {
        this.zzb = zzblqVar;
        return this;
    }

    public final zzdoq zzc(zzbmg zzbmgVar) {
        this.zzc = zzbmgVar;
        return this;
    }

    public final zzdoq zzd(zzbmd zzbmdVar) {
        this.zzd = zzbmdVar;
        return this;
    }

    public final zzdoq zze(zzbrb zzbrbVar) {
        this.zze = zzbrbVar;
        return this;
    }

    public final zzdoq zzf(String str, zzblz zzblzVar, @Nullable zzblw zzblwVar) {
        this.zzf.put(str, zzblzVar);
        if (zzblwVar != null) {
            this.zzg.put(str, zzblwVar);
        }
        return this;
    }

    public final zzdor zzg() {
        return new zzdor(this, null);
    }
}
