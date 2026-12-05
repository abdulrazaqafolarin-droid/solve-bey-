package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzffm implements zzfls {
    private final zzfgj zza;

    public zzffm(zzfgj zzfgjVar) {
        this.zza = zzfgjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfls
    public final ListenableFuture zza(zzflt zzfltVar) {
        zzffp zzffpVar = (zzffp) zzfltVar;
        return ((zzffl) this.zza).zzb(zzffpVar.zzb, zzffpVar.zza, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfls
    public final void zzb(zzfli zzfliVar) {
        zzfliVar.zza = ((zzffl) this.zza).zza();
    }
}
