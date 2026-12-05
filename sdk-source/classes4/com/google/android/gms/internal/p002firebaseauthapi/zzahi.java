package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.ads.RequestConfiguration;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzahi {
    public static double zza(byte[] bArr, int i) {
        return Double.longBitsToDouble(zzd(bArr, i));
    }

    public static float zzb(byte[] bArr, int i) {
        return Float.intBitsToFloat(zzc(bArr, i));
    }

    public static int zzc(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static int zzd(byte[] bArr, int i, zzahl zzahlVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            zzahlVar.zzb = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        zzahlVar.zzb = j2;
        return i3;
    }

    public static int zza(byte[] bArr, int i, zzahl zzahlVar) throws zzajj {
        int iZzc = zzc(bArr, i, zzahlVar);
        int i2 = zzahlVar.zza;
        if (i2 < 0) {
            throw zzajj.zzf();
        }
        if (i2 > bArr.length - iZzc) {
            throw zzajj.zzi();
        }
        if (i2 == 0) {
            zzahlVar.zzc = zzahm.zza;
            return iZzc;
        }
        zzahlVar.zzc = zzahm.zza(bArr, iZzc, i2);
        return iZzc + i2;
    }

    public static int zzb(byte[] bArr, int i, zzahl zzahlVar) throws zzajj {
        int iZzc = zzc(bArr, i, zzahlVar);
        int i2 = zzahlVar.zza;
        if (i2 < 0) {
            throw zzajj.zzf();
        }
        if (i2 == 0) {
            zzahlVar.zzc = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            return iZzc;
        }
        zzahlVar.zzc = zzaml.zzb(bArr, iZzc, i2);
        return iZzc + i2;
    }

    public static int zzc(byte[] bArr, int i, zzahl zzahlVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zza(b, bArr, i2, zzahlVar);
        }
        zzahlVar.zza = b;
        return i2;
    }

    public static long zzd(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static int zza(zzalc zzalcVar, byte[] bArr, int i, int i2, int i3, zzahl zzahlVar) throws IOException {
        Object objZza = zzalcVar.zza();
        int iZza = zza(objZza, zzalcVar, bArr, i, i2, i3, zzahlVar);
        zzalcVar.zzc(objZza);
        zzahlVar.zzc = objZza;
        return iZza;
    }

    public static int zza(zzalc zzalcVar, byte[] bArr, int i, int i2, zzahl zzahlVar) throws IOException {
        Object objZza = zzalcVar.zza();
        int iZza = zza(objZza, zzalcVar, bArr, i, i2, zzahlVar);
        zzalcVar.zzc(objZza);
        zzahlVar.zzc = objZza;
        return iZza;
    }

    public static int zza(zzalc<?> zzalcVar, int i, byte[] bArr, int i2, int i3, zzajg<?> zzajgVar, zzahl zzahlVar) throws IOException {
        int iZza = zza(zzalcVar, bArr, i2, i3, zzahlVar);
        zzajgVar.add(zzahlVar.zzc);
        while (iZza < i3) {
            int iZzc = zzc(bArr, iZza, zzahlVar);
            if (i != zzahlVar.zza) {
                break;
            }
            iZza = zza(zzalcVar, bArr, iZzc, i3, zzahlVar);
            zzajgVar.add(zzahlVar.zzc);
        }
        return iZza;
    }

    public static int zza(byte[] bArr, int i, zzajg<?> zzajgVar, zzahl zzahlVar) throws IOException {
        zzajd zzajdVar = (zzajd) zzajgVar;
        int iZzc = zzc(bArr, i, zzahlVar);
        int i2 = zzahlVar.zza + iZzc;
        while (iZzc < i2) {
            iZzc = zzc(bArr, iZzc, zzahlVar);
            zzajdVar.zzc(zzahlVar.zza);
        }
        if (iZzc == i2) {
            return iZzc;
        }
        throw zzajj.zzi();
    }

    public static int zza(int i, byte[] bArr, int i2, int i3, zzame zzameVar, zzahl zzahlVar) throws zzajj {
        if ((i >>> 3) == 0) {
            throw zzajj.zzc();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzd = zzd(bArr, i2, zzahlVar);
            zzameVar.zza(i, Long.valueOf(zzahlVar.zzb));
            return iZzd;
        }
        if (i4 == 1) {
            zzameVar.zza(i, Long.valueOf(zzd(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZzc = zzc(bArr, i2, zzahlVar);
            int i5 = zzahlVar.zza;
            if (i5 >= 0) {
                if (i5 > bArr.length - iZzc) {
                    throw zzajj.zzi();
                }
                if (i5 == 0) {
                    zzameVar.zza(i, zzahm.zza);
                } else {
                    zzameVar.zza(i, zzahm.zza(bArr, iZzc, i5));
                }
                return iZzc + i5;
            }
            throw zzajj.zzf();
        }
        if (i4 != 3) {
            if (i4 == 5) {
                zzameVar.zza(i, Integer.valueOf(zzc(bArr, i2)));
                return i2 + 4;
            }
            throw zzajj.zzc();
        }
        zzame zzameVarZzd = zzame.zzd();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (i2 < i3) {
            int iZzc2 = zzc(bArr, i2, zzahlVar);
            int i8 = zzahlVar.zza;
            i7 = i8;
            if (i8 == i6) {
                i2 = iZzc2;
                break;
            }
            int iZza = zza(i7, bArr, iZzc2, i3, zzameVarZzd, zzahlVar);
            i7 = i8;
            i2 = iZza;
        }
        if (i2 <= i3 && i7 == i6) {
            zzameVar.zza(i, zzameVarZzd);
            return i2;
        }
        throw zzajj.zzg();
    }

    public static int zza(int i, byte[] bArr, int i2, zzahl zzahlVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            zzahlVar.zza = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            zzahlVar.zza = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzahlVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzahlVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzahlVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int zza(int i, byte[] bArr, int i2, int i3, zzajg<?> zzajgVar, zzahl zzahlVar) {
        zzajd zzajdVar = (zzajd) zzajgVar;
        int iZzc = zzc(bArr, i2, zzahlVar);
        zzajdVar.zzc(zzahlVar.zza);
        while (iZzc < i3) {
            int iZzc2 = zzc(bArr, iZzc, zzahlVar);
            if (i != zzahlVar.zza) {
                break;
            }
            iZzc = zzc(bArr, iZzc2, zzahlVar);
            zzajdVar.zzc(zzahlVar.zza);
        }
        return iZzc;
    }

    public static int zza(Object obj, zzalc zzalcVar, byte[] bArr, int i, int i2, int i3, zzahl zzahlVar) throws IOException {
        int iZza = ((zzako) zzalcVar).zza(obj, bArr, i, i2, i3, zzahlVar);
        zzahlVar.zzc = obj;
        return iZza;
    }

    public static int zza(Object obj, zzalc zzalcVar, byte[] bArr, int i, int i2, zzahl zzahlVar) throws IOException {
        int iZza = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZza = zza(i3, bArr, iZza, zzahlVar);
            i3 = zzahlVar.zza;
        }
        int i4 = iZza;
        if (i3 >= 0 && i3 <= i2 - i4) {
            int i5 = i3 + i4;
            zzalcVar.zza(obj, bArr, i4, i5, zzahlVar);
            zzahlVar.zzc = obj;
            return i5;
        }
        throw zzajj.zzi();
    }

    public static int zza(int i, byte[] bArr, int i2, int i3, zzahl zzahlVar) throws zzajj {
        if ((i >>> 3) == 0) {
            throw zzajj.zzc();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return zzd(bArr, i2, zzahlVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return zzc(bArr, i2, zzahlVar) + zzahlVar.zza;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw zzajj.zzc();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = zzc(bArr, i2, zzahlVar);
            i6 = zzahlVar.zza;
            if (i6 == i5) {
                break;
            }
            i2 = zza(i6, bArr, i2, i3, zzahlVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw zzajj.zzg();
        }
        return i2;
    }
}
