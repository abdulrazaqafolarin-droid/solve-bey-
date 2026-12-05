package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zznv implements Supplier<zznu> {
    private static zznv zza = new zznv();
    private final Supplier<zznu> zzb = Suppliers.ofInstance(new zznx());

    public static boolean zza() {
        return ((zznu) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zznu) zza.get()).zzb();
    }

    public final /* synthetic */ Object get() {
        return (zznu) this.zzb.get();
    }
}
