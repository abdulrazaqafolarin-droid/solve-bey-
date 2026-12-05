package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzcff implements Runnable {
    final /* synthetic */ zzcfi zza;

    public zzcff(zzcfi zzcfiVar) {
        Objects.requireNonNull(zzcfiVar);
        this.zza = zzcfiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcfi zzcfiVar = this.zza;
        if (zzcfiVar.zzt() != null) {
            if (!zzcfiVar.zzu()) {
                zzcfiVar.zzt().zzk();
                zzcfiVar.zzv(true);
            }
            zzcfiVar.zzt().zzc();
        }
    }
}
