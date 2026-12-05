package com.google.android.datatransport.runtime.dagger.internal;

import androidx.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class DaggerCollections {
    public static int a(int i2) {
        if (i2 < 3) {
            return i2 + 1;
        }
        return i2 < 1073741824 ? (int) ((i2 / 0.75f) + 1.0f) : Preference.DEFAULT_ORDER;
    }

    public static <T> HashSet<T> b(int i2) {
        return new HashSet<>(a(i2));
    }

    public static boolean hasDuplicates(List<?> list) {
        if (list.size() < 2) {
            return false;
        }
        return list.size() != new HashSet(list).size();
    }

    public static <K, V> LinkedHashMap<K, V> newLinkedHashMapWithExpectedSize(int i2) {
        return new LinkedHashMap<>(a(i2));
    }

    public static <T> List<T> presizedList(int i2) {
        return i2 == 0 ? Collections.emptyList() : new ArrayList(i2);
    }
}
