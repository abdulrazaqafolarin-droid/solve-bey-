package cn.jiguang.commons.a;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class bi implements ai<w> {
    final /* synthetic */ AtomicBoolean a;
    final /* synthetic */ bg b;

    public bi(bg bgVar, AtomicBoolean atomicBoolean) {
        this.b = bgVar;
        this.a = atomicBoolean;
    }

    @Override // cn.jiguang.commons.a.ai
    public final /* synthetic */ void a(w wVar) {
        if (be.a().d()) {
            return;
        }
        if (!this.a.compareAndSet(false, true)) {
            di.a("DataCollectionScheduler", "ignore repeated config callback for current heartbeat");
            return;
        }
        di.a("DataCollectionScheduler", "config ready, executing data collection");
        try {
            eq.a().b();
        } catch (Throwable th) {
            di.b("DataCollectionScheduler", "error executing topic after config completion:" + th.getMessage(), th);
        }
    }
}
