package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzgyf extends zzgyg {
    public zzgyf(ListenableFuture listenableFuture, Class cls, zzgqt zzgqtVar) {
        super(listenableFuture, cls, zzgqtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgyg
    public final void zze(Object obj) {
        zza(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgyg
    public final /* synthetic */ Object zzf(Object obj, Throwable th) throws Exception {
        return ((zzgqt) obj).apply(th);
    }
}
