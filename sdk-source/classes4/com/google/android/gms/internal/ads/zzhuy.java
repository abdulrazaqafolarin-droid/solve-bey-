package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final /* synthetic */ class zzhuy implements zzhjh {
    static final /* synthetic */ zzhuy zza = new zzhuy();

    private /* synthetic */ zzhuy() {
    }

    @Override // com.google.android.gms.internal.ads.zzhjh
    public final /* synthetic */ zzhlg zza(zzhaz zzhazVar, zzhbt zzhbtVar) {
        zzhsk zzhskVar = (zzhsk) zzhazVar;
        return zzhlb.zza("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", zzhvd.zzm(zzhskVar).zzaM(), zzhqb.ASYMMETRIC_PUBLIC, zzhvd.zzh(zzhskVar.zzf().zzf()), zzhskVar.zzb());
    }
}
