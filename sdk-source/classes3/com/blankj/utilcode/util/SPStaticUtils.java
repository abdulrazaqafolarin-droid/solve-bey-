package com.blankj.utilcode.util;

import androidx.annotation.NonNull;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class SPStaticUtils {
    public static SPUtils a;

    public static SPUtils a() {
        SPUtils sPUtils = a;
        return sPUtils != null ? sPUtils : SPUtils.getInstance();
    }

    public static void clear() {
        clear(a());
    }

    public static boolean contains(@NonNull String str) {
        return contains(str, a());
    }

    public static Map<String, ?> getAll() {
        return getAll(a());
    }

    public static boolean getBoolean(@NonNull String str) {
        return getBoolean(str, a());
    }

    public static float getFloat(@NonNull String str) {
        return getFloat(str, a());
    }

    public static int getInt(@NonNull String str) {
        return getInt(str, a());
    }

    public static long getLong(@NonNull String str) {
        return getLong(str, a());
    }

    public static String getString(@NonNull String str) {
        return getString(str, a());
    }

    public static Set<String> getStringSet(@NonNull String str) {
        return getStringSet(str, a());
    }

    public static void put(@NonNull String str, String str2) {
        put(str, str2, a());
    }

    public static void remove(@NonNull String str) {
        remove(str, a());
    }

    public static void setDefaultSPUtils(SPUtils sPUtils) {
        a = sPUtils;
    }

    public static void clear(boolean z2) {
        clear(z2, a());
    }

    public static boolean contains(@NonNull String str, @NonNull SPUtils sPUtils) {
        return sPUtils.contains(str);
    }

    public static Map<String, ?> getAll(@NonNull SPUtils sPUtils) {
        return sPUtils.getAll();
    }

    public static boolean getBoolean(@NonNull String str, boolean z2) {
        return getBoolean(str, z2, a());
    }

    public static float getFloat(@NonNull String str, float f) {
        return getFloat(str, f, a());
    }

    public static int getInt(@NonNull String str, int i) {
        return getInt(str, i, a());
    }

    public static long getLong(@NonNull String str, long j) {
        return getLong(str, j, a());
    }

    public static String getString(@NonNull String str, String str2) {
        return getString(str, str2, a());
    }

    public static Set<String> getStringSet(@NonNull String str, Set<String> set) {
        return getStringSet(str, set, a());
    }

    public static void put(@NonNull String str, String str2, boolean z2) {
        put(str, str2, z2, a());
    }

    public static void remove(@NonNull String str, boolean z2) {
        remove(str, z2, a());
    }

    public static void clear(@NonNull SPUtils sPUtils) {
        sPUtils.clear();
    }

    public static boolean getBoolean(@NonNull String str, @NonNull SPUtils sPUtils) {
        return sPUtils.getBoolean(str);
    }

    public static float getFloat(@NonNull String str, @NonNull SPUtils sPUtils) {
        return sPUtils.getFloat(str);
    }

    public static int getInt(@NonNull String str, @NonNull SPUtils sPUtils) {
        return sPUtils.getInt(str);
    }

    public static long getLong(@NonNull String str, @NonNull SPUtils sPUtils) {
        return sPUtils.getLong(str);
    }

    public static String getString(@NonNull String str, @NonNull SPUtils sPUtils) {
        return sPUtils.getString(str);
    }

    public static Set<String> getStringSet(@NonNull String str, @NonNull SPUtils sPUtils) {
        return sPUtils.getStringSet(str);
    }

    public static void put(@NonNull String str, int i) {
        put(str, i, a());
    }

    public static void remove(@NonNull String str, @NonNull SPUtils sPUtils) {
        sPUtils.remove(str);
    }

    public static void clear(boolean z2, @NonNull SPUtils sPUtils) {
        sPUtils.clear(z2);
    }

    public static boolean getBoolean(@NonNull String str, boolean z2, @NonNull SPUtils sPUtils) {
        return sPUtils.getBoolean(str, z2);
    }

    public static float getFloat(@NonNull String str, float f, @NonNull SPUtils sPUtils) {
        return sPUtils.getFloat(str, f);
    }

    public static int getInt(@NonNull String str, int i, @NonNull SPUtils sPUtils) {
        return sPUtils.getInt(str, i);
    }

    public static long getLong(@NonNull String str, long j, @NonNull SPUtils sPUtils) {
        return sPUtils.getLong(str, j);
    }

    public static String getString(@NonNull String str, String str2, @NonNull SPUtils sPUtils) {
        return sPUtils.getString(str, str2);
    }

    public static Set<String> getStringSet(@NonNull String str, Set<String> set, @NonNull SPUtils sPUtils) {
        return sPUtils.getStringSet(str, set);
    }

    public static void put(@NonNull String str, int i, boolean z2) {
        put(str, i, z2, a());
    }

    public static void remove(@NonNull String str, boolean z2, @NonNull SPUtils sPUtils) {
        sPUtils.remove(str, z2);
    }

    public static void put(@NonNull String str, long j) {
        put(str, j, a());
    }

    public static void put(@NonNull String str, long j, boolean z2) {
        put(str, j, z2, a());
    }

    public static void put(@NonNull String str, float f) {
        put(str, f, a());
    }

    public static void put(@NonNull String str, float f, boolean z2) {
        put(str, f, z2, a());
    }

    public static void put(@NonNull String str, boolean z2) {
        put(str, z2, a());
    }

    public static void put(@NonNull String str, boolean z2, boolean z3) {
        put(str, z2, z3, a());
    }

    public static void put(@NonNull String str, Set<String> set) {
        put(str, set, a());
    }

    public static void put(@NonNull String str, Set<String> set, boolean z2) {
        put(str, set, z2, a());
    }

    public static void put(@NonNull String str, String str2, @NonNull SPUtils sPUtils) {
        sPUtils.put(str, str2);
    }

    public static void put(@NonNull String str, String str2, boolean z2, @NonNull SPUtils sPUtils) {
        sPUtils.put(str, str2, z2);
    }

    public static void put(@NonNull String str, int i, @NonNull SPUtils sPUtils) {
        sPUtils.put(str, i);
    }

    public static void put(@NonNull String str, int i, boolean z2, @NonNull SPUtils sPUtils) {
        sPUtils.put(str, i, z2);
    }

    public static void put(@NonNull String str, long j, @NonNull SPUtils sPUtils) {
        sPUtils.put(str, j);
    }

    public static void put(@NonNull String str, long j, boolean z2, @NonNull SPUtils sPUtils) {
        sPUtils.put(str, j, z2);
    }

    public static void put(@NonNull String str, float f, @NonNull SPUtils sPUtils) {
        sPUtils.put(str, f);
    }

    public static void put(@NonNull String str, float f, boolean z2, @NonNull SPUtils sPUtils) {
        sPUtils.put(str, f, z2);
    }

    public static void put(@NonNull String str, boolean z2, @NonNull SPUtils sPUtils) {
        sPUtils.put(str, z2);
    }

    public static void put(@NonNull String str, boolean z2, boolean z3, @NonNull SPUtils sPUtils) {
        sPUtils.put(str, z2, z3);
    }

    public static void put(@NonNull String str, Set<String> set, @NonNull SPUtils sPUtils) {
        sPUtils.put(str, set);
    }

    public static void put(@NonNull String str, Set<String> set, boolean z2, @NonNull SPUtils sPUtils) {
        sPUtils.put(str, set, z2);
    }
}
