package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzca extends zzbs {
    final /* synthetic */ zzcb zza;

    public zzca(zzcb zzcbVar) {
        Objects.requireNonNull(zzcbVar);
        this.zza = zzcbVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        zzcb zzcbVar = this.zza;
        zzbf.zza(i, zzcbVar.zzc, "index");
        int i2 = i + i;
        Object obj = zzcbVar.zzb[i2];
        Objects.requireNonNull(obj);
        Object obj2 = zzcbVar.zzb[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzc;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbp
    public final boolean zzf() {
        return true;
    }
}
