package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzady {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* JADX WARN: Code duplicated, block: B:141:0x01ed A[LOOP:1: B:140:0x01eb->B:141:0x01ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:157:0x0236  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c8 A[PHI: r0
  0x00c8: PHI (r0v84 int) = (r0v48 int), (r0v44 int) binds: [B:137:0x01e2, B:43:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    public static zzv zza(zzer zzerVar, String str, @Nullable String str2, @Nullable zzq zzqVar) throws zzat {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean zZzi;
        int iZzj;
        int iZzj2;
        int iZzj3;
        int i6;
        boolean z;
        int i7;
        int i8;
        int i9;
        int iZzj4;
        int i10;
        zzeq zzeqVar = new zzeq();
        zzeqVar.zza(zzerVar);
        int iZzc = zzeqVar.zzc();
        int iZzj5 = zzeqVar.zzj(3);
        if (iZzj5 > 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(iZzj5).length() + 30);
            sb.append("Unsupported AC-4 DSI version: ");
            sb.append(iZzj5);
            throw zzat.zzc(sb.toString());
        }
        int iZzj6 = zzeqVar.zzj(7);
        int i11 = true != zzeqVar.zzi() ? 44100 : 48000;
        zzeqVar.zzh(4);
        int iZzj7 = zzeqVar.zzj(9);
        if (iZzj6 > 1) {
            if (iZzj5 == 0) {
                throw zzat.zzc("Invalid AC-4 DSI version: 0");
            }
            if (zzeqVar.zzi()) {
                zzeqVar.zzh(16);
                if (zzeqVar.zzi()) {
                    zzeqVar.zzh(UserVerificationMethods.USER_VERIFY_PATTERN);
                }
            }
        }
        if (iZzj5 == 1) {
            if (!zzg(zzeqVar)) {
                throw zzat.zzc("Invalid AC-4 DSI bitrate.");
            }
            zzeqVar.zzm();
        }
        zzadw zzadwVar = new zzadw(null);
        int i12 = 0;
        while (true) {
            if (i12 < iZzj7) {
                if (iZzj5 == 0) {
                    zZzi = zzeqVar.zzi();
                    iZzj = zzeqVar.zzj(5);
                    iZzj2 = zzeqVar.zzj(5);
                    iZzj3 = 0;
                    i6 = 0;
                    z = false;
                } else {
                    int iZzj8 = zzeqVar.zzj(8);
                    iZzj3 = zzeqVar.zzj(8);
                    if (iZzj3 == 255) {
                        iZzj3 = zzeqVar.zzj(16) + 255;
                    }
                    if (iZzj8 > 2) {
                        zzeqVar.zzh(iZzj3 * 8);
                        i12++;
                    } else {
                        int iZzc2 = (iZzc - zzeqVar.zzc()) / 8;
                        int iZzj9 = zzeqVar.zzj(5);
                        iZzj2 = iZzj8;
                        iZzj = iZzj9;
                        z = iZzj9 == 31;
                        i6 = iZzc2;
                        zZzi = false;
                    }
                }
                zzadwVar.zzf = iZzj2;
                if (zZzi || z || iZzj != 6) {
                    zzadwVar.zzg = zzeqVar.zzj(3);
                    if (zzeqVar.zzi()) {
                        zzeqVar.zzh(5);
                    }
                    zzeqVar.zzh(2);
                    if (iZzj5 == 1) {
                        if (iZzj2 == 1) {
                            zzeqVar.zzh(2);
                        } else if (iZzj2 == 2) {
                            iZzj2 = 2;
                            zzeqVar.zzh(2);
                        }
                    }
                    zzeqVar.zzh(5);
                    zzeqVar.zzh(10);
                    if (iZzj5 == 1) {
                        if (iZzj2 > 0) {
                            zzadwVar.zza = zzeqVar.zzi();
                        }
                        if (zzadwVar.zza) {
                            if (iZzj2 != 1) {
                                if (iZzj2 == 2) {
                                    i8 = 2;
                                } else {
                                    i7 = 2;
                                    i9 = 24;
                                    i8 = iZzj2;
                                }
                                zzeqVar.zzh(i9);
                            } else {
                                i8 = 1;
                            }
                            int iZzj10 = zzeqVar.zzj(5);
                            if (iZzj10 >= 0 && iZzj10 <= 15) {
                                zzadwVar.zzb = iZzj10;
                            }
                            if (iZzj10 < 11 || iZzj10 > 14) {
                                i7 = 2;
                            } else {
                                zzadwVar.zzd = zzeqVar.zzi();
                                i7 = 2;
                                zzadwVar.zze = zzeqVar.zzj(2);
                            }
                            i9 = 24;
                            zzeqVar.zzh(i9);
                        } else {
                            i7 = 2;
                            i8 = iZzj2;
                        }
                        if (iZzj2 == 1 || iZzj2 == i7) {
                            if (zzeqVar.zzi() && zzeqVar.zzi()) {
                                zzeqVar.zzh(i7);
                            }
                            if (zzeqVar.zzi()) {
                                zzeqVar.zzg();
                                int i13 = 8;
                                int iZzj11 = zzeqVar.zzj(8);
                                int i14 = 0;
                                while (i14 < iZzj11) {
                                    zzeqVar.zzh(i13);
                                    i14++;
                                    i13 = 8;
                                }
                            }
                        }
                        iZzj2 = i8;
                    }
                    if (!zZzi && !z) {
                        zzeqVar.zzg();
                        if (iZzj == 0 || iZzj == 1 || iZzj == 2) {
                            if (iZzj2 == 0) {
                                for (int i15 = 0; i15 < 2; i15++) {
                                    zzd(zzeqVar, zzadwVar);
                                }
                                iZzj2 = 0;
                            } else {
                                int i16 = 0;
                                for (int i17 = 2; i16 < i17; i17 = 2) {
                                    zze(zzeqVar, zzadwVar);
                                    i16++;
                                }
                            }
                        } else if (iZzj == 3 || iZzj == 4) {
                            if (iZzj2 == 0) {
                                for (int i18 = 0; i18 < 3; i18++) {
                                    zzd(zzeqVar, zzadwVar);
                                }
                                iZzj2 = 0;
                            } else {
                                int i19 = 0;
                                for (int i20 = 3; i19 < i20; i20 = 3) {
                                    zze(zzeqVar, zzadwVar);
                                    i19++;
                                }
                            }
                        } else if (iZzj != 5) {
                            int iZzj12 = zzeqVar.zzj(7);
                            for (int i21 = 0; i21 < iZzj12; i21++) {
                                zzeqVar.zzh(8);
                            }
                        } else if (iZzj2 == 0) {
                            zzd(zzeqVar, zzadwVar);
                            iZzj2 = 0;
                        } else {
                            int iZzj13 = zzeqVar.zzj(3);
                            for (int i22 = 0; i22 < iZzj13 + 2; i22++) {
                                zze(zzeqVar, zzadwVar);
                            }
                        }
                    } else if (iZzj2 == 0) {
                        zzd(zzeqVar, zzadwVar);
                        iZzj2 = 0;
                    } else {
                        zze(zzeqVar, zzadwVar);
                    }
                    zzeqVar.zzg();
                    if (zzeqVar.zzi()) {
                        i4 = 7;
                        iZzj4 = zzeqVar.zzj(7);
                        for (i10 = 0; i10 < iZzj4; i10++) {
                            zzeqVar.zzh(15);
                        }
                    } else {
                        i4 = 7;
                    }
                } else {
                    i4 = 7;
                    iZzj4 = zzeqVar.zzj(7);
                    while (i10 < iZzj4) {
                        zzeqVar.zzh(15);
                    }
                }
                if (iZzj2 <= 0) {
                    i2 = 5;
                } else {
                    if (zzeqVar.zzi() && !zzg(zzeqVar)) {
                        throw zzat.zzc("Can't parse bitrate DSI.");
                    }
                    if (zzeqVar.zzi()) {
                        zzeqVar.zzm();
                        zzeqVar.zzo(zzeqVar.zzj(16));
                        i2 = 5;
                        int iZzj14 = zzeqVar.zzj(5);
                        for (int i23 = 0; i23 < iZzj14; i23++) {
                            zzeqVar.zzh(3);
                            zzeqVar.zzh(8);
                        }
                    } else {
                        i2 = 5;
                    }
                }
                i = 8;
                zzeqVar.zzm();
                if (iZzj5 == 1) {
                    int iZzc3 = ((iZzc - zzeqVar.zzc()) / 8) - i6;
                    if (iZzj3 < iZzc3) {
                        throw zzat.zzc("pres_bytes is smaller than presentation bytes read.");
                    }
                    zzeqVar.zzo(iZzj3 - iZzc3);
                }
                if (zzadwVar.zza) {
                    i3 = -1;
                    if (zzadwVar.zzb == -1) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 45);
                        sb2.append("Can't determine channel mode of presentation ");
                        sb2.append(i12);
                        throw zzat.zzc(sb2.toString());
                    }
                } else {
                    i3 = -1;
                }
            } else {
                i = 8;
                i2 = 5;
                i3 = -1;
                i4 = 7;
            }
            if (zzadwVar.zza) {
                int i24 = zzadwVar.zzb;
                boolean z2 = zzadwVar.zzd;
                int i25 = zzadwVar.zze;
                switch (i24) {
                    case 0:
                        i2 = 1;
                        break;
                    case 1:
                        i2 = 2;
                        break;
                    case 2:
                        i2 = 3;
                        break;
                    case 3:
                        break;
                    case 4:
                        i2 = 6;
                        break;
                    case 5:
                    case 7:
                    case 9:
                        i2 = i4;
                        break;
                    case 6:
                    case 8:
                    case 10:
                        i2 = i;
                        break;
                    case 11:
                        i2 = 11;
                        break;
                    case 12:
                        i2 = 12;
                        break;
                    case 13:
                        i2 = 13;
                        break;
                    case 14:
                        i2 = 14;
                        break;
                    case 15:
                        i2 = 24;
                        break;
                    default:
                        i2 = i3;
                        break;
                }
                if (i24 == 11 || i24 == 12 || i24 == 13 || i24 == 14) {
                    if (!z2) {
                        i2 -= 2;
                    }
                    if (i25 == 0) {
                        i2 -= 4;
                    } else if (i25 == 1) {
                        i2 -= 2;
                    }
                }
            } else {
                int i26 = zzadwVar.zzc;
                if (i26 > 0) {
                    i2 = i26 + 1;
                    if (zzadwVar.zzg == 4 && i2 == 17) {
                        i2 = 21;
                    }
                } else {
                    int i27 = zzadwVar.zzg;
                    if (i27 == 0) {
                        i5 = 2;
                    } else if (i27 != 1) {
                        i5 = 2;
                        if (i27 == 2) {
                            i2 = i;
                        } else if (i27 == 3) {
                            i2 = 10;
                        } else if (i27 != 4) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i27).length() + 33);
                            sb3.append("AC-4 level ");
                            sb3.append(i27);
                            sb3.append(" has not been defined.");
                            zzee.zzc("Ac4Util", sb3.toString());
                        } else {
                            i2 = 12;
                        }
                    } else {
                        i2 = 6;
                    }
                    i2 = i5;
                }
            }
            if (i2 <= 0) {
                throw zzat.zzc("Cannot determine channel count of presentation.");
            }
            Object[] objArr = {Integer.valueOf(iZzj6), Integer.valueOf(zzadwVar.zzf), Integer.valueOf(zzadwVar.zzg)};
            String str3 = zzfj.zza;
            String str4 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr);
            zzt zztVar = new zzt();
            zztVar.zza(str);
            zztVar.zzm("audio/ac4");
            zztVar.zzE(i2);
            zztVar.zzF(i11);
            zztVar.zzq(zzqVar);
            zztVar.zze(str2);
            zztVar.zzj(str4);
            return zztVar.zzM();
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    public static zzadx zzb(zzeq zzeqVar) {
        int i;
        int i2;
        int iZzj;
        int iZzj2 = zzeqVar.zzj(16);
        int iZzj3 = zzeqVar.zzj(16);
        if (iZzj3 == 65535) {
            iZzj3 = zzeqVar.zzj(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = iZzj3 + i;
        if (iZzj2 == 44097) {
            i3 += 2;
        }
        int i4 = i3;
        int iZzj4 = zzeqVar.zzj(2);
        int i5 = 0;
        if (iZzj4 == 3) {
            int i6 = 0;
            while (true) {
                iZzj = i6 + zzeqVar.zzj(2);
                if (!zzeqVar.zzi()) {
                    break;
                }
                i6 = (iZzj + 1) << 2;
            }
            iZzj4 = iZzj + 3;
        }
        int i7 = iZzj4;
        int iZzj5 = zzeqVar.zzj(10);
        if (zzeqVar.zzi() && zzeqVar.zzj(3) > 0) {
            zzeqVar.zzh(2);
        }
        int i8 = true != zzeqVar.zzi() ? 44100 : 48000;
        int iZzj6 = zzeqVar.zzj(4);
        if (i8 == 44100 && iZzj6 == 13) {
            i2 = zzb[13];
        } else {
            if (i8 == 48000 && iZzj6 < 14) {
                i5 = zzb[iZzj6];
                int i9 = iZzj5 % 5;
                if (i9 == 1) {
                    if (iZzj6 != 3 || iZzj6 == 8) {
                        i5++;
                    }
                } else if (i9 != 2) {
                    if (i9 != 3) {
                        if (i9 == 4 && (iZzj6 == 3 || iZzj6 == 8 || iZzj6 == 11)) {
                            i5++;
                        }
                    } else if (iZzj6 != 3) {
                        i5++;
                    } else {
                        i5++;
                    }
                } else if (iZzj6 == 8 || iZzj6 == 11) {
                    i5++;
                }
            }
            i2 = i5;
        }
        return new zzadx(i7, 2, i8, i4, i2, null);
    }

    public static void zzc(int i, zzer zzerVar) {
        zzerVar.zza(7);
        byte[] bArrZzi = zzerVar.zzi();
        bArrZzi[0] = -84;
        bArrZzi[1] = 64;
        bArrZzi[2] = -1;
        bArrZzi[3] = -1;
        bArrZzi[4] = (byte) ((i >> 16) & 255);
        bArrZzi[5] = (byte) ((i >> 8) & 255);
        bArrZzi[6] = (byte) (i & 255);
    }

    private static void zzd(zzeq zzeqVar, zzadw zzadwVar) throws zzat {
        int iZzj = zzeqVar.zzj(5);
        zzeqVar.zzh(2);
        if (zzeqVar.zzi()) {
            zzeqVar.zzh(5);
        }
        if (iZzj >= 7 && iZzj <= 10) {
            zzeqVar.zzg();
        }
        if (zzeqVar.zzi()) {
            int iZzj2 = zzeqVar.zzj(3);
            if (zzadwVar.zzb == -1 && iZzj >= 0 && iZzj <= 15 && (iZzj2 == 0 || iZzj2 == 1)) {
                zzadwVar.zzb = iZzj;
            }
            if (zzeqVar.zzi()) {
                zzf(zzeqVar);
            }
        }
    }

    private static void zze(zzeq zzeqVar, zzadw zzadwVar) throws zzat {
        zzeqVar.zzh(2);
        boolean zZzi = zzeqVar.zzi();
        int iZzj = zzeqVar.zzj(8);
        for (int i = 0; i < iZzj; i++) {
            zzeqVar.zzh(2);
            if (zzeqVar.zzi()) {
                zzeqVar.zzh(5);
            }
            if (zZzi) {
                zzeqVar.zzh(24);
            } else {
                if (zzeqVar.zzi()) {
                    if (!zzeqVar.zzi()) {
                        zzeqVar.zzh(4);
                    }
                    zzadwVar.zzc = zzeqVar.zzj(6) + 1;
                }
                zzeqVar.zzh(4);
            }
        }
        if (zzeqVar.zzi()) {
            zzeqVar.zzh(3);
            if (zzeqVar.zzi()) {
                zzf(zzeqVar);
            }
        }
    }

    private static void zzf(zzeq zzeqVar) throws zzat {
        int iZzj = zzeqVar.zzj(6);
        if (iZzj < 2 || iZzj > 42) {
            throw zzat.zzc(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iZzj)));
        }
        zzeqVar.zzh(iZzj * 8);
    }

    private static boolean zzg(zzeq zzeqVar) {
        if (zzeqVar.zzc() < 66) {
            return false;
        }
        zzeqVar.zzh(66);
        return true;
    }
}
