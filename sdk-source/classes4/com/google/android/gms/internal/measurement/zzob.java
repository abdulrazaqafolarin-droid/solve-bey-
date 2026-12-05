package com.google.android.gms.internal.measurement;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.5.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzob implements Supplier<zzoa> {
    private static zzob zza = new zzob();
    private final Supplier<zzoa> zzb = Suppliers.ofInstance(new zzod());

    public static boolean zza() {
        return ((zzoa) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzoa) zza.get()).zzb();
    }

    public static boolean zzc() {
        return ((zzoa) zza.get()).zzc();
    }

    public static boolean zzd() {
        return ((zzoa) zza.get()).zzd();
    }

    public final /* synthetic */ Object get() {
        return (zzoa) this.zzb.get();
    }
}
