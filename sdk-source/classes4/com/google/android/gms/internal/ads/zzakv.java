package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzakv {
    public final zzalc zza;
    public final zzalf zzb;
    public final zzagh zzc;

    @Nullable
    public final zzagi zzd;
    public int zze;

    @Nullable
    public zzv zzf;

    public zzakv(zzalc zzalcVar, zzalf zzalfVar, zzagh zzaghVar) {
        this.zza = zzalcVar;
        this.zzb = zzalfVar;
        this.zzc = zzaghVar;
        this.zzd = "audio/true-hd".equals(zzalcVar.zzg.zzo) ? new zzagi() : null;
    }
}
