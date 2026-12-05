package reactor.core.publisher;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Queue;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Supplier;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.reactivestreams.Subscription;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.core.scheduler.Schedulers;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class BlockingIterable<T> implements Iterable<T>, Scannable {
    public final CorePublisher<? extends T> a;
    public final int b;
    public final Supplier<Queue<T>> c;

    public static final class SubscriberIterator<T> implements InnerConsumer<T>, Iterator<T>, Runnable {
        public static final AtomicReferenceFieldUpdater<SubscriberIterator, Subscription> j = AtomicReferenceFieldUpdater.newUpdater(SubscriberIterator.class, Subscription.class, "g");
        public final Queue<T> a;
        public final int b;
        public final int c;
        public final Lock d;
        public final Condition e;
        public long f;
        public volatile Subscription g;
        public volatile boolean h;
        public Throwable i;

        public SubscriberIterator(Queue<T> queue, int i) {
            this.a = queue;
            this.b = i;
            this.c = Operators.t(i);
            ReentrantLock reentrantLock = new ReentrantLock();
            this.d = reentrantLock;
            this.e = reentrantLock.newCondition();
        }

        public void b() {
            this.d.lock();
            try {
                this.e.signalAll();
            } finally {
                this.d.unlock();
            }
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return Context.empty();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (Schedulers.isInNonBlockingThread()) {
                throw new IllegalStateException("Iterating over a toIterable() / toStream() is blocking, which is not supported in thread " + Thread.currentThread().getName());
            }
            while (true) {
                boolean z = this.h;
                boolean zIsEmpty = this.a.isEmpty();
                if (z) {
                    Throwable th = this.i;
                    if (th != null) {
                        throw Exceptions.propagate(th);
                    }
                    if (zIsEmpty) {
                        return false;
                    }
                }
                if (!zIsEmpty) {
                    return true;
                }
                this.d.lock();
                while (!this.h && this.a.isEmpty()) {
                    try {
                        try {
                            this.e.await();
                        } catch (InterruptedException e) {
                            run();
                            Thread.currentThread().interrupt();
                            throw Exceptions.propagate(e);
                        }
                    } catch (Throwable th2) {
                        this.d.unlock();
                        throw th2;
                    }
                }
                this.d.unlock();
            }
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tPoll = this.a.poll();
            if (tPoll == null) {
                run();
                throw new IllegalStateException("Queue is empty: Expected one element to be available from the Reactive Streams source.");
            }
            long j2 = this.f + 1;
            if (j2 == this.c) {
                this.f = 0L;
                this.g.request(j2);
            } else {
                this.f = j2;
            }
            return tPoll;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.h = true;
            b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.i = th;
            this.h = true;
            b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.a.offer(t)) {
                b();
            } else {
                Operators.terminate(j, this);
                onError(Operators.onOperatorError(null, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), t, currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(j, this, subscription)) {
                subscription.request(Operators.v(this.b));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Operators.terminate(j, this);
            b();
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.h);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.g == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.b);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.i;
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public BlockingIterable(CorePublisher<? extends T> corePublisher, int i, Supplier<Queue<T>> supplier) {
        if (i <= 0) {
            throw new IllegalArgumentException("batchSize > 0 required but it was " + i);
        }
        Objects.requireNonNull(corePublisher, "source");
        this.a = corePublisher;
        this.b = i;
        Objects.requireNonNull(supplier, "queueSupplier");
        this.c = supplier;
    }

    public SubscriberIterator<T> b() {
        try {
            Queue<T> queue = this.c.get();
            Objects.requireNonNull(queue, "The queueSupplier returned a null queue");
            return new SubscriberIterator<>(queue, this.b);
        } catch (Throwable th) {
            throw Exceptions.propagate(th);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        SubscriberIterator<T> subscriberIteratorB = b();
        this.a.subscribe((CoreSubscriber<? super Object>) subscriberIteratorB);
        return subscriberIteratorB;
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(Math.min(Integer.MAX_VALUE, this.b));
        }
        if (attr == Scannable.Attr.PARENT) {
            return this.a;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // java.lang.Iterable
    public Spliterator<T> spliterator() {
        return stream().spliterator();
    }

    public Stream<T> stream() {
        SubscriberIterator<T> subscriberIteratorB = b();
        this.a.subscribe((CoreSubscriber<? super Object>) subscriberIteratorB);
        return (Stream) StreamSupport.stream(Spliterators.spliteratorUnknownSize(subscriberIteratorB, 0), false).onClose(subscriberIteratorB);
    }
}
