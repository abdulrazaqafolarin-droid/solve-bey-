package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzmg extends zzaw {
    private final /* synthetic */ zzmd zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzmg(zzmd zzmdVar, zzif zzifVar) {
        super(zzifVar);
        this.zza = zzmdVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzaw
    @WorkerThread
    public final void zzb() {
        zzmd.zza(this.zza);
    }
}
