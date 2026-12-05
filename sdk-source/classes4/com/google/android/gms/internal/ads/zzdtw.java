package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.RequestConfiguration;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzdtw implements zzboz {
    private final zzdcm zza;

    @Nullable
    private final zzcas zzb;
    private final String zzc;
    private final String zzd;

    public zzdtw(zzdcm zzdcmVar, zzfir zzfirVar) {
        this.zza = zzdcmVar;
        this.zzb = zzfirVar.zzl;
        this.zzc = zzfirVar.zzj;
        this.zzd = zzfirVar.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzboz
    public final void zza() {
        this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzboz
    @ParametersAreNonnullByDefault
    public final void zzb(@Nullable zzcas zzcasVar) {
        int i;
        String str;
        zzcas zzcasVar2 = this.zzb;
        if (zzcasVar2 != null) {
            zzcasVar = zzcasVar2;
        }
        if (zzcasVar != null) {
            str = zzcasVar.zza;
            i = zzcasVar.zzb;
        } else {
            i = 1;
            str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        this.zza.zze(new zzcad(str, i), this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzboz
    public final void zzc() {
        this.zza.zzf();
    }
}
