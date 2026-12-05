package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzdkj implements zzikg {
    private final zzikp zza;

    private zzdkj(zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzdkj zza(zzikp zzikpVar) {
        return new zzdkj(zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdki(((zziks) this.zza).zzb());
    }
}
