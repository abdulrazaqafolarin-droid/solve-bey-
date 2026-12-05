package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public class zzgzg extends zzgzp {
    public static zzgzg zzw(ListenableFuture listenableFuture) {
        return listenableFuture instanceof zzgzg ? (zzgzg) listenableFuture : new zzgzh(listenableFuture);
    }
}
