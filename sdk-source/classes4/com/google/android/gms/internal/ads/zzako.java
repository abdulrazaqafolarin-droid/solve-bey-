package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzako implements zzaeu {
    private static final byte[] zza;
    private static final zzv zzb;
    private long zzA;
    private long zzB;

    @Nullable
    private zzakn zzC;
    private int zzD;
    private int zzE;
    private int zzF;
    private boolean zzG;
    private boolean zzH;
    private zzaex zzI;
    private zzagh[] zzJ;
    private zzagh[] zzK;
    private boolean zzL;
    private long zzM;
    private final zzamd zzc;
    private final int zzd;
    private final List zze;
    private final SparseArray zzf;
    private final zzer zzg;
    private final zzer zzh;
    private final zzer zzi;
    private final byte[] zzj;
    private final zzer zzk;
    private final zzahz zzl;
    private final zzer zzm;
    private final ArrayDeque zzn;
    private final ArrayDeque zzo;
    private final zzgq zzp;
    private final zzaej zzq;
    private zzguf zzr;
    private int zzs;
    private int zzt;
    private long zzu;
    private int zzv;

    @Nullable
    private zzer zzw;
    private long zzx;
    private int zzy;
    private long zzz;

    static {
        int i = zzakk.zza;
        zza = new byte[]{-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
        zzt zztVar = new zzt();
        zztVar.zzm("application/x-emsg");
        zzb = zztVar.zzM();
    }

    @Deprecated
    public zzako() {
        this(zzamd.zza, 32, null, null, zzguf.zzi(), null);
    }

    private final void zzi() {
        this.zzs = 0;
        this.zzv = 0;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:145:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:148:0x0402  */
    /* JADX WARN: Code duplicated, block: B:151:0x0413 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x0415  */
    /* JADX WARN: Code duplicated, block: B:153:0x041e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0427  */
    /* JADX WARN: Code duplicated, block: B:157:0x0430  */
    /* JADX WARN: Code duplicated, block: B:160:0x0439  */
    /* JADX WARN: Code duplicated, block: B:161:0x0440  */
    /* JADX WARN: Code duplicated, block: B:162:0x0442 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x0444  */
    /* JADX WARN: Code duplicated, block: B:164:0x0448  */
    /* JADX WARN: Code duplicated, block: B:165:0x0449 A[PHI: r13
  0x0449: PHI (r13v29 int) = (r13v27 int), (r13v30 int) binds: [B:161:0x0440, B:164:0x0448] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:167:0x044d  */
    /* JADX WARN: Code duplicated, block: B:168:0x045a  */
    /* JADX WARN: Code duplicated, block: B:171:0x0476  */
    /* JADX WARN: Code duplicated, block: B:172:0x0486  */
    /* JADX WARN: Code duplicated, block: B:175:0x0498 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x049a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x049c  */
    /* JADX WARN: Code duplicated, block: B:178:0x049f  */
    /* JADX WARN: Code duplicated, block: B:179:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:81:0x025e  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void zzj(long j) throws zzat {
        int i;
        zzfu zzfuVar;
        int i2;
        zzap zzapVar;
        int i3;
        int i4;
        int i5;
        SparseArray sparseArray;
        int i6;
        byte[] bArr;
        int i7;
        int i8;
        zzfu zzfuVar2;
        int i9;
        byte[] bArr2;
        byte[] bArr3;
        int i10;
        boolean z;
        int i11;
        int i12;
        byte[] bArr4;
        zzakn zzaknVar;
        int i13;
        int i14;
        zzakn zzaknVar2;
        long j2;
        int[] iArr;
        long[] jArr;
        boolean[] zArr;
        boolean z2;
        int i15;
        boolean z3;
        long j3;
        long j4;
        int iZzB;
        int iZzB2;
        int iZzB3;
        int iZzB4;
        long jZzt;
        zzakn zzaknVar3;
        boolean z4;
        long[] jArr2;
        int i16;
        final zzako zzakoVar = this;
        loop0: while (true) {
            int i17 = 0;
            int i18 = 8;
            while (true) {
                i = 1;
                while (true) {
                    ArrayDeque arrayDeque = zzakoVar.zzn;
                    if (arrayDeque.isEmpty() || ((zzfu) arrayDeque.peek()).zza != j) {
                        break loop0;
                    }
                    zzfuVar = (zzfu) arrayDeque.pop();
                    int i19 = zzfuVar.zzd;
                    i2 = 12;
                    if (i19 == 1836019574) {
                        break;
                    }
                    if (i19 == 1836019558) {
                        SparseArray sparseArray2 = zzakoVar.zzf;
                        int i20 = zzakoVar.zzd;
                        byte[] bArr5 = zzakoVar.zzj;
                        List list = zzfuVar.zzc;
                        int size = list.size();
                        int i21 = 0;
                        while (i21 < size) {
                            zzfu zzfuVar3 = (zzfu) list.get(i21);
                            if (zzfuVar3.zzd == 1953653094) {
                                zzfv zzfvVarZzc = zzfuVar3.zzc(1952868452);
                                zzfvVarZzc.getClass();
                                zzer zzerVar = zzfvVarZzc.zza;
                                zzerVar.zzh(8);
                                int iZzB5 = zzerVar.zzB();
                                int i22 = zzakh.zza;
                                zzakn zzaknVar4 = (zzakn) sparseArray2.get(zzerVar.zzB());
                                if (zzaknVar4 == null) {
                                    zzaknVar4 = null;
                                } else {
                                    if ((iZzB5 & 1) != 0) {
                                        long jZzJ = zzerVar.zzJ();
                                        zzale zzaleVar = zzaknVar4.zzb;
                                        zzaleVar.zzb = jZzJ;
                                        zzaleVar.zzc = jZzJ;
                                    }
                                    zzaki zzakiVar = zzaknVar4.zze;
                                    zzaknVar4.zzb.zza = new zzaki((iZzB5 & 2) != 0 ? zzerVar.zzB() - 1 : zzakiVar.zza, (iZzB5 & 8) != 0 ? zzerVar.zzB() : zzakiVar.zzb, (iZzB5 & 16) != 0 ? zzerVar.zzB() : zzakiVar.zzc, (iZzB5 & 32) != 0 ? zzerVar.zzB() : zzakiVar.zzd);
                                }
                                if (zzaknVar4 == null) {
                                    sparseArray = sparseArray2;
                                    i6 = i20;
                                    bArr = bArr5;
                                    i7 = size;
                                    i8 = i21;
                                    zzfuVar2 = zzfuVar;
                                } else {
                                    zzale zzaleVar2 = zzaknVar4.zzb;
                                    long j5 = zzaleVar2.zzp;
                                    boolean z5 = zzaleVar2.zzq;
                                    zzaknVar4.zzc();
                                    zzaknVar4.zzl(true);
                                    zzfv zzfvVarZzc2 = zzfuVar3.zzc(1952867444);
                                    if (zzfvVarZzc2 == null || (i20 & 2) != 0) {
                                        zzaleVar2.zzp = j5;
                                        zzaleVar2.zzq = z5;
                                    } else {
                                        zzer zzerVar2 = zzfvVarZzc2.zza;
                                        zzerVar2.zzh(8);
                                        zzaleVar2.zzp = zzakh.zza(zzerVar2.zzB()) == 1 ? zzerVar2.zzJ() : zzerVar2.zzz();
                                        zzaleVar2.zzq = true;
                                    }
                                    List list2 = zzfuVar3.zzb;
                                    int size2 = list2.size();
                                    int i23 = 0;
                                    int i24 = 0;
                                    int i25 = 0;
                                    while (true) {
                                        i9 = 1953658222;
                                        if (i23 >= size2) {
                                            break;
                                        }
                                        int i26 = size;
                                        zzfv zzfvVar = (zzfv) list2.get(i23);
                                        if (zzfvVar.zzd == 1953658222) {
                                            zzer zzerVar3 = zzfvVar.zza;
                                            zzerVar3.zzh(12);
                                            int iZzH = zzerVar3.zzH();
                                            if (iZzH > 0) {
                                                i25 += iZzH;
                                                i16 = 1;
                                                i24++;
                                            } else {
                                                i16 = 1;
                                            }
                                        } else {
                                            i16 = 1;
                                        }
                                        i23 += i16;
                                        size = i26;
                                    }
                                    i7 = size;
                                    zzaknVar4.zzh = 0;
                                    zzaknVar4.zzg = 0;
                                    zzaknVar4.zzf = 0;
                                    zzaleVar2.zzd = i24;
                                    zzaleVar2.zze = i25;
                                    if (zzaleVar2.zzg.length < i24) {
                                        zzaleVar2.zzf = new long[i24];
                                        zzaleVar2.zzg = new int[i24];
                                    }
                                    if (zzaleVar2.zzh.length < i25) {
                                        int i27 = (i25 * 125) / 100;
                                        zzaleVar2.zzh = new int[i27];
                                        zzaleVar2.zzi = new long[i27];
                                        zzaleVar2.zzj = new boolean[i27];
                                        zzaleVar2.zzl = new boolean[i27];
                                    }
                                    int i28 = 0;
                                    int i29 = 0;
                                    int i30 = 0;
                                    while (i28 < size2) {
                                        zzfv zzfvVar2 = (zzfv) list2.get(i28);
                                        if (zzfvVar2.zzd == i9) {
                                            int i31 = i29 + 1;
                                            zzer zzerVar4 = zzfvVar2.zza;
                                            zzerVar4.zzh(8);
                                            int iZzB6 = zzerVar4.zzB();
                                            zzalc zzalcVar = zzaknVar4.zzd.zza;
                                            zzaki zzakiVar2 = zzaleVar2.zza;
                                            String str = zzfj.zza;
                                            zzaleVar2.zzg[i29] = zzerVar4.zzH();
                                            long[] jArr3 = zzaleVar2.zzf;
                                            long j6 = zzaleVar2.zzb;
                                            jArr3[i29] = j6;
                                            if ((iZzB6 & 1) != 0) {
                                                jArr3[i29] = j6 + ((long) zzerVar4.zzB());
                                            }
                                            boolean z6 = (iZzB6 & 4) != 0;
                                            int i32 = zzakiVar2.zzd;
                                            int iZzB7 = z6 ? zzerVar4.zzB() : i32;
                                            int i33 = iZzB6 & UserVerificationMethods.USER_VERIFY_HANDPRINT;
                                            int i34 = iZzB6 & 512;
                                            int i35 = iZzB6 & UserVerificationMethods.USER_VERIFY_ALL;
                                            int i36 = iZzB6 & 2048;
                                            int i37 = iZzB7;
                                            long[] jArr4 = zzalcVar.zzi;
                                            if (jArr4 != null) {
                                                bArr4 = bArr5;
                                                i11 = i28;
                                                if (jArr4.length == 1 && (jArr2 = zzalcVar.zzj) != null) {
                                                    long j7 = jArr4[0];
                                                    if (j7 == 0) {
                                                        i13 = i35;
                                                        i14 = i34;
                                                        zzaknVar2 = zzaknVar4;
                                                    } else {
                                                        i13 = i35;
                                                        long j8 = zzalcVar.zzd;
                                                        RoundingMode roundingMode = RoundingMode.DOWN;
                                                        long jZzt2 = zzfj.zzt(j7, 1000000L, j8, roundingMode);
                                                        i14 = i34;
                                                        zzaknVar2 = zzaknVar4;
                                                        if (jZzt2 + zzfj.zzt(jArr2[0], 1000000L, zzalcVar.zzc, roundingMode) < zzalcVar.zze) {
                                                        }
                                                        iArr = zzaleVar2.zzh;
                                                        jArr = zzaleVar2.zzi;
                                                        zArr = zzaleVar2.zzj;
                                                        if (zzalcVar.zzb == 2 || (i20 & 1) == 0) {
                                                            z2 = false;
                                                        } else {
                                                            z2 = true;
                                                        }
                                                        i15 = zzaleVar2.zzg[i29] + i30;
                                                        z3 = z2;
                                                        j3 = zzalcVar.zzc;
                                                        j4 = zzaleVar2.zzp;
                                                        while (i30 < i15) {
                                                            if (i33 != 0) {
                                                                iZzB = zzerVar4.zzB();
                                                            } else {
                                                                iZzB = zzakiVar2.zzb;
                                                            }
                                                            zzk(iZzB);
                                                            if (i14 != 0) {
                                                                iZzB2 = zzerVar4.zzB();
                                                            } else {
                                                                iZzB2 = zzakiVar2.zzc;
                                                            }
                                                            zzk(iZzB2);
                                                            if (i13 != 0) {
                                                                iZzB3 = zzerVar4.zzB();
                                                            } else if (i30 != 0) {
                                                                iZzB3 = i32;
                                                            } else if (z6) {
                                                                iZzB3 = i37;
                                                                i30 = 0;
                                                            } else {
                                                                i30 = 0;
                                                                iZzB3 = i32;
                                                            }
                                                            if (i36 != 0) {
                                                                iZzB4 = zzerVar4.zzB();
                                                            } else {
                                                                iZzB4 = 0;
                                                            }
                                                            jZzt = zzfj.zzt((((long) iZzB4) + j4) - j2, 1000000L, j3, RoundingMode.DOWN);
                                                            jArr[i30] = jZzt;
                                                            if (zzaleVar2.zzq) {
                                                                zzaknVar3 = zzaknVar2;
                                                            } else {
                                                                zzaknVar3 = zzaknVar2;
                                                                jArr[i30] = jZzt + zzaknVar3.zzd.zzi;
                                                            }
                                                            iArr[i30] = iZzB2;
                                                            if (((iZzB3 >> 16) & 1) != 0) {
                                                                z4 = false;
                                                            } else if (z3) {
                                                                z4 = true;
                                                            } else if (i30 == 0) {
                                                                z4 = true;
                                                                i30 = 0;
                                                            } else {
                                                                z4 = false;
                                                            }
                                                            zArr[i30] = z4;
                                                            j4 += (long) iZzB;
                                                            i30++;
                                                            i13 = i13;
                                                            i33 = i33;
                                                            j3 = j3;
                                                            i20 = i20;
                                                            i15 = i15;
                                                            zzerVar4 = zzerVar4;
                                                            i36 = i36;
                                                            zzaknVar2 = zzaknVar3;
                                                            z6 = z6;
                                                        }
                                                        i12 = i20;
                                                        int i38 = i15;
                                                        zzaknVar = zzaknVar2;
                                                        zzaleVar2.zzp = j4;
                                                        i29 = i31;
                                                        i30 = i38;
                                                    }
                                                    j2 = jArr2[0];
                                                    iArr = zzaleVar2.zzh;
                                                    jArr = zzaleVar2.zzi;
                                                    zArr = zzaleVar2.zzj;
                                                    if (zzalcVar.zzb == 2) {
                                                        z2 = false;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    i15 = zzaleVar2.zzg[i29] + i30;
                                                    z3 = z2;
                                                    j3 = zzalcVar.zzc;
                                                    j4 = zzaleVar2.zzp;
                                                    while (i30 < i15) {
                                                        if (i33 != 0) {
                                                            iZzB = zzerVar4.zzB();
                                                        } else {
                                                            iZzB = zzakiVar2.zzb;
                                                        }
                                                        zzk(iZzB);
                                                        if (i14 != 0) {
                                                            iZzB2 = zzerVar4.zzB();
                                                        } else {
                                                            iZzB2 = zzakiVar2.zzc;
                                                        }
                                                        zzk(iZzB2);
                                                        if (i13 != 0) {
                                                            iZzB3 = zzerVar4.zzB();
                                                        } else if (i30 != 0) {
                                                            iZzB3 = i32;
                                                        } else if (z6) {
                                                            iZzB3 = i37;
                                                            i30 = 0;
                                                        } else {
                                                            i30 = 0;
                                                            iZzB3 = i32;
                                                        }
                                                        if (i36 != 0) {
                                                            iZzB4 = zzerVar4.zzB();
                                                        } else {
                                                            iZzB4 = 0;
                                                        }
                                                        jZzt = zzfj.zzt((((long) iZzB4) + j4) - j2, 1000000L, j3, RoundingMode.DOWN);
                                                        jArr[i30] = jZzt;
                                                        if (zzaleVar2.zzq) {
                                                            zzaknVar3 = zzaknVar2;
                                                            jArr[i30] = jZzt + zzaknVar3.zzd.zzi;
                                                        } else {
                                                            zzaknVar3 = zzaknVar2;
                                                        }
                                                        iArr[i30] = iZzB2;
                                                        if (((iZzB3 >> 16) & 1) != 0) {
                                                            z4 = false;
                                                        } else if (z3) {
                                                            z4 = true;
                                                        } else if (i30 == 0) {
                                                            z4 = true;
                                                            i30 = 0;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                        zArr[i30] = z4;
                                                        j4 += (long) iZzB;
                                                        i30++;
                                                        i13 = i13;
                                                        i33 = i33;
                                                        j3 = j3;
                                                        i20 = i20;
                                                        i15 = i15;
                                                        zzerVar4 = zzerVar4;
                                                        i36 = i36;
                                                        zzaknVar2 = zzaknVar3;
                                                        z6 = z6;
                                                    }
                                                    i12 = i20;
                                                    int i39 = i15;
                                                    zzaknVar = zzaknVar2;
                                                    zzaleVar2.zzp = j4;
                                                    i29 = i31;
                                                    i30 = i39;
                                                }
                                                j2 = 0;
                                                iArr = zzaleVar2.zzh;
                                                jArr = zzaleVar2.zzi;
                                                zArr = zzaleVar2.zzj;
                                                if (zzalcVar.zzb == 2) {
                                                    z2 = false;
                                                } else {
                                                    z2 = false;
                                                }
                                                i15 = zzaleVar2.zzg[i29] + i30;
                                                z3 = z2;
                                                j3 = zzalcVar.zzc;
                                                j4 = zzaleVar2.zzp;
                                                while (i30 < i15) {
                                                    if (i33 != 0) {
                                                        iZzB = zzerVar4.zzB();
                                                    } else {
                                                        iZzB = zzakiVar2.zzb;
                                                    }
                                                    zzk(iZzB);
                                                    if (i14 != 0) {
                                                        iZzB2 = zzerVar4.zzB();
                                                    } else {
                                                        iZzB2 = zzakiVar2.zzc;
                                                    }
                                                    zzk(iZzB2);
                                                    if (i13 != 0) {
                                                        iZzB3 = zzerVar4.zzB();
                                                    } else if (i30 != 0) {
                                                        iZzB3 = i32;
                                                    } else if (z6) {
                                                        iZzB3 = i37;
                                                        i30 = 0;
                                                    } else {
                                                        i30 = 0;
                                                        iZzB3 = i32;
                                                    }
                                                    if (i36 != 0) {
                                                        iZzB4 = zzerVar4.zzB();
                                                    } else {
                                                        iZzB4 = 0;
                                                    }
                                                    jZzt = zzfj.zzt((((long) iZzB4) + j4) - j2, 1000000L, j3, RoundingMode.DOWN);
                                                    jArr[i30] = jZzt;
                                                    if (zzaleVar2.zzq) {
                                                        zzaknVar3 = zzaknVar2;
                                                        jArr[i30] = jZzt + zzaknVar3.zzd.zzi;
                                                    } else {
                                                        zzaknVar3 = zzaknVar2;
                                                    }
                                                    iArr[i30] = iZzB2;
                                                    if (((iZzB3 >> 16) & 1) != 0) {
                                                        z4 = false;
                                                    } else if (z3) {
                                                        z4 = true;
                                                    } else if (i30 == 0) {
                                                        z4 = true;
                                                        i30 = 0;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    zArr[i30] = z4;
                                                    j4 += (long) iZzB;
                                                    i30++;
                                                    i13 = i13;
                                                    i33 = i33;
                                                    j3 = j3;
                                                    i20 = i20;
                                                    i15 = i15;
                                                    zzerVar4 = zzerVar4;
                                                    i36 = i36;
                                                    zzaknVar2 = zzaknVar3;
                                                    z6 = z6;
                                                }
                                                i12 = i20;
                                                int i310 = i15;
                                                zzaknVar = zzaknVar2;
                                                zzaleVar2.zzp = j4;
                                                i29 = i31;
                                                i30 = i310;
                                            } else {
                                                i11 = i28;
                                                bArr4 = bArr5;
                                            }
                                            i13 = i35;
                                            i14 = i34;
                                            zzaknVar2 = zzaknVar4;
                                            j2 = 0;
                                            iArr = zzaleVar2.zzh;
                                            jArr = zzaleVar2.zzi;
                                            zArr = zzaleVar2.zzj;
                                            if (zzalcVar.zzb == 2) {
                                                z2 = false;
                                            } else {
                                                z2 = false;
                                            }
                                            i15 = zzaleVar2.zzg[i29] + i30;
                                            z3 = z2;
                                            j3 = zzalcVar.zzc;
                                            j4 = zzaleVar2.zzp;
                                            while (i30 < i15) {
                                                if (i33 != 0) {
                                                    iZzB = zzerVar4.zzB();
                                                } else {
                                                    iZzB = zzakiVar2.zzb;
                                                }
                                                zzk(iZzB);
                                                if (i14 != 0) {
                                                    iZzB2 = zzerVar4.zzB();
                                                } else {
                                                    iZzB2 = zzakiVar2.zzc;
                                                }
                                                zzk(iZzB2);
                                                if (i13 != 0) {
                                                    iZzB3 = zzerVar4.zzB();
                                                } else if (i30 != 0) {
                                                    iZzB3 = i32;
                                                } else if (z6) {
                                                    iZzB3 = i37;
                                                    i30 = 0;
                                                } else {
                                                    i30 = 0;
                                                    iZzB3 = i32;
                                                }
                                                if (i36 != 0) {
                                                    iZzB4 = zzerVar4.zzB();
                                                } else {
                                                    iZzB4 = 0;
                                                }
                                                jZzt = zzfj.zzt((((long) iZzB4) + j4) - j2, 1000000L, j3, RoundingMode.DOWN);
                                                jArr[i30] = jZzt;
                                                if (zzaleVar2.zzq) {
                                                    zzaknVar3 = zzaknVar2;
                                                    jArr[i30] = jZzt + zzaknVar3.zzd.zzi;
                                                } else {
                                                    zzaknVar3 = zzaknVar2;
                                                }
                                                iArr[i30] = iZzB2;
                                                if (((iZzB3 >> 16) & 1) != 0) {
                                                    z4 = false;
                                                } else if (z3) {
                                                    z4 = true;
                                                } else if (i30 == 0) {
                                                    z4 = true;
                                                    i30 = 0;
                                                } else {
                                                    z4 = false;
                                                }
                                                zArr[i30] = z4;
                                                j4 += (long) iZzB;
                                                i30++;
                                                i13 = i13;
                                                i33 = i33;
                                                j3 = j3;
                                                i20 = i20;
                                                i15 = i15;
                                                zzerVar4 = zzerVar4;
                                                i36 = i36;
                                                zzaknVar2 = zzaknVar3;
                                                z6 = z6;
                                            }
                                            i12 = i20;
                                            int i311 = i15;
                                            zzaknVar = zzaknVar2;
                                            zzaleVar2.zzp = j4;
                                            i29 = i31;
                                            i30 = i311;
                                        } else {
                                            i11 = i28;
                                            i12 = i20;
                                            bArr4 = bArr5;
                                            i21 = i21;
                                            zzfuVar3 = zzfuVar3;
                                            zzaknVar = zzaknVar4;
                                        }
                                        i28 = i11 + 1;
                                        zzaknVar4 = zzaknVar;
                                        size2 = size2;
                                        sparseArray2 = sparseArray2;
                                        zzfuVar = zzfuVar;
                                        list2 = list2;
                                        i21 = i21;
                                        zzfuVar3 = zzfuVar3;
                                        bArr5 = bArr4;
                                        i20 = i12;
                                        i9 = 1953658222;
                                    }
                                    sparseArray = sparseArray2;
                                    i6 = i20;
                                    byte[] bArr6 = bArr5;
                                    i8 = i21;
                                    zzfu zzfuVar4 = zzfuVar3;
                                    zzfuVar2 = zzfuVar;
                                    List list3 = list2;
                                    zzalc zzalcVar2 = zzaknVar4.zzd.zza;
                                    zzaki zzakiVar3 = zzaleVar2.zza;
                                    zzakiVar3.getClass();
                                    zzald zzaldVarZza = zzalcVar2.zza(zzakiVar3.zza);
                                    zzfv zzfvVarZzc3 = zzfuVar4.zzc(1935763834);
                                    if (zzfvVarZzc3 != null) {
                                        zzaldVarZza.getClass();
                                        int i40 = zzaldVarZza.zzd;
                                        zzer zzerVar5 = zzfvVarZzc3.zza;
                                        zzerVar5.zzh(8);
                                        if ((zzerVar5.zzB() & 1) == 1) {
                                            zzerVar5.zzk(8);
                                        }
                                        int iZzs = zzerVar5.zzs();
                                        int iZzH2 = zzerVar5.zzH();
                                        int i41 = zzaleVar2.zze;
                                        if (iZzH2 > i41) {
                                            StringBuilder sb = new StringBuilder(String.valueOf(iZzH2).length() + 56 + String.valueOf(i41).length());
                                            sb.append("Saiz sample count ");
                                            sb.append(iZzH2);
                                            sb.append(" is greater than fragment sample count");
                                            sb.append(i41);
                                            throw zzat.zzb(sb.toString(), null);
                                        }
                                        if (iZzs == 0) {
                                            boolean[] zArr2 = zzaleVar2.zzl;
                                            i10 = 0;
                                            for (int i42 = 0; i42 < iZzH2; i42++) {
                                                int iZzs2 = zzerVar5.zzs();
                                                i10 += iZzs2;
                                                zArr2[i42] = iZzs2 > i40;
                                            }
                                            z = false;
                                        } else {
                                            boolean z7 = iZzs > i40;
                                            i10 = iZzs * iZzH2;
                                            z = false;
                                            Arrays.fill(zzaleVar2.zzl, 0, iZzH2, z7);
                                        }
                                        Arrays.fill(zzaleVar2.zzl, iZzH2, zzaleVar2.zze, z);
                                        if (i10 > 0) {
                                            zzaleVar2.zza(i10);
                                        }
                                    }
                                    zzfv zzfvVarZzc4 = zzfuVar4.zzc(1935763823);
                                    if (zzfvVarZzc4 != null) {
                                        zzer zzerVar6 = zzfvVarZzc4.zza;
                                        zzerVar6.zzh(8);
                                        int iZzB8 = zzerVar6.zzB();
                                        if ((iZzB8 & 1) == 1) {
                                            zzerVar6.zzk(8);
                                        }
                                        int iZzH3 = zzerVar6.zzH();
                                        if (iZzH3 != 1) {
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(iZzH3).length() + 29);
                                            sb2.append("Unexpected saio entry count: ");
                                            sb2.append(iZzH3);
                                            throw zzat.zzb(sb2.toString(), null);
                                        }
                                        zzaleVar2.zzc += zzakh.zza(iZzB8) == 0 ? zzerVar6.zzz() : zzerVar6.zzJ();
                                    }
                                    zzfv zzfvVarZzc5 = zzfuVar4.zzc(1936027235);
                                    if (zzfvVarZzc5 != null) {
                                        zzl(zzfvVarZzc5.zza, 0, zzaleVar2);
                                    }
                                    String str2 = zzaldVarZza != null ? zzaldVarZza.zzb : null;
                                    zzer zzerVar7 = null;
                                    zzer zzerVar8 = null;
                                    int i43 = 0;
                                    while (i43 < list3.size()) {
                                        List list4 = list3;
                                        zzfv zzfvVar3 = (zzfv) list4.get(i43);
                                        zzer zzerVar9 = zzfvVar3.zza;
                                        int i44 = zzfvVar3.zzd;
                                        if (i44 == 1935828848) {
                                            zzerVar9.zzh(12);
                                            if (zzerVar9.zzB() == 1936025959) {
                                                zzerVar7 = zzerVar9;
                                            }
                                        } else if (i44 == 1936158820) {
                                            zzerVar9.zzh(12);
                                            if (zzerVar9.zzB() == 1936025959) {
                                                zzerVar8 = zzerVar9;
                                            }
                                        }
                                        i43++;
                                        list3 = list4;
                                    }
                                    List list5 = list3;
                                    if (zzerVar7 != null && zzerVar8 != null) {
                                        zzerVar7.zzh(8);
                                        int iZza = zzakh.zza(zzerVar7.zzB());
                                        zzerVar7.zzk(4);
                                        if (iZza == 1) {
                                            zzerVar7.zzk(4);
                                        }
                                        if (zzerVar7.zzB() != 1) {
                                            throw zzat.zzc("Entry count in sbgp != 1 (unsupported).");
                                        }
                                        zzerVar8.zzh(8);
                                        int iZza2 = zzakh.zza(zzerVar8.zzB());
                                        zzerVar8.zzk(4);
                                        if (iZza2 == 1) {
                                            if (zzerVar8.zzz() == 0) {
                                                throw zzat.zzc("Variable length description in sgpd found (unsupported)");
                                            }
                                        } else if (iZza2 >= 2) {
                                            zzerVar8.zzk(4);
                                        }
                                        if (zzerVar8.zzz() != 1) {
                                            throw zzat.zzc("Entry count in sgpd != 1 (unsupported).");
                                        }
                                        zzerVar8.zzk(1);
                                        int iZzs3 = zzerVar8.zzs();
                                        int i45 = (iZzs3 & 240) >> 4;
                                        int i46 = iZzs3 & 15;
                                        if (zzerVar8.zzs() == 1) {
                                            int iZzs4 = zzerVar8.zzs();
                                            byte[] bArr7 = new byte[16];
                                            zzerVar8.zzm(bArr7, 0, 16);
                                            if (iZzs4 == 0) {
                                                int iZzs5 = zzerVar8.zzs();
                                                byte[] bArr8 = new byte[iZzs5];
                                                zzerVar8.zzm(bArr8, 0, iZzs5);
                                                bArr3 = bArr8;
                                            } else {
                                                bArr3 = null;
                                            }
                                            zzaleVar2.zzk = true;
                                            zzaleVar2.zzm = new zzald(true, str2, iZzs4, bArr7, i45, i46, bArr3);
                                        }
                                    }
                                    int size3 = list5.size();
                                    int i47 = 0;
                                    while (i47 < size3) {
                                        zzfv zzfvVar4 = (zzfv) list5.get(i47);
                                        if (zzfvVar4.zzd == 1970628964) {
                                            zzer zzerVar10 = zzfvVar4.zza;
                                            zzerVar10.zzh(8);
                                            bArr2 = bArr6;
                                            zzerVar10.zzm(bArr2, 0, 16);
                                            if (Arrays.equals(bArr2, zza)) {
                                                zzl(zzerVar10, 16, zzaleVar2);
                                            }
                                        } else {
                                            bArr2 = bArr6;
                                        }
                                        i47++;
                                        bArr6 = bArr2;
                                    }
                                    bArr = bArr6;
                                }
                            } else {
                                sparseArray = sparseArray2;
                                i6 = i20;
                                bArr = bArr5;
                                i7 = size;
                                i8 = i21;
                                zzfuVar2 = zzfuVar;
                            }
                            i21 = i8 + 1;
                            bArr5 = bArr;
                            list = list;
                            size = i7;
                            sparseArray2 = sparseArray;
                            zzfuVar = zzfuVar2;
                            i20 = i6;
                        }
                        SparseArray sparseArray3 = sparseArray2;
                        i3 = 8;
                        i4 = 0;
                        zzq zzqVarZzn = zzn(zzfuVar.zzb);
                        if (zzqVarZzn != null) {
                            int size4 = sparseArray3.size();
                            for (int i48 = 0; i48 < size4; i48++) {
                                ((zzakn) sparseArray3.valueAt(i48)).zzb(zzqVarZzn);
                            }
                        }
                        zzakoVar = this;
                        if (zzakoVar.zzz != -9223372036854775807L) {
                            int size5 = sparseArray3.size();
                            for (int i49 = 0; i49 < size5; i49++) {
                                zzakn zzaknVar5 = (zzakn) sparseArray3.valueAt(i49);
                                long j9 = zzakoVar.zzz;
                                int i50 = zzaknVar5.zzf;
                                while (true) {
                                    zzale zzaleVar3 = zzaknVar5.zzb;
                                    if (i50 >= zzaleVar3.zze || zzaleVar3.zzi[i50] > j9) {
                                        break;
                                    }
                                    if (zzaleVar3.zzj[i50]) {
                                        zzaknVar5.zzi = i50;
                                    }
                                    i50++;
                                }
                            }
                            i5 = 1;
                            zzakoVar.zzz = -9223372036854775807L;
                        } else {
                            i18 = 8;
                            i17 = 0;
                        }
                    } else {
                        i3 = 8;
                        i4 = 0;
                        i5 = 1;
                        if (!arrayDeque.isEmpty()) {
                            ((zzfu) arrayDeque.peek()).zzb(zzfuVar);
                        }
                    }
                    i18 = i3;
                    i17 = i4;
                    i = i5;
                }
            }
            zzq zzqVarZzn2 = zzn(zzfuVar.zzb);
            zzfu zzfuVarZzd = zzfuVar.zzd(1836475768);
            zzfuVarZzd.getClass();
            SparseArray sparseArray4 = new SparseArray();
            List list6 = zzfuVarZzd.zzb;
            int size6 = list6.size();
            int i51 = i17;
            long jZzz = -9223372036854775807L;
            while (i51 < size6) {
                zzfv zzfvVar5 = (zzfv) list6.get(i51);
                int i52 = zzfvVar5.zzd;
                if (i52 == 1953654136) {
                    zzer zzerVar11 = zzfvVar5.zza;
                    zzerVar11.zzh(i2);
                    Pair pairCreate = Pair.create(Integer.valueOf(zzerVar11.zzB()), new zzaki(zzerVar11.zzB() - 1, zzerVar11.zzB(), zzerVar11.zzB(), zzerVar11.zzB()));
                    sparseArray4.put(((Integer) pairCreate.first).intValue(), (zzaki) pairCreate.second);
                } else if (i52 == 1835362404) {
                    zzer zzerVar12 = zzfvVar5.zza;
                    zzerVar12.zzh(i18);
                    jZzz = zzakh.zza(zzerVar12.zzB()) == 0 ? zzerVar12.zzz() : zzerVar12.zzJ();
                }
                i51 += i;
                i2 = 12;
            }
            zzfu zzfuVarZzd2 = zzfuVar.zzd(1835365473);
            zzap zzapVarZze = zzfuVarZzd2 != null ? zzakh.zze(zzfuVarZzd2) : null;
            zzafn zzafnVar = new zzafn();
            zzfv zzfvVarZzc6 = zzfuVar.zzc(1969517665);
            if (zzfvVarZzc6 != null) {
                zzap zzapVarZzc = zzakh.zzc(zzfvVarZzc6);
                zzafnVar.zza(zzapVarZzc);
                zzapVar = zzapVarZzc;
            } else {
                zzapVar = null;
            }
            zzfv zzfvVarZzc7 = zzfuVar.zzc(1836476516);
            zzfvVarZzc7.getClass();
            zzao[] zzaoVarArr = new zzao[i];
            zzaoVarArr[i17] = zzakh.zzd(zzfvVarZzc7.zza);
            zzap zzapVar2 = new zzap(-9223372036854775807L, zzaoVarArr);
            SparseArray sparseArray5 = sparseArray4;
            List listZzb = zzakh.zzb(zzfuVar, zzafnVar, jZzz, zzqVarZzn2, (zzakoVar.zzd & 16) != 0 ? i : i17, false, new zzgqt(zzakoVar) { // from class: com.google.android.gms.internal.ads.zzakj
                @Override // com.google.android.gms.internal.ads.zzgqt
                public final /* synthetic */ Object apply(Object obj) {
                    return (zzalc) obj;
                }
            }, false);
            int size7 = listZzb.size();
            SparseArray sparseArray6 = zzakoVar.zzf;
            if (sparseArray6.size() == 0) {
                String strZza = zzakr.zza(listZzb);
                int i53 = i17;
                while (i53 < size7) {
                    zzalf zzalfVar = (zzalf) listZzb.get(i53);
                    zzalc zzalcVar3 = zzalfVar.zza;
                    zzaex zzaexVar = zzakoVar.zzI;
                    int i54 = zzalcVar3.zzb;
                    zzagh zzaghVarZzu = zzaexVar.zzu(i53, i54);
                    SparseArray sparseArray7 = sparseArray5;
                    long j10 = zzalcVar3.zze;
                    zzaghVarZzu.zzN(j10);
                    List list7 = listZzb;
                    zzv zzvVar = zzalcVar3.zzg;
                    int i55 = size7;
                    zzt zztVarZza = zzvVar.zza();
                    zztVarZza.zzl(strZza);
                    zzakq.zzb(i54, zzafnVar, zztVarZza);
                    zzakq.zza(i54, zzapVarZze, zztVarZza, zzvVar.zzl, zzapVar, zzapVar2);
                    int i56 = zzalcVar3.zza;
                    sparseArray6.put(i56, new zzakn(zzaghVarZzu, zzalfVar, zzo(sparseArray7, i56), zztVarZza.zzM()));
                    zzakoVar.zzA = Math.max(zzakoVar.zzA, j10);
                    i53++;
                    sparseArray5 = sparseArray7;
                    listZzb = list7;
                    size7 = i55;
                    zzafnVar = zzafnVar;
                }
                zzakoVar.zzI.zzv();
            } else {
                zzgrc.zzi(sparseArray6.size() == size7);
                for (int i57 = 0; i57 < size7; i57++) {
                    zzalf zzalfVar2 = (zzalf) listZzb.get(i57);
                    int i58 = zzalfVar2.zza.zza;
                    ((zzakn) sparseArray6.get(i58)).zza(zzalfVar2, zzo(sparseArray5, i58));
                }
            }
        }
        zzi();
    }

    private static int zzk(int i) throws zzat {
        if (i >= 0) {
            return i;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 27);
        sb.append("Unexpected negative value: ");
        sb.append(i);
        throw zzat.zzb(sb.toString(), null);
    }

    private static void zzl(zzer zzerVar, int i, zzale zzaleVar) throws zzat {
        zzerVar.zzh(i + 8);
        int iZzB = zzerVar.zzB();
        int i2 = zzakh.zza;
        if ((iZzB & 1) != 0) {
            throw zzat.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iZzB & 2) != 0;
        int iZzH = zzerVar.zzH();
        if (iZzH == 0) {
            Arrays.fill(zzaleVar.zzl, 0, zzaleVar.zze, false);
            return;
        }
        int i3 = zzaleVar.zze;
        if (iZzH != i3) {
            StringBuilder sb = new StringBuilder(String.valueOf(iZzH).length() + 58 + String.valueOf(i3).length());
            sb.append("Senc sample count ");
            sb.append(iZzH);
            sb.append(" is different from fragment sample count");
            sb.append(i3);
            throw zzat.zzb(sb.toString(), null);
        }
        Arrays.fill(zzaleVar.zzl, 0, iZzH, z);
        zzaleVar.zza(zzerVar.zzd());
        zzer zzerVar2 = zzaleVar.zzn;
        zzerVar.zzm(zzerVar2.zzi(), 0, zzerVar2.zze());
        zzerVar2.zzh(0);
        zzaleVar.zzo = false;
    }

    private static Pair zzm(zzer zzerVar, long j) throws zzat {
        long jZzJ;
        long jZzJ2;
        zzerVar.zzh(8);
        int iZza = zzakh.zza(zzerVar.zzB());
        zzerVar.zzk(4);
        long jZzz = zzerVar.zzz();
        if (iZza == 0) {
            jZzJ = zzerVar.zzz();
            jZzJ2 = zzerVar.zzz();
        } else {
            jZzJ = zzerVar.zzJ();
            jZzJ2 = zzerVar.zzJ();
        }
        long j2 = jZzJ;
        long j3 = j + jZzJ2;
        long jZzt = zzfj.zzt(j2, 1000000L, jZzz, RoundingMode.DOWN);
        zzerVar.zzk(2);
        int iZzt = zzerVar.zzt();
        int[] iArr = new int[iZzt];
        long[] jArr = new long[iZzt];
        long[] jArr2 = new long[iZzt];
        long[] jArr3 = new long[iZzt];
        long j4 = jZzt;
        int i = 0;
        long j5 = j2;
        while (i < iZzt) {
            int iZzB = zzerVar.zzB();
            if ((Integer.MIN_VALUE & iZzB) != 0) {
                throw zzat.zzb("Unhandled indirect reference", null);
            }
            long jZzz2 = zzerVar.zzz();
            iArr[i] = iZzB & Api.BaseClientBuilder.API_PRIORITY_OTHER;
            jArr[i] = j3;
            jArr3[i] = j4;
            long j6 = j5 + jZzz2;
            long[] jArr4 = jArr3;
            long[] jArr5 = jArr2;
            int i2 = iZzt;
            int[] iArr2 = iArr;
            long jZzt2 = zzfj.zzt(j6, 1000000L, jZzz, RoundingMode.DOWN);
            jArr5[i] = jZzt2 - jArr4[i];
            zzerVar.zzk(4);
            j3 += (long) iArr2[i];
            i++;
            iArr = iArr2;
            jArr2 = jArr5;
            jArr = jArr;
            iZzt = i2;
            jArr3 = jArr4;
            j5 = j6;
            j4 = jZzt2;
        }
        return Pair.create(Long.valueOf(jZzt), new zzaei(iArr, jArr, jArr2, jArr3));
    }

    @Nullable
    private static zzq zzn(List list) {
        int i;
        ArrayList arrayList;
        UUID[] uuidArr;
        zzaky zzakyVar;
        int size = list.size();
        int i2 = 0;
        ArrayList arrayList2 = null;
        while (i2 < size) {
            zzfv zzfvVar = (zzfv) list.get(i2);
            if (zzfvVar.zzd == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArrZzi = zzfvVar.zza.zzi();
                zzer zzerVar = new zzer(bArrZzi);
                if (zzerVar.zze() < 32) {
                    i = i2;
                    arrayList = arrayList2;
                    zzakyVar = null;
                } else {
                    zzerVar.zzh(0);
                    int iZzd = zzerVar.zzd();
                    int iZzB = zzerVar.zzB();
                    if (iZzB != iZzd) {
                        StringBuilder sb = new StringBuilder(String.valueOf(iZzB).length() + 52 + String.valueOf(iZzd).length());
                        sb.append("Advertised atom size (");
                        sb.append(iZzB);
                        sb.append(") does not match buffer size: ");
                        sb.append(iZzd);
                        zzee.zzc("PsshAtomUtil", sb.toString());
                    } else {
                        int iZzB2 = zzerVar.zzB();
                        if (iZzB2 != 1886614376) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(iZzB2).length() + 23);
                            sb2.append("Atom type is not pssh: ");
                            sb2.append(iZzB2);
                            zzee.zzc("PsshAtomUtil", sb2.toString());
                        } else {
                            int iZza = zzakh.zza(zzerVar.zzB());
                            if (iZza > 1) {
                                StringBuilder sb3 = new StringBuilder(String.valueOf(iZza).length() + 26);
                                sb3.append("Unsupported pssh version: ");
                                sb3.append(iZza);
                                zzee.zzc("PsshAtomUtil", sb3.toString());
                            } else {
                                UUID uuid = new UUID(zzerVar.zzD(), zzerVar.zzD());
                                if (iZza == 1) {
                                    int iZzH = zzerVar.zzH();
                                    uuidArr = new UUID[iZzH];
                                    int i3 = 0;
                                    while (i3 < iZzH) {
                                        uuidArr[i3] = new UUID(zzerVar.zzD(), zzerVar.zzD());
                                        i3++;
                                        i2 = i2;
                                        arrayList2 = arrayList2;
                                    }
                                    i = i2;
                                    arrayList = arrayList2;
                                } else {
                                    i = i2;
                                    arrayList = arrayList2;
                                    uuidArr = null;
                                }
                                int iZzH2 = zzerVar.zzH();
                                int iZzd2 = zzerVar.zzd();
                                if (iZzH2 != iZzd2) {
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(iZzH2).length() + 49 + String.valueOf(iZzd2).length());
                                    sb4.append("Atom data size (");
                                    sb4.append(iZzH2);
                                    sb4.append(") does not match the bytes left: ");
                                    sb4.append(iZzd2);
                                    zzee.zzc("PsshAtomUtil", sb4.toString());
                                    zzakyVar = null;
                                } else {
                                    byte[] bArr = new byte[iZzH2];
                                    zzerVar.zzm(bArr, 0, iZzH2);
                                    zzakyVar = new zzaky(uuid, iZza, bArr, uuidArr);
                                }
                            }
                        }
                    }
                    i = i2;
                    arrayList = arrayList2;
                    zzakyVar = null;
                }
                UUID uuid2 = zzakyVar == null ? null : zzakyVar.zza;
                if (uuid2 == null) {
                    zzee.zzc("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                    arrayList2 = arrayList;
                } else {
                    arrayList2 = arrayList;
                    arrayList2.add(new zzp(uuid2, null, "video/mp4", bArrZzi));
                }
                i2 = i + 1;
            } else {
                i = i2;
            }
            i2 = i + 1;
        }
        if (arrayList2 == null) {
            return null;
        }
        return new zzq(arrayList2);
    }

    private static final zzaki zzo(SparseArray sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return (zzaki) sparseArray.valueAt(0);
        }
        zzaki zzakiVar = (zzaki) sparseArray.get(i);
        zzakiVar.getClass();
        return zzakiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final boolean zza(zzaev zzaevVar) throws IOException {
        zzagc zzagcVarZza = zzalb.zza(zzaevVar);
        this.zzr = zzagcVarZza != null ? zzguf.zzj(zzagcVarZza) : zzguf.zzi();
        return zzagcVarZza == null;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final /* synthetic */ List zzb() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zzc(zzaex zzaexVar) {
        int i;
        int i2 = this.zzd;
        if ((i2 & 32) == 0) {
            zzaexVar = new zzamg(zzaexVar, this.zzc);
        }
        this.zzI = zzaexVar;
        zzi();
        zzagh[] zzaghVarArr = new zzagh[2];
        this.zzJ = zzaghVarArr;
        int i3 = 100;
        int i4 = 0;
        if ((i2 & 4) != 0) {
            zzaghVarArr[0] = this.zzI.zzu(100, 5);
            i = 1;
            i3 = 101;
        } else {
            i = 0;
        }
        zzagh[] zzaghVarArr2 = (zzagh[]) zzfj.zzb(this.zzJ, i);
        this.zzJ = zzaghVarArr2;
        for (zzagh zzaghVar : zzaghVarArr2) {
            zzaghVar.zzz(zzb);
        }
        List list = this.zze;
        this.zzK = new zzagh[list.size()];
        while (i4 < this.zzK.length) {
            zzagh zzaghVarZzu = this.zzI.zzu(i3, 3);
            zzaghVarZzu.zzz((zzv) list.get(i4));
            this.zzK[i4] = zzaghVarZzu;
            i4++;
            i3++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x022b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0233  */
    /* JADX WARN: Code duplicated, block: B:109:0x0237  */
    /* JADX WARN: Code duplicated, block: B:111:0x023f  */
    /* JADX WARN: Code duplicated, block: B:114:0x024f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0253  */
    /* JADX WARN: Code duplicated, block: B:119:0x026d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0278  */
    /* JADX WARN: Code duplicated, block: B:123:0x027d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0294  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:135:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:440:0x0265 A[EDGE_INSN: B:440:0x0265->B:117:0x0265 BREAK  A[LOOP:6: B:66:0x014c->B:68:0x0152], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:441:0x02c2 A[EDGE_INSN: B:441:0x02c2->B:133:0x02c2 BREAK  A[LOOP:7: B:125:0x028c->B:444:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:446:0x01f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:447:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x014c A[LOOP:6: B:66:0x014c->B:68:0x0152, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:68:0x0152 A[LOOP:6: B:66:0x014c->B:68:0x0152, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x015e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0174  */
    /* JADX WARN: Code duplicated, block: B:74:0x0178  */
    /* JADX WARN: Code duplicated, block: B:79:0x0182  */
    /* JADX WARN: Code duplicated, block: B:80:0x0184  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:91:0x01cb  */
    @Override // com.google.android.gms.internal.ads.zzaeu
    public final int zzd(zzaev zzaevVar, zzafv zzafvVar) throws IOException {
        zzakn zzaknVar;
        zzalc zzalcVar;
        zzagh zzaghVar;
        long jZzd;
        int i;
        zzer zzerVar;
        byte[] bArrZzi;
        int i2;
        int i3;
        int i4;
        int iZza;
        int i5;
        zzgq zzgqVar;
        zzgq zzgqVar2;
        zzgq zzgqVar3;
        int iZzc;
        int iZzB;
        boolean z;
        int iZzg;
        zzald zzaldVarZzj;
        zzagg zzaggVar;
        ArrayDeque arrayDeque;
        int i6;
        zzakm zzakmVar;
        int i7;
        long j;
        int i8;
        int i9;
        int i10;
        int i11;
        int iZzi;
        long jZzt;
        long jZzt2;
        String str;
        String str2;
        long jZzz;
        long j2;
        while (true) {
            int i12 = this.zzs;
            if (i12 == 0) {
                if (this.zzv == 0) {
                    zzer zzerVar2 = this.zzm;
                    if (!zzaevVar.zzb(zzerVar2.zzi(), 0, 8, true)) {
                        if (this.zzM == -1) {
                            this.zzp.zze();
                            return -1;
                        }
                        zzafvVar.zza = 0L;
                        this.zzM = -1L;
                        this.zzI.zzw(this.zzq.zzb());
                        return 1;
                    }
                    this.zzv = 8;
                    zzerVar2.zzh(0);
                    this.zzu = zzerVar2.zzz();
                    this.zzt = zzerVar2.zzB();
                }
                long j3 = this.zzu;
                if (j3 == 1) {
                    zzer zzerVar3 = this.zzm;
                    zzaevVar.zzc(zzerVar3.zzi(), 8, 8);
                    this.zzv += 8;
                    this.zzu = zzerVar3.zzJ();
                } else if (j3 == 0) {
                    long jZzo = zzaevVar.zzo();
                    if (jZzo == -1) {
                        ArrayDeque arrayDeque2 = this.zzn;
                        jZzo = !arrayDeque2.isEmpty() ? ((zzfu) arrayDeque2.peek()).zza : -1L;
                    }
                    if (jZzo != -1) {
                        this.zzu = (jZzo - zzaevVar.zzn()) + ((long) this.zzv);
                    }
                }
                long j4 = this.zzu;
                int i13 = this.zzv;
                long j5 = i13;
                if (j4 < j5) {
                    if (this.zzt != 1718773093 || i13 != 8) {
                        throw zzat.zzc("Atom size less than header length (unsupported).");
                    }
                    this.zzu = j5;
                    j4 = j5;
                }
                if (this.zzM != -1) {
                    if (this.zzt == 1936286840) {
                        zzer zzerVar4 = this.zzk;
                        zzerVar4.zza((int) j4);
                        System.arraycopy(this.zzm.zzi(), 0, zzerVar4.zzi(), 0, 8);
                        zzaevVar.zzc(zzerVar4.zzi(), 8, (int) (this.zzu - ((long) this.zzv)));
                        this.zzq.zza((zzaei) zzm(new zzfv(1936286840, zzerVar4).zza, zzaevVar.zzm()).second);
                    } else {
                        zzaevVar.zze((int) (j4 - j5), true);
                    }
                    zzi();
                } else {
                    long jZzn = zzaevVar.zzn() - j5;
                    int i14 = this.zzt;
                    if ((i14 == 1836019558 || i14 == 1835295092) && !this.zzL) {
                        this.zzI.zzw(new zzafx(this.zzA, jZzn));
                        this.zzL = true;
                    }
                    if (this.zzt == 1836019558) {
                        SparseArray sparseArray = this.zzf;
                        int size = sparseArray.size();
                        for (int i15 = 0; i15 < size; i15++) {
                            zzale zzaleVar = ((zzakn) sparseArray.valueAt(i15)).zzb;
                            zzaleVar.zzc = jZzn;
                            zzaleVar.zzb = jZzn;
                        }
                    }
                    int i16 = this.zzt;
                    if (i16 == 1835295092) {
                        this.zzC = null;
                        this.zzx = jZzn + this.zzu;
                        this.zzs = 2;
                    } else if (i16 == 1836019574 || i16 == 1953653099 || i16 == 1835297121 || i16 == 1835626086 || i16 == 1937007212 || i16 == 1836019558 || i16 == 1953653094 || i16 == 1836475768 || i16 == 1701082227 || i16 == 1835365473) {
                        long jZzn2 = zzaevVar.zzn();
                        long j6 = this.zzu;
                        long j7 = jZzn2 + j6;
                        if (j6 != this.zzv && i16 == 1835365473) {
                            zzer zzerVar5 = this.zzk;
                            zzerVar5.zza(8);
                            zzaevVar.zzi(zzerVar5.zzi(), 0, 8);
                            zzakh.zzf(zzerVar5);
                            zzaevVar.zzf(zzerVar5.zzg());
                            zzaevVar.zzl();
                        }
                        long j8 = j7 - 8;
                        this.zzn.push(new zzfu(this.zzt, j8));
                        if (this.zzu == this.zzv) {
                            zzj(j8);
                        } else {
                            zzi();
                        }
                    } else if (i16 == 1751411826 || i16 == 1835296868 || i16 == 1836476516 || i16 == 1936286840 || i16 == 1937011556 || i16 == 1937011827 || i16 == 1668576371 || i16 == 1937011555 || i16 == 1937011578 || i16 == 1937013298 || i16 == 1937007471 || i16 == 1668232756 || i16 == 1937011571 || i16 == 1952867444 || i16 == 1952868452 || i16 == 1953196132 || i16 == 1953654136 || i16 == 1953658222 || i16 == 1886614376 || i16 == 1935763834 || i16 == 1935763823 || i16 == 1936027235 || i16 == 1970628964 || i16 == 1935828848 || i16 == 1936158820 || i16 == 1701606260 || i16 == 1835362404 || i16 == 1701671783 || i16 == 1969517665 || i16 == 1801812339 || i16 == 1768715124) {
                        if (this.zzv != 8) {
                            throw zzat.zzc("Leaf atom defines extended atom size (unsupported).");
                        }
                        if (this.zzu > 2147483647L) {
                            throw zzat.zzc("Leaf atom with length > 2147483647 (unsupported).");
                        }
                        zzer zzerVar6 = new zzer((int) this.zzu);
                        System.arraycopy(this.zzm.zzi(), 0, zzerVar6.zzi(), 0, 8);
                        this.zzw = zzerVar6;
                        this.zzs = 1;
                    } else {
                        if (this.zzu > 2147483647L) {
                            throw zzat.zzc("Skipping atom with length > 2147483647 (unsupported).");
                        }
                        this.zzw = null;
                        this.zzs = 1;
                    }
                }
            } else if (i12 != 1) {
                long j9 = Long.MAX_VALUE;
                if (i12 != 2) {
                    zzaknVar = this.zzC;
                    if (zzaknVar != null) {
                        break;
                    }
                    SparseArray sparseArray2 = this.zzf;
                    int size2 = sparseArray2.size();
                    long j10 = Long.MAX_VALUE;
                    zzakn zzaknVar2 = null;
                    for (int i17 = 0; i17 < size2; i17++) {
                        zzakn zzaknVar3 = (zzakn) sparseArray2.valueAt(i17);
                        if ((zzaknVar3.zzk() || zzaknVar3.zzf != zzaknVar3.zzd.zzb) && (!zzaknVar3.zzk() || zzaknVar3.zzh != zzaknVar3.zzb.zzd)) {
                            long jZze = zzaknVar3.zze();
                            if (jZze < j10) {
                                zzaknVar2 = zzaknVar3;
                                j10 = jZze;
                            }
                        }
                    }
                    if (zzaknVar2 != null) {
                        int iZze = (int) (zzaknVar2.zze() - zzaevVar.zzn());
                        if (iZze < 0) {
                            zzee.zzc("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                            iZze = 0;
                        }
                        zzaevVar.zzf(iZze);
                        this.zzC = zzaknVar2;
                        zzaknVar = zzaknVar2;
                        break;
                    }
                    int iZzn = (int) (this.zzx - zzaevVar.zzn());
                    if (iZzn < 0) {
                        throw zzat.zzb("Offset to end of mdat was negative.", null);
                    }
                    zzaevVar.zzf(iZzn);
                    zzi();
                } else {
                    SparseArray sparseArray3 = this.zzf;
                    int size3 = sparseArray3.size();
                    zzakn zzaknVar4 = null;
                    for (int i18 = 0; i18 < size3; i18++) {
                        zzale zzaleVar2 = ((zzakn) sparseArray3.valueAt(i18)).zzb;
                        if (zzaleVar2.zzo) {
                            long j11 = zzaleVar2.zzc;
                            if (j11 < j9) {
                                zzaknVar4 = (zzakn) sparseArray3.valueAt(i18);
                                j9 = j11;
                            }
                        }
                    }
                    if (zzaknVar4 == null) {
                        this.zzs = 3;
                    } else {
                        int iZzn2 = (int) (j9 - zzaevVar.zzn());
                        if (iZzn2 < 0) {
                            throw zzat.zzb("Offset to encryption data was negative.", null);
                        }
                        zzaevVar.zzf(iZzn2);
                        zzale zzaleVar3 = zzaknVar4.zzb;
                        zzer zzerVar7 = zzaleVar3.zzn;
                        zzaevVar.zzc(zzerVar7.zzi(), 0, zzerVar7.zze());
                        zzerVar7.zzh(0);
                        zzaleVar3.zzo = false;
                    }
                }
            } else {
                long j12 = this.zzu - ((long) this.zzv);
                zzer zzerVar8 = this.zzw;
                int i19 = (int) j12;
                if (zzerVar8 != null) {
                    zzaevVar.zzc(zzerVar8.zzi(), 8, i19);
                    zzfv zzfvVar = new zzfv(this.zzt, zzerVar8);
                    ArrayDeque arrayDeque3 = this.zzn;
                    if (arrayDeque3.isEmpty()) {
                        int i20 = zzfvVar.zzd;
                        if (i20 == 1936286840) {
                            Pair pairZzm = zzm(zzfvVar.zza, zzaevVar.zzn());
                            this.zzq.zza((zzaei) pairZzm.second);
                            if (!this.zzL) {
                                this.zzB = ((Long) pairZzm.first).longValue();
                                this.zzI.zzw((zzafy) pairZzm.second);
                                this.zzL = true;
                            }
                        } else if (i20 == 1701671783) {
                            zzer zzerVar9 = zzfvVar.zza;
                            if (this.zzJ.length != 0) {
                                zzerVar9.zzh(8);
                                int iZza2 = zzakh.zza(zzerVar9.zzB());
                                if (iZza2 == 0) {
                                    String strZzM = zzerVar9.zzM((char) 0);
                                    strZzM.getClass();
                                    String strZzM2 = zzerVar9.zzM((char) 0);
                                    strZzM2.getClass();
                                    long jZzz2 = zzerVar9.zzz();
                                    long jZzz3 = zzerVar9.zzz();
                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                    jZzt = zzfj.zzt(jZzz3, 1000000L, jZzz2, roundingMode);
                                    long j13 = this.zzB;
                                    long j14 = j13 != -9223372036854775807L ? j13 + jZzt : -9223372036854775807L;
                                    jZzt2 = zzfj.zzt(zzerVar9.zzz(), 1000L, jZzz2, roundingMode);
                                    str = strZzM;
                                    str2 = strZzM2;
                                    jZzz = zzerVar9.zzz();
                                    j2 = j14;
                                } else if (iZza2 != 1) {
                                    StringBuilder sb = new StringBuilder(String.valueOf(iZza2).length() + 35);
                                    sb.append("Skipping unsupported emsg version: ");
                                    sb.append(iZza2);
                                    zzee.zzc("FragmentedMp4Extractor", sb.toString());
                                } else {
                                    long jZzz4 = zzerVar9.zzz();
                                    long jZzJ = zzerVar9.zzJ();
                                    RoundingMode roundingMode2 = RoundingMode.DOWN;
                                    long jZzt3 = zzfj.zzt(jZzJ, 1000000L, jZzz4, roundingMode2);
                                    long jZzt4 = zzfj.zzt(zzerVar9.zzz(), 1000L, jZzz4, roundingMode2);
                                    long jZzz5 = zzerVar9.zzz();
                                    String strZzM3 = zzerVar9.zzM((char) 0);
                                    strZzM3.getClass();
                                    String strZzM4 = zzerVar9.zzM((char) 0);
                                    strZzM4.getClass();
                                    jZzt2 = jZzt4;
                                    jZzz = jZzz5;
                                    str = strZzM3;
                                    str2 = strZzM4;
                                    j2 = jZzt3;
                                    jZzt = -9223372036854775807L;
                                }
                                byte[] bArr = new byte[zzerVar9.zzd()];
                                zzerVar9.zzm(bArr, 0, zzerVar9.zzd());
                                zzer zzerVar10 = new zzer(this.zzl.zza(new zzahy(str, str2, jZzt2, jZzz, bArr)));
                                int iZzd = zzerVar10.zzd();
                                for (zzagh zzaghVar2 : this.zzJ) {
                                    zzerVar10.zzh(0);
                                    zzaghVar2.zzc(zzerVar10, iZzd);
                                }
                                if (j2 == -9223372036854775807L) {
                                    this.zzo.addLast(new zzakm(jZzt, true, iZzd));
                                    this.zzy += iZzd;
                                } else {
                                    ArrayDeque arrayDeque4 = this.zzo;
                                    if (arrayDeque4.isEmpty()) {
                                        for (zzagh zzaghVar3 : this.zzJ) {
                                            zzaghVar3.zze(j2, 1, iZzd, 0, null);
                                        }
                                    } else {
                                        arrayDeque4.addLast(new zzakm(j2, false, iZzd));
                                        this.zzy += iZzd;
                                    }
                                }
                            }
                        }
                    } else {
                        ((zzfu) arrayDeque3.peek()).zza(zzfvVar);
                    }
                } else {
                    zzaevVar.zzf(i19);
                }
                zzj(zzaevVar.zzn());
            }
        }
        int i21 = 4;
        if (this.zzs == 3) {
            this.zzD = zzaknVar.zzf();
            String str3 = zzaknVar.zzd.zza.zzg.zzo;
            if (!Objects.equals(str3, "video/avc")) {
                Objects.equals(str3, "video/hevc");
            }
            this.zzG = true;
            if (zzaknVar.zzf < zzaknVar.zzi) {
                zzaevVar.zzf(this.zzD);
                zzald zzaldVarZzj2 = zzaknVar.zzj();
                if (zzaldVarZzj2 != null) {
                    zzale zzaleVar4 = zzaknVar.zzb;
                    zzer zzerVar11 = zzaleVar4.zzn;
                    int i22 = zzaldVarZzj2.zzd;
                    if (i22 != 0) {
                        zzerVar11.zzk(i22);
                    }
                    if (zzaleVar4.zzb(zzaknVar.zzf)) {
                        zzerVar11.zzk(zzerVar11.zzt() * 6);
                    }
                }
                if (!zzaknVar.zzh()) {
                    this.zzC = null;
                }
                i6 = 3;
            } else {
                if (zzaknVar.zzd.zza.zzh == 1) {
                    this.zzD -= 8;
                    zzaevVar.zzf(8);
                }
                if ("audio/ac4".equals(zzaknVar.zzd.zza.zzg.zzo)) {
                    this.zzE = zzaknVar.zzi(this.zzD, 7);
                    int i23 = this.zzD;
                    zzer zzerVar12 = this.zzk;
                    zzady.zzc(i23, zzerVar12);
                    zzaknVar.zza.zzc(zzerVar12, 7);
                    iZzi = this.zzE + 7;
                    this.zzE = iZzi;
                    i11 = 0;
                } else {
                    i11 = 0;
                    iZzi = zzaknVar.zzi(this.zzD, 0);
                    this.zzE = iZzi;
                }
                this.zzD += iZzi;
                this.zzs = 4;
                this.zzF = i11;
                zzalcVar = zzaknVar.zzd.zza;
                zzaghVar = zzaknVar.zza;
                jZzd = zzaknVar.zzd();
                i = zzalcVar.zzk;
                if (i == 0) {
                    while (true) {
                        i9 = this.zzE;
                        i10 = this.zzD;
                        if (i9 < i10) {
                            break;
                        }
                        this.zzE += zzaghVar.zza(zzaevVar, i10 - i9, false);
                    }
                } else {
                    zzerVar = this.zzh;
                    bArrZzi = zzerVar.zzi();
                    bArrZzi[0] = 0;
                    bArrZzi[1] = 0;
                    bArrZzi[2] = 0;
                    i2 = 4 - i;
                    while (this.zzE < this.zzD) {
                        i3 = this.zzF;
                        if (i3 == 0) {
                            if (this.zzK.length <= 0 || !this.zzG) {
                                iZzc = zzgm.zzc(zzalcVar.zzg);
                                if (i + iZzc > this.zzD - this.zzE) {
                                    iZzc = 0;
                                }
                            } else {
                                iZzc = 0;
                            }
                            zzaevVar.zzc(bArrZzi, i2, i + iZzc);
                            zzerVar.zzh(0);
                            iZzB = zzerVar.zzB();
                            if (iZzB >= 0) {
                                throw zzat.zzb("Invalid NAL length", null);
                            }
                            this.zzF = iZzB - iZzc;
                            zzer zzerVar13 = this.zzg;
                            zzerVar13.zzh(0);
                            zzaghVar.zzc(zzerVar13, i21);
                            this.zzE += i21;
                            this.zzD += i2;
                            if (this.zzK.length > 0 || iZzc <= 0 || !zzgm.zzb(zzalcVar.zzg, bArrZzi[i21])) {
                                z = false;
                            } else {
                                z = true;
                            }
                            this.zzH = z;
                            zzaghVar.zzc(zzerVar, iZzc);
                            this.zzE += iZzc;
                            if (iZzc <= 0 && !this.zzG && zzgm.zzd(bArrZzi, i21, iZzc, zzalcVar.zzg)) {
                                this.zzG = true;
                            }
                        } else {
                            if (this.zzH) {
                                zzer zzerVar14 = this.zzi;
                                zzerVar14.zza(i3);
                                zzaevVar.zzc(zzerVar14.zzi(), 0, this.zzF);
                                zzaghVar.zzc(zzerVar14, this.zzF);
                                iZza = this.zzF;
                                int iZza3 = zzgm.zza(zzerVar14.zzi(), zzerVar14.zze());
                                zzerVar14.zzh(0);
                                zzerVar14.zzf(iZza3);
                                i5 = zzalcVar.zzg.zzq;
                                if (i5 == -1) {
                                    zzgqVar3 = this.zzp;
                                    if (zzgqVar3.zzb() != 0) {
                                        zzgqVar3.zza(0);
                                    }
                                } else {
                                    zzgqVar = this.zzp;
                                    if (zzgqVar.zzb() != i5) {
                                        zzgqVar.zza(i5);
                                    }
                                }
                                zzgqVar2 = this.zzp;
                                zzgqVar2.zzc(jZzd, zzerVar14);
                                i4 = 4;
                                if ((zzaknVar.zzg() & 4) != 0) {
                                    zzgqVar2.zze();
                                }
                            } else {
                                i4 = i21;
                                iZza = zzaghVar.zza(zzaevVar, i3, false);
                            }
                            this.zzE += iZza;
                            this.zzF -= iZza;
                            i21 = i4;
                        }
                    }
                }
                iZzg = zzaknVar.zzg();
                if (!this.zzG) {
                    iZzg |= 67108864;
                }
                int i24 = iZzg;
                zzaldVarZzj = zzaknVar.zzj();
                if (zzaldVarZzj != null) {
                    zzaggVar = zzaldVarZzj.zzc;
                } else {
                    zzaggVar = null;
                }
                zzaghVar.zze(jZzd, i24, this.zzD, 0, zzaggVar);
                while (true) {
                    arrayDeque = this.zzo;
                    if (!arrayDeque.isEmpty()) {
                        break;
                    }
                    zzakmVar = (zzakm) arrayDeque.removeFirst();
                    int i25 = this.zzy;
                    i7 = zzakmVar.zzc;
                    this.zzy = i25 - i7;
                    j = zzakmVar.zza;
                    if (zzakmVar.zzb) {
                        j += jZzd;
                    }
                    for (zzagh zzaghVar4 : this.zzJ) {
                        zzaghVar4.zze(j, 1, i7, this.zzy, null);
                    }
                }
                if (!zzaknVar.zzh()) {
                    this.zzC = null;
                }
                i6 = 3;
            }
        } else {
            zzalcVar = zzaknVar.zzd.zza;
            zzaghVar = zzaknVar.zza;
            jZzd = zzaknVar.zzd();
            i = zzalcVar.zzk;
            if (i == 0) {
                while (true) {
                    i9 = this.zzE;
                    i10 = this.zzD;
                    if (i9 < i10) {
                        break;
                        break;
                    }
                    this.zzE += zzaghVar.zza(zzaevVar, i10 - i9, false);
                }
            } else {
                zzerVar = this.zzh;
                bArrZzi = zzerVar.zzi();
                bArrZzi[0] = 0;
                bArrZzi[1] = 0;
                bArrZzi[2] = 0;
                i2 = 4 - i;
                while (this.zzE < this.zzD) {
                    i3 = this.zzF;
                    if (i3 == 0) {
                        if (this.zzK.length <= 0) {
                            iZzc = zzgm.zzc(zzalcVar.zzg);
                            if (i + iZzc > this.zzD - this.zzE) {
                                iZzc = 0;
                            }
                        } else {
                            iZzc = zzgm.zzc(zzalcVar.zzg);
                            if (i + iZzc > this.zzD - this.zzE) {
                                iZzc = 0;
                            }
                        }
                        zzaevVar.zzc(bArrZzi, i2, i + iZzc);
                        zzerVar.zzh(0);
                        iZzB = zzerVar.zzB();
                        if (iZzB >= 0) {
                            throw zzat.zzb("Invalid NAL length", null);
                        }
                        this.zzF = iZzB - iZzc;
                        zzer zzerVar15 = this.zzg;
                        zzerVar15.zzh(0);
                        zzaghVar.zzc(zzerVar15, i21);
                        this.zzE += i21;
                        this.zzD += i2;
                        if (this.zzK.length > 0) {
                            z = false;
                        } else {
                            z = false;
                        }
                        this.zzH = z;
                        zzaghVar.zzc(zzerVar, iZzc);
                        this.zzE += iZzc;
                        if (iZzc <= 0) {
                        }
                    } else {
                        if (this.zzH) {
                            zzer zzerVar16 = this.zzi;
                            zzerVar16.zza(i3);
                            zzaevVar.zzc(zzerVar16.zzi(), 0, this.zzF);
                            zzaghVar.zzc(zzerVar16, this.zzF);
                            iZza = this.zzF;
                            int iZza4 = zzgm.zza(zzerVar16.zzi(), zzerVar16.zze());
                            zzerVar16.zzh(0);
                            zzerVar16.zzf(iZza4);
                            i5 = zzalcVar.zzg.zzq;
                            if (i5 == -1) {
                                zzgqVar3 = this.zzp;
                                if (zzgqVar3.zzb() != 0) {
                                    zzgqVar3.zza(0);
                                }
                            } else {
                                zzgqVar = this.zzp;
                                if (zzgqVar.zzb() != i5) {
                                    zzgqVar.zza(i5);
                                }
                            }
                            zzgqVar2 = this.zzp;
                            zzgqVar2.zzc(jZzd, zzerVar16);
                            i4 = 4;
                            if ((zzaknVar.zzg() & 4) != 0) {
                                zzgqVar2.zze();
                            }
                        } else {
                            i4 = i21;
                            iZza = zzaghVar.zza(zzaevVar, i3, false);
                        }
                        this.zzE += iZza;
                        this.zzF -= iZza;
                        i21 = i4;
                    }
                }
            }
            iZzg = zzaknVar.zzg();
            if (!this.zzG) {
                iZzg |= 67108864;
            }
            int i26 = iZzg;
            zzaldVarZzj = zzaknVar.zzj();
            if (zzaldVarZzj != null) {
                zzaggVar = zzaldVarZzj.zzc;
            } else {
                zzaggVar = null;
            }
            zzaghVar.zze(jZzd, i26, this.zzD, 0, zzaggVar);
            while (true) {
                arrayDeque = this.zzo;
                if (!arrayDeque.isEmpty()) {
                    break;
                    break;
                }
                zzakmVar = (zzakm) arrayDeque.removeFirst();
                int i27 = this.zzy;
                i7 = zzakmVar.zzc;
                this.zzy = i27 - i7;
                j = zzakmVar.zza;
                if (zzakmVar.zzb) {
                    j += jZzd;
                }
                while (i8 < r3) {
                    zzaghVar4.zze(j, 1, i7, this.zzy, null);
                }
            }
            if (!zzaknVar.zzh()) {
                this.zzC = null;
            }
            i6 = 3;
        }
        this.zzs = i6;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zze(long j, long j2) {
        SparseArray sparseArray = this.zzf;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((zzakn) sparseArray.valueAt(i)).zzc();
        }
        this.zzo.clear();
        this.zzy = 0;
        this.zzp.zzd();
        this.zzz = j2;
        this.zzn.clear();
        zzi();
    }

    public final /* synthetic */ void zzh(long j, zzer zzerVar) {
        zzaeh.zza(j, zzerVar, this.zzK);
    }

    public zzako(zzamd zzamdVar, int i, @Nullable zzfg zzfgVar, @Nullable zzalc zzalcVar, List list, @Nullable zzagh zzaghVar) {
        this.zzc = zzamdVar;
        this.zzd = i;
        this.zze = Collections.unmodifiableList(list);
        this.zzl = new zzahz();
        this.zzm = new zzer(16);
        this.zzg = new zzer(zzgm.zza);
        this.zzh = new zzer(6);
        this.zzi = new zzer();
        byte[] bArr = new byte[16];
        this.zzj = bArr;
        this.zzk = new zzer(bArr);
        this.zzn = new ArrayDeque();
        this.zzo = new ArrayDeque();
        this.zzf = new SparseArray();
        this.zzr = zzguf.zzi();
        this.zzA = -9223372036854775807L;
        this.zzz = -9223372036854775807L;
        this.zzB = -9223372036854775807L;
        this.zzI = zzaex.zza;
        this.zzJ = new zzagh[0];
        this.zzK = new zzagh[0];
        this.zzp = new zzgq(new zzgp() { // from class: com.google.android.gms.internal.ads.zzakl
            @Override // com.google.android.gms.internal.ads.zzgp
            public final /* synthetic */ void zza(long j, zzer zzerVar) {
                this.zza.zzh(j, zzerVar);
            }
        });
        this.zzq = new zzaej();
        this.zzM = -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zzf() {
    }
}
