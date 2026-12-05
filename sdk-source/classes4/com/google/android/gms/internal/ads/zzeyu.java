package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzeyu implements zzfav {
    public final zzfiq zza;

    public zzeyu(zzfiq zzfiqVar) {
        this.zza = zzfiqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfav
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        zzdah zzdahVar = (zzdah) obj;
        zzfiq zzfiqVar = this.zza;
        if (zzfiqVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzns)).booleanValue()) {
                return;
            }
            Bundle bundle = zzdahVar.zza;
            bundle.putBoolean("render_in_browser", zzfiqVar.zzb());
            bundle.putBoolean("disable_ml", zzfiqVar.zzc());
        }
    }
}
