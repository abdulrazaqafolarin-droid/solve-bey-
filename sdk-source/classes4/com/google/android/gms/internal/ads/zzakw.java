package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzakw implements zzaeu {
    public static final /* synthetic */ int zza = 0;
    private int zzA;

    @Nullable
    private zzahv zzB;
    private final zzamd zzb;
    private final int zzc;
    private final zzer zzd;
    private final zzer zze;
    private final zzer zzf;
    private final zzer zzg;
    private final ArrayDeque zzh;
    private final zzala zzi;
    private final List zzj;
    private zzguf zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzo;

    @Nullable
    private zzer zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private int zzt;
    private boolean zzu;
    private boolean zzv;
    private long zzw;
    private zzaex zzx;
    private zzakv[] zzy;

    @Nullable
    private long[][] zzz;

    static {
        int i = zzaks.zza;
    }

    @Deprecated
    public zzakw() {
        this(zzamd.zza, 16);
    }

    public static /* synthetic */ long zzh(zzalf zzalfVar, long j, long j2) {
        int iZzl = zzl(zzalfVar, j);
        return iZzl == -1 ? j2 : Math.min(zzalfVar.zzc[iZzl], j2);
    }

    private final void zzj() {
        this.zzl = 0;
        this.zzo = 0;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:82:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x020c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0214  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void zzk(long j) throws zzat {
        zzap zzapVar;
        long j2;
        int i;
        ArrayDeque arrayDeque;
        int i2;
        zzakv zzakvVar;
        zzagh zzaghVar;
        int i3;
        long j3;
        int i4;
        zzap zzapVar2;
        List list;
        zzap zzapVar3;
        String str;
        ArrayList arrayList;
        int i5;
        int i6 = 0;
        int i7 = 1;
        while (true) {
            ArrayDeque arrayDeque2 = this.zzh;
            if (arrayDeque2.isEmpty() || ((zzfu) arrayDeque2.peek()).zza != j) {
                break;
            }
            zzfu zzfuVar = (zzfu) arrayDeque2.pop();
            if (zzfuVar.zzd == 1836019574) {
                zzfu zzfuVarZzd = zzfuVar.zzd(1835365473);
                new ArrayList();
                zzap zzapVarZze = zzfuVarZzd != null ? zzakh.zze(zzfuVarZzd) : null;
                ArrayList arrayList2 = new ArrayList();
                boolean z = this.zzA == i7 ? i7 : i6;
                zzafn zzafnVar = new zzafn();
                zzfv zzfvVarZzc = zzfuVar.zzc(1969517665);
                if (zzfvVarZzc != null) {
                    zzap zzapVarZzc = zzakh.zzc(zzfvVarZzc);
                    zzafnVar.zza(zzapVarZzc);
                    zzapVar = zzapVarZzc;
                } else {
                    zzapVar = null;
                }
                zzfv zzfvVarZzc2 = zzfuVar.zzc(1836476516);
                zzfvVarZzc2.getClass();
                zzao[] zzaoVarArr = new zzao[i7];
                zzaoVarArr[i6] = zzakh.zzd(zzfvVarZzc2.zza);
                ArrayList arrayList3 = arrayList2;
                zzap zzapVar4 = new zzap(-9223372036854775807L, zzaoVarArr);
                int i8 = this.zzc;
                zzafn zzafnVar2 = zzafnVar;
                zzap zzapVar5 = zzapVar;
                List listZzb = zzakh.zzb(zzfuVar, zzafnVar, -9223372036854775807L, null, i7 != (i8 & 1) ? i6 : i7, z, zzakt.zza, false);
                String strZza = zzakr.zza(listZzb);
                int i9 = i6;
                int i10 = i9;
                long j4 = -9223372036854775807L;
                int size = -1;
                while (true) {
                    j2 = 0;
                    if (i9 >= listZzb.size()) {
                        break;
                    }
                    zzalf zzalfVar = (zzalf) listZzb.get(i9);
                    int i11 = zzalfVar.zzb;
                    if (i11 == 0) {
                        arrayDeque = arrayDeque2;
                        str = strZza;
                        i2 = i9;
                        i = i10;
                        arrayList = arrayList3;
                        zzafnVar2 = zzafnVar2;
                        zzapVar5 = zzapVar5;
                        i5 = i7;
                    } else {
                        zzalc zzalcVar = zzalfVar.zza;
                        zzaex zzaexVar = this.zzx;
                        i = i10 + 1;
                        int i12 = zzalcVar.zzb;
                        zzakv zzakvVar2 = new zzakv(zzalcVar, zzalfVar, zzaexVar.zzu(i10, i12));
                        int i13 = i9;
                        long j5 = zzalcVar.zze;
                        String str2 = strZza;
                        if (j5 == -9223372036854775807L) {
                            j5 = zzalfVar.zzi;
                        }
                        zzagh zzaghVar2 = zzakvVar2.zzc;
                        zzaghVar2.zzN(j5);
                        long jMax = Math.max(j4, j5);
                        zzv zzvVar = zzalcVar.zzg;
                        String str3 = zzvVar.zzo;
                        int i14 = "audio/true-hd".equals(str3) ? zzalfVar.zze * 16 : zzalfVar.zze + 30;
                        zzt zztVarZza = zzvVar.zza();
                        zztVarZza.zzn(i14);
                        if (i12 == 2) {
                            int i15 = zzvVar.zzf;
                            if ((i8 & 8) != 0) {
                                i15 |= size == -1 ? 1 : 2;
                            }
                            zztVarZza.zzg(i15);
                            i12 = 2;
                        }
                        if (zzas.zzb(str3)) {
                            boolean z2 = zzalfVar.zzj;
                            arrayDeque = arrayDeque2;
                            i2 = i13;
                            int iMin = Math.min(!z2 ? zzalfVar.zzh.length : i11, 20);
                            zzgrc.zzi(j5 != -9223372036854775807L);
                            zzakvVar = zzakvVar2;
                            zzaghVar = zzaghVar2;
                            long jMin = Math.min(j5, 10000000L);
                            i3 = size;
                            int i16 = -1;
                            int i17 = 0;
                            int i18 = 0;
                            while (i17 < iMin) {
                                int i19 = z2 ? i17 : zzalfVar.zzh[i17];
                                long j6 = zzalfVar.zzf[i19];
                                if (j6 > jMin) {
                                    break;
                                }
                                if (j6 >= 0 && (i4 = zzalfVar.zzd[i19]) > i18) {
                                    i16 = i19;
                                    i18 = i4;
                                }
                                i17++;
                                iMin = iMin;
                                z2 = z2;
                            }
                            if (i16 != -1) {
                                j3 = zzalfVar.zzf[i16];
                            }
                            if (j3 != -9223372036854775807L) {
                                zzapVar2 = new zzap(-9223372036854775807L, new zzahx(j3));
                            } else {
                                zzapVar2 = null;
                            }
                            zzakq.zzb(i12, zzafnVar2, zztVarZza);
                            zzap zzapVar6 = zzvVar.zzl;
                            list = this.zzj;
                            if (list.isEmpty()) {
                                zzapVar3 = null;
                            } else {
                                zzapVar3 = new zzap(list);
                            }
                            zzakq.zza(i12, zzapVarZze, zztVarZza, zzapVar6, zzapVar3, zzapVar5, zzapVar4, zzapVar2);
                            str = str2;
                            zztVarZza.zzl(str);
                            if (Objects.equals(str3, "audio/mpeg")) {
                                zzakvVar.zzf = zztVarZza.zzM();
                            } else {
                                zzaghVar.zzz(zztVarZza.zzM());
                            }
                            int i20 = i3;
                            size = (i12 == 2 || i20 != -1) ? i20 : arrayList3.size();
                            arrayList = arrayList3;
                            arrayList.add(zzakvVar);
                            j4 = jMax;
                            i5 = 1;
                        } else {
                            i2 = i13;
                            arrayDeque = arrayDeque2;
                            zzakvVar = zzakvVar2;
                            zzaghVar = zzaghVar2;
                            i3 = size;
                        }
                        j3 = -9223372036854775807L;
                        if (j3 != -9223372036854775807L) {
                            zzapVar2 = new zzap(-9223372036854775807L, new zzahx(j3));
                        } else {
                            zzapVar2 = null;
                        }
                        zzakq.zzb(i12, zzafnVar2, zztVarZza);
                        zzap zzapVar7 = zzvVar.zzl;
                        list = this.zzj;
                        if (list.isEmpty()) {
                            zzapVar3 = null;
                        } else {
                            zzapVar3 = new zzap(list);
                        }
                        zzakq.zza(i12, zzapVarZze, zztVarZza, zzapVar7, zzapVar3, zzapVar5, zzapVar4, zzapVar2);
                        str = str2;
                        zztVarZza.zzl(str);
                        if (Objects.equals(str3, "audio/mpeg")) {
                            zzakvVar.zzf = zztVarZza.zzM();
                        } else {
                            zzaghVar.zzz(zztVarZza.zzM());
                        }
                        int i21 = i3;
                        if (i12 == 2) {
                        }
                        arrayList = arrayList3;
                        arrayList.add(zzakvVar);
                        j4 = jMax;
                        i5 = 1;
                    }
                    i7 = i5;
                    zzafnVar2 = zzafnVar2;
                    arrayList3 = arrayList;
                    zzapVar5 = zzapVar5;
                    i9 = i2 + 1;
                    i10 = i;
                    listZzb = listZzb;
                    arrayDeque2 = arrayDeque;
                    strZza = str;
                    i6 = 0;
                }
                ArrayDeque arrayDeque3 = arrayDeque2;
                int i22 = size;
                int i23 = -1;
                zzakv[] zzakvVarArr = (zzakv[]) arrayList3.toArray(new zzakv[i6]);
                this.zzy = zzakvVarArr;
                int length = zzakvVarArr.length;
                long[][] jArr = new long[length][];
                int[] iArr = new int[length];
                long[] jArr2 = new long[length];
                boolean[] zArr = new boolean[length];
                for (int i24 = 0; i24 < zzakvVarArr.length; i24++) {
                    jArr[i24] = new long[zzakvVarArr[i24].zzb.zzb];
                    jArr2[i24] = zzakvVarArr[i24].zzb.zzf[0];
                }
                int i25 = 0;
                int i26 = 0;
                while (i26 < zzakvVarArr.length) {
                    long j7 = Long.MAX_VALUE;
                    int i27 = i23;
                    for (int i28 = i25; i28 < zzakvVarArr.length; i28++) {
                        if (!zArr[i28]) {
                            long j8 = jArr2[i28];
                            if (j8 <= j7) {
                                i27 = i28;
                                j7 = j8;
                            }
                        }
                    }
                    int i29 = iArr[i27];
                    long[] jArr3 = jArr[i27];
                    jArr3[i29] = j2;
                    zzalf zzalfVar2 = zzakvVarArr[i27].zzb;
                    int i30 = i22;
                    long j9 = j4;
                    j2 += (long) zzalfVar2.zzd[i29];
                    int i31 = i29 + 1;
                    iArr[i27] = i31;
                    if (i31 < jArr3.length) {
                        jArr2[i27] = zzalfVar2.zzf[i31];
                    } else {
                        zArr[i27] = true;
                        i26++;
                    }
                    j4 = j9;
                    i22 = i30;
                    i23 = -1;
                    i25 = 0;
                }
                i7 = 1;
                this.zzz = jArr;
                this.zzx.zzv();
                this.zzx.zzw(new zzaku(j4, this.zzy, i22));
                arrayDeque3.clear();
                this.zzl = 2;
            } else if (!arrayDeque2.isEmpty()) {
                ((zzfu) arrayDeque2.peek()).zzb(zzfuVar);
            }
            i6 = 0;
        }
        if (this.zzl != 2) {
            zzj();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzl(zzalf zzalfVar, long j) {
        int iZza = zzalfVar.zza(j);
        return iZza == -1 ? zzalfVar.zzb(j) : iZza;
    }

    private static int zzm(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final boolean zza(zzaev zzaevVar) throws IOException {
        zzagc zzagcVarZzb = zzalb.zzb(zzaevVar, (this.zzc & 2) != 0);
        this.zzk = zzagcVarZzb != null ? zzguf.zzj(zzagcVarZzb) : zzguf.zzi();
        return zzagcVarZzb == null;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final /* synthetic */ List zzb() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zzc(zzaex zzaexVar) {
        if ((this.zzc & 16) == 0) {
            zzaexVar = new zzamg(zzaexVar, this.zzb);
        }
        this.zzx = zzaexVar;
    }

    /* JADX WARN: Code duplicated, block: B:286:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:0x017a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x017a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0080  */
    /* JADX WARN: Code duplicated, block: B:38:0x008f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0156  */
    /* JADX WARN: Code duplicated, block: B:79:0x0169  */
    /* JADX WARN: Code duplicated, block: B:81:0x0177  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzaeu
    public final int zzd(zzaev zzaevVar, zzafv zzafvVar) throws IOException {
        int i;
        int i2;
        int[] iArr;
        int i3;
        int iZzc;
        int iZzB;
        int i4;
        boolean z;
        int i5;
        while (true) {
            int i6 = 1;
            while (true) {
                i = this.zzl;
                if (i != 0) {
                    break;
                }
                boolean z2 = i6;
                if (this.zzo == 0) {
                    zzer zzerVar = this.zzg;
                    if (!zzaevVar.zzb(zzerVar.zzi(), 0, 8, z2)) {
                        if (this.zzA != 2 || (this.zzc & 2) == 0) {
                            return -1;
                        }
                        zzagh zzaghVarZzu = this.zzx.zzu(0, 4);
                        zzahv zzahvVar = this.zzB;
                        zzap zzapVar = zzahvVar == null ? null : new zzap(-9223372036854775807L, zzahvVar);
                        zzt zztVar = new zzt();
                        zztVar.zzk(zzapVar);
                        zzaghVarZzu.zzz(zztVar.zzM());
                        this.zzx.zzv();
                        this.zzx.zzw(new zzafx(-9223372036854775807L, 0L));
                        return -1;
                    }
                    this.zzo = 8;
                    zzerVar.zzh(0);
                    this.zzn = zzerVar.zzz();
                    this.zzm = zzerVar.zzB();
                }
                long j = this.zzn;
                if (j == 1) {
                    zzer zzerVar2 = this.zzg;
                    zzaevVar.zzc(zzerVar2.zzi(), 8, 8);
                    this.zzo += 8;
                    this.zzn = zzerVar2.zzJ();
                } else if (j == 0) {
                    long jZzo = zzaevVar.zzo();
                    if (jZzo == -1) {
                        zzfu zzfuVar = (zzfu) this.zzh.peek();
                        jZzo = zzfuVar != null ? zzfuVar.zza : -1L;
                    }
                    if (jZzo != -1) {
                        this.zzn = (jZzo - zzaevVar.zzn()) + ((long) this.zzo);
                    }
                }
                long j2 = this.zzn;
                int i7 = this.zzo;
                long j3 = i7;
                if (j2 < j3) {
                    if (this.zzm != 1718773093 || i7 != 8) {
                        throw zzat.zzc("Atom size less than header length (unsupported).");
                    }
                    this.zzn = j3;
                    i7 = 8;
                }
                int i8 = this.zzm;
                if (i8 == 1836019574 || i8 == 1953653099 || i8 == 1835297121 || i8 == 1835626086 || i8 == 1937007212 || i8 == 1701082227 || i8 == 1835365473 || i8 == 1635284069) {
                    i5 = 1;
                    long jZzn = zzaevVar.zzn();
                    long j4 = this.zzn;
                    long j5 = jZzn + j4;
                    long j6 = this.zzo;
                    if (j4 != j6 && this.zzm == 1835365473) {
                        zzer zzerVar3 = this.zzf;
                        zzerVar3.zza(8);
                        zzaevVar.zzi(zzerVar3.zzi(), 0, 8);
                        zzakh.zzf(zzerVar3);
                        zzaevVar.zzf(zzerVar3.zzg());
                        zzaevVar.zzl();
                    }
                    long j7 = j5 - j6;
                    this.zzh.push(new zzfu(this.zzm, j7));
                    if (this.zzn == this.zzo) {
                        zzk(j7);
                    } else {
                        zzj();
                    }
                } else if (i8 == 1835296868 || i8 == 1836476516 || i8 == 1751411826 || i8 == 1937011556 || i8 == 1937011827 || i8 == 1937011571 || i8 == 1668576371 || i8 == 1701606260 || i8 == 1937011555 || i8 == 1937011578 || i8 == 1937013298 || i8 == 1937007471 || i8 == 1668232756 || i8 == 1953196132 || i8 == 1718909296 || i8 == 1969517665 || i8 == 1801812339 || i8 == 1768715124) {
                    zzgrc.zzi(i7 == 8);
                    zzgrc.zzi(this.zzn <= 2147483647L);
                    zzer zzerVar4 = new zzer((int) this.zzn);
                    System.arraycopy(this.zzg.zzi(), 0, zzerVar4.zzi(), 0, 8);
                    this.zzp = zzerVar4;
                    i5 = 1;
                    this.zzl = 1;
                } else {
                    long jZzn2 = zzaevVar.zzn();
                    long j8 = this.zzo;
                    long j9 = jZzn2 - j8;
                    if (this.zzm == 1836086884) {
                        this.zzB = new zzahv(0L, j9, -9223372036854775807L, j9 + j8, this.zzn - j8);
                    }
                    this.zzp = null;
                    i5 = 1;
                    this.zzl = 1;
                }
                i6 = i5;
            }
            if (i != i6) {
                if (i != 2) {
                    this.zzi.zzb(zzaevVar, zzafvVar, this.zzj);
                    if (zzafvVar.zza == 0) {
                        zzj();
                    }
                    return i6;
                }
                long jZzn3 = zzaevVar.zzn();
                int i9 = this.zzq;
                if (i9 == -1) {
                    int i10 = i6;
                    int i11 = i10;
                    int i12 = -1;
                    int i13 = -1;
                    long j10 = Long.MAX_VALUE;
                    long j11 = Long.MAX_VALUE;
                    long j12 = Long.MAX_VALUE;
                    int i14 = 0;
                    while (true) {
                        zzakv[] zzakvVarArr = this.zzy;
                        if (i14 >= zzakvVarArr.length) {
                            break;
                        }
                        zzakv zzakvVar = zzakvVarArr[i14];
                        int i15 = zzakvVar.zze;
                        zzalf zzalfVar = zzakvVar.zzb;
                        if (i15 != zzalfVar.zzb) {
                            long j13 = zzalfVar.zzc[i15];
                            long[][] jArr = this.zzz;
                            jArr.getClass();
                            long j14 = jArr[i14][i15];
                            long j15 = j13 - jZzn3;
                            int i16 = (j15 < 0 || j15 >= 262144) ? i6 : 0;
                            if (i16 == 0) {
                                if (i11 == 0) {
                                    i4 = 0;
                                } else {
                                    i11 = i16;
                                    i13 = i14;
                                    j12 = j15;
                                    j11 = j14;
                                }
                                if (j14 < j10) {
                                    i10 = i16;
                                    i12 = i14;
                                    j10 = j14;
                                }
                            } else {
                                i4 = i11;
                            }
                            if (i16 != i4 || j15 >= j12) {
                                i11 = i4;
                            } else {
                                i11 = i16;
                                i13 = i14;
                                j12 = j15;
                                j11 = j14;
                            }
                            if (j14 < j10) {
                                i10 = i16;
                                i12 = i14;
                                j10 = j14;
                            }
                        }
                        i14 += i6;
                    }
                    i9 = (j10 == Long.MAX_VALUE || i10 == 0 || j11 < j10 + 10485760) ? i13 : i12;
                    this.zzq = i9;
                    if (i9 == -1) {
                        return -1;
                    }
                }
                zzakv zzakvVar2 = this.zzy[i9];
                zzagh zzaghVar = zzakvVar2.zzc;
                int i17 = zzakvVar2.zze;
                zzalf zzalfVar2 = zzakvVar2.zzb;
                long j16 = zzalfVar2.zzc[i17] + this.zzw;
                int[] iArr2 = zzalfVar2.zzd;
                int i18 = iArr2[i17];
                zzagi zzagiVar = zzakvVar2.zzd;
                long j17 = (j16 - jZzn3) + ((long) this.zzr);
                if (j17 < 0 || j17 >= 262144) {
                    zzafvVar.zza = j16;
                    return 1;
                }
                zzalc zzalcVar = zzakvVar2.zza;
                if (zzalcVar.zzh == 1) {
                    j17 += 8;
                    i18 -= 8;
                }
                int i19 = i18;
                zzaevVar.zzf((int) j17);
                zzv zzvVar = zzalcVar.zzg;
                String str = zzvVar.zzo;
                if (!Objects.equals(str, "video/avc")) {
                    Objects.equals(str, "video/hevc");
                }
                this.zzu = true;
                int i20 = zzalcVar.zzk;
                if (i20 == 0) {
                    if ("audio/ac4".equals(str)) {
                        if (this.zzs == 0) {
                            zzer zzerVar5 = this.zzf;
                            zzady.zzc(i19, zzerVar5);
                            i2 = 7;
                            zzaghVar.zzc(zzerVar5, 7);
                            this.zzs += 7;
                        } else {
                            i2 = 7;
                        }
                        i19 += i2;
                    } else if (zzakvVar2.zzf != null && Objects.equals(str, "audio/mpeg")) {
                        zzv zzvVarZzM = zzakvVar2.zzf;
                        zzer zzerVar6 = this.zzf;
                        zzerVar6.zza(4);
                        zzaevVar.zzi(zzerVar6.zzi(), 0, 4);
                        zzaevVar.zzl();
                        zzafr zzafrVar = new zzafr();
                        if (zzafrVar.zza(zzerVar6.zzB()) && !Objects.equals(zzvVarZzM.zzo, zzafrVar.zzb)) {
                            zzt zztVarZza = zzvVarZzM.zza();
                            String str2 = zzafrVar.zzb;
                            str2.getClass();
                            zztVarZza.zzm(str2);
                            zzvVarZzM = zztVarZza.zzM();
                        }
                        zzaghVar.zzz(zzvVarZzM);
                        zzakvVar2.zzf = null;
                    } else if (zzagiVar != null) {
                        zzagiVar.zzb(zzaevVar);
                    }
                    while (true) {
                        int i21 = this.zzs;
                        if (i21 >= i19) {
                            break;
                        }
                        int iZza = zzaghVar.zza(zzaevVar, i19 - i21, false);
                        this.zzr += iZza;
                        this.zzs += iZza;
                        this.zzt -= iZza;
                    }
                } else {
                    zzer zzerVar7 = this.zze;
                    byte[] bArrZzi = zzerVar7.zzi();
                    bArrZzi[0] = 0;
                    bArrZzi[1] = 0;
                    bArrZzi[2] = 0;
                    int i22 = 4 - i20;
                    i19 += i22;
                    while (this.zzs < i19) {
                        int i23 = this.zzt;
                        if (i23 == 0) {
                            if (this.zzu) {
                                iArr = iArr2;
                            } else {
                                iArr = iArr2;
                                if (zzgm.zzc(zzvVar) + i20 <= iArr2[i17] - this.zzr) {
                                    iZzc = zzgm.zzc(zzvVar);
                                    i3 = i20 + iZzc;
                                }
                                zzaevVar.zzc(bArrZzi, i22, i3);
                                this.zzr += i3;
                                zzerVar7.zzh(0);
                                iZzB = zzerVar7.zzB();
                                if (iZzB >= 0) {
                                    throw zzat.zzb("Invalid NAL length", null);
                                }
                                this.zzt = iZzB - iZzc;
                                zzer zzerVar8 = this.zzd;
                                zzerVar8.zzh(0);
                                zzaghVar.zzc(zzerVar8, 4);
                                this.zzs += 4;
                                if (iZzc > 0) {
                                    zzaghVar.zzc(zzerVar7, iZzc);
                                    this.zzs += iZzc;
                                    if (zzgm.zzd(bArrZzi, 4, iZzc, zzvVar)) {
                                        this.zzu = true;
                                    }
                                }
                            }
                            i3 = i20;
                            iZzc = 0;
                            zzaevVar.zzc(bArrZzi, i22, i3);
                            this.zzr += i3;
                            zzerVar7.zzh(0);
                            iZzB = zzerVar7.zzB();
                            if (iZzB >= 0) {
                                throw zzat.zzb("Invalid NAL length", null);
                            }
                            this.zzt = iZzB - iZzc;
                            zzer zzerVar9 = this.zzd;
                            zzerVar9.zzh(0);
                            zzaghVar.zzc(zzerVar9, 4);
                            this.zzs += 4;
                            if (iZzc > 0) {
                                zzaghVar.zzc(zzerVar7, iZzc);
                                this.zzs += iZzc;
                                if (zzgm.zzd(bArrZzi, 4, iZzc, zzvVar)) {
                                    this.zzu = true;
                                }
                            }
                        } else {
                            iArr = iArr2;
                            int iZza2 = zzaghVar.zza(zzaevVar, i23, false);
                            this.zzr += iZza2;
                            this.zzs += iZza2;
                            this.zzt -= iZza2;
                        }
                        iArr2 = iArr;
                    }
                }
                long j18 = zzalfVar2.zzf[i17];
                int i24 = zzalfVar2.zzg[i17];
                if (!this.zzu) {
                    i24 |= 67108864;
                }
                if (zzagiVar != null) {
                    zzagiVar.zzc(zzaghVar, j18, i24, i19, 0, null);
                    if (i17 + 1 == zzalfVar2.zzb) {
                        zzagiVar.zzd(zzaghVar, null);
                    }
                } else {
                    zzaghVar.zze(j18, i24, i19, 0, null);
                }
                zzakvVar2.zze++;
                this.zzq = -1;
                this.zzr = 0;
                this.zzs = 0;
                this.zzt = 0;
                this.zzu = false;
                return 0;
            }
            long j19 = this.zzn - ((long) this.zzo);
            long jZzn4 = zzaevVar.zzn() + j19;
            zzer zzerVar10 = this.zzp;
            if (zzerVar10 != null) {
                zzaevVar.zzc(zzerVar10.zzi(), this.zzo, (int) j19);
                if (this.zzm == 1718909296) {
                    this.zzv = true;
                    zzerVar10.zzh(8);
                    int iZzm = zzm(zzerVar10.zzB());
                    if (iZzm == 0) {
                        zzerVar10.zzk(4);
                        do {
                            if (zzerVar10.zzd() <= 0) {
                                iZzm = 0;
                                break;
                            }
                            iZzm = zzm(zzerVar10.zzB());
                        } while (iZzm == 0);
                    }
                    this.zzA = iZzm;
                } else {
                    ArrayDeque arrayDeque = this.zzh;
                    if (!arrayDeque.isEmpty()) {
                        ((zzfu) arrayDeque.peek()).zza(new zzfv(this.zzm, zzerVar10));
                    }
                }
            } else {
                if (!this.zzv && this.zzm == 1835295092) {
                    this.zzA = 1;
                }
                if (j19 < 262144) {
                    zzaevVar.zzf((int) j19);
                } else {
                    zzafvVar.zza = zzaevVar.zzn() + j19;
                    z = true;
                }
                zzk(jZzn4);
                if (!z && this.zzl != 2) {
                    return 1;
                }
            }
            z = false;
            zzk(jZzn4);
            if (!z) {
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zze(long j, long j2) {
        this.zzh.clear();
        this.zzo = 0;
        this.zzq = -1;
        this.zzr = 0;
        this.zzs = 0;
        this.zzt = 0;
        this.zzu = false;
        if (j == 0) {
            if (this.zzl != 3) {
                zzj();
                return;
            } else {
                this.zzi.zza();
                this.zzj.clear();
                return;
            }
        }
        for (zzakv zzakvVar : this.zzy) {
            zzalf zzalfVar = zzakvVar.zzb;
            int iZza = zzalfVar.zza(j2);
            if (iZza == -1) {
                iZza = zzalfVar.zzb(j2);
            }
            zzakvVar.zze = iZza;
            zzagi zzagiVar = zzakvVar.zzd;
            if (zzagiVar != null) {
                zzagiVar.zza();
            }
        }
    }

    public zzakw(zzamd zzamdVar, int i) {
        this.zzb = zzamdVar;
        this.zzc = i;
        this.zzk = zzguf.zzi();
        this.zzl = (i & 4) != 0 ? 3 : 0;
        this.zzi = new zzala();
        this.zzj = new ArrayList();
        this.zzg = new zzer(16);
        this.zzh = new ArrayDeque();
        this.zzd = new zzer(zzgm.zza);
        this.zze = new zzer(6);
        this.zzf = new zzer();
        this.zzq = -1;
        this.zzx = zzaex.zza;
        this.zzy = new zzakv[0];
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    public final void zzf() {
    }
}
