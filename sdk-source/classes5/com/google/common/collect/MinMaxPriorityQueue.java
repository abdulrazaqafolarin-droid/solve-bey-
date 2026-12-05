package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.j2objc.annotations.Weak;
import com.google.protobuf.Reader;
import java.util.AbstractQueue;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Queue;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class MinMaxPriorityQueue<E> extends AbstractQueue<E> {
    public final MinMaxPriorityQueue<E>.Heap a;
    public final MinMaxPriorityQueue<E>.Heap b;

    @VisibleForTesting
    public final int c;
    public Object[] d;
    public int e;
    public int f;

    public static final class Builder<B> {
        public final Comparator<B> a;
        public int b;
        public int c;

        public final <T extends B> Ordering<T> c() {
            return Ordering.from(this.a);
        }

        public <T extends B> MinMaxPriorityQueue<T> create() {
            return create(Collections.emptySet());
        }

        @CanIgnoreReturnValue
        public Builder<B> expectedSize(int i) {
            Preconditions.checkArgument(i >= 0);
            this.b = i;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder<B> maximumSize(int i) {
            Preconditions.checkArgument(i > 0);
            this.c = i;
            return this;
        }

        public Builder(Comparator<B> comparator) {
            this.b = -1;
            this.c = Reader.READ_DONE;
            this.a = (Comparator) Preconditions.checkNotNull(comparator);
        }

        public <T extends B> MinMaxPriorityQueue<T> create(Iterable<? extends T> iterable) {
            MinMaxPriorityQueue<T> minMaxPriorityQueue = new MinMaxPriorityQueue<>(this, MinMaxPriorityQueue.k(this.b, this.c, iterable));
            Iterator<? extends T> it = iterable.iterator();
            while (it.hasNext()) {
                minMaxPriorityQueue.offer(it.next());
            }
            return minMaxPriorityQueue;
        }
    }

    public class Heap {
        public final Ordering<E> a;

        @Weak
        public MinMaxPriorityQueue<E>.Heap b;

        public Heap(Ordering<E> ordering) {
            this.a = ordering;
        }

        public void a(int i, E e) {
            Heap heap;
            int iE = e(i, e);
            if (iE == i) {
                iE = i;
                heap = this;
            } else {
                heap = this.b;
            }
            heap.b(iE, e);
        }

        @CanIgnoreReturnValue
        public int b(int i, E e) {
            while (i > 2) {
                int iJ = j(i);
                Object objF = MinMaxPriorityQueue.this.f(iJ);
                if (this.a.compare((E) objF, e) <= 0) {
                    break;
                }
                MinMaxPriorityQueue.this.d[i] = objF;
                i = iJ;
            }
            MinMaxPriorityQueue.this.d[i] = e;
            return i;
        }

        public int c(int i, int i2) {
            return this.a.compare((E) MinMaxPriorityQueue.this.f(i), (E) MinMaxPriorityQueue.this.f(i2));
        }

        public int d(int i, E e) {
            int iH = h(i);
            if (iH <= 0 || this.a.compare((E) MinMaxPriorityQueue.this.f(iH), e) >= 0) {
                return e(i, e);
            }
            MinMaxPriorityQueue.this.d[i] = MinMaxPriorityQueue.this.f(iH);
            MinMaxPriorityQueue.this.d[iH] = e;
            return iH;
        }

        public int e(int i, E e) {
            int iM;
            if (i == 0) {
                MinMaxPriorityQueue.this.d[0] = e;
                return 0;
            }
            int iL = l(i);
            Object objF = MinMaxPriorityQueue.this.f(iL);
            if (iL != 0 && (iM = m(l(iL))) != iL && k(iM) >= MinMaxPriorityQueue.this.e) {
                Object objF2 = MinMaxPriorityQueue.this.f(iM);
                if (this.a.compare((E) objF2, (E) objF) < 0) {
                    iL = iM;
                    objF = objF2;
                }
            }
            if (this.a.compare((E) objF, e) >= 0) {
                MinMaxPriorityQueue.this.d[i] = e;
                return i;
            }
            MinMaxPriorityQueue.this.d[i] = objF;
            MinMaxPriorityQueue.this.d[iL] = e;
            return iL;
        }

        public int f(int i) {
            while (true) {
                int i2 = i(i);
                if (i2 <= 0) {
                    return i;
                }
                MinMaxPriorityQueue.this.d[i] = MinMaxPriorityQueue.this.f(i2);
                i = i2;
            }
        }

        public int g(int i, int i2) {
            if (i >= MinMaxPriorityQueue.this.e) {
                return -1;
            }
            Preconditions.checkState(i > 0);
            int iMin = Math.min(i, MinMaxPriorityQueue.this.e - i2) + i2;
            for (int i3 = i + 1; i3 < iMin; i3++) {
                if (c(i3, i) < 0) {
                    i = i3;
                }
            }
            return i;
        }

        public int h(int i) {
            return g(k(i), 2);
        }

        public int i(int i) {
            int iK = k(i);
            if (iK < 0) {
                return -1;
            }
            return g(k(iK), 4);
        }

        public final int j(int i) {
            return l(l(i));
        }

        public final int k(int i) {
            return (i * 2) + 1;
        }

        public final int l(int i) {
            return (i - 1) / 2;
        }

        public final int m(int i) {
            return (i * 2) + 2;
        }

        public int n(E e) {
            int iM;
            int iL = l(MinMaxPriorityQueue.this.e);
            if (iL != 0 && (iM = m(l(iL))) != iL && k(iM) >= MinMaxPriorityQueue.this.e) {
                Object objF = MinMaxPriorityQueue.this.f(iM);
                if (this.a.compare((E) objF, e) < 0) {
                    MinMaxPriorityQueue.this.d[iM] = e;
                    MinMaxPriorityQueue.this.d[MinMaxPriorityQueue.this.e] = objF;
                    return iM;
                }
            }
            return MinMaxPriorityQueue.this.e;
        }

        @CheckForNull
        public MoveDesc<E> o(int i, int i2, E e) {
            int iD = d(i2, e);
            if (iD == i2) {
                return null;
            }
            Object objF = iD < i ? MinMaxPriorityQueue.this.f(i) : MinMaxPriorityQueue.this.f(l(i));
            if (this.b.b(iD, e) < i) {
                return new MoveDesc<>(e, objF);
            }
            return null;
        }
    }

    public static class MoveDesc<E> {
        public final E a;
        public final E b;

        public MoveDesc(E e, E e2) {
            this.a = e;
            this.b = e2;
        }
    }

    public class QueueIterator implements Iterator<E> {
        public int a;
        public int b;
        public int c;

        @CheckForNull
        public Queue<E> d;

        @CheckForNull
        public List<E> e;

        @CheckForNull
        public E f;
        public boolean g;

        public QueueIterator() {
            this.a = -1;
            this.b = -1;
            this.c = MinMaxPriorityQueue.this.f;
        }

        public final void a() {
            if (MinMaxPriorityQueue.this.f != this.c) {
                throw new ConcurrentModificationException();
            }
        }

        public final boolean b(Iterable<E> iterable, E e) {
            Iterator<E> it = iterable.iterator();
            while (it.hasNext()) {
                if (it.next() == e) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void c(int i) {
            if (this.b < i) {
                if (this.e != null) {
                    while (i < MinMaxPriorityQueue.this.size() && b(this.e, MinMaxPriorityQueue.this.f(i))) {
                        i++;
                    }
                }
                this.b = i;
            }
        }

        public final boolean d(Object obj) {
            for (int i = 0; i < MinMaxPriorityQueue.this.e; i++) {
                if (MinMaxPriorityQueue.this.d[i] == obj) {
                    MinMaxPriorityQueue.this.q(i);
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            c(this.a + 1);
            if (this.b < MinMaxPriorityQueue.this.size()) {
                return true;
            }
            Queue<E> queue = this.d;
            return (queue == null || queue.isEmpty()) ? false : true;
        }

        @Override // java.util.Iterator
        public E next() {
            a();
            c(this.a + 1);
            if (this.b < MinMaxPriorityQueue.this.size()) {
                int i = this.b;
                this.a = i;
                this.g = true;
                return (E) MinMaxPriorityQueue.this.f(i);
            }
            if (this.d != null) {
                this.a = MinMaxPriorityQueue.this.size();
                E ePoll = this.d.poll();
                this.f = ePoll;
                if (ePoll != null) {
                    this.g = true;
                    return ePoll;
                }
            }
            throw new NoSuchElementException("iterator moved past last element in queue.");
        }

        @Override // java.util.Iterator
        public void remove() {
            CollectPreconditions.e(this.g);
            a();
            this.g = false;
            this.c++;
            if (this.a >= MinMaxPriorityQueue.this.size()) {
                E e = this.f;
                Objects.requireNonNull(e);
                Preconditions.checkState(d(e));
                this.f = null;
                return;
            }
            MoveDesc<E> moveDescQ = MinMaxPriorityQueue.this.q(this.a);
            if (moveDescQ != null) {
                if (this.d == null || this.e == null) {
                    this.d = new ArrayDeque();
                    this.e = new ArrayList(3);
                }
                if (!b(this.e, moveDescQ.a)) {
                    this.d.add(moveDescQ.a);
                }
                if (!b(this.d, moveDescQ.b)) {
                    this.e.add(moveDescQ.b);
                }
            }
            this.a--;
            this.b--;
        }
    }

    public static <E extends Comparable<E>> MinMaxPriorityQueue<E> create() {
        return new Builder(Ordering.natural()).create();
    }

    public static int e(int i, int i2) {
        return Math.min(i - 1, i2) + 1;
    }

    public static Builder<Comparable> expectedSize(int i) {
        return new Builder(Ordering.natural()).expectedSize(i);
    }

    @VisibleForTesting
    public static int k(int i, int i2, Iterable<?> iterable) {
        if (i == -1) {
            i = 11;
        }
        if (iterable instanceof Collection) {
            i = Math.max(i, ((Collection) iterable).size());
        }
        return e(i, i2);
    }

    @VisibleForTesting
    public static boolean m(int i) {
        int i2 = ~(~(i + 1));
        Preconditions.checkState(i2 > 0, "negative index");
        return (1431655765 & i2) > (i2 & (-1431655766));
    }

    public static Builder<Comparable> maximumSize(int i) {
        return new Builder(Ordering.natural()).maximumSize(i);
    }

    public static <B> Builder<B> orderedBy(Comparator<B> comparator) {
        return new Builder<>(comparator);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    @CanIgnoreReturnValue
    public boolean add(E e) {
        offer(e);
        return true;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    @CanIgnoreReturnValue
    public boolean addAll(Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            offer(it.next());
            z = true;
        }
        return z;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        for (int i = 0; i < this.e; i++) {
            this.d[i] = null;
        }
        this.e = 0;
    }

    public Comparator<? super E> comparator() {
        return this.a.a;
    }

    public final int d() {
        int length = this.d.length;
        return e(length < 64 ? (length + 1) * 2 : IntMath.checkedMultiply(length / 2, 3), this.c);
    }

    public E f(int i) {
        E e = (E) this.d[i];
        Objects.requireNonNull(e);
        return e;
    }

    @CheckForNull
    public final MoveDesc<E> g(int i, E e) {
        MinMaxPriorityQueue<E>.Heap heapJ = j(i);
        int iF = heapJ.f(i);
        int iB = heapJ.b(iF, e);
        if (iB == iF) {
            return heapJ.o(i, iF, e);
        }
        if (iB < i) {
            return new MoveDesc<>(e, f(i));
        }
        return null;
    }

    public final int h() {
        int i = this.e;
        if (i != 1) {
            return (i == 2 || this.b.c(1, 2) <= 0) ? 1 : 2;
        }
        return 0;
    }

    public final void i() {
        if (this.e > this.d.length) {
            Object[] objArr = new Object[d()];
            Object[] objArr2 = this.d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.d = objArr;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new QueueIterator();
    }

    public final MinMaxPriorityQueue<E>.Heap j(int i) {
        return m(i) ? this.a : this.b;
    }

    @Override // java.util.Queue
    @CanIgnoreReturnValue
    public boolean offer(E e) {
        Preconditions.checkNotNull(e);
        this.f++;
        int i = this.e;
        this.e = i + 1;
        i();
        j(i).a(i, e);
        return this.e <= this.c || pollLast() != e;
    }

    public final E p(int i) {
        E eF = f(i);
        q(i);
        return eF;
    }

    @Override // java.util.Queue
    @CheckForNull
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return f(0);
    }

    @CheckForNull
    public E peekFirst() {
        return peek();
    }

    @CheckForNull
    public E peekLast() {
        if (isEmpty()) {
            return null;
        }
        return f(h());
    }

    @Override // java.util.Queue
    @CanIgnoreReturnValue
    @CheckForNull
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        return p(0);
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public E pollFirst() {
        return poll();
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public E pollLast() {
        if (isEmpty()) {
            return null;
        }
        return p(h());
    }

    @VisibleForTesting
    @CanIgnoreReturnValue
    @CheckForNull
    public MoveDesc<E> q(int i) {
        Preconditions.checkPositionIndex(i, this.e);
        this.f++;
        int i2 = this.e - 1;
        this.e = i2;
        if (i2 == i) {
            this.d[i2] = null;
            return null;
        }
        E eF = f(i2);
        int iN = j(this.e).n(eF);
        if (iN == i) {
            this.d[this.e] = null;
            return null;
        }
        E eF2 = f(this.e);
        this.d[this.e] = null;
        MoveDesc<E> moveDescG = g(i, eF2);
        if (iN < i) {
            return moveDescG == null ? new MoveDesc<>(eF, eF2) : new MoveDesc<>(eF, moveDescG.b);
        }
        return moveDescG;
    }

    @CanIgnoreReturnValue
    public E removeFirst() {
        return remove();
    }

    @CanIgnoreReturnValue
    public E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return p(h());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @J2ktIncompatible
    public Object[] toArray() {
        int i = this.e;
        Object[] objArr = new Object[i];
        System.arraycopy(this.d, 0, objArr, 0, i);
        return objArr;
    }

    public MinMaxPriorityQueue(Builder<? super E> builder, int i) {
        Ordering orderingC = builder.c();
        MinMaxPriorityQueue<E>.Heap heap = new Heap(orderingC);
        this.a = heap;
        MinMaxPriorityQueue<E>.Heap heap2 = new Heap(orderingC.reverse());
        this.b = heap2;
        heap.b = heap2;
        heap2.b = heap;
        this.c = builder.c;
        this.d = new Object[i];
    }

    public static <E extends Comparable<E>> MinMaxPriorityQueue<E> create(Iterable<? extends E> iterable) {
        return new Builder(Ordering.natural()).create(iterable);
    }
}
