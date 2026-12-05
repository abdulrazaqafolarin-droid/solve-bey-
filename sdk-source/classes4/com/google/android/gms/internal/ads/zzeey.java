package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzeey implements zzdel {
    private final Context zza;
    private final zzccq zzb;

    public zzeey(Context context, zzccq zzccqVar) {
        this.zza = context;
        this.zzb = zzccqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdel
    public final void zzdP(zzfjc zzfjcVar) {
        String str = zzfjcVar.zzb.zzb.zze;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        zzccq zzccqVar = this.zzb;
        Context context = this.zza;
        zzccqVar.zzc(context, zzfjcVar.zza.zza.zzd);
        zzccqVar.zzm(context, str);
    }

    @Override // com.google.android.gms.internal.ads.zzdel
    public final void zzdO(zzbzu zzbzuVar) {
    }
}
