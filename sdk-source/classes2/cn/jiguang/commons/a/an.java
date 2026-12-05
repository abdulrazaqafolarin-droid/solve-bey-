package cn.jiguang.commons.a;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import cn.jpush.android.api.JPushInterface;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class an {
    public boolean a;
    public boolean b;
    public boolean c;
    private final HashSet<Integer> d;
    private final HashSet<Integer> e;
    private final HashMap<Integer, Boolean> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicInteger f74g;

    private an() {
        this.d = new HashSet<>();
        this.e = new HashSet<>();
        this.f = new HashMap<>();
        this.f74g = new AtomicInteger(0);
        this.a = b();
        this.b = g();
        this.c = f();
        di.a("SDKConfigManager", "init - isJP=" + this.a + " isJO=" + this.b + " isJV=" + this.c);
        int[] iArr = {DefaultBandwidthMeter.DEFAULT_SLIDING_WINDOW_MAX_WEIGHT, 2001, 2002, 2003, 2004, 2005, 2006, 2007, 2008, 2009, 2010, 2011, 2012, 2013};
        for (int i2 = 0; i2 < 14; i2++) {
            this.f.put(Integer.valueOf(iArr[i2]), Boolean.valueOf(this.b));
        }
        int[] iArr2 = {1000, 1001, AnalyticsListener.EVENT_LOAD_ERROR, 1005, AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE, AnalyticsListener.EVENT_AUDIO_ENABLED, AnalyticsListener.EVENT_AUDIO_DECODER_INITIALIZED, 1010, 1012, AnalyticsListener.EVENT_AUDIO_SINK_ERROR};
        for (int i3 = 0; i3 < 10; i3++) {
            this.f.put(Integer.valueOf(iArr2[i3]), Boolean.valueOf(this.a));
        }
        int[] iArr3 = {PathInterpolatorCompat.MAX_NUM_POINTS, 3001, 3002, 3003, 3004, 3005, 3006, 3007, 3008, 3009, 3010, 3011, 3012, 3013, 3014, 3015, 3016, 3017};
        for (int i4 = 0; i4 < 18; i4++) {
            this.f.put(Integer.valueOf(iArr3[i4]), Boolean.valueOf(this.c));
        }
    }

    public static an a() {
        return ao.a;
    }

    private boolean f() {
        if ((this.f74g.get() & 64) != 0) {
            return this.c;
        }
        this.f74g.addAndGet(64);
        try {
            Class.forName("cn.jiguang.verifysdk.api.JVerificationInterface");
            this.c = true;
            return true;
        } catch (ClassNotFoundException unused) {
            this.c = false;
            return false;
        }
    }

    private boolean g() {
        if ((this.f74g.get() & 2048) != 0) {
            return this.b;
        }
        this.f74g.addAndGet(2048);
        try {
            Class.forName("cn.jiguang.joperate.api.JOperateInterface");
            this.b = true;
            return true;
        } catch (ClassNotFoundException unused) {
            this.b = false;
            return false;
        }
    }

    public final boolean b() {
        if ((this.f74g.get() & 1) != 0) {
            return this.a;
        }
        this.f74g.addAndGet(1);
        try {
            String str = JPushInterface.PUSH_MESSAGE_PERMISSION_POSTFIX;
            this.a = true;
            return true;
        } catch (ClassNotFoundException unused) {
            this.a = false;
            return false;
        }
    }

    public final synchronized void c() {
        try {
            this.d.clear();
            this.e.clear();
            for (Map.Entry<Integer, Boolean> entry : this.f.entrySet()) {
                if (entry.getValue().booleanValue()) {
                    this.d.add(entry.getKey());
                }
            }
            di.a("SDKConfigManager", "init default - mAllConfigDisable=" + this.e);
            di.a("SDKConfigManager", "init default -- mAllConfigEnable=" + this.d);
        } catch (Throwable th) {
            di.e("SDKConfigManager", "initDefaultConfig failed: " + th.getMessage());
        }
    }

    public final HashSet<Integer> d() {
        return this.d;
    }

    public final HashSet<Integer> e() {
        return this.e;
    }

    public /* synthetic */ an(byte b) {
        this();
    }

    public final boolean a(int i2) {
        Boolean bool = this.f.get(Integer.valueOf(i2));
        return bool != null && bool.booleanValue();
    }

    public final synchronized boolean b(Integer num) {
        if (this.d.contains(num)) {
            return false;
        }
        this.d.add(num);
        return true;
    }

    public final synchronized boolean c(Integer num) {
        return this.e.remove(num);
    }

    public final synchronized boolean d(Integer num) {
        if (this.e.contains(num)) {
            return false;
        }
        this.e.add(num);
        return true;
    }

    public final synchronized boolean a(Integer num) {
        return this.d.remove(num);
    }
}
