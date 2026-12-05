package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@GwtCompatible(emulated = true)
@ElementTypesAreNonnullByDefault
final class Platform {
    public static <T> T[] a(Object[] objArr, int i, int i2, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i, i2, tArr.getClass());
    }

    public static <E extends Enum<E>> Class<E> b(E e) {
        return e.getDeclaringClass();
    }

    public static <T> T[] c(T[] tArr, int i) {
        if (tArr.length != 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 0);
        }
        return (T[]) Arrays.copyOf(tArr, i);
    }

    public static <K, V> Map<K, V> d(int i) {
        return CompactHashMap.A(i);
    }

    public static <E> Set<E> e(int i) {
        return CompactHashSet.k(i);
    }

    public static <K, V> Map<K, V> f(int i) {
        return CompactLinkedHashMap.e0(i);
    }

    public static <E> Set<E> g(int i) {
        return CompactLinkedHashSet.R(i);
    }

    public static <E> Set<E> h() {
        return CompactHashSet.i();
    }

    public static <K, V> Map<K, V> i() {
        return CompactHashMap.v();
    }

    @J2ktIncompatible
    public static MapMaker j(MapMaker mapMaker) {
        return mapMaker.weakKeys();
    }
}
