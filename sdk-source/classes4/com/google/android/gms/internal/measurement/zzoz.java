package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzoz implements Supplier<zzoy> {
    private static zzoz zza = new zzoz();
    private final Supplier<zzoy> zzb = Suppliers.ofInstance(new zzpb());

    public static boolean zza() {
        return ((zzoy) zza.get()).zza();
    }

    public final /* synthetic */ Object get() {
        return (zzoy) this.zzb.get();
    }
}
