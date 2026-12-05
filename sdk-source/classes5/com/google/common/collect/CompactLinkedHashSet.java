package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactLinkedHashSet<E> extends CompactHashSet<E> {

    @CheckForNull
    public transient int[] f;

    @CheckForNull
    public transient int[] g;
    public transient int h;
    public transient int i;

    public CompactLinkedHashSet() {
    }

    public static <E> CompactLinkedHashSet<E> R(int i) {
        return new CompactLinkedHashSet<>(i);
    }

    @Override // com.google.common.collect.CompactHashSet
    public void C(int i) {
        super.C(i);
        this.h = -2;
        this.i = -2;
    }

    @Override // com.google.common.collect.CompactHashSet
    public void F(int i, @ParametricNullness E e, int i2, int i3) {
        super.F(i, e, i2, i3);
        W(this.i, i);
        W(i, -2);
    }

    @Override // com.google.common.collect.CompactHashSet
    public void G(int i, int i2) {
        int size = size() - 1;
        super.G(i, i2);
        W(S(i), w(i));
        if (i < size) {
            W(S(size), i);
            W(i, w(size));
        }
        T()[size] = 0;
        U()[size] = 0;
    }

    @Override // com.google.common.collect.CompactHashSet
    public void L(int i) {
        super.L(i);
        this.f = Arrays.copyOf(T(), i);
        this.g = Arrays.copyOf(U(), i);
    }

    public final int S(int i) {
        return T()[i] - 1;
    }

    public final int[] T() {
        int[] iArr = this.f;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final int[] U() {
        int[] iArr = this.g;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final void V(int i, int i2) {
        T()[i] = i2 + 1;
    }

    public final void W(int i, int i2) {
        if (i == -2) {
            this.h = i2;
        } else {
            X(i, i2);
        }
        if (i2 == -2) {
            this.i = i;
        } else {
            V(i2, i);
        }
    }

    public final void X(int i, int i2) {
        U()[i] = i2 + 1;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (H()) {
            return;
        }
        this.h = -2;
        this.i = -2;
        int[] iArr = this.f;
        if (iArr != null && this.g != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.g, 0, size(), 0);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashSet
    public int d(int i, int i2) {
        return i >= size() ? i2 : i;
    }

    @Override // com.google.common.collect.CompactHashSet
    public int g() {
        int iG = super.g();
        this.f = new int[iG];
        this.g = new int[iG];
        return iG;
    }

    @Override // com.google.common.collect.CompactHashSet
    @CanIgnoreReturnValue
    public Set<E> h() {
        Set<E> setH = super.h();
        this.f = null;
        this.g = null;
        return setH;
    }

    @Override // com.google.common.collect.CompactHashSet
    public int r() {
        return this.h;
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return ObjectArrays.e(this);
    }

    @Override // com.google.common.collect.CompactHashSet
    public int w(int i) {
        return U()[i] - 1;
    }

    public CompactLinkedHashSet(int i) {
        super(i);
    }

    @Override // com.google.common.collect.CompactHashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) ObjectArrays.f(this, tArr);
    }
}
