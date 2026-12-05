package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactHashSet<E> extends AbstractSet<E> implements Serializable {

    @CheckForNull
    public transient Object a;

    @CheckForNull
    public transient int[] b;

    @VisibleForTesting
    @CheckForNull
    public transient Object[] c;
    public transient int d;
    public transient int e;

    public CompactHashSet() {
        C(3);
    }

    public static <E> CompactHashSet<E> i() {
        return new CompactHashSet<>();
    }

    public static <E> CompactHashSet<E> k(int i) {
        return new CompactHashSet<>(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @J2ktIncompatible
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new InvalidObjectException("Invalid size: " + i);
        }
        C(i);
        for (int i2 = 0; i2 < i; i2++) {
            add(objectInputStream.readObject());
        }
    }

    @J2ktIncompatible
    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
    }

    public void C(int i) {
        Preconditions.checkArgument(i >= 0, "Expected size must be >= 0");
        this.d = Ints.constrainToRange(i, 1, 1073741823);
    }

    public void F(int i, @ParametricNullness E e, int i2, int i3) {
        P(i, CompactHashing.d(i2, 0, i3));
        O(i, e);
    }

    public void G(int i, int i2) {
        Object objK = K();
        int[] iArrJ = J();
        Object[] objArrI = I();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrI[i] = null;
            iArrJ[i] = 0;
            return;
        }
        Object obj = objArrI[i3];
        objArrI[i] = obj;
        objArrI[i3] = null;
        iArrJ[i] = iArrJ[i3];
        iArrJ[i3] = 0;
        int iD = Hashing.d(obj) & i2;
        int iH = CompactHashing.h(objK, iD);
        if (iH == size) {
            CompactHashing.i(objK, iD, i + 1);
            return;
        }
        while (true) {
            int i4 = iH - 1;
            int i5 = iArrJ[i4];
            int iC = CompactHashing.c(i5, i2);
            if (iC == size) {
                iArrJ[i4] = CompactHashing.d(i5, i + 1, i2);
                return;
            }
            iH = iC;
        }
    }

    @VisibleForTesting
    public boolean H() {
        return this.a == null;
    }

    public final Object[] I() {
        Object[] objArr = this.c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int[] J() {
        int[] iArr = this.b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object K() {
        Object obj = this.a;
        Objects.requireNonNull(obj);
        return obj;
    }

    public void L(int i) {
        this.b = Arrays.copyOf(J(), i);
        this.c = Arrays.copyOf(I(), i);
    }

    public final void M(int i) {
        int iMin;
        int length = J().length;
        if (i <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        L(iMin);
    }

    @CanIgnoreReturnValue
    public final int N(int i, int i2, int i3, int i4) {
        Object objA = CompactHashing.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            CompactHashing.i(objA, i3 & i5, i4 + 1);
        }
        Object objK = K();
        int[] iArrJ = J();
        for (int i6 = 0; i6 <= i; i6++) {
            int iH = CompactHashing.h(objK, i6);
            while (iH != 0) {
                int i7 = iH - 1;
                int i8 = iArrJ[i7];
                int iB = CompactHashing.b(i8, i) | i6;
                int i9 = iB & i5;
                int iH2 = CompactHashing.h(objA, i9);
                CompactHashing.i(objA, i9, iH);
                iArrJ[i7] = CompactHashing.d(iB, iH2, i5);
                iH = CompactHashing.c(i8, i);
            }
        }
        this.a = objA;
        Q(i5);
        return i5;
    }

    public final void O(int i, E e) {
        I()[i] = e;
    }

    public final void P(int i, int i2) {
        J()[i] = i2;
    }

    public final void Q(int i) {
        this.d = CompactHashing.d(this.d, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @CanIgnoreReturnValue
    public boolean add(@ParametricNullness E e) {
        if (H()) {
            g();
        }
        Set<E> setM = m();
        if (setM != null) {
            return setM.add(e);
        }
        int[] iArrJ = J();
        Object[] objArrI = I();
        int i = this.e;
        int i2 = i + 1;
        int iD = Hashing.d(e);
        int iX = x();
        int i3 = iD & iX;
        int iH = CompactHashing.h(K(), i3);
        if (iH != 0) {
            int iB = CompactHashing.b(iD, iX);
            int i4 = 0;
            while (true) {
                int i5 = iH - 1;
                int i6 = iArrJ[i5];
                if (CompactHashing.b(i6, iX) == iB && com.google.common.base.Objects.equal(e, objArrI[i5])) {
                    return false;
                }
                int iC = CompactHashing.c(i6, iX);
                i4++;
                if (iC != 0) {
                    iH = iC;
                } else {
                    if (i4 >= 9) {
                        return h().add(e);
                    }
                    if (i2 > iX) {
                        iX = N(iX, CompactHashing.e(iX), iD, i);
                    } else {
                        iArrJ[i5] = CompactHashing.d(i6, i2, iX);
                    }
                }
            }
        } else if (i2 > iX) {
            iX = N(iX, CompactHashing.e(iX), iD, i);
        } else {
            CompactHashing.i(K(), i3, i2);
        }
        M(i2);
        F(i, e, iD, iX);
        this.e = i2;
        y();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (H()) {
            return;
        }
        y();
        Set<E> setM = m();
        if (setM != null) {
            this.d = Ints.constrainToRange(size(), 3, 1073741823);
            setM.clear();
            this.a = null;
            this.e = 0;
            return;
        }
        Arrays.fill(I(), 0, this.e, (Object) null);
        CompactHashing.g(K());
        Arrays.fill(J(), 0, this.e, 0);
        this.e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        if (H()) {
            return false;
        }
        Set<E> setM = m();
        if (setM != null) {
            return setM.contains(obj);
        }
        int iD = Hashing.d(obj);
        int iX = x();
        int iH = CompactHashing.h(K(), iD & iX);
        if (iH == 0) {
            return false;
        }
        int iB = CompactHashing.b(iD, iX);
        do {
            int i = iH - 1;
            int iQ = q(i);
            if (CompactHashing.b(iQ, iX) == iB && com.google.common.base.Objects.equal(obj, p(i))) {
                return true;
            }
            iH = CompactHashing.c(iQ, iX);
        } while (iH != 0);
        return false;
    }

    public int d(int i, int i2) {
        return i - 1;
    }

    @CanIgnoreReturnValue
    public int g() {
        Preconditions.checkState(H(), "Arrays already allocated");
        int i = this.d;
        int iJ = CompactHashing.j(i);
        this.a = CompactHashing.a(iJ);
        Q(iJ - 1);
        this.b = new int[i];
        this.c = new Object[i];
        return i;
    }

    @VisibleForTesting
    @CanIgnoreReturnValue
    public Set<E> h() {
        Set<E> setJ = j(x() + 1);
        int iR = r();
        while (iR >= 0) {
            setJ.add(p(iR));
            iR = w(iR);
        }
        this.a = setJ;
        this.b = null;
        this.c = null;
        y();
        return setJ;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        Set<E> setM = m();
        return setM != null ? setM.iterator() : new Iterator<E>() { // from class: com.google.common.collect.CompactHashSet.1
            public int a;
            public int b;
            public int c = -1;

            {
                this.a = CompactHashSet.this.d;
                this.b = CompactHashSet.this.r();
            }

            public final void a() {
                if (CompactHashSet.this.d != this.a) {
                    throw new ConcurrentModificationException();
                }
            }

            public void b() {
                this.a += 32;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.b >= 0;
            }

            @Override // java.util.Iterator
            @ParametricNullness
            public E next() {
                a();
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i = this.b;
                this.c = i;
                E e = (E) CompactHashSet.this.p(i);
                this.b = CompactHashSet.this.w(this.b);
                return e;
            }

            @Override // java.util.Iterator
            public void remove() {
                a();
                CollectPreconditions.e(this.c >= 0);
                b();
                CompactHashSet compactHashSet = CompactHashSet.this;
                compactHashSet.remove(compactHashSet.p(this.c));
                this.b = CompactHashSet.this.d(this.b, this.c);
                this.c = -1;
            }
        };
    }

    public final Set<E> j(int i) {
        return new LinkedHashSet(i, 1.0f);
    }

    @VisibleForTesting
    @CheckForNull
    public Set<E> m() {
        Object obj = this.a;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public final E p(int i) {
        return (E) I()[i];
    }

    public final int q(int i) {
        return J()[i];
    }

    public int r() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @CanIgnoreReturnValue
    public boolean remove(@CheckForNull Object obj) {
        if (H()) {
            return false;
        }
        Set<E> setM = m();
        if (setM != null) {
            return setM.remove(obj);
        }
        int iX = x();
        int iF = CompactHashing.f(obj, null, iX, K(), J(), I(), null);
        if (iF == -1) {
            return false;
        }
        G(iF, iX);
        this.e--;
        y();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<E> setM = m();
        return setM != null ? setM.size() : this.e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (H()) {
            return new Object[0];
        }
        Set<E> setM = m();
        return setM != null ? setM.toArray() : Arrays.copyOf(I(), this.e);
    }

    public int w(int i) {
        int i2 = i + 1;
        if (i2 < this.e) {
            return i2;
        }
        return -1;
    }

    public final int x() {
        return (1 << (this.d & 31)) - 1;
    }

    public void y() {
        this.d += 32;
    }

    public CompactHashSet(int i) {
        C(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @CanIgnoreReturnValue
    public <T> T[] toArray(T[] tArr) {
        if (H()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<E> setM = m();
        if (setM != null) {
            return (T[]) setM.toArray(tArr);
        }
        return (T[]) ObjectArrays.g(I(), 0, this.e, tArr);
    }
}
