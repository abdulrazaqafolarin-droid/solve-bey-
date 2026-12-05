package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class y extends r {
    public final /* synthetic */ IBinder g;
    public final /* synthetic */ ab h;

    public y(ab abVar, IBinder iBinder) {
        this.h = abVar;
        this.g = iBinder;
    }

    @Override // com.google.android.play.integrity.internal.r
    public final void b() {
        ac acVar = this.h.a;
        acVar.n = (IInterface) acVar.i.a(this.g);
        ac.r(this.h.a);
        this.h.a.g = false;
        Iterator it = this.h.a.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.h.a.d.clear();
    }
}
