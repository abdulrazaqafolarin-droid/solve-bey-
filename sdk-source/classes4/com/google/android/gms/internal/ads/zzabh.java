package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final /* synthetic */ class zzabh implements Comparator {
    static final /* synthetic */ zzabh zza = new zzabh();

    private /* synthetic */ zzabh() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        return Float.compare(((zzabg) obj).zzc, ((zzabg) obj2).zzc);
    }
}
