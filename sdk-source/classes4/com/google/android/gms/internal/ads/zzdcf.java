package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzdcf implements zzikg {
    private final zzikp zza;

    private zzdcf(zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzdcf zza(zzikp zzikpVar) {
        return new zzdcf(zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdce(((zziks) this.zza).zzb());
    }
}
