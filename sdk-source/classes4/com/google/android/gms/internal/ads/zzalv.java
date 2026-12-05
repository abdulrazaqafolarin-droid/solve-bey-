package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzalv extends zzalt {

    @Nullable
    private zzalu zza;
    private int zzb;
    private boolean zzc;

    @Nullable
    private zzagm zzd;

    @Nullable
    private zzagk zze;

    @Override // com.google.android.gms.internal.ads.zzalt
    public final void zza(boolean z) {
        super.zza(z);
        if (z) {
            this.zza = null;
            this.zzd = null;
            this.zze = null;
        }
        this.zzb = 0;
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzalt
    public final long zzb(zzer zzerVar) {
        if ((zzerVar.zzi()[0] & 1) == 1) {
            return -1L;
        }
        byte b = zzerVar.zzi()[0];
        zzalu zzaluVar = this.zza;
        zzaluVar.getClass();
        int i = !zzaluVar.zzd[(b >> 1) & (255 >>> (8 - zzaluVar.zze))].zza ? zzaluVar.zza.zze : zzaluVar.zza.zzf;
        int i2 = this.zzc ? (this.zzb + i) / 4 : 0;
        if (zzerVar.zzj() < zzerVar.zze() + 4) {
            byte[] bArrCopyOf = Arrays.copyOf(zzerVar.zzi(), zzerVar.zze() + 4);
            zzerVar.zzb(bArrCopyOf, bArrCopyOf.length);
        } else {
            zzerVar.zzf(zzerVar.zze() + 4);
        }
        long j = i2;
        byte[] bArrZzi = zzerVar.zzi();
        bArrZzi[zzerVar.zze() - 4] = (byte) (j & 255);
        bArrZzi[zzerVar.zze() - 3] = (byte) ((j >>> 8) & 255);
        bArrZzi[zzerVar.zze() - 2] = (byte) ((j >>> 16) & 255);
        bArrZzi[zzerVar.zze() - 1] = (byte) ((j >>> 24) & 255);
        this.zzc = true;
        this.zzb = i;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x03ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:169:0x03ef  */
    @Override // com.google.android.gms.internal.ads.zzalt
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    public final boolean zzc(zzer zzerVar, long j, zzalr zzalrVar) throws IOException {
        zzalu zzaluVar;
        int i;
        int iZzb;
        int i2;
        int i3;
        if (this.zza != null) {
            zzalrVar.zza.getClass();
            return false;
        }
        zzagm zzagmVar = this.zzd;
        int i4 = 4;
        if (zzagmVar != null) {
            zzagk zzagkVar = this.zze;
            if (zzagkVar == null) {
                this.zze = zzagn.zzb(zzerVar, true, true);
            } else {
                byte[] bArr = new byte[zzerVar.zze()];
                System.arraycopy(zzerVar.zzi(), 0, bArr, 0, zzerVar.zze());
                int i5 = zzagmVar.zza;
                int i6 = 5;
                zzagn.zzd(5, zzerVar, false);
                int iZzs = zzerVar.zzs() + 1;
                zzagj zzagjVar = new zzagj(zzerVar.zzi());
                zzagjVar.zzc(zzerVar.zzg() * 8);
                int i7 = 0;
                while (true) {
                    int i8 = 2;
                    int i9 = 16;
                    if (i7 >= iZzs) {
                        zzagm zzagmVar2 = zzagmVar;
                        int i10 = 6;
                        int iZzb2 = zzagjVar.zzb(6) + 1;
                        for (int i11 = 0; i11 < iZzb2; i11++) {
                            if (zzagjVar.zzb(16) != 0) {
                                throw zzat.zzb("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int i12 = 1;
                        int iZzb3 = zzagjVar.zzb(6) + 1;
                        int i13 = 0;
                        while (true) {
                            int i14 = 3;
                            if (i13 >= iZzb3) {
                                int i15 = 1;
                                int iZzb4 = zzagjVar.zzb(i10) + 1;
                                int i16 = 0;
                                while (i16 < iZzb4) {
                                    if (zzagjVar.zzb(16) > 2) {
                                        throw zzat.zzb("residueType greater than 2 is not decodable", null);
                                    }
                                    zzagjVar.zzc(24);
                                    zzagjVar.zzc(24);
                                    zzagjVar.zzc(24);
                                    int iZzb5 = zzagjVar.zzb(i10) + i15;
                                    int i17 = 8;
                                    zzagjVar.zzc(8);
                                    int[] iArr = new int[iZzb5];
                                    for (int i18 = 0; i18 < iZzb5; i18++) {
                                        iArr[i18] = ((zzagjVar.zza() ? zzagjVar.zzb(5) : 0) * 8) + zzagjVar.zzb(3);
                                    }
                                    int i19 = 0;
                                    while (i19 < iZzb5) {
                                        int i20 = 0;
                                        while (i20 < i17) {
                                            if ((iArr[i19] & (1 << i20)) != 0) {
                                                zzagjVar.zzc(i17);
                                            }
                                            i20++;
                                            i17 = 8;
                                        }
                                        i19++;
                                        i17 = 8;
                                    }
                                    i16++;
                                    i10 = 6;
                                    i15 = 1;
                                }
                                int iZzb6 = zzagjVar.zzb(i10) + 1;
                                for (int i21 = 0; i21 < iZzb6; i21++) {
                                    int iZzb7 = zzagjVar.zzb(16);
                                    if (iZzb7 != 0) {
                                        StringBuilder sb = new StringBuilder(String.valueOf(iZzb7).length() + 41);
                                        sb.append("mapping type other than 0 not supported: ");
                                        sb.append(iZzb7);
                                        zzee.zze("VorbisUtil", sb.toString());
                                    } else {
                                        if (zzagjVar.zza()) {
                                            i = 1;
                                            iZzb = zzagjVar.zzb(4) + 1;
                                        } else {
                                            i = 1;
                                            iZzb = 1;
                                        }
                                        if (zzagjVar.zza()) {
                                            int iZzb8 = zzagjVar.zzb(8) + i;
                                            for (int i22 = 0; i22 < iZzb8; i22++) {
                                                int i23 = i5 - 1;
                                                zzagjVar.zzc(zzagn.zza(i23));
                                                zzagjVar.zzc(zzagn.zza(i23));
                                            }
                                        }
                                        if (zzagjVar.zzb(2) != 0) {
                                            throw zzat.zzb("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (iZzb > 1) {
                                            for (int i24 = 0; i24 < i5; i24++) {
                                                zzagjVar.zzc(4);
                                            }
                                        }
                                        for (int i25 = 0; i25 < iZzb; i25++) {
                                            zzagjVar.zzc(8);
                                            zzagjVar.zzc(8);
                                            zzagjVar.zzc(8);
                                        }
                                    }
                                }
                                int iZzb9 = zzagjVar.zzb(6);
                                int i26 = iZzb9 + 1;
                                zzagl[] zzaglVarArr = new zzagl[i26];
                                for (int i27 = 0; i27 < i26; i27++) {
                                    zzaglVarArr[i27] = new zzagl(zzagjVar.zza(), zzagjVar.zzb(16), zzagjVar.zzb(16), zzagjVar.zzb(8));
                                }
                                if (!zzagjVar.zza()) {
                                    throw zzat.zzb("framing bit after modes not set as expected", null);
                                }
                                zzaluVar = new zzalu(zzagmVar2, zzagkVar, bArr, zzaglVarArr, zzagn.zza(iZzb9));
                                break;
                            }
                            int iZzb10 = zzagjVar.zzb(i9);
                            if (iZzb10 == 0) {
                                i2 = iZzb3;
                                int i28 = 8;
                                zzagjVar.zzc(8);
                                zzagjVar.zzc(16);
                                zzagjVar.zzc(16);
                                zzagjVar.zzc(6);
                                zzagjVar.zzc(8);
                                int iZzb11 = zzagjVar.zzb(4) + 1;
                                int i29 = 0;
                                while (i29 < iZzb11) {
                                    zzagjVar.zzc(i28);
                                    i29++;
                                    i28 = 8;
                                }
                            } else {
                                if (iZzb10 != i12) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(iZzb10).length() + 41);
                                    sb2.append("floor type greater than 1 not decodable: ");
                                    sb2.append(iZzb10);
                                    throw zzat.zzb(sb2.toString(), null);
                                }
                                int iZzb12 = zzagjVar.zzb(i6);
                                int[] iArr2 = new int[iZzb12];
                                int i30 = -1;
                                for (int i31 = 0; i31 < iZzb12; i31++) {
                                    int iZzb13 = zzagjVar.zzb(4);
                                    iArr2[i31] = iZzb13;
                                    if (iZzb13 > i30) {
                                        i30 = iZzb13;
                                    }
                                }
                                int i32 = i30 + 1;
                                int[] iArr3 = new int[i32];
                                int i33 = 0;
                                while (i33 < i32) {
                                    iArr3[i33] = zzagjVar.zzb(i14) + 1;
                                    int iZzb14 = zzagjVar.zzb(i8);
                                    if (iZzb14 > 0) {
                                        i3 = 8;
                                        zzagjVar.zzc(8);
                                    } else {
                                        i3 = 8;
                                    }
                                    int i34 = iZzb3;
                                    int i35 = 0;
                                    for (int i36 = 1; i35 < (i36 << iZzb14); i36 = 1) {
                                        zzagjVar.zzc(i3);
                                        i35++;
                                        i3 = 8;
                                    }
                                    i33++;
                                    iZzb3 = i34;
                                    i8 = 2;
                                    i14 = 3;
                                }
                                i2 = iZzb3;
                                zzagjVar.zzc(i8);
                                int iZzb15 = zzagjVar.zzb(4);
                                int i37 = 0;
                                int i38 = 0;
                                for (int i39 = 0; i39 < iZzb12; i39++) {
                                    i37 += iArr3[iArr2[i39]];
                                    while (i38 < i37) {
                                        zzagjVar.zzc(iZzb15);
                                        i38++;
                                    }
                                }
                            }
                            i13++;
                            iZzb3 = i2;
                            i10 = 6;
                            i8 = 2;
                            i9 = 16;
                            i12 = 1;
                            i6 = 5;
                        }
                    } else {
                        if (zzagjVar.zzb(24) != 5653314) {
                            int iZzd = zzagjVar.zzd();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(iZzd).length() + 55);
                            sb3.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                            sb3.append(iZzd);
                            throw zzat.zzb(sb3.toString(), null);
                        }
                        int iZzb16 = zzagjVar.zzb(16);
                        int iZzb17 = zzagjVar.zzb(24);
                        if (zzagjVar.zza()) {
                            zzagjVar.zzc(5);
                            for (int iZzb18 = 0; iZzb18 < iZzb17; iZzb18 += zzagjVar.zzb(zzagn.zza(iZzb17 - iZzb18))) {
                            }
                        } else {
                            boolean zZza = zzagjVar.zza();
                            for (int i40 = 0; i40 < iZzb17; i40++) {
                                if (!zZza) {
                                    zzagjVar.zzc(5);
                                } else if (zzagjVar.zza()) {
                                    zzagjVar.zzc(5);
                                }
                            }
                        }
                        int iZzb19 = zzagjVar.zzb(i4);
                        if (iZzb19 > 2) {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(iZzb19).length() + 42);
                            sb4.append("lookup type greater than 2 not decodable: ");
                            sb4.append(iZzb19);
                            throw zzat.zzb(sb4.toString(), null);
                        }
                        if (iZzb19 != 1) {
                            if (iZzb19 != 2) {
                                zzagmVar = zzagmVar;
                            }
                            i7++;
                            zzagmVar = zzagmVar;
                            i4 = 4;
                        } else {
                            i8 = iZzb19;
                        }
                        zzagjVar.zzc(32);
                        zzagjVar.zzc(32);
                        int iZzb20 = zzagjVar.zzb(i4) + 1;
                        zzagjVar.zzc(1);
                        zzagjVar.zzc((int) ((i8 == 1 ? iZzb16 != 0 ? (long) Math.floor(Math.pow(iZzb17, 1.0d / ((double) iZzb16))) : 0L : ((long) iZzb16) * ((long) iZzb17)) * ((long) iZzb20)));
                        i7++;
                        zzagmVar = zzagmVar;
                        i4 = 4;
                    }
                }
            }
            this.zza = zzaluVar;
            if (zzaluVar == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            zzagm zzagmVar3 = zzaluVar.zza;
            arrayList.add(zzagmVar3.zzg);
            arrayList.add(zzaluVar.zzc);
            zzap zzapVarZzc = zzagn.zzc(zzguf.zzr(zzaluVar.zzb.zza));
            zzt zztVar = new zzt();
            zztVar.zzl("audio/ogg");
            zztVar.zzm("audio/vorbis");
            zztVar.zzh(zzagmVar3.zzd);
            zztVar.zzi(zzagmVar3.zzc);
            zztVar.zzE(zzagmVar3.zza);
            zztVar.zzF(zzagmVar3.zzb);
            zztVar.zzp(arrayList);
            zztVar.zzk(zzapVarZzc);
            zzalrVar.zza = zztVar.zzM();
            return true;
        }
        zzagn.zzd(1, zzerVar, false);
        int iZzI = zzerVar.zzI();
        int iZzs2 = zzerVar.zzs();
        int iZzI2 = zzerVar.zzI();
        int iZzC = zzerVar.zzC();
        int i41 = iZzC <= 0 ? -1 : iZzC;
        int iZzC2 = zzerVar.zzC();
        int i42 = iZzC2 <= 0 ? -1 : iZzC2;
        int iZzC3 = zzerVar.zzC();
        int i43 = iZzC3 <= 0 ? -1 : iZzC3;
        int iZzs3 = zzerVar.zzs();
        this.zzd = new zzagm(iZzI, iZzs2, iZzI2, i41, i42, i43, (int) Math.pow(2.0d, iZzs3 & 15), (int) Math.pow(2.0d, (iZzs3 & 240) >> 4), 1 == (zzerVar.zzs() & 1), Arrays.copyOf(zzerVar.zzi(), zzerVar.zze()));
        zzaluVar = null;
        this.zza = zzaluVar;
        if (zzaluVar == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        zzagm zzagmVar4 = zzaluVar.zza;
        arrayList2.add(zzagmVar4.zzg);
        arrayList2.add(zzaluVar.zzc);
        zzap zzapVarZzc2 = zzagn.zzc(zzguf.zzr(zzaluVar.zzb.zza));
        zzt zztVar2 = new zzt();
        zztVar2.zzl("audio/ogg");
        zztVar2.zzm("audio/vorbis");
        zztVar2.zzh(zzagmVar4.zzd);
        zztVar2.zzi(zzagmVar4.zzc);
        zztVar2.zzE(zzagmVar4.zza);
        zztVar2.zzF(zzagmVar4.zzb);
        zztVar2.zzp(arrayList2);
        zztVar2.zzk(zzapVarZzc2);
        zzalrVar.zza = zztVar2.zzM();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzalt
    public final void zzj(long j) {
        super.zzj(j);
        this.zzc = j != 0;
        zzagm zzagmVar = this.zzd;
        this.zzb = zzagmVar != null ? zzagmVar.zze : 0;
    }
}
