package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzda implements Runnable {
    zzdd zza;

    public zzda(zzdd zzddVar) {
        this.zza = zzddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcy zzcyVar;
        zzdd zzddVar = this.zza;
        if (zzddVar == null || (zzcyVar = zzddVar.zzd) == null) {
            return;
        }
        this.zza = null;
        if (zzcyVar.isDone()) {
            zzddVar.zzj(zzcyVar);
            return;
        }
        try {
            ScheduledFuture scheduledFuture = zzddVar.zze;
            zzddVar.zze = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th) {
                    zzddVar.zzi(new zzdb(str, null));
                    throw th;
                }
            }
            zzddVar.zzi(new zzdb(str + ": " + zzcyVar.toString(), null));
            zzcyVar.cancel(true);
        } catch (Throwable th2) {
            zzcyVar.cancel(true);
            throw th2;
        }
    }
}
