package reactor.util.concurrent;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import reactor.core.publisher.Hooks;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public final class Queues {
    public static final int CAPACITY_UNSURE = Integer.MIN_VALUE;
    public static final int XS_BUFFER_SIZE = Math.max(8, Integer.parseInt(System.getProperty("reactor.bufferSize.x", "32")));
    public static final int SMALL_BUFFER_SIZE = Math.max(16, Integer.parseInt(System.getProperty("reactor.bufferSize.small", "256")));
    public static final Supplier a = new Supplier() { // from class: reactor.util.concurrent.a
        @Override // java.util.function.Supplier
        public final Object get() {
            return Queues.k();
        }
    };
    public static final Supplier b = new Supplier() { // from class: reactor.util.concurrent.b
        @Override // java.util.function.Supplier
        public final Object get() {
            return Queues.l();
        }
    };
    public static final Supplier c = new Supplier() { // from class: reactor.util.concurrent.c
        @Override // java.util.function.Supplier
        public final Object get() {
            return Queues.m();
        }
    };
    public static final Supplier d = new Supplier() { // from class: reactor.util.concurrent.d
        @Override // java.util.function.Supplier
        public final Object get() {
            return Queues.n();
        }
    };
    public static final Supplier e = new Supplier() { // from class: reactor.util.concurrent.e
        @Override // java.util.function.Supplier
        public final Object get() {
            return Queues.o();
        }
    };
    public static final Supplier f = new Supplier() { // from class: reactor.util.concurrent.f
        @Override // java.util.function.Supplier
        public final Object get() {
            return Queues.p();
        }
    };

    public static final class OneQueue<T> extends AtomicReference<T> implements Queue<T> {
        private static final long serialVersionUID = -6079491923525372331L;

        @Override // java.util.Queue, java.util.Collection
        public boolean add(T t) {
            while (!offer(t)) {
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends T> collection) {
            return false;
        }

        @Override // java.util.Collection
        public void clear() {
            set(null);
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return Objects.equals(get(), obj);
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return false;
        }

        @Override // java.util.Queue
        public T element() {
            return get();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return get() == null;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<T> iterator() {
            return new QueueIterator(this);
        }

        @Override // java.util.Queue
        public boolean offer(T t) {
            if (get() != null) {
                return false;
            }
            lazySet(t);
            return true;
        }

        @Override // java.util.Queue
        @Nullable
        public T peek() {
            return get();
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            T t = get();
            if (t != null) {
                lazySet(null);
            }
            return t;
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            return false;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return false;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return false;
        }

        @Override // java.util.Collection
        public int size() {
            return get() == null ? 0 : 1;
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            T t = get();
            return t == null ? new Object[0] : new Object[]{t};
        }

        @Override // java.util.Queue
        public T remove() {
            return getAndSet(null);
        }

        @Override // java.util.Collection
        public <T1> T1[] toArray(T1[] t1Arr) {
            int size = size();
            if (t1Arr.length < size) {
                t1Arr = (T1[]) ((Object[]) Array.newInstance(t1Arr.getClass().getComponentType(), size));
            }
            if (size == 1) {
                t1Arr[0] = get();
            }
            if (t1Arr.length > size) {
                t1Arr[size] = null;
            }
            return t1Arr;
        }
    }

    public static final class QueueIterator<T> implements Iterator<T> {
        public final Queue<T> a;

        public QueueIterator(Queue<T> queue) {
            this.a = queue;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.a.isEmpty();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.a.poll();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.a.remove();
        }
    }

    public static final class ZeroQueue<T> implements Queue<T>, Serializable {
        private static final long serialVersionUID = -8876883675795156827L;

        @Override // java.util.Queue, java.util.Collection
        public boolean add(T t) {
            return false;
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends T> collection) {
            return false;
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return false;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return false;
        }

        @Override // java.util.Queue
        public T element() {
            throw new NoSuchElementException("immutable empty queue");
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return true;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<T> iterator() {
            return Collections.emptyIterator();
        }

        @Override // java.util.Queue
        public boolean offer(T t) {
            return false;
        }

        @Override // java.util.Queue
        @Nullable
        public T peek() {
            return null;
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            return null;
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            return false;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return false;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return false;
        }

        @Override // java.util.Collection
        public int size() {
            return 0;
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return new Object[0];
        }

        @Override // java.util.Queue
        public T remove() {
            throw new NoSuchElementException("immutable empty queue");
        }

        @Override // java.util.Collection
        public <T1> T1[] toArray(T1[] t1Arr) {
            if (t1Arr.length > 0) {
                t1Arr[0] = null;
            }
            return t1Arr;
        }

        @Override // java.util.Collection
        public void clear() {
        }
    }

    public static final int capacity(Queue queue) {
        if (queue instanceof ZeroQueue) {
            return 0;
        }
        if (queue instanceof OneQueue) {
            return 1;
        }
        if (queue instanceof SpscLinkedArrayQueue) {
            return Integer.MAX_VALUE;
        }
        if (queue instanceof SpscArrayQueue) {
            return ((SpscArrayQueue) queue).length();
        }
        if (queue instanceof MpscLinkedQueue) {
            return Integer.MAX_VALUE;
        }
        if (queue instanceof BlockingQueue) {
            return ((BlockingQueue) queue).remainingCapacity();
        }
        if (queue instanceof ConcurrentLinkedQueue) {
            return Integer.MAX_VALUE;
        }
        return CAPACITY_UNSURE;
    }

    public static int ceilingNextPowerOfTwo(int i) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
    }

    public static <T> Supplier<Queue<T>> empty() {
        return a;
    }

    public static <T> Supplier<Queue<T>> get(int i) {
        if (i == Integer.MAX_VALUE) {
            return e;
        }
        if (i == XS_BUFFER_SIZE) {
            return c;
        }
        if (i == SMALL_BUFFER_SIZE) {
            return d;
        }
        if (i == 1) {
            return b;
        }
        if (i == 0) {
            return a;
        }
        final int iMax = Math.max(8, i);
        return iMax > 10000000 ? e : new Supplier() { // from class: reactor.util.concurrent.h
            @Override // java.util.function.Supplier
            public final Object get() {
                return Queues.j(iMax);
            }
        };
    }

    public static boolean isPowerOfTwo(int i) {
        return Integer.bitCount(i) == 1;
    }

    public static /* synthetic */ Queue j(int i) {
        return Hooks.wrapQueue(new SpscArrayQueue(i));
    }

    public static /* synthetic */ Object k() {
        return Hooks.wrapQueue(new ZeroQueue());
    }

    public static /* synthetic */ Object l() {
        return Hooks.wrapQueue(new OneQueue());
    }

    public static /* synthetic */ Object m() {
        return Hooks.wrapQueue(new SpscArrayQueue(XS_BUFFER_SIZE));
    }

    public static /* synthetic */ Object n() {
        return Hooks.wrapQueue(new SpscArrayQueue(SMALL_BUFFER_SIZE));
    }

    public static /* synthetic */ Object o() {
        return Hooks.wrapQueue(new SpscLinkedArrayQueue(SMALL_BUFFER_SIZE));
    }

    public static <T> Supplier<Queue<T>> one() {
        return b;
    }

    public static /* synthetic */ Object p() {
        return Hooks.wrapQueue(new SpscLinkedArrayQueue(XS_BUFFER_SIZE));
    }

    public static /* synthetic */ Queue q(int i) {
        return Hooks.wrapQueue(new SpscLinkedArrayQueue(i));
    }

    public static /* synthetic */ Queue r() {
        return Hooks.wrapQueue(new MpscLinkedQueue());
    }

    public static <T> Supplier<Queue<T>> small() {
        return d;
    }

    public static <T> Supplier<Queue<T>> unbounded() {
        return e;
    }

    public static <T> Supplier<Queue<T>> unboundedMultiproducer() {
        return new Supplier() { // from class: reactor.util.concurrent.i
            @Override // java.util.function.Supplier
            public final Object get() {
                return Queues.r();
            }
        };
    }

    public static <T> Supplier<Queue<T>> xs() {
        return c;
    }

    public static <T> Supplier<Queue<T>> unbounded(final int i) {
        if (i == XS_BUFFER_SIZE) {
            return f;
        }
        return (i == Integer.MAX_VALUE || i == SMALL_BUFFER_SIZE) ? unbounded() : new Supplier() { // from class: reactor.util.concurrent.g
            @Override // java.util.function.Supplier
            public final Object get() {
                return Queues.q(i);
            }
        };
    }
}
