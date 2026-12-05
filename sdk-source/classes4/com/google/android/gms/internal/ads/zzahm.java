package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
abstract class zzahm {
    protected final zzagh zza;

    public zzahm(zzagh zzaghVar) {
        this.zza = zzaghVar;
    }

    public abstract boolean zza(zzer zzerVar) throws zzat;

    public abstract boolean zzb(zzer zzerVar, long j) throws zzat;

    public final boolean zzf(zzer zzerVar, long j) throws zzat {
        return zza(zzerVar) && zzb(zzerVar, j);
    }
}
