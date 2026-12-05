package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzhi implements zzha {

    @Nullable
    private zzhz zzb;

    @Nullable
    private String zzc;
    private boolean zzf;
    private final zzht zza = new zzht();
    private int zzd = 8000;
    private int zze = 8000;

    public final zzhi zzb(@Nullable String str) {
        this.zzc = str;
        return this;
    }

    public final zzhi zzc(int i) {
        this.zzd = i;
        return this;
    }

    public final zzhi zzd(int i) {
        this.zze = i;
        return this;
    }

    public final zzhi zze(boolean z) {
        this.zzf = true;
        return this;
    }

    public final zzhi zzf(@Nullable zzhz zzhzVar) {
        this.zzb = zzhzVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzha
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final zzhm zza() {
        zzhm zzhmVar = new zzhm(this.zzc, this.zzd, this.zze, this.zzf, false, this.zza, null, false, null);
        zzhz zzhzVar = this.zzb;
        if (zzhzVar != null) {
            zzhmVar.zze(zzhzVar);
        }
        return zzhmVar;
    }
}
