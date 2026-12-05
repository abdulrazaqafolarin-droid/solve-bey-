package com.google.android.play.integrity.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class u extends r {
    public final /* synthetic */ TaskCompletionSource g;
    public final /* synthetic */ r h;
    public final /* synthetic */ ac i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ac acVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, r rVar) {
        super(taskCompletionSource);
        this.i = acVar;
        this.g = taskCompletionSource2;
        this.h = rVar;
    }

    @Override // com.google.android.play.integrity.internal.r
    public final void b() {
        synchronized (this.i.f) {
            try {
                ac.o(this.i, this.g);
                if (this.i.l.getAndIncrement() > 0) {
                    this.i.b.c("Already connected to the service.", new Object[0]);
                }
                ac.q(this.i, this.h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
