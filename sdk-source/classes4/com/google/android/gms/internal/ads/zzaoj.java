package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzaoj implements zzaon {
    private static final byte[] zza = {73, 68, 51};
    private final boolean zzb;

    @Nullable
    private final String zze;
    private final int zzf;
    private final String zzg;
    private String zzh;
    private zzagh zzi;
    private zzagh zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private int zzr;
    private boolean zzs;
    private int zzu;
    private zzagh zzw;
    private long zzx;
    private final zzeq zzc = new zzeq(new byte[7], 7);
    private final zzer zzd = new zzer(Arrays.copyOf(zza, 10));
    private int zzp = -1;
    private int zzq = -1;
    private long zzt = -9223372036854775807L;
    private long zzv = -9223372036854775807L;

    public zzaoj(boolean z, @Nullable String str, int i, String str2) {
        this.zzb = z;
        this.zze = str;
        this.zzf = i;
        this.zzg = str2;
        zzi();
    }

    public static boolean zzf(int i) {
        return (i & 65526) == 65520;
    }

    private final void zzg() {
        this.zzo = false;
        zzi();
    }

    private final boolean zzh(zzer zzerVar, byte[] bArr, int i) {
        int iMin = Math.min(zzerVar.zzd(), i - this.zzl);
        zzerVar.zzm(bArr, this.zzl, iMin);
        int i2 = this.zzl + iMin;
        this.zzl = i2;
        return i2 == i;
    }

    private final void zzi() {
        this.zzk = 0;
        this.zzl = 0;
        this.zzm = UserVerificationMethods.USER_VERIFY_HANDPRINT;
    }

    private final void zzj(zzagh zzaghVar, long j, int i, int i2) {
        this.zzk = 4;
        this.zzl = i;
        this.zzw = zzaghVar;
        this.zzx = j;
        this.zzu = i2;
    }

    private final void zzk() {
        this.zzk = 3;
        this.zzl = 0;
    }

    private static final boolean zzl(byte b, byte b2) {
        return zzf((b2 & 255) | 65280);
    }

    private static final boolean zzm(zzer zzerVar, byte[] bArr, int i) {
        if (zzerVar.zzd() < i) {
            return false;
        }
        zzerVar.zzm(bArr, 0, i);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zza() {
        this.zzv = -9223372036854775807L;
        zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zzb(zzaex zzaexVar, zzaqb zzaqbVar) {
        zzaqbVar.zza();
        this.zzh = zzaqbVar.zzc();
        zzagh zzaghVarZzu = zzaexVar.zzu(zzaqbVar.zzb(), 1);
        this.zzi = zzaghVarZzu;
        this.zzw = zzaghVarZzu;
        if (!this.zzb) {
            this.zzj = new zzaer();
            return;
        }
        zzaqbVar.zza();
        zzagh zzaghVarZzu2 = zzaexVar.zzu(zzaqbVar.zzb(), 5);
        this.zzj = zzaghVarZzu2;
        zzt zztVar = new zzt();
        zztVar.zza(zzaqbVar.zzc());
        zztVar.zzl(this.zzg);
        zztVar.zzm("application/id3");
        zzaghVarZzu2.zzz(zztVar.zzM());
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zzc(long j, int i) {
        this.zzv = j;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x024f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x024f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x024f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x0208  */
    /* JADX WARN: Code duplicated, block: B:75:0x0216  */
    /* JADX WARN: Code duplicated, block: B:77:0x0221  */
    /* JADX WARN: Code duplicated, block: B:79:0x0225  */
    /* JADX WARN: Code duplicated, block: B:81:0x0228  */
    /* JADX WARN: Code duplicated, block: B:86:0x0237  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zzd(zzer zzerVar) throws zzat {
        int i;
        char c;
        int i2;
        int i3;
        int iZzj;
        byte[] bArrZzi;
        int iZze;
        int i4;
        byte b;
        int i5;
        int i6;
        int i7;
        byte b2;
        int i8 = 0;
        int i9 = 2;
        this.zzi.getClass();
        String str = zzfj.zza;
        while (zzerVar.zzd() > 0) {
            int i10 = this.zzk;
            char c2 = 7;
            if (i10 == 0) {
                byte[] bArrZzi2 = zzerVar.zzi();
                int iZzg = zzerVar.zzg();
                int iZze2 = zzerVar.zze();
                while (true) {
                    if (iZzg < iZze2) {
                        int i11 = iZzg + 1;
                        byte b3 = bArrZzi2[iZzg];
                        int i12 = b3 & 255;
                        if (this.zzm == 512 && zzl((byte) -1, (byte) i12)) {
                            if (!this.zzo) {
                                int i13 = iZzg - 1;
                                zzerVar.zzh(iZzg);
                                zzeq zzeqVar = this.zzc;
                                if (zzm(zzerVar, zzeqVar.zza, 1)) {
                                    zzeqVar.zzf(4);
                                    int iZzj2 = zzeqVar.zzj(1);
                                    int i14 = this.zzp;
                                    if (i14 != -1 && iZzj2 != i14) {
                                        c2 = 7;
                                    } else if (this.zzq == -1) {
                                        if (zzm(zzerVar, zzeqVar.zza, 4)) {
                                            zzeqVar.zzf(14);
                                            iZzj = zzeqVar.zzj(13);
                                            c2 = 7;
                                            if (iZzj >= 7) {
                                                bArrZzi = zzerVar.zzi();
                                                iZze = zzerVar.zze();
                                                i4 = i13 + iZzj;
                                                if (i4 >= iZze) {
                                                    b = bArrZzi[i4];
                                                    if (b == -1) {
                                                        i7 = i4 + 1;
                                                        if (i7 != iZze) {
                                                            b2 = bArrZzi[i7];
                                                            if (zzl((byte) -1, b2) || ((b2 & 8) >> 3) != iZzj2) {
                                                            }
                                                        }
                                                    } else if (b == 73 || ((i5 = i4 + 1) != iZze && (bArrZzi[i5] != 68 || ((i6 = i4 + 2) != iZze && bArrZzi[i6] != 51)))) {
                                                    }
                                                }
                                            }
                                        }
                                    } else if (zzm(zzerVar, zzeqVar.zza, 1)) {
                                        zzeqVar.zzf(i9);
                                        if (zzeqVar.zzj(4) == this.zzq) {
                                            zzerVar.zzh(iZzg + 1);
                                            if (zzm(zzerVar, zzeqVar.zza, 4)) {
                                                zzeqVar.zzf(14);
                                                iZzj = zzeqVar.zzj(13);
                                                c2 = 7;
                                                if (iZzj >= 7) {
                                                    bArrZzi = zzerVar.zzi();
                                                    iZze = zzerVar.zze();
                                                    i4 = i13 + iZzj;
                                                    if (i4 >= iZze) {
                                                        b = bArrZzi[i4];
                                                        if (b == -1) {
                                                            i7 = i4 + 1;
                                                            if (i7 != iZze) {
                                                                b2 = bArrZzi[i7];
                                                                if (zzl((byte) -1, b2)) {
                                                                }
                                                            }
                                                        } else if (b == 73) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            c2 = 7;
                                        }
                                    }
                                } else {
                                    c2 = 7;
                                }
                            }
                            this.zzr = (b3 & 8) >> 3;
                            this.zzn = 1 == ((b3 & 1) ^ 1);
                            if (this.zzo) {
                                zzk();
                            } else {
                                this.zzk = 1;
                                this.zzl = 0;
                            }
                            zzerVar.zzh(i11);
                            i8 = 0;
                            i9 = 2;
                        } else {
                            c2 = c2;
                        }
                        int i15 = this.zzm;
                        int i16 = i15 | i12;
                        if (i16 == 329) {
                            i = 2;
                            c = 3;
                            i2 = 0;
                            i3 = 768;
                        } else if (i16 == 511) {
                            i = 2;
                            c = 3;
                            i2 = 0;
                            i3 = 512;
                        } else if (i16 == 836) {
                            i = 2;
                            c = 3;
                            i2 = 0;
                            i3 = UserVerificationMethods.USER_VERIFY_ALL;
                        } else if (i16 == 1075) {
                            this.zzk = 2;
                            this.zzl = 3;
                            this.zzu = 0;
                            this.zzd.zzh(0);
                            zzerVar.zzh(i11);
                            i9 = 2;
                            i8 = 0;
                        } else if (i15 != 256) {
                            this.zzm = UserVerificationMethods.USER_VERIFY_HANDPRINT;
                            i8 = 0;
                            i9 = 2;
                        } else {
                            i = 2;
                            c = 3;
                            i2 = 0;
                            i8 = i2;
                            iZzg = i11;
                            i9 = i;
                        }
                        this.zzm = i3;
                        i8 = i2;
                        iZzg = i11;
                        i9 = i;
                    } else {
                        zzerVar.zzh(iZzg);
                    }
                }
            } else if (i10 != 1) {
                if (i10 == i9) {
                    zzer zzerVar2 = this.zzd;
                    if (zzh(zzerVar, zzerVar2.zzi(), 10)) {
                        this.zzj.zzc(zzerVar2, 10);
                        zzerVar2.zzh(6);
                        zzj(this.zzj, 0L, 10, zzerVar2.zzG() + 10);
                    }
                } else if (i10 != 3) {
                    int iMin = Math.min(zzerVar.zzd(), this.zzu - this.zzl);
                    this.zzw.zzc(zzerVar, iMin);
                    int i17 = this.zzl + iMin;
                    this.zzl = i17;
                    if (i17 == this.zzu) {
                        zzgrc.zzi(this.zzv != -9223372036854775807L ? 1 : i8);
                        this.zzw.zze(this.zzv, 1, this.zzu, 0, null);
                        this.zzv += this.zzx;
                        zzi();
                    }
                } else {
                    int i18 = true != this.zzn ? 5 : 7;
                    zzeq zzeqVar2 = this.zzc;
                    if (zzh(zzerVar, zzeqVar2.zza, i18)) {
                        zzeqVar2.zzf(i8);
                        if (this.zzs) {
                            zzeqVar2.zzh(10);
                        } else {
                            int iZzj3 = zzeqVar2.zzj(i9) + 1;
                            if (iZzj3 != i9) {
                                StringBuilder sb = new StringBuilder(String.valueOf(iZzj3).length() + 50);
                                sb.append("Detected audio object type: ");
                                sb.append(iZzj3);
                                sb.append(", but assuming AAC LC.");
                                zzee.zzc("AdtsReader", sb.toString());
                            }
                            zzeqVar2.zzh(5);
                            int iZzj4 = zzeqVar2.zzj(3);
                            int i19 = this.zzq;
                            byte b4 = (byte) (((iZzj4 << 3) & 120) | ((i19 << 7) & UserVerificationMethods.USER_VERIFY_PATTERN));
                            byte[] bArr = new byte[i9];
                            bArr[i8] = (byte) (((i19 >> 1) & 7) | 16);
                            bArr[1] = b4;
                            zzads zzadsVarZza = zzadt.zza(bArr);
                            zzt zztVar = new zzt();
                            zztVar.zza(this.zzh);
                            zztVar.zzl(this.zzg);
                            zztVar.zzm("audio/mp4a-latm");
                            zztVar.zzj(zzadsVarZza.zzc);
                            zztVar.zzE(zzadsVarZza.zzb);
                            zztVar.zzF(zzadsVarZza.zza);
                            zztVar.zzp(Collections.singletonList(bArr));
                            zztVar.zze(this.zze);
                            zztVar.zzg(this.zzf);
                            zzv zzvVarZzM = zztVar.zzM();
                            this.zzt = 1024000000 / ((long) zzvVarZzM.zzH);
                            this.zzi.zzz(zzvVarZzM);
                            this.zzs = true;
                        }
                        zzeqVar2.zzh(4);
                        int iZzj5 = zzeqVar2.zzj(13);
                        zzj(this.zzi, this.zzt, 0, this.zzn ? iZzj5 - 9 : iZzj5 - 7);
                    }
                }
            } else if (zzerVar.zzd() != 0) {
                zzeq zzeqVar3 = this.zzc;
                zzeqVar3.zza[i8] = zzerVar.zzi()[zzerVar.zzg()];
                zzeqVar3.zzf(i9);
                int iZzj6 = zzeqVar3.zzj(4);
                int i20 = this.zzq;
                if (i20 == -1 || iZzj6 == i20) {
                    if (!this.zzo) {
                        this.zzo = true;
                        this.zzp = this.zzr;
                        this.zzq = iZzj6;
                    }
                    zzk();
                } else {
                    zzg();
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaon
    public final void zze(boolean z) {
    }
}
