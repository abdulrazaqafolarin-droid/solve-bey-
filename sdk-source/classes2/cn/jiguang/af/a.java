package cn.jiguang.af;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.text.TextUtils;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class a extends Thread {
    private final boolean a;
    private final InterfaceC0012a b;
    private final e c;
    private final long d;
    private final AtomicLong e;
    private final AtomicBoolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f29g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final cn.jiguang.aq.b f30h;

    /* JADX INFO: renamed from: cn.jiguang.af.a$a, reason: collision with other inner class name */
    public interface InterfaceC0012a {
        void a(cn.jiguang.ag.a aVar);
    }

    public a(long j2, boolean z, InterfaceC0012a interfaceC0012a, Context context) {
        this(j2, z, interfaceC0012a, new f(), context);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("jg_anr_watchdog");
        long j2 = this.d;
        while (!isInterrupted()) {
            if (!i.a() || !i.b(this.f29g)) {
                cn.jiguang.r.f.c("ANRWatchDog", "isSentrySample1 false or anr switch disabled");
                return;
            }
            boolean z = this.e.get() == 0;
            this.e.addAndGet(j2);
            if (z) {
                this.c.a(this.f30h);
            }
            try {
                Thread.sleep(j2);
                if (this.e.get() != 0 && !this.f.get()) {
                    if (!this.a && (Debug.isDebuggerConnected() || Debug.waitingForDebugger())) {
                        cn.jiguang.r.f.i("ANRWatchDog", "An ANR was detected but ignored because the debugger is connected.");
                        this.f.set(true);
                    } else {
                        if (!i.a() || !i.b(this.f29g)) {
                            cn.jiguang.r.f.c("ANRWatchDog", "isSentrySample2 false or anr switch disabled");
                            return;
                        }
                        if (a()) {
                            cn.jiguang.r.f.i("ANRWatchDog", "Raising ANR");
                            this.b.a(new cn.jiguang.ag.a("Application Not Responding for at least " + this.d + " ms.", this.c.a()));
                            j2 = this.d;
                            this.f.set(true);
                        }
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                cn.jiguang.r.f.i("ANRWatchDog", String.format("Interrupted: %s", e.getMessage()));
                return;
            }
        }
    }

    public a(long j2, boolean z, InterfaceC0012a interfaceC0012a, e eVar, Context context) {
        this.e = new AtomicLong(0L);
        this.f = new AtomicBoolean(false);
        this.f30h = new cn.jiguang.aq.b() { // from class: cn.jiguang.af.a.1
            @Override // cn.jiguang.aq.b
            public void a() {
                a.this.e.set(0L);
                a.this.f.set(false);
            }
        };
        this.a = z;
        this.b = interfaceC0012a;
        this.d = j2;
        this.c = eVar;
        this.f29g = context;
    }

    private boolean a() {
        Context context = this.f29g;
        if (context == null) {
            cn.jiguang.r.f.i("ANRWatchDog", "ignore anr because context is null");
            return false;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            cn.jiguang.r.f.i("ANRWatchDog", "ignore anr because ActivityManager is null");
            return false;
        }
        try {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState == null || processesInErrorState.isEmpty()) {
                cn.jiguang.r.f.c("ANRWatchDog", "ignore anr because no process is in error state");
                return false;
            }
            String packageName = this.f29g.getPackageName();
            String strA = cn.jiguang.ar.a.a(this.f29g);
            if (strA == null) {
                cn.jiguang.r.f.i("ANRWatchDog", "ignore anr because processName is null");
                return false;
            }
            for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                if (processErrorStateInfo != null) {
                    cn.jiguang.r.f.c("ANRWatchDog", "ProcessErrorStateInfo condition:" + processErrorStateInfo.condition + ", processName:" + processErrorStateInfo.processName + ", shortMsg:" + processErrorStateInfo.shortMsg);
                    if (processErrorStateInfo.condition == 2 && (TextUtils.equals(processErrorStateInfo.processName, strA) || TextUtils.equals(processErrorStateInfo.processName, packageName))) {
                        return true;
                    }
                }
            }
            cn.jiguang.r.f.c("ANRWatchDog", "ignore anr because current process is not NOT_RESPONDING");
            return false;
        } catch (Throwable th) {
            cn.jiguang.r.f.i("ANRWatchDog", "getProcessesInErrorState failed: " + th.getMessage());
            return false;
        }
    }
}
