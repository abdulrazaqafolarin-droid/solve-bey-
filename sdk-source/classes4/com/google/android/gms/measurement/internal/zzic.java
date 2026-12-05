package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
abstract class zzic extends zzid {
    private boolean zza;

    public zzic(zzhf zzhfVar) {
        super(zzhfVar);
        this.zzu.zzaa();
    }

    public final void zzab() {
        if (!zzae()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void zzac() {
        if (this.zza) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (zzo()) {
            return;
        }
        this.zzu.zzz();
        this.zza = true;
    }

    public final void zzad() {
        if (this.zza) {
            throw new IllegalStateException("Can't initialize twice");
        }
        zzz();
        this.zzu.zzz();
        this.zza = true;
    }

    public final boolean zzae() {
        return this.zza;
    }

    public abstract boolean zzo();

    public void zzz() {
    }
}
