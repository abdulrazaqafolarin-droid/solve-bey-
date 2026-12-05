package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzetr {
    private final AtomicBoolean zza = new AtomicBoolean(false);

    @Nullable
    private zzetq zzb;

    public final void zza(boolean z) {
        this.zza.set(true);
    }

    public final boolean zzb() {
        return this.zza.get();
    }

    public final void zzc(zzetq zzetqVar) {
        this.zzb = zzetqVar;
    }

    @Nullable
    public final zzetq zzd() {
        return this.zzb;
    }
}
