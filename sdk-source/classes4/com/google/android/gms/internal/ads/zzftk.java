package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzftk {
    private final zzfuy zza;
    private final String zzb;
    private final zzfsq zzc;
    private final String zzd = "Ad overlay";

    public zzftk(View view, zzfsq zzfsqVar, @Nullable String str) {
        this.zza = new zzfuy(view);
        this.zzb = view.getClass().getCanonicalName();
        this.zzc = zzfsqVar;
    }

    public final zzfuy zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final zzfsq zzc() {
        return this.zzc;
    }

    public final String zzd() {
        return this.zzd;
    }
}
