package com.bytedance.adsdk.oq;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wki<T> {
    public static Executor kq = Executors.newCachedThreadPool();
    private final Set<ubx<Throwable>> bob;
    private volatile vvw<T> csi;
    private final Handler fou;
    private final Set<ubx<T>> oq;

    public class kq extends FutureTask<vvw<T>> {
        public kq(Callable<vvw<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (isCancelled()) {
                return;
            }
            try {
                wki.this.kq((vvw) get());
            } catch (InterruptedException | ExecutionException e) {
                wki.this.kq(new vvw(e));
            }
        }
    }

    public wki(Callable<vvw<T>> callable) {
        this(callable, false);
    }

    public synchronized wki<T> bob(ubx<Throwable> ubxVar) {
        try {
            vvw<T> vvwVar = this.csi;
            if (vvwVar != null && vvwVar.oq() != null) {
                ubxVar.kq(vvwVar.oq());
            }
            this.bob.add(ubxVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized wki<T> fou(ubx<Throwable> ubxVar) {
        this.bob.remove(ubxVar);
        return this;
    }

    public synchronized wki<T> oq(ubx<T> ubxVar) {
        this.oq.remove(ubxVar);
        return this;
    }

    public wki(Callable<vvw<T>> callable, boolean z2) {
        this.oq = new LinkedHashSet(1);
        this.bob = new LinkedHashSet(1);
        this.fou = new Handler(Looper.getMainLooper());
        this.csi = null;
        if (!z2) {
            kq.execute(new kq(callable));
            return;
        }
        try {
            kq((vvw) callable.call());
        } catch (Throwable th) {
            kq((vvw) new vvw<>(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(vvw<T> vvwVar) {
        if (this.csi == null) {
            this.csi = vvwVar;
            kq();
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    public synchronized wki<T> kq(ubx<T> ubxVar) {
        try {
            vvw<T> vvwVar = this.csi;
            if (vvwVar != null && vvwVar.kq() != null) {
                ubxVar.kq(vvwVar.kq());
            }
            this.oq.add(ubxVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    private void kq() {
        this.fou.post(new Runnable() { // from class: com.bytedance.adsdk.oq.wki.1
            @Override // java.lang.Runnable
            public void run() {
                vvw vvwVar = wki.this.csi;
                if (vvwVar == null) {
                    return;
                }
                if (vvwVar.kq() != null) {
                    wki.this.kq(vvwVar.kq());
                } else {
                    wki.this.kq(vvwVar.oq());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void kq(T t2) {
        Iterator it = new ArrayList(this.oq).iterator();
        while (it.hasNext()) {
            ((ubx) it.next()).kq(t2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void kq(Throwable th) {
        ArrayList arrayList = new ArrayList(this.bob);
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ubx) it.next()).kq(th);
        }
    }
}
