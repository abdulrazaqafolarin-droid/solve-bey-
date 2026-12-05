package com.google.android.gms.internal.ads;

import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzyx extends zzzs implements Comparable {
    private final int zze;
    private final boolean zzf;

    @Nullable
    private final String zzg;
    private final zzzl zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final boolean zzn;
    private final int zzo;
    private final int zzp;
    private final boolean zzq;
    private final int zzr;
    private final int zzs;
    private final int zzt;
    private final int zzu;
    private final boolean zzv;
    private final boolean zzw;
    private final boolean zzx;

    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
    public zzyx(int i, zzbg zzbgVar, int i2, zzzl zzzlVar, int i3, boolean z, zzgrd zzgrdVar, int i4) {
        int i5;
        int iZzj;
        byte b;
        boolean z2;
        int iZzj2;
        boolean z3;
        super(i, zzbgVar, i2);
        this.zzh = zzzlVar;
        int i6 = 1;
        int i7 = true != zzzlVar.zzT ? 16 : 24;
        this.zzg = zzaaa.zzi(this.zzd.zzd);
        this.zzi = zzmn.zzaa(i3, false);
        int i8 = 0;
        while (true) {
            int size = zzzlVar.zzq.size();
            i5 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            if (i8 >= size) {
                iZzj = 0;
                i8 = Integer.MAX_VALUE;
                break;
            } else {
                iZzj = zzaaa.zzj(this.zzd, (String) zzzlVar.zzq.get(i8), false);
                if (iZzj > 0) {
                    break;
                } else {
                    i8++;
                }
            }
        }
        this.zzk = i8;
        this.zzj = iZzj;
        this.zzl = zzaaa.zzm(this.zzd.zzf, 0);
        this.zzm = zzaaa.zzn(this.zzd, zzzlVar.zzr);
        zzv zzvVar = this.zzd;
        int i9 = zzvVar.zzf;
        this.zzn = i9 == 0 || (i9 & 1) != 0;
        this.zzq = 1 == (zzvVar.zze & 1);
        String str = zzvVar.zzo;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -2123537834) {
                if (iHashCode != 187078297) {
                    if (iHashCode == 1504698186 && str.equals("audio/iamf")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                } else if (str.equals("audio/ac4")) {
                    b = 1;
                } else {
                    b = -1;
                }
            } else if (str.equals("audio/eac3-joc")) {
                b = 0;
            } else {
                b = -1;
            }
            if (b == 0 || b == 1 || b == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.zzx = z2;
        int i10 = zzvVar.zzG;
        this.zzr = i10;
        this.zzs = zzvVar.zzH;
        int i11 = zzvVar.zzj;
        this.zzt = i11;
        this.zzf = (i11 == -1 || i11 <= zzzlVar.zzu) && (i10 == -1 || i10 <= zzzlVar.zzt) && zzgrdVar.zza(zzvVar);
        String str2 = zzfj.zza;
        String[] strArrSplit = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(",", -1);
        for (int i12 = 0; i12 < strArrSplit.length; i12++) {
            strArrSplit[i12] = zzfj.zzh(strArrSplit[i12]);
        }
        int i13 = 0;
        while (true) {
            if (i13 >= strArrSplit.length) {
                iZzj2 = 0;
                i13 = Integer.MAX_VALUE;
                break;
            } else {
                iZzj2 = zzaaa.zzj(this.zzd, strArrSplit[i13], false);
                if (iZzj2 > 0) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        this.zzo = i13;
        this.zzp = iZzj2;
        for (int i14 = 0; i14 < zzzlVar.zzv.size(); i14++) {
            String str3 = this.zzd.zzo;
            if (str3 != null && str3.equals(zzzlVar.zzv.get(i14))) {
                i5 = i14;
                break;
            }
        }
        this.zzu = i5;
        this.zzv = (i3 & 384) == 128;
        this.zzw = (i3 & 64) == 64;
        zzzl zzzlVar2 = this.zzh;
        if (zzmn.zzaa(i3, zzzlVar2.zzV) && ((z3 = this.zzf) || zzzlVar2.zzO)) {
            int i15 = zzzlVar2.zzw.zzb;
            if (zzmn.zzaa(i3, false) && z3 && this.zzd.zzj != -1 && ((zzzlVar2.zzX || !z) && (i7 & i3) != 0)) {
                i6 = 2;
            }
        } else {
            i6 = 0;
        }
        this.zze = i6;
    }

    @Override // com.google.android.gms.internal.ads.zzzs
    public final int zza() {
        return this.zze;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzyx zzyxVar) {
        boolean z = this.zzf;
        zzgvz zzgvzVarZza = (z && this.zzi) ? zzaaa.zzc : zzaaa.zzc.zza();
        zzgts zzgtsVarZza = zzgts.zzg().zzd(this.zzi, zzyxVar.zzi).zza(Integer.valueOf(this.zzk), Integer.valueOf(zzyxVar.zzk), zzgvz.zzb().zza()).zzb(this.zzj, zzyxVar.zzj).zzb(this.zzl, zzyxVar.zzl).zza(Integer.valueOf(this.zzm), Integer.valueOf(zzyxVar.zzm), zzgvz.zzb().zza()).zzd(this.zzq, zzyxVar.zzq).zzd(this.zzn, zzyxVar.zzn).zza(Integer.valueOf(this.zzo), Integer.valueOf(zzyxVar.zzo), zzgvz.zzb().zza()).zzb(this.zzp, zzyxVar.zzp).zzd(z, zzyxVar.zzf).zza(Integer.valueOf(this.zzu), Integer.valueOf(zzyxVar.zzu), zzgvz.zzb().zza());
        boolean z2 = this.zzh.zzF;
        zzgts zzgtsVarZza2 = zzgtsVarZza.zzd(this.zzv, zzyxVar.zzv).zzd(this.zzw, zzyxVar.zzw).zzd(this.zzx, zzyxVar.zzx).zza(Integer.valueOf(this.zzr), Integer.valueOf(zzyxVar.zzr), zzgvzVarZza).zza(Integer.valueOf(this.zzs), Integer.valueOf(zzyxVar.zzs), zzgvzVarZza);
        if (Objects.equals(this.zzg, zzyxVar.zzg)) {
            zzgtsVarZza2 = zzgtsVarZza2.zza(Integer.valueOf(this.zzt), Integer.valueOf(zzyxVar.zzt), zzgvzVarZza);
        }
        return zzgtsVarZza2.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzzs
    public final /* bridge */ /* synthetic */ boolean zzc(zzzs zzzsVar) {
        String str;
        int i;
        zzyx zzyxVar = (zzyx) zzzsVar;
        boolean z = this.zzh.zzR;
        zzv zzvVar = this.zzd;
        int i2 = zzvVar.zzG;
        if (i2 == -1) {
            return false;
        }
        zzv zzvVar2 = zzyxVar.zzd;
        return i2 == zzvVar2.zzG && (str = zzvVar.zzo) != null && TextUtils.equals(str, zzvVar2.zzo) && (i = zzvVar.zzH) != -1 && i == zzvVar2.zzH && this.zzv == zzyxVar.zzv && this.zzw == zzyxVar.zzw;
    }
}
