package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@ElementTypesAreNonnullByDefault
final class MapRetrievalCache<K, V> extends MapIteratorCache<K, V> {

    @CheckForNull
    public volatile transient CacheEntry<K, V> c;

    @CheckForNull
    public volatile transient CacheEntry<K, V> d;

    public static final class CacheEntry<K, V> {
        public final K a;
        public final V b;

        public CacheEntry(K k, V v) {
            this.a = k;
            this.b = v;
        }
    }

    public MapRetrievalCache(Map<K, V> map) {
        super(map);
    }

    @Override // com.google.common.graph.MapIteratorCache
    public void c() {
        super.c();
        this.c = null;
        this.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.MapIteratorCache
    @CheckForNull
    public V e(Object obj) {
        Preconditions.checkNotNull(obj);
        V vF = f(obj);
        if (vF != null) {
            return vF;
        }
        V vG = g(obj);
        if (vG != null) {
            l(obj, vG);
        }
        return vG;
    }

    @Override // com.google.common.graph.MapIteratorCache
    @CheckForNull
    public V f(@CheckForNull Object obj) {
        V v = (V) super.f(obj);
        if (v != null) {
            return v;
        }
        CacheEntry<K, V> cacheEntry = this.c;
        if (cacheEntry != null && cacheEntry.a == obj) {
            return cacheEntry.b;
        }
        CacheEntry<K, V> cacheEntry2 = this.d;
        if (cacheEntry2 == null || cacheEntry2.a != obj) {
            return null;
        }
        k(cacheEntry2);
        return cacheEntry2.b;
    }

    public final void k(CacheEntry<K, V> cacheEntry) {
        this.d = this.c;
        this.c = cacheEntry;
    }

    public final void l(K k, V v) {
        k(new CacheEntry<>(k, v));
    }
}
