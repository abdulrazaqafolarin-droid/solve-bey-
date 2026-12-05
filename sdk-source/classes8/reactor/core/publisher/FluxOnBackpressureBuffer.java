package reactor.core.publisher;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.Consumer;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxOnBackpressureBuffer<O> extends InternalFluxOperator<O, O> implements Fuseable {
    public final Consumer<? super O> h;
    public final int i;
    public final boolean j;

    public static final class BackpressureBufferSubscriber<T> implements Fuseable.QueueSubscription<T>, InnerOperator<T, T> {
        public static final AtomicIntegerFieldUpdater<BackpressureBufferSubscriber> n = AtomicIntegerFieldUpdater.newUpdater(BackpressureBufferSubscriber.class, "k");
        public static final AtomicIntegerFieldUpdater<BackpressureBufferSubscriber> o = AtomicIntegerFieldUpdater.newUpdater(BackpressureBufferSubscriber.class, "l");
        public static final AtomicLongFieldUpdater<BackpressureBufferSubscriber> p = AtomicLongFieldUpdater.newUpdater(BackpressureBufferSubscriber.class, "m");
        public final CoreSubscriber<? super T> a;
        public final Context b;
        public final Queue<T> c;
        public final int d;
        public final Consumer<? super T> e;
        public Subscription f;
        public volatile boolean g;
        public volatile boolean h;
        public volatile boolean i;
        public Throwable j;
        public volatile int k;
        public volatile int l;
        public volatile long m;

        public BackpressureBufferSubscriber(CoreSubscriber<? super T> coreSubscriber, int i, boolean z, @Nullable Consumer<? super T> consumer) {
            this.a = coreSubscriber;
            this.b = coreSubscriber.currentContext();
            this.e = consumer;
            Queue<T> queue = z ? (Queue) Queues.unbounded(i).get() : (Queue) Queues.get(i).get();
            if (z || Queues.capacity(queue) <= i) {
                this.d = Integer.MAX_VALUE;
            } else {
                this.d = i;
            }
            this.c = queue;
        }

        public void H(Subscriber<? super T> subscriber) {
            int iAddAndGet = 1;
            while (!this.g) {
                boolean z = this.i;
                subscriber.onNext(null);
                if (z) {
                    Throwable th = this.j;
                    if (th != null) {
                        subscriber.onError(th);
                        return;
                    } else {
                        subscriber.onComplete();
                        return;
                    }
                }
                iAddAndGet = n.addAndGet(this, -iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            clear();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void I(Subscriber<? super T> subscriber) {
            Queue<T> queue = this.c;
            int iAddAndGet = 1;
            do {
                long j = this.m;
                long j2 = 0;
                while (j != j2) {
                    boolean z = this.i;
                    T tPoll = queue.poll();
                    boolean z2 = tPoll == 0;
                    if (b(z, z2, subscriber, tPoll)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    subscriber.onNext(tPoll);
                    j2++;
                }
                if (j == j2 && b(this.i, queue.isEmpty(), subscriber, null)) {
                    return;
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    p.addAndGet(this, -j2);
                }
                iAddAndGet = n.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public boolean b(boolean z, boolean z2, Subscriber<? super T> subscriber, @Nullable T t) {
            if (this.g) {
                this.f.cancel();
                Operators.onDiscard(t, this.b);
                Operators.onDiscardQueueWithClear(this.c, this.b, null);
                return true;
            }
            if (!z || !z2) {
                return false;
            }
            Throwable th = this.j;
            if (th != null) {
                subscriber.onError(th);
            } else {
                subscriber.onComplete();
            }
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.g) {
                return;
            }
            this.g = true;
            this.f.cancel();
            if (n.getAndIncrement(this) != 0 || this.h) {
                return;
            }
            Operators.onDiscardQueueWithClear(this.c, this.b, null);
        }

        @Override // java.util.Collection
        public void clear() {
            if (o.getAndIncrement(this) != 0) {
                return;
            }
            int iAddAndGet = 1;
            while (true) {
                Operators.onDiscardQueueWithClear(this.c, this.b, null);
                int i = this.l;
                if (iAddAndGet == i) {
                    iAddAndGet = o.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.c.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.i) {
                return;
            }
            this.i = true;
            u(null);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.i) {
                Operators.onErrorDropped(th, this.b);
                return;
            }
            this.j = th;
            this.i = true;
            u(null);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.i) {
                Operators.onNextDropped(t, this.b);
                return;
            }
            if (this.g) {
                Operators.onDiscard(t, this.b);
            }
            if ((this.d == Integer.MAX_VALUE || this.c.size() < this.d) && this.c.offer(t)) {
                u(t);
                return;
            }
            Throwable thOnOperatorError = Operators.onOperatorError(this.f, Exceptions.failWithOverflow(), t, this.b);
            Consumer<? super T> consumer = this.e;
            if (consumer != null) {
                try {
                    consumer.accept(t);
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    thOnOperatorError.initCause(th);
                }
            }
            Operators.onDiscard(t, this.b);
            onError(thOnOperatorError);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.f, subscription)) {
                this.f = subscription;
                this.a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            return this.c.poll();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(p, this, j);
                u(null);
            }
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.h = true;
            return 2;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.f;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.m);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.i && this.c.isEmpty());
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.g);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.c.size());
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.j;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (attr == Scannable.Attr.DELAY_ERROR) {
                return Boolean.TRUE;
            }
            if (attr != Scannable.Attr.CAPACITY) {
                return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
            }
            int iCapacity = this.d;
            if (iCapacity == Integer.MAX_VALUE) {
                iCapacity = Queues.capacity(this.c);
            }
            return Integer.valueOf(iCapacity);
        }

        @Override // java.util.Collection
        public int size() {
            return this.c.size();
        }

        public void u(@Nullable T t) {
            if (n.getAndIncrement(this) != 0) {
                if (t == null || !this.g) {
                    return;
                }
                Operators.onDiscard(t, this.a.currentContext());
                return;
            }
            int iAddAndGet = 1;
            do {
                CoreSubscriber<? super T> coreSubscriber = this.a;
                if (coreSubscriber != null) {
                    if (this.h) {
                        H(coreSubscriber);
                        return;
                    } else {
                        I(coreSubscriber);
                        return;
                    }
                }
                iAddAndGet = n.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    public FluxOnBackpressureBuffer(Flux<? extends O> flux, int i, boolean z, @Nullable Consumer<? super O> consumer) {
        super(flux);
        if (i < 1) {
            throw new IllegalArgumentException("Buffer Size must be strictly positive");
        }
        this.i = i;
        this.j = z;
        this.h = consumer;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super O> u(CoreSubscriber<? super O> coreSubscriber) {
        return new BackpressureBufferSubscriber(coreSubscriber, this.i, this.j, this.h);
    }
}
