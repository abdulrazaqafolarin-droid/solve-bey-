package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public class zzafk implements zzagh {
    private final zzagh zza;

    public zzafk(zzagh zzaghVar) {
        this.zza = zzaghVar;
    }

    @Override // com.google.android.gms.internal.ads.zzagh
    public int zza(zzj zzjVar, int i, boolean z) throws IOException {
        return this.zza.zza(zzjVar, i, z);
    }

    @Override // com.google.android.gms.internal.ads.zzagh
    public int zzb(zzj zzjVar, int i, boolean z, int i2) throws IOException {
        return this.zza.zzb(zzjVar, i, z, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzagh
    public void zzc(zzer zzerVar, int i) {
        this.zza.zzc(zzerVar, i);
    }

    @Override // com.google.android.gms.internal.ads.zzagh
    public void zzd(zzer zzerVar, int i, int i2) {
        this.zza.zzd(zzerVar, i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzagh
    public void zze(long j, int i, int i2, int i3, @Nullable zzagg zzaggVar) {
        this.zza.zze(j, i, i2, i3, zzaggVar);
    }

    @Override // com.google.android.gms.internal.ads.zzagh
    public final void zzz(zzv zzvVar) {
        this.zza.zzz(zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzagh
    public final void zzN(long j) {
    }
}
