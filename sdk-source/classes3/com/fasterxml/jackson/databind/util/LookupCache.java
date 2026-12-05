package com.fasterxml.jackson.databind.util;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public interface LookupCache<K, V> {
    void clear();

    V get(Object obj);

    V put(K k, V v2);

    V putIfAbsent(K k, V v2);

    int size();
}
