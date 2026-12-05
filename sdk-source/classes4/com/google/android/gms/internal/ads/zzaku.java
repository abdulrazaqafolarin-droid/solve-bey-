package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzaku implements zzafy {
    private final long zza;
    private final zzakv[] zzb;
    private final int zzc;

    public zzaku(long j, zzakv[] zzakvVarArr, int i) {
        this.zza = j;
        this.zzb = zzakvVarArr;
        this.zzc = i;
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    public final long zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    public final boolean zzb() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077 A[PHI: r10
  0x0077: PHI (r10v2 long) = (r10v1 long), (r10v4 long) binds: [B:23:0x0060, B:25:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    @Override // com.google.android.gms.internal.ads.zzafy
    public final zzafw zzc(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        long jZzh;
        long jZzh2;
        zzalf zzalfVar;
        int iZzb;
        zzakv[] zzakvVarArr = this.zzb;
        if (zzakvVarArr.length == 0) {
            zzafz zzafzVar = zzafz.zza;
            return new zzafw(zzafzVar, zzafzVar);
        }
        int i2 = this.zzc;
        long j6 = -9223372036854775807L;
        if (i2 != -1) {
            zzalf zzalfVar2 = zzakvVarArr[i2].zzb;
            int iZzl = zzakw.zzl(zzalfVar2, j);
            if (iZzl == -1) {
                zzafz zzafzVar2 = zzafz.zza;
                return new zzafw(zzafzVar2, zzafzVar2);
            }
            long[] jArr = zzalfVar2.zzf;
            j3 = jArr[iZzl];
            long[] jArr2 = zzalfVar2.zzc;
            j2 = jArr2[iZzl];
            if (j3 < j && iZzl < zzalfVar2.zzb - 1 && (iZzb = zzalfVar2.zzb(j)) != -1 && iZzb != iZzl) {
                j4 = jArr[iZzb];
                j5 = jArr2[iZzb];
            }
            i = 0;
            jZzh = j2;
            jZzh2 = j5;
            while (i < zzakvVarArr.length) {
                if (i != i2) {
                    zzalfVar = zzakvVarArr[i].zzb;
                    jZzh = zzakw.zzh(zzalfVar, j3, jZzh);
                    if (j4 != j6) {
                        jZzh2 = zzakw.zzh(zzalfVar, j4, jZzh2);
                    }
                }
                i++;
                j6 = -9223372036854775807L;
            }
            long j7 = jZzh2;
            zzafz zzafzVar3 = new zzafz(j3, jZzh);
            return j4 == -9223372036854775807L ? new zzafw(zzafzVar3, zzafzVar3) : new zzafw(zzafzVar3, new zzafz(j4, j7));
        }
        j2 = Long.MAX_VALUE;
        j3 = j;
        j4 = -9223372036854775807L;
        j5 = -1;
        i = 0;
        jZzh = j2;
        jZzh2 = j5;
        while (i < zzakvVarArr.length) {
            if (i != i2) {
                zzalfVar = zzakvVarArr[i].zzb;
                jZzh = zzakw.zzh(zzalfVar, j3, jZzh);
                if (j4 != j6) {
                    jZzh2 = zzakw.zzh(zzalfVar, j4, jZzh2);
                }
            }
            i++;
            j6 = -9223372036854775807L;
        }
        long j8 = jZzh2;
        zzafz zzafzVar4 = new zzafz(j3, jZzh);
        if (j4 == -9223372036854775807L) {
        }
    }
}
