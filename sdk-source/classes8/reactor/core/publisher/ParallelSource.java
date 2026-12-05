package reactor.core.publisher;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ParallelSource<T> extends ParallelFlux<T> implements Scannable {
    public final Publisher<? extends T> a;
    public final int b;
    public final int c;
    public final Supplier<Queue<T>> d;

    public static final class ParallelSourceMain<T> implements InnerConsumer<T> {
        public static final AtomicIntegerFieldUpdater<ParallelSourceMain> q = AtomicIntegerFieldUpdater.newUpdater(ParallelSourceMain.class, "m");
        public static final AtomicIntegerFieldUpdater<ParallelSourceMain> r = AtomicIntegerFieldUpdater.newUpdater(ParallelSourceMain.class, "n");
        public final CoreSubscriber<? super T>[] a;
        public final AtomicLongArray b;
        public final long[] c;
        public final int d;
        public final int e;
        public final Supplier<Queue<T>> f;
        public Subscription g;
        public Queue<T> h;
        public Throwable i;
        public volatile boolean j;
        public int k;
        public volatile boolean l;
        public volatile int m;
        public volatile int n;
        public int o;
        public int p;

        public static final class ParallelSourceInner<T> implements InnerProducer<T> {
            public final ParallelSourceMain<T> a;
            public final int b;
            public final int c;

            public ParallelSourceInner(ParallelSourceMain<T> parallelSourceMain, int i, int i2) {
                this.b = i;
                this.c = i2;
                this.a = parallelSourceMain;
            }

            @Override // reactor.core.publisher.InnerProducer
            public CoreSubscriber<? super T> actual() {
                return this.a.a[this.b];
            }

            @Override // org.reactivestreams.Subscription
            public void cancel() {
                this.a.b();
            }

            @Override // org.reactivestreams.Subscription
            public void request(long j) {
                long j2;
                if (Operators.validate(j)) {
                    AtomicLongArray atomicLongArray = this.a.b;
                    do {
                        j2 = atomicLongArray.get(this.b);
                        if (j2 == Long.MAX_VALUE) {
                            return;
                        }
                    } while (!atomicLongArray.compareAndSet(this.b, j2, Operators.addCap(j2, j)));
                    if (this.a.n == this.c) {
                        this.a.u();
                    }
                }
            }

            @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
            @Nullable
            public Object scanUnsafe(Scannable.Attr attr) {
                if (attr == Scannable.Attr.PARENT) {
                    return this.a;
                }
                return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
            }
        }

        public ParallelSourceMain(CoreSubscriber<? super T>[] coreSubscriberArr, int i, Supplier<Queue<T>> supplier) {
            this.a = coreSubscriberArr;
            this.d = i;
            this.f = supplier;
            this.e = Operators.t(i);
            this.b = new AtomicLongArray(coreSubscriberArr.length);
            this.c = new long[coreSubscriberArr.length];
        }

        public void H() {
            Throwable th;
            Queue<T> queue = this.h;
            CoreSubscriber<? super T>[] coreSubscriberArr = this.a;
            AtomicLongArray atomicLongArray = this.b;
            long[] jArr = this.c;
            int length = jArr.length;
            int i = this.k;
            int i2 = this.o;
            int iAddAndGet = 1;
            while (true) {
                int i3 = 0;
                int i4 = 0;
                do {
                    if (this.l) {
                        queue.clear();
                        return;
                    }
                    boolean z = this.j;
                    if (z && (th = this.i) != null) {
                        queue.clear();
                        int length2 = coreSubscriberArr.length;
                        while (i3 < length2) {
                            coreSubscriberArr[i3].onError(th);
                            i3++;
                        }
                        return;
                    }
                    boolean zIsEmpty = queue.isEmpty();
                    if (z && zIsEmpty) {
                        int length3 = coreSubscriberArr.length;
                        while (i3 < length3) {
                            coreSubscriberArr[i3].onComplete();
                            i3++;
                        }
                        return;
                    }
                    if (zIsEmpty) {
                        break;
                    }
                    long j = atomicLongArray.get(i);
                    long j2 = jArr[i];
                    if (j != j2) {
                        try {
                            T tPoll = queue.poll();
                            if (tPoll == null) {
                                break;
                            }
                            coreSubscriberArr[i].onNext(tPoll);
                            jArr[i] = j2 + 1;
                            i2++;
                            if (i2 == this.e) {
                                this.g.request(i2);
                                i2 = 0;
                            }
                            i4 = 0;
                        } catch (Throwable th2) {
                            Throwable thOnOperatorError = Operators.onOperatorError(this.g, th2, coreSubscriberArr[i].currentContext());
                            int length4 = coreSubscriberArr.length;
                            while (i3 < length4) {
                                coreSubscriberArr[i3].onError(thOnOperatorError);
                                i3++;
                            }
                            return;
                        }
                    } else {
                        i4++;
                    }
                    i++;
                    if (i == length) {
                        i = 0;
                    }
                } while (i4 != length);
                int i5 = this.m;
                if (i5 == iAddAndGet) {
                    this.k = i;
                    this.o = i2;
                    iAddAndGet = q.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i5;
                }
            }
        }

        public void I() {
            Queue<T> queue = this.h;
            CoreSubscriber<? super T>[] coreSubscriberArr = this.a;
            AtomicLongArray atomicLongArray = this.b;
            long[] jArr = this.c;
            int length = jArr.length;
            int i = this.k;
            int iAddAndGet = 1;
            while (true) {
                int i2 = 0;
                int i3 = 0;
                do {
                    if (this.l) {
                        queue.clear();
                        return;
                    }
                    if (queue.isEmpty()) {
                        int length2 = coreSubscriberArr.length;
                        while (i2 < length2) {
                            coreSubscriberArr[i2].onComplete();
                            i2++;
                        }
                        return;
                    }
                    long j = atomicLongArray.get(i);
                    long j2 = jArr[i];
                    if (j != j2) {
                        try {
                            T tPoll = queue.poll();
                            if (tPoll == null) {
                                int length3 = coreSubscriberArr.length;
                                while (i2 < length3) {
                                    coreSubscriberArr[i2].onComplete();
                                    i2++;
                                }
                                return;
                            }
                            coreSubscriberArr[i].onNext(tPoll);
                            jArr[i] = j2 + 1;
                            i3 = 0;
                        } catch (Throwable th) {
                            Throwable thOnOperatorError = Operators.onOperatorError(this.g, th, coreSubscriberArr[i].currentContext());
                            int length4 = coreSubscriberArr.length;
                            while (i2 < length4) {
                                coreSubscriberArr[i2].onError(thOnOperatorError);
                                i2++;
                            }
                            return;
                        }
                    } else {
                        i3++;
                    }
                    i++;
                    if (i == length) {
                        i = 0;
                    }
                } while (i3 != length);
                int i4 = this.m;
                if (i4 == iAddAndGet) {
                    this.k = i;
                    iAddAndGet = q.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i4;
                }
            }
        }

        public void J() {
            int length = this.a.length;
            int i = 0;
            while (i < length && !this.l) {
                int i2 = i + 1;
                r.lazySet(this, i2);
                this.a[i].onSubscribe(new ParallelSourceInner(this, i, length));
                i = i2;
            }
        }

        public void b() {
            if (this.l) {
                return;
            }
            this.l = true;
            this.g.cancel();
            if (q.getAndIncrement(this) == 0) {
                this.h.clear();
            }
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a[0].currentContext();
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) this.a).map(new Function() { // from class: reactor.core.publisher.k5
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Scannable.from((CoreSubscriber) obj);
                }
            });
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.j) {
                return;
            }
            this.j = true;
            u();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.j) {
                Operators.onErrorDropped(th, currentContext());
                return;
            }
            this.i = th;
            this.j = true;
            u();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.j) {
                Operators.onNextDropped(t, currentContext());
            } else if (this.p != 0 || this.h.offer(t)) {
                u();
            } else {
                onError(Operators.onOperatorError(this.g, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), t, currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.g, subscription)) {
                this.g = subscription;
                if (subscription instanceof Fuseable.QueueSubscription) {
                    Fuseable.QueueSubscription queueSubscription = (Fuseable.QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.p = iRequestFusion;
                        this.h = queueSubscription;
                        this.j = true;
                        J();
                        u();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.p = iRequestFusion;
                        this.h = queueSubscription;
                        J();
                        subscription.request(Operators.v(this.d));
                        return;
                    }
                }
                this.h = this.f.get();
                J();
                subscription.request(Operators.v(this.d));
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.d);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.j);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.l);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.i;
            }
            if (attr == Scannable.Attr.BUFFERED) {
                Queue<T> queue = this.h;
                return Integer.valueOf(queue != null ? queue.size() : 0);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        public void u() {
            if (q.getAndIncrement(this) != 0) {
                return;
            }
            if (this.p == 1) {
                I();
            } else {
                H();
            }
        }
    }

    public ParallelSource(Publisher<? extends T> publisher, int i, int i2, Supplier<Queue<T>> supplier) {
        if (i <= 0) {
            throw new IllegalArgumentException("parallelism > 0 required but it was " + i);
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i2);
        }
        this.a = publisher;
        this.b = i;
        this.c = i2;
        this.d = supplier;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public int getPrefetch() {
        return this.c;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public int parallelism() {
        return this.b;
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.a;
        }
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(getPrefetch());
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public void subscribe(CoreSubscriber<? super T>[] coreSubscriberArr) {
        if (validate(coreSubscriberArr)) {
            this.a.subscribe(new ParallelSourceMain(coreSubscriberArr, this.c, this.d));
        }
    }
}
