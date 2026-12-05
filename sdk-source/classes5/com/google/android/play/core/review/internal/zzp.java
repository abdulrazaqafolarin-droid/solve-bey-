package com.google.android.play.core.review.internal;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class zzp extends zzj {
    public final /* synthetic */ IBinder b;
    public final /* synthetic */ zzs c;

    public zzp(zzs zzsVar, IBinder iBinder) {
        this.c = zzsVar;
        this.b = iBinder;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    public final void zza() {
        this.c.a.m = zze.zzb(this.b);
        zzt.k(this.c.a);
        this.c.a.g = false;
        Iterator it = this.c.a.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.c.a.d.clear();
    }
}
