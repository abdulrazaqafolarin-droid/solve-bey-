package com.applovin.impl.sdk;

import android.app.ActivityManager;
import com.applovin.impl.n7;
import com.applovin.impl.w3;
import com.applovin.impl.x4;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class n {
    private static final a l = new a();
    private final k a;
    private long c;
    private Long d;
    private long e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f1060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f1061i;
    private final AtomicBoolean b = new AtomicBoolean();
    private final Object f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f1059g = new AtomicBoolean();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f1062j = new HashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f1063k = new Object();

    public static class a {
        private long a = -1;
        private int b;

        public boolean a(Object obj) {
            return obj instanceof a;
        }

        public long b() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.a((Object) this) && b() == aVar.b() && a() == aVar.a();
        }

        public int hashCode() {
            long jB = b();
            return ((((int) (jB ^ (jB >>> 32))) + 59) * 59) + a();
        }

        public String toString() {
            return "FullScreenAdTracker.LostShowAttemptsData(lastAttemptedTimeMillis=" + b() + ", attemptCount=" + a() + ")";
        }

        public static /* synthetic */ int a(a aVar) {
            int i2 = aVar.b;
            aVar.b = i2 + 1;
            return i2;
        }

        public int a() {
            return this.b;
        }
    }

    public n(k kVar) {
        this.a = kVar;
    }

    public Long c() {
        return this.d;
    }

    public boolean d() {
        return this.b.get();
    }

    public boolean e() {
        return this.f1059g.get();
    }

    public void a(boolean z) {
        synchronized (this.f) {
            try {
                this.f1059g.set(z);
                if (z) {
                    this.f1060h = System.currentTimeMillis();
                    this.a.O();
                    if (o.a()) {
                        this.a.O().a("FullScreenAdTracker", "Setting fullscreen ad pending display: " + this.f1060h);
                    }
                    ActivityManager.MemoryInfo memoryInfoA = n7.a((ActivityManager) k.o().getSystemService("activity"));
                    if (memoryInfoA != null) {
                        this.e = memoryInfoA.availMem;
                    }
                    final Long l2 = (Long) this.a.a(x4.J1);
                    if (l2.longValue() >= 0) {
                        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.g2
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.a(l2);
                            }
                        }, l2.longValue());
                    }
                } else {
                    this.f1060h = 0L;
                    this.a.O();
                    if (o.a()) {
                        this.a.O().a("FullScreenAdTracker", "Setting fullscreen ad not pending display: " + System.currentTimeMillis());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long b() {
        return this.c;
    }

    public void c(String str) {
        synchronized (this.f1063k) {
            try {
                a aVar = (a) this.f1062j.get(str);
                if (aVar == null) {
                    aVar = new a();
                    this.f1062j.put(str, aVar);
                }
                aVar.a = System.currentTimeMillis();
                a.a(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(Object obj) {
        if (!w3.a(obj) && this.b.compareAndSet(true, false)) {
            this.f1061i = null;
            this.a.O();
            if (o.a()) {
                this.a.O().a("FullScreenAdTracker", "Setting fullscreen ad hidden: " + System.currentTimeMillis());
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_hidden", obj);
        }
    }

    public a b(String str) {
        a aVar;
        synchronized (this.f1063k) {
            aVar = (a) this.f1062j.get(str);
            if (aVar == null) {
                aVar = l;
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l2) {
        if (e() && System.currentTimeMillis() - this.f1060h >= l2.longValue()) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("FullScreenAdTracker", "Resetting \"pending display\" state...");
            }
            this.f1059g.set(false);
        }
    }

    public Object a() {
        return this.f1061i;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0068  */
    public void a(final Object obj) {
        if (!w3.a(obj) && this.b.compareAndSet(false, true)) {
            this.f1061i = obj;
            this.c = System.currentTimeMillis();
            this.a.O();
            if (o.a()) {
                this.a.O().a("FullScreenAdTracker", "Setting fullscreen ad displayed: " + this.c);
            }
            ActivityManager.MemoryInfo memoryInfoA = n7.a((ActivityManager) k.o().getSystemService("activity"));
            if (memoryInfoA != null) {
                long j2 = this.e;
                if (j2 > 0) {
                    this.d = Long.valueOf(j2 - memoryInfoA.availMem);
                    this.e = 0L;
                } else {
                    this.d = null;
                }
            } else {
                this.d = null;
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_displayed", obj);
            final Long l2 = (Long) this.a.a(x4.K1);
            if (l2.longValue() >= 0) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.sdk.h2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.a(l2, obj);
                    }
                }, l2.longValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l2, Object obj) {
        if (this.b.get() && System.currentTimeMillis() - this.c >= l2.longValue()) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("FullScreenAdTracker", "Resetting \"display\" state...");
            }
            b(obj);
        }
    }

    public void a(String str) {
        synchronized (this.f1063k) {
            this.f1062j.remove(str);
        }
    }
}
