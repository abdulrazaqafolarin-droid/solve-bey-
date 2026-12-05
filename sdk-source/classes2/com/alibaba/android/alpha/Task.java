package com.alibaba.android.alpha;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class Task {
    public static final int DEFAULT_EXECUTE_PRIORITY = 0;
    public static final int STATE_FINISHED = 2;
    public static final int STATE_IDLE = 0;
    public static final int STATE_RUNNING = 1;
    public static final int STATE_WAIT = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static ExecutorService f628i = AlphaConfig.d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Handler f629j = new Handler(Looper.getMainLooper());
    public int a;
    public int b;
    public boolean c;
    public Runnable d;
    public List<OnTaskFinishListener> e;
    public volatile int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<Task> f630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ExecuteMonitor f631h;
    protected String mName;
    protected Set<Task> mPredecessorSet;

    public interface OnTaskFinishListener {
        void onTaskFinish(String str);
    }

    public Task(String str) {
        this(str, 0);
    }

    public void addOnTaskFinishListener(OnTaskFinishListener onTaskFinishListener) {
        if (this.e.contains(onTaskFinishListener)) {
            return;
        }
        this.e.add(onTaskFinishListener);
    }

    public void c(Task task) {
        this.mPredecessorSet.add(task);
    }

    public void d(Task task) {
        if (task == this) {
            throw new RuntimeException("A task should not after itself.");
        }
        task.c(this);
        this.f630g.add(task);
    }

    public void e() {
        if (!this.f630g.isEmpty()) {
            AlphaUtils.sort(this.f630g);
            Iterator<Task> it = this.f630g.iterator();
            while (it.hasNext()) {
                it.next().f(this);
            }
        }
        if (this.e.isEmpty()) {
            return;
        }
        Iterator<OnTaskFinishListener> it2 = this.e.iterator();
        while (it2.hasNext()) {
            it2.next().onTaskFinish(this.mName);
        }
        this.e.clear();
    }

    public synchronized void f(Task task) {
        if (this.mPredecessorSet.isEmpty()) {
            return;
        }
        this.mPredecessorSet.remove(task);
        if (this.mPredecessorSet.isEmpty()) {
            start();
        }
    }

    public void g() {
        this.f630g.clear();
        this.e.clear();
    }

    public int getCurrentState() {
        return this.f;
    }

    public int getExecutePriority() {
        return this.a;
    }

    public void h(Task task) {
        this.mPredecessorSet.remove(task);
    }

    public void i(ExecuteMonitor executeMonitor) {
        this.f631h = executeMonitor;
    }

    public boolean isFinished() {
        return this.f == 2;
    }

    public boolean isRunning() {
        return this.f == 1;
    }

    public void j(String str) {
        this.mName = str;
    }

    public void k(int i2) {
        this.b = i2;
    }

    public final void l(int i2) {
        this.f = i2;
    }

    public void recordTime(long j2) {
        ExecuteMonitor executeMonitor = this.f631h;
        if (executeMonitor != null) {
            executeMonitor.d(this.mName, j2);
        }
    }

    public abstract void run();

    public void setExecutePriority(int i2) {
        this.a = i2;
    }

    public synchronized void start() {
        try {
            if (this.f != 0) {
                throw new RuntimeException("You try to run task " + this.mName + " twice, is there a circular dependency?");
            }
            l(3);
            if (this.d == null) {
                this.d = new Runnable() { // from class: com.alibaba.android.alpha.Task.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Process.setThreadPriority(Task.this.b);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Task.this.l(1);
                        Task.this.run();
                        Task.this.l(2);
                        Task.this.recordTime(System.currentTimeMillis() - jCurrentTimeMillis);
                        Task.this.e();
                        Task.this.g();
                    }
                };
            }
            if (this.c) {
                f629j.post(this.d);
            } else {
                f628i.execute(this.d);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public Task(String str, int i2) {
        this.a = 0;
        this.e = new ArrayList();
        this.f = 0;
        this.f630g = new ArrayList();
        this.mPredecessorSet = new HashSet();
        this.mName = str;
        this.b = i2;
    }

    public Task(String str, boolean z) {
        this.a = 0;
        this.e = new ArrayList();
        this.f = 0;
        this.f630g = new ArrayList();
        this.mPredecessorSet = new HashSet();
        this.mName = str;
        this.c = z;
    }
}
