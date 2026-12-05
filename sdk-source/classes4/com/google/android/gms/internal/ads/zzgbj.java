package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzgbj implements zzikp {
    final /* synthetic */ zzgbl zza;

    public zzgbj(zzgbl zzgblVar) {
        Objects.requireNonNull(zzgblVar);
        this.zza = zzgblVar;
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzgbn(this.zza.zza(), null);
    }
}
