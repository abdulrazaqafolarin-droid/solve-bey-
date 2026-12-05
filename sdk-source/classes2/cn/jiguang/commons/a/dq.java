package cn.jiguang.commons.a;

import android.text.TextUtils;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class dq {
    private static final SecureRandom a = new SecureRandom();
    private static final Map<Integer, Integer> b;
    private static final Map<Integer, Integer> c;
    private static final Map<String, Long> d;

    static {
        HashMap map = new HashMap();
        b = map;
        HashMap map2 = new HashMap();
        c = map2;
        d = new ConcurrentHashMap();
        map.put(0, 600000);
        map.put(1, 480000);
        map.put(2, 360000);
        map.put(3, 240000);
        map.put(4, 180000);
        map.put(5, 60000);
        map.put(6, 30000);
        map.put(7, 10000);
        Integer numValueOf = Integer.valueOf(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
        map.put(8, numValueOf);
        map2.put(0, 300000);
        map2.put(1, 240000);
        map2.put(2, 180000);
        map2.put(3, 120000);
        map2.put(4, 60000);
        map2.put(5, 30000);
        map2.put(6, 20000);
        map2.put(7, 10000);
        map2.put(8, numValueOf);
    }

    private static int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return ib.a().b(str + "_blc", 0);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static void a(String str) {
        a(str, 0);
    }

    private static void a(String str, int i2) {
        if (TextUtils.isEmpty(str) || i2 < 0) {
            return;
        }
        try {
            ib.a().a(str + "_blc", i2);
        } catch (Throwable unused) {
        }
    }

    public static boolean a(String str, long j2, long j3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j2 <= 0) {
            di.a(str, "lt<=0 no need check");
            return true;
        }
        long jAbs = Math.abs(jCurrentTimeMillis - j2);
        if (jAbs >= j3) {
            return true;
        }
        di.a(str, "skip elapsed:" + (jAbs / 1000) + "s, limit:" + (j3 / 1000) + CmcdData.Factory.STREAMING_FORMAT_SS);
        return false;
    }

    public static boolean a(String str, long j2, long j3, Runnable runnable) {
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j2 <= 0) {
            str2 = "lt<=0 no need delay";
        } else {
            long jAbs = Math.abs(jCurrentTimeMillis - j2);
            if (jAbs >= 2 * j3) {
                hg.a();
                if (hg.a(str)) {
                    Long l = d.get(str);
                    di.a(str, "in delaying, after:" + ((l == null ? -1L : Math.max(0L, l.longValue() - jCurrentTimeMillis)) / 1000) + "s, to real execute");
                    return true;
                }
                int iB = b(str);
                if (iB > 8) {
                    iB = 8;
                }
                Integer numValueOf = (TextUtils.equals(str, "ServerConfigManager") ? c : b).get(Integer.valueOf(iB));
                if (numValueOf == null || numValueOf.intValue() <= 0) {
                    numValueOf = Integer.valueOf(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
                }
                long jNextInt = numValueOf.intValue() > 1 ? a.nextInt(numValueOf.intValue()) : 0L;
                d.put(str, Long.valueOf(jCurrentTimeMillis + jNextInt));
                hg.a();
                hg.a(str, new dr(str, runnable), jNextInt);
                di.a(str, "need delay,  delayTime:" + (jNextInt / 1000) + "s, currentRetryCount:" + iB);
                a(str, iB < 8 ? iB + 1 : 8);
                return true;
            }
            str2 = "not reach 2x, elapsed:" + (jAbs / 1000) + "s, limit:" + (j3 / 1000) + CmcdData.Factory.STREAMING_FORMAT_SS;
        }
        di.a(str, str2);
        a(str, 0);
        return false;
    }
}
