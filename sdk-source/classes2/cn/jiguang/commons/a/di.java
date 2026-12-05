package cn.jiguang.commons.a;

import android.content.Context;
import android.os.Bundle;
import androidx.media3.extractor.ogg.OggPageHeader;
import cn.jiguang.api.JCoreManager;
import com.applovin.shadow.okhttp3.internal.http2.Settings;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class di {
    private static volatile Class<?> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile Method f111g;
    private static final AtomicLong a = new AtomicLong(0);
    private static final ConcurrentHashMap<Long, Long> b = new ConcurrentHashMap<>();
    private static volatile boolean c = false;
    private static final ThreadLocal<Object[]> d = new dj();
    private static String e = "[key-step]";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f112h = new Object();

    private static Object a(Context context, String str, int i2, String str2, Bundle bundle, Object... objArr) {
        try {
            if (f == null) {
                synchronized (f112h) {
                    try {
                        if (f == null) {
                            int i3 = JCoreManager.a;
                            f = JCoreManager.class;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (f111g == null) {
                f111g = f.getDeclaredMethod("onEvent", Context.class, String.class, Integer.TYPE, String.class, Bundle.class, Object[].class);
            }
            if (f111g == null) {
                return null;
            }
            Object[] objArr2 = d.get();
            objArr2[0] = null;
            objArr2[1] = str;
            objArr2[2] = 18;
            objArr2[3] = str2;
            objArr2[4] = null;
            objArr2[5] = objArr;
            return f111g.invoke(null, objArr2);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void b(String str, String str2) {
        a(3, false, str, e + str2, null);
    }

    public static void c(String str, String str2) {
        a(4, true, str, str2, null);
    }

    public static void d(String str, String str2) {
        a(5, true, str, str2, null);
    }

    public static void e(String str, String str2) {
        a(6, true, str, str2, null);
    }

    public static void a() {
        a.incrementAndGet();
        b.clear();
    }

    public static void b(String str, String str2, Throwable th) {
        a(6, true, str, str2, th);
    }

    private static void a(int i2, boolean z, String str, String str2, Throwable th) {
        String message;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str == null ? "" : str;
        int iHashCode = str3.hashCode();
        int iHashCode2 = str2.hashCode();
        int iHashCode3 = 0;
        if (th != null && (message = th.getMessage()) != null) {
            iHashCode3 = message.hashCode();
        }
        Long lValueOf = Long.valueOf(((long) (((iHashCode >>> 16) | (iHashCode2 >>> 24)) | (iHashCode3 >>> 16))) ^ ((((((long) (iHashCode & Settings.DEFAULT_INITIAL_WINDOW_SIZE)) << 48) | (((long) (i2 & OggPageHeader.MAX_SEGMENT_COUNT)) << 40)) | (((long) (16777215 & iHashCode2)) << 16)) | ((long) (65535 & iHashCode3))));
        if (!c) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ConcurrentHashMap<Long, Long> concurrentHashMap = b;
            Long l = concurrentHashMap.get(lValueOf);
            if (l == null) {
                l = null;
            }
            Long l2 = l;
            if (l2 != null && jCurrentTimeMillis - l2.longValue() <= 285000) {
                return;
            }
            if (concurrentHashMap.size() >= 1000) {
                hs.a(concurrentHashMap, 1000, 0.5d);
            }
            concurrentHashMap.put(lValueOf, Long.valueOf(jCurrentTimeMillis));
        }
        if (th != null) {
            str2 = str2 + ":" + th;
        }
        a(null, "JCommon", 18, str3, null, Integer.valueOf(i2), Boolean.valueOf(z), str2, th);
    }

    public static void a(String str, String str2) {
        a(3, true, str, str2, null);
    }

    public static void a(String str, String str2, Throwable th) {
        a(5, true, str, str2, th);
    }
}
