package cn.jiguang.commons.a;

import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class hs {
    public static <K, V> int a(ConcurrentHashMap<K, V> concurrentHashMap, int i2, double d) {
        if (concurrentHashMap.size() <= 1000) {
            return 0;
        }
        try {
            int size = (int) (((double) concurrentHashMap.size()) * 0.5d);
            Iterator<K> it = concurrentHashMap.keySet().iterator();
            int i3 = 0;
            while (it.hasNext() && i3 < size) {
                if (concurrentHashMap.remove(it.next()) != null) {
                    i3++;
                }
            }
            di.a("MapCompatUtils", "cleanup " + i3 + "/" + concurrentHashMap.size());
            return i3;
        } catch (Throwable th) {
            di.d("MapCompatUtils", "cleanup err:" + th.getMessage());
            return 0;
        }
    }

    public static <K, V> V a(ConcurrentHashMap<K, V> concurrentHashMap, K k2, Callable<V> callable) {
        V v = concurrentHashMap.get(k2);
        if (v != null) {
            return v;
        }
        synchronized (concurrentHashMap) {
            V v2 = concurrentHashMap.get(k2);
            if (v2 != null) {
                return v2;
            }
            try {
                V vCall = callable.call();
                if (vCall != null) {
                    concurrentHashMap.put(k2, vCall);
                }
                return vCall;
            } catch (Throwable unused) {
                return null;
            }
        }
    }
}
