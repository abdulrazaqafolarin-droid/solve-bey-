package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements BiMap<K, V>, Serializable {
    public transient K[] a;
    public transient V[] b;
    public transient int c;
    public transient int d;
    public transient int[] e;
    public transient int[] f;
    public transient int[] g;
    public transient int[] h;
    public transient int i;
    public transient int j;
    public transient int[] k;
    public transient int[] l;

    @LazyInit
    public transient Set<K> m;

    @LazyInit
    public transient Set<V> n;

    @LazyInit
    public transient Set<Map.Entry<K, V>> o;

    @RetainedWith
    @CheckForNull
    @LazyInit
    public transient BiMap<V, K> p;

    public final class EntryForKey extends AbstractMapEntry<K, V> {

        @ParametricNullness
        public final K a;
        public int b;

        public EntryForKey(int i) {
            this.a = (K) NullnessCasts.a(HashBiMap.this.a[i]);
            this.b = i;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        @ParametricNullness
        public K getKey() {
            return this.a;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        @ParametricNullness
        public V getValue() {
            h();
            int i = this.b;
            return i == -1 ? (V) NullnessCasts.b() : (V) NullnessCasts.a(HashBiMap.this.b[i]);
        }

        public void h() {
            int i = this.b;
            if (i != -1) {
                HashBiMap hashBiMap = HashBiMap.this;
                if (i <= hashBiMap.c && Objects.equal(hashBiMap.a[i], this.a)) {
                    return;
                }
            }
            this.b = HashBiMap.this.p(this.a);
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        @ParametricNullness
        public V setValue(@ParametricNullness V v) {
            h();
            int i = this.b;
            if (i == -1) {
                HashBiMap.this.put(this.a, v);
                return (V) NullnessCasts.b();
            }
            V v2 = (V) NullnessCasts.a(HashBiMap.this.b[i]);
            if (Objects.equal(v2, v)) {
                return v;
            }
            HashBiMap.this.H(this.b, v, false);
            return v2;
        }
    }

    public static final class EntryForValue<K, V> extends AbstractMapEntry<V, K> {
        public final HashBiMap<K, V> a;

        @ParametricNullness
        public final V b;
        public int c;

        public EntryForValue(HashBiMap<K, V> hashBiMap, int i) {
            this.a = hashBiMap;
            this.b = (V) NullnessCasts.a(hashBiMap.b[i]);
            this.c = i;
        }

        private void h() {
            int i = this.c;
            if (i != -1) {
                HashBiMap<K, V> hashBiMap = this.a;
                if (i <= hashBiMap.c && Objects.equal(this.b, hashBiMap.b[i])) {
                    return;
                }
            }
            this.c = this.a.r(this.b);
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        @ParametricNullness
        public V getKey() {
            return this.b;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        @ParametricNullness
        public K getValue() {
            h();
            int i = this.c;
            return i == -1 ? (K) NullnessCasts.b() : (K) NullnessCasts.a(this.a.a[i]);
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        @ParametricNullness
        public K setValue(@ParametricNullness K k) {
            h();
            int i = this.c;
            if (i == -1) {
                this.a.A(this.b, k, false);
                return (K) NullnessCasts.b();
            }
            K k2 = (K) NullnessCasts.a(this.a.a[i]);
            if (Objects.equal(k2, k)) {
                return k;
            }
            this.a.G(this.c, k, false);
            return k2;
        }
    }

    public final class EntrySet extends View<K, V, Map.Entry<K, V>> {
        public EntrySet() {
            super(HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.View
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(int i) {
            return new EntryForKey(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iP = HashBiMap.this.p(key);
            return iP != -1 && Objects.equal(value, HashBiMap.this.b[iP]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @CanIgnoreReturnValue
        public boolean remove(@CheckForNull Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iD = Hashing.d(key);
            int iQ = HashBiMap.this.q(key, iD);
            if (iQ == -1 || !Objects.equal(value, HashBiMap.this.b[iQ])) {
                return false;
            }
            HashBiMap.this.D(iQ, iD);
            return true;
        }
    }

    public static class Inverse<K, V> extends AbstractMap<V, K> implements BiMap<V, K>, Serializable {
        public transient Set<Map.Entry<V, K>> a;
        private final HashBiMap<K, V> forward;

        public Inverse(HashBiMap<K, V> hashBiMap) {
            this.forward = hashBiMap;
        }

        @GwtIncompatible("serialization")
        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.forward.p = this;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.forward.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@CheckForNull Object obj) {
            return this.forward.containsValue(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(@CheckForNull Object obj) {
            return this.forward.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<V, K>> entrySet() {
            Set<Map.Entry<V, K>> set = this.a;
            if (set != null) {
                return set;
            }
            InverseEntrySet inverseEntrySet = new InverseEntrySet(this.forward);
            this.a = inverseEntrySet;
            return inverseEntrySet;
        }

        @Override // com.google.common.collect.BiMap
        @CanIgnoreReturnValue
        @CheckForNull
        public K forcePut(@ParametricNullness V v, @ParametricNullness K k) {
            return this.forward.A(v, k, true);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public K get(@CheckForNull Object obj) {
            return this.forward.t(obj);
        }

        @Override // com.google.common.collect.BiMap
        public BiMap<K, V> inverse() {
            return this.forward;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<V> keySet() {
            return this.forward.values();
        }

        @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
        @CanIgnoreReturnValue
        @CheckForNull
        public K put(@ParametricNullness V v, @ParametricNullness K k) {
            return this.forward.A(v, k, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CanIgnoreReturnValue
        @CheckForNull
        public K remove(@CheckForNull Object obj) {
            return this.forward.F(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.forward.c;
        }

        @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
        public Set<K> values() {
            return this.forward.keySet();
        }
    }

    public static class InverseEntrySet<K, V> extends View<K, V, Map.Entry<V, K>> {
        public InverseEntrySet(HashBiMap<K, V> hashBiMap) {
            super(hashBiMap);
        }

        @Override // com.google.common.collect.HashBiMap.View
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<V, K> a(int i) {
            return new EntryForValue(this.a, i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iR = this.a.r(key);
            return iR != -1 && Objects.equal(this.a.a[iR], value);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iD = Hashing.d(key);
            int iS = this.a.s(key, iD);
            if (iS == -1 || !Objects.equal(this.a.a[iS], value)) {
                return false;
            }
            this.a.E(iS, iD);
            return true;
        }
    }

    public final class KeySet extends View<K, V, K> {
        public KeySet() {
            super(HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.View
        @ParametricNullness
        public K a(int i) {
            return (K) NullnessCasts.a(HashBiMap.this.a[i]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object obj) {
            return HashBiMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object obj) {
            int iD = Hashing.d(obj);
            int iQ = HashBiMap.this.q(obj, iD);
            if (iQ == -1) {
                return false;
            }
            HashBiMap.this.D(iQ, iD);
            return true;
        }
    }

    public final class ValueSet extends View<K, V, V> {
        public ValueSet() {
            super(HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.View
        @ParametricNullness
        public V a(int i) {
            return (V) NullnessCasts.a(HashBiMap.this.b[i]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object obj) {
            return HashBiMap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object obj) {
            int iD = Hashing.d(obj);
            int iS = HashBiMap.this.s(obj, iD);
            if (iS == -1) {
                return false;
            }
            HashBiMap.this.E(iS, iD);
            return true;
        }
    }

    public static abstract class View<K, V, T> extends AbstractSet<T> {
        public final HashBiMap<K, V> a;

        public View(HashBiMap<K, V> hashBiMap) {
            this.a = hashBiMap;
        }

        @ParametricNullness
        public abstract T a(int i);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<T> iterator() {
            return new Iterator<T>() { // from class: com.google.common.collect.HashBiMap.View.1
                public int a;
                public int b = -1;
                public int c;
                public int d;

                {
                    this.a = View.this.a.i;
                    HashBiMap<K, V> hashBiMap = View.this.a;
                    this.c = hashBiMap.d;
                    this.d = hashBiMap.c;
                }

                public final void a() {
                    if (View.this.a.d != this.c) {
                        throw new ConcurrentModificationException();
                    }
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    a();
                    return this.a != -2 && this.d > 0;
                }

                @Override // java.util.Iterator
                @ParametricNullness
                public T next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    T t = (T) View.this.a(this.a);
                    this.b = this.a;
                    this.a = View.this.a.l[this.a];
                    this.d--;
                    return t;
                }

                @Override // java.util.Iterator
                public void remove() {
                    a();
                    CollectPreconditions.e(this.b != -1);
                    View.this.a.B(this.b);
                    int i = this.a;
                    HashBiMap<K, V> hashBiMap = View.this.a;
                    if (i == hashBiMap.c) {
                        this.a = this.b;
                    }
                    this.b = -1;
                    this.c = hashBiMap.d;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.c;
        }
    }

    public HashBiMap(int i) {
        v(i);
    }

    public static <K, V> HashBiMap<K, V> create() {
        return create(16);
    }

    public static int[] h(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    public static int[] n(int[] iArr, int i) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, i);
        Arrays.fill(iArrCopyOf, length, i, -1);
        return iArrCopyOf;
    }

    @J2ktIncompatible
    @GwtIncompatible
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iH = Serialization.h(objectInputStream);
        v(16);
        Serialization.c(this, objectInputStream, iH);
    }

    @J2ktIncompatible
    @GwtIncompatible
    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        Serialization.i(this, objectOutputStream);
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public K A(@ParametricNullness V v, @ParametricNullness K k, boolean z) {
        int iD = Hashing.d(v);
        int iS = s(v, iD);
        if (iS != -1) {
            K k2 = this.a[iS];
            if (Objects.equal(k2, k)) {
                return k;
            }
            G(iS, k, z);
            return k2;
        }
        int i = this.j;
        int iD2 = Hashing.d(k);
        int iQ = q(k, iD2);
        if (!z) {
            Preconditions.checkArgument(iQ == -1, "Key already present: %s", k);
        } else if (iQ != -1) {
            i = this.k[iQ];
            D(iQ, iD2);
        }
        l(this.c + 1);
        K[] kArr = this.a;
        int i2 = this.c;
        kArr[i2] = k;
        this.b[i2] = v;
        w(i2, iD2);
        x(this.c, iD);
        int i3 = i == -2 ? this.i : this.l[i];
        I(i, this.c);
        I(this.c, i3);
        this.c++;
        this.d++;
        return null;
    }

    public void B(int i) {
        D(i, Hashing.d(this.a[i]));
    }

    public final void C(int i, int i2, int i3) {
        Preconditions.checkArgument(i != -1);
        i(i, i2);
        j(i, i3);
        I(this.k[i], this.l[i]);
        y(this.c - 1, i);
        K[] kArr = this.a;
        int i4 = this.c;
        kArr[i4 - 1] = null;
        this.b[i4 - 1] = null;
        this.c = i4 - 1;
        this.d++;
    }

    public void D(int i, int i2) {
        C(i, i2, Hashing.d(this.b[i]));
    }

    public void E(int i, int i2) {
        C(i, Hashing.d(this.a[i]), i2);
    }

    @CheckForNull
    public K F(@CheckForNull Object obj) {
        int iD = Hashing.d(obj);
        int iS = s(obj, iD);
        if (iS == -1) {
            return null;
        }
        K k = this.a[iS];
        E(iS, iD);
        return k;
    }

    public final void G(int i, @ParametricNullness K k, boolean z) {
        int i2;
        Preconditions.checkArgument(i != -1);
        int iD = Hashing.d(k);
        int iQ = q(k, iD);
        int i3 = this.j;
        if (iQ == -1) {
            i2 = -2;
        } else {
            if (!z) {
                throw new IllegalArgumentException("Key already present in map: " + k);
            }
            i3 = this.k[iQ];
            i2 = this.l[iQ];
            D(iQ, iD);
            if (i == this.c) {
                i = iQ;
            }
        }
        if (i3 == i) {
            i3 = this.k[i];
        } else if (i3 == this.c) {
            i3 = iQ;
        }
        if (i2 == i) {
            iQ = this.l[i];
        } else if (i2 != this.c) {
            iQ = i2;
        }
        I(this.k[i], this.l[i]);
        i(i, Hashing.d(this.a[i]));
        this.a[i] = k;
        w(i, Hashing.d(k));
        I(i3, i);
        I(i, iQ);
    }

    public final void H(int i, @ParametricNullness V v, boolean z) {
        Preconditions.checkArgument(i != -1);
        int iD = Hashing.d(v);
        int iS = s(v, iD);
        if (iS != -1) {
            if (!z) {
                throw new IllegalArgumentException("Value already present in map: " + v);
            }
            E(iS, iD);
            if (i == this.c) {
                i = iS;
            }
        }
        j(i, Hashing.d(this.b[i]));
        this.b[i] = v;
        x(i, iD);
    }

    public final void I(int i, int i2) {
        if (i == -2) {
            this.i = i2;
        } else {
            this.l[i] = i2;
        }
        if (i2 == -2) {
            this.j = i;
        } else {
            this.k[i2] = i;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.a, 0, this.c, (Object) null);
        Arrays.fill(this.b, 0, this.c, (Object) null);
        Arrays.fill(this.e, -1);
        Arrays.fill(this.f, -1);
        Arrays.fill(this.g, 0, this.c, -1);
        Arrays.fill(this.h, 0, this.c, -1);
        Arrays.fill(this.k, 0, this.c, -1);
        Arrays.fill(this.l, 0, this.c, -1);
        this.c = 0;
        this.i = -2;
        this.j = -2;
        this.d++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@CheckForNull Object obj) {
        return p(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@CheckForNull Object obj) {
        return r(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.o;
        if (set != null) {
            return set;
        }
        EntrySet entrySet = new EntrySet();
        this.o = entrySet;
        return entrySet;
    }

    @Override // com.google.common.collect.BiMap
    @CanIgnoreReturnValue
    @CheckForNull
    public V forcePut(@ParametricNullness K k, @ParametricNullness V v) {
        return z(k, v, true);
    }

    public final int g(int i) {
        return i & (this.e.length - 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public V get(@CheckForNull Object obj) {
        int iP = p(obj);
        if (iP == -1) {
            return null;
        }
        return this.b[iP];
    }

    public final void i(int i, int i2) {
        Preconditions.checkArgument(i != -1);
        int iG = g(i2);
        int[] iArr = this.e;
        int i3 = iArr[iG];
        if (i3 == i) {
            int[] iArr2 = this.g;
            iArr[iG] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = this.g[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with key " + this.a[i]);
            }
            if (i3 == i) {
                int[] iArr3 = this.g;
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i4 = this.g[i3];
        }
    }

    @Override // com.google.common.collect.BiMap
    public BiMap<V, K> inverse() {
        BiMap<V, K> biMap = this.p;
        if (biMap != null) {
            return biMap;
        }
        Inverse inverse = new Inverse(this);
        this.p = inverse;
        return inverse;
    }

    public final void j(int i, int i2) {
        Preconditions.checkArgument(i != -1);
        int iG = g(i2);
        int[] iArr = this.f;
        int i3 = iArr[iG];
        if (i3 == i) {
            int[] iArr2 = this.h;
            iArr[iG] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = this.h[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with value " + this.b[i]);
            }
            if (i3 == i) {
                int[] iArr3 = this.h;
                iArr3[i5] = iArr3[i];
                iArr3[i] = -1;
                return;
            }
            i4 = this.h[i3];
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.m;
        if (set != null) {
            return set;
        }
        KeySet keySet = new KeySet();
        this.m = keySet;
        return keySet;
    }

    public final void l(int i) {
        int[] iArr = this.g;
        if (iArr.length < i) {
            int iA = ImmutableCollection.Builder.a(iArr.length, i);
            this.a = (K[]) Arrays.copyOf(this.a, iA);
            this.b = (V[]) Arrays.copyOf(this.b, iA);
            this.g = n(this.g, iA);
            this.h = n(this.h, iA);
            this.k = n(this.k, iA);
            this.l = n(this.l, iA);
        }
        if (this.e.length < i) {
            int iA2 = Hashing.a(i, 1.0d);
            this.e = h(iA2);
            this.f = h(iA2);
            for (int i2 = 0; i2 < this.c; i2++) {
                int iG = g(Hashing.d(this.a[i2]));
                int[] iArr2 = this.g;
                int[] iArr3 = this.e;
                iArr2[i2] = iArr3[iG];
                iArr3[iG] = i2;
                int iG2 = g(Hashing.d(this.b[i2]));
                int[] iArr4 = this.h;
                int[] iArr5 = this.f;
                iArr4[i2] = iArr5[iG2];
                iArr5[iG2] = i2;
            }
        }
    }

    public int o(@CheckForNull Object obj, int i, int[] iArr, int[] iArr2, Object[] objArr) {
        int i2 = iArr[g(i)];
        while (i2 != -1) {
            if (Objects.equal(objArr[i2], obj)) {
                return i2;
            }
            i2 = iArr2[i2];
        }
        return -1;
    }

    public int p(@CheckForNull Object obj) {
        return q(obj, Hashing.d(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
    @CanIgnoreReturnValue
    @CheckForNull
    public V put(@ParametricNullness K k, @ParametricNullness V v) {
        return z(k, v, false);
    }

    public int q(@CheckForNull Object obj, int i) {
        return o(obj, i, this.e, this.g, this.a);
    }

    public int r(@CheckForNull Object obj) {
        return s(obj, Hashing.d(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public V remove(@CheckForNull Object obj) {
        int iD = Hashing.d(obj);
        int iQ = q(obj, iD);
        if (iQ == -1) {
            return null;
        }
        V v = this.b[iQ];
        D(iQ, iD);
        return v;
    }

    public int s(@CheckForNull Object obj, int i) {
        return o(obj, i, this.f, this.h, this.b);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.c;
    }

    @CheckForNull
    public K t(@CheckForNull Object obj) {
        int iR = r(obj);
        if (iR == -1) {
            return null;
        }
        return this.a[iR];
    }

    public void v(int i) {
        CollectPreconditions.b(i, "expectedSize");
        int iA = Hashing.a(i, 1.0d);
        this.c = 0;
        this.a = (K[]) new Object[i];
        this.b = (V[]) new Object[i];
        this.e = h(iA);
        this.f = h(iA);
        this.g = h(i);
        this.h = h(i);
        this.i = -2;
        this.j = -2;
        this.k = h(i);
        this.l = h(i);
    }

    public final void w(int i, int i2) {
        Preconditions.checkArgument(i != -1);
        int iG = g(i2);
        int[] iArr = this.g;
        int[] iArr2 = this.e;
        iArr[i] = iArr2[iG];
        iArr2[iG] = i;
    }

    public final void x(int i, int i2) {
        Preconditions.checkArgument(i != -1);
        int iG = g(i2);
        int[] iArr = this.h;
        int[] iArr2 = this.f;
        iArr[i] = iArr2[iG];
        iArr2[iG] = i;
    }

    public final void y(int i, int i2) {
        int i3;
        int i4;
        if (i == i2) {
            return;
        }
        int i5 = this.k[i];
        int i6 = this.l[i];
        I(i5, i2);
        I(i2, i6);
        K[] kArr = this.a;
        K k = kArr[i];
        V[] vArr = this.b;
        V v = vArr[i];
        kArr[i2] = k;
        vArr[i2] = v;
        int iG = g(Hashing.d(k));
        int[] iArr = this.e;
        int i7 = iArr[iG];
        if (i7 == i) {
            iArr[iG] = i2;
        } else {
            int i8 = this.g[i7];
            while (true) {
                i3 = i7;
                i7 = i8;
                if (i7 == i) {
                    break;
                } else {
                    i8 = this.g[i7];
                }
            }
            this.g[i3] = i2;
        }
        int[] iArr2 = this.g;
        iArr2[i2] = iArr2[i];
        iArr2[i] = -1;
        int iG2 = g(Hashing.d(v));
        int[] iArr3 = this.f;
        int i9 = iArr3[iG2];
        if (i9 == i) {
            iArr3[iG2] = i2;
        } else {
            int i10 = this.h[i9];
            while (true) {
                i4 = i9;
                i9 = i10;
                if (i9 == i) {
                    break;
                } else {
                    i10 = this.h[i9];
                }
            }
            this.h[i4] = i2;
        }
        int[] iArr4 = this.h;
        iArr4[i2] = iArr4[i];
        iArr4[i] = -1;
    }

    @CheckForNull
    public V z(@ParametricNullness K k, @ParametricNullness V v, boolean z) {
        int iD = Hashing.d(k);
        int iQ = q(k, iD);
        if (iQ != -1) {
            V v2 = this.b[iQ];
            if (Objects.equal(v2, v)) {
                return v;
            }
            H(iQ, v, z);
            return v2;
        }
        int iD2 = Hashing.d(v);
        int iS = s(v, iD2);
        if (!z) {
            Preconditions.checkArgument(iS == -1, "Value already present: %s", v);
        } else if (iS != -1) {
            E(iS, iD2);
        }
        l(this.c + 1);
        K[] kArr = this.a;
        int i = this.c;
        kArr[i] = k;
        this.b[i] = v;
        w(i, iD);
        x(this.c, iD2);
        I(this.j, this.c);
        I(this.c, -2);
        this.c++;
        this.d++;
        return null;
    }

    public static <K, V> HashBiMap<K, V> create(int i) {
        return new HashBiMap<>(i);
    }

    @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.BiMap
    public Set<V> values() {
        Set<V> set = this.n;
        if (set != null) {
            return set;
        }
        ValueSet valueSet = new ValueSet();
        this.n = valueSet;
        return valueSet;
    }

    public static <K, V> HashBiMap<K, V> create(Map<? extends K, ? extends V> map) {
        HashBiMap<K, V> hashBiMapCreate = create(map.size());
        hashBiMapCreate.putAll(map);
        return hashBiMapCreate;
    }
}
