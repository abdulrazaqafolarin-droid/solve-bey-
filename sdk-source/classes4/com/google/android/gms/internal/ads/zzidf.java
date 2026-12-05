package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzidf<T> implements zzidu<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zziem.zzs();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzidc zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzief zzm;
    private final zzibc zzn;

    private zzidf(int[] iArr, Object[] objArr, int i, int i2, zzidc zzidcVar, boolean z, int[] iArr2, int i3, int i4, zzidi zzidiVar, zzico zzicoVar, zzief zziefVar, zzibc zzibcVar, zzicx zzicxVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzidcVar instanceof zzibr;
        boolean z2 = false;
        if (zzibcVar != null && (zzidcVar instanceof zzibn)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i3;
        this.zzl = i4;
        this.zzm = zziefVar;
        this.zzn = zzibcVar;
        this.zzg = zzidcVar;
    }

    private final int zzA(int i) {
        return this.zzc[i + 1];
    }

    private final int zzB(int i) {
        return this.zzc[i + 2];
    }

    private static int zzC(int i) {
        return (i >>> 20) & 255;
    }

    private static boolean zzD(int i) {
        return (i & 536870912) != 0;
    }

    private static boolean zzE(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzibr) {
            return ((zzibr) obj).zzaX();
        }
        return true;
    }

    private static void zzF(Object obj) {
        if (!zzE(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private static double zzG(Object obj, long j) {
        return ((Double) zziem.zzn(obj, j)).doubleValue();
    }

    private static float zzH(Object obj, long j) {
        return ((Float) zziem.zzn(obj, j)).floatValue();
    }

    private static int zzI(Object obj, long j) {
        return ((Integer) zziem.zzn(obj, j)).intValue();
    }

    private static long zzJ(Object obj, long j) {
        return ((Long) zziem.zzn(obj, j)).longValue();
    }

    private static boolean zzK(Object obj, long j) {
        return ((Boolean) zziem.zzn(obj, j)).booleanValue();
    }

    private final boolean zzL(Object obj, Object obj2, int i) {
        return zzN(obj, i) == zzN(obj2, i);
    }

    private final boolean zzM(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzN(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private final boolean zzN(Object obj, int i) {
        int iZzB = zzB(i);
        long j = iZzB & 1048575;
        if (j != 1048575) {
            return (zziem.zzd(obj, j) & (1 << (iZzB >>> 20))) != 0;
        }
        int iZzA = zzA(i);
        long j2 = iZzA & 1048575;
        switch (zzC(iZzA)) {
            case 0:
                return Double.doubleToRawLongBits(zziem.zzl(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zziem.zzj(obj, j2)) != 0;
            case 2:
                return zziem.zzf(obj, j2) != 0;
            case 3:
                return zziem.zzf(obj, j2) != 0;
            case 4:
                return zziem.zzd(obj, j2) != 0;
            case 5:
                return zziem.zzf(obj, j2) != 0;
            case 6:
                return zziem.zzd(obj, j2) != 0;
            case 7:
                return zziem.zzh(obj, j2);
            case 8:
                Object objZzn = zziem.zzn(obj, j2);
                if (objZzn instanceof String) {
                    return !((String) objZzn).isEmpty();
                }
                if (objZzn instanceof zzian) {
                    return !zzian.zza.equals(objZzn);
                }
                throw new IllegalArgumentException();
            case 9:
                return zziem.zzn(obj, j2) != null;
            case 10:
                return !zzian.zza.equals(zziem.zzn(obj, j2));
            case 11:
                return zziem.zzd(obj, j2) != 0;
            case 12:
                return zziem.zzd(obj, j2) != 0;
            case 13:
                return zziem.zzd(obj, j2) != 0;
            case 14:
                return zziem.zzf(obj, j2) != 0;
            case 15:
                return zziem.zzd(obj, j2) != 0;
            case 16:
                return zziem.zzf(obj, j2) != 0;
            case 17:
                return zziem.zzn(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzO(Object obj, int i) {
        int iZzB = zzB(i);
        long j = 1048575 & iZzB;
        if (j == 1048575) {
            return;
        }
        zziem.zze(obj, j, (1 << (iZzB >>> 20)) | zziem.zzd(obj, j));
    }

    private final boolean zzP(Object obj, int i, int i2) {
        return zziem.zzd(obj, (long) (zzB(i2) & 1048575)) == i;
    }

    private final void zzQ(Object obj, int i, int i2) {
        zziem.zze(obj, zzB(i2) & 1048575, i);
    }

    private final int zzR(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzS(i, 0);
    }

    private final int zzS(int i, int i2) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static final int zzT(byte[] bArr, int i, int i2, zzies zziesVar, Class cls, zziab zziabVar) throws IOException {
        int i3;
        zzies zziesVar2 = zzies.zza;
        switch (zziesVar.ordinal()) {
            case 0:
                i3 = i + 8;
                zziabVar.zzc = Double.valueOf(Double.longBitsToDouble(zziac.zze(bArr, i)));
                break;
            case 1:
                i3 = i + 4;
                zziabVar.zzc = Float.valueOf(Float.intBitsToFloat(zziac.zzd(bArr, i)));
                break;
            case 2:
            case 3:
                int iZzc = zziac.zzc(bArr, i, zziabVar);
                zziabVar.zzc = Long.valueOf(zziabVar.zzb);
                return iZzc;
            case 4:
            case 12:
            case 13:
                int iZza = zziac.zza(bArr, i, zziabVar);
                zziabVar.zzc = Integer.valueOf(zziabVar.zza);
                return iZza;
            case 5:
            case 15:
                i3 = i + 8;
                zziabVar.zzc = Long.valueOf(zziac.zze(bArr, i));
                break;
            case 6:
            case 14:
                i3 = i + 4;
                zziabVar.zzc = Integer.valueOf(zziac.zzd(bArr, i));
                break;
            case 7:
                int iZzc2 = zziac.zzc(bArr, i, zziabVar);
                zziabVar.zzc = Boolean.valueOf(zziabVar.zzb != 0);
                return iZzc2;
            case 8:
                return zziac.zzf(bArr, i, zziabVar);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return zziac.zzh(zzidm.zza().zzb(cls), bArr, i, i2, zziabVar);
            case 11:
                return zziac.zzg(bArr, i, zziabVar);
            case 16:
                int iZza2 = zziac.zza(bArr, i, zziabVar);
                zziabVar.zzc = Integer.valueOf(zziaq.zzK(zziabVar.zza));
                return iZza2;
            case 17:
                int iZzc3 = zziac.zzc(bArr, i, zziabVar);
                zziabVar.zzc = Long.valueOf(zziaq.zzL(zziabVar.zzb));
                return iZzc3;
        }
        return i3;
    }

    private static final void zzU(int i, Object obj, zzieu zzieuVar) throws IOException {
        if (obj instanceof String) {
            zzieuVar.zzm(i, (String) obj);
        } else {
            zzieuVar.zzn(i, (zzian) obj);
        }
    }

    public static zzieg zzh(Object obj) {
        zzibr zzibrVar = (zzibr) obj;
        zzieg zziegVar = zzibrVar.zzt;
        if (zziegVar != zzieg.zza()) {
            return zziegVar;
        }
        zzieg zziegVarZzb = zzieg.zzb();
        zzibrVar.zzt = zziegVarZzb;
        return zziegVarZzb;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0266  */
    /* JADX WARN: Code duplicated, block: B:126:0x0269  */
    /* JADX WARN: Code duplicated, block: B:129:0x0280  */
    /* JADX WARN: Code duplicated, block: B:131:0x0284  */
    /* JADX WARN: Code duplicated, block: B:170:0x0349  */
    /* JADX WARN: Code duplicated, block: B:185:0x0396  */
    /* JADX WARN: Code duplicated, block: B:188:0x039f  */
    public static zzidf zzm(Class cls, zzicz zziczVar, zzidi zzidiVar, zzico zzicoVar, zzief zziefVar, zzibc zzibcVar, zzicx zzicxVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i19;
        int i20;
        int i21;
        Field fieldZzn;
        int i22;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        Object obj;
        Field fieldZzn2;
        int i28;
        Object obj2;
        Field fieldZzn3;
        int i29;
        char cCharAt10;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        int i32;
        char cCharAt13;
        if (!(zziczVar instanceof zzido)) {
            throw null;
        }
        zzido zzidoVar = (zzido) zziczVar;
        String strZzd = zzidoVar.zzd();
        int length = strZzd.length();
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (strZzd.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int iCharAt3 = strZzd.charAt(i);
        if (iCharAt3 >= 55296) {
            int i35 = iCharAt3 & 8191;
            int i36 = 13;
            while (true) {
                i32 = i34 + 1;
                cCharAt13 = strZzd.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i32;
            }
            iCharAt3 = i35 | (cCharAt13 << i36);
            i34 = i32;
        }
        if (iCharAt3 == 0) {
            i4 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i2 = 0;
            i5 = 0;
            i3 = 0;
            iArr = zza;
            i6 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt4 = strZzd.charAt(i34);
            if (iCharAt4 >= 55296) {
                int i38 = iCharAt4 & 8191;
                int i39 = 13;
                while (true) {
                    i14 = i37 + 1;
                    cCharAt8 = strZzd.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i14;
                }
                iCharAt4 = i38 | (cCharAt8 << i39);
                i37 = i14;
            }
            int i40 = i37 + 1;
            int iCharAt5 = strZzd.charAt(i37);
            if (iCharAt5 >= 55296) {
                int i41 = iCharAt5 & 8191;
                int i42 = 13;
                while (true) {
                    i13 = i40 + 1;
                    cCharAt7 = strZzd.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i13;
                }
                iCharAt5 = i41 | (cCharAt7 << i42);
                i40 = i13;
            }
            int i43 = i40 + 1;
            int iCharAt6 = strZzd.charAt(i40);
            if (iCharAt6 >= 55296) {
                int i44 = iCharAt6 & 8191;
                int i45 = 13;
                while (true) {
                    i12 = i43 + 1;
                    cCharAt6 = strZzd.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i12;
                }
                iCharAt6 = i44 | (cCharAt6 << i45);
                i43 = i12;
            }
            int i46 = i43 + 1;
            int iCharAt7 = strZzd.charAt(i43);
            if (iCharAt7 >= 55296) {
                int i47 = iCharAt7 & 8191;
                int i48 = 13;
                while (true) {
                    i11 = i46 + 1;
                    cCharAt5 = strZzd.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i11;
                }
                iCharAt7 = i47 | (cCharAt5 << i48);
                i46 = i11;
            }
            int i49 = i46 + 1;
            iCharAt = strZzd.charAt(i46);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & 8191;
                int i51 = 13;
                while (true) {
                    i10 = i49 + 1;
                    cCharAt4 = strZzd.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i10;
                }
                iCharAt = i50 | (cCharAt4 << i51);
                i49 = i10;
            }
            int i52 = i49 + 1;
            iCharAt2 = strZzd.charAt(i49);
            if (iCharAt2 >= 55296) {
                int i53 = iCharAt2 & 8191;
                int i54 = 13;
                while (true) {
                    i9 = i52 + 1;
                    cCharAt3 = strZzd.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i9;
                }
                iCharAt2 = i53 | (cCharAt3 << i54);
                i52 = i9;
            }
            int i55 = i52 + 1;
            int iCharAt8 = strZzd.charAt(i52);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & 8191;
                int i57 = 13;
                while (true) {
                    i8 = i55 + 1;
                    cCharAt2 = strZzd.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i8;
                }
                iCharAt8 = i56 | (cCharAt2 << i57);
                i55 = i8;
            }
            int i58 = i55 + 1;
            int iCharAt9 = strZzd.charAt(i55);
            if (iCharAt9 >= 55296) {
                int i59 = iCharAt9 & 8191;
                int i60 = 13;
                while (true) {
                    i7 = i58 + 1;
                    cCharAt = strZzd.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i7;
                }
                iCharAt9 = i59 | (cCharAt << i60);
                i58 = i7;
            }
            int i61 = iCharAt4 + iCharAt4 + iCharAt5;
            int[] iArr2 = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i2 = iCharAt6;
            i3 = iCharAt9;
            i4 = i61;
            iArr = iArr2;
            i5 = iCharAt7;
            i6 = iCharAt4;
            i34 = i58;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzidoVar.zze();
        Class<?> cls2 = zzidoVar.zzb().getClass();
        int i62 = i3 + iCharAt2;
        int i63 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i63];
        int i64 = i3;
        int i65 = i62;
        int i66 = 0;
        int i67 = 0;
        while (i34 < length) {
            int i68 = i34 + 1;
            int iCharAt10 = strZzd.charAt(i34);
            if (iCharAt10 >= c) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i31 = i70 + 1;
                    cCharAt12 = strZzd.charAt(i70);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i31;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i15 = i31;
            } else {
                i15 = i68;
            }
            int i72 = i15 + 1;
            int iCharAt11 = strZzd.charAt(i15);
            if (iCharAt11 >= c) {
                int i73 = iCharAt11 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i30 = i74 + 1;
                    cCharAt11 = strZzd.charAt(i74);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i75;
                    i75 += 13;
                    i74 = i30;
                }
                iCharAt11 = i73 | (cCharAt11 << i75);
                i16 = i30;
            } else {
                i16 = i72;
            }
            if ((iCharAt11 & UserVerificationMethods.USER_VERIFY_ALL) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int i76 = iCharAt11 & 255;
            int i77 = length;
            int i78 = iCharAt11 & 2048;
            int i79 = i5;
            if (i76 >= 51) {
                int i80 = i16 + 1;
                int iCharAt12 = strZzd.charAt(i16);
                if (iCharAt12 >= 55296) {
                    int i81 = iCharAt12 & 8191;
                    int i82 = i80;
                    int i83 = 13;
                    while (true) {
                        i29 = i82 + 1;
                        cCharAt10 = strZzd.charAt(i82);
                        i17 = i2;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i81 |= (cCharAt10 & 8191) << i83;
                        i83 += 13;
                        i82 = i29;
                        i2 = i17;
                    }
                    iCharAt12 = i81 | (cCharAt10 << i83);
                    i25 = i29;
                } else {
                    i17 = i2;
                    i25 = i80;
                }
                int i84 = i76 - 51;
                int i85 = i25;
                if (i84 == 9 || i84 == 17) {
                    i26 = i4 + 1;
                    int i86 = i67 / 3;
                    objArr[i86 + i86 + 1] = objArrZze[i4];
                } else {
                    if (i84 == 12) {
                        if (zzidoVar.zzc() == 1 || i78 != 0) {
                            i26 = i4 + 1;
                            int i87 = i67 / 3;
                            objArr[i87 + i87 + 1] = objArrZze[i4];
                        } else {
                            i78 = 0;
                        }
                    }
                    i27 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i27];
                    if (obj instanceof Field) {
                        fieldZzn2 = (Field) obj;
                    } else {
                        fieldZzn2 = zzn(cls2, (String) obj);
                        objArrZze[i27] = fieldZzn2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzn2);
                    i28 = i27 + 1;
                    obj2 = objArrZze[i28];
                    int i88 = i78;
                    if (obj2 instanceof Field) {
                        fieldZzn3 = (Field) obj2;
                    } else {
                        fieldZzn3 = zzn(cls2, (String) obj2);
                        objArrZze[i28] = fieldZzn3;
                    }
                    i18 = i4;
                    i19 = i85;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzn3);
                    i20 = 0;
                    strZzd = strZzd;
                    zzidoVar = zzidoVar;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i21 = i88;
                }
                i4 = i26;
                i27 = iCharAt12 + iCharAt12;
                obj = objArrZze[i27];
                if (obj instanceof Field) {
                    fieldZzn2 = (Field) obj;
                } else {
                    fieldZzn2 = zzn(cls2, (String) obj);
                    objArrZze[i27] = fieldZzn2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzn2);
                i28 = i27 + 1;
                obj2 = objArrZze[i28];
                int i89 = i78;
                if (obj2 instanceof Field) {
                    fieldZzn3 = (Field) obj2;
                } else {
                    fieldZzn3 = zzn(cls2, (String) obj2);
                    objArrZze[i28] = fieldZzn3;
                }
                i18 = i4;
                i19 = i85;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzn3);
                i20 = 0;
                strZzd = strZzd;
                zzidoVar = zzidoVar;
                iObjectFieldOffset = iObjectFieldOffset4;
                i21 = i89;
            } else {
                i17 = i2;
                i18 = i4 + 1;
                Field fieldZzn4 = zzn(cls2, (String) objArrZze[i4]);
                if (i76 == 9 || i76 == 17) {
                    int i90 = i67 / 3;
                    objArr[i90 + i90 + 1] = fieldZzn4.getType();
                } else {
                    if (i76 != 27) {
                        if (i76 == 49) {
                            i24 = i4 + 2;
                            i23 = 1;
                        } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                            zzidoVar = zzidoVar;
                            if (zzidoVar.zzc() == 1 || i78 != 0) {
                                i24 = i4 + 2;
                                int i91 = i67 / 3;
                                objArr[i91 + i91 + 1] = objArrZze[i18];
                                i18 = i24;
                            } else {
                                i78 = 0;
                            }
                        } else if (i76 == 50) {
                            int i92 = i4 + 2;
                            int i93 = i64 + 1;
                            iArr[i64] = i67;
                            int i94 = i67 / 3;
                            int i95 = i94 + i94;
                            objArr[i95] = objArrZze[i18];
                            if (i78 != 0) {
                                i18 = i4 + 3;
                                objArr[i95 + 1] = objArrZze[i92];
                                i64 = i93;
                                zzidoVar = zzidoVar;
                            } else {
                                i18 = i92;
                                i64 = i93;
                                i78 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzn4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i76 > 17) {
                            i19 = i16;
                            i20 = 0;
                        } else {
                            int i96 = i16 + 1;
                            int iCharAt13 = strZzd.charAt(i16);
                            if (iCharAt13 >= 55296) {
                                int i97 = iCharAt13 & 8191;
                                int i98 = 13;
                                while (true) {
                                    i22 = i96 + 1;
                                    cCharAt9 = strZzd.charAt(i96);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i97 |= (cCharAt9 & 8191) << i98;
                                    i98 += 13;
                                    i96 = i22;
                                }
                                iCharAt13 = i97 | (cCharAt9 << i98);
                                i96 = i22;
                            }
                            int i99 = i6 + i6 + (iCharAt13 / 32);
                            Object obj3 = objArrZze[i99];
                            i19 = i96;
                            if (obj3 instanceof Field) {
                                fieldZzn = (Field) obj3;
                            } else {
                                fieldZzn = zzn(cls2, (String) obj3);
                                objArrZze[i99] = fieldZzn;
                            }
                            i20 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzn);
                        }
                        if (i76 >= 18 && i76 <= 49) {
                            iArr[i65] = iObjectFieldOffset;
                            i65++;
                        }
                        i21 = i78;
                    } else {
                        i23 = 1;
                        i24 = i4 + 2;
                    }
                    int i100 = i67 / 3;
                    objArr[i100 + i100 + i23] = objArrZze[i18];
                    i18 = i24;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzn4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) != 0) {
                        i19 = i16;
                        i20 = 0;
                    } else {
                        i19 = i16;
                        i20 = 0;
                    }
                    if (i76 >= 18) {
                        iArr[i65] = iObjectFieldOffset;
                        i65++;
                    }
                    i21 = i78;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzn4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    i19 = i16;
                    i20 = 0;
                } else {
                    i19 = i16;
                    i20 = 0;
                }
                if (i76 >= 18) {
                    iArr[i65] = iObjectFieldOffset;
                    i65++;
                }
                i21 = i78;
            }
            int i101 = i67 + 1;
            iArr3[i67] = iCharAt10;
            int i102 = i67 + 2;
            Class<?> cls3 = cls2;
            iArr3[i101] = iObjectFieldOffset | (i21 != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? 268435456 : 0) | (i76 << 20);
            i67 += 3;
            iArr3[i102] = (i20 << 20) | iObjectFieldOffset2;
            strZzd = strZzd;
            i4 = i18;
            length = i77;
            i5 = i79;
            cls2 = cls3;
            zzidoVar = zzidoVar;
            i34 = i19;
            i2 = i17;
            c = 55296;
        }
        return new zzidf(iArr3, objArr, i2, i5, zzidoVar.zzb(), false, iArr, i3, i62, zzidiVar, zzicoVar, zziefVar, zzibcVar, zzicxVar);
    }

    private static Field zzn(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString(), e);
        }
    }

    private final void zzo(Object obj, Object obj2, int i) {
        if (zzN(obj2, i)) {
            int iZzA = zzA(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzA;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i2 = this.zzc[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i2);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            zzidu zziduVarZzq = zzq(i);
            if (!zzN(obj, i)) {
                if (zzE(object)) {
                    Object objZza = zziduVarZzq.zza();
                    zziduVarZzq.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzO(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzE(object2)) {
                Object objZza2 = zziduVarZzq.zza();
                zziduVarZzq.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zziduVarZzq.zzd(object2, object);
        }
    }

    private final void zzp(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzP(obj2, i2, i)) {
            int iZzA = zzA(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzA;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i3 = iArr[i];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i3);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            zzidu zziduVarZzq = zzq(i);
            if (!zzP(obj, i2, i)) {
                if (zzE(object)) {
                    Object objZza = zziduVarZzq.zza();
                    zziduVarZzq.zzd(objZza, object);
                    unsafe.putObject(obj, j, objZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzQ(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzE(object2)) {
                Object objZza2 = zziduVarZzq.zza();
                zziduVarZzq.zzd(objZza2, object2);
                unsafe.putObject(obj, j, objZza2);
                object2 = objZza2;
            }
            zziduVarZzq.zzd(object2, object);
        }
    }

    private final zzidu zzq(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzidu zziduVar = (zzidu) objArr[i3];
        if (zziduVar != null) {
            return zziduVar;
        }
        zzidu zziduVarZzb = zzidm.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zziduVarZzb;
        return zziduVarZzb;
    }

    private final Object zzr(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final zzibx zzs(int i) {
        int i2 = i / 3;
        return (zzibx) this.zzd[i2 + i2 + 1];
    }

    private final Object zzt(Object obj, int i) {
        zzidu zziduVarZzq = zzq(i);
        int iZzA = zzA(i) & 1048575;
        if (!zzN(obj, i)) {
            return zziduVarZzq.zza();
        }
        Object object = zzb.getObject(obj, iZzA);
        if (zzE(object)) {
            return object;
        }
        Object objZza = zziduVarZzq.zza();
        if (object != null) {
            zziduVarZzq.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzu(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzA(i) & 1048575, obj2);
        zzO(obj, i);
    }

    private final Object zzv(Object obj, int i, int i2) {
        zzidu zziduVarZzq = zzq(i2);
        if (!zzP(obj, i, i2)) {
            return zziduVarZzq.zza();
        }
        Object object = zzb.getObject(obj, zzA(i2) & 1048575);
        if (zzE(object)) {
            return object;
        }
        Object objZza = zziduVarZzq.zza();
        if (object != null) {
            zziduVarZzq.zzd(objZza, object);
        }
        return objZza;
    }

    private final void zzw(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzA(i2) & 1048575, obj2);
        zzQ(obj, i, i2);
    }

    private final Object zzx(Object obj, int i, Object obj2, zzief zziefVar, Object obj3) {
        zzibx zzibxVarZzs;
        int i2 = this.zzc[i];
        Object objZzn = zziem.zzn(obj, zzA(i) & 1048575);
        if (objZzn == null || (zzibxVarZzs = zzs(i)) == null) {
            return obj2;
        }
        zzicu zzicuVarZze = ((zzicv) zzr(i)).zze();
        Iterator it = ((zzicw) objZzn).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!zzibxVarZzs.zza(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = zziefVar.zzh(obj3);
                }
                int iZzc = zzicv.zzc(zzicuVarZze, entry.getKey(), entry.getValue());
                zzian zzianVar = zzian.zza;
                byte[] bArr = new byte[iZzc];
                int i3 = zziaw.zzf;
                zziat zziatVar = new zziat(bArr, 0, iZzc);
                try {
                    zzicv.zzb(zziatVar, zzicuVarZze, entry.getKey(), entry.getValue());
                    zziefVar.zzd(obj2, i2, zziaj.zza(zziatVar, bArr));
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj2;
    }

    private static boolean zzy(Object obj, int i, zzidu zziduVar) {
        return zziduVar.zzl(zziem.zzn(obj, i & 1048575));
    }

    private final void zzz(Object obj, int i, zzidp zzidpVar) throws IOException {
        long j = i & 1048575;
        if (zzD(i)) {
            zziem.zzo(obj, j, zzidpVar.zzn());
        } else if (this.zzi) {
            zziem.zzo(obj, j, zzidpVar.zzm());
        } else {
            zziem.zzo(obj, j, zzidpVar.zzq());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzidu
    public final Object zza() {
        return ((zzibr) this.zzg).zzbg();
    }

    @Override // com.google.android.gms.internal.ads.zzidu
    public final boolean zzb(Object obj, Object obj2) {
        boolean zZzG;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzA = zzA(i);
            long j = iZzA & 1048575;
            switch (zzC(iZzA)) {
                case 0:
                    if (!zzL(obj, obj2, i) || Double.doubleToLongBits(zziem.zzl(obj, j)) != Double.doubleToLongBits(zziem.zzl(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzL(obj, obj2, i) || Float.floatToIntBits(zziem.zzj(obj, j)) != Float.floatToIntBits(zziem.zzj(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzL(obj, obj2, i) || zziem.zzf(obj, j) != zziem.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzL(obj, obj2, i) || zziem.zzf(obj, j) != zziem.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzL(obj, obj2, i) || zziem.zzd(obj, j) != zziem.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzL(obj, obj2, i) || zziem.zzf(obj, j) != zziem.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzL(obj, obj2, i) || zziem.zzd(obj, j) != zziem.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzL(obj, obj2, i) || zziem.zzh(obj, j) != zziem.zzh(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzL(obj, obj2, i) || !zzidw.zzG(zziem.zzn(obj, j), zziem.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzL(obj, obj2, i) || !zzidw.zzG(zziem.zzn(obj, j), zziem.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzL(obj, obj2, i) || !zzidw.zzG(zziem.zzn(obj, j), zziem.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzL(obj, obj2, i) || zziem.zzd(obj, j) != zziem.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzL(obj, obj2, i) || zziem.zzd(obj, j) != zziem.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzL(obj, obj2, i) || zziem.zzd(obj, j) != zziem.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzL(obj, obj2, i) || zziem.zzf(obj, j) != zziem.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzL(obj, obj2, i) || zziem.zzd(obj, j) != zziem.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzL(obj, obj2, i) || zziem.zzf(obj, j) != zziem.zzf(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzL(obj, obj2, i) || !zzidw.zzG(zziem.zzn(obj, j), zziem.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case ConnectionResult.API_DISABLED /* 23 */:
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzG = zzidw.zzG(zziem.zzn(obj, j), zziem.zzn(obj2, j));
                    break;
                case 50:
                    zZzG = zzidw.zzG(zziem.zzn(obj, j), zziem.zzn(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                case 68:
                    long jZzB = zzB(i) & 1048575;
                    if (zziem.zzd(obj, jZzB) != zziem.zzd(obj2, jZzB) || !zzidw.zzG(zziem.zzn(obj, j), zziem.zzn(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzG) {
                return false;
            }
        }
        if (!((zzibr) obj).zzt.equals(((zzibr) obj2).zzt)) {
            return false;
        }
        if (this.zzh) {
            return ((zzibn) obj).zza.equals(((zzibn) obj2).zza);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzidu
    public final int zzc(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i3 >= iArr.length) {
                int iHashCode = (i4 * 53) + ((zzibr) obj).zzt.hashCode();
                return this.zzh ? (iHashCode * 53) + ((zzibn) obj).zza.zza.hashCode() : iHashCode;
            }
            int iZzA = zzA(i3);
            int i5 = 1048575 & iZzA;
            int iZzC = zzC(iZzA);
            int i6 = iArr[i3];
            long j = i5;
            int iHashCode2 = 37;
            switch (iZzC) {
                case 0:
                    i = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zziem.zzl(obj, j));
                    byte[] bArr = zzice.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zziem.zzj(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i4 * 53;
                    jDoubleToLongBits = zziem.zzf(obj, j);
                    byte[] bArr2 = zzice.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i4 * 53;
                    jDoubleToLongBits = zziem.zzf(obj, j);
                    byte[] bArr3 = zzice.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i4 * 53;
                    iFloatToIntBits = zziem.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i4 * 53;
                    jDoubleToLongBits = zziem.zzf(obj, j);
                    byte[] bArr4 = zzice.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i4 * 53;
                    iFloatToIntBits = zziem.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i4 * 53;
                    iFloatToIntBits = zzice.zzb(zziem.zzh(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i4 * 53;
                    iFloatToIntBits = ((String) zziem.zzn(obj, j)).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i4 * 53;
                    Object objZzn = zziem.zzn(obj, j);
                    if (objZzn != null) {
                        iHashCode2 = objZzn.hashCode();
                    }
                    i4 = i2 + iHashCode2;
                    break;
                case 10:
                    i = i4 * 53;
                    iFloatToIntBits = zziem.zzn(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i4 * 53;
                    iFloatToIntBits = zziem.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i4 * 53;
                    iFloatToIntBits = zziem.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i4 * 53;
                    iFloatToIntBits = zziem.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i4 * 53;
                    jDoubleToLongBits = zziem.zzf(obj, j);
                    byte[] bArr5 = zzice.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i4 * 53;
                    iFloatToIntBits = zziem.zzd(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i4 * 53;
                    jDoubleToLongBits = zziem.zzf(obj, j);
                    byte[] bArr6 = zzice.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i4 * 53;
                    Object objZzn2 = zziem.zzn(obj, j);
                    if (objZzn2 != null) {
                        iHashCode2 = objZzn2.hashCode();
                    }
                    i4 = i2 + iHashCode2;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case ConnectionResult.API_DISABLED /* 23 */:
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i4 * 53;
                    iFloatToIntBits = zziem.zzn(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i4 * 53;
                    iFloatToIntBits = zziem.zzn(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzG(obj, j));
                        byte[] bArr7 = zzice.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzH(obj, j));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzJ(obj, j);
                        byte[] bArr8 = zzice.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzJ(obj, j);
                        byte[] bArr9 = zzice.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzI(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzJ(obj, j);
                        byte[] bArr10 = zzice.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzI(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzice.zzb(zzK(obj, j));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = ((String) zziem.zzn(obj, j)).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zziem.zzn(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zziem.zzn(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzI(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzI(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzI(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzJ(obj, j);
                        byte[] bArr11 = zzice.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzI(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzJ(obj, j);
                        byte[] bArr12 = zzice.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (zzP(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zziem.zzn(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
            }
            i3 += 3;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzidu
    public final void zzd(Object obj, Object obj2) {
        zzF(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zzidw.zzI(this.zzm, obj, obj2);
                if (this.zzh) {
                    zzidw.zzH(this.zzn, obj, obj2);
                    return;
                }
                return;
            }
            int iZzA = zzA(i);
            int i2 = 1048575 & iZzA;
            int iZzC = zzC(iZzA);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzC) {
                case 0:
                    if (zzN(obj2, i)) {
                        zziem.zzm(obj, j, zziem.zzl(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 1:
                    if (zzN(obj2, i)) {
                        zziem.zzk(obj, j, zziem.zzj(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 2:
                    if (zzN(obj2, i)) {
                        zziem.zzg(obj, j, zziem.zzf(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 3:
                    if (zzN(obj2, i)) {
                        zziem.zzg(obj, j, zziem.zzf(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 4:
                    if (zzN(obj2, i)) {
                        zziem.zze(obj, j, zziem.zzd(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 5:
                    if (zzN(obj2, i)) {
                        zziem.zzg(obj, j, zziem.zzf(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 6:
                    if (zzN(obj2, i)) {
                        zziem.zze(obj, j, zziem.zzd(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 7:
                    if (zzN(obj2, i)) {
                        zziem.zzi(obj, j, zziem.zzh(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 8:
                    if (zzN(obj2, i)) {
                        zziem.zzo(obj, j, zziem.zzn(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 9:
                    zzo(obj, obj2, i);
                    break;
                case 10:
                    if (zzN(obj2, i)) {
                        zziem.zzo(obj, j, zziem.zzn(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 11:
                    if (zzN(obj2, i)) {
                        zziem.zze(obj, j, zziem.zzd(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 12:
                    if (zzN(obj2, i)) {
                        zziem.zze(obj, j, zziem.zzd(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 13:
                    if (zzN(obj2, i)) {
                        zziem.zze(obj, j, zziem.zzd(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 14:
                    if (zzN(obj2, i)) {
                        zziem.zzg(obj, j, zziem.zzf(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 15:
                    if (zzN(obj2, i)) {
                        zziem.zze(obj, j, zziem.zzd(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 16:
                    if (zzN(obj2, i)) {
                        zziem.zzg(obj, j, zziem.zzf(obj2, j));
                        zzO(obj, i);
                    }
                    break;
                case 17:
                    zzo(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case ConnectionResult.API_DISABLED /* 23 */:
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzicd zzicdVarZzh = (zzicd) zziem.zzn(obj, j);
                    zzicd zzicdVar = (zzicd) zziem.zzn(obj2, j);
                    int size = zzicdVarZzh.size();
                    int size2 = zzicdVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzicdVarZzh.zza()) {
                            zzicdVarZzh = zzicdVarZzh.zzh(size2 + size);
                        }
                        zzicdVarZzh.addAll(zzicdVar);
                    }
                    if (size > 0) {
                        zzicdVar = zzicdVarZzh;
                    }
                    zziem.zzo(obj, j, zzicdVar);
                    break;
                case 50:
                    int i4 = zzidw.zza;
                    zziem.zzo(obj, j, zzicx.zzb(zziem.zzn(obj, j), zziem.zzn(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzP(obj2, i3, i)) {
                        zziem.zzo(obj, j, zziem.zzn(obj2, j));
                        zzQ(obj, i3, i);
                    }
                    break;
                case 60:
                    zzp(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (zzP(obj2, i3, i)) {
                        zziem.zzo(obj, j, zziem.zzn(obj2, j));
                        zzQ(obj, i3, i);
                    }
                    break;
                case 68:
                    zzp(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0398  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ea  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v115, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v118, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v120, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v137 */
    /* JADX WARN: Type inference failed for: r0v185, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v253, types: [int] */
    /* JADX WARN: Type inference failed for: r0v262 */
    /* JADX WARN: Type inference failed for: r0v263 */
    /* JADX WARN: Type inference failed for: r0v264 */
    /* JADX WARN: Type inference failed for: r0v265 */
    /* JADX WARN: Type inference failed for: r0v266 */
    /* JADX WARN: Type inference failed for: r0v267 */
    /* JADX WARN: Type inference failed for: r0v268 */
    /* JADX WARN: Type inference failed for: r0v269 */
    /* JADX WARN: Type inference failed for: r0v270 */
    /* JADX WARN: Type inference failed for: r0v271 */
    /* JADX WARN: Type inference failed for: r0v272 */
    /* JADX WARN: Type inference failed for: r0v273 */
    /* JADX WARN: Type inference failed for: r0v274 */
    /* JADX WARN: Type inference failed for: r0v275 */
    /* JADX WARN: Type inference failed for: r0v276 */
    /* JADX WARN: Type inference failed for: r0v277 */
    /* JADX WARN: Type inference failed for: r13v4, types: [int] */
    /* JADX WARN: Type inference failed for: r13v5, types: [int] */
    /* JADX WARN: Type inference failed for: r13v6, types: [int] */
    /* JADX WARN: Type inference failed for: r13v7, types: [int] */
    /* JADX WARN: Type inference failed for: r13v9, types: [int] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v116, types: [int] */
    /* JADX WARN: Type inference failed for: r1v119, types: [int] */
    /* JADX WARN: Type inference failed for: r1v156 */
    /* JADX WARN: Type inference failed for: r1v159 */
    /* JADX WARN: Type inference failed for: r1v160 */
    /* JADX WARN: Type inference failed for: r1v161 */
    /* JADX WARN: Type inference failed for: r1v162 */
    /* JADX WARN: Type inference failed for: r1v163 */
    /* JADX WARN: Type inference failed for: r1v164 */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v166 */
    /* JADX WARN: Type inference failed for: r1v76, types: [int] */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r2v32, types: [int] */
    /* JADX WARN: Type inference failed for: r2v40, types: [int] */
    /* JADX WARN: Type inference failed for: r2v42, types: [int] */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49, types: [int] */
    /* JADX WARN: Type inference failed for: r2v77, types: [int] */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81, types: [int] */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r2v95 */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31, types: [int] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v38, types: [int] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v45, types: [int] */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32, types: [int] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v39, types: [int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.gms.internal.ads.zzidu
    public final int zze(Object obj) {
        int i;
        ?? r16;
        ?? r5;
        int iZzA;
        int iZzA2;
        int iZzA3;
        int iZzB;
        int iZzA4;
        int iZzA5;
        int iZzc;
        int iZzA6;
        ?? Zzs;
        int size;
        int iZzA7;
        int iZzc2;
        int iZzA8;
        int iZzc3;
        int iZzA9;
        ?? r3;
        int iZzaT;
        int iZzA10;
        ?? ZzA;
        ?? ZzD;
        int iZzB2;
        int iZzA11;
        int iZzA12;
        ?? r4;
        ?? r6;
        ?? r1;
        Unsafe unsafe = zzb;
        boolean z = false;
        int i2 = 1048575;
        ?? r2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (true) {
            int[] iArr = this.zzc;
            if (i3 >= iArr.length) {
                int iZzi = i4 + ((zzibr) obj).zzt.zzi();
                if (!this.zzh) {
                    return iZzi;
                }
                zzieb zziebVar = ((zzibn) obj).zza.zza;
                int iZzc4 = zziebVar.zzc();
                int iZzj = 0;
                for (int i6 = 0; i6 < iZzc4; i6++) {
                    Map.Entry entryZzd = zziebVar.zzd(i6);
                    iZzj += zzibg.zzj((zzibf) ((zzidy) entryZzd).zza(), entryZzd.getValue());
                }
                for (Map.Entry entry : zziebVar.zze()) {
                    iZzj += zzibg.zzj((zzibf) entry.getKey(), entry.getValue());
                }
                return iZzi + iZzj;
            }
            int iZzA13 = zzA(i3);
            int iZzC = zzC(iZzA13);
            int i7 = iArr[i3];
            int i8 = iArr[i3 + 2];
            int i9 = i8 & i2;
            if (iZzC <= 17) {
                if (i9 != i5) {
                    i5 = i9;
                    r1 = i9 == i2 ? z : unsafe.getInt(obj, i9);
                }
                i = i5;
                r16 = r1;
                r5 = 1 << (i8 >>> 20);
            } else {
                r1 = r2;
                i = i5;
                r16 = r2;
                r5 = z;
            }
            int i10 = iZzA13 & i2;
            if (iZzC >= zzibh.zzJ.zza()) {
                zzibh.zzW.zza();
            }
            long j = i10;
            switch (iZzC) {
                case 0:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzA = zziaw.zzA(i7 << 3);
                        ZzD = iZzA + 8;
                        i4 += ZzD;
                    }
                    break;
                case 1:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzA2 = zziaw.zzA(i7 << 3);
                        ZzD = iZzA2 + 4;
                        i4 += ZzD;
                    }
                    break;
                case 2:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzA3 = zziaw.zzA(i7 << 3);
                        iZzB = zziaw.zzB(j2);
                        ZzD = iZzA3 + iZzB;
                        i4 += ZzD;
                    }
                    break;
                case 3:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j3 = unsafe.getLong(obj, j);
                        iZzA3 = zziaw.zzA(i7 << 3);
                        iZzB = zziaw.zzB(j3);
                        ZzD = iZzA3 + iZzB;
                        i4 += ZzD;
                    }
                    break;
                case 4:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j4 = unsafe.getInt(obj, j);
                        iZzA3 = zziaw.zzA(i7 << 3);
                        iZzB = zziaw.zzB(j4);
                        ZzD = iZzA3 + iZzB;
                        i4 += ZzD;
                    }
                    break;
                case 5:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzA = zziaw.zzA(i7 << 3);
                        ZzD = iZzA + 8;
                        i4 += ZzD;
                    }
                    break;
                case 6:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzA2 = zziaw.zzA(i7 << 3);
                        ZzD = iZzA2 + 4;
                        i4 += ZzD;
                    }
                    break;
                case 7:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzA4 = zziaw.zzA(i7 << 3);
                        ZzD = iZzA4 + 1;
                        i4 += ZzD;
                    }
                    break;
                case 8:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i11 = i7 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzian) {
                            iZzA5 = zziaw.zzA(i11);
                            iZzc = ((zzian) object).zzc();
                            iZzA6 = zziaw.zzA(iZzc);
                        } else {
                            iZzA5 = zziaw.zzA(i11);
                            iZzc = zzier.zzc((String) object);
                            iZzA6 = zziaw.zzA(iZzc);
                        }
                        ZzD = iZzA5 + iZzA6 + iZzc;
                        i4 += ZzD;
                    }
                    break;
                case 9:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        ZzD = zzidw.zzD(i7, unsafe.getObject(obj, j), zzq(i3));
                        i4 += ZzD;
                    }
                    break;
                case 10:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        zzian zzianVar = (zzian) unsafe.getObject(obj, j);
                        iZzA5 = zziaw.zzA(i7 << 3);
                        iZzc = zzianVar.zzc();
                        iZzA6 = zziaw.zzA(iZzc);
                        ZzD = iZzA5 + iZzA6 + iZzc;
                        i4 += ZzD;
                    }
                    break;
                case 11:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i12 = unsafe.getInt(obj, j);
                        iZzA3 = zziaw.zzA(i7 << 3);
                        iZzB = zziaw.zzA(i12);
                        ZzD = iZzA3 + iZzB;
                        i4 += ZzD;
                    }
                    break;
                case 12:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j5 = unsafe.getInt(obj, j);
                        iZzA3 = zziaw.zzA(i7 << 3);
                        iZzB = zziaw.zzB(j5);
                        ZzD = iZzA3 + iZzB;
                        i4 += ZzD;
                    }
                    break;
                case 13:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzA2 = zziaw.zzA(i7 << 3);
                        ZzD = iZzA2 + 4;
                        i4 += ZzD;
                    }
                    break;
                case 14:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzA = zziaw.zzA(i7 << 3);
                        ZzD = iZzA + 8;
                        i4 += ZzD;
                    }
                    break;
                case 15:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i13 = unsafe.getInt(obj, j);
                        iZzA3 = zziaw.zzA(i7 << 3);
                        iZzB = zziaw.zzA((i13 >> 31) ^ (i13 + i13));
                        ZzD = iZzA3 + iZzB;
                        i4 += ZzD;
                    }
                    break;
                case 16:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j6 = unsafe.getLong(obj, j);
                        iZzA3 = zziaw.zzA(i7 << 3);
                        iZzB = zziaw.zzB((j6 >> 63) ^ (j6 + j6));
                        ZzD = iZzA3 + iZzB;
                        i4 += ZzD;
                    }
                    break;
                case 17:
                    if (zzM(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        ZzD = zzidw.zzE(i7, (zzidc) unsafe.getObject(obj, j), zzq(i3));
                        i4 += ZzD;
                    }
                    break;
                case 18:
                    ZzD = zzidw.zzC(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += ZzD;
                    break;
                case 19:
                    ZzD = zzidw.zzA(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += ZzD;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i14 = zzidw.zza;
                    if (list.size() == 0) {
                        Zzs = z;
                    } else {
                        Zzs = zzidw.zzs(list) + (list.size() * zziaw.zzA(i7 << 3));
                    }
                    i4 += Zzs;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i15 = zzidw.zza;
                    size = list2.size();
                    if (size == 0) {
                        ZzD = z;
                    } else {
                        iZzA3 = zzidw.zzt(list2);
                        iZzA7 = zziaw.zzA(i7 << 3);
                        iZzB = size * iZzA7;
                        ZzD = iZzA3 + iZzB;
                    }
                    i4 += ZzD;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i16 = zzidw.zza;
                    size = list3.size();
                    if (size == 0) {
                        ZzD = z;
                    } else {
                        iZzA3 = zzidw.zzw(list3);
                        iZzA7 = zziaw.zzA(i7 << 3);
                        iZzB = size * iZzA7;
                        ZzD = iZzA3 + iZzB;
                    }
                    i4 += ZzD;
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    ZzD = zzidw.zzC(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += ZzD;
                    break;
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                    ZzD = zzidw.zzA(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += ZzD;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i17 = zzidw.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        ZzD = z;
                    } else {
                        ZzD = size2 * (zziaw.zzA(i7 << 3) + 1);
                    }
                    i4 += ZzD;
                    break;
                case 26:
                    ?? r0 = (List) unsafe.getObject(obj, j);
                    int i18 = zzidw.zza;
                    int size3 = r0.size();
                    if (size3 == 0) {
                        Zzs = z;
                    } else {
                        int iZzA14 = zziaw.zzA(i7 << 3) * size3;
                        if (r0 instanceof zzicn) {
                            zzicn zzicnVar = (zzicn) r0;
                            for (?? r7 = z; r7 < size3; r7++) {
                                Object objZzc = zzicnVar.zzc();
                                if (objZzc instanceof zzian) {
                                    Zzs = iZzA14;
                                    iZzc3 = ((zzian) objZzc).zzc();
                                    iZzA9 = zziaw.zzA(iZzc3);
                                } else {
                                    Zzs = iZzA14;
                                    iZzc3 = zzier.zzc((String) objZzc);
                                    iZzA9 = zziaw.zzA(iZzc3);
                                }
                                Zzs += iZzA9 + iZzc3;
                            }
                            Zzs = iZzA14;
                        } else {
                            for (?? r8 = z; r8 < size3; r8++) {
                                Object obj2 = r0.get(r8);
                                if (obj2 instanceof zzian) {
                                    Zzs = iZzA14;
                                    iZzc2 = ((zzian) obj2).zzc();
                                    iZzA8 = zziaw.zzA(iZzc2);
                                } else {
                                    Zzs = iZzA14;
                                    iZzc2 = zzier.zzc((String) obj2);
                                    iZzA8 = zziaw.zzA(iZzc2);
                                }
                                Zzs += iZzA8 + iZzc2;
                            }
                            Zzs = iZzA14;
                        }
                    }
                    i4 += Zzs;
                    break;
                case 27:
                    ?? r9 = (List) unsafe.getObject(obj, j);
                    zzidu zziduVarZzq = zzq(i3);
                    int i19 = zzidw.zza;
                    int size4 = r9.size();
                    if (size4 == 0) {
                        r3 = z;
                    } else {
                        int iZzA15 = zziaw.zzA(i7 << 3) * size4;
                        for (?? r10 = z; r10 < size4; r10++) {
                            Object obj3 = r9.get(r10);
                            if (obj3 instanceof zzicm) {
                                r3 = iZzA15;
                                iZzaT = ((zzicm) obj3).zzb();
                                iZzA10 = zziaw.zzA(iZzaT);
                            } else {
                                r3 = iZzA15;
                                iZzaT = ((zzhzw) obj3).zzaT(zziduVarZzq);
                                iZzA10 = zziaw.zzA(iZzaT);
                            }
                            r3 = (r3 == true ? 1 : 0) + iZzA10 + iZzaT;
                        }
                        r3 = iZzA15;
                    }
                    i4 += r3;
                    break;
                case 28:
                    ?? r11 = (List) unsafe.getObject(obj, j);
                    int i20 = zzidw.zza;
                    int size5 = r11.size();
                    if (size5 == 0) {
                        ZzA = z;
                    } else {
                        ZzA = size5 * zziaw.zzA(i7 << 3);
                        for (?? r12 = z; r12 < r11.size(); r12++) {
                            int iZzc5 = ((zzian) r11.get(r12)).zzc();
                            ZzA += zziaw.zzA(iZzc5) + iZzc5;
                        }
                    }
                    i4 += ZzA;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i21 = zzidw.zza;
                    size = list5.size();
                    if (size == 0) {
                        ZzD = z;
                    } else {
                        iZzA3 = zzidw.zzx(list5);
                        iZzA7 = zziaw.zzA(i7 << 3);
                        iZzB = size * iZzA7;
                        ZzD = iZzA3 + iZzB;
                    }
                    i4 += ZzD;
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int i22 = zzidw.zza;
                    size = list6.size();
                    if (size == 0) {
                        ZzD = z;
                    } else {
                        iZzA3 = zzidw.zzv(list6);
                        iZzA7 = zziaw.zzA(i7 << 3);
                        iZzB = size * iZzA7;
                        ZzD = iZzA3 + iZzB;
                    }
                    i4 += ZzD;
                    break;
                case 31:
                    ZzD = zzidw.zzA(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += ZzD;
                    break;
                case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                    ZzD = zzidw.zzC(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += ZzD;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i23 = zzidw.zza;
                    size = list7.size();
                    if (size == 0) {
                        ZzD = z;
                    } else {
                        iZzA3 = zzidw.zzy(list7);
                        iZzA7 = zziaw.zzA(i7 << 3);
                        iZzB = size * iZzA7;
                        ZzD = iZzA3 + iZzB;
                    }
                    i4 += ZzD;
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i24 = zzidw.zza;
                    size = list8.size();
                    if (size == 0) {
                        ZzD = z;
                    } else {
                        iZzA3 = zzidw.zzu(list8);
                        iZzA7 = zziaw.zzA(i7 << 3);
                        iZzB = size * iZzA7;
                        ZzD = iZzA3 + iZzB;
                    }
                    i4 += ZzD;
                    break;
                case 35:
                    iZzB2 = zzidw.zzB((List) unsafe.getObject(obj, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zziaw.zzA(i7 << 3);
                        iZzA12 = zziaw.zzA(iZzB2);
                        ZzA = iZzA11 + iZzA12 + iZzB2;
                        i4 += ZzA;
                    }
                    break;
                case 36:
                    iZzB2 = zzidw.zzz((List) unsafe.getObject(obj, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zziaw.zzA(i7 << 3);
                        iZzA12 = zziaw.zzA(iZzB2);
                        ZzA = iZzA11 + iZzA12 + iZzB2;
                        i4 += ZzA;
                    }
                    break;
                case 37:
                    iZzB2 = zzidw.zzs((List) unsafe.getObject(obj, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zziaw.zzA(i7 << 3);
                        iZzA12 = zziaw.zzA(iZzB2);
                        ZzA = iZzA11 + iZzA12 + iZzB2;
                        i4 += ZzA;
                    }
                    break;
                case 38:
                    iZzB2 = zzidw.zzt((List) unsafe.getObject(obj, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zziaw.zzA(i7 << 3);
                        iZzA12 = zziaw.zzA(iZzB2);
                        ZzA = iZzA11 + iZzA12 + iZzB2;
                        i4 += ZzA;
                    }
                    break;
                case 39:
                    iZzB2 = zzidw.zzw((List) unsafe.getObject(obj, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zziaw.zzA(i7 << 3);
                        iZzA12 = zziaw.zzA(iZzB2);
                        ZzA = iZzA11 + iZzA12 + iZzB2;
                        i4 += ZzA;
                    }
                    break;
                case 40:
                    iZzB2 = zzidw.zzB((List) unsafe.getObject(obj, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zziaw.zzA(i7 << 3);
                        iZzA12 = zziaw.zzA(iZzB2);
                        ZzA = iZzA11 + iZzA12 + iZzB2;
                        i4 += ZzA;
                    }
                    break;
                case 41:
                    iZzB2 = zzidw.zzz((List) unsafe.getObject(obj, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zziaw.zzA(i7 << 3);
                        iZzA12 = zziaw.zzA(iZzB2);
                        ZzA = iZzA11 + iZzA12 + iZzB2;
                        i4 += ZzA;
                    }
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i25 = zzidw.zza;
                    iZzB2 = list9.size();
                    if (iZzB2 > 0) {
                        iZzA11 = zziaw.zzA(i7 << 3);
                        iZzA12 = zziaw.zzA(iZzB2);
                        ZzA = iZzA11 + iZzA12 + iZzB2;
                        i4 += ZzA;
                    }
                    break;
                case 43:
                    iZzB2 = zzidw.zzx((List) unsafe.getObject(obj, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zziaw.zzA(i7 << 3);
                        iZzA12 = zziaw.zzA(iZzB2);
                        ZzA = iZzA11 + iZzA12 + iZzB2;
                        i4 += ZzA;
                    }
                    break;
                case 44:
                    iZzB2 = zzidw.zzv((List) unsafe.getObject(obj, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zziaw.zzA(i7 << 3);
                        iZzA12 = zziaw.zzA(iZzB2);
                        ZzA = iZzA11 + iZzA12 + iZzB2;
                        i4 += ZzA;
                    }
                    break;
                case 45:
                    iZzB2 = zzidw.zzz((List) unsafe.getObject(obj, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zziaw.zzA(i7 << 3);
                        iZzA12 = zziaw.zzA(iZzB2);
                        ZzA = iZzA11 + iZzA12 + iZzB2;
                        i4 += ZzA;
                    }
                    break;
                case 46:
                    iZzB2 = zzidw.zzB((List) unsafe.getObject(obj, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zziaw.zzA(i7 << 3);
                        iZzA12 = zziaw.zzA(iZzB2);
                        ZzA = iZzA11 + iZzA12 + iZzB2;
                        i4 += ZzA;
                    }
                    break;
                case 47:
                    iZzB2 = zzidw.zzy((List) unsafe.getObject(obj, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zziaw.zzA(i7 << 3);
                        iZzA12 = zziaw.zzA(iZzB2);
                        ZzA = iZzA11 + iZzA12 + iZzB2;
                        i4 += ZzA;
                    }
                    break;
                case 48:
                    iZzB2 = zzidw.zzu((List) unsafe.getObject(obj, j));
                    if (iZzB2 > 0) {
                        iZzA11 = zziaw.zzA(i7 << 3);
                        iZzA12 = zziaw.zzA(iZzB2);
                        ZzA = iZzA11 + iZzA12 + iZzB2;
                        i4 += ZzA;
                    }
                    break;
                case 49:
                    ?? r13 = (List) unsafe.getObject(obj, j);
                    zzidu zziduVarZzq2 = zzq(i3);
                    int i26 = zzidw.zza;
                    int size6 = r13.size();
                    if (size6 == 0) {
                        r4 = z;
                    } else {
                        boolean z2 = z;
                        r4 = z2;
                        while (r6 < size6) {
                            r6 = z2;
                            int iZzE = zzidw.zzE(i7, (zzidc) r13.get(r6), zziduVarZzq2);
                            r6++;
                            r4 = (r4 == true ? 1 : 0) + iZzE;
                        }
                        r6 = z2;
                    }
                    i4 += r4;
                    break;
                case 50:
                    zzicw zzicwVar = (zzicw) unsafe.getObject(obj, j);
                    zzicv zzicvVar = (zzicv) zzr(i3);
                    if (zzicwVar.isEmpty()) {
                        Zzs = z;
                    } else {
                        Zzs = z;
                        for (Map.Entry entry2 : zzicwVar.entrySet()) {
                            Zzs += zzicvVar.zzd(i7, entry2.getKey(), entry2.getValue());
                        }
                    }
                    i4 += Zzs;
                    break;
                case 51:
                    if (zzP(obj, i7, i3)) {
                        iZzA = zziaw.zzA(i7 << 3);
                        ZzD = iZzA + 8;
                        i4 += ZzD;
                    }
                    break;
                case 52:
                    if (zzP(obj, i7, i3)) {
                        iZzA2 = zziaw.zzA(i7 << 3);
                        ZzD = iZzA2 + 4;
                        i4 += ZzD;
                    }
                    break;
                case 53:
                    if (zzP(obj, i7, i3)) {
                        long jZzJ = zzJ(obj, j);
                        iZzA3 = zziaw.zzA(i7 << 3);
                        iZzB = zziaw.zzB(jZzJ);
                        ZzD = iZzA3 + iZzB;
                        i4 += ZzD;
                    }
                    break;
                case 54:
                    if (zzP(obj, i7, i3)) {
                        long jZzJ2 = zzJ(obj, j);
                        iZzA3 = zziaw.zzA(i7 << 3);
                        iZzB = zziaw.zzB(jZzJ2);
                        ZzD = iZzA3 + iZzB;
                        i4 += ZzD;
                    }
                    break;
                case 55:
                    if (zzP(obj, i7, i3)) {
                        long jZzI = zzI(obj, j);
                        iZzA3 = zziaw.zzA(i7 << 3);
                        iZzB = zziaw.zzB(jZzI);
                        ZzD = iZzA3 + iZzB;
                        i4 += ZzD;
                    }
                    break;
                case 56:
                    if (zzP(obj, i7, i3)) {
                        iZzA = zziaw.zzA(i7 << 3);
                        ZzD = iZzA + 8;
                        i4 += ZzD;
                    }
                    break;
                case 57:
                    if (zzP(obj, i7, i3)) {
                        iZzA2 = zziaw.zzA(i7 << 3);
                        ZzD = iZzA2 + 4;
                        i4 += ZzD;
                    }
                    break;
                case 58:
                    if (zzP(obj, i7, i3)) {
                        iZzA4 = zziaw.zzA(i7 << 3);
                        ZzD = iZzA4 + 1;
                        i4 += ZzD;
                    }
                    break;
                case 59:
                    if (zzP(obj, i7, i3)) {
                        int i27 = i7 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzian) {
                            iZzA5 = zziaw.zzA(i27);
                            iZzc = ((zzian) object2).zzc();
                            iZzA6 = zziaw.zzA(iZzc);
                        } else {
                            iZzA5 = zziaw.zzA(i27);
                            iZzc = zzier.zzc((String) object2);
                            iZzA6 = zziaw.zzA(iZzc);
                        }
                        ZzD = iZzA5 + iZzA6 + iZzc;
                        i4 += ZzD;
                    }
                    break;
                case 60:
                    if (zzP(obj, i7, i3)) {
                        ZzD = zzidw.zzD(i7, unsafe.getObject(obj, j), zzq(i3));
                        i4 += ZzD;
                    }
                    break;
                case 61:
                    if (zzP(obj, i7, i3)) {
                        zzian zzianVar2 = (zzian) unsafe.getObject(obj, j);
                        iZzA5 = zziaw.zzA(i7 << 3);
                        iZzc = zzianVar2.zzc();
                        iZzA6 = zziaw.zzA(iZzc);
                        ZzD = iZzA5 + iZzA6 + iZzc;
                        i4 += ZzD;
                    }
                    break;
                case 62:
                    if (zzP(obj, i7, i3)) {
                        int iZzI = zzI(obj, j);
                        iZzA3 = zziaw.zzA(i7 << 3);
                        iZzB = zziaw.zzA(iZzI);
                        ZzD = iZzA3 + iZzB;
                        i4 += ZzD;
                    }
                    break;
                case 63:
                    if (zzP(obj, i7, i3)) {
                        long jZzI2 = zzI(obj, j);
                        iZzA3 = zziaw.zzA(i7 << 3);
                        iZzB = zziaw.zzB(jZzI2);
                        ZzD = iZzA3 + iZzB;
                        i4 += ZzD;
                    }
                    break;
                case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                    if (zzP(obj, i7, i3)) {
                        iZzA2 = zziaw.zzA(i7 << 3);
                        ZzD = iZzA2 + 4;
                        i4 += ZzD;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzP(obj, i7, i3)) {
                        iZzA = zziaw.zzA(i7 << 3);
                        ZzD = iZzA + 8;
                        i4 += ZzD;
                    }
                    break;
                case 66:
                    if (zzP(obj, i7, i3)) {
                        int iZzI2 = zzI(obj, j);
                        iZzA3 = zziaw.zzA(i7 << 3);
                        iZzB = zziaw.zzA((iZzI2 >> 31) ^ (iZzI2 + iZzI2));
                        ZzD = iZzA3 + iZzB;
                        i4 += ZzD;
                    }
                    break;
                case 67:
                    if (zzP(obj, i7, i3)) {
                        long jZzJ3 = zzJ(obj, j);
                        iZzA3 = zziaw.zzA(i7 << 3);
                        iZzB = zziaw.zzB((jZzJ3 >> 63) ^ (jZzJ3 + jZzJ3));
                        ZzD = iZzA3 + iZzB;
                        i4 += ZzD;
                    }
                    break;
                case 68:
                    if (zzP(obj, i7, i3)) {
                        ZzD = zzidw.zzE(i7, (zzidc) unsafe.getObject(obj, j), zzq(i3));
                        i4 += ZzD;
                    }
                    break;
            }
            i3 += 3;
            i5 = i;
            r2 = r16;
            z = false;
            i2 = 1048575;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0254  */
    /* JADX WARN: Code duplicated, block: B:101:0x0262  */
    /* JADX WARN: Code duplicated, block: B:102:0x0270  */
    /* JADX WARN: Code duplicated, block: B:103:0x027e  */
    /* JADX WARN: Code duplicated, block: B:104:0x028c  */
    /* JADX WARN: Code duplicated, block: B:105:0x029a  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:108:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:110:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:111:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:113:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:114:0x030d  */
    /* JADX WARN: Code duplicated, block: B:115:0x031a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0328  */
    /* JADX WARN: Code duplicated, block: B:117:0x0336  */
    /* JADX WARN: Code duplicated, block: B:118:0x0344  */
    /* JADX WARN: Code duplicated, block: B:119:0x0352  */
    /* JADX WARN: Code duplicated, block: B:120:0x0360  */
    /* JADX WARN: Code duplicated, block: B:121:0x036e  */
    /* JADX WARN: Code duplicated, block: B:122:0x037c  */
    /* JADX WARN: Code duplicated, block: B:123:0x038a  */
    /* JADX WARN: Code duplicated, block: B:125:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:126:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:128:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:129:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:131:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:132:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:134:0x040a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0413  */
    /* JADX WARN: Code duplicated, block: B:137:0x042b  */
    /* JADX WARN: Code duplicated, block: B:138:0x0434  */
    /* JADX WARN: Code duplicated, block: B:140:0x044c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0455  */
    /* JADX WARN: Code duplicated, block: B:143:0x046d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0476  */
    /* JADX WARN: Code duplicated, block: B:146:0x048e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0499  */
    /* JADX WARN: Code duplicated, block: B:149:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:150:0x04be  */
    /* JADX WARN: Code duplicated, block: B:152:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:153:0x04df  */
    /* JADX WARN: Code duplicated, block: B:155:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:156:0x0500  */
    /* JADX WARN: Code duplicated, block: B:158:0x0518  */
    /* JADX WARN: Code duplicated, block: B:159:0x0521  */
    /* JADX WARN: Code duplicated, block: B:161:0x0539  */
    /* JADX WARN: Code duplicated, block: B:162:0x0542  */
    /* JADX WARN: Code duplicated, block: B:164:0x055a  */
    /* JADX WARN: Code duplicated, block: B:165:0x0563  */
    /* JADX WARN: Code duplicated, block: B:167:0x057b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0584  */
    /* JADX WARN: Code duplicated, block: B:170:0x059c  */
    /* JADX WARN: Code duplicated, block: B:171:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:173:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:174:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:176:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:190:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x05e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0096  */
    /* JADX WARN: Code duplicated, block: B:33:0x009e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00be  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00da  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:54:0x0104  */
    /* JADX WARN: Code duplicated, block: B:56:0x010a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0114  */
    /* JADX WARN: Code duplicated, block: B:59:0x011a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0127  */
    /* JADX WARN: Code duplicated, block: B:62:0x012d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0136  */
    /* JADX WARN: Code duplicated, block: B:65:0x013c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0145  */
    /* JADX WARN: Code duplicated, block: B:68:0x014b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0154  */
    /* JADX WARN: Code duplicated, block: B:71:0x015a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0163  */
    /* JADX WARN: Code duplicated, block: B:74:0x0169  */
    /* JADX WARN: Code duplicated, block: B:75:0x0172  */
    /* JADX WARN: Code duplicated, block: B:77:0x0178  */
    /* JADX WARN: Code duplicated, block: B:78:0x0181  */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Code duplicated, block: B:80:0x0187  */
    /* JADX WARN: Code duplicated, block: B:81:0x0190  */
    /* JADX WARN: Code duplicated, block: B:83:0x0196  */
    /* JADX WARN: Code duplicated, block: B:84:0x019f  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:94:0x0200  */
    /* JADX WARN: Code duplicated, block: B:95:0x020e  */
    /* JADX WARN: Code duplicated, block: B:96:0x021c  */
    /* JADX WARN: Code duplicated, block: B:97:0x022a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0238  */
    /* JADX WARN: Code duplicated, block: B:99:0x0246  */
    @Override // com.google.android.gms.internal.ads.zzidu
    public final void zzf(Object obj, zzieu zzieuVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i;
        Map.Entry entry2;
        int i2;
        long j;
        int[] iArr;
        Map.Entry entry3;
        boolean z;
        Object object;
        if (this.zzh) {
            zzibg zzibgVar = ((zzibn) obj).zza;
            if (zzibgVar.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzc = zzibgVar.zzc();
                entry = (Map.Entry) itZzc.next();
                it = itZzc;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr2 = this.zzc;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < iArr2.length) {
            int iZzA = zzA(i6);
            int iZzC = zzC(iZzA);
            int i7 = iArr2[i6];
            if (iZzC <= 17) {
                int i8 = iArr2[i6 + 2];
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i5 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                } else {
                    entry = entry;
                }
                int i10 = 1 << (i8 >>> 20);
                i = i4;
                i2 = i10;
                entry2 = entry;
            } else {
                i = i4;
                entry2 = entry;
                i2 = 0;
            }
            int i11 = i5;
            while (entry2 != null) {
                zzibc zzibcVar = this.zzn;
                if (((zzibo) entry2.getKey()).zza <= i7) {
                    zzibcVar.zzb(zzieuVar, entry2);
                    entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
                } else {
                    j = iZzA & i3;
                    switch (iZzC) {
                        case 0:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzf(i7, zziem.zzl(obj, j));
                            }
                            break;
                        case 1:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zze(i7, zziem.zzj(obj, j));
                            }
                            break;
                        case 2:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzc(i7, unsafe.getLong(obj, j));
                            }
                            break;
                        case 3:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzh(i7, unsafe.getLong(obj, j));
                            }
                            break;
                        case 4:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzi(i7, unsafe.getInt(obj, j));
                            }
                            break;
                        case 5:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzj(i7, unsafe.getLong(obj, j));
                            }
                            break;
                        case 6:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzk(i7, unsafe.getInt(obj, j));
                            }
                            break;
                        case 7:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzl(i7, zziem.zzh(obj, j));
                            }
                            break;
                        case 8:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzU(i7, unsafe.getObject(obj, j), zzieuVar);
                            }
                            break;
                        case 9:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzr(i7, unsafe.getObject(obj, j), zzq(i6));
                            }
                            break;
                        case 10:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzn(i7, (zzian) unsafe.getObject(obj, j));
                            }
                            break;
                        case 11:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzo(i7, unsafe.getInt(obj, j));
                            }
                            break;
                        case 12:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzg(i7, unsafe.getInt(obj, j));
                            }
                            break;
                        case 13:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzb(i7, unsafe.getInt(obj, j));
                            }
                            break;
                        case 14:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzd(i7, unsafe.getLong(obj, j));
                            }
                            break;
                        case 15:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzp(i7, unsafe.getInt(obj, j));
                            }
                            break;
                        case 16:
                            iArr = iArr2;
                            entry3 = entry2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzq(i7, unsafe.getLong(obj, j));
                            }
                            break;
                        case 17:
                            entry3 = entry2;
                            iArr = iArr2;
                            if (zzM(obj, i6, i, i11, i2)) {
                                zzieuVar.zzs(i7, unsafe.getObject(obj, j), zzq(i6));
                            }
                            break;
                        case 18:
                            z = false;
                            zzidw.zza(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 19:
                            z = false;
                            zzidw.zzb(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 20:
                            z = false;
                            zzidw.zzc(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 21:
                            z = false;
                            zzidw.zzd(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 22:
                            z = false;
                            zzidw.zzh(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case ConnectionResult.API_DISABLED /* 23 */:
                            z = false;
                            zzidw.zzf(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                            z = false;
                            zzidw.zzk(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 25:
                            z = false;
                            zzidw.zzn(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 26:
                            zzidw.zzo(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 27:
                            zzidw.zzq(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, zzq(i6));
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 28:
                            zzidw.zzp(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 29:
                            z = false;
                            zzidw.zzi(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 30:
                            z = false;
                            zzidw.zzm(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 31:
                            z = false;
                            zzidw.zzl(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                            z = false;
                            zzidw.zzg(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 33:
                            z = false;
                            zzidw.zzj(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 34:
                            z = false;
                            zzidw.zze(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 35:
                            zzidw.zza(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 36:
                            zzidw.zzb(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 37:
                            zzidw.zzc(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 38:
                            zzidw.zzd(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 39:
                            zzidw.zzh(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 40:
                            zzidw.zzf(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 41:
                            zzidw.zzk(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 42:
                            zzidw.zzn(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 43:
                            zzidw.zzi(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 44:
                            zzidw.zzm(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 45:
                            zzidw.zzl(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 46:
                            zzidw.zzg(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 47:
                            zzidw.zzj(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 48:
                            zzidw.zze(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 49:
                            zzidw.zzr(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, zzq(i6));
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 50:
                            object = unsafe.getObject(obj, j);
                            if (object != null) {
                                zzieuVar.zzM(i7, ((zzicv) zzr(i6)).zze(), (zzicw) object);
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 51:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzf(i7, zzG(obj, j));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 52:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zze(i7, zzH(obj, j));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 53:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzc(i7, zzJ(obj, j));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 54:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzh(i7, zzJ(obj, j));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 55:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzi(i7, zzI(obj, j));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 56:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzj(i7, zzJ(obj, j));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 57:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzk(i7, zzI(obj, j));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 58:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzl(i7, zzK(obj, j));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 59:
                            if (zzP(obj, i7, i6)) {
                                zzU(i7, unsafe.getObject(obj, j), zzieuVar);
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 60:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzr(i7, unsafe.getObject(obj, j), zzq(i6));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 61:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzn(i7, (zzian) unsafe.getObject(obj, j));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 62:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzo(i7, zzI(obj, j));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 63:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzg(i7, zzI(obj, j));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzb(i7, zzI(obj, j));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzd(i7, zzJ(obj, j));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 66:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzp(i7, zzI(obj, j));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 67:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzq(i7, zzJ(obj, j));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        case 68:
                            if (zzP(obj, i7, i6)) {
                                zzieuVar.zzs(i7, unsafe.getObject(obj, j), zzq(i6));
                            }
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                        default:
                            iArr = iArr2;
                            entry3 = entry2;
                            break;
                    }
                    i6 += 3;
                    i4 = i;
                    entry = entry3;
                    i5 = i11;
                    iArr2 = iArr;
                    i3 = 1048575;
                }
            }
            j = iZzA & i3;
            switch (iZzC) {
                case 0:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzf(i7, zziem.zzl(obj, j));
                    }
                    break;
                case 1:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zze(i7, zziem.zzj(obj, j));
                    }
                    break;
                case 2:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzc(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzh(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzi(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzj(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzk(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzl(i7, zziem.zzh(obj, j));
                    }
                    break;
                case 8:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzU(i7, unsafe.getObject(obj, j), zzieuVar);
                    }
                    break;
                case 9:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzr(i7, unsafe.getObject(obj, j), zzq(i6));
                    }
                    break;
                case 10:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzn(i7, (zzian) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzo(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzg(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 13:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzb(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzd(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzp(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 16:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzq(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 17:
                    entry3 = entry2;
                    iArr = iArr2;
                    if (zzM(obj, i6, i, i11, i2)) {
                        zzieuVar.zzs(i7, unsafe.getObject(obj, j), zzq(i6));
                    }
                    break;
                case 18:
                    z = false;
                    zzidw.zza(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 19:
                    z = false;
                    zzidw.zzb(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 20:
                    z = false;
                    zzidw.zzc(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 21:
                    z = false;
                    zzidw.zzd(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 22:
                    z = false;
                    zzidw.zzh(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    z = false;
                    zzidw.zzf(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                    z = false;
                    zzidw.zzk(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 25:
                    z = false;
                    zzidw.zzn(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 26:
                    zzidw.zzo(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 27:
                    zzidw.zzq(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, zzq(i6));
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 28:
                    zzidw.zzp(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 29:
                    z = false;
                    zzidw.zzi(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 30:
                    z = false;
                    zzidw.zzm(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 31:
                    z = false;
                    zzidw.zzl(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                    z = false;
                    zzidw.zzg(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 33:
                    z = false;
                    zzidw.zzj(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 34:
                    z = false;
                    zzidw.zze(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 35:
                    zzidw.zza(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 36:
                    zzidw.zzb(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 37:
                    zzidw.zzc(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 38:
                    zzidw.zzd(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 39:
                    zzidw.zzh(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 40:
                    zzidw.zzf(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 41:
                    zzidw.zzk(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 42:
                    zzidw.zzn(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 43:
                    zzidw.zzi(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 44:
                    zzidw.zzm(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 45:
                    zzidw.zzl(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 46:
                    zzidw.zzg(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 47:
                    zzidw.zzj(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 48:
                    zzidw.zze(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 49:
                    zzidw.zzr(iArr2[i6], (List) unsafe.getObject(obj, j), zzieuVar, zzq(i6));
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 50:
                    object = unsafe.getObject(obj, j);
                    if (object != null) {
                        zzieuVar.zzM(i7, ((zzicv) zzr(i6)).zze(), (zzicw) object);
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 51:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzf(i7, zzG(obj, j));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 52:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zze(i7, zzH(obj, j));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 53:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzc(i7, zzJ(obj, j));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 54:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzh(i7, zzJ(obj, j));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 55:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzi(i7, zzI(obj, j));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 56:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzj(i7, zzJ(obj, j));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 57:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzk(i7, zzI(obj, j));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 58:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzl(i7, zzK(obj, j));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 59:
                    if (zzP(obj, i7, i6)) {
                        zzU(i7, unsafe.getObject(obj, j), zzieuVar);
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 60:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzr(i7, unsafe.getObject(obj, j), zzq(i6));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 61:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzn(i7, (zzian) unsafe.getObject(obj, j));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 62:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzo(i7, zzI(obj, j));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 63:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzg(i7, zzI(obj, j));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzb(i7, zzI(obj, j));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzd(i7, zzJ(obj, j));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 66:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzp(i7, zzI(obj, j));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 67:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzq(i7, zzJ(obj, j));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 68:
                    if (zzP(obj, i7, i6)) {
                        zzieuVar.zzs(i7, unsafe.getObject(obj, j), zzq(i6));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                default:
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
            }
            i6 += 3;
            i4 = i;
            entry = entry3;
            i5 = i11;
            iArr2 = iArr;
            i3 = 1048575;
        }
        while (entry != null) {
            this.zzn.zzb(zzieuVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        ((zzibr) obj).zzt.zzg(zzieuVar);
    }

    /* JADX WARN: Code duplicated, block: B:140:0x051a  */
    /* JADX WARN: Code duplicated, block: B:320:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzidu
    public final void zzg(Object obj, zzidp zzidpVar, zzibb zzibbVar) throws IOException {
        Object objZzx;
        zzibbVar.getClass();
        zzF(obj);
        zzief zziefVar = this.zzm;
        Object objZzh = null;
        while (true) {
            try {
                int iZzb = zzidpVar.zzb();
                int iZzR = zzR(iZzb);
                if (iZzR >= 0) {
                    int iZzA = zzA(iZzR);
                    try {
                        switch (zzC(iZzA)) {
                            case 0:
                                zziem.zzm(obj, iZzA & 1048575, zzidpVar.zze());
                                zzO(obj, iZzR);
                                continue;
                            case 1:
                                zziem.zzk(obj, iZzA & 1048575, zzidpVar.zzf());
                                zzO(obj, iZzR);
                                continue;
                            case 2:
                                zziem.zzg(obj, iZzA & 1048575, zzidpVar.zzh());
                                zzO(obj, iZzR);
                                continue;
                            case 3:
                                zziem.zzg(obj, iZzA & 1048575, zzidpVar.zzg());
                                zzO(obj, iZzR);
                                continue;
                            case 4:
                                zziem.zze(obj, iZzA & 1048575, zzidpVar.zzi());
                                zzO(obj, iZzR);
                                continue;
                            case 5:
                                zziem.zzg(obj, iZzA & 1048575, zzidpVar.zzj());
                                zzO(obj, iZzR);
                                continue;
                            case 6:
                                zziem.zze(obj, iZzA & 1048575, zzidpVar.zzk());
                                zzO(obj, iZzR);
                                continue;
                            case 7:
                                zziem.zzi(obj, iZzA & 1048575, zzidpVar.zzl());
                                zzO(obj, iZzR);
                                continue;
                            case 8:
                                zzz(obj, iZzA, zzidpVar);
                                zzO(obj, iZzR);
                                continue;
                            case 9:
                                zzidc zzidcVar = (zzidc) zzt(obj, iZzR);
                                zzidpVar.zzo(zzidcVar, zzq(iZzR), zzibbVar);
                                zzu(obj, iZzR, zzidcVar);
                                continue;
                            case 10:
                                zziem.zzo(obj, iZzA & 1048575, zzidpVar.zzq());
                                zzO(obj, iZzR);
                                continue;
                            case 11:
                                zziem.zze(obj, iZzA & 1048575, zzidpVar.zzr());
                                zzO(obj, iZzR);
                                continue;
                            case 12:
                                int iZzs = zzidpVar.zzs();
                                zzibx zzibxVarZzs = zzs(iZzR);
                                if (zzibxVarZzs == null || zzibxVarZzs.zza(iZzs)) {
                                    zziem.zze(obj, iZzA & 1048575, iZzs);
                                    zzO(obj, iZzR);
                                    continue;
                                } else {
                                    objZzh = zzidw.zzK(obj, iZzb, iZzs, objZzh, zziefVar);
                                }
                                break;
                            case 13:
                                zziem.zze(obj, iZzA & 1048575, zzidpVar.zzt());
                                zzO(obj, iZzR);
                                continue;
                            case 14:
                                zziem.zzg(obj, iZzA & 1048575, zzidpVar.zzu());
                                zzO(obj, iZzR);
                                continue;
                            case 15:
                                zziem.zze(obj, iZzA & 1048575, zzidpVar.zzv());
                                zzO(obj, iZzR);
                                continue;
                            case 16:
                                zziem.zzg(obj, iZzA & 1048575, zzidpVar.zzw());
                                zzO(obj, iZzR);
                                continue;
                            case 17:
                                zzidc zzidcVar2 = (zzidc) zzt(obj, iZzR);
                                zzidpVar.zzp(zzidcVar2, zzq(iZzR), zzibbVar);
                                zzu(obj, iZzR, zzidcVar2);
                                continue;
                            case 18:
                                zzidpVar.zzx(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 19:
                                zzidpVar.zzy(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 20:
                                zzidpVar.zzA(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 21:
                                zzidpVar.zzz(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 22:
                                zzidpVar.zzB(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case ConnectionResult.API_DISABLED /* 23 */:
                                zzidpVar.zzC(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                                zzidpVar.zzD(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 25:
                                zzidpVar.zzE(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 26:
                                if (zzD(iZzA)) {
                                    ((zziar) zzidpVar).zzF(zzico.zza(obj, iZzA & 1048575), true);
                                } else {
                                    ((zziar) zzidpVar).zzF(zzico.zza(obj, iZzA & 1048575), false);
                                    continue;
                                }
                                break;
                            case 27:
                                zzidpVar.zzG(zzico.zza(obj, iZzA & 1048575), zzq(iZzR), zzibbVar);
                                continue;
                            case 28:
                                zzidpVar.zzI(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 29:
                                zzidpVar.zzJ(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 30:
                                List listZza = zzico.zza(obj, iZzA & 1048575);
                                zzidpVar.zzK(listZza);
                                objZzh = zzidw.zzJ(obj, iZzb, listZza, zzs(iZzR), objZzh, zziefVar);
                                continue;
                            case 31:
                                zzidpVar.zzL(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                                zzidpVar.zzM(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 33:
                                zzidpVar.zzN(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 34:
                                zzidpVar.zzO(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 35:
                                zzidpVar.zzx(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 36:
                                zzidpVar.zzy(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 37:
                                zzidpVar.zzA(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 38:
                                zzidpVar.zzz(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 39:
                                zzidpVar.zzB(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 40:
                                zzidpVar.zzC(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 41:
                                zzidpVar.zzD(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 42:
                                zzidpVar.zzE(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 43:
                                zzidpVar.zzJ(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 44:
                                List listZza2 = zzico.zza(obj, iZzA & 1048575);
                                zzidpVar.zzK(listZza2);
                                objZzh = zzidw.zzJ(obj, iZzb, listZza2, zzs(iZzR), objZzh, zziefVar);
                                continue;
                            case 45:
                                zzidpVar.zzL(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 46:
                                zzidpVar.zzM(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 47:
                                zzidpVar.zzN(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 48:
                                zzidpVar.zzO(zzico.zza(obj, iZzA & 1048575));
                                continue;
                            case 49:
                                zzidpVar.zzH(zzico.zza(obj, iZzA & 1048575), zzq(iZzR), zzibbVar);
                                continue;
                            case 50:
                                Object objZzr = zzr(iZzR);
                                long jZzA = zzA(iZzR) & 1048575;
                                Object objZzn = zziem.zzn(obj, jZzA);
                                if (objZzn == null) {
                                    objZzn = zzicw.zza().zzc();
                                    zziem.zzo(obj, jZzA, objZzn);
                                } else if (zzicx.zza(objZzn)) {
                                    Object objZzc = zzicw.zza().zzc();
                                    zzicx.zzb(objZzc, objZzn);
                                    zziem.zzo(obj, jZzA, objZzc);
                                    objZzn = objZzc;
                                }
                                zzidpVar.zzP((zzicw) objZzn, ((zzicv) objZzr).zze(), zzibbVar);
                                continue;
                            case 51:
                                zziem.zzo(obj, iZzA & 1048575, Double.valueOf(zzidpVar.zze()));
                                zzQ(obj, iZzb, iZzR);
                                continue;
                            case 52:
                                zziem.zzo(obj, iZzA & 1048575, Float.valueOf(zzidpVar.zzf()));
                                zzQ(obj, iZzb, iZzR);
                                continue;
                            case 53:
                                zziem.zzo(obj, iZzA & 1048575, Long.valueOf(zzidpVar.zzh()));
                                zzQ(obj, iZzb, iZzR);
                                continue;
                            case 54:
                                zziem.zzo(obj, iZzA & 1048575, Long.valueOf(zzidpVar.zzg()));
                                zzQ(obj, iZzb, iZzR);
                                continue;
                            case 55:
                                zziem.zzo(obj, iZzA & 1048575, Integer.valueOf(zzidpVar.zzi()));
                                zzQ(obj, iZzb, iZzR);
                                continue;
                            case 56:
                                zziem.zzo(obj, iZzA & 1048575, Long.valueOf(zzidpVar.zzj()));
                                zzQ(obj, iZzb, iZzR);
                                continue;
                            case 57:
                                zziem.zzo(obj, iZzA & 1048575, Integer.valueOf(zzidpVar.zzk()));
                                zzQ(obj, iZzb, iZzR);
                                continue;
                            case 58:
                                zziem.zzo(obj, iZzA & 1048575, Boolean.valueOf(zzidpVar.zzl()));
                                zzQ(obj, iZzb, iZzR);
                                continue;
                            case 59:
                                zzz(obj, iZzA, zzidpVar);
                                zzQ(obj, iZzb, iZzR);
                                continue;
                            case 60:
                                zzidc zzidcVar3 = (zzidc) zzv(obj, iZzb, iZzR);
                                zzidpVar.zzo(zzidcVar3, zzq(iZzR), zzibbVar);
                                zzw(obj, iZzb, iZzR, zzidcVar3);
                                continue;
                            case 61:
                                zziem.zzo(obj, iZzA & 1048575, zzidpVar.zzq());
                                zzQ(obj, iZzb, iZzR);
                                continue;
                            case 62:
                                zziem.zzo(obj, iZzA & 1048575, Integer.valueOf(zzidpVar.zzr()));
                                zzQ(obj, iZzb, iZzR);
                                continue;
                            case 63:
                                int iZzs2 = zzidpVar.zzs();
                                zzibx zzibxVarZzs2 = zzs(iZzR);
                                if (zzibxVarZzs2 == null || zzibxVarZzs2.zza(iZzs2)) {
                                    zziem.zzo(obj, iZzA & 1048575, Integer.valueOf(iZzs2));
                                    zzQ(obj, iZzb, iZzR);
                                    continue;
                                } else {
                                    objZzh = zzidw.zzK(obj, iZzb, iZzs2, objZzh, zziefVar);
                                }
                                break;
                            case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                                zziem.zzo(obj, iZzA & 1048575, Integer.valueOf(zzidpVar.zzt()));
                                zzQ(obj, iZzb, iZzR);
                                continue;
                            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                zziem.zzo(obj, iZzA & 1048575, Long.valueOf(zzidpVar.zzu()));
                                zzQ(obj, iZzb, iZzR);
                                continue;
                            case 66:
                                zziem.zzo(obj, iZzA & 1048575, Integer.valueOf(zzidpVar.zzv()));
                                zzQ(obj, iZzb, iZzR);
                                continue;
                            case 67:
                                zziem.zzo(obj, iZzA & 1048575, Long.valueOf(zzidpVar.zzw()));
                                zzQ(obj, iZzb, iZzR);
                                continue;
                            case 68:
                                zzidc zzidcVar4 = (zzidc) zzv(obj, iZzb, iZzR);
                                zzidpVar.zzp(zzidcVar4, zzq(iZzR), zzibbVar);
                                zzw(obj, iZzb, iZzR, zzidcVar4);
                                continue;
                            default:
                                if (objZzh == null) {
                                    objZzh = zziefVar.zzh(obj);
                                }
                                if (!zziefVar.zzk(objZzh, zzidpVar, 0)) {
                                    objZzx = objZzh;
                                    for (int i = this.zzk; i < this.zzl; i++) {
                                        objZzx = zzx(obj, this.zzj[i], objZzx, zziefVar, obj);
                                    }
                                }
                                break;
                        }
                    } catch (zzicf unused) {
                        if (objZzh == null) {
                            objZzh = zziefVar.zzh(obj);
                        }
                        if (!zziefVar.zzk(objZzh, zzidpVar, 0)) {
                            objZzx = objZzh;
                            for (int i2 = this.zzk; i2 < this.zzl; i2++) {
                                objZzx = zzx(obj, this.zzj[i2], objZzx, zziefVar, obj);
                            }
                            if (objZzx != null) {
                                zziefVar.zzi(obj, objZzx);
                            }
                        }
                    }
                } else if (iZzb == Integer.MAX_VALUE) {
                    objZzx = objZzh;
                    for (int i3 = this.zzk; i3 < this.zzl; i3++) {
                        objZzx = zzx(obj, this.zzj[i3], objZzx, zziefVar, obj);
                    }
                } else {
                    if ((!this.zzh ? null : zzibbVar.zzc(this.zzg, iZzb)) != null) {
                        throw null;
                    }
                    if (objZzh == null) {
                        objZzh = zziefVar.zzh(obj);
                    }
                    if (!zziefVar.zzk(objZzh, zzidpVar, 0)) {
                        objZzx = objZzh;
                        for (int i4 = this.zzk; i4 < this.zzl; i4++) {
                            objZzx = zzx(obj, this.zzj[i4], objZzx, zziefVar, obj);
                        }
                    }
                }
            } catch (Throwable th) {
                Object objZzx2 = objZzh;
                for (int i5 = this.zzk; i5 < this.zzl; i5++) {
                    objZzx2 = zzx(obj, this.zzj[i5], objZzx2, zziefVar, obj);
                }
                if (objZzx2 != null) {
                    zziefVar.zzi(obj, objZzx2);
                }
                throw th;
            }
        }
        if (objZzx != null) {
            zziefVar.zzi(obj, objZzx);
        }
    }

    /* JADX WARN: Code duplicated, block: B:524:0x0e82 A[PHI: r6 r9 r10 r11 r13 r14 r18 r22 r23 r31
  0x0e82: PHI (r6v52 com.google.android.gms.internal.ads.zziab) = 
  (r6v17 com.google.android.gms.internal.ads.zziab)
  (r6v18 com.google.android.gms.internal.ads.zziab)
  (r6v19 com.google.android.gms.internal.ads.zziab)
  (r6v20 com.google.android.gms.internal.ads.zziab)
  (r6v21 com.google.android.gms.internal.ads.zziab)
  (r6v23 com.google.android.gms.internal.ads.zziab)
  (r6v25 com.google.android.gms.internal.ads.zziab)
  (r6v27 com.google.android.gms.internal.ads.zziab)
  (r6v43 com.google.android.gms.internal.ads.zziab)
  (r6v47 com.google.android.gms.internal.ads.zziab)
  (r6v53 com.google.android.gms.internal.ads.zziab)
 binds: [B:522:0x0e6a, B:519:0x0e3b, B:516:0x0e10, B:513:0x0de5, B:510:0x0dbb, B:506:0x0d8f, B:498:0x0d5b, B:482:0x0cf2, B:459:0x0c09, B:453:0x0bc3, B:449:0x0b81] A[DONT_GENERATE, DONT_INLINE]
  0x0e82: PHI (r9v83 sun.misc.Unsafe) = 
  (r9v59 sun.misc.Unsafe)
  (r9v60 sun.misc.Unsafe)
  (r9v61 sun.misc.Unsafe)
  (r9v62 sun.misc.Unsafe)
  (r9v63 sun.misc.Unsafe)
  (r9v65 sun.misc.Unsafe)
  (r9v67 sun.misc.Unsafe)
  (r9v69 sun.misc.Unsafe)
  (r9v78 sun.misc.Unsafe)
  (r9v79 sun.misc.Unsafe)
  (r1v149 sun.misc.Unsafe)
 binds: [B:522:0x0e6a, B:519:0x0e3b, B:516:0x0e10, B:513:0x0de5, B:510:0x0dbb, B:506:0x0d8f, B:498:0x0d5b, B:482:0x0cf2, B:459:0x0c09, B:453:0x0bc3, B:449:0x0b81] A[DONT_GENERATE, DONT_INLINE]
  0x0e82: PHI (r10v61 com.google.android.gms.internal.ads.zzidf<T>) = 
  (r10v37 com.google.android.gms.internal.ads.zzidf<T>)
  (r10v38 com.google.android.gms.internal.ads.zzidf<T>)
  (r10v39 com.google.android.gms.internal.ads.zzidf<T>)
  (r10v40 com.google.android.gms.internal.ads.zzidf<T>)
  (r10v41 com.google.android.gms.internal.ads.zzidf<T>)
  (r10v43 com.google.android.gms.internal.ads.zzidf<T>)
  (r10v45 com.google.android.gms.internal.ads.zzidf<T>)
  (r10v47 com.google.android.gms.internal.ads.zzidf<T>)
  (r10v56 com.google.android.gms.internal.ads.zzidf<T>)
  (r10v57 com.google.android.gms.internal.ads.zzidf<T>)
  (r10v62 com.google.android.gms.internal.ads.zzidf<T>)
 binds: [B:522:0x0e6a, B:519:0x0e3b, B:516:0x0e10, B:513:0x0de5, B:510:0x0dbb, B:506:0x0d8f, B:498:0x0d5b, B:482:0x0cf2, B:459:0x0c09, B:453:0x0bc3, B:449:0x0b81] A[DONT_GENERATE, DONT_INLINE]
  0x0e82: PHI (r11v129 int) = 
  (r11v106 int)
  (r11v107 int)
  (r11v108 int)
  (r11v109 int)
  (r11v110 int)
  (r11v112 int)
  (r11v114 int)
  (r11v116 int)
  (r11v125 int)
  (r11v126 int)
  (r11v130 int)
 binds: [B:522:0x0e6a, B:519:0x0e3b, B:516:0x0e10, B:513:0x0de5, B:510:0x0dbb, B:506:0x0d8f, B:498:0x0d5b, B:482:0x0cf2, B:459:0x0c09, B:453:0x0bc3, B:449:0x0b81] A[DONT_GENERATE, DONT_INLINE]
  0x0e82: PHI (r13v63 int) = 
  (r13v38 int)
  (r13v39 int)
  (r13v40 int)
  (r13v41 int)
  (r13v42 int)
  (r13v44 int)
  (r13v46 int)
  (r13v48 int)
  (r13v57 int)
  (r13v59 int)
  (r13v64 int)
 binds: [B:522:0x0e6a, B:519:0x0e3b, B:516:0x0e10, B:513:0x0de5, B:510:0x0dbb, B:506:0x0d8f, B:498:0x0d5b, B:482:0x0cf2, B:459:0x0c09, B:453:0x0bc3, B:449:0x0b81] A[DONT_GENERATE, DONT_INLINE]
  0x0e82: PHI (r14v81 java.lang.Object) = 
  (r14v55 java.lang.Object)
  (r14v56 java.lang.Object)
  (r14v57 java.lang.Object)
  (r14v58 java.lang.Object)
  (r14v59 java.lang.Object)
  (r14v61 java.lang.Object)
  (r14v63 java.lang.Object)
  (r14v65 java.lang.Object)
  (r14v76 java.lang.Object)
  (r14v77 java.lang.Object)
  (r14v82 java.lang.Object)
 binds: [B:522:0x0e6a, B:519:0x0e3b, B:516:0x0e10, B:513:0x0de5, B:510:0x0dbb, B:506:0x0d8f, B:498:0x0d5b, B:482:0x0cf2, B:459:0x0c09, B:453:0x0bc3, B:449:0x0b81] A[DONT_GENERATE, DONT_INLINE]
  0x0e82: PHI (r18v67 int) = 
  (r18v42 int)
  (r18v43 int)
  (r18v44 int)
  (r18v45 int)
  (r18v46 int)
  (r18v48 int)
  (r18v50 int)
  (r18v52 int)
  (r18v62 int)
  (r18v64 int)
  (r18v68 int)
 binds: [B:522:0x0e6a, B:519:0x0e3b, B:516:0x0e10, B:513:0x0de5, B:510:0x0dbb, B:506:0x0d8f, B:498:0x0d5b, B:482:0x0cf2, B:459:0x0c09, B:453:0x0bc3, B:449:0x0b81] A[DONT_GENERATE, DONT_INLINE]
  0x0e82: PHI (r22v38 int) = 
  (r22v15 int)
  (r22v16 int)
  (r22v17 int)
  (r22v18 int)
  (r22v19 int)
  (r22v21 int)
  (r22v23 int)
  (r22v25 int)
  (r22v34 int)
  (r22v35 int)
  (r22v39 int)
 binds: [B:522:0x0e6a, B:519:0x0e3b, B:516:0x0e10, B:513:0x0de5, B:510:0x0dbb, B:506:0x0d8f, B:498:0x0d5b, B:482:0x0cf2, B:459:0x0c09, B:453:0x0bc3, B:449:0x0b81] A[DONT_GENERATE, DONT_INLINE]
  0x0e82: PHI (r23v41 int) = 
  (r23v14 int)
  (r23v15 int)
  (r23v16 int)
  (r23v17 int)
  (r23v18 int)
  (r23v20 int)
  (r23v22 int)
  (r23v27 int)
  (r23v36 int)
  (r23v38 int)
  (r23v42 int)
 binds: [B:522:0x0e6a, B:519:0x0e3b, B:516:0x0e10, B:513:0x0de5, B:510:0x0dbb, B:506:0x0d8f, B:498:0x0d5b, B:482:0x0cf2, B:459:0x0c09, B:453:0x0bc3, B:449:0x0b81] A[DONT_GENERATE, DONT_INLINE]
  0x0e82: PHI (r31v61 java.lang.String) = 
  (r31v38 java.lang.String)
  (r31v39 java.lang.String)
  (r31v40 java.lang.String)
  (r31v41 java.lang.String)
  (r31v42 java.lang.String)
  (r31v44 java.lang.String)
  (r31v46 java.lang.String)
  (r31v48 java.lang.String)
  (r31v57 java.lang.String)
  (r31v58 java.lang.String)
  (r31v62 java.lang.String)
 binds: [B:522:0x0e6a, B:519:0x0e3b, B:516:0x0e10, B:513:0x0de5, B:510:0x0dbb, B:506:0x0d8f, B:498:0x0d5b, B:482:0x0cf2, B:459:0x0c09, B:453:0x0bc3, B:449:0x0b81] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:526:0x0e85  */
    /* JADX WARN: Code duplicated, block: B:528:0x0e99  */
    /* JADX WARN: Code duplicated, block: B:542:0x0ed9  */
    /* JADX WARN: Code duplicated, block: B:606:0x09ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:650:0x09e2 A[SYNTHETIC] */
    public final int zzi(Object obj, byte[] bArr, int i, int i2, int i3, zziab zziabVar) throws IOException {
        String str;
        zzidf<T> zzidfVar;
        Unsafe unsafe;
        int i4;
        Object obj2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        zziab zziabVar2;
        int i12;
        int iZzo;
        int i13;
        zziab zziabVar3;
        Unsafe unsafe2;
        int i14;
        int i15;
        boolean z;
        int i16;
        int i17;
        Unsafe unsafe3;
        int i18;
        int iZzc;
        int i19;
        Unsafe unsafe4;
        int i20;
        int iZzg;
        String str2;
        Unsafe unsafe5;
        int i21;
        int i22;
        zziab zziabVar4;
        int i23;
        Unsafe unsafe6;
        int i24;
        int i25;
        int iZza;
        int iZzl;
        int i26;
        int i27;
        int i28;
        char c;
        int iZzm;
        int i29;
        Object obj3;
        char c2;
        int iZzl2;
        int i30;
        int i31;
        int iZzc2;
        int iZza2;
        int i32;
        zziab zziabVar5;
        int i33;
        int iZzg2;
        boolean z2;
        Object obj4;
        Unsafe unsafe7;
        int i34;
        zzicw zzicwVar;
        boolean z3;
        boolean z4;
        zzidf<T> zzidfVar2 = this;
        Object obj5 = obj;
        i2 = i2;
        i3 = i3;
        zziab zziabVar6 = zziabVar;
        int i35 = 3;
        zzF(obj);
        Unsafe unsafe8 = zzb;
        int i36 = -1;
        int iZzk = i;
        int i37 = -1;
        int iZzS = 0;
        int i38 = 0;
        int i39 = 0;
        int i40 = 1048575;
        while (true) {
            if (iZzk < i2) {
                int iZzb = iZzk + 1;
                int i41 = bArr[iZzk];
                if (i41 < 0) {
                    iZzb = zziac.zzb(i41, bArr, iZzb, zziabVar6);
                    i41 = zziabVar6.zza;
                }
                int i42 = i41 >>> 3;
                iZzS = i42 > i37 ? (i42 < zzidfVar2.zze || i42 > zzidfVar2.zzf) ? i36 : zzidfVar2.zzS(i42, iZzS / i35) : zzidfVar2.zzR(i42);
                if (iZzS != i36) {
                    int i43 = i41 & 7;
                    int[] iArr = zzidfVar2.zzc;
                    int i44 = iArr[iZzS + 1];
                    int iZzC = zzC(i44);
                    long j = i44 & 1048575;
                    i39 = i41;
                    if (iZzC <= 17) {
                        int i45 = iArr[iZzS + 2];
                        int i46 = 1 << (i45 >>> 20);
                        int i47 = 1048575;
                        int i48 = i45 & 1048575;
                        if (i48 != i40) {
                            if (i40 != 1048575) {
                                unsafe8.putInt(obj5, i40, i38);
                                i47 = 1048575;
                            }
                            i13 = i48 == i47 ? 0 : unsafe8.getInt(obj5, i48);
                            i40 = i48;
                        } else {
                            i13 = i38;
                            i40 = i40;
                        }
                        switch (iZzC) {
                            case 0:
                                zziabVar3 = zziabVar;
                                unsafe2 = unsafe8;
                                i14 = i39 == true ? 1 : 0;
                                z = true;
                                i9 = -1;
                                i15 = i42;
                                if (i43 == 1) {
                                    i16 = iZzb + 8;
                                    i17 = i13 | i46;
                                    zziem.zzm(obj5, j, Double.longBitsToDouble(zziac.zze(bArr, iZzb)));
                                    i2 = i2;
                                    i3 = i3;
                                    i37 = i15;
                                    i36 = i9;
                                    i39 = i14;
                                    unsafe8 = unsafe2;
                                    zziabVar6 = zziabVar3;
                                    iZzk = i16;
                                    i40 = i40;
                                    i38 = i17;
                                    i35 = 3;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i10 = iZzS;
                                    i12 = iZzb;
                                    i6 = i14;
                                    i8 = i40;
                                    i11 = i15;
                                    i7 = 3;
                                    i38 = i13;
                                    zzidfVar = zzidfVar2;
                                    obj2 = obj5;
                                    zziabVar2 = zziabVar3;
                                    i3 = i3;
                                }
                                break;
                            case 1:
                                zziabVar3 = zziabVar;
                                unsafe2 = unsafe8;
                                i14 = i39 == true ? 1 : 0;
                                z = true;
                                i9 = -1;
                                i15 = i42;
                                if (i43 == 5) {
                                    i16 = iZzb + 4;
                                    i17 = i13 | i46;
                                    zziem.zzk(obj5, j, Float.intBitsToFloat(zziac.zzd(bArr, iZzb)));
                                    i2 = i2;
                                    i3 = i3;
                                    i37 = i15;
                                    i36 = i9;
                                    i39 = i14;
                                    unsafe8 = unsafe2;
                                    zziabVar6 = zziabVar3;
                                    iZzk = i16;
                                    i40 = i40;
                                    i38 = i17;
                                    i35 = 3;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i10 = iZzS;
                                    i12 = iZzb;
                                    i6 = i14;
                                    i8 = i40;
                                    i11 = i15;
                                    i7 = 3;
                                    i38 = i13;
                                    zzidfVar = zzidfVar2;
                                    obj2 = obj5;
                                    zziabVar2 = zziabVar3;
                                    i3 = i3;
                                }
                                break;
                            case 2:
                            case 3:
                                zziabVar3 = zziabVar;
                                unsafe2 = unsafe8;
                                i14 = i39 == true ? 1 : 0;
                                i9 = -1;
                                i15 = i42;
                                if (i43 == 0) {
                                    int i49 = i13 | i46;
                                    int iZzc3 = zziac.zzc(bArr, iZzb, zziabVar3);
                                    unsafe2.putLong(obj, j, zziabVar3.zzb);
                                    i2 = i2;
                                    i3 = i3;
                                    zziabVar6 = zziabVar3;
                                    iZzk = iZzc3;
                                    i40 = i40;
                                    i35 = 3;
                                    i38 = i49;
                                    i37 = i15;
                                    i39 = i14 == true ? 1 : 0;
                                    unsafe8 = unsafe2;
                                    i36 = -1;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i10 = iZzS;
                                    i12 = iZzb;
                                    i6 = i14;
                                    i8 = i40;
                                    i11 = i15;
                                    i7 = 3;
                                    i38 = i13;
                                    zzidfVar = zzidfVar2;
                                    obj2 = obj5;
                                    zziabVar2 = zziabVar3;
                                    i3 = i3;
                                }
                                break;
                            case 4:
                            case 11:
                                zziabVar3 = zziabVar;
                                unsafe2 = unsafe8;
                                i14 = i39 == true ? 1 : 0;
                                i9 = -1;
                                i15 = i42;
                                if (i43 == 0) {
                                    int i50 = i13 | i46;
                                    int iZza3 = zziac.zza(bArr, iZzb, zziabVar3);
                                    unsafe2.putInt(obj5, j, zziabVar3.zza);
                                    i2 = i2;
                                    i3 = i3;
                                    i37 = i15;
                                    i36 = -1;
                                    i39 = i14 == true ? 1 : 0;
                                    unsafe8 = unsafe2;
                                    zziabVar6 = zziabVar3;
                                    iZzk = iZza3;
                                    i35 = 3;
                                    int i51 = i40;
                                    i38 = i50;
                                    i40 = i51;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i10 = iZzS;
                                    i12 = iZzb;
                                    i6 = i14;
                                    i8 = i40;
                                    i11 = i15;
                                    i7 = 3;
                                    i38 = i13;
                                    zzidfVar = zzidfVar2;
                                    obj2 = obj5;
                                    zziabVar2 = zziabVar3;
                                    i3 = i3;
                                }
                                break;
                            case 5:
                            case 14:
                                zziabVar3 = zziabVar;
                                unsafe2 = unsafe8;
                                i14 = i39 == true ? 1 : 0;
                                i9 = -1;
                                i15 = i42;
                                if (i43 == 1) {
                                    int i52 = iZzb + 8;
                                    int i53 = i46 | i13;
                                    long jZze = zziac.zze(bArr, iZzb);
                                    unsafe3 = unsafe2;
                                    unsafe2.putLong(obj, j, jZze);
                                    i2 = i2;
                                    zziabVar6 = zziabVar3;
                                    iZzk = i52;
                                    i37 = i15;
                                    i35 = 3;
                                    i38 = i53;
                                    i39 = i14 == true ? 1 : 0;
                                    i36 = -1;
                                    unsafe8 = unsafe3;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i10 = iZzS;
                                    i12 = iZzb;
                                    i6 = i14;
                                    i8 = i40;
                                    i11 = i15;
                                    i7 = 3;
                                    i38 = i13;
                                    zzidfVar = zzidfVar2;
                                    obj2 = obj5;
                                    zziabVar2 = zziabVar3;
                                    i3 = i3;
                                }
                                break;
                            case 6:
                            case 13:
                                zziabVar3 = zziabVar;
                                unsafe2 = unsafe8;
                                i14 = i39 == true ? 1 : 0;
                                i9 = -1;
                                i15 = i42;
                                if (i43 == 5) {
                                    int i54 = i13 | i46;
                                    unsafe2.putInt(obj5, j, zziac.zzd(bArr, iZzb));
                                    i2 = i2;
                                    i3 = i3;
                                    i40 = i40;
                                    i37 = i15;
                                    i36 = -1;
                                    i38 = i54;
                                    i39 = i14 == true ? 1 : 0;
                                    i35 = 3;
                                    unsafe8 = unsafe2;
                                    zziabVar6 = zziabVar3;
                                    iZzk = iZzb + 4;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i10 = iZzS;
                                    i12 = iZzb;
                                    i6 = i14;
                                    i8 = i40;
                                    i11 = i15;
                                    i7 = 3;
                                    i38 = i13;
                                    zzidfVar = zzidfVar2;
                                    obj2 = obj5;
                                    zziabVar2 = zziabVar3;
                                    i3 = i3;
                                }
                                break;
                            case 7:
                                zziabVar3 = zziabVar;
                                unsafe2 = unsafe8;
                                i14 = i39 == true ? 1 : 0;
                                i9 = -1;
                                i15 = i42;
                                if (i43 == 0) {
                                    i18 = i13 | i46;
                                    iZzc = zziac.zzc(bArr, iZzb, zziabVar3);
                                    zziem.zzi(obj5, j, zziabVar3.zzb != 0);
                                    i2 = i2;
                                    i3 = i3;
                                    i40 = i40;
                                    i37 = i15;
                                    i36 = i9;
                                    i38 = i18;
                                    i39 = i14;
                                    unsafe8 = unsafe2;
                                    zziabVar6 = zziabVar3;
                                    iZzk = iZzc;
                                    i35 = 3;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i10 = iZzS;
                                    i12 = iZzb;
                                    i6 = i14;
                                    i8 = i40;
                                    i11 = i15;
                                    i7 = 3;
                                    i38 = i13;
                                    zzidfVar = zzidfVar2;
                                    obj2 = obj5;
                                    zziabVar2 = zziabVar3;
                                    i3 = i3;
                                }
                                break;
                            case 8:
                                zziabVar3 = zziabVar;
                                unsafe2 = unsafe8;
                                i14 = i39 == true ? 1 : 0;
                                i9 = -1;
                                i15 = i42;
                                if (i43 == 2) {
                                    i18 = i13 | i46;
                                    if (zzD(i44)) {
                                        iZzc = zziac.zzf(bArr, iZzb, zziabVar3);
                                    } else {
                                        iZzc = zziac.zza(bArr, iZzb, zziabVar3);
                                        int i55 = zziabVar3.zza;
                                        if (i55 < 0) {
                                            throw new zzicg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        if (i55 == 0) {
                                            zziabVar3.zzc = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                                        } else {
                                            zziabVar3.zzc = new String(bArr, iZzc, i55, zzice.zza);
                                            iZzc += i55;
                                        }
                                    }
                                    unsafe2.putObject(obj5, j, zziabVar3.zzc);
                                    i2 = i2;
                                    i3 = i3;
                                    i40 = i40;
                                    i37 = i15;
                                    i36 = i9;
                                    i38 = i18;
                                    i39 = i14;
                                    unsafe8 = unsafe2;
                                    zziabVar6 = zziabVar3;
                                    iZzk = iZzc;
                                    i35 = 3;
                                } else {
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i10 = iZzS;
                                    i12 = iZzb;
                                    i6 = i14;
                                    i8 = i40;
                                    i11 = i15;
                                    i7 = 3;
                                    i38 = i13;
                                    zzidfVar = zzidfVar2;
                                    obj2 = obj5;
                                    zziabVar2 = zziabVar3;
                                    i3 = i3;
                                }
                                break;
                            case 9:
                                zziabVar3 = zziabVar;
                                Unsafe unsafe9 = unsafe8;
                                i14 = i39 == true ? 1 : 0;
                                i9 = -1;
                                if (i43 == 2) {
                                    int i56 = i13 | i46;
                                    Object objZzt = zzidfVar2.zzt(obj5, iZzS);
                                    int i57 = iZzb;
                                    unsafe3 = unsafe9;
                                    i2 = i2;
                                    int iZzj = zziac.zzj(objZzt, zzidfVar2.zzq(iZzS), bArr, i57, i2, zziabVar);
                                    zzidfVar2.zzu(obj5, iZzS, objZzt);
                                    zziabVar6 = zziabVar3;
                                    i36 = -1;
                                    i35 = 3;
                                    iZzk = iZzj;
                                    i38 = i56;
                                    i37 = i42;
                                    i39 = i14 == true ? 1 : 0;
                                    unsafe8 = unsafe3;
                                } else {
                                    i15 = i42;
                                    unsafe2 = unsafe9;
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i10 = iZzS;
                                    i12 = iZzb;
                                    i6 = i14;
                                    i8 = i40;
                                    i11 = i15;
                                    i7 = 3;
                                    i38 = i13;
                                    zzidfVar = zzidfVar2;
                                    obj2 = obj5;
                                    zziabVar2 = zziabVar3;
                                    i3 = i3;
                                }
                                break;
                            case 10:
                                zziabVar3 = zziabVar;
                                i19 = i42;
                                unsafe4 = unsafe8;
                                i14 = i39 == true ? 1 : 0;
                                i9 = -1;
                                if (i43 == 2) {
                                    i20 = i13 | i46;
                                    iZzg = zziac.zzg(bArr, iZzb, zziabVar3);
                                    unsafe4.putObject(obj5, j, zziabVar3.zzc);
                                    zziabVar6 = zziabVar3;
                                    i37 = i19;
                                    i39 = i14;
                                    i36 = i9;
                                    i38 = i20;
                                    iZzk = iZzg;
                                    unsafe8 = unsafe4;
                                    i35 = 3;
                                } else {
                                    unsafe2 = unsafe4;
                                    i15 = i19;
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i10 = iZzS;
                                    i12 = iZzb;
                                    i6 = i14;
                                    i8 = i40;
                                    i11 = i15;
                                    i7 = 3;
                                    i38 = i13;
                                    zzidfVar = zzidfVar2;
                                    obj2 = obj5;
                                    zziabVar2 = zziabVar3;
                                    i3 = i3;
                                }
                                break;
                            case 12:
                                zziabVar3 = zziabVar;
                                i19 = i42;
                                unsafe4 = unsafe8;
                                i14 = i39 == true ? 1 : 0;
                                i9 = -1;
                                if (i43 == 0) {
                                    int iZza4 = zziac.zza(bArr, iZzb, zziabVar3);
                                    int i58 = zziabVar3.zza;
                                    zzibx zzibxVarZzs = zzidfVar2.zzs(iZzS);
                                    if ((i44 & Integer.MIN_VALUE) == 0 || zzibxVarZzs == null || zzibxVarZzs.zza(i58)) {
                                        i13 |= i46;
                                        unsafe4.putInt(obj5, j, i58);
                                    } else {
                                        zzh(obj).zzk(i14 == true ? 1 : 0, Long.valueOf(i58));
                                    }
                                    zziabVar6 = zziabVar3;
                                    i37 = i19;
                                    i39 = i14 == true ? 1 : 0;
                                    i36 = -1;
                                    iZzk = iZza4;
                                    i38 = i13;
                                    unsafe8 = unsafe4;
                                    i35 = 3;
                                } else {
                                    unsafe2 = unsafe4;
                                    i15 = i19;
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i10 = iZzS;
                                    i12 = iZzb;
                                    i6 = i14;
                                    i8 = i40;
                                    i11 = i15;
                                    i7 = 3;
                                    i38 = i13;
                                    zzidfVar = zzidfVar2;
                                    obj2 = obj5;
                                    zziabVar2 = zziabVar3;
                                    i3 = i3;
                                }
                                break;
                            case 15:
                                zziabVar3 = zziabVar;
                                i19 = i42;
                                Unsafe unsafe10 = unsafe8;
                                i14 = i39 == true ? 1 : 0;
                                i9 = -1;
                                if (i43 == 0) {
                                    i20 = i13 | i46;
                                    iZzg = zziac.zza(bArr, iZzb, zziabVar3);
                                    unsafe4 = unsafe10;
                                    unsafe4.putInt(obj5, j, zziaq.zzK(zziabVar3.zza));
                                    zziabVar6 = zziabVar3;
                                    i37 = i19;
                                    i39 = i14;
                                    i36 = i9;
                                    i38 = i20;
                                    iZzk = iZzg;
                                    unsafe8 = unsafe4;
                                    i35 = 3;
                                } else {
                                    i15 = i19;
                                    unsafe2 = unsafe10;
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i10 = iZzS;
                                    i12 = iZzb;
                                    i6 = i14;
                                    i8 = i40;
                                    i11 = i15;
                                    i7 = 3;
                                    i38 = i13;
                                    zzidfVar = zzidfVar2;
                                    obj2 = obj5;
                                    zziabVar2 = zziabVar3;
                                    i3 = i3;
                                }
                                break;
                            case 16:
                                Unsafe unsafe11 = unsafe8;
                                i14 = i39 == true ? 1 : 0;
                                i9 = -1;
                                if (i43 == 0) {
                                    int i59 = i13 | i46;
                                    int iZzc4 = zziac.zzc(bArr, iZzb, zziabVar);
                                    unsafe11.putLong(obj, j, zziaq.zzL(zziabVar.zzb));
                                    i2 = i2;
                                    i3 = i3;
                                    zziabVar6 = zziabVar;
                                    iZzk = iZzc4;
                                    i37 = i42;
                                    i39 = i14 == true ? 1 : 0;
                                    i40 = i40;
                                    i36 = -1;
                                    unsafe8 = unsafe11;
                                    i35 = 3;
                                    i38 = i59;
                                } else {
                                    zziabVar3 = zziabVar;
                                    i15 = i42;
                                    unsafe2 = unsafe11;
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i10 = iZzS;
                                    i12 = iZzb;
                                    i6 = i14;
                                    i8 = i40;
                                    i11 = i15;
                                    i7 = 3;
                                    i38 = i13;
                                    zzidfVar = zzidfVar2;
                                    obj2 = obj5;
                                    zziabVar2 = zziabVar3;
                                    i3 = i3;
                                }
                                break;
                            default:
                                if (i43 == 3) {
                                    int i60 = i13 | i46;
                                    Object objZzt2 = zzidfVar2.zzt(obj5, iZzS);
                                    iZzk = zziac.zzk(objZzt2, zzidfVar2.zzq(iZzS), bArr, iZzb, i2, (i42 << 3) | 4, zziabVar);
                                    zzidfVar2.zzu(obj5, iZzS, objZzt2);
                                    i37 = i42;
                                    iZzS = iZzS;
                                    i40 = i40;
                                    i36 = -1;
                                    unsafe8 = unsafe8;
                                    i2 = i2;
                                    i3 = i3;
                                    i38 = i60;
                                    i35 = 3;
                                    zziabVar6 = zziabVar;
                                } else {
                                    i9 = -1;
                                    zziabVar3 = zziabVar;
                                    unsafe2 = unsafe8;
                                    i14 = i39 == true ? 1 : 0;
                                    i15 = i42;
                                    str = "Failed to parse the message.";
                                    unsafe = unsafe2;
                                    i10 = iZzS;
                                    i12 = iZzb;
                                    i6 = i14;
                                    i8 = i40;
                                    i11 = i15;
                                    i7 = 3;
                                    i38 = i13;
                                    zzidfVar = zzidfVar2;
                                    obj2 = obj5;
                                    zziabVar2 = zziabVar3;
                                    i3 = i3;
                                }
                                break;
                        }
                    } else {
                        zziab zziabVar7 = zziabVar6;
                        i8 = i40;
                        Unsafe unsafe12 = unsafe8;
                        i9 = -1;
                        i11 = i42;
                        if (iZzC != 27) {
                            zziabVar4 = zziabVar7;
                            int i61 = i39 == true ? 1 : 0;
                            if (iZzC <= 49) {
                                long j2 = i44;
                                zzicd zzicdVar = (zzicd) unsafe12.getObject(obj5, j);
                                if (!zzicdVar.zza()) {
                                    int size = zzicdVar.size();
                                    zzicd zzicdVarZzh = zzicdVar.zzh(size + size);
                                    unsafe12.putObject(obj5, j, zzicdVarZzh);
                                    zzicdVar = zzicdVarZzh;
                                }
                                switch (iZzC) {
                                    case 18:
                                    case 35:
                                        str = "Failed to parse the message.";
                                        i23 = i2;
                                        unsafe6 = unsafe12;
                                        i24 = iZzS;
                                        zzicd zzicdVar2 = zzicdVar;
                                        i25 = iZzb;
                                        if (i43 == 2) {
                                            int i62 = zziac.zza;
                                            zziay zziayVar = (zziay) zzicdVar2;
                                            iZza = zziac.zza(bArr, i25, zziabVar4);
                                            int i63 = zziabVar4.zza;
                                            int i64 = iZza + i63;
                                            if (i64 > bArr.length) {
                                                throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zziayVar.zzi(zziayVar.size() + (i63 / 8));
                                            while (iZza < i64) {
                                                zziayVar.zzg(Double.longBitsToDouble(zziac.zze(bArr, iZza)));
                                                iZza += 8;
                                            }
                                            if (iZza != i64) {
                                                throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzk = iZza;
                                        } else if (i43 == 1) {
                                            int i65 = i25 + 8;
                                            int i66 = zziac.zza;
                                            zziay zziayVar2 = (zziay) zzicdVar2;
                                            zziayVar2.zzg(Double.longBitsToDouble(zziac.zze(bArr, i25)));
                                            while (i65 < i23) {
                                                int iZza5 = zziac.zza(bArr, i65, zziabVar4);
                                                if (i61 == zziabVar4.zza) {
                                                    zziayVar2.zzg(Double.longBitsToDouble(zziac.zze(bArr, iZza5)));
                                                    i65 = iZza5 + 8;
                                                } else {
                                                    iZzk = i65;
                                                }
                                            }
                                            iZzk = i65;
                                        } else {
                                            iZzk = i25;
                                        }
                                        if (iZzk != i25) {
                                            i3 = i3;
                                            i2 = i23;
                                            i37 = i11;
                                            i40 = i8;
                                            i36 = -1;
                                            i35 = 3;
                                            obj5 = obj;
                                            i39 = i61;
                                            iZzS = i24;
                                            zziabVar6 = zziabVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i3 = i3;
                                            i10 = i24;
                                            i12 = iZzk;
                                            i6 = i61;
                                            unsafe = unsafe6;
                                            i7 = 3;
                                            zzidfVar = zzidfVar2;
                                            zziabVar2 = zziabVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        str = "Failed to parse the message.";
                                        i23 = i2;
                                        unsafe6 = unsafe12;
                                        i24 = iZzS;
                                        zzicd zzicdVar3 = zzicdVar;
                                        i25 = iZzb;
                                        if (i43 != 2) {
                                            if (i43 == 5) {
                                                iZzl = i25 + 4;
                                                int i67 = zziac.zza;
                                                zzibi zzibiVar = (zzibi) zzicdVar3;
                                                zzibiVar.zzg(Float.intBitsToFloat(zziac.zzd(bArr, i25)));
                                                while (iZzl < i23) {
                                                    int iZza6 = zziac.zza(bArr, iZzl, zziabVar4);
                                                    if (i61 != zziabVar4.zza) {
                                                        iZzk = iZzl;
                                                        if (iZzk != i25) {
                                                            i3 = i3;
                                                            i2 = i23;
                                                            i37 = i11;
                                                            i40 = i8;
                                                            i36 = -1;
                                                            i35 = 3;
                                                            obj5 = obj;
                                                            i39 = i61;
                                                            iZzS = i24;
                                                            zziabVar6 = zziabVar4;
                                                            unsafe8 = unsafe6;
                                                        } else {
                                                            i3 = i3;
                                                            i10 = i24;
                                                            i12 = iZzk;
                                                            i6 = i61;
                                                            unsafe = unsafe6;
                                                            i7 = 3;
                                                            zzidfVar = zzidfVar2;
                                                            zziabVar2 = zziabVar4;
                                                            obj2 = obj;
                                                        }
                                                    } else {
                                                        zzibiVar.zzg(Float.intBitsToFloat(zziac.zzd(bArr, iZza6)));
                                                        iZzl = iZza6 + 4;
                                                    }
                                                    break;
                                                }
                                                iZzk = iZzl;
                                                if (iZzk != i25) {
                                                    i3 = i3;
                                                    i2 = i23;
                                                    i37 = i11;
                                                    i40 = i8;
                                                    i36 = -1;
                                                    i35 = 3;
                                                    obj5 = obj;
                                                    i39 = i61;
                                                    iZzS = i24;
                                                    zziabVar6 = zziabVar4;
                                                    unsafe8 = unsafe6;
                                                } else {
                                                    i3 = i3;
                                                    i10 = i24;
                                                    i12 = iZzk;
                                                    i6 = i61;
                                                    unsafe = unsafe6;
                                                    i7 = 3;
                                                    zzidfVar = zzidfVar2;
                                                    zziabVar2 = zziabVar4;
                                                    obj2 = obj;
                                                }
                                            }
                                            iZzk = i25;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                            break;
                                        } else {
                                            int i68 = zziac.zza;
                                            zzibi zzibiVar2 = (zzibi) zzicdVar3;
                                            iZza = zziac.zza(bArr, i25, zziabVar4);
                                            int i69 = zziabVar4.zza;
                                            int i70 = iZza + i69;
                                            if (i70 > bArr.length) {
                                                throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzibiVar2.zzi(zzibiVar2.size() + (i69 / 4));
                                            while (iZza < i70) {
                                                zzibiVar2.zzg(Float.intBitsToFloat(zziac.zzd(bArr, iZza)));
                                                iZza += 4;
                                            }
                                            if (iZza != i70) {
                                                throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzk = iZza;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        str = "Failed to parse the message.";
                                        i23 = i2;
                                        unsafe6 = unsafe12;
                                        i24 = iZzS;
                                        zzicd zzicdVar4 = zzicdVar;
                                        i25 = iZzb;
                                        if (i43 != 2) {
                                            if (i43 == 0) {
                                                int i71 = zziac.zza;
                                                zzicq zzicqVar = (zzicq) zzicdVar4;
                                                iZza = zziac.zzc(bArr, i25, zziabVar4);
                                                zzicqVar.zzd(zziabVar4.zzb);
                                                while (iZza < i23) {
                                                    int iZza7 = zziac.zza(bArr, iZza, zziabVar4);
                                                    if (i61 == zziabVar4.zza) {
                                                        iZza = zziac.zzc(bArr, iZza7, zziabVar4);
                                                        zzicqVar.zzd(zziabVar4.zzb);
                                                    }
                                                }
                                            }
                                            iZzk = i25;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        } else {
                                            int i72 = zziac.zza;
                                            zzicq zzicqVar2 = (zzicq) zzicdVar4;
                                            iZza = zziac.zza(bArr, i25, zziabVar4);
                                            int i73 = zziabVar4.zza + iZza;
                                            while (iZza < i73) {
                                                iZza = zziac.zzc(bArr, iZza, zziabVar4);
                                                zzicqVar2.zzd(zziabVar4.zzb);
                                            }
                                            if (iZza != i73) {
                                                throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        iZzk = iZza;
                                        if (iZzk != i25) {
                                            i3 = i3;
                                            i2 = i23;
                                            i37 = i11;
                                            i40 = i8;
                                            i36 = -1;
                                            i35 = 3;
                                            obj5 = obj;
                                            i39 = i61;
                                            iZzS = i24;
                                            zziabVar6 = zziabVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i3 = i3;
                                            i10 = i24;
                                            i12 = iZzk;
                                            i6 = i61;
                                            unsafe = unsafe6;
                                            i7 = 3;
                                            zzidfVar = zzidfVar2;
                                            zziabVar2 = zziabVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        str = "Failed to parse the message.";
                                        i23 = i2;
                                        unsafe6 = unsafe12;
                                        i26 = iZzS;
                                        i27 = i61 == true ? 1 : 0;
                                        zzicd zzicdVar5 = zzicdVar;
                                        i28 = iZzb;
                                        c = 2;
                                        if (i43 != 2) {
                                            if (i43 == 0) {
                                                i25 = i28;
                                                i61 = i27 == true ? 1 : 0;
                                                iZzl = zziac.zzl(i27 == true ? 1 : 0, bArr, i28, i2, zzicdVar5, zziabVar);
                                                i24 = i26;
                                                iZzk = iZzl;
                                                if (iZzk != i25) {
                                                    i3 = i3;
                                                    i2 = i23;
                                                    i37 = i11;
                                                    i40 = i8;
                                                    i36 = -1;
                                                    i35 = 3;
                                                    obj5 = obj;
                                                    i39 = i61;
                                                    iZzS = i24;
                                                    zziabVar6 = zziabVar4;
                                                    unsafe8 = unsafe6;
                                                } else {
                                                    i3 = i3;
                                                    i10 = i24;
                                                    i12 = iZzk;
                                                    i6 = i61;
                                                    unsafe = unsafe6;
                                                    i7 = 3;
                                                    zzidfVar = zzidfVar2;
                                                    zziabVar2 = zziabVar4;
                                                    obj2 = obj;
                                                }
                                            }
                                            i25 = i28;
                                            i61 = i27;
                                            i24 = i26;
                                            iZzk = i25;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                            break;
                                        } else {
                                            iZzm = zziac.zzm(bArr, i28, zzicdVar5, zziabVar4);
                                            iZzk = iZzm;
                                            i25 = i28;
                                            i61 = i27;
                                            i24 = i26;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        break;
                                    case ConnectionResult.API_DISABLED /* 23 */:
                                    case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                                    case 40:
                                    case 46:
                                        str = "Failed to parse the message.";
                                        i23 = i2;
                                        unsafe6 = unsafe12;
                                        i26 = iZzS;
                                        i27 = i61 == true ? 1 : 0;
                                        zzicd zzicdVar6 = zzicdVar;
                                        i28 = iZzb;
                                        c = 2;
                                        if (i43 == 2) {
                                            int i74 = zziac.zza;
                                            zzicq zzicqVar3 = (zzicq) zzicdVar6;
                                            iZzm = zziac.zza(bArr, i28, zziabVar4);
                                            int i75 = zziabVar4.zza;
                                            int i76 = iZzm + i75;
                                            if (i76 > bArr.length) {
                                                throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzicqVar3.zzi(zzicqVar3.size() + (i75 / 8));
                                            while (iZzm < i76) {
                                                zzicqVar3.zzd(zziac.zze(bArr, iZzm));
                                                iZzm += 8;
                                            }
                                            if (iZzm != i76) {
                                                throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzk = iZzm;
                                            i25 = i28;
                                            i61 = i27;
                                            i24 = i26;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        } else if (i43 == 1) {
                                            i29 = i28 + 8;
                                            int i77 = zziac.zza;
                                            zzicq zzicqVar4 = (zzicq) zzicdVar6;
                                            zzicqVar4.zzd(zziac.zze(bArr, i28));
                                            while (i29 < i23) {
                                                int iZza8 = zziac.zza(bArr, i29, zziabVar4);
                                                if (i27 != zziabVar4.zza) {
                                                    i25 = i28;
                                                    i61 = i27;
                                                    i24 = i26;
                                                    iZzk = i29;
                                                    if (iZzk != i25) {
                                                        i3 = i3;
                                                        i2 = i23;
                                                        i37 = i11;
                                                        i40 = i8;
                                                        i36 = -1;
                                                        i35 = 3;
                                                        obj5 = obj;
                                                        i39 = i61;
                                                        iZzS = i24;
                                                        zziabVar6 = zziabVar4;
                                                        unsafe8 = unsafe6;
                                                    } else {
                                                        i3 = i3;
                                                        i10 = i24;
                                                        i12 = iZzk;
                                                        i6 = i61;
                                                        unsafe = unsafe6;
                                                        i7 = 3;
                                                        zzidfVar = zzidfVar2;
                                                        zziabVar2 = zziabVar4;
                                                        obj2 = obj;
                                                    }
                                                } else {
                                                    zzicqVar4.zzd(zziac.zze(bArr, iZza8));
                                                    i29 = iZza8 + 8;
                                                }
                                                break;
                                            }
                                            i25 = i28;
                                            i61 = i27;
                                            i24 = i26;
                                            iZzk = i29;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        } else {
                                            i25 = i28;
                                            i61 = i27 == true ? 1 : 0;
                                            i24 = i26;
                                            iZzk = i25;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        break;
                                    case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                                    case 31:
                                    case 41:
                                    case 45:
                                        str = "Failed to parse the message.";
                                        i23 = i2;
                                        unsafe6 = unsafe12;
                                        i26 = iZzS;
                                        i27 = i61 == true ? 1 : 0;
                                        zzicd zzicdVar7 = zzicdVar;
                                        i28 = iZzb;
                                        c = 2;
                                        if (i43 != 2) {
                                            if (i43 == 5) {
                                                i29 = i28 + 4;
                                                int i78 = zziac.zza;
                                                zzibs zzibsVar = (zzibs) zzicdVar7;
                                                zzibsVar.zzi(zziac.zzd(bArr, i28));
                                                while (i29 < i23) {
                                                    int iZza9 = zziac.zza(bArr, i29, zziabVar4);
                                                    if (i27 != zziabVar4.zza) {
                                                        i25 = i28;
                                                        i61 = i27;
                                                        i24 = i26;
                                                        iZzk = i29;
                                                        if (iZzk != i25) {
                                                            i3 = i3;
                                                            i2 = i23;
                                                            i37 = i11;
                                                            i40 = i8;
                                                            i36 = -1;
                                                            i35 = 3;
                                                            obj5 = obj;
                                                            i39 = i61;
                                                            iZzS = i24;
                                                            zziabVar6 = zziabVar4;
                                                            unsafe8 = unsafe6;
                                                        } else {
                                                            i3 = i3;
                                                            i10 = i24;
                                                            i12 = iZzk;
                                                            i6 = i61;
                                                            unsafe = unsafe6;
                                                            i7 = 3;
                                                            zzidfVar = zzidfVar2;
                                                            zziabVar2 = zziabVar4;
                                                            obj2 = obj;
                                                        }
                                                    } else {
                                                        zzibsVar.zzi(zziac.zzd(bArr, iZza9));
                                                        i29 = iZza9 + 4;
                                                    }
                                                    break;
                                                }
                                                i25 = i28;
                                                i61 = i27;
                                                i24 = i26;
                                                iZzk = i29;
                                                if (iZzk != i25) {
                                                    i3 = i3;
                                                    i2 = i23;
                                                    i37 = i11;
                                                    i40 = i8;
                                                    i36 = -1;
                                                    i35 = 3;
                                                    obj5 = obj;
                                                    i39 = i61;
                                                    iZzS = i24;
                                                    zziabVar6 = zziabVar4;
                                                    unsafe8 = unsafe6;
                                                } else {
                                                    i3 = i3;
                                                    i10 = i24;
                                                    i12 = iZzk;
                                                    i6 = i61;
                                                    unsafe = unsafe6;
                                                    i7 = 3;
                                                    zzidfVar = zzidfVar2;
                                                    zziabVar2 = zziabVar4;
                                                    obj2 = obj;
                                                }
                                            }
                                            i25 = i28;
                                            i61 = i27;
                                            i24 = i26;
                                            iZzk = i25;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                            break;
                                        } else {
                                            int i79 = zziac.zza;
                                            zzibs zzibsVar2 = (zzibs) zzicdVar7;
                                            iZzm = zziac.zza(bArr, i28, zziabVar4);
                                            int i80 = zziabVar4.zza;
                                            int i81 = iZzm + i80;
                                            if (i81 > bArr.length) {
                                                throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzibsVar2.zzj(zzibsVar2.size() + (i80 / 4));
                                            while (iZzm < i81) {
                                                zzibsVar2.zzi(zziac.zzd(bArr, iZzm));
                                                iZzm += 4;
                                            }
                                            if (iZzm != i81) {
                                                throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzk = iZzm;
                                            i25 = i28;
                                            i61 = i27;
                                            i24 = i26;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        str = "Failed to parse the message.";
                                        i23 = i2;
                                        unsafe6 = unsafe12;
                                        i26 = iZzS;
                                        i27 = i61 == true ? 1 : 0;
                                        zzicd zzicdVar8 = zzicdVar;
                                        i28 = iZzb;
                                        c = 2;
                                        if (i43 != 2) {
                                            if (i43 == 0) {
                                                int i82 = zziac.zza;
                                                zziad zziadVar = (zziad) zzicdVar8;
                                                iZzm = zziac.zzc(bArr, i28, zziabVar4);
                                                zziadVar.zzg(zziabVar4.zzb != 0);
                                                while (iZzm < i23) {
                                                    int iZza10 = zziac.zza(bArr, iZzm, zziabVar4);
                                                    if (i27 == zziabVar4.zza) {
                                                        iZzm = zziac.zzc(bArr, iZza10, zziabVar4);
                                                        zziadVar.zzg(zziabVar4.zzb != 0);
                                                    }
                                                }
                                            }
                                            i25 = i28;
                                            i61 = i27;
                                            i24 = i26;
                                            iZzk = i25;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        } else {
                                            int i83 = zziac.zza;
                                            zziad zziadVar2 = (zziad) zzicdVar8;
                                            iZzm = zziac.zza(bArr, i28, zziabVar4);
                                            int i84 = zziabVar4.zza + iZzm;
                                            while (iZzm < i84) {
                                                iZzm = zziac.zzc(bArr, iZzm, zziabVar4);
                                                zziadVar2.zzg(zziabVar4.zzb != 0);
                                            }
                                            if (iZzm != i84) {
                                                throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        iZzk = iZzm;
                                        i25 = i28;
                                        i61 = i27;
                                        i24 = i26;
                                        if (iZzk != i25) {
                                            i3 = i3;
                                            i2 = i23;
                                            i37 = i11;
                                            i40 = i8;
                                            i36 = -1;
                                            i35 = 3;
                                            obj5 = obj;
                                            i39 = i61;
                                            iZzS = i24;
                                            zziabVar6 = zziabVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i3 = i3;
                                            i10 = i24;
                                            i12 = iZzk;
                                            i6 = i61;
                                            unsafe = unsafe6;
                                            i7 = 3;
                                            zzidfVar = zzidfVar2;
                                            zziabVar2 = zziabVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 26:
                                        str = "Failed to parse the message.";
                                        i23 = i2;
                                        unsafe6 = unsafe12;
                                        i26 = iZzS;
                                        i27 = i61 == true ? 1 : 0;
                                        zzicd zzicdVar9 = zzicdVar;
                                        i28 = iZzb;
                                        c = 2;
                                        if (i43 == 2) {
                                            if ((j2 & 536870912) == 0) {
                                                iZzk = zziac.zza(bArr, i28, zziabVar4);
                                                int i85 = zziabVar4.zza;
                                                if (i85 < 0) {
                                                    throw new zzicg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i85 == 0) {
                                                    obj3 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                                                    zzicdVar9.add(obj3);
                                                } else {
                                                    obj3 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                                                    zzicdVar9.add(new String(bArr, iZzk, i85, zzice.zza));
                                                    iZzk += i85;
                                                }
                                                while (iZzk < i23) {
                                                    int iZza11 = zziac.zza(bArr, iZzk, zziabVar4);
                                                    if (i27 == zziabVar4.zza) {
                                                        iZzk = zziac.zza(bArr, iZza11, zziabVar4);
                                                        int i86 = zziabVar4.zza;
                                                        if (i86 < 0) {
                                                            throw new zzicg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i86 == 0) {
                                                            zzicdVar9.add(obj3);
                                                        } else {
                                                            zzicdVar9.add(new String(bArr, iZzk, i86, zzice.zza));
                                                            iZzk += i86;
                                                        }
                                                    }
                                                }
                                            } else {
                                                iZzk = zziac.zza(bArr, i28, zziabVar4);
                                                int i87 = zziabVar4.zza;
                                                if (i87 < 0) {
                                                    throw new zzicg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i87 == 0) {
                                                    zzicdVar9.add(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                                } else {
                                                    int i88 = iZzk + i87;
                                                    if (!zzier.zzb(bArr, iZzk, i88)) {
                                                        throw new zzicg("Protocol message had invalid UTF-8.");
                                                    }
                                                    zzicdVar9.add(new String(bArr, iZzk, i87, zzice.zza));
                                                    iZzk = i88;
                                                }
                                                while (iZzk < i23) {
                                                    int iZza12 = zziac.zza(bArr, iZzk, zziabVar4);
                                                    if (i27 == zziabVar4.zza) {
                                                        iZzk = zziac.zza(bArr, iZza12, zziabVar4);
                                                        int i89 = zziabVar4.zza;
                                                        if (i89 < 0) {
                                                            throw new zzicg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i89 == 0) {
                                                            zzicdVar9.add(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                                        } else {
                                                            int i90 = iZzk + i89;
                                                            if (!zzier.zzb(bArr, iZzk, i90)) {
                                                                throw new zzicg("Protocol message had invalid UTF-8.");
                                                            }
                                                            zzicdVar9.add(new String(bArr, iZzk, i89, zzice.zza));
                                                            iZzk = i90;
                                                        }
                                                    }
                                                }
                                            }
                                            i25 = i28;
                                            i61 = i27;
                                            i24 = i26;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        i25 = i28;
                                        i61 = i27;
                                        i24 = i26;
                                        iZzk = i25;
                                        if (iZzk != i25) {
                                            i3 = i3;
                                            i2 = i23;
                                            i37 = i11;
                                            i40 = i8;
                                            i36 = -1;
                                            i35 = 3;
                                            obj5 = obj;
                                            i39 = i61;
                                            iZzS = i24;
                                            zziabVar6 = zziabVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i3 = i3;
                                            i10 = i24;
                                            i12 = iZzk;
                                            i6 = i61;
                                            unsafe = unsafe6;
                                            i7 = 3;
                                            zzidfVar = zzidfVar2;
                                            zziabVar2 = zziabVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 27:
                                        str = "Failed to parse the message.";
                                        i23 = i2;
                                        unsafe6 = unsafe12;
                                        c2 = 2;
                                        if (i43 == 2) {
                                            zzidu zziduVarZzq = zzidfVar2.zzq(iZzS);
                                            i26 = iZzS;
                                            i27 = i61 == true ? 1 : 0;
                                            int iZzn = zziac.zzn(zziduVarZzq, i61 == true ? 1 : 0, bArr, iZzb, i2, zzicdVar, zziabVar);
                                            zziabVar4 = zziabVar4;
                                            i25 = iZzb;
                                            iZzk = iZzn;
                                            i61 = i27;
                                            i24 = i26;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        i24 = iZzS;
                                        i25 = iZzb;
                                        iZzk = i25;
                                        if (iZzk != i25) {
                                            i3 = i3;
                                            i2 = i23;
                                            i37 = i11;
                                            i40 = i8;
                                            i36 = -1;
                                            i35 = 3;
                                            obj5 = obj;
                                            i39 = i61;
                                            iZzS = i24;
                                            zziabVar6 = zziabVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i3 = i3;
                                            i10 = i24;
                                            i12 = iZzk;
                                            i6 = i61;
                                            unsafe = unsafe6;
                                            i7 = 3;
                                            zzidfVar = zzidfVar2;
                                            zziabVar2 = zziabVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 28:
                                        str = "Failed to parse the message.";
                                        i23 = i2;
                                        unsafe6 = unsafe12;
                                        c2 = 2;
                                        if (i43 == 2) {
                                            iZzl = zziac.zza(bArr, iZzb, zziabVar4);
                                            int i91 = zziabVar4.zza;
                                            if (i91 < 0) {
                                                throw new zzicg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i91 > bArr.length - iZzl) {
                                                throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            if (i91 == 0) {
                                                zzicdVar.add(zzian.zza);
                                            } else {
                                                zzicdVar.add(zzian.zzs(bArr, iZzl, i91));
                                                iZzl += i91;
                                            }
                                            while (iZzl < i23) {
                                                int iZza13 = zziac.zza(bArr, iZzl, zziabVar4);
                                                if (i61 != zziabVar4.zza) {
                                                    i24 = iZzS;
                                                    i25 = iZzb;
                                                    iZzk = iZzl;
                                                    if (iZzk != i25) {
                                                        i3 = i3;
                                                        i2 = i23;
                                                        i37 = i11;
                                                        i40 = i8;
                                                        i36 = -1;
                                                        i35 = 3;
                                                        obj5 = obj;
                                                        i39 = i61;
                                                        iZzS = i24;
                                                        zziabVar6 = zziabVar4;
                                                        unsafe8 = unsafe6;
                                                    } else {
                                                        i3 = i3;
                                                        i10 = i24;
                                                        i12 = iZzk;
                                                        i6 = i61;
                                                        unsafe = unsafe6;
                                                        i7 = 3;
                                                        zzidfVar = zzidfVar2;
                                                        zziabVar2 = zziabVar4;
                                                        obj2 = obj;
                                                    }
                                                    break;
                                                } else {
                                                    iZzl = zziac.zza(bArr, iZza13, zziabVar4);
                                                    int i92 = zziabVar4.zza;
                                                    if (i92 < 0) {
                                                        throw new zzicg("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i92 > bArr.length - iZzl) {
                                                        throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    if (i92 == 0) {
                                                        zzicdVar.add(zzian.zza);
                                                    } else {
                                                        zzicdVar.add(zzian.zzs(bArr, iZzl, i92));
                                                        iZzl += i92;
                                                    }
                                                }
                                            }
                                            i24 = iZzS;
                                            i25 = iZzb;
                                            iZzk = iZzl;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        i24 = iZzS;
                                        i25 = iZzb;
                                        iZzk = i25;
                                        if (iZzk != i25) {
                                            i3 = i3;
                                            i2 = i23;
                                            i37 = i11;
                                            i40 = i8;
                                            i36 = -1;
                                            i35 = 3;
                                            obj5 = obj;
                                            i39 = i61;
                                            iZzS = i24;
                                            zziabVar6 = zziabVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i3 = i3;
                                            i10 = i24;
                                            i12 = iZzk;
                                            i6 = i61;
                                            unsafe = unsafe6;
                                            i7 = 3;
                                            zzidfVar = zzidfVar2;
                                            zziabVar2 = zziabVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        str = "Failed to parse the message.";
                                        i23 = i2;
                                        unsafe6 = unsafe12;
                                        if (i43 != 2) {
                                            if (i43 == 0) {
                                                iZzl2 = zziac.zzl(i61 == true ? 1 : 0, bArr, iZzb, i2, zzicdVar, zziabVar);
                                            }
                                            i24 = iZzS;
                                            i25 = iZzb;
                                            iZzk = i25;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        } else {
                                            iZzl2 = zziac.zzm(bArr, iZzb, zzicdVar, zziabVar4);
                                        }
                                        int i93 = iZzl2;
                                        zzidw.zzJ(obj, i11, zzicdVar, zzidfVar2.zzs(iZzS), null, zzidfVar2.zzm);
                                        i24 = iZzS;
                                        iZzk = i93;
                                        i25 = iZzb;
                                        if (iZzk != i25) {
                                            i3 = i3;
                                            i2 = i23;
                                            i37 = i11;
                                            i40 = i8;
                                            i36 = -1;
                                            i35 = 3;
                                            obj5 = obj;
                                            i39 = i61;
                                            iZzS = i24;
                                            zziabVar6 = zziabVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i3 = i3;
                                            i10 = i24;
                                            i12 = iZzk;
                                            i6 = i61;
                                            unsafe = unsafe6;
                                            i7 = 3;
                                            zzidfVar = zzidfVar2;
                                            zziabVar2 = zziabVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        str = "Failed to parse the message.";
                                        i23 = i2;
                                        unsafe6 = unsafe12;
                                        if (i43 != 2) {
                                            if (i43 == 0) {
                                                int i94 = zziac.zza;
                                                zzibs zzibsVar3 = (zzibs) zzicdVar;
                                                iZzl = zziac.zza(bArr, iZzb, zziabVar4);
                                                zzibsVar3.zzi(zziaq.zzK(zziabVar4.zza));
                                                while (iZzl < i23) {
                                                    int iZza14 = zziac.zza(bArr, iZzl, zziabVar4);
                                                    if (i61 == zziabVar4.zza) {
                                                        iZzl = zziac.zza(bArr, iZza14, zziabVar4);
                                                        zzibsVar3.zzi(zziaq.zzK(zziabVar4.zza));
                                                    }
                                                }
                                            }
                                            i24 = iZzS;
                                            i25 = iZzb;
                                            iZzk = i25;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        } else {
                                            int i95 = zziac.zza;
                                            zzibs zzibsVar4 = (zzibs) zzicdVar;
                                            iZzl = zziac.zza(bArr, iZzb, zziabVar4);
                                            int i96 = zziabVar4.zza + iZzl;
                                            while (iZzl < i96) {
                                                iZzl = zziac.zza(bArr, iZzl, zziabVar4);
                                                zzibsVar4.zzi(zziaq.zzK(zziabVar4.zza));
                                            }
                                            if (iZzl != i96) {
                                                throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i24 = iZzS;
                                        i25 = iZzb;
                                        iZzk = iZzl;
                                        if (iZzk != i25) {
                                            i3 = i3;
                                            i2 = i23;
                                            i37 = i11;
                                            i40 = i8;
                                            i36 = -1;
                                            i35 = 3;
                                            obj5 = obj;
                                            i39 = i61;
                                            iZzS = i24;
                                            zziabVar6 = zziabVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i3 = i3;
                                            i10 = i24;
                                            i12 = iZzk;
                                            i6 = i61;
                                            unsafe = unsafe6;
                                            i7 = 3;
                                            zzidfVar = zzidfVar2;
                                            zziabVar2 = zziabVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        str = "Failed to parse the message.";
                                        i23 = i2;
                                        unsafe6 = unsafe12;
                                        if (i43 != 2) {
                                            if (i43 == 0) {
                                                int i97 = zziac.zza;
                                                zzicq zzicqVar5 = (zzicq) zzicdVar;
                                                iZzl = zziac.zzc(bArr, iZzb, zziabVar4);
                                                zzicqVar5.zzd(zziaq.zzL(zziabVar4.zzb));
                                                while (iZzl < i23) {
                                                    int iZza15 = zziac.zza(bArr, iZzl, zziabVar4);
                                                    if (i61 == zziabVar4.zza) {
                                                        iZzl = zziac.zzc(bArr, iZza15, zziabVar4);
                                                        zzicqVar5.zzd(zziaq.zzL(zziabVar4.zzb));
                                                    }
                                                }
                                            }
                                            i24 = iZzS;
                                            i25 = iZzb;
                                            iZzk = i25;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        } else {
                                            int i98 = zziac.zza;
                                            zzicq zzicqVar6 = (zzicq) zzicdVar;
                                            iZzl = zziac.zza(bArr, iZzb, zziabVar4);
                                            int i99 = zziabVar4.zza + iZzl;
                                            while (iZzl < i99) {
                                                iZzl = zziac.zzc(bArr, iZzl, zziabVar4);
                                                zzicqVar6.zzd(zziaq.zzL(zziabVar4.zzb));
                                            }
                                            if (iZzl != i99) {
                                                throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i24 = iZzS;
                                        i25 = iZzb;
                                        iZzk = iZzl;
                                        if (iZzk != i25) {
                                            i3 = i3;
                                            i2 = i23;
                                            i37 = i11;
                                            i40 = i8;
                                            i36 = -1;
                                            i35 = 3;
                                            obj5 = obj;
                                            i39 = i61;
                                            iZzS = i24;
                                            zziabVar6 = zziabVar4;
                                            unsafe8 = unsafe6;
                                        } else {
                                            i3 = i3;
                                            i10 = i24;
                                            i12 = iZzk;
                                            i6 = i61;
                                            unsafe = unsafe6;
                                            i7 = 3;
                                            zzidfVar = zzidfVar2;
                                            zziabVar2 = zziabVar4;
                                            obj2 = obj;
                                        }
                                        break;
                                    default:
                                        if (i43 == 3) {
                                            int i100 = ((i61 == true ? 1 : 0) & (-8)) | 4;
                                            zzidu zziduVarZzq2 = zzidfVar2.zzq(iZzS);
                                            str = "Failed to parse the message.";
                                            unsafe6 = unsafe12;
                                            iZzl = zziac.zzi(zziduVarZzq2, bArr, iZzb, i2, i100, zziabVar);
                                            zzicdVar.add(zziabVar4.zzc);
                                            for (int i101 = i2; iZzl < i101; i101 = i101) {
                                                int iZza16 = zziac.zza(bArr, iZzl, zziabVar4);
                                                if (i61 != zziabVar4.zza) {
                                                    i23 = i101;
                                                    i24 = iZzS;
                                                    i25 = iZzb;
                                                    iZzk = iZzl;
                                                    if (iZzk != i25) {
                                                        i3 = i3;
                                                        i2 = i23;
                                                        i37 = i11;
                                                        i40 = i8;
                                                        i36 = -1;
                                                        i35 = 3;
                                                        obj5 = obj;
                                                        i39 = i61;
                                                        iZzS = i24;
                                                        zziabVar6 = zziabVar4;
                                                        unsafe8 = unsafe6;
                                                    } else {
                                                        i3 = i3;
                                                        i10 = i24;
                                                        i12 = iZzk;
                                                        i6 = i61;
                                                        unsafe = unsafe6;
                                                        i7 = 3;
                                                        zzidfVar = zzidfVar2;
                                                        zziabVar2 = zziabVar4;
                                                        obj2 = obj;
                                                    }
                                                } else {
                                                    iZzl = zziac.zzi(zziduVarZzq2, bArr, iZza16, i2, i100, zziabVar);
                                                    zzicdVar.add(zziabVar4.zzc);
                                                }
                                                break;
                                            }
                                            i23 = i101;
                                            i24 = iZzS;
                                            i25 = iZzb;
                                            iZzk = iZzl;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        } else {
                                            str = "Failed to parse the message.";
                                            i23 = i2;
                                            unsafe6 = unsafe12;
                                            i24 = iZzS;
                                            i25 = iZzb;
                                            iZzk = i25;
                                            if (iZzk != i25) {
                                                i3 = i3;
                                                i2 = i23;
                                                i37 = i11;
                                                i40 = i8;
                                                i36 = -1;
                                                i35 = 3;
                                                obj5 = obj;
                                                i39 = i61;
                                                iZzS = i24;
                                                zziabVar6 = zziabVar4;
                                                unsafe8 = unsafe6;
                                            } else {
                                                i3 = i3;
                                                i10 = i24;
                                                i12 = iZzk;
                                                i6 = i61;
                                                unsafe = unsafe6;
                                                i7 = 3;
                                                zzidfVar = zzidfVar2;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                            }
                                        }
                                        break;
                                }
                            } else {
                                str = "Failed to parse the message.";
                                unsafe5 = unsafe12;
                                int i102 = iZzS;
                                boolean z5 = i61 == true ? 1 : 0;
                                i21 = iZzb;
                                if (iZzC != 50) {
                                    unsafe = unsafe5;
                                    long j3 = iArr[i102 + 2] & 1048575;
                                    switch (iZzC) {
                                        case 51:
                                            str = str;
                                            i10 = i102;
                                            i30 = i21;
                                            zziabVar2 = zziabVar4;
                                            i11 = i11;
                                            i7 = 3;
                                            zzidfVar = this;
                                            i39 = z5 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i43 == 1) {
                                                i31 = i30 + 8;
                                                unsafe.putObject(obj2, j, Double.valueOf(Double.longBitsToDouble(zziac.zze(bArr, i30))));
                                                unsafe.putInt(obj2, j3, i11);
                                                iZzk = i31;
                                            } else {
                                                iZzk = i30;
                                            }
                                            if (iZzk != i30) {
                                                str = str;
                                                i3 = i3;
                                                i12 = iZzk;
                                                i6 = i39 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i3 = i3;
                                                zziabVar6 = zziabVar2;
                                                zzidfVar2 = zzidfVar;
                                            }
                                            obj5 = obj2;
                                            i36 = i9;
                                            i35 = i7;
                                            iZzS = i10;
                                            unsafe8 = unsafe;
                                            i37 = i11;
                                            i40 = i8;
                                            break;
                                        case 52:
                                            str = str;
                                            i10 = i102;
                                            i30 = i21;
                                            zziabVar2 = zziabVar4;
                                            i11 = i11;
                                            i7 = 3;
                                            zzidfVar = this;
                                            i39 = z5 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i43 == 5) {
                                                i31 = i30 + 4;
                                                unsafe.putObject(obj2, j, Float.valueOf(Float.intBitsToFloat(zziac.zzd(bArr, i30))));
                                                unsafe.putInt(obj2, j3, i11);
                                                iZzk = i31;
                                            } else {
                                                iZzk = i30;
                                            }
                                            if (iZzk != i30) {
                                                str = str;
                                                i3 = i3;
                                                i12 = iZzk;
                                                i6 = i39 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i3 = i3;
                                                zziabVar6 = zziabVar2;
                                                zzidfVar2 = zzidfVar;
                                            }
                                            obj5 = obj2;
                                            i36 = i9;
                                            i35 = i7;
                                            iZzS = i10;
                                            unsafe8 = unsafe;
                                            i37 = i11;
                                            i40 = i8;
                                            break;
                                        case 53:
                                        case 54:
                                            str = str;
                                            i10 = i102;
                                            i30 = i21;
                                            zziabVar2 = zziabVar4;
                                            i11 = i11;
                                            i7 = 3;
                                            zzidfVar = this;
                                            i39 = z5 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i43 == 0) {
                                                iZzc2 = zziac.zzc(bArr, i30, zziabVar2);
                                                unsafe.putObject(obj2, j, Long.valueOf(zziabVar2.zzb));
                                                unsafe.putInt(obj2, j3, i11);
                                                iZzk = iZzc2;
                                            } else {
                                                iZzk = i30;
                                            }
                                            if (iZzk != i30) {
                                                str = str;
                                                i3 = i3;
                                                i12 = iZzk;
                                                i6 = i39 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i3 = i3;
                                                zziabVar6 = zziabVar2;
                                                zzidfVar2 = zzidfVar;
                                            }
                                            obj5 = obj2;
                                            i36 = i9;
                                            i35 = i7;
                                            iZzS = i10;
                                            unsafe8 = unsafe;
                                            i37 = i11;
                                            i40 = i8;
                                            break;
                                        case 55:
                                        case 62:
                                            str = str;
                                            i10 = i102;
                                            i30 = i21;
                                            zziabVar2 = zziabVar4;
                                            i11 = i11;
                                            i7 = 3;
                                            zzidfVar = this;
                                            i39 = z5 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i43 == 0) {
                                                iZzc2 = zziac.zza(bArr, i30, zziabVar2);
                                                unsafe.putObject(obj2, j, Integer.valueOf(zziabVar2.zza));
                                                unsafe.putInt(obj2, j3, i11);
                                                iZzk = iZzc2;
                                            } else {
                                                iZzk = i30;
                                            }
                                            if (iZzk != i30) {
                                                str = str;
                                                i3 = i3;
                                                i12 = iZzk;
                                                i6 = i39 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i3 = i3;
                                                zziabVar6 = zziabVar2;
                                                zzidfVar2 = zzidfVar;
                                            }
                                            obj5 = obj2;
                                            i36 = i9;
                                            i35 = i7;
                                            iZzS = i10;
                                            unsafe8 = unsafe;
                                            i37 = i11;
                                            i40 = i8;
                                            break;
                                        case 56:
                                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                            str = str;
                                            i10 = i102;
                                            i30 = i21;
                                            zziabVar2 = zziabVar4;
                                            i11 = i11;
                                            i7 = 3;
                                            zzidfVar = this;
                                            i39 = z5 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i43 == 1) {
                                                i31 = i30 + 8;
                                                unsafe.putObject(obj2, j, Long.valueOf(zziac.zze(bArr, i30)));
                                                unsafe.putInt(obj2, j3, i11);
                                                iZzk = i31;
                                            } else {
                                                iZzk = i30;
                                            }
                                            if (iZzk != i30) {
                                                str = str;
                                                i3 = i3;
                                                i12 = iZzk;
                                                i6 = i39 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i3 = i3;
                                                zziabVar6 = zziabVar2;
                                                zzidfVar2 = zzidfVar;
                                            }
                                            obj5 = obj2;
                                            i36 = i9;
                                            i35 = i7;
                                            iZzS = i10;
                                            unsafe8 = unsafe;
                                            i37 = i11;
                                            i40 = i8;
                                            break;
                                        case 57:
                                        case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                                            str = str;
                                            i10 = i102;
                                            i30 = i21;
                                            zziabVar2 = zziabVar4;
                                            i11 = i11;
                                            i7 = 3;
                                            zzidfVar = this;
                                            i39 = z5 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i43 == 5) {
                                                i31 = i30 + 4;
                                                unsafe.putObject(obj2, j, Integer.valueOf(zziac.zzd(bArr, i30)));
                                                unsafe.putInt(obj2, j3, i11);
                                                iZzk = i31;
                                            } else {
                                                iZzk = i30;
                                            }
                                            if (iZzk != i30) {
                                                str = str;
                                                i3 = i3;
                                                i12 = iZzk;
                                                i6 = i39 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i3 = i3;
                                                zziabVar6 = zziabVar2;
                                                zzidfVar2 = zzidfVar;
                                            }
                                            obj5 = obj2;
                                            i36 = i9;
                                            i35 = i7;
                                            iZzS = i10;
                                            unsafe8 = unsafe;
                                            i37 = i11;
                                            i40 = i8;
                                            break;
                                        case 58:
                                            str = str;
                                            i10 = i102;
                                            i30 = i21;
                                            zziabVar2 = zziabVar4;
                                            i11 = i11;
                                            i7 = 3;
                                            zzidfVar = this;
                                            i39 = z5 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i43 == 0) {
                                                iZzc2 = zziac.zzc(bArr, i30, zziabVar2);
                                                unsafe.putObject(obj2, j, Boolean.valueOf(zziabVar2.zzb != 0));
                                                unsafe.putInt(obj2, j3, i11);
                                                iZzk = iZzc2;
                                            } else {
                                                iZzk = i30;
                                            }
                                            if (iZzk != i30) {
                                                str = str;
                                                i3 = i3;
                                                i12 = iZzk;
                                                i6 = i39 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i3 = i3;
                                                zziabVar6 = zziabVar2;
                                                zzidfVar2 = zzidfVar;
                                            }
                                            obj5 = obj2;
                                            i36 = i9;
                                            i35 = i7;
                                            iZzS = i10;
                                            unsafe8 = unsafe;
                                            i37 = i11;
                                            i40 = i8;
                                            break;
                                        case 59:
                                            str = str;
                                            i10 = i102;
                                            i30 = i21;
                                            zziabVar2 = zziabVar4;
                                            i11 = i11;
                                            i7 = 3;
                                            zzidfVar = this;
                                            i39 = z5 ? 1 : 0;
                                            obj2 = obj;
                                            unsafe = unsafe;
                                            if (i43 == 2) {
                                                iZza2 = zziac.zza(bArr, i30, zziabVar2);
                                                int i103 = zziabVar2.zza;
                                                if (i103 == 0) {
                                                    unsafe.putObject(obj2, j, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                                } else {
                                                    int i104 = iZza2 + i103;
                                                    if ((i44 & 536870912) != 0 && !zzier.zzb(bArr, iZza2, i104)) {
                                                        throw new zzicg("Protocol message had invalid UTF-8.");
                                                    }
                                                    unsafe.putObject(obj2, j, new String(bArr, iZza2, i103, zzice.zza));
                                                    iZza2 = i104;
                                                }
                                                unsafe.putInt(obj2, j3, i11);
                                                iZzk = iZza2;
                                                if (iZzk != i30) {
                                                    str = str;
                                                    i3 = i3;
                                                    i12 = iZzk;
                                                    i6 = i39 == true ? 1 : 0;
                                                } else {
                                                    str = str;
                                                    i3 = i3;
                                                    zziabVar6 = zziabVar2;
                                                    zzidfVar2 = zzidfVar;
                                                }
                                                obj5 = obj2;
                                                i36 = i9;
                                                i35 = i7;
                                                iZzS = i10;
                                                unsafe8 = unsafe;
                                                i37 = i11;
                                                i40 = i8;
                                            }
                                            i10 = i10;
                                            iZzk = i30;
                                            if (iZzk != i30) {
                                                str = str;
                                                i3 = i3;
                                                i12 = iZzk;
                                                i6 = i39 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i3 = i3;
                                                zziabVar6 = zziabVar2;
                                                zzidfVar2 = zzidfVar;
                                            }
                                            obj5 = obj2;
                                            i36 = i9;
                                            i35 = i7;
                                            iZzS = i10;
                                            unsafe8 = unsafe;
                                            i37 = i11;
                                            i40 = i8;
                                            break;
                                        case 60:
                                            str = str;
                                            i10 = i102;
                                            i30 = i21;
                                            i11 = i11;
                                            i7 = 3;
                                            zzidfVar = this;
                                            if (i43 == 2) {
                                                Object objZzv = zzidfVar.zzv(obj, i11, i10);
                                                zzidu zziduVarZzq3 = zzidfVar.zzq(i10);
                                                zziabVar2 = zziabVar4;
                                                i39 = z5 ? 1 : 0;
                                                obj2 = obj;
                                                unsafe = unsafe;
                                                int iZzj2 = zziac.zzj(objZzv, zziduVarZzq3, bArr, i30, i2, zziabVar);
                                                zzidfVar.zzw(obj2, i11, i10, objZzv);
                                                iZzk = iZzj2;
                                                i10 = i10;
                                            } else {
                                                unsafe = unsafe;
                                                i39 = z5 ? 1 : 0;
                                                zziabVar2 = zziabVar4;
                                                obj2 = obj;
                                                i10 = i10;
                                                iZzk = i30;
                                            }
                                            if (iZzk != i30) {
                                                str = str;
                                                i3 = i3;
                                                i12 = iZzk;
                                                i6 = i39 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i3 = i3;
                                                zziabVar6 = zziabVar2;
                                                zzidfVar2 = zzidfVar;
                                            }
                                            obj5 = obj2;
                                            i36 = i9;
                                            i35 = i7;
                                            iZzS = i10;
                                            unsafe8 = unsafe;
                                            i37 = i11;
                                            i40 = i8;
                                            break;
                                        case 61:
                                            str = str;
                                            i32 = i102;
                                            i30 = i21;
                                            zziabVar5 = zziabVar4;
                                            i11 = i11;
                                            i7 = 3;
                                            zzidfVar = this;
                                            i33 = z5 ? 1 : 0;
                                            if (i43 == 2) {
                                                iZzg2 = zziac.zzg(bArr, i30, zziabVar5);
                                                unsafe.putObject(obj, j, zziabVar5.zzc);
                                                unsafe.putInt(obj, j3, i11);
                                                zziabVar2 = zziabVar5;
                                                unsafe = unsafe;
                                                iZzk = iZzg2;
                                                i10 = i32;
                                                i39 = i33;
                                                obj2 = obj;
                                                if (iZzk != i30) {
                                                    str = str;
                                                    i3 = i3;
                                                    i12 = iZzk;
                                                    i6 = i39 == true ? 1 : 0;
                                                } else {
                                                    str = str;
                                                    i3 = i3;
                                                    zziabVar6 = zziabVar2;
                                                    zzidfVar2 = zzidfVar;
                                                }
                                                obj5 = obj2;
                                                i36 = i9;
                                                i35 = i7;
                                                iZzS = i10;
                                                unsafe8 = unsafe;
                                                i37 = i11;
                                                i40 = i8;
                                            } else {
                                                zziabVar2 = zziabVar5;
                                                i10 = i32;
                                                i39 = i33 == true ? 1 : 0;
                                                obj2 = obj;
                                                iZzk = i30;
                                                if (iZzk != i30) {
                                                    str = str;
                                                    i3 = i3;
                                                    i12 = iZzk;
                                                    i6 = i39 == true ? 1 : 0;
                                                } else {
                                                    str = str;
                                                    i3 = i3;
                                                    zziabVar6 = zziabVar2;
                                                    zzidfVar2 = zzidfVar;
                                                }
                                                obj5 = obj2;
                                                i36 = i9;
                                                i35 = i7;
                                                iZzS = i10;
                                                unsafe8 = unsafe;
                                                i37 = i11;
                                                i40 = i8;
                                            }
                                            break;
                                        case 63:
                                            str = str;
                                            i10 = i102;
                                            i30 = i21;
                                            zziabVar5 = zziabVar4;
                                            i11 = i11;
                                            i7 = 3;
                                            zzidfVar = this;
                                            i39 = z5 ? 1 : 0;
                                            if (i43 == 0) {
                                                iZzg2 = zziac.zza(bArr, i30, zziabVar5);
                                                int i105 = zziabVar5.zza;
                                                i32 = i10;
                                                zzibx zzibxVarZzs2 = zzidfVar.zzs(i32);
                                                if (zzibxVarZzs2 == null || zzibxVarZzs2.zza(i105)) {
                                                    i33 = i39 == true ? 1 : 0;
                                                    unsafe.putObject(obj, j, Integer.valueOf(i105));
                                                    unsafe.putInt(obj, j3, i11);
                                                } else {
                                                    zzieg zziegVarZzh = zzh(obj);
                                                    Long lValueOf = Long.valueOf(i105);
                                                    i33 = i39 == true ? 1 : 0;
                                                    zziegVarZzh.zzk(i33 == true ? 1 : 0, lValueOf);
                                                }
                                                zziabVar2 = zziabVar5;
                                                unsafe = unsafe;
                                                iZzk = iZzg2;
                                                i10 = i32;
                                                i39 = i33;
                                                obj2 = obj;
                                                if (iZzk != i30) {
                                                    str = str;
                                                    i3 = i3;
                                                    i12 = iZzk;
                                                    i6 = i39 == true ? 1 : 0;
                                                } else {
                                                    str = str;
                                                    i3 = i3;
                                                    zziabVar6 = zziabVar2;
                                                    zzidfVar2 = zzidfVar;
                                                }
                                                obj5 = obj2;
                                                i36 = i9;
                                                i35 = i7;
                                                iZzS = i10;
                                                unsafe8 = unsafe;
                                                i37 = i11;
                                                i40 = i8;
                                            }
                                            zziabVar2 = zziabVar5;
                                            obj2 = obj;
                                            iZzk = i30;
                                            if (iZzk != i30) {
                                                str = str;
                                                i3 = i3;
                                                i12 = iZzk;
                                                i6 = i39 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i3 = i3;
                                                zziabVar6 = zziabVar2;
                                                zzidfVar2 = zzidfVar;
                                            }
                                            obj5 = obj2;
                                            i36 = i9;
                                            i35 = i7;
                                            iZzS = i10;
                                            unsafe8 = unsafe;
                                            i37 = i11;
                                            i40 = i8;
                                            break;
                                        case 66:
                                            str = str;
                                            i10 = i102;
                                            i30 = i21;
                                            zziabVar5 = zziabVar4;
                                            i11 = i11;
                                            i7 = 3;
                                            zzidfVar = this;
                                            i39 = z5 ? 1 : 0;
                                            if (i43 == 0) {
                                                iZza2 = zziac.zza(bArr, i30, zziabVar5);
                                                unsafe.putObject(obj, j, Integer.valueOf(zziaq.zzK(zziabVar5.zza)));
                                                unsafe.putInt(obj, j3, i11);
                                                zziabVar2 = zziabVar5;
                                                unsafe = unsafe;
                                                obj2 = obj;
                                                iZzk = iZza2;
                                                if (iZzk != i30) {
                                                    str = str;
                                                    i3 = i3;
                                                    i12 = iZzk;
                                                    i6 = i39 == true ? 1 : 0;
                                                } else {
                                                    str = str;
                                                    i3 = i3;
                                                    zziabVar6 = zziabVar2;
                                                    zzidfVar2 = zzidfVar;
                                                }
                                                obj5 = obj2;
                                                i36 = i9;
                                                i35 = i7;
                                                iZzS = i10;
                                                unsafe8 = unsafe;
                                                i37 = i11;
                                                i40 = i8;
                                            }
                                            zziabVar2 = zziabVar5;
                                            obj2 = obj;
                                            iZzk = i30;
                                            if (iZzk != i30) {
                                                str = str;
                                                i3 = i3;
                                                i12 = iZzk;
                                                i6 = i39 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i3 = i3;
                                                zziabVar6 = zziabVar2;
                                                zzidfVar2 = zzidfVar;
                                            }
                                            obj5 = obj2;
                                            i36 = i9;
                                            i35 = i7;
                                            iZzS = i10;
                                            unsafe8 = unsafe;
                                            i37 = i11;
                                            i40 = i8;
                                            break;
                                        case 67:
                                            str = str;
                                            zziabVar5 = zziabVar4;
                                            i11 = i11;
                                            i7 = 3;
                                            zzidfVar = this;
                                            if (i43 == 0) {
                                                i30 = i21;
                                                iZza2 = zziac.zzc(bArr, i30, zziabVar5);
                                                i10 = i102;
                                                i39 = z5 ? 1 : 0;
                                                unsafe.putObject(obj, j, Long.valueOf(zziaq.zzL(zziabVar5.zzb)));
                                                unsafe.putInt(obj, j3, i11);
                                                zziabVar2 = zziabVar5;
                                                unsafe = unsafe;
                                                obj2 = obj;
                                                iZzk = iZza2;
                                                if (iZzk != i30) {
                                                    str = str;
                                                    i3 = i3;
                                                    i12 = iZzk;
                                                    i6 = i39 == true ? 1 : 0;
                                                } else {
                                                    str = str;
                                                    i3 = i3;
                                                    zziabVar6 = zziabVar2;
                                                    zzidfVar2 = zzidfVar;
                                                }
                                                obj5 = obj2;
                                                i36 = i9;
                                                i35 = i7;
                                                iZzS = i10;
                                                unsafe8 = unsafe;
                                                i37 = i11;
                                                i40 = i8;
                                            } else {
                                                i30 = i21;
                                                unsafe = unsafe;
                                                obj2 = obj;
                                                i10 = i102;
                                                i39 = z5 ? 1 : 0;
                                                zziabVar2 = zziabVar5;
                                                iZzk = i30;
                                                if (iZzk != i30) {
                                                    str = str;
                                                    i3 = i3;
                                                    i12 = iZzk;
                                                    i6 = i39 == true ? 1 : 0;
                                                } else {
                                                    str = str;
                                                    i3 = i3;
                                                    zziabVar6 = zziabVar2;
                                                    zzidfVar2 = zzidfVar;
                                                }
                                                obj5 = obj2;
                                                i36 = i9;
                                                i35 = i7;
                                                iZzS = i10;
                                                unsafe8 = unsafe;
                                                i37 = i11;
                                                i40 = i8;
                                            }
                                            break;
                                        case 68:
                                            if (i43 == 3) {
                                                int i106 = ((z5 ? 1 : 0) & (-8)) | 4;
                                                Object objZzv2 = zzv(obj, i11, i102);
                                                i7 = 3;
                                                iZzk = zziac.zzk(objZzv2, zzq(i102), bArr, i21, i2, i106, zziabVar);
                                                zzw(obj, i11, i102, objZzv2);
                                                i30 = i21;
                                                unsafe = unsafe;
                                                obj2 = obj;
                                                zzidfVar = this;
                                                i11 = i11;
                                                i10 = i102;
                                                i39 = z5 ? 1 : 0;
                                                zziabVar2 = zziabVar4;
                                            } else {
                                                i7 = 3;
                                                str = str;
                                                unsafe = unsafe;
                                                i10 = i102;
                                                i30 = i21;
                                                zziabVar2 = zziabVar4;
                                                i11 = i11;
                                                zzidfVar = this;
                                                obj2 = obj;
                                                i39 = z5 ? 1 : 0;
                                                iZzk = i30;
                                            }
                                            if (iZzk != i30) {
                                                str = str;
                                                i3 = i3;
                                                i12 = iZzk;
                                                i6 = i39 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i3 = i3;
                                                zziabVar6 = zziabVar2;
                                                zzidfVar2 = zzidfVar;
                                            }
                                            obj5 = obj2;
                                            i36 = i9;
                                            i35 = i7;
                                            iZzS = i10;
                                            unsafe8 = unsafe;
                                            i37 = i11;
                                            i40 = i8;
                                            break;
                                        default:
                                            str = str;
                                            i10 = i102;
                                            i30 = i21;
                                            zziabVar2 = zziabVar4;
                                            i11 = i11;
                                            i7 = 3;
                                            zzidfVar = this;
                                            i39 = z5 ? 1 : 0;
                                            obj2 = obj;
                                            iZzk = i30;
                                            if (iZzk != i30) {
                                                str = str;
                                                i3 = i3;
                                                i12 = iZzk;
                                                i6 = i39 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                i3 = i3;
                                                zziabVar6 = zziabVar2;
                                                zzidfVar2 = zzidfVar;
                                            }
                                            obj5 = obj2;
                                            i36 = i9;
                                            i35 = i7;
                                            iZzS = i10;
                                            unsafe8 = unsafe;
                                            i37 = i11;
                                            i40 = i8;
                                            break;
                                    }
                                } else if (i43 == 2) {
                                    Object objZzr = zzidfVar2.zzr(i102);
                                    Unsafe unsafe13 = unsafe5;
                                    Object object = unsafe13.getObject(obj, j);
                                    if (zzicx.zza(object)) {
                                        zzicw zzicwVarZzc = zzicw.zza().zzc();
                                        zzicx.zzb(zzicwVarZzc, object);
                                        unsafe13.putObject(obj, j, zzicwVarZzc);
                                        object = zzicwVarZzc;
                                    }
                                    zzicu zzicuVarZze = ((zzicv) objZzr).zze();
                                    zzicw zzicwVar2 = (zzicw) object;
                                    int iZza17 = zziac.zza(bArr, i21, zziabVar4);
                                    int i107 = zziabVar4.zza;
                                    if (i107 < 0 || i107 > i2 - iZza17) {
                                        throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                    }
                                    int i108 = iZza17 + i107;
                                    Object obj6 = zzicuVarZze.zzb;
                                    Object obj7 = zzicuVarZze.zzd;
                                    Object obj8 = obj7;
                                    while (iZza17 < i108) {
                                        Object obj9 = obj6;
                                        int iZzb2 = iZza17 + 1;
                                        int i109 = bArr[iZza17];
                                        if (i109 < 0) {
                                            z2 = z5;
                                            iZzb2 = zziac.zzb(i109, bArr, iZzb2, zziabVar4);
                                            i109 = zziabVar4.zza;
                                        } else {
                                            z2 = z5;
                                        }
                                        int i110 = i109 >>> 3;
                                        int i111 = i109 & 7;
                                        zzicw zzicwVar3 = zzicwVar2;
                                        if (i110 == 1) {
                                            obj4 = obj7;
                                            boolean z6 = z2;
                                            unsafe7 = unsafe13;
                                            i34 = i102;
                                            zzies zziesVar = zzicuVarZze.zza;
                                            if (i111 == zziesVar.zzb()) {
                                                iZza17 = zzT(bArr, iZzb2, i2, zziesVar, null, zziabVar);
                                                obj6 = zziabVar4.zzc;
                                                z3 = z6 ? 1 : 0;
                                                zzicwVar2 = zzicwVar3;
                                            } else {
                                                zzicwVar = zzicwVar3;
                                                z4 = z6;
                                            }
                                            i102 = i34;
                                            obj7 = obj4;
                                            unsafe13 = unsafe7;
                                            z2 = z3;
                                        } else if (i110 != 2) {
                                            obj4 = obj7;
                                            z4 = z2;
                                            unsafe7 = unsafe13;
                                            i34 = i102;
                                            zzicwVar = zzicwVar3;
                                        } else {
                                            zzies zziesVar2 = zzicuVarZze.zzc;
                                            if (i111 == zziesVar2.zzb()) {
                                                iZza17 = zzT(bArr, iZzb2, i2, zziesVar2, obj7.getClass(), zziabVar);
                                                Object obj10 = zziabVar4.zzc;
                                                z3 = z2 ? 1 : 0;
                                                zzicwVar2 = zzicwVar3;
                                                i102 = i102;
                                                obj7 = obj7;
                                                unsafe13 = unsafe13;
                                                obj8 = obj10;
                                                obj6 = obj9;
                                            } else {
                                                obj4 = obj7;
                                                z4 = z2;
                                                unsafe7 = unsafe13;
                                                i34 = i102;
                                                zzicwVar = zzicwVar3;
                                            }
                                            z2 = z3;
                                        }
                                        iZza17 = zziac.zzp(i109, bArr, iZzb2, i2, zziabVar4);
                                        z3 = z4;
                                        zzicwVar2 = zzicwVar;
                                        obj6 = obj9;
                                        i102 = i34;
                                        obj7 = obj4;
                                        unsafe13 = unsafe7;
                                        z2 = z3;
                                    }
                                    z2 = z5;
                                    Object obj11 = obj6;
                                    boolean z7 = z2;
                                    unsafe5 = unsafe13;
                                    iZzS = i102;
                                    zzicw zzicwVar4 = zzicwVar2;
                                    if (iZza17 != i108) {
                                        throw new zzicg(str);
                                    }
                                    zzicwVar4.put(obj11, obj8);
                                    if (i108 != i21) {
                                        zzidfVar2 = this;
                                        i3 = i3;
                                        i2 = i2;
                                        i35 = 3;
                                        iZzk = i108;
                                        zziabVar6 = zziabVar4;
                                        i37 = i11;
                                        i40 = i8;
                                        i36 = -1;
                                        unsafe8 = unsafe5;
                                        obj5 = obj;
                                        i39 = z7 ? 1 : 0;
                                    } else {
                                        i6 = z7 ? 1 : 0;
                                        i7 = 3;
                                        i10 = iZzS;
                                        i12 = i108;
                                        zziabVar2 = zziabVar4;
                                        unsafe = unsafe5;
                                        zzidfVar = this;
                                        obj2 = obj;
                                    }
                                } else {
                                    iZzS = i102;
                                    i22 = z5 ? 1 : 0;
                                    str2 = str;
                                    i6 = i22;
                                    str = str2;
                                    i7 = 3;
                                    i10 = iZzS;
                                    i12 = i21;
                                    zziabVar2 = zziabVar4;
                                    unsafe = unsafe5;
                                    zzidfVar = this;
                                    obj2 = obj;
                                }
                            }
                        } else if (i43 == 2) {
                            zzicd zzicdVarZzh2 = (zzicd) unsafe12.getObject(obj5, j);
                            if (!zzicdVarZzh2.zza()) {
                                int size2 = zzicdVarZzh2.size();
                                zzicdVarZzh2 = zzicdVarZzh2.zzh(size2 == 0 ? 10 : size2 + size2);
                                unsafe12.putObject(obj5, j, zzicdVarZzh2);
                            }
                            iZzk = zziac.zzn(zzidfVar2.zzq(iZzS), i39 == true ? 1 : 0, bArr, iZzb, i2, zzicdVarZzh2, zziabVar);
                            i2 = i2;
                            iZzS = iZzS;
                            unsafe8 = unsafe12;
                            zziabVar6 = zziabVar7;
                            i37 = i11;
                            i40 = i8;
                            i36 = -1;
                            i35 = 3;
                            i39 = i39 == true ? 1 : 0;
                            i3 = i3;
                        } else {
                            str2 = "Failed to parse the message.";
                            unsafe5 = unsafe12;
                            i21 = iZzb;
                            i22 = i39 == true ? 1 : 0;
                            zziabVar4 = zziabVar7;
                            i6 = i22;
                            str = str2;
                            i7 = 3;
                            i10 = iZzS;
                            i12 = i21;
                            zziabVar2 = zziabVar4;
                            unsafe = unsafe5;
                            zzidfVar = this;
                            obj2 = obj;
                        }
                    }
                } else {
                    i7 = i35;
                    str = "Failed to parse the message.";
                    zzidfVar = zzidfVar2;
                    i8 = i40;
                    i9 = i36;
                    unsafe = unsafe8;
                    i10 = 0;
                    i11 = i42;
                    zziabVar2 = zziabVar6;
                    obj2 = obj5;
                    i12 = iZzb;
                    i3 = i3;
                    i6 = i41;
                }
                if (i6 != i3 || i3 == 0) {
                    if (zzidfVar.zzh) {
                        zzibb zzibbVar = zziabVar2.zzd;
                        int i112 = zzibb.zzb;
                        int i113 = zziaa.zza;
                        if (zzibbVar != zzibb.zza) {
                            zzidc zzidcVar = zzidfVar.zzg;
                            int i114 = zziac.zza;
                            if (zzibbVar.zzc(zzidcVar, i11) != null) {
                                throw null;
                            }
                            iZzo = zziac.zzo(i6 == true ? 1 : 0 ? 1 : 0, bArr, i12, i2, zzh(obj), zziabVar);
                        } else {
                            iZzo = zziac.zzo(i6 == true ? 1 : 0 ? 1 : 0, bArr, i12, i2, zzh(obj), zziabVar);
                        }
                    } else {
                        iZzo = zziac.zzo(i6 == true ? 1 : 0 ? 1 : 0, bArr, i12, i2, zzh(obj), zziabVar);
                    }
                    iZzk = iZzo;
                    zziabVar6 = zziabVar2;
                    i3 = i3;
                    zzidfVar2 = zzidfVar;
                    i39 = i6 == true ? 1 : 0;
                    obj5 = obj2;
                    i36 = i9;
                    i35 = i7;
                    iZzS = i10;
                    unsafe8 = unsafe;
                    i37 = i11;
                    i40 = i8;
                } else {
                    iZzk = i12;
                    i5 = i38;
                    i40 = i8;
                    i4 = 1048575;
                }
            } else {
                str = "Failed to parse the message.";
                zzidfVar = zzidfVar2;
                unsafe = unsafe8;
                i4 = 1048575;
                obj2 = obj5;
                i3 = i3;
                i5 = i38;
                i6 = i39;
            }
        }
        if (i40 != i4) {
            unsafe.putInt(obj2, i40, i5);
        }
        zzieg zziegVar = null;
        for (int i115 = zzidfVar.zzk; i115 < zzidfVar.zzl; i115++) {
            zziegVar = (zzieg) zzx(obj, zzidfVar.zzj[i115], zziegVar, zzidfVar.zzm, obj);
        }
        if (zziegVar != null) {
            zzidfVar.zzm.zzi(obj2, zziegVar);
        }
        if (i3 != 0) {
            String str3 = str;
            if (iZzk > i2 || i6 != i3) {
                throw new zzicg(str3);
            }
        } else if (iZzk != i2) {
            throw new zzicg(str);
        }
        return iZzk;
    }

    @Override // com.google.android.gms.internal.ads.zzidu
    public final void zzj(Object obj, byte[] bArr, int i, int i2, zziab zziabVar) throws IOException {
        zzi(obj, bArr, i, i2, 0, zziabVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzidu
    public final void zzk(Object obj) {
        if (zzE(obj)) {
            if (obj instanceof zzibr) {
                zzibr zzibrVar = (zzibr) obj;
                zzibrVar.zzbq();
                zzibrVar.zzbb();
                zzibrVar.zzaY();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzA = zzA(i);
                int i2 = 1048575 & iZzA;
                int iZzC = zzC(iZzA);
                long j = i2;
                if (iZzC != 9) {
                    if (iZzC != 60 && iZzC != 68) {
                        switch (iZzC) {
                            case 17:
                                if (zzN(obj, i)) {
                                    zzq(i).zzk(zzb.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case ConnectionResult.API_DISABLED /* 23 */:
                            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((zzicd) zziem.zzn(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzicw) object).zzd();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzP(obj, iArr[i], i)) {
                        zzq(i).zzk(zzb.getObject(obj, j));
                    }
                } else if (zzN(obj, i)) {
                    zzq(i).zzk(zzb.getObject(obj, j));
                }
            }
            this.zzm.zzj(obj);
            if (this.zzh) {
                this.zzn.zza(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00db  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f1 A[LOOP:2: B:53:0x00e0->B:58:0x00f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x010e A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzidu
    public final boolean zzl(Object obj) {
        int i;
        int i2;
        List list;
        zzidu zziduVarZzq;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i5];
            int i8 = iArr2[i7];
            int iZzA = zzA(i7);
            int i9 = iArr2[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = zzb.getInt(obj, i10);
                }
                i2 = i4;
                i = i10;
            } else {
                i = i6;
                i2 = i4;
            }
            if ((268435456 & iZzA) != 0 && !zzM(obj, i7, i, i2, i11)) {
                return false;
            }
            int iZzC = zzC(iZzA);
            if (iZzC == 9 || iZzC == 17) {
                if (zzM(obj, i7, i, i2, i11) && !zzy(obj, iZzA, zzq(i7))) {
                    return false;
                }
            } else if (iZzC == 27) {
                list = (List) zziem.zzn(obj, iZzA & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zziduVarZzq = zzq(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zziduVarZzq.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzC == 60 || iZzC == 68) {
                if (zzP(obj, i8, i7) && !zzy(obj, iZzA, zzq(i7))) {
                    return false;
                }
            } else if (iZzC == 49) {
                list = (List) zziem.zzn(obj, iZzA & 1048575);
                if (list.isEmpty()) {
                    zziduVarZzq = zzq(i7);
                    while (i3 < list.size()) {
                        if (!zziduVarZzq.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzC != 50) {
                continue;
            } else {
                zzicw zzicwVar = (zzicw) zziem.zzn(obj, iZzA & 1048575);
                if (!zzicwVar.isEmpty() && ((zzicv) zzr(i7)).zze().zzc.zza() == zziet.MESSAGE) {
                    zzidu zziduVarZzb = null;
                    for (Object obj2 : zzicwVar.values()) {
                        if (zziduVarZzb == null) {
                            zziduVarZzb = zzidm.zza().zzb(obj2.getClass());
                        }
                        if (!zziduVarZzb.zzl(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i5++;
            i6 = i;
            i4 = i2;
        }
        return !this.zzh || ((zzibn) obj).zza.zze();
    }
}
