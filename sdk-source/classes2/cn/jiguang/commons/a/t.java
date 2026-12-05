package cn.jiguang.commons.a;

import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class t {
    private final Map<String, Boolean> a;
    private final Map<String, Long> b;
    private final Map<String, Integer> c;
    private final List<String> d;
    private final List<String> e;
    private final List<Long> f;

    public t() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.a = concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        this.b = concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
        this.c = concurrentHashMap3;
        this.d = new CopyOnWriteArrayList();
        this.e = new CopyOnWriteArrayList();
        this.f = new CopyOnWriteArrayList();
        Boolean bool = Boolean.FALSE;
        concurrentHashMap.put("gps_enabled", bool);
        concurrentHashMap.put("wifi_enabled", bool);
        concurrentHashMap.put("cell_enabled", bool);
        concurrentHashMap2.put("gps_interval", 800000L);
        concurrentHashMap2.put("wifi_interval", 800000L);
        concurrentHashMap2.put("cell_interval", 800000L);
        concurrentHashMap2.put("report_interval", Long.valueOf(JConstants.HOUR));
        concurrentHashMap2.put("gps_update_interval", 240000L);
        concurrentHashMap3.put("wifi_count", 20);
        concurrentHashMap3.put("wifi_min_level", -90);
        concurrentHashMap3.put("new_wifi_percent", 30);
        concurrentHashMap3.put("gps_update_distance", 800);
    }

    public final void a(String str) {
        this.d.clear();
        if (str == null || str.isEmpty()) {
            return;
        }
        for (String str2 : str.split(",")) {
            if (!TextUtils.isEmpty(str2)) {
                this.d.add(str2);
            }
        }
    }

    public final void b(String str) {
        this.e.clear();
        if (str == null || str.isEmpty()) {
            return;
        }
        for (String str2 : str.split(",")) {
            if (!TextUtils.isEmpty(str2)) {
                this.e.add(str2);
            }
        }
    }

    public final String toString() {
        return "LocationConfig{featureFlags=" + this.a + ", intervals=" + this.b + ", thresholds=" + this.c + ", packageBlacklist=" + this.d + ", serviceBlacklist=" + this.e + '}';
    }

    public final void a(String str, int i2) {
        this.c.put(str, Integer.valueOf(i2));
    }

    public final void a(String str, long j2) {
        if (j2 > 0) {
            this.b.put(str, Long.valueOf(j2));
        }
    }

    public final void a(String str, boolean z) {
        this.a.put(str, Boolean.valueOf(z));
    }
}
