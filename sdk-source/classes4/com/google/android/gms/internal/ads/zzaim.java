package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzaim {
    public static final zzaij zza = zzaik.zza;

    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:52:0x0118  */
    /* JADX WARN: Code duplicated, block: B:58:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0112 A[SYNTHETIC] */
    @Nullable
    public static final zzap zza(byte[] bArr, int i, zzaij zzaijVar, zzahw zzahwVar) {
        boolean z;
        zzail zzailVar;
        int i2;
        boolean zZzb;
        int iZzc;
        zzain zzainVarZzc;
        ArrayList arrayList = new ArrayList();
        zzer zzerVar = new zzer(bArr, i);
        boolean z2 = false;
        if (zzerVar.zzd() < 10) {
            zzee.zzc("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iZzx = zzerVar.zzx();
            if (iZzx == 4801587) {
                int iZzs = zzerVar.zzs();
                zzerVar.zzk(1);
                int iZzs2 = zzerVar.zzs();
                int iZzG = zzerVar.zzG();
                if (iZzs != 2) {
                    if (iZzs == 3) {
                        if ((iZzs2 & 64) != 0) {
                            int iZzB = zzerVar.zzB();
                            zzerVar.zzk(iZzB);
                            iZzG -= iZzB + 4;
                        }
                    } else if (iZzs == 4) {
                        if ((iZzs2 & 64) != 0) {
                            int iZzG2 = zzerVar.zzG();
                            zzerVar.zzk(iZzG2 - 4);
                            iZzG -= iZzG2;
                        }
                        if ((iZzs2 & 16) != 0) {
                            iZzG -= 10;
                        }
                    } else {
                        StringBuilder sb = new StringBuilder(String.valueOf(iZzs).length() + 46);
                        sb.append("Skipped ID3 tag with unsupported majorVersion=");
                        sb.append(iZzs);
                        zzee.zzc("Id3Decoder", sb.toString());
                    }
                    if (iZzs < 4) {
                        z = false;
                    } else {
                        z = false;
                    }
                    zzailVar = new zzail(iZzs, z, iZzG);
                } else if ((iZzs2 & 64) != 0) {
                    zzee.zzc("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iZzs < 4 || (iZzs2 & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    zzailVar = new zzail(iZzs, z, iZzG);
                }
                if (zzailVar == null) {
                    return null;
                }
                int iZzg = zzerVar.zzg();
                i2 = zzailVar.zza() == 2 ? 6 : 10;
                zZzb = zzailVar.zzb();
                iZzc = zzailVar.zzc();
                if (zZzb) {
                    iZzc = zze(zzerVar, zzailVar.zzc());
                }
                zzerVar.zzf(iZzg + iZzc);
                if (!zzb(zzerVar, zzailVar.zza(), i2, false)) {
                    if (zzailVar.zza() == 4 || !zzb(zzerVar, 4, i2, true)) {
                        int iZza = zzailVar.zza();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iZza).length() + 45);
                        sb2.append("Failed to validate ID3 tag with majorVersion=");
                        sb2.append(iZza);
                        zzee.zzc("Id3Decoder", sb2.toString());
                        return null;
                    }
                    z2 = true;
                }
                while (zzerVar.zzd() >= i2) {
                    zzainVarZzc = zzc(zzailVar.zza(), zzerVar, z2, i2, zzaijVar);
                    if (zzainVarZzc != null) {
                        arrayList.add(zzainVarZzc);
                    }
                }
                return new zzap(arrayList);
            }
            zzee.zzc("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iZzx))));
        }
        zzailVar = null;
        if (zzailVar == null) {
            return null;
        }
        int iZzg2 = zzerVar.zzg();
        if (zzailVar.zza() == 2) {
        }
        zZzb = zzailVar.zzb();
        iZzc = zzailVar.zzc();
        if (zZzb) {
            iZzc = zze(zzerVar, zzailVar.zzc());
        }
        zzerVar.zzf(iZzg2 + iZzc);
        if (!zzb(zzerVar, zzailVar.zza(), i2, false)) {
            if (zzailVar.zza() == 4) {
            }
            int iZza2 = zzailVar.zza();
            StringBuilder sb3 = new StringBuilder(String.valueOf(iZza2).length() + 45);
            sb3.append("Failed to validate ID3 tag with majorVersion=");
            sb3.append(iZza2);
            zzee.zzc("Id3Decoder", sb3.toString());
            return null;
        }
        while (zzerVar.zzd() >= i2) {
            zzainVarZzc = zzc(zzailVar.zza(), zzerVar, z2, i2, zzaijVar);
            if (zzainVarZzc != null) {
                arrayList.add(zzainVarZzc);
            }
        }
        return new zzap(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006d A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0008, B:7:0x0015, B:20:0x0040, B:23:0x004b, B:25:0x006d, B:29:0x0073, B:41:0x008f, B:42:0x0091, B:45:0x0097, B:48:0x00a1, B:31:0x007d, B:35:0x0084, B:10:0x0025), top: B:54:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x007d A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0008, B:7:0x0015, B:20:0x0040, B:23:0x004b, B:25:0x006d, B:29:0x0073, B:41:0x008f, B:42:0x0091, B:45:0x0097, B:48:0x00a1, B:31:0x007d, B:35:0x0084, B:10:0x0025), top: B:54:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x0089  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0008, B:7:0x0015, B:20:0x0040, B:23:0x004b, B:25:0x006d, B:29:0x0073, B:41:0x008f, B:42:0x0091, B:45:0x0097, B:48:0x00a1, B:31:0x007d, B:35:0x0084, B:10:0x0025), top: B:54:0x0008 }] */
    private static boolean zzb(zzer zzerVar, int i, int i2, boolean z) {
        boolean z2;
        int iZzx;
        long jZzx;
        int iZzt;
        int i3;
        int iZzg = zzerVar.zzg();
        while (true) {
            try {
                z2 = true;
                z2 = true;
                int i4 = 1;
                int i5 = 1;
                if (zzerVar.zzd() >= i2) {
                    if (i >= 3) {
                        iZzx = zzerVar.zzB();
                        jZzx = zzerVar.zzz();
                        iZzt = zzerVar.zzt();
                    } else {
                        iZzx = zzerVar.zzx();
                        jZzx = zzerVar.zzx();
                        iZzt = 0;
                    }
                    if (iZzx != 0 || jZzx != 0 || iZzt != 0) {
                        if (i != 4 || z) {
                            if (i == 4) {
                                if ((iZzt & 64) != 0) {
                                    i4 = 0;
                                }
                                int i6 = i4;
                                i5 = iZzt & 1;
                                i3 = i6;
                            } else if (i == 3) {
                                if ((iZzt & 32) != 0) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if ((iZzt & UserVerificationMethods.USER_VERIFY_PATTERN) != 0) {
                                    i5 = 0;
                                }
                            } else {
                                i3 = 0;
                                i5 = 0;
                            }
                            if (i5 != 0) {
                                i3 += 4;
                            }
                            if (jZzx >= i3 && zzerVar.zzd() >= jZzx) {
                                zzerVar.zzk((int) jZzx);
                            }
                        } else if ((8421504 & jZzx) == 0) {
                            long j = ((jZzx >> 16) & 255) << 14;
                            jZzx = ((jZzx >> 24) << 21) | j | (jZzx & 255) | (((jZzx >> 8) & 255) << 7);
                            if (i == 4) {
                                if ((iZzt & 64) != 0) {
                                    i4 = 0;
                                }
                                int i7 = i4;
                                i5 = iZzt & 1;
                                i3 = i7;
                            } else if (i == 3) {
                                if ((iZzt & 32) != 0) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if ((iZzt & UserVerificationMethods.USER_VERIFY_PATTERN) != 0) {
                                    i5 = 0;
                                }
                            } else {
                                i3 = 0;
                                i5 = 0;
                            }
                            if (i5 != 0) {
                                i3 += 4;
                            }
                            if (jZzx >= i3) {
                                zzerVar.zzk((int) jZzx);
                            }
                        }
                        z2 = false;
                        break;
                    }
                    break;
                }
                break;
            } catch (Throwable th) {
                zzerVar.zzh(iZzg);
                throw th;
            }
        }
        zzerVar.zzh(iZzg);
        return z2;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 15811. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @androidx.annotation.Nullable
    private static com.google.android.gms.internal.ads.zzain zzc(int r35, com.google.android.gms.internal.ads.zzer r36, boolean r37, int r38, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzaij r39) {
        /*
            Method dump skipped, instruction units count: 1581
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaim.zzc(int, com.google.android.gms.internal.ads.zzer, boolean, int, com.google.android.gms.internal.ads.zzaij):com.google.android.gms.internal.ads.zzain");
    }

    private static zzguf zzd(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return zzguf.zzj(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        }
        int i3 = zzguf.zzd;
        zzguc zzgucVar = new zzguc();
        int iZzh = zzh(bArr, i2, i);
        while (i2 < iZzh) {
            zzgucVar.zzf(new String(bArr, i2, iZzh - i2, zzf(i)));
            i2 = zzj(i) + iZzh;
            iZzh = zzh(bArr, i2, i);
        }
        zzguf zzgufVarZzi = zzgucVar.zzi();
        return zzgufVarZzi.isEmpty() ? zzguf.zzj(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED) : zzgufVarZzi;
    }

    private static int zze(zzer zzerVar, int i) {
        byte[] bArrZzi = zzerVar.zzi();
        int iZzg = zzerVar.zzg();
        int i2 = iZzg;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iZzg + i) {
                return i;
            }
            if ((bArrZzi[i2] & 255) == 255 && bArrZzi[i3] == 0) {
                System.arraycopy(bArrZzi, i2 + 2, bArrZzi, i3, (i - (i2 - iZzg)) - 2);
                i--;
            }
            i2 = i3;
        }
    }

    private static Charset zzf(int i) {
        if (i == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i != 2) {
            return i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    private static String zzg(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    private static int zzh(byte[] bArr, int i, int i2) {
        int iZzi = zzi(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return iZzi;
        }
        while (true) {
            int length = bArr.length;
            if (iZzi >= length - 1) {
                return length;
            }
            int i3 = iZzi + 1;
            if ((iZzi - i) % 2 == 0 && bArr[i3] == 0) {
                return iZzi;
            }
            iZzi = zzi(bArr, i3);
        }
    }

    private static int zzi(byte[] bArr, int i) {
        while (true) {
            int length = bArr.length;
            if (i >= length) {
                return length;
            }
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
    }

    private static int zzj(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    private static byte[] zzk(byte[] bArr, int i, int i2) {
        return i2 <= i ? zzfj.zzb : Arrays.copyOfRange(bArr, i, i2);
    }

    private static String zzl(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : new String(bArr, i, i2 - i, charset);
    }
}
