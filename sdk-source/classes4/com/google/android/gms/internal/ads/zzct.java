package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzct {
    private final int zza;
    private final int zzb;
    private final float zzc;
    private final float zzd;
    private final float zze;
    private final int zzf;
    private final int zzg;
    private final int zzh;
    private final zzcr zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private double zzq;

    public zzct(int i, int i2, float f, float f2, int i3, boolean z) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = f;
        this.zzd = f2;
        this.zze = i / i3;
        this.zzf = i / 400;
        int i4 = i / 65;
        this.zzg = i4;
        this.zzh = i4 + i4;
        this.zzi = z ? new zzcq(this) : new zzcs(this);
    }

    private final void zzo(int i, int i2) {
        zzcr zzcrVar = this.zzi;
        zzcrVar.zzk(i2);
        Object objZzr = zzcrVar.zzr();
        Object objZzq = zzcrVar.zzq();
        int i3 = this.zzk;
        int i4 = this.zzb;
        System.arraycopy(objZzr, i * i4, objZzq, i3 * i4, i2 * i4);
        this.zzk += i2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code duplicated, block: B:39:0x009b  */
    private final void zzp() {
        zzcr zzcrVar;
        int i;
        int i2;
        int iZze;
        int iZze2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        int i8;
        int i9;
        int i10;
        long j;
        long j2;
        float f2 = this.zzc;
        float f3 = this.zzd;
        double d = f2 / f3;
        int i11 = this.zzk;
        int i12 = 0;
        int i13 = 1;
        if (d > 1.0000100135803223d || d < 0.9999899864196777d) {
            int i14 = this.zzj;
            int i15 = this.zzh;
            if (i14 >= i15) {
                int i16 = 0;
                while (true) {
                    int i17 = this.zzo;
                    if (i17 > 0) {
                        int iMin = Math.min(i15, i17);
                        zzo(i16, iMin);
                        this.zzo -= iMin;
                        i16 += iMin;
                        d = d;
                        i11 = i11;
                    } else {
                        int i18 = this.zza;
                        int i19 = i18 > 4000 ? i18 / 4000 : i13;
                        int i20 = this.zzb;
                        if (i20 != i13) {
                            zzcrVar = this.zzi;
                            zzcrVar.zzd(i16, i19);
                            i = this.zzf;
                            i2 = this.zzg;
                            iZze = zzcrVar.zze(i12, i / i19, i2 / i19);
                            if (i19 != i13) {
                                int i21 = iZze * i19;
                                int i22 = i19 * 4;
                                i4 = i21 - i22;
                                if (i4 >= i) {
                                    i = i4;
                                }
                                i5 = i21 + i22;
                                if (i5 <= i2) {
                                    i2 = i5;
                                }
                                if (i20 == i13) {
                                    iZze2 = zzcrVar.zzf(i16, i, i2);
                                } else {
                                    zzcrVar.zzd(i16, i13);
                                    iZze2 = zzcrVar.zze(i12, i, i2);
                                }
                            } else {
                                iZze2 = iZze;
                            }
                            i3 = i20;
                        } else if (i19 == i13) {
                            iZze2 = this.zzi.zzf(i16, this.zzf, this.zzg);
                            i3 = i13;
                        } else {
                            i20 = i13;
                            zzcrVar = this.zzi;
                            zzcrVar.zzd(i16, i19);
                            i = this.zzf;
                            i2 = this.zzg;
                            iZze = zzcrVar.zze(i12, i / i19, i2 / i19);
                            if (i19 != i13) {
                                int i23 = iZze * i19;
                                int i24 = i19 * 4;
                                i4 = i23 - i24;
                                if (i4 >= i) {
                                    i = i4;
                                }
                                i5 = i23 + i24;
                                if (i5 <= i2) {
                                    i2 = i5;
                                }
                                if (i20 == i13) {
                                    iZze2 = zzcrVar.zzf(i16, i, i2);
                                } else {
                                    zzcrVar.zzd(i16, i13);
                                    iZze2 = zzcrVar.zze(i12, i, i2);
                                }
                            } else {
                                iZze2 = iZze;
                            }
                            i3 = i20;
                        }
                        zzcr zzcrVar2 = this.zzi;
                        int i25 = zzcrVar2.zzc() ? this.zzp : iZze2;
                        int i26 = i16 + i25;
                        zzcrVar2.zzi();
                        this.zzp = iZze2;
                        double d2 = i25;
                        if (d > 1.0d) {
                            double d3 = d - 1.0d;
                            if (d >= 2.0d) {
                                double d4 = (d2 / d3) + this.zzq;
                                int iRound = (int) Math.round(d4);
                                this.zzq = d4 - ((double) iRound);
                                i7 = iRound;
                            } else {
                                double d5 = ((d2 * (2.0d - d)) / d3) + this.zzq;
                                int iRound2 = (int) Math.round(d5);
                                this.zzo = iRound2;
                                this.zzq = d5 - ((double) iRound2);
                                i7 = i25;
                            }
                            zzcrVar2.zzk(i7);
                            zzcrVar2.zzh(i7, i3, this.zzk, i16, i26);
                            this.zzk += i7;
                            i16 += i25 + i7;
                            d = d;
                        } else {
                            int i27 = i25;
                            double d6 = 1.0d - d;
                            if (d < 0.5d) {
                                double d7 = ((d2 * d) / d6) + this.zzq;
                                int iRound3 = (int) Math.round(d7);
                                this.zzq = d7 - ((double) iRound3);
                                i6 = iRound3;
                            } else {
                                double d8 = ((d2 * ((d + d) - 1.0d)) / d6) + this.zzq;
                                int iRound4 = (int) Math.round(d8);
                                this.zzo = iRound4;
                                this.zzq = d8 - ((double) iRound4);
                                i6 = i27;
                            }
                            int i28 = i27 + i6;
                            zzcrVar2.zzk(i28);
                            System.arraycopy(zzcrVar2.zzr(), i16 * i3, zzcrVar2.zzq(), this.zzk * i3, i27 * i3);
                            zzcrVar2.zzh(i6, i3, this.zzk + i27, i26, i16);
                            this.zzk += i28;
                            i16 += i6;
                        }
                    }
                    if (i16 + i15 > i14) {
                        break;
                    }
                    i11 = i11;
                    d = d;
                    i12 = 0;
                    i13 = 1;
                }
                int i29 = this.zzj - i16;
                zzcr zzcrVar3 = this.zzi;
                int i30 = this.zzb;
                System.arraycopy(zzcrVar3.zzr(), i16 * i30, zzcrVar3.zzr(), 0, i30 * i29);
                this.zzj = i29;
            }
            f = this.zze * f3;
            if (f != 1.0f || this.zzk == (i8 = i11)) {
            }
            int i31 = this.zza;
            float f4 = i31 / f;
            long j3 = i31;
            long j4 = (long) f4;
            while (j4 != 0 && j3 != 0 && j4 % 2 == 0 && j3 % 2 == 0) {
                j4 /= 2;
                j3 /= 2;
            }
            int i32 = this.zzk - i8;
            zzcr zzcrVar4 = this.zzi;
            zzcrVar4.zzl(i32);
            int i33 = this.zzb;
            System.arraycopy(zzcrVar4.zzq(), i8 * i33, zzcrVar4.zzp(), this.zzl * i33, i32 * i33);
            this.zzk = i8;
            this.zzl += i32;
            int i34 = 0;
            while (true) {
                i9 = this.zzl - 1;
                if (i34 >= i9) {
                    break;
                }
                while (true) {
                    i10 = this.zzm + 1;
                    j = i10;
                    long j5 = j * j4;
                    j2 = this.zzn;
                    if (j5 <= j2 * j3) {
                        break;
                    }
                    zzcrVar4.zzk(1);
                    zzcrVar4.zzb(i34, j3, j4);
                    this.zzn++;
                    this.zzk++;
                }
                this.zzm = i10;
                if (j == j3) {
                    this.zzm = 0;
                    zzgrc.zzi(j2 == j4);
                    this.zzn = 0;
                }
                i34++;
            }
            if (i9 != 0) {
                System.arraycopy(zzcrVar4.zzp(), i9 * i33, zzcrVar4.zzp(), 0, (this.zzl - i9) * i33);
                this.zzl -= i9;
                return;
            }
            return;
        }
        zzo(0, this.zzj);
        this.zzj = 0;
        i11 = i11;
        f = this.zze * f3;
        if (f != 1.0f) {
        }
    }

    public final int zza() {
        return this.zzj * this.zzb * this.zzi.zza();
    }

    public final void zzb(ByteBuffer byteBuffer) {
        zzcr zzcrVar = this.zzi;
        int iRemaining = byteBuffer.remaining();
        int iZza = iRemaining / (this.zzb * zzcrVar.zza());
        zzcrVar.zzj(iZza);
        zzcrVar.zzn(byteBuffer, iRemaining);
        this.zzj += iZza;
        zzp();
    }

    public final void zzc(ByteBuffer byteBuffer) {
        zzgrc.zzi(this.zzk >= 0);
        int i = this.zzb;
        int iRemaining = byteBuffer.remaining();
        zzcr zzcrVar = this.zzi;
        int iMin = Math.min(iRemaining / (zzcrVar.zza() * i), this.zzk);
        zzcrVar.zzo(byteBuffer, iMin);
        this.zzk -= iMin;
        System.arraycopy(zzcrVar.zzq(), iMin * i, zzcrVar.zzq(), 0, this.zzk * i);
    }

    public final void zzd() {
        int i = this.zzj;
        int i2 = this.zzo;
        int i3 = this.zzk;
        float f = this.zzc;
        float f2 = this.zzd;
        int i4 = i3 + ((int) ((((((((double) (i - i2)) / ((double) (f / f2))) + ((double) i2)) + this.zzq) + ((double) this.zzl)) / ((double) (this.zze * f2))) + 0.5d));
        this.zzq = 0.0d;
        int i5 = this.zzh;
        int i6 = i5 + i5;
        zzcr zzcrVar = this.zzi;
        zzcrVar.zzj(i + i6);
        zzcrVar.zzm(i * this.zzb, i6);
        this.zzj += i6;
        zzp();
        if (this.zzk > i4) {
            this.zzk = Math.max(i4, 0);
        }
        this.zzj = 0;
        this.zzo = 0;
        this.zzl = 0;
    }

    public final void zze() {
        this.zzj = 0;
        this.zzk = 0;
        this.zzl = 0;
        this.zzm = 0;
        this.zzn = 0;
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = 0.0d;
        this.zzi.zzg();
    }

    public final int zzf() {
        zzgrc.zzi(this.zzk >= 0);
        return this.zzk * this.zzb * this.zzi.zza();
    }

    public final /* synthetic */ int zzg() {
        return this.zzb;
    }

    public final /* synthetic */ int zzh() {
        return this.zzh;
    }

    public final /* synthetic */ int zzi() {
        return this.zzj;
    }

    public final /* synthetic */ int zzj() {
        return this.zzk;
    }

    public final /* synthetic */ int zzk() {
        return this.zzl;
    }

    public final /* synthetic */ int zzl() {
        return this.zzm;
    }

    public final /* synthetic */ int zzm() {
        return this.zzn;
    }

    public final /* synthetic */ int zzn() {
        return this.zzp;
    }
}
