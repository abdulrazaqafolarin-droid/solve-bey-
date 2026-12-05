package com.google.android.datatransport.runtime.dagger.internal;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class MapBuilder<K, V> {
    public final Map<K, V> a;

    public MapBuilder(int i2) {
        this.a = DaggerCollections.newLinkedHashMapWithExpectedSize(i2);
    }

    public static <K, V> MapBuilder<K, V> newMapBuilder(int i2) {
        return new MapBuilder<>(i2);
    }

    public Map<K, V> build() {
        return this.a.size() != 0 ? Collections.unmodifiableMap(this.a) : Collections.emptyMap();
    }

    public MapBuilder<K, V> put(K k2, V v) {
        this.a.put(k2, v);
        return this;
    }

    public MapBuilder<K, V> putAll(Map<K, V> map) {
        this.a.putAll(map);
        return this;
    }
}
