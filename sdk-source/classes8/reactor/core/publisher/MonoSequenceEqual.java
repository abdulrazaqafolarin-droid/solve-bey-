package reactor.core.publisher;

import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.BiPredicate;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoSequenceEqual<T> extends Mono<Boolean> implements SourceProducer<Boolean> {
    public final Publisher<? extends T> b;
    public final Publisher<? extends T> c;
    public final BiPredicate<? super T, ? super T> d;
    public final int e;

    public static final class EqualCoordinator<T> implements InnerProducer<Boolean> {
        public static final AtomicIntegerFieldUpdater<EqualCoordinator> l = AtomicIntegerFieldUpdater.newUpdater(EqualCoordinator.class, "h");
        public static final AtomicIntegerFieldUpdater<EqualCoordinator> m = AtomicIntegerFieldUpdater.newUpdater(EqualCoordinator.class, "k");
        public final CoreSubscriber<? super Boolean> a;
        public final BiPredicate<? super T, ? super T> b;
        public final Publisher<? extends T> c;
        public final Publisher<? extends T> d;
        public final EqualSubscriber<T> e;
        public final EqualSubscriber<T> f;
        public volatile boolean g;
        public volatile int h;
        public T i;
        public T j;
        public volatile int k;

        public EqualCoordinator(CoreSubscriber<? super Boolean> coreSubscriber, int i, Publisher<? extends T> publisher, Publisher<? extends T> publisher2, BiPredicate<? super T, ? super T> biPredicate) {
            this.a = coreSubscriber;
            this.c = publisher;
            this.d = publisher2;
            this.b = biPredicate;
            this.e = new EqualSubscriber<>(this, i);
            this.f = new EqualSubscriber<>(this, i);
        }

        /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
        public void H() {
            boolean z;
            Throwable th;
            Throwable th2;
            if (m.getAndIncrement(this) != 0) {
                return;
            }
            EqualSubscriber<T> equalSubscriber = this.e;
            Queue<T> queue = equalSubscriber.b;
            EqualSubscriber<T> equalSubscriber2 = this.f;
            Queue<T> queue2 = equalSubscriber2.b;
            int iAddAndGet = 1;
            do {
                long j = 0;
                do {
                    if (this.g) {
                        queue.clear();
                        queue2.clear();
                        return;
                    }
                    boolean z2 = equalSubscriber.d;
                    if (z2 && (th2 = equalSubscriber.e) != null) {
                        b(equalSubscriber, queue, equalSubscriber2, queue2);
                        this.a.onError(th2);
                        return;
                    }
                    boolean z3 = equalSubscriber2.d;
                    if (z3 && (th = equalSubscriber2.e) != null) {
                        b(equalSubscriber, queue, equalSubscriber2, queue2);
                        this.a.onError(th);
                        return;
                    }
                    if (this.i == null) {
                        this.i = queue.poll();
                    }
                    boolean z4 = this.i == null;
                    if (this.j == null) {
                        this.j = queue2.poll();
                    }
                    T t = this.j;
                    z = t == null;
                    if (z2 && z3 && z4 && z) {
                        this.a.onNext(Boolean.TRUE);
                        this.a.onComplete();
                        return;
                    }
                    if (z2 && z3 && z4 != z) {
                        b(equalSubscriber, queue, equalSubscriber2, queue2);
                        this.a.onNext(Boolean.FALSE);
                        this.a.onComplete();
                        return;
                    }
                    if (!z4 && !z) {
                        try {
                            if (!this.b.test(this.i, t)) {
                                b(equalSubscriber, queue, equalSubscriber2, queue2);
                                this.a.onNext(Boolean.FALSE);
                                this.a.onComplete();
                                return;
                            } else {
                                j++;
                                this.i = null;
                                this.j = null;
                            }
                        } catch (Throwable th3) {
                            Exceptions.throwIfFatal(th3);
                            b(equalSubscriber, queue, equalSubscriber2, queue2);
                            CoreSubscriber<? super Boolean> coreSubscriber = this.a;
                            coreSubscriber.onError(Operators.onOperatorError(th3, coreSubscriber.currentContext()));
                            return;
                        }
                    }
                    if (!z4) {
                    }
                    if (j != 0) {
                        equalSubscriber.f.request(j);
                        equalSubscriber2.f.request(j);
                    }
                    iAddAndGet = m.addAndGet(this, -iAddAndGet);
                } while (!z);
                if (j != 0) {
                    equalSubscriber.f.request(j);
                    equalSubscriber2.f.request(j);
                }
                iAddAndGet = m.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void I() {
            if (l.compareAndSet(this, 0, 1)) {
                this.c.subscribe(this.e);
                this.d.subscribe(this.f);
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super Boolean> actual() {
            return this.a;
        }

        public void b(EqualSubscriber<T> equalSubscriber, Queue<T> queue, EqualSubscriber<T> equalSubscriber2, Queue<T> queue2) {
            this.g = true;
            u(equalSubscriber);
            queue.clear();
            u(equalSubscriber2);
            queue2.clear();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.g) {
                return;
            }
            this.g = true;
            u(this.e);
            u(this.f);
            if (m.getAndIncrement(this) == 0) {
                this.e.b.clear();
                this.f.b.clear();
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) new EqualSubscriber[]{this.e, this.f});
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j) && l.compareAndSet(this, 0, 1)) {
                this.c.subscribe(this.e);
                this.d.subscribe(this.f);
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.g);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u(EqualSubscriber<T> equalSubscriber) {
            Subscription andSet;
            if (equalSubscriber.g == Operators.cancelledSubscription() || (andSet = EqualSubscriber.h.getAndSet(equalSubscriber, Operators.cancelledSubscription())) == null || andSet == Operators.cancelledSubscription()) {
                return;
            }
            andSet.cancel();
        }
    }

    public static final class EqualSubscriber<T> implements InnerConsumer<T> {
        public static final AtomicReferenceFieldUpdater<EqualSubscriber, Subscription> h = AtomicReferenceFieldUpdater.newUpdater(EqualSubscriber.class, Subscription.class, "g");
        public final EqualCoordinator<T> a;
        public final Queue<T> b;
        public final int c;
        public volatile boolean d;
        public Throwable e;
        public Subscription f;
        public volatile Subscription g;

        public EqualSubscriber(EqualCoordinator<T> equalCoordinator, int i) {
            this.a = equalCoordinator;
            this.c = i;
            this.b = (Queue) Queues.get(i).get();
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.d = true;
            this.a.H();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.e = th;
            this.d = true;
            this.a.H();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.b.offer(t)) {
                this.a.H();
            } else {
                onError(Operators.onOperatorError(this.f, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), t, currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(h, this, subscription)) {
                this.f = subscription;
                subscription.request(Operators.v(this.c));
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.d);
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.e;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.g == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.c);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.b.size());
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public MonoSequenceEqual(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, BiPredicate<? super T, ? super T> biPredicate, int i) {
        Objects.requireNonNull(publisher, "first");
        this.b = publisher;
        Objects.requireNonNull(publisher2, "second");
        this.c = publisher2;
        Objects.requireNonNull(biPredicate, "comparer");
        this.d = biPredicate;
        if (i >= 1) {
            this.e = i;
            return;
        }
        throw new IllegalArgumentException("Buffer size must be strictly positive: " + i);
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(this.e);
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super Boolean> coreSubscriber) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(coreSubscriber, this.e, this.b, this.c, this.d);
        coreSubscriber.onSubscribe(equalCoordinator);
        equalCoordinator.I();
    }
}
