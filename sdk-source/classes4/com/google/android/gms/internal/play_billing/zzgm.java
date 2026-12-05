package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzgm<T> implements zzgt<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzhm.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzgj zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zzhf zzl;
    private final zzet zzm;

    private zzgm(int[] iArr, Object[] objArr, int i, int i2, zzgj zzgjVar, boolean z, int[] iArr2, int i3, int i4, zzgo zzgoVar, zzfw zzfwVar, zzhf zzhfVar, zzet zzetVar, zzge zzgeVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        boolean z2 = false;
        if (zzetVar != null && (zzgjVar instanceof zzfd)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzi = iArr2;
        this.zzj = i3;
        this.zzk = i4;
        this.zzl = zzhfVar;
        this.zzm = zzetVar;
        this.zzg = zzgjVar;
    }

    private static void zzA(Object obj) {
        if (!zzL(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzB(Object obj, Object obj2, int i) {
        if (zzI(obj2, i)) {
            int iZzs = zzs(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzgt zzgtVarZzv = zzv(i);
            if (!zzI(obj, i)) {
                if (zzL(object)) {
                    Object objZze = zzgtVarZzv.zze();
                    zzgtVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzD(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzL(object2)) {
                Object objZze2 = zzgtVarZzv.zze();
                zzgtVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzgtVarZzv.zzg(object2, object);
        }
    }

    private final void zzC(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzM(obj2, i2, i)) {
            int iZzs = zzs(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzs;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2.toString());
            }
            zzgt zzgtVarZzv = zzv(i);
            if (!zzM(obj, i2, i)) {
                if (zzL(object)) {
                    Object objZze = zzgtVarZzv.zze();
                    zzgtVarZzv.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzE(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzL(object2)) {
                Object objZze2 = zzgtVarZzv.zze();
                zzgtVarZzv.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzgtVarZzv.zzg(object2, object);
        }
    }

    private final void zzD(Object obj, int i) {
        int iZzp = zzp(i);
        long j = 1048575 & iZzp;
        if (j == 1048575) {
            return;
        }
        zzhm.zzq(obj, j, (1 << (iZzp >>> 20)) | zzhm.zzc(obj, j));
    }

    private final void zzE(Object obj, int i, int i2) {
        zzhm.zzq(obj, zzp(i2) & 1048575, i);
    }

    private final void zzF(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzs(i) & 1048575, obj2);
        zzD(obj, i);
    }

    private final void zzG(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzs(i2) & 1048575, obj2);
        zzE(obj, i, i2);
    }

    private final boolean zzH(Object obj, Object obj2, int i) {
        return zzI(obj, i) == zzI(obj2, i);
    }

    private final boolean zzI(Object obj, int i) {
        int iZzp = zzp(i);
        long j = iZzp & 1048575;
        if (j != 1048575) {
            return (zzhm.zzc(obj, j) & (1 << (iZzp >>> 20))) != 0;
        }
        int iZzs = zzs(i);
        long j2 = iZzs & 1048575;
        switch (zzr(iZzs)) {
            case 0:
                return Double.doubleToRawLongBits(zzhm.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzhm.zzb(obj, j2)) != 0;
            case 2:
                return zzhm.zzd(obj, j2) != 0;
            case 3:
                return zzhm.zzd(obj, j2) != 0;
            case 4:
                return zzhm.zzc(obj, j2) != 0;
            case 5:
                return zzhm.zzd(obj, j2) != 0;
            case 6:
                return zzhm.zzc(obj, j2) != 0;
            case 7:
                return zzhm.zzw(obj, j2);
            case 8:
                Object objZzf = zzhm.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzeg) {
                    return !zzeg.zza.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzhm.zzf(obj, j2) != null;
            case 10:
                return !zzeg.zza.equals(zzhm.zzf(obj, j2));
            case 11:
                return zzhm.zzc(obj, j2) != 0;
            case 12:
                return zzhm.zzc(obj, j2) != 0;
            case 13:
                return zzhm.zzc(obj, j2) != 0;
            case 14:
                return zzhm.zzd(obj, j2) != 0;
            case 15:
                return zzhm.zzc(obj, j2) != 0;
            case 16:
                return zzhm.zzd(obj, j2) != 0;
            case 17:
                return zzhm.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzJ(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzI(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zzK(Object obj, int i, zzgt zzgtVar) {
        return zzgtVar.zzk(zzhm.zzf(obj, i & 1048575));
    }

    private static boolean zzL(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzfg) {
            return ((zzfg) obj).zzD();
        }
        return true;
    }

    private final boolean zzM(Object obj, int i, int i2) {
        return zzhm.zzc(obj, (long) (zzp(i2) & 1048575)) == i;
    }

    private static boolean zzN(Object obj, long j) {
        return ((Boolean) zzhm.zzf(obj, j)).booleanValue();
    }

    private static final void zzO(int i, Object obj, zzhs zzhsVar) throws IOException {
        if (obj instanceof String) {
            zzhsVar.zzG(i, (String) obj);
        } else {
            zzhsVar.zzd(i, (zzeg) obj);
        }
    }

    public static zzhg zzd(Object obj) {
        zzfg zzfgVar = (zzfg) obj;
        zzhg zzhgVar = zzfgVar.zzc;
        if (zzhgVar != zzhg.zzc()) {
            return zzhgVar;
        }
        zzhg zzhgVarZzf = zzhg.zzf();
        zzfgVar.zzc = zzhgVarZzf;
        return zzhgVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0266  */
    /* JADX WARN: Code duplicated, block: B:126:0x0269  */
    /* JADX WARN: Code duplicated, block: B:129:0x0280  */
    /* JADX WARN: Code duplicated, block: B:131:0x0284  */
    /* JADX WARN: Code duplicated, block: B:170:0x0349  */
    /* JADX WARN: Code duplicated, block: B:185:0x0396  */
    /* JADX WARN: Code duplicated, block: B:188:0x039f  */
    public static zzgm zzl(Class cls, zzgg zzggVar, zzgo zzgoVar, zzfw zzfwVar, zzhf zzhfVar, zzet zzetVar, zzge zzgeVar) {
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
        Field fieldZzz;
        int i22;
        char cCharAt9;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        Object obj;
        Field fieldZzz2;
        int i28;
        Object obj2;
        Field fieldZzz3;
        int i29;
        char cCharAt10;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        int i32;
        char cCharAt13;
        if (!(zzggVar instanceof zzgs)) {
            throw null;
        }
        zzgs zzgsVar = (zzgs) zzggVar;
        String strZzd = zzgsVar.zzd();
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
        Object[] objArrZze = zzgsVar.zze();
        Class<?> cls2 = zzgsVar.zza().getClass();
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
                        if (zzgsVar.zzc() == 1 || i78 != 0) {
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
                        fieldZzz2 = (Field) obj;
                    } else {
                        fieldZzz2 = zzz(cls2, (String) obj);
                        objArrZze[i27] = fieldZzz2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzz2);
                    i28 = i27 + 1;
                    obj2 = objArrZze[i28];
                    int i88 = i78;
                    if (obj2 instanceof Field) {
                        fieldZzz3 = (Field) obj2;
                    } else {
                        fieldZzz3 = zzz(cls2, (String) obj2);
                        objArrZze[i28] = fieldZzz3;
                    }
                    i18 = i4;
                    i19 = i85;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzz3);
                    i20 = 0;
                    strZzd = strZzd;
                    zzgsVar = zzgsVar;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i21 = i88;
                }
                i4 = i26;
                i27 = iCharAt12 + iCharAt12;
                obj = objArrZze[i27];
                if (obj instanceof Field) {
                    fieldZzz2 = (Field) obj;
                } else {
                    fieldZzz2 = zzz(cls2, (String) obj);
                    objArrZze[i27] = fieldZzz2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzz2);
                i28 = i27 + 1;
                obj2 = objArrZze[i28];
                int i89 = i78;
                if (obj2 instanceof Field) {
                    fieldZzz3 = (Field) obj2;
                } else {
                    fieldZzz3 = zzz(cls2, (String) obj2);
                    objArrZze[i28] = fieldZzz3;
                }
                i18 = i4;
                i19 = i85;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzz3);
                i20 = 0;
                strZzd = strZzd;
                zzgsVar = zzgsVar;
                iObjectFieldOffset = iObjectFieldOffset4;
                i21 = i89;
            } else {
                i17 = i2;
                i18 = i4 + 1;
                Field fieldZzz4 = zzz(cls2, (String) objArrZze[i4]);
                if (i76 == 9 || i76 == 17) {
                    int i90 = i67 / 3;
                    objArr[i90 + i90 + 1] = fieldZzz4.getType();
                } else {
                    if (i76 != 27) {
                        if (i76 == 49) {
                            i24 = i4 + 2;
                            i23 = 1;
                        } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                            zzgsVar = zzgsVar;
                            if (zzgsVar.zzc() == 1 || i78 != 0) {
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
                                zzgsVar = zzgsVar;
                            } else {
                                i18 = i92;
                                i64 = i93;
                                i78 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzz4);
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
                                fieldZzz = (Field) obj3;
                            } else {
                                fieldZzz = zzz(cls2, (String) obj3);
                                objArrZze[i99] = fieldZzz;
                            }
                            i20 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzz);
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
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzz4);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzz4);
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
            zzgsVar = zzgsVar;
            i34 = i19;
            i2 = i17;
            c = 55296;
        }
        return new zzgm(iArr3, objArr, i2, i5, zzgsVar.zza(), false, iArr, i3, i62, zzgoVar, zzfwVar, zzhfVar, zzetVar, zzgeVar);
    }

    private static double zzm(Object obj, long j) {
        return ((Double) zzhm.zzf(obj, j)).doubleValue();
    }

    private static float zzn(Object obj, long j) {
        return ((Float) zzhm.zzf(obj, j)).floatValue();
    }

    private static int zzo(Object obj, long j) {
        return ((Integer) zzhm.zzf(obj, j)).intValue();
    }

    private final int zzp(int i) {
        return this.zzc[i + 2];
    }

    private final int zzq(int i, int i2) {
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

    private static int zzr(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzs(int i) {
        return this.zzc[i + 1];
    }

    private static long zzt(Object obj, long j) {
        return ((Long) zzhm.zzf(obj, j)).longValue();
    }

    private final zzfj zzu(int i) {
        int i2 = i / 3;
        return (zzfj) this.zzd[i2 + i2 + 1];
    }

    private final zzgt zzv(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzgt zzgtVar = (zzgt) objArr[i3];
        if (zzgtVar != null) {
            return zzgtVar;
        }
        zzgt zzgtVarZzb = zzgq.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zzgtVarZzb;
        return zzgtVarZzb;
    }

    private final Object zzw(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzx(Object obj, int i) {
        zzgt zzgtVarZzv = zzv(i);
        int iZzs = zzs(i) & 1048575;
        if (!zzI(obj, i)) {
            return zzgtVarZzv.zze();
        }
        Object object = zzb.getObject(obj, iZzs);
        if (zzL(object)) {
            return object;
        }
        Object objZze = zzgtVarZzv.zze();
        if (object != null) {
            zzgtVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzy(Object obj, int i, int i2) {
        zzgt zzgtVarZzv = zzv(i2);
        if (!zzM(obj, i, i2)) {
            return zzgtVarZzv.zze();
        }
        Object object = zzb.getObject(obj, zzs(i2) & 1048575);
        if (zzL(object)) {
            return object;
        }
        Object objZze = zzgtVarZzv.zze();
        if (object != null) {
            zzgtVarZzv.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzz(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x038b  */
    /* JADX WARN: Code duplicated, block: B:181:0x0483  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v115, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v118, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v120, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v137 */
    /* JADX WARN: Type inference failed for: r0v185, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v256, types: [int] */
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
    /* JADX WARN: Type inference failed for: r0v278 */
    /* JADX WARN: Type inference failed for: r0v279 */
    /* JADX WARN: Type inference failed for: r0v280 */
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
    /* JADX WARN: Type inference failed for: r1v158 */
    /* JADX WARN: Type inference failed for: r1v161 */
    /* JADX WARN: Type inference failed for: r1v162 */
    /* JADX WARN: Type inference failed for: r1v163 */
    /* JADX WARN: Type inference failed for: r1v164 */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v166 */
    /* JADX WARN: Type inference failed for: r1v167 */
    /* JADX WARN: Type inference failed for: r1v168 */
    /* JADX WARN: Type inference failed for: r1v76, types: [int] */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r2v31, types: [int] */
    /* JADX WARN: Type inference failed for: r2v36, types: [int] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v41, types: [int] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int] */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54, types: [int] */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31, types: [int] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v38, types: [int] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v45, types: [int] */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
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
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30, types: [int] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v37, types: [int] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final int zza(Object obj) {
        int i;
        ?? r16;
        ?? r5;
        int iZzz;
        int iZzz2;
        int iZzz3;
        int iZzA;
        int iZzz4;
        int iZzz5;
        int iZze;
        int iZzz6;
        ?? Zzh;
        int size;
        int iZzz7;
        int iZzy;
        int iZzy2;
        ?? r3;
        int iZzg;
        int iZzz8;
        ?? Zzz;
        ?? Zzi;
        int iZzf;
        int iZzz9;
        int iZzz10;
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
                int iZza = i4 + ((zzfg) obj).zzc.zza();
                if (!this.zzh) {
                    return iZza;
                }
                zzhb zzhbVar = ((zzfd) obj).zzb.zza;
                int iZzc = zzhbVar.zzc();
                int iZzc2 = 0;
                for (int i6 = 0; i6 < iZzc; i6++) {
                    Map.Entry entryZzg = zzhbVar.zzg(i6);
                    iZzc2 += zzex.zzc((zzew) ((zzgx) entryZzg).zza(), entryZzg.getValue());
                }
                for (Map.Entry entry : zzhbVar.zzd()) {
                    iZzc2 += zzex.zzc((zzew) entry.getKey(), entry.getValue());
                }
                return iZza + iZzc2;
            }
            int iZzs = zzs(i3);
            int iZzr = zzr(iZzs);
            int i7 = iArr[i3];
            int i8 = iArr[i3 + 2];
            int i9 = i8 & i2;
            if (iZzr <= 17) {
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
            int i10 = iZzs & i2;
            if (iZzr >= zzey.zzJ.zza()) {
                zzey.zzW.zza();
            }
            long j = i10;
            switch (iZzr) {
                case 0:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz = zzen.zzz(i7 << 3);
                        Zzi = iZzz + 8;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 1:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz2 = zzen.zzz(i7 << 3);
                        Zzi = iZzz2 + 4;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 2:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzz3 = zzen.zzz(i7 << 3);
                        iZzA = zzen.zzA(j2);
                        Zzi = iZzz3 + iZzA;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 3:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j3 = unsafe.getLong(obj, j);
                        iZzz3 = zzen.zzz(i7 << 3);
                        iZzA = zzen.zzA(j3);
                        Zzi = iZzz3 + iZzA;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 4:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j4 = unsafe.getInt(obj, j);
                        iZzz3 = zzen.zzz(i7 << 3);
                        iZzA = zzen.zzA(j4);
                        Zzi = iZzz3 + iZzA;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 5:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz = zzen.zzz(i7 << 3);
                        Zzi = iZzz + 8;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 6:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz2 = zzen.zzz(i7 << 3);
                        Zzi = iZzz2 + 4;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 7:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz4 = zzen.zzz(i7 << 3);
                        Zzi = iZzz4 + 1;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 8:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i11 = i7 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzeg) {
                            iZzz5 = zzen.zzz(i11);
                            iZze = ((zzeg) object).zze();
                            iZzz6 = zzen.zzz(iZze);
                            Zzi = iZzz5 + iZzz6 + iZze;
                            i4 += Zzi;
                        } else {
                            iZzz3 = zzen.zzz(i11);
                            iZzA = zzen.zzy((String) object);
                            Zzi = iZzz3 + iZzA;
                            i4 += Zzi;
                        }
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 9:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Zzi = zzgv.zzi(i7, unsafe.getObject(obj, j), zzv(i3));
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 10:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        zzeg zzegVar = (zzeg) unsafe.getObject(obj, j);
                        iZzz5 = zzen.zzz(i7 << 3);
                        iZze = zzegVar.zze();
                        iZzz6 = zzen.zzz(iZze);
                        Zzi = iZzz5 + iZzz6 + iZze;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 11:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i12 = unsafe.getInt(obj, j);
                        iZzz3 = zzen.zzz(i7 << 3);
                        iZzA = zzen.zzz(i12);
                        Zzi = iZzz3 + iZzA;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 12:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j5 = unsafe.getInt(obj, j);
                        iZzz3 = zzen.zzz(i7 << 3);
                        iZzA = zzen.zzA(j5);
                        Zzi = iZzz3 + iZzA;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 13:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz2 = zzen.zzz(i7 << 3);
                        Zzi = iZzz2 + 4;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 14:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz = zzen.zzz(i7 << 3);
                        Zzi = iZzz + 8;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 15:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i13 = unsafe.getInt(obj, j);
                        iZzz3 = zzen.zzz(i7 << 3);
                        iZzA = zzen.zzz((i13 >> 31) ^ (i13 + i13));
                        Zzi = iZzz3 + iZzA;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 16:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j6 = unsafe.getLong(obj, j);
                        iZzz3 = zzen.zzz(i7 << 3);
                        iZzA = zzen.zzA((j6 >> 63) ^ (j6 + j6));
                        Zzi = iZzz3 + iZzA;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 17:
                    if (zzJ(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Zzi = zzgv.zza(i7, (zzgj) unsafe.getObject(obj, j), zzv(i3));
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 18:
                    Zzi = zzgv.zze(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzi;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 19:
                    Zzi = zzgv.zzc(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzi;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i14 = zzgv.zza;
                    if (list.size() == 0) {
                        Zzh = z;
                    } else {
                        Zzh = zzgv.zzh(list) + (list.size() * zzen.zzz(i7 << 3));
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i15 = zzgv.zza;
                    size = list2.size();
                    if (size == 0) {
                        Zzi = z;
                    } else {
                        iZzz3 = zzgv.zzm(list2);
                        iZzz7 = zzen.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzi = iZzz3 + iZzA;
                    }
                    i4 += Zzi;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i16 = zzgv.zza;
                    size = list3.size();
                    if (size == 0) {
                        Zzi = z;
                    } else {
                        iZzz3 = zzgv.zzg(list3);
                        iZzz7 = zzen.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzi = iZzz3 + iZzA;
                    }
                    i4 += Zzi;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    Zzi = zzgv.zze(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzi;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                    Zzi = zzgv.zzc(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzi;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i17 = zzgv.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        Zzi = z;
                    } else {
                        Zzi = size2 * (zzen.zzz(i7 << 3) + 1);
                    }
                    i4 += Zzi;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 26:
                    ?? r0 = (List) unsafe.getObject(obj, j);
                    int i18 = zzgv.zza;
                    int size3 = r0.size();
                    if (size3 == 0) {
                        Zzh = z;
                    } else {
                        int iZzz11 = zzen.zzz(i7 << 3) * size3;
                        if (r0 instanceof zzfv) {
                            zzfv zzfvVar = (zzfv) r0;
                            for (?? r7 = z; r7 < size3; r7++) {
                                Object objZza = zzfvVar.zza();
                                if (objZza instanceof zzeg) {
                                    Zzh = iZzz11;
                                    int iZze2 = ((zzeg) objZza).zze();
                                    iZzy2 = Zzh + zzen.zzz(iZze2) + iZze2;
                                } else {
                                    Zzh = iZzz11;
                                    iZzy2 = Zzh + zzen.zzy((String) objZza);
                                }
                                Zzh = iZzy2;
                            }
                            Zzh = iZzz11;
                        } else {
                            for (?? r8 = z; r8 < size3; r8++) {
                                Object obj2 = r0.get(r8);
                                if (obj2 instanceof zzeg) {
                                    Zzh = iZzz11;
                                    int iZze3 = ((zzeg) obj2).zze();
                                    iZzy = Zzh + zzen.zzz(iZze3) + iZze3;
                                } else {
                                    Zzh = iZzz11;
                                    iZzy = Zzh + zzen.zzy((String) obj2);
                                }
                                Zzh = iZzy;
                            }
                            Zzh = iZzz11;
                        }
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 27:
                    ?? r9 = (List) unsafe.getObject(obj, j);
                    zzgt zzgtVarZzv = zzv(i3);
                    int i19 = zzgv.zza;
                    int size4 = r9.size();
                    if (size4 == 0) {
                        r3 = z;
                    } else {
                        int iZzz12 = zzen.zzz(i7 << 3) * size4;
                        for (?? r10 = z; r10 < size4; r10++) {
                            Object obj3 = r9.get(r10);
                            if (obj3 instanceof zzfu) {
                                r3 = iZzz12;
                                iZzg = ((zzfu) obj3).zza();
                                iZzz8 = zzen.zzz(iZzg);
                            } else {
                                r3 = iZzz12;
                                iZzg = ((zzdr) obj3).zzg(zzgtVarZzv);
                                iZzz8 = zzen.zzz(iZzg);
                            }
                            r3 = (r3 == true ? 1 : 0) + iZzz8 + iZzg;
                        }
                        r3 = iZzz12;
                    }
                    i4 += r3;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 28:
                    ?? r11 = (List) unsafe.getObject(obj, j);
                    int i20 = zzgv.zza;
                    int size5 = r11.size();
                    if (size5 == 0) {
                        Zzz = z;
                    } else {
                        Zzz = size5 * zzen.zzz(i7 << 3);
                        for (?? r12 = z; r12 < r11.size(); r12++) {
                            int iZze4 = ((zzeg) r11.get(r12)).zze();
                            Zzz += zzen.zzz(iZze4) + iZze4;
                        }
                    }
                    i4 += Zzz;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i21 = zzgv.zza;
                    size = list5.size();
                    if (size == 0) {
                        Zzi = z;
                    } else {
                        iZzz3 = zzgv.zzl(list5);
                        iZzz7 = zzen.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzi = iZzz3 + iZzA;
                    }
                    i4 += Zzi;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int i22 = zzgv.zza;
                    size = list6.size();
                    if (size == 0) {
                        Zzi = z;
                    } else {
                        iZzz3 = zzgv.zzb(list6);
                        iZzz7 = zzen.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzi = iZzz3 + iZzA;
                    }
                    i4 += Zzi;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 31:
                    Zzi = zzgv.zzc(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzi;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                    Zzi = zzgv.zze(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzi;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i23 = zzgv.zza;
                    size = list7.size();
                    if (size == 0) {
                        Zzi = z;
                    } else {
                        iZzz3 = zzgv.zzj(list7);
                        iZzz7 = zzen.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzi = iZzz3 + iZzA;
                    }
                    i4 += Zzi;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i24 = zzgv.zza;
                    size = list8.size();
                    if (size == 0) {
                        Zzi = z;
                    } else {
                        iZzz3 = zzgv.zzk(list8);
                        iZzz7 = zzen.zzz(i7 << 3);
                        iZzA = size * iZzz7;
                        Zzi = iZzz3 + iZzA;
                    }
                    i4 += Zzi;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 35:
                    iZzf = zzgv.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzz9 = zzen.zzz(i7 << 3);
                        iZzz10 = zzen.zzz(iZzf);
                        Zzz = iZzz9 + iZzz10 + iZzf;
                        i4 += Zzz;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 36:
                    iZzf = zzgv.zzd((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzz9 = zzen.zzz(i7 << 3);
                        iZzz10 = zzen.zzz(iZzf);
                        Zzz = iZzz9 + iZzz10 + iZzf;
                        i4 += Zzz;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 37:
                    iZzf = zzgv.zzh((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzz9 = zzen.zzz(i7 << 3);
                        iZzz10 = zzen.zzz(iZzf);
                        Zzz = iZzz9 + iZzz10 + iZzf;
                        i4 += Zzz;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 38:
                    iZzf = zzgv.zzm((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzz9 = zzen.zzz(i7 << 3);
                        iZzz10 = zzen.zzz(iZzf);
                        Zzz = iZzz9 + iZzz10 + iZzf;
                        i4 += Zzz;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 39:
                    iZzf = zzgv.zzg((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzz9 = zzen.zzz(i7 << 3);
                        iZzz10 = zzen.zzz(iZzf);
                        Zzz = iZzz9 + iZzz10 + iZzf;
                        i4 += Zzz;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 40:
                    iZzf = zzgv.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzz9 = zzen.zzz(i7 << 3);
                        iZzz10 = zzen.zzz(iZzf);
                        Zzz = iZzz9 + iZzz10 + iZzf;
                        i4 += Zzz;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 41:
                    iZzf = zzgv.zzd((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzz9 = zzen.zzz(i7 << 3);
                        iZzz10 = zzen.zzz(iZzf);
                        Zzz = iZzz9 + iZzz10 + iZzf;
                        i4 += Zzz;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i25 = zzgv.zza;
                    iZzf = list9.size();
                    if (iZzf > 0) {
                        iZzz9 = zzen.zzz(i7 << 3);
                        iZzz10 = zzen.zzz(iZzf);
                        Zzz = iZzz9 + iZzz10 + iZzf;
                        i4 += Zzz;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 43:
                    iZzf = zzgv.zzl((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzz9 = zzen.zzz(i7 << 3);
                        iZzz10 = zzen.zzz(iZzf);
                        Zzz = iZzz9 + iZzz10 + iZzf;
                        i4 += Zzz;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 44:
                    iZzf = zzgv.zzb((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzz9 = zzen.zzz(i7 << 3);
                        iZzz10 = zzen.zzz(iZzf);
                        Zzz = iZzz9 + iZzz10 + iZzf;
                        i4 += Zzz;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 45:
                    iZzf = zzgv.zzd((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzz9 = zzen.zzz(i7 << 3);
                        iZzz10 = zzen.zzz(iZzf);
                        Zzz = iZzz9 + iZzz10 + iZzf;
                        i4 += Zzz;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 46:
                    iZzf = zzgv.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzz9 = zzen.zzz(i7 << 3);
                        iZzz10 = zzen.zzz(iZzf);
                        Zzz = iZzz9 + iZzz10 + iZzf;
                        i4 += Zzz;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 47:
                    iZzf = zzgv.zzj((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzz9 = zzen.zzz(i7 << 3);
                        iZzz10 = zzen.zzz(iZzf);
                        Zzz = iZzz9 + iZzz10 + iZzf;
                        i4 += Zzz;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 48:
                    iZzf = zzgv.zzk((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzz9 = zzen.zzz(i7 << 3);
                        iZzz10 = zzen.zzz(iZzf);
                        Zzz = iZzz9 + iZzz10 + iZzf;
                        i4 += Zzz;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 49:
                    ?? r13 = (List) unsafe.getObject(obj, j);
                    zzgt zzgtVarZzv2 = zzv(i3);
                    int i26 = zzgv.zza;
                    int size6 = r13.size();
                    if (size6 == 0) {
                        r4 = z;
                    } else {
                        boolean z2 = z;
                        r4 = z2;
                        while (r6 < size6) {
                            r6 = z2;
                            int iZza2 = zzgv.zza(i7, (zzgj) r13.get(r6), zzgtVarZzv2);
                            r6++;
                            r4 = (r4 == true ? 1 : 0) + iZza2;
                        }
                        r6 = z2;
                    }
                    i4 += r4;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 50:
                    zzgd zzgdVar = (zzgd) unsafe.getObject(obj, j);
                    if (zzgdVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzgdVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it.next();
                            entry2.getKey();
                            entry2.getValue();
                            throw null;
                        }
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                case 51:
                    if (zzM(obj, i7, i3)) {
                        iZzz = zzen.zzz(i7 << 3);
                        Zzi = iZzz + 8;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 52:
                    if (zzM(obj, i7, i3)) {
                        iZzz2 = zzen.zzz(i7 << 3);
                        Zzi = iZzz2 + 4;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 53:
                    if (zzM(obj, i7, i3)) {
                        long jZzt = zzt(obj, j);
                        iZzz3 = zzen.zzz(i7 << 3);
                        iZzA = zzen.zzA(jZzt);
                        Zzi = iZzz3 + iZzA;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 54:
                    if (zzM(obj, i7, i3)) {
                        long jZzt2 = zzt(obj, j);
                        iZzz3 = zzen.zzz(i7 << 3);
                        iZzA = zzen.zzA(jZzt2);
                        Zzi = iZzz3 + iZzA;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 55:
                    if (zzM(obj, i7, i3)) {
                        long jZzo = zzo(obj, j);
                        iZzz3 = zzen.zzz(i7 << 3);
                        iZzA = zzen.zzA(jZzo);
                        Zzi = iZzz3 + iZzA;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 56:
                    if (zzM(obj, i7, i3)) {
                        iZzz = zzen.zzz(i7 << 3);
                        Zzi = iZzz + 8;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 57:
                    if (zzM(obj, i7, i3)) {
                        iZzz2 = zzen.zzz(i7 << 3);
                        Zzi = iZzz2 + 4;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 58:
                    if (zzM(obj, i7, i3)) {
                        iZzz4 = zzen.zzz(i7 << 3);
                        Zzi = iZzz4 + 1;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 59:
                    if (zzM(obj, i7, i3)) {
                        int i27 = i7 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzeg) {
                            iZzz5 = zzen.zzz(i27);
                            iZze = ((zzeg) object2).zze();
                            iZzz6 = zzen.zzz(iZze);
                            Zzi = iZzz5 + iZzz6 + iZze;
                            i4 += Zzi;
                        } else {
                            iZzz3 = zzen.zzz(i27);
                            iZzA = zzen.zzy((String) object2);
                            Zzi = iZzz3 + iZzA;
                            i4 += Zzi;
                        }
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 60:
                    if (zzM(obj, i7, i3)) {
                        Zzi = zzgv.zzi(i7, unsafe.getObject(obj, j), zzv(i3));
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 61:
                    if (zzM(obj, i7, i3)) {
                        zzeg zzegVar2 = (zzeg) unsafe.getObject(obj, j);
                        iZzz5 = zzen.zzz(i7 << 3);
                        iZze = zzegVar2.zze();
                        iZzz6 = zzen.zzz(iZze);
                        Zzi = iZzz5 + iZzz6 + iZze;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 62:
                    if (zzM(obj, i7, i3)) {
                        int iZzo = zzo(obj, j);
                        iZzz3 = zzen.zzz(i7 << 3);
                        iZzA = zzen.zzz(iZzo);
                        Zzi = iZzz3 + iZzA;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 63:
                    if (zzM(obj, i7, i3)) {
                        long jZzo2 = zzo(obj, j);
                        iZzz3 = zzen.zzz(i7 << 3);
                        iZzA = zzen.zzA(jZzo2);
                        Zzi = iZzz3 + iZzA;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                    if (zzM(obj, i7, i3)) {
                        iZzz2 = zzen.zzz(i7 << 3);
                        Zzi = iZzz2 + 4;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzM(obj, i7, i3)) {
                        iZzz = zzen.zzz(i7 << 3);
                        Zzi = iZzz + 8;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 66:
                    if (zzM(obj, i7, i3)) {
                        int iZzo2 = zzo(obj, j);
                        iZzz3 = zzen.zzz(i7 << 3);
                        iZzA = zzen.zzz((iZzo2 >> 31) ^ (iZzo2 + iZzo2));
                        Zzi = iZzz3 + iZzA;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 67:
                    if (zzM(obj, i7, i3)) {
                        long jZzt3 = zzt(obj, j);
                        iZzz3 = zzen.zzz(i7 << 3);
                        iZzA = zzen.zzA((jZzt3 >> 63) ^ (jZzt3 + jZzt3));
                        Zzi = iZzz3 + iZzA;
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 68:
                    if (zzM(obj, i7, i3)) {
                        Zzi = zzgv.zza(i7, (zzgj) unsafe.getObject(obj, j), zzv(i3));
                        i4 += Zzi;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                default:
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final int zzb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i3 >= iArr.length) {
                int iHashCode = (i4 * 53) + ((zzfg) obj).zzc.hashCode();
                return this.zzh ? (iHashCode * 53) + ((zzfd) obj).zzb.zza.hashCode() : iHashCode;
            }
            int iZzs = zzs(i3);
            int i5 = 1048575 & iZzs;
            int iZzr = zzr(iZzs);
            int i6 = iArr[i3];
            long j = i5;
            int iHashCode2 = 37;
            switch (iZzr) {
                case 0:
                    i = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzhm.zza(obj, j));
                    byte[] bArr = zzfm.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzhm.zzb(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i4 * 53;
                    jDoubleToLongBits = zzhm.zzd(obj, j);
                    byte[] bArr2 = zzfm.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i4 * 53;
                    jDoubleToLongBits = zzhm.zzd(obj, j);
                    byte[] bArr3 = zzfm.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i4 * 53;
                    iFloatToIntBits = zzhm.zzc(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i4 * 53;
                    jDoubleToLongBits = zzhm.zzd(obj, j);
                    byte[] bArr4 = zzfm.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i4 * 53;
                    iFloatToIntBits = zzhm.zzc(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i4 * 53;
                    iFloatToIntBits = zzfm.zza(zzhm.zzw(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i4 * 53;
                    iFloatToIntBits = ((String) zzhm.zzf(obj, j)).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i4 * 53;
                    Object objZzf = zzhm.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode2 = objZzf.hashCode();
                    }
                    i4 = i2 + iHashCode2;
                    break;
                case 10:
                    i = i4 * 53;
                    iFloatToIntBits = zzhm.zzf(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i4 * 53;
                    iFloatToIntBits = zzhm.zzc(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i4 * 53;
                    iFloatToIntBits = zzhm.zzc(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i4 * 53;
                    iFloatToIntBits = zzhm.zzc(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i4 * 53;
                    jDoubleToLongBits = zzhm.zzd(obj, j);
                    byte[] bArr5 = zzfm.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i4 * 53;
                    iFloatToIntBits = zzhm.zzc(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i4 * 53;
                    jDoubleToLongBits = zzhm.zzd(obj, j);
                    byte[] bArr6 = zzfm.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i4 * 53;
                    Object objZzf2 = zzhm.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode2 = objZzf2.hashCode();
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
                    iFloatToIntBits = zzhm.zzf(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i4 * 53;
                    iFloatToIntBits = zzhm.zzf(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzm(obj, j));
                        byte[] bArr7 = zzfm.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzn(obj, j));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr8 = zzfm.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr9 = zzfm.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr10 = zzfm.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzfm.zza(zzN(obj, j));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = ((String) zzhm.zzf(obj, j)).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzhm.zzf(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzhm.zzf(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr11 = zzfm.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzo(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzt(obj, j);
                        byte[] bArr12 = zzfm.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (zzM(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzhm.zzf(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
            }
            i3 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:114:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:115:0x03af  */
    /* JADX WARN: Code duplicated, block: B:123:0x0412  */
    /* JADX WARN: Code duplicated, block: B:125:0x0423  */
    /* JADX WARN: Code duplicated, block: B:128:0x042b  */
    /* JADX WARN: Code duplicated, block: B:130:0x042e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0451  */
    /* JADX WARN: Code duplicated, block: B:134:0x0459 A[LOOP:2: B:131:0x044f->B:134:0x0459, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:138:0x047d  */
    /* JADX WARN: Code duplicated, block: B:139:0x048a  */
    /* JADX WARN: Code duplicated, block: B:141:0x0492  */
    /* JADX WARN: Code duplicated, block: B:143:0x049f A[LOOP:3: B:142:0x049d->B:143:0x049f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:148:0x04b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:151:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:153:0x04d3 A[LOOP:4: B:150:0x04c9->B:153:0x04d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:157:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:159:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:161:0x0500 A[LOOP:5: B:160:0x04fe->B:161:0x0500, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:166:0x0518 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x051a  */
    /* JADX WARN: Code duplicated, block: B:169:0x052d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0535 A[LOOP:6: B:168:0x052b->B:171:0x0535, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:172:0x0543  */
    /* JADX WARN: Code duplicated, block: B:174:0x054b  */
    /* JADX WARN: Code duplicated, block: B:175:0x0550 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x0552  */
    /* JADX WARN: Code duplicated, block: B:179:0x0569 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x056b  */
    /* JADX WARN: Code duplicated, block: B:182:0x0576  */
    /* JADX WARN: Code duplicated, block: B:184:0x058a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x058c  */
    /* JADX WARN: Code duplicated, block: B:187:0x0595  */
    /* JADX WARN: Code duplicated, block: B:191:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:192:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:195:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:198:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:201:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:202:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:204:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:206:0x0607  */
    /* JADX WARN: Code duplicated, block: B:208:0x060b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:209:0x060d  */
    /* JADX WARN: Code duplicated, block: B:210:0x0613  */
    /* JADX WARN: Code duplicated, block: B:213:0x061d  */
    /* JADX WARN: Code duplicated, block: B:215:0x0625  */
    /* JADX WARN: Code duplicated, block: B:217:0x062d  */
    /* JADX WARN: Code duplicated, block: B:219:0x0631 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:231:0x0660  */
    /* JADX WARN: Code duplicated, block: B:232:0x066d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0678  */
    /* JADX WARN: Code duplicated, block: B:235:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:236:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:238:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:240:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:242:0x06d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:243:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:244:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:247:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:249:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:251:0x06fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:260:0x0725  */
    /* JADX WARN: Code duplicated, block: B:262:0x0731 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:263:0x0733  */
    /* JADX WARN: Code duplicated, block: B:264:0x0737  */
    /* JADX WARN: Code duplicated, block: B:266:0x073f  */
    /* JADX WARN: Code duplicated, block: B:268:0x074c  */
    /* JADX WARN: Code duplicated, block: B:270:0x0754  */
    /* JADX WARN: Code duplicated, block: B:272:0x075c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:276:0x076a  */
    /* JADX WARN: Code duplicated, block: B:286:0x079a  */
    /* JADX WARN: Code duplicated, block: B:288:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:290:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:292:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:293:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:299:0x07d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:300:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:302:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:303:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:306:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:308:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:310:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:311:0x0801  */
    /* JADX WARN: Code duplicated, block: B:315:0x0810  */
    /* JADX WARN: Code duplicated, block: B:317:0x081f  */
    /* JADX WARN: Code duplicated, block: B:319:0x082f  */
    /* JADX WARN: Code duplicated, block: B:321:0x083b A[LOOP:14: B:320:0x0839->B:321:0x083b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:328:0x0855  */
    /* JADX WARN: Code duplicated, block: B:32:0x00af  */
    /* JADX WARN: Code duplicated, block: B:330:0x0858  */
    /* JADX WARN: Code duplicated, block: B:332:0x0868  */
    /* JADX WARN: Code duplicated, block: B:334:0x0870 A[LOOP:15: B:331:0x0866->B:334:0x0870, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:336:0x087f  */
    /* JADX WARN: Code duplicated, block: B:338:0x088e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:340:0x089e  */
    /* JADX WARN: Code duplicated, block: B:342:0x08aa A[LOOP:16: B:341:0x08a8->B:342:0x08aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:349:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:351:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:353:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:355:0x08e0 A[LOOP:17: B:352:0x08d6->B:355:0x08e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:357:0x08f2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:360:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:362:0x090b  */
    /* JADX WARN: Code duplicated, block: B:363:0x0910 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:364:0x0912  */
    /* JADX WARN: Code duplicated, block: B:366:0x092b  */
    /* JADX WARN: Code duplicated, block: B:367:0x0930  */
    /* JADX WARN: Code duplicated, block: B:369:0x0941  */
    /* JADX WARN: Code duplicated, block: B:371:0x094f A[LOOP:18: B:370:0x094d->B:371:0x094f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:377:0x0968  */
    /* JADX WARN: Code duplicated, block: B:379:0x096c  */
    /* JADX WARN: Code duplicated, block: B:381:0x097c  */
    /* JADX WARN: Code duplicated, block: B:383:0x0984 A[LOOP:19: B:380:0x097a->B:383:0x0984, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:386:0x0993  */
    /* JADX WARN: Code duplicated, block: B:388:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:390:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:392:0x09be A[LOOP:20: B:391:0x09bc->B:392:0x09be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:399:0x09db  */
    /* JADX WARN: Code duplicated, block: B:401:0x09de  */
    /* JADX WARN: Code duplicated, block: B:403:0x09f2  */
    /* JADX WARN: Code duplicated, block: B:405:0x09fa A[LOOP:21: B:402:0x09f0->B:405:0x09fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:406:0x0a08  */
    /* JADX WARN: Code duplicated, block: B:408:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:410:0x0a27  */
    /* JADX WARN: Code duplicated, block: B:412:0x0a33 A[LOOP:22: B:411:0x0a31->B:412:0x0a33, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:414:0x0a46  */
    /* JADX WARN: Code duplicated, block: B:419:0x0a57  */
    /* JADX WARN: Code duplicated, block: B:421:0x0a5a  */
    /* JADX WARN: Code duplicated, block: B:424:0x0a70  */
    /* JADX WARN: Code duplicated, block: B:426:0x0a78 A[LOOP:23: B:422:0x0a6c->B:426:0x0a78, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:427:0x0a86  */
    /* JADX WARN: Code duplicated, block: B:438:0x0ada  */
    /* JADX WARN: Code duplicated, block: B:441:0x0aeb  */
    /* JADX WARN: Code duplicated, block: B:443:0x0afe  */
    /* JADX WARN: Code duplicated, block: B:445:0x0b11  */
    /* JADX WARN: Code duplicated, block: B:446:0x0b21  */
    /* JADX WARN: Code duplicated, block: B:448:0x0b24  */
    /* JADX WARN: Code duplicated, block: B:450:0x0b55  */
    /* JADX WARN: Code duplicated, block: B:451:0x0b65  */
    /* JADX WARN: Code duplicated, block: B:453:0x0b72  */
    /* JADX WARN: Code duplicated, block: B:457:0x0b98  */
    /* JADX WARN: Code duplicated, block: B:459:0x0ba5  */
    /* JADX WARN: Code duplicated, block: B:460:0x0bba  */
    /* JADX WARN: Code duplicated, block: B:462:0x0bc7  */
    /* JADX WARN: Code duplicated, block: B:466:0x0bd9  */
    /* JADX WARN: Code duplicated, block: B:470:0x0c00  */
    /* JADX WARN: Code duplicated, block: B:472:0x0c0e  */
    /* JADX WARN: Code duplicated, block: B:473:0x0c1c  */
    /* JADX WARN: Code duplicated, block: B:474:0x0c27  */
    /* JADX WARN: Code duplicated, block: B:476:0x0c34  */
    /* JADX WARN: Code duplicated, block: B:477:0x0c66  */
    /* JADX WARN: Code duplicated, block: B:478:0x0c73  */
    /* JADX WARN: Code duplicated, block: B:480:0x0c86  */
    /* JADX WARN: Code duplicated, block: B:482:0x0c90  */
    /* JADX WARN: Code duplicated, block: B:483:0x0c94  */
    /* JADX WARN: Code duplicated, block: B:493:0x0cba  */
    /* JADX WARN: Code duplicated, block: B:495:0x0cbf  */
    /* JADX WARN: Code duplicated, block: B:497:0x0ccf  */
    /* JADX WARN: Code duplicated, block: B:499:0x0cd9  */
    /* JADX WARN: Code duplicated, block: B:500:0x0cdb  */
    /* JADX WARN: Code duplicated, block: B:503:0x0ce9  */
    /* JADX WARN: Code duplicated, block: B:505:0x0cfa  */
    /* JADX WARN: Code duplicated, block: B:506:0x0d0b  */
    /* JADX WARN: Code duplicated, block: B:508:0x0d1c  */
    /* JADX WARN: Code duplicated, block: B:510:0x0d2f  */
    /* JADX WARN: Code duplicated, block: B:512:0x0d40  */
    /* JADX WARN: Code duplicated, block: B:513:0x0d51  */
    /* JADX WARN: Code duplicated, block: B:515:0x0d62  */
    /* JADX WARN: Code duplicated, block: B:516:0x0d73  */
    /* JADX WARN: Code duplicated, block: B:518:0x0d85  */
    /* JADX WARN: Code duplicated, block: B:519:0x0d9a  */
    /* JADX WARN: Code duplicated, block: B:521:0x0dab  */
    /* JADX WARN: Code duplicated, block: B:522:0x0dc1 A[PHI: r1 r4 r10 r11 r12 r20 r28 r32
  0x0dc1: PHI (r1v197 int) = 
  (r1v168 int)
  (r1v169 int)
  (r1v170 int)
  (r1v171 int)
  (r1v173 int)
  (r1v177 int)
  (r1v180 int)
  (r1v188 int)
  (r1v193 int)
  (r1v198 int)
 binds: [B:520:0x0da9, B:517:0x0d83, B:514:0x0d60, B:511:0x0d3e, B:507:0x0d1a, B:494:0x0cbc, B:477:0x0c66, B:456:0x0b95, B:450:0x0b55, B:445:0x0b11] A[DONT_GENERATE, DONT_INLINE]
  0x0dc1: PHI (r4v95 'this' com.google.android.gms.internal.play_billing.zzgm<T>) = 
  (r4v65 'this' com.google.android.gms.internal.play_billing.zzgm<T>)
  (r4v66 'this' com.google.android.gms.internal.play_billing.zzgm<T>)
  (r4v67 'this' com.google.android.gms.internal.play_billing.zzgm<T>)
  (r4v68 'this' com.google.android.gms.internal.play_billing.zzgm<T>)
  (r4v70 'this' com.google.android.gms.internal.play_billing.zzgm<T>)
  (r4v74 'this' com.google.android.gms.internal.play_billing.zzgm<T>)
  (r4v78 'this' com.google.android.gms.internal.play_billing.zzgm<T>)
  (r4v85 'this' com.google.android.gms.internal.play_billing.zzgm<T>)
  (r4v91 'this' com.google.android.gms.internal.play_billing.zzgm<T>)
  (r4v96 'this' com.google.android.gms.internal.play_billing.zzgm<T>)
 binds: [B:520:0x0da9, B:517:0x0d83, B:514:0x0d60, B:511:0x0d3e, B:507:0x0d1a, B:494:0x0cbc, B:477:0x0c66, B:456:0x0b95, B:450:0x0b55, B:445:0x0b11] A[DONT_GENERATE, DONT_INLINE]
  0x0dc1: PHI (r10v118 com.google.android.gms.internal.play_billing.zzdu) = 
  (r10v83 com.google.android.gms.internal.play_billing.zzdu)
  (r10v84 com.google.android.gms.internal.play_billing.zzdu)
  (r10v85 com.google.android.gms.internal.play_billing.zzdu)
  (r10v86 com.google.android.gms.internal.play_billing.zzdu)
  (r10v88 com.google.android.gms.internal.play_billing.zzdu)
  (r10v92 com.google.android.gms.internal.play_billing.zzdu)
  (r10v98 com.google.android.gms.internal.play_billing.zzdu)
  (r10v109 com.google.android.gms.internal.play_billing.zzdu)
  (r10v113 com.google.android.gms.internal.play_billing.zzdu)
  (r10v119 com.google.android.gms.internal.play_billing.zzdu)
 binds: [B:520:0x0da9, B:517:0x0d83, B:514:0x0d60, B:511:0x0d3e, B:507:0x0d1a, B:494:0x0cbc, B:477:0x0c66, B:456:0x0b95, B:450:0x0b55, B:445:0x0b11] A[DONT_GENERATE, DONT_INLINE]
  0x0dc1: PHI (r11v80 int) = 
  (r11v55 int)
  (r11v56 int)
  (r11v57 int)
  (r11v58 int)
  (r11v60 int)
  (r11v61 int)
  (r11v65 int)
  (r11v72 int)
  (r11v76 int)
  (r11v81 int)
 binds: [B:520:0x0da9, B:517:0x0d83, B:514:0x0d60, B:511:0x0d3e, B:507:0x0d1a, B:494:0x0cbc, B:477:0x0c66, B:456:0x0b95, B:450:0x0b55, B:445:0x0b11] A[DONT_GENERATE, DONT_INLINE]
  0x0dc1: PHI (r12v99 int) = 
  (r12v66 int)
  (r12v67 int)
  (r12v68 int)
  (r12v69 int)
  (r12v71 int)
  (r12v75 int)
  (r12v79 int)
  (r12v87 int)
  (r12v94 int)
  (r12v100 int)
 binds: [B:520:0x0da9, B:517:0x0d83, B:514:0x0d60, B:511:0x0d3e, B:507:0x0d1a, B:494:0x0cbc, B:477:0x0c66, B:456:0x0b95, B:450:0x0b55, B:445:0x0b11] A[DONT_GENERATE, DONT_INLINE]
  0x0dc1: PHI (r20v31 int) = 
  (r20v8 int)
  (r20v9 int)
  (r20v10 int)
  (r20v11 int)
  (r20v13 int)
  (r20v17 int)
  (r20v20 int)
  (r20v24 int)
  (r20v28 int)
  (r20v32 int)
 binds: [B:520:0x0da9, B:517:0x0d83, B:514:0x0d60, B:511:0x0d3e, B:507:0x0d1a, B:494:0x0cbc, B:477:0x0c66, B:456:0x0b95, B:450:0x0b55, B:445:0x0b11] A[DONT_GENERATE, DONT_INLINE]
  0x0dc1: PHI (r28v27 int) = 
  (r28v1 int)
  (r28v2 int)
  (r28v3 int)
  (r28v4 int)
  (r28v6 int)
  (r28v10 int)
  (r28v13 int)
  (r28v19 int)
  (r28v24 int)
  (r28v28 int)
 binds: [B:520:0x0da9, B:517:0x0d83, B:514:0x0d60, B:511:0x0d3e, B:507:0x0d1a, B:494:0x0cbc, B:477:0x0c66, B:456:0x0b95, B:450:0x0b55, B:445:0x0b11] A[DONT_GENERATE, DONT_INLINE]
  0x0dc1: PHI (r32v57 int) = 
  (r32v34 int)
  (r32v35 int)
  (r32v36 int)
  (r32v37 int)
  (r32v39 int)
  (r32v43 int)
  (r32v46 int)
  (r32v50 int)
  (r32v54 int)
  (r32v58 int)
 binds: [B:520:0x0da9, B:517:0x0d83, B:514:0x0d60, B:511:0x0d3e, B:507:0x0d1a, B:494:0x0cbc, B:477:0x0c66, B:456:0x0b95, B:450:0x0b55, B:445:0x0b11] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:531:0x0df5  */
    /* JADX WARN: Code duplicated, block: B:533:0x0dff  */
    /* JADX WARN: Code duplicated, block: B:535:0x0e09  */
    /* JADX WARN: Code duplicated, block: B:538:0x0e22  */
    /* JADX WARN: Code duplicated, block: B:570:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:571:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:572:0x016f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:573:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:574:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:575:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:576:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:577:0x0279 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:578:0x029d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:579:0x02ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:0x02f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:581:0x030c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:0x0339 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:583:0x035a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:584:0x039a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:585:0x04b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x0512 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:587:0x0658 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:588:0x0652 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x0647 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:590:0x0641 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:591:0x071f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:592:0x070f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:593:0x078c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x0784 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x077e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x0776 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:597:0x07cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x084f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x0849 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:600:0x08bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x08b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:602:0x0962 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x09d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x09cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:605:0x0a51 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:606:0x0a4b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:607:0x0a8b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x0ac5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x0dc4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x0e1d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:0x037d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x015f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:620:0x0228 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:621:0x026a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x028d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:623:0x02a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x02e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x02fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x0329 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x0349 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:629:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:631:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:632:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:0x03f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x03e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x0398 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:648:0x0aac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:649:0x0a9f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:650:0x0dd9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x03ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:652:0x0ac2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:668:0x0471 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:0x0472 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:674:0x0472 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:0x05d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:681:0x05be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:0x064f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:685:0x0639 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:686:0x0633 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:0x0715 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:693:0x0704 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:0x0700 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:699:0x0762 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:0x0715 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:0x075e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:0x0807 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:716:0x087a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:719:0x08ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x023b  */
    /* JADX WARN: Code duplicated, block: B:722:0x098e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:725:0x098e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:727:0x0a89 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:728:0x0a89 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0241  */
    /* JADX WARN: Code duplicated, block: B:74:0x0249  */
    /* JADX WARN: Code duplicated, block: B:76:0x024c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0251  */
    /* JADX WARN: Code duplicated, block: B:85:0x0284  */
    /* JADX WARN: Code duplicated, block: B:86:0x0286  */
    /* JADX WARN: Multi-variable type inference failed */
    public final int zzc(Object obj, byte[] bArr, int i, int i2, int i3, zzdu zzduVar) throws IOException {
        int i4;
        int i5;
        int i6;
        zzgm<T> zzgmVar;
        Unsafe unsafe;
        int i7;
        int i8;
        int i9;
        int i10;
        int iZzq;
        int i11;
        zzdu zzduVar2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int iZzh;
        zzes zzesVar;
        zzgj zzgjVar;
        boolean z;
        int[] iArr;
        int i17;
        int iZzr;
        long j;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Unsafe unsafe2;
        int i27;
        int iZzi;
        int i28;
        boolean z2;
        int i29;
        int i30;
        Unsafe unsafe3;
        int i31;
        Unsafe unsafe4;
        int i32;
        int i33;
        Unsafe unsafe5;
        int i34;
        int i35;
        int i36;
        zzdu zzduVar3;
        int i37;
        zzfl zzflVarZzd;
        int size;
        int i38;
        long j2;
        zzfl zzflVarZzd2;
        zzfl zzflVar;
        Unsafe unsafe6;
        int i39;
        int iZzi2;
        zzep zzepVar;
        int iZzi3;
        zzep zzepVar2;
        int iZzi4;
        int i40;
        int i41;
        int i42;
        zzdu zzduVar4;
        int iZzi5;
        zzez zzezVar;
        int iZzi6;
        zzez zzezVar2;
        int i43;
        int i44;
        int i45;
        zzfy zzfyVar;
        int iZzi7;
        zzfy zzfyVar2;
        int i46;
        zzgm<T> zzgmVar2;
        int i47;
        int i48;
        int i49;
        zzfy zzfyVar3;
        int iZzi8;
        zzfy zzfyVar4;
        int iZzi9;
        int i50;
        int i51;
        zzfh zzfhVar;
        int iZzi10;
        zzfh zzfhVar2;
        int i52;
        int i53;
        zzdw zzdwVar;
        int iZzl;
        boolean z3;
        int iZzi11;
        boolean z4;
        zzdw zzdwVar2;
        int i54;
        boolean z5;
        int i55;
        int i56;
        int iZzi12;
        int i57;
        int i58;
        int i59;
        Object[] objArr;
        zzfl zzflVar2;
        int iZzi13;
        int i60;
        int i61;
        int i62;
        int i63;
        int i64;
        int i65;
        int i66;
        int iZzi14;
        int i67;
        int iZzk;
        zzfj zzfjVarZzu;
        zzhf zzhfVar;
        int i68;
        Iterator it;
        Object objZzo;
        int iIntValue;
        int size2;
        Object objZzo2;
        int i69;
        int i70;
        Integer num;
        int iIntValue2;
        int i71;
        int i72;
        zzfh zzfhVar3;
        int iZzi15;
        int iZzi16;
        zzfh zzfhVar4;
        int i73;
        zzfy zzfyVar5;
        int iZzi17;
        zzfy zzfyVar6;
        int i74;
        int i75;
        zzgt zzgtVarZzv;
        int i76;
        int iZzi18;
        Object object;
        long j3;
        int i77;
        int i78;
        int iZzl2;
        int iZzl3;
        boolean z6;
        int iZzi19;
        int i79;
        int i80;
        int i81;
        int i82;
        int i83;
        zzgm<T> zzgmVar3;
        zzdu zzduVar5;
        int i84;
        zzfj zzfjVarZzu2;
        zzgm<T> zzgmVar4 = this;
        int i85 = i2;
        i3 = i3;
        zzdu zzduVar6 = zzduVar;
        int i86 = 3;
        int i87 = 1;
        zzA(obj);
        Unsafe unsafe7 = zzb;
        int i88 = 0;
        int i89 = -1;
        int iZzm = i;
        int i90 = -1;
        int i91 = 0;
        int i92 = 0;
        int i93 = 0;
        int i94 = 1048575;
        while (true) {
            if (iZzm < i85) {
                int iZzj = iZzm + 1;
                int i95 = bArr[iZzm];
                if (i95 < 0) {
                    iZzj = zzdv.zzj(i95, bArr, iZzj, zzduVar6);
                    i95 = zzduVar6.zza;
                }
                int i96 = (i95 == true ? 1 : 0) >>> 3;
                if (i96 > i90) {
                    iZzq = (i96 < zzgmVar4.zze || i96 > zzgmVar4.zzf) ? i89 : zzgmVar4.zzq(i96, i91 / i86);
                } else {
                    if (i96 < zzgmVar4.zze || i96 > zzgmVar4.zzf) {
                        i10 = i89;
                    } else {
                        iZzq = zzgmVar4.zzq(i96, i88);
                    }
                    if (i10 == i89) {
                        z = (i95 == true ? 1 : 0) & 7;
                        iArr = zzgmVar4.zzc;
                        i17 = iArr[i10 + 1];
                        iZzr = zzr(i17);
                        j = i17 & 1048575;
                        i18 = i95 == true ? 1 : 0;
                        if (iZzr <= 17) {
                            int i97 = iArr[i10 + 2];
                            i19 = 1 << (i97 >>> 20);
                            i20 = 1048575;
                            i21 = i97 & 1048575;
                            i22 = i94;
                            if (i21 != i22) {
                                if (i22 != 1048575) {
                                    unsafe7.putInt(obj, i22, i92);
                                    i20 = 1048575;
                                }
                                if (i21 == i20) {
                                    i23 = 0;
                                } else {
                                    i23 = unsafe7.getInt(obj, i21);
                                }
                                i24 = i21;
                            } else {
                                i23 = i92;
                                i24 = i22;
                            }
                            switch (iZzr) {
                                case 0:
                                    i25 = i96;
                                    unsafe2 = unsafe7;
                                    i27 = i18 == true ? 1 : 0;
                                    i13 = -1;
                                    i14 = 0;
                                    i26 = i10;
                                    zzduVar2 = zzduVar6;
                                    if (z == 1) {
                                        iZzi = iZzj + 8;
                                        i23 |= i19;
                                        zzhm.zzo(obj, j, Double.longBitsToDouble(zzdv.zzo(bArr, iZzj)));
                                        i85 = i2;
                                        i3 = i3;
                                        iZzm = iZzi;
                                        zzduVar6 = zzduVar2;
                                        i93 = i27;
                                        i91 = i26;
                                        i94 = i24;
                                        i89 = i13;
                                        i90 = i25;
                                        i86 = 3;
                                        i92 = i23;
                                        unsafe7 = unsafe2;
                                        i88 = i14;
                                        i87 = 1;
                                    } else {
                                        i5 = i3;
                                        i12 = iZzj;
                                        i95 = i27;
                                        i15 = i26;
                                        i94 = i24;
                                        i16 = i25;
                                        i4 = 1;
                                        i11 = 3;
                                        this = zzgmVar4;
                                        i92 = i23;
                                        unsafe = unsafe2;
                                    }
                                    break;
                                case 1:
                                    i25 = i96;
                                    unsafe2 = unsafe7;
                                    i27 = i18 == true ? 1 : 0;
                                    i13 = -1;
                                    i14 = 0;
                                    i26 = i10;
                                    zzduVar2 = zzduVar6;
                                    if (z == 5) {
                                        iZzi = iZzj + 4;
                                        i23 |= i19;
                                        zzhm.zzp(obj, j, Float.intBitsToFloat(zzdv.zzb(bArr, iZzj)));
                                        i85 = i2;
                                        i3 = i3;
                                        iZzm = iZzi;
                                        zzduVar6 = zzduVar2;
                                        i93 = i27;
                                        i91 = i26;
                                        i94 = i24;
                                        i89 = i13;
                                        i90 = i25;
                                        i86 = 3;
                                        i92 = i23;
                                        unsafe7 = unsafe2;
                                        i88 = i14;
                                        i87 = 1;
                                    } else {
                                        i5 = i3;
                                        i12 = iZzj;
                                        i95 = i27;
                                        i15 = i26;
                                        i94 = i24;
                                        i16 = i25;
                                        i4 = 1;
                                        i11 = 3;
                                        this = zzgmVar4;
                                        i92 = i23;
                                        unsafe = unsafe2;
                                    }
                                    break;
                                case 2:
                                case 3:
                                    i25 = i96;
                                    unsafe2 = unsafe7;
                                    i27 = i18 == true ? 1 : 0;
                                    i13 = -1;
                                    i14 = 0;
                                    i26 = i10;
                                    zzduVar2 = zzduVar6;
                                    if (z == 0) {
                                        i28 = i23 | i19;
                                        int iZzl4 = zzdv.zzl(bArr, iZzj, zzduVar2);
                                        unsafe2.putLong(obj, j, zzduVar2.zzb);
                                        i85 = i2;
                                        zzduVar6 = zzduVar2;
                                        i93 = i27 == true ? 1 : 0;
                                        iZzm = iZzl4;
                                        i91 = i26;
                                        i94 = i24;
                                        i89 = i13;
                                        i87 = 1;
                                        i86 = 3;
                                        i92 = i28;
                                        unsafe7 = unsafe2;
                                        i88 = i14;
                                        i90 = i25;
                                    } else {
                                        i5 = i3;
                                        i12 = iZzj;
                                        i95 = i27;
                                        i15 = i26;
                                        i94 = i24;
                                        i16 = i25;
                                        i4 = 1;
                                        i11 = 3;
                                        this = zzgmVar4;
                                        i92 = i23;
                                        unsafe = unsafe2;
                                    }
                                    break;
                                case 4:
                                case 11:
                                    i25 = i96;
                                    unsafe2 = unsafe7;
                                    i27 = i18 == true ? 1 : 0;
                                    i13 = -1;
                                    i14 = 0;
                                    i26 = i10;
                                    zzduVar2 = zzduVar6;
                                    if (z == 0) {
                                        i23 |= i19;
                                        iZzi = zzdv.zzi(bArr, iZzj, zzduVar2);
                                        unsafe2.putInt(obj, j, zzduVar2.zza);
                                        i85 = i2;
                                        i3 = i3;
                                        iZzm = iZzi;
                                        zzduVar6 = zzduVar2;
                                        i93 = i27;
                                        i91 = i26;
                                        i94 = i24;
                                        i89 = i13;
                                        i90 = i25;
                                        i86 = 3;
                                        i92 = i23;
                                        unsafe7 = unsafe2;
                                        i88 = i14;
                                        i87 = 1;
                                    } else {
                                        i5 = i3;
                                        i12 = iZzj;
                                        i95 = i27;
                                        i15 = i26;
                                        i94 = i24;
                                        i16 = i25;
                                        i4 = 1;
                                        i11 = 3;
                                        this = zzgmVar4;
                                        i92 = i23;
                                        unsafe = unsafe2;
                                    }
                                    break;
                                case 5:
                                case 14:
                                    i25 = i96;
                                    unsafe2 = unsafe7;
                                    i27 = i18 == true ? 1 : 0;
                                    i13 = -1;
                                    i14 = 0;
                                    i26 = i10;
                                    zzduVar2 = zzduVar6;
                                    if (z == 1) {
                                        int i98 = i19 | i23;
                                        unsafe2.putLong(obj, j, zzdv.zzo(bArr, iZzj));
                                        i85 = i2;
                                        i3 = i3;
                                        iZzm = iZzj + 8;
                                        zzduVar6 = zzduVar2;
                                        i93 = i27 == true ? 1 : 0;
                                        i91 = i26;
                                        i94 = i24;
                                        i90 = i25;
                                        i87 = 1;
                                        i86 = 3;
                                        i92 = i98;
                                        unsafe7 = unsafe2;
                                        i89 = -1;
                                        i88 = 0;
                                    } else {
                                        i5 = i3;
                                        i12 = iZzj;
                                        i95 = i27;
                                        i15 = i26;
                                        i94 = i24;
                                        i16 = i25;
                                        i4 = 1;
                                        i11 = 3;
                                        this = zzgmVar4;
                                        i92 = i23;
                                        unsafe = unsafe2;
                                    }
                                    break;
                                case 6:
                                case 13:
                                    i25 = i96;
                                    unsafe2 = unsafe7;
                                    i27 = i18 == true ? 1 : 0;
                                    i13 = -1;
                                    i14 = 0;
                                    i26 = i10;
                                    zzduVar2 = zzduVar6;
                                    if (z == 5) {
                                        iZzi = iZzj + 4;
                                        i23 |= i19;
                                        unsafe2.putInt(obj, j, zzdv.zzb(bArr, iZzj));
                                        i85 = i2;
                                        i3 = i3;
                                        iZzm = iZzi;
                                        zzduVar6 = zzduVar2;
                                        i93 = i27;
                                        i91 = i26;
                                        i94 = i24;
                                        i89 = i13;
                                        i90 = i25;
                                        i86 = 3;
                                        i92 = i23;
                                        unsafe7 = unsafe2;
                                        i88 = i14;
                                        i87 = 1;
                                    } else {
                                        i5 = i3;
                                        i12 = iZzj;
                                        i95 = i27;
                                        i15 = i26;
                                        i94 = i24;
                                        i16 = i25;
                                        i4 = 1;
                                        i11 = 3;
                                        this = zzgmVar4;
                                        i92 = i23;
                                        unsafe = unsafe2;
                                    }
                                    break;
                                case 7:
                                    i25 = i96;
                                    unsafe2 = unsafe7;
                                    i27 = i18 == true ? 1 : 0;
                                    i13 = -1;
                                    i14 = 0;
                                    i26 = i10;
                                    zzduVar2 = zzduVar6;
                                    if (z == 0) {
                                        i23 |= i19;
                                        iZzi = zzdv.zzl(bArr, iZzj, zzduVar2);
                                        if (zzduVar2.zzb != 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        zzhm.zzm(obj, j, z2);
                                        i85 = i2;
                                        i3 = i3;
                                        iZzm = iZzi;
                                        zzduVar6 = zzduVar2;
                                        i93 = i27;
                                        i91 = i26;
                                        i94 = i24;
                                        i89 = i13;
                                        i90 = i25;
                                        i86 = 3;
                                        i92 = i23;
                                        unsafe7 = unsafe2;
                                        i88 = i14;
                                        i87 = 1;
                                    } else {
                                        i5 = i3;
                                        i12 = iZzj;
                                        i95 = i27;
                                        i15 = i26;
                                        i94 = i24;
                                        i16 = i25;
                                        i4 = 1;
                                        i11 = 3;
                                        this = zzgmVar4;
                                        i92 = i23;
                                        unsafe = unsafe2;
                                    }
                                    break;
                                case 8:
                                    i25 = i96;
                                    unsafe2 = unsafe7;
                                    i27 = i18 == true ? 1 : 0;
                                    i13 = -1;
                                    i14 = 0;
                                    i26 = i10;
                                    zzduVar2 = zzduVar6;
                                    if (z == 2) {
                                        if ((i17 & 536870912) != 0) {
                                            i23 |= i19;
                                            iZzi = zzdv.zzg(bArr, iZzj, zzduVar2);
                                        } else {
                                            iZzi = zzdv.zzi(bArr, iZzj, zzduVar2);
                                            i29 = zzduVar2.zza;
                                            if (i29 >= 0) {
                                                throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            i23 |= i19;
                                            if (i29 == 0) {
                                                zzduVar2.zzc = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                                            } else {
                                                zzduVar2.zzc = new String(bArr, iZzi, i29, zzfm.zza);
                                                iZzi += i29;
                                            }
                                        }
                                        unsafe2.putObject(obj, j, zzduVar2.zzc);
                                        i85 = i2;
                                        i3 = i3;
                                        iZzm = iZzi;
                                        zzduVar6 = zzduVar2;
                                        i93 = i27;
                                        i91 = i26;
                                        i94 = i24;
                                        i89 = i13;
                                        i90 = i25;
                                        i86 = 3;
                                        i92 = i23;
                                        unsafe7 = unsafe2;
                                        i88 = i14;
                                        i87 = 1;
                                    } else {
                                        i5 = i3;
                                        i12 = iZzj;
                                        i95 = i27;
                                        i15 = i26;
                                        i94 = i24;
                                        i16 = i25;
                                        i4 = 1;
                                        i11 = 3;
                                        this = zzgmVar4;
                                        i92 = i23;
                                        unsafe = unsafe2;
                                    }
                                    break;
                                case 9:
                                    i25 = i96;
                                    unsafe2 = unsafe7;
                                    i27 = i18 == true ? 1 : 0;
                                    i13 = -1;
                                    i14 = 0;
                                    i26 = i10;
                                    zzduVar2 = zzduVar6;
                                    if (z == 2) {
                                        i28 = i23 | i19;
                                        Object objZzx = zzgmVar4.zzx(obj, i26);
                                        i85 = i2;
                                        int iZzn = zzdv.zzn(objZzx, zzgmVar4.zzv(i26), bArr, iZzj, i85, zzduVar);
                                        zzgmVar4.zzF(obj, i26, objZzx);
                                        iZzm = iZzn;
                                        zzduVar6 = zzduVar2;
                                        i93 = i27 == true ? 1 : 0;
                                        i91 = i26;
                                        i94 = i24;
                                        i89 = i13;
                                        i87 = 1;
                                        i86 = 3;
                                        i92 = i28;
                                        unsafe7 = unsafe2;
                                        i88 = i14;
                                        i90 = i25;
                                    } else {
                                        i5 = i3;
                                        i12 = iZzj;
                                        i95 = i27;
                                        i15 = i26;
                                        i94 = i24;
                                        i16 = i25;
                                        i4 = 1;
                                        i11 = 3;
                                        this = zzgmVar4;
                                        i92 = i23;
                                        unsafe = unsafe2;
                                    }
                                    break;
                                case 10:
                                    i25 = i96;
                                    unsafe2 = unsafe7;
                                    i27 = i18 == true ? 1 : 0;
                                    i13 = -1;
                                    i14 = 0;
                                    i26 = i10;
                                    zzduVar2 = zzduVar6;
                                    if (z == 2) {
                                        i23 |= i19;
                                        iZzi = zzdv.zza(bArr, iZzj, zzduVar2);
                                        unsafe2.putObject(obj, j, zzduVar2.zzc);
                                        i85 = i2;
                                        i3 = i3;
                                        iZzm = iZzi;
                                        zzduVar6 = zzduVar2;
                                        i93 = i27;
                                        i91 = i26;
                                        i94 = i24;
                                        i89 = i13;
                                        i90 = i25;
                                        i86 = 3;
                                        i92 = i23;
                                        unsafe7 = unsafe2;
                                        i88 = i14;
                                        i87 = 1;
                                    } else {
                                        i5 = i3;
                                        i12 = iZzj;
                                        i95 = i27;
                                        i15 = i26;
                                        i94 = i24;
                                        i16 = i25;
                                        i4 = 1;
                                        i11 = 3;
                                        this = zzgmVar4;
                                        i92 = i23;
                                        unsafe = unsafe2;
                                    }
                                    break;
                                case 12:
                                    i25 = i96;
                                    unsafe2 = unsafe7;
                                    i27 = i18 == true ? 1 : 0;
                                    i13 = -1;
                                    i14 = 0;
                                    i26 = i10;
                                    zzduVar2 = zzduVar6;
                                    if (z == 0) {
                                        iZzi = zzdv.zzi(bArr, iZzj, zzduVar2);
                                        i30 = zzduVar2.zza;
                                        zzfj zzfjVarZzu3 = zzgmVar4.zzu(i26);
                                        if ((i17 & Integer.MIN_VALUE) != 0 || zzfjVarZzu3 == null || zzfjVarZzu3.zza(i30)) {
                                            i23 |= i19;
                                            unsafe2.putInt(obj, j, i30);
                                        } else {
                                            zzd(obj).zzj(i27 == true ? 1 : 0, Long.valueOf(i30));
                                        }
                                        i85 = i2;
                                        i3 = i3;
                                        iZzm = iZzi;
                                        zzduVar6 = zzduVar2;
                                        i93 = i27;
                                        i91 = i26;
                                        i94 = i24;
                                        i89 = i13;
                                        i90 = i25;
                                        i86 = 3;
                                        i92 = i23;
                                        unsafe7 = unsafe2;
                                        i88 = i14;
                                        i87 = 1;
                                    } else {
                                        i5 = i3;
                                        i12 = iZzj;
                                        i95 = i27;
                                        i15 = i26;
                                        i94 = i24;
                                        i16 = i25;
                                        i4 = 1;
                                        i11 = 3;
                                        this = zzgmVar4;
                                        i92 = i23;
                                        unsafe = unsafe2;
                                    }
                                    break;
                                case 15:
                                    i25 = i96;
                                    unsafe3 = unsafe7;
                                    i27 = i18 == true ? 1 : 0;
                                    i13 = -1;
                                    i14 = 0;
                                    i26 = i10;
                                    zzduVar2 = zzduVar6;
                                    if (z == 0) {
                                        i23 |= i19;
                                        iZzi = zzdv.zzi(bArr, iZzj, zzduVar2);
                                        unsafe2 = unsafe3;
                                        unsafe2.putInt(obj, j, zzej.zzb(zzduVar2.zza));
                                        i85 = i2;
                                        i3 = i3;
                                        iZzm = iZzi;
                                        zzduVar6 = zzduVar2;
                                        i93 = i27;
                                        i91 = i26;
                                        i94 = i24;
                                        i89 = i13;
                                        i90 = i25;
                                        i86 = 3;
                                        i92 = i23;
                                        unsafe7 = unsafe2;
                                        i88 = i14;
                                        i87 = 1;
                                    } else {
                                        unsafe2 = unsafe3;
                                        i5 = i3;
                                        i12 = iZzj;
                                        i95 = i27;
                                        i15 = i26;
                                        i94 = i24;
                                        i16 = i25;
                                        i4 = 1;
                                        i11 = 3;
                                        this = zzgmVar4;
                                        i92 = i23;
                                        unsafe = unsafe2;
                                    }
                                    break;
                                case 16:
                                    i25 = i96;
                                    unsafe3 = unsafe7;
                                    i27 = i18 == true ? 1 : 0;
                                    i13 = -1;
                                    i14 = 0;
                                    i26 = i10;
                                    if (z == 0) {
                                        int i99 = i23 | i19;
                                        int iZzl5 = zzdv.zzl(bArr, iZzj, zzduVar6);
                                        unsafe3.putLong(obj, j, zzej.zzc(zzduVar6.zzb));
                                        i85 = i2;
                                        i3 = i3;
                                        iZzm = iZzl5;
                                        zzduVar6 = zzduVar6;
                                        i93 = i27 == true ? 1 : 0;
                                        i91 = i26;
                                        i94 = i24;
                                        i89 = -1;
                                        i88 = 0;
                                        unsafe7 = unsafe3;
                                        i90 = i25;
                                        i87 = 1;
                                        i86 = 3;
                                        i92 = i99;
                                    } else {
                                        zzduVar2 = zzduVar6;
                                        unsafe2 = unsafe3;
                                        i5 = i3;
                                        i12 = iZzj;
                                        i95 = i27;
                                        i15 = i26;
                                        i94 = i24;
                                        i16 = i25;
                                        i4 = 1;
                                        i11 = 3;
                                        this = zzgmVar4;
                                        i92 = i23;
                                        unsafe = unsafe2;
                                    }
                                    break;
                                default:
                                    i86 = 3;
                                    if (z == 3) {
                                        int i100 = i23 | i19;
                                        Object objZzx2 = zzgmVar4.zzx(obj, i10);
                                        int i101 = i10;
                                        iZzm = zzdv.zzm(objZzx2, zzgmVar4.zzv(i10), bArr, iZzj, i2, (i96 << 3) | 4, zzduVar);
                                        zzgmVar4.zzF(obj, i101, objZzx2);
                                        i85 = i2;
                                        i91 = i101;
                                        i93 = i18 == true ? 1 : 0;
                                        i94 = i24;
                                        i89 = -1;
                                        i88 = 0;
                                        unsafe7 = unsafe7;
                                        i90 = i96;
                                        i3 = i3;
                                        i92 = i100;
                                        i87 = 1;
                                    } else {
                                        i25 = i96;
                                        Unsafe unsafe8 = unsafe7;
                                        i13 = -1;
                                        i14 = 0;
                                        i26 = i10;
                                        zzduVar2 = zzduVar6;
                                        unsafe2 = unsafe8;
                                        i27 = i18 == true ? 1 : 0;
                                        i5 = i3;
                                        i12 = iZzj;
                                        i95 = i27;
                                        i15 = i26;
                                        i94 = i24;
                                        i16 = i25;
                                        i4 = 1;
                                        i11 = 3;
                                        this = zzgmVar4;
                                        i92 = i23;
                                        unsafe = unsafe2;
                                    }
                                    break;
                            }
                        } else {
                            i31 = i96;
                            unsafe4 = unsafe7;
                            i32 = i94;
                            i13 = -1;
                            i14 = 0;
                            i33 = i10;
                            if (iZzr == 27) {
                                i94 = i32;
                                if (iZzr <= 49) {
                                    j2 = i17;
                                    zzflVarZzd2 = (zzfl) unsafe4.getObject(obj, j);
                                    if (!zzflVarZzd2.zzc()) {
                                        int size3 = zzflVarZzd2.size();
                                        zzflVarZzd2 = zzflVarZzd2.zzd(size3 + size3);
                                        unsafe4.putObject(obj, j, zzflVarZzd2);
                                    }
                                    zzflVar = zzflVarZzd2;
                                    switch (iZzr) {
                                        case 18:
                                        case 35:
                                            unsafe6 = unsafe4;
                                            i95 = i18 == true ? 1 : 0;
                                            i15 = i33;
                                            iZzj = iZzj;
                                            this = zzgmVar4;
                                            i39 = i2;
                                            if (z == 2) {
                                                int i102 = zzdv.zza;
                                                zzepVar2 = (zzep) zzflVar;
                                                iZzi4 = zzdv.zzi(bArr, iZzj, zzduVar);
                                                i40 = zzduVar.zza;
                                                i41 = iZzi4 + i40;
                                                if (i41 <= bArr.length) {
                                                    throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzepVar2.zzg(zzepVar2.size() + (i40 / 8));
                                                while (iZzi4 < i41) {
                                                    zzepVar2.zzf(Double.longBitsToDouble(zzdv.zzo(bArr, iZzi4)));
                                                    iZzi4 += 8;
                                                }
                                                if (iZzi4 == i41) {
                                                    throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzduVar6 = zzduVar;
                                                iZzi2 = iZzi4;
                                                i87 = 1;
                                            } else {
                                                i87 = 1;
                                                if (z == 1) {
                                                    iZzi2 = iZzj + 8;
                                                    int i103 = zzdv.zza;
                                                    zzepVar = (zzep) zzflVar;
                                                    zzepVar.zzf(Double.longBitsToDouble(zzdv.zzo(bArr, iZzj)));
                                                    while (true) {
                                                        zzduVar6 = zzduVar;
                                                        if (iZzi2 < i39) {
                                                            iZzi3 = zzdv.zzi(bArr, iZzi2, zzduVar6);
                                                            if (i95 == zzduVar6.zza) {
                                                                zzepVar.zzf(Double.longBitsToDouble(zzdv.zzo(bArr, iZzi3)));
                                                                iZzi2 = iZzi3 + 8;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    zzduVar6 = zzduVar;
                                                    iZzi2 = iZzj;
                                                }
                                            }
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                            break;
                                        case 19:
                                        case 36:
                                            unsafe6 = unsafe4;
                                            i95 = i18 == true ? 1 : 0;
                                            i15 = i33;
                                            i42 = 1;
                                            iZzj = iZzj;
                                            zzduVar4 = zzduVar;
                                            this = zzgmVar4;
                                            i39 = i2;
                                            if (z == 2) {
                                                if (z == 5) {
                                                    iZzi5 = iZzj + 4;
                                                    int i104 = zzdv.zza;
                                                    zzezVar = (zzez) zzflVar;
                                                    zzezVar.zzf(Float.intBitsToFloat(zzdv.zzb(bArr, iZzj)));
                                                    while (iZzi5 < i39) {
                                                        iZzi6 = zzdv.zzi(bArr, iZzi5, zzduVar4);
                                                        if (i95 == zzduVar4.zza) {
                                                            zzezVar.zzf(Float.intBitsToFloat(zzdv.zzb(bArr, iZzi6)));
                                                            iZzi5 = iZzi6 + 4;
                                                        }
                                                    }
                                                }
                                                i87 = i42;
                                                zzduVar6 = zzduVar4;
                                                iZzi2 = iZzj;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            } else {
                                                int i105 = zzdv.zza;
                                                zzezVar2 = (zzez) zzflVar;
                                                iZzi5 = zzdv.zzi(bArr, iZzj, zzduVar4);
                                                i43 = zzduVar4.zza;
                                                i44 = iZzi5 + i43;
                                                if (i44 <= bArr.length) {
                                                    throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzezVar2.zzg(zzezVar2.size() + (i43 / 4));
                                                while (iZzi5 < i44) {
                                                    zzezVar2.zzf(Float.intBitsToFloat(zzdv.zzb(bArr, iZzi5)));
                                                    iZzi5 += 4;
                                                }
                                                if (iZzi5 != i44) {
                                                    throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            iZzi2 = iZzi5;
                                            i87 = i42;
                                            zzduVar6 = zzduVar4;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            unsafe6 = unsafe4;
                                            i95 = i18 == true ? 1 : 0;
                                            i15 = i33;
                                            i42 = 1;
                                            iZzj = iZzj;
                                            zzduVar4 = zzduVar;
                                            i45 = i31;
                                            this = zzgmVar4;
                                            i39 = i2;
                                            if (z == 2) {
                                                i31 = i45;
                                                if (z == 0) {
                                                    int i106 = zzdv.zza;
                                                    zzfyVar = (zzfy) zzflVar;
                                                    iZzi5 = zzdv.zzl(bArr, iZzj, zzduVar4);
                                                    zzfyVar.zzf(zzduVar4.zzb);
                                                    while (iZzi5 < i39) {
                                                        iZzi7 = zzdv.zzi(bArr, iZzi5, zzduVar4);
                                                        if (i95 == zzduVar4.zza) {
                                                            iZzi5 = zzdv.zzl(bArr, iZzi7, zzduVar4);
                                                            zzfyVar.zzf(zzduVar4.zzb);
                                                        } else {
                                                            iZzi2 = iZzi5;
                                                        }
                                                    }
                                                    iZzi2 = iZzi5;
                                                }
                                                i87 = i42;
                                                zzduVar6 = zzduVar4;
                                                iZzi2 = iZzj;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            } else {
                                                int i107 = zzdv.zza;
                                                zzfyVar2 = (zzfy) zzflVar;
                                                iZzi2 = zzdv.zzi(bArr, iZzj, zzduVar4);
                                                i46 = zzduVar4.zza + iZzi2;
                                                while (iZzi2 < i46) {
                                                    iZzi2 = zzdv.zzl(bArr, iZzi2, zzduVar4);
                                                    zzfyVar2.zzf(zzduVar4.zzb);
                                                    i45 = i45;
                                                }
                                                i31 = i45;
                                                if (iZzi2 != i46) {
                                                    throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            i87 = i42;
                                            zzduVar6 = zzduVar4;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            zzgmVar2 = zzgmVar4;
                                            unsafe6 = unsafe4;
                                            i47 = i18 == true ? 1 : 0;
                                            i15 = i33;
                                            i48 = i31;
                                            i49 = 1;
                                            i39 = i2;
                                            zzduVar4 = zzduVar;
                                            if (z == 2) {
                                                iZzi2 = zzdv.zzf(bArr, iZzj, zzflVar, zzduVar4);
                                                i31 = i48;
                                                i95 = i47;
                                                iZzj = iZzj;
                                                i87 = i49;
                                                this = zzgmVar2;
                                                zzduVar6 = zzduVar4;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            } else if (z == 0) {
                                                i95 = i47 == true ? 1 : 0;
                                                iZzj = iZzj;
                                                i42 = 1;
                                                iZzi2 = zzdv.zzk(i47 == true ? 1 : 0, bArr, iZzj, i2, zzflVar, zzduVar);
                                                this = zzgmVar2;
                                                i31 = i48;
                                                i87 = i42;
                                                zzduVar6 = zzduVar4;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            } else {
                                                i95 = i47 == true ? 1 : 0;
                                                i31 = i48;
                                                i87 = i49;
                                                this = zzgmVar2;
                                                zzduVar6 = zzduVar4;
                                                iZzi2 = iZzj;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            }
                                            break;
                                        case ConnectionResult.API_DISABLED /* 23 */:
                                        case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                                        case 40:
                                        case 46:
                                            zzgmVar2 = zzgmVar4;
                                            unsafe6 = unsafe4;
                                            i47 = i18 == true ? 1 : 0;
                                            i15 = i33;
                                            i48 = i31;
                                            i39 = i2;
                                            zzduVar4 = zzduVar;
                                            if (z == 2) {
                                                int i108 = zzdv.zza;
                                                zzfyVar4 = (zzfy) zzflVar;
                                                iZzi9 = zzdv.zzi(bArr, iZzj, zzduVar4);
                                                i50 = zzduVar4.zza;
                                                i51 = iZzi9 + i50;
                                                if (i51 <= bArr.length) {
                                                    throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzfyVar4.zzg(zzfyVar4.size() + (i50 / 8));
                                                while (iZzi9 < i51) {
                                                    zzfyVar4.zzf(zzdv.zzo(bArr, iZzi9));
                                                    iZzi9 += 8;
                                                }
                                                if (iZzi9 != i51) {
                                                    throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i31 = i48;
                                                iZzj = iZzj;
                                                this = zzgmVar2;
                                                iZzi2 = iZzi9;
                                                i87 = 1;
                                                i95 = i47;
                                                zzduVar6 = zzduVar4;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            } else {
                                                i49 = 1;
                                                if (z == 1) {
                                                    iZzi2 = iZzj + 8;
                                                    int i109 = zzdv.zza;
                                                    zzfyVar3 = (zzfy) zzflVar;
                                                    zzfyVar3.zzf(zzdv.zzo(bArr, iZzj));
                                                    while (iZzi2 < i39) {
                                                        iZzi8 = zzdv.zzi(bArr, iZzi2, zzduVar4);
                                                        if (i47 == zzduVar4.zza) {
                                                            i31 = i48;
                                                            i95 = i47;
                                                            iZzj = iZzj;
                                                            i87 = i49;
                                                            this = zzgmVar2;
                                                            zzduVar6 = zzduVar4;
                                                            if (iZzi2 != iZzj) {
                                                                i31 = i31;
                                                                i3 = i3;
                                                                i85 = i39;
                                                                zzgmVar4 = this;
                                                                i93 = i95 == true ? 1 : 0;
                                                                i89 = -1;
                                                                i88 = 0;
                                                                i90 = i31;
                                                                unsafe7 = unsafe6;
                                                                i91 = i15;
                                                                iZzm = iZzi2;
                                                                i86 = 3;
                                                            } else {
                                                                i31 = i31;
                                                                i5 = i3;
                                                                i4 = i87;
                                                                zzduVar2 = zzduVar6;
                                                                i16 = i31;
                                                                unsafe = unsafe6;
                                                                i11 = 3;
                                                                i12 = iZzi2;
                                                            }
                                                        } else {
                                                            zzfyVar3.zzf(zzdv.zzo(bArr, iZzi8));
                                                            iZzi2 = iZzi8 + 8;
                                                        }
                                                        break;
                                                    }
                                                    i31 = i48;
                                                    i95 = i47;
                                                    iZzj = iZzj;
                                                    i87 = i49;
                                                    this = zzgmVar2;
                                                    zzduVar6 = zzduVar4;
                                                    if (iZzi2 != iZzj) {
                                                        i31 = i31;
                                                        i3 = i3;
                                                        i85 = i39;
                                                        zzgmVar4 = this;
                                                        i93 = i95 == true ? 1 : 0;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i90 = i31;
                                                        unsafe7 = unsafe6;
                                                        i91 = i15;
                                                        iZzm = iZzi2;
                                                        i86 = 3;
                                                    } else {
                                                        i31 = i31;
                                                        i5 = i3;
                                                        i4 = i87;
                                                        zzduVar2 = zzduVar6;
                                                        i16 = i31;
                                                        unsafe = unsafe6;
                                                        i11 = 3;
                                                        i12 = iZzi2;
                                                    }
                                                } else {
                                                    i31 = i48;
                                                    i95 = i47 == true ? 1 : 0;
                                                    i87 = i49;
                                                    this = zzgmVar2;
                                                    zzduVar6 = zzduVar4;
                                                    iZzi2 = iZzj;
                                                    if (iZzi2 != iZzj) {
                                                        i31 = i31;
                                                        i3 = i3;
                                                        i85 = i39;
                                                        zzgmVar4 = this;
                                                        i93 = i95 == true ? 1 : 0;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i90 = i31;
                                                        unsafe7 = unsafe6;
                                                        i91 = i15;
                                                        iZzm = iZzi2;
                                                        i86 = 3;
                                                    } else {
                                                        i31 = i31;
                                                        i5 = i3;
                                                        i4 = i87;
                                                        zzduVar2 = zzduVar6;
                                                        i16 = i31;
                                                        unsafe = unsafe6;
                                                        i11 = 3;
                                                        i12 = iZzi2;
                                                    }
                                                }
                                            }
                                            break;
                                        case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                                        case 31:
                                        case 41:
                                        case 45:
                                            zzgmVar2 = zzgmVar4;
                                            unsafe6 = unsafe4;
                                            i47 = i18 == true ? 1 : 0;
                                            i15 = i33;
                                            i48 = i31;
                                            i39 = i2;
                                            zzduVar4 = zzduVar;
                                            if (z == 2) {
                                                if (z == 5) {
                                                    iZzi2 = iZzj + 4;
                                                    int i110 = zzdv.zza;
                                                    zzfhVar = (zzfh) zzflVar;
                                                    zzfhVar.zzg(zzdv.zzb(bArr, iZzj));
                                                    while (iZzi2 < i39) {
                                                        iZzi10 = zzdv.zzi(bArr, iZzi2, zzduVar4);
                                                        if (i47 == zzduVar4.zza) {
                                                            i31 = i48;
                                                            i95 = i47 == true ? 1 : 0;
                                                            this = zzgmVar2;
                                                            zzduVar6 = zzduVar4;
                                                            i87 = 1;
                                                            if (iZzi2 != iZzj) {
                                                                i31 = i31;
                                                                i3 = i3;
                                                                i85 = i39;
                                                                zzgmVar4 = this;
                                                                i93 = i95 == true ? 1 : 0;
                                                                i89 = -1;
                                                                i88 = 0;
                                                                i90 = i31;
                                                                unsafe7 = unsafe6;
                                                                i91 = i15;
                                                                iZzm = iZzi2;
                                                                i86 = 3;
                                                            } else {
                                                                i31 = i31;
                                                                i5 = i3;
                                                                i4 = i87;
                                                                zzduVar2 = zzduVar6;
                                                                i16 = i31;
                                                                unsafe = unsafe6;
                                                                i11 = 3;
                                                                i12 = iZzi2;
                                                            }
                                                        } else {
                                                            zzfhVar.zzg(zzdv.zzb(bArr, iZzi10));
                                                            iZzi2 = iZzi10 + 4;
                                                        }
                                                        break;
                                                    }
                                                    i31 = i48;
                                                    i95 = i47 == true ? 1 : 0;
                                                    this = zzgmVar2;
                                                    zzduVar6 = zzduVar4;
                                                    i87 = 1;
                                                    if (iZzi2 != iZzj) {
                                                        i31 = i31;
                                                        i3 = i3;
                                                        i85 = i39;
                                                        zzgmVar4 = this;
                                                        i93 = i95 == true ? 1 : 0;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i90 = i31;
                                                        unsafe7 = unsafe6;
                                                        i91 = i15;
                                                        iZzm = iZzi2;
                                                        i86 = 3;
                                                    } else {
                                                        i31 = i31;
                                                        i5 = i3;
                                                        i4 = i87;
                                                        zzduVar2 = zzduVar6;
                                                        i16 = i31;
                                                        unsafe = unsafe6;
                                                        i11 = 3;
                                                        i12 = iZzi2;
                                                    }
                                                }
                                                i31 = i48;
                                                i95 = i47;
                                                iZzj = iZzj;
                                                this = zzgmVar2;
                                                zzduVar6 = zzduVar4;
                                                i87 = 1;
                                                iZzi2 = iZzj;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                                break;
                                            } else {
                                                int i111 = zzdv.zza;
                                                zzfhVar2 = (zzfh) zzflVar;
                                                iZzi9 = zzdv.zzi(bArr, iZzj, zzduVar4);
                                                i52 = zzduVar4.zza;
                                                i53 = iZzi9 + i52;
                                                if (i53 <= bArr.length) {
                                                    throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                zzfhVar2.zzh(zzfhVar2.size() + (i52 / 4));
                                                while (iZzi9 < i53) {
                                                    zzfhVar2.zzg(zzdv.zzb(bArr, iZzi9));
                                                    iZzi9 += 4;
                                                }
                                                if (iZzi9 != i53) {
                                                    throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i31 = i48;
                                                iZzj = iZzj;
                                                this = zzgmVar2;
                                                iZzi2 = iZzi9;
                                                i87 = 1;
                                                i95 = i47;
                                                zzduVar6 = zzduVar4;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            zzgmVar2 = zzgmVar4;
                                            unsafe6 = unsafe4;
                                            i47 = i18 == true ? 1 : 0;
                                            i15 = i33;
                                            i48 = i31;
                                            i39 = i2;
                                            zzduVar4 = zzduVar;
                                            if (z == 2) {
                                                if (z == 0) {
                                                    int i112 = zzdv.zza;
                                                    zzdwVar = (zzdw) zzflVar;
                                                    iZzl = zzdv.zzl(bArr, iZzj, zzduVar4);
                                                    if (zzduVar4.zzb != 0) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    zzdwVar.zze(z3);
                                                    while (iZzl < i39) {
                                                        iZzi11 = zzdv.zzi(bArr, iZzl, zzduVar4);
                                                        if (i47 == zzduVar4.zza) {
                                                            i31 = i48;
                                                            i95 = i47 == true ? 1 : 0;
                                                            iZzi2 = iZzl;
                                                            this = zzgmVar2;
                                                            zzduVar6 = zzduVar4;
                                                            i87 = 1;
                                                            if (iZzi2 != iZzj) {
                                                                i31 = i31;
                                                                i3 = i3;
                                                                i85 = i39;
                                                                zzgmVar4 = this;
                                                                i93 = i95 == true ? 1 : 0;
                                                                i89 = -1;
                                                                i88 = 0;
                                                                i90 = i31;
                                                                unsafe7 = unsafe6;
                                                                i91 = i15;
                                                                iZzm = iZzi2;
                                                                i86 = 3;
                                                            } else {
                                                                i31 = i31;
                                                                i5 = i3;
                                                                i4 = i87;
                                                                zzduVar2 = zzduVar6;
                                                                i16 = i31;
                                                                unsafe = unsafe6;
                                                                i11 = 3;
                                                                i12 = iZzi2;
                                                            }
                                                        } else {
                                                            iZzl = zzdv.zzl(bArr, iZzi11, zzduVar4);
                                                            if (zzduVar4.zzb != 0) {
                                                                z4 = true;
                                                            } else {
                                                                z4 = false;
                                                            }
                                                            zzdwVar.zze(z4);
                                                        }
                                                        break;
                                                    }
                                                    i31 = i48;
                                                    i95 = i47 == true ? 1 : 0;
                                                    iZzi2 = iZzl;
                                                    this = zzgmVar2;
                                                    zzduVar6 = zzduVar4;
                                                    i87 = 1;
                                                    if (iZzi2 != iZzj) {
                                                        i31 = i31;
                                                        i3 = i3;
                                                        i85 = i39;
                                                        zzgmVar4 = this;
                                                        i93 = i95 == true ? 1 : 0;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i90 = i31;
                                                        unsafe7 = unsafe6;
                                                        i91 = i15;
                                                        iZzm = iZzi2;
                                                        i86 = 3;
                                                    } else {
                                                        i31 = i31;
                                                        i5 = i3;
                                                        i4 = i87;
                                                        zzduVar2 = zzduVar6;
                                                        i16 = i31;
                                                        unsafe = unsafe6;
                                                        i11 = 3;
                                                        i12 = iZzi2;
                                                    }
                                                }
                                                i31 = i48;
                                                i95 = i47;
                                                iZzj = iZzj;
                                                this = zzgmVar2;
                                                zzduVar6 = zzduVar4;
                                                i87 = 1;
                                                iZzi2 = iZzj;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                                break;
                                            } else {
                                                int i113 = zzdv.zza;
                                                zzdwVar2 = (zzdw) zzflVar;
                                                iZzi9 = zzdv.zzi(bArr, iZzj, zzduVar4);
                                                i54 = zzduVar4.zza + iZzi9;
                                                while (iZzi9 < i54) {
                                                    iZzi9 = zzdv.zzl(bArr, iZzi9, zzduVar4);
                                                    if (zzduVar4.zzb != 0) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    zzdwVar2.zze(z5);
                                                }
                                                if (iZzi9 != i54) {
                                                    throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i31 = i48;
                                                iZzj = iZzj;
                                                this = zzgmVar2;
                                                iZzi2 = iZzi9;
                                                i87 = 1;
                                                i95 = i47;
                                                zzduVar6 = zzduVar4;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            }
                                            break;
                                        case 26:
                                            zzgmVar2 = zzgmVar4;
                                            unsafe6 = unsafe4;
                                            i47 = i18 == true ? 1 : 0;
                                            i15 = i33;
                                            i39 = i2;
                                            zzduVar4 = zzduVar;
                                            i48 = i31;
                                            if (z == 2) {
                                                if ((536870912 & j2) == 0) {
                                                    iZzi9 = zzdv.zzi(bArr, iZzj, zzduVar4);
                                                    i59 = zzduVar4.zza;
                                                    if (i59 >= 0) {
                                                        throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i59 == 0) {
                                                        objArr = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                                                        zzflVar2 = zzflVar;
                                                        zzflVar2.add(objArr);
                                                    } else {
                                                        objArr = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                                                        zzflVar2 = zzflVar;
                                                        zzflVar2.add(new String(bArr, iZzi9, i59, zzfm.zza));
                                                        iZzi9 += i59;
                                                    }
                                                    while (iZzi9 < i39) {
                                                        iZzi13 = zzdv.zzi(bArr, iZzi9, zzduVar4);
                                                        if (i47 == zzduVar4.zza) {
                                                            iZzi9 = zzdv.zzi(bArr, iZzi13, zzduVar4);
                                                            i60 = zzduVar4.zza;
                                                            if (i60 >= 0) {
                                                                throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i60 == 0) {
                                                                zzflVar2.add(objArr);
                                                            } else {
                                                                zzflVar2.add(new String(bArr, iZzi9, i60, zzfm.zza));
                                                                iZzi9 += i60;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    iZzi9 = zzdv.zzi(bArr, iZzj, zzduVar4);
                                                    i55 = zzduVar4.zza;
                                                    if (i55 >= 0) {
                                                        throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i55 == 0) {
                                                        zzflVar.add(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                                    } else {
                                                        i56 = iZzi9 + i55;
                                                        if (zzhp.zzd(bArr, iZzi9, i56)) {
                                                            throw new zzfo("Protocol message had invalid UTF-8.");
                                                        }
                                                        zzflVar.add(new String(bArr, iZzi9, i55, zzfm.zza));
                                                        iZzi9 = i56;
                                                    }
                                                    while (iZzi9 < i39) {
                                                        iZzi12 = zzdv.zzi(bArr, iZzi9, zzduVar4);
                                                        if (i47 == zzduVar4.zza) {
                                                            iZzi9 = zzdv.zzi(bArr, iZzi12, zzduVar4);
                                                            i57 = zzduVar4.zza;
                                                            if (i57 >= 0) {
                                                                throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i57 == 0) {
                                                                zzflVar.add(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                                            } else {
                                                                i58 = iZzi9 + i57;
                                                                if (zzhp.zzd(bArr, iZzi9, i58)) {
                                                                    throw new zzfo("Protocol message had invalid UTF-8.");
                                                                }
                                                                zzflVar.add(new String(bArr, iZzi9, i57, zzfm.zza));
                                                                iZzi9 = i58;
                                                            }
                                                        }
                                                    }
                                                }
                                                i31 = i48;
                                                iZzj = iZzj;
                                                this = zzgmVar2;
                                                iZzi2 = iZzi9;
                                                i87 = 1;
                                                i95 = i47;
                                                zzduVar6 = zzduVar4;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            }
                                            i31 = i48;
                                            i95 = i47;
                                            iZzj = iZzj;
                                            this = zzgmVar2;
                                            zzduVar6 = zzduVar4;
                                            i87 = 1;
                                            iZzi2 = iZzj;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                            break;
                                        case 27:
                                            unsafe6 = unsafe4;
                                            i61 = iZzj;
                                            if (z == 2) {
                                                i39 = i2;
                                                i15 = i33;
                                                iZzj = i61;
                                                this = this;
                                                i87 = 1;
                                                zzduVar6 = zzduVar;
                                                iZzi2 = zzdv.zze(zzv(i33), i18 == true ? 1 : 0, bArr, i61, i2, zzflVar, zzduVar);
                                                i95 = i18 == true ? 1 : 0;
                                            } else {
                                                i39 = i2;
                                                i15 = i33;
                                                this = this;
                                                i31 = i31;
                                                i95 = i18 == true ? 1 : 0;
                                                zzduVar6 = zzduVar;
                                                iZzj = i61;
                                                i87 = 1;
                                                iZzi2 = iZzj;
                                            }
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                            break;
                                        case 28:
                                            i62 = i2;
                                            unsafe6 = unsafe4;
                                            i63 = iZzj;
                                            i64 = i31;
                                            i65 = 1;
                                            if (z == 2) {
                                                iZzi2 = zzdv.zzi(bArr, i63, zzduVar);
                                                i66 = zzduVar.zza;
                                                if (i66 >= 0) {
                                                    throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i66 <= bArr.length - iZzi2) {
                                                    throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i66 == 0) {
                                                    zzflVar.add(zzeg.zza);
                                                } else {
                                                    zzflVar.add(zzeg.zzk(bArr, iZzi2, i66));
                                                    iZzi2 += i66;
                                                }
                                                while (iZzi2 < i62) {
                                                    iZzi14 = zzdv.zzi(bArr, iZzi2, zzduVar);
                                                    if (i18 == zzduVar.zza) {
                                                        i31 = i64;
                                                        zzduVar6 = zzduVar;
                                                        i15 = i33;
                                                        i87 = i65;
                                                        i39 = i62;
                                                        i95 = i18 == true ? 1 : 0;
                                                        iZzj = i63;
                                                        if (iZzi2 != iZzj) {
                                                            i31 = i31;
                                                            i3 = i3;
                                                            i85 = i39;
                                                            zzgmVar4 = this;
                                                            i93 = i95 == true ? 1 : 0;
                                                            i89 = -1;
                                                            i88 = 0;
                                                            i90 = i31;
                                                            unsafe7 = unsafe6;
                                                            i91 = i15;
                                                            iZzm = iZzi2;
                                                            i86 = 3;
                                                        } else {
                                                            i31 = i31;
                                                            i5 = i3;
                                                            i4 = i87;
                                                            zzduVar2 = zzduVar6;
                                                            i16 = i31;
                                                            unsafe = unsafe6;
                                                            i11 = 3;
                                                            i12 = iZzi2;
                                                        }
                                                        break;
                                                    } else {
                                                        iZzi2 = zzdv.zzi(bArr, iZzi14, zzduVar);
                                                        i67 = zzduVar.zza;
                                                        if (i67 >= 0) {
                                                            throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i67 <= bArr.length - iZzi2) {
                                                            throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i67 == 0) {
                                                            zzflVar.add(zzeg.zza);
                                                        } else {
                                                            zzflVar.add(zzeg.zzk(bArr, iZzi2, i67));
                                                            iZzi2 += i67;
                                                        }
                                                    }
                                                }
                                                i31 = i64;
                                                zzduVar6 = zzduVar;
                                                i15 = i33;
                                                i87 = i65;
                                                i39 = i62;
                                                i95 = i18 == true ? 1 : 0;
                                                iZzj = i63;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            } else {
                                                this = this;
                                                i31 = i64;
                                                zzduVar6 = zzduVar;
                                                i15 = i33;
                                                i87 = 1;
                                                i39 = i62;
                                                i95 = i18 == true ? 1 : 0;
                                                iZzj = i63;
                                                iZzi2 = iZzj;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            i62 = i2;
                                            unsafe6 = unsafe4;
                                            i63 = iZzj;
                                            if (z == 2) {
                                                iZzk = zzdv.zzf(bArr, i63, zzflVar, zzduVar);
                                            } else if (z == 0) {
                                                this = this;
                                                i39 = i62;
                                                i95 = i18 == true ? 1 : 0;
                                                zzduVar6 = zzduVar;
                                                iZzj = i63;
                                                i15 = i33;
                                                i87 = 1;
                                                iZzi2 = iZzj;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            } else {
                                                iZzk = zzdv.zzk(i18 == true ? 1 : 0, bArr, i63, i2, zzflVar, zzduVar);
                                            }
                                            zzfjVarZzu = zzgmVar4.zzu(i33);
                                            zzhfVar = zzgmVar4.zzl;
                                            int i114 = zzgv.zza;
                                            if (zzfjVarZzu != null) {
                                                i68 = iZzk;
                                                i64 = i31;
                                                i65 = 1;
                                            } else if (zzflVar != null) {
                                                size2 = zzflVar.size();
                                                objZzo2 = null;
                                                i69 = 0;
                                                i70 = 0;
                                                while (i69 < size2) {
                                                    int i115 = iZzk;
                                                    num = (Integer) zzflVar.get(i69);
                                                    iIntValue2 = num.intValue();
                                                    if (zzfjVarZzu.zza(iIntValue2)) {
                                                        if (i69 != i70) {
                                                            zzflVar.set(i70, num);
                                                        }
                                                        i70++;
                                                        i72 = 1;
                                                        i71 = i31;
                                                    } else {
                                                        i71 = i31;
                                                        objZzo2 = zzgv.zzo(obj, i71, iIntValue2, objZzo2, zzhfVar);
                                                        i72 = 1;
                                                    }
                                                    i69 += i72;
                                                    i31 = i71;
                                                    iZzk = i115;
                                                }
                                                i68 = iZzk;
                                                i64 = i31;
                                                i65 = 1;
                                                if (i70 != size2) {
                                                    zzflVar.subList(i70, size2).clear();
                                                }
                                            } else {
                                                i68 = iZzk;
                                                i64 = i31;
                                                i65 = 1;
                                                it = zzflVar.iterator();
                                                objZzo = null;
                                                while (it.hasNext()) {
                                                    iIntValue = ((Integer) it.next()).intValue();
                                                    if (!zzfjVarZzu.zza(iIntValue)) {
                                                        objZzo = zzgv.zzo(obj, i64, iIntValue, objZzo, zzhfVar);
                                                        it.remove();
                                                    }
                                                }
                                            }
                                            iZzi2 = i68;
                                            i31 = i64;
                                            zzduVar6 = zzduVar;
                                            i15 = i33;
                                            i87 = i65;
                                            i39 = i62;
                                            i95 = i18 == true ? 1 : 0;
                                            iZzj = i63;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            i62 = i2;
                                            unsafe6 = unsafe4;
                                            i63 = iZzj;
                                            if (z == 2) {
                                                if (z == 0) {
                                                    int i116 = zzdv.zza;
                                                    zzfhVar3 = (zzfh) zzflVar;
                                                    iZzi15 = zzdv.zzi(bArr, i63, zzduVar);
                                                    zzfhVar3.zzg(zzej.zzb(zzduVar.zza));
                                                    while (iZzi15 < i62) {
                                                        iZzi16 = zzdv.zzi(bArr, iZzi15, zzduVar);
                                                        if (i18 == zzduVar.zza) {
                                                            iZzi15 = zzdv.zzi(bArr, iZzi16, zzduVar);
                                                            zzfhVar3.zzg(zzej.zzb(zzduVar.zza));
                                                        }
                                                    }
                                                }
                                                this = zzgmVar4;
                                                i39 = i62;
                                                i95 = i18 == true ? 1 : 0;
                                                zzduVar6 = zzduVar;
                                                iZzj = i63;
                                                i15 = i33;
                                                i87 = 1;
                                                iZzi2 = iZzj;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            } else {
                                                int i117 = zzdv.zza;
                                                zzfhVar4 = (zzfh) zzflVar;
                                                iZzi15 = zzdv.zzi(bArr, i63, zzduVar);
                                                i73 = zzduVar.zza + iZzi15;
                                                while (iZzi15 < i73) {
                                                    iZzi15 = zzdv.zzi(bArr, iZzi15, zzduVar);
                                                    zzfhVar4.zzg(zzej.zzb(zzduVar.zza));
                                                }
                                                if (iZzi15 != i73) {
                                                    throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            this = zzgmVar4;
                                            iZzi2 = iZzi15;
                                            i39 = i62;
                                            i95 = i18 == true ? 1 : 0;
                                            zzduVar6 = zzduVar;
                                            iZzj = i63;
                                            i15 = i33;
                                            i87 = 1;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            i62 = i2;
                                            unsafe6 = unsafe4;
                                            i63 = iZzj;
                                            if (z == 2) {
                                                if (z == 0) {
                                                    int i118 = zzdv.zza;
                                                    zzfyVar5 = (zzfy) zzflVar;
                                                    iZzi15 = zzdv.zzl(bArr, i63, zzduVar);
                                                    zzfyVar5.zzf(zzej.zzc(zzduVar.zzb));
                                                    while (iZzi15 < i62) {
                                                        iZzi17 = zzdv.zzi(bArr, iZzi15, zzduVar);
                                                        if (i18 == zzduVar.zza) {
                                                            iZzi15 = zzdv.zzl(bArr, iZzi17, zzduVar);
                                                            zzfyVar5.zzf(zzej.zzc(zzduVar.zzb));
                                                        }
                                                    }
                                                }
                                                this = zzgmVar4;
                                                i39 = i62;
                                                i95 = i18 == true ? 1 : 0;
                                                zzduVar6 = zzduVar;
                                                iZzj = i63;
                                                i15 = i33;
                                                i87 = 1;
                                                iZzi2 = iZzj;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            } else {
                                                int i119 = zzdv.zza;
                                                zzfyVar6 = (zzfy) zzflVar;
                                                iZzi15 = zzdv.zzi(bArr, i63, zzduVar);
                                                i74 = zzduVar.zza + iZzi15;
                                                while (iZzi15 < i74) {
                                                    iZzi15 = zzdv.zzl(bArr, iZzi15, zzduVar);
                                                    zzfyVar6.zzf(zzej.zzc(zzduVar.zzb));
                                                }
                                                if (iZzi15 != i74) {
                                                    throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            }
                                            this = zzgmVar4;
                                            iZzi2 = iZzi15;
                                            i39 = i62;
                                            i95 = i18 == true ? 1 : 0;
                                            zzduVar6 = zzduVar;
                                            iZzj = i63;
                                            i15 = i33;
                                            i87 = 1;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                            break;
                                        default:
                                            if (z == 3) {
                                                i75 = ((i18 == true ? 1 : 0) & (-8)) | 4;
                                                zzgtVarZzv = zzgmVar4.zzv(i33);
                                                i63 = iZzj;
                                                unsafe6 = unsafe4;
                                                iZzi15 = zzdv.zzc(zzgtVarZzv, bArr, iZzj, i2, i75, zzduVar);
                                                zzflVar.add(zzduVar.zzc);
                                                i76 = i2;
                                                while (iZzi15 < i76) {
                                                    iZzi18 = zzdv.zzi(bArr, iZzi15, zzduVar);
                                                    if (i18 == zzduVar.zza) {
                                                        i62 = i76;
                                                        this = zzgmVar4;
                                                        iZzi2 = iZzi15;
                                                        i39 = i62;
                                                        i95 = i18 == true ? 1 : 0;
                                                        zzduVar6 = zzduVar;
                                                        iZzj = i63;
                                                        i15 = i33;
                                                        i87 = 1;
                                                        if (iZzi2 != iZzj) {
                                                            i31 = i31;
                                                            i3 = i3;
                                                            i85 = i39;
                                                            zzgmVar4 = this;
                                                            i93 = i95 == true ? 1 : 0;
                                                            i89 = -1;
                                                            i88 = 0;
                                                            i90 = i31;
                                                            unsafe7 = unsafe6;
                                                            i91 = i15;
                                                            iZzm = iZzi2;
                                                            i86 = 3;
                                                        } else {
                                                            i31 = i31;
                                                            i5 = i3;
                                                            i4 = i87;
                                                            zzduVar2 = zzduVar6;
                                                            i16 = i31;
                                                            unsafe = unsafe6;
                                                            i11 = 3;
                                                            i12 = iZzi2;
                                                        }
                                                    } else {
                                                        iZzi15 = zzdv.zzc(zzgtVarZzv, bArr, iZzi18, i2, i75, zzduVar);
                                                        zzflVar.add(zzduVar.zzc);
                                                        i76 = i76;
                                                        i75 = i75;
                                                    }
                                                    break;
                                                }
                                                i62 = i76;
                                                this = zzgmVar4;
                                                iZzi2 = iZzi15;
                                                i39 = i62;
                                                i95 = i18 == true ? 1 : 0;
                                                zzduVar6 = zzduVar;
                                                iZzj = i63;
                                                i15 = i33;
                                                i87 = 1;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            } else {
                                                unsafe6 = unsafe4;
                                                i95 = i18 == true ? 1 : 0;
                                                zzduVar6 = zzduVar;
                                                i15 = i33;
                                                i87 = 1;
                                                iZzj = iZzj;
                                                this = zzgmVar4;
                                                i39 = i2;
                                                iZzi2 = iZzj;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    zzduVar3 = zzduVar;
                                    i36 = 1;
                                    i37 = iZzj;
                                    this = zzgmVar4;
                                    i34 = i18 == true ? 1 : 0;
                                    if (iZzr == 50) {
                                        unsafe = unsafe4;
                                        j3 = iArr[i33 + 2] & 1048575;
                                        switch (iZzr) {
                                            case 51:
                                                zzduVar2 = zzduVar;
                                                i77 = i34 == true ? 1 : 0;
                                                i15 = i33;
                                                i78 = i37;
                                                i16 = i31;
                                                i4 = 1;
                                                i11 = 3;
                                                this = this;
                                                if (z == 1) {
                                                    iZzl2 = i78 + 8;
                                                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zzdv.zzo(bArr, i78))));
                                                    unsafe.putInt(obj, j3, i16);
                                                    iZzm = iZzl2;
                                                } else {
                                                    iZzm = i78;
                                                }
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                                break;
                                            case 52:
                                                zzduVar2 = zzduVar;
                                                i77 = i34 == true ? 1 : 0;
                                                i15 = i33;
                                                i78 = i37;
                                                i16 = i31;
                                                i4 = 1;
                                                i11 = 3;
                                                this = this;
                                                if (z == 5) {
                                                    iZzl2 = i78 + 4;
                                                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zzdv.zzb(bArr, i78))));
                                                    unsafe.putInt(obj, j3, i16);
                                                    iZzm = iZzl2;
                                                } else {
                                                    iZzm = i78;
                                                }
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                zzduVar2 = zzduVar;
                                                i77 = i34 == true ? 1 : 0;
                                                i15 = i33;
                                                i78 = i37;
                                                i16 = i31;
                                                i4 = 1;
                                                i11 = 3;
                                                this = this;
                                                if (z == 0) {
                                                    iZzl2 = zzdv.zzl(bArr, i78, zzduVar2);
                                                    unsafe.putObject(obj, j, Long.valueOf(zzduVar2.zzb));
                                                    unsafe.putInt(obj, j3, i16);
                                                    iZzm = iZzl2;
                                                } else {
                                                    iZzm = i78;
                                                }
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                zzduVar2 = zzduVar;
                                                i77 = i34 == true ? 1 : 0;
                                                i15 = i33;
                                                i78 = i37;
                                                i16 = i31;
                                                i4 = 1;
                                                i11 = 3;
                                                this = this;
                                                if (z == 0) {
                                                    iZzl2 = zzdv.zzi(bArr, i78, zzduVar2);
                                                    unsafe.putObject(obj, j, Integer.valueOf(zzduVar2.zza));
                                                    unsafe.putInt(obj, j3, i16);
                                                    iZzm = iZzl2;
                                                } else {
                                                    iZzm = i78;
                                                }
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                                break;
                                            case 56:
                                            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                                zzduVar2 = zzduVar;
                                                i77 = i34 == true ? 1 : 0;
                                                i15 = i33;
                                                i78 = i37;
                                                i16 = i31;
                                                i4 = 1;
                                                i11 = 3;
                                                this = this;
                                                if (z == 1) {
                                                    iZzl2 = i78 + 8;
                                                    unsafe.putObject(obj, j, Long.valueOf(zzdv.zzo(bArr, i78)));
                                                    unsafe.putInt(obj, j3, i16);
                                                    iZzm = iZzl2;
                                                } else {
                                                    iZzm = i78;
                                                }
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                                break;
                                            case 57:
                                            case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                                                zzduVar2 = zzduVar;
                                                i77 = i34 == true ? 1 : 0;
                                                i15 = i33;
                                                i78 = i37;
                                                i16 = i31;
                                                i11 = 3;
                                                this = this;
                                                if (z == 5) {
                                                    iZzl3 = i78 + 4;
                                                    unsafe.putObject(obj, j, Integer.valueOf(zzdv.zzb(bArr, i78)));
                                                    unsafe.putInt(obj, j3, i16);
                                                    iZzm = iZzl3;
                                                    i4 = 1;
                                                    if (iZzm != i78) {
                                                        i78 = i78;
                                                        i85 = i2;
                                                        i3 = i3;
                                                        unsafe7 = unsafe;
                                                        zzgmVar4 = this;
                                                        zzduVar6 = zzduVar2;
                                                        i87 = i4;
                                                        i90 = i16;
                                                        i86 = i11;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i93 = i77;
                                                        i91 = i15;
                                                    } else {
                                                        i78 = i78;
                                                        i5 = i3;
                                                        i12 = iZzm;
                                                        i95 = i77;
                                                    }
                                                }
                                                i4 = 1;
                                                iZzm = i78;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                                break;
                                            case 58:
                                                zzduVar2 = zzduVar;
                                                i77 = i34 == true ? 1 : 0;
                                                i15 = i33;
                                                i78 = i37;
                                                i16 = i31;
                                                i11 = 3;
                                                this = this;
                                                if (z == 0) {
                                                    iZzl3 = zzdv.zzl(bArr, i78, zzduVar2);
                                                    if (zzduVar2.zzb != 0) {
                                                        z6 = true;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    unsafe.putObject(obj, j, Boolean.valueOf(z6));
                                                    unsafe.putInt(obj, j3, i16);
                                                    iZzm = iZzl3;
                                                    i4 = 1;
                                                    if (iZzm != i78) {
                                                        i78 = i78;
                                                        i85 = i2;
                                                        i3 = i3;
                                                        unsafe7 = unsafe;
                                                        zzgmVar4 = this;
                                                        zzduVar6 = zzduVar2;
                                                        i87 = i4;
                                                        i90 = i16;
                                                        i86 = i11;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i93 = i77;
                                                        i91 = i15;
                                                    } else {
                                                        i78 = i78;
                                                        i5 = i3;
                                                        i12 = iZzm;
                                                        i95 = i77;
                                                    }
                                                }
                                                i4 = 1;
                                                iZzm = i78;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                                break;
                                            case 59:
                                                i77 = i34 == true ? 1 : 0;
                                                i15 = i33;
                                                i78 = i37;
                                                i16 = i31;
                                                i11 = 3;
                                                this = this;
                                                if (z == 2) {
                                                    iZzi19 = zzdv.zzi(bArr, i78, zzduVar);
                                                    i79 = zzduVar.zza;
                                                    if (i79 == 0) {
                                                        unsafe.putObject(obj, j, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                                    } else {
                                                        i80 = iZzi19 + i79;
                                                        if ((i17 & 536870912) == 0 && !zzhp.zzd(bArr, iZzi19, i80)) {
                                                            throw new zzfo("Protocol message had invalid UTF-8.");
                                                        }
                                                        unsafe.putObject(obj, j, new String(bArr, iZzi19, i79, zzfm.zza));
                                                        iZzi19 = i80;
                                                    }
                                                    unsafe.putInt(obj, j3, i16);
                                                    iZzm = iZzi19;
                                                    zzduVar2 = zzduVar;
                                                    i4 = 1;
                                                    if (iZzm != i78) {
                                                        i78 = i78;
                                                        i85 = i2;
                                                        i3 = i3;
                                                        unsafe7 = unsafe;
                                                        zzgmVar4 = this;
                                                        zzduVar6 = zzduVar2;
                                                        i87 = i4;
                                                        i90 = i16;
                                                        i86 = i11;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i93 = i77;
                                                        i91 = i15;
                                                    } else {
                                                        i78 = i78;
                                                        i5 = i3;
                                                        i12 = iZzm;
                                                        i95 = i77;
                                                    }
                                                } else {
                                                    zzduVar2 = zzduVar;
                                                    i4 = 1;
                                                    iZzm = i78;
                                                    if (iZzm != i78) {
                                                        i78 = i78;
                                                        i85 = i2;
                                                        i3 = i3;
                                                        unsafe7 = unsafe;
                                                        zzgmVar4 = this;
                                                        zzduVar6 = zzduVar2;
                                                        i87 = i4;
                                                        i90 = i16;
                                                        i86 = i11;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i93 = i77;
                                                        i91 = i15;
                                                    } else {
                                                        i78 = i78;
                                                        i5 = i3;
                                                        i12 = iZzm;
                                                        i95 = i77;
                                                    }
                                                }
                                                break;
                                            case 60:
                                                i78 = i37;
                                                if (z == 2) {
                                                    Object objZzy = zzy(obj, i31, i33);
                                                    zzgt zzgtVarZzv2 = zzv(i33);
                                                    i11 = 3;
                                                    i77 = i34 == true ? 1 : 0;
                                                    int iZzn2 = zzdv.zzn(objZzy, zzgtVarZzv2, bArr, i78, i2, zzduVar);
                                                    zzG(obj, i31, i33, objZzy);
                                                    this = this;
                                                    i15 = i33;
                                                    i16 = i31;
                                                    i4 = 1;
                                                    iZzm = iZzn2;
                                                    zzduVar2 = zzduVar;
                                                } else {
                                                    i77 = i34 == true ? 1 : 0;
                                                    i11 = 3;
                                                    zzduVar2 = zzduVar;
                                                    this = this;
                                                    i15 = i33;
                                                    i4 = 1;
                                                    i16 = i31;
                                                    iZzm = i78;
                                                }
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                                break;
                                            case 61:
                                                i81 = i34 == true ? 1 : 0;
                                                i82 = i33;
                                                i78 = i37;
                                                i83 = i31;
                                                zzgmVar3 = this;
                                                zzduVar5 = zzduVar;
                                                if (z == 2) {
                                                    int iZza = zzdv.zza(bArr, i78, zzduVar5);
                                                    unsafe.putObject(obj, j, zzduVar5.zzc);
                                                    unsafe.putInt(obj, j3, i83);
                                                    iZzm = iZza;
                                                    i77 = i81;
                                                    i15 = i82;
                                                    i4 = 1;
                                                    i11 = 3;
                                                    i16 = i83;
                                                    zzduVar2 = zzduVar5;
                                                    this = zzgmVar3;
                                                    if (iZzm != i78) {
                                                        i78 = i78;
                                                        i85 = i2;
                                                        i3 = i3;
                                                        unsafe7 = unsafe;
                                                        zzgmVar4 = this;
                                                        zzduVar6 = zzduVar2;
                                                        i87 = i4;
                                                        i90 = i16;
                                                        i86 = i11;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i93 = i77;
                                                        i91 = i15;
                                                    } else {
                                                        i78 = i78;
                                                        i5 = i3;
                                                        i12 = iZzm;
                                                        i95 = i77;
                                                    }
                                                } else {
                                                    i77 = i81 == true ? 1 : 0;
                                                    i15 = i82;
                                                    i4 = 1;
                                                    i11 = 3;
                                                    i16 = i83;
                                                    zzduVar2 = zzduVar5;
                                                    this = zzgmVar3;
                                                    iZzm = i78;
                                                    if (iZzm != i78) {
                                                        i78 = i78;
                                                        i85 = i2;
                                                        i3 = i3;
                                                        unsafe7 = unsafe;
                                                        zzgmVar4 = this;
                                                        zzduVar6 = zzduVar2;
                                                        i87 = i4;
                                                        i90 = i16;
                                                        i86 = i11;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i93 = i77;
                                                        i91 = i15;
                                                    } else {
                                                        i78 = i78;
                                                        i5 = i3;
                                                        i12 = iZzm;
                                                        i95 = i77;
                                                    }
                                                }
                                                break;
                                            case 63:
                                                i77 = i34 == true ? 1 : 0;
                                                i82 = i33;
                                                i78 = i37;
                                                i83 = i31;
                                                zzgmVar3 = this;
                                                zzduVar5 = zzduVar;
                                                if (z == 0) {
                                                    iZzm = zzdv.zzi(bArr, i78, zzduVar5);
                                                    i84 = zzduVar5.zza;
                                                    zzfjVarZzu2 = zzgmVar3.zzu(i82);
                                                    if (zzfjVarZzu2 != null || zzfjVarZzu2.zza(i84)) {
                                                        i81 = i77 == true ? 1 : 0;
                                                        unsafe.putObject(obj, j, Integer.valueOf(i84));
                                                        unsafe.putInt(obj, j3, i83);
                                                    } else {
                                                        zzhg zzhgVarZzd = zzd(obj);
                                                        Long lValueOf = Long.valueOf(i84);
                                                        i81 = i77 == true ? 1 : 0;
                                                        zzhgVarZzd.zzj(i81 == true ? 1 : 0, lValueOf);
                                                    }
                                                    i77 = i81;
                                                    i15 = i82;
                                                    i4 = 1;
                                                    i11 = 3;
                                                    i16 = i83;
                                                    zzduVar2 = zzduVar5;
                                                    this = zzgmVar3;
                                                    if (iZzm != i78) {
                                                        i78 = i78;
                                                        i85 = i2;
                                                        i3 = i3;
                                                        unsafe7 = unsafe;
                                                        zzgmVar4 = this;
                                                        zzduVar6 = zzduVar2;
                                                        i87 = i4;
                                                        i90 = i16;
                                                        i86 = i11;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i93 = i77;
                                                        i91 = i15;
                                                    } else {
                                                        i78 = i78;
                                                        i5 = i3;
                                                        i12 = iZzm;
                                                        i95 = i77;
                                                    }
                                                }
                                                zzduVar2 = zzduVar5;
                                                i15 = i82;
                                                i4 = 1;
                                                i11 = 3;
                                                i16 = i83;
                                                this = zzgmVar3;
                                                iZzm = i78;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                                break;
                                            case 66:
                                                i77 = i34 == true ? 1 : 0;
                                                i82 = i33;
                                                i78 = i37;
                                                i83 = i31;
                                                zzgmVar3 = this;
                                                zzduVar5 = zzduVar;
                                                if (z == 0) {
                                                    iZzm = zzdv.zzi(bArr, i78, zzduVar5);
                                                    unsafe.putObject(obj, j, Integer.valueOf(zzej.zzb(zzduVar5.zza)));
                                                    unsafe.putInt(obj, j3, i83);
                                                    zzduVar2 = zzduVar5;
                                                    i15 = i82;
                                                    i4 = 1;
                                                    i11 = 3;
                                                    i16 = i83;
                                                    this = zzgmVar3;
                                                    if (iZzm != i78) {
                                                        i78 = i78;
                                                        i85 = i2;
                                                        i3 = i3;
                                                        unsafe7 = unsafe;
                                                        zzgmVar4 = this;
                                                        zzduVar6 = zzduVar2;
                                                        i87 = i4;
                                                        i90 = i16;
                                                        i86 = i11;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i93 = i77;
                                                        i91 = i15;
                                                    } else {
                                                        i78 = i78;
                                                        i5 = i3;
                                                        i12 = iZzm;
                                                        i95 = i77;
                                                    }
                                                }
                                                zzduVar2 = zzduVar5;
                                                i15 = i82;
                                                i4 = 1;
                                                i11 = 3;
                                                i16 = i83;
                                                this = zzgmVar3;
                                                iZzm = i78;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                                break;
                                            case 67:
                                                i77 = i34 == true ? 1 : 0;
                                                i82 = i33;
                                                i78 = i37;
                                                i83 = i31;
                                                zzgmVar3 = this;
                                                zzduVar5 = zzduVar;
                                                if (z == 0) {
                                                    iZzm = zzdv.zzl(bArr, i78, zzduVar5);
                                                    unsafe.putObject(obj, j, Long.valueOf(zzej.zzc(zzduVar5.zzb)));
                                                    unsafe.putInt(obj, j3, i83);
                                                    zzduVar2 = zzduVar5;
                                                    i15 = i82;
                                                    i4 = 1;
                                                    i11 = 3;
                                                    i16 = i83;
                                                    this = zzgmVar3;
                                                    if (iZzm != i78) {
                                                        i78 = i78;
                                                        i85 = i2;
                                                        i3 = i3;
                                                        unsafe7 = unsafe;
                                                        zzgmVar4 = this;
                                                        zzduVar6 = zzduVar2;
                                                        i87 = i4;
                                                        i90 = i16;
                                                        i86 = i11;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i93 = i77;
                                                        i91 = i15;
                                                    } else {
                                                        i78 = i78;
                                                        i5 = i3;
                                                        i12 = iZzm;
                                                        i95 = i77;
                                                    }
                                                }
                                                zzduVar2 = zzduVar5;
                                                i15 = i82;
                                                i4 = 1;
                                                i11 = 3;
                                                i16 = i83;
                                                this = zzgmVar3;
                                                iZzm = i78;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                                break;
                                            case 68:
                                                if (z == 3) {
                                                    int i120 = ((i34 == true ? 1 : 0) & (-8)) | 4;
                                                    zzgmVar3 = this;
                                                    Object objZzy2 = zzgmVar3.zzy(obj, i31, i33);
                                                    zzgt zzgtVarZzv3 = zzgmVar3.zzv(i33);
                                                    i77 = i34 == true ? 1 : 0;
                                                    i78 = i37;
                                                    iZzm = zzdv.zzm(objZzy2, zzgtVarZzv3, bArr, i37, i2, i120, zzduVar);
                                                    zzgmVar3.zzG(obj, i31, i33, objZzy2);
                                                    i16 = i31;
                                                    zzduVar2 = zzduVar;
                                                    i15 = i33;
                                                    i4 = 1;
                                                    i11 = 3;
                                                    this = zzgmVar3;
                                                    if (iZzm != i78) {
                                                        i78 = i78;
                                                        i85 = i2;
                                                        i3 = i3;
                                                        unsafe7 = unsafe;
                                                        zzgmVar4 = this;
                                                        zzduVar6 = zzduVar2;
                                                        i87 = i4;
                                                        i90 = i16;
                                                        i86 = i11;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i93 = i77;
                                                        i91 = i15;
                                                    } else {
                                                        i78 = i78;
                                                        i5 = i3;
                                                        i12 = iZzm;
                                                        i95 = i77;
                                                    }
                                                } else {
                                                    i77 = i34 == true ? 1 : 0;
                                                    zzduVar2 = zzduVar;
                                                    i11 = 3;
                                                    i15 = i33;
                                                    i78 = i37;
                                                    i16 = i31;
                                                    i4 = 1;
                                                    this = this;
                                                    iZzm = i78;
                                                    if (iZzm != i78) {
                                                        i78 = i78;
                                                        i85 = i2;
                                                        i3 = i3;
                                                        unsafe7 = unsafe;
                                                        zzgmVar4 = this;
                                                        zzduVar6 = zzduVar2;
                                                        i87 = i4;
                                                        i90 = i16;
                                                        i86 = i11;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i93 = i77;
                                                        i91 = i15;
                                                    } else {
                                                        i78 = i78;
                                                        i5 = i3;
                                                        i12 = iZzm;
                                                        i95 = i77;
                                                    }
                                                }
                                                break;
                                            default:
                                                this = this;
                                                zzduVar2 = zzduVar;
                                                i77 = i34 == true ? 1 : 0;
                                                i15 = i33;
                                                i78 = i37;
                                                i16 = i31;
                                                i4 = 1;
                                                i11 = 3;
                                                iZzm = i78;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                                break;
                                        }
                                    } else {
                                        if (z == 2) {
                                            Object objZzw = this.zzw(i33);
                                            object = unsafe4.getObject(obj, j);
                                            if (!((zzgd) object).zze()) {
                                                zzgd zzgdVarZzb = zzgd.zza().zzb();
                                                zzge.zza(zzgdVarZzb, object);
                                                unsafe4.putObject(obj, j, zzgdVarZzb);
                                            }
                                            throw null;
                                        }
                                        unsafe5 = unsafe4;
                                        i35 = i33;
                                        i5 = i3;
                                        i95 = i34;
                                        unsafe = unsafe5;
                                        zzduVar2 = zzduVar3;
                                        i15 = i35;
                                        i4 = i36;
                                        i12 = i37;
                                        i16 = i31;
                                        i11 = 3;
                                    }
                                }
                            } else if (z == 2) {
                                zzflVarZzd = (zzfl) unsafe4.getObject(obj, j);
                                if (!zzflVarZzd.zzc()) {
                                    size = zzflVarZzd.size();
                                    if (size == 0) {
                                        i38 = 10;
                                    } else {
                                        i38 = size + size;
                                    }
                                    zzflVarZzd = zzflVarZzd.zzd(i38);
                                    unsafe4.putObject(obj, j, zzflVarZzd);
                                }
                                i94 = i32;
                                iZzm = zzdv.zze(zzgmVar4.zzv(i33), i18 == true ? 1 : 0, bArr, iZzj, i2, zzflVarZzd, zzduVar);
                                unsafe7 = unsafe4;
                                i91 = i33;
                                i93 = i18 == true ? 1 : 0;
                                i89 = -1;
                                i88 = 0;
                                i90 = i31;
                                i86 = 3;
                                i3 = i3;
                                zzduVar6 = zzduVar;
                                i87 = 1;
                                i85 = i2;
                            } else {
                                i94 = i32;
                                unsafe5 = unsafe4;
                                i34 = i18 == true ? 1 : 0;
                                i35 = i33;
                                i36 = 1;
                                zzduVar3 = zzduVar;
                                i37 = iZzj;
                                this = zzgmVar4;
                                i5 = i3;
                                i95 = i34;
                                unsafe = unsafe5;
                                zzduVar2 = zzduVar3;
                                i15 = i35;
                                i4 = i36;
                                i12 = i37;
                                i16 = i31;
                                i11 = 3;
                            }
                        }
                    } else {
                        i11 = i86;
                        zzduVar2 = zzduVar6;
                        i12 = iZzj;
                        i5 = i3;
                        i13 = i89;
                        i14 = i88;
                        i15 = i14;
                        this = zzgmVar4;
                        i16 = i96;
                        unsafe = unsafe7;
                        i4 = i87;
                    }
                    if (i95 == i5 || i5 == 0) {
                        if (this.zzh) {
                            zzesVar = zzduVar2.zzd;
                            int i121 = zzes.zzb;
                            int i122 = zzdt.zza;
                            if (zzesVar != zzes.zza) {
                                zzgjVar = this.zzg;
                                int i123 = zzdv.zza;
                                if (zzesVar.zzb(zzgjVar, i16) == null) {
                                    throw null;
                                }
                                iZzh = zzdv.zzh(i95 == true ? 1 : 0, bArr, i12, i2, zzd(obj), zzduVar);
                            } else {
                                iZzh = zzdv.zzh(i95 == true ? 1 : 0, bArr, i12, i2, zzd(obj), zzduVar);
                            }
                        } else {
                            iZzh = zzdv.zzh(i95 == true ? 1 : 0, bArr, i12, i2, zzd(obj), zzduVar);
                        }
                        i85 = i2;
                        i93 = i95;
                        i3 = i5;
                        zzduVar6 = zzduVar2;
                        i90 = i16;
                        i86 = i11;
                        i89 = i13;
                        i88 = i14;
                        i91 = i15;
                        iZzm = iZzh;
                        i87 = i4;
                        unsafe7 = unsafe;
                        zzgmVar4 = this;
                    } else {
                        zzgmVar = this;
                        i7 = i94;
                        i8 = i92;
                        i6 = 1048575;
                        int i124 = i95;
                        iZzm = i12;
                        i9 = i124 == true ? 1 : 0;
                    }
                }
                i10 = iZzq;
                if (i10 == i89) {
                    z = (i95 == true ? 1 : 0) & 7;
                    iArr = zzgmVar4.zzc;
                    i17 = iArr[i10 + 1];
                    iZzr = zzr(i17);
                    j = i17 & 1048575;
                    i18 = i95 == true ? 1 : 0;
                    if (iZzr <= 17) {
                        int i910 = iArr[i10 + 2];
                        i19 = 1 << (i910 >>> 20);
                        i20 = 1048575;
                        i21 = i910 & 1048575;
                        i22 = i94;
                        if (i21 != i22) {
                            if (i22 != 1048575) {
                                unsafe7.putInt(obj, i22, i92);
                                i20 = 1048575;
                            }
                            if (i21 == i20) {
                                i23 = 0;
                            } else {
                                i23 = unsafe7.getInt(obj, i21);
                            }
                            i24 = i21;
                        } else {
                            i23 = i92;
                            i24 = i22;
                        }
                        switch (iZzr) {
                            case 0:
                                i25 = i96;
                                unsafe2 = unsafe7;
                                i27 = i18 == true ? 1 : 0;
                                i13 = -1;
                                i14 = 0;
                                i26 = i10;
                                zzduVar2 = zzduVar6;
                                if (z == 1) {
                                    iZzi = iZzj + 8;
                                    i23 |= i19;
                                    zzhm.zzo(obj, j, Double.longBitsToDouble(zzdv.zzo(bArr, iZzj)));
                                    i85 = i2;
                                    i3 = i3;
                                    iZzm = iZzi;
                                    zzduVar6 = zzduVar2;
                                    i93 = i27;
                                    i91 = i26;
                                    i94 = i24;
                                    i89 = i13;
                                    i90 = i25;
                                    i86 = 3;
                                    i92 = i23;
                                    unsafe7 = unsafe2;
                                    i88 = i14;
                                    i87 = 1;
                                } else {
                                    i5 = i3;
                                    i12 = iZzj;
                                    i95 = i27;
                                    i15 = i26;
                                    i94 = i24;
                                    i16 = i25;
                                    i4 = 1;
                                    i11 = 3;
                                    this = zzgmVar4;
                                    i92 = i23;
                                    unsafe = unsafe2;
                                }
                                break;
                            case 1:
                                i25 = i96;
                                unsafe2 = unsafe7;
                                i27 = i18 == true ? 1 : 0;
                                i13 = -1;
                                i14 = 0;
                                i26 = i10;
                                zzduVar2 = zzduVar6;
                                if (z == 5) {
                                    iZzi = iZzj + 4;
                                    i23 |= i19;
                                    zzhm.zzp(obj, j, Float.intBitsToFloat(zzdv.zzb(bArr, iZzj)));
                                    i85 = i2;
                                    i3 = i3;
                                    iZzm = iZzi;
                                    zzduVar6 = zzduVar2;
                                    i93 = i27;
                                    i91 = i26;
                                    i94 = i24;
                                    i89 = i13;
                                    i90 = i25;
                                    i86 = 3;
                                    i92 = i23;
                                    unsafe7 = unsafe2;
                                    i88 = i14;
                                    i87 = 1;
                                } else {
                                    i5 = i3;
                                    i12 = iZzj;
                                    i95 = i27;
                                    i15 = i26;
                                    i94 = i24;
                                    i16 = i25;
                                    i4 = 1;
                                    i11 = 3;
                                    this = zzgmVar4;
                                    i92 = i23;
                                    unsafe = unsafe2;
                                }
                                break;
                            case 2:
                            case 3:
                                i25 = i96;
                                unsafe2 = unsafe7;
                                i27 = i18 == true ? 1 : 0;
                                i13 = -1;
                                i14 = 0;
                                i26 = i10;
                                zzduVar2 = zzduVar6;
                                if (z == 0) {
                                    i28 = i23 | i19;
                                    int iZzl6 = zzdv.zzl(bArr, iZzj, zzduVar2);
                                    unsafe2.putLong(obj, j, zzduVar2.zzb);
                                    i85 = i2;
                                    zzduVar6 = zzduVar2;
                                    i93 = i27 == true ? 1 : 0;
                                    iZzm = iZzl6;
                                    i91 = i26;
                                    i94 = i24;
                                    i89 = i13;
                                    i87 = 1;
                                    i86 = 3;
                                    i92 = i28;
                                    unsafe7 = unsafe2;
                                    i88 = i14;
                                    i90 = i25;
                                } else {
                                    i5 = i3;
                                    i12 = iZzj;
                                    i95 = i27;
                                    i15 = i26;
                                    i94 = i24;
                                    i16 = i25;
                                    i4 = 1;
                                    i11 = 3;
                                    this = zzgmVar4;
                                    i92 = i23;
                                    unsafe = unsafe2;
                                }
                                break;
                            case 4:
                            case 11:
                                i25 = i96;
                                unsafe2 = unsafe7;
                                i27 = i18 == true ? 1 : 0;
                                i13 = -1;
                                i14 = 0;
                                i26 = i10;
                                zzduVar2 = zzduVar6;
                                if (z == 0) {
                                    i23 |= i19;
                                    iZzi = zzdv.zzi(bArr, iZzj, zzduVar2);
                                    unsafe2.putInt(obj, j, zzduVar2.zza);
                                    i85 = i2;
                                    i3 = i3;
                                    iZzm = iZzi;
                                    zzduVar6 = zzduVar2;
                                    i93 = i27;
                                    i91 = i26;
                                    i94 = i24;
                                    i89 = i13;
                                    i90 = i25;
                                    i86 = 3;
                                    i92 = i23;
                                    unsafe7 = unsafe2;
                                    i88 = i14;
                                    i87 = 1;
                                } else {
                                    i5 = i3;
                                    i12 = iZzj;
                                    i95 = i27;
                                    i15 = i26;
                                    i94 = i24;
                                    i16 = i25;
                                    i4 = 1;
                                    i11 = 3;
                                    this = zzgmVar4;
                                    i92 = i23;
                                    unsafe = unsafe2;
                                }
                                break;
                            case 5:
                            case 14:
                                i25 = i96;
                                unsafe2 = unsafe7;
                                i27 = i18 == true ? 1 : 0;
                                i13 = -1;
                                i14 = 0;
                                i26 = i10;
                                zzduVar2 = zzduVar6;
                                if (z == 1) {
                                    int i911 = i19 | i23;
                                    unsafe2.putLong(obj, j, zzdv.zzo(bArr, iZzj));
                                    i85 = i2;
                                    i3 = i3;
                                    iZzm = iZzj + 8;
                                    zzduVar6 = zzduVar2;
                                    i93 = i27 == true ? 1 : 0;
                                    i91 = i26;
                                    i94 = i24;
                                    i90 = i25;
                                    i87 = 1;
                                    i86 = 3;
                                    i92 = i911;
                                    unsafe7 = unsafe2;
                                    i89 = -1;
                                    i88 = 0;
                                } else {
                                    i5 = i3;
                                    i12 = iZzj;
                                    i95 = i27;
                                    i15 = i26;
                                    i94 = i24;
                                    i16 = i25;
                                    i4 = 1;
                                    i11 = 3;
                                    this = zzgmVar4;
                                    i92 = i23;
                                    unsafe = unsafe2;
                                }
                                break;
                            case 6:
                            case 13:
                                i25 = i96;
                                unsafe2 = unsafe7;
                                i27 = i18 == true ? 1 : 0;
                                i13 = -1;
                                i14 = 0;
                                i26 = i10;
                                zzduVar2 = zzduVar6;
                                if (z == 5) {
                                    iZzi = iZzj + 4;
                                    i23 |= i19;
                                    unsafe2.putInt(obj, j, zzdv.zzb(bArr, iZzj));
                                    i85 = i2;
                                    i3 = i3;
                                    iZzm = iZzi;
                                    zzduVar6 = zzduVar2;
                                    i93 = i27;
                                    i91 = i26;
                                    i94 = i24;
                                    i89 = i13;
                                    i90 = i25;
                                    i86 = 3;
                                    i92 = i23;
                                    unsafe7 = unsafe2;
                                    i88 = i14;
                                    i87 = 1;
                                } else {
                                    i5 = i3;
                                    i12 = iZzj;
                                    i95 = i27;
                                    i15 = i26;
                                    i94 = i24;
                                    i16 = i25;
                                    i4 = 1;
                                    i11 = 3;
                                    this = zzgmVar4;
                                    i92 = i23;
                                    unsafe = unsafe2;
                                }
                                break;
                            case 7:
                                i25 = i96;
                                unsafe2 = unsafe7;
                                i27 = i18 == true ? 1 : 0;
                                i13 = -1;
                                i14 = 0;
                                i26 = i10;
                                zzduVar2 = zzduVar6;
                                if (z == 0) {
                                    i23 |= i19;
                                    iZzi = zzdv.zzl(bArr, iZzj, zzduVar2);
                                    if (zzduVar2.zzb != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    zzhm.zzm(obj, j, z2);
                                    i85 = i2;
                                    i3 = i3;
                                    iZzm = iZzi;
                                    zzduVar6 = zzduVar2;
                                    i93 = i27;
                                    i91 = i26;
                                    i94 = i24;
                                    i89 = i13;
                                    i90 = i25;
                                    i86 = 3;
                                    i92 = i23;
                                    unsafe7 = unsafe2;
                                    i88 = i14;
                                    i87 = 1;
                                } else {
                                    i5 = i3;
                                    i12 = iZzj;
                                    i95 = i27;
                                    i15 = i26;
                                    i94 = i24;
                                    i16 = i25;
                                    i4 = 1;
                                    i11 = 3;
                                    this = zzgmVar4;
                                    i92 = i23;
                                    unsafe = unsafe2;
                                }
                                break;
                            case 8:
                                i25 = i96;
                                unsafe2 = unsafe7;
                                i27 = i18 == true ? 1 : 0;
                                i13 = -1;
                                i14 = 0;
                                i26 = i10;
                                zzduVar2 = zzduVar6;
                                if (z == 2) {
                                    if ((i17 & 536870912) != 0) {
                                        i23 |= i19;
                                        iZzi = zzdv.zzg(bArr, iZzj, zzduVar2);
                                    } else {
                                        iZzi = zzdv.zzi(bArr, iZzj, zzduVar2);
                                        i29 = zzduVar2.zza;
                                        if (i29 >= 0) {
                                            throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        i23 |= i19;
                                        if (i29 == 0) {
                                            zzduVar2.zzc = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                                        } else {
                                            zzduVar2.zzc = new String(bArr, iZzi, i29, zzfm.zza);
                                            iZzi += i29;
                                        }
                                    }
                                    unsafe2.putObject(obj, j, zzduVar2.zzc);
                                    i85 = i2;
                                    i3 = i3;
                                    iZzm = iZzi;
                                    zzduVar6 = zzduVar2;
                                    i93 = i27;
                                    i91 = i26;
                                    i94 = i24;
                                    i89 = i13;
                                    i90 = i25;
                                    i86 = 3;
                                    i92 = i23;
                                    unsafe7 = unsafe2;
                                    i88 = i14;
                                    i87 = 1;
                                } else {
                                    i5 = i3;
                                    i12 = iZzj;
                                    i95 = i27;
                                    i15 = i26;
                                    i94 = i24;
                                    i16 = i25;
                                    i4 = 1;
                                    i11 = 3;
                                    this = zzgmVar4;
                                    i92 = i23;
                                    unsafe = unsafe2;
                                }
                                break;
                            case 9:
                                i25 = i96;
                                unsafe2 = unsafe7;
                                i27 = i18 == true ? 1 : 0;
                                i13 = -1;
                                i14 = 0;
                                i26 = i10;
                                zzduVar2 = zzduVar6;
                                if (z == 2) {
                                    i28 = i23 | i19;
                                    Object objZzx3 = zzgmVar4.zzx(obj, i26);
                                    i85 = i2;
                                    int iZzn3 = zzdv.zzn(objZzx3, zzgmVar4.zzv(i26), bArr, iZzj, i85, zzduVar);
                                    zzgmVar4.zzF(obj, i26, objZzx3);
                                    iZzm = iZzn3;
                                    zzduVar6 = zzduVar2;
                                    i93 = i27 == true ? 1 : 0;
                                    i91 = i26;
                                    i94 = i24;
                                    i89 = i13;
                                    i87 = 1;
                                    i86 = 3;
                                    i92 = i28;
                                    unsafe7 = unsafe2;
                                    i88 = i14;
                                    i90 = i25;
                                } else {
                                    i5 = i3;
                                    i12 = iZzj;
                                    i95 = i27;
                                    i15 = i26;
                                    i94 = i24;
                                    i16 = i25;
                                    i4 = 1;
                                    i11 = 3;
                                    this = zzgmVar4;
                                    i92 = i23;
                                    unsafe = unsafe2;
                                }
                                break;
                            case 10:
                                i25 = i96;
                                unsafe2 = unsafe7;
                                i27 = i18 == true ? 1 : 0;
                                i13 = -1;
                                i14 = 0;
                                i26 = i10;
                                zzduVar2 = zzduVar6;
                                if (z == 2) {
                                    i23 |= i19;
                                    iZzi = zzdv.zza(bArr, iZzj, zzduVar2);
                                    unsafe2.putObject(obj, j, zzduVar2.zzc);
                                    i85 = i2;
                                    i3 = i3;
                                    iZzm = iZzi;
                                    zzduVar6 = zzduVar2;
                                    i93 = i27;
                                    i91 = i26;
                                    i94 = i24;
                                    i89 = i13;
                                    i90 = i25;
                                    i86 = 3;
                                    i92 = i23;
                                    unsafe7 = unsafe2;
                                    i88 = i14;
                                    i87 = 1;
                                } else {
                                    i5 = i3;
                                    i12 = iZzj;
                                    i95 = i27;
                                    i15 = i26;
                                    i94 = i24;
                                    i16 = i25;
                                    i4 = 1;
                                    i11 = 3;
                                    this = zzgmVar4;
                                    i92 = i23;
                                    unsafe = unsafe2;
                                }
                                break;
                            case 12:
                                i25 = i96;
                                unsafe2 = unsafe7;
                                i27 = i18 == true ? 1 : 0;
                                i13 = -1;
                                i14 = 0;
                                i26 = i10;
                                zzduVar2 = zzduVar6;
                                if (z == 0) {
                                    iZzi = zzdv.zzi(bArr, iZzj, zzduVar2);
                                    i30 = zzduVar2.zza;
                                    zzfj zzfjVarZzu4 = zzgmVar4.zzu(i26);
                                    if ((i17 & Integer.MIN_VALUE) != 0) {
                                        i23 |= i19;
                                        unsafe2.putInt(obj, j, i30);
                                    } else {
                                        i23 |= i19;
                                        unsafe2.putInt(obj, j, i30);
                                    }
                                    i85 = i2;
                                    i3 = i3;
                                    iZzm = iZzi;
                                    zzduVar6 = zzduVar2;
                                    i93 = i27;
                                    i91 = i26;
                                    i94 = i24;
                                    i89 = i13;
                                    i90 = i25;
                                    i86 = 3;
                                    i92 = i23;
                                    unsafe7 = unsafe2;
                                    i88 = i14;
                                    i87 = 1;
                                } else {
                                    i5 = i3;
                                    i12 = iZzj;
                                    i95 = i27;
                                    i15 = i26;
                                    i94 = i24;
                                    i16 = i25;
                                    i4 = 1;
                                    i11 = 3;
                                    this = zzgmVar4;
                                    i92 = i23;
                                    unsafe = unsafe2;
                                }
                                break;
                            case 15:
                                i25 = i96;
                                unsafe3 = unsafe7;
                                i27 = i18 == true ? 1 : 0;
                                i13 = -1;
                                i14 = 0;
                                i26 = i10;
                                zzduVar2 = zzduVar6;
                                if (z == 0) {
                                    i23 |= i19;
                                    iZzi = zzdv.zzi(bArr, iZzj, zzduVar2);
                                    unsafe2 = unsafe3;
                                    unsafe2.putInt(obj, j, zzej.zzb(zzduVar2.zza));
                                    i85 = i2;
                                    i3 = i3;
                                    iZzm = iZzi;
                                    zzduVar6 = zzduVar2;
                                    i93 = i27;
                                    i91 = i26;
                                    i94 = i24;
                                    i89 = i13;
                                    i90 = i25;
                                    i86 = 3;
                                    i92 = i23;
                                    unsafe7 = unsafe2;
                                    i88 = i14;
                                    i87 = 1;
                                } else {
                                    unsafe2 = unsafe3;
                                    i5 = i3;
                                    i12 = iZzj;
                                    i95 = i27;
                                    i15 = i26;
                                    i94 = i24;
                                    i16 = i25;
                                    i4 = 1;
                                    i11 = 3;
                                    this = zzgmVar4;
                                    i92 = i23;
                                    unsafe = unsafe2;
                                }
                                break;
                            case 16:
                                i25 = i96;
                                unsafe3 = unsafe7;
                                i27 = i18 == true ? 1 : 0;
                                i13 = -1;
                                i14 = 0;
                                i26 = i10;
                                if (z == 0) {
                                    int i912 = i23 | i19;
                                    int iZzl7 = zzdv.zzl(bArr, iZzj, zzduVar6);
                                    unsafe3.putLong(obj, j, zzej.zzc(zzduVar6.zzb));
                                    i85 = i2;
                                    i3 = i3;
                                    iZzm = iZzl7;
                                    zzduVar6 = zzduVar6;
                                    i93 = i27 == true ? 1 : 0;
                                    i91 = i26;
                                    i94 = i24;
                                    i89 = -1;
                                    i88 = 0;
                                    unsafe7 = unsafe3;
                                    i90 = i25;
                                    i87 = 1;
                                    i86 = 3;
                                    i92 = i912;
                                } else {
                                    zzduVar2 = zzduVar6;
                                    unsafe2 = unsafe3;
                                    i5 = i3;
                                    i12 = iZzj;
                                    i95 = i27;
                                    i15 = i26;
                                    i94 = i24;
                                    i16 = i25;
                                    i4 = 1;
                                    i11 = 3;
                                    this = zzgmVar4;
                                    i92 = i23;
                                    unsafe = unsafe2;
                                }
                                break;
                            default:
                                i86 = 3;
                                if (z == 3) {
                                    int i1010 = i23 | i19;
                                    Object objZzx4 = zzgmVar4.zzx(obj, i10);
                                    int i1011 = i10;
                                    iZzm = zzdv.zzm(objZzx4, zzgmVar4.zzv(i10), bArr, iZzj, i2, (i96 << 3) | 4, zzduVar);
                                    zzgmVar4.zzF(obj, i1011, objZzx4);
                                    i85 = i2;
                                    i91 = i1011;
                                    i93 = i18 == true ? 1 : 0;
                                    i94 = i24;
                                    i89 = -1;
                                    i88 = 0;
                                    unsafe7 = unsafe7;
                                    i90 = i96;
                                    i3 = i3;
                                    i92 = i1010;
                                    i87 = 1;
                                } else {
                                    i25 = i96;
                                    Unsafe unsafe9 = unsafe7;
                                    i13 = -1;
                                    i14 = 0;
                                    i26 = i10;
                                    zzduVar2 = zzduVar6;
                                    unsafe2 = unsafe9;
                                    i27 = i18 == true ? 1 : 0;
                                    i5 = i3;
                                    i12 = iZzj;
                                    i95 = i27;
                                    i15 = i26;
                                    i94 = i24;
                                    i16 = i25;
                                    i4 = 1;
                                    i11 = 3;
                                    this = zzgmVar4;
                                    i92 = i23;
                                    unsafe = unsafe2;
                                }
                                break;
                        }
                    } else {
                        i31 = i96;
                        unsafe4 = unsafe7;
                        i32 = i94;
                        i13 = -1;
                        i14 = 0;
                        i33 = i10;
                        if (iZzr == 27) {
                            i94 = i32;
                            if (iZzr <= 49) {
                                j2 = i17;
                                zzflVarZzd2 = (zzfl) unsafe4.getObject(obj, j);
                                if (!zzflVarZzd2.zzc()) {
                                    int size4 = zzflVarZzd2.size();
                                    zzflVarZzd2 = zzflVarZzd2.zzd(size4 + size4);
                                    unsafe4.putObject(obj, j, zzflVarZzd2);
                                }
                                zzflVar = zzflVarZzd2;
                                switch (iZzr) {
                                    case 18:
                                    case 35:
                                        unsafe6 = unsafe4;
                                        i95 = i18 == true ? 1 : 0;
                                        i15 = i33;
                                        iZzj = iZzj;
                                        this = zzgmVar4;
                                        i39 = i2;
                                        if (z == 2) {
                                            int i1012 = zzdv.zza;
                                            zzepVar2 = (zzep) zzflVar;
                                            iZzi4 = zzdv.zzi(bArr, iZzj, zzduVar);
                                            i40 = zzduVar.zza;
                                            i41 = iZzi4 + i40;
                                            if (i41 <= bArr.length) {
                                                throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzepVar2.zzg(zzepVar2.size() + (i40 / 8));
                                            while (iZzi4 < i41) {
                                                zzepVar2.zzf(Double.longBitsToDouble(zzdv.zzo(bArr, iZzi4)));
                                                iZzi4 += 8;
                                            }
                                            if (iZzi4 == i41) {
                                                throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzduVar6 = zzduVar;
                                            iZzi2 = iZzi4;
                                            i87 = 1;
                                        } else {
                                            i87 = 1;
                                            if (z == 1) {
                                                iZzi2 = iZzj + 8;
                                                int i1013 = zzdv.zza;
                                                zzepVar = (zzep) zzflVar;
                                                zzepVar.zzf(Double.longBitsToDouble(zzdv.zzo(bArr, iZzj)));
                                                while (true) {
                                                    zzduVar6 = zzduVar;
                                                    if (iZzi2 < i39) {
                                                        iZzi3 = zzdv.zzi(bArr, iZzi2, zzduVar6);
                                                        if (i95 == zzduVar6.zza) {
                                                            zzepVar.zzf(Double.longBitsToDouble(zzdv.zzo(bArr, iZzi3)));
                                                            iZzi2 = iZzi3 + 8;
                                                        }
                                                    }
                                                }
                                            } else {
                                                zzduVar6 = zzduVar;
                                                iZzi2 = iZzj;
                                            }
                                        }
                                        if (iZzi2 != iZzj) {
                                            i31 = i31;
                                            i3 = i3;
                                            i85 = i39;
                                            zzgmVar4 = this;
                                            i93 = i95 == true ? 1 : 0;
                                            i89 = -1;
                                            i88 = 0;
                                            i90 = i31;
                                            unsafe7 = unsafe6;
                                            i91 = i15;
                                            iZzm = iZzi2;
                                            i86 = 3;
                                        } else {
                                            i31 = i31;
                                            i5 = i3;
                                            i4 = i87;
                                            zzduVar2 = zzduVar6;
                                            i16 = i31;
                                            unsafe = unsafe6;
                                            i11 = 3;
                                            i12 = iZzi2;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        unsafe6 = unsafe4;
                                        i95 = i18 == true ? 1 : 0;
                                        i15 = i33;
                                        i42 = 1;
                                        iZzj = iZzj;
                                        zzduVar4 = zzduVar;
                                        this = zzgmVar4;
                                        i39 = i2;
                                        if (z == 2) {
                                            if (z == 5) {
                                                iZzi5 = iZzj + 4;
                                                int i1014 = zzdv.zza;
                                                zzezVar = (zzez) zzflVar;
                                                zzezVar.zzf(Float.intBitsToFloat(zzdv.zzb(bArr, iZzj)));
                                                while (iZzi5 < i39) {
                                                    iZzi6 = zzdv.zzi(bArr, iZzi5, zzduVar4);
                                                    if (i95 == zzduVar4.zza) {
                                                        zzezVar.zzf(Float.intBitsToFloat(zzdv.zzb(bArr, iZzi6)));
                                                        iZzi5 = iZzi6 + 4;
                                                    }
                                                }
                                            }
                                            i87 = i42;
                                            zzduVar6 = zzduVar4;
                                            iZzi2 = iZzj;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        } else {
                                            int i1015 = zzdv.zza;
                                            zzezVar2 = (zzez) zzflVar;
                                            iZzi5 = zzdv.zzi(bArr, iZzj, zzduVar4);
                                            i43 = zzduVar4.zza;
                                            i44 = iZzi5 + i43;
                                            if (i44 <= bArr.length) {
                                                throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzezVar2.zzg(zzezVar2.size() + (i43 / 4));
                                            while (iZzi5 < i44) {
                                                zzezVar2.zzf(Float.intBitsToFloat(zzdv.zzb(bArr, iZzi5)));
                                                iZzi5 += 4;
                                            }
                                            if (iZzi5 != i44) {
                                                throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        iZzi2 = iZzi5;
                                        i87 = i42;
                                        zzduVar6 = zzduVar4;
                                        if (iZzi2 != iZzj) {
                                            i31 = i31;
                                            i3 = i3;
                                            i85 = i39;
                                            zzgmVar4 = this;
                                            i93 = i95 == true ? 1 : 0;
                                            i89 = -1;
                                            i88 = 0;
                                            i90 = i31;
                                            unsafe7 = unsafe6;
                                            i91 = i15;
                                            iZzm = iZzi2;
                                            i86 = 3;
                                        } else {
                                            i31 = i31;
                                            i5 = i3;
                                            i4 = i87;
                                            zzduVar2 = zzduVar6;
                                            i16 = i31;
                                            unsafe = unsafe6;
                                            i11 = 3;
                                            i12 = iZzi2;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        unsafe6 = unsafe4;
                                        i95 = i18 == true ? 1 : 0;
                                        i15 = i33;
                                        i42 = 1;
                                        iZzj = iZzj;
                                        zzduVar4 = zzduVar;
                                        i45 = i31;
                                        this = zzgmVar4;
                                        i39 = i2;
                                        if (z == 2) {
                                            i31 = i45;
                                            if (z == 0) {
                                                int i1016 = zzdv.zza;
                                                zzfyVar = (zzfy) zzflVar;
                                                iZzi5 = zzdv.zzl(bArr, iZzj, zzduVar4);
                                                zzfyVar.zzf(zzduVar4.zzb);
                                                while (iZzi5 < i39) {
                                                    iZzi7 = zzdv.zzi(bArr, iZzi5, zzduVar4);
                                                    if (i95 == zzduVar4.zza) {
                                                        iZzi5 = zzdv.zzl(bArr, iZzi7, zzduVar4);
                                                        zzfyVar.zzf(zzduVar4.zzb);
                                                    } else {
                                                        iZzi2 = iZzi5;
                                                    }
                                                }
                                                iZzi2 = iZzi5;
                                            }
                                            i87 = i42;
                                            zzduVar6 = zzduVar4;
                                            iZzi2 = iZzj;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        } else {
                                            int i1017 = zzdv.zza;
                                            zzfyVar2 = (zzfy) zzflVar;
                                            iZzi2 = zzdv.zzi(bArr, iZzj, zzduVar4);
                                            i46 = zzduVar4.zza + iZzi2;
                                            while (iZzi2 < i46) {
                                                iZzi2 = zzdv.zzl(bArr, iZzi2, zzduVar4);
                                                zzfyVar2.zzf(zzduVar4.zzb);
                                                i45 = i45;
                                            }
                                            i31 = i45;
                                            if (iZzi2 != i46) {
                                                throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        i87 = i42;
                                        zzduVar6 = zzduVar4;
                                        if (iZzi2 != iZzj) {
                                            i31 = i31;
                                            i3 = i3;
                                            i85 = i39;
                                            zzgmVar4 = this;
                                            i93 = i95 == true ? 1 : 0;
                                            i89 = -1;
                                            i88 = 0;
                                            i90 = i31;
                                            unsafe7 = unsafe6;
                                            i91 = i15;
                                            iZzm = iZzi2;
                                            i86 = 3;
                                        } else {
                                            i31 = i31;
                                            i5 = i3;
                                            i4 = i87;
                                            zzduVar2 = zzduVar6;
                                            i16 = i31;
                                            unsafe = unsafe6;
                                            i11 = 3;
                                            i12 = iZzi2;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        zzgmVar2 = zzgmVar4;
                                        unsafe6 = unsafe4;
                                        i47 = i18 == true ? 1 : 0;
                                        i15 = i33;
                                        i48 = i31;
                                        i49 = 1;
                                        i39 = i2;
                                        zzduVar4 = zzduVar;
                                        if (z == 2) {
                                            iZzi2 = zzdv.zzf(bArr, iZzj, zzflVar, zzduVar4);
                                            i31 = i48;
                                            i95 = i47;
                                            iZzj = iZzj;
                                            i87 = i49;
                                            this = zzgmVar2;
                                            zzduVar6 = zzduVar4;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        } else if (z == 0) {
                                            i95 = i47 == true ? 1 : 0;
                                            iZzj = iZzj;
                                            i42 = 1;
                                            iZzi2 = zzdv.zzk(i47 == true ? 1 : 0, bArr, iZzj, i2, zzflVar, zzduVar);
                                            this = zzgmVar2;
                                            i31 = i48;
                                            i87 = i42;
                                            zzduVar6 = zzduVar4;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        } else {
                                            i95 = i47 == true ? 1 : 0;
                                            i31 = i48;
                                            i87 = i49;
                                            this = zzgmVar2;
                                            zzduVar6 = zzduVar4;
                                            iZzi2 = iZzj;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        }
                                        break;
                                    case ConnectionResult.API_DISABLED /* 23 */:
                                    case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                                    case 40:
                                    case 46:
                                        zzgmVar2 = zzgmVar4;
                                        unsafe6 = unsafe4;
                                        i47 = i18 == true ? 1 : 0;
                                        i15 = i33;
                                        i48 = i31;
                                        i39 = i2;
                                        zzduVar4 = zzduVar;
                                        if (z == 2) {
                                            int i1018 = zzdv.zza;
                                            zzfyVar4 = (zzfy) zzflVar;
                                            iZzi9 = zzdv.zzi(bArr, iZzj, zzduVar4);
                                            i50 = zzduVar4.zza;
                                            i51 = iZzi9 + i50;
                                            if (i51 <= bArr.length) {
                                                throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzfyVar4.zzg(zzfyVar4.size() + (i50 / 8));
                                            while (iZzi9 < i51) {
                                                zzfyVar4.zzf(zzdv.zzo(bArr, iZzi9));
                                                iZzi9 += 8;
                                            }
                                            if (iZzi9 != i51) {
                                                throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i31 = i48;
                                            iZzj = iZzj;
                                            this = zzgmVar2;
                                            iZzi2 = iZzi9;
                                            i87 = 1;
                                            i95 = i47;
                                            zzduVar6 = zzduVar4;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        } else {
                                            i49 = 1;
                                            if (z == 1) {
                                                iZzi2 = iZzj + 8;
                                                int i1019 = zzdv.zza;
                                                zzfyVar3 = (zzfy) zzflVar;
                                                zzfyVar3.zzf(zzdv.zzo(bArr, iZzj));
                                                while (iZzi2 < i39) {
                                                    iZzi8 = zzdv.zzi(bArr, iZzi2, zzduVar4);
                                                    if (i47 == zzduVar4.zza) {
                                                        i31 = i48;
                                                        i95 = i47;
                                                        iZzj = iZzj;
                                                        i87 = i49;
                                                        this = zzgmVar2;
                                                        zzduVar6 = zzduVar4;
                                                        if (iZzi2 != iZzj) {
                                                            i31 = i31;
                                                            i3 = i3;
                                                            i85 = i39;
                                                            zzgmVar4 = this;
                                                            i93 = i95 == true ? 1 : 0;
                                                            i89 = -1;
                                                            i88 = 0;
                                                            i90 = i31;
                                                            unsafe7 = unsafe6;
                                                            i91 = i15;
                                                            iZzm = iZzi2;
                                                            i86 = 3;
                                                        } else {
                                                            i31 = i31;
                                                            i5 = i3;
                                                            i4 = i87;
                                                            zzduVar2 = zzduVar6;
                                                            i16 = i31;
                                                            unsafe = unsafe6;
                                                            i11 = 3;
                                                            i12 = iZzi2;
                                                        }
                                                    } else {
                                                        zzfyVar3.zzf(zzdv.zzo(bArr, iZzi8));
                                                        iZzi2 = iZzi8 + 8;
                                                    }
                                                    break;
                                                }
                                                i31 = i48;
                                                i95 = i47;
                                                iZzj = iZzj;
                                                i87 = i49;
                                                this = zzgmVar2;
                                                zzduVar6 = zzduVar4;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            } else {
                                                i31 = i48;
                                                i95 = i47 == true ? 1 : 0;
                                                i87 = i49;
                                                this = zzgmVar2;
                                                zzduVar6 = zzduVar4;
                                                iZzi2 = iZzj;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            }
                                        }
                                        break;
                                    case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                                    case 31:
                                    case 41:
                                    case 45:
                                        zzgmVar2 = zzgmVar4;
                                        unsafe6 = unsafe4;
                                        i47 = i18 == true ? 1 : 0;
                                        i15 = i33;
                                        i48 = i31;
                                        i39 = i2;
                                        zzduVar4 = zzduVar;
                                        if (z == 2) {
                                            if (z == 5) {
                                                iZzi2 = iZzj + 4;
                                                int i1110 = zzdv.zza;
                                                zzfhVar = (zzfh) zzflVar;
                                                zzfhVar.zzg(zzdv.zzb(bArr, iZzj));
                                                while (iZzi2 < i39) {
                                                    iZzi10 = zzdv.zzi(bArr, iZzi2, zzduVar4);
                                                    if (i47 == zzduVar4.zza) {
                                                        i31 = i48;
                                                        i95 = i47 == true ? 1 : 0;
                                                        this = zzgmVar2;
                                                        zzduVar6 = zzduVar4;
                                                        i87 = 1;
                                                        if (iZzi2 != iZzj) {
                                                            i31 = i31;
                                                            i3 = i3;
                                                            i85 = i39;
                                                            zzgmVar4 = this;
                                                            i93 = i95 == true ? 1 : 0;
                                                            i89 = -1;
                                                            i88 = 0;
                                                            i90 = i31;
                                                            unsafe7 = unsafe6;
                                                            i91 = i15;
                                                            iZzm = iZzi2;
                                                            i86 = 3;
                                                        } else {
                                                            i31 = i31;
                                                            i5 = i3;
                                                            i4 = i87;
                                                            zzduVar2 = zzduVar6;
                                                            i16 = i31;
                                                            unsafe = unsafe6;
                                                            i11 = 3;
                                                            i12 = iZzi2;
                                                        }
                                                    } else {
                                                        zzfhVar.zzg(zzdv.zzb(bArr, iZzi10));
                                                        iZzi2 = iZzi10 + 4;
                                                    }
                                                    break;
                                                }
                                                i31 = i48;
                                                i95 = i47 == true ? 1 : 0;
                                                this = zzgmVar2;
                                                zzduVar6 = zzduVar4;
                                                i87 = 1;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            }
                                            i31 = i48;
                                            i95 = i47;
                                            iZzj = iZzj;
                                            this = zzgmVar2;
                                            zzduVar6 = zzduVar4;
                                            i87 = 1;
                                            iZzi2 = iZzj;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                            break;
                                        } else {
                                            int i1111 = zzdv.zza;
                                            zzfhVar2 = (zzfh) zzflVar;
                                            iZzi9 = zzdv.zzi(bArr, iZzj, zzduVar4);
                                            i52 = zzduVar4.zza;
                                            i53 = iZzi9 + i52;
                                            if (i53 <= bArr.length) {
                                                throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            zzfhVar2.zzh(zzfhVar2.size() + (i52 / 4));
                                            while (iZzi9 < i53) {
                                                zzfhVar2.zzg(zzdv.zzb(bArr, iZzi9));
                                                iZzi9 += 4;
                                            }
                                            if (iZzi9 != i53) {
                                                throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i31 = i48;
                                            iZzj = iZzj;
                                            this = zzgmVar2;
                                            iZzi2 = iZzi9;
                                            i87 = 1;
                                            i95 = i47;
                                            zzduVar6 = zzduVar4;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        zzgmVar2 = zzgmVar4;
                                        unsafe6 = unsafe4;
                                        i47 = i18 == true ? 1 : 0;
                                        i15 = i33;
                                        i48 = i31;
                                        i39 = i2;
                                        zzduVar4 = zzduVar;
                                        if (z == 2) {
                                            if (z == 0) {
                                                int i1112 = zzdv.zza;
                                                zzdwVar = (zzdw) zzflVar;
                                                iZzl = zzdv.zzl(bArr, iZzj, zzduVar4);
                                                if (zzduVar4.zzb != 0) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                zzdwVar.zze(z3);
                                                while (iZzl < i39) {
                                                    iZzi11 = zzdv.zzi(bArr, iZzl, zzduVar4);
                                                    if (i47 == zzduVar4.zza) {
                                                        i31 = i48;
                                                        i95 = i47 == true ? 1 : 0;
                                                        iZzi2 = iZzl;
                                                        this = zzgmVar2;
                                                        zzduVar6 = zzduVar4;
                                                        i87 = 1;
                                                        if (iZzi2 != iZzj) {
                                                            i31 = i31;
                                                            i3 = i3;
                                                            i85 = i39;
                                                            zzgmVar4 = this;
                                                            i93 = i95 == true ? 1 : 0;
                                                            i89 = -1;
                                                            i88 = 0;
                                                            i90 = i31;
                                                            unsafe7 = unsafe6;
                                                            i91 = i15;
                                                            iZzm = iZzi2;
                                                            i86 = 3;
                                                        } else {
                                                            i31 = i31;
                                                            i5 = i3;
                                                            i4 = i87;
                                                            zzduVar2 = zzduVar6;
                                                            i16 = i31;
                                                            unsafe = unsafe6;
                                                            i11 = 3;
                                                            i12 = iZzi2;
                                                        }
                                                    } else {
                                                        iZzl = zzdv.zzl(bArr, iZzi11, zzduVar4);
                                                        if (zzduVar4.zzb != 0) {
                                                            z4 = true;
                                                        } else {
                                                            z4 = false;
                                                        }
                                                        zzdwVar.zze(z4);
                                                    }
                                                    break;
                                                }
                                                i31 = i48;
                                                i95 = i47 == true ? 1 : 0;
                                                iZzi2 = iZzl;
                                                this = zzgmVar2;
                                                zzduVar6 = zzduVar4;
                                                i87 = 1;
                                                if (iZzi2 != iZzj) {
                                                    i31 = i31;
                                                    i3 = i3;
                                                    i85 = i39;
                                                    zzgmVar4 = this;
                                                    i93 = i95 == true ? 1 : 0;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i90 = i31;
                                                    unsafe7 = unsafe6;
                                                    i91 = i15;
                                                    iZzm = iZzi2;
                                                    i86 = 3;
                                                } else {
                                                    i31 = i31;
                                                    i5 = i3;
                                                    i4 = i87;
                                                    zzduVar2 = zzduVar6;
                                                    i16 = i31;
                                                    unsafe = unsafe6;
                                                    i11 = 3;
                                                    i12 = iZzi2;
                                                }
                                            }
                                            i31 = i48;
                                            i95 = i47;
                                            iZzj = iZzj;
                                            this = zzgmVar2;
                                            zzduVar6 = zzduVar4;
                                            i87 = 1;
                                            iZzi2 = iZzj;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                            break;
                                        } else {
                                            int i1113 = zzdv.zza;
                                            zzdwVar2 = (zzdw) zzflVar;
                                            iZzi9 = zzdv.zzi(bArr, iZzj, zzduVar4);
                                            i54 = zzduVar4.zza + iZzi9;
                                            while (iZzi9 < i54) {
                                                iZzi9 = zzdv.zzl(bArr, iZzi9, zzduVar4);
                                                if (zzduVar4.zzb != 0) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                zzdwVar2.zze(z5);
                                            }
                                            if (iZzi9 != i54) {
                                                throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i31 = i48;
                                            iZzj = iZzj;
                                            this = zzgmVar2;
                                            iZzi2 = iZzi9;
                                            i87 = 1;
                                            i95 = i47;
                                            zzduVar6 = zzduVar4;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        }
                                        break;
                                    case 26:
                                        zzgmVar2 = zzgmVar4;
                                        unsafe6 = unsafe4;
                                        i47 = i18 == true ? 1 : 0;
                                        i15 = i33;
                                        i39 = i2;
                                        zzduVar4 = zzduVar;
                                        i48 = i31;
                                        if (z == 2) {
                                            if ((536870912 & j2) == 0) {
                                                iZzi9 = zzdv.zzi(bArr, iZzj, zzduVar4);
                                                i59 = zzduVar4.zza;
                                                if (i59 >= 0) {
                                                    throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i59 == 0) {
                                                    objArr = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                                                    zzflVar2 = zzflVar;
                                                    zzflVar2.add(objArr);
                                                } else {
                                                    objArr = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                                                    zzflVar2 = zzflVar;
                                                    zzflVar2.add(new String(bArr, iZzi9, i59, zzfm.zza));
                                                    iZzi9 += i59;
                                                }
                                                while (iZzi9 < i39) {
                                                    iZzi13 = zzdv.zzi(bArr, iZzi9, zzduVar4);
                                                    if (i47 == zzduVar4.zza) {
                                                        iZzi9 = zzdv.zzi(bArr, iZzi13, zzduVar4);
                                                        i60 = zzduVar4.zza;
                                                        if (i60 >= 0) {
                                                            throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i60 == 0) {
                                                            zzflVar2.add(objArr);
                                                        } else {
                                                            zzflVar2.add(new String(bArr, iZzi9, i60, zzfm.zza));
                                                            iZzi9 += i60;
                                                        }
                                                    }
                                                }
                                            } else {
                                                iZzi9 = zzdv.zzi(bArr, iZzj, zzduVar4);
                                                i55 = zzduVar4.zza;
                                                if (i55 >= 0) {
                                                    throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i55 == 0) {
                                                    zzflVar.add(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                                } else {
                                                    i56 = iZzi9 + i55;
                                                    if (zzhp.zzd(bArr, iZzi9, i56)) {
                                                        throw new zzfo("Protocol message had invalid UTF-8.");
                                                    }
                                                    zzflVar.add(new String(bArr, iZzi9, i55, zzfm.zza));
                                                    iZzi9 = i56;
                                                }
                                                while (iZzi9 < i39) {
                                                    iZzi12 = zzdv.zzi(bArr, iZzi9, zzduVar4);
                                                    if (i47 == zzduVar4.zza) {
                                                        iZzi9 = zzdv.zzi(bArr, iZzi12, zzduVar4);
                                                        i57 = zzduVar4.zza;
                                                        if (i57 >= 0) {
                                                            throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i57 == 0) {
                                                            zzflVar.add(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                                        } else {
                                                            i58 = iZzi9 + i57;
                                                            if (zzhp.zzd(bArr, iZzi9, i58)) {
                                                                throw new zzfo("Protocol message had invalid UTF-8.");
                                                            }
                                                            zzflVar.add(new String(bArr, iZzi9, i57, zzfm.zza));
                                                            iZzi9 = i58;
                                                        }
                                                    }
                                                }
                                            }
                                            i31 = i48;
                                            iZzj = iZzj;
                                            this = zzgmVar2;
                                            iZzi2 = iZzi9;
                                            i87 = 1;
                                            i95 = i47;
                                            zzduVar6 = zzduVar4;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        }
                                        i31 = i48;
                                        i95 = i47;
                                        iZzj = iZzj;
                                        this = zzgmVar2;
                                        zzduVar6 = zzduVar4;
                                        i87 = 1;
                                        iZzi2 = iZzj;
                                        if (iZzi2 != iZzj) {
                                            i31 = i31;
                                            i3 = i3;
                                            i85 = i39;
                                            zzgmVar4 = this;
                                            i93 = i95 == true ? 1 : 0;
                                            i89 = -1;
                                            i88 = 0;
                                            i90 = i31;
                                            unsafe7 = unsafe6;
                                            i91 = i15;
                                            iZzm = iZzi2;
                                            i86 = 3;
                                        } else {
                                            i31 = i31;
                                            i5 = i3;
                                            i4 = i87;
                                            zzduVar2 = zzduVar6;
                                            i16 = i31;
                                            unsafe = unsafe6;
                                            i11 = 3;
                                            i12 = iZzi2;
                                        }
                                        break;
                                    case 27:
                                        unsafe6 = unsafe4;
                                        i61 = iZzj;
                                        if (z == 2) {
                                            i39 = i2;
                                            i15 = i33;
                                            iZzj = i61;
                                            this = this;
                                            i87 = 1;
                                            zzduVar6 = zzduVar;
                                            iZzi2 = zzdv.zze(zzv(i33), i18 == true ? 1 : 0, bArr, i61, i2, zzflVar, zzduVar);
                                            i95 = i18 == true ? 1 : 0;
                                        } else {
                                            i39 = i2;
                                            i15 = i33;
                                            this = this;
                                            i31 = i31;
                                            i95 = i18 == true ? 1 : 0;
                                            zzduVar6 = zzduVar;
                                            iZzj = i61;
                                            i87 = 1;
                                            iZzi2 = iZzj;
                                        }
                                        if (iZzi2 != iZzj) {
                                            i31 = i31;
                                            i3 = i3;
                                            i85 = i39;
                                            zzgmVar4 = this;
                                            i93 = i95 == true ? 1 : 0;
                                            i89 = -1;
                                            i88 = 0;
                                            i90 = i31;
                                            unsafe7 = unsafe6;
                                            i91 = i15;
                                            iZzm = iZzi2;
                                            i86 = 3;
                                        } else {
                                            i31 = i31;
                                            i5 = i3;
                                            i4 = i87;
                                            zzduVar2 = zzduVar6;
                                            i16 = i31;
                                            unsafe = unsafe6;
                                            i11 = 3;
                                            i12 = iZzi2;
                                        }
                                        break;
                                    case 28:
                                        i62 = i2;
                                        unsafe6 = unsafe4;
                                        i63 = iZzj;
                                        i64 = i31;
                                        i65 = 1;
                                        if (z == 2) {
                                            iZzi2 = zzdv.zzi(bArr, i63, zzduVar);
                                            i66 = zzduVar.zza;
                                            if (i66 >= 0) {
                                                throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i66 <= bArr.length - iZzi2) {
                                                throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            if (i66 == 0) {
                                                zzflVar.add(zzeg.zza);
                                            } else {
                                                zzflVar.add(zzeg.zzk(bArr, iZzi2, i66));
                                                iZzi2 += i66;
                                            }
                                            while (iZzi2 < i62) {
                                                iZzi14 = zzdv.zzi(bArr, iZzi2, zzduVar);
                                                if (i18 == zzduVar.zza) {
                                                    i31 = i64;
                                                    zzduVar6 = zzduVar;
                                                    i15 = i33;
                                                    i87 = i65;
                                                    i39 = i62;
                                                    i95 = i18 == true ? 1 : 0;
                                                    iZzj = i63;
                                                    if (iZzi2 != iZzj) {
                                                        i31 = i31;
                                                        i3 = i3;
                                                        i85 = i39;
                                                        zzgmVar4 = this;
                                                        i93 = i95 == true ? 1 : 0;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i90 = i31;
                                                        unsafe7 = unsafe6;
                                                        i91 = i15;
                                                        iZzm = iZzi2;
                                                        i86 = 3;
                                                    } else {
                                                        i31 = i31;
                                                        i5 = i3;
                                                        i4 = i87;
                                                        zzduVar2 = zzduVar6;
                                                        i16 = i31;
                                                        unsafe = unsafe6;
                                                        i11 = 3;
                                                        i12 = iZzi2;
                                                    }
                                                    break;
                                                } else {
                                                    iZzi2 = zzdv.zzi(bArr, iZzi14, zzduVar);
                                                    i67 = zzduVar.zza;
                                                    if (i67 >= 0) {
                                                        throw new zzfo("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i67 <= bArr.length - iZzi2) {
                                                        throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    if (i67 == 0) {
                                                        zzflVar.add(zzeg.zza);
                                                    } else {
                                                        zzflVar.add(zzeg.zzk(bArr, iZzi2, i67));
                                                        iZzi2 += i67;
                                                    }
                                                }
                                            }
                                            i31 = i64;
                                            zzduVar6 = zzduVar;
                                            i15 = i33;
                                            i87 = i65;
                                            i39 = i62;
                                            i95 = i18 == true ? 1 : 0;
                                            iZzj = i63;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        } else {
                                            this = this;
                                            i31 = i64;
                                            zzduVar6 = zzduVar;
                                            i15 = i33;
                                            i87 = 1;
                                            i39 = i62;
                                            i95 = i18 == true ? 1 : 0;
                                            iZzj = i63;
                                            iZzi2 = iZzj;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i62 = i2;
                                        unsafe6 = unsafe4;
                                        i63 = iZzj;
                                        if (z == 2) {
                                            iZzk = zzdv.zzf(bArr, i63, zzflVar, zzduVar);
                                        } else if (z == 0) {
                                            this = this;
                                            i39 = i62;
                                            i95 = i18 == true ? 1 : 0;
                                            zzduVar6 = zzduVar;
                                            iZzj = i63;
                                            i15 = i33;
                                            i87 = 1;
                                            iZzi2 = iZzj;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        } else {
                                            iZzk = zzdv.zzk(i18 == true ? 1 : 0, bArr, i63, i2, zzflVar, zzduVar);
                                        }
                                        zzfjVarZzu = zzgmVar4.zzu(i33);
                                        zzhfVar = zzgmVar4.zzl;
                                        int i1114 = zzgv.zza;
                                        if (zzfjVarZzu != null) {
                                            i68 = iZzk;
                                            i64 = i31;
                                            i65 = 1;
                                        } else if (zzflVar != null) {
                                            size2 = zzflVar.size();
                                            objZzo2 = null;
                                            i69 = 0;
                                            i70 = 0;
                                            while (i69 < size2) {
                                                int i1115 = iZzk;
                                                num = (Integer) zzflVar.get(i69);
                                                iIntValue2 = num.intValue();
                                                if (zzfjVarZzu.zza(iIntValue2)) {
                                                    if (i69 != i70) {
                                                        zzflVar.set(i70, num);
                                                    }
                                                    i70++;
                                                    i72 = 1;
                                                    i71 = i31;
                                                } else {
                                                    i71 = i31;
                                                    objZzo2 = zzgv.zzo(obj, i71, iIntValue2, objZzo2, zzhfVar);
                                                    i72 = 1;
                                                }
                                                i69 += i72;
                                                i31 = i71;
                                                iZzk = i1115;
                                            }
                                            i68 = iZzk;
                                            i64 = i31;
                                            i65 = 1;
                                            if (i70 != size2) {
                                                zzflVar.subList(i70, size2).clear();
                                            }
                                        } else {
                                            i68 = iZzk;
                                            i64 = i31;
                                            i65 = 1;
                                            it = zzflVar.iterator();
                                            objZzo = null;
                                            while (it.hasNext()) {
                                                iIntValue = ((Integer) it.next()).intValue();
                                                if (!zzfjVarZzu.zza(iIntValue)) {
                                                    objZzo = zzgv.zzo(obj, i64, iIntValue, objZzo, zzhfVar);
                                                    it.remove();
                                                }
                                            }
                                        }
                                        iZzi2 = i68;
                                        i31 = i64;
                                        zzduVar6 = zzduVar;
                                        i15 = i33;
                                        i87 = i65;
                                        i39 = i62;
                                        i95 = i18 == true ? 1 : 0;
                                        iZzj = i63;
                                        if (iZzi2 != iZzj) {
                                            i31 = i31;
                                            i3 = i3;
                                            i85 = i39;
                                            zzgmVar4 = this;
                                            i93 = i95 == true ? 1 : 0;
                                            i89 = -1;
                                            i88 = 0;
                                            i90 = i31;
                                            unsafe7 = unsafe6;
                                            i91 = i15;
                                            iZzm = iZzi2;
                                            i86 = 3;
                                        } else {
                                            i31 = i31;
                                            i5 = i3;
                                            i4 = i87;
                                            zzduVar2 = zzduVar6;
                                            i16 = i31;
                                            unsafe = unsafe6;
                                            i11 = 3;
                                            i12 = iZzi2;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i62 = i2;
                                        unsafe6 = unsafe4;
                                        i63 = iZzj;
                                        if (z == 2) {
                                            if (z == 0) {
                                                int i1116 = zzdv.zza;
                                                zzfhVar3 = (zzfh) zzflVar;
                                                iZzi15 = zzdv.zzi(bArr, i63, zzduVar);
                                                zzfhVar3.zzg(zzej.zzb(zzduVar.zza));
                                                while (iZzi15 < i62) {
                                                    iZzi16 = zzdv.zzi(bArr, iZzi15, zzduVar);
                                                    if (i18 == zzduVar.zza) {
                                                        iZzi15 = zzdv.zzi(bArr, iZzi16, zzduVar);
                                                        zzfhVar3.zzg(zzej.zzb(zzduVar.zza));
                                                    }
                                                }
                                            }
                                            this = zzgmVar4;
                                            i39 = i62;
                                            i95 = i18 == true ? 1 : 0;
                                            zzduVar6 = zzduVar;
                                            iZzj = i63;
                                            i15 = i33;
                                            i87 = 1;
                                            iZzi2 = iZzj;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        } else {
                                            int i1117 = zzdv.zza;
                                            zzfhVar4 = (zzfh) zzflVar;
                                            iZzi15 = zzdv.zzi(bArr, i63, zzduVar);
                                            i73 = zzduVar.zza + iZzi15;
                                            while (iZzi15 < i73) {
                                                iZzi15 = zzdv.zzi(bArr, iZzi15, zzduVar);
                                                zzfhVar4.zzg(zzej.zzb(zzduVar.zza));
                                            }
                                            if (iZzi15 != i73) {
                                                throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        this = zzgmVar4;
                                        iZzi2 = iZzi15;
                                        i39 = i62;
                                        i95 = i18 == true ? 1 : 0;
                                        zzduVar6 = zzduVar;
                                        iZzj = i63;
                                        i15 = i33;
                                        i87 = 1;
                                        if (iZzi2 != iZzj) {
                                            i31 = i31;
                                            i3 = i3;
                                            i85 = i39;
                                            zzgmVar4 = this;
                                            i93 = i95 == true ? 1 : 0;
                                            i89 = -1;
                                            i88 = 0;
                                            i90 = i31;
                                            unsafe7 = unsafe6;
                                            i91 = i15;
                                            iZzm = iZzi2;
                                            i86 = 3;
                                        } else {
                                            i31 = i31;
                                            i5 = i3;
                                            i4 = i87;
                                            zzduVar2 = zzduVar6;
                                            i16 = i31;
                                            unsafe = unsafe6;
                                            i11 = 3;
                                            i12 = iZzi2;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        i62 = i2;
                                        unsafe6 = unsafe4;
                                        i63 = iZzj;
                                        if (z == 2) {
                                            if (z == 0) {
                                                int i1118 = zzdv.zza;
                                                zzfyVar5 = (zzfy) zzflVar;
                                                iZzi15 = zzdv.zzl(bArr, i63, zzduVar);
                                                zzfyVar5.zzf(zzej.zzc(zzduVar.zzb));
                                                while (iZzi15 < i62) {
                                                    iZzi17 = zzdv.zzi(bArr, iZzi15, zzduVar);
                                                    if (i18 == zzduVar.zza) {
                                                        iZzi15 = zzdv.zzl(bArr, iZzi17, zzduVar);
                                                        zzfyVar5.zzf(zzej.zzc(zzduVar.zzb));
                                                    }
                                                }
                                            }
                                            this = zzgmVar4;
                                            i39 = i62;
                                            i95 = i18 == true ? 1 : 0;
                                            zzduVar6 = zzduVar;
                                            iZzj = i63;
                                            i15 = i33;
                                            i87 = 1;
                                            iZzi2 = iZzj;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        } else {
                                            int i1119 = zzdv.zza;
                                            zzfyVar6 = (zzfy) zzflVar;
                                            iZzi15 = zzdv.zzi(bArr, i63, zzduVar);
                                            i74 = zzduVar.zza + iZzi15;
                                            while (iZzi15 < i74) {
                                                iZzi15 = zzdv.zzl(bArr, iZzi15, zzduVar);
                                                zzfyVar6.zzf(zzej.zzc(zzduVar.zzb));
                                            }
                                            if (iZzi15 != i74) {
                                                throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        this = zzgmVar4;
                                        iZzi2 = iZzi15;
                                        i39 = i62;
                                        i95 = i18 == true ? 1 : 0;
                                        zzduVar6 = zzduVar;
                                        iZzj = i63;
                                        i15 = i33;
                                        i87 = 1;
                                        if (iZzi2 != iZzj) {
                                            i31 = i31;
                                            i3 = i3;
                                            i85 = i39;
                                            zzgmVar4 = this;
                                            i93 = i95 == true ? 1 : 0;
                                            i89 = -1;
                                            i88 = 0;
                                            i90 = i31;
                                            unsafe7 = unsafe6;
                                            i91 = i15;
                                            iZzm = iZzi2;
                                            i86 = 3;
                                        } else {
                                            i31 = i31;
                                            i5 = i3;
                                            i4 = i87;
                                            zzduVar2 = zzduVar6;
                                            i16 = i31;
                                            unsafe = unsafe6;
                                            i11 = 3;
                                            i12 = iZzi2;
                                        }
                                        break;
                                    default:
                                        if (z == 3) {
                                            i75 = ((i18 == true ? 1 : 0) & (-8)) | 4;
                                            zzgtVarZzv = zzgmVar4.zzv(i33);
                                            i63 = iZzj;
                                            unsafe6 = unsafe4;
                                            iZzi15 = zzdv.zzc(zzgtVarZzv, bArr, iZzj, i2, i75, zzduVar);
                                            zzflVar.add(zzduVar.zzc);
                                            i76 = i2;
                                            while (iZzi15 < i76) {
                                                iZzi18 = zzdv.zzi(bArr, iZzi15, zzduVar);
                                                if (i18 == zzduVar.zza) {
                                                    i62 = i76;
                                                    this = zzgmVar4;
                                                    iZzi2 = iZzi15;
                                                    i39 = i62;
                                                    i95 = i18 == true ? 1 : 0;
                                                    zzduVar6 = zzduVar;
                                                    iZzj = i63;
                                                    i15 = i33;
                                                    i87 = 1;
                                                    if (iZzi2 != iZzj) {
                                                        i31 = i31;
                                                        i3 = i3;
                                                        i85 = i39;
                                                        zzgmVar4 = this;
                                                        i93 = i95 == true ? 1 : 0;
                                                        i89 = -1;
                                                        i88 = 0;
                                                        i90 = i31;
                                                        unsafe7 = unsafe6;
                                                        i91 = i15;
                                                        iZzm = iZzi2;
                                                        i86 = 3;
                                                    } else {
                                                        i31 = i31;
                                                        i5 = i3;
                                                        i4 = i87;
                                                        zzduVar2 = zzduVar6;
                                                        i16 = i31;
                                                        unsafe = unsafe6;
                                                        i11 = 3;
                                                        i12 = iZzi2;
                                                    }
                                                } else {
                                                    iZzi15 = zzdv.zzc(zzgtVarZzv, bArr, iZzi18, i2, i75, zzduVar);
                                                    zzflVar.add(zzduVar.zzc);
                                                    i76 = i76;
                                                    i75 = i75;
                                                }
                                                break;
                                            }
                                            i62 = i76;
                                            this = zzgmVar4;
                                            iZzi2 = iZzi15;
                                            i39 = i62;
                                            i95 = i18 == true ? 1 : 0;
                                            zzduVar6 = zzduVar;
                                            iZzj = i63;
                                            i15 = i33;
                                            i87 = 1;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        } else {
                                            unsafe6 = unsafe4;
                                            i95 = i18 == true ? 1 : 0;
                                            zzduVar6 = zzduVar;
                                            i15 = i33;
                                            i87 = 1;
                                            iZzj = iZzj;
                                            this = zzgmVar4;
                                            i39 = i2;
                                            iZzi2 = iZzj;
                                            if (iZzi2 != iZzj) {
                                                i31 = i31;
                                                i3 = i3;
                                                i85 = i39;
                                                zzgmVar4 = this;
                                                i93 = i95 == true ? 1 : 0;
                                                i89 = -1;
                                                i88 = 0;
                                                i90 = i31;
                                                unsafe7 = unsafe6;
                                                i91 = i15;
                                                iZzm = iZzi2;
                                                i86 = 3;
                                            } else {
                                                i31 = i31;
                                                i5 = i3;
                                                i4 = i87;
                                                zzduVar2 = zzduVar6;
                                                i16 = i31;
                                                unsafe = unsafe6;
                                                i11 = 3;
                                                i12 = iZzi2;
                                            }
                                        }
                                        break;
                                }
                            } else {
                                zzduVar3 = zzduVar;
                                i36 = 1;
                                i37 = iZzj;
                                this = zzgmVar4;
                                i34 = i18 == true ? 1 : 0;
                                if (iZzr == 50) {
                                    unsafe = unsafe4;
                                    j3 = iArr[i33 + 2] & 1048575;
                                    switch (iZzr) {
                                        case 51:
                                            zzduVar2 = zzduVar;
                                            i77 = i34 == true ? 1 : 0;
                                            i15 = i33;
                                            i78 = i37;
                                            i16 = i31;
                                            i4 = 1;
                                            i11 = 3;
                                            this = this;
                                            if (z == 1) {
                                                iZzl2 = i78 + 8;
                                                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zzdv.zzo(bArr, i78))));
                                                unsafe.putInt(obj, j3, i16);
                                                iZzm = iZzl2;
                                            } else {
                                                iZzm = i78;
                                            }
                                            if (iZzm != i78) {
                                                i78 = i78;
                                                i85 = i2;
                                                i3 = i3;
                                                unsafe7 = unsafe;
                                                zzgmVar4 = this;
                                                zzduVar6 = zzduVar2;
                                                i87 = i4;
                                                i90 = i16;
                                                i86 = i11;
                                                i89 = -1;
                                                i88 = 0;
                                                i93 = i77;
                                                i91 = i15;
                                            } else {
                                                i78 = i78;
                                                i5 = i3;
                                                i12 = iZzm;
                                                i95 = i77;
                                            }
                                            break;
                                        case 52:
                                            zzduVar2 = zzduVar;
                                            i77 = i34 == true ? 1 : 0;
                                            i15 = i33;
                                            i78 = i37;
                                            i16 = i31;
                                            i4 = 1;
                                            i11 = 3;
                                            this = this;
                                            if (z == 5) {
                                                iZzl2 = i78 + 4;
                                                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zzdv.zzb(bArr, i78))));
                                                unsafe.putInt(obj, j3, i16);
                                                iZzm = iZzl2;
                                            } else {
                                                iZzm = i78;
                                            }
                                            if (iZzm != i78) {
                                                i78 = i78;
                                                i85 = i2;
                                                i3 = i3;
                                                unsafe7 = unsafe;
                                                zzgmVar4 = this;
                                                zzduVar6 = zzduVar2;
                                                i87 = i4;
                                                i90 = i16;
                                                i86 = i11;
                                                i89 = -1;
                                                i88 = 0;
                                                i93 = i77;
                                                i91 = i15;
                                            } else {
                                                i78 = i78;
                                                i5 = i3;
                                                i12 = iZzm;
                                                i95 = i77;
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            zzduVar2 = zzduVar;
                                            i77 = i34 == true ? 1 : 0;
                                            i15 = i33;
                                            i78 = i37;
                                            i16 = i31;
                                            i4 = 1;
                                            i11 = 3;
                                            this = this;
                                            if (z == 0) {
                                                iZzl2 = zzdv.zzl(bArr, i78, zzduVar2);
                                                unsafe.putObject(obj, j, Long.valueOf(zzduVar2.zzb));
                                                unsafe.putInt(obj, j3, i16);
                                                iZzm = iZzl2;
                                            } else {
                                                iZzm = i78;
                                            }
                                            if (iZzm != i78) {
                                                i78 = i78;
                                                i85 = i2;
                                                i3 = i3;
                                                unsafe7 = unsafe;
                                                zzgmVar4 = this;
                                                zzduVar6 = zzduVar2;
                                                i87 = i4;
                                                i90 = i16;
                                                i86 = i11;
                                                i89 = -1;
                                                i88 = 0;
                                                i93 = i77;
                                                i91 = i15;
                                            } else {
                                                i78 = i78;
                                                i5 = i3;
                                                i12 = iZzm;
                                                i95 = i77;
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            zzduVar2 = zzduVar;
                                            i77 = i34 == true ? 1 : 0;
                                            i15 = i33;
                                            i78 = i37;
                                            i16 = i31;
                                            i4 = 1;
                                            i11 = 3;
                                            this = this;
                                            if (z == 0) {
                                                iZzl2 = zzdv.zzi(bArr, i78, zzduVar2);
                                                unsafe.putObject(obj, j, Integer.valueOf(zzduVar2.zza));
                                                unsafe.putInt(obj, j3, i16);
                                                iZzm = iZzl2;
                                            } else {
                                                iZzm = i78;
                                            }
                                            if (iZzm != i78) {
                                                i78 = i78;
                                                i85 = i2;
                                                i3 = i3;
                                                unsafe7 = unsafe;
                                                zzgmVar4 = this;
                                                zzduVar6 = zzduVar2;
                                                i87 = i4;
                                                i90 = i16;
                                                i86 = i11;
                                                i89 = -1;
                                                i88 = 0;
                                                i93 = i77;
                                                i91 = i15;
                                            } else {
                                                i78 = i78;
                                                i5 = i3;
                                                i12 = iZzm;
                                                i95 = i77;
                                            }
                                            break;
                                        case 56:
                                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                            zzduVar2 = zzduVar;
                                            i77 = i34 == true ? 1 : 0;
                                            i15 = i33;
                                            i78 = i37;
                                            i16 = i31;
                                            i4 = 1;
                                            i11 = 3;
                                            this = this;
                                            if (z == 1) {
                                                iZzl2 = i78 + 8;
                                                unsafe.putObject(obj, j, Long.valueOf(zzdv.zzo(bArr, i78)));
                                                unsafe.putInt(obj, j3, i16);
                                                iZzm = iZzl2;
                                            } else {
                                                iZzm = i78;
                                            }
                                            if (iZzm != i78) {
                                                i78 = i78;
                                                i85 = i2;
                                                i3 = i3;
                                                unsafe7 = unsafe;
                                                zzgmVar4 = this;
                                                zzduVar6 = zzduVar2;
                                                i87 = i4;
                                                i90 = i16;
                                                i86 = i11;
                                                i89 = -1;
                                                i88 = 0;
                                                i93 = i77;
                                                i91 = i15;
                                            } else {
                                                i78 = i78;
                                                i5 = i3;
                                                i12 = iZzm;
                                                i95 = i77;
                                            }
                                            break;
                                        case 57:
                                        case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                                            zzduVar2 = zzduVar;
                                            i77 = i34 == true ? 1 : 0;
                                            i15 = i33;
                                            i78 = i37;
                                            i16 = i31;
                                            i11 = 3;
                                            this = this;
                                            if (z == 5) {
                                                iZzl3 = i78 + 4;
                                                unsafe.putObject(obj, j, Integer.valueOf(zzdv.zzb(bArr, i78)));
                                                unsafe.putInt(obj, j3, i16);
                                                iZzm = iZzl3;
                                                i4 = 1;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                            }
                                            i4 = 1;
                                            iZzm = i78;
                                            if (iZzm != i78) {
                                                i78 = i78;
                                                i85 = i2;
                                                i3 = i3;
                                                unsafe7 = unsafe;
                                                zzgmVar4 = this;
                                                zzduVar6 = zzduVar2;
                                                i87 = i4;
                                                i90 = i16;
                                                i86 = i11;
                                                i89 = -1;
                                                i88 = 0;
                                                i93 = i77;
                                                i91 = i15;
                                            } else {
                                                i78 = i78;
                                                i5 = i3;
                                                i12 = iZzm;
                                                i95 = i77;
                                            }
                                            break;
                                        case 58:
                                            zzduVar2 = zzduVar;
                                            i77 = i34 == true ? 1 : 0;
                                            i15 = i33;
                                            i78 = i37;
                                            i16 = i31;
                                            i11 = 3;
                                            this = this;
                                            if (z == 0) {
                                                iZzl3 = zzdv.zzl(bArr, i78, zzduVar2);
                                                if (zzduVar2.zzb != 0) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                unsafe.putObject(obj, j, Boolean.valueOf(z6));
                                                unsafe.putInt(obj, j3, i16);
                                                iZzm = iZzl3;
                                                i4 = 1;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                            }
                                            i4 = 1;
                                            iZzm = i78;
                                            if (iZzm != i78) {
                                                i78 = i78;
                                                i85 = i2;
                                                i3 = i3;
                                                unsafe7 = unsafe;
                                                zzgmVar4 = this;
                                                zzduVar6 = zzduVar2;
                                                i87 = i4;
                                                i90 = i16;
                                                i86 = i11;
                                                i89 = -1;
                                                i88 = 0;
                                                i93 = i77;
                                                i91 = i15;
                                            } else {
                                                i78 = i78;
                                                i5 = i3;
                                                i12 = iZzm;
                                                i95 = i77;
                                            }
                                            break;
                                        case 59:
                                            i77 = i34 == true ? 1 : 0;
                                            i15 = i33;
                                            i78 = i37;
                                            i16 = i31;
                                            i11 = 3;
                                            this = this;
                                            if (z == 2) {
                                                iZzi19 = zzdv.zzi(bArr, i78, zzduVar);
                                                i79 = zzduVar.zza;
                                                if (i79 == 0) {
                                                    unsafe.putObject(obj, j, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                                } else {
                                                    i80 = iZzi19 + i79;
                                                    if ((i17 & 536870912) == 0) {
                                                    }
                                                    unsafe.putObject(obj, j, new String(bArr, iZzi19, i79, zzfm.zza));
                                                    iZzi19 = i80;
                                                }
                                                unsafe.putInt(obj, j3, i16);
                                                iZzm = iZzi19;
                                                zzduVar2 = zzduVar;
                                                i4 = 1;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                                break;
                                            } else {
                                                zzduVar2 = zzduVar;
                                                i4 = 1;
                                                iZzm = i78;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                            }
                                            break;
                                        case 60:
                                            i78 = i37;
                                            if (z == 2) {
                                                Object objZzy3 = zzy(obj, i31, i33);
                                                zzgt zzgtVarZzv4 = zzv(i33);
                                                i11 = 3;
                                                i77 = i34 == true ? 1 : 0;
                                                int iZzn4 = zzdv.zzn(objZzy3, zzgtVarZzv4, bArr, i78, i2, zzduVar);
                                                zzG(obj, i31, i33, objZzy3);
                                                this = this;
                                                i15 = i33;
                                                i16 = i31;
                                                i4 = 1;
                                                iZzm = iZzn4;
                                                zzduVar2 = zzduVar;
                                            } else {
                                                i77 = i34 == true ? 1 : 0;
                                                i11 = 3;
                                                zzduVar2 = zzduVar;
                                                this = this;
                                                i15 = i33;
                                                i4 = 1;
                                                i16 = i31;
                                                iZzm = i78;
                                            }
                                            if (iZzm != i78) {
                                                i78 = i78;
                                                i85 = i2;
                                                i3 = i3;
                                                unsafe7 = unsafe;
                                                zzgmVar4 = this;
                                                zzduVar6 = zzduVar2;
                                                i87 = i4;
                                                i90 = i16;
                                                i86 = i11;
                                                i89 = -1;
                                                i88 = 0;
                                                i93 = i77;
                                                i91 = i15;
                                            } else {
                                                i78 = i78;
                                                i5 = i3;
                                                i12 = iZzm;
                                                i95 = i77;
                                            }
                                            break;
                                        case 61:
                                            i81 = i34 == true ? 1 : 0;
                                            i82 = i33;
                                            i78 = i37;
                                            i83 = i31;
                                            zzgmVar3 = this;
                                            zzduVar5 = zzduVar;
                                            if (z == 2) {
                                                int iZza2 = zzdv.zza(bArr, i78, zzduVar5);
                                                unsafe.putObject(obj, j, zzduVar5.zzc);
                                                unsafe.putInt(obj, j3, i83);
                                                iZzm = iZza2;
                                                i77 = i81;
                                                i15 = i82;
                                                i4 = 1;
                                                i11 = 3;
                                                i16 = i83;
                                                zzduVar2 = zzduVar5;
                                                this = zzgmVar3;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                            } else {
                                                i77 = i81 == true ? 1 : 0;
                                                i15 = i82;
                                                i4 = 1;
                                                i11 = 3;
                                                i16 = i83;
                                                zzduVar2 = zzduVar5;
                                                this = zzgmVar3;
                                                iZzm = i78;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                            }
                                            break;
                                        case 63:
                                            i77 = i34 == true ? 1 : 0;
                                            i82 = i33;
                                            i78 = i37;
                                            i83 = i31;
                                            zzgmVar3 = this;
                                            zzduVar5 = zzduVar;
                                            if (z == 0) {
                                                iZzm = zzdv.zzi(bArr, i78, zzduVar5);
                                                i84 = zzduVar5.zza;
                                                zzfjVarZzu2 = zzgmVar3.zzu(i82);
                                                if (zzfjVarZzu2 != null) {
                                                    i81 = i77 == true ? 1 : 0;
                                                    unsafe.putObject(obj, j, Integer.valueOf(i84));
                                                    unsafe.putInt(obj, j3, i83);
                                                } else {
                                                    i81 = i77 == true ? 1 : 0;
                                                    unsafe.putObject(obj, j, Integer.valueOf(i84));
                                                    unsafe.putInt(obj, j3, i83);
                                                }
                                                i77 = i81;
                                                i15 = i82;
                                                i4 = 1;
                                                i11 = 3;
                                                i16 = i83;
                                                zzduVar2 = zzduVar5;
                                                this = zzgmVar3;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                            }
                                            zzduVar2 = zzduVar5;
                                            i15 = i82;
                                            i4 = 1;
                                            i11 = 3;
                                            i16 = i83;
                                            this = zzgmVar3;
                                            iZzm = i78;
                                            if (iZzm != i78) {
                                                i78 = i78;
                                                i85 = i2;
                                                i3 = i3;
                                                unsafe7 = unsafe;
                                                zzgmVar4 = this;
                                                zzduVar6 = zzduVar2;
                                                i87 = i4;
                                                i90 = i16;
                                                i86 = i11;
                                                i89 = -1;
                                                i88 = 0;
                                                i93 = i77;
                                                i91 = i15;
                                            } else {
                                                i78 = i78;
                                                i5 = i3;
                                                i12 = iZzm;
                                                i95 = i77;
                                            }
                                            break;
                                        case 66:
                                            i77 = i34 == true ? 1 : 0;
                                            i82 = i33;
                                            i78 = i37;
                                            i83 = i31;
                                            zzgmVar3 = this;
                                            zzduVar5 = zzduVar;
                                            if (z == 0) {
                                                iZzm = zzdv.zzi(bArr, i78, zzduVar5);
                                                unsafe.putObject(obj, j, Integer.valueOf(zzej.zzb(zzduVar5.zza)));
                                                unsafe.putInt(obj, j3, i83);
                                                zzduVar2 = zzduVar5;
                                                i15 = i82;
                                                i4 = 1;
                                                i11 = 3;
                                                i16 = i83;
                                                this = zzgmVar3;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                            }
                                            zzduVar2 = zzduVar5;
                                            i15 = i82;
                                            i4 = 1;
                                            i11 = 3;
                                            i16 = i83;
                                            this = zzgmVar3;
                                            iZzm = i78;
                                            if (iZzm != i78) {
                                                i78 = i78;
                                                i85 = i2;
                                                i3 = i3;
                                                unsafe7 = unsafe;
                                                zzgmVar4 = this;
                                                zzduVar6 = zzduVar2;
                                                i87 = i4;
                                                i90 = i16;
                                                i86 = i11;
                                                i89 = -1;
                                                i88 = 0;
                                                i93 = i77;
                                                i91 = i15;
                                            } else {
                                                i78 = i78;
                                                i5 = i3;
                                                i12 = iZzm;
                                                i95 = i77;
                                            }
                                            break;
                                        case 67:
                                            i77 = i34 == true ? 1 : 0;
                                            i82 = i33;
                                            i78 = i37;
                                            i83 = i31;
                                            zzgmVar3 = this;
                                            zzduVar5 = zzduVar;
                                            if (z == 0) {
                                                iZzm = zzdv.zzl(bArr, i78, zzduVar5);
                                                unsafe.putObject(obj, j, Long.valueOf(zzej.zzc(zzduVar5.zzb)));
                                                unsafe.putInt(obj, j3, i83);
                                                zzduVar2 = zzduVar5;
                                                i15 = i82;
                                                i4 = 1;
                                                i11 = 3;
                                                i16 = i83;
                                                this = zzgmVar3;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                            }
                                            zzduVar2 = zzduVar5;
                                            i15 = i82;
                                            i4 = 1;
                                            i11 = 3;
                                            i16 = i83;
                                            this = zzgmVar3;
                                            iZzm = i78;
                                            if (iZzm != i78) {
                                                i78 = i78;
                                                i85 = i2;
                                                i3 = i3;
                                                unsafe7 = unsafe;
                                                zzgmVar4 = this;
                                                zzduVar6 = zzduVar2;
                                                i87 = i4;
                                                i90 = i16;
                                                i86 = i11;
                                                i89 = -1;
                                                i88 = 0;
                                                i93 = i77;
                                                i91 = i15;
                                            } else {
                                                i78 = i78;
                                                i5 = i3;
                                                i12 = iZzm;
                                                i95 = i77;
                                            }
                                            break;
                                        case 68:
                                            if (z == 3) {
                                                int i125 = ((i34 == true ? 1 : 0) & (-8)) | 4;
                                                zzgmVar3 = this;
                                                Object objZzy4 = zzgmVar3.zzy(obj, i31, i33);
                                                zzgt zzgtVarZzv5 = zzgmVar3.zzv(i33);
                                                i77 = i34 == true ? 1 : 0;
                                                i78 = i37;
                                                iZzm = zzdv.zzm(objZzy4, zzgtVarZzv5, bArr, i37, i2, i125, zzduVar);
                                                zzgmVar3.zzG(obj, i31, i33, objZzy4);
                                                i16 = i31;
                                                zzduVar2 = zzduVar;
                                                i15 = i33;
                                                i4 = 1;
                                                i11 = 3;
                                                this = zzgmVar3;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                            } else {
                                                i77 = i34 == true ? 1 : 0;
                                                zzduVar2 = zzduVar;
                                                i11 = 3;
                                                i15 = i33;
                                                i78 = i37;
                                                i16 = i31;
                                                i4 = 1;
                                                this = this;
                                                iZzm = i78;
                                                if (iZzm != i78) {
                                                    i78 = i78;
                                                    i85 = i2;
                                                    i3 = i3;
                                                    unsafe7 = unsafe;
                                                    zzgmVar4 = this;
                                                    zzduVar6 = zzduVar2;
                                                    i87 = i4;
                                                    i90 = i16;
                                                    i86 = i11;
                                                    i89 = -1;
                                                    i88 = 0;
                                                    i93 = i77;
                                                    i91 = i15;
                                                } else {
                                                    i78 = i78;
                                                    i5 = i3;
                                                    i12 = iZzm;
                                                    i95 = i77;
                                                }
                                            }
                                            break;
                                        default:
                                            this = this;
                                            zzduVar2 = zzduVar;
                                            i77 = i34 == true ? 1 : 0;
                                            i15 = i33;
                                            i78 = i37;
                                            i16 = i31;
                                            i4 = 1;
                                            i11 = 3;
                                            iZzm = i78;
                                            if (iZzm != i78) {
                                                i78 = i78;
                                                i85 = i2;
                                                i3 = i3;
                                                unsafe7 = unsafe;
                                                zzgmVar4 = this;
                                                zzduVar6 = zzduVar2;
                                                i87 = i4;
                                                i90 = i16;
                                                i86 = i11;
                                                i89 = -1;
                                                i88 = 0;
                                                i93 = i77;
                                                i91 = i15;
                                            } else {
                                                i78 = i78;
                                                i5 = i3;
                                                i12 = iZzm;
                                                i95 = i77;
                                            }
                                            break;
                                    }
                                } else {
                                    if (z == 2) {
                                        Object objZzw2 = this.zzw(i33);
                                        object = unsafe4.getObject(obj, j);
                                        if (!((zzgd) object).zze()) {
                                            zzgd zzgdVarZzb2 = zzgd.zza().zzb();
                                            zzge.zza(zzgdVarZzb2, object);
                                            unsafe4.putObject(obj, j, zzgdVarZzb2);
                                        }
                                        throw null;
                                    }
                                    unsafe5 = unsafe4;
                                    i35 = i33;
                                    i5 = i3;
                                    i95 = i34;
                                    unsafe = unsafe5;
                                    zzduVar2 = zzduVar3;
                                    i15 = i35;
                                    i4 = i36;
                                    i12 = i37;
                                    i16 = i31;
                                    i11 = 3;
                                }
                            }
                        } else if (z == 2) {
                            zzflVarZzd = (zzfl) unsafe4.getObject(obj, j);
                            if (!zzflVarZzd.zzc()) {
                                size = zzflVarZzd.size();
                                if (size == 0) {
                                    i38 = 10;
                                } else {
                                    i38 = size + size;
                                }
                                zzflVarZzd = zzflVarZzd.zzd(i38);
                                unsafe4.putObject(obj, j, zzflVarZzd);
                            }
                            i94 = i32;
                            iZzm = zzdv.zze(zzgmVar4.zzv(i33), i18 == true ? 1 : 0, bArr, iZzj, i2, zzflVarZzd, zzduVar);
                            unsafe7 = unsafe4;
                            i91 = i33;
                            i93 = i18 == true ? 1 : 0;
                            i89 = -1;
                            i88 = 0;
                            i90 = i31;
                            i86 = 3;
                            i3 = i3;
                            zzduVar6 = zzduVar;
                            i87 = 1;
                            i85 = i2;
                        } else {
                            i94 = i32;
                            unsafe5 = unsafe4;
                            i34 = i18 == true ? 1 : 0;
                            i35 = i33;
                            i36 = 1;
                            zzduVar3 = zzduVar;
                            i37 = iZzj;
                            this = zzgmVar4;
                            i5 = i3;
                            i95 = i34;
                            unsafe = unsafe5;
                            zzduVar2 = zzduVar3;
                            i15 = i35;
                            i4 = i36;
                            i12 = i37;
                            i16 = i31;
                            i11 = 3;
                        }
                    }
                } else {
                    i11 = i86;
                    zzduVar2 = zzduVar6;
                    i12 = iZzj;
                    i5 = i3;
                    i13 = i89;
                    i14 = i88;
                    i15 = i14;
                    this = zzgmVar4;
                    i16 = i96;
                    unsafe = unsafe7;
                    i4 = i87;
                }
                if (i95 == i5) {
                }
                if (this.zzh) {
                    zzesVar = zzduVar2.zzd;
                    int i126 = zzes.zzb;
                    int i127 = zzdt.zza;
                    if (zzesVar != zzes.zza) {
                        zzgjVar = this.zzg;
                        int i128 = zzdv.zza;
                        if (zzesVar.zzb(zzgjVar, i16) == null) {
                            throw null;
                        }
                        iZzh = zzdv.zzh(i95 == true ? 1 : 0, bArr, i12, i2, zzd(obj), zzduVar);
                    } else {
                        iZzh = zzdv.zzh(i95 == true ? 1 : 0, bArr, i12, i2, zzd(obj), zzduVar);
                    }
                } else {
                    iZzh = zzdv.zzh(i95 == true ? 1 : 0, bArr, i12, i2, zzd(obj), zzduVar);
                }
                i85 = i2;
                i93 = i95;
                i3 = i5;
                zzduVar6 = zzduVar2;
                i90 = i16;
                i86 = i11;
                i89 = i13;
                i88 = i14;
                i91 = i15;
                iZzm = iZzh;
                i87 = i4;
                unsafe7 = unsafe;
                zzgmVar4 = this;
            } else {
                i4 = i87;
                i5 = i3;
                i6 = 1048575;
                Unsafe unsafe10 = unsafe7;
                zzgmVar = zzgmVar4;
                unsafe = unsafe10;
                i7 = i94;
                i8 = i92;
                i9 = i93;
            }
        }
        if (i7 != i6) {
            unsafe.putInt(obj, i7, i8);
        }
        for (int i129 = zzgmVar.zzj; i129 < zzgmVar.zzk; i129 += i4) {
            int[] iArr2 = zzgmVar.zzi;
            int[] iArr3 = zzgmVar.zzc;
            int i130 = iArr2[i129];
            int i131 = iArr3[i130];
            Object objZzf = zzhm.zzf(obj, zzgmVar.zzs(i130) & i6);
            if (objZzf != null && zzgmVar.zzu(i130) != null) {
                throw null;
            }
        }
        if (i5 == 0) {
            if (iZzm != i2) {
                throw new zzfo("Failed to parse the message.");
            }
        } else if (iZzm > i2 || i9 != i5) {
            throw new zzfo("Failed to parse the message.");
        }
        return iZzm;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final Object zze() {
        return ((zzfg) this.zzg).zzq();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final void zzf(Object obj) {
        if (zzL(obj)) {
            if (obj instanceof zzfg) {
                zzfg zzfgVar = (zzfg) obj;
                zzfgVar.zzA(Api.BaseClientBuilder.API_PRIORITY_OTHER);
                zzfgVar.zza = 0;
                zzfgVar.zzy();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzs = zzs(i);
                int i2 = 1048575 & iZzs;
                int iZzr = zzr(iZzs);
                long j = i2;
                if (iZzr != 9) {
                    if (iZzr != 60 && iZzr != 68) {
                        switch (iZzr) {
                            case 17:
                                if (zzI(obj, i)) {
                                    zzv(i).zzf(zzb.getObject(obj, j));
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
                                ((zzfl) zzhm.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzgd) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzM(obj, iArr[i], i)) {
                        zzv(i).zzf(zzb.getObject(obj, j));
                    }
                } else if (zzI(obj, i)) {
                    zzv(i).zzf(zzb.getObject(obj, j));
                }
            }
            this.zzl.zzb(obj);
            if (this.zzh) {
                this.zzm.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final void zzg(Object obj, Object obj2) {
        zzA(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zzgv.zzq(this.zzl, obj, obj2);
                if (this.zzh) {
                    zzgv.zzp(this.zzm, obj, obj2);
                    return;
                }
                return;
            }
            int iZzs = zzs(i);
            int i2 = 1048575 & iZzs;
            int iZzr = zzr(iZzs);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzr) {
                case 0:
                    if (zzI(obj2, i)) {
                        zzhm.zzo(obj, j, zzhm.zza(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 1:
                    if (zzI(obj2, i)) {
                        zzhm.zzp(obj, j, zzhm.zzb(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 2:
                    if (zzI(obj2, i)) {
                        zzhm.zzr(obj, j, zzhm.zzd(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 3:
                    if (zzI(obj2, i)) {
                        zzhm.zzr(obj, j, zzhm.zzd(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 4:
                    if (zzI(obj2, i)) {
                        zzhm.zzq(obj, j, zzhm.zzc(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 5:
                    if (zzI(obj2, i)) {
                        zzhm.zzr(obj, j, zzhm.zzd(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 6:
                    if (zzI(obj2, i)) {
                        zzhm.zzq(obj, j, zzhm.zzc(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 7:
                    if (zzI(obj2, i)) {
                        zzhm.zzm(obj, j, zzhm.zzw(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 8:
                    if (zzI(obj2, i)) {
                        zzhm.zzs(obj, j, zzhm.zzf(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 9:
                    zzB(obj, obj2, i);
                    break;
                case 10:
                    if (zzI(obj2, i)) {
                        zzhm.zzs(obj, j, zzhm.zzf(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 11:
                    if (zzI(obj2, i)) {
                        zzhm.zzq(obj, j, zzhm.zzc(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 12:
                    if (zzI(obj2, i)) {
                        zzhm.zzq(obj, j, zzhm.zzc(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 13:
                    if (zzI(obj2, i)) {
                        zzhm.zzq(obj, j, zzhm.zzc(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 14:
                    if (zzI(obj2, i)) {
                        zzhm.zzr(obj, j, zzhm.zzd(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 15:
                    if (zzI(obj2, i)) {
                        zzhm.zzq(obj, j, zzhm.zzc(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 16:
                    if (zzI(obj2, i)) {
                        zzhm.zzr(obj, j, zzhm.zzd(obj2, j));
                        zzD(obj, i);
                    }
                    break;
                case 17:
                    zzB(obj, obj2, i);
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
                    zzfl zzflVarZzd = (zzfl) zzhm.zzf(obj, j);
                    zzfl zzflVar = (zzfl) zzhm.zzf(obj2, j);
                    int size = zzflVarZzd.size();
                    int size2 = zzflVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzflVarZzd.zzc()) {
                            zzflVarZzd = zzflVarZzd.zzd(size2 + size);
                        }
                        zzflVarZzd.addAll(zzflVar);
                    }
                    if (size > 0) {
                        zzflVar = zzflVarZzd;
                    }
                    zzhm.zzs(obj, j, zzflVar);
                    break;
                case 50:
                    int i4 = zzgv.zza;
                    zzhm.zzs(obj, j, zzge.zza(zzhm.zzf(obj, j), zzhm.zzf(obj2, j)));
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
                    if (zzM(obj2, i3, i)) {
                        zzhm.zzs(obj, j, zzhm.zzf(obj2, j));
                        zzE(obj, i3, i);
                    }
                    break;
                case 60:
                    zzC(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (zzM(obj2, i3, i)) {
                        zzhm.zzs(obj, j, zzhm.zzf(obj2, j));
                        zzE(obj, i3, i);
                    }
                    break;
                case 68:
                    zzC(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzdu zzduVar) throws IOException {
        zzc(obj, bArr, i, i2, 0, zzduVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v20 */
    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final void zzi(Object obj, zzhs zzhsVar) throws IOException {
        Map.Entry entry;
        int i;
        int i2;
        int i3;
        int i4;
        Map.Entry entry2;
        int[] iArr;
        ?? r9 = 1;
        if (this.zzh) {
            zzex zzexVar = ((zzfd) obj).zzb;
            if (zzexVar.zza.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) zzexVar.zzf().next();
            }
        } else {
            entry = null;
        }
        int[] iArr2 = this.zzc;
        Unsafe unsafe = zzb;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        while (i8 < iArr2.length) {
            int iZzs = zzs(i8);
            int iZzr = zzr(iZzs);
            int i9 = iArr2[i8];
            if (iZzr <= 17) {
                int i10 = iArr2[i8 + 2];
                int i11 = i10 & i5;
                if (i11 != i6) {
                    i7 = i11 == i5 ? 0 : unsafe.getInt(obj, i11);
                    i6 = i11;
                }
                int i12 = r9 << (i10 >>> 20);
                i2 = i7;
                i3 = i12;
                i = i6;
            } else {
                i = i6;
                i2 = i7;
                i3 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j = iZzs & i5;
            switch (iZzr) {
                case 0:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzf(i9, zzhm.zza(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 1:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzo(i9, zzhm.zzb(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 2:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzt(i9, unsafe.getLong(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 3:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzK(i9, unsafe.getLong(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 4:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzr(i9, unsafe.getInt(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 5:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzm(i9, unsafe.getLong(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 6:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzk(i9, unsafe.getInt(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 7:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzb(i9, zzhm.zzw(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 8:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzO(i9, unsafe.getObject(obj, j), zzhsVar);
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 9:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzv(i9, unsafe.getObject(obj, j), zzv(i4));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 10:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzd(i9, (zzeg) unsafe.getObject(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 11:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzI(i9, unsafe.getInt(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 12:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzi(i9, unsafe.getInt(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 13:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzx(i9, unsafe.getInt(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 14:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzz(i9, unsafe.getLong(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 15:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzB(i9, unsafe.getInt(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 16:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    if (zzJ(obj, i4, i, i2, i3)) {
                        zzhsVar.zzD(i9, unsafe.getLong(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 17:
                    i4 = i8;
                    if (zzJ(obj, i8, i, i2, i3)) {
                        zzhsVar.zzq(i9, unsafe.getObject(obj, j), zzv(i4));
                    }
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 18:
                    zzgv.zzs(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, false);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 19:
                    zzgv.zzw(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, false);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 20:
                    zzgv.zzy(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, false);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 21:
                    zzgv.zzE(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, false);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 22:
                    zzgv.zzx(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, false);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    zzgv.zzv(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, false);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                    zzgv.zzu(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, false);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 25:
                    zzgv.zzr(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, false);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 26:
                    int i13 = iArr2[i8];
                    List list = (List) unsafe.getObject(obj, j);
                    int i14 = zzgv.zza;
                    if (list != null && !list.isEmpty()) {
                        zzhsVar.zzH(i13, list);
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 27:
                    int i15 = iArr2[i8];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzgt zzgtVarZzv = zzv(i8);
                    int i16 = zzgv.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17 += r9) {
                            ((zzeo) zzhsVar).zzv(i15, list2.get(i17), zzgtVarZzv);
                        }
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 28:
                    int i18 = iArr2[i8];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i19 = zzgv.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzhsVar.zze(i18, list3);
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 29:
                    zzgv.zzD(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, false);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 30:
                    zzgv.zzt(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, false);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 31:
                    zzgv.zzz(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, false);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                    zzgv.zzA(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, false);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 33:
                    zzgv.zzB(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, false);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 34:
                    zzgv.zzC(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, false);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 35:
                    zzgv.zzs(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, r9);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 36:
                    zzgv.zzw(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, r9);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 37:
                    zzgv.zzy(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, r9);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 38:
                    zzgv.zzE(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, r9);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 39:
                    zzgv.zzx(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, r9);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 40:
                    zzgv.zzv(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, r9);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 41:
                    zzgv.zzu(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, r9);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 42:
                    zzgv.zzr(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, r9);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 43:
                    zzgv.zzD(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, r9);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 44:
                    zzgv.zzt(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, r9);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 45:
                    zzgv.zzz(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, r9);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 46:
                    zzgv.zzA(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, r9);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 47:
                    zzgv.zzB(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, r9);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 48:
                    zzgv.zzC(iArr2[i8], (List) unsafe.getObject(obj, j), zzhsVar, r9);
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 49:
                    int i20 = iArr2[i8];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzgt zzgtVarZzv2 = zzv(i8);
                    int i21 = zzgv.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i22 = 0; i22 < list4.size(); i22 += r9) {
                            ((zzeo) zzhsVar).zzq(i20, list4.get(i22), zzgtVarZzv2);
                        }
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 51:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzf(i9, zzm(obj, j));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 52:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzo(i9, zzn(obj, j));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 53:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzt(i9, zzt(obj, j));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 54:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzK(i9, zzt(obj, j));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 55:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzr(i9, zzo(obj, j));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 56:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzm(i9, zzt(obj, j));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 57:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzk(i9, zzo(obj, j));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 58:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzb(i9, zzN(obj, j));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 59:
                    if (zzM(obj, i9, i8)) {
                        zzO(i9, unsafe.getObject(obj, j), zzhsVar);
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 60:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzv(i9, unsafe.getObject(obj, j), zzv(i8));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 61:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzd(i9, (zzeg) unsafe.getObject(obj, j));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 62:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzI(i9, zzo(obj, j));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 63:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzi(i9, zzo(obj, j));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzx(i9, zzo(obj, j));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzz(i9, zzt(obj, j));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 66:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzB(i9, zzo(obj, j));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 67:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzD(i9, zzt(obj, j));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                case 68:
                    if (zzM(obj, i9, i8)) {
                        zzhsVar.zzq(i9, unsafe.getObject(obj, j), zzv(i8));
                    }
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
                default:
                    i4 = i8;
                    entry2 = entry;
                    iArr = iArr2;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    entry = entry2;
                    iArr2 = iArr;
                    r9 = 1;
                    i5 = 1048575;
                    break;
            }
        }
        Map.Entry entry3 = entry;
        if (entry3 != null) {
            throw null;
        }
        ((zzfg) obj).zzc.zzl(zzhsVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final boolean zzj(Object obj, Object obj2) {
        boolean zZzF;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzs = zzs(i);
            long j = iZzs & 1048575;
            switch (zzr(iZzs)) {
                case 0:
                    if (!zzH(obj, obj2, i) || Double.doubleToLongBits(zzhm.zza(obj, j)) != Double.doubleToLongBits(zzhm.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzH(obj, obj2, i) || Float.floatToIntBits(zzhm.zzb(obj, j)) != Float.floatToIntBits(zzhm.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzH(obj, obj2, i) || zzhm.zzd(obj, j) != zzhm.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzH(obj, obj2, i) || zzhm.zzd(obj, j) != zzhm.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzH(obj, obj2, i) || zzhm.zzc(obj, j) != zzhm.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzH(obj, obj2, i) || zzhm.zzd(obj, j) != zzhm.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzH(obj, obj2, i) || zzhm.zzc(obj, j) != zzhm.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzH(obj, obj2, i) || zzhm.zzw(obj, j) != zzhm.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzH(obj, obj2, i) || !zzgv.zzF(zzhm.zzf(obj, j), zzhm.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzH(obj, obj2, i) || !zzgv.zzF(zzhm.zzf(obj, j), zzhm.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzH(obj, obj2, i) || !zzgv.zzF(zzhm.zzf(obj, j), zzhm.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzH(obj, obj2, i) || zzhm.zzc(obj, j) != zzhm.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzH(obj, obj2, i) || zzhm.zzc(obj, j) != zzhm.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzH(obj, obj2, i) || zzhm.zzc(obj, j) != zzhm.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzH(obj, obj2, i) || zzhm.zzd(obj, j) != zzhm.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzH(obj, obj2, i) || zzhm.zzc(obj, j) != zzhm.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzH(obj, obj2, i) || zzhm.zzd(obj, j) != zzhm.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzH(obj, obj2, i) || !zzgv.zzF(zzhm.zzf(obj, j), zzhm.zzf(obj2, j))) {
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
                    zZzF = zzgv.zzF(zzhm.zzf(obj, j), zzhm.zzf(obj2, j));
                    break;
                case 50:
                    zZzF = zzgv.zzF(zzhm.zzf(obj, j), zzhm.zzf(obj2, j));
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
                    long jZzp = zzp(i) & 1048575;
                    if (zzhm.zzc(obj, jZzp) != zzhm.zzc(obj2, jZzp) || !zzgv.zzF(zzhm.zzf(obj, j), zzhm.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzF) {
                return false;
            }
        }
        if (!((zzfg) obj).zzc.equals(((zzfg) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzfd) obj).zzb.equals(((zzfd) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0099  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00be A[LOOP:1: B:45:0x00ad->B:50:0x00be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00db A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.zzgt
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        List list;
        zzgt zzgtVarZzv;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zzj) {
            int[] iArr = this.zzi;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i5];
            int i8 = iArr2[i7];
            int iZzs = zzs(i7);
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
            if ((268435456 & iZzs) != 0 && !zzJ(obj, i7, i, i2, i11)) {
                return false;
            }
            int iZzr = zzr(iZzs);
            if (iZzr == 9 || iZzr == 17) {
                if (zzJ(obj, i7, i, i2, i11) && !zzK(obj, iZzs, zzv(i7))) {
                    return false;
                }
            } else if (iZzr == 27) {
                list = (List) zzhm.zzf(obj, iZzs & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgtVarZzv = zzv(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzgtVarZzv.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzr == 60 || iZzr == 68) {
                if (zzM(obj, i8, i7) && !zzK(obj, iZzs, zzv(i7))) {
                    return false;
                }
            } else if (iZzr == 49) {
                list = (List) zzhm.zzf(obj, iZzs & 1048575);
                if (list.isEmpty()) {
                    zzgtVarZzv = zzv(i7);
                    while (i3 < list.size()) {
                        if (!zzgtVarZzv.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzr == 50 && !((zzgd) zzhm.zzf(obj, iZzs & 1048575)).isEmpty()) {
                throw null;
            }
            i5++;
            i6 = i;
            i4 = i2;
        }
        return !this.zzh || ((zzfd) obj).zzb.zzi();
    }
}
