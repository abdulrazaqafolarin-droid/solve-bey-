package cn.jiguang.commons.a;

import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ed implements Runnable {
    final /* synthetic */ ec a;

    public ed(ec ecVar) {
        this.a = ecVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.l.compareAndSet(false, true);
        try {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            do {
                eh ehVar = (eh) this.a.e.poll();
                if (ehVar == null) {
                    break;
                }
                arrayList.add(ehVar);
                this.a.f.decrementAndGet();
                i2++;
            } while (i2 < 5000);
            if (!arrayList.isEmpty()) {
                di.a("JEXS", "queue poll count:" + arrayList.size());
                ec.a(this.a, arrayList);
            }
            if (this.a.e.isEmpty()) {
                this.a.n.set(0);
            } else {
                this.a.l.set(false);
                int i3 = this.a.f.get();
                if (i3 < 0) {
                    this.a.f.set(0);
                    i3 = 0;
                }
                if (i3 >= 500) {
                    this.a.a(i3);
                } else {
                    this.a.g();
                }
            }
        } catch (Throwable th) {
            try {
                di.d("JEXS", "process bundles err: " + th.getMessage());
            } finally {
                this.a.l.set(false);
            }
        }
    }
}
