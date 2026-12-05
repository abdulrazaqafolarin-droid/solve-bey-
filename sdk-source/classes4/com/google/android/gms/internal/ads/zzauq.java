package com.google.android.gms.internal.ads;

import java.util.function.Supplier;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final /* synthetic */ class zzauq implements Supplier {
    private final /* synthetic */ int zzc;
    public static final /* synthetic */ zzauq zzb = new zzauq(1);
    static final /* synthetic */ zzauq zza = new zzauq(0);

    private /* synthetic */ zzauq(int i) {
        this.zzc = i;
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return this.zzc != 0 ? zzavg.zza(null) : new zzaut();
    }
}
