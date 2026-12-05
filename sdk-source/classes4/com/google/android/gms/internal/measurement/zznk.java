package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zznk implements Supplier<zznn> {
    private static zznk zza = new zznk();
    private final Supplier<zznn> zzb = Suppliers.ofInstance(new zznm());

    public static boolean zza() {
        return ((zznn) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zznn) zza.get()).zzb();
    }

    public final /* synthetic */ Object get() {
        return (zznn) this.zzb.get();
    }
}
