package com.google.android.play.integrity.internal;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class v extends r {
    public final /* synthetic */ ac g;

    public v(ac acVar) {
        this.g = acVar;
    }

    @Override // com.google.android.play.integrity.internal.r
    public final void b() {
        synchronized (this.g.f) {
            try {
                if (this.g.l.get() > 0 && this.g.l.decrementAndGet() > 0) {
                    this.g.b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                ac acVar = this.g;
                if (acVar.n != null) {
                    acVar.b.c("Unbind from service.", new Object[0]);
                    ac acVar2 = this.g;
                    acVar2.a.unbindService(acVar2.m);
                    this.g.g = false;
                    this.g.n = null;
                    this.g.m = null;
                }
                this.g.x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
