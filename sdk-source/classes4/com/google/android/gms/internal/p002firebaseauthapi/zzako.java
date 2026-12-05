package com.google.android.gms.internal.p002firebaseauthapi;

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

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzako<T> implements zzalc<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzamh.zzb();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzakk zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final zzakz zzj;
    private final boolean zzk;
    private final int[] zzl;
    private final int zzm;
    private final int zzn;
    private final zzaks zzo;
    private final zzajt zzp;
    private final zzamb<?, ?> zzq;
    private final zzair<?> zzr;
    private final zzakh zzs;

    private zzako(int[] iArr, Object[] objArr, int i, int i2, zzakk zzakkVar, zzakz zzakzVar, boolean z, int[] iArr2, int i3, int i4, zzaks zzaksVar, zzajt zzajtVar, zzamb<?, ?> zzambVar, zzair<?> zzairVar, zzakh zzakhVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzakkVar instanceof zzaja;
        this.zzj = zzakzVar;
        this.zzh = zzairVar != null && zzairVar.zza(zzakkVar);
        this.zzk = false;
        this.zzl = iArr2;
        this.zzm = i3;
        this.zzn = i4;
        this.zzo = zzaksVar;
        this.zzp = zzajtVar;
        this.zzq = zzambVar;
        this.zzr = zzairVar;
        this.zzg = zzakkVar;
        this.zzs = zzakhVar;
    }

    private static <T> double zza(T t, long j) {
        return ((Double) zzamh.zze(t, j)).doubleValue();
    }

    private static <T> float zzb(T t, long j) {
        return ((Float) zzamh.zze(t, j)).floatValue();
    }

    private static <T> int zzc(T t, long j) {
        return ((Integer) zzamh.zze(t, j)).intValue();
    }

    private static <T> long zzd(T t, long j) {
        return ((Long) zzamh.zze(t, j)).longValue();
    }

    private final zzalc zze(int i) {
        int i2 = (i / 3) << 1;
        zzalc zzalcVar = (zzalc) this.zzd[i2];
        if (zzalcVar != null) {
            return zzalcVar;
        }
        zzalc<T> zzalcVarZza = zzaky.zza().zza((Class) this.zzd[i2 + 1]);
        this.zzd[i2] = zzalcVarZza;
        return zzalcVarZza;
    }

    private final Object zzf(int i) {
        return this.zzd[(i / 3) << 1];
    }

    private static boolean zzg(int i) {
        return (i & 536870912) != 0;
    }

    private static int zza(byte[] bArr, int i, int i2, zzamo zzamoVar, Class<?> cls, zzahl zzahlVar) throws IOException {
        switch (zzakr.zza[zzamoVar.ordinal()]) {
            case 1:
                int iZzd = zzahi.zzd(bArr, i, zzahlVar);
                zzahlVar.zzc = Boolean.valueOf(zzahlVar.zzb != 0);
                return iZzd;
            case 2:
                return zzahi.zza(bArr, i, zzahlVar);
            case 3:
                zzahlVar.zzc = Double.valueOf(zzahi.zza(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzahlVar.zzc = Integer.valueOf(zzahi.zzc(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzahlVar.zzc = Long.valueOf(zzahi.zzd(bArr, i));
                return i + 8;
            case 8:
                zzahlVar.zzc = Float.valueOf(zzahi.zzb(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iZzc = zzahi.zzc(bArr, i, zzahlVar);
                zzahlVar.zzc = Integer.valueOf(zzahlVar.zza);
                return iZzc;
            case 12:
            case 13:
                int iZzd2 = zzahi.zzd(bArr, i, zzahlVar);
                zzahlVar.zzc = Long.valueOf(zzahlVar.zzb);
                return iZzd2;
            case 14:
                return zzahi.zza(zzaky.zza().zza((Class) cls), bArr, i, i2, zzahlVar);
            case 15:
                int iZzc2 = zzahi.zzc(bArr, i, zzahlVar);
                zzahlVar.zzc = Integer.valueOf(zzaib.zze(zzahlVar.zza));
                return iZzc2;
            case 16:
                int iZzd3 = zzahi.zzd(bArr, i, zzahlVar);
                zzahlVar.zzc = Long.valueOf(zzaib.zza(zzahlVar.zzb));
                return iZzd3;
            case 17:
                return zzahi.zzb(bArr, i, zzahlVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private final int zzc(int i) {
        return this.zzc[i + 1];
    }

    private final zzajh zzd(int i) {
        return (zzajh) this.zzd[((i / 3) << 1) + 1];
    }

    private static void zzf(Object obj) {
        if (zzg(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + String.valueOf(obj));
    }

    private static boolean zzg(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzaja) {
            return ((zzaja) obj).zzv();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final int zzb(T t) {
        int i;
        int iZza;
        int length = this.zzc.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzc = zzc(i3);
            int i4 = this.zzc[i3];
            long j = 1048575 & iZzc;
            int iHashCode = 37;
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iZza = zzajc.zza(Double.doubleToLongBits(zzamh.zza(t, j)));
                    i2 = i + iZza;
                    break;
                case 1:
                    i = i2 * 53;
                    iZza = Float.floatToIntBits(zzamh.zzb(t, j));
                    i2 = i + iZza;
                    break;
                case 2:
                    i = i2 * 53;
                    iZza = zzajc.zza(zzamh.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 3:
                    i = i2 * 53;
                    iZza = zzajc.zza(zzamh.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 4:
                    i = i2 * 53;
                    iZza = zzamh.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 5:
                    i = i2 * 53;
                    iZza = zzajc.zza(zzamh.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 6:
                    i = i2 * 53;
                    iZza = zzamh.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 7:
                    i = i2 * 53;
                    iZza = zzajc.zza(zzamh.zzh(t, j));
                    i2 = i + iZza;
                    break;
                case 8:
                    i = i2 * 53;
                    iZza = ((String) zzamh.zze(t, j)).hashCode();
                    i2 = i + iZza;
                    break;
                case 9:
                    Object objZze = zzamh.zze(t, j);
                    if (objZze != null) {
                        iHashCode = objZze.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZza = zzamh.zze(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 11:
                    i = i2 * 53;
                    iZza = zzamh.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 12:
                    i = i2 * 53;
                    iZza = zzamh.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 13:
                    i = i2 * 53;
                    iZza = zzamh.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 14:
                    i = i2 * 53;
                    iZza = zzajc.zza(zzamh.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 15:
                    i = i2 * 53;
                    iZza = zzamh.zzc(t, j);
                    i2 = i + iZza;
                    break;
                case 16:
                    i = i2 * 53;
                    iZza = zzajc.zza(zzamh.zzd(t, j));
                    i2 = i + iZza;
                    break;
                case 17:
                    Object objZze2 = zzamh.zze(t, j);
                    if (objZze2 != null) {
                        iHashCode = objZze2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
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
                    i = i2 * 53;
                    iZza = zzamh.zze(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 50:
                    i = i2 * 53;
                    iZza = zzamh.zze(t, j).hashCode();
                    i2 = i + iZza;
                    break;
                case 51:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzajc.zza(Double.doubleToLongBits(zza(t, j)));
                        i2 = i + iZza;
                    }
                    break;
                case 52:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = Float.floatToIntBits(zzb(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 53:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzajc.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 54:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzajc.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 55:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 56:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzajc.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 57:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 58:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzajc.zza(zze(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 59:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = ((String) zzamh.zze(t, j)).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 60:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzamh.zze(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 61:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzamh.zze(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
                case 62:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 63:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzajc.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 66:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzc(t, j);
                        i2 = i + iZza;
                    }
                    break;
                case 67:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzajc.zza(zzd(t, j));
                        i2 = i + iZza;
                    }
                    break;
                case 68:
                    if (zzc(t, i4, i3)) {
                        i = i2 * 53;
                        iZza = zzamh.zze(t, j).hashCode();
                        i2 = i + iZza;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzq.zzd(t).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzr.zza(t).hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final void zzc(T t) {
        if (zzg(t)) {
            if (t instanceof zzaja) {
                zzaja zzajaVar = (zzaja) t;
                zzajaVar.zzb(Api.BaseClientBuilder.API_PRIORITY_OTHER);
                zzajaVar.zza = 0;
                zzajaVar.zzt();
            }
            int length = this.zzc.length;
            for (int i = 0; i < length; i += 3) {
                int iZzc = zzc(i);
                long j = 1048575 & iZzc;
                int i2 = (iZzc & 267386880) >>> 20;
                if (i2 != 9) {
                    if (i2 == 60 || i2 == 68) {
                        if (zzc(t, this.zzc[i], i)) {
                            zze(i).zzc(zzb.getObject(t, j));
                        }
                    } else {
                        switch (i2) {
                            case 17:
                                if (zzc((Object) t, i)) {
                                    zze(i).zzc(zzb.getObject(t, j));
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
                                this.zzp.zzb(t, j);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(t, j);
                                if (object != null) {
                                    unsafe.putObject(t, j, this.zzs.zzc(object));
                                }
                                break;
                        }
                    }
                } else if (zzc((Object) t, i)) {
                    zze(i).zzc(zzb.getObject(t, j));
                }
            }
            this.zzq.zzf(t);
            if (this.zzh) {
                this.zzr.zzc(t);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f7 A[LOOP:2: B:52:0x00e6->B:57:0x00f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.firebase-auth-api.zzalc] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.firebase-auth-api.zzalc] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final boolean zzd(T t) {
        int i;
        int i2;
        List list;
        ?? Zze;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.zzm) {
            int i7 = this.zzl[i6];
            int i8 = this.zzc[i7];
            int iZzc = zzc(i7);
            int i9 = this.zzc[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = zzb.getInt(t, i10);
                }
                i2 = i5;
                i = i10;
            } else {
                i = i4;
                i2 = i5;
            }
            if ((268435456 & iZzc) != 0 && !zza(t, i7, i, i2, i11)) {
                return false;
            }
            int i12 = (267386880 & iZzc) >>> 20;
            if (i12 == 9 || i12 == 17) {
                if (zza(t, i7, i, i2, i11) && !zza((Object) t, iZzc, zze(i7))) {
                    return false;
                }
            } else if (i12 == 27) {
                list = (List) zzamh.zze(t, iZzc & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Zze = zze(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!Zze.zzd(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (i12 == 60 || i12 == 68) {
                if (zzc(t, i8, i7) && !zza((Object) t, iZzc, zze(i7))) {
                    return false;
                }
            } else if (i12 == 49) {
                list = (List) zzamh.zze(t, iZzc & 1048575);
                if (list.isEmpty()) {
                    Zze = zze(i7);
                    while (i3 < list.size()) {
                        if (!Zze.zzd(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i12 != 50) {
                continue;
            } else {
                Map<?, ?> mapZzd = this.zzs.zzd(zzamh.zze(t, iZzc & 1048575));
                if (mapZzd.isEmpty()) {
                    continue;
                } else if (this.zzs.zza(zzf(i7)).zzc.zzb() == zzamy.MESSAGE) {
                    ?? Zza = 0;
                    for (Object obj : mapZzd.values()) {
                        if (Zza == 0) {
                            Zza = Zza;
                            Zza = zzaky.zza().zza((Class) obj.getClass());
                        }
                        Zza = Zza;
                        if (!Zza.zzd(obj)) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            }
            i6++;
            i4 = i;
            i5 = i2;
        }
        return !this.zzh || this.zzr.zza(t).zzg();
    }

    private static zzame zze(Object obj) {
        zzaja zzajaVar = (zzaja) obj;
        zzame zzameVar = zzajaVar.zzb;
        if (zzameVar != zzame.zzc()) {
            return zzameVar;
        }
        zzame zzameVarZzd = zzame.zzd();
        zzajaVar.zzb = zzameVarZzd;
        return zzameVarZzd;
    }

    private static <T> boolean zze(T t, long j) {
        return ((Boolean) zzamh.zze(t, j)).booleanValue();
    }

    private final boolean zzc(T t, T t2, int i) {
        return zzc((Object) t, i) == zzc((Object) t2, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0071 A[PHI: r12
  0x0071: PHI (r12v4 int) = 
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v8 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v1 int)
  (r12v9 int)
  (r12v1 int)
 binds: [B:18:0x0058, B:180:0x04cf, B:177:0x04bb, B:171:0x0495, B:168:0x0478, B:165:0x045d, B:162:0x0444, B:159:0x042b, B:156:0x0415, B:153:0x0401, B:150:0x03e9, B:147:0x03d0, B:144:0x03b1, B:123:0x02bd, B:120:0x02a7, B:117:0x0291, B:114:0x027b, B:111:0x0265, B:108:0x024f, B:105:0x0239, B:102:0x0223, B:99:0x020e, B:96:0x01f9, B:93:0x01e4, B:90:0x01cf, B:87:0x01ba, B:83:0x01a2, B:78:0x016e, B:75:0x0162, B:72:0x0152, B:69:0x0142, B:66:0x0132, B:63:0x0126, B:60:0x011a, B:57:0x010e, B:51:0x00f0, B:48:0x00dd, B:45:0x00cc, B:42:0x00bd, B:39:0x00ae, B:37:0x00a8, B:35:0x00a1, B:32:0x0096, B:29:0x0087, B:26:0x0078, B:23:0x0070, B:21:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final int zza(T t) {
        int i;
        int i2;
        int i3;
        int iZza;
        int iZza2;
        int iZzd;
        boolean z;
        int iZzc;
        int iZzd2;
        int iZzg;
        int iZzh;
        Unsafe unsafe = zzb;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i7 < this.zzc.length) {
            int iZzc2 = zzc(i7);
            int i9 = (267386880 & iZzc2) >>> 20;
            int[] iArr = this.zzc;
            int i10 = iArr[i7];
            int i11 = iArr[i7 + 2];
            int i12 = i11 & i4;
            if (i9 <= 17) {
                if (i12 != i5) {
                    i6 = i12 == i4 ? 0 : unsafe.getInt(t, i12);
                    i5 = i12;
                }
                i = i5;
                i2 = i6;
                i3 = 1 << (i11 >>> 20);
            } else {
                i = i5;
                i2 = i6;
                i3 = 0;
            }
            long j = iZzc2 & i4;
            if (i9 >= zzaix.zza.zza()) {
                zzaix.zzb.zza();
            }
            switch (i9) {
                case 0:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza = zzaii.zza(i10, 0.0d);
                        i8 += iZza;
                    }
                    break;
                case 1:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza = zzaii.zza(i10, 0.0f);
                        i8 += iZza;
                    }
                    break;
                case 2:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza = zzaii.zzb(i10, unsafe.getLong(t, j));
                        i8 += iZza;
                    }
                    break;
                case 3:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza = zzaii.zze(i10, unsafe.getLong(t, j));
                        i8 += iZza;
                    }
                    break;
                case 4:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza = zzaii.zzc(i10, unsafe.getInt(t, j));
                        i8 += iZza;
                    }
                    break;
                case 5:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza = zzaii.zza(i10, 0L);
                        i8 += iZza;
                    }
                    break;
                case 6:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza = zzaii.zzb(i10, 0);
                        i8 += iZza;
                    }
                    break;
                case 7:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzaii.zza(i10, true);
                        i8 += iZza2;
                    }
                    break;
                case 8:
                    if (zza(t, i7, i, i2, i3)) {
                        Object object = unsafe.getObject(t, j);
                        if (object instanceof zzahm) {
                            iZza2 = zzaii.zza(i10, (zzahm) object);
                        } else {
                            iZza2 = zzaii.zza(i10, (String) object);
                        }
                        i8 += iZza2;
                    }
                    break;
                case 9:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzale.zza(i10, unsafe.getObject(t, j), zze(i7));
                        i8 += iZza2;
                    }
                    break;
                case 10:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzaii.zza(i10, (zzahm) unsafe.getObject(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 11:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzaii.zzf(i10, unsafe.getInt(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 12:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzaii.zza(i10, unsafe.getInt(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 13:
                    if (zza(t, i7, i, i2, i3)) {
                        iZzd = zzaii.zzd(i10, 0);
                        i8 += iZzd;
                    }
                    break;
                case 14:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzaii.zzc(i10, 0L);
                        i8 += iZza2;
                    }
                    break;
                case 15:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzaii.zze(i10, unsafe.getInt(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 16:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzaii.zzd(i10, unsafe.getLong(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 17:
                    if (zza(t, i7, i, i2, i3)) {
                        iZza2 = zzaii.zza(i10, (zzakk) unsafe.getObject(t, j), zze(i7));
                        i8 += iZza2;
                    }
                    break;
                case 18:
                    iZza2 = zzale.zzd(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZza2;
                    break;
                case 19:
                    z = false;
                    iZzc = zzale.zzc(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 20:
                    z = false;
                    iZzc = zzale.zzf(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 21:
                    z = false;
                    iZzc = zzale.zzj(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 22:
                    z = false;
                    iZzc = zzale.zze(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    z = false;
                    iZzc = zzale.zzd(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                    z = false;
                    iZzc = zzale.zzc(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 25:
                    z = false;
                    iZzc = zzale.zza(i10, (List<?>) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 26:
                    iZza2 = zzale.zzb(i10, (List) unsafe.getObject(t, j));
                    i8 += iZza2;
                    break;
                case 27:
                    iZza2 = zzale.zzb(i10, (List<?>) unsafe.getObject(t, j), zze(i7));
                    i8 += iZza2;
                    break;
                case 28:
                    iZza2 = zzale.zza(i10, (List<zzahm>) unsafe.getObject(t, j));
                    i8 += iZza2;
                    break;
                case 29:
                    iZza2 = zzale.zzi(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZza2;
                    break;
                case 30:
                    z = false;
                    iZzc = zzale.zzb(i10, (List<Integer>) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 31:
                    z = false;
                    iZzc = zzale.zzc(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                    z = false;
                    iZzc = zzale.zzd(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 33:
                    z = false;
                    iZzc = zzale.zzg(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 34:
                    z = false;
                    iZzc = zzale.zzh(i10, (List) unsafe.getObject(t, j), false);
                    i8 += iZzc;
                    break;
                case 35:
                    iZzd2 = zzale.zzd((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzg = zzaii.zzg(i10);
                        iZzh = zzaii.zzh(iZzd2);
                        iZzd = iZzg + iZzh + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 36:
                    iZzd2 = zzale.zzc((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzg = zzaii.zzg(i10);
                        iZzh = zzaii.zzh(iZzd2);
                        iZzd = iZzg + iZzh + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 37:
                    iZzd2 = zzale.zzf((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzg = zzaii.zzg(i10);
                        iZzh = zzaii.zzh(iZzd2);
                        iZzd = iZzg + iZzh + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 38:
                    iZzd2 = zzale.zzj((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzg = zzaii.zzg(i10);
                        iZzh = zzaii.zzh(iZzd2);
                        iZzd = iZzg + iZzh + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 39:
                    iZzd2 = zzale.zze((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzg = zzaii.zzg(i10);
                        iZzh = zzaii.zzh(iZzd2);
                        iZzd = iZzg + iZzh + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 40:
                    iZzd2 = zzale.zzd((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzg = zzaii.zzg(i10);
                        iZzh = zzaii.zzh(iZzd2);
                        iZzd = iZzg + iZzh + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 41:
                    iZzd2 = zzale.zzc((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzg = zzaii.zzg(i10);
                        iZzh = zzaii.zzh(iZzd2);
                        iZzd = iZzg + iZzh + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 42:
                    iZzd2 = zzale.zza((List<?>) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzg = zzaii.zzg(i10);
                        iZzh = zzaii.zzh(iZzd2);
                        iZzd = iZzg + iZzh + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 43:
                    iZzd2 = zzale.zzi((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzg = zzaii.zzg(i10);
                        iZzh = zzaii.zzh(iZzd2);
                        iZzd = iZzg + iZzh + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 44:
                    iZzd2 = zzale.zzb((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzg = zzaii.zzg(i10);
                        iZzh = zzaii.zzh(iZzd2);
                        iZzd = iZzg + iZzh + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 45:
                    iZzd2 = zzale.zzc((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzg = zzaii.zzg(i10);
                        iZzh = zzaii.zzh(iZzd2);
                        iZzd = iZzg + iZzh + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 46:
                    iZzd2 = zzale.zzd((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzg = zzaii.zzg(i10);
                        iZzh = zzaii.zzh(iZzd2);
                        iZzd = iZzg + iZzh + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 47:
                    iZzd2 = zzale.zzg((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzg = zzaii.zzg(i10);
                        iZzh = zzaii.zzh(iZzd2);
                        iZzd = iZzg + iZzh + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 48:
                    iZzd2 = zzale.zzh((List) unsafe.getObject(t, j));
                    if (iZzd2 > 0) {
                        iZzg = zzaii.zzg(i10);
                        iZzh = zzaii.zzh(iZzd2);
                        iZzd = iZzg + iZzh + iZzd2;
                        i8 += iZzd;
                    }
                    break;
                case 49:
                    iZza2 = zzale.zza(i10, (List<zzakk>) unsafe.getObject(t, j), zze(i7));
                    i8 += iZza2;
                    break;
                case 50:
                    iZza2 = this.zzs.zza(i10, unsafe.getObject(t, j), zzf(i7));
                    i8 += iZza2;
                    break;
                case 51:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzaii.zza(i10, 0.0d);
                        i8 += iZza2;
                    }
                    break;
                case 52:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzaii.zza(i10, 0.0f);
                        i8 += iZza2;
                    }
                    break;
                case 53:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzaii.zzb(i10, zzd(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 54:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzaii.zze(i10, zzd(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 55:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzaii.zzc(i10, zzc(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 56:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzaii.zza(i10, 0L);
                        i8 += iZza2;
                    }
                    break;
                case 57:
                    if (zzc(t, i10, i7)) {
                        iZzd = zzaii.zzb(i10, 0);
                        i8 += iZzd;
                    }
                    break;
                case 58:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzaii.zza(i10, true);
                        i8 += iZza2;
                    }
                    break;
                case 59:
                    if (zzc(t, i10, i7)) {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof zzahm) {
                            iZza2 = zzaii.zza(i10, (zzahm) object2);
                        } else {
                            iZza2 = zzaii.zza(i10, (String) object2);
                        }
                        i8 += iZza2;
                    }
                    break;
                case 60:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzale.zza(i10, unsafe.getObject(t, j), zze(i7));
                        i8 += iZza2;
                    }
                    break;
                case 61:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzaii.zza(i10, (zzahm) unsafe.getObject(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 62:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzaii.zzf(i10, zzc(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 63:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzaii.zza(i10, zzc(t, j));
                        i8 += iZza2;
                    }
                    break;
                case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                    if (zzc(t, i10, i7)) {
                        iZzd = zzaii.zzd(i10, 0);
                        i8 += iZzd;
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzaii.zzc(i10, 0L);
                        i8 += iZza2;
                    }
                    break;
                case 66:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzaii.zze(i10, zzc(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 67:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzaii.zzd(i10, zzd(t, j));
                        i8 += iZza2;
                    }
                    break;
                case 68:
                    if (zzc(t, i10, i7)) {
                        iZza2 = zzaii.zza(i10, (zzakk) unsafe.getObject(t, j), zze(i7));
                        i8 += iZza2;
                    }
                    break;
                default:
                    break;
            }
            i7 += 3;
            i5 = i;
            i6 = i2;
            i4 = 1048575;
        }
        int iZza3 = 0;
        zzamb<?, ?> zzambVar = this.zzq;
        int iZza4 = i8 + zzambVar.zza(zzambVar.zzd(t));
        if (!this.zzh) {
            return iZza4;
        }
        zzais<T> zzaisVarZza = this.zzr.zza(t);
        for (int i13 = 0; i13 < zzaisVarZza.zza.zzb(); i13++) {
            Map.Entry entryZzb = zzaisVarZza.zza.zzb(i13);
            iZza3 += zzais.zza((zzaiu<?>) entryZzb.getKey(), entryZzb.getValue());
        }
        for (Map.Entry entry : zzaisVarZza.zza.zzc()) {
            iZza3 += zzais.zza((zzaiu<?>) entry.getKey(), entry.getValue());
        }
        return iZza4 + iZza3;
    }

    private final boolean zzc(T t, int i) {
        int iZzb = zzb(i);
        long j = iZzb & 1048575;
        if (j != 1048575) {
            return (zzamh.zzc(t, j) & (1 << (iZzb >>> 20))) != 0;
        }
        int iZzc = zzc(i);
        long j2 = iZzc & 1048575;
        switch ((iZzc & 267386880) >>> 20) {
            case 0:
                return Double.doubleToRawLongBits(zzamh.zza(t, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzamh.zzb(t, j2)) != 0;
            case 2:
                return zzamh.zzd(t, j2) != 0;
            case 3:
                return zzamh.zzd(t, j2) != 0;
            case 4:
                return zzamh.zzc(t, j2) != 0;
            case 5:
                return zzamh.zzd(t, j2) != 0;
            case 6:
                return zzamh.zzc(t, j2) != 0;
            case 7:
                return zzamh.zzh(t, j2);
            case 8:
                Object objZze = zzamh.zze(t, j2);
                if (objZze instanceof String) {
                    return !((String) objZze).isEmpty();
                }
                if (objZze instanceof zzahm) {
                    return !zzahm.zza.equals(objZze);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzamh.zze(t, j2) != null;
            case 10:
                return !zzahm.zza.equals(zzamh.zze(t, j2));
            case 11:
                return zzamh.zzc(t, j2) != 0;
            case 12:
                return zzamh.zzc(t, j2) != 0;
            case 13:
                return zzamh.zzc(t, j2) != 0;
            case 14:
                return zzamh.zzd(t, j2) != 0;
            case 15:
                return zzamh.zzc(t, j2) != 0;
            case 16:
                return zzamh.zzd(t, j2) != 0;
            case 17:
                return zzamh.zze(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzc(T t, int i, int i2) {
        return zzamh.zzc(t, (long) (zzb(i2) & 1048575)) == i;
    }

    private final int zzb(int i) {
        return this.zzc[i + 2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zzb(T t, T t2, int i) {
        int i2 = this.zzc[i];
        if (zzc(t2, i2, i)) {
            long jZzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, jZzc);
            if (object != null) {
                zzalc zzalcVarZze = zze(i);
                if (!zzc(t, i2, i)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t, jZzc, object);
                    } else {
                        Object objZza = zzalcVarZze.zza();
                        zzalcVarZze.zza(objZza, object);
                        unsafe.putObject(t, jZzc, objZza);
                    }
                    zzb(t, i2, i);
                    return;
                }
                Object object2 = unsafe.getObject(t, jZzc);
                if (!zzg(object2)) {
                    Object objZza2 = zzalcVarZze.zza();
                    zzalcVarZze.zza(objZza2, object2);
                    unsafe.putObject(t, jZzc, objZza2);
                    object2 = objZza2;
                }
                zzalcVarZze.zza(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
        }
    }

    private final void zzb(T t, int i) {
        int iZzb = zzb(i);
        long j = 1048575 & iZzb;
        if (j == 1048575) {
            return;
        }
        zzamh.zza((Object) t, j, (1 << (iZzb >>> 20)) | zzamh.zzc(t, j));
    }

    private final void zzb(T t, int i, int i2) {
        zzamh.zza((Object) t, zzb(i2) & 1048575, i);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final boolean zzb(T t, T t2) {
        int length = this.zzc.length;
        int i = 0;
        while (true) {
            boolean zZza = true;
            if (i < length) {
                int iZzc = zzc(i);
                long j = iZzc & 1048575;
                switch ((iZzc & 267386880) >>> 20) {
                    case 0:
                        if (!zzc(t, t2, i) || Double.doubleToLongBits(zzamh.zza(t, j)) != Double.doubleToLongBits(zzamh.zza(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 1:
                        if (!zzc(t, t2, i) || Float.floatToIntBits(zzamh.zzb(t, j)) != Float.floatToIntBits(zzamh.zzb(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 2:
                        if (!zzc(t, t2, i) || zzamh.zzd(t, j) != zzamh.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 3:
                        if (!zzc(t, t2, i) || zzamh.zzd(t, j) != zzamh.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 4:
                        if (!zzc(t, t2, i) || zzamh.zzc(t, j) != zzamh.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 5:
                        if (!zzc(t, t2, i) || zzamh.zzd(t, j) != zzamh.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 6:
                        if (!zzc(t, t2, i) || zzamh.zzc(t, j) != zzamh.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 7:
                        if (!zzc(t, t2, i) || zzamh.zzh(t, j) != zzamh.zzh(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 8:
                        if (!zzc(t, t2, i) || !zzale.zza(zzamh.zze(t, j), zzamh.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 9:
                        if (!zzc(t, t2, i) || !zzale.zza(zzamh.zze(t, j), zzamh.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 10:
                        if (!zzc(t, t2, i) || !zzale.zza(zzamh.zze(t, j), zzamh.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                    case 11:
                        if (!zzc(t, t2, i) || zzamh.zzc(t, j) != zzamh.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 12:
                        if (!zzc(t, t2, i) || zzamh.zzc(t, j) != zzamh.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 13:
                        if (!zzc(t, t2, i) || zzamh.zzc(t, j) != zzamh.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 14:
                        if (!zzc(t, t2, i) || zzamh.zzd(t, j) != zzamh.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 15:
                        if (!zzc(t, t2, i) || zzamh.zzc(t, j) != zzamh.zzc(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 16:
                        if (!zzc(t, t2, i) || zzamh.zzd(t, j) != zzamh.zzd(t2, j)) {
                            zZza = false;
                        }
                        break;
                    case 17:
                        if (!zzc(t, t2, i) || !zzale.zza(zzamh.zze(t, j), zzamh.zze(t2, j))) {
                            zZza = false;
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
                        zZza = zzale.zza(zzamh.zze(t, j), zzamh.zze(t2, j));
                        break;
                    case 50:
                        zZza = zzale.zza(zzamh.zze(t, j), zzamh.zze(t2, j));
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
                        long jZzb = zzb(i) & 1048575;
                        if (zzamh.zzc(t, jZzb) != zzamh.zzc(t2, jZzb) || !zzale.zza(zzamh.zze(t, j), zzamh.zze(t2, j))) {
                            zZza = false;
                        }
                        break;
                }
                if (!zZza) {
                    return false;
                }
                i += 3;
            } else {
                if (!this.zzq.zzd(t).equals(this.zzq.zzd(t2))) {
                    return false;
                }
                if (this.zzh) {
                    return this.zzr.zza(t).equals(this.zzr.zza(t2));
                }
                return true;
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 35441. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int zza(T r31, byte[] r32, int r33, int r34, int r35, com.google.android.gms.internal.p002firebaseauthapi.zzahl r36) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p002firebaseauthapi.zzako.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.firebase-auth-api.zzahl):int");
    }

    private final int zza(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zza(i, 0);
    }

    private final int zza(int i, int i2) {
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

    /* JADX WARN: Code duplicated, block: B:125:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0260  */
    /* JADX WARN: Code duplicated, block: B:130:0x0276  */
    /* JADX WARN: Code duplicated, block: B:131:0x0279  */
    public static <T> zzako<T> zza(Class<T> cls, zzaki zzakiVar, zzaks zzaksVar, zzajt zzajtVar, zzamb<?, ?> zzambVar, zzair<?> zzairVar, zzakh zzakhVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int i3;
        int[] iArr;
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
        int i17;
        zzala zzalaVar;
        boolean z;
        int iObjectFieldOffset;
        int i18;
        int i19;
        int iObjectFieldOffset2;
        int i20;
        Field fieldZza;
        int i21;
        char cCharAt9;
        int i22;
        int i23;
        int i24;
        Object obj;
        Field fieldZza2;
        int i25;
        Object obj2;
        Field fieldZza3;
        int i26;
        char cCharAt10;
        int i27;
        char cCharAt11;
        int i28;
        char cCharAt12;
        int i29;
        char cCharAt13;
        if (zzakiVar instanceof zzala) {
            zzala zzalaVar2 = (zzala) zzakiVar;
            String strZzd = zzalaVar2.zzd();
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
                i5 = 0;
                i6 = 0;
                i2 = 0;
                i4 = 0;
                iArr = zza;
                i3 = 0;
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
                i2 = (iCharAt4 << 1) + iCharAt5;
                i3 = iCharAt4;
                iArr = new int[iCharAt9 + iCharAt2 + iCharAt8];
                i4 = iCharAt9;
                i31 = i55;
                i5 = iCharAt6;
                i6 = iCharAt7;
            }
            Unsafe unsafe = zzb;
            Object[] objArrZze = zzalaVar2.zze();
            Class<?> cls2 = zzalaVar2.zza().getClass();
            int[] iArr2 = new int[iCharAt * 3];
            Object[] objArr = new Object[iCharAt << 1];
            int i58 = i4 + iCharAt2;
            int i59 = i4;
            int i60 = i58;
            int i61 = 0;
            int i62 = 0;
            while (i31 < length) {
                int i63 = i31 + 1;
                int iCharAt10 = strZzd.charAt(i31);
                if (iCharAt10 >= c) {
                    int i64 = iCharAt10 & 8191;
                    int i65 = i63;
                    int i66 = 13;
                    while (true) {
                        i28 = i65 + 1;
                        cCharAt12 = strZzd.charAt(i65);
                        if (cCharAt12 < c) {
                            break;
                        }
                        i64 |= (cCharAt12 & 8191) << i66;
                        i66 += 13;
                        i65 = i28;
                    }
                    iCharAt10 = i64 | (cCharAt12 << i66);
                    i15 = i28;
                } else {
                    i15 = i63;
                }
                int i67 = i15 + 1;
                int iCharAt11 = strZzd.charAt(i15);
                if (iCharAt11 >= c) {
                    int i68 = iCharAt11 & 8191;
                    int i69 = i67;
                    int i70 = 13;
                    while (true) {
                        i27 = i69 + 1;
                        cCharAt11 = strZzd.charAt(i69);
                        if (cCharAt11 < c) {
                            break;
                        }
                        i68 |= (cCharAt11 & 8191) << i70;
                        i70 += 13;
                        i69 = i27;
                    }
                    iCharAt11 = i68 | (cCharAt11 << i70);
                    i16 = i27;
                } else {
                    i16 = i67;
                }
                int i71 = iCharAt11 & 255;
                int i72 = length;
                if ((iCharAt11 & UserVerificationMethods.USER_VERIFY_ALL) != 0) {
                    iArr[i62] = i61;
                    i62++;
                }
                int i73 = i6;
                if (i71 >= 51) {
                    int i74 = i16 + 1;
                    int iCharAt12 = strZzd.charAt(i16);
                    char c2 = 55296;
                    if (iCharAt12 >= 55296) {
                        int i75 = iCharAt12 & 8191;
                        int i76 = 13;
                        while (true) {
                            i26 = i74 + 1;
                            cCharAt10 = strZzd.charAt(i74);
                            if (cCharAt10 < c2) {
                                break;
                            }
                            i75 |= (cCharAt10 & 8191) << i76;
                            i76 += 13;
                            i74 = i26;
                            c2 = 55296;
                        }
                        iCharAt12 = i75 | (cCharAt10 << i76);
                        i74 = i26;
                    }
                    int i77 = i71 - 51;
                    int i78 = i74;
                    if (i77 != 9 && i77 != 17) {
                        if (i77 == 12 && (zzalaVar2.zzb().equals(zzakz.PROTO2) || (iCharAt11 & 2048) != 0)) {
                            i23 = i2 + 1;
                            objArr[((i61 / 3) << 1) + 1] = objArrZze[i2];
                        }
                        i24 = iCharAt12 << 1;
                        obj = objArrZze[i24];
                        if (obj instanceof Field) {
                            fieldZza2 = (Field) obj;
                        } else {
                            fieldZza2 = zza(cls2, (String) obj);
                            objArrZze[i24] = fieldZza2;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza2);
                        i25 = i24 + 1;
                        obj2 = objArrZze[i25];
                        if (obj2 instanceof Field) {
                            fieldZza3 = (Field) obj2;
                        } else {
                            fieldZza3 = zza(cls2, (String) obj2);
                            objArrZze[i25] = fieldZza3;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza3);
                        zzalaVar = zzalaVar2;
                        strZzd = strZzd;
                        i17 = i2;
                        i18 = i78;
                        i20 = 0;
                        z = true;
                    } else {
                        i23 = i2 + 1;
                        objArr[((i61 / 3) << 1) + 1] = objArrZze[i2];
                    }
                    i2 = i23;
                    i24 = iCharAt12 << 1;
                    obj = objArrZze[i24];
                    if (obj instanceof Field) {
                        fieldZza2 = (Field) obj;
                    } else {
                        fieldZza2 = zza(cls2, (String) obj);
                        objArrZze[i24] = fieldZza2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza2);
                    i25 = i24 + 1;
                    obj2 = objArrZze[i25];
                    if (obj2 instanceof Field) {
                        fieldZza3 = (Field) obj2;
                    } else {
                        fieldZza3 = zza(cls2, (String) obj2);
                        objArrZze[i25] = fieldZza3;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza3);
                    zzalaVar = zzalaVar2;
                    strZzd = strZzd;
                    i17 = i2;
                    i18 = i78;
                    i20 = 0;
                    z = true;
                } else {
                    i17 = i2 + 1;
                    Field fieldZza4 = zza(cls2, (String) objArrZze[i2]);
                    if (i71 == 9 || i71 == 17) {
                        zzalaVar = zzalaVar2;
                        objArr[((i61 / 3) << 1) + 1] = fieldZza4.getType();
                    } else {
                        if (i71 == 27 || i71 == 49) {
                            zzalaVar = zzalaVar2;
                            i22 = i2 + 2;
                            objArr[((i61 / 3) << 1) + 1] = objArrZze[i17];
                        } else if (i71 == 12 || i71 == 30 || i71 == 44) {
                            zzalaVar = zzalaVar2;
                            if (zzalaVar2.zzb() == zzakz.PROTO2 || (iCharAt11 & 2048) != 0) {
                                i22 = i2 + 2;
                                objArr[((i61 / 3) << 1) + 1] = objArrZze[i17];
                            }
                        } else if (i71 == 50) {
                            int i79 = i59 + 1;
                            iArr[i59] = i61;
                            int i80 = (i61 / 3) << 1;
                            int i81 = i2 + 2;
                            objArr[i80] = objArrZze[i17];
                            if ((iCharAt11 & 2048) != 0) {
                                i17 = i2 + 3;
                                objArr[i80 + 1] = objArrZze[i81];
                                zzalaVar = zzalaVar2;
                                i59 = i79;
                            } else {
                                i59 = i79;
                                i17 = i81;
                                zzalaVar = zzalaVar2;
                            }
                        } else {
                            zzalaVar = zzalaVar2;
                        }
                        i17 = i22;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZza4);
                    if ((iCharAt11 & 4096) == 0 || i71 > 17) {
                        z = true;
                        iObjectFieldOffset = 1048575;
                        i18 = i16;
                        i19 = 0;
                    } else {
                        i18 = i16 + 1;
                        int iCharAt13 = strZzd.charAt(i16);
                        if (iCharAt13 >= 55296) {
                            int i82 = iCharAt13 & 8191;
                            int i83 = 13;
                            while (true) {
                                i21 = i18 + 1;
                                cCharAt9 = strZzd.charAt(i18);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i82 |= (cCharAt9 & 8191) << i83;
                                i83 += 13;
                                i18 = i21;
                            }
                            iCharAt13 = i82 | (cCharAt9 << i83);
                            i18 = i21;
                        }
                        z = true;
                        int i84 = (i3 << 1) + (iCharAt13 / 32);
                        Object obj3 = objArrZze[i84];
                        if (obj3 instanceof Field) {
                            fieldZza = (Field) obj3;
                        } else {
                            fieldZza = zza(cls2, (String) obj3);
                            objArrZze[i84] = fieldZza;
                        }
                        i19 = iCharAt13 % 32;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza);
                    }
                    if (i71 >= 18 && i71 <= 49) {
                        iArr[i60] = iObjectFieldOffset3;
                        i60++;
                    }
                    int i85 = i19;
                    iObjectFieldOffset2 = iObjectFieldOffset3;
                    i20 = i85;
                }
                int i86 = i61 + 1;
                iArr2[i61] = iCharAt10;
                int i87 = i61 + 2;
                int i88 = i3;
                iArr2[i86] = (i71 << 20) | ((iCharAt11 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | iObjectFieldOffset2;
                i61 += 3;
                iArr2[i87] = (i20 << 20) | iObjectFieldOffset;
                i31 = i18;
                i2 = i17;
                length = i72;
                zzalaVar2 = zzalaVar;
                strZzd = strZzd;
                i6 = i73;
                i3 = i88;
                i5 = i5;
                c = 55296;
            }
            zzala zzalaVar3 = zzalaVar2;
            return new zzako<>(iArr2, objArr, i5, i6, zzalaVar3.zza(), zzalaVar3.zzb(), false, iArr, i4, i58, zzaksVar, zzajtVar, zzambVar, zzairVar, zzakhVar);
        }
        throw new NoSuchMethodError();
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzamb<UT, UB> zzambVar, Object obj2) {
        zzajh zzajhVarZzd;
        int i2 = this.zzc[i];
        Object objZze = zzamh.zze(obj, zzc(i) & 1048575);
        return (objZze == null || (zzajhVarZzd = zzd(i)) == null) ? ub : (UB) zza(i, i2, this.zzs.zze(objZze), zzajhVarZzd, ub, zzambVar, obj2);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzajh zzajhVar, UB ub, zzamb<UT, UB> zzambVar, Object obj) {
        zzakf<?, ?> zzakfVarZza = this.zzs.zza(zzf(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzajhVar.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzambVar.zzc(obj);
                }
                zzahv zzahvVarZzc = zzahm.zzc(zzakc.zza(zzakfVarZza, next.getKey(), next.getValue()));
                try {
                    zzakc.zza(zzahvVarZzc.zzb(), zzakfVarZza, next.getKey(), next.getValue());
                    zzambVar.zza(ub, i2, zzahvVarZzc.zza());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t, int i) {
        zzalc zzalcVarZze = zze(i);
        long jZzc = zzc(i) & 1048575;
        if (!zzc((Object) t, i)) {
            return zzalcVarZze.zza();
        }
        Object object = zzb.getObject(t, jZzc);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzalcVarZze.zza();
        if (object != null) {
            zzalcVarZze.zza(objZza, object);
        }
        return objZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object zza(T t, int i, int i2) {
        zzalc zzalcVarZze = zze(i2);
        if (!zzc(t, i, i2)) {
            return zzalcVarZze.zza();
        }
        Object object = zzb.getObject(t, zzc(i2) & 1048575);
        if (zzg(object)) {
            return object;
        }
        Object objZza = zzalcVarZze.zza();
        if (object != null) {
            zzalcVarZze.zza(objZza, object);
        }
        return objZza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final T zza() {
        return (T) this.zzo.zza(this.zzg);
    }

    private static Field zza(Class<?> cls, String str) {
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

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final void zza(T t, T t2) {
        zzf(t);
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzc = zzc(i);
            long j = 1048575 & iZzc;
            int i2 = this.zzc[i];
            switch ((iZzc & 267386880) >>> 20) {
                case 0:
                    if (zzc((Object) t2, i)) {
                        zzamh.zza(t, j, zzamh.zza(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 1:
                    if (zzc((Object) t2, i)) {
                        zzamh.zza((Object) t, j, zzamh.zzb(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 2:
                    if (zzc((Object) t2, i)) {
                        zzamh.zza((Object) t, j, zzamh.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 3:
                    if (zzc((Object) t2, i)) {
                        zzamh.zza((Object) t, j, zzamh.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 4:
                    if (zzc((Object) t2, i)) {
                        zzamh.zza((Object) t, j, zzamh.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 5:
                    if (zzc((Object) t2, i)) {
                        zzamh.zza((Object) t, j, zzamh.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 6:
                    if (zzc((Object) t2, i)) {
                        zzamh.zza((Object) t, j, zzamh.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 7:
                    if (zzc((Object) t2, i)) {
                        zzamh.zzc(t, j, zzamh.zzh(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 8:
                    if (zzc((Object) t2, i)) {
                        zzamh.zza(t, j, zzamh.zze(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zzc((Object) t2, i)) {
                        zzamh.zza(t, j, zzamh.zze(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 11:
                    if (zzc((Object) t2, i)) {
                        zzamh.zza((Object) t, j, zzamh.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 12:
                    if (zzc((Object) t2, i)) {
                        zzamh.zza((Object) t, j, zzamh.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 13:
                    if (zzc((Object) t2, i)) {
                        zzamh.zza((Object) t, j, zzamh.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 14:
                    if (zzc((Object) t2, i)) {
                        zzamh.zza((Object) t, j, zzamh.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 15:
                    if (zzc((Object) t2, i)) {
                        zzamh.zza((Object) t, j, zzamh.zzc(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 16:
                    if (zzc((Object) t2, i)) {
                        zzamh.zza((Object) t, j, zzamh.zzd(t2, j));
                        zzb((Object) t, i);
                    }
                    break;
                case 17:
                    zza(t, t2, i);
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
                    this.zzp.zza(t, t2, j);
                    break;
                case 50:
                    zzale.zza(this.zzs, t, t2, j);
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
                    if (zzc(t2, i2, i)) {
                        zzamh.zza(t, j, zzamh.zze(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 60:
                    zzb(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (zzc(t2, i2, i)) {
                        zzamh.zza(t, j, zzamh.zze(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        zzale.zza(this.zzq, t, t2);
        if (this.zzh) {
            zzale.zza(this.zzr, t, t2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:169:0x062e A[Catch: all -> 0x00ca, TryCatch #4 {all -> 0x00ca, blocks: (B:48:0x00c4, B:53:0x00d2, B:167:0x0629, B:169:0x062e, B:170:0x0633, B:65:0x00fe, B:67:0x0113, B:68:0x0124, B:69:0x0135, B:70:0x0146, B:71:0x0157, B:73:0x0161, B:76:0x0168, B:77:0x016d, B:78:0x017a, B:79:0x018b, B:80:0x0199, B:81:0x01ab, B:82:0x01b3, B:83:0x01c5, B:84:0x01d7, B:85:0x01e9, B:86:0x01fb, B:87:0x020d, B:88:0x021f, B:89:0x0231, B:90:0x0243, B:92:0x0253, B:96:0x0274, B:93:0x025d, B:95:0x0265, B:97:0x0285, B:98:0x0297, B:99:0x02a5, B:100:0x02b3, B:101:0x02c1), top: B:195:0x00c4 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x063f A[LOOP:2: B:173:0x063b->B:175:0x063f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x0653  */
    /* JADX WARN: Code duplicated, block: B:184:0x0662 A[LOOP:1: B:182:0x065e->B:184:0x0662, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:186:0x0676  */
    /* JADX WARN: Code duplicated, block: B:208:0x0639 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final void zza(T t, zzald zzaldVar, zzaip zzaipVar) throws Throwable {
        zzamb zzambVar;
        int i;
        zzamb zzambVar2;
        T t2;
        Object obj;
        zzair<?> zzairVar;
        zzaip zzaipVar2;
        Object obj2;
        int i2;
        T t3 = t;
        zzaip zzaipVar3 = zzaipVar;
        zzaipVar.getClass();
        zzf(t);
        zzamb zzambVar3 = this.zzq;
        zzair<?> zzairVar2 = this.zzr;
        Object objZza = null;
        Object obj3 = null;
        while (true) {
            try {
                int iZzc = zzaldVar.zzc();
                int iZza = zza(iZzc);
                if (iZza < 0) {
                    if (iZzc == Integer.MAX_VALUE) {
                        for (int i3 = this.zzm; i3 < this.zzn; i3++) {
                            objZza = zza(t, this.zzl[i3], objZza, (zzamb<UT, Object>) zzambVar3, t);
                        }
                        if (objZza != null) {
                            zzambVar3.zzb(t3, objZza);
                            return;
                        }
                        return;
                    }
                    try {
                        Object objZza2 = !this.zzh ? null : zzairVar2.zza(zzaipVar3, this.zzg, iZzc);
                        if (objZza2 != null) {
                            Object objZzb = obj3 == null ? zzairVar2.zzb(t3) : obj3;
                            zzambVar2 = zzambVar3;
                            t2 = t3;
                            try {
                                objZza = zzairVar2.zza(t, zzaldVar, objZza2, zzaipVar, objZzb, objZza, zzambVar2);
                                obj3 = objZzb;
                            } catch (Throwable th) {
                                th = th;
                                t3 = t2;
                                zzambVar = zzambVar2;
                                while (i < this.zzn) {
                                    objZza = zza(t, this.zzl[i], objZza, (zzamb<UT, Object>) zzambVar, t);
                                }
                                if (objZza != null) {
                                    zzambVar.zzb(t3, objZza);
                                }
                                throw th;
                            }
                        } else {
                            zzambVar2 = zzambVar3;
                            t2 = t3;
                            zzambVar2.zza(zzaldVar);
                            if (objZza == null) {
                                objZza = zzambVar2.zzc(t2);
                            }
                            if (!zzambVar2.zza(objZza, zzaldVar)) {
                                int i4 = this.zzm;
                                while (i4 < this.zzn) {
                                    zzamb zzambVar4 = zzambVar2;
                                    objZza = zza(t, this.zzl[i4], objZza, (zzamb<UT, Object>) zzambVar4, t);
                                    i4++;
                                    t2 = t2;
                                    zzambVar2 = zzambVar4;
                                }
                                T t4 = t2;
                                zzamb zzambVar5 = zzambVar2;
                                if (objZza != null) {
                                    zzambVar5.zzb(t4, objZza);
                                    return;
                                }
                                return;
                            }
                        }
                        t3 = t2;
                        zzambVar3 = zzambVar2;
                    } catch (Throwable th2) {
                        th = th2;
                        zzambVar = zzambVar3;
                        t3 = t3;
                        while (i < this.zzn) {
                            objZza = zza(t, this.zzl[i], objZza, (zzamb<UT, Object>) zzambVar, t);
                        }
                        if (objZza != null) {
                            zzambVar.zzb(t3, objZza);
                        }
                        throw th;
                    }
                } else {
                    zzambVar = zzambVar3;
                    t3 = t3;
                    try {
                        int iZzc2 = zzc(iZza);
                        switch ((267386880 & iZzc2) >>> 20) {
                            case 0:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzamh.zza(t3, iZzc2 & 1048575, zzaldVar.zza());
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 1:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzamh.zza((Object) t3, iZzc2 & 1048575, zzaldVar.zzb());
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 2:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzamh.zza((Object) t3, iZzc2 & 1048575, zzaldVar.zzl());
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 3:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzamh.zza((Object) t3, iZzc2 & 1048575, zzaldVar.zzo());
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 4:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzamh.zza((Object) t3, iZzc2 & 1048575, zzaldVar.zzg());
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 5:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzamh.zza((Object) t3, iZzc2 & 1048575, zzaldVar.zzk());
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 6:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzamh.zza((Object) t3, iZzc2 & 1048575, zzaldVar.zzf());
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 7:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzamh.zzc(t3, iZzc2 & 1048575, zzaldVar.zzs());
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 8:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zza((Object) t3, iZzc2, zzaldVar);
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 9:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzakk zzakkVar = (zzakk) zza((Object) t3, iZza);
                                zzaldVar.zzb(zzakkVar, (zzalc<zzakk>) zze(iZza), zzaipVar2);
                                zza(t3, iZza, zzakkVar);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 10:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzamh.zza(t3, iZzc2 & 1048575, zzaldVar.zzp());
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 11:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzamh.zza((Object) t3, iZzc2 & 1048575, zzaldVar.zzj());
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 12:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                int iZze = zzaldVar.zze();
                                zzajh zzajhVarZzd = zzd(iZza);
                                if (zzajhVarZzd != null && !zzajhVarZzd.zza(iZze)) {
                                    objZza = zzale.zza(t3, iZzc, iZze, obj, zzambVar);
                                    zzairVar2 = zzairVar;
                                    zzaipVar3 = zzaipVar2;
                                    zzambVar3 = zzambVar;
                                }
                                zzamh.zza((Object) t3, iZzc2 & 1048575, iZze);
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 13:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzamh.zza((Object) t3, iZzc2 & 1048575, zzaldVar.zzh());
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 14:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzamh.zza((Object) t3, iZzc2 & 1048575, zzaldVar.zzm());
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 15:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzamh.zza((Object) t3, iZzc2 & 1048575, zzaldVar.zzi());
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 16:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzamh.zza((Object) t3, iZzc2 & 1048575, zzaldVar.zzn());
                                zzb((Object) t3, iZza);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 17:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzakk zzakkVar2 = (zzakk) zza((Object) t3, iZza);
                                zzaldVar.zza(zzakkVar2, (zzalc<zzakk>) zze(iZza), zzaipVar2);
                                zza(t3, iZza, zzakkVar2);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 18:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzc(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 19:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzg(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 20:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzi(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 21:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzq(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 22:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzh(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case ConnectionResult.API_DISABLED /* 23 */:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzf(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zze(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 25:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zza(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 26:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                if (zzg(iZzc2)) {
                                    zzaldVar.zzo(this.zzp.zza(t3, iZzc2 & 1048575));
                                } else {
                                    zzaldVar.zzn(this.zzp.zza(t3, iZzc2 & 1048575));
                                }
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 27:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzb((List) this.zzp.zza(t3, iZzc2 & 1048575), (zzalc) zze(iZza), zzaipVar2);
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 28:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzb(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 29:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzp(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 30:
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                List<Integer> listZza = this.zzp.zza(t3, iZzc2 & 1048575);
                                zzaldVar.zzd(listZza);
                                objZza = zzale.zza(t, iZzc, listZza, zzd(iZza), objZza, zzambVar);
                                zzairVar2 = zzairVar;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 31:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzj(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzk(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 33:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzl(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 34:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzm(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 35:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzc(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 36:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzg(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 37:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzi(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 38:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzq(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 39:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzh(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 40:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzf(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 41:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zze(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 42:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zza(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 43:
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzaldVar.zzp(this.zzp.zza(t3, iZzc2 & 1048575));
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 44:
                                List<Integer> listZza2 = this.zzp.zza(t3, iZzc2 & 1048575);
                                zzaldVar.zzd(listZza2);
                                obj2 = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                try {
                                    objZza = zzale.zza(t, iZzc, listZza2, zzd(iZza), obj2, zzambVar);
                                } catch (zzaji unused) {
                                    objZza = obj2;
                                    zzambVar.zza(zzaldVar);
                                    if (objZza == null) {
                                        objZza = zzambVar.zzc(t3);
                                    }
                                    if (!zzambVar.zza(objZza, zzaldVar)) {
                                        for (i2 = this.zzm; i2 < this.zzn; i2++) {
                                            objZza = zza(t, this.zzl[i2], objZza, (zzamb<UT, Object>) zzambVar, t);
                                        }
                                        if (objZza != null) {
                                            zzambVar.zzb(t3, objZza);
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    objZza = obj2;
                                    for (i = this.zzm; i < this.zzn; i++) {
                                        objZza = zza(t, this.zzl[i], objZza, (zzamb<UT, Object>) zzambVar, t);
                                    }
                                    if (objZza != null) {
                                        zzambVar.zzb(t3, objZza);
                                    }
                                    throw th;
                                }
                                zzairVar2 = zzairVar;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 45:
                                zzaldVar.zzj(this.zzp.zza(t3, iZzc2 & 1048575));
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 46:
                                zzaldVar.zzk(this.zzp.zza(t3, iZzc2 & 1048575));
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 47:
                                zzaldVar.zzl(this.zzp.zza(t3, iZzc2 & 1048575));
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 48:
                                zzaldVar.zzm(this.zzp.zza(t3, iZzc2 & 1048575));
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 49:
                                zzaldVar.zza((List) this.zzp.zza(t3, iZzc2 & 1048575), (zzalc) zze(iZza), zzaipVar3);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 50:
                                Object objZzf = zzf(iZza);
                                long jZzc = zzc(iZza) & 1048575;
                                Object objZze = zzamh.zze(t3, jZzc);
                                if (objZze == null) {
                                    objZze = this.zzs.zzb(objZzf);
                                    zzamh.zza(t3, jZzc, objZze);
                                } else if (this.zzs.zzf(objZze)) {
                                    Object objZzb2 = this.zzs.zzb(objZzf);
                                    this.zzs.zza(objZzb2, objZze);
                                    zzamh.zza(t3, jZzc, objZzb2);
                                    objZze = objZzb2;
                                }
                                zzaldVar.zza(this.zzs.zze(objZze), this.zzs.zza(objZzf), zzaipVar3);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 51:
                                zzamh.zza(t3, iZzc2 & 1048575, Double.valueOf(zzaldVar.zza()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 52:
                                zzamh.zza(t3, iZzc2 & 1048575, Float.valueOf(zzaldVar.zzb()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 53:
                                zzamh.zza(t3, iZzc2 & 1048575, Long.valueOf(zzaldVar.zzl()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 54:
                                zzamh.zza(t3, iZzc2 & 1048575, Long.valueOf(zzaldVar.zzo()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 55:
                                zzamh.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzaldVar.zzg()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 56:
                                zzamh.zza(t3, iZzc2 & 1048575, Long.valueOf(zzaldVar.zzk()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 57:
                                zzamh.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzaldVar.zzf()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 58:
                                zzamh.zza(t3, iZzc2 & 1048575, Boolean.valueOf(zzaldVar.zzs()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 59:
                                zza((Object) t3, iZzc2, zzaldVar);
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 60:
                                zzakk zzakkVar3 = (zzakk) zza(t3, iZzc, iZza);
                                zzaldVar.zzb(zzakkVar3, (zzalc<zzakk>) zze(iZza), zzaipVar3);
                                zza(t3, iZzc, iZza, zzakkVar3);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 61:
                                zzamh.zza(t3, iZzc2 & 1048575, zzaldVar.zzp());
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 62:
                                zzamh.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzaldVar.zzj()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 63:
                                int iZze2 = zzaldVar.zze();
                                zzajh zzajhVarZzd2 = zzd(iZza);
                                if (zzajhVarZzd2 != null && !zzajhVarZzd2.zza(iZze2)) {
                                    objZza = zzale.zza(t3, iZzc, iZze2, objZza, zzambVar);
                                    t3 = t3;
                                    zzambVar3 = zzambVar;
                                }
                                zzamh.zza(t3, iZzc2 & 1048575, Integer.valueOf(iZze2));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                                zzamh.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzaldVar.zzh()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                zzamh.zza(t3, iZzc2 & 1048575, Long.valueOf(zzaldVar.zzm()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 66:
                                zzamh.zza(t3, iZzc2 & 1048575, Integer.valueOf(zzaldVar.zzi()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 67:
                                zzamh.zza(t3, iZzc2 & 1048575, Long.valueOf(zzaldVar.zzn()));
                                zzb(t3, iZzc, iZza);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            case 68:
                                zzakk zzakkVar4 = (zzakk) zza(t3, iZzc, iZza);
                                zzaldVar.zza(zzakkVar4, (zzalc<zzakk>) zze(iZza), zzaipVar3);
                                zza(t3, iZzc, iZza, zzakkVar4);
                                obj = objZza;
                                zzairVar = zzairVar2;
                                zzaipVar2 = zzaipVar3;
                                zzairVar2 = zzairVar;
                                objZza = obj;
                                zzaipVar3 = zzaipVar2;
                                zzambVar3 = zzambVar;
                                break;
                            default:
                                if (objZza == null) {
                                    try {
                                        try {
                                            objZza = zzambVar.zzc(t3);
                                        } catch (Throwable th4) {
                                            th = th4;
                                            while (i < this.zzn) {
                                                objZza = zza(t, this.zzl[i], objZza, (zzamb<UT, Object>) zzambVar, t);
                                            }
                                            if (objZza != null) {
                                                zzambVar.zzb(t3, objZza);
                                            }
                                            throw th;
                                        }
                                    } catch (zzaji unused2) {
                                        obj2 = objZza;
                                        zzairVar = zzairVar2;
                                        zzaipVar2 = zzaipVar3;
                                        objZza = obj2;
                                        zzambVar.zza(zzaldVar);
                                        if (objZza == null) {
                                            objZza = zzambVar.zzc(t3);
                                        }
                                        if (!zzambVar.zza(objZza, zzaldVar)) {
                                            while (i2 < this.zzn) {
                                                objZza = zza(t, this.zzl[i2], objZza, (zzamb<UT, Object>) zzambVar, t);
                                            }
                                            if (objZza != null) {
                                                zzambVar.zzb(t3, objZza);
                                                return;
                                            }
                                            return;
                                        }
                                        zzairVar2 = zzairVar;
                                        zzaipVar3 = zzaipVar2;
                                        zzambVar3 = zzambVar;
                                        break;
                                    }
                                }
                                try {
                                    if (!zzambVar.zza(objZza, zzaldVar)) {
                                        for (int i5 = this.zzm; i5 < this.zzn; i5++) {
                                            objZza = zza(t, this.zzl[i5], objZza, (zzamb<UT, Object>) zzambVar, t);
                                        }
                                        if (objZza != null) {
                                            zzambVar.zzb(t3, objZza);
                                            return;
                                        }
                                        return;
                                    }
                                    t3 = t3;
                                } catch (zzaji unused3) {
                                    zzairVar = zzairVar2;
                                    zzaipVar2 = zzaipVar3;
                                    zzambVar.zza(zzaldVar);
                                    if (objZza == null) {
                                        objZza = zzambVar.zzc(t3);
                                    }
                                    if (!zzambVar.zza(objZza, zzaldVar)) {
                                        while (i2 < this.zzn) {
                                            objZza = zza(t, this.zzl[i2], objZza, (zzamb<UT, Object>) zzambVar, t);
                                        }
                                        if (objZza != null) {
                                            zzambVar.zzb(t3, objZza);
                                            return;
                                        }
                                        return;
                                    }
                                    zzairVar2 = zzairVar;
                                    zzaipVar3 = zzaipVar2;
                                }
                                zzambVar3 = zzambVar;
                                break;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final void zza(T t, byte[] bArr, int i, int i2, zzahl zzahlVar) throws IOException {
        zza(t, bArr, i, i2, 0, zzahlVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void zza(T t, T t2, int i) {
        if (zzc((Object) t2, i)) {
            long jZzc = zzc(i) & 1048575;
            Unsafe unsafe = zzb;
            Object object = unsafe.getObject(t2, jZzc);
            if (object != null) {
                zzalc zzalcVarZze = zze(i);
                if (!zzc((Object) t, i)) {
                    if (!zzg(object)) {
                        unsafe.putObject(t, jZzc, object);
                    } else {
                        Object objZza = zzalcVarZze.zza();
                        zzalcVarZze.zza(objZza, object);
                        unsafe.putObject(t, jZzc, objZza);
                    }
                    zzb((Object) t, i);
                    return;
                }
                Object object2 = unsafe.getObject(t, jZzc);
                if (!zzg(object2)) {
                    Object objZza2 = zzalcVarZze.zza();
                    zzalcVarZze.zza(objZza2, object2);
                    unsafe.putObject(t, jZzc, objZza2);
                    object2 = objZza2;
                }
                zzalcVarZze.zza(object2, object);
                return;
            }
            throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + String.valueOf(t2));
        }
    }

    private final void zza(Object obj, int i, zzald zzaldVar) throws IOException {
        if (zzg(i)) {
            zzamh.zza(obj, i & 1048575, zzaldVar.zzr());
        } else if (this.zzi) {
            zzamh.zza(obj, i & 1048575, zzaldVar.zzq());
        } else {
            zzamh.zza(obj, i & 1048575, zzaldVar.zzp());
        }
    }

    private final void zza(T t, int i, Object obj) {
        zzb.putObject(t, zzc(i) & 1048575, obj);
        zzb((Object) t, i);
    }

    private final void zza(T t, int i, int i2, Object obj) {
        zzb.putObject(t, zzc(i2) & 1048575, obj);
        zzb(t, i, i2);
    }

    private final <K, V> void zza(zzanb zzanbVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzanbVar.zza(i, this.zzs.zza(zzf(i2)), this.zzs.zzd(obj));
        }
    }

    private static void zza(int i, Object obj, zzanb zzanbVar) throws IOException {
        if (obj instanceof String) {
            zzanbVar.zza(i, (String) obj);
        } else {
            zzanbVar.zza(i, (zzahm) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:176:0x054b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzalc
    public final void zza(T t, zzanb zzanbVar) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it;
        int i;
        int i2;
        int i3;
        boolean z;
        int i4;
        Unsafe unsafe;
        boolean z2;
        Iterator itZzc;
        Map.Entry<?, ?> entry2;
        zzanb zzanbVar2 = zzanbVar;
        int i5 = 267386880;
        int i6 = 1048575;
        if (zzanbVar.zza() == zzana.zzb) {
            zza(this.zzq, t, zzanbVar2);
            if (this.zzh) {
                zzais<T> zzaisVarZza = this.zzr.zza(t);
                if (zzaisVarZza.zza.isEmpty()) {
                    itZzc = null;
                    entry2 = null;
                } else {
                    itZzc = zzaisVarZza.zzc();
                    entry2 = (Map.Entry) itZzc.next();
                }
            } else {
                itZzc = null;
                entry2 = null;
            }
            for (int length = this.zzc.length - 3; length >= 0; length -= 3) {
                int iZzc = zzc(length);
                int i7 = this.zzc[length];
                while (entry2 != null && this.zzr.zza(entry2) > i7) {
                    this.zzr.zza(zzanbVar2, entry2);
                    entry2 = itZzc.hasNext() ? (Map.Entry) itZzc.next() : null;
                }
                switch ((iZzc & 267386880) >>> 20) {
                    case 0:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zza(i7, zzamh.zza(t, iZzc & 1048575));
                        }
                        break;
                    case 1:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zza(i7, zzamh.zzb(t, iZzc & 1048575));
                        }
                        break;
                    case 2:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zzb(i7, zzamh.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 3:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zze(i7, zzamh.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 4:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zzc(i7, zzamh.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 5:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zza(i7, zzamh.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 6:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zzb(i7, zzamh.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 7:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zza(i7, zzamh.zzh(t, iZzc & 1048575));
                        }
                        break;
                    case 8:
                        if (zzc((Object) t, length)) {
                            zza(i7, zzamh.zze(t, iZzc & 1048575), zzanbVar2);
                        }
                        break;
                    case 9:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zzb(i7, zzamh.zze(t, iZzc & 1048575), zze(length));
                        }
                        break;
                    case 10:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zza(i7, (zzahm) zzamh.zze(t, iZzc & 1048575));
                        }
                        break;
                    case 11:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zzf(i7, zzamh.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 12:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zza(i7, zzamh.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 13:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zzd(i7, zzamh.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 14:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zzc(i7, zzamh.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 15:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zze(i7, zzamh.zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 16:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zzd(i7, zzamh.zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 17:
                        if (zzc((Object) t, length)) {
                            zzanbVar2.zza(i7, zzamh.zze(t, iZzc & 1048575), zze(length));
                        }
                        break;
                    case 18:
                        zzale.zzb(this.zzc[length], (List<Double>) zzamh.zze(t, iZzc & 1048575), zzanbVar2, false);
                        break;
                    case 19:
                        zzale.zzf(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, false);
                        break;
                    case 20:
                        zzale.zzh(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, false);
                        break;
                    case 21:
                        zzale.zzn(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, false);
                        break;
                    case 22:
                        zzale.zzg(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, false);
                        break;
                    case ConnectionResult.API_DISABLED /* 23 */:
                        zzale.zze(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, false);
                        break;
                    case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                        zzale.zzd(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, false);
                        break;
                    case 25:
                        zzale.zza(this.zzc[length], (List<Boolean>) zzamh.zze(t, iZzc & 1048575), zzanbVar2, false);
                        break;
                    case 26:
                        zzale.zzb(this.zzc[length], (List<String>) zzamh.zze(t, iZzc & 1048575), zzanbVar2);
                        break;
                    case 27:
                        zzale.zzb(this.zzc[length], (List<?>) zzamh.zze(t, iZzc & 1048575), zzanbVar2, zze(length));
                        break;
                    case 28:
                        zzale.zza(this.zzc[length], (List<zzahm>) zzamh.zze(t, iZzc & 1048575), zzanbVar2);
                        break;
                    case 29:
                        zzale.zzm(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, false);
                        break;
                    case 30:
                        zzale.zzc(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, false);
                        break;
                    case 31:
                        zzale.zzi(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, false);
                        break;
                    case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                        zzale.zzj(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, false);
                        break;
                    case 33:
                        zzale.zzk(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, false);
                        break;
                    case 34:
                        zzale.zzl(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, false);
                        break;
                    case 35:
                        zzale.zzb(this.zzc[length], (List<Double>) zzamh.zze(t, iZzc & 1048575), zzanbVar2, true);
                        break;
                    case 36:
                        zzale.zzf(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, true);
                        break;
                    case 37:
                        zzale.zzh(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, true);
                        break;
                    case 38:
                        zzale.zzn(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, true);
                        break;
                    case 39:
                        zzale.zzg(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, true);
                        break;
                    case 40:
                        zzale.zze(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, true);
                        break;
                    case 41:
                        zzale.zzd(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, true);
                        break;
                    case 42:
                        zzale.zza(this.zzc[length], (List<Boolean>) zzamh.zze(t, iZzc & 1048575), zzanbVar2, true);
                        break;
                    case 43:
                        zzale.zzm(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, true);
                        break;
                    case 44:
                        zzale.zzc(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, true);
                        break;
                    case 45:
                        zzale.zzi(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, true);
                        break;
                    case 46:
                        zzale.zzj(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, true);
                        break;
                    case 47:
                        zzale.zzk(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, true);
                        break;
                    case 48:
                        zzale.zzl(this.zzc[length], (List) zzamh.zze(t, iZzc & 1048575), zzanbVar2, true);
                        break;
                    case 49:
                        zzale.zza(this.zzc[length], (List<?>) zzamh.zze(t, iZzc & 1048575), zzanbVar2, zze(length));
                        break;
                    case 50:
                        zza(zzanbVar2, i7, zzamh.zze(t, iZzc & 1048575), length);
                        break;
                    case 51:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zza(i7, zza(t, iZzc & 1048575));
                        }
                        break;
                    case 52:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zza(i7, zzb(t, iZzc & 1048575));
                        }
                        break;
                    case 53:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zzb(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 54:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zze(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 55:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zzc(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 56:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zza(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 57:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zzb(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 58:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zza(i7, zze(t, iZzc & 1048575));
                        }
                        break;
                    case 59:
                        if (zzc(t, i7, length)) {
                            zza(i7, zzamh.zze(t, iZzc & 1048575), zzanbVar2);
                        }
                        break;
                    case 60:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zzb(i7, zzamh.zze(t, iZzc & 1048575), zze(length));
                        }
                        break;
                    case 61:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zza(i7, (zzahm) zzamh.zze(t, iZzc & 1048575));
                        }
                        break;
                    case 62:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zzf(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 63:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zza(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zzd(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zzc(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 66:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zze(i7, zzc(t, iZzc & 1048575));
                        }
                        break;
                    case 67:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zzd(i7, zzd(t, iZzc & 1048575));
                        }
                        break;
                    case 68:
                        if (zzc(t, i7, length)) {
                            zzanbVar2.zza(i7, zzamh.zze(t, iZzc & 1048575), zze(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                this.zzr.zza(zzanbVar2, entry2);
                entry2 = itZzc.hasNext() ? (Map.Entry) itZzc.next() : null;
            }
            return;
        }
        if (this.zzh) {
            zzais<T> zzaisVarZza2 = this.zzr.zza(t);
            if (zzaisVarZza2.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzd = zzaisVarZza2.zzd();
                entry = (Map.Entry) itZzd.next();
                it = itZzd;
            }
        } else {
            entry = null;
            it = null;
        }
        int length2 = this.zzc.length;
        Unsafe unsafe2 = zzb;
        int i8 = 0;
        int i9 = 0;
        int i10 = 1048575;
        while (i9 < length2) {
            int iZzc2 = zzc(i9);
            int[] iArr = this.zzc;
            int i11 = iArr[i9];
            int i12 = (iZzc2 & i5) >>> 20;
            if (i12 <= 17) {
                int i13 = iArr[i9 + 2];
                int i14 = i13 & i6;
                if (i14 != i10) {
                    i8 = i14 == i6 ? 0 : unsafe2.getInt(t, i14);
                    i10 = i14;
                } else {
                    it = it;
                }
                i2 = i8;
                i3 = 1 << (i13 >>> 20);
                i = i10;
            } else {
                it = it;
                i = i10;
                i2 = i8;
                i3 = 0;
            }
            while (entry != null && this.zzr.zza(entry) <= i11) {
                this.zzr.zza(zzanbVar2, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iZzc2 & 1048575;
            switch (i12) {
                case 0:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zza(i11, zzamh.zza(t, j));
                    }
                    break;
                case 1:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zza(i11, zzamh.zzb(t, j));
                    }
                    break;
                case 2:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zzb(i11, unsafe.getLong(t, j));
                    }
                    break;
                case 3:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zze(i11, unsafe.getLong(t, j));
                    }
                    break;
                case 4:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zzc(i11, unsafe.getInt(t, j));
                    }
                    break;
                case 5:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zza(i11, unsafe.getLong(t, j));
                    }
                    break;
                case 6:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zzb(i11, unsafe.getInt(t, j));
                    }
                    break;
                case 7:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zza(i11, zzamh.zzh(t, j));
                    }
                    break;
                case 8:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zza(i11, unsafe.getObject(t, j), zzanbVar2);
                    }
                    break;
                case 9:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zzb(i11, unsafe.getObject(t, j), zze(i4));
                    }
                    break;
                case 10:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zza(i11, (zzahm) unsafe.getObject(t, j));
                    }
                    break;
                case 11:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zzf(i11, unsafe.getInt(t, j));
                    }
                    break;
                case 12:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zza(i11, unsafe.getInt(t, j));
                    }
                    break;
                case 13:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zzd(i11, unsafe.getInt(t, j));
                    }
                    break;
                case 14:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zzc(i11, unsafe.getLong(t, j));
                    }
                    break;
                case 15:
                    i = i;
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zze(i11, unsafe.getInt(t, j));
                    }
                    break;
                case 16:
                    entry = entry;
                    length2 = length2;
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    i = i;
                    if (zza(t, i4, i, i2, i3)) {
                        zzanbVar2.zzd(i11, unsafe.getLong(t, j));
                    }
                    break;
                case 17:
                    z = false;
                    entry = entry;
                    i4 = i9;
                    length2 = length2;
                    unsafe = unsafe2;
                    if (zza(t, i9, i, i2, i3)) {
                        zzanbVar2 = zzanbVar;
                        zzanbVar2.zza(i11, unsafe.getObject(t, j), zze(i4));
                    } else {
                        zzanbVar2 = zzanbVar;
                    }
                    i = i;
                    break;
                case 18:
                    z2 = false;
                    zzale.zzb(this.zzc[i9], (List<Double>) unsafe2.getObject(t, j), zzanbVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 19:
                    z2 = false;
                    zzale.zzf(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 20:
                    z2 = false;
                    zzale.zzh(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 21:
                    z2 = false;
                    zzale.zzn(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 22:
                    z2 = false;
                    zzale.zzg(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    z2 = false;
                    zzale.zze(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                    z2 = false;
                    zzale.zzd(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 25:
                    z2 = false;
                    zzale.zza(this.zzc[i9], (List<Boolean>) unsafe2.getObject(t, j), zzanbVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 26:
                    zzale.zzb(this.zzc[i9], (List<String>) unsafe2.getObject(t, j), zzanbVar2);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 27:
                    zzale.zzb(this.zzc[i9], (List<?>) unsafe2.getObject(t, j), zzanbVar2, zze(i9));
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 28:
                    zzale.zza(this.zzc[i9], (List<zzahm>) unsafe2.getObject(t, j), zzanbVar2);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 29:
                    z2 = false;
                    zzale.zzm(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 30:
                    z2 = false;
                    zzale.zzc(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 31:
                    z2 = false;
                    zzale.zzi(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case UserVerificationMethods.USER_VERIFY_LOCATION /* 32 */:
                    z2 = false;
                    zzale.zzj(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 33:
                    z2 = false;
                    zzale.zzk(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 34:
                    z2 = false;
                    zzale.zzl(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, false);
                    z = z2;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 35:
                    zzale.zzb(this.zzc[i9], (List<Double>) unsafe2.getObject(t, j), zzanbVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 36:
                    zzale.zzf(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 37:
                    zzale.zzh(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 38:
                    zzale.zzn(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 39:
                    zzale.zzg(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 40:
                    zzale.zze(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 41:
                    zzale.zzd(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 42:
                    zzale.zza(this.zzc[i9], (List<Boolean>) unsafe2.getObject(t, j), zzanbVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 43:
                    zzale.zzm(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 44:
                    zzale.zzc(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 45:
                    zzale.zzi(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 46:
                    zzale.zzj(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 47:
                    zzale.zzk(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 48:
                    zzale.zzl(this.zzc[i9], (List) unsafe2.getObject(t, j), zzanbVar2, true);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 49:
                    zzale.zza(this.zzc[i9], (List<?>) unsafe2.getObject(t, j), zzanbVar2, zze(i9));
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 50:
                    zza(zzanbVar2, i11, unsafe2.getObject(t, j), i9);
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 51:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zza(i11, zza(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 52:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zza(i11, zzb(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 53:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zzb(i11, zzd(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 54:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zze(i11, zzd(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 55:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zzc(i11, zzc(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 56:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zza(i11, zzd(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 57:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zzb(i11, zzc(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 58:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zza(i11, zze(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 59:
                    if (zzc(t, i11, i9)) {
                        zza(i11, unsafe2.getObject(t, j), zzanbVar2);
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 60:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zzb(i11, unsafe2.getObject(t, j), zze(i9));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 61:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zza(i11, (zzahm) unsafe2.getObject(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 62:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zzf(i11, zzc(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 63:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zza(i11, zzc(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case UserVerificationMethods.USER_VERIFY_EYEPRINT /* 64 */:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zzd(i11, zzc(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zzc(i11, zzd(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 66:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zze(i11, zzc(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 67:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zzd(i11, zzd(t, j));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                case 68:
                    if (zzc(t, i11, i9)) {
                        zzanbVar2.zza(i11, unsafe2.getObject(t, j), zze(i9));
                    }
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
                default:
                    z = false;
                    i4 = i9;
                    unsafe = unsafe2;
                    break;
            }
            i9 = i4 + 3;
            i8 = i2;
            unsafe2 = unsafe;
            i6 = 1048575;
            it = it;
            entry = entry;
            length2 = length2;
            i10 = i;
            i5 = 267386880;
        }
        Iterator it2 = it;
        while (entry != null) {
            this.zzr.zza(zzanbVar2, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        zza(this.zzq, t, zzanbVar2);
    }

    private static <UT, UB> void zza(zzamb<UT, UB> zzambVar, T t, zzanb zzanbVar) throws IOException {
        zzambVar.zzb(zzambVar.zzd(t), zzanbVar);
    }

    private final boolean zza(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzc((Object) t, i);
        }
        return (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzalc zzalcVar) {
        return zzalcVar.zzd(zzamh.zze(obj, i & 1048575));
    }
}
