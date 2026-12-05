package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class zzf extends com.google.android.play.core.review.internal.zzj {
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ zzi c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzf(zzi zziVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.c = zziVar;
        this.b = taskCompletionSource2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.play.core.review.internal.zzf] */
    @Override // com.google.android.play.core.review.internal.zzj
    public final void zza() {
        try {
            ?? Zze = this.c.a.zze();
            String str = this.c.b;
            Bundle bundleZza = zzj.zza();
            zzi zziVar = this.c;
            Zze.zzc(str, bundleZza, new zzh(zziVar, this.b, zziVar.b));
        } catch (RemoteException e) {
            zzi.c.zzc(e, "error requesting in-app review for %s", this.c.b);
            this.b.trySetException(new RuntimeException(e));
        }
    }
}
