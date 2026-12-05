package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzaqo implements zzafy {
    private final zzaql zza;
    private final int zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;

    public zzaqo(zzaql zzaqlVar, int i, long j, long j2) {
        this.zza = zzaqlVar;
        this.zzb = i;
        this.zzc = j;
        long j3 = (j2 - j) / ((long) zzaqlVar.zzd);
        this.zzd = j3;
        this.zze = zzd(j3);
    }

    private final long zzd(long j) {
        return zzfj.zzt(j * ((long) this.zzb), 1000000L, this.zza.zzc, RoundingMode.DOWN);
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    public final long zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    public final zzafw zzc(long j) {
        long j2 = this.zzb;
        zzaql zzaqlVar = this.zza;
        long j3 = (((long) zzaqlVar.zzc) * j) / (j2 * 1000000);
        String str = zzfj.zza;
        long j4 = this.zzd - 1;
        long jMax = Math.max(0L, Math.min(j3, j4));
        long j5 = zzaqlVar.zzd;
        long jZzd = zzd(jMax);
        long j6 = this.zzc;
        zzafz zzafzVar = new zzafz(jZzd, (jMax * j5) + j6);
        if (jZzd >= j || jMax == j4) {
            return new zzafw(zzafzVar, zzafzVar);
        }
        long j7 = jMax + 1;
        return new zzafw(zzafzVar, new zzafz(zzd(j7), j6 + (j5 * j7)));
    }
}
