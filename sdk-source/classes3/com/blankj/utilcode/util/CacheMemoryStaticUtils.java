package com.blankj.utilcode.util;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class CacheMemoryStaticUtils {
    public static CacheMemoryUtils a;

    public static CacheMemoryUtils a() {
        CacheMemoryUtils cacheMemoryUtils = a;
        return cacheMemoryUtils != null ? cacheMemoryUtils : CacheMemoryUtils.getInstance();
    }

    public static void clear() {
        clear(a());
    }

    public static <T> T get(@NonNull String str) {
        return (T) get(str, a());
    }

    public static int getCacheCount() {
        return getCacheCount(a());
    }

    public static void put(@NonNull String str, Object obj) {
        put(str, obj, a());
    }

    public static Object remove(@NonNull String str) {
        return remove(str, a());
    }

    public static void setDefaultCacheMemoryUtils(CacheMemoryUtils cacheMemoryUtils) {
        a = cacheMemoryUtils;
    }

    public static void clear(@NonNull CacheMemoryUtils cacheMemoryUtils) {
        cacheMemoryUtils.clear();
    }

    public static <T> T get(@NonNull String str, T t2) {
        return (T) get(str, t2, a());
    }

    public static int getCacheCount(@NonNull CacheMemoryUtils cacheMemoryUtils) {
        return cacheMemoryUtils.getCacheCount();
    }

    public static void put(@NonNull String str, Object obj, int i) {
        put(str, obj, i, a());
    }

    public static Object remove(@NonNull String str, @NonNull CacheMemoryUtils cacheMemoryUtils) {
        return cacheMemoryUtils.remove(str);
    }

    public static <T> T get(@NonNull String str, @NonNull CacheMemoryUtils cacheMemoryUtils) {
        return (T) cacheMemoryUtils.get(str);
    }

    public static void put(@NonNull String str, Object obj, @NonNull CacheMemoryUtils cacheMemoryUtils) {
        cacheMemoryUtils.put(str, obj);
    }

    public static <T> T get(@NonNull String str, T t2, @NonNull CacheMemoryUtils cacheMemoryUtils) {
        return (T) cacheMemoryUtils.get(str, t2);
    }

    public static void put(@NonNull String str, Object obj, int i, @NonNull CacheMemoryUtils cacheMemoryUtils) {
        cacheMemoryUtils.put(str, obj, i);
    }
}
