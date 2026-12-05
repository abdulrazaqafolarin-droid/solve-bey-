package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zznw implements Supplier<zznz> {
    private static zznw zza = new zznw();
    private final Supplier<zznz> zzb = Suppliers.ofInstance(new zzny());

    public static boolean zza() {
        return ((zznz) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zznz) zza.get()).zzb();
    }

    public final /* synthetic */ Object get() {
        return (zznz) this.zzb.get();
    }
}
