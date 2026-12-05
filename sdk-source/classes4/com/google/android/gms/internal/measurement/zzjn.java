package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public class zzjn {
    private static final zzik zza = zzik.zza;
    private zzhm zzb;
    private volatile zzkj zzc;
    private volatile zzhm zzd;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzjn)) {
            return false;
        }
        zzjn zzjnVar = (zzjn) obj;
        zzkj zzkjVar = this.zzc;
        zzkj zzkjVar2 = zzjnVar.zzc;
        if (zzkjVar == null && zzkjVar2 == null) {
            return zzc().equals(zzjnVar.zzc());
        }
        if (zzkjVar == null || zzkjVar2 == null) {
            return zzkjVar != null ? zzkjVar.equals(zzjnVar.zzb(zzkjVar.zzcf())) : zzb(zzkjVar2.zzcf()).equals(zzkjVar2);
        }
        return zzkjVar.equals(zzkjVar2);
    }

    public int hashCode() {
        return 1;
    }

    public final zzkj zza(zzkj zzkjVar) {
        zzkj zzkjVar2 = this.zzc;
        this.zzb = null;
        this.zzd = null;
        this.zzc = zzkjVar;
        return zzkjVar2;
    }

    public final int zzb() {
        if (this.zzd != null) {
            return this.zzd.zzb();
        }
        if (this.zzc != null) {
            return this.zzc.zzbw();
        }
        return 0;
    }

    public final zzhm zzc() {
        if (this.zzd != null) {
            return this.zzd;
        }
        synchronized (this) {
            try {
                if (this.zzd != null) {
                    return this.zzd;
                }
                if (this.zzc == null) {
                    this.zzd = zzhm.zza;
                } else {
                    this.zzd = this.zzc.zzbu();
                }
                return this.zzd;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final zzkj zzb(zzkj zzkjVar) {
        if (this.zzc == null) {
            synchronized (this) {
                try {
                    if (this.zzc == null) {
                        try {
                            this.zzc = zzkjVar;
                            this.zzd = zzhm.zza;
                        } catch (zzji unused) {
                            this.zzc = zzkjVar;
                            this.zzd = zzhm.zza;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.zzc;
    }
}
