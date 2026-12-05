package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzoi implements Supplier<zzol> {
    private static zzoi zza = new zzoi();
    private final Supplier<zzol> zzb = Suppliers.ofInstance(new zzok());

    public static boolean zza() {
        return ((zzol) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzol) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzol) zza.get()).zzc();
    }

    public final /* synthetic */ Object get() {
        return (zzol) this.zzb.get();
    }
}
