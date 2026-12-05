package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@J2ktIncompatible
@GwtIncompatible
@ElementTypesAreNonnullByDefault
class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V> {
    private final boolean accessOrder;

    @VisibleForTesting
    @CheckForNull
    public transient long[] k;
    public transient int l;
    public transient int m;

    public CompactLinkedHashMap() {
        this(3);
    }

    public static <K, V> CompactLinkedHashMap<K, V> d0() {
        return new CompactLinkedHashMap<>();
    }

    public static <K, V> CompactLinkedHashMap<K, V> e0(int i) {
        return new CompactLinkedHashMap<>(i);
    }

    @Override // com.google.common.collect.CompactHashMap
    public int E() {
        return this.l;
    }

    @Override // com.google.common.collect.CompactHashMap
    public int F(int i) {
        return ((int) g0(i)) - 1;
    }

    @Override // com.google.common.collect.CompactHashMap
    public void J(int i) {
        super.J(i);
        this.l = -2;
        this.m = -2;
    }

    @Override // com.google.common.collect.CompactHashMap
    public void K(int i, @ParametricNullness K k, @ParametricNullness V v, int i2, int i3) {
        super.K(i, k, v, i2, i3);
        k0(this.m, i);
        k0(i, -2);
    }

    @Override // com.google.common.collect.CompactHashMap
    public void N(int i, int i2) {
        int size = size() - 1;
        super.N(i, i2);
        k0(f0(i), F(i));
        if (i < size) {
            k0(f0(size), i);
            k0(i, F(size));
        }
        i0(size, 0L);
    }

    @Override // com.google.common.collect.CompactHashMap
    public void U(int i) {
        super.U(i);
        this.k = Arrays.copyOf(h0(), i);
    }

    @Override // com.google.common.collect.CompactHashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (O()) {
            return;
        }
        this.l = -2;
        this.m = -2;
        long[] jArr = this.k;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    public final int f0(int i) {
        return ((int) (g0(i) >>> 32)) - 1;
    }

    public final long g0(int i) {
        return h0()[i];
    }

    public final long[] h0() {
        long[] jArr = this.k;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    public final void i0(int i, long j) {
        h0()[i] = j;
    }

    public final void j0(int i, int i2) {
        i0(i, (g0(i) & 4294967295L) | (((long) (i2 + 1)) << 32));
    }

    public final void k0(int i, int i2) {
        if (i == -2) {
            this.l = i2;
        } else {
            l0(i, i2);
        }
        if (i2 == -2) {
            this.m = i;
        } else {
            j0(i2, i);
        }
    }

    public final void l0(int i, int i2) {
        i0(i, (g0(i) & (-4294967296L)) | (((long) (i2 + 1)) & 4294967295L));
    }

    @Override // com.google.common.collect.CompactHashMap
    public void q(int i) {
        if (this.accessOrder) {
            k0(f0(i), F(i));
            k0(this.m, i);
            k0(i, -2);
            H();
        }
    }

    @Override // com.google.common.collect.CompactHashMap
    public int r(int i, int i2) {
        return i >= size() ? i2 : i;
    }

    @Override // com.google.common.collect.CompactHashMap
    public int s() {
        int iS = super.s();
        this.k = new long[iS];
        return iS;
    }

    @Override // com.google.common.collect.CompactHashMap
    @CanIgnoreReturnValue
    public Map<K, V> t() {
        Map<K, V> mapT = super.t();
        this.k = null;
        return mapT;
    }

    @Override // com.google.common.collect.CompactHashMap
    public Map<K, V> x(int i) {
        return new LinkedHashMap(i, 1.0f, this.accessOrder);
    }

    public CompactLinkedHashMap(int i) {
        this(i, false);
    }

    public CompactLinkedHashMap(int i, boolean z) {
        super(i);
        this.accessOrder = z;
    }
}
