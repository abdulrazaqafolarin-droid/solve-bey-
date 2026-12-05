package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzakh {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb;

    static {
        String str = zzfj.zza;
        zzb = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static int zza(int i) {
        return (i >> 24) & 255;
    }

    /* JADX WARN: Code duplicated, block: B:296:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:299:0x0646  */
    /* JADX WARN: Code duplicated, block: B:304:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:306:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:308:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:309:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:311:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:313:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:315:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:316:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:318:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:319:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:323:0x0732  */
    /* JADX WARN: Code duplicated, block: B:325:0x073f  */
    /* JADX WARN: Code duplicated, block: B:328:0x0763  */
    /* JADX WARN: Code duplicated, block: B:329:0x0765  */
    /* JADX WARN: Code duplicated, block: B:331:0x076b  */
    /* JADX WARN: Code duplicated, block: B:332:0x076f  */
    /* JADX WARN: Code duplicated, block: B:335:0x0780  */
    /* JADX WARN: Code duplicated, block: B:337:0x0785  */
    /* JADX WARN: Code duplicated, block: B:339:0x0788  */
    /* JADX WARN: Code duplicated, block: B:342:0x079c  */
    /* JADX WARN: Code duplicated, block: B:343:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:346:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:348:0x07de  */
    /* JADX WARN: Code duplicated, block: B:350:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:352:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:355:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:356:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:360:0x080b  */
    /* JADX WARN: Code duplicated, block: B:362:0x084f  */
    /* JADX WARN: Code duplicated, block: B:364:0x0854  */
    /* JADX WARN: Code duplicated, block: B:366:0x0864  */
    /* JADX WARN: Code duplicated, block: B:368:0x086d  */
    /* JADX WARN: Code duplicated, block: B:370:0x0871  */
    /* JADX WARN: Code duplicated, block: B:373:0x0889  */
    /* JADX WARN: Code duplicated, block: B:374:0x088b  */
    /* JADX WARN: Code duplicated, block: B:377:0x0896 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:378:0x0898  */
    /* JADX WARN: Code duplicated, block: B:379:0x089a  */
    /* JADX WARN: Code duplicated, block: B:383:0x08a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:384:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:385:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:389:0x08b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:390:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:391:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:395:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:396:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:399:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:400:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:403:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:404:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:406:0x0913  */
    /* JADX WARN: Code duplicated, block: B:408:0x0919  */
    /* JADX WARN: Code duplicated, block: B:411:0x092a  */
    /* JADX WARN: Code duplicated, block: B:413:0x0933  */
    /* JADX WARN: Code duplicated, block: B:414:0x0937  */
    /* JADX WARN: Code duplicated, block: B:417:0x0948  */
    /* JADX WARN: Code duplicated, block: B:420:0x0957  */
    /* JADX WARN: Code duplicated, block: B:422:0x0960  */
    /* JADX WARN: Code duplicated, block: B:423:0x0962  */
    /* JADX WARN: Code duplicated, block: B:428:0x0981  */
    /* JADX WARN: Code duplicated, block: B:430:0x0985  */
    /* JADX WARN: Code duplicated, block: B:433:0x098a  */
    /* JADX WARN: Code duplicated, block: B:435:0x098d  */
    /* JADX WARN: Code duplicated, block: B:437:0x0991  */
    /* JADX WARN: Code duplicated, block: B:438:0x0993  */
    /* JADX WARN: Code duplicated, block: B:440:0x09a2 A[LOOP:7: B:418:0x0953->B:440:0x09a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:442:0x09ae  */
    /* JADX WARN: Code duplicated, block: B:446:0x09c7  */
    /* JADX WARN: Code duplicated, block: B:447:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:449:0x09d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:450:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:452:0x09db  */
    /* JADX WARN: Code duplicated, block: B:454:0x0a0b  */
    /* JADX WARN: Code duplicated, block: B:456:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:458:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:460:0x0a27  */
    /* JADX WARN: Code duplicated, block: B:461:0x0a37  */
    /* JADX WARN: Code duplicated, block: B:462:0x0a47  */
    /* JADX WARN: Code duplicated, block: B:464:0x0a59  */
    /* JADX WARN: Code duplicated, block: B:466:0x0a68  */
    /* JADX WARN: Code duplicated, block: B:470:0x0a72  */
    /* JADX WARN: Code duplicated, block: B:583:0x0da2  */
    /* JADX WARN: Code duplicated, block: B:584:0x0da4  */
    /* JADX WARN: Code duplicated, block: B:592:0x0dd0  */
    /* JADX WARN: Code duplicated, block: B:593:0x0de2  */
    /* JADX WARN: Code duplicated, block: B:596:0x0df1  */
    /* JADX WARN: Code duplicated, block: B:600:0x0e14  */
    /* JADX WARN: Code duplicated, block: B:601:0x0e1e  */
    /* JADX WARN: Code duplicated, block: B:603:0x0e81  */
    /* JADX WARN: Code duplicated, block: B:604:0x0e86  */
    /* JADX WARN: Code duplicated, block: B:607:0x0e9d  */
    /* JADX WARN: Code duplicated, block: B:608:0x0eb4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:609:0x0eb6  */
    /* JADX WARN: Code duplicated, block: B:624:0x0f53 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:625:0x0f55  */
    /* JADX WARN: Code duplicated, block: B:627:0x0f64  */
    /* JADX WARN: Code duplicated, block: B:628:0x0f6f  */
    /* JADX WARN: Code duplicated, block: B:631:0x0f90  */
    /* JADX WARN: Code duplicated, block: B:657:0x0749 A[EDGE_INSN: B:657:0x0749->B:327:0x0749 BREAK  A[LOOP:5: B:321:0x072e->B:598:0x0dfa], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:0x09a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:677:0x0971 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0171  */
    /* JADX WARN: Code duplicated, block: B:73:0x0173  */
    /* JADX WARN: Code duplicated, block: B:75:0x0177  */
    /* JADX WARN: Code duplicated, block: B:76:0x0179 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x017b  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0182 A[PHI: r2
  0x0182: PHI (r2v9 int) = (r2v10 int), (r2v6 int) binds: [B:86:0x018c, B:75:0x0177] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0187  */
    /* JADX WARN: Code duplicated, block: B:85:0x018a  */
    /* JADX WARN: Code duplicated, block: B:87:0x018e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0191  */
    public static List zzb(zzfu zzfuVar, zzafn zzafnVar, long j, @Nullable zzq zzqVar, boolean z, boolean z2, zzgqt zzgqtVar, boolean z3) throws zzat {
        int i;
        int i2;
        long jZzz;
        int i3;
        int i4;
        int i5;
        boolean z4;
        boolean z5;
        boolean z6;
        String str;
        long jZzt;
        String str2;
        String str3;
        ArrayList arrayList;
        int i6;
        zzalc zzalcVar;
        int i7;
        int i8;
        zzfu zzfuVar2;
        long[] jArr;
        long[] jArr2;
        zzv zzvVar;
        zzv zzvVarZzM;
        zzft zzftVar;
        zzap zzapVar;
        zzap zzapVar2;
        Pair pairZzn;
        int i9;
        char c;
        int i10;
        int i11;
        int i12;
        int iZzt;
        int iZzt2;
        int iZzg;
        zzq zzqVarZzb;
        int i13;
        String str4;
        String str5;
        int i14;
        zzq zzqVar2;
        float fZzH;
        zzgj zzgjVar;
        int i15;
        List listZzi;
        int i16;
        int i17;
        int i18;
        int iZzc;
        ByteBuffer byteBufferZzm;
        zzajw zzajwVarZzq;
        zzajy zzajyVar;
        int i19;
        int i20;
        byte[] bArrCopyOfRange;
        int i21;
        int i22;
        boolean z7;
        String str6;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        zzakd zzakdVar;
        int i28;
        zzt zztVar;
        byte[] bArrArray;
        int iZzg2;
        int iZzB;
        int i29;
        boolean z8;
        int iZzB2;
        int i30;
        int i31;
        String str7;
        int i32;
        zzakd zzakdVar2;
        int i33;
        int i34;
        byte[] bArr;
        zzfr zzfrVarZza;
        zzgj zzgjVar2;
        boolean z9;
        int i35;
        int i36;
        int iZzg3;
        zzajz zzajzVar;
        zzakg zzakgVar;
        boolean z10;
        int iZzB3;
        boolean z11;
        String str8;
        int iZzg4;
        int iZzB4;
        boolean z12;
        int iZzs;
        int i37;
        boolean z13;
        boolean z14;
        boolean z15;
        char c2;
        zzafo zzafoVarZzb;
        boolean z16;
        int i38;
        int i39;
        int i40;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        zzafo zzafoVarZza;
        boolean z23;
        int i41;
        boolean z24;
        zzadz zzadzVarZza;
        boolean z25;
        Pair pairZzr;
        String str9;
        zzguf zzgufVarZzj;
        long j2;
        boolean z26;
        boolean z27;
        ArrayList arrayList2;
        int i42;
        String str10 = "application/ttml+xml";
        String str11 = "BoxParsers";
        int i43 = 1835297121;
        int i44 = 4;
        int i45 = 8;
        ArrayList arrayList3 = new ArrayList();
        int i46 = 0;
        while (true) {
            List list = zzfuVar.zzc;
            if (i46 >= list.size()) {
                return arrayList3;
            }
            zzfu zzfuVar3 = (zzfu) list.get(i46);
            if (zzfuVar3.zzd != 1953653099) {
                i6 = i46;
                i42 = i43;
                arrayList2 = arrayList3;
                str = str10;
                i8 = i44;
                str3 = str11;
                i7 = i45;
            } else {
                zzfv zzfvVarZzc = zzfuVar.zzc(1836476516);
                zzfvVarZzc.getClass();
                zzfu zzfuVarZzd = zzfuVar3.zzd(i43);
                zzfuVarZzd.getClass();
                zzfv zzfvVarZzc2 = zzfuVarZzd.zzc(1751411826);
                zzfvVarZzc2.getClass();
                int iZzi = zzi(zzfvVarZzc2.zza);
                if (iZzi == 1936684398) {
                    i = 1;
                } else if (iZzi == 1986618469) {
                    i = 2;
                } else if (iZzi == 1952807028 || iZzi == 1935832172 || iZzi == 1937072756 || iZzi == 1668047728 || iZzi == 1937072752) {
                    i = 3;
                } else {
                    i = iZzi == 1835365473 ? 5 : -1;
                }
                if (i == -1) {
                    i6 = i46;
                    arrayList = arrayList3;
                    str = str10;
                    i8 = i44;
                    zzfuVar2 = zzfuVar3;
                    zzalcVar = null;
                    str3 = str11;
                    i7 = i45;
                } else {
                    zzfv zzfvVarZzc3 = zzfuVar3.zzc(1953196132);
                    zzfvVarZzc3.getClass();
                    zzer zzerVar = zzfvVarZzc3.zza;
                    zzerVar.zzh(i45);
                    int iZza = zza(zzerVar.zzB());
                    if (iZza != 0) {
                        i45 = 16;
                    }
                    zzerVar.zzk(i45);
                    int iZzB5 = zzerVar.zzB();
                    zzerVar.zzk(i44);
                    int iZzg5 = zzerVar.zzg();
                    int i47 = 0;
                    while (true) {
                        int i48 = iZza == 0 ? 4 : 8;
                        i2 = iZzB5;
                        if (i47 >= i48) {
                            zzerVar.zzk(i48);
                        } else {
                            if (zzerVar.zzi()[iZzg5 + i47] != -1) {
                                jZzz = iZza == 0 ? zzerVar.zzz() : zzerVar.zzJ();
                                if (jZzz != 0) {
                                    i3 = 10;
                                    break;
                                }
                                break;
                            }
                            i47++;
                            iZzB5 = i2;
                        }
                        i3 = 10;
                        jZzz = -9223372036854775807L;
                        break;
                    }
                    zzerVar.zzk(i3);
                    int iZzt3 = zzerVar.zzt();
                    zzerVar.zzk(4);
                    int iZzB6 = zzerVar.zzB();
                    int iZzB7 = zzerVar.zzB();
                    zzerVar.zzk(4);
                    int iZzB8 = zzerVar.zzB();
                    int iZzB9 = zzerVar.zzB();
                    if (iZzB6 != 0) {
                        if (iZzB6 == 0) {
                            if (iZzB7 == -65536) {
                                if (iZzB8 != 65536) {
                                    if (iZzB8 == -65536) {
                                        if (iZzB9 == 0) {
                                            z6 = false;
                                        } else {
                                            z6 = true;
                                        }
                                        z4 = z6;
                                        z5 = true;
                                        iZzB8 = -65536;
                                    }
                                    iZzB7 = -65536;
                                } else {
                                    if (iZzB9 == 0) {
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                    }
                                    z5 = true;
                                }
                                if (z5 != z4) {
                                    i5 = 270;
                                } else {
                                    iZzB7 = -65536;
                                }
                            }
                            i4 = 0;
                        } else {
                            i4 = iZzB6;
                        }
                        i5 = ((i4 != -65536 || i4 == 65536) && iZzB7 == 0 && iZzB8 == 0 && iZzB9 == -65536) ? 180 : 0;
                    } else {
                        if (iZzB7 == 65536) {
                            if (iZzB8 == -65536) {
                                z26 = true;
                                z27 = iZzB9 != 0;
                            } else if (iZzB8 == 65536) {
                                z27 = iZzB9 != 0;
                                iZzB8 = 65536;
                                z26 = true;
                            } else {
                                iZzB7 = 65536;
                            }
                            if (z26 != z27) {
                                i5 = 90;
                            } else {
                                iZzB7 = 65536;
                            }
                        }
                        iZzB6 = 0;
                        if (iZzB6 == 0) {
                            if (iZzB7 == -65536) {
                                if (iZzB8 != 65536) {
                                    if (iZzB8 == -65536) {
                                        if (iZzB9 == 0) {
                                            z6 = false;
                                        } else {
                                            z6 = true;
                                        }
                                        z4 = z6;
                                        z5 = true;
                                        iZzB8 = -65536;
                                    }
                                    iZzB7 = -65536;
                                } else {
                                    if (iZzB9 == 0) {
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                    }
                                    z5 = true;
                                }
                                if (z5 != z4) {
                                    i5 = 270;
                                } else {
                                    iZzB7 = -65536;
                                }
                            }
                            i4 = 0;
                        } else {
                            i4 = iZzB6;
                        }
                        if (i4 != -65536) {
                        }
                    }
                    zzerVar.zzk(16);
                    short sZzv = zzerVar.zzv();
                    zzerVar.zzk(2);
                    short sZzv2 = zzerVar.zzv();
                    long j3 = j == -9223372036854775807L ? jZzz : j;
                    long j4 = zzd(zzfvVarZzc.zza).zzc;
                    long jZzt2 = j3 == -9223372036854775807L ? -9223372036854775807L : zzfj.zzt(j3, 1000000L, j4, RoundingMode.DOWN);
                    zzfu zzfuVarZzd2 = zzfuVarZzd.zzd(1835626086);
                    zzfuVarZzd2.getClass();
                    zzfu zzfuVarZzd3 = zzfuVarZzd2.zzd(1937007212);
                    zzfuVarZzd3.getClass();
                    zzfv zzfvVarZzc4 = zzfuVarZzd.zzc(1835296868);
                    zzfvVarZzc4.getClass();
                    zzer zzerVar2 = zzfvVarZzc4.zza;
                    zzerVar2.zzh(8);
                    int iZza2 = zza(zzerVar2.zzB());
                    zzerVar2.zzk(iZza2 != 0 ? 16 : 8);
                    str = str10;
                    long jZzz2 = zzerVar2.zzz();
                    int iZzg6 = zzerVar2.zzg();
                    int i49 = i46;
                    int i50 = 0;
                    while (true) {
                        int i51 = iZza2 == 0 ? 4 : 8;
                        if (i50 >= i51) {
                            zzerVar2.zzk(i51);
                        } else {
                            if (zzerVar2.zzi()[iZzg6 + i50] != -1) {
                                long jZzz3 = iZza2 == 0 ? zzerVar2.zzz() : zzerVar2.zzJ();
                                if (jZzz3 != 0) {
                                    jZzt = zzfj.zzt(jZzz3, 1000000L, jZzz2, RoundingMode.DOWN);
                                    break;
                                }
                                break;
                            }
                            i50++;
                            j4 = j4;
                        }
                        jZzt = -9223372036854775807L;
                        break;
                    }
                    int iZzt4 = zzerVar2.zzt();
                    ArrayList arrayList4 = arrayList3;
                    int i52 = i;
                    int i53 = 3;
                    char c3 = 2;
                    char[] cArr = {(char) (((iZzt4 >> 10) & 31) + 96), (char) (((iZzt4 >> 5) & 31) + 96), (char) ((iZzt4 & 31) + 96)};
                    int i54 = 0;
                    while (true) {
                        if (i54 >= i53) {
                            str2 = new String(cArr);
                            break;
                        }
                        char c4 = cArr[i54];
                        if (c4 < 'a' || c4 > 'z') {
                            str2 = null;
                            break;
                        }
                        i54++;
                        i53 = 3;
                    }
                    zzfv zzfvVarZzc5 = zzfuVarZzd3.zzc(1937011556);
                    if (zzfvVarZzc5 == null) {
                        zzee.zzc(str11, "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                        str3 = str11;
                        zzfuVar2 = zzfuVar3;
                        arrayList = arrayList4;
                        i6 = i49;
                        zzalcVar = null;
                        i7 = 8;
                        i8 = 4;
                    } else {
                        String strZzc = zzaka.zzc(jZzz2, jZzt, str2);
                        zzer zzerVar3 = zzfvVarZzc5.zza;
                        zzerVar3.zzh(12);
                        int iZzB10 = zzerVar3.zzB();
                        zzakd zzakdVar3 = new zzakd(iZzB10);
                        int i55 = 0;
                        while (i55 < iZzB10) {
                            int iZzg7 = zzerVar3.zzg();
                            zzfu zzfuVar4 = zzfuVar3;
                            int iZzB11 = zzerVar3.zzB();
                            String str12 = "childAtomSize must be positive";
                            zzaey.zza(iZzB11 > 0, "childAtomSize must be positive");
                            int iZzB12 = zzerVar3.zzB();
                            int i56 = iZzB10;
                            if (iZzB12 == 1635148593 || iZzB12 == 1635148595 || iZzB12 == 1701733238) {
                                i9 = 1831958048;
                                c = '\n';
                                i10 = 16;
                                zzerVar3.zzh(iZzg7 + 16);
                                zzerVar3.zzk(i10);
                                iZzt = zzerVar3.zzt();
                                iZzt2 = zzerVar3.zzt();
                                zzerVar3.zzk(50);
                                iZzg = zzerVar3.zzg();
                                if (iZzB12 == 1701733238) {
                                    pairZzr = zzr(zzerVar3, iZzg7, iZzB11);
                                    if (pairZzr != null) {
                                        int iIntValue = ((Integer) pairZzr.first).intValue();
                                        if (zzqVar == null) {
                                            zzqVarZzb = null;
                                        } else {
                                            zzqVarZzb = zzqVar.zzb(((zzald) pairZzr.second).zzb);
                                        }
                                        zzakdVar3.zza[i55] = (zzald) pairZzr.second;
                                        iZzB12 = iIntValue;
                                    } else {
                                        zzakdVar3 = zzakdVar3;
                                        iZzB12 = 1701733238;
                                        zzqVarZzb = zzqVar;
                                    }
                                    zzerVar3.zzh(iZzg);
                                } else {
                                    zzakdVar3 = zzakdVar3;
                                    zzqVarZzb = zzqVar;
                                }
                                if (iZzB12 == i9) {
                                    i13 = iZzB12;
                                    str4 = "video/mpeg";
                                } else {
                                    i13 = 1211250227;
                                    if (iZzB12 == 1211250227) {
                                        str4 = "video/3gpp";
                                    } else {
                                        i13 = iZzB12;
                                        str4 = null;
                                    }
                                }
                                str5 = str4;
                                i14 = i13;
                                zzqVar2 = zzqVarZzb;
                                fZzH = 1.0f;
                                i55 = i55;
                                zzgjVar = null;
                                i15 = 8;
                                listZzi = null;
                                i16 = 8;
                                i17 = -1;
                                i18 = -1;
                                iZzc = -1;
                                byteBufferZzm = null;
                                zzajwVarZzq = null;
                                zzajyVar = null;
                                i19 = -1;
                                i20 = -1;
                                bArrCopyOfRange = null;
                                i21 = -1;
                                i22 = -1;
                                z7 = false;
                                str6 = null;
                                i23 = iZzg;
                                i24 = -1;
                                while (i23 - iZzg7 < iZzB11) {
                                    zzerVar3.zzh(i23);
                                    iZzg2 = zzerVar3.zzg();
                                    iZzB = zzerVar3.zzB();
                                    if (iZzB == 0) {
                                        i29 = iZzB;
                                    } else {
                                        if (zzerVar3.zzg() - iZzg7 == iZzB11) {
                                            break;
                                        }
                                        i29 = 0;
                                    }
                                    if (i29 > 0) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    zzaey.zza(z8, str12);
                                    iZzB2 = zzerVar3.zzB();
                                    int i57 = iZzB11;
                                    if (iZzB2 == 1635148611) {
                                        int i58 = iZzg2 + 8;
                                        if (str5 == null) {
                                            z24 = true;
                                        } else {
                                            z24 = false;
                                        }
                                        zzaey.zza(z24, null);
                                        zzerVar3.zzh(i58);
                                        zzadzVarZza = zzadz.zza(zzerVar3);
                                        listZzi = zzadzVarZza.zza;
                                        zzakdVar3.zzc = zzadzVarZza.zzb;
                                        if (z7) {
                                            z25 = true;
                                        } else {
                                            fZzH = zzadzVarZza.zzk;
                                            z25 = false;
                                        }
                                        String str13 = zzadzVarZza.zzl;
                                        int i59 = zzadzVarZza.zzj;
                                        i18 = zzadzVarZza.zzg;
                                        int i60 = zzadzVarZza.zzh;
                                        int i61 = zzadzVarZza.zzi;
                                        int i62 = zzadzVarZza.zze;
                                        i31 = zzadzVarZza.zzf;
                                        str7 = str12;
                                        z7 = z25;
                                        str6 = str13;
                                        i33 = i24;
                                        zzakdVar2 = zzakdVar3;
                                        i17 = i60;
                                        iZzc = i61;
                                        i32 = i62;
                                        str5 = "video/avc";
                                        i34 = i14;
                                        i20 = i59;
                                    } else {
                                        i30 = i24;
                                        if (iZzB2 == 1752589123) {
                                            int i63 = iZzg2 + 8;
                                            if (str5 == null) {
                                                z22 = true;
                                            } else {
                                                z22 = false;
                                            }
                                            zzaey.zza(z22, null);
                                            zzerVar3.zzh(i63);
                                            zzafoVarZza = zzafo.zza(zzerVar3);
                                            List list2 = zzafoVarZza.zza;
                                            zzakdVar3.zzc = zzafoVarZza.zzb;
                                            if (z7) {
                                                z23 = true;
                                            } else {
                                                fZzH = zzafoVarZza.zzl;
                                                z23 = false;
                                            }
                                            int i64 = zzafoVarZza.zzm;
                                            int i65 = zzafoVarZza.zzc;
                                            String str14 = zzafoVarZza.zzn;
                                            i41 = zzafoVarZza.zzk;
                                            if (i41 == -1) {
                                                i41 = i30;
                                            }
                                            int i66 = zzafoVarZza.zzd;
                                            int i67 = zzafoVarZza.zze;
                                            int i68 = zzafoVarZza.zzh;
                                            int i69 = zzafoVarZza.zzi;
                                            int i70 = zzafoVarZza.zzj;
                                            int i71 = zzafoVarZza.zzf;
                                            int i72 = zzafoVarZza.zzg;
                                            zzgjVar = zzafoVarZza.zzo;
                                            i31 = i72;
                                            str7 = str12;
                                            z7 = z23;
                                            str6 = str14;
                                            zzakdVar2 = zzakdVar3;
                                            i33 = i41;
                                            i22 = i66;
                                            i18 = i68;
                                            i17 = i69;
                                            listZzi = list2;
                                            i32 = i71;
                                            str5 = "video/hevc";
                                            i34 = i14;
                                            str11 = str11;
                                            i20 = i64;
                                            i19 = i65;
                                            i21 = i67;
                                            iZzc = i70;
                                        } else if (iZzB2 == 1818785347) {
                                            int i73 = iZzg2 + 8;
                                            zzaey.zza("video/hevc".equals(str5), "lhvC must follow hvcC atom");
                                            if (zzgjVar != null) {
                                                c2 = 2;
                                                boolean z28 = zzgjVar.zza.size() >= 2;
                                                zzaey.zza(z28, "must have at least two layers");
                                                zzerVar3.zzh(i73);
                                                zzgjVar.getClass();
                                                zzafoVarZzb = zzafo.zzb(zzerVar3, zzgjVar);
                                                if (zzakdVar3.zzc == zzafoVarZzb.zzb) {
                                                    z16 = true;
                                                } else {
                                                    z16 = false;
                                                }
                                                zzaey.zza(z16, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                                i38 = zzafoVarZzb.zzh;
                                                if (i38 != -1) {
                                                    if (i18 == i38) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = false;
                                                    }
                                                    zzaey.zza(z21, "colorSpace must be the same for both views");
                                                }
                                                i39 = zzafoVarZzb.zzi;
                                                if (i39 != -1) {
                                                    if (i17 == i39) {
                                                        z20 = true;
                                                    } else {
                                                        z20 = false;
                                                    }
                                                    zzaey.zza(z20, "colorRange must be the same for both views");
                                                }
                                                i40 = zzafoVarZzb.zzj;
                                                if (i40 != -1) {
                                                    if (iZzc == i40) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    zzaey.zza(z19, "colorTransfer must be the same for both views");
                                                }
                                                if (i16 == zzafoVarZzb.zzf) {
                                                    z17 = true;
                                                } else {
                                                    z17 = false;
                                                }
                                                zzaey.zza(z17, "bitdepthLuma must be the same for both views");
                                                if (i15 == zzafoVarZzb.zzg) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                zzaey.zza(z18, "bitdepthChroma must be the same for both views");
                                                if (listZzi != null) {
                                                    int i74 = zzguf.zzd;
                                                    zzguc zzgucVar = new zzguc();
                                                    zzgucVar.zzh(listZzi);
                                                    zzgucVar.zzh(zzafoVarZzb.zza);
                                                    listZzi = zzgucVar.zzi();
                                                } else {
                                                    zzaey.zza(false, "initializationData must be already set from hvcC atom");
                                                    listZzi = null;
                                                }
                                                i31 = i15;
                                                str7 = str12;
                                                str6 = zzafoVarZzb.zzn;
                                                i32 = i16;
                                                zzakdVar2 = zzakdVar3;
                                                i17 = i17;
                                                str5 = "video/mv-hevc";
                                                str11 = str11;
                                                i33 = i30;
                                                i34 = i14;
                                            } else {
                                                c2 = 2;
                                                zzgjVar = null;
                                            }
                                            zzaey.zza(z28, "must have at least two layers");
                                            zzerVar3.zzh(i73);
                                            zzgjVar.getClass();
                                            zzafoVarZzb = zzafo.zzb(zzerVar3, zzgjVar);
                                            if (zzakdVar3.zzc == zzafoVarZzb.zzb) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            zzaey.zza(z16, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                            i38 = zzafoVarZzb.zzh;
                                            if (i38 != -1) {
                                                if (i18 == i38) {
                                                    z21 = true;
                                                } else {
                                                    z21 = false;
                                                }
                                                zzaey.zza(z21, "colorSpace must be the same for both views");
                                            }
                                            i39 = zzafoVarZzb.zzi;
                                            if (i39 != -1) {
                                                if (i17 == i39) {
                                                    z20 = true;
                                                } else {
                                                    z20 = false;
                                                }
                                                zzaey.zza(z20, "colorRange must be the same for both views");
                                            }
                                            i40 = zzafoVarZzb.zzj;
                                            if (i40 != -1) {
                                                if (iZzc == i40) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                zzaey.zza(z19, "colorTransfer must be the same for both views");
                                            }
                                            if (i16 == zzafoVarZzb.zzf) {
                                                z17 = true;
                                            } else {
                                                z17 = false;
                                            }
                                            zzaey.zza(z17, "bitdepthLuma must be the same for both views");
                                            if (i15 == zzafoVarZzb.zzg) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            zzaey.zza(z18, "bitdepthChroma must be the same for both views");
                                            if (listZzi != null) {
                                                int i75 = zzguf.zzd;
                                                zzguc zzgucVar2 = new zzguc();
                                                zzgucVar2.zzh(listZzi);
                                                zzgucVar2.zzh(zzafoVarZzb.zza);
                                                listZzi = zzgucVar2.zzi();
                                            } else {
                                                zzaey.zza(false, "initializationData must be already set from hvcC atom");
                                                listZzi = null;
                                            }
                                            i31 = i15;
                                            str7 = str12;
                                            str6 = zzafoVarZzb.zzn;
                                            i32 = i16;
                                            zzakdVar2 = zzakdVar3;
                                            i17 = i17;
                                            str5 = "video/mv-hevc";
                                            str11 = str11;
                                            i33 = i30;
                                            i34 = i14;
                                        } else if (iZzB2 == 1986361461) {
                                            zzerVar3.zzh(iZzg2 + 8);
                                            iZzg3 = zzerVar3.zzg();
                                            zzajzVar = null;
                                            while (iZzg3 - iZzg2 < i29) {
                                                zzerVar3.zzh(iZzg3);
                                                iZzB3 = zzerVar3.zzB();
                                                if (iZzB3 > 0) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                zzaey.zza(z11, str12);
                                                int i76 = i15;
                                                if (zzerVar3.zzB() == 1702454643) {
                                                    zzerVar3.zzh(iZzg3 + 8);
                                                    iZzg4 = zzerVar3.zzg();
                                                    while (true) {
                                                        if (iZzg4 - iZzg3 < iZzB3) {
                                                            str8 = str12;
                                                            zzajzVar = null;
                                                            break;
                                                        }
                                                        zzerVar3.zzh(iZzg4);
                                                        iZzB4 = zzerVar3.zzB();
                                                        if (iZzB4 > 0) {
                                                            z12 = true;
                                                        } else {
                                                            z12 = false;
                                                        }
                                                        zzaey.zza(z12, str12);
                                                        str8 = str12;
                                                        if (zzerVar3.zzB() == 1937011305) {
                                                            zzerVar3.zzk(4);
                                                            iZzs = zzerVar3.zzs();
                                                            i37 = iZzs & 1;
                                                            if ((iZzs & 2) == 2) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = false;
                                                            }
                                                            if ((iZzs & 8) == 8) {
                                                                z14 = true;
                                                            } else {
                                                                z14 = false;
                                                            }
                                                            if (1 != i37) {
                                                                z15 = false;
                                                            } else {
                                                                z15 = true;
                                                            }
                                                            zzajzVar = new zzajz(new zzakc(z15, z13, z14));
                                                            break;
                                                        }
                                                        iZzg4 += iZzB4;
                                                        str12 = str8;
                                                    }
                                                } else {
                                                    str8 = str12;
                                                }
                                                iZzg3 += iZzB3;
                                                zzakdVar3 = zzakdVar3;
                                                i15 = i76;
                                                str12 = str8;
                                                i16 = i16;
                                            }
                                            i31 = i15;
                                            str7 = str12;
                                            i32 = i16;
                                            zzakdVar2 = zzakdVar3;
                                            if (zzajzVar == null) {
                                                zzakgVar = null;
                                            } else {
                                                zzakgVar = new zzakg(zzajzVar);
                                            }
                                            if (zzakgVar != null) {
                                                if (zzgjVar != null) {
                                                    z10 = true;
                                                    zzgjVar = null;
                                                } else if (zzgjVar.zza.size() >= 2) {
                                                    zzaey.zza(zzakgVar.zza(), "both eye views must be marked as available");
                                                    zzaey.zza(!zzakgVar.zzb().zza().zzc(), "for MV-HEVC, eye_views_reversed must be set to false");
                                                } else {
                                                    z10 = true;
                                                }
                                                if (i30 == -1) {
                                                    i17 = i17;
                                                    if (z10 != zzakgVar.zzb().zza().zzc()) {
                                                        i34 = i14;
                                                        str11 = str11;
                                                        i33 = 4;
                                                    } else {
                                                        i33 = 5;
                                                        i34 = i14;
                                                        str11 = str11;
                                                    }
                                                } else {
                                                    i33 = i30;
                                                    i17 = i17;
                                                    i34 = i14;
                                                }
                                            }
                                            i17 = i17;
                                            str11 = str11;
                                            i33 = i30;
                                            i34 = i14;
                                            zzgjVar2 = zzgjVar;
                                            zzgjVar = zzgjVar2;
                                        } else {
                                            i31 = i15;
                                            str7 = str12;
                                            i32 = i16;
                                            zzakdVar2 = zzakdVar3;
                                            i33 = i30;
                                            if (iZzB2 != 1685480259 || iZzB2 == 1685485123 || iZzB2 == 1685485379) {
                                                i33 = i33;
                                                i17 = i17;
                                                i34 = i14;
                                                str11 = str11;
                                                zzgj zzgjVar3 = zzgjVar;
                                                int i77 = i29 - 8;
                                                int i78 = iZzg2 + 8;
                                                bArr = new byte[i77];
                                                zzerVar3.zzm(bArr, 0, i77);
                                                if (listZzi != null) {
                                                    int i79 = zzguf.zzd;
                                                    zzguc zzgucVar3 = new zzguc();
                                                    zzgucVar3.zzh(listZzi);
                                                    zzgucVar3.zzf(bArr);
                                                    listZzi = zzgucVar3.zzi();
                                                } else {
                                                    zzaey.zza(false, "initializationData must already be set from hvcC or avcC atom");
                                                    listZzi = null;
                                                }
                                                zzerVar3.zzh(i78);
                                                zzfrVarZza = zzfr.zza(zzerVar3);
                                                if (zzfrVarZza != null) {
                                                    str6 = zzfrVarZza.zza;
                                                    str5 = "video/dolby-vision";
                                                }
                                                zzgjVar = zzgjVar3;
                                            } else if (iZzB2 == 1987076931) {
                                                int i80 = iZzg2 + 12;
                                                zzaey.zza(str5 == null, null);
                                                zzerVar3.zzh(i80);
                                                byte bZzs = (byte) zzerVar3.zzs();
                                                byte bZzs2 = (byte) zzerVar3.zzs();
                                                int iZzs2 = zzerVar3.zzs();
                                                int i81 = iZzs2 >> 4;
                                                int i82 = iZzs2 >> 1;
                                                int i83 = i14;
                                                String str15 = i83 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                                if (str15.equals("video/x-vnd.on2.vp9")) {
                                                    int i84 = zzdo.zza;
                                                    byte[] bArr2 = new byte[12];
                                                    i36 = 1;
                                                    bArr2[0] = 1;
                                                    bArr2[1] = 1;
                                                    bArr2[2] = bZzs;
                                                    bArr2[3] = 2;
                                                    bArr2[4] = 1;
                                                    bArr2[5] = bZzs2;
                                                    bArr2[6] = 3;
                                                    bArr2[7] = 1;
                                                    bArr2[8] = (byte) i81;
                                                    bArr2[9] = 4;
                                                    bArr2[c] = 1;
                                                    bArr2[11] = (byte) (i82 & 7);
                                                    listZzi = zzguf.zzj(bArr2);
                                                } else {
                                                    i36 = 1;
                                                }
                                                int i85 = iZzs2 & 1;
                                                int iZzs3 = zzerVar3.zzs();
                                                int iZzs4 = zzerVar3.zzs();
                                                int iZzb = zzi.zzb(iZzs3);
                                                int i86 = i36 != i85 ? 2 : 1;
                                                iZzc = zzi.zzc(iZzs4);
                                                i33 = i33;
                                                i34 = i83;
                                                i31 = i81;
                                                i32 = i31;
                                                i17 = i86;
                                                str5 = str15;
                                                str11 = str11;
                                                i18 = iZzb;
                                            } else {
                                                i34 = i14;
                                                if (iZzB2 == 1635135811) {
                                                    int i87 = i29 - 8;
                                                    byte[] bArr3 = new byte[i87];
                                                    zzerVar3.zzm(bArr3, 0, i87);
                                                    zzguf zzgufVarZzj2 = zzguf.zzj(bArr3);
                                                    zzerVar3.zzh(iZzg2 + 8);
                                                    zzi zziVarZzk = zzk(zzerVar3);
                                                    int i88 = zziVarZzk.zzf;
                                                    int i89 = zziVarZzk.zzg;
                                                    int i90 = zziVarZzk.zzb;
                                                    int i91 = zziVarZzk.zzc;
                                                    iZzc = zziVarZzk.zzd;
                                                    i32 = i88;
                                                    i31 = i89;
                                                    i33 = i33;
                                                    i34 = i34;
                                                    i17 = i91;
                                                    str5 = "video/av01";
                                                    listZzi = zzgufVarZzj2;
                                                    i18 = i90;
                                                } else if (iZzB2 == 1668050025) {
                                                    if (byteBufferZzm == null) {
                                                        byteBufferZzm = zzm();
                                                    }
                                                    ByteBuffer byteBuffer = byteBufferZzm;
                                                    byteBuffer.position(21);
                                                    byteBuffer.putShort(zzerVar3.zzv());
                                                    byteBuffer.putShort(zzerVar3.zzv());
                                                    byteBufferZzm = byteBuffer;
                                                } else if (iZzB2 == 1835295606) {
                                                    if (byteBufferZzm == null) {
                                                        byteBufferZzm = zzm();
                                                    }
                                                    ByteBuffer byteBuffer2 = byteBufferZzm;
                                                    short sZzv3 = zzerVar3.zzv();
                                                    short sZzv4 = zzerVar3.zzv();
                                                    short sZzv5 = zzerVar3.zzv();
                                                    short sZzv6 = zzerVar3.zzv();
                                                    short sZzv7 = zzerVar3.zzv();
                                                    zzgj zzgjVar4 = zzgjVar;
                                                    short sZzv8 = zzerVar3.zzv();
                                                    short sZzv9 = zzerVar3.zzv();
                                                    short sZzv10 = zzerVar3.zzv();
                                                    long jZzz4 = zzerVar3.zzz();
                                                    long jZzz5 = zzerVar3.zzz();
                                                    byteBuffer2.position(1);
                                                    byteBuffer2.putShort(sZzv7);
                                                    byteBuffer2.putShort(sZzv8);
                                                    byteBuffer2.putShort(sZzv3);
                                                    byteBuffer2.putShort(sZzv4);
                                                    byteBuffer2.putShort(sZzv5);
                                                    byteBuffer2.putShort(sZzv6);
                                                    byteBuffer2.putShort(sZzv9);
                                                    byteBuffer2.putShort(sZzv10);
                                                    byteBuffer2.putShort((short) (jZzz4 / 10000));
                                                    byteBuffer2.putShort((short) (jZzz5 / 10000));
                                                    byteBufferZzm = byteBuffer2;
                                                    zzgjVar = zzgjVar4;
                                                } else {
                                                    zzgjVar2 = zzgjVar;
                                                    i33 = i33;
                                                    i34 = i34;
                                                    i17 = i17;
                                                    if (iZzB2 == 1681012275) {
                                                        zzaey.zza(str5 == null, null);
                                                        str5 = "video/3gpp";
                                                    } else if (iZzB2 == 1702061171) {
                                                        zzaey.zza(str5 == null, null);
                                                        zzajy zzajyVarZzp = zzp(zzerVar3, iZzg2);
                                                        String strZza = zzajyVarZzp.zza();
                                                        byte[] bArrZzb = zzajyVarZzp.zzb();
                                                        if (bArrZzb != null) {
                                                            listZzi = zzguf.zzj(bArrZzb);
                                                        }
                                                        zzajyVar = zzajyVarZzp;
                                                        str5 = strZza;
                                                    } else if (iZzB2 == 1651798644) {
                                                        zzajwVarZzq = zzq(zzerVar3, iZzg2);
                                                    } else if (iZzB2 == 1885434736) {
                                                        zzerVar3.zzh(iZzg2 + 8);
                                                        fZzH = zzerVar3.zzH() / zzerVar3.zzH();
                                                        zzgjVar = zzgjVar2;
                                                        str11 = str11;
                                                        z7 = true;
                                                    } else if (iZzB2 == 1937126244) {
                                                        int i92 = iZzg2 + 8;
                                                        while (true) {
                                                            if (i92 - iZzg2 >= i29) {
                                                                bArrCopyOfRange = null;
                                                                break;
                                                            }
                                                            zzerVar3.zzh(i92);
                                                            int iZzB13 = zzerVar3.zzB() + i92;
                                                            if (zzerVar3.zzB() == 1886547818) {
                                                                bArrCopyOfRange = Arrays.copyOfRange(zzerVar3.zzi(), i92, iZzB13);
                                                                break;
                                                            }
                                                            i92 = iZzB13;
                                                        }
                                                    } else if (iZzB2 == 1936995172) {
                                                        int iZzs5 = zzerVar3.zzs();
                                                        zzerVar3.zzk(3);
                                                        if (iZzs5 == 0) {
                                                            int iZzs6 = zzerVar3.zzs();
                                                            if (iZzs6 == 0) {
                                                                zzgjVar = zzgjVar2;
                                                                str11 = str11;
                                                                i33 = 0;
                                                            } else if (iZzs6 == 1) {
                                                                zzgjVar = zzgjVar2;
                                                                str11 = str11;
                                                                i33 = 1;
                                                            } else if (iZzs6 == 2) {
                                                                zzgjVar = zzgjVar2;
                                                                str11 = str11;
                                                                i33 = 2;
                                                            } else if (iZzs6 == 3) {
                                                                i33 = 3;
                                                                zzgjVar = zzgjVar2;
                                                                str11 = str11;
                                                            }
                                                        }
                                                        zzgjVar = zzgjVar2;
                                                    } else if (iZzB2 == 1634760259) {
                                                        int i93 = i29 - 12;
                                                        byte[] bArr4 = new byte[i93];
                                                        zzerVar3.zzh(iZzg2 + 12);
                                                        zzerVar3.zzm(bArr4, 0, i93);
                                                        String strZzc2 = zzdo.zzc(bArr4);
                                                        zzguf zzgufVarZzj3 = zzguf.zzj(bArr4);
                                                        zzi zziVarZzl = zzl(new zzer(bArr4));
                                                        int i94 = zziVarZzl.zzf;
                                                        int i95 = zziVarZzl.zzg;
                                                        int i96 = zziVarZzl.zzb;
                                                        str6 = strZzc2;
                                                        listZzi = zzgufVarZzj3;
                                                        i32 = i94;
                                                        i31 = i95;
                                                        i17 = zziVarZzl.zzc;
                                                        str5 = "video/apv";
                                                        zzgjVar = zzgjVar2;
                                                        iZzc = zziVarZzl.zzd;
                                                        i18 = i96;
                                                    } else if (iZzB2 != 1668246642) {
                                                        zzgjVar = zzgjVar2;
                                                    } else if (i18 != -1) {
                                                        str11 = str11;
                                                        zzgjVar = zzgjVar2;
                                                    } else if (iZzc == -1) {
                                                        int iZzB14 = zzerVar3.zzB();
                                                        if (iZzB14 == 1852009592 || iZzB14 == 1852009571) {
                                                            str11 = str11;
                                                            int iZzt5 = zzerVar3.zzt();
                                                            int iZzt6 = zzerVar3.zzt();
                                                            zzerVar3.zzk(2);
                                                            int i97 = 19;
                                                            if (i29 == 19) {
                                                                z9 = (zzerVar3.zzs() & UserVerificationMethods.USER_VERIFY_PATTERN) != 0;
                                                                int iZzb2 = zzi.zzb(iZzt5);
                                                                if (true != z9) {
                                                                    i35 = 2;
                                                                } else {
                                                                    i35 = 1;
                                                                }
                                                                i17 = i35;
                                                                iZzc = zzi.zzc(iZzt6);
                                                                i29 = i97;
                                                                zzgjVar = zzgjVar2;
                                                                i18 = iZzb2;
                                                            } else {
                                                                i97 = i29;
                                                            }
                                                            int iZzb3 = zzi.zzb(iZzt5);
                                                            if (true != z9) {
                                                                i35 = 2;
                                                            } else {
                                                                i35 = 1;
                                                            }
                                                            i17 = i35;
                                                            iZzc = zzi.zzc(iZzt6);
                                                            i29 = i97;
                                                            zzgjVar = zzgjVar2;
                                                            i18 = iZzb3;
                                                        } else {
                                                            str11 = str11;
                                                            zzee.zzc(str11, "Unsupported color type: ".concat(zzfw.zze(iZzB14)));
                                                            i18 = -1;
                                                            iZzc = -1;
                                                            zzgjVar = zzgjVar2;
                                                        }
                                                    } else {
                                                        str11 = str11;
                                                        i18 = -1;
                                                        zzgjVar = zzgjVar2;
                                                    }
                                                    zzgjVar = zzgjVar2;
                                                }
                                            }
                                        }
                                        i23 += i29;
                                        str11 = str11;
                                        i14 = i34;
                                        iZzg7 = iZzg7;
                                        iZzB11 = i57;
                                        zzakdVar3 = zzakdVar2;
                                        i15 = i31;
                                        str12 = str7;
                                        i16 = i32;
                                        i17 = i17;
                                        i24 = i33;
                                    }
                                    i23 += i29;
                                    str11 = str11;
                                    i14 = i34;
                                    iZzg7 = iZzg7;
                                    iZzB11 = i57;
                                    zzakdVar3 = zzakdVar2;
                                    i15 = i31;
                                    str12 = str7;
                                    i16 = i32;
                                    i17 = i17;
                                    i24 = i33;
                                }
                                i25 = i15;
                                i26 = i16;
                                i27 = i24;
                                zzakdVar = zzakdVar3;
                                i28 = i17;
                                iZzg7 = iZzg7;
                                iZzB11 = iZzB11;
                                str11 = str11;
                                c3 = 2;
                                if (str5 == null) {
                                    i11 = i5;
                                    strZzc = strZzc;
                                    i12 = i2;
                                    zzakdVar3 = zzakdVar;
                                } else {
                                    zztVar = new zzt();
                                    i12 = i2;
                                    zztVar.zzb(i12);
                                    zztVar.zzm(str5);
                                    zztVar.zzj(str6);
                                    zztVar.zzt(iZzt);
                                    zztVar.zzu(iZzt2);
                                    zztVar.zzv(i22);
                                    zztVar.zzw(i21);
                                    zztVar.zzz(fZzH);
                                    i11 = i5;
                                    zztVar.zzy(i11);
                                    zztVar.zzA(bArrCopyOfRange);
                                    zztVar.zzB(i27);
                                    zztVar.zzp(listZzi);
                                    zztVar.zzo(i20);
                                    zztVar.zzD(i19);
                                    zztVar.zzq(zzqVar2);
                                    strZzc = strZzc;
                                    zztVar.zze(strZzc);
                                    zzh zzhVar = new zzh();
                                    zzhVar.zza(i18);
                                    zzhVar.zzb(i28);
                                    zzhVar.zzc(iZzc);
                                    if (byteBufferZzm != null) {
                                        bArrArray = byteBufferZzm.array();
                                    } else {
                                        bArrArray = null;
                                    }
                                    zzhVar.zzd(bArrArray);
                                    zzhVar.zze(i26);
                                    zzhVar.zzf(i25);
                                    zztVar.zzC(zzhVar.zzg());
                                    if (zzajwVarZzq != null) {
                                        zztVar.zzh(zzgxz.zzb(zzajwVarZzq.zza()));
                                        zztVar.zzi(zzgxz.zzb(zzajwVarZzq.zzb()));
                                    } else if (zzajyVar != null) {
                                        zztVar.zzh(zzgxz.zzb(zzajyVar.zzc()));
                                        zztVar.zzi(zzgxz.zzb(zzajyVar.zzd()));
                                    }
                                    zzakdVar3 = zzakdVar;
                                    zzakdVar3.zzb = zztVar.zzM();
                                }
                            } else if (iZzB12 == 1831958048) {
                                c = '\n';
                                i9 = 1831958048;
                                i10 = 16;
                                zzerVar3.zzh(iZzg7 + 16);
                                zzerVar3.zzk(i10);
                                iZzt = zzerVar3.zzt();
                                iZzt2 = zzerVar3.zzt();
                                zzerVar3.zzk(50);
                                iZzg = zzerVar3.zzg();
                                if (iZzB12 == 1701733238) {
                                    pairZzr = zzr(zzerVar3, iZzg7, iZzB11);
                                    if (pairZzr != null) {
                                        int iIntValue2 = ((Integer) pairZzr.first).intValue();
                                        if (zzqVar == null) {
                                            zzqVarZzb = null;
                                        } else {
                                            zzqVarZzb = zzqVar.zzb(((zzald) pairZzr.second).zzb);
                                        }
                                        zzakdVar3.zza[i55] = (zzald) pairZzr.second;
                                        iZzB12 = iIntValue2;
                                    } else {
                                        zzakdVar3 = zzakdVar3;
                                        iZzB12 = 1701733238;
                                        zzqVarZzb = zzqVar;
                                    }
                                    zzerVar3.zzh(iZzg);
                                } else {
                                    zzakdVar3 = zzakdVar3;
                                    zzqVarZzb = zzqVar;
                                }
                                if (iZzB12 == i9) {
                                    i13 = iZzB12;
                                    str4 = "video/mpeg";
                                } else {
                                    i13 = 1211250227;
                                    if (iZzB12 == 1211250227) {
                                        str4 = "video/3gpp";
                                    } else {
                                        i13 = iZzB12;
                                        str4 = null;
                                    }
                                }
                                str5 = str4;
                                i14 = i13;
                                zzqVar2 = zzqVarZzb;
                                fZzH = 1.0f;
                                i55 = i55;
                                zzgjVar = null;
                                i15 = 8;
                                listZzi = null;
                                i16 = 8;
                                i17 = -1;
                                i18 = -1;
                                iZzc = -1;
                                byteBufferZzm = null;
                                zzajwVarZzq = null;
                                zzajyVar = null;
                                i19 = -1;
                                i20 = -1;
                                bArrCopyOfRange = null;
                                i21 = -1;
                                i22 = -1;
                                z7 = false;
                                str6 = null;
                                i23 = iZzg;
                                i24 = -1;
                                while (i23 - iZzg7 < iZzB11) {
                                    zzerVar3.zzh(i23);
                                    iZzg2 = zzerVar3.zzg();
                                    iZzB = zzerVar3.zzB();
                                    if (iZzB == 0) {
                                        i29 = iZzB;
                                    } else {
                                        if (zzerVar3.zzg() - iZzg7 == iZzB11) {
                                            break;
                                            break;
                                        }
                                        i29 = 0;
                                    }
                                    if (i29 > 0) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    zzaey.zza(z8, str12);
                                    iZzB2 = zzerVar3.zzB();
                                    int i510 = iZzB11;
                                    if (iZzB2 == 1635148611) {
                                        int i511 = iZzg2 + 8;
                                        if (str5 == null) {
                                            z24 = true;
                                        } else {
                                            z24 = false;
                                        }
                                        zzaey.zza(z24, null);
                                        zzerVar3.zzh(i511);
                                        zzadzVarZza = zzadz.zza(zzerVar3);
                                        listZzi = zzadzVarZza.zza;
                                        zzakdVar3.zzc = zzadzVarZza.zzb;
                                        if (z7) {
                                            fZzH = zzadzVarZza.zzk;
                                            z25 = false;
                                        } else {
                                            z25 = true;
                                        }
                                        String str16 = zzadzVarZza.zzl;
                                        int i512 = zzadzVarZza.zzj;
                                        i18 = zzadzVarZza.zzg;
                                        int i610 = zzadzVarZza.zzh;
                                        int i611 = zzadzVarZza.zzi;
                                        int i612 = zzadzVarZza.zze;
                                        i31 = zzadzVarZza.zzf;
                                        str7 = str12;
                                        z7 = z25;
                                        str6 = str16;
                                        i33 = i24;
                                        zzakdVar2 = zzakdVar3;
                                        i17 = i610;
                                        iZzc = i611;
                                        i32 = i612;
                                        str5 = "video/avc";
                                        i34 = i14;
                                        i20 = i512;
                                    } else {
                                        i30 = i24;
                                        if (iZzB2 == 1752589123) {
                                            int i613 = iZzg2 + 8;
                                            if (str5 == null) {
                                                z22 = true;
                                            } else {
                                                z22 = false;
                                            }
                                            zzaey.zza(z22, null);
                                            zzerVar3.zzh(i613);
                                            zzafoVarZza = zzafo.zza(zzerVar3);
                                            List list3 = zzafoVarZza.zza;
                                            zzakdVar3.zzc = zzafoVarZza.zzb;
                                            if (z7) {
                                                fZzH = zzafoVarZza.zzl;
                                                z23 = false;
                                            } else {
                                                z23 = true;
                                            }
                                            int i614 = zzafoVarZza.zzm;
                                            int i615 = zzafoVarZza.zzc;
                                            String str17 = zzafoVarZza.zzn;
                                            i41 = zzafoVarZza.zzk;
                                            if (i41 == -1) {
                                                i41 = i30;
                                            }
                                            int i616 = zzafoVarZza.zzd;
                                            int i617 = zzafoVarZza.zze;
                                            int i618 = zzafoVarZza.zzh;
                                            int i619 = zzafoVarZza.zzi;
                                            int i710 = zzafoVarZza.zzj;
                                            int i711 = zzafoVarZza.zzf;
                                            int i712 = zzafoVarZza.zzg;
                                            zzgjVar = zzafoVarZza.zzo;
                                            i31 = i712;
                                            str7 = str12;
                                            z7 = z23;
                                            str6 = str17;
                                            zzakdVar2 = zzakdVar3;
                                            i33 = i41;
                                            i22 = i616;
                                            i18 = i618;
                                            i17 = i619;
                                            listZzi = list3;
                                            i32 = i711;
                                            str5 = "video/hevc";
                                            i34 = i14;
                                            str11 = str11;
                                            i20 = i614;
                                            i19 = i615;
                                            i21 = i617;
                                            iZzc = i710;
                                        } else if (iZzB2 == 1818785347) {
                                            int i713 = iZzg2 + 8;
                                            zzaey.zza("video/hevc".equals(str5), "lhvC must follow hvcC atom");
                                            if (zzgjVar != null) {
                                                c2 = 2;
                                                if (zzgjVar.zza.size() >= 2) {
                                                }
                                                zzaey.zza(z28, "must have at least two layers");
                                                zzerVar3.zzh(i713);
                                                zzgjVar.getClass();
                                                zzafoVarZzb = zzafo.zzb(zzerVar3, zzgjVar);
                                                if (zzakdVar3.zzc == zzafoVarZzb.zzb) {
                                                    z16 = true;
                                                } else {
                                                    z16 = false;
                                                }
                                                zzaey.zza(z16, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                                i38 = zzafoVarZzb.zzh;
                                                if (i38 != -1) {
                                                    if (i18 == i38) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = false;
                                                    }
                                                    zzaey.zza(z21, "colorSpace must be the same for both views");
                                                }
                                                i39 = zzafoVarZzb.zzi;
                                                if (i39 != -1) {
                                                    if (i17 == i39) {
                                                        z20 = true;
                                                    } else {
                                                        z20 = false;
                                                    }
                                                    zzaey.zza(z20, "colorRange must be the same for both views");
                                                }
                                                i40 = zzafoVarZzb.zzj;
                                                if (i40 != -1) {
                                                    if (iZzc == i40) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    zzaey.zza(z19, "colorTransfer must be the same for both views");
                                                }
                                                if (i16 == zzafoVarZzb.zzf) {
                                                    z17 = true;
                                                } else {
                                                    z17 = false;
                                                }
                                                zzaey.zza(z17, "bitdepthLuma must be the same for both views");
                                                if (i15 == zzafoVarZzb.zzg) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                zzaey.zza(z18, "bitdepthChroma must be the same for both views");
                                                if (listZzi != null) {
                                                    int i714 = zzguf.zzd;
                                                    zzguc zzgucVar4 = new zzguc();
                                                    zzgucVar4.zzh(listZzi);
                                                    zzgucVar4.zzh(zzafoVarZzb.zza);
                                                    listZzi = zzgucVar4.zzi();
                                                } else {
                                                    zzaey.zza(false, "initializationData must be already set from hvcC atom");
                                                    listZzi = null;
                                                }
                                                i31 = i15;
                                                str7 = str12;
                                                str6 = zzafoVarZzb.zzn;
                                                i32 = i16;
                                                zzakdVar2 = zzakdVar3;
                                                i17 = i17;
                                                str5 = "video/mv-hevc";
                                                str11 = str11;
                                                i33 = i30;
                                                i34 = i14;
                                            } else {
                                                c2 = 2;
                                                zzgjVar = null;
                                            }
                                            zzaey.zza(z28, "must have at least two layers");
                                            zzerVar3.zzh(i713);
                                            zzgjVar.getClass();
                                            zzafoVarZzb = zzafo.zzb(zzerVar3, zzgjVar);
                                            if (zzakdVar3.zzc == zzafoVarZzb.zzb) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            zzaey.zza(z16, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                            i38 = zzafoVarZzb.zzh;
                                            if (i38 != -1) {
                                                if (i18 == i38) {
                                                    z21 = true;
                                                } else {
                                                    z21 = false;
                                                }
                                                zzaey.zza(z21, "colorSpace must be the same for both views");
                                            }
                                            i39 = zzafoVarZzb.zzi;
                                            if (i39 != -1) {
                                                if (i17 == i39) {
                                                    z20 = true;
                                                } else {
                                                    z20 = false;
                                                }
                                                zzaey.zza(z20, "colorRange must be the same for both views");
                                            }
                                            i40 = zzafoVarZzb.zzj;
                                            if (i40 != -1) {
                                                if (iZzc == i40) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                zzaey.zza(z19, "colorTransfer must be the same for both views");
                                            }
                                            if (i16 == zzafoVarZzb.zzf) {
                                                z17 = true;
                                            } else {
                                                z17 = false;
                                            }
                                            zzaey.zza(z17, "bitdepthLuma must be the same for both views");
                                            if (i15 == zzafoVarZzb.zzg) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            zzaey.zza(z18, "bitdepthChroma must be the same for both views");
                                            if (listZzi != null) {
                                                int i715 = zzguf.zzd;
                                                zzguc zzgucVar5 = new zzguc();
                                                zzgucVar5.zzh(listZzi);
                                                zzgucVar5.zzh(zzafoVarZzb.zza);
                                                listZzi = zzgucVar5.zzi();
                                            } else {
                                                zzaey.zza(false, "initializationData must be already set from hvcC atom");
                                                listZzi = null;
                                            }
                                            i31 = i15;
                                            str7 = str12;
                                            str6 = zzafoVarZzb.zzn;
                                            i32 = i16;
                                            zzakdVar2 = zzakdVar3;
                                            i17 = i17;
                                            str5 = "video/mv-hevc";
                                            str11 = str11;
                                            i33 = i30;
                                            i34 = i14;
                                        } else if (iZzB2 == 1986361461) {
                                            zzerVar3.zzh(iZzg2 + 8);
                                            iZzg3 = zzerVar3.zzg();
                                            zzajzVar = null;
                                            while (iZzg3 - iZzg2 < i29) {
                                                zzerVar3.zzh(iZzg3);
                                                iZzB3 = zzerVar3.zzB();
                                                if (iZzB3 > 0) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                zzaey.zza(z11, str12);
                                                int i716 = i15;
                                                if (zzerVar3.zzB() == 1702454643) {
                                                    zzerVar3.zzh(iZzg3 + 8);
                                                    iZzg4 = zzerVar3.zzg();
                                                    while (true) {
                                                        if (iZzg4 - iZzg3 < iZzB3) {
                                                            str8 = str12;
                                                            zzajzVar = null;
                                                            break;
                                                            break;
                                                        }
                                                        zzerVar3.zzh(iZzg4);
                                                        iZzB4 = zzerVar3.zzB();
                                                        if (iZzB4 > 0) {
                                                            z12 = true;
                                                        } else {
                                                            z12 = false;
                                                        }
                                                        zzaey.zza(z12, str12);
                                                        str8 = str12;
                                                        if (zzerVar3.zzB() == 1937011305) {
                                                            zzerVar3.zzk(4);
                                                            iZzs = zzerVar3.zzs();
                                                            i37 = iZzs & 1;
                                                            if ((iZzs & 2) == 2) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = false;
                                                            }
                                                            if ((iZzs & 8) == 8) {
                                                                z14 = true;
                                                            } else {
                                                                z14 = false;
                                                            }
                                                            if (1 != i37) {
                                                                z15 = false;
                                                            } else {
                                                                z15 = true;
                                                            }
                                                            zzajzVar = new zzajz(new zzakc(z15, z13, z14));
                                                            break;
                                                            break;
                                                        }
                                                        iZzg4 += iZzB4;
                                                        str12 = str8;
                                                    }
                                                } else {
                                                    str8 = str12;
                                                }
                                                iZzg3 += iZzB3;
                                                zzakdVar3 = zzakdVar3;
                                                i15 = i716;
                                                str12 = str8;
                                                i16 = i16;
                                            }
                                            i31 = i15;
                                            str7 = str12;
                                            i32 = i16;
                                            zzakdVar2 = zzakdVar3;
                                            if (zzajzVar == null) {
                                                zzakgVar = null;
                                            } else {
                                                zzakgVar = new zzakg(zzajzVar);
                                            }
                                            if (zzakgVar != null) {
                                                if (zzgjVar != null) {
                                                    z10 = true;
                                                    zzgjVar = null;
                                                } else if (zzgjVar.zza.size() >= 2) {
                                                    zzaey.zza(zzakgVar.zza(), "both eye views must be marked as available");
                                                    zzaey.zza(!zzakgVar.zzb().zza().zzc(), "for MV-HEVC, eye_views_reversed must be set to false");
                                                } else {
                                                    z10 = true;
                                                }
                                                if (i30 == -1) {
                                                    i17 = i17;
                                                    if (z10 != zzakgVar.zzb().zza().zzc()) {
                                                        i34 = i14;
                                                        str11 = str11;
                                                        i33 = 4;
                                                    } else {
                                                        i33 = 5;
                                                        i34 = i14;
                                                        str11 = str11;
                                                    }
                                                } else {
                                                    i33 = i30;
                                                    i17 = i17;
                                                    i34 = i14;
                                                }
                                            }
                                            i17 = i17;
                                            str11 = str11;
                                            i33 = i30;
                                            i34 = i14;
                                            zzgjVar2 = zzgjVar;
                                            zzgjVar = zzgjVar2;
                                        } else {
                                            i31 = i15;
                                            str7 = str12;
                                            i32 = i16;
                                            zzakdVar2 = zzakdVar3;
                                            i33 = i30;
                                            if (iZzB2 != 1685480259) {
                                                i33 = i33;
                                                i17 = i17;
                                                i34 = i14;
                                                str11 = str11;
                                                zzgj zzgjVar5 = zzgjVar;
                                                int i717 = i29 - 8;
                                                int i718 = iZzg2 + 8;
                                                bArr = new byte[i717];
                                                zzerVar3.zzm(bArr, 0, i717);
                                                if (listZzi != null) {
                                                    int i719 = zzguf.zzd;
                                                    zzguc zzgucVar6 = new zzguc();
                                                    zzgucVar6.zzh(listZzi);
                                                    zzgucVar6.zzf(bArr);
                                                    listZzi = zzgucVar6.zzi();
                                                } else {
                                                    zzaey.zza(false, "initializationData must already be set from hvcC or avcC atom");
                                                    listZzi = null;
                                                }
                                                zzerVar3.zzh(i718);
                                                zzfrVarZza = zzfr.zza(zzerVar3);
                                                if (zzfrVarZza != null) {
                                                    str6 = zzfrVarZza.zza;
                                                    str5 = "video/dolby-vision";
                                                }
                                                zzgjVar = zzgjVar5;
                                            } else {
                                                i33 = i33;
                                                i17 = i17;
                                                i34 = i14;
                                                str11 = str11;
                                                zzgj zzgjVar6 = zzgjVar;
                                                int i7110 = i29 - 8;
                                                int i7111 = iZzg2 + 8;
                                                bArr = new byte[i7110];
                                                zzerVar3.zzm(bArr, 0, i7110);
                                                if (listZzi != null) {
                                                    int i7112 = zzguf.zzd;
                                                    zzguc zzgucVar7 = new zzguc();
                                                    zzgucVar7.zzh(listZzi);
                                                    zzgucVar7.zzf(bArr);
                                                    listZzi = zzgucVar7.zzi();
                                                } else {
                                                    zzaey.zza(false, "initializationData must already be set from hvcC or avcC atom");
                                                    listZzi = null;
                                                }
                                                zzerVar3.zzh(i7111);
                                                zzfrVarZza = zzfr.zza(zzerVar3);
                                                if (zzfrVarZza != null) {
                                                    str6 = zzfrVarZza.zza;
                                                    str5 = "video/dolby-vision";
                                                }
                                                zzgjVar = zzgjVar6;
                                            }
                                        }
                                        i23 += i29;
                                        str11 = str11;
                                        i14 = i34;
                                        iZzg7 = iZzg7;
                                        iZzB11 = i510;
                                        zzakdVar3 = zzakdVar2;
                                        i15 = i31;
                                        str12 = str7;
                                        i16 = i32;
                                        i17 = i17;
                                        i24 = i33;
                                    }
                                    i23 += i29;
                                    str11 = str11;
                                    i14 = i34;
                                    iZzg7 = iZzg7;
                                    iZzB11 = i510;
                                    zzakdVar3 = zzakdVar2;
                                    i15 = i31;
                                    str12 = str7;
                                    i16 = i32;
                                    i17 = i17;
                                    i24 = i33;
                                }
                                i25 = i15;
                                i26 = i16;
                                i27 = i24;
                                zzakdVar = zzakdVar3;
                                i28 = i17;
                                iZzg7 = iZzg7;
                                iZzB11 = iZzB11;
                                str11 = str11;
                                c3 = 2;
                                if (str5 == null) {
                                    i11 = i5;
                                    strZzc = strZzc;
                                    i12 = i2;
                                    zzakdVar3 = zzakdVar;
                                } else {
                                    zztVar = new zzt();
                                    i12 = i2;
                                    zztVar.zzb(i12);
                                    zztVar.zzm(str5);
                                    zztVar.zzj(str6);
                                    zztVar.zzt(iZzt);
                                    zztVar.zzu(iZzt2);
                                    zztVar.zzv(i22);
                                    zztVar.zzw(i21);
                                    zztVar.zzz(fZzH);
                                    i11 = i5;
                                    zztVar.zzy(i11);
                                    zztVar.zzA(bArrCopyOfRange);
                                    zztVar.zzB(i27);
                                    zztVar.zzp(listZzi);
                                    zztVar.zzo(i20);
                                    zztVar.zzD(i19);
                                    zztVar.zzq(zzqVar2);
                                    strZzc = strZzc;
                                    zztVar.zze(strZzc);
                                    zzh zzhVar2 = new zzh();
                                    zzhVar2.zza(i18);
                                    zzhVar2.zzb(i28);
                                    zzhVar2.zzc(iZzc);
                                    if (byteBufferZzm != null) {
                                        bArrArray = byteBufferZzm.array();
                                    } else {
                                        bArrArray = null;
                                    }
                                    zzhVar2.zzd(bArrArray);
                                    zzhVar2.zze(i26);
                                    zzhVar2.zzf(i25);
                                    zztVar.zzC(zzhVar2.zzg());
                                    if (zzajwVarZzq != null) {
                                        zztVar.zzh(zzgxz.zzb(zzajwVarZzq.zza()));
                                        zztVar.zzi(zzgxz.zzb(zzajwVarZzq.zzb()));
                                    } else if (zzajyVar != null) {
                                        zztVar.zzh(zzgxz.zzb(zzajyVar.zzc()));
                                        zztVar.zzi(zzgxz.zzb(zzajyVar.zzd()));
                                    }
                                    zzakdVar3 = zzakdVar;
                                    zzakdVar3.zzb = zztVar.zzM();
                                }
                            } else if (iZzB12 == 1836070006 || iZzB12 == 1752589105 || iZzB12 == 1751479857 || iZzB12 == 1932670515 || iZzB12 == 1211250227 || iZzB12 == 1748121139 || iZzB12 == 1987063864 || iZzB12 == 1987063865 || iZzB12 == 1635135537 || iZzB12 == 1685479798 || iZzB12 == 1685479729 || iZzB12 == 1685481573 || iZzB12 == 1685481521) {
                                i9 = 1831958048;
                                c = '\n';
                                i10 = 16;
                                zzerVar3.zzh(iZzg7 + 16);
                                zzerVar3.zzk(i10);
                                iZzt = zzerVar3.zzt();
                                iZzt2 = zzerVar3.zzt();
                                zzerVar3.zzk(50);
                                iZzg = zzerVar3.zzg();
                                if (iZzB12 == 1701733238) {
                                    pairZzr = zzr(zzerVar3, iZzg7, iZzB11);
                                    if (pairZzr != null) {
                                        int iIntValue3 = ((Integer) pairZzr.first).intValue();
                                        if (zzqVar == null) {
                                            zzqVarZzb = null;
                                        } else {
                                            zzqVarZzb = zzqVar.zzb(((zzald) pairZzr.second).zzb);
                                        }
                                        zzakdVar3.zza[i55] = (zzald) pairZzr.second;
                                        iZzB12 = iIntValue3;
                                    } else {
                                        zzakdVar3 = zzakdVar3;
                                        iZzB12 = 1701733238;
                                        zzqVarZzb = zzqVar;
                                    }
                                    zzerVar3.zzh(iZzg);
                                } else {
                                    zzakdVar3 = zzakdVar3;
                                    zzqVarZzb = zzqVar;
                                }
                                if (iZzB12 == i9) {
                                    i13 = iZzB12;
                                    str4 = "video/mpeg";
                                } else {
                                    i13 = 1211250227;
                                    if (iZzB12 == 1211250227) {
                                        str4 = "video/3gpp";
                                    } else {
                                        i13 = iZzB12;
                                        str4 = null;
                                    }
                                }
                                str5 = str4;
                                i14 = i13;
                                zzqVar2 = zzqVarZzb;
                                fZzH = 1.0f;
                                i55 = i55;
                                zzgjVar = null;
                                i15 = 8;
                                listZzi = null;
                                i16 = 8;
                                i17 = -1;
                                i18 = -1;
                                iZzc = -1;
                                byteBufferZzm = null;
                                zzajwVarZzq = null;
                                zzajyVar = null;
                                i19 = -1;
                                i20 = -1;
                                bArrCopyOfRange = null;
                                i21 = -1;
                                i22 = -1;
                                z7 = false;
                                str6 = null;
                                i23 = iZzg;
                                i24 = -1;
                                while (i23 - iZzg7 < iZzB11) {
                                    zzerVar3.zzh(i23);
                                    iZzg2 = zzerVar3.zzg();
                                    iZzB = zzerVar3.zzB();
                                    if (iZzB == 0) {
                                        i29 = iZzB;
                                    } else {
                                        if (zzerVar3.zzg() - iZzg7 == iZzB11) {
                                            break;
                                            break;
                                        }
                                        i29 = 0;
                                    }
                                    if (i29 > 0) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    zzaey.zza(z8, str12);
                                    iZzB2 = zzerVar3.zzB();
                                    int i513 = iZzB11;
                                    if (iZzB2 == 1635148611) {
                                        int i514 = iZzg2 + 8;
                                        if (str5 == null) {
                                            z24 = true;
                                        } else {
                                            z24 = false;
                                        }
                                        zzaey.zza(z24, null);
                                        zzerVar3.zzh(i514);
                                        zzadzVarZza = zzadz.zza(zzerVar3);
                                        listZzi = zzadzVarZza.zza;
                                        zzakdVar3.zzc = zzadzVarZza.zzb;
                                        if (z7) {
                                            fZzH = zzadzVarZza.zzk;
                                            z25 = false;
                                        } else {
                                            z25 = true;
                                        }
                                        String str18 = zzadzVarZza.zzl;
                                        int i515 = zzadzVarZza.zzj;
                                        i18 = zzadzVarZza.zzg;
                                        int i6110 = zzadzVarZza.zzh;
                                        int i6111 = zzadzVarZza.zzi;
                                        int i6112 = zzadzVarZza.zze;
                                        i31 = zzadzVarZza.zzf;
                                        str7 = str12;
                                        z7 = z25;
                                        str6 = str18;
                                        i33 = i24;
                                        zzakdVar2 = zzakdVar3;
                                        i17 = i6110;
                                        iZzc = i6111;
                                        i32 = i6112;
                                        str5 = "video/avc";
                                        i34 = i14;
                                        i20 = i515;
                                    } else {
                                        i30 = i24;
                                        if (iZzB2 == 1752589123) {
                                            int i6113 = iZzg2 + 8;
                                            if (str5 == null) {
                                                z22 = true;
                                            } else {
                                                z22 = false;
                                            }
                                            zzaey.zza(z22, null);
                                            zzerVar3.zzh(i6113);
                                            zzafoVarZza = zzafo.zza(zzerVar3);
                                            List list4 = zzafoVarZza.zza;
                                            zzakdVar3.zzc = zzafoVarZza.zzb;
                                            if (z7) {
                                                fZzH = zzafoVarZza.zzl;
                                                z23 = false;
                                            } else {
                                                z23 = true;
                                            }
                                            int i6114 = zzafoVarZza.zzm;
                                            int i6115 = zzafoVarZza.zzc;
                                            String str19 = zzafoVarZza.zzn;
                                            i41 = zzafoVarZza.zzk;
                                            if (i41 == -1) {
                                                i41 = i30;
                                            }
                                            int i6116 = zzafoVarZza.zzd;
                                            int i6117 = zzafoVarZza.zze;
                                            int i6118 = zzafoVarZza.zzh;
                                            int i6119 = zzafoVarZza.zzi;
                                            int i7113 = zzafoVarZza.zzj;
                                            int i7114 = zzafoVarZza.zzf;
                                            int i7115 = zzafoVarZza.zzg;
                                            zzgjVar = zzafoVarZza.zzo;
                                            i31 = i7115;
                                            str7 = str12;
                                            z7 = z23;
                                            str6 = str19;
                                            zzakdVar2 = zzakdVar3;
                                            i33 = i41;
                                            i22 = i6116;
                                            i18 = i6118;
                                            i17 = i6119;
                                            listZzi = list4;
                                            i32 = i7114;
                                            str5 = "video/hevc";
                                            i34 = i14;
                                            str11 = str11;
                                            i20 = i6114;
                                            i19 = i6115;
                                            i21 = i6117;
                                            iZzc = i7113;
                                        } else if (iZzB2 == 1818785347) {
                                            int i7116 = iZzg2 + 8;
                                            zzaey.zza("video/hevc".equals(str5), "lhvC must follow hvcC atom");
                                            if (zzgjVar != null) {
                                                c2 = 2;
                                                if (zzgjVar.zza.size() >= 2) {
                                                }
                                                zzaey.zza(z28, "must have at least two layers");
                                                zzerVar3.zzh(i7116);
                                                zzgjVar.getClass();
                                                zzafoVarZzb = zzafo.zzb(zzerVar3, zzgjVar);
                                                if (zzakdVar3.zzc == zzafoVarZzb.zzb) {
                                                    z16 = true;
                                                } else {
                                                    z16 = false;
                                                }
                                                zzaey.zza(z16, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                                i38 = zzafoVarZzb.zzh;
                                                if (i38 != -1) {
                                                    if (i18 == i38) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = false;
                                                    }
                                                    zzaey.zza(z21, "colorSpace must be the same for both views");
                                                }
                                                i39 = zzafoVarZzb.zzi;
                                                if (i39 != -1) {
                                                    if (i17 == i39) {
                                                        z20 = true;
                                                    } else {
                                                        z20 = false;
                                                    }
                                                    zzaey.zza(z20, "colorRange must be the same for both views");
                                                }
                                                i40 = zzafoVarZzb.zzj;
                                                if (i40 != -1) {
                                                    if (iZzc == i40) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    zzaey.zza(z19, "colorTransfer must be the same for both views");
                                                }
                                                if (i16 == zzafoVarZzb.zzf) {
                                                    z17 = true;
                                                } else {
                                                    z17 = false;
                                                }
                                                zzaey.zza(z17, "bitdepthLuma must be the same for both views");
                                                if (i15 == zzafoVarZzb.zzg) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                zzaey.zza(z18, "bitdepthChroma must be the same for both views");
                                                if (listZzi != null) {
                                                    int i7117 = zzguf.zzd;
                                                    zzguc zzgucVar8 = new zzguc();
                                                    zzgucVar8.zzh(listZzi);
                                                    zzgucVar8.zzh(zzafoVarZzb.zza);
                                                    listZzi = zzgucVar8.zzi();
                                                } else {
                                                    zzaey.zza(false, "initializationData must be already set from hvcC atom");
                                                    listZzi = null;
                                                }
                                                i31 = i15;
                                                str7 = str12;
                                                str6 = zzafoVarZzb.zzn;
                                                i32 = i16;
                                                zzakdVar2 = zzakdVar3;
                                                i17 = i17;
                                                str5 = "video/mv-hevc";
                                                str11 = str11;
                                                i33 = i30;
                                                i34 = i14;
                                            } else {
                                                c2 = 2;
                                                zzgjVar = null;
                                            }
                                            zzaey.zza(z28, "must have at least two layers");
                                            zzerVar3.zzh(i7116);
                                            zzgjVar.getClass();
                                            zzafoVarZzb = zzafo.zzb(zzerVar3, zzgjVar);
                                            if (zzakdVar3.zzc == zzafoVarZzb.zzb) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            zzaey.zza(z16, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                            i38 = zzafoVarZzb.zzh;
                                            if (i38 != -1) {
                                                if (i18 == i38) {
                                                    z21 = true;
                                                } else {
                                                    z21 = false;
                                                }
                                                zzaey.zza(z21, "colorSpace must be the same for both views");
                                            }
                                            i39 = zzafoVarZzb.zzi;
                                            if (i39 != -1) {
                                                if (i17 == i39) {
                                                    z20 = true;
                                                } else {
                                                    z20 = false;
                                                }
                                                zzaey.zza(z20, "colorRange must be the same for both views");
                                            }
                                            i40 = zzafoVarZzb.zzj;
                                            if (i40 != -1) {
                                                if (iZzc == i40) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                zzaey.zza(z19, "colorTransfer must be the same for both views");
                                            }
                                            if (i16 == zzafoVarZzb.zzf) {
                                                z17 = true;
                                            } else {
                                                z17 = false;
                                            }
                                            zzaey.zza(z17, "bitdepthLuma must be the same for both views");
                                            if (i15 == zzafoVarZzb.zzg) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            zzaey.zza(z18, "bitdepthChroma must be the same for both views");
                                            if (listZzi != null) {
                                                int i7118 = zzguf.zzd;
                                                zzguc zzgucVar9 = new zzguc();
                                                zzgucVar9.zzh(listZzi);
                                                zzgucVar9.zzh(zzafoVarZzb.zza);
                                                listZzi = zzgucVar9.zzi();
                                            } else {
                                                zzaey.zza(false, "initializationData must be already set from hvcC atom");
                                                listZzi = null;
                                            }
                                            i31 = i15;
                                            str7 = str12;
                                            str6 = zzafoVarZzb.zzn;
                                            i32 = i16;
                                            zzakdVar2 = zzakdVar3;
                                            i17 = i17;
                                            str5 = "video/mv-hevc";
                                            str11 = str11;
                                            i33 = i30;
                                            i34 = i14;
                                        } else if (iZzB2 == 1986361461) {
                                            zzerVar3.zzh(iZzg2 + 8);
                                            iZzg3 = zzerVar3.zzg();
                                            zzajzVar = null;
                                            while (iZzg3 - iZzg2 < i29) {
                                                zzerVar3.zzh(iZzg3);
                                                iZzB3 = zzerVar3.zzB();
                                                if (iZzB3 > 0) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                zzaey.zza(z11, str12);
                                                int i7119 = i15;
                                                if (zzerVar3.zzB() == 1702454643) {
                                                    zzerVar3.zzh(iZzg3 + 8);
                                                    iZzg4 = zzerVar3.zzg();
                                                    while (true) {
                                                        if (iZzg4 - iZzg3 < iZzB3) {
                                                            str8 = str12;
                                                            zzajzVar = null;
                                                            break;
                                                            break;
                                                        }
                                                        zzerVar3.zzh(iZzg4);
                                                        iZzB4 = zzerVar3.zzB();
                                                        if (iZzB4 > 0) {
                                                            z12 = true;
                                                        } else {
                                                            z12 = false;
                                                        }
                                                        zzaey.zza(z12, str12);
                                                        str8 = str12;
                                                        if (zzerVar3.zzB() == 1937011305) {
                                                            zzerVar3.zzk(4);
                                                            iZzs = zzerVar3.zzs();
                                                            i37 = iZzs & 1;
                                                            if ((iZzs & 2) == 2) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = false;
                                                            }
                                                            if ((iZzs & 8) == 8) {
                                                                z14 = true;
                                                            } else {
                                                                z14 = false;
                                                            }
                                                            if (1 != i37) {
                                                                z15 = false;
                                                            } else {
                                                                z15 = true;
                                                            }
                                                            zzajzVar = new zzajz(new zzakc(z15, z13, z14));
                                                            break;
                                                            break;
                                                        }
                                                        iZzg4 += iZzB4;
                                                        str12 = str8;
                                                    }
                                                } else {
                                                    str8 = str12;
                                                }
                                                iZzg3 += iZzB3;
                                                zzakdVar3 = zzakdVar3;
                                                i15 = i7119;
                                                str12 = str8;
                                                i16 = i16;
                                            }
                                            i31 = i15;
                                            str7 = str12;
                                            i32 = i16;
                                            zzakdVar2 = zzakdVar3;
                                            if (zzajzVar == null) {
                                                zzakgVar = null;
                                            } else {
                                                zzakgVar = new zzakg(zzajzVar);
                                            }
                                            if (zzakgVar != null) {
                                                if (zzgjVar != null) {
                                                    z10 = true;
                                                    zzgjVar = null;
                                                } else if (zzgjVar.zza.size() >= 2) {
                                                    zzaey.zza(zzakgVar.zza(), "both eye views must be marked as available");
                                                    zzaey.zza(!zzakgVar.zzb().zza().zzc(), "for MV-HEVC, eye_views_reversed must be set to false");
                                                } else {
                                                    z10 = true;
                                                }
                                                if (i30 == -1) {
                                                    i17 = i17;
                                                    if (z10 != zzakgVar.zzb().zza().zzc()) {
                                                        i34 = i14;
                                                        str11 = str11;
                                                        i33 = 4;
                                                    } else {
                                                        i33 = 5;
                                                        i34 = i14;
                                                        str11 = str11;
                                                    }
                                                } else {
                                                    i33 = i30;
                                                    i17 = i17;
                                                    i34 = i14;
                                                }
                                            }
                                            i17 = i17;
                                            str11 = str11;
                                            i33 = i30;
                                            i34 = i14;
                                            zzgjVar2 = zzgjVar;
                                            zzgjVar = zzgjVar2;
                                        } else {
                                            i31 = i15;
                                            str7 = str12;
                                            i32 = i16;
                                            zzakdVar2 = zzakdVar3;
                                            i33 = i30;
                                            if (iZzB2 != 1685480259) {
                                                i33 = i33;
                                                i17 = i17;
                                                i34 = i14;
                                                str11 = str11;
                                                zzgj zzgjVar7 = zzgjVar;
                                                int i71110 = i29 - 8;
                                                int i71111 = iZzg2 + 8;
                                                bArr = new byte[i71110];
                                                zzerVar3.zzm(bArr, 0, i71110);
                                                if (listZzi != null) {
                                                    int i71112 = zzguf.zzd;
                                                    zzguc zzgucVar10 = new zzguc();
                                                    zzgucVar10.zzh(listZzi);
                                                    zzgucVar10.zzf(bArr);
                                                    listZzi = zzgucVar10.zzi();
                                                } else {
                                                    zzaey.zza(false, "initializationData must already be set from hvcC or avcC atom");
                                                    listZzi = null;
                                                }
                                                zzerVar3.zzh(i71111);
                                                zzfrVarZza = zzfr.zza(zzerVar3);
                                                if (zzfrVarZza != null) {
                                                    str6 = zzfrVarZza.zza;
                                                    str5 = "video/dolby-vision";
                                                }
                                                zzgjVar = zzgjVar7;
                                            } else {
                                                i33 = i33;
                                                i17 = i17;
                                                i34 = i14;
                                                str11 = str11;
                                                zzgj zzgjVar8 = zzgjVar;
                                                int i71113 = i29 - 8;
                                                int i71114 = iZzg2 + 8;
                                                bArr = new byte[i71113];
                                                zzerVar3.zzm(bArr, 0, i71113);
                                                if (listZzi != null) {
                                                    int i71115 = zzguf.zzd;
                                                    zzguc zzgucVar11 = new zzguc();
                                                    zzgucVar11.zzh(listZzi);
                                                    zzgucVar11.zzf(bArr);
                                                    listZzi = zzgucVar11.zzi();
                                                } else {
                                                    zzaey.zza(false, "initializationData must already be set from hvcC or avcC atom");
                                                    listZzi = null;
                                                }
                                                zzerVar3.zzh(i71114);
                                                zzfrVarZza = zzfr.zza(zzerVar3);
                                                if (zzfrVarZza != null) {
                                                    str6 = zzfrVarZza.zza;
                                                    str5 = "video/dolby-vision";
                                                }
                                                zzgjVar = zzgjVar8;
                                            }
                                        }
                                        i23 += i29;
                                        str11 = str11;
                                        i14 = i34;
                                        iZzg7 = iZzg7;
                                        iZzB11 = i513;
                                        zzakdVar3 = zzakdVar2;
                                        i15 = i31;
                                        str12 = str7;
                                        i16 = i32;
                                        i17 = i17;
                                        i24 = i33;
                                    }
                                    i23 += i29;
                                    str11 = str11;
                                    i14 = i34;
                                    iZzg7 = iZzg7;
                                    iZzB11 = i513;
                                    zzakdVar3 = zzakdVar2;
                                    i15 = i31;
                                    str12 = str7;
                                    i16 = i32;
                                    i17 = i17;
                                    i24 = i33;
                                }
                                i25 = i15;
                                i26 = i16;
                                i27 = i24;
                                zzakdVar = zzakdVar3;
                                i28 = i17;
                                iZzg7 = iZzg7;
                                iZzB11 = iZzB11;
                                str11 = str11;
                                c3 = 2;
                                if (str5 == null) {
                                    i11 = i5;
                                    strZzc = strZzc;
                                    i12 = i2;
                                    zzakdVar3 = zzakdVar;
                                } else {
                                    zztVar = new zzt();
                                    i12 = i2;
                                    zztVar.zzb(i12);
                                    zztVar.zzm(str5);
                                    zztVar.zzj(str6);
                                    zztVar.zzt(iZzt);
                                    zztVar.zzu(iZzt2);
                                    zztVar.zzv(i22);
                                    zztVar.zzw(i21);
                                    zztVar.zzz(fZzH);
                                    i11 = i5;
                                    zztVar.zzy(i11);
                                    zztVar.zzA(bArrCopyOfRange);
                                    zztVar.zzB(i27);
                                    zztVar.zzp(listZzi);
                                    zztVar.zzo(i20);
                                    zztVar.zzD(i19);
                                    zztVar.zzq(zzqVar2);
                                    strZzc = strZzc;
                                    zztVar.zze(strZzc);
                                    zzh zzhVar3 = new zzh();
                                    zzhVar3.zza(i18);
                                    zzhVar3.zzb(i28);
                                    zzhVar3.zzc(iZzc);
                                    if (byteBufferZzm != null) {
                                        bArrArray = byteBufferZzm.array();
                                    } else {
                                        bArrArray = null;
                                    }
                                    zzhVar3.zzd(bArrArray);
                                    zzhVar3.zze(i26);
                                    zzhVar3.zzf(i25);
                                    zztVar.zzC(zzhVar3.zzg());
                                    if (zzajwVarZzq != null) {
                                        zztVar.zzh(zzgxz.zzb(zzajwVarZzq.zza()));
                                        zztVar.zzi(zzgxz.zzb(zzajwVarZzq.zzb()));
                                    } else if (zzajyVar != null) {
                                        zztVar.zzh(zzgxz.zzb(zzajyVar.zzc()));
                                        zztVar.zzi(zzgxz.zzb(zzajyVar.zzd()));
                                    }
                                    zzakdVar3 = zzakdVar;
                                    zzakdVar3.zzb = zztVar.zzM();
                                }
                            } else if (iZzB12 == 1634760241) {
                                i5 = i5;
                                zzakdVar3 = zzakdVar3;
                                str11 = str11;
                                zzerVar3 = zzerVar3;
                                strZzc = strZzc;
                                sZzv2 = sZzv2;
                                str2 = str2;
                                sZzv = sZzv;
                                arrayList4 = arrayList4;
                                i2 = i2;
                                i49 = i49;
                                i52 = i52;
                                jZzt = jZzt;
                                i56 = i56;
                                i10 = 16;
                                i9 = 1831958048;
                                c = '\n';
                                zzerVar3.zzh(iZzg7 + 16);
                                zzerVar3.zzk(i10);
                                iZzt = zzerVar3.zzt();
                                iZzt2 = zzerVar3.zzt();
                                zzerVar3.zzk(50);
                                iZzg = zzerVar3.zzg();
                                if (iZzB12 == 1701733238) {
                                    pairZzr = zzr(zzerVar3, iZzg7, iZzB11);
                                    if (pairZzr != null) {
                                        int iIntValue4 = ((Integer) pairZzr.first).intValue();
                                        if (zzqVar == null) {
                                            zzqVarZzb = null;
                                        } else {
                                            zzqVarZzb = zzqVar.zzb(((zzald) pairZzr.second).zzb);
                                        }
                                        zzakdVar3.zza[i55] = (zzald) pairZzr.second;
                                        iZzB12 = iIntValue4;
                                    } else {
                                        zzakdVar3 = zzakdVar3;
                                        iZzB12 = 1701733238;
                                        zzqVarZzb = zzqVar;
                                    }
                                    zzerVar3.zzh(iZzg);
                                } else {
                                    zzakdVar3 = zzakdVar3;
                                    zzqVarZzb = zzqVar;
                                }
                                if (iZzB12 == i9) {
                                    i13 = iZzB12;
                                    str4 = "video/mpeg";
                                } else {
                                    i13 = 1211250227;
                                    if (iZzB12 == 1211250227) {
                                        str4 = "video/3gpp";
                                    } else {
                                        i13 = iZzB12;
                                        str4 = null;
                                    }
                                }
                                str5 = str4;
                                i14 = i13;
                                zzqVar2 = zzqVarZzb;
                                fZzH = 1.0f;
                                i55 = i55;
                                zzgjVar = null;
                                i15 = 8;
                                listZzi = null;
                                i16 = 8;
                                i17 = -1;
                                i18 = -1;
                                iZzc = -1;
                                byteBufferZzm = null;
                                zzajwVarZzq = null;
                                zzajyVar = null;
                                i19 = -1;
                                i20 = -1;
                                bArrCopyOfRange = null;
                                i21 = -1;
                                i22 = -1;
                                z7 = false;
                                str6 = null;
                                i23 = iZzg;
                                i24 = -1;
                                while (i23 - iZzg7 < iZzB11) {
                                    zzerVar3.zzh(i23);
                                    iZzg2 = zzerVar3.zzg();
                                    iZzB = zzerVar3.zzB();
                                    if (iZzB == 0) {
                                        i29 = iZzB;
                                    } else {
                                        if (zzerVar3.zzg() - iZzg7 == iZzB11) {
                                            break;
                                            break;
                                        }
                                        i29 = 0;
                                    }
                                    if (i29 > 0) {
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                    zzaey.zza(z8, str12);
                                    iZzB2 = zzerVar3.zzB();
                                    int i516 = iZzB11;
                                    if (iZzB2 == 1635148611) {
                                        int i517 = iZzg2 + 8;
                                        if (str5 == null) {
                                            z24 = true;
                                        } else {
                                            z24 = false;
                                        }
                                        zzaey.zza(z24, null);
                                        zzerVar3.zzh(i517);
                                        zzadzVarZza = zzadz.zza(zzerVar3);
                                        listZzi = zzadzVarZza.zza;
                                        zzakdVar3.zzc = zzadzVarZza.zzb;
                                        if (z7) {
                                            fZzH = zzadzVarZza.zzk;
                                            z25 = false;
                                        } else {
                                            z25 = true;
                                        }
                                        String str110 = zzadzVarZza.zzl;
                                        int i518 = zzadzVarZza.zzj;
                                        i18 = zzadzVarZza.zzg;
                                        int i61110 = zzadzVarZza.zzh;
                                        int i61111 = zzadzVarZza.zzi;
                                        int i61112 = zzadzVarZza.zze;
                                        i31 = zzadzVarZza.zzf;
                                        str7 = str12;
                                        z7 = z25;
                                        str6 = str110;
                                        i33 = i24;
                                        zzakdVar2 = zzakdVar3;
                                        i17 = i61110;
                                        iZzc = i61111;
                                        i32 = i61112;
                                        str5 = "video/avc";
                                        i34 = i14;
                                        i20 = i518;
                                    } else {
                                        i30 = i24;
                                        if (iZzB2 == 1752589123) {
                                            int i61113 = iZzg2 + 8;
                                            if (str5 == null) {
                                                z22 = true;
                                            } else {
                                                z22 = false;
                                            }
                                            zzaey.zza(z22, null);
                                            zzerVar3.zzh(i61113);
                                            zzafoVarZza = zzafo.zza(zzerVar3);
                                            List list5 = zzafoVarZza.zza;
                                            zzakdVar3.zzc = zzafoVarZza.zzb;
                                            if (z7) {
                                                fZzH = zzafoVarZza.zzl;
                                                z23 = false;
                                            } else {
                                                z23 = true;
                                            }
                                            int i61114 = zzafoVarZza.zzm;
                                            int i61115 = zzafoVarZza.zzc;
                                            String str111 = zzafoVarZza.zzn;
                                            i41 = zzafoVarZza.zzk;
                                            if (i41 == -1) {
                                                i41 = i30;
                                            }
                                            int i61116 = zzafoVarZza.zzd;
                                            int i61117 = zzafoVarZza.zze;
                                            int i61118 = zzafoVarZza.zzh;
                                            int i61119 = zzafoVarZza.zzi;
                                            int i71116 = zzafoVarZza.zzj;
                                            int i71117 = zzafoVarZza.zzf;
                                            int i71118 = zzafoVarZza.zzg;
                                            zzgjVar = zzafoVarZza.zzo;
                                            i31 = i71118;
                                            str7 = str12;
                                            z7 = z23;
                                            str6 = str111;
                                            zzakdVar2 = zzakdVar3;
                                            i33 = i41;
                                            i22 = i61116;
                                            i18 = i61118;
                                            i17 = i61119;
                                            listZzi = list5;
                                            i32 = i71117;
                                            str5 = "video/hevc";
                                            i34 = i14;
                                            str11 = str11;
                                            i20 = i61114;
                                            i19 = i61115;
                                            i21 = i61117;
                                            iZzc = i71116;
                                        } else if (iZzB2 == 1818785347) {
                                            int i71119 = iZzg2 + 8;
                                            zzaey.zza("video/hevc".equals(str5), "lhvC must follow hvcC atom");
                                            if (zzgjVar != null) {
                                                c2 = 2;
                                                if (zzgjVar.zza.size() >= 2) {
                                                }
                                                zzaey.zza(z28, "must have at least two layers");
                                                zzerVar3.zzh(i71119);
                                                zzgjVar.getClass();
                                                zzafoVarZzb = zzafo.zzb(zzerVar3, zzgjVar);
                                                if (zzakdVar3.zzc == zzafoVarZzb.zzb) {
                                                    z16 = true;
                                                } else {
                                                    z16 = false;
                                                }
                                                zzaey.zza(z16, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                                i38 = zzafoVarZzb.zzh;
                                                if (i38 != -1) {
                                                    if (i18 == i38) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = false;
                                                    }
                                                    zzaey.zza(z21, "colorSpace must be the same for both views");
                                                }
                                                i39 = zzafoVarZzb.zzi;
                                                if (i39 != -1) {
                                                    if (i17 == i39) {
                                                        z20 = true;
                                                    } else {
                                                        z20 = false;
                                                    }
                                                    zzaey.zza(z20, "colorRange must be the same for both views");
                                                }
                                                i40 = zzafoVarZzb.zzj;
                                                if (i40 != -1) {
                                                    if (iZzc == i40) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    zzaey.zza(z19, "colorTransfer must be the same for both views");
                                                }
                                                if (i16 == zzafoVarZzb.zzf) {
                                                    z17 = true;
                                                } else {
                                                    z17 = false;
                                                }
                                                zzaey.zza(z17, "bitdepthLuma must be the same for both views");
                                                if (i15 == zzafoVarZzb.zzg) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                zzaey.zza(z18, "bitdepthChroma must be the same for both views");
                                                if (listZzi != null) {
                                                    int i71120 = zzguf.zzd;
                                                    zzguc zzgucVar12 = new zzguc();
                                                    zzgucVar12.zzh(listZzi);
                                                    zzgucVar12.zzh(zzafoVarZzb.zza);
                                                    listZzi = zzgucVar12.zzi();
                                                } else {
                                                    zzaey.zza(false, "initializationData must be already set from hvcC atom");
                                                    listZzi = null;
                                                }
                                                i31 = i15;
                                                str7 = str12;
                                                str6 = zzafoVarZzb.zzn;
                                                i32 = i16;
                                                zzakdVar2 = zzakdVar3;
                                                i17 = i17;
                                                str5 = "video/mv-hevc";
                                                str11 = str11;
                                                i33 = i30;
                                                i34 = i14;
                                            } else {
                                                c2 = 2;
                                                zzgjVar = null;
                                            }
                                            zzaey.zza(z28, "must have at least two layers");
                                            zzerVar3.zzh(i71119);
                                            zzgjVar.getClass();
                                            zzafoVarZzb = zzafo.zzb(zzerVar3, zzgjVar);
                                            if (zzakdVar3.zzc == zzafoVarZzb.zzb) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            zzaey.zza(z16, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                            i38 = zzafoVarZzb.zzh;
                                            if (i38 != -1) {
                                                if (i18 == i38) {
                                                    z21 = true;
                                                } else {
                                                    z21 = false;
                                                }
                                                zzaey.zza(z21, "colorSpace must be the same for both views");
                                            }
                                            i39 = zzafoVarZzb.zzi;
                                            if (i39 != -1) {
                                                if (i17 == i39) {
                                                    z20 = true;
                                                } else {
                                                    z20 = false;
                                                }
                                                zzaey.zza(z20, "colorRange must be the same for both views");
                                            }
                                            i40 = zzafoVarZzb.zzj;
                                            if (i40 != -1) {
                                                if (iZzc == i40) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                zzaey.zza(z19, "colorTransfer must be the same for both views");
                                            }
                                            if (i16 == zzafoVarZzb.zzf) {
                                                z17 = true;
                                            } else {
                                                z17 = false;
                                            }
                                            zzaey.zza(z17, "bitdepthLuma must be the same for both views");
                                            if (i15 == zzafoVarZzb.zzg) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            zzaey.zza(z18, "bitdepthChroma must be the same for both views");
                                            if (listZzi != null) {
                                                int i71121 = zzguf.zzd;
                                                zzguc zzgucVar13 = new zzguc();
                                                zzgucVar13.zzh(listZzi);
                                                zzgucVar13.zzh(zzafoVarZzb.zza);
                                                listZzi = zzgucVar13.zzi();
                                            } else {
                                                zzaey.zza(false, "initializationData must be already set from hvcC atom");
                                                listZzi = null;
                                            }
                                            i31 = i15;
                                            str7 = str12;
                                            str6 = zzafoVarZzb.zzn;
                                            i32 = i16;
                                            zzakdVar2 = zzakdVar3;
                                            i17 = i17;
                                            str5 = "video/mv-hevc";
                                            str11 = str11;
                                            i33 = i30;
                                            i34 = i14;
                                        } else if (iZzB2 == 1986361461) {
                                            zzerVar3.zzh(iZzg2 + 8);
                                            iZzg3 = zzerVar3.zzg();
                                            zzajzVar = null;
                                            while (iZzg3 - iZzg2 < i29) {
                                                zzerVar3.zzh(iZzg3);
                                                iZzB3 = zzerVar3.zzB();
                                                if (iZzB3 > 0) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                zzaey.zza(z11, str12);
                                                int i71122 = i15;
                                                if (zzerVar3.zzB() == 1702454643) {
                                                    zzerVar3.zzh(iZzg3 + 8);
                                                    iZzg4 = zzerVar3.zzg();
                                                    while (true) {
                                                        if (iZzg4 - iZzg3 < iZzB3) {
                                                            str8 = str12;
                                                            zzajzVar = null;
                                                            break;
                                                            break;
                                                        }
                                                        zzerVar3.zzh(iZzg4);
                                                        iZzB4 = zzerVar3.zzB();
                                                        if (iZzB4 > 0) {
                                                            z12 = true;
                                                        } else {
                                                            z12 = false;
                                                        }
                                                        zzaey.zza(z12, str12);
                                                        str8 = str12;
                                                        if (zzerVar3.zzB() == 1937011305) {
                                                            zzerVar3.zzk(4);
                                                            iZzs = zzerVar3.zzs();
                                                            i37 = iZzs & 1;
                                                            if ((iZzs & 2) == 2) {
                                                                z13 = true;
                                                            } else {
                                                                z13 = false;
                                                            }
                                                            if ((iZzs & 8) == 8) {
                                                                z14 = true;
                                                            } else {
                                                                z14 = false;
                                                            }
                                                            if (1 != i37) {
                                                                z15 = false;
                                                            } else {
                                                                z15 = true;
                                                            }
                                                            zzajzVar = new zzajz(new zzakc(z15, z13, z14));
                                                            break;
                                                            break;
                                                        }
                                                        iZzg4 += iZzB4;
                                                        str12 = str8;
                                                    }
                                                } else {
                                                    str8 = str12;
                                                }
                                                iZzg3 += iZzB3;
                                                zzakdVar3 = zzakdVar3;
                                                i15 = i71122;
                                                str12 = str8;
                                                i16 = i16;
                                            }
                                            i31 = i15;
                                            str7 = str12;
                                            i32 = i16;
                                            zzakdVar2 = zzakdVar3;
                                            if (zzajzVar == null) {
                                                zzakgVar = null;
                                            } else {
                                                zzakgVar = new zzakg(zzajzVar);
                                            }
                                            if (zzakgVar != null) {
                                                if (zzgjVar != null) {
                                                    z10 = true;
                                                    zzgjVar = null;
                                                } else if (zzgjVar.zza.size() >= 2) {
                                                    zzaey.zza(zzakgVar.zza(), "both eye views must be marked as available");
                                                    zzaey.zza(!zzakgVar.zzb().zza().zzc(), "for MV-HEVC, eye_views_reversed must be set to false");
                                                } else {
                                                    z10 = true;
                                                }
                                                if (i30 == -1) {
                                                    i17 = i17;
                                                    if (z10 != zzakgVar.zzb().zza().zzc()) {
                                                        i34 = i14;
                                                        str11 = str11;
                                                        i33 = 4;
                                                    } else {
                                                        i33 = 5;
                                                        i34 = i14;
                                                        str11 = str11;
                                                    }
                                                } else {
                                                    i33 = i30;
                                                    i17 = i17;
                                                    i34 = i14;
                                                }
                                            }
                                            i17 = i17;
                                            str11 = str11;
                                            i33 = i30;
                                            i34 = i14;
                                            zzgjVar2 = zzgjVar;
                                            zzgjVar = zzgjVar2;
                                        } else {
                                            i31 = i15;
                                            str7 = str12;
                                            i32 = i16;
                                            zzakdVar2 = zzakdVar3;
                                            i33 = i30;
                                            if (iZzB2 != 1685480259) {
                                                i33 = i33;
                                                i17 = i17;
                                                i34 = i14;
                                                str11 = str11;
                                                zzgj zzgjVar9 = zzgjVar;
                                                int i711110 = i29 - 8;
                                                int i711111 = iZzg2 + 8;
                                                bArr = new byte[i711110];
                                                zzerVar3.zzm(bArr, 0, i711110);
                                                if (listZzi != null) {
                                                    int i711112 = zzguf.zzd;
                                                    zzguc zzgucVar14 = new zzguc();
                                                    zzgucVar14.zzh(listZzi);
                                                    zzgucVar14.zzf(bArr);
                                                    listZzi = zzgucVar14.zzi();
                                                } else {
                                                    zzaey.zza(false, "initializationData must already be set from hvcC or avcC atom");
                                                    listZzi = null;
                                                }
                                                zzerVar3.zzh(i711111);
                                                zzfrVarZza = zzfr.zza(zzerVar3);
                                                if (zzfrVarZza != null) {
                                                    str6 = zzfrVarZza.zza;
                                                    str5 = "video/dolby-vision";
                                                }
                                                zzgjVar = zzgjVar9;
                                            } else {
                                                i33 = i33;
                                                i17 = i17;
                                                i34 = i14;
                                                str11 = str11;
                                                zzgj zzgjVar10 = zzgjVar;
                                                int i711113 = i29 - 8;
                                                int i711114 = iZzg2 + 8;
                                                bArr = new byte[i711113];
                                                zzerVar3.zzm(bArr, 0, i711113);
                                                if (listZzi != null) {
                                                    int i711115 = zzguf.zzd;
                                                    zzguc zzgucVar15 = new zzguc();
                                                    zzgucVar15.zzh(listZzi);
                                                    zzgucVar15.zzf(bArr);
                                                    listZzi = zzgucVar15.zzi();
                                                } else {
                                                    zzaey.zza(false, "initializationData must already be set from hvcC or avcC atom");
                                                    listZzi = null;
                                                }
                                                zzerVar3.zzh(i711114);
                                                zzfrVarZza = zzfr.zza(zzerVar3);
                                                if (zzfrVarZza != null) {
                                                    str6 = zzfrVarZza.zza;
                                                    str5 = "video/dolby-vision";
                                                }
                                                zzgjVar = zzgjVar10;
                                            }
                                        }
                                        i23 += i29;
                                        str11 = str11;
                                        i14 = i34;
                                        iZzg7 = iZzg7;
                                        iZzB11 = i516;
                                        zzakdVar3 = zzakdVar2;
                                        i15 = i31;
                                        str12 = str7;
                                        i16 = i32;
                                        i17 = i17;
                                        i24 = i33;
                                    }
                                    i23 += i29;
                                    str11 = str11;
                                    i14 = i34;
                                    iZzg7 = iZzg7;
                                    iZzB11 = i516;
                                    zzakdVar3 = zzakdVar2;
                                    i15 = i31;
                                    str12 = str7;
                                    i16 = i32;
                                    i17 = i17;
                                    i24 = i33;
                                }
                                i25 = i15;
                                i26 = i16;
                                i27 = i24;
                                zzakdVar = zzakdVar3;
                                i28 = i17;
                                iZzg7 = iZzg7;
                                iZzB11 = iZzB11;
                                str11 = str11;
                                c3 = 2;
                                if (str5 == null) {
                                    i11 = i5;
                                    strZzc = strZzc;
                                    i12 = i2;
                                    zzakdVar3 = zzakdVar;
                                } else {
                                    zztVar = new zzt();
                                    i12 = i2;
                                    zztVar.zzb(i12);
                                    zztVar.zzm(str5);
                                    zztVar.zzj(str6);
                                    zztVar.zzt(iZzt);
                                    zztVar.zzu(iZzt2);
                                    zztVar.zzv(i22);
                                    zztVar.zzw(i21);
                                    zztVar.zzz(fZzH);
                                    i11 = i5;
                                    zztVar.zzy(i11);
                                    zztVar.zzA(bArrCopyOfRange);
                                    zztVar.zzB(i27);
                                    zztVar.zzp(listZzi);
                                    zztVar.zzo(i20);
                                    zztVar.zzD(i19);
                                    zztVar.zzq(zzqVar2);
                                    strZzc = strZzc;
                                    zztVar.zze(strZzc);
                                    zzh zzhVar4 = new zzh();
                                    zzhVar4.zza(i18);
                                    zzhVar4.zzb(i28);
                                    zzhVar4.zzc(iZzc);
                                    if (byteBufferZzm != null) {
                                        bArrArray = byteBufferZzm.array();
                                    } else {
                                        bArrArray = null;
                                    }
                                    zzhVar4.zzd(bArrArray);
                                    zzhVar4.zze(i26);
                                    zzhVar4.zzf(i25);
                                    zztVar.zzC(zzhVar4.zzg());
                                    if (zzajwVarZzq != null) {
                                        zztVar.zzh(zzgxz.zzb(zzajwVarZzq.zza()));
                                        zztVar.zzi(zzgxz.zzb(zzajwVarZzq.zzb()));
                                    } else if (zzajyVar != null) {
                                        zztVar.zzh(zzgxz.zzb(zzajyVar.zzc()));
                                        zztVar.zzi(zzgxz.zzb(zzajyVar.zzd()));
                                    }
                                    zzakdVar3 = zzakdVar;
                                    zzakdVar3.zzb = zztVar.zzM();
                                }
                            } else if (iZzB12 == 1836069985 || iZzB12 == 1701733217 || iZzB12 == 1633889587 || iZzB12 == 1700998451 || iZzB12 == 1633889588 || iZzB12 == 1835823201 || iZzB12 == 1685353315 || iZzB12 == 1685353317 || iZzB12 == 1685353320 || iZzB12 == 1685353324 || iZzB12 == 1685353336 || iZzB12 == 1935764850 || iZzB12 == 1935767394 || iZzB12 == 1819304813 || iZzB12 == 1936684916 || iZzB12 == 1953984371 || iZzB12 == 778924082 || iZzB12 == 778924083 || iZzB12 == 1835557169 || iZzB12 == 1835560241 || iZzB12 == 1634492771 || iZzB12 == 1634492791 || iZzB12 == 1970037111 || iZzB12 == 1332770163 || iZzB12 == 1716281667 || iZzB12 == 1767992678 || iZzB12 == 1768973165 || iZzB12 == 1718641517) {
                                jZzt = jZzt;
                                j4 = j4;
                                int i98 = i2;
                                i56 = i56;
                                zzerVar3 = zzerVar3;
                                arrayList4 = arrayList4;
                                sZzv = sZzv;
                                String str20 = strZzc;
                                sZzv2 = sZzv2;
                                zzakdVar3 = zzakdVar3;
                                str2 = str2;
                                i52 = i52;
                                zzo(zzerVar3, iZzB12, iZzg7, iZzB11, i98, strZzc, z2, zzqVar, zzakdVar3, i55);
                                i55 = i55;
                                iZzg7 = iZzg7;
                                iZzB11 = iZzB11;
                                i11 = i5;
                                str11 = str11;
                                strZzc = str20;
                                i12 = i98;
                                c3 = 2;
                            } else if (iZzB12 == 1414810956 || iZzB12 == 1954034535 || iZzB12 == 2004251764 || iZzB12 == 1937010800 || iZzB12 == 1664495672 || iZzB12 == 1836070003) {
                                i12 = i2;
                                zzerVar3.zzh(iZzg7 + 16);
                                if (iZzB12 == 1414810956) {
                                    str9 = str;
                                } else {
                                    if (iZzB12 == 1954034535) {
                                        int i99 = iZzB11 - 16;
                                        byte[] bArr5 = new byte[i99];
                                        zzerVar3.zzm(bArr5, 0, i99);
                                        zzgufVarZzj = zzguf.zzj(bArr5);
                                        i5 = i5;
                                        str9 = "application/x-quicktime-tx3g";
                                        j2 = Long.MAX_VALUE;
                                        if (str9 != null) {
                                            zzt zztVar2 = new zzt();
                                            zztVar2.zzb(i12);
                                            zztVar2.zzm(str9);
                                            zztVar2.zze(strZzc);
                                            zztVar2.zzr(j2);
                                            zztVar2.zzp(zzgufVarZzj);
                                            zzakdVar3.zzb = zztVar2.zzM();
                                            i11 = i5;
                                            i12 = i12;
                                        }
                                    } else if (iZzB12 == 2004251764) {
                                        str9 = "application/x-mp4-vtt";
                                    } else {
                                        i5 = i5;
                                        if (iZzB12 == 1937010800) {
                                            j2 = 0;
                                            str9 = str;
                                            zzgufVarZzj = null;
                                            if (str9 != null) {
                                                zzt zztVar3 = new zzt();
                                                zztVar3.zzb(i12);
                                                zztVar3.zzm(str9);
                                                zztVar3.zze(strZzc);
                                                zztVar3.zzr(j2);
                                                zztVar3.zzp(zzgufVarZzj);
                                                zzakdVar3.zzb = zztVar3.zzM();
                                                i11 = i5;
                                                i12 = i12;
                                            }
                                        } else {
                                            if (iZzB12 == 1664495672) {
                                                zzakdVar3.zzd = 1;
                                                str9 = "application/x-mp4-cea-608";
                                                j2 = Long.MAX_VALUE;
                                                zzgufVarZzj = null;
                                            } else {
                                                int iZzg8 = zzerVar3.zzg();
                                                zzerVar3.zzk(4);
                                                if (zzerVar3.zzB() == 1702061171) {
                                                    zzajy zzajyVarZzp2 = zzp(zzerVar3, iZzg8);
                                                    if (zzajyVarZzp2.zzb() != null && zzajyVarZzp2.zzb().length == 64) {
                                                        String strZzj = zzj(zzajyVarZzp2.zzb(), sZzv, sZzv2);
                                                        String str21 = zzfj.zza;
                                                        zzgufVarZzj = zzguf.zzj(strZzj.getBytes(StandardCharsets.UTF_8));
                                                        str9 = "application/vobsub";
                                                    }
                                                } else {
                                                    str9 = null;
                                                    zzgufVarZzj = null;
                                                }
                                                j2 = Long.MAX_VALUE;
                                            }
                                            if (str9 != null) {
                                                zzt zztVar4 = new zzt();
                                                zztVar4.zzb(i12);
                                                zztVar4.zzm(str9);
                                                zztVar4.zze(strZzc);
                                                zztVar4.zzr(j2);
                                                zztVar4.zzp(zzgufVarZzj);
                                                zzakdVar3.zzb = zztVar4.zzM();
                                                i11 = i5;
                                                i12 = i12;
                                            }
                                        }
                                    }
                                    i11 = i5;
                                }
                                j2 = Long.MAX_VALUE;
                                zzgufVarZzj = null;
                                if (str9 != null) {
                                    zzt zztVar5 = new zzt();
                                    zztVar5.zzb(i12);
                                    zztVar5.zzm(str9);
                                    zztVar5.zze(strZzc);
                                    zztVar5.zzr(j2);
                                    zztVar5.zzp(zzgufVarZzj);
                                    zzakdVar3.zzb = zztVar5.zzM();
                                    i11 = i5;
                                    i12 = i12;
                                } else {
                                    i11 = i5;
                                }
                            } else {
                                if (iZzB12 == 1835365492) {
                                    zzerVar3.zzh(iZzg7 + 16);
                                    zzerVar3.zzM((char) 0);
                                    String strZzM = zzerVar3.zzM((char) 0);
                                    if (strZzM != null) {
                                        zzt zztVar6 = new zzt();
                                        i12 = i2;
                                        zztVar6.zzb(i12);
                                        zztVar6.zzm(strZzM);
                                        zzakdVar3.zzb = zztVar6.zzM();
                                    } else {
                                        i12 = i2;
                                    }
                                    i11 = i5;
                                    zzerVar3 = zzerVar3;
                                } else {
                                    i12 = i2;
                                    if (iZzB12 == 1667329389) {
                                        zzt zztVar7 = new zzt();
                                        zztVar7.zzb(i12);
                                        zztVar7.zzm("application/x-camera-motion");
                                        zzakdVar3.zzb = zztVar7.zzM();
                                    }
                                }
                                i11 = i5;
                                zzerVar3 = zzerVar3;
                            }
                            zzerVar3.zzh(iZzg7 + iZzB11);
                            i55++;
                            zzqVar = zzqVar;
                            i2 = i12;
                            str11 = str11;
                            zzakdVar3 = zzakdVar3;
                            i49 = i49;
                            sZzv2 = sZzv2;
                            sZzv = sZzv;
                            zzfuVar3 = zzfuVar4;
                            iZzB10 = i56;
                            i52 = i52;
                            j4 = j4;
                            arrayList4 = arrayList4;
                            zzerVar3 = zzerVar3;
                            i5 = i11;
                            c3 = c3;
                            str2 = str2;
                            strZzc = strZzc;
                            jZzt = jZzt;
                        }
                        zzakd zzakdVar4 = zzakdVar3;
                        long j5 = jZzt;
                        str3 = str11;
                        String str22 = str2;
                        zzfu zzfuVar5 = zzfuVar3;
                        arrayList = arrayList4;
                        int i100 = i2;
                        i6 = i49;
                        long j6 = j4;
                        int i101 = i52;
                        zzalcVar = null;
                        i7 = 8;
                        i8 = 4;
                        if (z) {
                            zzfuVar2 = zzfuVar5;
                        } else {
                            zzfuVar2 = zzfuVar5;
                            zzfu zzfuVarZzd4 = zzfuVar2.zzd(1701082227);
                            if (zzfuVarZzd4 != null && (pairZzn = zzn(zzfuVarZzd4)) != null) {
                                jArr2 = (long[]) pairZzn.first;
                                jArr = (long[]) pairZzn.second;
                            }
                            zzvVar = zzakdVar4.zzb;
                            if (zzvVar != null) {
                                if (iZzt3 != 0) {
                                    zzftVar = new zzft(iZzt3);
                                    zzt zztVarZza = zzvVar.zza();
                                    zzapVar = zzvVar.zzl;
                                    if (zzapVar != null) {
                                        zzapVar2 = zzapVar.zzg(zzftVar);
                                    } else {
                                        zzapVar2 = new zzap(-9223372036854775807L, zzftVar);
                                    }
                                    zztVarZza.zzk(zzapVar2);
                                    zzvVarZzM = zztVarZza.zzM();
                                } else {
                                    zzvVarZzM = zzvVar;
                                }
                                zzalcVar = new zzalc(i100, i101, zzaka.zza(jZzz2, j5, str22), j6, jZzt2, zzaka.zzb(jZzz2, j5, str22), zzvVarZzM, zzakdVar4.zzd, zzakdVar4.zza, zzakdVar4.zzc, jArr2, jArr);
                            }
                        }
                        jArr = null;
                        jArr2 = null;
                        zzvVar = zzakdVar4.zzb;
                        if (zzvVar != null) {
                            if (iZzt3 != 0) {
                                zzftVar = new zzft(iZzt3);
                                zzt zztVarZza2 = zzvVar.zza();
                                zzapVar = zzvVar.zzl;
                                if (zzapVar != null) {
                                    zzapVar2 = zzapVar.zzg(zzftVar);
                                } else {
                                    zzapVar2 = new zzap(-9223372036854775807L, zzftVar);
                                }
                                zztVarZza2.zzk(zzapVar2);
                                zzvVarZzM = zztVarZza2.zzM();
                            } else {
                                zzvVarZzM = zzvVar;
                            }
                            zzalcVar = new zzalc(i100, i101, zzaka.zza(jZzz2, j5, str22), j6, jZzt2, zzaka.zzb(jZzz2, j5, str22), zzvVarZzM, zzakdVar4.zzd, zzakdVar4.zza, zzakdVar4.zzc, jArr2, jArr);
                        }
                    }
                }
                zzalc zzalcVar2 = (zzalc) zzgqtVar.apply(zzalcVar);
                if (zzalcVar2 != null) {
                    i42 = 1835297121;
                    zzfu zzfuVarZzd5 = zzfuVar2.zzd(1835297121);
                    zzfuVarZzd5.getClass();
                    zzfu zzfuVarZzd6 = zzfuVarZzd5.zzd(1835626086);
                    zzfuVarZzd6.getClass();
                    zzfu zzfuVarZzd7 = zzfuVarZzd6.zzd(1937007212);
                    zzfuVarZzd7.getClass();
                    zzalf zzalfVarZzg = zzg(zzalcVar2, zzfuVarZzd7, zzafnVar, false);
                    arrayList2 = arrayList;
                    arrayList2.add(zzalfVarZzg);
                } else {
                    arrayList2 = arrayList;
                    i42 = 1835297121;
                }
            }
            i43 = i42;
            str11 = str3;
            i46 = i6 + 1;
            i45 = i7;
            i44 = i8;
            str10 = str;
            arrayList3 = arrayList2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    public static zzap zzc(zzfv zzfvVar) {
        int iZzF;
        zzer zzerVar = zzfvVar.zza;
        zzerVar.zzh(8);
        zzap zzapVar = new zzap(-9223372036854775807L, new zzao[0]);
        while (zzerVar.zzd() >= 8) {
            int iZzg = zzerVar.zzg();
            int iZzB = zzerVar.zzB() + iZzg;
            int iZzB2 = zzerVar.zzB();
            zzap zzapVar2 = null;
            if (iZzB2 == 1835365473) {
                zzerVar.zzh(iZzg);
                zzerVar.zzk(8);
                zzf(zzerVar);
                while (zzerVar.zzg() < iZzB) {
                    int iZzg2 = zzerVar.zzg();
                    int iZzB3 = zzerVar.zzB() + iZzg2;
                    if (zzerVar.zzB() == 1768715124) {
                        zzerVar.zzh(iZzg2);
                        zzerVar.zzk(8);
                        ArrayList arrayList = new ArrayList();
                        while (zzerVar.zzg() < iZzB3) {
                            zzao zzaoVarZzc = zzakq.zzc(zzerVar);
                            if (zzaoVarZzc != null) {
                                arrayList.add(zzaoVarZzc);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            zzapVar2 = new zzap(arrayList);
                            break;
                        }
                        break;
                    }
                    zzerVar.zzh(iZzB3);
                }
                zzapVar = zzapVar.zzf(zzapVar2);
            } else if (iZzB2 == 1936553057) {
                zzerVar.zzh(iZzg);
                zzerVar.zzk(12);
                while (zzerVar.zzg() < iZzB) {
                    int iZzg3 = zzerVar.zzg();
                    int iZzB4 = zzerVar.zzB();
                    if (zzerVar.zzB() == 1935766900) {
                        if (iZzB4 < 16) {
                            break;
                        }
                        zzerVar.zzk(4);
                        int i = -1;
                        int i2 = 0;
                        for (int i3 = 0; i3 < 2; i3++) {
                            int iZzs = zzerVar.zzs();
                            int iZzs2 = zzerVar.zzs();
                            if (iZzs == 0) {
                                i = iZzs2;
                            } else if (iZzs == 1) {
                                i2 = iZzs2;
                            }
                        }
                        if (i == 12) {
                            iZzF = 240;
                        } else if (i == 13) {
                            iZzF = 120;
                        } else if (i == 21 && zzerVar.zzd() >= 8 && zzerVar.zzg() + 8 <= iZzB) {
                            int iZzB5 = zzerVar.zzB();
                            int iZzB6 = zzerVar.zzB();
                            if (iZzB5 < 12 || iZzB6 != 1936877170) {
                                iZzF = -2147483647;
                            } else {
                                iZzF = zzerVar.zzF();
                            }
                        } else {
                            iZzF = -2147483647;
                        }
                        if (iZzF == -2147483647) {
                            break;
                        }
                        zzapVar2 = new zzap(-9223372036854775807L, new zzaix(iZzF, i2));
                        break;
                    }
                    zzerVar.zzh(iZzg3 + iZzB4);
                }
                zzapVar = zzapVar.zzf(zzapVar2);
            } else if (iZzB2 == -1451722374) {
                zzapVar = zzapVar.zzf(zzh(zzerVar));
            }
            zzerVar.zzh(iZzB);
        }
        return zzapVar;
    }

    public static zzfy zzd(zzer zzerVar) {
        long jZzD;
        long jZzD2;
        zzerVar.zzh(8);
        if (zza(zzerVar.zzB()) == 0) {
            jZzD = zzerVar.zzz();
            jZzD2 = zzerVar.zzz();
        } else {
            jZzD = zzerVar.zzD();
            jZzD2 = zzerVar.zzD();
        }
        return new zzfy(jZzD, jZzD2, zzerVar.zzz());
    }

    @Nullable
    public static zzap zze(zzfu zzfuVar) {
        zzfs zzfsVar;
        zzfv zzfvVarZzc = zzfuVar.zzc(1751411826);
        zzfv zzfvVarZzc2 = zzfuVar.zzc(1801812339);
        zzfv zzfvVarZzc3 = zzfuVar.zzc(1768715124);
        if (zzfvVarZzc != null && zzfvVarZzc2 != null && zzfvVarZzc3 != null && zzi(zzfvVarZzc.zza) == 1835299937) {
            zzer zzerVar = zzfvVarZzc2.zza;
            zzerVar.zzh(12);
            int iZzB = zzerVar.zzB();
            String[] strArr = new String[iZzB];
            for (int i = 0; i < iZzB; i++) {
                int iZzB2 = zzerVar.zzB();
                zzerVar.zzk(4);
                strArr[i] = zzerVar.zzK(iZzB2 - 8, StandardCharsets.UTF_8);
            }
            zzer zzerVar2 = zzfvVarZzc3.zza;
            zzerVar2.zzh(8);
            ArrayList arrayList = new ArrayList();
            while (zzerVar2.zzd() > 8) {
                int iZzg = zzerVar2.zzg() + zzerVar2.zzB();
                int iZzB3 = zzerVar2.zzB() - 1;
                if (iZzB3 < 0 || iZzB3 >= iZzB) {
                    StringBuilder sb = new StringBuilder(String.valueOf(iZzB3).length() + 41);
                    sb.append("Skipped metadata with unknown key index: ");
                    sb.append(iZzB3);
                    zzee.zzc("BoxParsers", sb.toString());
                } else {
                    String str = strArr[iZzB3];
                    while (true) {
                        int iZzg2 = zzerVar2.zzg();
                        if (iZzg2 >= iZzg) {
                            zzfsVar = null;
                            break;
                        }
                        int iZzB4 = zzerVar2.zzB();
                        if (zzerVar2.zzB() == 1684108385) {
                            int iZzB5 = zzerVar2.zzB();
                            int iZzB6 = zzerVar2.zzB();
                            int i2 = iZzB4 - 16;
                            byte[] bArr = new byte[i2];
                            zzerVar2.zzm(bArr, 0, i2);
                            zzfsVar = new zzfs(str, bArr, iZzB6, iZzB5);
                            break;
                        }
                        zzerVar2.zzh(iZzg2 + iZzB4);
                    }
                    if (zzfsVar != null) {
                        arrayList.add(zzfsVar);
                    }
                }
                zzerVar2.zzh(iZzg);
            }
            if (!arrayList.isEmpty()) {
                return new zzap(arrayList);
            }
        }
        return null;
    }

    public static void zzf(zzer zzerVar) {
        int iZzg = zzerVar.zzg();
        zzerVar.zzk(4);
        if (zzerVar.zzB() != 1751411826) {
            iZzg += 4;
        }
        zzerVar.zzh(iZzg);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0113  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r28v5, types: [int[]] */
    /* JADX WARN: Type inference failed for: r28v6, types: [int[]] */
    /* JADX WARN: Type inference failed for: r28v8, types: [int[]] */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r43v13 */
    /* JADX WARN: Type inference failed for: r43v14 */
    /* JADX WARN: Type inference failed for: r43v15 */
    /* JADX WARN: Type inference failed for: r43v16 */
    /* JADX WARN: Type inference failed for: r43v17 */
    /* JADX WARN: Type inference failed for: r43v18 */
    /* JADX WARN: Type inference failed for: r43v19 */
    /* JADX WARN: Type inference failed for: r43v20, types: [int[]] */
    /* JADX WARN: Type inference failed for: r43v23 */
    /* JADX WARN: Type inference failed for: r43v24 */
    /* JADX WARN: Type inference failed for: r43v25 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r6v29 */
    public static zzalf zzg(zzalc zzalcVar, zzfu zzfuVar, zzafn zzafnVar, boolean z) throws zzat {
        zzakb zzakfVar;
        boolean z2;
        int iZzH;
        int iZzH2;
        int iZzH3;
        boolean z3;
        zzalc zzalcVarZzb;
        long j;
        int i;
        int[] iArrCopyOf;
        ?? CopyOf;
        long j2;
        boolean z4;
        boolean z5;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        long[] jArr;
        int i7;
        long[] jArr2;
        int i8;
        int[] iArr;
        int i9;
        zzer zzerVar;
        int i10;
        int i11;
        ?? r12;
        long[] jArr3;
        int i12;
        long j3;
        ?? r43;
        int[] iArr2;
        zzalc zzalcVarZzb2;
        int[] iArr3;
        ?? r4;
        int i13;
        int[] iArr4;
        int i14;
        boolean z6;
        ?? r44;
        int length;
        long j4;
        zzalc zzalcVarZzb3 = zzalcVar;
        zzfv zzfvVarZzc = zzfuVar.zzc(1937011578);
        if (zzfvVarZzc != null) {
            zzakfVar = new zzake(zzfvVarZzc, zzalcVarZzb3.zzg);
        } else {
            zzfv zzfvVarZzc2 = zzfuVar.zzc(1937013298);
            if (zzfvVarZzc2 == null) {
                throw zzat.zzb("Track has no sample table size information", null);
            }
            zzakfVar = new zzakf(zzfvVarZzc2);
        }
        int iZza = zzakfVar.zza();
        if (iZza == 0) {
            return new zzalf(zzalcVar, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
        }
        if (zzalcVarZzb3.zzb == 2) {
            long j5 = zzalcVarZzb3.zzf;
            if (j5 > 0) {
                zzt zztVarZza = zzalcVarZzb3.zzg.zza();
                zztVarZza.zzx(iZza / (j5 / 1000000.0f));
                zzalcVarZzb3 = zzalcVarZzb3.zzb(zztVarZza.zzM());
            }
        }
        zzfv zzfvVarZzc3 = zzfuVar.zzc(1937007471);
        if (zzfvVarZzc3 == null) {
            zzfvVarZzc3 = zzfuVar.zzc(1668232756);
            zzfvVarZzc3.getClass();
            z2 = true;
        } else {
            z2 = false;
        }
        zzfv zzfvVarZzc4 = zzfuVar.zzc(1937011555);
        zzfvVarZzc4.getClass();
        zzer zzerVar2 = zzfvVarZzc4.zza;
        zzfv zzfvVarZzc5 = zzfuVar.zzc(1937011827);
        zzfvVarZzc5.getClass();
        zzer zzerVar3 = zzfvVarZzc5.zza;
        zzfv zzfvVarZzc6 = zzfuVar.zzc(1937011571);
        zzer zzerVar4 = zzfvVarZzc6 != null ? zzfvVarZzc6.zza : null;
        zzfv zzfvVarZzc7 = zzfuVar.zzc(1668576371);
        zzer zzerVar5 = zzfvVarZzc7 != null ? zzfvVarZzc7.zza : null;
        zzajx zzajxVar = new zzajx(zzerVar2, zzfvVarZzc3.zza, z2);
        zzerVar3.zzh(12);
        int iZzH4 = zzerVar3.zzH() - 1;
        int iZzH5 = zzerVar3.zzH();
        int iZzH6 = zzerVar3.zzH();
        if (zzerVar5 != null) {
            zzerVar5.zzh(12);
            iZzH = zzerVar5.zzH();
        } else {
            iZzH = 0;
        }
        if (zzerVar4 != null) {
            zzerVar4.zzh(12);
            iZzH3 = zzerVar4.zzH();
            if (iZzH3 > 0) {
                iZzH2 = zzerVar4.zzH() - 1;
            } else {
                iZzH2 = -1;
                zzerVar4 = null;
            }
        } else {
            iZzH2 = -1;
            iZzH3 = 0;
        }
        int iZzb = zzakfVar.zzb();
        zzv zzvVar = zzalcVarZzb3.zzg;
        if (iZzb != -1) {
            String str = zzvVar.zzo;
            if (("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && iZzH4 == 0) {
                z3 = iZzH == 0 && iZzH3 == 0;
                iZzH4 = 0;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        ArrayList arrayList = new ArrayList();
        ?? r30 = zzerVar4 == null ? 1 : 0;
        if (z3) {
            int i15 = zzajxVar.zza;
            long[] jArr4 = new long[i15];
            int[] iArr5 = new int[i15];
            while (zzajxVar.zza()) {
                int i16 = zzajxVar.zzb;
                jArr4[i16] = zzajxVar.zzd;
                iArr5[i16] = zzajxVar.zzc;
            }
            long j6 = iZzH6;
            int i17 = 8192 / iZzb;
            int i18 = 0;
            for (int i19 = 0; i19 < i15; i19++) {
                int i20 = iArr5[i19];
                String str2 = zzfj.zza;
                i18 += ((i20 + i17) - 1) / i17;
            }
            long[] jArr5 = new long[i18];
            iArr = new int[i18];
            jArr2 = new long[i18];
            int[] iArr6 = new int[i18];
            int i21 = i18;
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            int i25 = 0;
            int i26 = 0;
            while (i23 < i15) {
                int i27 = iArr5[i23];
                long j7 = jArr4[i23];
                int i28 = i26;
                int i29 = i15;
                int iMax = i25;
                int i30 = i28;
                long[] jArr6 = jArr4;
                int i31 = i27;
                while (i31 > 0) {
                    int iMin = Math.min(i17, i31);
                    jArr5[i30] = j7;
                    int[] iArr7 = iArr5;
                    int i32 = iZzb * iMin;
                    iArr[i30] = i32;
                    i24 += i32;
                    iMax = Math.max(iMax, i32);
                    jArr2[i30] = ((long) i22) * j6;
                    iArr6[i30] = 1;
                    j7 += (long) iArr[i30];
                    i22 += iMin;
                    i31 -= iMin;
                    i30++;
                    i17 = i17;
                    jArr5 = jArr5;
                    iArr5 = iArr7;
                }
                i23++;
                i17 = i17;
                jArr4 = jArr6;
                iArr5 = iArr5;
                int i33 = i30;
                i25 = iMax;
                i15 = i29;
                i26 = i33;
            }
            j = i24;
            jArr = jArr5;
            j2 = j6 * ((long) i22);
            r12 = iArr6;
            i8 = i25;
            zzalcVarZzb = zzalcVarZzb3;
            i7 = i21;
        } else {
            long[] jArrCopyOf = new long[iZza];
            int[] iArr8 = new int[iZza];
            long[] jArrCopyOf2 = new long[iZza];
            zzalcVarZzb = zzalcVarZzb3;
            int i34 = iZzH4;
            int i35 = iZzH;
            int iZzH7 = iZzH2;
            int i36 = 0;
            int i37 = 0;
            int iZzH8 = 0;
            long j8 = 0;
            int i38 = 0;
            long j9 = 0;
            j = 0;
            int i39 = iZzH3;
            int iZzH9 = iZzH5;
            int i40 = 0;
            ?? r13 = new int[iZza];
            while (true) {
                if (i40 >= iZza) {
                    i = i36;
                    iArrCopyOf = iArr8;
                    CopyOf = r13;
                    break;
                }
                long j10 = j8;
                boolean zZza = true;
                i = i36;
                while (true) {
                    if (i != 0) {
                        i9 = iZza;
                        zzerVar = zzerVar4;
                        i10 = i;
                        break;
                    }
                    zZza = zzajxVar.zza();
                    i9 = iZza;
                    zzerVar = zzerVar4;
                    if (!zZza) {
                        i10 = 0;
                        break;
                    }
                    j10 = zzajxVar.zzd;
                    zzerVar4 = zzerVar;
                    i = zzajxVar.zzc;
                    iZza = i9;
                }
                if (!zZza) {
                    zzee.zzc("BoxParsers", "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i40);
                    iArrCopyOf = Arrays.copyOf(iArr8, i40);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i40);
                    iZza = i40;
                    CopyOf = Arrays.copyOf((int[]) r13, i40);
                    break;
                }
                int iZzB = i38;
                if (zzerVar5 != null) {
                    while (iZzH8 == 0) {
                        if (i35 <= 0) {
                            iZzH8 = 0;
                            break;
                        }
                        i35--;
                        iZzH8 = zzerVar5.zzH();
                        iZzB = zzerVar5.zzB();
                    }
                    iZzH8--;
                }
                int iZzc = zzakfVar.zzc();
                zzakb zzakbVar = zzakfVar;
                zzajx zzajxVar2 = zzajxVar;
                long j11 = iZzc;
                j += j11;
                if (iZzc > i37) {
                    i37 = iZzc;
                }
                jArrCopyOf[i40] = j10;
                iArr8[i40] = iZzc;
                long[] jArr7 = jArrCopyOf;
                int[] iArr9 = iArr8;
                jArrCopyOf2[i40] = j9 + ((long) iZzB);
                r13[i40] = r30;
                if (i40 == iZzH7) {
                    r13[i40] = 1;
                    arrayList.add(Integer.valueOf(i40));
                }
                if (zzerVar == null || i40 != iZzH7) {
                    i11 = -1;
                } else {
                    i11 = -1;
                    i39--;
                    if (i39 > 0) {
                        iZzH7 = zzerVar.zzH() - 1;
                    }
                }
                long[] jArr8 = jArrCopyOf2;
                ?? r38 = r13;
                j9 += (long) iZzH6;
                int i41 = iZzH9 - 1;
                if (i41 != 0) {
                    iZzH9 = i41;
                } else if (i34 > 0) {
                    i34--;
                    iZzH9 = zzerVar3.zzH();
                    iZzH6 = zzerVar3.zzB();
                } else {
                    iZzH9 = 0;
                }
                long j12 = j10 + j11;
                i40++;
                jArrCopyOf2 = jArr8;
                i36 = i10 + i11;
                jArrCopyOf = jArr7;
                i38 = iZzB;
                iZza = i9;
                r13 = r38;
                zzerVar4 = zzerVar;
                iArr8 = iArr9;
                zzakfVar = zzakbVar;
                zzajxVar = zzajxVar2;
                j8 = j12;
            }
            j2 = j9 + ((long) i38);
            if (zzerVar5 == null) {
                z4 = true;
                break;
            }
            while (true) {
                if (i35 <= 0) {
                    z4 = true;
                    break;
                }
                if (zzerVar5.zzH() != 0) {
                    z4 = false;
                    break;
                }
                zzerVar5.zzB();
                i35--;
            }
            if (i39 != 0) {
                z5 = z4;
                i2 = iZzH9;
                i3 = i39;
                i4 = i34;
                i5 = iZzH8;
                i6 = i;
            } else if (iZzH9 != 0) {
                z5 = z4;
                i2 = iZzH9;
                i4 = i34;
                i5 = iZzH8;
                i6 = i;
                i3 = 0;
            } else if (i != 0) {
                z5 = z4;
                i4 = i34;
                i5 = iZzH8;
                i6 = i;
                i3 = 0;
                i2 = 0;
            } else if (i34 != 0) {
                z5 = z4;
                i4 = i34;
                i5 = iZzH8;
                i3 = 0;
                i2 = 0;
                i6 = 0;
            } else if (iZzH8 == 0) {
                if (z4) {
                    jArrCopyOf = jArrCopyOf;
                    iArrCopyOf = iArrCopyOf;
                    zzalcVarZzb = zzalcVarZzb;
                } else {
                    i3 = 0;
                    i2 = 0;
                    i6 = 0;
                    i4 = 0;
                    i5 = 0;
                    z5 = false;
                }
                jArr = jArrCopyOf;
                i7 = iZza;
                jArr2 = jArrCopyOf2;
                i8 = i37;
                iArr = iArrCopyOf;
                r12 = CopyOf;
            } else {
                z5 = z4;
                i5 = iZzH8;
                i3 = 0;
                i2 = 0;
                i6 = 0;
                i4 = 0;
            }
            int i42 = zzalcVarZzb.zza;
            int length2 = String.valueOf(i42).length() + 66 + String.valueOf(i3).length() + 35 + String.valueOf(i2).length() + 26 + String.valueOf(i6).length() + 33 + String.valueOf(i4).length() + 36;
            int length3 = String.valueOf(i5).length();
            String str3 = true != z5 ? ", ctts invalid" : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            StringBuilder sb = new StringBuilder(length2 + length3 + str3.length());
            sb.append("Inconsistent stbl box for track ");
            sb.append(i42);
            sb.append(": remainingSynchronizationSamples ");
            sb.append(i3);
            sb.append(", remainingSamplesAtTimestampDelta ");
            sb.append(i2);
            sb.append(", remainingSamplesInChunk ");
            sb.append(i6);
            sb.append(", remainingTimestampDeltaChanges ");
            sb.append(i4);
            sb.append(", remainingSamplesAtTimestampOffset ");
            sb.append(i5);
            sb.append(str3);
            zzee.zzc("BoxParsers", sb.toString());
            jArr = jArrCopyOf;
            i7 = iZza;
            jArr2 = jArrCopyOf2;
            i8 = i37;
            iArr = iArrCopyOf;
            r12 = CopyOf;
        }
        long j13 = zzalcVarZzb.zzf;
        if (j13 > 0) {
            long jZzt = zzfj.zzt(8 * j, 1000000L, j13, RoundingMode.HALF_DOWN);
            if (jZzt > 0 && jZzt < 2147483647L) {
                zzt zztVarZza2 = zzvVar.zza();
                zztVarZza2.zzh((int) jZzt);
                zzalcVarZzb = zzalcVarZzb.zzb(zztVarZza2.zzM());
            }
        }
        long j14 = zzalcVarZzb.zzc;
        RoundingMode roundingMode = RoundingMode.DOWN;
        long jZzt2 = zzfj.zzt(j2, 1000000L, j14, roundingMode);
        int[] iArrZzf = zzgxz.zzf(arrayList);
        long[] jArr9 = zzalcVarZzb.zzi;
        if (jArr9 == null) {
            zzfj.zzu(jArr2, 1000000L, j14);
            return new zzalf(zzalcVarZzb, jArr, iArr, i8, jArr2, r12, iArrZzf, r30, jZzt2, i7);
        }
        int length4 = jArr9.length;
        int i43 = 1;
        if (length4 == 1) {
            if (zzalcVarZzb.zzb != 1 || (length = jArr2.length) < 2) {
                jArr3 = jArr;
                i12 = i7;
                j3 = j14;
                r44 = r12;
                iArr2 = iArr;
            } else {
                long[] jArr10 = zzalcVarZzb.zzj;
                jArr10.getClass();
                long j15 = jArr10[0];
                long j16 = jArr9[0];
                ?? r45 = r12;
                iArr2 = iArr;
                long j17 = zzalcVarZzb.zzd;
                jArr3 = jArr;
                i12 = i7;
                long jZzt3 = j15 + zzfj.zzt(j16, j14, j17, roundingMode);
                int i44 = length - 1;
                int iMax2 = Math.max(0, Math.min(4, i44));
                int iMax3 = Math.max(0, Math.min(length - 4, i44));
                if (jArr2[0] <= j15 && j15 < jArr2[iMax2] && jArr2[iMax3] < jZzt3 && jZzt3 <= j2 + 2) {
                    long jMax = Math.max(0L, j2 - jZzt3);
                    long j18 = j15 - jArr2[0];
                    long j19 = zzalcVarZzb.zzg.zzH;
                    long jZzt4 = zzfj.zzt(j18, j19, j14, roundingMode);
                    long jZzt5 = zzfj.zzt(jMax, j19, j14, roundingMode);
                    if (jZzt4 != 0) {
                        j4 = jZzt4;
                    } else if (jZzt5 != 0) {
                        j4 = 0;
                    }
                    if (j4 <= 2147483647L && jZzt5 <= 2147483647L) {
                        zzafnVar.zza = (int) j4;
                        zzafnVar.zzb = (int) jZzt5;
                        zzfj.zzu(jArr2, 1000000L, j14);
                        return new zzalf(zzalcVarZzb, jArr3, iArr2, i8, jArr2, r45, iArrZzf, r30, zzfj.zzt(jArr9[0], 1000000L, j17, roundingMode), i12);
                    }
                }
                j3 = j14;
                r44 = r45;
            }
            length4 = 1;
            i43 = 1;
            r43 = r44;
        } else {
            jArr3 = jArr;
            i12 = i7;
            j3 = j14;
            r43 = r12;
            iArr2 = iArr;
        }
        if (length4 == i43 && jArr9[0] == 0) {
            long[] jArr11 = zzalcVarZzb.zzj;
            jArr11.getClass();
            long j20 = jArr11[0];
            for (int i45 = 0; i45 < jArr2.length; i45++) {
                jArr2[i45] = zzfj.zzt(jArr2[i45] - j20, 1000000L, j3, RoundingMode.DOWN);
            }
            return new zzalf(zzalcVarZzb, jArr3, iArr2, i8, jArr2, r43, iArrZzf, r30, zzfj.zzt(j2 - j20, 1000000L, j3, RoundingMode.DOWN), i12);
        }
        boolean z7 = zzalcVarZzb.zzb == 1;
        long[] jArr12 = zzalcVarZzb.zzj;
        int[] iArr10 = new int[length4];
        int[] iArr11 = new int[length4];
        jArr12.getClass();
        int i46 = 0;
        int i47 = 0;
        int i48 = 0;
        boolean z8 = false;
        while (i47 < jArr9.length) {
            long j21 = jArr12[i47];
            if (j21 != -1) {
                i13 = i47;
                int i49 = i48;
                int i50 = i46;
                iArr4 = iArr11;
                long jZzt6 = zzfj.zzt(jArr9[i47], j3, zzalcVarZzb.zzd, RoundingMode.DOWN) + j21;
                int i51 = 1;
                iArr10[i13] = zzfj.zzm(jArr2, j21, true, true);
                int iZzo = zzfj.zzo(jArr2, jZzt6, z7, false);
                int i52 = iZzo - 1;
                int i53 = 0;
                while (iZzo < jArr2.length) {
                    if (jArr2[iZzo] >= jZzt6) {
                        i53++;
                        if (i53 > zzalcVarZzb.zzg.zzq) {
                            break;
                        }
                    } else {
                        i52 = iZzo;
                    }
                    iZzo++;
                }
                iArr4[i13] = i52 + 1;
                int i54 = iArr10[i13];
                while (true) {
                    i14 = iArr10[i13];
                    if (i14 <= 0 || (r43[i14] & 1) != 0) {
                        break;
                    }
                    iArr10[i13] = i14 - 1;
                }
                if (i14 == 0) {
                    z6 = false;
                    if ((r43[0] & 1) == 0) {
                        iArr10[i13] = i54;
                        while (true) {
                            i14 = iArr10[i13];
                            if (i14 >= iArr4[i13] || (r43[i14] & i51) != 0) {
                                break;
                            }
                            iArr10[i13] = i14 + i51;
                            i51 = 1;
                        }
                    }
                } else {
                    z6 = false;
                }
                int i55 = iArr4[i13];
                i48 = i49 + (i55 - i14);
                z8 |= i50 != i14 ? true : z6;
                i46 = i55;
            } else {
                i13 = i47;
                iArr4 = iArr11;
            }
            i47 = i13 + 1;
            iArr11 = iArr4;
            jArr12 = jArr12;
            arrayList = arrayList;
            jArr9 = jArr9;
            j3 = j3;
        }
        long j22 = j3;
        long[] jArr13 = jArr9;
        ArrayList arrayList2 = arrayList;
        int i56 = i48;
        int[] iArr12 = iArr11;
        long[] jArr14 = jArr12;
        boolean z9 = z8 | (i56 != i12);
        long[] jArr15 = z9 ? new long[i56] : jArr3;
        int[] iArr13 = z9 ? new int[i56] : iArr2;
        if (true == z9) {
            i8 = 0;
        }
        ?? r14 = z9 ? new int[i56] : r43;
        ArrayList arrayList3 = z9 ? new ArrayList() : arrayList2;
        long[] jArr16 = new long[i56];
        boolean z10 = false;
        int i57 = 0;
        int i58 = 0;
        long[] jArr17 = jArr13;
        long j23 = 0;
        ?? r46 = r43;
        while (i58 < jArr17.length) {
            long j24 = jArr14[i58];
            int i59 = iArr10[i58];
            int i60 = iArr12[i58];
            int[] iArr14 = iArr12;
            if (z9) {
                int i61 = i60 - i59;
                System.arraycopy(jArr3, i59, jArr15, i57, i61);
                iArr3 = iArr2;
                System.arraycopy(iArr3, i59, iArr13, i57, i61);
                ?? r5 = r46;
                System.arraycopy(r5, i59, r14, i57, i61);
                r4 = r5;
            } else {
                iArr3 = iArr2;
                r4 = r46;
            }
            boolean z11 = z10;
            int i62 = i57;
            int i63 = i8;
            ?? r6 = r4;
            while (i59 < i60) {
                ?? r47 = r6;
                int i64 = i63;
                long j25 = zzalcVarZzb.zzd;
                RoundingMode roundingMode2 = RoundingMode.DOWN;
                long jZzt7 = zzfj.zzt(j23, 1000000L, j25, roundingMode2);
                long j26 = jArr2[i59] - j24;
                int i65 = i64;
                int i66 = i59;
                int i67 = i60;
                int i68 = i58;
                long[] jArr18 = jArr17;
                long[] jArr19 = jArr2;
                ArrayList arrayList4 = arrayList3;
                long jZzt8 = zzfj.zzt(j26, 1000000L, j22, roundingMode2);
                z11 |= !(jZzt8 >= 0);
                jArr16[i62] = jZzt7 + jZzt8;
                if (z9 && iArr13[i62] > i65) {
                    i65 = iArr3[i66];
                }
                i63 = i65;
                if (z9 && r30 == 0) {
                    if ((r14[i62] & 1) != 0) {
                        arrayList4.add(Integer.valueOf(i62));
                    }
                }
                i62++;
                i59 = i66 + 1;
                arrayList3 = arrayList4;
                i60 = i67;
                jArr17 = jArr18;
                i58 = i68;
                jArr2 = jArr19;
                r6 = r47;
            }
            r46 = r6;
            int i69 = i63;
            int i70 = i58;
            long[] jArr20 = jArr17;
            j23 += jArr20[i70];
            i58 = i70 + 1;
            z10 = z11;
            i8 = i69;
            iArr2 = iArr3;
            iArr10 = iArr10;
            jArr15 = jArr15;
            i57 = i62;
            jArr17 = jArr20;
            jArr2 = jArr2;
            iArr12 = iArr14;
        }
        long[] jArr21 = jArr15;
        ArrayList arrayList5 = arrayList3;
        long jZzt9 = zzfj.zzt(j23, 1000000L, zzalcVarZzb.zzd, RoundingMode.DOWN);
        if (z10) {
            zzt zztVarZza3 = zzalcVarZzb.zzg.zza();
            zztVarZza3.zzs(true);
            zzalcVarZzb2 = zzalcVarZzb.zzb(zztVarZza3.zzM());
        } else {
            zzalcVarZzb2 = zzalcVarZzb;
        }
        return new zzalf(zzalcVarZzb2, jArr21, iArr13, i8, jArr16, r14, zzgxz.zzf(arrayList5), r30, jZzt9, jArr21.length);
    }

    @Nullable
    private static zzap zzh(zzer zzerVar) {
        short sZzv = zzerVar.zzv();
        zzerVar.zzk(2);
        String strZzK = zzerVar.zzK(sZzv, StandardCharsets.UTF_8);
        int iMax = Math.max(strZzK.lastIndexOf(43), strZzK.lastIndexOf(45));
        try {
            return new zzap(-9223372036854775807L, new zzfx(Float.parseFloat(strZzK.substring(0, iMax)), Float.parseFloat(strZzK.substring(iMax, strZzK.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static int zzi(zzer zzerVar) {
        zzerVar.zzh(16);
        return zzerVar.zzB();
    }

    private static String zzj(byte[] bArr, int i, int i2) {
        zzgrc.zzi(bArr.length == 64);
        ArrayList arrayList = new ArrayList(16);
        for (int i3 = 0; i3 < bArr.length - 3; i3 += 4) {
            int iZze = zzgxz.zze(bArr[i3], bArr[i3 + 1], bArr[i3 + 2], bArr[i3 + 3]);
            String str = zzfj.zza;
            int i4 = ((iZze >> 8) & 255) - 128;
            int i5 = (iZze >> 16) & 255;
            int i6 = (iZze & 255) - 128;
            arrayList.add(String.format("%06x", Integer.valueOf(Math.max(0, Math.min(i5 + ((i6 * 17790) / 10000), 255)) | (Math.max(0, Math.min(((i4 * 14075) / 10000) + i5, 255)) << 16) | (Math.max(0, Math.min((i5 - ((i6 * 3455) / 10000)) - ((i4 * 7169) / 10000), 255)) << 8))));
        }
        String strZzd = zzgqw.zzd(arrayList, ", ");
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 7 + String.valueOf(i2).length() + 10 + strZzd.length() + 1);
        sb.append("size: ");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        sb.append("\npalette: ");
        sb.append(strZzd);
        sb.append("\n");
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0047 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0049  */
    /* JADX WARN: Code duplicated, block: B:75:0x015e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0178 A[PHI: r3
  0x0178: PHI (r3v5 int) = (r3v4 int), (r3v4 int), (r3v8 int) binds: [B:76:0x016a, B:77:0x016c, B:82:0x0177] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x0187  */
    private static zzi zzk(zzer zzerVar) {
        int i;
        int iZzj;
        int iZzj2;
        zzh zzhVar = new zzh();
        byte[] bArrZzi = zzerVar.zzi();
        zzeq zzeqVar = new zzeq(bArrZzi, bArrZzi.length);
        zzeqVar.zzf(zzerVar.zzg() * 8);
        zzeqVar.zzo(1);
        int iZzj3 = zzeqVar.zzj(3);
        zzeqVar.zzh(6);
        boolean zZzi = zzeqVar.zzi();
        boolean zZzi2 = zzeqVar.zzi();
        boolean z = false;
        if (iZzj3 != 2) {
            if (iZzj3 <= 2) {
                i = true != zZzi ? 8 : 10;
                zzhVar.zze(i);
                zzhVar.zzf(i);
            }
        } else if (zZzi) {
            i = true == zZzi2 ? 12 : 10;
            zzhVar.zze(i);
            zzhVar.zzf(i);
        } else {
            zZzi = false;
            iZzj3 = 2;
            if (iZzj3 <= 2) {
                if (true != zZzi) {
                }
                zzhVar.zze(i);
                zzhVar.zzf(i);
            }
        }
        int i2 = 13;
        zzeqVar.zzh(13);
        zzeqVar.zzg();
        int iZzj4 = zzeqVar.zzj(4);
        if (iZzj4 != 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(iZzj4).length() + 22);
            sb.append("Unsupported obu_type: ");
            sb.append(iZzj4);
            zzee.zzb("BoxParsers", sb.toString());
            return zzhVar.zzg();
        }
        if (zzeqVar.zzi()) {
            zzee.zzb("BoxParsers", "Unsupported obu_extension_flag");
            return zzhVar.zzg();
        }
        boolean zZzi3 = zzeqVar.zzi();
        zzeqVar.zzg();
        if (zZzi3 && zzeqVar.zzj(8) > 127) {
            zzee.zzb("BoxParsers", "Excessive obu_size");
            return zzhVar.zzg();
        }
        int iZzj5 = zzeqVar.zzj(3);
        zzeqVar.zzg();
        if (zzeqVar.zzi()) {
            zzee.zzb("BoxParsers", "Unsupported reduced_still_picture_header");
            return zzhVar.zzg();
        }
        if (zzeqVar.zzi()) {
            zzee.zzb("BoxParsers", "Unsupported timing_info_present_flag");
            return zzhVar.zzg();
        }
        if (zzeqVar.zzi()) {
            zzee.zzb("BoxParsers", "Unsupported initial_display_delay_present_flag");
            return zzhVar.zzg();
        }
        int iZzj6 = zzeqVar.zzj(5);
        for (int i3 = 0; i3 <= iZzj6; i3++) {
            zzeqVar.zzh(12);
            if (zzeqVar.zzj(5) > 7) {
                zzeqVar.zzg();
            }
        }
        int iZzj7 = zzeqVar.zzj(4);
        int iZzj8 = zzeqVar.zzj(4);
        zzeqVar.zzh(iZzj7 + 1);
        zzeqVar.zzh(iZzj8 + 1);
        if (zzeqVar.zzi()) {
            zzeqVar.zzh(7);
        }
        zzeqVar.zzh(7);
        boolean zZzi4 = zzeqVar.zzi();
        if (zZzi4) {
            zzeqVar.zzh(2);
        }
        if ((zzeqVar.zzi() || zzeqVar.zzj(1) > 0) && !zzeqVar.zzi()) {
            zzeqVar.zzh(1);
        }
        if (zZzi4) {
            zzeqVar.zzh(3);
        }
        zzeqVar.zzh(3);
        boolean zZzi5 = zzeqVar.zzi();
        if (iZzj5 != 2) {
            if (iZzj5 != 1) {
            }
            if (zzeqVar.zzi()) {
                int iZzj9 = zzeqVar.zzj(8);
                iZzj = zzeqVar.zzj(8);
                int iZzj10 = zzeqVar.zzj(8);
                if (!z || iZzj9 != 1) {
                    i2 = iZzj;
                    iZzj2 = zzeqVar.zzj(1);
                } else if (iZzj != 13) {
                    iZzj9 = 1;
                    i2 = iZzj;
                    iZzj2 = zzeqVar.zzj(1);
                } else if (iZzj10 == 0) {
                    iZzj2 = 1;
                    iZzj9 = 1;
                } else {
                    iZzj9 = 1;
                    iZzj2 = zzeqVar.zzj(1);
                }
                zzhVar.zza(zzi.zzb(iZzj9));
                zzhVar.zzb(iZzj2 != 1 ? 2 : 1);
                zzhVar.zzc(zzi.zzc(i2));
            }
            return zzhVar.zzg();
        }
        if (zZzi5) {
            zzeqVar.zzg();
        }
        if (zzeqVar.zzi()) {
            z = true;
        }
        if (zzeqVar.zzi()) {
            int iZzj11 = zzeqVar.zzj(8);
            iZzj = zzeqVar.zzj(8);
            int iZzj12 = zzeqVar.zzj(8);
            if (!z) {
                i2 = iZzj;
                iZzj2 = zzeqVar.zzj(1);
            } else {
                i2 = iZzj;
                iZzj2 = zzeqVar.zzj(1);
            }
            zzhVar.zza(zzi.zzb(iZzj11));
            zzhVar.zzb(iZzj2 != 1 ? 2 : 1);
            zzhVar.zzc(zzi.zzc(i2));
        }
        return zzhVar.zzg();
    }

    private static zzi zzl(zzer zzerVar) {
        zzh zzhVar = new zzh();
        byte[] bArrZzi = zzerVar.zzi();
        zzeq zzeqVar = new zzeq(bArrZzi, bArrZzi.length);
        zzeqVar.zzf(zzerVar.zzg() * 8);
        zzeqVar.zzo(1);
        int iZzj = zzeqVar.zzj(8);
        for (int i = 0; i < iZzj; i++) {
            zzeqVar.zzo(1);
            int iZzj2 = zzeqVar.zzj(8);
            for (int i2 = 0; i2 < iZzj2; i2++) {
                zzeqVar.zzh(6);
                boolean zZzi = zzeqVar.zzi();
                zzeqVar.zzg();
                zzeqVar.zzo(11);
                zzeqVar.zzh(4);
                int iZzj3 = zzeqVar.zzj(4) + 8;
                zzhVar.zze(iZzj3);
                zzhVar.zzf(iZzj3);
                zzeqVar.zzo(1);
                if (zZzi) {
                    int iZzj4 = zzeqVar.zzj(8);
                    int iZzj5 = zzeqVar.zzj(8);
                    zzeqVar.zzo(1);
                    boolean zZzi2 = zzeqVar.zzi();
                    zzhVar.zza(zzi.zzb(iZzj4));
                    zzhVar.zzb(true != zZzi2 ? 2 : 1);
                    zzhVar.zzc(zzi.zzc(iZzj5));
                }
            }
        }
        return zzhVar.zzg();
    }

    private static ByteBuffer zzm() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    @Nullable
    private static Pair zzn(zzfu zzfuVar) {
        zzfv zzfvVarZzc = zzfuVar.zzc(1701606260);
        if (zzfvVarZzc == null) {
            return null;
        }
        zzer zzerVar = zzfvVarZzc.zza;
        zzerVar.zzh(8);
        int iZza = zza(zzerVar.zzB());
        int iZzH = zzerVar.zzH();
        long[] jArr = new long[iZzH];
        long[] jArr2 = new long[iZzH];
        for (int i = 0; i < iZzH; i++) {
            jArr[i] = iZza == 1 ? zzerVar.zzJ() : zzerVar.zzz();
            jArr2[i] = iZza == 1 ? zzerVar.zzD() : zzerVar.zzB();
            if (zzerVar.zzv() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            zzerVar.zzk(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* JADX WARN: Code duplicated, block: B:139:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:141:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:142:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:145:0x0206  */
    /* JADX WARN: Code duplicated, block: B:147:0x021e  */
    /* JADX WARN: Code duplicated, block: B:148:0x022d  */
    /* JADX WARN: Code duplicated, block: B:151:0x024b  */
    /* JADX WARN: Code duplicated, block: B:154:0x025f  */
    /* JADX WARN: Code duplicated, block: B:155:0x026a  */
    /* JADX WARN: Code duplicated, block: B:157:0x0272  */
    /* JADX WARN: Code duplicated, block: B:159:0x027f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0286  */
    /* JADX WARN: Code duplicated, block: B:162:0x028b  */
    /* JADX WARN: Code duplicated, block: B:164:0x029e  */
    /* JADX WARN: Code duplicated, block: B:166:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:189:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:191:0x0305  */
    /* JADX WARN: Code duplicated, block: B:193:0x030a  */
    /* JADX WARN: Code duplicated, block: B:194:0x031c  */
    /* JADX WARN: Code duplicated, block: B:196:0x0323  */
    /* JADX WARN: Code duplicated, block: B:197:0x0333  */
    /* JADX WARN: Code duplicated, block: B:199:0x0338  */
    /* JADX WARN: Code duplicated, block: B:200:0x0348  */
    /* JADX WARN: Code duplicated, block: B:202:0x034d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:203:0x034f  */
    /* JADX WARN: Code duplicated, block: B:206:0x037e  */
    /* JADX WARN: Code duplicated, block: B:210:0x0389  */
    /* JADX WARN: Code duplicated, block: B:256:0x0576 A[PHI: r3 r8 r9 r10 r17 r20 r26 r31 r34
  0x0576: PHI (r3v7 com.google.android.gms.internal.ads.zzakd) = 
  (r3v8 com.google.android.gms.internal.ads.zzakd)
  (r3v14 com.google.android.gms.internal.ads.zzakd)
  (r3v20 com.google.android.gms.internal.ads.zzakd)
  (r3v26 com.google.android.gms.internal.ads.zzakd)
  (r3v27 com.google.android.gms.internal.ads.zzakd)
  (r3v31 com.google.android.gms.internal.ads.zzakd)
 binds: [B:282:0x060e, B:280:0x05da, B:279:0x05d5, B:278:0x05ce, B:277:0x05c5, B:255:0x056c] A[DONT_GENERATE, DONT_INLINE]
  0x0576: PHI (r8v5 java.util.List) = 
  (r8v4 java.util.List)
  (r8v4 java.util.List)
  (r8v4 java.util.List)
  (r8v4 java.util.List)
  (r8v4 java.util.List)
  (r8v19 java.util.List)
 binds: [B:282:0x060e, B:280:0x05da, B:279:0x05d5, B:278:0x05ce, B:277:0x05c5, B:255:0x056c] A[DONT_GENERATE, DONT_INLINE]
  0x0576: PHI (r9v53 java.lang.String) = 
  (r9v52 java.lang.String)
  (r9v52 java.lang.String)
  (r9v52 java.lang.String)
  (r9v52 java.lang.String)
  (r9v57 java.lang.String)
  (r9v52 java.lang.String)
 binds: [B:282:0x060e, B:280:0x05da, B:279:0x05d5, B:278:0x05ce, B:277:0x05c5, B:255:0x056c] A[DONT_GENERATE, DONT_INLINE]
  0x0576: PHI (r10v12 int) = (r47v2 int), (r10v16 int), (r10v17 int), (r10v18 int), (r10v19 int), (r10v21 int) binds: [B:282:0x060e, B:280:0x05da, B:279:0x05d5, B:278:0x05ce, B:277:0x05c5, B:255:0x056c] A[DONT_GENERATE, DONT_INLINE]
  0x0576: PHI (r17v1 int) = (r17v2 int), (r17v3 int), (r17v4 int), (r17v4 int), (r17v4 int), (r17v6 int) binds: [B:282:0x060e, B:280:0x05da, B:279:0x05d5, B:278:0x05ce, B:277:0x05c5, B:255:0x056c] A[DONT_GENERATE, DONT_INLINE]
  0x0576: PHI (r20v9 int) = (r20v8 int), (r20v8 int), (r20v8 int), (r20v10 int), (r20v11 int), (r20v8 int) binds: [B:282:0x060e, B:280:0x05da, B:279:0x05d5, B:278:0x05ce, B:277:0x05c5, B:255:0x056c] A[DONT_GENERATE, DONT_INLINE]
  0x0576: PHI (r26v2 java.lang.String) = 
  (r26v1 java.lang.String)
  (r26v1 java.lang.String)
  (r26v1 java.lang.String)
  (r26v1 java.lang.String)
  (r26v1 java.lang.String)
  (r26v4 java.lang.String)
 binds: [B:282:0x060e, B:280:0x05da, B:279:0x05d5, B:278:0x05ce, B:277:0x05c5, B:255:0x056c] A[DONT_GENERATE, DONT_INLINE]
  0x0576: PHI (r31v1 java.lang.String) = 
  (r31v2 java.lang.String)
  (r31v3 java.lang.String)
  (r31v3 java.lang.String)
  (r31v3 java.lang.String)
  (r31v3 java.lang.String)
  (r31v3 java.lang.String)
 binds: [B:282:0x060e, B:280:0x05da, B:279:0x05d5, B:278:0x05ce, B:277:0x05c5, B:255:0x056c] A[DONT_GENERATE, DONT_INLINE]
  0x0576: PHI (r34v1 int) = (r34v2 int), (r34v3 int), (r34v4 int), (r34v4 int), (r34v4 int), (r34v5 int) binds: [B:282:0x060e, B:280:0x05da, B:279:0x05d5, B:278:0x05ce, B:277:0x05c5, B:255:0x056c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:281:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:283:0x0610  */
    /* JADX WARN: Code duplicated, block: B:285:0x061e  */
    /* JADX WARN: Code duplicated, block: B:287:0x0626  */
    /* JADX WARN: Code duplicated, block: B:290:0x0636  */
    /* JADX WARN: Code duplicated, block: B:292:0x063e A[LOOP:2: B:288:0x0630->B:292:0x063e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:302:0x0681  */
    /* JADX WARN: Code duplicated, block: B:304:0x068a  */
    /* JADX WARN: Code duplicated, block: B:305:0x0695  */
    /* JADX WARN: Code duplicated, block: B:307:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:320:0x035d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x0647 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    /* JADX WARN: Code duplicated, block: B:330:0x0649 A[EDGE_INSN: B:330:0x0649->B:294:0x0649 BREAK  A[LOOP:2: B:288:0x0630->B:292:0x063e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0159  */
    private static void zzo(zzer zzerVar, int i, int i2, int i3, int i4, @Nullable String str, boolean z, @Nullable zzq zzqVar, zzakd zzakdVar, int i5) throws zzat {
        int i6;
        int iZzF;
        int iZzB;
        int iZzH;
        int i7;
        String str2;
        int i8;
        List listZzk;
        String str3;
        zzajy zzajyVarZzp;
        zzajw zzajwVarZzq;
        zzakd zzakdVar2;
        int iZzB2;
        boolean z2;
        int iZzB3;
        String str4;
        boolean z3;
        String str5;
        int iZzg;
        int i9;
        String strZza;
        byte[] bArrZzb;
        String str6;
        zzer zzerVar2;
        int i10;
        int i11;
        int i12;
        int i13;
        int iZzz;
        int i14;
        String string;
        int iZzs;
        byte[] bArr;
        int iZzs2;
        String str7;
        byte[] bArr2;
        int i15;
        int i16 = i;
        int i17 = i2;
        int i18 = i3;
        zzq zzqVarZzb = zzqVar;
        zzakd zzakdVar3 = zzakdVar;
        String str8 = "childAtomSize must be positive";
        zzerVar.zzh(i17 + 16);
        if (z) {
            int iZzt = zzerVar.zzt();
            zzerVar.zzk(6);
            i6 = iZzt;
        } else {
            zzerVar.zzk(8);
            i6 = 0;
        }
        int iZzz2 = 268435456;
        if (i6 == 0 || i6 == 1) {
            int iZzt2 = zzerVar.zzt();
            zzerVar.zzk(6);
            iZzF = zzerVar.zzF();
            zzerVar.zzh(zzerVar.zzg() - 4);
            iZzB = zzerVar.zzB();
            if (i6 == 1) {
                zzerVar.zzk(16);
            }
            iZzH = iZzt2;
            i7 = -1;
        } else {
            if (i6 != 2) {
                return;
            }
            zzerVar.zzk(16);
            iZzF = (int) Math.round(Double.longBitsToDouble(zzerVar.zzD()));
            iZzH = zzerVar.zzH();
            zzerVar.zzk(4);
            int iZzH2 = zzerVar.zzH();
            int iZzH3 = zzerVar.zzH();
            int i19 = iZzH3 & 1;
            int i20 = iZzH3 & 2;
            if (i19 != 0) {
                if (iZzH2 == 32) {
                    i7 = 4;
                } else {
                    i7 = -1;
                }
                i15 = 8;
            } else if (iZzH2 == 8) {
                i15 = 8;
                i7 = 3;
            } else {
                if (iZzH2 == 16) {
                    i7 = i20 != 0 ? 268435456 : 2;
                } else if (iZzH2 == 24) {
                    i7 = i20 != 0 ? 1342177280 : 21;
                } else if (iZzH2 == 32) {
                    i7 = i20 != 0 ? 1610612736 : 22;
                } else {
                    i7 = -1;
                }
                i15 = 8;
            }
            zzerVar.zzk(i15);
            iZzB = 0;
        }
        if (i16 == 1767992678) {
            iZzF = -1;
            iZzH = -1;
        } else {
            if (i16 == 1935764850) {
                iZzF = 8000;
            } else if (i16 == 1935767394) {
                iZzF = 16000;
                i16 = 1935767394;
            }
            iZzH = 1;
        }
        int iZzg2 = zzerVar.zzg();
        int iIntValue = 1701733217;
        if (i16 == 1701733217) {
            Pair pairZzr = zzr(zzerVar, i17, i18);
            if (pairZzr != null) {
                iIntValue = ((Integer) pairZzr.first).intValue();
                zzqVarZzb = zzqVarZzb == null ? null : zzqVarZzb.zzb(((zzald) pairZzr.second).zzb);
                zzakdVar3.zza[i5] = (zzald) pairZzr.second;
            }
            i16 = iIntValue;
            zzerVar.zzh(iZzg2);
        }
        String str9 = "audio/mhm1";
        if (i16 == 1633889587) {
            str2 = "audio/ac3";
        } else if (i16 == 1700998451) {
            str2 = "audio/eac3";
        } else if (i16 == 1633889588) {
            str2 = "audio/ac4";
        } else if (i16 == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (i16 == 1685353320 || i16 == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (i16 == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (i16 == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (i16 == 1935764850) {
            str2 = "audio/3gpp";
        } else {
            if (i16 != 1935767394) {
                if (i16 == 1936684916) {
                    str2 = "audio/raw";
                    iZzz2 = 2;
                } else if (i16 == 1953984371) {
                    str2 = "audio/raw";
                } else if (i16 == 1819304813) {
                    if (i7 == -1) {
                        str2 = "audio/raw";
                        iZzz2 = 2;
                    } else {
                        iZzz2 = i7;
                        str2 = "audio/raw";
                    }
                } else if (i16 == 778924082 || i16 == 778924083) {
                    str2 = "audio/mpeg";
                } else if (i16 == 1835557169) {
                    str2 = "audio/mha1";
                } else if (i16 == 1835560241) {
                    iZzz2 = i7;
                    str2 = "audio/mhm1";
                } else if (i16 == 1634492771) {
                    str2 = "audio/alac";
                } else if (i16 == 1634492791) {
                    str2 = "audio/g711-alaw";
                } else if (i16 == 1970037111) {
                    str2 = "audio/g711-mlaw";
                } else if (i16 == 1332770163) {
                    str2 = "audio/opus";
                } else if (i16 == 1716281667) {
                    str2 = "audio/flac";
                } else if (i16 == 1835823201) {
                    str2 = "audio/true-hd";
                } else if (i16 == 1767992678) {
                    iZzz2 = i7;
                    str2 = "audio/iamf";
                    i16 = 1767992678;
                } else {
                    iZzz2 = i7;
                    str2 = null;
                }
                i8 = iZzF;
                listZzk = null;
                str3 = null;
                zzajyVarZzp = null;
                zzajwVarZzq = null;
                while (iZzg2 - i17 < i18) {
                    zzerVar.zzh(iZzg2);
                    iZzB2 = zzerVar.zzB();
                    if (iZzB2 > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zzaey.zza(z2, str8);
                    iZzB3 = zzerVar.zzB();
                    if (iZzB3 == 1835557187) {
                        zzerVar.zzh(iZzg2 + 8);
                        zzerVar.zzk(1);
                        iZzs2 = zzerVar.zzs();
                        zzerVar.zzk(1);
                        if (Objects.equals(str2, str9)) {
                            str7 = String.format("mhm1.%02X", Integer.valueOf(iZzs2));
                        } else {
                            str7 = String.format("mha1.%02X", Integer.valueOf(iZzs2));
                        }
                        int iZzt3 = zzerVar.zzt();
                        str3 = str7;
                        bArr2 = new byte[iZzt3];
                        str4 = str9;
                        z3 = false;
                        zzerVar.zzm(bArr2, 0, iZzt3);
                        if (listZzk == null) {
                            listZzk = zzguf.zzj(bArr2);
                        } else {
                            listZzk = zzguf.zzk(bArr2, (byte[]) listZzk.get(0));
                        }
                    } else {
                        str4 = str9;
                        z3 = false;
                        if (iZzB3 == 1835557200) {
                            zzerVar.zzh(iZzg2 + 8);
                            iZzs = zzerVar.zzs();
                            if (iZzs > 0) {
                                bArr = new byte[iZzs];
                                zzerVar.zzm(bArr, 0, iZzs);
                                if (listZzk == null) {
                                    listZzk = zzguf.zzj(bArr);
                                } else {
                                    listZzk = zzguf.zzk((byte[]) listZzk.get(0), bArr);
                                    str5 = str8;
                                }
                            }
                        } else {
                            if (iZzB3 != 1702061171) {
                                if (z || iZzB3 != 2002876005) {
                                    str5 = str8;
                                    if (iZzB3 == 1651798644) {
                                        zzajwVarZzq = zzq(zzerVar, iZzg2);
                                    } else if (iZzB3 == 1684103987) {
                                        zzerVar.zzh(iZzg2 + 8);
                                        zzakdVar3.zzb = zzadv.zza(zzerVar, Integer.toString(i4), str, zzqVarZzb);
                                    } else if (iZzB3 == 1684366131) {
                                        zzerVar.zzh(iZzg2 + 8);
                                        zzakdVar3.zzb = zzadv.zzb(zzerVar, Integer.toString(i4), str, zzqVarZzb);
                                    } else if (iZzB3 == 1684103988) {
                                        zzerVar.zzh(iZzg2 + 8);
                                        zzakdVar3.zzb = zzady.zza(zzerVar, Integer.toString(i4), str, zzqVarZzb);
                                    } else if (iZzB3 == 1684892784) {
                                        if (iZzB > 0) {
                                            StringBuilder sb = new StringBuilder(String.valueOf(iZzB).length() + 49);
                                            sb.append("Invalid sample rate for Dolby TrueHD MLP stream: ");
                                            sb.append(iZzB);
                                            throw zzat.zzb(sb.toString(), null);
                                        }
                                        zzakdVar3 = zzakdVar3;
                                        iZzB2 = iZzB2;
                                        i8 = iZzB;
                                        iZzB = i8;
                                        iZzH = 2;
                                    } else if (iZzB3 != 1684305011 || iZzB3 == 1969517683) {
                                        iZzB2 = iZzB2;
                                        iZzB = iZzB;
                                        zzt zztVar = new zzt();
                                        zztVar.zzb(i4);
                                        zztVar.zzm(str2);
                                        zztVar.zzE(iZzH);
                                        i8 = i8;
                                        zztVar.zzF(i8);
                                        zztVar.zzq(zzqVarZzb);
                                        zztVar.zze(str);
                                        zzakdVar3 = zzakdVar;
                                        zzakdVar3.zzb = zztVar.zzM();
                                    } else if (iZzB3 == 1682927731) {
                                        int i21 = iZzB2 - 8;
                                        byte[] bArr3 = zzb;
                                        int length = bArr3.length;
                                        byte[] bArrCopyOf = Arrays.copyOf(bArr3, length + i21);
                                        zzerVar.zzh(iZzg2 + 8);
                                        zzerVar.zzm(bArrCopyOf, length, i21);
                                        listZzk = zzafu.zza(bArrCopyOf);
                                    } else if (iZzB3 == 1684425825) {
                                        byte[] bArr4 = new byte[iZzB2 - 8];
                                        bArr4[0] = 102;
                                        bArr4[1] = 76;
                                        bArr4[2] = 97;
                                        bArr4[3] = 67;
                                        zzerVar.zzh(iZzg2 + 12);
                                        zzerVar.zzm(bArr4, 4, iZzB2 - 12);
                                        listZzk = zzguf.zzj(bArr4);
                                    } else if (iZzB3 == 1634492771) {
                                        int i22 = iZzB2 - 12;
                                        byte[] bArr5 = new byte[i22];
                                        zzerVar.zzh(iZzg2 + 12);
                                        zzerVar.zzm(bArr5, 0, i22);
                                        int i23 = zzdo.zza;
                                        zzer zzerVar3 = new zzer(bArr5);
                                        zzerVar3.zzh(5);
                                        int iZzs3 = zzerVar3.zzs();
                                        zzerVar3.zzh(9);
                                        int iZzs4 = zzerVar3.zzs();
                                        zzerVar3.zzh(20);
                                        int[] iArr = {zzerVar3.zzH(), iZzs4, iZzs3};
                                        int i24 = iArr[0];
                                        int i25 = iArr[1];
                                        zzakdVar3 = zzakdVar3;
                                        iZzz2 = zzfj.zzz(iZzs3, ByteOrder.LITTLE_ENDIAN);
                                        iZzB2 = iZzB2;
                                        listZzk = zzguf.zzj(bArr5);
                                        i8 = i24;
                                        iZzB = iZzB;
                                        iZzH = i25;
                                    } else if (iZzB3 == 1767990114) {
                                        zzerVar.zzh(iZzg2 + 9);
                                        int iZza = zzgxz.zza(zzerVar.zzP());
                                        byte[] bArr6 = new byte[iZza];
                                        zzerVar.zzm(bArr6, 0, iZza);
                                        int i26 = zzdo.zza;
                                        zzer zzerVar4 = new zzer(bArr6);
                                        String strZzK = null;
                                        String str10 = null;
                                        while (zzerVar4.zzd() > 0 && (str10 == null || strZzK == null)) {
                                            int iZzs5 = zzerVar4.zzs();
                                            int i27 = iZzs5 >> 3;
                                            int i28 = iZzs5 & 2;
                                            int i29 = iZzs5 & 1;
                                            int iZza2 = zzgxz.zza(zzerVar4.zzP());
                                            int i30 = iZzB;
                                            if (i27 > 4 && i27 < 24 && i28 != 0) {
                                                zzerVar4.zzQ();
                                                zzerVar4.zzQ();
                                            }
                                            if (i29 != 0) {
                                                zzerVar4.zzk(zzgxz.zza(zzerVar4.zzP()));
                                            }
                                            int iZzg3 = zzerVar4.zzg() + iZza2;
                                            int i31 = iZzB2;
                                            if (i27 == 31) {
                                                zzerVar4.zzk(4);
                                                Object[] objArr = {Integer.valueOf(zzerVar4.zzs()), Integer.valueOf(zzerVar4.zzs())};
                                                String str11 = zzfj.zza;
                                                str10 = String.format(Locale.US, "iamf.%03X.%03X", objArr);
                                            } else {
                                                if (i27 == 0) {
                                                    zzerVar4.zzQ();
                                                    strZzK = zzerVar4.zzK(4, StandardCharsets.UTF_8);
                                                    if (strZzK.equals("mp4a")) {
                                                        zzerVar4.zzQ();
                                                        zzerVar4.zzk(2);
                                                        zzeq zzeqVar = new zzeq();
                                                        zzeqVar.zza(zzerVar4);
                                                        int iZzj = zzeqVar.zzj(5);
                                                        if (iZzj == 31) {
                                                            iZzj = zzeqVar.zzj(6) + 32;
                                                        }
                                                        StringBuilder sb2 = new StringBuilder(strZzK.length() + 4 + String.valueOf(iZzj).length());
                                                        sb2.append(strZzK);
                                                        sb2.append(".40.");
                                                        sb2.append(iZzj);
                                                        strZzK = sb2.toString();
                                                    }
                                                }
                                                zzerVar4.zzh(iZzg3);
                                                iZzB2 = i31;
                                                iZzB = i30;
                                            }
                                            zzerVar4.zzh(iZzg3);
                                            iZzB2 = i31;
                                            iZzB = i30;
                                        }
                                        iZzB2 = iZzB2;
                                        iZzB = iZzB;
                                        if (str10 == null || strZzK == null) {
                                            string = null;
                                        } else {
                                            StringBuilder sb3 = new StringBuilder(str10.length() + 1 + strZzK.length());
                                            sb3.append(str10);
                                            sb3.append(".");
                                            sb3.append(strZzK);
                                            string = sb3.toString();
                                        }
                                        listZzk = zzguf.zzj(bArr6);
                                        zzakdVar3 = zzakdVar;
                                        i8 = i8;
                                        str3 = string;
                                    } else {
                                        iZzB2 = iZzB2;
                                        iZzB = iZzB;
                                        if (iZzB3 == 1885564227) {
                                            zzerVar.zzh(iZzg2 + 12);
                                            ByteOrder byteOrder = (zzerVar.zzs() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                            int iZzs6 = zzerVar.zzs();
                                            if (i16 == 1768973165) {
                                                iZzz = zzfj.zzz(iZzs6, byteOrder);
                                                i14 = -1;
                                            } else {
                                                iZzz = (i16 == 1718641517 && iZzs6 == 32 && byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) ? 4 : iZzz2;
                                                i14 = -1;
                                            }
                                            if (iZzz != i14) {
                                                zzakdVar3 = zzakdVar;
                                                i8 = i8;
                                                iZzz2 = iZzz;
                                                str2 = "audio/raw";
                                            } else {
                                                zzakdVar3 = zzakdVar;
                                                i8 = i8;
                                                iZzz2 = iZzz;
                                            }
                                        } else {
                                            zzakdVar3 = zzakdVar;
                                            i8 = i8;
                                        }
                                    }
                                } else {
                                    iZzg = zzerVar.zzg();
                                    zzaey.zza(iZzg >= iZzg2, null);
                                    while (true) {
                                        if (iZzg - iZzg2 >= iZzB2) {
                                            str5 = str8;
                                            iZzg = -1;
                                            break;
                                        }
                                        zzerVar.zzh(iZzg);
                                        int iZzB4 = zzerVar.zzB();
                                        zzaey.zza(iZzB4 > 0, str8);
                                        str5 = str8;
                                        if (zzerVar.zzB() == 1702061171) {
                                            break;
                                        }
                                        iZzg += iZzB4;
                                        str8 = str5;
                                    }
                                    i9 = -1;
                                }
                                iZzg2 += iZzB2;
                                i17 = i2;
                                zzakdVar3 = zzakdVar3;
                                i8 = i8;
                                str9 = str4;
                                str8 = str5;
                                iZzB = iZzB;
                                i18 = i3;
                            } else {
                                zzakdVar3 = zzakdVar3;
                                iZzB2 = iZzB2;
                                str5 = str8;
                                iZzB = iZzB;
                                iZzg = iZzg2;
                                i9 = -1;
                            }
                            if (iZzg != i9) {
                                zzajyVarZzp = zzp(zzerVar, iZzg);
                                strZza = zzajyVarZzp.zza();
                                bArrZzb = zzajyVarZzp.zzb();
                                if (bArrZzb == null) {
                                    if ("audio/vorbis".equals(strZza)) {
                                        zzerVar2 = new zzer(bArrZzb);
                                        i10 = 1;
                                        zzerVar2.zzk(1);
                                        i11 = 0;
                                        while (true) {
                                            if (zzerVar2.zzd() > 0) {
                                                i12 = 255;
                                                break;
                                            }
                                            i12 = 255;
                                            if (zzerVar2.zzn() == 255) {
                                                break;
                                            }
                                            zzerVar2.zzk(i10);
                                            i11 += 255;
                                            i10 = 1;
                                        }
                                        int iZzs7 = i11 + zzerVar2.zzs();
                                        i13 = 0;
                                        while (zzerVar2.zzd() > 0 && zzerVar2.zzn() == i12) {
                                            zzerVar2.zzk(1);
                                            i13 += i12;
                                        }
                                        int iZzs8 = i13 + zzerVar2.zzs();
                                        byte[] bArr7 = new byte[iZzs7];
                                        int iZzg4 = zzerVar2.zzg();
                                        System.arraycopy(bArrZzb, iZzg4, bArr7, 0, iZzs7);
                                        int i32 = iZzg4 + iZzs7 + iZzs8;
                                        int length2 = bArrZzb.length - i32;
                                        byte[] bArr8 = new byte[length2];
                                        System.arraycopy(bArrZzb, i32, bArr8, 0, length2);
                                        listZzk = zzguf.zzk(bArr7, bArr8);
                                    } else {
                                        if ("audio/mp4a-latm".equals(strZza)) {
                                            zzads zzadsVarZza = zzadt.zza(bArrZzb);
                                            i8 = zzadsVarZza.zza;
                                            iZzH = zzadsVarZza.zzb;
                                            str6 = zzadsVarZza.zzc;
                                        } else {
                                            str6 = str3;
                                        }
                                        zzguf zzgufVarZzj = zzguf.zzj(bArrZzb);
                                        str2 = strZza;
                                        str3 = str6;
                                        listZzk = zzgufVarZzj;
                                    }
                                }
                                str2 = strZza;
                            }
                            iZzg2 += iZzB2;
                            i17 = i2;
                            zzakdVar3 = zzakdVar3;
                            i8 = i8;
                            str9 = str4;
                            str8 = str5;
                            iZzB = iZzB;
                            i18 = i3;
                        }
                        i8 = i8;
                        iZzg2 += iZzB2;
                        i17 = i2;
                        zzakdVar3 = zzakdVar3;
                        i8 = i8;
                        str9 = str4;
                        str8 = str5;
                        iZzB = iZzB;
                        i18 = i3;
                    }
                    zzakdVar3 = zzakdVar3;
                    iZzB2 = iZzB2;
                    str5 = str8;
                    i8 = i8;
                    iZzg2 += iZzB2;
                    i17 = i2;
                    zzakdVar3 = zzakdVar3;
                    i8 = i8;
                    str9 = str4;
                    str8 = str5;
                    iZzB = iZzB;
                    i18 = i3;
                }
                int i33 = i8;
                zzakdVar2 = zzakdVar3;
                if (zzakdVar2.zzb == null || str2 == null) {
                }
                zzt zztVar2 = new zzt();
                zztVar2.zzb(i4);
                zztVar2.zzm(str2);
                zztVar2.zzj(str3);
                zztVar2.zzE(iZzH);
                zztVar2.zzF(i33);
                zztVar2.zzG(iZzz2);
                zztVar2.zzp(listZzk);
                zztVar2.zzq(zzqVarZzb);
                zztVar2.zze(str);
                if (zzajyVarZzp != null) {
                    zztVar2.zzh(zzgxz.zzb(zzajyVarZzp.zzc()));
                    zztVar2.zzi(zzgxz.zzb(zzajyVarZzp.zzd()));
                } else if (zzajwVarZzq != null) {
                    zztVar2.zzh(zzgxz.zzb(zzajwVarZzq.zza()));
                    zztVar2.zzi(zzgxz.zzb(zzajwVarZzq.zzb()));
                }
                zzakdVar2.zzb = zztVar2.zzM();
                return;
            }
            str2 = "audio/amr-wb";
        }
        iZzz2 = i7;
        i8 = iZzF;
        listZzk = null;
        str3 = null;
        zzajyVarZzp = null;
        zzajwVarZzq = null;
        while (iZzg2 - i17 < i18) {
            zzerVar.zzh(iZzg2);
            iZzB2 = zzerVar.zzB();
            if (iZzB2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            zzaey.zza(z2, str8);
            iZzB3 = zzerVar.zzB();
            if (iZzB3 == 1835557187) {
                zzerVar.zzh(iZzg2 + 8);
                zzerVar.zzk(1);
                iZzs2 = zzerVar.zzs();
                zzerVar.zzk(1);
                if (Objects.equals(str2, str9)) {
                    str7 = String.format("mhm1.%02X", Integer.valueOf(iZzs2));
                } else {
                    str7 = String.format("mha1.%02X", Integer.valueOf(iZzs2));
                }
                int iZzt4 = zzerVar.zzt();
                str3 = str7;
                bArr2 = new byte[iZzt4];
                str4 = str9;
                z3 = false;
                zzerVar.zzm(bArr2, 0, iZzt4);
                if (listZzk == null) {
                    listZzk = zzguf.zzj(bArr2);
                } else {
                    listZzk = zzguf.zzk(bArr2, (byte[]) listZzk.get(0));
                }
            } else {
                str4 = str9;
                z3 = false;
                if (iZzB3 == 1835557200) {
                    zzerVar.zzh(iZzg2 + 8);
                    iZzs = zzerVar.zzs();
                    if (iZzs > 0) {
                        bArr = new byte[iZzs];
                        zzerVar.zzm(bArr, 0, iZzs);
                        if (listZzk == null) {
                            listZzk = zzguf.zzj(bArr);
                        } else {
                            listZzk = zzguf.zzk((byte[]) listZzk.get(0), bArr);
                            str5 = str8;
                        }
                    }
                } else {
                    if (iZzB3 != 1702061171) {
                        if (z) {
                        }
                        str5 = str8;
                        if (iZzB3 == 1651798644) {
                            zzajwVarZzq = zzq(zzerVar, iZzg2);
                        } else if (iZzB3 == 1684103987) {
                            zzerVar.zzh(iZzg2 + 8);
                            zzakdVar3.zzb = zzadv.zza(zzerVar, Integer.toString(i4), str, zzqVarZzb);
                        } else if (iZzB3 == 1684366131) {
                            zzerVar.zzh(iZzg2 + 8);
                            zzakdVar3.zzb = zzadv.zzb(zzerVar, Integer.toString(i4), str, zzqVarZzb);
                        } else if (iZzB3 == 1684103988) {
                            zzerVar.zzh(iZzg2 + 8);
                            zzakdVar3.zzb = zzady.zza(zzerVar, Integer.toString(i4), str, zzqVarZzb);
                        } else {
                            if (iZzB3 == 1684892784) {
                                if (iZzB > 0) {
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(iZzB).length() + 49);
                                    sb4.append("Invalid sample rate for Dolby TrueHD MLP stream: ");
                                    sb4.append(iZzB);
                                    throw zzat.zzb(sb4.toString(), null);
                                }
                                zzakdVar3 = zzakdVar3;
                                iZzB2 = iZzB2;
                                i8 = iZzB;
                                iZzB = i8;
                                iZzH = 2;
                            } else if (iZzB3 != 1684305011) {
                                iZzB2 = iZzB2;
                                iZzB = iZzB;
                                zzt zztVar3 = new zzt();
                                zztVar3.zzb(i4);
                                zztVar3.zzm(str2);
                                zztVar3.zzE(iZzH);
                                i8 = i8;
                                zztVar3.zzF(i8);
                                zztVar3.zzq(zzqVarZzb);
                                zztVar3.zze(str);
                                zzakdVar3 = zzakdVar;
                                zzakdVar3.zzb = zztVar3.zzM();
                            } else {
                                iZzB2 = iZzB2;
                                iZzB = iZzB;
                                zzt zztVar4 = new zzt();
                                zztVar4.zzb(i4);
                                zztVar4.zzm(str2);
                                zztVar4.zzE(iZzH);
                                i8 = i8;
                                zztVar4.zzF(i8);
                                zztVar4.zzq(zzqVarZzb);
                                zztVar4.zze(str);
                                zzakdVar3 = zzakdVar;
                                zzakdVar3.zzb = zztVar4.zzM();
                            }
                            iZzg2 += iZzB2;
                            i17 = i2;
                            zzakdVar3 = zzakdVar3;
                            i8 = i8;
                            str9 = str4;
                            str8 = str5;
                            iZzB = iZzB;
                            i18 = i3;
                        }
                    } else {
                        zzakdVar3 = zzakdVar3;
                        iZzB2 = iZzB2;
                        str5 = str8;
                        iZzB = iZzB;
                        iZzg = iZzg2;
                        i9 = -1;
                    }
                    if (iZzg != i9) {
                        zzajyVarZzp = zzp(zzerVar, iZzg);
                        strZza = zzajyVarZzp.zza();
                        bArrZzb = zzajyVarZzp.zzb();
                        if (bArrZzb == null) {
                            if ("audio/vorbis".equals(strZza)) {
                                zzerVar2 = new zzer(bArrZzb);
                                i10 = 1;
                                zzerVar2.zzk(1);
                                i11 = 0;
                                while (true) {
                                    if (zzerVar2.zzd() > 0) {
                                        i12 = 255;
                                        break;
                                    }
                                    i12 = 255;
                                    if (zzerVar2.zzn() == 255) {
                                        break;
                                        break;
                                    } else {
                                        zzerVar2.zzk(i10);
                                        i11 += 255;
                                        i10 = 1;
                                    }
                                }
                                int iZzs9 = i11 + zzerVar2.zzs();
                                i13 = 0;
                                while (zzerVar2.zzd() > 0) {
                                    zzerVar2.zzk(1);
                                    i13 += i12;
                                }
                                int iZzs10 = i13 + zzerVar2.zzs();
                                byte[] bArr9 = new byte[iZzs9];
                                int iZzg5 = zzerVar2.zzg();
                                System.arraycopy(bArrZzb, iZzg5, bArr9, 0, iZzs9);
                                int i34 = iZzg5 + iZzs9 + iZzs10;
                                int length3 = bArrZzb.length - i34;
                                byte[] bArr10 = new byte[length3];
                                System.arraycopy(bArrZzb, i34, bArr10, 0, length3);
                                listZzk = zzguf.zzk(bArr9, bArr10);
                            } else {
                                if ("audio/mp4a-latm".equals(strZza)) {
                                    zzads zzadsVarZza2 = zzadt.zza(bArrZzb);
                                    i8 = zzadsVarZza2.zza;
                                    iZzH = zzadsVarZza2.zzb;
                                    str6 = zzadsVarZza2.zzc;
                                } else {
                                    str6 = str3;
                                }
                                zzguf zzgufVarZzj2 = zzguf.zzj(bArrZzb);
                                str2 = strZza;
                                str3 = str6;
                                listZzk = zzgufVarZzj2;
                            }
                        }
                        str2 = strZza;
                    }
                    iZzg2 += iZzB2;
                    i17 = i2;
                    zzakdVar3 = zzakdVar3;
                    i8 = i8;
                    str9 = str4;
                    str8 = str5;
                    iZzB = iZzB;
                    i18 = i3;
                }
                i8 = i8;
                iZzg2 += iZzB2;
                i17 = i2;
                zzakdVar3 = zzakdVar3;
                i8 = i8;
                str9 = str4;
                str8 = str5;
                iZzB = iZzB;
                i18 = i3;
            }
            zzakdVar3 = zzakdVar3;
            iZzB2 = iZzB2;
            str5 = str8;
            i8 = i8;
            iZzg2 += iZzB2;
            i17 = i2;
            zzakdVar3 = zzakdVar3;
            i8 = i8;
            str9 = str4;
            str8 = str5;
            iZzB = iZzB;
            i18 = i3;
        }
        int i35 = i8;
        zzakdVar2 = zzakdVar3;
        if (zzakdVar2.zzb == null) {
        }
    }

    private static zzajy zzp(zzer zzerVar, int i) {
        zzerVar.zzh(i + 12);
        zzerVar.zzk(1);
        zzs(zzerVar);
        zzerVar.zzk(2);
        int iZzs = zzerVar.zzs();
        if ((iZzs & UserVerificationMethods.USER_VERIFY_PATTERN) != 0) {
            zzerVar.zzk(2);
        }
        if ((iZzs & 64) != 0) {
            zzerVar.zzk(zzerVar.zzs());
        }
        if ((iZzs & 32) != 0) {
            zzerVar.zzk(2);
        }
        zzerVar.zzk(1);
        zzs(zzerVar);
        String strZze = zzas.zze(zzerVar.zzs());
        if ("audio/mpeg".equals(strZze) || "audio/vnd.dts".equals(strZze) || "audio/vnd.dts.hd".equals(strZze)) {
            return new zzajy(strZze, null, -1L, -1L);
        }
        zzerVar.zzk(4);
        long jZzz = zzerVar.zzz();
        long jZzz2 = zzerVar.zzz();
        zzerVar.zzk(1);
        int iZzs2 = zzs(zzerVar);
        byte[] bArr = new byte[iZzs2];
        zzerVar.zzm(bArr, 0, iZzs2);
        return new zzajy(strZze, bArr, jZzz2 <= 0 ? -1L : jZzz2, jZzz > 0 ? jZzz : -1L);
    }

    private static zzajw zzq(zzer zzerVar, int i) {
        zzerVar.zzh(i + 8);
        zzerVar.zzk(4);
        return new zzajw(zzerVar.zzz(), zzerVar.zzz());
    }

    @Nullable
    private static Pair zzr(zzer zzerVar, int i, int i2) throws zzat {
        zzald zzaldVar;
        Pair pairCreate;
        int i3;
        int i4;
        byte[] bArr;
        int iZzg = zzerVar.zzg();
        while (iZzg - i < i2) {
            zzerVar.zzh(iZzg);
            int iZzB = zzerVar.zzB();
            zzaey.zza(iZzB > 0, "childAtomSize must be positive");
            if (zzerVar.zzB() == 1936289382) {
                int i5 = iZzg + 8;
                int i6 = 0;
                int i7 = -1;
                String strZzK = null;
                Integer numValueOf = null;
                while (i5 - iZzg < iZzB) {
                    zzerVar.zzh(i5);
                    int iZzB2 = zzerVar.zzB();
                    int iZzB3 = zzerVar.zzB();
                    if (iZzB3 == 1718775137) {
                        numValueOf = Integer.valueOf(zzerVar.zzB());
                    } else if (iZzB3 == 1935894637) {
                        zzerVar.zzk(4);
                        strZzK = zzerVar.zzK(4, StandardCharsets.UTF_8);
                    } else if (iZzB3 == 1935894633) {
                        i7 = i5;
                        i6 = iZzB2;
                    }
                    i5 += iZzB2;
                }
                if ("cenc".equals(strZzK) || "cbc1".equals(strZzK) || "cens".equals(strZzK) || "cbcs".equals(strZzK)) {
                    zzaey.zza(numValueOf != null, "frma atom is mandatory");
                    zzaey.zza(i7 != -1, "schi atom is mandatory");
                    int i8 = i7 + 8;
                    while (true) {
                        if (i8 - i7 >= i6) {
                            zzaldVar = null;
                            break;
                        }
                        zzerVar.zzh(i8);
                        int iZzB4 = zzerVar.zzB();
                        if (zzerVar.zzB() == 1952804451) {
                            int iZza = zza(zzerVar.zzB());
                            zzerVar.zzk(1);
                            if (iZza == 0) {
                                zzerVar.zzk(1);
                                i3 = 0;
                                i4 = 0;
                            } else {
                                int iZzs = zzerVar.zzs();
                                int i9 = (iZzs & 240) >> 4;
                                i3 = iZzs & 15;
                                i4 = i9;
                            }
                            boolean z = zzerVar.zzs() == 1;
                            int iZzs2 = zzerVar.zzs();
                            byte[] bArr2 = new byte[16];
                            zzerVar.zzm(bArr2, 0, 16);
                            if (z && iZzs2 == 0) {
                                int iZzs3 = zzerVar.zzs();
                                byte[] bArr3 = new byte[iZzs3];
                                zzerVar.zzm(bArr3, 0, iZzs3);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            zzaldVar = new zzald(z, strZzK, iZzs2, bArr2, i4, i3, bArr);
                            break;
                        }
                        i8 += iZzB4;
                    }
                    zzaey.zza(zzaldVar != null, "tenc atom is mandatory");
                    String str = zzfj.zza;
                    pairCreate = Pair.create(numValueOf, zzaldVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            iZzg += iZzB;
        }
        return null;
    }

    private static int zzs(zzer zzerVar) {
        int iZzs = zzerVar.zzs();
        int i = iZzs & 127;
        while ((iZzs & UserVerificationMethods.USER_VERIFY_PATTERN) == 128) {
            iZzs = zzerVar.zzs();
            i = (i << 7) | (iZzs & 127);
        }
        return i;
    }
}
