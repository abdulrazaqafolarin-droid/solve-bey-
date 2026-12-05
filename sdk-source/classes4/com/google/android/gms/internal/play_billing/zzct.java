package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzct extends zzcv {
    public static zzcy zza(Object obj) {
        return new zzcw(obj);
    }

    public static zzcy zzb(zzcy zzcyVar, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return zzcyVar.isDone() ? zzcyVar : zzdd.zzs(zzcyVar, 28500L, timeUnit, scheduledExecutorService);
    }

    public static void zzc(zzcy zzcyVar, zzcr zzcrVar, Executor executor) {
        zzcyVar.zzb(new zzcs(zzcyVar, zzcrVar), executor);
    }
}
