package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzqk implements Supplier<zzqn> {
    private static zzqk zza = new zzqk();
    private final Supplier<zzqn> zzb = Suppliers.ofInstance(new zzqm());

    public static boolean zza() {
        return ((zzqn) zza.get()).zza();
    }

    public final /* synthetic */ Object get() {
        return (zzqn) this.zzb.get();
    }
}
