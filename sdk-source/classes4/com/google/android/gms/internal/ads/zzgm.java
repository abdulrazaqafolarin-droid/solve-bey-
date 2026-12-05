package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzgm {
    public static final byte[] zza = {0, 0, 0, 1};
    public static final float[] zzb = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object zzc = new Object();
    private static int[] zzd = new int[10];

    public static int zza(byte[] bArr, int i) {
        int i2;
        synchronized (zzc) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    try {
                        if (i3 >= i - 2) {
                            i3 = i;
                            break;
                        }
                        int i5 = i3 + 1;
                        if (bArr[i3] == 0 && bArr[i5] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3 = i5;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i3 < i) {
                    int[] iArr = zzd;
                    int length = iArr.length;
                    if (length <= i4) {
                        zzd = Arrays.copyOf(iArr, length + length);
                    }
                    zzd[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = zzd[i8] - i6;
                System.arraycopy(bArr, i6, bArr, i7, i9);
                int i10 = i7 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i7 = i10 + 2;
                bArr[i11] = 0;
                i6 += i9 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i7, i2 - i7);
        }
        return i2;
    }

    public static boolean zzb(zzv zzvVar, byte b) {
        String strZzq = zzq(zzvVar);
        if (Objects.equals(strZzq, "video/avc") && (b & 31) == 6) {
            return true;
        }
        return Objects.equals(strZzq, "video/hevc") && ((b & 126) >> 1) == 39;
    }

    public static int zzc(zzv zzvVar) {
        String strZzq = zzq(zzvVar);
        if (Objects.equals(strZzq, "video/avc")) {
            return 1;
        }
        return Objects.equals(strZzq, "video/hevc") ? 2 : 0;
    }

    public static boolean zzd(byte[] bArr, int i, int i2, zzv zzvVar) {
        int i3;
        String str = zzvVar.zzo;
        if (Objects.equals(str, "video/avc")) {
            byte b = bArr[4];
            if (((b & 96) >> 5) == 0 && ((i3 = b & 31) == 1 || i3 == 9 || i3 == 14)) {
                return false;
            }
        } else if (Objects.equals(str, "video/hevc")) {
            zzga zzgaVarZzl = zzl(new zzgn(bArr, 4, i2 + 4));
            int i4 = zzgaVarZzl.zza;
            if (i4 == 35) {
                return false;
            }
            if (i4 <= 14 && i4 % 2 == 0 && zzgaVarZzl.zzc == zzvVar.zzF - 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:102:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:105:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:110:0x01de  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:115:0x0201  */
    /* JADX WARN: Code duplicated, block: B:116:0x0205  */
    /* JADX WARN: Code duplicated, block: B:119:0x020e  */
    /* JADX WARN: Code duplicated, block: B:122:0x021a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0225  */
    /* JADX WARN: Code duplicated, block: B:128:0x022e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0235  */
    /* JADX WARN: Code duplicated, block: B:134:0x0241  */
    /* JADX WARN: Code duplicated, block: B:136:0x0261  */
    /* JADX WARN: Code duplicated, block: B:137:0x0268  */
    /* JADX WARN: Code duplicated, block: B:142:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    /* JADX WARN: Code duplicated, block: B:30:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x010c  */
    /* JADX WARN: Code duplicated, block: B:60:0x011d  */
    /* JADX WARN: Code duplicated, block: B:62:0x012f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0134  */
    /* JADX WARN: Code duplicated, block: B:65:0x0137  */
    /* JADX WARN: Code duplicated, block: B:67:0x013b  */
    /* JADX WARN: Code duplicated, block: B:68:0x013e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0167 A[PHI: r2
  0x0167: PHI (r2v29 int) = (r2v4 int), (r2v3 int) binds: [B:86:0x016c, B:82:0x0163] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x016a A[PHI: r2
  0x016a: PHI (r2v4 int) = (r2v3 int), (r2v3 int), (r2v3 int), (r2v3 int), (r2v3 int), (r2v30 int) binds: [B:72:0x014f, B:74:0x0153, B:76:0x0157, B:78:0x015b, B:80:0x015f, B:83:0x0165] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x016e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0178  */
    /* JADX WARN: Code duplicated, block: B:92:0x017e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0188  */
    /* JADX WARN: Code duplicated, block: B:98:0x0199  */
    /* JADX WARN: Code duplicated, block: B:99:0x019c  */
    public static zzgl zze(byte[] bArr, int i, int i2) {
        int iZzg;
        int i3;
        boolean zZze;
        int iZzg2;
        int iZzg3;
        int i4;
        int i5;
        int i6;
        int i7;
        int iZzh;
        int i8;
        int iZzg4;
        boolean z;
        boolean zZze2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iZzc;
        float f;
        float f2;
        boolean zZze3;
        boolean zZze4;
        int iZzf;
        int iZzf2;
        int i18;
        int i19;
        zzgn zzgnVar = new zzgn(bArr, i, i2);
        int iZzf3 = zzgnVar.zzf(8);
        int iZzf4 = zzgnVar.zzf(8);
        int iZzf5 = zzgnVar.zzf(8);
        int iZzg5 = zzgnVar.zzg();
        if (iZzf3 == 100 || iZzf3 == 110 || iZzf3 == 122 || iZzf3 == 244 || iZzf3 == 44 || iZzf3 == 83 || iZzf3 == 86 || iZzf3 == 118 || iZzf3 == 128) {
            iZzg = zzgnVar.zzg();
            if (iZzg == 3) {
                zZze = zzgnVar.zze();
                i3 = 3;
            } else {
                i3 = iZzg;
                zZze = false;
            }
            iZzg2 = zzgnVar.zzg();
            iZzg3 = zzgnVar.zzg();
            zzgnVar.zza();
            if (zzgnVar.zze()) {
                if (i3 != 3) {
                    i4 = 8;
                } else {
                    i4 = 12;
                }
                for (i5 = 0; i5 < i4; i5++) {
                    if (!zzgnVar.zze()) {
                        if (i5 < 6) {
                            i6 = 16;
                        } else {
                            i6 = 64;
                        }
                        iZzh = 8;
                        i8 = 8;
                        for (i7 = 0; i7 < i6; i7++) {
                            if (iZzh != 0) {
                                iZzh = ((i8 + zzgnVar.zzh()) + UserVerificationMethods.USER_VERIFY_HANDPRINT) % UserVerificationMethods.USER_VERIFY_HANDPRINT;
                            }
                            if (iZzh != 0) {
                                i8 = iZzh;
                            }
                        }
                    }
                }
            }
        } else if (iZzf3 == 138) {
            iZzf3 = 138;
            iZzg = zzgnVar.zzg();
            if (iZzg == 3) {
                zZze = zzgnVar.zze();
                i3 = 3;
            } else {
                i3 = iZzg;
                zZze = false;
            }
            iZzg2 = zzgnVar.zzg();
            iZzg3 = zzgnVar.zzg();
            zzgnVar.zza();
            if (zzgnVar.zze()) {
                if (i3 != 3) {
                    i4 = 8;
                } else {
                    i4 = 12;
                }
                while (i5 < i4) {
                    if (!zzgnVar.zze()) {
                        if (i5 < 6) {
                            i6 = 16;
                        } else {
                            i6 = 64;
                        }
                        iZzh = 8;
                        i8 = 8;
                        while (i7 < i6) {
                            if (iZzh != 0) {
                                iZzh = ((i8 + zzgnVar.zzh()) + UserVerificationMethods.USER_VERIFY_HANDPRINT) % UserVerificationMethods.USER_VERIFY_HANDPRINT;
                            }
                            if (iZzh != 0) {
                                i8 = iZzh;
                            }
                        }
                    }
                }
            }
        } else {
            iZzg = 1;
            zZze = false;
            iZzg2 = 0;
            iZzg3 = 0;
        }
        int iZzg6 = zzgnVar.zzg() + 4;
        int iZzg7 = zzgnVar.zzg();
        if (iZzg7 != 0) {
            if (iZzg7 == 1) {
                boolean zZze5 = zzgnVar.zze();
                zzgnVar.zzh();
                zzgnVar.zzh();
                long jZzg = zzgnVar.zzg();
                for (int i20 = 0; i20 < jZzg; i20++) {
                    zzgnVar.zzg();
                }
                z = zZze5;
                iZzg7 = 1;
                iZzg4 = 0;
            } else {
                iZzg4 = 0;
            }
            int iZzg8 = zzgnVar.zzg();
            zzgnVar.zza();
            int iZzg9 = zzgnVar.zzg() + 1;
            int iZzg10 = zzgnVar.zzg() + 1;
            zZze2 = zzgnVar.zze();
            i9 = 2 - (zZze2 ? 1 : 0);
            if (!zZze2) {
                zzgnVar.zza();
            }
            zzgnVar.zza();
            i10 = iZzg9 * 16;
            i11 = iZzg10 * i9 * 16;
            if (zzgnVar.zze()) {
                int iZzg11 = zzgnVar.zzg();
                int iZzg12 = zzgnVar.zzg();
                int iZzg13 = zzgnVar.zzg();
                int iZzg14 = zzgnVar.zzg();
                if (iZzg == 0) {
                    i18 = 1;
                } else {
                    if (iZzg == 3) {
                        i18 = 1;
                    } else {
                        i18 = 2;
                    }
                    if (iZzg == 1) {
                        i19 = 2;
                    } else {
                        i19 = 1;
                    }
                    i9 *= i19;
                }
                i10 -= (iZzg11 + iZzg12) * i18;
                i11 -= (iZzg13 + iZzg14) * i9;
            }
            int i21 = i10;
            int i22 = i11;
            if (iZzf3 != 44 || iZzf3 == 86 || iZzf3 == 100 || iZzf3 == 110 || iZzf3 == 122) {
                if ((iZzf4 & 16) != 0) {
                    i12 = iZzf3;
                    i13 = 0;
                } else {
                    i12 = iZzf3;
                    i13 = 16;
                }
            } else if (iZzf3 == 244) {
                iZzf3 = 244;
                if ((iZzf4 & 16) != 0) {
                    i12 = iZzf3;
                    i13 = 0;
                } else {
                    i12 = iZzf3;
                    i13 = 16;
                }
            } else {
                i12 = iZzf3;
                i13 = 16;
            }
            i14 = -1;
            if (zzgnVar.zze()) {
                if (zzgnVar.zze()) {
                    iZzf = zzgnVar.zzf(8);
                    if (iZzf == 255) {
                        iZzf2 = zzgnVar.zzf(16);
                        int iZzf6 = zzgnVar.zzf(16);
                        if (iZzf2 != 0 || iZzf6 == 0) {
                            f2 = 1.0f;
                        } else {
                            f2 = iZzf2 / iZzf6;
                        }
                    } else if (iZzf < 17) {
                        f2 = zzb[iZzf];
                    } else {
                        StringBuilder sb = new StringBuilder(String.valueOf(iZzf).length() + 35);
                        sb.append("Unexpected aspect_ratio_idc value: ");
                        sb.append(iZzf);
                        zzee.zzc("NalUnitUtil", sb.toString());
                        f2 = 1.0f;
                    }
                } else {
                    f2 = 1.0f;
                }
                if (zzgnVar.zze()) {
                    zzgnVar.zza();
                }
                if (zzgnVar.zze()) {
                    zzgnVar.zzb(3);
                    int i23 = true != zzgnVar.zze() ? 2 : 1;
                    if (zzgnVar.zze()) {
                        int iZzf7 = zzgnVar.zzf(8);
                        int iZzf8 = zzgnVar.zzf(8);
                        zzgnVar.zzb(8);
                        int iZzb = zzi.zzb(iZzf7);
                        iZzc = zzi.zzc(iZzf8);
                        i16 = iZzb;
                    } else {
                        i16 = -1;
                        iZzc = -1;
                    }
                    i14 = i23;
                } else {
                    i16 = -1;
                    iZzc = -1;
                }
                if (zzgnVar.zze()) {
                    zzgnVar.zzg();
                    zzgnVar.zzg();
                }
                if (zzgnVar.zze()) {
                    zzgnVar.zzb(65);
                }
                zZze3 = zzgnVar.zze();
                if (zZze3) {
                    zzp(zzgnVar);
                }
                zZze4 = zzgnVar.zze();
                if (zZze4) {
                    zzp(zzgnVar);
                }
                if (zZze3 || zZze4) {
                    zzgnVar.zza();
                }
                zzgnVar.zza();
                if (zzgnVar.zze()) {
                    zzgnVar.zza();
                    zzgnVar.zzg();
                    zzgnVar.zzg();
                    zzgnVar.zzg();
                    zzgnVar.zzg();
                    int iZzg15 = zzgnVar.zzg();
                    zzgnVar.zzg();
                    i15 = iZzg15;
                } else {
                    i15 = i13;
                }
                i17 = i14;
                f = f2;
            } else {
                i15 = i13;
                i16 = -1;
                i17 = -1;
                iZzc = -1;
                f = 1.0f;
            }
            return new zzgl(i12, iZzf4, iZzf5, iZzg5, iZzg8, i21, i22, f, iZzg2, iZzg3, zZze, zZze2, iZzg6, iZzg7, iZzg4, z, i16, i17, iZzc, i15);
        }
        iZzg4 = zzgnVar.zzg() + 4;
        z = false;
        int iZzg16 = zzgnVar.zzg();
        zzgnVar.zza();
        int iZzg17 = zzgnVar.zzg() + 1;
        int iZzg18 = zzgnVar.zzg() + 1;
        zZze2 = zzgnVar.zze();
        i9 = 2 - (zZze2 ? 1 : 0);
        if (!zZze2) {
            zzgnVar.zza();
        }
        zzgnVar.zza();
        i10 = iZzg17 * 16;
        i11 = iZzg18 * i9 * 16;
        if (zzgnVar.zze()) {
            int iZzg19 = zzgnVar.zzg();
            int iZzg110 = zzgnVar.zzg();
            int iZzg111 = zzgnVar.zzg();
            int iZzg112 = zzgnVar.zzg();
            if (iZzg == 0) {
                i18 = 1;
            } else {
                if (iZzg == 3) {
                    i18 = 1;
                } else {
                    i18 = 2;
                }
                if (iZzg == 1) {
                    i19 = 2;
                } else {
                    i19 = 1;
                }
                i9 *= i19;
            }
            i10 -= (iZzg19 + iZzg110) * i18;
            i11 -= (iZzg111 + iZzg112) * i9;
        }
        int i24 = i10;
        int i25 = i11;
        if (iZzf3 != 44) {
            if ((iZzf4 & 16) != 0) {
                i12 = iZzf3;
                i13 = 0;
            } else {
                i12 = iZzf3;
                i13 = 16;
            }
        } else if ((iZzf4 & 16) != 0) {
            i12 = iZzf3;
            i13 = 0;
        } else {
            i12 = iZzf3;
            i13 = 16;
        }
        i14 = -1;
        if (zzgnVar.zze()) {
            if (zzgnVar.zze()) {
                f2 = 1.0f;
            } else {
                iZzf = zzgnVar.zzf(8);
                if (iZzf == 255) {
                    iZzf2 = zzgnVar.zzf(16);
                    int iZzf9 = zzgnVar.zzf(16);
                    if (iZzf2 != 0) {
                        f2 = 1.0f;
                    } else {
                        f2 = 1.0f;
                    }
                } else if (iZzf < 17) {
                    f2 = zzb[iZzf];
                } else {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iZzf).length() + 35);
                    sb2.append("Unexpected aspect_ratio_idc value: ");
                    sb2.append(iZzf);
                    zzee.zzc("NalUnitUtil", sb2.toString());
                    f2 = 1.0f;
                }
            }
            if (zzgnVar.zze()) {
                zzgnVar.zza();
            }
            if (zzgnVar.zze()) {
                zzgnVar.zzb(3);
                if (true != zzgnVar.zze()) {
                }
                if (zzgnVar.zze()) {
                    int iZzf10 = zzgnVar.zzf(8);
                    int iZzf11 = zzgnVar.zzf(8);
                    zzgnVar.zzb(8);
                    int iZzb2 = zzi.zzb(iZzf10);
                    iZzc = zzi.zzc(iZzf11);
                    i16 = iZzb2;
                } else {
                    i16 = -1;
                    iZzc = -1;
                }
                i14 = i23;
            } else {
                i16 = -1;
                iZzc = -1;
            }
            if (zzgnVar.zze()) {
                zzgnVar.zzg();
                zzgnVar.zzg();
            }
            if (zzgnVar.zze()) {
                zzgnVar.zzb(65);
            }
            zZze3 = zzgnVar.zze();
            if (zZze3) {
                zzp(zzgnVar);
            }
            zZze4 = zzgnVar.zze();
            if (zZze4) {
                zzp(zzgnVar);
            }
            if (zZze3) {
                zzgnVar.zza();
            } else {
                zzgnVar.zza();
            }
            zzgnVar.zza();
            if (zzgnVar.zze()) {
                zzgnVar.zza();
                zzgnVar.zzg();
                zzgnVar.zzg();
                zzgnVar.zzg();
                zzgnVar.zzg();
                int iZzg113 = zzgnVar.zzg();
                zzgnVar.zzg();
                i15 = iZzg113;
            } else {
                i15 = i13;
            }
            i17 = i14;
            f = f2;
        } else {
            i15 = i13;
            i16 = -1;
            i17 = -1;
            iZzc = -1;
            f = 1.0f;
        }
        return new zzgl(i12, iZzf4, iZzf5, iZzg5, iZzg16, i24, i25, f, iZzg2, iZzg3, zZze, zZze2, iZzg6, iZzg7, iZzg4, z, i16, i17, iZzc, i15);
    }

    /* JADX WARN: Code duplicated, block: B:444:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x010a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0123  */
    /* JADX WARN: Code duplicated, block: B:69:0x0137  */
    /* JADX WARN: Code duplicated, block: B:71:0x013c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0144  */
    /* JADX WARN: Multi-variable type inference failed */
    public static zzgj zzf(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int[] iArr;
        int i5;
        zzgi zzgiVar;
        boolean z;
        int iZzf;
        int iZzf2;
        int iZzf3;
        int iZzf4;
        int i6;
        int i7;
        int i8;
        int[] iArr2;
        int i9;
        boolean[][] zArr;
        int i10;
        boolean[][] zArr2;
        int[] iArr3;
        int i11;
        int i12;
        boolean z2;
        boolean zZze;
        int i13;
        int i14;
        int i15;
        int iZzg;
        int i16;
        int i17;
        int i18;
        boolean z3;
        boolean z4;
        zzgn zzgnVar = new zzgn(bArr, i, i2);
        zzga zzgaVarZzl = zzl(zzgnVar);
        zzgnVar.zzb(4);
        boolean zZze2 = zzgnVar.zze();
        boolean zZze3 = zzgnVar.zze();
        int iZzf5 = zzgnVar.zzf(6);
        int i19 = iZzf5 + 1;
        int iZzf6 = zzgnVar.zzf(3);
        zzgnVar.zzb(17);
        int i20 = 1;
        zzgb zzgbVarZzm = zzm(zzgnVar, true, iZzf6, null);
        int i21 = 0;
        for (int i22 = true != zzgnVar.zze() ? iZzf6 : 0; i22 <= iZzf6; i22++) {
            zzgnVar.zzg();
            zzgnVar.zzg();
            zzgnVar.zzg();
        }
        int iZzf7 = zzgnVar.zzf(6);
        int iZzg2 = zzgnVar.zzg() + 1;
        zzgc zzgcVar = new zzgc(zzguf.zzj(zzgbVarZzm), new int[1]);
        boolean z5 = i19 >= 2 && iZzg2 >= 2;
        boolean z6 = zZze2 && zZze3;
        int i23 = iZzf7 + 1;
        if (!z5 || !z6 || i23 < i19) {
            return new zzgj(zzgaVarZzl, null, zzgcVar, null, null);
        }
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iZzg2, i23);
        int[] iArr5 = new int[iZzg2];
        int[] iArr6 = new int[iZzg2];
        iArr4[0][0] = 0;
        iArr5[0] = 1;
        iArr6[0] = 0;
        while (i20 < iZzg2) {
            int i24 = i21;
            while (i21 <= iZzf7) {
                if (zzgnVar.zze()) {
                    iArr4[i20][i24] = i21;
                    iArr6[i20] = i21;
                    i24++;
                }
                iArr5[i20] = i24;
                i21++;
            }
            i20++;
            i21 = 0;
        }
        if (zzgnVar.zze()) {
            zzgnVar.zzb(64);
            if (zzgnVar.zze()) {
                zzgnVar.zzg();
            }
            int iZzg3 = zzgnVar.zzg();
            for (int i25 = 0; i25 < iZzg3; i25++) {
                zzgnVar.zzg();
                if (i25 == 0 || zzgnVar.zze()) {
                    boolean zZze4 = zzgnVar.zze();
                    boolean zZze5 = zzgnVar.zze();
                    z4 = zZze4;
                    z3 = zZze5;
                    if (zZze4 || zZze5) {
                        zZze = zzgnVar.zze();
                        if (zZze) {
                            zzgnVar.zzb(19);
                        }
                        zzgnVar.zzb(8);
                        if (zZze) {
                            zzgnVar.zzb(4);
                        }
                        zzgnVar.zzb(15);
                        i14 = zZze4;
                        i13 = zZze5;
                    }
                    i15 = 0;
                    while (i15 <= iZzf6) {
                        if (!zzgnVar.zze() || zzgnVar.zze()) {
                            zzgnVar.zzg();
                        } else {
                            if (zzgnVar.zze()) {
                                iZzg = 0;
                            }
                            i16 = i14 + i13;
                            int[][] iArr7 = iArr4;
                            i17 = 0;
                            while (i17 < i16) {
                                int i26 = i16;
                                for (i18 = 0; i18 <= iZzg; i18++) {
                                    zzgnVar.zzg();
                                    zzgnVar.zzg();
                                    if (zZze) {
                                        zzgnVar.zzg();
                                        zzgnVar.zzg();
                                    }
                                    zzgnVar.zza();
                                }
                                i17++;
                                i16 = i26;
                            }
                            i15++;
                            iArr6 = iArr6;
                            iZzg3 = iZzg3;
                            iArr4 = iArr7;
                        }
                        iZzg = zzgnVar.zzg();
                        i16 = i14 + i13;
                        int[][] iArr8 = iArr4;
                        i17 = 0;
                        while (i17 < i16) {
                            int i27 = i16;
                            while (i18 <= iZzg) {
                                zzgnVar.zzg();
                                zzgnVar.zzg();
                                if (zZze) {
                                    zzgnVar.zzg();
                                    zzgnVar.zzg();
                                }
                                zzgnVar.zza();
                            }
                            i17++;
                            i16 = i27;
                        }
                        i15++;
                        iArr6 = iArr6;
                        iZzg3 = iZzg3;
                        iArr4 = iArr8;
                    }
                } else {
                    z4 = false;
                    z3 = false;
                }
                zZze = false;
                i14 = z4;
                i13 = z3;
                i15 = 0;
                while (i15 <= iZzf6) {
                    if (zzgnVar.zze()) {
                        zzgnVar.zzg();
                        iZzg = zzgnVar.zzg();
                    } else {
                        zzgnVar.zzg();
                        iZzg = zzgnVar.zzg();
                    }
                    i16 = i14 + i13;
                    int[][] iArr9 = iArr4;
                    i17 = 0;
                    while (i17 < i16) {
                        int i28 = i16;
                        while (i18 <= iZzg) {
                            zzgnVar.zzg();
                            zzgnVar.zzg();
                            if (zZze) {
                                zzgnVar.zzg();
                                zzgnVar.zzg();
                            }
                            zzgnVar.zza();
                        }
                        i17++;
                        i16 = i28;
                    }
                    i15++;
                    iArr6 = iArr6;
                    iZzg3 = iZzg3;
                    iArr4 = iArr9;
                }
            }
        }
        int[][] iArr10 = iArr4;
        int[] iArr11 = iArr6;
        if (!zzgnVar.zze()) {
            return new zzgj(zzgaVarZzl, null, zzgcVar, null, null);
        }
        zzgnVar.zzc();
        zzgb zzgbVarZzm2 = zzm(zzgnVar, false, iZzf6, zzgbVarZzm);
        boolean zZze6 = zzgnVar.zze();
        boolean[] zArr3 = new boolean[16];
        int i29 = 0;
        for (int i30 = 0; i30 < 16; i30++) {
            boolean zZze7 = zzgnVar.zze();
            zArr3[i30] = zZze7;
            if (zZze7) {
                i29++;
            }
        }
        if (i29 == 0 || !zArr3[1]) {
            return new zzgj(zzgaVarZzl, null, zzgcVar, null, null);
        }
        int i31 = i29 + 1;
        int[] iArr12 = new int[i29];
        for (int i32 = 0; i32 < i29 - (zZze6 ? 1 : 0); i32++) {
            iArr12[i32] = zzgnVar.zzf(3);
        }
        int[] iArr13 = new int[i31];
        if (zZze6) {
            for (int i33 = 1; i33 < i29; i33++) {
                for (int i34 = 0; i34 < i33; i34++) {
                    iArr13[i33] = iArr13[i33] + iArr12[i34] + 1;
                }
            }
            iArr13[i29] = 6;
        }
        int[][] iArr14 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i19, i29);
        int[] iArr15 = new int[i19];
        iArr15[0] = 0;
        boolean zZze8 = zzgnVar.zze();
        int i35 = 1;
        while (i35 < i19) {
            if (zZze8) {
                iArr15[i35] = zzgnVar.zzf(6);
            } else {
                iArr15[i35] = i35;
            }
            if (zZze6) {
                z2 = zZze6 ? 1 : 0;
                int i36 = 0;
                while (i36 < i29) {
                    int i37 = i36 + 1;
                    iArr14[i35][i36] = (iArr15[i35] & ((1 << iArr13[i37]) - 1)) >> iArr13[i36];
                    i36 = i37;
                }
            } else {
                int i38 = 0;
                while (i38 < i29) {
                    iArr14[i35][i38] = zzgnVar.zzf(iArr12[i38] + 1);
                    i38++;
                    zZze6 = zZze6 ? 1 : 0;
                }
                z2 = zZze6;
            }
            i35++;
            zZze6 = z2;
        }
        int[] iArr16 = new int[i23];
        int i39 = 1;
        for (int i40 = 0; i40 < i19; i40++) {
            iArr16[iArr15[i40]] = -1;
            int i41 = 0;
            int i42 = 0;
            while (i41 < 16) {
                if (zArr3[i41]) {
                    i11 = 1;
                    if (i41 == 1) {
                        iArr16[iArr15[i40]] = iArr14[i40][i42];
                        i12 = 1;
                    } else {
                        i12 = i41;
                    }
                    i42++;
                    i41 = i12;
                } else {
                    i11 = 1;
                }
                i41 += i11;
            }
            if (i40 > 0) {
                int i43 = 0;
                while (true) {
                    if (i43 >= i40) {
                        i39++;
                        break;
                    }
                    if (iArr16[iArr15[i40]] == iArr16[iArr15[i43]]) {
                        break;
                    }
                    i43++;
                }
            }
        }
        int iZzf8 = zzgnVar.zzf(4);
        if (i39 < 2 || iZzf8 == 0) {
            return new zzgj(zzgaVarZzl, null, zzgcVar, null, null);
        }
        int[] iArr17 = new int[i39];
        for (int i44 = 0; i44 < i39; i44++) {
            iArr17[i44] = zzgnVar.zzf(iZzf8);
        }
        int[] iArr18 = new int[i23];
        for (int i45 = 0; i45 < i19; i45++) {
            iArr18[Math.min(iArr15[i45], iZzf7)] = i45;
        }
        zzguc zzgucVar = new zzguc();
        int i46 = 0;
        while (i46 <= iZzf7) {
            int[] iArr19 = iArr16;
            int iMin = Math.min(iArr16[i46], i39 - 1);
            zzgucVar.zzf(new zzfz(iArr18[i46], iMin >= 0 ? iArr17[iMin] : -1));
            i46++;
            iArr16 = iArr19;
        }
        zzguf zzgufVarZzi = zzgucVar.zzi();
        if (((zzfz) zzgufVarZzi.get(0)).zzb == -1) {
            return new zzgj(zzgaVarZzl, null, zzgcVar, null, null);
        }
        int i47 = 1;
        while (true) {
            if (i47 > iZzf7) {
                i3 = -1;
                i47 = -1;
                break;
            }
            i3 = -1;
            if (((zzfz) zzgufVarZzi.get(i47)).zzb != -1) {
                break;
            }
            i47++;
        }
        if (i47 == i3) {
            return new zzgj(zzgaVarZzl, null, zzgcVar, null, null);
        }
        Class cls = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls, i19, i19);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls, i19, i19);
        for (int i48 = 1; i48 < i19; i48++) {
            for (int i49 = 0; i49 < i48; i49++) {
                boolean[] zArr6 = zArr4[i48];
                boolean[] zArr7 = zArr5[i48];
                boolean zZze9 = zzgnVar.zze();
                zArr7[i49] = zZze9;
                zArr6[i49] = zZze9;
            }
        }
        for (int i50 = 1; i50 < i19; i50++) {
            for (int i51 = 0; i51 < iZzf5; i51++) {
                for (int i52 = 0; i52 < i50; i52++) {
                    boolean[] zArr8 = zArr5[i50];
                    if (zArr8[i52] && zArr5[i52][i51]) {
                        zArr8[i51] = true;
                        break;
                    }
                }
            }
        }
        int[] iArr20 = new int[i23];
        for (int i53 = 0; i53 < i19; i53++) {
            int i54 = 0;
            for (int i55 = 0; i55 < i53; i55++) {
                i54 += zArr4[i53][i55] ? 1 : 0;
            }
            iArr20[iArr15[i53]] = i54;
        }
        int i56 = 0;
        for (int i57 = 0; i57 < i19; i57++) {
            if (iArr20[iArr15[i57]] == 0) {
                i56++;
            }
        }
        if (i56 > 1) {
            return new zzgj(zzgaVarZzl, null, zzgcVar, null, null);
        }
        int[] iArr21 = new int[i19];
        int[] iArr22 = new int[i4];
        if (zzgnVar.zze()) {
            int i58 = 0;
            while (i58 < i19) {
                i4 = iZzg2;
                iArr21[i58] = zzgnVar.zzf(3);
                i58++;
                iArr15 = iArr15;
            }
            i4 = iZzg2;
            iArr = iArr15;
            i5 = iZzf6;
        } else {
            i4 = iZzg2;
            iArr = iArr15;
            i5 = iZzf6;
            Arrays.fill(iArr21, 0, i19, i5);
        }
        int i59 = 0;
        while (i59 < i4) {
            int i60 = i47;
            boolean[][] zArr9 = zArr5;
            int[] iArr23 = iArr20;
            int iMax = 0;
            for (int i61 = 0; i61 < iArr5[i59]; i61++) {
                iMax = Math.max(iMax, iArr21[((zzfz) zzgufVarZzi.get(iArr10[i59][i61])).zza]);
            }
            iArr22[i59] = iMax + 1;
            i59++;
            zArr5 = zArr9;
            iArr20 = iArr23;
            i47 = i60;
        }
        int i62 = i47;
        boolean[][] zArr10 = zArr5;
        int[] iArr24 = iArr20;
        if (zzgnVar.zze()) {
            int i63 = 0;
            while (i63 < iZzf5) {
                int i64 = i63 + 1;
                for (int i65 = i64; i65 < i19; i65++) {
                    if (zArr4[i65][i63]) {
                        zzgnVar.zzb(3);
                    }
                }
                i63 = i64;
            }
        }
        zzgnVar.zza();
        int iZzg4 = zzgnVar.zzg() + 1;
        zzguc zzgucVar2 = new zzguc();
        zzgucVar2.zzf(zzgbVarZzm);
        if (iZzg4 > 1) {
            zzgb zzgbVarZzm3 = zzgbVarZzm2;
            zzgucVar2.zzf(zzgbVarZzm3);
            for (int i66 = 2; i66 < iZzg4; i66++) {
                zzgbVarZzm3 = zzm(zzgnVar, zzgnVar.zze(), i5, zzgbVarZzm3);
                zzgucVar2.zzf(zzgbVarZzm3);
            }
        }
        zzguf zzgufVarZzi2 = zzgucVar2.zzi();
        int iZzg5 = zzgnVar.zzg() + i4;
        if (iZzg5 > i4) {
            return new zzgj(zzgaVarZzl, null, zzgcVar, null, null);
        }
        int iZzf9 = zzgnVar.zzf(2);
        boolean[][] zArr11 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iZzg5, i23);
        int[] iArr25 = new int[iZzg5];
        int[] iArr26 = new int[iZzg5];
        int i67 = 0;
        while (i67 < i4) {
            int i68 = i4;
            iArr25[i67] = 0;
            int i69 = iArr11[i67];
            iArr26[i67] = i69;
            if (iZzf9 == 0) {
                zArr2 = zArr4;
                i10 = i19;
                iArr3 = iArr22;
                Arrays.fill(zArr11[i67], 0, iArr5[i67], true);
                iArr25[i67] = iArr5[i67];
            } else {
                i10 = i19;
                zArr2 = zArr4;
                iArr3 = iArr22;
                if (iZzf9 == 1) {
                    for (int i70 = 0; i70 < iArr5[i67]; i70++) {
                        zArr11[i67][i70] = iArr10[i67][i70] == i69;
                    }
                    iArr25[i67] = 1;
                } else {
                    zArr11[0][0] = true;
                    iArr25[0] = 1;
                }
                i67++;
                i4 = i68;
                zArr4 = zArr2;
                iArr22 = iArr3;
                i19 = i10;
            }
            i67++;
            i4 = i68;
            zArr4 = zArr2;
            iArr22 = iArr3;
            i19 = i10;
        }
        int i71 = i19;
        boolean[][] zArr12 = zArr4;
        int[] iArr27 = iArr22;
        int i72 = i4;
        int[] iArr28 = new int[i23];
        int i73 = 2;
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iZzg5, i23);
        int i74 = 0;
        int i75 = 1;
        while (i75 < iZzg5) {
            if (iZzf9 == i73) {
                for (int i76 = 0; i76 < iArr5[i75]; i76++) {
                    zArr11[i75][i76] = zzgnVar.zze();
                    int i77 = iArr25[i75];
                    boolean z7 = zArr11[i75][i76];
                    iArr25[i75] = i77 + (z7 ? 1 : 0);
                    if (z7) {
                        iArr26[i75] = iArr10[i75][i76];
                    }
                }
            }
            if (i74 != 0) {
                i6 = iZzf9;
                i7 = i62;
            } else if (iArr10[i75][0] == 0 && zArr11[i75][0]) {
                i74 = 0;
                int i78 = 1;
                while (i78 < iArr5[i75]) {
                    int i79 = iZzf9;
                    int i80 = i62;
                    if (iArr10[i75][i78] == i80 && zArr11[i75][i80]) {
                        i74 = i75;
                    }
                    i78++;
                    i62 = i80;
                    iZzf9 = i79;
                }
                i6 = iZzf9;
                i7 = i62;
            } else {
                i6 = iZzf9;
                i7 = i62;
                i74 = 0;
            }
            int i81 = 0;
            while (i81 < iArr5[i75]) {
                if (iZzg4 > 1) {
                    zArr13[i75][i81] = zArr11[i75][i81];
                    iArr2 = iArr26;
                    i9 = i7;
                    i8 = iZzg4;
                    int iZzc = zzgxp.zzc(iZzg4, RoundingMode.CEILING);
                    if (zArr13[i75][i81]) {
                        zArr = zArr11;
                        break;
                    }
                    int i82 = ((zzfz) zzgufVarZzi.get(iArr10[i75][i81])).zza;
                    int i83 = 0;
                    while (true) {
                        if (i83 >= i81) {
                            zArr = zArr11;
                            break;
                        }
                        zArr = zArr11;
                        if (zArr10[i82][((zzfz) zzgufVarZzi.get(iArr10[i75][i83])).zza]) {
                            zArr13[i75][i81] = true;
                            break;
                        }
                        i83++;
                        zArr11 = zArr;
                    }
                    if (zArr13[i75][i81]) {
                        if (i74 <= 0 || i75 != i74) {
                            zzgnVar.zzb(iZzc);
                        } else {
                            iArr28[i81] = zzgnVar.zzf(iZzc);
                        }
                    }
                } else {
                    i8 = iZzg4;
                    iArr2 = iArr26;
                    i9 = i7;
                    zArr = zArr11;
                }
                i81++;
                iArr26 = iArr2;
                i7 = i9;
                iZzg4 = i8;
                zArr11 = zArr;
            }
            int i84 = iZzg4;
            int[] iArr29 = iArr26;
            i62 = i7;
            boolean[][] zArr14 = zArr11;
            if (iArr25[i75] == 1 && iArr24[iArr29[i75]] > 0) {
                zzgnVar.zza();
            }
            i75++;
            iArr26 = iArr29;
            iZzf9 = i6;
            iZzg4 = i84;
            zArr11 = zArr14;
            i73 = 2;
        }
        if (i74 == 0) {
            return new zzgj(zzgaVarZzl, null, zzgcVar, null, null);
        }
        int iZzg6 = zzgnVar.zzg();
        int i85 = iZzg6 + 1;
        zzguc zzgucVarZzv = zzguf.zzv(i85);
        int[] iArr30 = new int[i71];
        int i86 = 0;
        while (i86 < i85) {
            int iZzf10 = zzgnVar.zzf(16);
            int iZzf11 = zzgnVar.zzf(16);
            if (zzgnVar.zze()) {
                iZzf2 = zzgnVar.zzf(2);
                if (iZzf2 == 3) {
                    zzgnVar.zza();
                }
                iZzf3 = zzgnVar.zzf(4);
                iZzf4 = zzgnVar.zzf(4);
            } else {
                iZzf2 = 0;
                iZzf3 = 0;
                iZzf4 = 0;
            }
            if (zzgnVar.zze()) {
                int iZzg7 = zzgnVar.zzg();
                int iZzg8 = zzgnVar.zzg();
                int iZzg9 = zzgnVar.zzg();
                int iZzg10 = zzgnVar.zzg();
                iZzf10 = zzn(iZzf10, iZzf2, iZzg7, iZzg8);
                iZzf11 = zzo(iZzf11, iZzf2, iZzg9, iZzg10);
            }
            zzgucVarZzv.zzf(new zzgd(iZzf2, iZzf3, iZzf4, iZzf10, iZzf11));
            i86++;
            zzgufVarZzi = zzgufVarZzi;
            zzgaVarZzl = zzgaVarZzl;
            iArr28 = iArr28;
        }
        zzga zzgaVar = zzgaVarZzl;
        zzguf zzgufVar = zzgufVarZzi;
        int[] iArr31 = iArr28;
        if (i85 <= 1 || !zzgnVar.zze()) {
            for (int i87 = 1; i87 < i71; i87++) {
                iArr30[i87] = Math.min(i87, iZzg6);
            }
        } else {
            int iZzc2 = zzgxp.zzc(i85, RoundingMode.CEILING);
            for (int i88 = 1; i88 < i71; i88++) {
                iArr30[i88] = zzgnVar.zzf(iZzc2);
            }
        }
        zzge zzgeVar = new zzge(zzgucVarZzv.zzi(), iArr30);
        zzgnVar.zzb(2);
        for (int i89 = 1; i89 < i71; i89++) {
            if (iArr24[iArr[i89]] == 0) {
                zzgnVar.zza();
            }
        }
        for (int i90 = 1; i90 < iZzg5; i90++) {
            boolean zZze10 = zzgnVar.zze();
            int i91 = 0;
            while (i91 < iArr27[i90]) {
                if ((i91 <= 0 || !zZze10) ? i91 == 0 : zzgnVar.zze()) {
                    for (int i92 = 0; i92 < iArr5[i90]; i92++) {
                        if (zArr13[i90][i92]) {
                            zzgnVar.zzg();
                        }
                    }
                    zzgnVar.zzg();
                    zzgnVar.zzg();
                }
                i91++;
            }
        }
        int iZzg11 = zzgnVar.zzg() + 2;
        if (zzgnVar.zze()) {
            zzgnVar.zzb(iZzg11);
        } else {
            for (int i93 = 1; i93 < i71; i93++) {
                for (int i94 = 0; i94 < i93; i94++) {
                    if (zArr12[i93][i94]) {
                        zzgnVar.zzb(iZzg11);
                    }
                }
            }
        }
        int iZzg12 = zzgnVar.zzg();
        for (int i95 = 1; i95 <= iZzg12; i95++) {
            zzgnVar.zzb(8);
        }
        if (zzgnVar.zze()) {
            zzgnVar.zzc();
            if (zzgnVar.zze() || zzgnVar.zze()) {
                zzgnVar.zza();
            }
            boolean zZze11 = zzgnVar.zze();
            boolean zZze12 = zzgnVar.zze();
            if (zZze11 || zZze12) {
                for (int i96 = 0; i96 < i72; i96++) {
                    for (int i97 = 0; i97 < iArr27[i96]; i97++) {
                        boolean zZze13 = zZze11 ? zzgnVar.zze() : false;
                        boolean zZze14 = zZze12 ? zzgnVar.zze() : false;
                        if (zZze13) {
                            zzgnVar.zzb(32);
                        }
                        if (zZze14) {
                            zzgnVar.zzb(18);
                        }
                    }
                }
            }
            boolean zZze15 = zzgnVar.zze();
            if (zZze15) {
                z = true;
                iZzf = zzgnVar.zzf(4) + 1;
            } else {
                z = true;
                iZzf = i71;
            }
            zzguc zzgucVarZzv2 = zzguf.zzv(iZzf);
            int[] iArr32 = new int[i71];
            int i98 = 0;
            while (i98 < iZzf) {
                zzgnVar.zzb(3);
                int i99 = z != zzgnVar.zze() ? 2 : 1;
                int iZzb = zzi.zzb(zzgnVar.zzf(8));
                int iZzc3 = zzi.zzc(zzgnVar.zzf(8));
                zzgnVar.zzb(8);
                zzgucVarZzv2.zzf(new zzgh(iZzb, i99, iZzc3));
                i98++;
                z = true;
            }
            if (zZze15 && iZzf > 1) {
                for (int i100 = 0; i100 < i71; i100++) {
                    iArr32[i100] = zzgnVar.zzf(4);
                }
            }
            zzgiVar = new zzgi(zzgucVarZzv2.zzi(), iArr32);
        } else {
            zzgiVar = null;
        }
        return new zzgj(zzgaVar, zzgufVar, new zzgc(zzgufVarZzi2, iArr31), zzgeVar, zzgiVar);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004a  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    public static zzgg zzg(byte[] bArr, int i, int i2, @Nullable zzgj zzgjVar) {
        boolean z;
        int i3;
        int i4;
        int iZzn;
        int iZzo;
        int i5;
        int i6;
        int i7;
        int i8;
        int iZzg;
        int iZzg2;
        int i9;
        int i10;
        int i11;
        float f;
        int i12;
        int i13;
        int i14;
        int iZzc;
        int i15;
        zzgi zzgiVar;
        int iZzb;
        int i16;
        int i17;
        zzge zzgeVar;
        zzga zzgaVarZzl = zzl(new zzgn(bArr, i, i2));
        zzgn zzgnVar = new zzgn(bArr, i + 2, i2);
        zzgnVar.zzb(4);
        int iZzf = zzgnVar.zzf(3);
        int i18 = zzgaVarZzl.zzb;
        if (i18 == 0 || iZzf != 7) {
            z = false;
        } else {
            iZzf = 7;
            z = true;
        }
        if (zzgjVar != null) {
            zzguf zzgufVar = zzgjVar.zza;
            if (zzgufVar.isEmpty()) {
                i3 = 0;
            } else {
                i3 = ((zzfz) zzgufVar.get(Math.min(i18, zzgufVar.size() - 1))).zza;
            }
        } else {
            i3 = 0;
        }
        zzgb zzgbVarZzm = null;
        if (!z) {
            zzgnVar.zza();
            zzgbVarZzm = zzm(zzgnVar, true, iZzf, null);
        } else if (zzgjVar != null) {
            zzgc zzgcVar = zzgjVar.zzb;
            int i19 = zzgcVar.zzb[i3];
            zzguf zzgufVar2 = zzgcVar.zza;
            if (zzgufVar2.size() > i19) {
                zzgbVarZzm = (zzgb) zzgufVar2.get(i19);
            }
        }
        int iZzg3 = zzgnVar.zzg();
        if (z) {
            int iZzf2 = zzgnVar.zze() ? zzgnVar.zzf(8) : -1;
            if (zzgjVar == null || (zzgeVar = zzgjVar.zzc) == null) {
                iZzg = 0;
                i6 = 0;
                i9 = 0;
                iZzg2 = 0;
                i8 = 0;
                i5 = 0;
                i7 = 0;
            } else {
                if (iZzf2 == -1) {
                    iZzf2 = zzgeVar.zzb[i3];
                }
                if (iZzf2 != -1) {
                    zzguf zzgufVar3 = zzgeVar.zza;
                    if (zzgufVar3.size() > iZzf2) {
                        zzgd zzgdVar = (zzgd) zzgufVar3.get(iZzf2);
                        int i20 = zzgdVar.zza;
                        i5 = zzgdVar.zzd;
                        i8 = zzgdVar.zze;
                        iZzg = zzgdVar.zzb;
                        i7 = i8;
                        i6 = i5;
                        iZzg2 = zzgdVar.zzc;
                        i9 = i20;
                    } else {
                        iZzg = 0;
                        i6 = 0;
                        i9 = 0;
                        iZzg2 = 0;
                        i8 = 0;
                        i5 = 0;
                        i7 = 0;
                    }
                } else {
                    iZzg = 0;
                    i6 = 0;
                    i9 = 0;
                    iZzg2 = 0;
                    i8 = 0;
                    i5 = 0;
                    i7 = 0;
                }
            }
        } else {
            int iZzg4 = zzgnVar.zzg();
            if (iZzg4 == 3) {
                zzgnVar.zza();
                i4 = 3;
            } else {
                i4 = iZzg4;
            }
            int iZzg5 = zzgnVar.zzg();
            int iZzg6 = zzgnVar.zzg();
            if (zzgnVar.zze()) {
                int iZzg7 = zzgnVar.zzg();
                int iZzg8 = zzgnVar.zzg();
                int iZzg9 = zzgnVar.zzg();
                int iZzg10 = zzgnVar.zzg();
                iZzn = zzn(iZzg5, i4, iZzg7, iZzg8);
                iZzo = zzo(iZzg6, i4, iZzg9, iZzg10);
            } else {
                iZzn = iZzg5;
                iZzo = iZzg6;
            }
            i5 = iZzn;
            i6 = iZzg5;
            i7 = iZzg6;
            i8 = iZzo;
            iZzg = zzgnVar.zzg();
            iZzg2 = zzgnVar.zzg();
            i9 = iZzg4;
        }
        int iZzg11 = zzgnVar.zzg();
        if (z) {
            i10 = i5;
            i11 = -1;
        } else {
            int i21 = true != zzgnVar.zze() ? iZzf : 0;
            int iMax = -1;
            while (i21 <= iZzf) {
                zzgnVar.zzg();
                iMax = Math.max(zzgnVar.zzg(), iMax);
                zzgnVar.zzg();
                i21++;
                i5 = i5;
            }
            i10 = i5;
            i11 = iMax;
        }
        zzgnVar.zzg();
        zzgnVar.zzg();
        zzgnVar.zzg();
        zzgnVar.zzg();
        zzgnVar.zzg();
        zzgnVar.zzg();
        if (zzgnVar.zze()) {
            int i22 = 6;
            if (z && zzgnVar.zze()) {
                zzgnVar.zzb(6);
            } else if (zzgnVar.zze()) {
                int i23 = 4;
                int i24 = 0;
                while (i24 < i23) {
                    int i25 = 0;
                    while (i25 < i22) {
                        if (zzgnVar.zze()) {
                            int iMin = Math.min(64, 1 << ((i24 + i24) + 4));
                            if (i24 > 1) {
                                zzgnVar.zzh();
                            }
                            for (int i26 = 0; i26 < iMin; i26++) {
                                zzgnVar.zzh();
                            }
                            i17 = 3;
                        } else {
                            zzgnVar.zzg();
                            i17 = 3;
                        }
                        i25 += i24 == i17 ? 3 : 1;
                        iZzg3 = iZzg3;
                        i11 = i11;
                        i22 = 6;
                    }
                    i24++;
                    i23 = 4;
                    i22 = 6;
                }
            }
        }
        int i27 = i11;
        int i28 = iZzg3;
        zzgnVar.zzb(2);
        if (zzgnVar.zze()) {
            zzgnVar.zzb(8);
            zzgnVar.zzg();
            zzgnVar.zzg();
            zzgnVar.zza();
        }
        int iZzg12 = zzgnVar.zzg();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i29 = 0;
        int i30 = iZzg2;
        int i31 = -1;
        int i32 = -1;
        while (i29 < iZzg12) {
            if (i29 == 0 || !zzgnVar.zze()) {
                int iZzg13 = zzgnVar.zzg();
                int iZzg14 = zzgnVar.zzg();
                int[] iArr2 = new int[iZzg13];
                int i33 = 0;
                while (i33 < iZzg13) {
                    iArr2[i33] = (i33 > 0 ? iArr2[i33 - 1] : 0) - (zzgnVar.zzg() + 1);
                    zzgnVar.zza();
                    i33++;
                }
                int[] iArr3 = new int[iZzg14];
                int i34 = 0;
                while (i34 < iZzg14) {
                    iArr3[i34] = (i34 > 0 ? iArr3[i34 - 1] : 0) + zzgnVar.zzg() + 1;
                    zzgnVar.zza();
                    i34++;
                }
                i31 = iZzg13;
                i32 = iZzg14;
                iArr = iArr2;
                iArrCopyOf = iArr3;
            } else {
                int i35 = i31 + i32;
                boolean zZze = zzgnVar.zze();
                boolean z2 = true;
                int iZzg15 = zzgnVar.zzg() + 1;
                int i36 = 1 - ((zZze ? 1 : 0) + (zZze ? 1 : 0));
                int i37 = i35 + 1;
                boolean[] zArr = new boolean[i37];
                int i38 = 0;
                while (i38 <= i35) {
                    if (zzgnVar.zze()) {
                        zArr[i38] = z2;
                    } else {
                        zArr[i38] = zzgnVar.zze();
                    }
                    i38++;
                    z2 = true;
                }
                int i39 = i32 - 1;
                int[] iArr4 = new int[i37];
                int[] iArr5 = new int[i37];
                int i40 = 0;
                while (true) {
                    i16 = i36 * iZzg15;
                    if (i39 < 0) {
                        break;
                    }
                    int i41 = iArrCopyOf[i39] + i16;
                    if (i41 < 0 && zArr[i31 + i39]) {
                        iArr4[i40] = i41;
                        i40++;
                    }
                    i39--;
                }
                if (i16 < 0 && zArr[i35]) {
                    iArr4[i40] = i16;
                    i40++;
                }
                int i42 = i40;
                for (int i43 = 0; i43 < i31; i43++) {
                    int i44 = iArr[i43] + i16;
                    if (i44 < 0 && zArr[i43]) {
                        iArr4[i42] = i44;
                        i42++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i42);
                int i45 = 0;
                for (int i46 = i31 - 1; i46 >= 0; i46--) {
                    int i47 = iArr[i46] + i16;
                    if (i47 > 0 && zArr[i46]) {
                        iArr5[i45] = i47;
                        i45++;
                    }
                }
                if (i16 > 0 && zArr[i35]) {
                    iArr5[i45] = i16;
                    i45++;
                }
                int i48 = i45;
                for (int i49 = 0; i49 < i32; i49++) {
                    int i50 = iArrCopyOf[i49] + i16;
                    if (i50 > 0 && zArr[i31 + i49]) {
                        iArr5[i48] = i50;
                        i48++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i48);
                i32 = i48;
                i31 = i42;
                iArr = iArrCopyOf2;
            }
            i29++;
            iZzg12 = iZzg12;
            iZzf = iZzf;
            zzgaVarZzl = zzgaVarZzl;
            iZzg = iZzg;
            i9 = i9;
            zzgbVarZzm = zzgbVarZzm;
        }
        int i51 = iZzg;
        int i52 = iZzf;
        zzga zzgaVar = zzgaVarZzl;
        int i53 = i9;
        zzgb zzgbVar = zzgbVarZzm;
        if (zzgnVar.zze()) {
            int iZzg16 = zzgnVar.zzg();
            for (int i54 = 0; i54 < iZzg16; i54++) {
                zzgnVar.zzb(iZzg11 + 5);
            }
        }
        zzgnVar.zzb(2);
        float f2 = 1.0f;
        if (zzgnVar.zze()) {
            if (zzgnVar.zze()) {
                int iZzf3 = zzgnVar.zzf(8);
                if (iZzf3 == 255) {
                    int iZzf4 = zzgnVar.zzf(16);
                    int iZzf5 = zzgnVar.zzf(16);
                    if (iZzf4 != 0 && iZzf5 != 0) {
                        f2 = iZzf4 / iZzf5;
                    }
                } else if (iZzf3 < 17) {
                    f2 = zzb[iZzf3];
                } else {
                    StringBuilder sb = new StringBuilder(String.valueOf(iZzf3).length() + 35);
                    sb.append("Unexpected aspect_ratio_idc value: ");
                    sb.append(iZzf3);
                    zzee.zzc("NalUnitUtil", sb.toString());
                }
            }
            if (zzgnVar.zze()) {
                zzgnVar.zza();
            }
            if (zzgnVar.zze()) {
                zzgnVar.zzb(3);
                i15 = true != zzgnVar.zze() ? 2 : 1;
                if (zzgnVar.zze()) {
                    int iZzf6 = zzgnVar.zzf(8);
                    int iZzf7 = zzgnVar.zzf(8);
                    zzgnVar.zzb(8);
                    iZzb = zzi.zzb(iZzf6);
                    iZzc = zzi.zzc(iZzf7);
                } else {
                    iZzc = -1;
                    iZzb = -1;
                }
            } else {
                if (zzgjVar != null && (zzgiVar = zzgjVar.zzd) != null) {
                    int i55 = zzgiVar.zzb[i3];
                    zzguf zzgufVar4 = zzgiVar.zza;
                    if (zzgufVar4.size() > i55) {
                        zzgh zzghVar = (zzgh) zzgufVar4.get(i55);
                        iZzb = zzghVar.zza;
                        int i56 = zzghVar.zzb;
                        iZzc = zzghVar.zzc;
                        i15 = i56;
                    }
                }
                iZzc = -1;
                i15 = -1;
                iZzb = -1;
            }
            if (zzgnVar.zze()) {
                zzgnVar.zzg();
                zzgnVar.zzg();
            }
            zzgnVar.zza();
            if (zzgnVar.zze()) {
                i8 += i8;
            }
            i13 = iZzc;
            f = f2;
            i12 = i15;
            i14 = iZzb;
        } else {
            f = 1.0f;
            i12 = -1;
            i13 = -1;
            i14 = -1;
        }
        return new zzgg(zzgaVar, i52, zzgbVar, i53, i51, i30, i28, i10, i8, i6, i7, f, i27, i14, i12, i13);
    }

    public static zzgk zzh(byte[] bArr, int i, int i2) {
        zzgn zzgnVar = new zzgn(bArr, 4, i2);
        int iZzg = zzgnVar.zzg();
        int iZzg2 = zzgnVar.zzg();
        zzgnVar.zza();
        return new zzgk(iZzg, iZzg2, zzgnVar.zze());
    }

    public static int zzi(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        zzgrc.zzi(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            zzj(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            zzj(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            zzj(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b = bArr[i5];
            if ((b & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b == 1) {
                    zzj(zArr);
                    return i6;
                }
                i5 = i6;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    public static void zzj(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    @Nullable
    public static String zzk(List list) {
        for (int i = 0; i < list.size(); i++) {
            byte[] bArr = (byte[]) list.get(i);
            int length = bArr.length;
            if (length > 3) {
                boolean[] zArr = new boolean[3];
                int i2 = zzguf.zzd;
                zzguc zzgucVar = new zzguc();
                int i3 = 0;
                while (true) {
                    int length2 = bArr.length;
                    if (i3 >= length2) {
                        break;
                    }
                    int iZzi = zzi(bArr, i3, length2, zArr);
                    if (iZzi != length2) {
                        zzgucVar.zzf(Integer.valueOf(iZzi));
                    }
                    i3 = iZzi + 3;
                }
                zzguf zzgufVarZzi = zzgucVar.zzi();
                for (int i4 = 0; i4 < zzgufVarZzi.size(); i4++) {
                    if (((Integer) zzgufVarZzi.get(i4)).intValue() + 3 < length) {
                        zzgn zzgnVar = new zzgn(bArr, ((Integer) zzgufVarZzi.get(i4)).intValue() + 3, length);
                        zzga zzgaVarZzl = zzl(zzgnVar);
                        if (zzgaVarZzl.zza == 33 && zzgaVarZzl.zzb == 0) {
                            zzgnVar.zzb(4);
                            int iZzf = zzgnVar.zzf(3);
                            zzgnVar.zza();
                            zzgb zzgbVarZzm = zzm(zzgnVar, true, iZzf, null);
                            return zzdo.zzb(zzgbVarZzm.zza, zzgbVarZzm.zzb, zzgbVarZzm.zzc, zzgbVarZzm.zzd, zzgbVarZzm.zze, zzgbVarZzm.zzf);
                        }
                    }
                }
            }
        }
        return null;
    }

    private static zzga zzl(zzgn zzgnVar) {
        zzgnVar.zza();
        return new zzga(zzgnVar.zzf(6), zzgnVar.zzf(6), zzgnVar.zzf(3) - 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c A[SYNTHETIC] */
    private static zzgb zzm(zzgn zzgnVar, boolean z, int i, @Nullable zzgb zzgbVar) {
        int[] iArr;
        int i2;
        boolean z2;
        int i3;
        int i4;
        boolean zZze;
        int iZzf;
        int i5;
        int i6;
        int[] iArr2 = new int[6];
        if (!z) {
            if (zzgbVar != null) {
                int i7 = zzgbVar.zza;
                zZze = zzgbVar.zzb;
                iZzf = zzgbVar.zzc;
                i5 = zzgbVar.zzd;
                iArr2 = zzgbVar.zze;
                i2 = i7;
            } else {
                iArr = iArr2;
                i2 = 0;
                z2 = false;
                i3 = 0;
                i4 = 0;
            }
            int iZzf2 = zzgnVar.zzf(8);
            i6 = 0;
            for (int i8 = 0; i8 < i; i8++) {
                if (zzgnVar.zze()) {
                    i6 += 88;
                }
                if (zzgnVar.zze()) {
                    i6 += 8;
                }
            }
            zzgnVar.zzb(i6);
            if (i > 0) {
                int i9 = 8 - i;
                zzgnVar.zzb(i9 + i9);
            }
            return new zzgb(i2, z2, i3, i4, iArr, iZzf2);
        }
        int iZzf3 = zzgnVar.zzf(2);
        zZze = zzgnVar.zze();
        iZzf = zzgnVar.zzf(5);
        i5 = 0;
        for (int i10 = 0; i10 < 32; i10++) {
            if (zzgnVar.zze()) {
                i5 |= 1 << i10;
            }
        }
        for (int i11 = 0; i11 < 6; i11++) {
            iArr2[i11] = zzgnVar.zzf(8);
        }
        i2 = iZzf3;
        iArr = iArr2;
        z2 = zZze;
        i3 = iZzf;
        i4 = i5;
        int iZzf4 = zzgnVar.zzf(8);
        i6 = 0;
        while (i8 < i) {
            if (zzgnVar.zze()) {
                i6 += 88;
            }
            if (zzgnVar.zze()) {
                i6 += 8;
            }
        }
        zzgnVar.zzb(i6);
        if (i > 0) {
            int i12 = 8 - i;
            zzgnVar.zzb(i12 + i12);
        }
        return new zzgb(i2, z2, i3, i4, iArr, iZzf4);
    }

    private static int zzn(int i, int i2, int i3, int i4) {
        int i5 = 2;
        if (i2 != 1 && i2 != 2) {
            i5 = 1;
        }
        return i - (i5 * (i3 + i4));
    }

    private static int zzo(int i, int i2, int i3, int i4) {
        return i - ((i2 == 1 ? 2 : 1) * (i3 + i4));
    }

    private static void zzp(zzgn zzgnVar) {
        int iZzg = zzgnVar.zzg() + 1;
        zzgnVar.zzb(8);
        for (int i = 0; i < iZzg; i++) {
            zzgnVar.zzg();
            zzgnVar.zzg();
            zzgnVar.zza();
        }
        zzgnVar.zzb(20);
    }

    @Nullable
    private static String zzq(zzv zzvVar) {
        String str;
        String str2 = zzvVar.zzo;
        if (Objects.equals(str2, "video/dolby-vision") && (str = zzvVar.zzk) != null) {
            if (str.startsWith("dva1") || str.startsWith("dvav")) {
                return "video/avc";
            }
            if (str.startsWith("dvh1") || str.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return str2;
    }
}
