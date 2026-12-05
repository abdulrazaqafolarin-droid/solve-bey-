package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzhu implements Callable<zzam> {
    private final /* synthetic */ zzo zza;
    private final /* synthetic */ zzhj zzb;

    public zzhu(zzhj zzhjVar, zzo zzoVar) {
        this.zzb = zzhjVar;
        this.zza = zzoVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ zzam call() throws Exception {
        this.zzb.zza.zzr();
        return new zzam(this.zzb.zza.zza(this.zza.zza));
    }
}
