package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzpx implements Supplier<zzpw> {
    private static zzpx zza = new zzpx();
    private final Supplier<zzpw> zzb = Suppliers.ofInstance(new zzpz());

    public static boolean zza() {
        return ((zzpw) zza.get()).zza();
    }

    public final /* synthetic */ Object get() {
        return (zzpw) this.zzb.get();
    }
}
