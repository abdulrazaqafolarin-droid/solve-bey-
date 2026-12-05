package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final /* synthetic */ class zzhvh implements zzhjh {
    static final /* synthetic */ zzhvh zza = new zzhvh();

    private /* synthetic */ zzhvh() {
    }

    @Override // com.google.android.gms.internal.ads.zzhjh
    public final /* synthetic */ zzhlg zza(zzhaz zzhazVar, zzhbt zzhbtVar) {
        zzhsx zzhsxVar = (zzhsx) zzhazVar;
        return zzhlb.zza("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", zzhvm.zzh(zzhsxVar).zzaM(), zzhqb.ASYMMETRIC_PUBLIC, (zzhqy) zzhvm.zzj.zzb(zzhsxVar.zzf().zzc()), zzhsxVar.zzb());
    }
}
