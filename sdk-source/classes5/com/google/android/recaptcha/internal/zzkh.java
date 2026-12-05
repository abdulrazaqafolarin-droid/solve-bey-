package com.google.android.recaptcha.internal;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.perf.util.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.protobuf.Reader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class zzkh<T> implements zzkr<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzlv.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzke zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzjs zzm;
    private final zzll zzn;
    private final zzif zzo;
    private final zzkk zzp;
    private final zzjz zzq;

    private zzkh(int[] iArr, Object[] objArr, int i, int i2, zzke zzkeVar, int i3, boolean z, int[] iArr2, int i4, int i5, zzkk zzkkVar, zzjs zzjsVar, zzll zzllVar, zzif zzifVar, zzjz zzjzVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzkeVar instanceof zzit;
        boolean z2 = false;
        if (zzifVar != null && zzifVar.zzj(zzkeVar)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i4;
        this.zzl = i5;
        this.zzp = zzkkVar;
        this.zzm = zzjsVar;
        this.zzn = zzllVar;
        this.zzo = zzifVar;
        this.zzg = zzkeVar;
        this.zzq = zzjzVar;
    }

    private final Object zzA(Object obj, int i) {
        zzkr zzkrVarZzx = zzx(i);
        int iZzu = zzu(i) & 1048575;
        if (!zzN(obj, i)) {
            return zzkrVarZzx.zze();
        }
        Object object = zzb.getObject(obj, iZzu);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzkrVarZzx.zze();
        if (object != null) {
            zzkrVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzB(Object obj, int i, int i2) {
        zzkr zzkrVarZzx = zzx(i2);
        if (!zzR(obj, i, i2)) {
            return zzkrVarZzx.zze();
        }
        Object object = zzb.getObject(obj, zzu(i2) & 1048575);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzkrVarZzx.zze();
        if (object != null) {
            zzkrVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzC(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void zzD(Object obj) {
        if (!zzQ(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzE(Object obj, Object obj2, int i) {
        if (zzN(obj2, i)) {
            int iZzu = zzu(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzkr zzkrVarZzx = zzx(i);
            if (!zzN(obj, i)) {
                if (zzQ(object)) {
                    Object objZze = zzkrVarZzx.zze();
                    zzkrVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzH(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzkrVarZzx.zze();
                zzkrVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzkrVarZzx.zzg(object2, object);
        }
    }

    private final void zzF(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (zzR(obj2, i2, i)) {
            int iZzu = zzu(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzkr zzkrVarZzx = zzx(i);
            if (!zzR(obj, i2, i)) {
                if (zzQ(object)) {
                    Object objZze = zzkrVarZzx.zze();
                    zzkrVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzI(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzkrVarZzx.zze();
                zzkrVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzkrVarZzx.zzg(object2, object);
        }
    }

    private final void zzG(Object obj, int i, zzkq zzkqVar) throws IOException {
        long j = i & 1048575;
        if (zzM(i)) {
            zzlv.zzs(obj, j, zzkqVar.zzs());
        } else if (this.zzi) {
            zzlv.zzs(obj, j, zzkqVar.zzr());
        } else {
            zzlv.zzs(obj, j, zzkqVar.zzp());
        }
    }

    private final void zzH(Object obj, int i) {
        int iZzr = zzr(i);
        long j = 1048575 & iZzr;
        if (j == 1048575) {
            return;
        }
        zzlv.zzq(obj, j, (1 << (iZzr >>> 20)) | zzlv.zzc(obj, j));
    }

    private final void zzI(Object obj, int i, int i2) {
        zzlv.zzq(obj, zzr(i2) & 1048575, i);
    }

    private final void zzJ(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzu(i) & 1048575, obj2);
        zzH(obj, i);
    }

    private final void zzK(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzu(i2) & 1048575, obj2);
        zzI(obj, i, i2);
    }

    private final boolean zzL(Object obj, Object obj2, int i) {
        return zzN(obj, i) == zzN(obj2, i);
    }

    private static boolean zzM(int i) {
        return (i & 536870912) != 0;
    }

    private final boolean zzN(Object obj, int i) {
        int iZzr = zzr(i);
        long j = iZzr & 1048575;
        if (j != 1048575) {
            return (zzlv.zzc(obj, j) & (1 << (iZzr >>> 20))) != 0;
        }
        int iZzu = zzu(i);
        long j2 = iZzu & 1048575;
        switch (zzt(iZzu)) {
            case 0:
                return Double.doubleToRawLongBits(zzlv.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzlv.zzb(obj, j2)) != 0;
            case 2:
                return zzlv.zzd(obj, j2) != 0;
            case 3:
                return zzlv.zzd(obj, j2) != 0;
            case 4:
                return zzlv.zzc(obj, j2) != 0;
            case 5:
                return zzlv.zzd(obj, j2) != 0;
            case 6:
                return zzlv.zzc(obj, j2) != 0;
            case 7:
                return zzlv.zzw(obj, j2);
            case 8:
                Object objZzf = zzlv.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzgw) {
                    return !zzgw.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzlv.zzf(obj, j2) != null;
            case 10:
                return !zzgw.zzb.equals(zzlv.zzf(obj, j2));
            case 11:
                return zzlv.zzc(obj, j2) != 0;
            case 12:
                return zzlv.zzc(obj, j2) != 0;
            case 13:
                return zzlv.zzc(obj, j2) != 0;
            case 14:
                return zzlv.zzd(obj, j2) != 0;
            case 15:
                return zzlv.zzc(obj, j2) != 0;
            case 16:
                return zzlv.zzd(obj, j2) != 0;
            case 17:
                return zzlv.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzO(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzN(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zzP(Object obj, int i, zzkr zzkrVar) {
        return zzkrVar.zzl(zzlv.zzf(obj, i & 1048575));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzit) {
            return ((zzit) obj).zzG();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i, int i2) {
        return zzlv.zzc(obj, (long) (zzr(i2) & 1048575)) == i;
    }

    private static boolean zzS(Object obj, long j) {
        return ((Boolean) zzlv.zzf(obj, j)).booleanValue();
    }

    private static final void zzT(int i, Object obj, zzmd zzmdVar) throws IOException {
        if (obj instanceof String) {
            zzmdVar.zzG(i, (String) obj);
        } else {
            zzmdVar.zzd(i, (zzgw) obj);
        }
    }

    public static zzlm zzd(Object obj) {
        zzit zzitVar = (zzit) obj;
        zzlm zzlmVar = zzitVar.zzc;
        if (zzlmVar != zzlm.zzc()) {
            return zzlmVar;
        }
        zzlm zzlmVarZzf = zzlm.zzf();
        zzitVar.zzc = zzlmVarZzf;
        return zzlmVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0266  */
    /* JADX WARN: Code duplicated, block: B:127:0x026b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0281  */
    /* JADX WARN: Code duplicated, block: B:131:0x0284  */
    public static zzkh zzm(Class cls, zzkb zzkbVar, zzkk zzkkVar, zzjs zzjsVar, zzll zzllVar, zzif zzifVar, zzjz zzjzVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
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
        int iObjectFieldOffset;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset2;
        Field fieldZzC;
        char cCharAt9;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        Object obj;
        Field fieldZzC2;
        int i25;
        Object obj2;
        Field fieldZzC3;
        int i26;
        char cCharAt10;
        int i27;
        char cCharAt11;
        int i28;
        char cCharAt12;
        int i29;
        char cCharAt13;
        if (!(zzkbVar instanceof zzkp)) {
            throw null;
        }
        zzkp zzkpVar = (zzkp) zzkbVar;
        String strZzd = zzkpVar.zzd();
        int length = strZzd.length();
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i30 = 1;
            while (true) {
                i = i30 + 1;
                if (strZzd.charAt(i30) < 55296) {
                    break;
                }
                i30 = i;
            }
        } else {
            i = 1;
        }
        int i31 = i + 1;
        int iCharAt3 = strZzd.charAt(i);
        if (iCharAt3 >= 55296) {
            int i32 = iCharAt3 & 8191;
            int i33 = 13;
            while (true) {
                i29 = i31 + 1;
                cCharAt13 = strZzd.charAt(i31);
                if (cCharAt13 < 55296) {
                    break;
                }
                i32 |= (cCharAt13 & 8191) << i33;
                i33 += 13;
                i31 = i29;
            }
            iCharAt3 = i32 | (cCharAt13 << i33);
            i31 = i29;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i3 = 0;
            i6 = 0;
            i2 = 0;
            i4 = 0;
            iArr = zza;
            i5 = 0;
        } else {
            int i34 = i31 + 1;
            int iCharAt4 = strZzd.charAt(i31);
            if (iCharAt4 >= 55296) {
                int i35 = iCharAt4 & 8191;
                int i36 = 13;
                while (true) {
                    i14 = i34 + 1;
                    cCharAt8 = strZzd.charAt(i34);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i35 |= (cCharAt8 & 8191) << i36;
                    i36 += 13;
                    i34 = i14;
                }
                iCharAt4 = i35 | (cCharAt8 << i36);
                i34 = i14;
            }
            int i37 = i34 + 1;
            int iCharAt5 = strZzd.charAt(i34);
            if (iCharAt5 >= 55296) {
                int i38 = iCharAt5 & 8191;
                int i39 = 13;
                while (true) {
                    i13 = i37 + 1;
                    cCharAt7 = strZzd.charAt(i37);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt7 & 8191) << i39;
                    i39 += 13;
                    i37 = i13;
                }
                iCharAt5 = i38 | (cCharAt7 << i39);
                i37 = i13;
            }
            int i40 = i37 + 1;
            int iCharAt6 = strZzd.charAt(i37);
            if (iCharAt6 >= 55296) {
                int i41 = iCharAt6 & 8191;
                int i42 = 13;
                while (true) {
                    i12 = i40 + 1;
                    cCharAt6 = strZzd.charAt(i40);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt6 & 8191) << i42;
                    i42 += 13;
                    i40 = i12;
                }
                iCharAt6 = i41 | (cCharAt6 << i42);
                i40 = i12;
            }
            int i43 = i40 + 1;
            int iCharAt7 = strZzd.charAt(i40);
            if (iCharAt7 >= 55296) {
                int i44 = iCharAt7 & 8191;
                int i45 = 13;
                while (true) {
                    i11 = i43 + 1;
                    cCharAt5 = strZzd.charAt(i43);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt5 & 8191) << i45;
                    i45 += 13;
                    i43 = i11;
                }
                iCharAt7 = i44 | (cCharAt5 << i45);
                i43 = i11;
            }
            int i46 = i43 + 1;
            iCharAt = strZzd.charAt(i43);
            if (iCharAt >= 55296) {
                int i47 = iCharAt & 8191;
                int i48 = 13;
                while (true) {
                    i10 = i46 + 1;
                    cCharAt4 = strZzd.charAt(i46);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt4 & 8191) << i48;
                    i48 += 13;
                    i46 = i10;
                }
                iCharAt = i47 | (cCharAt4 << i48);
                i46 = i10;
            }
            int i49 = i46 + 1;
            iCharAt2 = strZzd.charAt(i46);
            if (iCharAt2 >= 55296) {
                int i50 = iCharAt2 & 8191;
                int i51 = 13;
                while (true) {
                    i9 = i49 + 1;
                    cCharAt3 = strZzd.charAt(i49);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt3 & 8191) << i51;
                    i51 += 13;
                    i49 = i9;
                }
                iCharAt2 = i50 | (cCharAt3 << i51);
                i49 = i9;
            }
            int i52 = i49 + 1;
            int iCharAt8 = strZzd.charAt(i49);
            if (iCharAt8 >= 55296) {
                int i53 = iCharAt8 & 8191;
                int i54 = 13;
                while (true) {
                    i8 = i52 + 1;
                    cCharAt2 = strZzd.charAt(i52);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt2 & 8191) << i54;
                    i54 += 13;
                    i52 = i8;
                }
                iCharAt8 = i53 | (cCharAt2 << i54);
                i52 = i8;
            }
            int i55 = i52 + 1;
            int iCharAt9 = strZzd.charAt(i52);
            if (iCharAt9 >= 55296) {
                int i56 = iCharAt9 & 8191;
                int i57 = 13;
                while (true) {
                    i7 = i55 + 1;
                    cCharAt = strZzd.charAt(i55);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i56 |= (cCharAt & 8191) << i57;
                    i57 += 13;
                    i55 = i7;
                }
                iCharAt9 = i56 | (cCharAt << i57);
                i55 = i7;
            }
            i2 = iCharAt4 + iCharAt4 + iCharAt5;
            iArr = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i3 = iCharAt6;
            i4 = iCharAt9;
            i5 = iCharAt4;
            i6 = iCharAt7;
            i31 = i55;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzkpVar.zze();
        Class<?> cls2 = zzkpVar.zza().getClass();
        int i58 = i4 + iCharAt2;
        int i59 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i59];
        int i60 = 0;
        int i61 = 0;
        int i62 = i4;
        int i63 = i58;
        while (i31 < length) {
            int i64 = i31 + 1;
            int iCharAt10 = strZzd.charAt(i31);
            if (iCharAt10 >= c) {
                int i65 = iCharAt10 & 8191;
                int i66 = i64;
                int i67 = 13;
                while (true) {
                    i28 = i66 + 1;
                    cCharAt12 = strZzd.charAt(i66);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i65 |= (cCharAt12 & 8191) << i67;
                    i67 += 13;
                    i66 = i28;
                }
                iCharAt10 = i65 | (cCharAt12 << i67);
                i15 = i28;
            } else {
                i15 = i64;
            }
            int i68 = i15 + 1;
            int iCharAt11 = strZzd.charAt(i15);
            if (iCharAt11 >= c) {
                int i69 = iCharAt11 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i27 = i70 + 1;
                    cCharAt11 = strZzd.charAt(i70);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i69 |= (cCharAt11 & 8191) << i71;
                    i71 += 13;
                    i70 = i27;
                }
                iCharAt11 = i69 | (cCharAt11 << i71);
                i16 = i27;
            } else {
                i16 = i68;
            }
            if ((iCharAt11 & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                iArr[i61] = i60;
                i61++;
            }
            int i72 = iCharAt11 & Constants.MAX_HOST_LENGTH;
            int i73 = iCharAt11 & 2048;
            int i74 = length;
            if (i72 >= 51) {
                int i75 = i16 + 1;
                int iCharAt12 = strZzd.charAt(i16);
                char c2 = 55296;
                if (iCharAt12 >= 55296) {
                    int i76 = 13;
                    int i77 = iCharAt12 & 8191;
                    int i78 = i75;
                    while (true) {
                        i26 = i78 + 1;
                        cCharAt10 = strZzd.charAt(i78);
                        if (cCharAt10 < c2) {
                            break;
                        }
                        i77 |= (cCharAt10 & 8191) << i76;
                        i76 += 13;
                        i78 = i26;
                        c2 = 55296;
                    }
                    iCharAt12 = i77 | (cCharAt10 << i76);
                    i22 = i26;
                } else {
                    i22 = i75;
                }
                int i79 = i22;
                int i80 = i72 - 51;
                if (i80 == 9 || i80 == 17) {
                    i23 = i2 + 1;
                    int i81 = i60 / 3;
                    objArr[i81 + i81 + 1] = objArrZze[i2];
                } else {
                    if (i80 == 12) {
                        if (zzkpVar.zzc() == 1 || i73 != 0) {
                            i23 = i2 + 1;
                            int i82 = i60 / 3;
                            objArr[i82 + i82 + 1] = objArrZze[i2];
                        } else {
                            i73 = 0;
                        }
                    }
                    i24 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i24];
                    if (obj instanceof Field) {
                        fieldZzC2 = (Field) obj;
                    } else {
                        fieldZzC2 = zzC(cls2, (String) obj);
                        objArrZze[i24] = fieldZzC2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC2);
                    i25 = i24 + 1;
                    obj2 = objArrZze[i25];
                    if (obj2 instanceof Field) {
                        fieldZzC3 = (Field) obj2;
                    } else {
                        fieldZzC3 = zzC(cls2, (String) obj2);
                        objArrZze[i25] = fieldZzC3;
                    }
                    zzkpVar = zzkpVar;
                    strZzd = strZzd;
                    i19 = i2;
                    i17 = i79;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC3);
                    i18 = 0;
                }
                i2 = i23;
                i24 = iCharAt12 + iCharAt12;
                obj = objArrZze[i24];
                if (obj instanceof Field) {
                    fieldZzC2 = (Field) obj;
                } else {
                    fieldZzC2 = zzC(cls2, (String) obj);
                    objArrZze[i24] = fieldZzC2;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC2);
                i25 = i24 + 1;
                obj2 = objArrZze[i25];
                if (obj2 instanceof Field) {
                    fieldZzC3 = (Field) obj2;
                } else {
                    fieldZzC3 = zzC(cls2, (String) obj2);
                    objArrZze[i25] = fieldZzC3;
                }
                zzkpVar = zzkpVar;
                strZzd = strZzd;
                i19 = i2;
                i17 = i79;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC3);
                i18 = 0;
            } else {
                int i83 = i2 + 1;
                Field fieldZzC4 = zzC(cls2, (String) objArrZze[i2]);
                if (i72 == 9 || i72 == 17) {
                    zzkpVar = zzkpVar;
                    int i84 = i60 / 3;
                    objArr[i84 + i84 + 1] = fieldZzC4.getType();
                } else {
                    if (i72 == 27) {
                        i20 = 1;
                        i21 = i2 + 2;
                    } else if (i72 == 49) {
                        i21 = i2 + 2;
                        i20 = 1;
                    } else if (i72 == 12 || i72 == 30 || i72 == 44) {
                        zzkpVar = zzkpVar;
                        if (zzkpVar.zzc() == 1 || i73 != 0) {
                            i21 = i2 + 2;
                            int i85 = i60 / 3;
                            objArr[i85 + i85 + 1] = objArrZze[i83];
                            i83 = i21;
                        } else {
                            i73 = 0;
                        }
                    } else {
                        if (i72 == 50) {
                            int i86 = i2 + 2;
                            int i87 = i62 + 1;
                            iArr[i62] = i60;
                            int i88 = i60 / 3;
                            int i89 = i88 + i88;
                            objArr[i89] = objArrZze[i83];
                            if (i73 != 0) {
                                i83 = i2 + 3;
                                objArr[i89 + 1] = objArrZze[i86];
                                i62 = i87;
                            } else {
                                i83 = i86;
                                i62 = i87;
                                i73 = 0;
                            }
                        }
                        zzkpVar = zzkpVar;
                    }
                    int i90 = i60 / 3;
                    objArr[i90 + i90 + i20] = objArrZze[i83];
                    i83 = i21;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzC4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & 4096) == 0 || i72 > 17) {
                    i17 = i16;
                    i18 = 0;
                } else {
                    int i91 = i16 + 1;
                    int iCharAt13 = strZzd.charAt(i16);
                    if (iCharAt13 >= 55296) {
                        int i92 = iCharAt13 & 8191;
                        int i93 = 13;
                        while (true) {
                            i17 = i91 + 1;
                            cCharAt9 = strZzd.charAt(i91);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i92 |= (cCharAt9 & 8191) << i93;
                            i93 += 13;
                            i91 = i17;
                        }
                        iCharAt13 = i92 | (cCharAt9 << i93);
                    } else {
                        i17 = i91;
                    }
                    int i94 = i5 + i5 + (iCharAt13 / 32);
                    Object obj3 = objArrZze[i94];
                    if (obj3 instanceof Field) {
                        fieldZzC = (Field) obj3;
                    } else {
                        fieldZzC = zzC(cls2, (String) obj3);
                        objArrZze[i94] = fieldZzC;
                    }
                    i18 = iCharAt13 % 32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC);
                }
                if (i72 >= 18 && i72 <= 49) {
                    iArr[i63] = iObjectFieldOffset3;
                    i63++;
                }
                i19 = i83;
                iObjectFieldOffset2 = iObjectFieldOffset3;
            }
            int i95 = i60 + 1;
            iArr2[i60] = iCharAt10;
            int i96 = i60 + 2;
            iArr2[i95] = iObjectFieldOffset2 | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i73 != 0 ? Integer.MIN_VALUE : 0) | (i72 << 20);
            i60 += 3;
            iArr2[i96] = (i18 << 20) | iObjectFieldOffset;
            i2 = i19;
            i31 = i17;
            length = i74;
            zzkpVar = zzkpVar;
            strZzd = strZzd;
            i6 = i6;
            i3 = i3;
            c = 55296;
        }
        zzkp zzkpVar2 = zzkpVar;
        return new zzkh(iArr2, objArr, i3, i6, zzkpVar2.zza(), zzkpVar2.zzc(), false, iArr, i4, i58, zzkkVar, zzjsVar, zzllVar, zzifVar, zzjzVar);
    }

    private static double zzn(Object obj, long j) {
        return ((Double) zzlv.zzf(obj, j)).doubleValue();
    }

    private static float zzo(Object obj, long j) {
        return ((Float) zzlv.zzf(obj, j)).floatValue();
    }

    private static int zzp(Object obj, long j) {
        return ((Integer) zzlv.zzf(obj, j)).intValue();
    }

    private final int zzq(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzs(i, 0);
    }

    private final int zzr(int i) {
        return this.zzc[i + 2];
    }

    private final int zzs(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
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

    private static int zzt(int i) {
        return (i >>> 20) & Constants.MAX_HOST_LENGTH;
    }

    private final int zzu(int i) {
        return this.zzc[i + 1];
    }

    private static long zzv(Object obj, long j) {
        return ((Long) zzlv.zzf(obj, j)).longValue();
    }

    private final zzix zzw(int i) {
        int i2 = i / 3;
        return (zzix) this.zzd[i2 + i2 + 1];
    }

    private final zzkr zzx(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzkr zzkrVar = (zzkr) objArr[i3];
        if (zzkrVar != null) {
            return zzkrVar;
        }
        zzkr zzkrVarZzb = zzkn.zza().zzb((Class) objArr[i3 + 1]);
        this.zzd[i3] = zzkrVarZzb;
        return zzkrVarZzb;
    }

    private final Object zzy(Object obj, int i, Object obj2, zzll zzllVar, Object obj3) {
        int i2 = this.zzc[i];
        Object objZzf = zzlv.zzf(obj, zzu(i) & 1048575);
        if (objZzf == null || zzw(i) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzz(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0390  */
    /* JADX WARN: Code duplicated, block: B:180:0x0484  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v112, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v113, types: [com.google.android.recaptcha.internal.zzjm] */
    /* JADX WARN: Type inference failed for: r0v115, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v117, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v134 */
    /* JADX WARN: Type inference failed for: r0v182, types: [java.util.List] */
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
    /* JADX WARN: Type inference failed for: r1v121, types: [int] */
    /* JADX WARN: Type inference failed for: r1v124, types: [int] */
    /* JADX WARN: Type inference failed for: r1v160 */
    /* JADX WARN: Type inference failed for: r1v163 */
    /* JADX WARN: Type inference failed for: r1v164 */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v166 */
    /* JADX WARN: Type inference failed for: r1v167 */
    /* JADX WARN: Type inference failed for: r1v168 */
    /* JADX WARN: Type inference failed for: r1v169 */
    /* JADX WARN: Type inference failed for: r1v170 */
    /* JADX WARN: Type inference failed for: r1v81, types: [int] */
    /* JADX WARN: Type inference failed for: r1v83 */
    /* JADX WARN: Type inference failed for: r2v34, types: [int] */
    /* JADX WARN: Type inference failed for: r2v39, types: [int] */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v44, types: [int] */
    /* JADX WARN: Type inference failed for: r2v48, types: [int] */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57, types: [int] */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r2v95 */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [int] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26, types: [int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v35, types: [int] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v42, types: [int] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31, types: [int] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v38, types: [int] */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.recaptcha.internal.zzkr
    public final int zza(Object obj) {
        int i;
        ?? r16;
        ?? r5;
        int iZzy;
        int iZzy2;
        int iZzz;
        int iZzy3;
        int iZzy4;
        int iZzy5;
        int iZzy6;
        ?? Zzg;
        int size;
        int iZzy7;
        int iZzx;
        int iZzx2;
        ?? r3;
        int iZzw;
        ?? Zzy;
        ?? Zzh;
        int iZze;
        int iZzy8;
        int iZzy9;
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
        while (i3 < this.zzc.length) {
            int iZzu = zzu(i3);
            int iZzt = zzt(iZzu);
            int[] iArr = this.zzc;
            int i6 = iArr[i3];
            int i7 = iArr[i3 + 2];
            int i8 = i7 & i2;
            if (iZzt <= 17) {
                if (i8 != i5) {
                    i5 = i8;
                    r1 = i8 == i2 ? z : unsafe.getInt(obj, i8);
                }
                i = i5;
                r16 = r1;
                r5 = 1 << (i7 >>> 20);
            } else {
                r1 = r2;
                i = i5;
                r16 = r2;
                r5 = z;
            }
            int i9 = iZzu & i2;
            if (iZzt >= zzik.zzJ.zza()) {
                zzik.zzW.zza();
            }
            long j = i9;
            switch (iZzt) {
                case 0:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy = zzhh.zzy(i6 << 3);
                        Zzh = iZzy + 8;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 1:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy2 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy2 + 4;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 2:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz = zzhh.zzz(unsafe.getLong(obj, j));
                        iZzy3 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy3 + iZzz;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 3:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz = zzhh.zzz(unsafe.getLong(obj, j));
                        iZzy3 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy3 + iZzz;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 4:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz = zzhh.zzu(unsafe.getInt(obj, j));
                        iZzy3 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy3 + iZzz;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 5:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy = zzhh.zzy(i6 << 3);
                        Zzh = iZzy + 8;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 6:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy2 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy2 + 4;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 7:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy4 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy4 + 1;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 8:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i10 = i6 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzgw) {
                            int i11 = zzhh.zzb;
                            int iZzd = ((zzgw) object).zzd();
                            iZzy5 = zzhh.zzy(iZzd) + iZzd;
                            iZzy6 = zzhh.zzy(i10);
                            Zzh = iZzy6 + iZzy5;
                            i4 += Zzh;
                        } else {
                            iZzz = zzhh.zzx((String) object);
                            iZzy3 = zzhh.zzy(i10);
                            Zzh = iZzy3 + iZzz;
                            i4 += Zzh;
                        }
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 9:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Zzh = zzkt.zzh(i6, unsafe.getObject(obj, j), zzx(i3));
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 10:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        zzgw zzgwVar = (zzgw) unsafe.getObject(obj, j);
                        int i12 = zzhh.zzb;
                        int iZzd2 = zzgwVar.zzd();
                        iZzy5 = zzhh.zzy(iZzd2) + iZzd2;
                        iZzy6 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy6 + iZzy5;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 11:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz = zzhh.zzy(unsafe.getInt(obj, j));
                        iZzy3 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy3 + iZzz;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 12:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzz = zzhh.zzu(unsafe.getInt(obj, j));
                        iZzy3 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy3 + iZzz;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 13:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy2 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy2 + 4;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 14:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy = zzhh.zzy(i6 << 3);
                        Zzh = iZzy + 8;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 15:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i13 = unsafe.getInt(obj, j);
                        iZzy3 = zzhh.zzy(i6 << 3);
                        iZzz = zzhh.zzy((i13 >> 31) ^ (i13 + i13));
                        Zzh = iZzy3 + iZzz;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 16:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzy3 = zzhh.zzy(i6 << 3);
                        iZzz = zzhh.zzz((j2 >> 63) ^ (j2 + j2));
                        Zzh = iZzy3 + iZzz;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 17:
                    if (zzO(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Zzh = zzhh.zzt(i6, (zzke) unsafe.getObject(obj, j), zzx(i3));
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 18:
                    Zzh = zzkt.zzd(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 19:
                    Zzh = zzkt.zzb(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i14 = zzkt.zza;
                    if (list.size() == 0) {
                        Zzg = z;
                    } else {
                        Zzg = zzkt.zzg(list) + (list.size() * zzhh.zzy(i6 << 3));
                    }
                    i4 += Zzg;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i15 = zzkt.zza;
                    size = list2.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzy3 = zzkt.zzl(list2);
                        iZzy7 = zzhh.zzy(i6 << 3);
                        iZzz = size * iZzy7;
                        Zzh = iZzy3 + iZzz;
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i16 = zzkt.zza;
                    size = list3.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzy3 = zzkt.zzf(list3);
                        iZzy7 = zzhh.zzy(i6 << 3);
                        iZzz = size * iZzy7;
                        Zzh = iZzy3 + iZzz;
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 23:
                    Zzh = zzkt.zzd(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 24:
                    Zzh = zzkt.zzb(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i17 = zzkt.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        Zzh = z;
                    } else {
                        Zzh = size2 * (zzhh.zzy(i6 << 3) + 1);
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 26:
                    ?? r0 = (List) unsafe.getObject(obj, j);
                    int i18 = zzkt.zza;
                    int size3 = r0.size();
                    if (size3 == 0) {
                        Zzg = z;
                    } else {
                        boolean z2 = r0 instanceof zzjm;
                        int iZzy10 = zzhh.zzy(i6 << 3) * size3;
                        if (z2) {
                            ?? r7 = (zzjm) r0;
                            for (?? r8 = z; r8 < size3; r8++) {
                                Object objZzf = r7.zzf(r8);
                                if (objZzf instanceof zzgw) {
                                    Zzg = iZzy10;
                                    int iZzd3 = ((zzgw) objZzf).zzd();
                                    iZzx2 = Zzg + zzhh.zzy(iZzd3) + iZzd3;
                                } else {
                                    Zzg = iZzy10;
                                    iZzx2 = Zzg + zzhh.zzx((String) objZzf);
                                }
                                Zzg = iZzx2;
                            }
                            Zzg = iZzy10;
                        } else {
                            for (?? r9 = z; r9 < size3; r9++) {
                                Object obj2 = r0.get(r9);
                                if (obj2 instanceof zzgw) {
                                    Zzg = iZzy10;
                                    int iZzd4 = ((zzgw) obj2).zzd();
                                    iZzx = Zzg + zzhh.zzy(iZzd4) + iZzd4;
                                } else {
                                    Zzg = iZzy10;
                                    iZzx = Zzg + zzhh.zzx((String) obj2);
                                }
                                Zzg = iZzx;
                            }
                            Zzg = iZzy10;
                        }
                    }
                    i4 += Zzg;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 27:
                    ?? r10 = (List) unsafe.getObject(obj, j);
                    zzkr zzkrVarZzx = zzx(i3);
                    int i19 = zzkt.zza;
                    int size4 = r10.size();
                    if (size4 == 0) {
                        r3 = z;
                    } else {
                        int iZzy11 = zzhh.zzy(i6 << 3) * size4;
                        for (?? r11 = z; r11 < size4; r11++) {
                            Object obj3 = r10.get(r11);
                            if (obj3 instanceof zzjk) {
                                r3 = iZzy11;
                                int iZza = ((zzjk) obj3).zza();
                                iZzw = (r3 == true ? 1 : 0) + zzhh.zzy(iZza) + iZza;
                            } else {
                                r3 = iZzy11;
                                iZzw = (r3 == true ? 1 : 0) + zzhh.zzw((zzke) obj3, zzkrVarZzx);
                            }
                            r3 = iZzw;
                        }
                        r3 = iZzy11;
                    }
                    i4 += r3;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 28:
                    ?? r12 = (List) unsafe.getObject(obj, j);
                    int i20 = zzkt.zza;
                    int size5 = r12.size();
                    if (size5 == 0) {
                        Zzy = z;
                    } else {
                        Zzy = size5 * zzhh.zzy(i6 << 3);
                        for (?? r13 = z; r13 < r12.size(); r13++) {
                            int iZzd5 = ((zzgw) r12.get(r13)).zzd();
                            Zzy += zzhh.zzy(iZzd5) + iZzd5;
                        }
                    }
                    i4 += Zzy;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i21 = zzkt.zza;
                    size = list5.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzy3 = zzkt.zzk(list5);
                        iZzy7 = zzhh.zzy(i6 << 3);
                        iZzz = size * iZzy7;
                        Zzh = iZzy3 + iZzz;
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int i22 = zzkt.zza;
                    size = list6.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzy3 = zzkt.zza(list6);
                        iZzy7 = zzhh.zzy(i6 << 3);
                        iZzz = size * iZzy7;
                        Zzh = iZzy3 + iZzz;
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 31:
                    Zzh = zzkt.zzb(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 32:
                    Zzh = zzkt.zzd(i6, (List) unsafe.getObject(obj, j), z);
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i23 = zzkt.zza;
                    size = list7.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzy3 = zzkt.zzi(list7);
                        iZzy7 = zzhh.zzy(i6 << 3);
                        iZzz = size * iZzy7;
                        Zzh = iZzy3 + iZzz;
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i24 = zzkt.zza;
                    size = list8.size();
                    if (size == 0) {
                        Zzh = z;
                    } else {
                        iZzy3 = zzkt.zzj(list8);
                        iZzy7 = zzhh.zzy(i6 << 3);
                        iZzz = size * iZzy7;
                        Zzh = iZzy3 + iZzz;
                    }
                    i4 += Zzh;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 35:
                    iZze = zzkt.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzy8 = zzhh.zzy(iZze);
                        iZzy9 = zzhh.zzy(i6 << 3);
                        Zzy = iZzy9 + iZzy8 + iZze;
                        i4 += Zzy;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 36:
                    iZze = zzkt.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzy8 = zzhh.zzy(iZze);
                        iZzy9 = zzhh.zzy(i6 << 3);
                        Zzy = iZzy9 + iZzy8 + iZze;
                        i4 += Zzy;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 37:
                    iZze = zzkt.zzg((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzy8 = zzhh.zzy(iZze);
                        iZzy9 = zzhh.zzy(i6 << 3);
                        Zzy = iZzy9 + iZzy8 + iZze;
                        i4 += Zzy;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 38:
                    iZze = zzkt.zzl((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzy8 = zzhh.zzy(iZze);
                        iZzy9 = zzhh.zzy(i6 << 3);
                        Zzy = iZzy9 + iZzy8 + iZze;
                        i4 += Zzy;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 39:
                    iZze = zzkt.zzf((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzy8 = zzhh.zzy(iZze);
                        iZzy9 = zzhh.zzy(i6 << 3);
                        Zzy = iZzy9 + iZzy8 + iZze;
                        i4 += Zzy;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 40:
                    iZze = zzkt.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzy8 = zzhh.zzy(iZze);
                        iZzy9 = zzhh.zzy(i6 << 3);
                        Zzy = iZzy9 + iZzy8 + iZze;
                        i4 += Zzy;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 41:
                    iZze = zzkt.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzy8 = zzhh.zzy(iZze);
                        iZzy9 = zzhh.zzy(i6 << 3);
                        Zzy = iZzy9 + iZzy8 + iZze;
                        i4 += Zzy;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i25 = zzkt.zza;
                    iZze = list9.size();
                    if (iZze > 0) {
                        iZzy8 = zzhh.zzy(iZze);
                        iZzy9 = zzhh.zzy(i6 << 3);
                        Zzy = iZzy9 + iZzy8 + iZze;
                        i4 += Zzy;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 43:
                    iZze = zzkt.zzk((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzy8 = zzhh.zzy(iZze);
                        iZzy9 = zzhh.zzy(i6 << 3);
                        Zzy = iZzy9 + iZzy8 + iZze;
                        i4 += Zzy;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 44:
                    iZze = zzkt.zza((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzy8 = zzhh.zzy(iZze);
                        iZzy9 = zzhh.zzy(i6 << 3);
                        Zzy = iZzy9 + iZzy8 + iZze;
                        i4 += Zzy;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 45:
                    iZze = zzkt.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzy8 = zzhh.zzy(iZze);
                        iZzy9 = zzhh.zzy(i6 << 3);
                        Zzy = iZzy9 + iZzy8 + iZze;
                        i4 += Zzy;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 46:
                    iZze = zzkt.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzy8 = zzhh.zzy(iZze);
                        iZzy9 = zzhh.zzy(i6 << 3);
                        Zzy = iZzy9 + iZzy8 + iZze;
                        i4 += Zzy;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 47:
                    iZze = zzkt.zzi((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzy8 = zzhh.zzy(iZze);
                        iZzy9 = zzhh.zzy(i6 << 3);
                        Zzy = iZzy9 + iZzy8 + iZze;
                        i4 += Zzy;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 48:
                    iZze = zzkt.zzj((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzy8 = zzhh.zzy(iZze);
                        iZzy9 = zzhh.zzy(i6 << 3);
                        Zzy = iZzy9 + iZzy8 + iZze;
                        i4 += Zzy;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 49:
                    ?? r14 = (List) unsafe.getObject(obj, j);
                    zzkr zzkrVarZzx2 = zzx(i3);
                    int i26 = zzkt.zza;
                    int size6 = r14.size();
                    if (size6 == 0) {
                        r4 = z;
                    } else {
                        boolean z3 = z;
                        r4 = z3;
                        while (r6 < size6) {
                            r6 = z3;
                            int iZzt2 = zzhh.zzt(i6, (zzke) r14.get(r6), zzkrVarZzx2);
                            r6++;
                            r4 = (r4 == true ? 1 : 0) + iZzt2;
                        }
                        r6 = z3;
                    }
                    i4 += r4;
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 50:
                    zzjy zzjyVar = (zzjy) unsafe.getObject(obj, j);
                    if (zzjyVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzjyVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                case 51:
                    if (zzR(obj, i6, i3)) {
                        iZzy = zzhh.zzy(i6 << 3);
                        Zzh = iZzy + 8;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 52:
                    if (zzR(obj, i6, i3)) {
                        iZzy2 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy2 + 4;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 53:
                    if (zzR(obj, i6, i3)) {
                        iZzz = zzhh.zzz(zzv(obj, j));
                        iZzy3 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy3 + iZzz;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 54:
                    if (zzR(obj, i6, i3)) {
                        iZzz = zzhh.zzz(zzv(obj, j));
                        iZzy3 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy3 + iZzz;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 55:
                    if (zzR(obj, i6, i3)) {
                        iZzz = zzhh.zzu(zzp(obj, j));
                        iZzy3 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy3 + iZzz;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 56:
                    if (zzR(obj, i6, i3)) {
                        iZzy = zzhh.zzy(i6 << 3);
                        Zzh = iZzy + 8;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 57:
                    if (zzR(obj, i6, i3)) {
                        iZzy2 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy2 + 4;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 58:
                    if (zzR(obj, i6, i3)) {
                        iZzy4 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy4 + 1;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 59:
                    if (zzR(obj, i6, i3)) {
                        int i27 = i6 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzgw) {
                            int i28 = zzhh.zzb;
                            int iZzd6 = ((zzgw) object2).zzd();
                            iZzy5 = zzhh.zzy(iZzd6) + iZzd6;
                            iZzy6 = zzhh.zzy(i27);
                            Zzh = iZzy6 + iZzy5;
                            i4 += Zzh;
                        } else {
                            iZzz = zzhh.zzx((String) object2);
                            iZzy3 = zzhh.zzy(i27);
                            Zzh = iZzy3 + iZzz;
                            i4 += Zzh;
                        }
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 60:
                    if (zzR(obj, i6, i3)) {
                        Zzh = zzkt.zzh(i6, unsafe.getObject(obj, j), zzx(i3));
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 61:
                    if (zzR(obj, i6, i3)) {
                        zzgw zzgwVar2 = (zzgw) unsafe.getObject(obj, j);
                        int i29 = zzhh.zzb;
                        int iZzd7 = zzgwVar2.zzd();
                        iZzy5 = zzhh.zzy(iZzd7) + iZzd7;
                        iZzy6 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy6 + iZzy5;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 62:
                    if (zzR(obj, i6, i3)) {
                        iZzz = zzhh.zzy(zzp(obj, j));
                        iZzy3 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy3 + iZzz;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 63:
                    if (zzR(obj, i6, i3)) {
                        iZzz = zzhh.zzu(zzp(obj, j));
                        iZzy3 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy3 + iZzz;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 64:
                    if (zzR(obj, i6, i3)) {
                        iZzy2 = zzhh.zzy(i6 << 3);
                        Zzh = iZzy2 + 4;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 65:
                    if (zzR(obj, i6, i3)) {
                        iZzy = zzhh.zzy(i6 << 3);
                        Zzh = iZzy + 8;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 66:
                    if (zzR(obj, i6, i3)) {
                        int iZzp = zzp(obj, j);
                        iZzy3 = zzhh.zzy(i6 << 3);
                        iZzz = zzhh.zzy((iZzp >> 31) ^ (iZzp + iZzp));
                        Zzh = iZzy3 + iZzz;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 67:
                    if (zzR(obj, i6, i3)) {
                        long jZzv = zzv(obj, j);
                        iZzy3 = zzhh.zzy(i6 << 3);
                        iZzz = zzhh.zzz((jZzv >> 63) ^ (jZzv + jZzv));
                        Zzh = iZzy3 + iZzz;
                        i4 += Zzh;
                    }
                    i3 += 3;
                    i5 = i;
                    r2 = r16;
                    z = false;
                    i2 = 1048575;
                    break;
                case 68:
                    if (zzR(obj, i6, i3)) {
                        Zzh = zzhh.zzt(i6, (zzke) unsafe.getObject(obj, j), zzx(i3));
                        i4 += Zzh;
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
        zzll zzllVar = this.zzn;
        int iZza2 = i4 + zzllVar.zza(zzllVar.zzd(obj));
        if (!this.zzh) {
            return iZza2;
        }
        zzij zzijVarZzb = this.zzo.zzb(obj);
        int iZza3 = 0;
        for (int i30 = 0; i30 < zzijVarZzb.zza.zzb(); i30++) {
            Map.Entry entryZzg = zzijVarZzb.zza.zzg(i30);
            iZza3 += zzij.zza((zzii) entryZzg.getKey(), entryZzg.getValue());
        }
        for (Map.Entry entry2 : zzijVarZzb.zza.zzc()) {
            iZza3 += zzij.zza((zzii) entry2.getKey(), entry2.getValue());
        }
        return iZza2 + iZza3;
    }

    @Override // com.google.android.recaptcha.internal.zzkr
    public final int zzb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < this.zzc.length; i4 += 3) {
            int iZzu = zzu(i4);
            int[] iArr = this.zzc;
            int i5 = 1048575 & iZzu;
            int iZzt = zzt(iZzu);
            int i6 = iArr[i4];
            long j = i5;
            int iHashCode = 37;
            switch (iZzt) {
                case 0:
                    i = i3 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzlv.zza(obj, j));
                    byte[] bArr = zzjc.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i3 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzlv.zzb(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i3 * 53;
                    jDoubleToLongBits = zzlv.zzd(obj, j);
                    byte[] bArr2 = zzjc.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i3 * 53;
                    jDoubleToLongBits = zzlv.zzd(obj, j);
                    byte[] bArr3 = zzjc.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i3 * 53;
                    iFloatToIntBits = zzlv.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i3 * 53;
                    jDoubleToLongBits = zzlv.zzd(obj, j);
                    byte[] bArr4 = zzjc.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i3 * 53;
                    iFloatToIntBits = zzlv.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i3 * 53;
                    iFloatToIntBits = zzjc.zza(zzlv.zzw(obj, j));
                    i3 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i3 * 53;
                    iFloatToIntBits = ((String) zzlv.zzf(obj, j)).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i3 * 53;
                    Object objZzf = zzlv.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i3 = i2 + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iFloatToIntBits = zzlv.zzf(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i3 * 53;
                    iFloatToIntBits = zzlv.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i3 * 53;
                    iFloatToIntBits = zzlv.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i3 * 53;
                    iFloatToIntBits = zzlv.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i3 * 53;
                    jDoubleToLongBits = zzlv.zzd(obj, j);
                    byte[] bArr5 = zzjc.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i3 * 53;
                    iFloatToIntBits = zzlv.zzc(obj, j);
                    i3 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i3 * 53;
                    jDoubleToLongBits = zzlv.zzd(obj, j);
                    byte[] bArr6 = zzjc.zzd;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i3 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i3 * 53;
                    Object objZzf2 = zzlv.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i3 = i2 + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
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
                    i = i3 * 53;
                    iFloatToIntBits = zzlv.zzf(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i3 * 53;
                    iFloatToIntBits = zzlv.zzf(obj, j).hashCode();
                    i3 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzn(obj, j));
                        byte[] bArr7 = zzjc.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzo(obj, j));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr8 = zzjc.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr9 = zzjc.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr10 = zzjc.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzjc.zza(zzS(obj, j));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = ((String) zzlv.zzf(obj, j)).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzlv.zzf(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzlv.zzf(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr11 = zzjc.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzp(obj, j);
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr12 = zzjc.zzd;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i3 = i + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (zzR(obj, i6, i4)) {
                        i = i3 * 53;
                        iFloatToIntBits = zzlv.zzf(obj, j).hashCode();
                        i3 = i + iFloatToIntBits;
                    }
                    break;
            }
        }
        int iHashCode2 = (i3 * 53) + this.zzn.zzd(obj).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzo.zzb(obj).zza.hashCode() : iHashCode2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:380:0x0918 A[PHI: r2 r3 r7 r8 r10 r11 r12 r14 r31
  0x0918: PHI (r2v122 int) = (r2v83 int), (r2v84 int), (r2v85 int), (r2v90 int), (r2v97 int), (r8v53 int), (r2v128 int) binds: [B:374:0x08ef, B:359:0x0897, B:343:0x0845, B:328:0x07e5, B:267:0x06d6, B:162:0x04fd, B:145:0x0495] A[DONT_GENERATE, DONT_INLINE]
  0x0918: PHI (r3v50 int) = (r3v25 int), (r3v26 int), (r3v27 int), (r3v32 int), (r3v39 int), (r10v16 int), (r3v54 int) binds: [B:374:0x08ef, B:359:0x0897, B:343:0x0845, B:328:0x07e5, B:267:0x06d6, B:162:0x04fd, B:145:0x0495] A[DONT_GENERATE, DONT_INLINE]
  0x0918: PHI (r7v27 int) = (r7v6 int), (r7v7 int), (r7v8 int), (r7v10 int), (r7v15 int), (r7v24 int), (r7v33 int) binds: [B:374:0x08ef, B:359:0x0897, B:343:0x0845, B:328:0x07e5, B:267:0x06d6, B:162:0x04fd, B:145:0x0495] A[DONT_GENERATE, DONT_INLINE]
  0x0918: PHI (r8v106 int) = (r8v54 int), (r8v55 int), (r8v56 int), (r8v59 int), (r8v81 int), (r8v104 int), (r8v111 int) binds: [B:374:0x08ef, B:359:0x0897, B:343:0x0845, B:328:0x07e5, B:267:0x06d6, B:162:0x04fd, B:145:0x0495] A[DONT_GENERATE, DONT_INLINE]
  0x0918: PHI (r10v45 com.google.android.recaptcha.internal.zzgj) = 
  (r10v17 com.google.android.recaptcha.internal.zzgj)
  (r10v18 com.google.android.recaptcha.internal.zzgj)
  (r10v19 com.google.android.recaptcha.internal.zzgj)
  (r10v21 com.google.android.recaptcha.internal.zzgj)
  (r10v34 com.google.android.recaptcha.internal.zzgj)
  (r12v41 com.google.android.recaptcha.internal.zzgj)
  (r10v50 com.google.android.recaptcha.internal.zzgj)
 binds: [B:374:0x08ef, B:359:0x0897, B:343:0x0845, B:328:0x07e5, B:267:0x06d6, B:162:0x04fd, B:145:0x0495] A[DONT_GENERATE, DONT_INLINE]
  0x0918: PHI (r11v65 int) = (r11v48 int), (r11v49 int), (r11v50 int), (r11v52 int), (r11v54 int), (r11v64 int), (r11v70 int) binds: [B:374:0x08ef, B:359:0x0897, B:343:0x0845, B:328:0x07e5, B:267:0x06d6, B:162:0x04fd, B:145:0x0495] A[DONT_GENERATE, DONT_INLINE]
  0x0918: PHI (r12v60 int) = (r12v42 int), (r12v43 int), (r12v44 int), (r12v46 int), (r12v49 int), (r12v59 int), (r12v64 int) binds: [B:374:0x08ef, B:359:0x0897, B:343:0x0845, B:328:0x07e5, B:267:0x06d6, B:162:0x04fd, B:145:0x0495] A[DONT_GENERATE, DONT_INLINE]
  0x0918: PHI (r14v54 int) = (r14v34 int), (r14v35 int), (r14v36 int), (r14v38 int), (r14v40 int), (r14v51 int), (r14v61 int) binds: [B:374:0x08ef, B:359:0x0897, B:343:0x0845, B:328:0x07e5, B:267:0x06d6, B:162:0x04fd, B:145:0x0495] A[DONT_GENERATE, DONT_INLINE]
  0x0918: PHI (r31v28 sun.misc.Unsafe) = 
  (r31v7 sun.misc.Unsafe)
  (r31v8 sun.misc.Unsafe)
  (r31v9 sun.misc.Unsafe)
  (r31v11 sun.misc.Unsafe)
  (r31v16 sun.misc.Unsafe)
  (r31v25 sun.misc.Unsafe)
  (r31v32 sun.misc.Unsafe)
 binds: [B:374:0x08ef, B:359:0x0897, B:343:0x0845, B:328:0x07e5, B:267:0x06d6, B:162:0x04fd, B:145:0x0495] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:474:0x0bee A[PHI: r0 r2 r3 r10 r14 r19 r37
  0x0bee: PHI (r0v209 int) = (r0v176 int), (r0v177 int), (r0v180 int), (r0v187 int), (r0v210 int) binds: [B:472:0x0bd6, B:469:0x0bb2, B:461:0x0b62, B:444:0x0af5, B:398:0x09b3] A[DONT_GENERATE, DONT_INLINE]
  0x0bee: PHI (r2v157 int) = (r2v133 int), (r2v134 int), (r2v137 int), (r2v144 int), (r2v158 int) binds: [B:472:0x0bd6, B:469:0x0bb2, B:461:0x0b62, B:444:0x0af5, B:398:0x09b3] A[DONT_GENERATE, DONT_INLINE]
  0x0bee: PHI (r3v79 com.google.android.recaptcha.internal.zzgj) = 
  (r3v61 com.google.android.recaptcha.internal.zzgj)
  (r3v62 com.google.android.recaptcha.internal.zzgj)
  (r3v65 com.google.android.recaptcha.internal.zzgj)
  (r3v72 com.google.android.recaptcha.internal.zzgj)
  (r3v80 com.google.android.recaptcha.internal.zzgj)
 binds: [B:472:0x0bd6, B:469:0x0bb2, B:461:0x0b62, B:444:0x0af5, B:398:0x09b3] A[DONT_GENERATE, DONT_INLINE]
  0x0bee: PHI (r10v80 int) = (r10v52 int), (r10v53 int), (r10v56 int), (r10v61 int), (r10v81 int) binds: [B:472:0x0bd6, B:469:0x0bb2, B:461:0x0b62, B:444:0x0af5, B:398:0x09b3] A[DONT_GENERATE, DONT_INLINE]
  0x0bee: PHI (r14v94 int) = (r14v66 int), (r14v67 int), (r14v69 int), (r14v73 int), (r14v95 int) binds: [B:472:0x0bd6, B:469:0x0bb2, B:461:0x0b62, B:444:0x0af5, B:398:0x09b3] A[DONT_GENERATE, DONT_INLINE]
  0x0bee: PHI (r19v57 int) = (r19v31 int), (r19v32 int), (r19v35 int), (r19v42 int), (r19v58 int) binds: [B:472:0x0bd6, B:469:0x0bb2, B:461:0x0b62, B:444:0x0af5, B:398:0x09b3] A[DONT_GENERATE, DONT_INLINE]
  0x0bee: PHI (r37v29 int) = (r37v7 int), (r37v8 int), (r37v11 int), (r37v18 int), (r37v30 int) binds: [B:472:0x0bd6, B:469:0x0bb2, B:461:0x0b62, B:444:0x0af5, B:398:0x09b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:577:0x091d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:0x0bf1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x0935 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x0c06 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final int zzc(Object obj, byte[] bArr, int i, int i2, int i3, zzgj zzgjVar) throws IOException {
        int i4;
        int i5;
        Unsafe unsafe;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        zzgj zzgjVar2;
        int i11;
        int iZzl;
        int iZzh;
        zzie zzieVar;
        int i12;
        Object obj2;
        int i13;
        zzgj zzgjVar3;
        int i14;
        int i15;
        int i16;
        int iZzg;
        int i17;
        int i18;
        int iZzi;
        Unsafe unsafe2;
        int i19;
        zzgj zzgjVar4;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int iZzi2;
        int i28;
        int i29;
        int i30;
        int i31;
        zzgj zzgjVar5;
        int i32;
        int iZzf;
        int iZzi3;
        Object[] objArr;
        int i33;
        char c;
        int iZzk;
        int i34;
        int i35;
        int iZzl2;
        int i36;
        int i37;
        int i38;
        int iZza;
        zzkh<T> zzkhVar = this;
        Object obj3 = obj;
        byte[] bArr2 = bArr;
        i2 = i2;
        i3 = i3;
        zzgj zzgjVar6 = zzgjVar;
        int i39 = 3;
        int i40 = 1;
        zzD(obj);
        Unsafe unsafe3 = zzb;
        int i41 = -1;
        int iZzm = i;
        int i42 = -1;
        int iZzs = 0;
        int i43 = 0;
        int i44 = 0;
        int i45 = 1048575;
        while (true) {
            if (iZzm < i2) {
                int iZzj = iZzm + 1;
                int i46 = bArr2[iZzm];
                if (i46 < 0) {
                    iZzj = zzgk.zzj(i46, bArr2, iZzj, zzgjVar6);
                    i46 = zzgjVar6.zza;
                }
                int i47 = i46 >>> 3;
                iZzs = i47 > i42 ? (i47 < zzkhVar.zze || i47 > zzkhVar.zzf) ? i41 : zzkhVar.zzs(i47, iZzs / i39) : zzkhVar.zzq(i47);
                Object objValueOf = null;
                if (iZzs == i41) {
                    i4 = i40;
                    i8 = i39;
                    i5 = i3;
                    i9 = i41;
                    unsafe = unsafe3;
                    i7 = i46;
                    i10 = 0;
                    int i48 = iZzj;
                    zzgjVar2 = zzgjVar6;
                    i11 = i47;
                    iZzl = i48;
                } else {
                    int i49 = i46 & 7;
                    int[] iArr = zzkhVar.zzc;
                    int i50 = iArr[iZzs + 1];
                    int iZzt = zzt(i50);
                    long j = i50 & 1048575;
                    int i51 = i46;
                    if (iZzt <= 17) {
                        int i52 = iArr[iZzs + 2];
                        int i53 = 1 << (i52 >>> 20);
                        int i54 = 1048575;
                        int i55 = i52 & 1048575;
                        if (i55 != i45) {
                            if (i45 != 1048575) {
                                unsafe3.putInt(obj3, i45, i43);
                                i54 = 1048575;
                            }
                            i13 = i55 == i54 ? 0 : unsafe3.getInt(obj3, i55);
                            i45 = i55;
                        } else {
                            i13 = i43;
                            i45 = i45;
                        }
                        switch (iZzt) {
                            case 0:
                                zzgjVar3 = zzgjVar;
                                i14 = i47;
                                i15 = 1;
                                i9 = -1;
                                i16 = i51 == true ? 1 : 0;
                                if (i49 == 1) {
                                    iZzg = iZzj + 8;
                                    i13 |= i53;
                                    zzlv.zzo(obj3, j, Double.longBitsToDouble(zzgk.zzp(bArr2, iZzj)));
                                    zzgjVar6 = zzgjVar3;
                                    i44 = i16;
                                    i42 = i14;
                                    i41 = i9;
                                    iZzm = iZzg;
                                    i40 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                    i39 = 3;
                                } else {
                                    i5 = i3;
                                    i7 = i16;
                                    unsafe = unsafe3;
                                    i11 = i14;
                                    i8 = 3;
                                    iZzl = iZzj;
                                    zzgjVar2 = zzgjVar3;
                                    i10 = iZzs;
                                    i4 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                }
                                break;
                            case 1:
                                zzgjVar3 = zzgjVar;
                                i14 = i47;
                                i15 = 1;
                                i9 = -1;
                                i16 = i51 == true ? 1 : 0;
                                if (i49 == 5) {
                                    iZzg = iZzj + 4;
                                    i13 |= i53;
                                    zzlv.zzp(obj3, j, Float.intBitsToFloat(zzgk.zzb(bArr2, iZzj)));
                                    zzgjVar6 = zzgjVar3;
                                    i44 = i16;
                                    i42 = i14;
                                    i41 = i9;
                                    iZzm = iZzg;
                                    i40 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                    i39 = 3;
                                } else {
                                    i5 = i3;
                                    i7 = i16;
                                    unsafe = unsafe3;
                                    i11 = i14;
                                    i8 = 3;
                                    iZzl = iZzj;
                                    zzgjVar2 = zzgjVar3;
                                    i10 = iZzs;
                                    i4 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                }
                                break;
                            case 2:
                            case 3:
                                zzgjVar3 = zzgjVar;
                                i14 = i47;
                                i15 = 1;
                                i9 = -1;
                                i16 = i51 == true ? 1 : 0;
                                if (i49 == 0) {
                                    i17 = i13 | i53;
                                    int iZzl3 = zzgk.zzl(bArr2, iZzj, zzgjVar3);
                                    unsafe3.putLong(obj, j, zzgjVar3.zzb);
                                    i2 = i2;
                                    zzgjVar6 = zzgjVar3;
                                    i40 = 1;
                                    i44 = i16 == true ? 1 : 0;
                                    iZzm = iZzl3;
                                    i41 = -1;
                                    i39 = 3;
                                    i43 = i17;
                                    i42 = i14;
                                } else {
                                    i5 = i3;
                                    i7 = i16;
                                    unsafe = unsafe3;
                                    i11 = i14;
                                    i8 = 3;
                                    iZzl = iZzj;
                                    zzgjVar2 = zzgjVar3;
                                    i10 = iZzs;
                                    i4 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                }
                                break;
                            case 4:
                            case 11:
                                zzgjVar3 = zzgjVar;
                                i14 = i47;
                                i15 = 1;
                                i9 = -1;
                                i16 = i51 == true ? 1 : 0;
                                if (i49 == 0) {
                                    i18 = i13 | i53;
                                    iZzi = zzgk.zzi(bArr2, iZzj, zzgjVar3);
                                    unsafe3.putInt(obj3, j, zzgjVar3.zza);
                                    zzgjVar6 = zzgjVar3;
                                    i44 = i16;
                                    i42 = i14;
                                    i41 = i9;
                                    iZzm = iZzi;
                                    i39 = 3;
                                    i43 = i18;
                                    i40 = i15;
                                    i45 = i45;
                                } else {
                                    i5 = i3;
                                    i7 = i16;
                                    unsafe = unsafe3;
                                    i11 = i14;
                                    i8 = 3;
                                    iZzl = iZzj;
                                    zzgjVar2 = zzgjVar3;
                                    i10 = iZzs;
                                    i4 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                }
                                break;
                            case 5:
                            case 14:
                                zzgjVar3 = zzgjVar;
                                i14 = i47;
                                i15 = 1;
                                i9 = -1;
                                i16 = i51 == true ? 1 : 0;
                                if (i49 == 1) {
                                    int i56 = i53 | i13;
                                    unsafe3.putLong(obj, j, zzgk.zzp(bArr2, iZzj));
                                    i2 = i2;
                                    i3 = i3;
                                    zzgjVar6 = zzgjVar3;
                                    iZzm = iZzj + 8;
                                    i40 = 1;
                                    i44 = i16 == true ? 1 : 0;
                                    i45 = i45;
                                    i42 = i14;
                                    i39 = 3;
                                    i43 = i56;
                                    i41 = -1;
                                } else {
                                    i5 = i3;
                                    i7 = i16;
                                    unsafe = unsafe3;
                                    i11 = i14;
                                    i8 = 3;
                                    iZzl = iZzj;
                                    zzgjVar2 = zzgjVar3;
                                    i10 = iZzs;
                                    i4 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                }
                                break;
                            case 6:
                            case 13:
                                zzgjVar3 = zzgjVar;
                                i14 = i47;
                                i15 = 1;
                                i9 = -1;
                                i16 = i51 == true ? 1 : 0;
                                if (i49 == 5) {
                                    iZzg = iZzj + 4;
                                    i13 |= i53;
                                    unsafe3.putInt(obj3, j, zzgk.zzb(bArr2, iZzj));
                                    zzgjVar6 = zzgjVar3;
                                    i44 = i16;
                                    i42 = i14;
                                    i41 = i9;
                                    iZzm = iZzg;
                                    i40 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                    i39 = 3;
                                } else {
                                    i5 = i3;
                                    i7 = i16;
                                    unsafe = unsafe3;
                                    i11 = i14;
                                    i8 = 3;
                                    iZzl = iZzj;
                                    zzgjVar2 = zzgjVar3;
                                    i10 = iZzs;
                                    i4 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                }
                                break;
                            case 7:
                                zzgjVar3 = zzgjVar;
                                i14 = i47;
                                i15 = 1;
                                i9 = -1;
                                i16 = i51 == true ? 1 : 0;
                                if (i49 == 0) {
                                    i18 = i13 | i53;
                                    iZzi = zzgk.zzl(bArr2, iZzj, zzgjVar3);
                                    zzlv.zzm(obj3, j, zzgjVar3.zzb != 0);
                                    zzgjVar6 = zzgjVar3;
                                    i44 = i16;
                                    i42 = i14;
                                    i41 = i9;
                                    iZzm = iZzi;
                                    i39 = 3;
                                    i43 = i18;
                                    i40 = i15;
                                    i45 = i45;
                                } else {
                                    i5 = i3;
                                    i7 = i16;
                                    unsafe = unsafe3;
                                    i11 = i14;
                                    i8 = 3;
                                    iZzl = iZzj;
                                    zzgjVar2 = zzgjVar3;
                                    i10 = iZzs;
                                    i4 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                }
                                break;
                            case 8:
                                zzgjVar3 = zzgjVar;
                                i15 = 1;
                                i9 = -1;
                                i14 = i47;
                                i16 = i51 == true ? 1 : 0;
                                if (i49 == 2) {
                                    if (zzM(i50)) {
                                        iZzg = zzgk.zzi(bArr2, iZzj, zzgjVar3);
                                        int i57 = zzgjVar3.zza;
                                        if (i57 < 0) {
                                            throw zzje.zzf();
                                        }
                                        i13 |= i53;
                                        if (i57 == 0) {
                                            zzgjVar3.zzc = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                                        } else {
                                            zzgjVar3.zzc = zzma.zzd(bArr2, iZzg, i57);
                                            iZzg += i57;
                                        }
                                    } else {
                                        i13 |= i53;
                                        iZzg = zzgk.zzg(bArr2, iZzj, zzgjVar3);
                                    }
                                    unsafe3.putObject(obj3, j, zzgjVar3.zzc);
                                    zzgjVar6 = zzgjVar3;
                                    i44 = i16;
                                    i42 = i14;
                                    i41 = i9;
                                    iZzm = iZzg;
                                    i40 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                    i39 = 3;
                                } else {
                                    i5 = i3;
                                    i7 = i16;
                                    unsafe = unsafe3;
                                    i11 = i14;
                                    i8 = 3;
                                    iZzl = iZzj;
                                    zzgjVar2 = zzgjVar3;
                                    i10 = iZzs;
                                    i4 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                }
                                break;
                            case 9:
                                zzgjVar3 = zzgjVar;
                                unsafe2 = unsafe3;
                                i15 = 1;
                                i9 = -1;
                                i14 = i47;
                                i16 = i51 == true ? 1 : 0;
                                if (i49 == 2) {
                                    i17 = i13 | i53;
                                    Object objZzA = zzkhVar.zzA(obj3, iZzs);
                                    unsafe3 = unsafe2;
                                    i2 = i2;
                                    int iZzn = zzgk.zzn(objZzA, zzkhVar.zzx(iZzs), bArr, iZzj, i2, zzgjVar);
                                    zzkhVar.zzJ(obj3, iZzs, objZzA);
                                    zzgjVar6 = zzgjVar3;
                                    i44 = i16 == true ? 1 : 0;
                                    i41 = -1;
                                    i39 = 3;
                                    iZzm = iZzn;
                                    i40 = 1;
                                    i43 = i17;
                                    i42 = i14;
                                } else {
                                    unsafe3 = unsafe2;
                                    i5 = i3;
                                    i7 = i16;
                                    unsafe = unsafe3;
                                    i11 = i14;
                                    i8 = 3;
                                    iZzl = iZzj;
                                    zzgjVar2 = zzgjVar3;
                                    i10 = iZzs;
                                    i4 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                }
                                break;
                            case 10:
                                zzgjVar3 = zzgjVar;
                                unsafe2 = unsafe3;
                                i15 = 1;
                                i9 = -1;
                                i14 = i47;
                                i16 = i51 == true ? 1 : 0;
                                if (i49 == 2) {
                                    int i58 = i13 | i53;
                                    bArr2 = bArr;
                                    int iZza2 = zzgk.zza(bArr2, iZzj, zzgjVar3);
                                    unsafe2.putObject(obj3, j, zzgjVar3.zzc);
                                    i2 = i2;
                                    i3 = i3;
                                    unsafe3 = unsafe2;
                                    zzgjVar6 = zzgjVar3;
                                    i40 = 1;
                                    i44 = i16 == true ? 1 : 0;
                                    i45 = i45;
                                    i42 = i14;
                                    i41 = -1;
                                    i43 = i58;
                                    iZzm = iZza2;
                                    i39 = 3;
                                } else {
                                    bArr2 = bArr;
                                    unsafe3 = unsafe2;
                                    i5 = i3;
                                    i7 = i16;
                                    unsafe = unsafe3;
                                    i11 = i14;
                                    i8 = 3;
                                    iZzl = iZzj;
                                    zzgjVar2 = zzgjVar3;
                                    i10 = iZzs;
                                    i4 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                }
                                break;
                            case 12:
                                zzgjVar3 = zzgjVar;
                                unsafe2 = unsafe3;
                                i15 = 1;
                                i9 = -1;
                                i14 = i47;
                                i16 = i51 == true ? 1 : 0;
                                if (i49 == 0) {
                                    iZzg = zzgk.zzi(bArr2, iZzj, zzgjVar3);
                                    int i59 = zzgjVar3.zza;
                                    zzix zzixVarZzw = zzkhVar.zzw(iZzs);
                                    if ((i50 & Integer.MIN_VALUE) == 0 || zzixVarZzw == null || zzixVarZzw.zza(i59)) {
                                        i13 |= i53;
                                        unsafe2.putInt(obj3, j, i59);
                                    } else {
                                        zzd(obj).zzj(i16 == true ? 1 : 0, Long.valueOf(i59));
                                    }
                                    bArr2 = bArr;
                                    unsafe3 = unsafe2;
                                    zzgjVar6 = zzgjVar3;
                                    i44 = i16;
                                    i42 = i14;
                                    i41 = i9;
                                    iZzm = iZzg;
                                    i40 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                    i39 = 3;
                                } else {
                                    bArr2 = bArr;
                                    unsafe3 = unsafe2;
                                    i5 = i3;
                                    i7 = i16;
                                    unsafe = unsafe3;
                                    i11 = i14;
                                    i8 = 3;
                                    iZzl = iZzj;
                                    zzgjVar2 = zzgjVar3;
                                    i10 = iZzs;
                                    i4 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                }
                                break;
                            case 15:
                                zzgjVar3 = zzgjVar;
                                i15 = 1;
                                i9 = -1;
                                i16 = i51 == true ? 1 : 0;
                                Unsafe unsafe4 = unsafe3;
                                i14 = i47;
                                if (i49 == 0) {
                                    i18 = i13 | i53;
                                    iZzi = zzgk.zzi(bArr2, iZzj, zzgjVar3);
                                    unsafe4.putInt(obj3, j, zzhc.zzF(zzgjVar3.zza));
                                    zzgjVar6 = zzgjVar3;
                                    unsafe3 = unsafe4;
                                    i44 = i16;
                                    i42 = i14;
                                    i41 = i9;
                                    iZzm = iZzi;
                                    i39 = 3;
                                    i43 = i18;
                                    i40 = i15;
                                    i45 = i45;
                                } else {
                                    unsafe3 = unsafe4;
                                    i5 = i3;
                                    i7 = i16;
                                    unsafe = unsafe3;
                                    i11 = i14;
                                    i8 = 3;
                                    iZzl = iZzj;
                                    zzgjVar2 = zzgjVar3;
                                    i10 = iZzs;
                                    i4 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                }
                                break;
                            case 16:
                                i9 = -1;
                                i16 = i51 == true ? 1 : 0;
                                Unsafe unsafe5 = unsafe3;
                                if (i49 == 0) {
                                    int i60 = i13 | i53;
                                    int iZzl4 = zzgk.zzl(bArr2, iZzj, zzgjVar);
                                    unsafe5.putLong(obj, j, zzhc.zzG(zzgjVar.zzb));
                                    unsafe3 = unsafe5;
                                    i2 = i2;
                                    i3 = i3;
                                    zzgjVar6 = zzgjVar;
                                    i44 = i16 == true ? 1 : 0;
                                    i40 = 1;
                                    i42 = i47;
                                    i41 = -1;
                                    i39 = 3;
                                    i43 = i60;
                                    iZzm = iZzl4;
                                    i45 = i45;
                                } else {
                                    i14 = i47;
                                    unsafe3 = unsafe5;
                                    zzgjVar3 = zzgjVar;
                                    i15 = 1;
                                    i5 = i3;
                                    i7 = i16;
                                    unsafe = unsafe3;
                                    i11 = i14;
                                    i8 = 3;
                                    iZzl = iZzj;
                                    zzgjVar2 = zzgjVar3;
                                    i10 = iZzs;
                                    i4 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                }
                                break;
                            default:
                                if (i49 == 3) {
                                    int i61 = i13 | i53;
                                    Object objZzA2 = zzkhVar.zzA(obj3, iZzs);
                                    iZzm = zzgk.zzm(objZzA2, zzkhVar.zzx(iZzs), bArr, iZzj, i2, (i47 << 3) | 4, zzgjVar);
                                    zzkhVar.zzJ(obj3, iZzs, objZzA2);
                                    unsafe3 = unsafe3;
                                    i39 = 3;
                                    i42 = i47;
                                    i44 = i51 == true ? 1 : 0;
                                    iZzs = iZzs;
                                    i45 = i45;
                                    i41 = -1;
                                    i2 = i2;
                                    i3 = i3;
                                    zzgjVar6 = zzgjVar;
                                    i43 = i61;
                                    i40 = 1;
                                } else {
                                    i9 = -1;
                                    zzgjVar3 = zzgjVar;
                                    i14 = i47;
                                    i15 = 1;
                                    i16 = i51 == true ? 1 : 0;
                                    i5 = i3;
                                    i7 = i16;
                                    unsafe = unsafe3;
                                    i11 = i14;
                                    i8 = 3;
                                    iZzl = iZzj;
                                    zzgjVar2 = zzgjVar3;
                                    i10 = iZzs;
                                    i4 = i15;
                                    i45 = i45;
                                    i43 = i13;
                                }
                                break;
                        }
                    } else {
                        zzgj zzgjVar7 = zzgjVar6;
                        i9 = -1;
                        if (iZzt != 27) {
                            i19 = i45;
                            Unsafe unsafe6 = unsafe3;
                            zzgj zzgjVar8 = zzgjVar7;
                            int i62 = iZzs;
                            int i63 = i47;
                            if (iZzt <= 49) {
                                long j2 = i50;
                                Unsafe unsafe7 = zzb;
                                zzjb zzjbVarZzd = (zzjb) unsafe7.getObject(obj3, j);
                                if (!zzjbVarZzd.zzc()) {
                                    int size = zzjbVarZzd.size();
                                    zzjbVarZzd = zzjbVarZzd.zzd(size != 0 ? size + size : 10);
                                    unsafe7.putObject(obj3, j, zzjbVarZzd);
                                }
                                zzjb zzjbVar = zzjbVarZzd;
                                switch (iZzt) {
                                    case 18:
                                    case 35:
                                        unsafe = unsafe6;
                                        i23 = iZzj;
                                        i62 = i62;
                                        i63 = i63;
                                        i24 = i51 == true ? 1 : 0;
                                        zzgjVar8 = zzgjVar8;
                                        i25 = 3;
                                        i26 = 1;
                                        i27 = i2;
                                        if (i49 == 2) {
                                            zzhy zzhyVar = (zzhy) zzjbVar;
                                            iZzi2 = zzgk.zzi(bArr2, i23, zzgjVar8);
                                            int i64 = zzgjVar8.zza + iZzi2;
                                            while (iZzi2 < i64) {
                                                zzhyVar.zze(Double.longBitsToDouble(zzgk.zzp(bArr2, iZzi2)));
                                                iZzi2 += 8;
                                            }
                                            if (iZzi2 != i64) {
                                                throw zzje.zzj();
                                            }
                                        } else if (i49 == 1) {
                                            iZzi2 = i23 + 8;
                                            zzhy zzhyVar2 = (zzhy) zzjbVar;
                                            zzhyVar2.zze(Double.longBitsToDouble(zzgk.zzp(bArr2, i23)));
                                            while (iZzi2 < i27) {
                                                int iZzi4 = zzgk.zzi(bArr2, iZzi2, zzgjVar8);
                                                if (i24 == zzgjVar8.zza) {
                                                    zzhyVar2.zze(Double.longBitsToDouble(zzgk.zzp(bArr2, iZzi4)));
                                                    iZzi2 = iZzi4 + 8;
                                                }
                                            }
                                        } else {
                                            iZzi2 = i23;
                                        }
                                        zzkhVar = this;
                                        if (iZzi2 != i23) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i42 = i63;
                                            i2 = i27;
                                            i39 = i25;
                                            i44 = i24;
                                            i41 = -1;
                                            i45 = i19;
                                            unsafe3 = unsafe;
                                            iZzm = iZzi2;
                                            i40 = i26;
                                            zzgj zzgjVar9 = zzgjVar8;
                                            iZzs = i62;
                                            zzgjVar6 = zzgjVar9;
                                        } else {
                                            obj3 = obj;
                                            i5 = i3;
                                            i10 = i62;
                                            i11 = i63;
                                            zzgjVar2 = zzgjVar8;
                                            i8 = i25;
                                            i4 = i26;
                                            i7 = i24;
                                            i45 = i19;
                                            iZzl = iZzi2;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        unsafe = unsafe6;
                                        i23 = iZzj;
                                        i62 = i62;
                                        i63 = i63;
                                        i24 = i51 == true ? 1 : 0;
                                        zzgjVar8 = zzgjVar8;
                                        i25 = 3;
                                        i26 = 1;
                                        i27 = i2;
                                        if (i49 == 2) {
                                            zzil zzilVar = (zzil) zzjbVar;
                                            iZzi2 = zzgk.zzi(bArr2, i23, zzgjVar8);
                                            int i65 = zzgjVar8.zza + iZzi2;
                                            while (iZzi2 < i65) {
                                                zzilVar.zze(Float.intBitsToFloat(zzgk.zzb(bArr2, iZzi2)));
                                                iZzi2 += 4;
                                            }
                                            if (iZzi2 != i65) {
                                                throw zzje.zzj();
                                            }
                                        } else if (i49 == 5) {
                                            iZzi2 = i23 + 4;
                                            zzil zzilVar2 = (zzil) zzjbVar;
                                            zzilVar2.zze(Float.intBitsToFloat(zzgk.zzb(bArr2, i23)));
                                            while (iZzi2 < i27) {
                                                int iZzi5 = zzgk.zzi(bArr2, iZzi2, zzgjVar8);
                                                if (i24 == zzgjVar8.zza) {
                                                    zzilVar2.zze(Float.intBitsToFloat(zzgk.zzb(bArr2, iZzi5)));
                                                    iZzi2 = iZzi5 + 4;
                                                }
                                            }
                                        } else {
                                            iZzi2 = i23;
                                        }
                                        zzkhVar = this;
                                        if (iZzi2 != i23) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i42 = i63;
                                            i2 = i27;
                                            i39 = i25;
                                            i44 = i24;
                                            i41 = -1;
                                            i45 = i19;
                                            unsafe3 = unsafe;
                                            iZzm = iZzi2;
                                            i40 = i26;
                                            zzgj zzgjVar10 = zzgjVar8;
                                            iZzs = i62;
                                            zzgjVar6 = zzgjVar10;
                                        } else {
                                            obj3 = obj;
                                            i5 = i3;
                                            i10 = i62;
                                            i11 = i63;
                                            zzgjVar2 = zzgjVar8;
                                            i8 = i25;
                                            i4 = i26;
                                            i7 = i24;
                                            i45 = i19;
                                            iZzl = iZzi2;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        unsafe = unsafe6;
                                        i23 = iZzj;
                                        i62 = i62;
                                        i63 = i63;
                                        i24 = i51 == true ? 1 : 0;
                                        zzgjVar8 = zzgjVar8;
                                        i25 = 3;
                                        i26 = 1;
                                        i27 = i2;
                                        if (i49 == 2) {
                                            zzjt zzjtVar = (zzjt) zzjbVar;
                                            iZzi2 = zzgk.zzi(bArr2, i23, zzgjVar8);
                                            int i66 = zzgjVar8.zza + iZzi2;
                                            while (iZzi2 < i66) {
                                                iZzi2 = zzgk.zzl(bArr2, iZzi2, zzgjVar8);
                                                zzjtVar.zzg(zzgjVar8.zzb);
                                            }
                                            if (iZzi2 != i66) {
                                                throw zzje.zzj();
                                            }
                                        } else if (i49 == 0) {
                                            zzjt zzjtVar2 = (zzjt) zzjbVar;
                                            iZzi2 = zzgk.zzl(bArr2, i23, zzgjVar8);
                                            zzjtVar2.zzg(zzgjVar8.zzb);
                                            while (iZzi2 < i27) {
                                                int iZzi6 = zzgk.zzi(bArr2, iZzi2, zzgjVar8);
                                                if (i24 == zzgjVar8.zza) {
                                                    iZzi2 = zzgk.zzl(bArr2, iZzi6, zzgjVar8);
                                                    zzjtVar2.zzg(zzgjVar8.zzb);
                                                }
                                            }
                                        } else {
                                            iZzi2 = i23;
                                        }
                                        zzkhVar = this;
                                        if (iZzi2 != i23) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i42 = i63;
                                            i2 = i27;
                                            i39 = i25;
                                            i44 = i24;
                                            i41 = -1;
                                            i45 = i19;
                                            unsafe3 = unsafe;
                                            iZzm = iZzi2;
                                            i40 = i26;
                                            zzgj zzgjVar11 = zzgjVar8;
                                            iZzs = i62;
                                            zzgjVar6 = zzgjVar11;
                                        } else {
                                            obj3 = obj;
                                            i5 = i3;
                                            i10 = i62;
                                            i11 = i63;
                                            zzgjVar2 = zzgjVar8;
                                            i8 = i25;
                                            i4 = i26;
                                            i7 = i24;
                                            i45 = i19;
                                            iZzl = iZzi2;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        unsafe = unsafe6;
                                        i28 = i2;
                                        i23 = iZzj;
                                        i29 = i62;
                                        i30 = i63;
                                        i31 = i51 == true ? 1 : 0;
                                        zzgjVar5 = zzgjVar8;
                                        i32 = 3;
                                        i26 = 1;
                                        if (i49 == 2) {
                                            iZzf = zzgk.zzf(bArr2, i23, zzjbVar, zzgjVar5);
                                            i25 = i32;
                                            zzgjVar8 = zzgjVar5;
                                            i24 = i31;
                                            i63 = i30;
                                            i62 = i29;
                                            iZzi2 = iZzf;
                                            i27 = i28;
                                        } else if (i49 == 0) {
                                            i25 = 3;
                                            i27 = i28;
                                            zzgjVar8 = zzgjVar5;
                                            i24 = i31 == true ? 1 : 0;
                                            iZzi2 = zzgk.zzk(i31 == true ? 1 : 0, bArr, i23, i2, zzjbVar, zzgjVar);
                                            i63 = i30;
                                            i62 = i29;
                                        } else {
                                            i25 = i32;
                                            i27 = i28;
                                            zzgjVar8 = zzgjVar5;
                                            i24 = i31;
                                            i63 = i30;
                                            i62 = i29;
                                            iZzi2 = i23;
                                        }
                                        zzkhVar = this;
                                        if (iZzi2 != i23) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i42 = i63;
                                            i2 = i27;
                                            i39 = i25;
                                            i44 = i24;
                                            i41 = -1;
                                            i45 = i19;
                                            unsafe3 = unsafe;
                                            iZzm = iZzi2;
                                            i40 = i26;
                                            zzgj zzgjVar12 = zzgjVar8;
                                            iZzs = i62;
                                            zzgjVar6 = zzgjVar12;
                                        } else {
                                            obj3 = obj;
                                            i5 = i3;
                                            i10 = i62;
                                            i11 = i63;
                                            zzgjVar2 = zzgjVar8;
                                            i8 = i25;
                                            i4 = i26;
                                            i7 = i24;
                                            i45 = i19;
                                            iZzl = iZzi2;
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        unsafe = unsafe6;
                                        i28 = i2;
                                        i23 = iZzj;
                                        i29 = i62;
                                        i30 = i63;
                                        i31 = i51 == true ? 1 : 0;
                                        zzgjVar5 = zzgjVar8;
                                        i32 = 3;
                                        if (i49 != 2) {
                                            i26 = 1;
                                            if (i49 == 1) {
                                                iZzf = i23 + 8;
                                                zzjt zzjtVar3 = (zzjt) zzjbVar;
                                                zzjtVar3.zzg(zzgk.zzp(bArr2, i23));
                                                while (iZzf < i28) {
                                                    int iZzi7 = zzgk.zzi(bArr2, iZzf, zzgjVar5);
                                                    if (i31 != zzgjVar5.zza) {
                                                        i25 = i32;
                                                        zzgjVar8 = zzgjVar5;
                                                        i24 = i31;
                                                        i63 = i30;
                                                        i62 = i29;
                                                        iZzi2 = iZzf;
                                                        i27 = i28;
                                                        zzkhVar = this;
                                                        if (iZzi2 != i23) {
                                                            obj3 = obj;
                                                            i3 = i3;
                                                            i42 = i63;
                                                            i2 = i27;
                                                            i39 = i25;
                                                            i44 = i24;
                                                            i41 = -1;
                                                            i45 = i19;
                                                            unsafe3 = unsafe;
                                                            iZzm = iZzi2;
                                                            i40 = i26;
                                                            zzgj zzgjVar13 = zzgjVar8;
                                                            iZzs = i62;
                                                            zzgjVar6 = zzgjVar13;
                                                        } else {
                                                            obj3 = obj;
                                                            i5 = i3;
                                                            i10 = i62;
                                                            i11 = i63;
                                                            zzgjVar2 = zzgjVar8;
                                                            i8 = i25;
                                                            i4 = i26;
                                                            i7 = i24;
                                                            i45 = i19;
                                                            iZzl = iZzi2;
                                                        }
                                                    } else {
                                                        zzjtVar3.zzg(zzgk.zzp(bArr2, iZzi7));
                                                        iZzf = iZzi7 + 8;
                                                    }
                                                    break;
                                                }
                                                i25 = i32;
                                                zzgjVar8 = zzgjVar5;
                                                i24 = i31;
                                                i63 = i30;
                                                i62 = i29;
                                                iZzi2 = iZzf;
                                                i27 = i28;
                                                zzkhVar = this;
                                                if (iZzi2 != i23) {
                                                    obj3 = obj;
                                                    i3 = i3;
                                                    i42 = i63;
                                                    i2 = i27;
                                                    i39 = i25;
                                                    i44 = i24;
                                                    i41 = -1;
                                                    i45 = i19;
                                                    unsafe3 = unsafe;
                                                    iZzm = iZzi2;
                                                    i40 = i26;
                                                    zzgj zzgjVar14 = zzgjVar8;
                                                    iZzs = i62;
                                                    zzgjVar6 = zzgjVar14;
                                                } else {
                                                    obj3 = obj;
                                                    i5 = i3;
                                                    i10 = i62;
                                                    i11 = i63;
                                                    zzgjVar2 = zzgjVar8;
                                                    i8 = i25;
                                                    i4 = i26;
                                                    i7 = i24;
                                                    i45 = i19;
                                                    iZzl = iZzi2;
                                                }
                                            }
                                            i25 = i32;
                                            i27 = i28;
                                            zzgjVar8 = zzgjVar5;
                                            i24 = i31;
                                            i63 = i30;
                                            i62 = i29;
                                            iZzi2 = i23;
                                            zzkhVar = this;
                                            if (iZzi2 != i23) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i42 = i63;
                                                i2 = i27;
                                                i39 = i25;
                                                i44 = i24;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzm = iZzi2;
                                                i40 = i26;
                                                zzgj zzgjVar15 = zzgjVar8;
                                                iZzs = i62;
                                                zzgjVar6 = zzgjVar15;
                                            } else {
                                                obj3 = obj;
                                                i5 = i3;
                                                i10 = i62;
                                                i11 = i63;
                                                zzgjVar2 = zzgjVar8;
                                                i8 = i25;
                                                i4 = i26;
                                                i7 = i24;
                                                i45 = i19;
                                                iZzl = iZzi2;
                                            }
                                            break;
                                        } else {
                                            zzjt zzjtVar4 = (zzjt) zzjbVar;
                                            iZzi3 = zzgk.zzi(bArr2, i23, zzgjVar5);
                                            int i67 = zzgjVar5.zza + iZzi3;
                                            while (iZzi3 < i67) {
                                                zzjtVar4.zzg(zzgk.zzp(bArr2, iZzi3));
                                                iZzi3 += 8;
                                            }
                                            if (iZzi3 != i67) {
                                                throw zzje.zzj();
                                            }
                                            i25 = i32;
                                            zzgjVar8 = zzgjVar5;
                                            i24 = i31;
                                            i63 = i30;
                                            i62 = i29;
                                            iZzi2 = iZzi3;
                                            i26 = 1;
                                            i27 = i28;
                                            zzkhVar = this;
                                            if (iZzi2 != i23) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i42 = i63;
                                                i2 = i27;
                                                i39 = i25;
                                                i44 = i24;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzm = iZzi2;
                                                i40 = i26;
                                                zzgj zzgjVar16 = zzgjVar8;
                                                iZzs = i62;
                                                zzgjVar6 = zzgjVar16;
                                            } else {
                                                obj3 = obj;
                                                i5 = i3;
                                                i10 = i62;
                                                i11 = i63;
                                                zzgjVar2 = zzgjVar8;
                                                i8 = i25;
                                                i4 = i26;
                                                i7 = i24;
                                                i45 = i19;
                                                iZzl = iZzi2;
                                            }
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        unsafe = unsafe6;
                                        i28 = i2;
                                        i23 = iZzj;
                                        i29 = i62;
                                        i30 = i63;
                                        i31 = i51 == true ? 1 : 0;
                                        zzgjVar5 = zzgjVar8;
                                        i32 = 3;
                                        if (i49 != 2) {
                                            if (i49 == 5) {
                                                iZzi3 = i23 + 4;
                                                zziu zziuVar = (zziu) zzjbVar;
                                                zziuVar.zzg(zzgk.zzb(bArr2, i23));
                                                while (iZzi3 < i28) {
                                                    int iZzi8 = zzgk.zzi(bArr2, iZzi3, zzgjVar5);
                                                    if (i31 == zzgjVar5.zza) {
                                                        zziuVar.zzg(zzgk.zzb(bArr2, iZzi8));
                                                        iZzi3 = iZzi8 + 4;
                                                    }
                                                }
                                            }
                                            i25 = i32;
                                            i27 = i28;
                                            zzgjVar8 = zzgjVar5;
                                            i24 = i31;
                                            i63 = i30;
                                            i62 = i29;
                                            i26 = 1;
                                            iZzi2 = i23;
                                            zzkhVar = this;
                                            if (iZzi2 != i23) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i42 = i63;
                                                i2 = i27;
                                                i39 = i25;
                                                i44 = i24;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzm = iZzi2;
                                                i40 = i26;
                                                zzgj zzgjVar17 = zzgjVar8;
                                                iZzs = i62;
                                                zzgjVar6 = zzgjVar17;
                                            } else {
                                                obj3 = obj;
                                                i5 = i3;
                                                i10 = i62;
                                                i11 = i63;
                                                zzgjVar2 = zzgjVar8;
                                                i8 = i25;
                                                i4 = i26;
                                                i7 = i24;
                                                i45 = i19;
                                                iZzl = iZzi2;
                                            }
                                        } else {
                                            zziu zziuVar2 = (zziu) zzjbVar;
                                            iZzi3 = zzgk.zzi(bArr2, i23, zzgjVar5);
                                            int i68 = zzgjVar5.zza + iZzi3;
                                            while (iZzi3 < i68) {
                                                zziuVar2.zzg(zzgk.zzb(bArr2, iZzi3));
                                                iZzi3 += 4;
                                            }
                                            if (iZzi3 != i68) {
                                                throw zzje.zzj();
                                            }
                                        }
                                        i25 = i32;
                                        zzgjVar8 = zzgjVar5;
                                        i24 = i31;
                                        i63 = i30;
                                        i62 = i29;
                                        iZzi2 = iZzi3;
                                        i26 = 1;
                                        i27 = i28;
                                        zzkhVar = this;
                                        if (iZzi2 != i23) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i42 = i63;
                                            i2 = i27;
                                            i39 = i25;
                                            i44 = i24;
                                            i41 = -1;
                                            i45 = i19;
                                            unsafe3 = unsafe;
                                            iZzm = iZzi2;
                                            i40 = i26;
                                            zzgj zzgjVar18 = zzgjVar8;
                                            iZzs = i62;
                                            zzgjVar6 = zzgjVar18;
                                        } else {
                                            obj3 = obj;
                                            i5 = i3;
                                            i10 = i62;
                                            i11 = i63;
                                            zzgjVar2 = zzgjVar8;
                                            i8 = i25;
                                            i4 = i26;
                                            i7 = i24;
                                            i45 = i19;
                                            iZzl = iZzi2;
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        unsafe = unsafe6;
                                        i28 = i2;
                                        i23 = iZzj;
                                        i29 = i62;
                                        i30 = i63;
                                        i31 = i51 == true ? 1 : 0;
                                        zzgjVar5 = zzgjVar8;
                                        i32 = 3;
                                        if (i49 != 2) {
                                            if (i49 == 0) {
                                                zzgl zzglVar = (zzgl) zzjbVar;
                                                iZzi3 = zzgk.zzl(bArr2, i23, zzgjVar5);
                                                zzglVar.zze(zzgjVar5.zzb != 0);
                                                while (iZzi3 < i28) {
                                                    int iZzi9 = zzgk.zzi(bArr2, iZzi3, zzgjVar5);
                                                    if (i31 == zzgjVar5.zza) {
                                                        iZzi3 = zzgk.zzl(bArr2, iZzi9, zzgjVar5);
                                                        zzglVar.zze(zzgjVar5.zzb != 0);
                                                    }
                                                }
                                            }
                                            i25 = i32;
                                            i27 = i28;
                                            zzgjVar8 = zzgjVar5;
                                            i24 = i31;
                                            i63 = i30;
                                            i62 = i29;
                                            i26 = 1;
                                            iZzi2 = i23;
                                            zzkhVar = this;
                                            if (iZzi2 != i23) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i42 = i63;
                                                i2 = i27;
                                                i39 = i25;
                                                i44 = i24;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzm = iZzi2;
                                                i40 = i26;
                                                zzgj zzgjVar19 = zzgjVar8;
                                                iZzs = i62;
                                                zzgjVar6 = zzgjVar19;
                                            } else {
                                                obj3 = obj;
                                                i5 = i3;
                                                i10 = i62;
                                                i11 = i63;
                                                zzgjVar2 = zzgjVar8;
                                                i8 = i25;
                                                i4 = i26;
                                                i7 = i24;
                                                i45 = i19;
                                                iZzl = iZzi2;
                                            }
                                        } else {
                                            zzgl zzglVar2 = (zzgl) zzjbVar;
                                            iZzi3 = zzgk.zzi(bArr2, i23, zzgjVar5);
                                            int i69 = zzgjVar5.zza + iZzi3;
                                            while (iZzi3 < i69) {
                                                iZzi3 = zzgk.zzl(bArr2, iZzi3, zzgjVar5);
                                                zzglVar2.zze(zzgjVar5.zzb != 0);
                                            }
                                            if (iZzi3 != i69) {
                                                throw zzje.zzj();
                                            }
                                        }
                                        i25 = i32;
                                        zzgjVar8 = zzgjVar5;
                                        i24 = i31;
                                        i63 = i30;
                                        i62 = i29;
                                        iZzi2 = iZzi3;
                                        i26 = 1;
                                        i27 = i28;
                                        zzkhVar = this;
                                        if (iZzi2 != i23) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i42 = i63;
                                            i2 = i27;
                                            i39 = i25;
                                            i44 = i24;
                                            i41 = -1;
                                            i45 = i19;
                                            unsafe3 = unsafe;
                                            iZzm = iZzi2;
                                            i40 = i26;
                                            zzgj zzgjVar110 = zzgjVar8;
                                            iZzs = i62;
                                            zzgjVar6 = zzgjVar110;
                                        } else {
                                            obj3 = obj;
                                            i5 = i3;
                                            i10 = i62;
                                            i11 = i63;
                                            zzgjVar2 = zzgjVar8;
                                            i8 = i25;
                                            i4 = i26;
                                            i7 = i24;
                                            i45 = i19;
                                            iZzl = iZzi2;
                                        }
                                        break;
                                    case 26:
                                        unsafe = unsafe6;
                                        i28 = i2;
                                        i23 = iZzj;
                                        i29 = i62;
                                        i30 = i63;
                                        i31 = i51 == true ? 1 : 0;
                                        zzgjVar5 = zzgjVar8;
                                        i32 = 3;
                                        if (i49 == 2) {
                                            if ((j2 & 536870912) == 0) {
                                                iZzi3 = zzgk.zzi(bArr2, i23, zzgjVar5);
                                                int i70 = zzgjVar5.zza;
                                                if (i70 < 0) {
                                                    throw zzje.zzf();
                                                }
                                                if (i70 == 0) {
                                                    objArr = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                                                    zzjbVar.add(objArr);
                                                } else {
                                                    objArr = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                                                    zzjbVar.add(new String(bArr2, iZzi3, i70, zzjc.zzb));
                                                    iZzi3 += i70;
                                                }
                                                while (iZzi3 < i28) {
                                                    int iZzi10 = zzgk.zzi(bArr2, iZzi3, zzgjVar5);
                                                    if (i31 == zzgjVar5.zza) {
                                                        iZzi3 = zzgk.zzi(bArr2, iZzi10, zzgjVar5);
                                                        int i71 = zzgjVar5.zza;
                                                        if (i71 < 0) {
                                                            throw zzje.zzf();
                                                        }
                                                        if (i71 == 0) {
                                                            zzjbVar.add(objArr);
                                                        } else {
                                                            zzjbVar.add(new String(bArr2, iZzi3, i71, zzjc.zzb));
                                                            iZzi3 += i71;
                                                        }
                                                    }
                                                }
                                            } else {
                                                iZzi3 = zzgk.zzi(bArr2, i23, zzgjVar5);
                                                int i72 = zzgjVar5.zza;
                                                if (i72 < 0) {
                                                    throw zzje.zzf();
                                                }
                                                if (i72 == 0) {
                                                    zzjbVar.add(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                                                } else {
                                                    int i73 = iZzi3 + i72;
                                                    if (!zzma.zzf(bArr2, iZzi3, i73)) {
                                                        throw zzje.zzd();
                                                    }
                                                    zzjbVar.add(new String(bArr2, iZzi3, i72, zzjc.zzb));
                                                    iZzi3 = i73;
                                                }
                                                while (iZzi3 < i28) {
                                                    int iZzi11 = zzgk.zzi(bArr2, iZzi3, zzgjVar5);
                                                    if (i31 == zzgjVar5.zza) {
                                                        iZzi3 = zzgk.zzi(bArr2, iZzi11, zzgjVar5);
                                                        int i74 = zzgjVar5.zza;
                                                        if (i74 < 0) {
                                                            throw zzje.zzf();
                                                        }
                                                        if (i74 == 0) {
                                                            zzjbVar.add(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                                                        } else {
                                                            int i75 = iZzi3 + i74;
                                                            if (!zzma.zzf(bArr2, iZzi3, i75)) {
                                                                throw zzje.zzd();
                                                            }
                                                            zzjbVar.add(new String(bArr2, iZzi3, i74, zzjc.zzb));
                                                            iZzi3 = i75;
                                                        }
                                                    }
                                                }
                                            }
                                            i25 = i32;
                                            zzgjVar8 = zzgjVar5;
                                            i24 = i31;
                                            i63 = i30;
                                            i62 = i29;
                                            iZzi2 = iZzi3;
                                            i26 = 1;
                                            i27 = i28;
                                            zzkhVar = this;
                                            if (iZzi2 != i23) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i42 = i63;
                                                i2 = i27;
                                                i39 = i25;
                                                i44 = i24;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzm = iZzi2;
                                                i40 = i26;
                                                zzgj zzgjVar111 = zzgjVar8;
                                                iZzs = i62;
                                                zzgjVar6 = zzgjVar111;
                                            } else {
                                                obj3 = obj;
                                                i5 = i3;
                                                i10 = i62;
                                                i11 = i63;
                                                zzgjVar2 = zzgjVar8;
                                                i8 = i25;
                                                i4 = i26;
                                                i7 = i24;
                                                i45 = i19;
                                                iZzl = iZzi2;
                                            }
                                        }
                                        i25 = i32;
                                        i27 = i28;
                                        zzgjVar8 = zzgjVar5;
                                        i24 = i31;
                                        i63 = i30;
                                        i62 = i29;
                                        i26 = 1;
                                        iZzi2 = i23;
                                        zzkhVar = this;
                                        if (iZzi2 != i23) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i42 = i63;
                                            i2 = i27;
                                            i39 = i25;
                                            i44 = i24;
                                            i41 = -1;
                                            i45 = i19;
                                            unsafe3 = unsafe;
                                            iZzm = iZzi2;
                                            i40 = i26;
                                            zzgj zzgjVar112 = zzgjVar8;
                                            iZzs = i62;
                                            zzgjVar6 = zzgjVar112;
                                        } else {
                                            obj3 = obj;
                                            i5 = i3;
                                            i10 = i62;
                                            i11 = i63;
                                            zzgjVar2 = zzgjVar8;
                                            i8 = i25;
                                            i4 = i26;
                                            i7 = i24;
                                            i45 = i19;
                                            iZzl = iZzi2;
                                        }
                                        break;
                                    case 27:
                                        unsafe = unsafe6;
                                        i33 = i2;
                                        i23 = iZzj;
                                        c = 2;
                                        if (i49 == 2) {
                                            zzkr zzkrVarZzx = zzkhVar.zzx(i62);
                                            i29 = i62;
                                            i30 = i63;
                                            i31 = i51 == true ? 1 : 0;
                                            zzgjVar5 = zzgjVar8;
                                            i28 = i33;
                                            i32 = 3;
                                            iZzi3 = zzgk.zze(zzkrVarZzx, i51 == true ? 1 : 0, bArr, i23, i2, zzjbVar, zzgjVar);
                                            i25 = i32;
                                            zzgjVar8 = zzgjVar5;
                                            i24 = i31;
                                            i63 = i30;
                                            i62 = i29;
                                            iZzi2 = iZzi3;
                                            i26 = 1;
                                            i27 = i28;
                                            zzkhVar = this;
                                            if (iZzi2 != i23) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i42 = i63;
                                                i2 = i27;
                                                i39 = i25;
                                                i44 = i24;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzm = iZzi2;
                                                i40 = i26;
                                                zzgj zzgjVar113 = zzgjVar8;
                                                iZzs = i62;
                                                zzgjVar6 = zzgjVar113;
                                            } else {
                                                obj3 = obj;
                                                i5 = i3;
                                                i10 = i62;
                                                i11 = i63;
                                                zzgjVar2 = zzgjVar8;
                                                i8 = i25;
                                                i4 = i26;
                                                i7 = i24;
                                                i45 = i19;
                                                iZzl = iZzi2;
                                            }
                                        }
                                        i27 = i33;
                                        i26 = 1;
                                        i24 = i51 == true ? 1 : 0;
                                        i25 = 3;
                                        iZzi2 = i23;
                                        zzkhVar = this;
                                        if (iZzi2 != i23) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i42 = i63;
                                            i2 = i27;
                                            i39 = i25;
                                            i44 = i24;
                                            i41 = -1;
                                            i45 = i19;
                                            unsafe3 = unsafe;
                                            iZzm = iZzi2;
                                            i40 = i26;
                                            zzgj zzgjVar114 = zzgjVar8;
                                            iZzs = i62;
                                            zzgjVar6 = zzgjVar114;
                                        } else {
                                            obj3 = obj;
                                            i5 = i3;
                                            i10 = i62;
                                            i11 = i63;
                                            zzgjVar2 = zzgjVar8;
                                            i8 = i25;
                                            i4 = i26;
                                            i7 = i24;
                                            i45 = i19;
                                            iZzl = iZzi2;
                                        }
                                        break;
                                    case 28:
                                        unsafe = unsafe6;
                                        i33 = i2;
                                        i23 = iZzj;
                                        c = 2;
                                        if (i49 == 2) {
                                            iZzi2 = zzgk.zzi(bArr2, i23, zzgjVar8);
                                            int i76 = zzgjVar8.zza;
                                            if (i76 < 0) {
                                                throw zzje.zzf();
                                            }
                                            if (i76 > bArr2.length - iZzi2) {
                                                throw zzje.zzj();
                                            }
                                            if (i76 == 0) {
                                                zzjbVar.add(zzgw.zzb);
                                            } else {
                                                zzjbVar.add(zzgw.zzm(bArr2, iZzi2, i76));
                                                iZzi2 += i76;
                                            }
                                            while (iZzi2 < i33) {
                                                int iZzi12 = zzgk.zzi(bArr2, iZzi2, zzgjVar8);
                                                if (i51 != zzgjVar8.zza) {
                                                    i63 = i63;
                                                    zzgjVar8 = zzgjVar8;
                                                    i27 = i33;
                                                    i26 = 1;
                                                    i24 = i51 == true ? 1 : 0;
                                                    i25 = 3;
                                                    zzkhVar = this;
                                                    if (iZzi2 != i23) {
                                                        obj3 = obj;
                                                        i3 = i3;
                                                        i42 = i63;
                                                        i2 = i27;
                                                        i39 = i25;
                                                        i44 = i24;
                                                        i41 = -1;
                                                        i45 = i19;
                                                        unsafe3 = unsafe;
                                                        iZzm = iZzi2;
                                                        i40 = i26;
                                                        zzgj zzgjVar115 = zzgjVar8;
                                                        iZzs = i62;
                                                        zzgjVar6 = zzgjVar115;
                                                    } else {
                                                        obj3 = obj;
                                                        i5 = i3;
                                                        i10 = i62;
                                                        i11 = i63;
                                                        zzgjVar2 = zzgjVar8;
                                                        i8 = i25;
                                                        i4 = i26;
                                                        i7 = i24;
                                                        i45 = i19;
                                                        iZzl = iZzi2;
                                                    }
                                                    break;
                                                } else {
                                                    iZzi2 = zzgk.zzi(bArr2, iZzi12, zzgjVar8);
                                                    int i77 = zzgjVar8.zza;
                                                    if (i77 < 0) {
                                                        throw zzje.zzf();
                                                    }
                                                    if (i77 > bArr2.length - iZzi2) {
                                                        throw zzje.zzj();
                                                    }
                                                    if (i77 == 0) {
                                                        zzjbVar.add(zzgw.zzb);
                                                    } else {
                                                        zzjbVar.add(zzgw.zzm(bArr2, iZzi2, i77));
                                                        iZzi2 += i77;
                                                    }
                                                }
                                            }
                                            i63 = i63;
                                            zzgjVar8 = zzgjVar8;
                                            i27 = i33;
                                            i26 = 1;
                                            i24 = i51 == true ? 1 : 0;
                                            i25 = 3;
                                            zzkhVar = this;
                                            if (iZzi2 != i23) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i42 = i63;
                                                i2 = i27;
                                                i39 = i25;
                                                i44 = i24;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzm = iZzi2;
                                                i40 = i26;
                                                zzgj zzgjVar116 = zzgjVar8;
                                                iZzs = i62;
                                                zzgjVar6 = zzgjVar116;
                                            } else {
                                                obj3 = obj;
                                                i5 = i3;
                                                i10 = i62;
                                                i11 = i63;
                                                zzgjVar2 = zzgjVar8;
                                                i8 = i25;
                                                i4 = i26;
                                                i7 = i24;
                                                i45 = i19;
                                                iZzl = iZzi2;
                                            }
                                        }
                                        i27 = i33;
                                        i26 = 1;
                                        i24 = i51 == true ? 1 : 0;
                                        i25 = 3;
                                        iZzi2 = i23;
                                        zzkhVar = this;
                                        if (iZzi2 != i23) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i42 = i63;
                                            i2 = i27;
                                            i39 = i25;
                                            i44 = i24;
                                            i41 = -1;
                                            i45 = i19;
                                            unsafe3 = unsafe;
                                            iZzm = iZzi2;
                                            i40 = i26;
                                            zzgj zzgjVar117 = zzgjVar8;
                                            iZzs = i62;
                                            zzgjVar6 = zzgjVar117;
                                        } else {
                                            obj3 = obj;
                                            i5 = i3;
                                            i10 = i62;
                                            i11 = i63;
                                            zzgjVar2 = zzgjVar8;
                                            i8 = i25;
                                            i4 = i26;
                                            i7 = i24;
                                            i45 = i19;
                                            iZzl = iZzi2;
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        unsafe = unsafe6;
                                        i33 = i2;
                                        i23 = iZzj;
                                        if (i49 != 2) {
                                            if (i49 == 0) {
                                                iZzk = zzgk.zzk(i51 == true ? 1 : 0, bArr, i23, i2, zzjbVar, zzgjVar);
                                            }
                                            i27 = i33;
                                            i26 = 1;
                                            i24 = i51 == true ? 1 : 0;
                                            i25 = 3;
                                            iZzi2 = i23;
                                            zzkhVar = this;
                                            if (iZzi2 != i23) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i42 = i63;
                                                i2 = i27;
                                                i39 = i25;
                                                i44 = i24;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzm = iZzi2;
                                                i40 = i26;
                                                zzgj zzgjVar118 = zzgjVar8;
                                                iZzs = i62;
                                                zzgjVar6 = zzgjVar118;
                                            } else {
                                                obj3 = obj;
                                                i5 = i3;
                                                i10 = i62;
                                                i11 = i63;
                                                zzgjVar2 = zzgjVar8;
                                                i8 = i25;
                                                i4 = i26;
                                                i7 = i24;
                                                i45 = i19;
                                                iZzl = iZzi2;
                                            }
                                        } else {
                                            iZzk = zzgk.zzf(bArr2, i23, zzjbVar, zzgjVar8);
                                        }
                                        int i78 = iZzk;
                                        zzkt.zzo(obj, i63, zzjbVar, zzkhVar.zzw(i62), null, zzkhVar.zzn);
                                        iZzi2 = i78;
                                        i63 = i63;
                                        zzgjVar8 = zzgjVar8;
                                        i27 = i33;
                                        i26 = 1;
                                        i24 = i51 == true ? 1 : 0;
                                        i25 = 3;
                                        zzkhVar = this;
                                        if (iZzi2 != i23) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i42 = i63;
                                            i2 = i27;
                                            i39 = i25;
                                            i44 = i24;
                                            i41 = -1;
                                            i45 = i19;
                                            unsafe3 = unsafe;
                                            iZzm = iZzi2;
                                            i40 = i26;
                                            zzgj zzgjVar119 = zzgjVar8;
                                            iZzs = i62;
                                            zzgjVar6 = zzgjVar119;
                                        } else {
                                            obj3 = obj;
                                            i5 = i3;
                                            i10 = i62;
                                            i11 = i63;
                                            zzgjVar2 = zzgjVar8;
                                            i8 = i25;
                                            i4 = i26;
                                            i7 = i24;
                                            i45 = i19;
                                            iZzl = iZzi2;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        unsafe = unsafe6;
                                        i33 = i2;
                                        i23 = iZzj;
                                        if (i49 != 2) {
                                            if (i49 == 0) {
                                                zziu zziuVar3 = (zziu) zzjbVar;
                                                iZzi2 = zzgk.zzi(bArr2, i23, zzgjVar8);
                                                zziuVar3.zzg(zzhc.zzF(zzgjVar8.zza));
                                                while (iZzi2 < i33) {
                                                    int iZzi13 = zzgk.zzi(bArr2, iZzi2, zzgjVar8);
                                                    if (i51 == zzgjVar8.zza) {
                                                        iZzi2 = zzgk.zzi(bArr2, iZzi13, zzgjVar8);
                                                        zziuVar3.zzg(zzhc.zzF(zzgjVar8.zza));
                                                    }
                                                }
                                            }
                                            i27 = i33;
                                            i26 = 1;
                                            i24 = i51 == true ? 1 : 0;
                                            i25 = 3;
                                            iZzi2 = i23;
                                            zzkhVar = this;
                                            if (iZzi2 != i23) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i42 = i63;
                                                i2 = i27;
                                                i39 = i25;
                                                i44 = i24;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzm = iZzi2;
                                                i40 = i26;
                                                zzgj zzgjVar1110 = zzgjVar8;
                                                iZzs = i62;
                                                zzgjVar6 = zzgjVar1110;
                                            } else {
                                                obj3 = obj;
                                                i5 = i3;
                                                i10 = i62;
                                                i11 = i63;
                                                zzgjVar2 = zzgjVar8;
                                                i8 = i25;
                                                i4 = i26;
                                                i7 = i24;
                                                i45 = i19;
                                                iZzl = iZzi2;
                                            }
                                        } else {
                                            zziu zziuVar4 = (zziu) zzjbVar;
                                            iZzi2 = zzgk.zzi(bArr2, i23, zzgjVar8);
                                            int i79 = zzgjVar8.zza + iZzi2;
                                            while (iZzi2 < i79) {
                                                iZzi2 = zzgk.zzi(bArr2, iZzi2, zzgjVar8);
                                                zziuVar4.zzg(zzhc.zzF(zzgjVar8.zza));
                                            }
                                            if (iZzi2 != i79) {
                                                throw zzje.zzj();
                                            }
                                        }
                                        i63 = i63;
                                        zzgjVar8 = zzgjVar8;
                                        i27 = i33;
                                        i26 = 1;
                                        i24 = i51 == true ? 1 : 0;
                                        i25 = 3;
                                        zzkhVar = this;
                                        if (iZzi2 != i23) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i42 = i63;
                                            i2 = i27;
                                            i39 = i25;
                                            i44 = i24;
                                            i41 = -1;
                                            i45 = i19;
                                            unsafe3 = unsafe;
                                            iZzm = iZzi2;
                                            i40 = i26;
                                            zzgj zzgjVar1111 = zzgjVar8;
                                            iZzs = i62;
                                            zzgjVar6 = zzgjVar1111;
                                        } else {
                                            obj3 = obj;
                                            i5 = i3;
                                            i10 = i62;
                                            i11 = i63;
                                            zzgjVar2 = zzgjVar8;
                                            i8 = i25;
                                            i4 = i26;
                                            i7 = i24;
                                            i45 = i19;
                                            iZzl = iZzi2;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        unsafe = unsafe6;
                                        i33 = i2;
                                        i23 = iZzj;
                                        if (i49 != 2) {
                                            if (i49 == 0) {
                                                zzjt zzjtVar5 = (zzjt) zzjbVar;
                                                iZzi2 = zzgk.zzl(bArr2, i23, zzgjVar8);
                                                zzjtVar5.zzg(zzhc.zzG(zzgjVar8.zzb));
                                                while (iZzi2 < i33) {
                                                    int iZzi14 = zzgk.zzi(bArr2, iZzi2, zzgjVar8);
                                                    if (i51 == zzgjVar8.zza) {
                                                        iZzi2 = zzgk.zzl(bArr2, iZzi14, zzgjVar8);
                                                        zzjtVar5.zzg(zzhc.zzG(zzgjVar8.zzb));
                                                    }
                                                }
                                            }
                                            i27 = i33;
                                            i26 = 1;
                                            i24 = i51 == true ? 1 : 0;
                                            i25 = 3;
                                            iZzi2 = i23;
                                            zzkhVar = this;
                                            if (iZzi2 != i23) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i42 = i63;
                                                i2 = i27;
                                                i39 = i25;
                                                i44 = i24;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzm = iZzi2;
                                                i40 = i26;
                                                zzgj zzgjVar1112 = zzgjVar8;
                                                iZzs = i62;
                                                zzgjVar6 = zzgjVar1112;
                                            } else {
                                                obj3 = obj;
                                                i5 = i3;
                                                i10 = i62;
                                                i11 = i63;
                                                zzgjVar2 = zzgjVar8;
                                                i8 = i25;
                                                i4 = i26;
                                                i7 = i24;
                                                i45 = i19;
                                                iZzl = iZzi2;
                                            }
                                        } else {
                                            zzjt zzjtVar6 = (zzjt) zzjbVar;
                                            iZzi2 = zzgk.zzi(bArr2, i23, zzgjVar8);
                                            int i80 = zzgjVar8.zza + iZzi2;
                                            while (iZzi2 < i80) {
                                                iZzi2 = zzgk.zzl(bArr2, iZzi2, zzgjVar8);
                                                zzjtVar6.zzg(zzhc.zzG(zzgjVar8.zzb));
                                            }
                                            if (iZzi2 != i80) {
                                                throw zzje.zzj();
                                            }
                                        }
                                        i63 = i63;
                                        zzgjVar8 = zzgjVar8;
                                        i27 = i33;
                                        i26 = 1;
                                        i24 = i51 == true ? 1 : 0;
                                        i25 = 3;
                                        zzkhVar = this;
                                        if (iZzi2 != i23) {
                                            obj3 = obj;
                                            i3 = i3;
                                            i42 = i63;
                                            i2 = i27;
                                            i39 = i25;
                                            i44 = i24;
                                            i41 = -1;
                                            i45 = i19;
                                            unsafe3 = unsafe;
                                            iZzm = iZzi2;
                                            i40 = i26;
                                            zzgj zzgjVar1113 = zzgjVar8;
                                            iZzs = i62;
                                            zzgjVar6 = zzgjVar1113;
                                        } else {
                                            obj3 = obj;
                                            i5 = i3;
                                            i10 = i62;
                                            i11 = i63;
                                            zzgjVar2 = zzgjVar8;
                                            i8 = i25;
                                            i4 = i26;
                                            i7 = i24;
                                            i45 = i19;
                                            iZzl = iZzi2;
                                        }
                                        break;
                                    default:
                                        if (i49 == 3) {
                                            int i81 = ((i51 == true ? 1 : 0) & (-8)) | 4;
                                            zzkr zzkrVarZzx2 = zzkhVar.zzx(i62);
                                            i23 = iZzj;
                                            unsafe = unsafe6;
                                            iZzi2 = zzgk.zzc(zzkrVarZzx2, bArr, iZzj, i2, i81, zzgjVar);
                                            zzjbVar.add(zzgjVar8.zzc);
                                            for (int i82 = i2; iZzi2 < i82; i82 = i82) {
                                                int iZzi15 = zzgk.zzi(bArr2, iZzi2, zzgjVar8);
                                                if (i51 != zzgjVar8.zza) {
                                                    i33 = i82;
                                                    i63 = i63;
                                                    zzgjVar8 = zzgjVar8;
                                                    i27 = i33;
                                                    i26 = 1;
                                                    i24 = i51 == true ? 1 : 0;
                                                    i25 = 3;
                                                    zzkhVar = this;
                                                    if (iZzi2 != i23) {
                                                        obj3 = obj;
                                                        i3 = i3;
                                                        i42 = i63;
                                                        i2 = i27;
                                                        i39 = i25;
                                                        i44 = i24;
                                                        i41 = -1;
                                                        i45 = i19;
                                                        unsafe3 = unsafe;
                                                        iZzm = iZzi2;
                                                        i40 = i26;
                                                        zzgj zzgjVar1114 = zzgjVar8;
                                                        iZzs = i62;
                                                        zzgjVar6 = zzgjVar1114;
                                                    } else {
                                                        obj3 = obj;
                                                        i5 = i3;
                                                        i10 = i62;
                                                        i11 = i63;
                                                        zzgjVar2 = zzgjVar8;
                                                        i8 = i25;
                                                        i4 = i26;
                                                        i7 = i24;
                                                        i45 = i19;
                                                        iZzl = iZzi2;
                                                    }
                                                } else {
                                                    iZzi2 = zzgk.zzc(zzkrVarZzx2, bArr, iZzi15, i2, i81, zzgjVar);
                                                    zzjbVar.add(zzgjVar8.zzc);
                                                }
                                                break;
                                            }
                                            i33 = i82;
                                            i63 = i63;
                                            zzgjVar8 = zzgjVar8;
                                            i27 = i33;
                                            i26 = 1;
                                            i24 = i51 == true ? 1 : 0;
                                            i25 = 3;
                                            zzkhVar = this;
                                            if (iZzi2 != i23) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i42 = i63;
                                                i2 = i27;
                                                i39 = i25;
                                                i44 = i24;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzm = iZzi2;
                                                i40 = i26;
                                                zzgj zzgjVar1115 = zzgjVar8;
                                                iZzs = i62;
                                                zzgjVar6 = zzgjVar1115;
                                            } else {
                                                obj3 = obj;
                                                i5 = i3;
                                                i10 = i62;
                                                i11 = i63;
                                                zzgjVar2 = zzgjVar8;
                                                i8 = i25;
                                                i4 = i26;
                                                i7 = i24;
                                                i45 = i19;
                                                iZzl = iZzi2;
                                            }
                                        } else {
                                            unsafe = unsafe6;
                                            i23 = iZzj;
                                            i62 = i62;
                                            i63 = i63;
                                            zzgjVar8 = zzgjVar8;
                                            i26 = 1;
                                            i27 = i2;
                                            i24 = i51 == true ? 1 : 0;
                                            i25 = 3;
                                            iZzi2 = i23;
                                            zzkhVar = this;
                                            if (iZzi2 != i23) {
                                                obj3 = obj;
                                                i3 = i3;
                                                i42 = i63;
                                                i2 = i27;
                                                i39 = i25;
                                                i44 = i24;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzm = iZzi2;
                                                i40 = i26;
                                                zzgj zzgjVar1116 = zzgjVar8;
                                                iZzs = i62;
                                                zzgjVar6 = zzgjVar1116;
                                            } else {
                                                obj3 = obj;
                                                i5 = i3;
                                                i10 = i62;
                                                i11 = i63;
                                                zzgjVar2 = zzgjVar8;
                                                i8 = i25;
                                                i4 = i26;
                                                i7 = i24;
                                                i45 = i19;
                                                iZzl = iZzi2;
                                            }
                                        }
                                        break;
                                }
                            } else {
                                unsafe = unsafe6;
                                int i83 = iZzj;
                                i20 = i62;
                                i11 = i63;
                                i21 = i51 == true ? 1 : 0;
                                i22 = 3;
                                zzgjVar4 = zzgjVar8;
                                if (iZzt != 50) {
                                    zzkhVar = this;
                                    obj3 = obj;
                                    Unsafe unsafe8 = zzb;
                                    long j3 = iArr[i20 + 2] & 1048575;
                                    switch (iZzt) {
                                        case 51:
                                            i20 = i20;
                                            i11 = i11;
                                            i34 = i83;
                                            i35 = i21 == true ? 1 : 0;
                                            i4 = 1;
                                            i8 = 3;
                                            zzgjVar2 = zzgjVar4;
                                            if (i49 == 1) {
                                                iZzl2 = i34 + 8;
                                                unsafe8.putObject(obj3, j, Double.valueOf(Double.longBitsToDouble(zzgk.zzp(bArr2, i34))));
                                                unsafe8.putInt(obj3, j3, i11);
                                                iZzm = iZzl2;
                                            } else {
                                                iZzm = i34;
                                            }
                                            if (iZzm != i34) {
                                                i2 = i2;
                                                i3 = i3;
                                                i42 = i11;
                                                zzgjVar6 = zzgjVar2;
                                                i40 = i4;
                                                i44 = i35;
                                                i39 = i8;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzs = i20;
                                            } else {
                                                i5 = i3;
                                                iZzl = iZzm;
                                                i7 = i35;
                                                i45 = i19;
                                                i10 = i20;
                                            }
                                            break;
                                        case 52:
                                            i20 = i20;
                                            i11 = i11;
                                            i34 = i83;
                                            i35 = i21 == true ? 1 : 0;
                                            i4 = 1;
                                            i8 = 3;
                                            zzgjVar2 = zzgjVar4;
                                            if (i49 == 5) {
                                                iZzl2 = i34 + 4;
                                                unsafe8.putObject(obj3, j, Float.valueOf(Float.intBitsToFloat(zzgk.zzb(bArr2, i34))));
                                                unsafe8.putInt(obj3, j3, i11);
                                                iZzm = iZzl2;
                                            } else {
                                                iZzm = i34;
                                            }
                                            if (iZzm != i34) {
                                                i2 = i2;
                                                i3 = i3;
                                                i42 = i11;
                                                zzgjVar6 = zzgjVar2;
                                                i40 = i4;
                                                i44 = i35;
                                                i39 = i8;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzs = i20;
                                            } else {
                                                i5 = i3;
                                                iZzl = iZzm;
                                                i7 = i35;
                                                i45 = i19;
                                                i10 = i20;
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            i20 = i20;
                                            i11 = i11;
                                            i34 = i83;
                                            i36 = i21 == true ? 1 : 0;
                                            i4 = 1;
                                            i8 = 3;
                                            zzgjVar2 = zzgjVar4;
                                            if (i49 == 0) {
                                                iZzl2 = zzgk.zzl(bArr2, i34, zzgjVar2);
                                                i35 = i36 == true ? 1 : 0;
                                                unsafe8.putObject(obj3, j, Long.valueOf(zzgjVar2.zzb));
                                                unsafe8.putInt(obj3, j3, i11);
                                                iZzm = iZzl2;
                                                if (iZzm != i34) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i42 = i11;
                                                    zzgjVar6 = zzgjVar2;
                                                    i40 = i4;
                                                    i44 = i35;
                                                    i39 = i8;
                                                    i41 = -1;
                                                    i45 = i19;
                                                    unsafe3 = unsafe;
                                                    iZzs = i20;
                                                } else {
                                                    i5 = i3;
                                                    iZzl = iZzm;
                                                    i7 = i35;
                                                    i45 = i19;
                                                    i10 = i20;
                                                }
                                            }
                                            i35 = i36;
                                            iZzm = i34;
                                            if (iZzm != i34) {
                                                i2 = i2;
                                                i3 = i3;
                                                i42 = i11;
                                                zzgjVar6 = zzgjVar2;
                                                i40 = i4;
                                                i44 = i35;
                                                i39 = i8;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzs = i20;
                                            } else {
                                                i5 = i3;
                                                iZzl = iZzm;
                                                i7 = i35;
                                                i45 = i19;
                                                i10 = i20;
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            i20 = i20;
                                            i11 = i11;
                                            i34 = i83;
                                            i36 = i21 == true ? 1 : 0;
                                            i4 = 1;
                                            i8 = 3;
                                            zzgjVar2 = zzgjVar4;
                                            if (i49 == 0) {
                                                iZzl2 = zzgk.zzi(bArr2, i34, zzgjVar2);
                                                unsafe8.putObject(obj3, j, Integer.valueOf(zzgjVar2.zza));
                                                unsafe8.putInt(obj3, j3, i11);
                                                i35 = i36;
                                                iZzm = iZzl2;
                                                if (iZzm != i34) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i42 = i11;
                                                    zzgjVar6 = zzgjVar2;
                                                    i40 = i4;
                                                    i44 = i35;
                                                    i39 = i8;
                                                    i41 = -1;
                                                    i45 = i19;
                                                    unsafe3 = unsafe;
                                                    iZzs = i20;
                                                } else {
                                                    i5 = i3;
                                                    iZzl = iZzm;
                                                    i7 = i35;
                                                    i45 = i19;
                                                    i10 = i20;
                                                }
                                            }
                                            i35 = i36;
                                            iZzm = i34;
                                            if (iZzm != i34) {
                                                i2 = i2;
                                                i3 = i3;
                                                i42 = i11;
                                                zzgjVar6 = zzgjVar2;
                                                i40 = i4;
                                                i44 = i35;
                                                i39 = i8;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzs = i20;
                                            } else {
                                                i5 = i3;
                                                iZzl = iZzm;
                                                i7 = i35;
                                                i45 = i19;
                                                i10 = i20;
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            i20 = i20;
                                            i11 = i11;
                                            i34 = i83;
                                            i36 = i21 == true ? 1 : 0;
                                            i4 = 1;
                                            i8 = 3;
                                            zzgjVar2 = zzgjVar4;
                                            if (i49 == 1) {
                                                iZzl2 = i34 + 8;
                                                unsafe8.putObject(obj3, j, Long.valueOf(zzgk.zzp(bArr2, i34)));
                                                unsafe8.putInt(obj3, j3, i11);
                                                i35 = i36;
                                                iZzm = iZzl2;
                                                if (iZzm != i34) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i42 = i11;
                                                    zzgjVar6 = zzgjVar2;
                                                    i40 = i4;
                                                    i44 = i35;
                                                    i39 = i8;
                                                    i41 = -1;
                                                    i45 = i19;
                                                    unsafe3 = unsafe;
                                                    iZzs = i20;
                                                } else {
                                                    i5 = i3;
                                                    iZzl = iZzm;
                                                    i7 = i35;
                                                    i45 = i19;
                                                    i10 = i20;
                                                }
                                            }
                                            i35 = i36;
                                            iZzm = i34;
                                            if (iZzm != i34) {
                                                i2 = i2;
                                                i3 = i3;
                                                i42 = i11;
                                                zzgjVar6 = zzgjVar2;
                                                i40 = i4;
                                                i44 = i35;
                                                i39 = i8;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzs = i20;
                                            } else {
                                                i5 = i3;
                                                iZzl = iZzm;
                                                i7 = i35;
                                                i45 = i19;
                                                i10 = i20;
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            i20 = i20;
                                            i11 = i11;
                                            i34 = i83;
                                            i37 = i21 == true ? 1 : 0;
                                            i8 = 3;
                                            zzgjVar2 = zzgjVar4;
                                            if (i49 == 5) {
                                                iZzl2 = i34 + 4;
                                                unsafe8.putObject(obj3, j, Integer.valueOf(zzgk.zzb(bArr2, i34)));
                                                unsafe8.putInt(obj3, j3, i11);
                                                i35 = i37;
                                                i4 = 1;
                                                iZzm = iZzl2;
                                                if (iZzm != i34) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i42 = i11;
                                                    zzgjVar6 = zzgjVar2;
                                                    i40 = i4;
                                                    i44 = i35;
                                                    i39 = i8;
                                                    i41 = -1;
                                                    i45 = i19;
                                                    unsafe3 = unsafe;
                                                    iZzs = i20;
                                                } else {
                                                    i5 = i3;
                                                    iZzl = iZzm;
                                                    i7 = i35;
                                                    i45 = i19;
                                                    i10 = i20;
                                                }
                                            }
                                            i35 = i37;
                                            i4 = 1;
                                            iZzm = i34;
                                            if (iZzm != i34) {
                                                i2 = i2;
                                                i3 = i3;
                                                i42 = i11;
                                                zzgjVar6 = zzgjVar2;
                                                i40 = i4;
                                                i44 = i35;
                                                i39 = i8;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzs = i20;
                                            } else {
                                                i5 = i3;
                                                iZzl = iZzm;
                                                i7 = i35;
                                                i45 = i19;
                                                i10 = i20;
                                            }
                                            break;
                                        case 58:
                                            i20 = i20;
                                            i11 = i11;
                                            i34 = i83;
                                            i37 = i21 == true ? 1 : 0;
                                            i8 = 3;
                                            zzgjVar2 = zzgjVar4;
                                            if (i49 == 0) {
                                                iZzl2 = zzgk.zzl(bArr2, i34, zzgjVar2);
                                                unsafe8.putObject(obj3, j, Boolean.valueOf(zzgjVar2.zzb != 0));
                                                unsafe8.putInt(obj3, j3, i11);
                                                i35 = i37;
                                                i4 = 1;
                                                iZzm = iZzl2;
                                                if (iZzm != i34) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i42 = i11;
                                                    zzgjVar6 = zzgjVar2;
                                                    i40 = i4;
                                                    i44 = i35;
                                                    i39 = i8;
                                                    i41 = -1;
                                                    i45 = i19;
                                                    unsafe3 = unsafe;
                                                    iZzs = i20;
                                                } else {
                                                    i5 = i3;
                                                    iZzl = iZzm;
                                                    i7 = i35;
                                                    i45 = i19;
                                                    i10 = i20;
                                                }
                                            }
                                            i35 = i37;
                                            i4 = 1;
                                            iZzm = i34;
                                            if (iZzm != i34) {
                                                i2 = i2;
                                                i3 = i3;
                                                i42 = i11;
                                                zzgjVar6 = zzgjVar2;
                                                i40 = i4;
                                                i44 = i35;
                                                i39 = i8;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzs = i20;
                                            } else {
                                                i5 = i3;
                                                iZzl = iZzm;
                                                i7 = i35;
                                                i45 = i19;
                                                i10 = i20;
                                            }
                                            break;
                                        case 59:
                                            i20 = i20;
                                            i11 = i11;
                                            i34 = i83;
                                            i37 = i21 == true ? 1 : 0;
                                            i8 = 3;
                                            zzgjVar2 = zzgjVar4;
                                            if (i49 == 2) {
                                                int iZzi16 = zzgk.zzi(bArr2, i34, zzgjVar2);
                                                int i84 = zzgjVar2.zza;
                                                if (i84 == 0) {
                                                    unsafe8.putObject(obj3, j, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                                                } else {
                                                    int i85 = iZzi16 + i84;
                                                    if ((i50 & 536870912) != 0 && !zzma.zzf(bArr2, iZzi16, i85)) {
                                                        throw zzje.zzd();
                                                    }
                                                    unsafe8.putObject(obj3, j, new String(bArr2, iZzi16, i84, zzjc.zzb));
                                                    iZzi16 = i85;
                                                }
                                                unsafe8.putInt(obj3, j3, i11);
                                                i35 = i37 == true ? 1 : 0;
                                                iZzm = iZzi16;
                                                i4 = 1;
                                                if (iZzm != i34) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i42 = i11;
                                                    zzgjVar6 = zzgjVar2;
                                                    i40 = i4;
                                                    i44 = i35;
                                                    i39 = i8;
                                                    i41 = -1;
                                                    i45 = i19;
                                                    unsafe3 = unsafe;
                                                    iZzs = i20;
                                                } else {
                                                    i5 = i3;
                                                    iZzl = iZzm;
                                                    i7 = i35;
                                                    i45 = i19;
                                                    i10 = i20;
                                                }
                                            }
                                            i35 = i37;
                                            i4 = 1;
                                            iZzm = i34;
                                            if (iZzm != i34) {
                                                i2 = i2;
                                                i3 = i3;
                                                i42 = i11;
                                                zzgjVar6 = zzgjVar2;
                                                i40 = i4;
                                                i44 = i35;
                                                i39 = i8;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzs = i20;
                                            } else {
                                                i5 = i3;
                                                iZzl = iZzm;
                                                i7 = i35;
                                                i45 = i19;
                                                i10 = i20;
                                            }
                                            break;
                                        case 60:
                                            i34 = i83;
                                            i38 = i21 == true ? 1 : 0;
                                            i8 = 3;
                                            if (i49 == 2) {
                                                Object objZzB = zzkhVar.zzB(obj3, i11, i20);
                                                int iZzn2 = zzgk.zzn(objZzB, zzkhVar.zzx(i20), bArr, i34, i2, zzgjVar);
                                                zzkhVar.zzK(obj3, i11, i20, objZzB);
                                                zzgjVar2 = zzgjVar4;
                                                i20 = i20;
                                                i11 = i11;
                                                i35 = i38 == true ? 1 : 0;
                                                iZzm = iZzn2;
                                                i34 = i34;
                                                i4 = 1;
                                                if (iZzm != i34) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i42 = i11;
                                                    zzgjVar6 = zzgjVar2;
                                                    i40 = i4;
                                                    i44 = i35;
                                                    i39 = i8;
                                                    i41 = -1;
                                                    i45 = i19;
                                                    unsafe3 = unsafe;
                                                    iZzs = i20;
                                                } else {
                                                    i5 = i3;
                                                    iZzl = iZzm;
                                                    i7 = i35;
                                                    i45 = i19;
                                                    i10 = i20;
                                                }
                                            } else {
                                                i35 = i38;
                                                i4 = 1;
                                                zzgjVar2 = zzgjVar4;
                                                iZzm = i34;
                                                if (iZzm != i34) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i42 = i11;
                                                    zzgjVar6 = zzgjVar2;
                                                    i40 = i4;
                                                    i44 = i35;
                                                    i39 = i8;
                                                    i41 = -1;
                                                    i45 = i19;
                                                    unsafe3 = unsafe;
                                                    iZzs = i20;
                                                } else {
                                                    i5 = i3;
                                                    iZzl = iZzm;
                                                    i7 = i35;
                                                    i45 = i19;
                                                    i10 = i20;
                                                }
                                            }
                                            break;
                                        case 61:
                                            i34 = i83;
                                            i38 = i21 == true ? 1 : 0;
                                            i8 = 3;
                                            if (i49 == 2) {
                                                iZza = zzgk.zza(bArr2, i34, zzgjVar4);
                                                unsafe8.putObject(obj3, j, zzgjVar4.zzc);
                                                unsafe8.putInt(obj3, j3, i11);
                                                i35 = i38;
                                                iZzm = iZza;
                                                i4 = 1;
                                                zzgjVar2 = zzgjVar4;
                                                if (iZzm != i34) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i42 = i11;
                                                    zzgjVar6 = zzgjVar2;
                                                    i40 = i4;
                                                    i44 = i35;
                                                    i39 = i8;
                                                    i41 = -1;
                                                    i45 = i19;
                                                    unsafe3 = unsafe;
                                                    iZzs = i20;
                                                } else {
                                                    i5 = i3;
                                                    iZzl = iZzm;
                                                    i7 = i35;
                                                    i45 = i19;
                                                    i10 = i20;
                                                }
                                            }
                                            i35 = i38;
                                            i4 = 1;
                                            zzgjVar2 = zzgjVar4;
                                            iZzm = i34;
                                            if (iZzm != i34) {
                                                i2 = i2;
                                                i3 = i3;
                                                i42 = i11;
                                                zzgjVar6 = zzgjVar2;
                                                i40 = i4;
                                                i44 = i35;
                                                i39 = i8;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzs = i20;
                                            } else {
                                                i5 = i3;
                                                iZzl = iZzm;
                                                i7 = i35;
                                                i45 = i19;
                                                i10 = i20;
                                            }
                                            break;
                                        case 63:
                                            i34 = i83;
                                            i38 = i21 == true ? 1 : 0;
                                            i8 = 3;
                                            if (i49 == 0) {
                                                iZza = zzgk.zzi(bArr2, i34, zzgjVar4);
                                                int i86 = zzgjVar4.zza;
                                                zzix zzixVarZzw2 = zzkhVar.zzw(i20);
                                                if (zzixVarZzw2 == null || zzixVarZzw2.zza(i86)) {
                                                    unsafe8.putObject(obj3, j, Integer.valueOf(i86));
                                                    unsafe8.putInt(obj3, j3, i11);
                                                } else {
                                                    zzd(obj).zzj(i38 == true ? 1 : 0, Long.valueOf(i86));
                                                }
                                                i35 = i38;
                                                iZzm = iZza;
                                                i4 = 1;
                                                zzgjVar2 = zzgjVar4;
                                                if (iZzm != i34) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i42 = i11;
                                                    zzgjVar6 = zzgjVar2;
                                                    i40 = i4;
                                                    i44 = i35;
                                                    i39 = i8;
                                                    i41 = -1;
                                                    i45 = i19;
                                                    unsafe3 = unsafe;
                                                    iZzs = i20;
                                                } else {
                                                    i5 = i3;
                                                    iZzl = iZzm;
                                                    i7 = i35;
                                                    i45 = i19;
                                                    i10 = i20;
                                                }
                                            }
                                            i35 = i38;
                                            i4 = 1;
                                            zzgjVar2 = zzgjVar4;
                                            iZzm = i34;
                                            if (iZzm != i34) {
                                                i2 = i2;
                                                i3 = i3;
                                                i42 = i11;
                                                zzgjVar6 = zzgjVar2;
                                                i40 = i4;
                                                i44 = i35;
                                                i39 = i8;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzs = i20;
                                            } else {
                                                i5 = i3;
                                                iZzl = iZzm;
                                                i7 = i35;
                                                i45 = i19;
                                                i10 = i20;
                                            }
                                            break;
                                        case 66:
                                            i34 = i83;
                                            i38 = i21 == true ? 1 : 0;
                                            i8 = 3;
                                            if (i49 == 0) {
                                                iZza = zzgk.zzi(bArr2, i34, zzgjVar4);
                                                unsafe8.putObject(obj3, j, Integer.valueOf(zzhc.zzF(zzgjVar4.zza)));
                                                unsafe8.putInt(obj3, j3, i11);
                                                i35 = i38;
                                                iZzm = iZza;
                                                i4 = 1;
                                                zzgjVar2 = zzgjVar4;
                                                if (iZzm != i34) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i42 = i11;
                                                    zzgjVar6 = zzgjVar2;
                                                    i40 = i4;
                                                    i44 = i35;
                                                    i39 = i8;
                                                    i41 = -1;
                                                    i45 = i19;
                                                    unsafe3 = unsafe;
                                                    iZzs = i20;
                                                } else {
                                                    i5 = i3;
                                                    iZzl = iZzm;
                                                    i7 = i35;
                                                    i45 = i19;
                                                    i10 = i20;
                                                }
                                            }
                                            i35 = i38;
                                            i4 = 1;
                                            zzgjVar2 = zzgjVar4;
                                            iZzm = i34;
                                            if (iZzm != i34) {
                                                i2 = i2;
                                                i3 = i3;
                                                i42 = i11;
                                                zzgjVar6 = zzgjVar2;
                                                i40 = i4;
                                                i44 = i35;
                                                i39 = i8;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzs = i20;
                                            } else {
                                                i5 = i3;
                                                iZzl = iZzm;
                                                i7 = i35;
                                                i45 = i19;
                                                i10 = i20;
                                            }
                                            break;
                                        case 67:
                                            i34 = i83;
                                            i38 = i21 == true ? 1 : 0;
                                            i8 = 3;
                                            if (i49 == 0) {
                                                iZza = zzgk.zzl(bArr2, i34, zzgjVar4);
                                                unsafe8.putObject(obj3, j, Long.valueOf(zzhc.zzG(zzgjVar4.zzb)));
                                                unsafe8.putInt(obj3, j3, i11);
                                                i35 = i38;
                                                iZzm = iZza;
                                                i4 = 1;
                                                zzgjVar2 = zzgjVar4;
                                                if (iZzm != i34) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i42 = i11;
                                                    zzgjVar6 = zzgjVar2;
                                                    i40 = i4;
                                                    i44 = i35;
                                                    i39 = i8;
                                                    i41 = -1;
                                                    i45 = i19;
                                                    unsafe3 = unsafe;
                                                    iZzs = i20;
                                                } else {
                                                    i5 = i3;
                                                    iZzl = iZzm;
                                                    i7 = i35;
                                                    i45 = i19;
                                                    i10 = i20;
                                                }
                                            }
                                            i35 = i38;
                                            i4 = 1;
                                            zzgjVar2 = zzgjVar4;
                                            iZzm = i34;
                                            if (iZzm != i34) {
                                                i2 = i2;
                                                i3 = i3;
                                                i42 = i11;
                                                zzgjVar6 = zzgjVar2;
                                                i40 = i4;
                                                i44 = i35;
                                                i39 = i8;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzs = i20;
                                            } else {
                                                i5 = i3;
                                                iZzl = iZzm;
                                                i7 = i35;
                                                i45 = i19;
                                                i10 = i20;
                                            }
                                            break;
                                        case 68:
                                            if (i49 == 3) {
                                                int i87 = ((i21 == true ? 1 : 0) & (-8)) | 4;
                                                Object objZzB2 = zzkhVar.zzB(obj3, i11, i20);
                                                i8 = 3;
                                                i34 = i83;
                                                iZzm = zzgk.zzm(objZzB2, zzkhVar.zzx(i20), bArr, i83, i2, i87, zzgjVar);
                                                zzkhVar.zzK(obj3, i11, i20, objZzB2);
                                                i35 = i21 == true ? 1 : 0;
                                                i4 = 1;
                                                zzgjVar2 = zzgjVar4;
                                                if (iZzm != i34) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i42 = i11;
                                                    zzgjVar6 = zzgjVar2;
                                                    i40 = i4;
                                                    i44 = i35;
                                                    i39 = i8;
                                                    i41 = -1;
                                                    i45 = i19;
                                                    unsafe3 = unsafe;
                                                    iZzs = i20;
                                                } else {
                                                    i5 = i3;
                                                    iZzl = iZzm;
                                                    i7 = i35;
                                                    i45 = i19;
                                                    i10 = i20;
                                                }
                                            } else {
                                                i8 = 3;
                                                i34 = i83;
                                                i35 = i21 == true ? 1 : 0;
                                                i4 = 1;
                                                zzgjVar2 = zzgjVar4;
                                                iZzm = i34;
                                                if (iZzm != i34) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i42 = i11;
                                                    zzgjVar6 = zzgjVar2;
                                                    i40 = i4;
                                                    i44 = i35;
                                                    i39 = i8;
                                                    i41 = -1;
                                                    i45 = i19;
                                                    unsafe3 = unsafe;
                                                    iZzs = i20;
                                                } else {
                                                    i5 = i3;
                                                    iZzl = iZzm;
                                                    i7 = i35;
                                                    i45 = i19;
                                                    i10 = i20;
                                                }
                                            }
                                            break;
                                        default:
                                            i20 = i20;
                                            i11 = i11;
                                            i34 = i83;
                                            i35 = i21 == true ? 1 : 0;
                                            i4 = 1;
                                            i8 = 3;
                                            zzgjVar2 = zzgjVar4;
                                            iZzm = i34;
                                            if (iZzm != i34) {
                                                i2 = i2;
                                                i3 = i3;
                                                i42 = i11;
                                                zzgjVar6 = zzgjVar2;
                                                i40 = i4;
                                                i44 = i35;
                                                i39 = i8;
                                                i41 = -1;
                                                i45 = i19;
                                                unsafe3 = unsafe;
                                                iZzs = i20;
                                            } else {
                                                i5 = i3;
                                                iZzl = iZzm;
                                                i7 = i35;
                                                i45 = i19;
                                                i10 = i20;
                                            }
                                            break;
                                    }
                                } else {
                                    if (i49 == 2) {
                                        Unsafe unsafe9 = zzb;
                                        Object objZzz = zzz(i20);
                                        Object object = unsafe9.getObject(obj, j);
                                        if (zzjz.zza(object)) {
                                            zzjy zzjyVarZzb = zzjy.zza().zzb();
                                            zzjz.zzb(zzjyVarZzb, object);
                                            unsafe9.putObject(obj, j, zzjyVarZzb);
                                        }
                                        throw null;
                                    }
                                    iZzl = i83;
                                    zzkhVar = this;
                                    obj3 = obj;
                                }
                            }
                        } else if (i49 == 2) {
                            zzjb zzjbVarZzd2 = (zzjb) unsafe3.getObject(obj3, j);
                            if (!zzjbVarZzd2.zzc()) {
                                int size2 = zzjbVarZzd2.size();
                                zzjbVarZzd2 = zzjbVarZzd2.zzd(size2 != 0 ? size2 + size2 : 10);
                                unsafe3.putObject(obj3, j, zzjbVarZzd2);
                            }
                            iZzm = zzgk.zze(zzkhVar.zzx(iZzs), i51 == true ? 1 : 0, bArr, iZzj, i2, zzjbVarZzd2, zzgjVar);
                            iZzs = iZzs;
                            unsafe3 = unsafe3;
                            i44 = i51 == true ? 1 : 0;
                            i42 = i47;
                            i41 = -1;
                            i45 = i45;
                            i40 = 1;
                            i2 = i2;
                            i3 = i3;
                            zzgjVar6 = zzgjVar7;
                            i39 = 3;
                        } else {
                            i19 = i45;
                            unsafe = unsafe3;
                            zzgjVar4 = zzgjVar7;
                            i20 = iZzs;
                            i21 = i51 == true ? 1 : 0;
                            i22 = 3;
                            iZzl = iZzj;
                            i11 = i47;
                        }
                        i5 = i3;
                        i10 = i20;
                        i11 = i11;
                        i8 = i22;
                        i45 = i19;
                        i7 = i21;
                        i4 = 1;
                        zzgjVar2 = zzgjVar4;
                    }
                }
                if (i7 != i5 || i5 == 0) {
                    if (zzkhVar.zzh && (zzieVar = zzgjVar2.zzd) != zzie.zza) {
                        zzir zzirVarZza = zzieVar.zza(zzkhVar.zzg, i11);
                        if (zzirVarZza != null) {
                            zzgj zzgjVar20 = zzgjVar2;
                            zzip zzipVar = (zzip) obj3;
                            zzipVar.zzi();
                            zzij zzijVar = zzipVar.zzb;
                            zzmb zzmbVar = zzirVarZza.zzb.zzb;
                            if (zzmbVar == zzmb.zzn) {
                                zzgk.zzi(bArr2, iZzl, zzgjVar20);
                                throw null;
                            }
                            switch (zzmbVar.ordinal()) {
                                case 0:
                                    i12 = iZzl + 8;
                                    objValueOf = Double.valueOf(Double.longBitsToDouble(zzgk.zzp(bArr2, iZzl)));
                                    iZzl = i12;
                                    obj2 = objValueOf;
                                    zzijVar.zzi(zzirVarZza.zzb, obj2);
                                    iZzh = iZzl;
                                    break;
                                case 1:
                                    i12 = iZzl + 4;
                                    objValueOf = Float.valueOf(Float.intBitsToFloat(zzgk.zzb(bArr2, iZzl)));
                                    iZzl = i12;
                                    obj2 = objValueOf;
                                    zzijVar.zzi(zzirVarZza.zzb, obj2);
                                    iZzh = iZzl;
                                    break;
                                case 2:
                                case 3:
                                    iZzl = zzgk.zzl(bArr2, iZzl, zzgjVar20);
                                    objValueOf = Long.valueOf(zzgjVar20.zzb);
                                    obj2 = objValueOf;
                                    zzijVar.zzi(zzirVarZza.zzb, obj2);
                                    iZzh = iZzl;
                                    break;
                                case 4:
                                case 12:
                                    iZzl = zzgk.zzi(bArr2, iZzl, zzgjVar20);
                                    objValueOf = Integer.valueOf(zzgjVar20.zza);
                                    obj2 = objValueOf;
                                    zzijVar.zzi(zzirVarZza.zzb, obj2);
                                    iZzh = iZzl;
                                    break;
                                case 5:
                                case 15:
                                    i12 = iZzl + 8;
                                    objValueOf = Long.valueOf(zzgk.zzp(bArr2, iZzl));
                                    iZzl = i12;
                                    obj2 = objValueOf;
                                    zzijVar.zzi(zzirVarZza.zzb, obj2);
                                    iZzh = iZzl;
                                    break;
                                case 6:
                                case 14:
                                    i12 = iZzl + 4;
                                    objValueOf = Integer.valueOf(zzgk.zzb(bArr2, iZzl));
                                    iZzl = i12;
                                    obj2 = objValueOf;
                                    zzijVar.zzi(zzirVarZza.zzb, obj2);
                                    iZzh = iZzl;
                                    break;
                                case 7:
                                    iZzl = zzgk.zzl(bArr2, iZzl, zzgjVar20);
                                    objValueOf = Boolean.valueOf(zzgjVar20.zzb != 0 ? i4 : 0);
                                    obj2 = objValueOf;
                                    zzijVar.zzi(zzirVarZza.zzb, obj2);
                                    iZzh = iZzl;
                                    break;
                                case 8:
                                    iZzl = zzgk.zzg(bArr2, iZzl, zzgjVar20);
                                    obj2 = zzgjVar20.zzc;
                                    zzijVar.zzi(zzirVarZza.zzb, obj2);
                                    iZzh = iZzl;
                                    break;
                                case 9:
                                    int i88 = zzkn.zza;
                                    throw null;
                                case 10:
                                    int i89 = zzkn.zza;
                                    throw null;
                                case 11:
                                    iZzl = zzgk.zza(bArr2, iZzl, zzgjVar20);
                                    obj2 = zzgjVar20.zzc;
                                    zzijVar.zzi(zzirVarZza.zzb, obj2);
                                    iZzh = iZzl;
                                    break;
                                case 13:
                                    throw new IllegalStateException("Shouldn't reach here.");
                                case 16:
                                    iZzl = zzgk.zzi(bArr2, iZzl, zzgjVar20);
                                    objValueOf = Integer.valueOf(zzhc.zzF(zzgjVar20.zza));
                                    obj2 = objValueOf;
                                    zzijVar.zzi(zzirVarZza.zzb, obj2);
                                    iZzh = iZzl;
                                    break;
                                case 17:
                                    iZzl = zzgk.zzl(bArr2, iZzl, zzgjVar20);
                                    objValueOf = Long.valueOf(zzhc.zzG(zzgjVar20.zzb));
                                    obj2 = objValueOf;
                                    zzijVar.zzi(zzirVarZza.zzb, obj2);
                                    iZzh = iZzl;
                                    break;
                                default:
                                    obj2 = objValueOf;
                                    zzijVar.zzi(zzirVarZza.zzb, obj2);
                                    iZzh = iZzl;
                                    break;
                            }
                        } else {
                            iZzh = zzgk.zzh((i7 == true ? 1 : 0) == true ? 1 : 0, bArr, iZzl, i2, zzd(obj), zzgjVar);
                        }
                    } else {
                        iZzh = zzgk.zzh((i7 == true ? 1 : 0) == true ? 1 : 0, bArr, iZzl, i2, zzd(obj), zzgjVar);
                    }
                    i2 = i2;
                    zzgjVar6 = zzgjVar;
                    i3 = i5;
                    i44 = i7 == true ? 1 : 0;
                    i39 = i8;
                    i41 = i9;
                    i42 = i11;
                    unsafe3 = unsafe;
                    int i90 = i10;
                    iZzm = iZzh;
                    i40 = i4;
                    iZzs = i90;
                } else {
                    iZzm = iZzl;
                    i6 = i43;
                }
            } else {
                i4 = i40;
                i5 = i3;
                unsafe = unsafe3;
                i6 = i43;
                i7 = i44;
            }
        }
        if (i45 != 1048575) {
            unsafe.putInt(obj3, i45, i6);
        }
        for (int i91 = zzkhVar.zzk; i91 < zzkhVar.zzl; i91 += i4) {
            zzy(obj, zzkhVar.zzj[i91], null, zzkhVar.zzn, obj);
        }
        if (i5 == 0) {
            if (iZzm != i2) {
                throw zzje.zzg();
            }
        } else if (iZzm > i2 || i7 != i5) {
            throw zzje.zzg();
        }
        return iZzm;
    }

    @Override // com.google.android.recaptcha.internal.zzkr
    public final Object zze() {
        return ((zzit) this.zzg).zzs();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080 A[SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.zzkr
    public final void zzf(Object obj) {
        if (zzQ(obj)) {
            if (obj instanceof zzit) {
                zzit zzitVar = (zzit) obj;
                zzitVar.zzE(Reader.READ_DONE);
                zzitVar.zza = 0;
                zzitVar.zzC();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzu = zzu(i);
                int i2 = 1048575 & iZzu;
                int iZzt = zzt(iZzu);
                long j = i2;
                if (iZzt != 9) {
                    if (iZzt != 60 && iZzt != 68) {
                        switch (iZzt) {
                            case 17:
                                if (zzN(obj, i)) {
                                    zzx(i).zzf(zzb.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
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
                                this.zzm.zzb(obj, j);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzjy) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzR(obj, this.zzc[i], i)) {
                        zzx(i).zzf(zzb.getObject(obj, j));
                    }
                } else if (zzN(obj, i)) {
                    zzx(i).zzf(zzb.getObject(obj, j));
                }
            }
            this.zzn.zzm(obj);
            if (this.zzh) {
                this.zzo.zzf(obj);
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzkr
    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzu = zzu(i);
            int i2 = 1048575 & iZzu;
            int[] iArr = this.zzc;
            int iZzt = zzt(iZzu);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzt) {
                case 0:
                    if (zzN(obj2, i)) {
                        zzlv.zzo(obj, j, zzlv.zza(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 1:
                    if (zzN(obj2, i)) {
                        zzlv.zzp(obj, j, zzlv.zzb(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 2:
                    if (zzN(obj2, i)) {
                        zzlv.zzr(obj, j, zzlv.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 3:
                    if (zzN(obj2, i)) {
                        zzlv.zzr(obj, j, zzlv.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 4:
                    if (zzN(obj2, i)) {
                        zzlv.zzq(obj, j, zzlv.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 5:
                    if (zzN(obj2, i)) {
                        zzlv.zzr(obj, j, zzlv.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 6:
                    if (zzN(obj2, i)) {
                        zzlv.zzq(obj, j, zzlv.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 7:
                    if (zzN(obj2, i)) {
                        zzlv.zzm(obj, j, zzlv.zzw(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 8:
                    if (zzN(obj2, i)) {
                        zzlv.zzs(obj, j, zzlv.zzf(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 9:
                    zzE(obj, obj2, i);
                    break;
                case 10:
                    if (zzN(obj2, i)) {
                        zzlv.zzs(obj, j, zzlv.zzf(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 11:
                    if (zzN(obj2, i)) {
                        zzlv.zzq(obj, j, zzlv.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 12:
                    if (zzN(obj2, i)) {
                        zzlv.zzq(obj, j, zzlv.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 13:
                    if (zzN(obj2, i)) {
                        zzlv.zzq(obj, j, zzlv.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 14:
                    if (zzN(obj2, i)) {
                        zzlv.zzr(obj, j, zzlv.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 15:
                    if (zzN(obj2, i)) {
                        zzlv.zzq(obj, j, zzlv.zzc(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 16:
                    if (zzN(obj2, i)) {
                        zzlv.zzr(obj, j, zzlv.zzd(obj2, j));
                        zzH(obj, i);
                    }
                    break;
                case 17:
                    zzE(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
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
                    this.zzm.zzc(obj, obj2, j);
                    break;
                case 50:
                    int i4 = zzkt.zza;
                    zzlv.zzs(obj, j, zzjz.zzb(zzlv.zzf(obj, j), zzlv.zzf(obj2, j)));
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
                    if (zzR(obj2, i3, i)) {
                        zzlv.zzs(obj, j, zzlv.zzf(obj2, j));
                        zzI(obj, i3, i);
                    }
                    break;
                case 60:
                    zzF(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzR(obj2, i3, i)) {
                        zzlv.zzs(obj, j, zzlv.zzf(obj2, j));
                        zzI(obj, i3, i);
                    }
                    break;
                case 68:
                    zzF(obj, obj2, i);
                    break;
            }
        }
        zzkt.zzr(this.zzn, obj, obj2);
        if (this.zzh) {
            zzkt.zzq(this.zzo, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:166:0x0621 A[Catch: all -> 0x00fc, TryCatch #7 {all -> 0x00fc, blocks: (B:57:0x00da, B:164:0x061c, B:166:0x0621, B:167:0x0626, B:108:0x02df, B:110:0x02e8, B:111:0x02f8, B:112:0x0308, B:113:0x0318, B:114:0x0328, B:115:0x0338, B:116:0x0348, B:117:0x0358, B:118:0x0369, B:119:0x037a, B:120:0x038b, B:121:0x039c, B:122:0x03ad, B:123:0x03be, B:124:0x03da, B:125:0x03eb, B:126:0x03fc, B:127:0x0411, B:129:0x041a, B:130:0x042c, B:131:0x043e, B:132:0x044f, B:133:0x0460, B:134:0x0471, B:135:0x0482, B:136:0x0493, B:137:0x04a4, B:138:0x04b5, B:139:0x04c6, B:140:0x04db, B:141:0x04ed, B:142:0x04ff, B:143:0x0511, B:144:0x0523, B:146:0x0530, B:149:0x0537, B:150:0x053d, B:151:0x0548, B:152:0x055a, B:153:0x056c, B:154:0x0581, B:155:0x058c, B:156:0x059e, B:157:0x05b0, B:158:0x05c2, B:159:0x05d4, B:160:0x05e6, B:161:0x05f8, B:162:0x060a), top: B:187:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0632 A[LOOP:2: B:170:0x062e->B:172:0x0632, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:174:0x0646  */
    /* JADX WARN: Code duplicated, block: B:179:0x0651 A[LOOP:3: B:177:0x064d->B:179:0x0651, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:181:0x0665  */
    /* JADX WARN: Code duplicated, block: B:208:0x062c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.zzkr
    public final void zzh(Object obj, zzkq zzkqVar, zzie zzieVar) throws Throwable {
        zzll zzllVar;
        int i;
        Object obj2;
        zzie zzieVar2;
        zzif zzifVar;
        int i2;
        Object obj3 = obj;
        zzie zzieVar3 = zzieVar;
        zzieVar.getClass();
        zzD(obj);
        zzll zzllVar2 = this.zzn;
        zzif zzifVar2 = this.zzo;
        zzij zzijVar = null;
        Object objZzc = null;
        while (true) {
            try {
                int iZzc = zzkqVar.zzc();
                int iZzq = zzq(iZzc);
                if (iZzq >= 0) {
                    obj2 = objZzc;
                    zzllVar = zzllVar2;
                    obj3 = obj3;
                    try {
                        int iZzu = zzu(iZzq);
                        try {
                            switch (zzt(iZzu)) {
                                case 0:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzlv.zzo(obj3, iZzu & 1048575, zzkqVar.zza());
                                    zzH(obj3, iZzq);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 1:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzlv.zzp(obj3, iZzu & 1048575, zzkqVar.zzb());
                                    zzH(obj3, iZzq);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 2:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzlv.zzr(obj3, iZzu & 1048575, zzkqVar.zzl());
                                    zzH(obj3, iZzq);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 3:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzlv.zzr(obj3, iZzu & 1048575, zzkqVar.zzo());
                                    zzH(obj3, iZzq);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 4:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzlv.zzq(obj3, iZzu & 1048575, zzkqVar.zzg());
                                    zzH(obj3, iZzq);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 5:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzlv.zzr(obj3, iZzu & 1048575, zzkqVar.zzk());
                                    zzH(obj3, iZzq);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 6:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzlv.zzq(obj3, iZzu & 1048575, zzkqVar.zzf());
                                    zzH(obj3, iZzq);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 7:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzlv.zzm(obj3, iZzu & 1048575, zzkqVar.zzN());
                                    zzH(obj3, iZzq);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 8:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzG(obj3, iZzu, zzkqVar);
                                    zzH(obj3, iZzq);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 9:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzke zzkeVar = (zzke) zzA(obj3, iZzq);
                                    zzkqVar.zzu(zzkeVar, zzx(iZzq), zzieVar2);
                                    zzJ(obj3, iZzq, zzkeVar);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 10:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzlv.zzs(obj3, iZzu & 1048575, zzkqVar.zzp());
                                    zzH(obj3, iZzq);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 11:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzlv.zzq(obj3, iZzu & 1048575, zzkqVar.zzj());
                                    zzH(obj3, iZzq);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 12:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    int iZze = zzkqVar.zze();
                                    zzix zzixVarZzw = zzw(iZzq);
                                    if (zzixVarZzw == null || zzixVarZzw.zza(iZze)) {
                                        zzlv.zzq(obj3, iZzu & 1048575, iZze);
                                        zzH(obj3, iZzq);
                                    } else {
                                        objZzc = zzkt.zzp(obj3, iZzc, iZze, objZzc, zzllVar);
                                    }
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 13:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzlv.zzq(obj3, iZzu & 1048575, zzkqVar.zzh());
                                    zzH(obj3, iZzq);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 14:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzlv.zzr(obj3, iZzu & 1048575, zzkqVar.zzm());
                                    zzH(obj3, iZzq);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 15:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzlv.zzq(obj3, iZzu & 1048575, zzkqVar.zzi());
                                    zzH(obj3, iZzq);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 16:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzlv.zzr(obj3, iZzu & 1048575, zzkqVar.zzn());
                                    zzH(obj3, iZzq);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 17:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzke zzkeVar2 = (zzke) zzA(obj3, iZzq);
                                    zzkqVar.zzt(zzkeVar2, zzx(iZzq), zzieVar2);
                                    zzJ(obj3, iZzq, zzkeVar2);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 18:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzx(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 19:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzB(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 20:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzE(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 21:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzM(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 22:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzD(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 23:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzA(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 24:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzz(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 25:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzv(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 26:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    if (zzM(iZzu)) {
                                        ((zzhd) zzkqVar).zzK(this.zzm.zza(obj3, iZzu & 1048575), true);
                                    } else {
                                        ((zzhd) zzkqVar).zzK(this.zzm.zza(obj3, iZzu & 1048575), false);
                                    }
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 27:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzF(this.zzm.zza(obj3, iZzu & 1048575), zzx(iZzq), zzieVar2);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 28:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzw(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 29:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzL(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 30:
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    List listZza = this.zzm.zza(obj3, iZzu & 1048575);
                                    zzkqVar.zzy(listZza);
                                    objZzc = zzkt.zzo(obj, iZzc, listZza, zzw(iZzq), obj2, zzllVar);
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 31:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzG(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 32:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzH(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 33:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzI(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 34:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzJ(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 35:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzx(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 36:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzB(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 37:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzE(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 38:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzM(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 39:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzD(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 40:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzA(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 41:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzz(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 42:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzv(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 43:
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzkqVar.zzL(this.zzm.zza(obj3, iZzu & 1048575));
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 44:
                                    List listZza2 = this.zzm.zza(obj3, iZzu & 1048575);
                                    zzkqVar.zzy(listZza2);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    try {
                                        objZzc = zzkt.zzo(obj, iZzc, listZza2, zzw(iZzq), objZzc, zzllVar);
                                    } catch (zzjd unused) {
                                        zzllVar.zzs(zzkqVar);
                                        if (objZzc == null) {
                                            objZzc = zzllVar.zzc(obj3);
                                        }
                                        if (!zzllVar.zzr(objZzc, zzkqVar)) {
                                            for (i2 = this.zzk; i2 < this.zzl; i2++) {
                                                zzy(obj, this.zzj[i2], objZzc, zzllVar, obj);
                                            }
                                            if (objZzc != null) {
                                                zzllVar.zzn(obj3, objZzc);
                                            }
                                        }
                                    }
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 45:
                                    zzkqVar.zzG(this.zzm.zza(obj3, iZzu & 1048575));
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 46:
                                    zzkqVar.zzH(this.zzm.zza(obj3, iZzu & 1048575));
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 47:
                                    zzkqVar.zzI(this.zzm.zza(obj3, iZzu & 1048575));
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 48:
                                    zzkqVar.zzJ(this.zzm.zza(obj3, iZzu & 1048575));
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 49:
                                    zzkqVar.zzC(this.zzm.zza(obj3, iZzu & 1048575), zzx(iZzq), zzieVar3);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 50:
                                    Object objZzz = zzz(iZzq);
                                    long jZzu = zzu(iZzq) & 1048575;
                                    Object objZzf = zzlv.zzf(obj3, jZzu);
                                    if (objZzf == null) {
                                        objZzf = zzjy.zza().zzb();
                                        zzlv.zzs(obj3, jZzu, objZzf);
                                    } else if (zzjz.zza(objZzf)) {
                                        Object objZzb = zzjy.zza().zzb();
                                        zzjz.zzb(objZzb, objZzf);
                                        zzlv.zzs(obj3, jZzu, objZzb);
                                        objZzf = objZzb;
                                    }
                                    throw null;
                                case 51:
                                    zzlv.zzs(obj3, iZzu & 1048575, Double.valueOf(zzkqVar.zza()));
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 52:
                                    zzlv.zzs(obj3, iZzu & 1048575, Float.valueOf(zzkqVar.zzb()));
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 53:
                                    zzlv.zzs(obj3, iZzu & 1048575, Long.valueOf(zzkqVar.zzl()));
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 54:
                                    zzlv.zzs(obj3, iZzu & 1048575, Long.valueOf(zzkqVar.zzo()));
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 55:
                                    zzlv.zzs(obj3, iZzu & 1048575, Integer.valueOf(zzkqVar.zzg()));
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 56:
                                    zzlv.zzs(obj3, iZzu & 1048575, Long.valueOf(zzkqVar.zzk()));
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 57:
                                    zzlv.zzs(obj3, iZzu & 1048575, Integer.valueOf(zzkqVar.zzf()));
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 58:
                                    zzlv.zzs(obj3, iZzu & 1048575, Boolean.valueOf(zzkqVar.zzN()));
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 59:
                                    zzG(obj3, iZzu, zzkqVar);
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 60:
                                    zzke zzkeVar3 = (zzke) zzB(obj3, iZzc, iZzq);
                                    zzkqVar.zzu(zzkeVar3, zzx(iZzq), zzieVar3);
                                    zzK(obj3, iZzc, iZzq, zzkeVar3);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 61:
                                    zzlv.zzs(obj3, iZzu & 1048575, zzkqVar.zzp());
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 62:
                                    zzlv.zzs(obj3, iZzu & 1048575, Integer.valueOf(zzkqVar.zzj()));
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 63:
                                    int iZze2 = zzkqVar.zze();
                                    zzix zzixVarZzw2 = zzw(iZzq);
                                    if (zzixVarZzw2 != null && !zzixVarZzw2.zza(iZze2)) {
                                        objZzc = zzkt.zzp(obj3, iZzc, iZze2, obj2, zzllVar);
                                        zzllVar2 = zzllVar;
                                    }
                                    zzlv.zzs(obj3, iZzu & 1048575, Integer.valueOf(iZze2));
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 64:
                                    zzlv.zzs(obj3, iZzu & 1048575, Integer.valueOf(zzkqVar.zzh()));
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 65:
                                    zzlv.zzs(obj3, iZzu & 1048575, Long.valueOf(zzkqVar.zzm()));
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 66:
                                    zzlv.zzs(obj3, iZzu & 1048575, Integer.valueOf(zzkqVar.zzi()));
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 67:
                                    zzlv.zzs(obj3, iZzu & 1048575, Long.valueOf(zzkqVar.zzn()));
                                    zzI(obj3, iZzc, iZzq);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                case 68:
                                    zzke zzkeVar4 = (zzke) zzB(obj3, iZzc, iZzq);
                                    zzkqVar.zzt(zzkeVar4, zzx(iZzq), zzieVar3);
                                    zzK(obj3, iZzc, iZzq, zzkeVar4);
                                    objZzc = obj2;
                                    zzifVar = zzifVar2;
                                    zzieVar2 = zzieVar3;
                                    zzifVar2 = zzifVar;
                                    zzieVar3 = zzieVar2;
                                    zzllVar2 = zzllVar;
                                    break;
                                default:
                                    objZzc = obj2 == null ? zzllVar.zzc(obj3) : obj2;
                                    try {
                                        try {
                                            if (!zzllVar.zzr(objZzc, zzkqVar)) {
                                                for (int i3 = this.zzk; i3 < this.zzl; i3++) {
                                                    zzy(obj, this.zzj[i3], objZzc, zzllVar, obj);
                                                }
                                            }
                                        } catch (zzjd unused2) {
                                            zzifVar = zzifVar2;
                                            zzieVar2 = zzieVar3;
                                            zzllVar.zzs(zzkqVar);
                                            if (objZzc == null) {
                                                objZzc = zzllVar.zzc(obj3);
                                            }
                                            if (!zzllVar.zzr(objZzc, zzkqVar)) {
                                                while (i2 < this.zzl) {
                                                    zzy(obj, this.zzj[i2], objZzc, zzllVar, obj);
                                                }
                                            }
                                            zzifVar2 = zzifVar;
                                            zzieVar3 = zzieVar2;
                                            zzllVar2 = zzllVar;
                                        }
                                        zzllVar2 = zzllVar;
                                    } catch (Throwable th) {
                                        th = th;
                                    }
                                    break;
                            }
                        } catch (zzjd unused3) {
                            objZzc = obj2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        objZzc = obj2;
                    }
                } else if (iZzc == Integer.MAX_VALUE) {
                    for (int i4 = this.zzk; i4 < this.zzl; i4++) {
                        zzy(obj, this.zzj[i4], objZzc, zzllVar2, obj);
                    }
                    zzllVar = zzllVar2;
                    obj3 = obj3;
                } else {
                    try {
                        Object objZzd = !this.zzh ? null : zzifVar2.zzd(zzieVar3, this.zzg, iZzc);
                        if (objZzd != null) {
                            zzij zzijVarZzc = zzijVar == null ? zzifVar2.zzc(obj3) : zzijVar;
                            obj2 = objZzc;
                            zzll zzllVar3 = zzllVar2;
                            Object obj4 = obj3;
                            try {
                                zzifVar2.zze(obj, zzkqVar, objZzd, zzieVar, zzijVarZzc, obj2, zzllVar3);
                                zzijVar = zzijVarZzc;
                                obj3 = obj4;
                                zzllVar2 = zzllVar3;
                                objZzc = obj2;
                            } catch (Throwable th3) {
                                th = th3;
                                obj3 = obj4;
                                zzllVar = zzllVar3;
                                objZzc = obj2;
                                for (i = this.zzk; i < this.zzl; i++) {
                                    zzy(obj, this.zzj[i], objZzc, zzllVar, obj);
                                }
                                if (objZzc != null) {
                                    zzllVar.zzn(obj3, objZzc);
                                }
                                throw th;
                            }
                        } else {
                            Object obj5 = objZzc;
                            zzll zzllVar4 = zzllVar2;
                            Object obj6 = obj3;
                            zzllVar4.zzs(zzkqVar);
                            objZzc = obj5 == null ? zzllVar4.zzc(obj6) : obj5;
                            try {
                                if (zzllVar4.zzr(objZzc, zzkqVar)) {
                                    obj3 = obj6;
                                    zzllVar2 = zzllVar4;
                                } else {
                                    int i5 = this.zzk;
                                    while (i5 < this.zzl) {
                                        zzll zzllVar5 = zzllVar4;
                                        zzy(obj, this.zzj[i5], objZzc, zzllVar5, obj);
                                        i5++;
                                        obj6 = obj6;
                                        zzllVar4 = zzllVar5;
                                    }
                                    obj3 = obj6;
                                    zzllVar = zzllVar4;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                obj3 = obj6;
                                zzllVar = zzllVar4;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        zzllVar = zzllVar2;
                        obj3 = obj3;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
            while (i < this.zzl) {
                zzy(obj, this.zzj[i], objZzc, zzllVar, obj);
            }
            if (objZzc != null) {
                zzllVar.zzn(obj3, objZzc);
            }
            throw th;
        }
        if (objZzc != null) {
            zzllVar.zzn(obj3, objZzc);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzkr
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zzgj zzgjVar) throws IOException {
        zzc(obj, bArr, i, i2, 0, zzgjVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    @Override // com.google.android.recaptcha.internal.zzkr
    public final void zzj(Object obj, zzmd zzmdVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        if (this.zzh) {
            zzij zzijVarZzb = this.zzo.zzb(obj);
            if (zzijVarZzb.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzf = zzijVarZzb.zzf();
                entry = (Map.Entry) itZzf.next();
                it = itZzf;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = this.zzc;
        Unsafe unsafe = zzb;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        while (i8 < iArr.length) {
            int iZzu = zzu(i8);
            int[] iArr2 = this.zzc;
            int iZzt = zzt(iZzu);
            int i9 = iArr2[i8];
            if (iZzt <= 17) {
                int i10 = iArr2[i8 + 2];
                int i11 = i10 & i5;
                if (i11 != i6) {
                    i7 = i11 == i5 ? 0 : unsafe.getInt(obj, i11);
                    i6 = i11;
                } else {
                    iZzt = iZzt;
                }
                i = i6;
                i2 = i7;
                i3 = 1 << (i10 >>> 20);
            } else {
                iZzt = iZzt;
                i = i6;
                i2 = i7;
                i3 = 0;
            }
            while (entry != null && this.zzo.zza(entry) <= i9) {
                this.zzo.zzi(zzmdVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iZzu & 1048575;
            switch (iZzt) {
                case 0:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzf(i9, zzlv.zza(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 1:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzo(i9, zzlv.zzb(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 2:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzt(i9, unsafe.getLong(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 3:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzK(i9, unsafe.getLong(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 4:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzr(i9, unsafe.getInt(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 5:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzm(i9, unsafe.getLong(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 6:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzk(i9, unsafe.getInt(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 7:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzb(i9, zzlv.zzw(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 8:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzT(i9, unsafe.getObject(obj, j), zzmdVar);
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 9:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzv(i9, unsafe.getObject(obj, j), zzx(i4));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 10:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzd(i9, (zzgw) unsafe.getObject(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 11:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzI(i9, unsafe.getInt(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 12:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzi(i9, unsafe.getInt(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 13:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzx(i9, unsafe.getInt(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 14:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzz(i9, unsafe.getLong(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 15:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzB(i9, unsafe.getInt(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 16:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i4, i, i2, i3)) {
                        zzmdVar.zzD(i9, unsafe.getLong(obj, j));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 17:
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    if (zzO(obj, i8, i, i2, i3)) {
                        zzmdVar.zzq(i9, unsafe.getObject(obj, j), zzx(i4));
                    }
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 18:
                    z = false;
                    zzkt.zzu(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 19:
                    z = false;
                    zzkt.zzy(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 20:
                    z = false;
                    zzkt.zzA(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 21:
                    z = false;
                    zzkt.zzG(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 22:
                    z = false;
                    zzkt.zzz(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 23:
                    z = false;
                    zzkt.zzx(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 24:
                    z = false;
                    zzkt.zzw(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 25:
                    z = false;
                    zzkt.zzt(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, false);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 26:
                    int i12 = this.zzc[i8];
                    List list = (List) unsafe.getObject(obj, j);
                    int i13 = zzkt.zza;
                    if (list != null && !list.isEmpty()) {
                        zzmdVar.zzH(i12, list);
                    }
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 27:
                    int i14 = this.zzc[i8];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzkr zzkrVarZzx = zzx(i8);
                    int i15 = zzkt.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i16 = 0; i16 < list2.size(); i16++) {
                            ((zzhi) zzmdVar).zzv(i14, list2.get(i16), zzkrVarZzx);
                        }
                    }
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 28:
                    int i17 = this.zzc[i8];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i18 = zzkt.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzmdVar.zze(i17, list3);
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 29:
                    z2 = false;
                    zzkt.zzF(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, false);
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 30:
                    z2 = false;
                    zzkt.zzv(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, false);
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 31:
                    z2 = false;
                    zzkt.zzB(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, false);
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 32:
                    z2 = false;
                    zzkt.zzC(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, false);
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 33:
                    z2 = false;
                    zzkt.zzD(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, false);
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 34:
                    z2 = false;
                    zzkt.zzE(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, false);
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 35:
                    z3 = true;
                    zzkt.zzu(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, true);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 36:
                    z3 = true;
                    zzkt.zzy(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, true);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 37:
                    z3 = true;
                    zzkt.zzA(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, true);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 38:
                    z3 = true;
                    zzkt.zzG(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, true);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 39:
                    z3 = true;
                    zzkt.zzz(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, true);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 40:
                    z3 = true;
                    zzkt.zzx(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, true);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 41:
                    z3 = true;
                    zzkt.zzw(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, true);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 42:
                    z3 = true;
                    zzkt.zzt(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, true);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 43:
                    z3 = true;
                    zzkt.zzF(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, true);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 44:
                    z3 = true;
                    zzkt.zzv(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, true);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 45:
                    z3 = true;
                    zzkt.zzB(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, true);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 46:
                    z3 = true;
                    zzkt.zzC(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, true);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 47:
                    z3 = true;
                    zzkt.zzD(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, true);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 48:
                    z3 = true;
                    zzkt.zzE(this.zzc[i8], (List) unsafe.getObject(obj, j), zzmdVar, true);
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 49:
                    int i19 = this.zzc[i8];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzkr zzkrVarZzx2 = zzx(i8);
                    int i20 = zzkt.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            ((zzhi) zzmdVar).zzq(i19, list4.get(i21), zzkrVarZzx2);
                        }
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 51:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzf(i9, zzn(obj, j));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 52:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzo(i9, zzo(obj, j));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 53:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzt(i9, zzv(obj, j));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 54:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzK(i9, zzv(obj, j));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 55:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzr(i9, zzp(obj, j));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 56:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzm(i9, zzv(obj, j));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 57:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzk(i9, zzp(obj, j));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 58:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzb(i9, zzS(obj, j));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 59:
                    if (zzR(obj, i9, i8)) {
                        zzT(i9, unsafe.getObject(obj, j), zzmdVar);
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 60:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzv(i9, unsafe.getObject(obj, j), zzx(i8));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 61:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzd(i9, (zzgw) unsafe.getObject(obj, j));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 62:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzI(i9, zzp(obj, j));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 63:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzi(i9, zzp(obj, j));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 64:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzx(i9, zzp(obj, j));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 65:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzz(i9, zzv(obj, j));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 66:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzB(i9, zzp(obj, j));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 67:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzD(i9, zzv(obj, j));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                case 68:
                    if (zzR(obj, i9, i8)) {
                        zzmdVar.zzq(i9, unsafe.getObject(obj, j), zzx(i8));
                    }
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
                default:
                    i4 = i8;
                    i8 = i4 + 3;
                    i6 = i;
                    i7 = i2;
                    i5 = 1048575;
                    it = it;
                    iArr = iArr;
                    entry = entry;
                    break;
            }
        }
        Iterator it2 = it;
        while (entry != null) {
            this.zzo.zzi(zzmdVar, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        zzll zzllVar = this.zzn;
        zzllVar.zzq(zzllVar.zzd(obj), zzmdVar);
    }

    @Override // com.google.android.recaptcha.internal.zzkr
    public final boolean zzk(Object obj, Object obj2) {
        boolean zZzH;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzu = zzu(i);
            long j = iZzu & 1048575;
            switch (zzt(iZzu)) {
                case 0:
                    if (!zzL(obj, obj2, i) || Double.doubleToLongBits(zzlv.zza(obj, j)) != Double.doubleToLongBits(zzlv.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzL(obj, obj2, i) || Float.floatToIntBits(zzlv.zzb(obj, j)) != Float.floatToIntBits(zzlv.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzL(obj, obj2, i) || zzlv.zzd(obj, j) != zzlv.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzL(obj, obj2, i) || zzlv.zzd(obj, j) != zzlv.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzL(obj, obj2, i) || zzlv.zzc(obj, j) != zzlv.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzL(obj, obj2, i) || zzlv.zzd(obj, j) != zzlv.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzL(obj, obj2, i) || zzlv.zzc(obj, j) != zzlv.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzL(obj, obj2, i) || zzlv.zzw(obj, j) != zzlv.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzL(obj, obj2, i) || !zzkt.zzH(zzlv.zzf(obj, j), zzlv.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzL(obj, obj2, i) || !zzkt.zzH(zzlv.zzf(obj, j), zzlv.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzL(obj, obj2, i) || !zzkt.zzH(zzlv.zzf(obj, j), zzlv.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzL(obj, obj2, i) || zzlv.zzc(obj, j) != zzlv.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzL(obj, obj2, i) || zzlv.zzc(obj, j) != zzlv.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzL(obj, obj2, i) || zzlv.zzc(obj, j) != zzlv.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzL(obj, obj2, i) || zzlv.zzd(obj, j) != zzlv.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzL(obj, obj2, i) || zzlv.zzc(obj, j) != zzlv.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzL(obj, obj2, i) || zzlv.zzd(obj, j) != zzlv.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzL(obj, obj2, i) || !zzkt.zzH(zzlv.zzf(obj, j), zzlv.zzf(obj2, j))) {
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
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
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
                    zZzH = zzkt.zzH(zzlv.zzf(obj, j), zzlv.zzf(obj2, j));
                    break;
                case 50:
                    zZzH = zzkt.zzH(zzlv.zzf(obj, j), zzlv.zzf(obj2, j));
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
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzr = zzr(i) & 1048575;
                    if (zzlv.zzc(obj, jZzr) != zzlv.zzc(obj2, jZzr) || !zzkt.zzH(zzlv.zzf(obj, j), zzlv.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzH) {
                return false;
            }
        }
        if (!this.zzn.zzd(obj).equals(this.zzn.zzd(obj2))) {
            return false;
        }
        if (this.zzh) {
            return this.zzo.zzb(obj).equals(this.zzo.zzb(obj2));
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c0 A[LOOP:1: B:45:0x00af->B:50:0x00c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd A[SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.zzkr
    public final boolean zzl(Object obj) {
        int i;
        int i2;
        List list;
        zzkr zzkrVarZzx;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i5];
            int i8 = iArr2[i7];
            int iZzu = zzu(i7);
            int i9 = this.zzc[i7 + 2];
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
            if ((268435456 & iZzu) != 0 && !zzO(obj, i7, i, i2, i11)) {
                return false;
            }
            int iZzt = zzt(iZzu);
            if (iZzt == 9 || iZzt == 17) {
                if (zzO(obj, i7, i, i2, i11) && !zzP(obj, iZzu, zzx(i7))) {
                    return false;
                }
            } else if (iZzt == 27) {
                list = (List) zzlv.zzf(obj, iZzu & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzkrVarZzx = zzx(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzkrVarZzx.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzt == 60 || iZzt == 68) {
                if (zzR(obj, i8, i7) && !zzP(obj, iZzu, zzx(i7))) {
                    return false;
                }
            } else if (iZzt == 49) {
                list = (List) zzlv.zzf(obj, iZzu & 1048575);
                if (list.isEmpty()) {
                    zzkrVarZzx = zzx(i7);
                    while (i3 < list.size()) {
                        if (!zzkrVarZzx.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzt == 50 && !((zzjy) zzlv.zzf(obj, iZzu & 1048575)).isEmpty()) {
                throw null;
            }
            i5++;
            i6 = i;
            i4 = i2;
        }
        return !this.zzh || this.zzo.zzb(obj).zzk();
    }
}
