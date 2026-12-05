package reactor.util.concurrent;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.BiPredicate;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class SpscLinkedArrayQueue<T> extends AbstractQueue<T> implements BiPredicate<T, T> {
    public static final AtomicLongFieldUpdater<SpscLinkedArrayQueue> f = AtomicLongFieldUpdater.newUpdater(SpscLinkedArrayQueue.class, "b");
    public static final AtomicLongFieldUpdater<SpscLinkedArrayQueue> g = AtomicLongFieldUpdater.newUpdater(SpscLinkedArrayQueue.class, "d");
    public static final Object h = new Object();
    public final int a;
    public volatile long b;
    public AtomicReferenceArray<Object> c;
    public volatile long d;
    public AtomicReferenceArray<Object> e;

    public SpscLinkedArrayQueue(int i) {
        int iCeilingNextPowerOfTwo = Queues.ceilingNextPowerOfTwo(Math.max(8, i));
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iCeilingNextPowerOfTwo + 1);
        this.e = atomicReferenceArray;
        this.c = atomicReferenceArray;
        this.a = iCeilingNextPowerOfTwo - 1;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.b == this.d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Queue
    public boolean offer(T t) {
        Objects.requireNonNull(t);
        long j = this.b;
        AtomicReferenceArray<Object> atomicReferenceArray = this.c;
        int i = this.a;
        long j2 = 1 + j;
        if (atomicReferenceArray.get(((int) j2) & i) != null) {
            int i2 = ((int) j) & i;
            AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(i + 2);
            this.c = atomicReferenceArray2;
            atomicReferenceArray2.lazySet(i2, t);
            atomicReferenceArray.lazySet(i + 1, atomicReferenceArray2);
            atomicReferenceArray.lazySet(i2, h);
            f.lazySet(this, j2);
        } else {
            atomicReferenceArray.lazySet(((int) j) & i, t);
            f.lazySet(this, j2);
        }
        return true;
    }

    @Override // java.util.Queue
    @Nullable
    public T peek() {
        long j = this.d;
        AtomicReferenceArray<Object> atomicReferenceArray = this.e;
        int i = this.a;
        int i2 = ((int) j) & i;
        T t = (T) atomicReferenceArray.get(i2);
        if (t == null) {
            return null;
        }
        return t == h ? (T) ((AtomicReferenceArray) atomicReferenceArray.get(i + 1)).get(i2) : t;
    }

    @Override // java.util.Queue
    @Nullable
    public T poll() {
        long j = this.d;
        AtomicReferenceArray<Object> atomicReferenceArray = this.e;
        int i = this.a;
        int i2 = ((int) j) & i;
        T t = (T) atomicReferenceArray.get(i2);
        if (t == null) {
            return null;
        }
        if (t == h) {
            int i3 = i + 1;
            AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i3);
            atomicReferenceArray.lazySet(i3, null);
            Object obj = atomicReferenceArray2.get(i2);
            this.e = atomicReferenceArray2;
            t = (T) obj;
            atomicReferenceArray = atomicReferenceArray2;
        }
        atomicReferenceArray.lazySet(i2, null);
        g.lazySet(this, j + 1);
        return t;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        long j = this.d;
        while (true) {
            long j2 = this.b;
            long j3 = this.d;
            if (j == j3) {
                return (int) (j2 - j);
            }
            j = j3;
        }
    }

    @Override // java.util.function.BiPredicate
    public boolean test(T t, T t2) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.c;
        long j = this.b;
        int i = this.a;
        long j2 = 2 + j;
        if (atomicReferenceArray.get(((int) j2) & i) != null) {
            AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(i + 2);
            this.c = atomicReferenceArray2;
            int i2 = ((int) j) & i;
            atomicReferenceArray2.lazySet(i2 + 1, t2);
            atomicReferenceArray2.lazySet(i2, t);
            atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
            atomicReferenceArray.lazySet(i2, h);
            f.lazySet(this, j2);
        } else {
            int i3 = ((int) j) & i;
            atomicReferenceArray.lazySet(i3 + 1, t2);
            atomicReferenceArray.lazySet(i3, t);
            f.lazySet(this, j2);
        }
        return true;
    }
}
