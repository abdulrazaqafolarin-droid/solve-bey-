package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public interface zzagh {
    default int zza(zzj zzjVar, int i, boolean z) throws IOException {
        return zzb(zzjVar, i, z, 0);
    }

    int zzb(zzj zzjVar, int i, boolean z, int i2) throws IOException;

    default void zzc(zzer zzerVar, int i) {
        zzd(zzerVar, i, 0);
    }

    void zzd(zzer zzerVar, int i, int i2);

    void zze(long j, int i, int i2, int i3, @Nullable zzagg zzaggVar);

    void zzz(zzv zzvVar);

    default void zzN(long j) {
    }
}
