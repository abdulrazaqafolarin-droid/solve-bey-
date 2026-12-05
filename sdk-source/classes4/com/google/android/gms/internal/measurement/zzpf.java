package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzpf implements Supplier<zzpe> {
    private static zzpf zza = new zzpf();
    private final Supplier<zzpe> zzb = Suppliers.ofInstance(new zzph());

    public static boolean zza() {
        return ((zzpe) zza.get()).zza();
    }

    public final /* synthetic */ Object get() {
        return (zzpe) this.zzb.get();
    }
}
