package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzkl implements Runnable {
    private final /* synthetic */ zzkh zza;

    public zzkl(zzkh zzkhVar) {
        this.zza = zzkhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkh zzkhVar = this.zza;
        zzkhVar.zza = zzkhVar.zzh;
    }
}
