package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final /* synthetic */ class zzhwb implements zzhjh {
    static final /* synthetic */ zzhwb zza = new zzhwb();

    private /* synthetic */ zzhwb() {
    }

    @Override // com.google.android.gms.internal.ads.zzhjh
    public final /* synthetic */ zzhlg zza(zzhaz zzhazVar, zzhbt zzhbtVar) {
        zzhuo zzhuoVar = (zzhuo) zzhazVar;
        return zzhlb.zza("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", zzhwg.zzi(zzhuoVar).zzaM(), zzhqb.ASYMMETRIC_PUBLIC, (zzhqy) zzhwg.zzj.zzb(zzhuoVar.zzf().zze()), zzhuoVar.zzb());
    }
}
