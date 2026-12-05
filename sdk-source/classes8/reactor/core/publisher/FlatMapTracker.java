package reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: FluxFlatMap.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
abstract class FlatMapTracker<T> {
    public static final AtomicIntegerFieldUpdater<FlatMapTracker> f = AtomicIntegerFieldUpdater.newUpdater(FlatMapTracker.class, "e");
    public static final int[] g = new int[0];
    public volatile T[] a = b();
    public int[] b = g;
    public long c;
    public long d;
    public volatile int e;

    public final boolean H() {
        return this.e == 0;
    }

    public abstract T[] I(int i);

    public void J(int i) {
        int[] iArr = this.b;
        int length = iArr.length - 1;
        long j = this.c;
        iArr[length & ((int) j)] = i;
        this.c = j + 1;
    }

    public int K() {
        int[] iArr = this.b;
        int length = iArr.length - 1;
        long j = this.d;
        if (this.c == j) {
            return -1;
        }
        int i = length & ((int) j);
        this.d = j + 1;
        return iArr[i];
    }

    public final void L(int i) {
        synchronized (this) {
            try {
                T[] tArr = this.a;
                if (tArr != N()) {
                    tArr[i] = null;
                    J(i);
                    f.lazySet(this, this.e - 1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void M(T t, int i);

    public abstract T[] N();

    public final void O() {
        T[] tArrN = N();
        synchronized (this) {
            try {
                T[] tArr = this.a;
                if (tArr == tArrN) {
                    return;
                }
                f.lazySet(this, 0);
                this.b = null;
                this.a = tArrN;
                for (T t : tArr) {
                    if (t != null) {
                        P(t);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void P(T t);

    public final boolean add(T t) {
        if (this.a == N()) {
            return false;
        }
        synchronized (this) {
            try {
                T[] tArr = this.a;
                if (tArr == N()) {
                    return false;
                }
                int iK = K();
                if (iK < 0) {
                    iK = tArr.length;
                    T[] tArrI = iK != 0 ? I(iK << 1) : I(4);
                    System.arraycopy(tArr, 0, tArrI, 0, iK);
                    this.a = tArrI;
                    int length = tArrI.length;
                    int[] iArr = new int[length];
                    int i = iK + 1;
                    for (int i2 = i; i2 < length; i2++) {
                        iArr[i2] = i2;
                    }
                    this.b = iArr;
                    this.d = i;
                    this.c = length;
                    tArr = tArrI;
                }
                M(t, iK);
                AtomicIntegerFieldUpdater<FlatMapTracker> atomicIntegerFieldUpdater = f;
                atomicIntegerFieldUpdater.lazySet(this, this.e);
                tArr[iK] = t;
                atomicIntegerFieldUpdater.lazySet(this, this.e + 1);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract T[] b();

    public final T[] u() {
        return this.a;
    }
}
