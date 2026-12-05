package reactor.core.publisher;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxWindowWhen<T, U, V> extends InternalFluxOperator<T, Flux<T>> {
    public final Publisher<U> h;
    public final Function<? super U, ? extends Publisher<V>> i;
    public final Supplier<? extends Queue<T>> j;

    public static final class WindowOperation<T, U> {
        public final Sinks.Many<T> a;
        public final U b;

        public WindowOperation(@Nullable Sinks.Many<T> many, @Nullable U u) {
            this.a = many;
            this.b = u;
        }
    }

    public static final class WindowWhenCloseSubscriber<T, V> implements Disposable, Subscriber<V> {
        public static final AtomicReferenceFieldUpdater<WindowWhenCloseSubscriber, Subscription> e = AtomicReferenceFieldUpdater.newUpdater(WindowWhenCloseSubscriber.class, Subscription.class, "a");
        public volatile Subscription a;
        public final WindowWhenMainSubscriber<T, ?, V> b;
        public final Sinks.Many<T> c;
        public boolean d;

        public WindowWhenCloseSubscriber(WindowWhenMainSubscriber<T, ?, V> windowWhenMainSubscriber, Sinks.Many<T> many) {
            this.b = windowWhenMainSubscriber;
            this.c = many;
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            Operators.terminate(e, this);
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return this.a == Operators.cancelledSubscription();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.b.I(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.d) {
                Operators.onErrorDropped(th, this.b.d.currentContext());
            } else {
                this.d = true;
                this.b.error(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(V v) {
            if (this.d) {
                return;
            }
            this.d = true;
            dispose();
            this.b.I(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(e, this, subscription)) {
                this.a.request(Long.MAX_VALUE);
            }
        }
    }

    public static final class WindowWhenMainSubscriber<T, U, V> extends QueueDrainSubscriber<T, Object, Flux<T>> {
        public static final AtomicReferenceFieldUpdater<WindowWhenMainSubscriber, Disposable> q = AtomicReferenceFieldUpdater.newUpdater(WindowWhenMainSubscriber.class, Disposable.class, "n");
        public static final AtomicLongFieldUpdater<WindowWhenMainSubscriber> r = AtomicLongFieldUpdater.newUpdater(WindowWhenMainSubscriber.class, "p");
        public final Publisher<U> i;
        public final Function<? super U, ? extends Publisher<V>> j;
        public final Supplier<? extends Queue<T>> k;
        public final Disposable.Composite l;
        public Subscription m;
        public volatile Disposable n;
        public final List<Sinks.Many<T>> o;
        public volatile long p;

        public WindowWhenMainSubscriber(CoreSubscriber<? super Flux<T>> coreSubscriber, Publisher<U> publisher, Function<? super U, ? extends Publisher<V>> function, Supplier<? extends Queue<T>> supplier) {
            super(coreSubscriber, (Queue) Queues.unboundedMultiproducer().get());
            this.i = publisher;
            this.j = function;
            this.k = supplier;
            this.l = Disposables.composite();
            this.o = new ArrayList();
            r.lazySet(this, 1L);
        }

        public void I(WindowWhenCloseSubscriber<T, V> windowWhenCloseSubscriber) {
            this.l.remove(windowWhenCloseSubscriber);
            this.e.offer((U) new WindowOperation(windowWhenCloseSubscriber.c, null));
            if (D()) {
                K();
            }
        }

        public void J() {
            this.l.dispose();
            OperatorDisposables.a(q, this);
        }

        public void K() {
            Queue<U> queue = this.e;
            CoreSubscriber<? super V> coreSubscriber = this.d;
            List<Sinks.Many<T>> list = this.o;
            int iV = 1;
            while (true) {
                boolean z = this.g;
                U uPoll = queue.poll();
                boolean z2 = uPoll == null;
                if (z && z2) {
                    J();
                    Throwable th = this.h;
                    if (th != null) {
                        this.d.onError(th);
                        Iterator<Sinks.Many<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().emitError(th, Sinks.EmitFailureHandler.FAIL_FAST);
                        }
                    } else {
                        this.d.onComplete();
                        Iterator<Sinks.Many<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                        }
                    }
                    list.clear();
                    return;
                }
                if (z2) {
                    iV = v(-iV);
                    if (iV == 0) {
                        return;
                    }
                } else if (uPoll instanceof WindowOperation) {
                    WindowOperation windowOperation = (WindowOperation) uPoll;
                    Sinks.Many<T> many = windowOperation.a;
                    if (many != null) {
                        if (list.remove(many)) {
                            windowOperation.a.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                            if (r.decrementAndGet(this) == 0) {
                                J();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f) {
                        Sinks.Many<T> manyOnBackpressureBuffer = Sinks.unsafe().many().unicast().onBackpressureBuffer(this.k.get());
                        long jE = E();
                        if (jE != 0) {
                            list.add(manyOnBackpressureBuffer);
                            coreSubscriber.onNext(manyOnBackpressureBuffer.asFlux());
                            if (jE != Long.MAX_VALUE) {
                                u(1L);
                            }
                            try {
                                Publisher<V> publisherApply = this.j.apply(windowOperation.b);
                                Objects.requireNonNull(publisherApply, "The publisher supplied is null");
                                Publisher<V> publisher = publisherApply;
                                WindowWhenCloseSubscriber windowWhenCloseSubscriber = new WindowWhenCloseSubscriber(this, manyOnBackpressureBuffer);
                                if (this.l.add(windowWhenCloseSubscriber)) {
                                    r.getAndIncrement(this);
                                    publisher.subscribe(windowWhenCloseSubscriber);
                                }
                            } catch (Throwable th2) {
                                this.f = true;
                                coreSubscriber.onError(th2);
                            }
                        } else {
                            this.f = true;
                            coreSubscriber.onError(Exceptions.failWithOverflow("Could not deliver new window due to lack of requests"));
                        }
                    }
                } else {
                    Iterator<Sinks.Many<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().emitNext(uPoll, Sinks.EmitFailureHandler.FAIL_FAST);
                    }
                }
            }
        }

        public void L(U u) {
            this.e.offer((U) new WindowOperation(null, u));
            if (D()) {
                K();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f = true;
        }

        public void error(Throwable th) {
            this.m.cancel();
            this.l.dispose();
            OperatorDisposables.a(q, this);
            this.d.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.g) {
                return;
            }
            this.g = true;
            if (D()) {
                K();
            }
            if (r.decrementAndGet(this) == 0) {
                this.l.dispose();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.g) {
                Operators.onErrorDropped(th, this.d.currentContext());
                return;
            }
            this.h = th;
            this.g = true;
            if (D()) {
                K();
            }
            if (r.decrementAndGet(this) == 0) {
                this.l.dispose();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.g) {
                Operators.onNextDropped(t, this.d.currentContext());
                return;
            }
            if (b()) {
                Iterator<Sinks.Many<T>> it = this.o.iterator();
                while (it.hasNext()) {
                    it.next().emitNext(t, Sinks.EmitFailureHandler.FAIL_FAST);
                }
                if (v(-1) == 0) {
                    return;
                }
            } else {
                this.e.offer(t);
                if (!D()) {
                    return;
                }
            }
            K();
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.m, subscription)) {
                this.m = subscription;
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            H(j);
        }

        @Override // reactor.core.publisher.QueueDrainSubscriber, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public static final class WindowWhenOpenSubscriber<T, U> implements Disposable, Subscriber<U> {
        public static final AtomicReferenceFieldUpdater<WindowWhenOpenSubscriber, Subscription> d = AtomicReferenceFieldUpdater.newUpdater(WindowWhenOpenSubscriber.class, Subscription.class, "a");
        public volatile Subscription a;
        public final WindowWhenMainSubscriber<T, U, ?> b;
        public boolean c;

        public WindowWhenOpenSubscriber(WindowWhenMainSubscriber<T, U, ?> windowWhenMainSubscriber) {
            this.b = windowWhenMainSubscriber;
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            Operators.terminate(d, this);
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return this.a == Operators.cancelledSubscription();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.c) {
                Operators.onErrorDropped(th, this.b.d.currentContext());
            } else {
                this.c = true;
                this.b.error(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(U u) {
            if (this.c) {
                return;
            }
            this.b.L(u);
        }

        @Override // org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(d, this, subscription)) {
                this.a.request(Long.MAX_VALUE);
            }
        }
    }

    public FluxWindowWhen(Flux<? extends T> flux, Publisher<U> publisher, Function<? super U, ? extends Publisher<V>> function, Supplier<? extends Queue<T>> supplier) {
        super(flux);
        Objects.requireNonNull(publisher, "start");
        this.h = publisher;
        Objects.requireNonNull(function, "end");
        this.i = function;
        Objects.requireNonNull(supplier, "processorQueueSupplier");
        this.j = supplier;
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
        WindowWhenMainSubscriber windowWhenMainSubscriber = new WindowWhenMainSubscriber(coreSubscriber, this.h, this.i, this.j);
        coreSubscriber.onSubscribe(windowWhenMainSubscriber);
        if (windowWhenMainSubscriber.f) {
            return null;
        }
        WindowWhenOpenSubscriber windowWhenOpenSubscriber = new WindowWhenOpenSubscriber(windowWhenMainSubscriber);
        if (!androidx.concurrent.futures.a.a(WindowWhenMainSubscriber.q, windowWhenMainSubscriber, (Object) null, windowWhenOpenSubscriber)) {
            return null;
        }
        WindowWhenMainSubscriber.r.incrementAndGet(windowWhenMainSubscriber);
        this.h.subscribe(windowWhenOpenSubscriber);
        return windowWhenMainSubscriber;
    }
}
