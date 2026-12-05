package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Object j = new Object();

    @CheckForNull
    public transient Object a;

    @VisibleForTesting
    @CheckForNull
    public transient int[] b;

    @VisibleForTesting
    @CheckForNull
    public transient Object[] c;

    @VisibleForTesting
    @CheckForNull
    public transient Object[] d;
    public transient int e;
    public transient int f;

    @CheckForNull
    @LazyInit
    public transient Set<K> g;

    @CheckForNull
    @LazyInit
    public transient Set<Map.Entry<K, V>> h;

    @CheckForNull
    @LazyInit
    public transient Collection<V> i;

    public class EntrySetView extends AbstractSet<Map.Entry<K, V>> {
        public EntrySetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object obj) {
            Map<K, V> mapB = CompactHashMap.this.B();
            if (mapB != null) {
                return mapB.entrySet().contains(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int I = CompactHashMap.this.I(entry.getKey());
            return I != -1 && Objects.equal(CompactHashMap.this.b0(I), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return CompactHashMap.this.D();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object obj) {
            Map<K, V> mapB = CompactHashMap.this.B();
            if (mapB != null) {
                return mapB.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (CompactHashMap.this.O()) {
                return false;
            }
            int iG = CompactHashMap.this.G();
            int iF = CompactHashing.f(entry.getKey(), entry.getValue(), iG, CompactHashMap.this.S(), CompactHashMap.this.Q(), CompactHashMap.this.R(), CompactHashMap.this.T());
            if (iF == -1) {
                return false;
            }
            CompactHashMap.this.N(iF, iG);
            CompactHashMap.f(CompactHashMap.this);
            CompactHashMap.this.H();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    public abstract class Itr<T> implements Iterator<T> {
        public int a;
        public int b;
        public int c;

        public Itr() {
            this.a = CompactHashMap.this.e;
            this.b = CompactHashMap.this.E();
            this.c = -1;
        }

        public final void a() {
            if (CompactHashMap.this.e != this.a) {
                throw new ConcurrentModificationException();
            }
        }

        @ParametricNullness
        public abstract T b(int i);

        public void c() {
            this.a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b >= 0;
        }

        @Override // java.util.Iterator
        @ParametricNullness
        public T next() {
            a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i = this.b;
            this.c = i;
            T tB = b(i);
            this.b = CompactHashMap.this.F(this.b);
            return tB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            CollectPreconditions.e(this.c >= 0);
            c();
            CompactHashMap compactHashMap = CompactHashMap.this;
            compactHashMap.remove(compactHashMap.L(this.c));
            this.b = CompactHashMap.this.r(this.b, this.c);
            this.c = -1;
        }
    }

    public class KeySetView extends AbstractSet<K> {
        public KeySetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object obj) {
            return CompactHashMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return CompactHashMap.this.M();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@CheckForNull Object obj) {
            Map<K, V> mapB = CompactHashMap.this.B();
            if (mapB != null) {
                return mapB.keySet().remove(obj);
            }
            return CompactHashMap.this.P(obj) != CompactHashMap.j;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    public final class MapEntry extends AbstractMapEntry<K, V> {

        @ParametricNullness
        public final K a;
        public int b;

        public MapEntry(int i) {
            this.a = (K) CompactHashMap.this.L(i);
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
            Map<K, V> mapB = CompactHashMap.this.B();
            if (mapB != null) {
                return (V) NullnessCasts.a(mapB.get(this.a));
            }
            h();
            int i = this.b;
            return i == -1 ? (V) NullnessCasts.b() : (V) CompactHashMap.this.b0(i);
        }

        public final void h() {
            int i = this.b;
            if (i == -1 || i >= CompactHashMap.this.size() || !Objects.equal(this.a, CompactHashMap.this.L(this.b))) {
                this.b = CompactHashMap.this.I(this.a);
            }
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        @ParametricNullness
        public V setValue(@ParametricNullness V v) {
            Map<K, V> mapB = CompactHashMap.this.B();
            if (mapB != null) {
                return (V) NullnessCasts.a(mapB.put(this.a, v));
            }
            h();
            int i = this.b;
            if (i == -1) {
                CompactHashMap.this.put(this.a, v);
                return (V) NullnessCasts.b();
            }
            V v2 = (V) CompactHashMap.this.b0(i);
            CompactHashMap.this.a0(this.b, v);
            return v2;
        }
    }

    public class ValuesView extends AbstractCollection<V> {
        public ValuesView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return CompactHashMap.this.c0();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    public CompactHashMap() {
        J(3);
    }

    public static <K, V> CompactHashMap<K, V> A(int i) {
        return new CompactHashMap<>(i);
    }

    public static /* synthetic */ int f(CompactHashMap compactHashMap) {
        int i = compactHashMap.f;
        compactHashMap.f = i - 1;
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @J2ktIncompatible
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new InvalidObjectException("Invalid size: " + i);
        }
        J(i);
        for (int i2 = 0; i2 < i; i2++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    public static <K, V> CompactHashMap<K, V> v() {
        return new CompactHashMap<>();
    }

    @J2ktIncompatible
    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Map.Entry<K, V>> itD = D();
        while (itD.hasNext()) {
            Map.Entry<K, V> next = itD.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    @VisibleForTesting
    @CheckForNull
    public Map<K, V> B() {
        Object obj = this.a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final int C(int i) {
        return Q()[i];
    }

    public Iterator<Map.Entry<K, V>> D() {
        Map<K, V> mapB = B();
        return mapB != null ? mapB.entrySet().iterator() : new CompactHashMap<K, V>.Itr<Map.Entry<K, V>>() { // from class: com.google.common.collect.CompactHashMap.2
            @Override // com.google.common.collect.CompactHashMap.Itr
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> b(int i) {
                return new MapEntry(i);
            }
        };
    }

    public int E() {
        return isEmpty() ? -1 : 0;
    }

    public int F(int i) {
        int i2 = i + 1;
        if (i2 < this.f) {
            return i2;
        }
        return -1;
    }

    public final int G() {
        return (1 << (this.e & 31)) - 1;
    }

    public void H() {
        this.e += 32;
    }

    public final int I(@CheckForNull Object obj) {
        if (O()) {
            return -1;
        }
        int iD = Hashing.d(obj);
        int iG = G();
        int iH = CompactHashing.h(S(), iD & iG);
        if (iH == 0) {
            return -1;
        }
        int iB = CompactHashing.b(iD, iG);
        do {
            int i = iH - 1;
            int iC = C(i);
            if (CompactHashing.b(iC, iG) == iB && Objects.equal(obj, L(i))) {
                return i;
            }
            iH = CompactHashing.c(iC, iG);
        } while (iH != 0);
        return -1;
    }

    public void J(int i) {
        Preconditions.checkArgument(i >= 0, "Expected size must be >= 0");
        this.e = Ints.constrainToRange(i, 1, 1073741823);
    }

    public void K(int i, @ParametricNullness K k, @ParametricNullness V v, int i2, int i3) {
        X(i, CompactHashing.d(i2, 0, i3));
        Z(i, k);
        a0(i, v);
    }

    public final K L(int i) {
        return (K) R()[i];
    }

    public Iterator<K> M() {
        Map<K, V> mapB = B();
        return mapB != null ? mapB.keySet().iterator() : new CompactHashMap<K, V>.Itr<K>() { // from class: com.google.common.collect.CompactHashMap.1
            @Override // com.google.common.collect.CompactHashMap.Itr
            @ParametricNullness
            public K b(int i) {
                return (K) CompactHashMap.this.L(i);
            }
        };
    }

    public void N(int i, int i2) {
        Object objS = S();
        int[] iArrQ = Q();
        Object[] objArrR = R();
        Object[] objArrT = T();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrR[i] = null;
            objArrT[i] = null;
            iArrQ[i] = 0;
            return;
        }
        Object obj = objArrR[i3];
        objArrR[i] = obj;
        objArrT[i] = objArrT[i3];
        objArrR[i3] = null;
        objArrT[i3] = null;
        iArrQ[i] = iArrQ[i3];
        iArrQ[i3] = 0;
        int iD = Hashing.d(obj) & i2;
        int iH = CompactHashing.h(objS, iD);
        if (iH == size) {
            CompactHashing.i(objS, iD, i + 1);
            return;
        }
        while (true) {
            int i4 = iH - 1;
            int i5 = iArrQ[i4];
            int iC = CompactHashing.c(i5, i2);
            if (iC == size) {
                iArrQ[i4] = CompactHashing.d(i5, i + 1, i2);
                return;
            }
            iH = iC;
        }
    }

    @VisibleForTesting
    public boolean O() {
        return this.a == null;
    }

    public final Object P(@CheckForNull Object obj) {
        if (O()) {
            return j;
        }
        int iG = G();
        int iF = CompactHashing.f(obj, null, iG, S(), Q(), R(), null);
        if (iF == -1) {
            return j;
        }
        V vB0 = b0(iF);
        N(iF, iG);
        this.f--;
        H();
        return vB0;
    }

    public final int[] Q() {
        int[] iArr = this.b;
        java.util.Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] R() {
        Object[] objArr = this.c;
        java.util.Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object S() {
        Object obj = this.a;
        java.util.Objects.requireNonNull(obj);
        return obj;
    }

    public final Object[] T() {
        Object[] objArr = this.d;
        java.util.Objects.requireNonNull(objArr);
        return objArr;
    }

    public void U(int i) {
        this.b = Arrays.copyOf(Q(), i);
        this.c = Arrays.copyOf(R(), i);
        this.d = Arrays.copyOf(T(), i);
    }

    public final void V(int i) {
        int iMin;
        int length = Q().length;
        if (i <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        U(iMin);
    }

    @CanIgnoreReturnValue
    public final int W(int i, int i2, int i3, int i4) {
        Object objA = CompactHashing.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            CompactHashing.i(objA, i3 & i5, i4 + 1);
        }
        Object objS = S();
        int[] iArrQ = Q();
        for (int i6 = 0; i6 <= i; i6++) {
            int iH = CompactHashing.h(objS, i6);
            while (iH != 0) {
                int i7 = iH - 1;
                int i8 = iArrQ[i7];
                int iB = CompactHashing.b(i8, i) | i6;
                int i9 = iB & i5;
                int iH2 = CompactHashing.h(objA, i9);
                CompactHashing.i(objA, i9, iH);
                iArrQ[i7] = CompactHashing.d(iB, iH2, i5);
                iH = CompactHashing.c(i8, i);
            }
        }
        this.a = objA;
        Y(i5);
        return i5;
    }

    public final void X(int i, int i2) {
        Q()[i] = i2;
    }

    public final void Y(int i) {
        this.e = CompactHashing.d(this.e, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    public final void Z(int i, K k) {
        R()[i] = k;
    }

    public final void a0(int i, V v) {
        T()[i] = v;
    }

    public final V b0(int i) {
        return (V) T()[i];
    }

    public Iterator<V> c0() {
        Map<K, V> mapB = B();
        return mapB != null ? mapB.values().iterator() : new CompactHashMap<K, V>.Itr<V>() { // from class: com.google.common.collect.CompactHashMap.3
            @Override // com.google.common.collect.CompactHashMap.Itr
            @ParametricNullness
            public V b(int i) {
                return (V) CompactHashMap.this.b0(i);
            }
        };
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (O()) {
            return;
        }
        H();
        Map<K, V> mapB = B();
        if (mapB != null) {
            this.e = Ints.constrainToRange(size(), 3, 1073741823);
            mapB.clear();
            this.a = null;
            this.f = 0;
            return;
        }
        Arrays.fill(R(), 0, this.f, (Object) null);
        Arrays.fill(T(), 0, this.f, (Object) null);
        CompactHashing.g(S());
        Arrays.fill(Q(), 0, this.f, 0);
        this.f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@CheckForNull Object obj) {
        Map<K, V> mapB = B();
        if (mapB != null) {
            return mapB.containsKey(obj);
        }
        return I(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@CheckForNull Object obj) {
        Map<K, V> mapB = B();
        if (mapB != null) {
            return mapB.containsValue(obj);
        }
        for (int i = 0; i < this.f; i++) {
            if (Objects.equal(obj, b0(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.h;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setW = w();
        this.h = setW;
        return setW;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public V get(@CheckForNull Object obj) {
        Map<K, V> mapB = B();
        if (mapB != null) {
            return mapB.get(obj);
        }
        int I = I(obj);
        if (I == -1) {
            return null;
        }
        q(I);
        return b0(I);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.g;
        if (set != null) {
            return set;
        }
        Set<K> setY = y();
        this.g = setY;
        return setY;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public V put(@ParametricNullness K k, @ParametricNullness V v) {
        int iW;
        int i;
        if (O()) {
            s();
        }
        Map<K, V> mapB = B();
        if (mapB != null) {
            return mapB.put(k, v);
        }
        int[] iArrQ = Q();
        Object[] objArrR = R();
        Object[] objArrT = T();
        int i2 = this.f;
        int i3 = i2 + 1;
        int iD = Hashing.d(k);
        int iG = G();
        int i4 = iD & iG;
        int iH = CompactHashing.h(S(), i4);
        if (iH != 0) {
            int iB = CompactHashing.b(iD, iG);
            int i5 = 0;
            while (true) {
                int i6 = iH - 1;
                int i7 = iArrQ[i6];
                if (CompactHashing.b(i7, iG) == iB && Objects.equal(k, objArrR[i6])) {
                    V v2 = (V) objArrT[i6];
                    objArrT[i6] = v;
                    q(i6);
                    return v2;
                }
                int iC = CompactHashing.c(i7, iG);
                i5++;
                if (iC != 0) {
                    iH = iC;
                } else {
                    if (i5 >= 9) {
                        return t().put(k, v);
                    }
                    if (i3 > iG) {
                        iW = W(iG, CompactHashing.e(iG), iD, i2);
                        i = iW;
                    } else {
                        iArrQ[i6] = CompactHashing.d(i7, i3, iG);
                        i = iG;
                    }
                }
            }
        } else if (i3 > iG) {
            iW = W(iG, CompactHashing.e(iG), iD, i2);
            i = iW;
        } else {
            CompactHashing.i(S(), i4, i3);
            i = iG;
        }
        V(i3);
        K(i2, k, v, iD, i);
        this.f = i3;
        H();
        return null;
    }

    public int r(int i, int i2) {
        return i - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public V remove(@CheckForNull Object obj) {
        Map<K, V> mapB = B();
        if (mapB != null) {
            return mapB.remove(obj);
        }
        V v = (V) P(obj);
        if (v == j) {
            return null;
        }
        return v;
    }

    @CanIgnoreReturnValue
    public int s() {
        Preconditions.checkState(O(), "Arrays already allocated");
        int i = this.e;
        int iJ = CompactHashing.j(i);
        this.a = CompactHashing.a(iJ);
        Y(iJ - 1);
        this.b = new int[i];
        this.c = new Object[i];
        this.d = new Object[i];
        return i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapB = B();
        return mapB != null ? mapB.size() : this.f;
    }

    @VisibleForTesting
    @CanIgnoreReturnValue
    public Map<K, V> t() {
        Map<K, V> mapX = x(G() + 1);
        int iE = E();
        while (iE >= 0) {
            mapX.put(L(iE), b0(iE));
            iE = F(iE);
        }
        this.a = mapX;
        this.b = null;
        this.c = null;
        this.d = null;
        H();
        return mapX;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.i;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionZ = z();
        this.i = collectionZ;
        return collectionZ;
    }

    public Set<Map.Entry<K, V>> w() {
        return new EntrySetView();
    }

    public Map<K, V> x(int i) {
        return new LinkedHashMap(i, 1.0f);
    }

    public Set<K> y() {
        return new KeySetView();
    }

    public Collection<V> z() {
        return new ValuesView();
    }

    public CompactHashMap(int i) {
        J(i);
    }

    public void q(int i) {
    }
}
