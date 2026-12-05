package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzzz extends zzzs {
    private final boolean zze;
    private final zzzl zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final int zzn;
    private final int zzo;
    private final int zzp;
    private final boolean zzq;
    private final int zzr;
    private final int zzs;
    private final boolean zzt;
    private final boolean zzu;
    private final int zzv;

    /* JADX WARN: Code duplicated, block: B:120:0x017e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX WARN: Code duplicated, block: B:33:0x004d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0124  */
    public zzzz(int i, zzbg zzbgVar, int i2, zzzl zzzlVar, int i3, @Nullable String str, int i4, boolean z) {
        boolean z2;
        boolean z3;
        int i5;
        int iZzj;
        int i6;
        byte b;
        boolean z4;
        zzv zzvVar;
        int i7;
        int i8;
        int i9;
        zzv zzvVar2;
        int i10;
        int i11;
        int i12;
        super(i, zzbgVar, i2);
        this.zzf = zzzlVar;
        int i13 = 1;
        int i14 = true != zzzlVar.zzM ? 16 : 24;
        if (!z || (((i10 = (zzvVar2 = this.zzd).zzv) != -1 && i10 > zzzlVar.zza) || ((i11 = zzvVar2.zzw) != -1 && i11 > zzzlVar.zzb))) {
            z2 = false;
        } else {
            float f = zzvVar2.zzz;
            if ((f == -1.0f || f <= zzzlVar.zzc) && ((i12 = zzvVar2.zzj) == -1 || i12 <= zzzlVar.zzd)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        this.zze = z2;
        if (!z || (((i7 = (zzvVar = this.zzd).zzv) != -1 && i7 < 0) || ((i8 = zzvVar.zzw) != -1 && i8 < 0))) {
            z3 = false;
        } else {
            float f2 = zzvVar.zzz;
            if ((f2 == -1.0f || f2 >= 0.0f) && ((i9 = zzvVar.zzj) == -1 || i9 >= 0)) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        this.zzg = z3;
        this.zzh = zzmn.zzaa(i3, false);
        zzv zzvVar3 = this.zzd;
        float f3 = zzvVar3.zzz;
        this.zzi = f3 != -1.0f && f3 >= 10.0f;
        this.zzj = zzvVar3.zzj;
        this.zzk = zzvVar3.zzc();
        int i15 = 0;
        while (true) {
            int size = zzzlVar.zzo.size();
            i5 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            if (i15 >= size) {
                iZzj = 0;
                i15 = Integer.MAX_VALUE;
                break;
            } else {
                iZzj = zzaaa.zzj(this.zzd, (String) zzzlVar.zzo.get(i15), false);
                if (iZzj > 0) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        this.zzm = i15;
        this.zzn = iZzj;
        this.zzo = zzaaa.zzm(this.zzd.zzf, 0);
        int i16 = this.zzd.zzf;
        this.zzq = i16 == 0 || (i16 & 1) != 0;
        this.zzr = zzaaa.zzj(this.zzd, str, zzaaa.zzi(str) == null);
        for (int i17 = 0; i17 < zzzlVar.zzm.size(); i17++) {
            String str2 = this.zzd.zzo;
            if (str2 != null && str2.equals(zzzlVar.zzm.get(i17))) {
                i5 = i17;
                break;
            }
        }
        this.zzl = i5;
        this.zzp = zzaaa.zzn(this.zzd, zzzlVar.zzn);
        this.zzt = (i3 & 384) == 128;
        this.zzu = (i3 & 64) == 64;
        zzv zzvVar4 = this.zzd;
        String str3 = zzvVar4.zzo;
        if (str3 == null) {
            i6 = 0;
        } else {
            i6 = 4;
            switch (str3) {
                case "video/dolby-vision":
                    b = 0;
                    break;
                case "video/av01":
                    b = 1;
                    break;
                case "video/hevc":
                    b = 2;
                    break;
                case "video/avc":
                    b = 4;
                    break;
                case "video/x-vnd.on2.vp9":
                    b = 3;
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b == 0) {
                i6 = 5;
            } else if (b != 1) {
                if (b == 2) {
                    i6 = 3;
                } else if (b == 3) {
                    i6 = 2;
                } else if (b != 4) {
                    i6 = 0;
                } else {
                    i6 = 1;
                }
            }
        }
        this.zzv = i6;
        if ((zzvVar4.zzf & 16384) != 0) {
            i13 = 0;
        } else {
            zzzl zzzlVar2 = this.zzf;
            if (!zzmn.zzaa(i3, zzzlVar2.zzV) || (!(z4 = this.zze) && !zzzlVar2.zzK)) {
                i13 = 0;
            } else if (zzmn.zzaa(i3, false) && this.zzg && z4 && zzvVar4.zzj != -1 && (i14 & i3) != 0) {
                i13 = 2;
            }
        }
        this.zzs = i13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzi(zzzz zzzzVar, zzzz zzzzVar2) {
        zzgts zzgtsVarZza = zzgts.zzg().zzd(zzzzVar.zzh, zzzzVar2.zzh).zza(Integer.valueOf(zzzzVar.zzm), Integer.valueOf(zzzzVar2.zzm), zzgvz.zzb().zza()).zzb(zzzzVar.zzn, zzzzVar2.zzn).zzb(zzzzVar.zzo, zzzzVar2.zzo).zza(Integer.valueOf(zzzzVar.zzp), Integer.valueOf(zzzzVar2.zzp), zzgvz.zzb().zza()).zzd(zzzzVar.zzq, zzzzVar2.zzq).zzb(zzzzVar.zzr, zzzzVar2.zzr).zzd(zzzzVar.zzi, zzzzVar2.zzi).zzd(zzzzVar.zze, zzzzVar2.zze).zzd(zzzzVar.zzg, zzzzVar2.zzg).zza(Integer.valueOf(zzzzVar.zzl), Integer.valueOf(zzzzVar2.zzl), zzgvz.zzb().zza());
        boolean z = zzzzVar.zzt;
        zzgts zzgtsVarZzd = zzgtsVarZza.zzd(z, zzzzVar2.zzt);
        boolean z2 = zzzzVar.zzu;
        zzgts zzgtsVarZzd2 = zzgtsVarZzd.zzd(z2, zzzzVar2.zzu);
        if (z && z2) {
            zzgtsVarZzd2 = zzgtsVarZzd2.zzb(zzzzVar.zzv, zzzzVar2.zzv);
        }
        return zzgtsVarZzd2.zze();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzj(zzzz zzzzVar, zzzz zzzzVar2) {
        zzgvz zzgvzVarZza = (zzzzVar.zze && zzzzVar.zzh) ? zzaaa.zzc : zzaaa.zzc.zza();
        zzgts zzgtsVarZzg = zzgts.zzg();
        boolean z = zzzzVar.zzf.zzF;
        return zzgtsVarZzg.zza(Integer.valueOf(zzzzVar.zzk), Integer.valueOf(zzzzVar2.zzk), zzgvzVarZza).zza(Integer.valueOf(zzzzVar.zzj), Integer.valueOf(zzzzVar2.zzj), zzgvzVarZza).zze();
    }

    @Override // com.google.android.gms.internal.ads.zzzs
    public final int zza() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.ads.zzzs
    public final /* bridge */ /* synthetic */ boolean zzc(zzzs zzzsVar) {
        zzzz zzzzVar = (zzzz) zzzsVar;
        if (!Objects.equals(this.zzd.zzo, zzzzVar.zzd.zzo)) {
            return false;
        }
        boolean z = this.zzf.zzN;
        return this.zzt == zzzzVar.zzt && this.zzu == zzzzVar.zzu;
    }
}
