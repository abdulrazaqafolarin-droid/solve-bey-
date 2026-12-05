package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzaaq {
    private final CopyOnWriteArrayList zza = new CopyOnWriteArrayList();

    public final void zza(Handler handler, zzaar zzaarVar) {
        zzb(zzaarVar);
        this.zza.add(new zzaap(handler, zzaarVar));
    }

    public final void zzb(zzaar zzaarVar) {
        CopyOnWriteArrayList<zzaap> copyOnWriteArrayList = this.zza;
        for (zzaap zzaapVar : copyOnWriteArrayList) {
            if (zzaapVar.zzc() == zzaarVar) {
                zzaapVar.zza();
                copyOnWriteArrayList.remove(zzaapVar);
            }
        }
    }

    public final void zzc(final int i, final long j, final long j2) {
        for (final zzaap zzaapVar : this.zza) {
            if (!zzaapVar.zzd()) {
                zzaapVar.zzb().post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaao
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzaapVar.zzc().zzX(i, j, j2);
                    }
                });
            }
        }
    }
}
