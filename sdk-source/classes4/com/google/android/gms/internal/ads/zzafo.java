package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzafo {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final int zzj;
    public final int zzk;
    public final float zzl;
    public final int zzm;

    @Nullable
    public final String zzn;

    @Nullable
    public final zzgj zzo;

    private zzafo(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, float f, int i13, @Nullable String str, @Nullable zzgj zzgjVar) {
        this.zza = list;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = i5;
        this.zze = i6;
        this.zzf = i7;
        this.zzg = i8;
        this.zzh = i9;
        this.zzi = i10;
        this.zzj = i11;
        this.zzk = i12;
        this.zzl = f;
        this.zzm = i13;
        this.zzn = str;
        this.zzo = zzgjVar;
    }

    public static zzafo zza(zzer zzerVar) throws zzat {
        return zzc(zzerVar, false, null);
    }

    public static zzafo zzb(zzer zzerVar, zzgj zzgjVar) throws zzat {
        return zzc(zzerVar, true, zzgjVar);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:116:0x02c0  */
    private static zzafo zzc(zzer zzerVar, boolean z, @Nullable zzgj zzgjVar) throws zzat {
        boolean z2;
        String str;
        int i;
        int i2;
        zzgf zzgfVar;
        int i3;
        int i4 = 4;
        if (z) {
            try {
                zzerVar.zzk(4);
            } catch (ArrayIndexOutOfBoundsException e) {
                e = e;
                z2 = true;
                if (z2 != z) {
                    str = "HEVC config";
                } else {
                    str = "L-HEVC config";
                }
                throw zzat.zzb("Error parsing".concat(str), e);
            }
        } else {
            try {
                zzerVar.zzk(21);
            } catch (ArrayIndexOutOfBoundsException e2) {
                e = e2;
                z2 = true;
                if (z2 != z) {
                    str = "HEVC config";
                } else {
                    str = "L-HEVC config";
                }
                throw zzat.zzb("Error parsing".concat(str), e);
            }
        }
        int iZzs = zzerVar.zzs() & 3;
        int iZzs2 = zzerVar.zzs();
        int iZzg = zzerVar.zzg();
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < iZzs2; i7++) {
            zzerVar.zzk(1);
            int iZzt = zzerVar.zzt();
            for (int i8 = 0; i8 < iZzt; i8++) {
                int iZzt2 = zzerVar.zzt();
                i6 += iZzt2 + 4;
                zzerVar.zzk(iZzt2);
            }
        }
        zzerVar.zzh(iZzg);
        byte[] bArr = new byte[i6];
        zzgj zzgjVar2 = zzgjVar;
        int i9 = 0;
        float f = 1.0f;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        int i15 = -1;
        int i16 = -1;
        int i17 = -1;
        int i18 = -1;
        int i19 = -1;
        int i20 = -1;
        int i21 = -1;
        String strZzb = null;
        int i22 = 0;
        while (i22 < iZzs2) {
            int iZzs3 = zzerVar.zzs() & 63;
            int iZzt3 = zzerVar.zzt();
            int i23 = i5;
            zzgj zzgjVarZzf = zzgjVar2;
            while (i23 < iZzt3) {
                int iZzt4 = zzerVar.zzt();
                int i24 = iZzs2;
                System.arraycopy(zzgm.zza, i5, bArr, i9, i4);
                int i25 = i9 + 4;
                System.arraycopy(zzerVar.zzi(), zzerVar.zzg(), bArr, i25, iZzt4);
                int i26 = 32;
                if (iZzs3 == 32) {
                    if (i23 == 0) {
                        zzgjVarZzf = zzgm.zzf(bArr, i25, i25 + iZzt4);
                        i = iZzt3;
                        iZzs3 = iZzs3;
                        i3 = 0;
                        i23 = 0;
                    }
                    i9 = i25 + iZzt4;
                    zzerVar.zzk(iZzt4);
                    i23++;
                    i5 = i3;
                    iZzs2 = i24;
                    iZzt3 = i;
                    iZzs3 = iZzs3;
                    i4 = 4;
                } else {
                    i26 = iZzs3;
                }
                i = iZzt3;
                if (i26 != 33) {
                    iZzs3 = iZzs3;
                    if (i26 == 39 && i23 == 0) {
                        int i27 = i9 + 6;
                        int i28 = (i25 + iZzt4) - 1;
                        while (true) {
                            byte b = bArr[i28];
                            if (b != 0) {
                                if (b != 0 && i28 > i27) {
                                    zzgn zzgnVar = new zzgn(bArr, i27, i28 + 1);
                                    while (true) {
                                        if (zzgnVar.zzd(16)) {
                                            int iZzf = zzgnVar.zzf(8);
                                            int i29 = 0;
                                            while (iZzf == 255) {
                                                i29 += 255;
                                                iZzf = zzgnVar.zzf(8);
                                            }
                                            int i30 = i29 + iZzf;
                                            int iZzf2 = zzgnVar.zzf(8);
                                            int i31 = 0;
                                            while (iZzf2 == 255) {
                                                i31 += 255;
                                                iZzf2 = zzgnVar.zzf(8);
                                            }
                                            int i32 = i31 + iZzf2;
                                            if (i32 != 0 && zzgnVar.zzd(i32)) {
                                                if (i30 == 176) {
                                                    int iZzg2 = zzgnVar.zzg();
                                                    boolean zZze = zzgnVar.zze();
                                                    int iZzg3 = zZze ? zzgnVar.zzg() : 0;
                                                    int iZzg4 = zzgnVar.zzg();
                                                    int i33 = 0;
                                                    int iZzg5 = -1;
                                                    int iZzg6 = -1;
                                                    int i34 = -1;
                                                    int iZzf3 = -1;
                                                    int i35 = -1;
                                                    int iZzf4 = -1;
                                                    while (true) {
                                                        if (i33 <= iZzg4) {
                                                            iZzg5 = zzgnVar.zzg();
                                                            iZzg6 = zzgnVar.zzg();
                                                            i2 = i23;
                                                            int iZzf5 = zzgnVar.zzf(6);
                                                            if (iZzf5 != 63) {
                                                                iZzf3 = zzgnVar.zzf(iZzf5 == 0 ? Math.max(0, iZzg2 - 30) : Math.max(0, (iZzf5 + iZzg2) - 31));
                                                                if (zZze) {
                                                                    int iZzf6 = zzgnVar.zzf(6);
                                                                    if (iZzf6 != 63) {
                                                                        iZzf4 = zzgnVar.zzf(iZzf6 == 0 ? Math.max(0, iZzg3 - 30) : Math.max(0, (iZzf6 + iZzg3) - 31));
                                                                        i35 = iZzf6;
                                                                    }
                                                                } else {
                                                                    zZze = zZze;
                                                                }
                                                                if (zzgnVar.zze()) {
                                                                    zzgnVar.zzb(10);
                                                                }
                                                                i33++;
                                                                i34 = iZzf5;
                                                                i23 = i2;
                                                                zZze = zZze;
                                                                i10 = i10;
                                                            }
                                                            zzgfVar = null;
                                                        } else {
                                                            i2 = i23;
                                                            i10 = i10;
                                                            zzgfVar = new zzgf(iZzg2, iZzg3, iZzg4 + 1, iZzg5, iZzg6, i34, iZzf3, i35, iZzf4);
                                                        }
                                                    }
                                                } else {
                                                    zzgnVar.zzb(i32 * 8);
                                                    i23 = i23;
                                                    i10 = i10;
                                                }
                                            }
                                            i10 = i10;
                                            zzgfVar = null;
                                        }
                                    }
                                }
                                if (zzgfVar == null && zzgjVarZzf != null) {
                                    i3 = 0;
                                    if (zzgfVar.zza == ((zzfz) zzgjVarZzf.zza.get(0)).zzb) {
                                        i23 = i2;
                                        i10 = i10;
                                        i20 = 4;
                                    } else {
                                        i20 = 5;
                                    }
                                }
                                i23 = i2;
                                i10 = i10;
                            } else if (i28 > i27) {
                                i28--;
                            }
                            i2 = i23;
                            i10 = i10;
                            zzgfVar = null;
                            if (zzgfVar == null) {
                            }
                        }
                    } else {
                        i2 = i23;
                        i10 = i10;
                    }
                    i3 = 0;
                    i23 = i2;
                    i10 = i10;
                } else if (i23 == 0) {
                    zzgg zzggVarZzg = zzgm.zzg(bArr, i25, i25 + iZzt4, zzgjVarZzf);
                    int i36 = zzggVarZzg.zza + 1;
                    int i37 = zzggVarZzg.zze;
                    int i38 = zzggVarZzg.zzf;
                    int i39 = zzggVarZzg.zzg;
                    int i40 = zzggVarZzg.zzh;
                    int i41 = zzggVarZzg.zzc + 8;
                    int i42 = zzggVarZzg.zzd + 8;
                    int i43 = zzggVarZzg.zzk;
                    int i44 = zzggVarZzg.zzl;
                    int i45 = zzggVarZzg.zzm;
                    float f2 = zzggVarZzg.zzi;
                    int i46 = zzggVarZzg.zzj;
                    zzgb zzgbVar = zzggVarZzg.zzb;
                    if (zzgbVar != null) {
                        strZzb = zzdo.zzb(zzgbVar.zza, zzgbVar.zzb, zzgbVar.zzc, zzgbVar.zzd, zzgbVar.zze, zzgbVar.zzf);
                    }
                    i10 = i36;
                    i11 = i37;
                    i3 = 0;
                    i21 = i46;
                    i19 = i45;
                    i17 = i43;
                    i15 = i41;
                    i14 = i40;
                    i12 = i38;
                    i16 = i42;
                    i13 = i39;
                    f = f2;
                    i18 = i44;
                } else {
                    iZzs3 = iZzs3;
                    i2 = i23;
                    i10 = i10;
                    i3 = 0;
                    i23 = i2;
                    i10 = i10;
                }
                i9 = i25 + iZzt4;
                zzerVar.zzk(iZzt4);
                i23++;
                i5 = i3;
                iZzs2 = i24;
                iZzt3 = i;
                iZzs3 = iZzs3;
                i4 = 4;
            }
            i22++;
            zzgjVar2 = zzgjVarZzf;
            i4 = 4;
        }
        return new zzafo(i6 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iZzs + 1, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, f, i21, strZzb, zzgjVar2);
    }
}
