package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzdd extends zzcp {
    private zzcy zzd;
    private ScheduledFuture zze;

    private zzdd(zzcy zzcyVar) {
        this.zzd = zzcyVar;
    }

    public static zzcy zzs(zzcy zzcyVar, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        zzdd zzddVar = new zzdd(zzcyVar);
        zzda zzdaVar = new zzda(zzddVar);
        zzddVar.zze = scheduledExecutorService.schedule(zzdaVar, 28500L, timeUnit);
        zzcyVar.zzb(zzdaVar, zzco.INSTANCE);
        return zzddVar;
    }

    @Override // com.google.android.gms.internal.play_billing.zzci
    public final String zzd() {
        zzcy zzcyVar = this.zzd;
        ScheduledFuture scheduledFuture = this.zze;
        if (zzcyVar == null) {
            return null;
        }
        String str = "inputFuture=[" + zzcyVar.toString() + "]";
        if (scheduledFuture == null) {
            return str;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return str;
        }
        return str + ", remaining delay=[" + delay + " ms]";
    }

    @Override // com.google.android.gms.internal.play_billing.zzci
    public final void zzg() {
        zzcy zzcyVar = this.zzd;
        if ((this.valueField instanceof zzci.zza) & (zzcyVar != null)) {
            Object obj = this.valueField;
            zzcyVar.cancel((obj instanceof zzci.zza) && ((zzci.zza) obj).zzc);
        }
        ScheduledFuture scheduledFuture = this.zze;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.zzd = null;
        this.zze = null;
    }
}
