package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public class zzfu {
    protected volatile zzgj zza;
    private volatile zzeg zzb;
    private volatile boolean zzc;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfu)) {
            return false;
        }
        zzfu zzfuVar = (zzfu) obj;
        zzgj zzgjVar = this.zza;
        zzgj zzgjVar2 = zzfuVar.zza;
        if (zzgjVar == null && zzgjVar2 == null) {
            return zzb().equals(zzfuVar.zzb());
        }
        if (zzgjVar != null && zzgjVar2 != null) {
            return zzgjVar.equals(zzgjVar2);
        }
        if (zzgjVar != null) {
            zzfuVar.zzd(zzgjVar.zzj());
            return zzgjVar.equals(zzfuVar.zza);
        }
        zzd(zzgjVar2.zzj());
        return this.zza.equals(zzgjVar2);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzb != null) {
            return this.zzb.zze();
        }
        if (this.zza != null) {
            return this.zza.zzl();
        }
        return 0;
    }

    public final zzeg zzb() {
        if (this.zzb != null) {
            return this.zzb;
        }
        synchronized (this) {
            try {
                if (this.zzb != null) {
                    return this.zzb;
                }
                if (this.zza == null) {
                    this.zzb = zzeg.zza;
                } else {
                    this.zzb = this.zza.zzh();
                }
                return this.zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzgj zzc(zzgj zzgjVar) {
        zzgj zzgjVar2 = this.zza;
        this.zzb = null;
        this.zza = zzgjVar;
        return zzgjVar2;
    }

    public final void zzd(zzgj zzgjVar) {
        if (this.zza != null) {
            return;
        }
        synchronized (this) {
            if (this.zza != null) {
                return;
            }
            try {
                this.zza = zzgjVar;
                this.zzb = zzeg.zza;
            } catch (zzfo unused) {
                this.zzc = true;
                this.zza = zzgjVar;
                this.zzb = zzeg.zza;
            }
        }
    }
}
