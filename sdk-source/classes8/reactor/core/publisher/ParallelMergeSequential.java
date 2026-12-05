package reactor.core.publisher;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ParallelMergeSequential<T> extends Flux<T> implements Scannable {
    public final ParallelFlux<? extends T> g;
    public final int h;
    public final Supplier<Queue<T>> i;

    public static final class MergeSequentialInner<T> implements InnerConsumer<T> {
        public static final AtomicReferenceFieldUpdater<MergeSequentialInner, Subscription> h = AtomicReferenceFieldUpdater.newUpdater(MergeSequentialInner.class, Subscription.class, "e");
        public final MergeSequentialMain<T> a;
        public final int b;
        public final int c;
        public long d;
        public volatile Subscription e;
        public volatile Queue<T> f;
        public volatile boolean g;

        public MergeSequentialInner(MergeSequentialMain<T> mergeSequentialMain, int i) {
            this.a = mergeSequentialMain;
            this.b = i;
            this.c = Operators.t(i);
        }

        public void H() {
            long j = this.d + 1;
            if (j != this.c) {
                this.d = j;
            } else {
                this.d = 0L;
                this.e.request(j);
            }
        }

        public void b() {
            Operators.terminate(h, this);
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.c.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.J();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.K(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.L(this, t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(h, this, subscription)) {
                subscription.request(Operators.v(this.b));
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.e == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.b);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.f != null ? this.f.size() : 0);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.g);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        public Queue<T> u(Supplier<Queue<T>> supplier) {
            Queue<T> queue = this.f;
            if (queue != null) {
                return queue;
            }
            Queue<T> queue2 = supplier.get();
            this.f = queue2;
            return queue2;
        }
    }

    public static final class MergeSequentialMain<T> implements InnerProducer<T> {
        public static final AtomicReferenceFieldUpdater<MergeSequentialMain, Throwable> i = AtomicReferenceFieldUpdater.newUpdater(MergeSequentialMain.class, Throwable.class, "h");
        public static final AtomicIntegerFieldUpdater<MergeSequentialMain> j = AtomicIntegerFieldUpdater.newUpdater(MergeSequentialMain.class, "d");
        public static final AtomicLongFieldUpdater<MergeSequentialMain> k = AtomicLongFieldUpdater.newUpdater(MergeSequentialMain.class, "e");
        public static final AtomicIntegerFieldUpdater<MergeSequentialMain> l = AtomicIntegerFieldUpdater.newUpdater(MergeSequentialMain.class, "g");
        public final MergeSequentialInner<T>[] a;
        public final Supplier<Queue<T>> b;
        public final CoreSubscriber<? super T> c;
        public volatile int d;
        public volatile long e;
        public volatile boolean f;
        public volatile int g;
        public volatile Throwable h;

        public MergeSequentialMain(CoreSubscriber<? super T> coreSubscriber, int i2, int i3, Supplier<Queue<T>> supplier) {
            this.c = coreSubscriber;
            this.b = supplier;
            MergeSequentialInner<T>[] mergeSequentialInnerArr = new MergeSequentialInner[i2];
            for (int i4 = 0; i4 < i2; i4++) {
                mergeSequentialInnerArr[i4] = new MergeSequentialInner<>(this, i3);
            }
            this.a = mergeSequentialInnerArr;
            l.lazySet(this, i2);
        }

        public void H() {
            if (j.getAndIncrement(this) != 0) {
                return;
            }
            I();
        }

        public void I() {
            boolean z;
            T tPoll;
            MergeSequentialInner<T>[] mergeSequentialInnerArr = this.a;
            int length = mergeSequentialInnerArr.length;
            CoreSubscriber<? super T> coreSubscriber = this.c;
            int i2 = 1;
            while (true) {
                long j2 = this.e;
                long j3 = 0;
                while (j3 != j2) {
                    if (this.f) {
                        u();
                        return;
                    }
                    Throwable th = this.h;
                    if (th != null) {
                        u();
                        coreSubscriber.onError(th);
                        return;
                    }
                    boolean z2 = this.g == 0;
                    boolean z3 = true;
                    for (MergeSequentialInner<T> mergeSequentialInner : mergeSequentialInnerArr) {
                        Queue<T> queue = mergeSequentialInner.f;
                        if (queue != null && (tPoll = queue.poll()) != null) {
                            coreSubscriber.onNext(tPoll);
                            mergeSequentialInner.H();
                            j3++;
                            if (j3 == j2) {
                                break;
                            } else {
                                z3 = false;
                            }
                        }
                    }
                    if (!z2 || !z3) {
                        if (z3) {
                            break;
                        }
                    } else {
                        coreSubscriber.onComplete();
                        return;
                    }
                }
                if (j3 == j2) {
                    if (this.f) {
                        u();
                        return;
                    }
                    Throwable th2 = this.h;
                    if (th2 != null) {
                        u();
                        coreSubscriber.onError(th2);
                        return;
                    }
                    boolean z4 = this.g == 0;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            z = true;
                            break;
                        }
                        Queue<T> queue2 = mergeSequentialInnerArr[i3].f;
                        if (queue2 != null && !queue2.isEmpty()) {
                            z = false;
                            break;
                        }
                        i3++;
                    }
                    if (z4 && z) {
                        coreSubscriber.onComplete();
                        return;
                    }
                }
                if (j3 != 0 && j2 != Long.MAX_VALUE) {
                    k.addAndGet(this, -j3);
                }
                int iAddAndGet = this.d;
                if (iAddAndGet == i2 && (iAddAndGet = j.addAndGet(this, -i2)) == 0) {
                    return;
                } else {
                    i2 = iAddAndGet;
                }
            }
        }

        public void J() {
            if (l.decrementAndGet(this) < 0) {
                return;
            }
            H();
        }

        public void K(Throwable th) {
            if (androidx.concurrent.futures.a.a(i, this, (Object) null, th)) {
                b();
                H();
            } else if (this.h != th) {
                Operators.onErrorDropped(th, this.c.currentContext());
            }
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0056  */
        /* JADX WARN: Code duplicated, block: B:21:0x0062  */
        /* JADX WARN: Code duplicated, block: B:23:0x0074  */
        /* JADX WARN: Code duplicated, block: B:25:0x007c A[RETURN] */
        public void L(MergeSequentialInner<T> mergeSequentialInner, T t) {
            if (this.d == 0) {
                AtomicIntegerFieldUpdater<MergeSequentialMain> atomicIntegerFieldUpdater = j;
                if (atomicIntegerFieldUpdater.compareAndSet(this, 0, 1)) {
                    if (this.e != 0) {
                        this.c.onNext(t);
                        if (this.e != Long.MAX_VALUE) {
                            k.decrementAndGet(this);
                        }
                        mergeSequentialInner.H();
                    } else if (!mergeSequentialInner.u(this.b).offer(t)) {
                        K(Operators.onOperatorError(this, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), t, this.c.currentContext()));
                        return;
                    }
                    if (atomicIntegerFieldUpdater.decrementAndGet(this) == 0) {
                        return;
                    }
                } else if (!mergeSequentialInner.u(this.b).offer(t)) {
                    K(Operators.onOperatorError(this, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), t, this.c.currentContext()));
                    return;
                } else if (j.getAndIncrement(this) != 0) {
                    return;
                }
            } else if (!mergeSequentialInner.u(this.b).offer(t)) {
                K(Operators.onOperatorError(this, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), t, this.c.currentContext()));
                return;
            } else if (j.getAndIncrement(this) != 0) {
                return;
            }
            I();
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super T> actual() {
            return this.c;
        }

        public void b() {
            for (MergeSequentialInner<T> mergeSequentialInner : this.a) {
                mergeSequentialInner.b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f) {
                return;
            }
            this.f = true;
            b();
            if (j.getAndIncrement(this) == 0) {
                u();
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) this.a);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            if (Operators.validate(j2)) {
                Operators.addCap(k, this, j2);
                H();
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.f);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.e);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.g == 0);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.h;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u() {
            for (MergeSequentialInner<T> mergeSequentialInner : this.a) {
                mergeSequentialInner.f = null;
            }
        }
    }

    public ParallelMergeSequential(ParallelFlux<? extends T> parallelFlux, int i, Supplier<Queue<T>> supplier) {
        if (i > 0) {
            this.g = parallelFlux;
            this.h = i;
            this.i = supplier;
        } else {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
        }
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.h;
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.g;
        }
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(getPrefetch());
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        MergeSequentialMain mergeSequentialMain = new MergeSequentialMain(coreSubscriber, this.g.parallelism(), this.h, this.i);
        coreSubscriber.onSubscribe(mergeSequentialMain);
        this.g.subscribe(mergeSequentialMain.a);
    }
}
