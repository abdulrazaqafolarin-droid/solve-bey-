package com.blankj.utilcode.util;

import androidx.annotation.NonNull;
import androidx.collection.LruCache;
import com.blankj.utilcode.constant.CacheConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class CacheMemoryUtils implements CacheConstants {
    public static final Map<String, CacheMemoryUtils> c = new HashMap();
    public final String a;
    public final LruCache<String, CacheValue> b;

    public static final class CacheValue {
        public long a;
        public Object b;

        public CacheValue(long j, Object obj) {
            this.a = j;
            this.b = obj;
        }
    }

    public CacheMemoryUtils(String str, LruCache<String, CacheValue> lruCache) {
        this.a = str;
        this.b = lruCache;
    }

    public static CacheMemoryUtils getInstance() {
        return getInstance(256);
    }

    public void clear() {
        this.b.evictAll();
    }

    public <T> T get(@NonNull String str) {
        return (T) get(str, null);
    }

    public int getCacheCount() {
        return this.b.size();
    }

    public void put(@NonNull String str, Object obj) {
        put(str, obj, -1);
    }

    public Object remove(@NonNull String str) {
        CacheValue cacheValue = (CacheValue) this.b.remove(str);
        if (cacheValue == null) {
            return null;
        }
        return cacheValue.b;
    }

    public String toString() {
        return this.a + "@" + Integer.toHexString(hashCode());
    }

    public static CacheMemoryUtils getInstance(int i) {
        return getInstance(String.valueOf(i), i);
    }

    public <T> T get(@NonNull String str, T t2) {
        CacheValue cacheValue = (CacheValue) this.b.get(str);
        if (cacheValue == null) {
            return t2;
        }
        long j = cacheValue.a;
        if (j == -1 || j >= System.currentTimeMillis()) {
            return (T) cacheValue.b;
        }
        this.b.remove(str);
        return t2;
    }

    public void put(@NonNull String str, Object obj, int i) {
        if (obj == null) {
            return;
        }
        this.b.put(str, new CacheValue(i < 0 ? -1L : System.currentTimeMillis() + ((long) (i * 1000)), obj));
    }

    public static CacheMemoryUtils getInstance(String str, int i) {
        Map<String, CacheMemoryUtils> map = c;
        CacheMemoryUtils cacheMemoryUtils = map.get(str);
        if (cacheMemoryUtils == null) {
            synchronized (CacheMemoryUtils.class) {
                try {
                    cacheMemoryUtils = map.get(str);
                    if (cacheMemoryUtils == null) {
                        cacheMemoryUtils = new CacheMemoryUtils(str, new LruCache(i));
                        map.put(str, cacheMemoryUtils);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return cacheMemoryUtils;
    }
}
