package reactor.core.publisher;

import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxWindowBoundary<T, U> extends InternalFluxOperator<T, Flux<T>> {
    public final Publisher<U> h;
    public final Supplier<? extends Queue<T>> i;

    public static final class WindowBoundaryMain<T, U> implements InnerOperator<T, Flux<T>>, Disposable {
        public static final AtomicReferenceFieldUpdater<WindowBoundaryMain, Subscription> m = AtomicReferenceFieldUpdater.newUpdater(WindowBoundaryMain.class, Subscription.class, "f");
        public static final AtomicLongFieldUpdater<WindowBoundaryMain> n = AtomicLongFieldUpdater.newUpdater(WindowBoundaryMain.class, "g");
        public static final AtomicReferenceFieldUpdater<WindowBoundaryMain, Throwable> o = AtomicReferenceFieldUpdater.newUpdater(WindowBoundaryMain.class, Throwable.class, "h");
        public static final AtomicIntegerFieldUpdater<WindowBoundaryMain> p = AtomicIntegerFieldUpdater.newUpdater(WindowBoundaryMain.class, "i");
        public static final AtomicIntegerFieldUpdater<WindowBoundaryMain> q = AtomicIntegerFieldUpdater.newUpdater(WindowBoundaryMain.class, "j");
        public static final AtomicIntegerFieldUpdater<WindowBoundaryMain> r = AtomicIntegerFieldUpdater.newUpdater(WindowBoundaryMain.class, "k");
        public static final Object s = new Object();
        public static final Object t = new Object();
        public final Supplier<? extends Queue<T>> a;
        public final WindowBoundaryOther<U> b;
        public final Queue<Object> c;
        public final CoreSubscriber<? super Flux<T>> d;
        public Sinks.Many<T> e;
        public volatile Subscription f;
        public volatile long g;
        public volatile Throwable h;
        public volatile int i;
        public volatile int j;
        public volatile int k;
        public boolean l;

        public WindowBoundaryMain(CoreSubscriber<? super Flux<T>> coreSubscriber, Supplier<? extends Queue<T>> supplier, Queue<T> queue) {
            this.d = coreSubscriber;
            this.a = supplier;
            this.e = Sinks.unsafe().many().unicast().onBackpressureBuffer(queue, this);
            q.lazySet(this, 2);
            this.b = new WindowBoundaryOther<>(this);
            this.c = (Queue) Queues.unboundedMultiproducer().get();
        }

        public void H() {
            synchronized (this) {
                this.c.offer(s);
            }
            if (this.i != 0) {
                this.b.cancel();
            }
            J();
        }

        public void I() {
            Operators.terminate(m, this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void J() {
            if (r.getAndIncrement(this) != 0) {
                return;
            }
            CoreSubscriber<? super Flux<T>> coreSubscriber = this.d;
            Queue<Object> queue = this.c;
            Sinks.Many<T> manyOnBackpressureBuffer = this.e;
            int iAddAndGet = 1;
            while (this.h == null) {
                Object objPoll = queue.poll();
                if (objPoll == null) {
                    iAddAndGet = r.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    if (objPoll == t) {
                        queue.clear();
                        manyOnBackpressureBuffer.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                        coreSubscriber.onComplete();
                        return;
                    }
                    Object obj = s;
                    if (objPoll != obj) {
                        manyOnBackpressureBuffer.emitNext(objPoll, Sinks.EmitFailureHandler.FAIL_FAST);
                    }
                    if (objPoll == obj) {
                        manyOnBackpressureBuffer.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                        if (this.i != 0) {
                            continue;
                        } else {
                            if (this.g == 0) {
                                queue.clear();
                                I();
                                this.b.cancel();
                                coreSubscriber.onError(Exceptions.failWithOverflow("Could not create new window due to lack of requests"));
                                return;
                            }
                            Queue<T> queue2 = this.a.get();
                            q.getAndIncrement(this);
                            manyOnBackpressureBuffer = Sinks.unsafe().many().unicast().onBackpressureBuffer(queue2, this);
                            this.e = manyOnBackpressureBuffer;
                            coreSubscriber.onNext(manyOnBackpressureBuffer.asFlux());
                            if (this.g != Long.MAX_VALUE) {
                                n.decrementAndGet(this);
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            queue.clear();
            Throwable thTerminate = Exceptions.terminate(o, this);
            if (thTerminate != Exceptions.TERMINATED) {
                manyOnBackpressureBuffer.emitError(thTerminate, Sinks.EmitFailureHandler.FAIL_FAST);
                coreSubscriber.onError(thTerminate);
            }
        }

        public boolean K(Sinks.Many<T> many) {
            long j = this.g;
            if (j == 0) {
                cancel();
                this.d.onError(Exceptions.failWithOverflow("Could not emit buffer due to lack of requests"));
                return false;
            }
            this.d.onNext(many.asFlux());
            if (j == Long.MAX_VALUE) {
                return true;
            }
            n.decrementAndGet(this);
            return true;
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super Flux<T>> actual() {
            return this.d;
        }

        public void b() {
            I();
            synchronized (this) {
                this.c.offer(t);
            }
            J();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (p.compareAndSet(this, 0, 1)) {
                dispose();
            }
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            if (q.decrementAndGet(this) == 0) {
                I();
                this.b.cancel();
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) new Scannable[]{this.b, Scannable.from(this.e)});
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return this.i == 1 || this.l;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.l) {
                return;
            }
            this.l = true;
            this.b.cancel();
            synchronized (this) {
                this.c.offer(t);
            }
            J();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.l) {
                Operators.onErrorDropped(th, this.d.currentContext());
                return;
            }
            this.l = true;
            this.b.cancel();
            if (Exceptions.addThrowable(o, this, th)) {
                J();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t2) {
            if (this.l) {
                Operators.onNextDropped(t2, this.d.currentContext());
                return;
            }
            synchronized (this) {
                this.c.offer(t2);
            }
            J();
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(m, this, subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(n, this, j);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.f;
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.h;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.i == 1);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.l);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.g);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.c.size());
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u(Throwable th) {
            I();
            if (Exceptions.addThrowable(o, this, th)) {
                J();
            } else {
                Operators.onErrorDropped(th, this.d.currentContext());
            }
        }
    }

    public static final class WindowBoundaryOther<U> extends Operators.DeferredSubscription implements InnerConsumer<U> {
        public final WindowBoundaryMain<?, U> d;

        public WindowBoundaryOther(WindowBoundaryMain<?, U> windowBoundaryMain) {
            this.d = windowBoundaryMain;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.d.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.d.b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.d.u(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(U u) {
            this.d.H();
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (set(subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.publisher.Operators.DeferredSubscription, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.ACTUAL) {
                return this.d;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxWindowBoundary(Flux<? extends T> flux, Publisher<U> publisher, Supplier<? extends Queue<T>> supplier) {
        super(flux);
        Objects.requireNonNull(publisher, "other");
        this.h = publisher;
        Objects.requireNonNull(supplier, "processorQueueSupplier");
        this.i = supplier;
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
    @Nullable
    public CoreSubscriber<? super T> u(CoreSubscriber<? super Flux<T>> coreSubscriber) {
        Supplier<? extends Queue<T>> supplier = this.i;
        WindowBoundaryMain windowBoundaryMain = new WindowBoundaryMain(coreSubscriber, supplier, supplier.get());
        coreSubscriber.onSubscribe(windowBoundaryMain);
        if (!windowBoundaryMain.K(windowBoundaryMain.e)) {
            return null;
        }
        this.h.subscribe(windowBoundaryMain.b);
        return windowBoundaryMain;
    }
}
