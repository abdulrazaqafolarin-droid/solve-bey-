package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzeqa implements zzdmc {
    final /* synthetic */ zzfir zza;

    public zzeqa(zzeqd zzeqdVar, zzfir zzfirVar) {
        this.zza = zzfirVar;
        Objects.requireNonNull(zzeqdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzdmc
    @Nullable
    public final zzfir zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzdmc
    public final void zza(boolean z, Context context, @Nullable zzdbs zzdbsVar) {
    }
}
