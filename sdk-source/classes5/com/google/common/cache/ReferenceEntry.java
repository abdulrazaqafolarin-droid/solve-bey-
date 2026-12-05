package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
interface ReferenceEntry<K, V> {
    @CheckForNull
    LocalCache.ValueReference<K, V> d();

    @CheckForNull
    ReferenceEntry<K, V> g();

    @CheckForNull
    K getKey();

    int h();

    void i(ReferenceEntry<K, V> referenceEntry);

    ReferenceEntry<K, V> j();

    void k(LocalCache.ValueReference<K, V> valueReference);

    long l();

    void m(long j);

    void n(long j);

    ReferenceEntry<K, V> o();

    ReferenceEntry<K, V> p();

    ReferenceEntry<K, V> q();

    long r();

    void s(ReferenceEntry<K, V> referenceEntry);

    void t(ReferenceEntry<K, V> referenceEntry);

    void v(ReferenceEntry<K, V> referenceEntry);
}
