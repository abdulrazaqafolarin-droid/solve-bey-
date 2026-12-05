package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzgvv extends zzgse {
    final transient zzgru zza;

    public zzgvv(Map map, zzgru zzgruVar) {
        super(map);
        this.zza = zzgruVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgse, com.google.android.gms.internal.ads.zzgsv
    public final /* bridge */ /* synthetic */ Collection zzc() {
        return (List) this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgsv, com.google.android.gms.internal.ads.zzgsy
    public final Set zzh() {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgsv, com.google.android.gms.internal.ads.zzgsy
    public final Map zzl() {
        return zzm();
    }
}
