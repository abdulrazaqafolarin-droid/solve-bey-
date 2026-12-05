package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
@SuppressLint({"InlinedApi"})
public final class zzdo {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = {0, 0, 0, 1};
    private static final String[] zzc = {RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, "A", "B", "C"};
    private static final Pattern zzd = Pattern.compile("^\\D?(\\d+)$");

    public static String zza(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static String zzb(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        int i5;
        Object[] objArr = {zzc[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(true != z ? 'L' : 'H'), Integer.valueOf(i4)};
        String str = zzfj.zza;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int i6 = 6;
        while (true) {
            if (i6 <= 0) {
                break;
            }
            int i7 = i6 - 1;
            if (iArr[i7] != 0) {
                break;
            }
            i6 = i7;
        }
        for (i5 = 0; i5 < i6; i5++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i5])));
        }
        return sb.toString();
    }

    public static String zzc(byte[] bArr) {
        int length = bArr.length;
        zzgrc.zzd(length >= 17, "Invalid APV CSD length: %s", length);
        byte b = bArr[0];
        zzgrc.zzd(b == 1, "Invalid APV CSD version: %s", b);
        Object[] objArr = {Integer.valueOf(bArr[5]), Integer.valueOf(bArr[6]), Integer.valueOf(bArr[7])};
        String str = zzfj.zza;
        return String.format(Locale.US, "apv1.apvf%d.apvl%d.apvb%d", objArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:15:0x0056  */
    /* JADX WARN: Code duplicated, block: B:181:0x0326  */
    /* JADX WARN: Code duplicated, block: B:57:0x010e  */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v99 int, still in use, count: 1, list:
  (r1v99 int) from 0x005f: IF  (r1v99 int) != (1567 int)  -> B:18:0x0061 A[HIDDEN]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
    	at jadx.core.utils.InsnRemover.removeAllMarked(InsnRemover.java:276)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:354)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v99 int, still in use, count: 1, list:
  (r1v99 int) from 0x005f: IF  (r1v99 int) != (1567 int)  -> B:18:0x0061 A[HIDDEN]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static Pair zzd(zzv zzvVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Integer numValueOf;
        Integer numValueOf2;
        String str = zzvVar.zzk;
        if (str != null) {
            String[] strArrSplit = str.split("\\.");
            int i9 = 8;
            int i10 = 3;
            int i11 = 2;
            if (!"video/dolby-vision".equals(zzvVar.zzo)) {
                int i12 = 0;
                byte b = -1;
                switch (strArrSplit[0]) {
                    case "s263":
                        String str2 = zzvVar.zzk;
                        Pair pair = new Pair(1, 1);
                        if (strArrSplit.length < 3) {
                            zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: ".concat(String.valueOf(str2)));
                            return pair;
                        }
                        try {
                            return new Pair(Integer.valueOf(Integer.parseInt(strArrSplit[1])), Integer.valueOf(Integer.parseInt(strArrSplit[2])));
                        } catch (NumberFormatException unused) {
                            zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: ".concat(String.valueOf(str2)));
                            return pair;
                        }
                    case "avc1":
                    case "avc2":
                        String str3 = zzvVar.zzk;
                        int length = strArrSplit.length;
                        if (length < 2) {
                            zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: ".concat(String.valueOf(str3)));
                            break;
                        } else {
                            try {
                                if (strArrSplit[1].length() == 6) {
                                    i = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                                    i2 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                                } else if (length < 3) {
                                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 37);
                                    sb.append("Ignoring malformed AVC codec string: ");
                                    sb.append(str3);
                                    zzee.zzc("CodecSpecificDataUtil", sb.toString());
                                } else {
                                    i = Integer.parseInt(strArrSplit[1]);
                                    i2 = Integer.parseInt(strArrSplit[2]);
                                }
                                if (i == 66) {
                                    i11 = 1;
                                } else if (i != 77) {
                                    if (i == 88) {
                                        i11 = 4;
                                    } else if (i == 100) {
                                        i11 = 8;
                                    } else if (i == 110) {
                                        i11 = 16;
                                    } else if (i != 122) {
                                        i11 = i != 244 ? -1 : 64;
                                    } else {
                                        i11 = 32;
                                    }
                                }
                                if (i11 == -1) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 21);
                                    sb2.append("Unknown AVC profile: ");
                                    sb2.append(i);
                                    zzee.zzc("CodecSpecificDataUtil", sb2.toString());
                                } else {
                                    switch (i2) {
                                        case 10:
                                            i3 = 1;
                                            break;
                                        case 11:
                                            i3 = 4;
                                            break;
                                        case 12:
                                            i3 = 8;
                                            break;
                                        case 13:
                                            i3 = 16;
                                            break;
                                        default:
                                            switch (i2) {
                                                case 20:
                                                    i3 = 32;
                                                    break;
                                                case 21:
                                                    i3 = 64;
                                                    break;
                                                case 22:
                                                    i3 = UserVerificationMethods.USER_VERIFY_PATTERN;
                                                    break;
                                                default:
                                                    switch (i2) {
                                                        case 30:
                                                            i3 = UserVerificationMethods.USER_VERIFY_HANDPRINT;
                                                            break;
                                                        case 31:
                                                            i3 = 512;
                                                            break;
                                                        case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                                                            i3 = 1024;
                                                            break;
                                                        default:
                                                            switch (i2) {
                                                                case 40:
                                                                    i3 = 2048;
                                                                    break;
                                                                case 41:
                                                                    i3 = 4096;
                                                                    break;
                                                                case 42:
                                                                    i3 = 8192;
                                                                    break;
                                                                default:
                                                                    switch (i2) {
                                                                        case 50:
                                                                            i3 = 16384;
                                                                            break;
                                                                        case 51:
                                                                            i3 = 32768;
                                                                            break;
                                                                        case 52:
                                                                            i3 = 65536;
                                                                            break;
                                                                        default:
                                                                            i3 = -1;
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    if (i3 != -1) {
                                        return new Pair(Integer.valueOf(i11), Integer.valueOf(i3));
                                    }
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 19);
                                    sb3.append("Unknown AVC level: ");
                                    sb3.append(i2);
                                    zzee.zzc("CodecSpecificDataUtil", sb3.toString());
                                }
                            } catch (NumberFormatException unused2) {
                                zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: ".concat(String.valueOf(str3)));
                            }
                            break;
                        }
                        break;
                    case "vp09":
                        String str4 = zzvVar.zzk;
                        if (strArrSplit.length < 3) {
                            zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str4)));
                            break;
                        } else {
                            try {
                                int i13 = Integer.parseInt(strArrSplit[1]);
                                int i14 = Integer.parseInt(strArrSplit[2]);
                                if (i13 == 0) {
                                    i4 = 1;
                                } else if (i13 == 1) {
                                    i4 = 2;
                                } else if (i13 != 2) {
                                    i4 = i13 != 3 ? -1 : 8;
                                } else {
                                    i4 = 4;
                                }
                                if (i4 == -1) {
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(i13).length() + 21);
                                    sb4.append("Unknown VP9 profile: ");
                                    sb4.append(i13);
                                    zzee.zzc("CodecSpecificDataUtil", sb4.toString());
                                } else {
                                    if (i14 == 10) {
                                        i11 = 1;
                                    } else if (i14 != 11) {
                                        if (i14 == 20) {
                                            i11 = 4;
                                        } else if (i14 == 21) {
                                            i11 = 8;
                                        } else if (i14 == 30) {
                                            i11 = 16;
                                        } else if (i14 == 31) {
                                            i11 = 32;
                                        } else if (i14 == 40) {
                                            i11 = 64;
                                        } else if (i14 == 41) {
                                            i11 = UserVerificationMethods.USER_VERIFY_PATTERN;
                                        } else if (i14 == 50) {
                                            i11 = UserVerificationMethods.USER_VERIFY_HANDPRINT;
                                        } else if (i14 != 51) {
                                            switch (i14) {
                                                case 60:
                                                    i11 = 2048;
                                                    break;
                                                case 61:
                                                    i11 = 4096;
                                                    break;
                                                case 62:
                                                    i11 = 8192;
                                                    break;
                                                default:
                                                    i11 = -1;
                                                    break;
                                            }
                                        } else {
                                            i11 = 512;
                                        }
                                    }
                                    if (i11 != -1) {
                                        return new Pair(Integer.valueOf(i4), Integer.valueOf(i11));
                                    }
                                    StringBuilder sb5 = new StringBuilder(String.valueOf(i14).length() + 19);
                                    sb5.append("Unknown VP9 level: ");
                                    sb5.append(i14);
                                    zzee.zzc("CodecSpecificDataUtil", sb5.toString());
                                }
                            } catch (NumberFormatException unused3) {
                                zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str4)));
                            }
                            break;
                        }
                        break;
                    case "hev1":
                    case "hvc1":
                        return zze(zzvVar.zzk, strArrSplit, zzvVar.zzE);
                    case "av01":
                        String str5 = zzvVar.zzk;
                        zzi zziVar = zzvVar.zzE;
                        if (strArrSplit.length < 4) {
                            zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str5)));
                            break;
                        } else {
                            try {
                                int i15 = Integer.parseInt(strArrSplit[1]);
                                int i16 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                                int i17 = Integer.parseInt(strArrSplit[3]);
                                if (i15 != 0) {
                                    StringBuilder sb6 = new StringBuilder(String.valueOf(i15).length() + 21);
                                    sb6.append("Unknown AV1 profile: ");
                                    sb6.append(i15);
                                    zzee.zzc("CodecSpecificDataUtil", sb6.toString());
                                } else {
                                    if (i17 == 8) {
                                        i5 = 1;
                                    } else if (i17 != 10) {
                                        StringBuilder sb7 = new StringBuilder(String.valueOf(i17).length() + 23);
                                        sb7.append("Unknown AV1 bit depth: ");
                                        sb7.append(i17);
                                        zzee.zzc("CodecSpecificDataUtil", sb7.toString());
                                    } else {
                                        i5 = (zziVar == null || !(zziVar.zze != null || (i6 = zziVar.zzd) == 7 || i6 == 6)) ? 2 : 4096;
                                    }
                                    switch (i16) {
                                        case 0:
                                            i11 = 1;
                                            break;
                                        case 1:
                                            break;
                                        case 2:
                                            i11 = 4;
                                            break;
                                        case 3:
                                            i11 = 8;
                                            break;
                                        case 4:
                                            i11 = 16;
                                            break;
                                        case 5:
                                            i11 = 32;
                                            break;
                                        case 6:
                                            i11 = 64;
                                            break;
                                        case 7:
                                            i11 = UserVerificationMethods.USER_VERIFY_PATTERN;
                                            break;
                                        case 8:
                                            i11 = UserVerificationMethods.USER_VERIFY_HANDPRINT;
                                            break;
                                        case 9:
                                            i11 = 512;
                                            break;
                                        case 10:
                                            i11 = 1024;
                                            break;
                                        case 11:
                                            i11 = 2048;
                                            break;
                                        case 12:
                                            i11 = 4096;
                                            break;
                                        case 13:
                                            i11 = 8192;
                                            break;
                                        case 14:
                                            i11 = 16384;
                                            break;
                                        case 15:
                                            i11 = 32768;
                                            break;
                                        case 16:
                                            i11 = 65536;
                                            break;
                                        case 17:
                                            i11 = 131072;
                                            break;
                                        case 18:
                                            i11 = 262144;
                                            break;
                                        case 19:
                                            i11 = 524288;
                                            break;
                                        case 20:
                                            i11 = 1048576;
                                            break;
                                        case 21:
                                            i11 = 2097152;
                                            break;
                                        case 22:
                                            i11 = 4194304;
                                            break;
                                        case ConnectionResult.API_DISABLED /* 23 */:
                                            i11 = 8388608;
                                            break;
                                        default:
                                            i11 = -1;
                                            break;
                                    }
                                    if (i11 != -1) {
                                        return new Pair(Integer.valueOf(i5), Integer.valueOf(i11));
                                    }
                                    StringBuilder sb8 = new StringBuilder(String.valueOf(i16).length() + 19);
                                    sb8.append("Unknown AV1 level: ");
                                    sb8.append(i16);
                                    zzee.zzc("CodecSpecificDataUtil", sb8.toString());
                                }
                            } catch (NumberFormatException unused4) {
                                zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str5)));
                            }
                            break;
                        }
                        break;
                    case "apv1":
                        String str6 = zzvVar.zzk;
                        if (strArrSplit.length < 4) {
                            zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed APV codec string: ".concat(String.valueOf(str6)));
                            break;
                        } else {
                            try {
                                int i18 = Integer.parseInt(strArrSplit[1].substring(4));
                                int i19 = Integer.parseInt(strArrSplit[2].substring(4));
                                int i20 = Integer.parseInt(strArrSplit[3].substring(4));
                                if (i18 != 33) {
                                    if (i18 != 44) {
                                        StringBuilder sb9 = new StringBuilder(String.valueOf(i18).length() + 30);
                                        sb9.append("Ignoring invalid APV profile: ");
                                        sb9.append(i18);
                                        zzee.zzc("CodecSpecificDataUtil", sb9.toString());
                                    } else {
                                        i7 = 8192;
                                    }
                                    break;
                                } else {
                                    i7 = 1;
                                }
                                int i21 = i19 / 30;
                                int i22 = i21 + i21;
                                if (i19 % 30 == 0) {
                                    i22--;
                                }
                                return new Pair(Integer.valueOf(i7), Integer.valueOf((UserVerificationMethods.USER_VERIFY_HANDPRINT << (i22 - 1)) | (1 << i20)));
                            } catch (NumberFormatException e) {
                                zzee.zzd("CodecSpecificDataUtil", "Ignoring malformed APV codec string: ".concat(String.valueOf(str6)), e);
                            }
                            break;
                        }
                        break;
                    case "mp4a":
                        String str7 = zzvVar.zzk;
                        if (strArrSplit.length != 3) {
                            zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str7)));
                            break;
                        } else {
                            try {
                                if ("audio/mp4a-latm".equals(zzas.zze(Integer.parseInt(strArrSplit[1], 16)))) {
                                    int i23 = Integer.parseInt(strArrSplit[2]);
                                    if (i23 == 17) {
                                        i10 = 17;
                                    } else if (i23 == 20) {
                                        i10 = 20;
                                    } else if (i23 == 23) {
                                        i10 = 23;
                                    } else if (i23 == 29) {
                                        i10 = 29;
                                    } else if (i23 == 39) {
                                        i10 = 39;
                                    } else if (i23 != 42) {
                                        switch (i23) {
                                            case 1:
                                                i10 = 1;
                                                break;
                                            case 2:
                                                i10 = 2;
                                                break;
                                            case 3:
                                                break;
                                            case 4:
                                                i10 = 4;
                                                break;
                                            case 5:
                                                i10 = 5;
                                                break;
                                            case 6:
                                                i10 = 6;
                                                break;
                                            default:
                                                i10 = -1;
                                                break;
                                        }
                                    } else {
                                        i10 = 42;
                                    }
                                    if (i10 != -1) {
                                        return new Pair(Integer.valueOf(i10), 0);
                                    }
                                }
                            } catch (NumberFormatException unused5) {
                                zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str7)));
                            }
                            break;
                        }
                        break;
                    case "ac-4":
                        String str8 = zzvVar.zzk;
                        if (strArrSplit.length != 4) {
                            zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: ".concat(String.valueOf(str8)));
                            break;
                        } else {
                            try {
                                int i24 = Integer.parseInt(strArrSplit[1]);
                                int i25 = Integer.parseInt(strArrSplit[2]);
                                int i26 = Integer.parseInt(strArrSplit[3]);
                                if (i24 != 0) {
                                    if (i24 != 1) {
                                        if (i24 != 2) {
                                            i8 = -1;
                                            i12 = i25;
                                        } else if (i25 == 1) {
                                            i8 = 1026;
                                            i12 = 1;
                                        } else if (i25 == 2) {
                                            i8 = 1028;
                                            i12 = 2;
                                        } else {
                                            i8 = -1;
                                            i12 = i25;
                                        }
                                    } else if (i25 == 0) {
                                        i8 = 513;
                                    } else if (i25 == 1) {
                                        i8 = 514;
                                        i12 = 1;
                                    } else {
                                        i8 = -1;
                                        i12 = i25;
                                    }
                                } else if (i25 == 0) {
                                    i8 = 257;
                                } else {
                                    i8 = -1;
                                    i12 = i25;
                                }
                                if (i8 == -1) {
                                    StringBuilder sb10 = new StringBuilder(String.valueOf(i24).length() + 23 + String.valueOf(i12).length());
                                    sb10.append("Unknown AC-4 profile: ");
                                    sb10.append(i24);
                                    sb10.append(".");
                                    sb10.append(i12);
                                    zzee.zzc("CodecSpecificDataUtil", sb10.toString());
                                } else {
                                    if (i26 == 0) {
                                        i9 = 1;
                                    } else if (i26 == 1) {
                                        i9 = 2;
                                    } else if (i26 == 2) {
                                        i9 = 4;
                                    } else if (i26 != 3) {
                                        i9 = i26 != 4 ? -1 : 16;
                                    }
                                    if (i9 != -1) {
                                        return new Pair(Integer.valueOf(i8), Integer.valueOf(i9));
                                    }
                                    StringBuilder sb11 = new StringBuilder(String.valueOf(i26).length() + 20);
                                    sb11.append("Unknown AC-4 level: ");
                                    sb11.append(i26);
                                    zzee.zzc("CodecSpecificDataUtil", sb11.toString());
                                }
                            } catch (NumberFormatException unused6) {
                                zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: ".concat(String.valueOf(str8)));
                            }
                            break;
                        }
                        break;
                    case "iamf":
                        if (strArrSplit.length < 4) {
                            zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed IAMF codec string: ".concat(str));
                            break;
                        } else {
                            try {
                                int i27 = 1 << (Integer.parseInt(strArrSplit[1]) + 16);
                                String str9 = strArrSplit[3];
                                switch (str9.hashCode()) {
                                    case 2464863:
                                        if (str9.equals("Opus")) {
                                            b = 0;
                                        }
                                        break;
                                    case 3114792:
                                        if (str9.equals("fLaC")) {
                                            b = 2;
                                        }
                                        break;
                                    case 3238865:
                                        if (str9.equals("ipcm")) {
                                            b = 3;
                                        }
                                        break;
                                    case 3356560:
                                        if (str9.equals("mp4a")) {
                                            b = 1;
                                        }
                                        break;
                                }
                                if (b != 0) {
                                    if (b == 1) {
                                        i9 = 2;
                                    } else if (b == 2) {
                                        i9 = 4;
                                    } else if (b != 3) {
                                        zzee.zzc("CodecSpecificDataUtil", "Ignoring unknown codec identifier for IAMF auxiliary profile: ".concat(str9));
                                    }
                                    break;
                                } else {
                                    i9 = 1;
                                }
                                return new Pair(Integer.valueOf(i27 | 16777216 | i9), 0);
                            } catch (NumberFormatException e2) {
                                zzee.zzd("CodecSpecificDataUtil", "Ignoring malformed primary profile in IAMF codec string: ".concat(String.valueOf(strArrSplit[1])), e2);
                            }
                            break;
                        }
                        break;
                }
            } else if (strArrSplit.length < 3) {
                zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: ".concat(str));
            } else {
                Matcher matcher = zzd.matcher(strArrSplit[1]);
                if (matcher.matches()) {
                    String strGroup = matcher.group(1);
                    if (strGroup != null) {
                        if (strGroup.hashCode() != 1567) {
                            switch (strGroup) {
                                case "00":
                                    numValueOf = 1;
                                    break;
                                case "01":
                                    numValueOf = 2;
                                    break;
                                case "02":
                                    numValueOf = 4;
                                    break;
                                case "03":
                                    numValueOf = 8;
                                    break;
                                case "04":
                                    numValueOf = 16;
                                    break;
                                case "05":
                                    numValueOf = 32;
                                    break;
                                case "06":
                                    numValueOf = 64;
                                    break;
                                case "07":
                                    numValueOf = Integer.valueOf(UserVerificationMethods.USER_VERIFY_PATTERN);
                                    break;
                                case "08":
                                    numValueOf = Integer.valueOf(UserVerificationMethods.USER_VERIFY_HANDPRINT);
                                    break;
                                case "09":
                                    numValueOf = 512;
                                    break;
                                default:
                                    numValueOf = null;
                                    break;
                            }
                        } else if (strGroup.equals("10")) {
                            numValueOf = Integer.valueOf(UserVerificationMethods.USER_VERIFY_ALL);
                        } else {
                            numValueOf = null;
                        }
                    } else {
                        numValueOf = null;
                    }
                    if (numValueOf == null) {
                        zzee.zzc("CodecSpecificDataUtil", "Unknown Dolby Vision profile string: ".concat(String.valueOf(strGroup)));
                    } else {
                        String str10 = strArrSplit[2];
                        if (str10 != null) {
                            str10.hashCode();
                            switch (str10) {
                                case "01":
                                    numValueOf2 = 1;
                                    break;
                                case "02":
                                    numValueOf2 = 2;
                                    break;
                                case "03":
                                    numValueOf2 = 4;
                                    break;
                                case "04":
                                    numValueOf2 = 8;
                                    break;
                                case "05":
                                    numValueOf2 = 16;
                                    break;
                                case "06":
                                    numValueOf2 = 32;
                                    break;
                                case "07":
                                    numValueOf2 = 64;
                                    break;
                                case "08":
                                    numValueOf2 = Integer.valueOf(UserVerificationMethods.USER_VERIFY_PATTERN);
                                    break;
                                case "09":
                                    numValueOf2 = Integer.valueOf(UserVerificationMethods.USER_VERIFY_HANDPRINT);
                                    break;
                                default:
                                    switch (str10) {
                                        case 1567:
                                            if (!str10.equals("10")) {
                                                numValueOf2 = null;
                                            } else {
                                                numValueOf2 = 512;
                                            }
                                            break;
                                        case 1568:
                                            if (!str10.equals("11")) {
                                                numValueOf2 = null;
                                            } else {
                                                numValueOf2 = Integer.valueOf(UserVerificationMethods.USER_VERIFY_ALL);
                                            }
                                            break;
                                        case 1569:
                                            if (!str10.equals("12")) {
                                                numValueOf2 = null;
                                            } else {
                                                numValueOf2 = 2048;
                                            }
                                            break;
                                        case 1570:
                                            if (!str10.equals("13")) {
                                                numValueOf2 = null;
                                            } else {
                                                numValueOf2 = 4096;
                                            }
                                            break;
                                        default:
                                            numValueOf2 = null;
                                            break;
                                    }
                            }
                        } else {
                            numValueOf2 = null;
                        }
                        if (numValueOf2 != null) {
                            return new Pair(numValueOf, numValueOf2);
                        }
                        zzee.zzc("CodecSpecificDataUtil", "Unknown Dolby Vision level string: ".concat(String.valueOf(str10)));
                    }
                } else {
                    zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: ".concat(str));
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:107:0x0196  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    @Nullable
    public static Pair zze(String str, String[] strArr, @Nullable zzi zziVar) {
        int i;
        Integer numValueOf;
        if (strArr.length < 4) {
            zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        Matcher matcher = zzd.matcher(strArr[1]);
        if (!matcher.matches()) {
            zzee.zzc("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        String strGroup = matcher.group(1);
        if ("1".equals(strGroup)) {
            i = 1;
        } else if ("2".equals(strGroup)) {
            i = (zziVar == null || zziVar.zzd != 6) ? 2 : 4096;
        } else {
            if (!"6".equals(strGroup)) {
                zzee.zzc("CodecSpecificDataUtil", "Unknown HEVC profile string: ".concat(String.valueOf(strGroup)));
                return null;
            }
            i = 6;
        }
        String str2 = strArr[3];
        if (str2 != null) {
            switch (str2) {
                case "L30":
                    numValueOf = 1;
                    break;
                case "L60":
                    numValueOf = 4;
                    break;
                case "L63":
                    numValueOf = 16;
                    break;
                case "L90":
                    numValueOf = 64;
                    break;
                case "L93":
                    numValueOf = Integer.valueOf(UserVerificationMethods.USER_VERIFY_HANDPRINT);
                    break;
                case "L120":
                    numValueOf = Integer.valueOf(UserVerificationMethods.USER_VERIFY_ALL);
                    break;
                case "L123":
                    numValueOf = 4096;
                    break;
                case "L150":
                    numValueOf = 16384;
                    break;
                case "L153":
                    numValueOf = 65536;
                    break;
                case "L156":
                    numValueOf = 262144;
                    break;
                case "L180":
                    numValueOf = 1048576;
                    break;
                case "L183":
                    numValueOf = 4194304;
                    break;
                case "L186":
                    numValueOf = 16777216;
                    break;
                case "H30":
                    numValueOf = 2;
                    break;
                case "H60":
                    numValueOf = 8;
                    break;
                case "H63":
                    numValueOf = 32;
                    break;
                case "H90":
                    numValueOf = Integer.valueOf(UserVerificationMethods.USER_VERIFY_PATTERN);
                    break;
                case "H93":
                    numValueOf = 512;
                    break;
                case "H120":
                    numValueOf = 2048;
                    break;
                case "H123":
                    numValueOf = 8192;
                    break;
                case "H150":
                    numValueOf = 32768;
                    break;
                case "H153":
                    numValueOf = 131072;
                    break;
                case "H156":
                    numValueOf = 524288;
                    break;
                case "H180":
                    numValueOf = 2097152;
                    break;
                case "H183":
                    numValueOf = 8388608;
                    break;
                case "H186":
                    numValueOf = 33554432;
                    break;
                default:
                    numValueOf = null;
                    break;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return new Pair(Integer.valueOf(i), numValueOf);
        }
        zzee.zzc("CodecSpecificDataUtil", "Unknown HEVC level string: ".concat(String.valueOf(str2)));
        return null;
    }

    public static byte[] zzf(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2 + 4];
        System.arraycopy(zzb, 0, bArr2, 0, 4);
        System.arraycopy(bArr, i, bArr2, 4, i2);
        return bArr2;
    }
}
