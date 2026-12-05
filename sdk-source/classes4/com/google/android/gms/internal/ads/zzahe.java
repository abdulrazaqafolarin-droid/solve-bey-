package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzahe extends zzaeg {
    public zzahe(final zzafh zzafhVar, int i, long j, long j2) {
        long j3;
        Objects.requireNonNull(zzafhVar);
        zzaed zzaedVar = new zzaed() { // from class: com.google.android.gms.internal.ads.zzahc
            @Override // com.google.android.gms.internal.ads.zzaed
            public final /* synthetic */ long zza(long j4) {
                return zzafhVar.zzb(j4);
            }
        };
        zzahd zzahdVar = new zzahd(zzafhVar, i, null);
        long jZza = zzafhVar.zza();
        long j4 = zzafhVar.zzj;
        int i2 = zzafhVar.zzd;
        if (i2 > 0) {
            j3 = ((((long) i2) + ((long) zzafhVar.zzc)) / 2) + 1;
        } else {
            int i3 = zzafhVar.zza;
            long j5 = 4096;
            if (i3 == zzafhVar.zzb && i3 > 0) {
                j5 = i3;
            }
            j3 = (((j5 * ((long) zzafhVar.zzg)) * ((long) zzafhVar.zzh)) / 8) + 64;
        }
        super(zzaedVar, zzahdVar, jZza, 0L, j4, j, j2, j3, Math.max(6, zzafhVar.zzc));
    }
}
