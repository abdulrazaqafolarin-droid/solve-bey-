package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzqj implements Supplier<zzqi> {
    private static zzqj zza = new zzqj();
    private final Supplier<zzqi> zzb = Suppliers.ofInstance(new zzql());

    public static boolean zza() {
        return ((zzqi) zza.get()).zza();
    }

    public final /* synthetic */ Object get() {
        return (zzqi) this.zzb.get();
    }
}
