package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzgoe {
    private final zzgdh zza;
    private final zzgao zzb;

    public zzgoe(zzgao zzgaoVar, zzgdh zzgdhVar) {
        this.zza = zzgdhVar;
        this.zzb = zzgaoVar;
    }

    public final zzgoc zza(int i) {
        return new zzgoc(i, this.zzb, this.zza);
    }

    public final void zzb(int i) {
        this.zza.zzb(i - 1, -1L, null, null);
    }

    public final void zzc(int i, String str) {
        this.zza.zzb(i - 1, -1L, null, str);
    }

    public final void zzd(int i, Throwable th) {
        this.zza.zzb(i - 1, -1L, th, null);
    }

    public final ListenableFuture zze(int i, ListenableFuture listenableFuture) {
        zzgoc zzgocVarZza = zza(i);
        zzgocVarZza.zza();
        zzgzo.zzr(listenableFuture, new zzgod(this, zzgocVarZza), zzhaf.zza());
        return listenableFuture;
    }

    public final void zzf(int i, Runnable runnable) {
        zzgoc zzgocVarZza = zza(i);
        try {
            zzgocVarZza.zza();
            runnable.run();
            zzgocVarZza.zzc();
        } catch (Throwable th) {
            try {
                zzgocVarZza.zzb(th);
                throw th;
            } catch (Throwable th2) {
                zzgocVarZza.zzc();
                throw th2;
            }
        }
    }
}
