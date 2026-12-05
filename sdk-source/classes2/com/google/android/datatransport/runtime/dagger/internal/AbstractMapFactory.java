package com.google.android.datatransport.runtime.dagger.internal;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
abstract class AbstractMapFactory<K, V, V2> implements Factory<Map<K, V2>> {
    public final Map<K, Provider<V>> a;

    public static abstract class Builder<K, V, V2> {
        public final LinkedHashMap<K, Provider<V>> a;

        public Builder(int i2) {
            this.a = DaggerCollections.newLinkedHashMapWithExpectedSize(i2);
        }

        public Builder<K, V, V2> put(K k2, Provider<V> provider) {
            this.a.put((K) Preconditions.checkNotNull(k2, "key"), (Provider<V>) Preconditions.checkNotNull(provider, "provider"));
            return this;
        }

        public Builder<K, V, V2> putAll(Provider<Map<K, V2>> provider) {
            if (provider instanceof DelegateFactory) {
                return putAll(((DelegateFactory) provider).a());
            }
            this.a.putAll(((AbstractMapFactory) provider).a);
            return this;
        }
    }

    public AbstractMapFactory(Map<K, Provider<V>> map) {
        this.a = Collections.unmodifiableMap(map);
    }

    public final Map<K, Provider<V>> b() {
        return this.a;
    }
}
