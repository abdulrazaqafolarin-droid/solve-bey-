package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzon implements Supplier<zzom> {
    private static zzon zza = new zzon();
    private final Supplier<zzom> zzb = Suppliers.ofInstance(new zzop());

    public static boolean zza() {
        return ((zzom) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzom) zza.get()).zzb();
    }

    public final /* synthetic */ Object get() {
        return (zzom) this.zzb.get();
    }
}
