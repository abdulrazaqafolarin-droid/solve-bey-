package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzdgz implements zzikg {
    private final zzikp zza;

    private zzdgz(zzikp zzikpVar) {
        this.zza = zzikpVar;
    }

    public static zzdgz zza(zzikp zzikpVar) {
        return new zzdgz(zzikpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdgy(((zziks) this.zza).zzb());
    }
}
