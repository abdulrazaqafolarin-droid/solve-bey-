package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzou implements Supplier<zzox> {
    private static zzou zza = new zzou();
    private final Supplier<zzox> zzb = Suppliers.ofInstance(new zzow());

    public static boolean zza() {
        return ((zzox) zza.get()).zza();
    }

    public final /* synthetic */ Object get() {
        return (zzox) this.zzb.get();
    }
}
