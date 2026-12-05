package com.google.android.gms.internal.ads;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzafc {
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00eb  */
    public static boolean zza(zzer zzerVar, zzafh zzafhVar, int i, zzafb zzafbVar) {
        int iZzn;
        int i2;
        int iZzg = zzerVar.zzg();
        long jZzz = zzerVar.zzz();
        long j = jZzz >>> 16;
        if (j != i) {
            return false;
        }
        boolean z = (j & 1) == 1;
        long j2 = jZzz >> 12;
        long j3 = jZzz >> 8;
        long j4 = jZzz >> 4;
        long j5 = jZzz >> 1;
        long j6 = jZzz & 1;
        int i3 = (int) (j4 & 15);
        if (i3 > 7 ? !(i3 > 10 || zzafhVar.zzg != 2) : i3 == zzafhVar.zzg - 1) {
            int i4 = (int) (j5 & 7);
            if ((i4 == 0 || i4 == zzafhVar.zzi) && j6 != 1 && zzd(zzerVar, zzafhVar, z, zzafbVar)) {
                long j7 = zzafbVar.zza;
                int iZzc = zzc(zzerVar, (int) (j2 & 15));
                long j8 = zzafhVar.zzj;
                boolean z2 = j8 == 0 || j7 + ((long) iZzc) >= j8;
                if (iZzc != -1 && ((z2 || iZzc >= zzafhVar.zza) && iZzc <= zzafhVar.zzb)) {
                    int i5 = zzafhVar.zze;
                    int i6 = (int) (j3 & 15);
                    if (i6 == 0) {
                        if (zzerVar.zzs() == zzfj.zzI(zzerVar.zzi(), iZzg, zzerVar.zzg() - 1, 0)) {
                            if (zzerVar.zzd() != 0) {
                                iZzn = zzerVar.zzn();
                                if ((iZzn & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
                                    i2 = (iZzn & 126) >> 1;
                                    if (i2 < 2) {
                                        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 57);
                                        sb.append("Ignoring frame where first subframe has a reserved type: ");
                                        sb.append(i2);
                                        zzee.zzb("FlacFrameReader", sb.toString());
                                    } else {
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 57);
                                        sb2.append("Ignoring frame where first subframe has a reserved type: ");
                                        sb2.append(i2);
                                        zzee.zzb("FlacFrameReader", sb2.toString());
                                    }
                                }
                            }
                            return true;
                        }
                    } else if (i6 <= 11) {
                        if (i6 == zzafhVar.zzf) {
                            if (zzerVar.zzs() == zzfj.zzI(zzerVar.zzi(), iZzg, zzerVar.zzg() - 1, 0)) {
                                if (zzerVar.zzd() != 0) {
                                    iZzn = zzerVar.zzn();
                                    if ((iZzn & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
                                        i2 = (iZzn & 126) >> 1;
                                        if ((i2 < 2 && i2 <= 7) || (i2 >= 13 && i2 <= 31)) {
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 57);
                                            sb3.append("Ignoring frame where first subframe has a reserved type: ");
                                            sb3.append(i2);
                                            zzee.zzb("FlacFrameReader", sb3.toString());
                                        }
                                    }
                                }
                                return true;
                            }
                        }
                    } else if (i6 == 12) {
                        if (zzerVar.zzs() * 1000 == i5) {
                            if (zzerVar.zzs() == zzfj.zzI(zzerVar.zzi(), iZzg, zzerVar.zzg() - 1, 0)) {
                                if (zzerVar.zzd() != 0) {
                                    iZzn = zzerVar.zzn();
                                    if ((iZzn & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
                                        i2 = (iZzn & 126) >> 1;
                                        if (i2 < 2) {
                                            StringBuilder sb4 = new StringBuilder(String.valueOf(i2).length() + 57);
                                            sb4.append("Ignoring frame where first subframe has a reserved type: ");
                                            sb4.append(i2);
                                            zzee.zzb("FlacFrameReader", sb4.toString());
                                        } else {
                                            StringBuilder sb5 = new StringBuilder(String.valueOf(i2).length() + 57);
                                            sb5.append("Ignoring frame where first subframe has a reserved type: ");
                                            sb5.append(i2);
                                            zzee.zzb("FlacFrameReader", sb5.toString());
                                        }
                                    }
                                }
                                return true;
                            }
                        }
                    } else if (i6 <= 14) {
                        int iZzt = zzerVar.zzt();
                        if (i6 == 14) {
                            iZzt *= 10;
                        }
                        if (iZzt == i5) {
                            if (zzerVar.zzs() == zzfj.zzI(zzerVar.zzi(), iZzg, zzerVar.zzg() - 1, 0)) {
                                if (zzerVar.zzd() != 0) {
                                    iZzn = zzerVar.zzn();
                                    if ((iZzn & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
                                        i2 = (iZzn & 126) >> 1;
                                        if (i2 < 2) {
                                            StringBuilder sb6 = new StringBuilder(String.valueOf(i2).length() + 57);
                                            sb6.append("Ignoring frame where first subframe has a reserved type: ");
                                            sb6.append(i2);
                                            zzee.zzb("FlacFrameReader", sb6.toString());
                                        } else {
                                            StringBuilder sb7 = new StringBuilder(String.valueOf(i2).length() + 57);
                                            sb7.append("Ignoring frame where first subframe has a reserved type: ");
                                            sb7.append(i2);
                                            zzee.zzb("FlacFrameReader", sb7.toString());
                                        }
                                    }
                                }
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static long zzb(zzaev zzaevVar, zzafh zzafhVar) throws IOException {
        zzaevVar.zzl();
        zzaevVar.zzk(1);
        byte[] bArr = new byte[1];
        zzaevVar.zzi(bArr, 0, 1);
        int i = bArr[0] & 1;
        boolean z = 1 == i;
        zzaevVar.zzk(2);
        int i2 = 1 != i ? 6 : 7;
        zzer zzerVar = new zzer(i2);
        zzerVar.zzf(zzaey.zzb(zzaevVar, zzerVar.zzi(), 0, i2));
        zzaevVar.zzl();
        zzafb zzafbVar = new zzafb();
        if (zzd(zzerVar, zzafhVar, z, zzafbVar)) {
            return zzafbVar.zza;
        }
        throw zzat.zzb(null, null);
    }

    public static int zzc(zzer zzerVar, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return zzerVar.zzs() + 1;
            case 7:
                return zzerVar.zzt() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return UserVerificationMethods.USER_VERIFY_HANDPRINT << (i - 8);
            default:
                return -1;
        }
    }

    private static boolean zzd(zzer zzerVar, zzafh zzafhVar, boolean z, zzafb zzafbVar) {
        try {
            long jZzO = zzerVar.zzO();
            if (!z) {
                jZzO *= (long) zzafhVar.zzb;
            }
            long j = zzafhVar.zzj;
            if (j != 0 && jZzO > j) {
                return false;
            }
            zzafbVar.zza = jZzO;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
