package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: GeckoConfig.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static IThreadPoolCallback f168r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static ThreadPoolExecutor f169s;
    private final Context a;
    private final com.bykv.vk.openvk.preload.geckox.a.a.c b;
    private final IStatisticMonitor c;
    private final INetWork d;
    private final List<String> e;
    private final List<String> f;
    private final com.bykv.vk.openvk.preload.geckox.a.a.a g;
    private final Long h;
    private final String i;
    private final String j;
    private final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f170l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f171m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final File f172n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f173o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f174p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private JSONObject f175q;

    /* JADX INFO: compiled from: GeckoConfig.java */
    public static class a {
        private INetWork a;
        private List<String> b;
        private List<String> c;
        private Context d;
        private com.bykv.vk.openvk.preload.geckox.a.a.c e;
        private IStatisticMonitor f;
        private boolean g = true;
        private com.bykv.vk.openvk.preload.geckox.a.a.a h;
        private Long i;
        private String j;
        private String k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f176l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private File f177m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f178n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f179o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f180p;

        public a(Context context) {
            this.d = context.getApplicationContext();
        }

        public final a a(String... strArr) {
            this.c = Arrays.asList(strArr);
            return this;
        }

        public final a b(String... strArr) {
            this.b = Arrays.asList(strArr);
            return this;
        }

        public final a c(String str) {
            this.f176l = str;
            return this;
        }

        public final a a(INetWork iNetWork) {
            this.a = iNetWork;
            return this;
        }

        public final a b() {
            this.i = 38L;
            return this;
        }

        public final a a(long j) {
            this.f180p = j;
            return this;
        }

        public final a b(String str) {
            this.k = str;
            return this;
        }

        public final a a(IStatisticMonitor iStatisticMonitor) {
            this.f = iStatisticMonitor;
            return this;
        }

        public final a a() {
            this.g = false;
            return this;
        }

        public final a a(com.bykv.vk.openvk.preload.geckox.a.a.a aVar) {
            this.h = aVar;
            return this;
        }

        public final a a(String str) {
            this.j = str;
            return this;
        }

        public final a a(File file) {
            this.f177m = file;
            return this;
        }
    }

    public /* synthetic */ b(a aVar, byte b) {
        this(aVar);
    }

    public static Executor g() {
        return t();
    }

    public static Executor h() {
        return t();
    }

    public static ExecutorService t() {
        IThreadPoolCallback iThreadPoolCallback = f168r;
        ExecutorService threadPool = iThreadPoolCallback != null ? iThreadPoolCallback.getThreadPool() : null;
        if (threadPool != null) {
            return threadPool;
        }
        if (f169s == null) {
            synchronized (b.class) {
                try {
                    if (f169s == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                        f169s = threadPoolExecutor;
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f169s;
    }

    public final Context a() {
        return this.a;
    }

    public final com.bykv.vk.openvk.preload.geckox.a.a.a b() {
        return this.g;
    }

    public final boolean c() {
        return this.f173o;
    }

    public final List<String> d() {
        return this.f;
    }

    public final List<String> e() {
        return this.e;
    }

    public final JSONObject f() {
        return this.f175q;
    }

    public final INetWork i() {
        return this.d;
    }

    public final String j() {
        return this.k;
    }

    public final long k() {
        return this.h.longValue();
    }

    public final String l() {
        return this.f171m;
    }

    public final String m() {
        return this.f170l;
    }

    public final File n() {
        return this.f172n;
    }

    public final String o() {
        return this.i;
    }

    public final com.bykv.vk.openvk.preload.geckox.a.a.c p() {
        return this.b;
    }

    public final IStatisticMonitor q() {
        return this.c;
    }

    public final String r() {
        return this.j;
    }

    public final long s() {
        return this.f174p;
    }

    private b(a aVar) {
        Context context = aVar.d;
        this.a = context;
        if (context == null) {
            throw new IllegalArgumentException("context == null");
        }
        List<String> list = aVar.b;
        this.e = list;
        this.f = aVar.c;
        this.b = aVar.e;
        this.g = aVar.h;
        Long l2 = aVar.i;
        this.h = l2;
        if (TextUtils.isEmpty(aVar.j)) {
            this.i = com.bykv.vk.openvk.preload.geckox.utils.a.a(context);
        } else {
            this.i = aVar.j;
        }
        String str = aVar.k;
        this.j = str;
        this.f170l = aVar.f178n;
        this.f171m = aVar.f179o;
        this.f174p = aVar.f180p;
        if (aVar.f177m == null) {
            this.f172n = new File(context.getFilesDir(), "gecko_offline_res_x");
        } else {
            this.f172n = aVar.f177m;
        }
        String str2 = aVar.f176l;
        this.k = str2;
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("host == null");
        }
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("access key empty");
        }
        if (l2 == null) {
            throw new IllegalArgumentException("appId == null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("deviceId key empty");
        }
        this.d = aVar.a;
        this.c = aVar.f;
        this.f173o = aVar.g;
    }

    public final void a(JSONObject jSONObject) {
        this.f175q = jSONObject;
    }

    public static void a(IThreadPoolCallback iThreadPoolCallback) {
        f168r = iThreadPoolCallback;
    }
}
