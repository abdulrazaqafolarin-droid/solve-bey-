package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzhy implements Runnable {
    private final /* synthetic */ zznc zza;
    private final /* synthetic */ zzo zzb;
    private final /* synthetic */ zzhj zzc;

    public zzhy(zzhj zzhjVar, zznc zzncVar, zzo zzoVar) {
        this.zzc = zzhjVar;
        this.zza = zzncVar;
        this.zzb = zzoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza.zzr();
        if (this.zza.zza() == null) {
            this.zzc.zza.zza(this.zza.zza, this.zzb);
        } else {
            this.zzc.zza.zza(this.zza, this.zzb);
        }
    }
}
