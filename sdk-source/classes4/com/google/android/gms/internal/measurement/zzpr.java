package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzpr implements Supplier<zzpq> {
    private static zzpr zza = new zzpr();
    private final Supplier<zzpq> zzb = Suppliers.ofInstance(new zzpt());

    public static boolean zza() {
        return ((zzpq) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpq) zza.get()).zzb();
    }

    public final /* synthetic */ Object get() {
        return (zzpq) this.zzb.get();
    }
}
