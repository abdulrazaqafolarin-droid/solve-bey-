package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzaup {
    public int zza;
    public zzauk zzb;
    public zzaty zzc;
    public zzaub zzd;

    public zzaup() {
        this(new zzaub(1));
    }

    private final long zzg() throws zzaum, zzauo {
        int i = ((((~1246322141) & 272302173) | 1841378864) + ((1246322141 & 825937997) | 658822930)) - (-1823634633);
        int i2 = 1600766768 % 649830540;
        int i3 = ((((~680326130) & 1378702392) | 3315809) + ((680326130 & 1913472410) | 739293607)) - 2048099035;
        int i4 = 1743768897 % 152059765;
        int i5 = ((((~973294814) & 1252035530) | 51191353) + ((973294814 & 1755616710) | 889459732)) - 1494176168;
        int i6 = 1861701682 % 1196748250;
        int i7 = ((((~29116548) & 174422021) | 84710160) + ((29116548 & (-1973327347)) | (-1266641286))) - (-1891729929);
        int i8 = 2091729405 % 1207774949;
        int i9 = ((((~80201211) & 1629524354) | 38778411) + ((80201211 & 1977746312) | 382371455)) - 1921480783;
        int i10 = 1050760512 % 184320788;
        int i11 = 0;
        long j = 0;
        while (i11 < (i ^ i2)) {
            try {
                zzaty zzatyVar = this.zzc;
                zzauk zzaukVar = this.zzb;
                int i12 = i;
                int i13 = this.zza;
                int i14 = i2;
                this.zza = i13 + 1;
                byte bZza = zzatyVar.zza(zzaukVar, i13);
                int i15 = i5 ^ i6;
                j |= ((long) ((i3 ^ i4) & bZza)) << i11;
                if (i11 == i15) {
                    if (bZza > 1) {
                        throw new zzaum();
                    }
                    i11 = i15;
                }
                if ((bZza & (i7 ^ i8)) == 0) {
                    return (j >>> 1) ^ (-(1 & j));
                }
                i11 += i9 ^ i10;
                i = i12;
                i2 = i14;
            } catch (IndexOutOfBoundsException e) {
                throw new zzauo(e);
            }
        }
        throw new zzaum();
    }

    private static final void zzh(long j) throws zzaun {
        long[] jArr = {141540322, 456640674, 1141397064, 993500330, 1614820873, 3337980909L, 410218731, 1716462158, 477127367};
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = jArr[5];
        if (j % ((jArr[6] + (((((~j2) & j3) | j4) + ((j2 & j5) | j6)) - j7)) ^ (jArr[7] % 477127367)) != 0) {
            throw new zzaun();
        }
    }

    public final void zza(long j) throws zzaun, zzauo {
        long[] jArr = {2139842053, 728564241, 750932242, 1403848321, 1892818418, 4558981222L, 1919655804, 1856374729, 899334107};
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = jArr[5];
        long j8 = jArr[6];
        long j9 = jArr[7];
        zzh(j);
        long j10 = j / ((j8 + (((((~j2) & j3) | j4) + ((j2 & j5) | j6)) - j7)) ^ (j9 % 899334107));
        if (j10 < 0 || j10 > this.zzb.zza.length) {
            throw new zzauo();
        }
        this.zza = (int) j10;
    }

    public final long zzb() {
        long[] jArr = {491705403, 818579170, 1201981453, 810223590, 1243973916, 3701563257L, 554701476, 1889947178, 1780695788};
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        return ((long) this.zza) * ((jArr[6] + (((((~j) & j2) | j3) + ((j & j4) | j5)) - j6)) ^ (jArr[7] % 1780695788));
    }

    public final long zzc() throws zzauo {
        try {
            zzaty zzatyVar = this.zzc;
            zzauk zzaukVar = this.zzb;
            int i = this.zza;
            this.zza = i + 1;
            return zzatyVar.zza(zzaukVar, i);
        } catch (IndexOutOfBoundsException e) {
            throw new zzauo(e);
        }
    }

    public final int zzd() throws zzauo {
        int i = ((((~413360099) & 1621678468) | 84323740) + ((413360099 & 1621644360) | 385888249)) - 1513564466;
        int i2 = 1609416931 % 1031126087;
        int i3 = ((((~978587665) & 1228171537) | 1025392332) + ((978587665 & 1075859857) | 983056096)) - (-1589113644);
        int i4 = 1723578341 % 672563970;
        int i5 = ((((~1163384280) & 546336857) | 505597090) + ((1163384280 & 546323033) | 358992768)) - 1346988633;
        int i6 = 1124734562 % 530406424;
        int i7 = ((((~217161528) & 116398273) | 202500381) + ((217161528 & 316821712) | 269928733)) - 410012058;
        int i8 = 529302443 % 418646579;
        try {
            zzaty zzatyVar = this.zzc;
            zzauk zzaukVar = this.zzb;
            int i9 = this.zza;
            this.zza = i9 + 1;
            int i10 = i ^ i2;
            int iZza = zzatyVar.zza(zzaukVar, i9) & i10;
            zzaty zzatyVar2 = this.zzc;
            zzauk zzaukVar2 = this.zzb;
            int i11 = this.zza;
            this.zza = i11 + 1;
            int iZza2 = iZza | ((zzatyVar2.zza(zzaukVar2, i11) & i10) << (i3 ^ i4));
            zzaty zzatyVar3 = this.zzc;
            zzauk zzaukVar3 = this.zzb;
            int i12 = this.zza;
            this.zza = i12 + 1;
            int iZza3 = iZza2 | ((i10 & zzatyVar3.zza(zzaukVar3, i12)) << (i5 ^ i6));
            zzaty zzatyVar4 = this.zzc;
            zzauk zzaukVar4 = this.zzb;
            int i13 = this.zza;
            this.zza = i13 + 1;
            return iZza3 | (zzatyVar4.zza(zzaukVar4, i13) << (i7 ^ i8));
        } catch (IndexOutOfBoundsException e) {
            throw new zzauo(e);
        }
    }

    public final long zze() throws zzaum, zzauo {
        return zzg();
    }

    public final zzauk zzf(long j) throws zzaun, zzauo {
        int[] iArr = {1667674495, 1502201381, 1197125461, 478240810, 622476187, -1652496091, 840440151, 1203013321, 774318984};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = i7 + ((((i2 & (~i)) | i3) + ((i & i4) | i5)) - i6);
        zzh(zzb() + j);
        int i10 = this.zza;
        long j2 = i10;
        zzauk zzaukVar = this.zzb;
        long j3 = (j >> ((i8 % 774318984) ^ i9)) + j2;
        if (j3 > zzaukVar.zza.length || j3 < j2) {
            throw new zzauo();
        }
        try {
            int i11 = (int) j3;
            zzauk zzaukVarZzb = this.zzc.zzb(zzaukVar, i10, i11);
            this.zza = i11;
            return zzaukVarZzb;
        } catch (IndexOutOfBoundsException e) {
            throw new AssertionError(zzaui.zza("CEiv6BFfPnitUE+D"), e);
        }
    }

    public zzaup(zzaub zzaubVar) {
        this(zzauk.zzb, 0, new zzatz());
        this.zzd = zzaubVar;
    }

    private zzaup(zzauk zzaukVar, int i, zzaty zzatyVar) {
        this.zzb = zzaukVar;
        this.zza = i;
        this.zzc = zzatyVar;
    }

    public zzaup(zzauk zzaukVar, int i, zzaty zzatyVar, zzaub zzaubVar) {
        this(zzaukVar, i, zzatyVar);
        this.zzd = zzaubVar;
    }
}
