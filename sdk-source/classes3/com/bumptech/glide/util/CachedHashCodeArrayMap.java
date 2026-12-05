package com.bumptech.glide.util;

import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class CachedHashCodeArrayMap<K, V> extends ArrayMap<K, V> {
    public int a;

    public void clear() {
        this.a = 0;
        super/*androidx.collection.SimpleArrayMap*/.clear();
    }

    public int hashCode() {
        if (this.a == 0) {
            this.a = super/*androidx.collection.SimpleArrayMap*/.hashCode();
        }
        return this.a;
    }

    public V put(K k, V v2) {
        this.a = 0;
        return (V) super/*androidx.collection.SimpleArrayMap*/.put(k, v2);
    }

    public void putAll(SimpleArrayMap<? extends K, ? extends V> simpleArrayMap) {
        this.a = 0;
        super/*androidx.collection.SimpleArrayMap*/.putAll(simpleArrayMap);
    }

    public V removeAt(int i) {
        this.a = 0;
        return (V) super/*androidx.collection.SimpleArrayMap*/.removeAt(i);
    }

    public V setValueAt(int i, V v2) {
        this.a = 0;
        return (V) super/*androidx.collection.SimpleArrayMap*/.setValueAt(i, v2);
    }
}
