package com.blankj.utilcode.util;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class DebouncingUtils {
    public static final Map<String, Long> a = new ConcurrentHashMap(64);

    public DebouncingUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void a(long j) {
        Map<String, Long> map = a;
        if (map.size() < 64) {
            return;
        }
        Iterator<Map.Entry<String, Long>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (j >= it.next().getValue().longValue()) {
                it.remove();
            }
        }
    }

    public static boolean isValid(@NonNull View view) {
        return isValid(view, 1000L);
    }

    public static boolean isValid(@NonNull View view, long j) {
        return isValid(String.valueOf(view.hashCode()), j);
    }

    public static boolean isValid(@NonNull String str, long j) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("The key is null.");
        }
        if (j >= 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            a(jElapsedRealtime);
            Map<String, Long> map = a;
            Long l2 = map.get(str);
            if (l2 != null && jElapsedRealtime < l2.longValue()) {
                return false;
            }
            map.put(str, Long.valueOf(jElapsedRealtime + j));
            return true;
        }
        throw new IllegalArgumentException("The duration is less than 0.");
    }
}
