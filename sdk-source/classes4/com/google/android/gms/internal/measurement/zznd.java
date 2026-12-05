package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zznd implements Supplier<zznc> {
    private static zznd zza = new zznd();
    private final Supplier<zznc> zzb = Suppliers.ofInstance(new zznf());

    public static boolean zza() {
        return ((zznc) zza.get()).zza();
    }

    public final /* synthetic */ Object get() {
        return (zznc) this.zzb.get();
    }
}
