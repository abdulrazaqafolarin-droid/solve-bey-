package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzqe implements Supplier<zzqh> {
    private static zzqe zza = new zzqe();
    private final Supplier<zzqh> zzb = Suppliers.ofInstance(new zzqg());

    public static boolean zza() {
        return ((zzqh) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzqh) zza.get()).zzb();
    }

    public final /* synthetic */ Object get() {
        return (zzqh) this.zzb.get();
    }
}
