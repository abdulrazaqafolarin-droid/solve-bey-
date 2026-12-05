package cn.jiguang.ar;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class l {
    private static volatile Handler b;
    private static final AtomicInteger a = new AtomicInteger(0);
    private static final ConcurrentHashMap<String, b> c = new ConcurrentHashMap<>(32);

    public static class a {
        private static final l a = new l();
    }

    public static class b implements Runnable {
        private final Runnable a;
        private final String b;
        private final AtomicBoolean c = new AtomicBoolean(false);

        public b(Runnable runnable, String str) {
            this.a = runnable;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.c.get()) {
                    cn.jiguang.aq.d.a("FUTURE_TASK", new Runnable() { // from class: cn.jiguang.ar.l.b.1
                        @Override // java.lang.Runnable
                        public void run() {
                            b.this.a.run();
                        }
                    });
                }
            } finally {
                l.c.remove(this.b, this);
            }
        }

        public void a() {
            this.c.set(true);
        }
    }

    private l() {
        b = new Handler(Looper.getMainLooper());
    }

    public static l a() {
        return a.a;
    }

    public void a(final String str, final Runnable runnable, long j2) {
        if (runnable == null || str == null) {
            return;
        }
        b.postDelayed(c.compute(str, new BiFunction<String, b, b>() { // from class: cn.jiguang.ar.l.1
            @Override // java.util.function.BiFunction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b apply(String str2, b bVar) {
                if (bVar != null) {
                    bVar.a();
                    l.b.removeCallbacks(bVar);
                }
                return new b(runnable, str);
            }
        }), j2);
    }

    public boolean b(String str) {
        return c.containsKey(str);
    }

    public boolean a(String str) {
        b bVarRemove = c.remove(str);
        if (bVarRemove == null) {
            return false;
        }
        bVarRemove.a();
        b.removeCallbacks(bVarRemove);
        return true;
    }
}
