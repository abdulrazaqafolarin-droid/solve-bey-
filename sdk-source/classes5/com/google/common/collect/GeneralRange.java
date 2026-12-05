package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@GwtCompatible(serializable = true)
@ElementTypesAreNonnullByDefault
final class GeneralRange<T> implements Serializable {
    private final Comparator<? super T> comparator;
    private final boolean hasLowerBound;
    private final boolean hasUpperBound;
    private final BoundType lowerBoundType;

    @CheckForNull
    private final T lowerEndpoint;
    private final BoundType upperBoundType;

    @CheckForNull
    private final T upperEndpoint;

    public GeneralRange(Comparator<? super T> comparator, boolean z, @CheckForNull T t, BoundType boundType, boolean z2, @CheckForNull T t2, BoundType boundType2) {
        this.comparator = (Comparator) Preconditions.checkNotNull(comparator);
        this.hasLowerBound = z;
        this.hasUpperBound = z2;
        this.lowerEndpoint = t;
        this.lowerBoundType = (BoundType) Preconditions.checkNotNull(boundType);
        this.upperEndpoint = t2;
        this.upperBoundType = (BoundType) Preconditions.checkNotNull(boundType2);
        if (z) {
            comparator.compare((Object) NullnessCasts.a(t), (Object) NullnessCasts.a(t));
        }
        if (z2) {
            comparator.compare((Object) NullnessCasts.a(t2), (Object) NullnessCasts.a(t2));
        }
        if (z && z2) {
            int iCompare = comparator.compare((Object) NullnessCasts.a(t), (Object) NullnessCasts.a(t2));
            Preconditions.checkArgument(iCompare <= 0, "lowerEndpoint (%s) > upperEndpoint (%s)", t, t2);
            if (iCompare == 0) {
                BoundType boundType3 = BoundType.OPEN;
                Preconditions.checkArgument((boundType == boundType3 && boundType2 == boundType3) ? false : true);
            }
        }
    }

    public static <T> GeneralRange<T> a(Comparator<? super T> comparator) {
        BoundType boundType = BoundType.OPEN;
        return new GeneralRange<>(comparator, false, null, boundType, false, null, boundType);
    }

    public static <T> GeneralRange<T> f(Comparator<? super T> comparator, @ParametricNullness T t, BoundType boundType) {
        return new GeneralRange<>(comparator, true, t, boundType, false, null, BoundType.OPEN);
    }

    public static <T> GeneralRange<T> p(Comparator<? super T> comparator, @ParametricNullness T t, BoundType boundType) {
        return new GeneralRange<>(comparator, false, null, BoundType.OPEN, true, t, boundType);
    }

    public Comparator<? super T> d() {
        return this.comparator;
    }

    public boolean e(@ParametricNullness T t) {
        return (o(t) || n(t)) ? false : true;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof GeneralRange)) {
            return false;
        }
        GeneralRange generalRange = (GeneralRange) obj;
        return this.comparator.equals(generalRange.comparator) && this.hasLowerBound == generalRange.hasLowerBound && this.hasUpperBound == generalRange.hasUpperBound && g().equals(generalRange.g()) && i().equals(generalRange.i()) && Objects.equal(h(), generalRange.h()) && Objects.equal(j(), generalRange.j());
    }

    public BoundType g() {
        return this.lowerBoundType;
    }

    @CheckForNull
    public T h() {
        return this.lowerEndpoint;
    }

    public int hashCode() {
        return Objects.hashCode(this.comparator, h(), g(), j(), i());
    }

    public BoundType i() {
        return this.upperBoundType;
    }

    @CheckForNull
    public T j() {
        return this.upperEndpoint;
    }

    public boolean k() {
        return this.hasLowerBound;
    }

    public boolean l() {
        return this.hasUpperBound;
    }

    public GeneralRange<T> m(GeneralRange<T> generalRange) {
        int iCompare;
        int iCompare2;
        T t;
        BoundType boundType;
        BoundType boundType2;
        int iCompare3;
        BoundType boundType3;
        Preconditions.checkNotNull(generalRange);
        Preconditions.checkArgument(this.comparator.equals(generalRange.comparator));
        boolean z = this.hasLowerBound;
        T tH = h();
        BoundType boundTypeG = g();
        if (!k()) {
            z = generalRange.hasLowerBound;
            tH = generalRange.h();
            boundTypeG = generalRange.g();
        } else if (generalRange.k() && ((iCompare = this.comparator.compare(h(), generalRange.h())) < 0 || (iCompare == 0 && generalRange.g() == BoundType.OPEN))) {
            tH = generalRange.h();
            boundTypeG = generalRange.g();
        }
        boolean z2 = z;
        boolean z3 = this.hasUpperBound;
        T tJ = j();
        BoundType boundTypeI = i();
        if (!l()) {
            z3 = generalRange.hasUpperBound;
            tJ = generalRange.j();
            boundTypeI = generalRange.i();
        } else if (generalRange.l() && ((iCompare2 = this.comparator.compare(j(), generalRange.j())) > 0 || (iCompare2 == 0 && generalRange.i() == BoundType.OPEN))) {
            tJ = generalRange.j();
            boundTypeI = generalRange.i();
        }
        boolean z4 = z3;
        T t2 = tJ;
        if (z2 && z4 && ((iCompare3 = this.comparator.compare(tH, t2)) > 0 || (iCompare3 == 0 && boundTypeG == (boundType3 = BoundType.OPEN) && boundTypeI == boundType3))) {
            boundType = BoundType.OPEN;
            boundType2 = BoundType.CLOSED;
            t = t2;
        } else {
            t = tH;
            boundType = boundTypeG;
            boundType2 = boundTypeI;
        }
        return new GeneralRange<>(this.comparator, z2, t, boundType, z4, t2, boundType2);
    }

    public boolean n(@ParametricNullness T t) {
        if (!l()) {
            return false;
        }
        int iCompare = this.comparator.compare(t, NullnessCasts.a(j()));
        return ((iCompare == 0) & (i() == BoundType.OPEN)) | (iCompare > 0);
    }

    public boolean o(@ParametricNullness T t) {
        if (!k()) {
            return false;
        }
        int iCompare = this.comparator.compare(t, NullnessCasts.a(h()));
        return ((iCompare == 0) & (g() == BoundType.OPEN)) | (iCompare < 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.comparator);
        sb.append(":");
        BoundType boundType = this.lowerBoundType;
        BoundType boundType2 = BoundType.CLOSED;
        sb.append(boundType == boundType2 ? '[' : '(');
        sb.append(this.hasLowerBound ? this.lowerEndpoint : "-∞");
        sb.append(',');
        sb.append(this.hasUpperBound ? this.upperEndpoint : "∞");
        sb.append(this.upperBoundType == boundType2 ? ']' : ')');
        return sb.toString();
    }
}
