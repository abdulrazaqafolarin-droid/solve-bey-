package reactor.core.publisher;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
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
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends InternalFluxOperator<TLeft, R> {
    public final Publisher<? extends TRight> h;
    public final Function<? super TLeft, ? extends Publisher<TLeftEnd>> i;
    public final Function<? super TRight, ? extends Publisher<TRightEnd>> j;
    public final BiFunction<? super TLeft, ? super Flux<TRight>, ? extends R> k;
    public final Supplier<? extends Queue<TRight>> l;

    public static final class GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> implements JoinSupport<R> {
        public static final AtomicIntegerFieldUpdater<GroupJoinSubscription> q = AtomicIntegerFieldUpdater.newUpdater(GroupJoinSubscription.class, "m");
        public static final AtomicIntegerFieldUpdater<GroupJoinSubscription> r = AtomicIntegerFieldUpdater.newUpdater(GroupJoinSubscription.class, "n");
        public static final AtomicLongFieldUpdater<GroupJoinSubscription> s = AtomicLongFieldUpdater.newUpdater(GroupJoinSubscription.class, "o");
        public static final AtomicReferenceFieldUpdater<GroupJoinSubscription, Throwable> t = AtomicReferenceFieldUpdater.newUpdater(GroupJoinSubscription.class, Throwable.class, "p");
        public static final Integer u = 1;
        public static final Integer v = 2;
        public static final Integer w = 3;
        public static final Integer x = 4;
        public final Queue<Object> a;
        public final BiPredicate<Object, Object> b;
        public final Disposable.Composite c = Disposables.composite();
        public final Map<Integer, Sinks.Many<TRight>> d;
        public final Map<Integer, TRight> e;
        public final Function<? super TLeft, ? extends Publisher<TLeftEnd>> f;
        public final Function<? super TRight, ? extends Publisher<TRightEnd>> g;
        public final BiFunction<? super TLeft, ? super Flux<TRight>, ? extends R> h;
        public final Supplier<? extends Queue<TRight>> i;
        public final CoreSubscriber<? super R> j;
        public int k;
        public int l;
        public volatile int m;
        public volatile int n;
        public volatile long o;
        public volatile Throwable p;

        public GroupJoinSubscription(CoreSubscriber<? super R> coreSubscriber, Function<? super TLeft, ? extends Publisher<TLeftEnd>> function, Function<? super TRight, ? extends Publisher<TRightEnd>> function2, BiFunction<? super TLeft, ? super Flux<TRight>, ? extends R> biFunction, Supplier<? extends Queue<TRight>> supplier) {
            this.j = coreSubscriber;
            this.i = supplier;
            Queue<Object> queue = (Queue) Queues.unboundedMultiproducer().get();
            this.a = queue;
            this.b = (BiPredicate) queue;
            this.d = new LinkedHashMap();
            this.e = new LinkedHashMap();
            this.f = function;
            this.g = function2;
            this.h = biFunction;
            r.lazySet(this, 2);
        }

        @Override // reactor.core.publisher.FluxGroupJoin.JoinSupport
        public void a(Throwable th) {
            if (!Exceptions.addThrowable(t, this, th)) {
                Operators.onErrorDropped(th, this.j.currentContext());
            } else {
                r.decrementAndGet(this);
                b();
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super R> actual() {
            return this.j;
        }

        public void b() {
            if (q.getAndIncrement(this) != 0) {
                return;
            }
            Queue<Object> queue = this.a;
            CoreSubscriber<? super R> coreSubscriber = this.j;
            int iAddAndGet = 1;
            while (!this.c.isDisposed()) {
                if (this.p != null) {
                    queue.clear();
                    this.c.dispose();
                    u(coreSubscriber);
                    return;
                }
                boolean z = this.n == 0;
                Integer num = (Integer) queue.poll();
                boolean z2 = num == null;
                if (z && z2) {
                    Iterator<Sinks.Many<TRight>> it = this.d.values().iterator();
                    while (it.hasNext()) {
                        it.next().emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                    }
                    this.d.clear();
                    this.e.clear();
                    this.c.dispose();
                    coreSubscriber.onComplete();
                    return;
                }
                if (z2) {
                    iAddAndGet = q.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = queue.poll();
                    if (num == u) {
                        Sinks.Many manyOnBackpressureBuffer = Sinks.unsafe().many().unicast().onBackpressureBuffer(this.i.get());
                        int i = this.k;
                        this.k = i + 1;
                        this.d.put(Integer.valueOf(i), (Sinks.Many<TRight>) manyOnBackpressureBuffer);
                        try {
                            Publisher publisherApply = this.f.apply(objPoll);
                            Objects.requireNonNull(publisherApply, "The leftEnd returned a null Publisher");
                            Publisher publisher = publisherApply;
                            LeftRightEndSubscriber leftRightEndSubscriber = new LeftRightEndSubscriber(this, true, i);
                            this.c.add(leftRightEndSubscriber);
                            publisher.subscribe(leftRightEndSubscriber);
                            if (this.p != null) {
                                this.c.dispose();
                                queue.clear();
                                u(coreSubscriber);
                                return;
                            }
                            try {
                                R rApply = this.h.apply(objPoll, manyOnBackpressureBuffer.asFlux());
                                Objects.requireNonNull(rApply, "The resultSelector returned a null value");
                                if (this.o == 0) {
                                    Exceptions.addThrowable(t, this, Exceptions.failWithOverflow());
                                    u(coreSubscriber);
                                    return;
                                } else {
                                    coreSubscriber.onNext(rApply);
                                    Operators.produced(s, this, 1L);
                                    Iterator<TRight> it2 = this.e.values().iterator();
                                    while (it2.hasNext()) {
                                        manyOnBackpressureBuffer.emitNext(it2.next(), Sinks.EmitFailureHandler.FAIL_FAST);
                                    }
                                }
                            } catch (Throwable th) {
                                Exceptions.addThrowable(t, this, Operators.onOperatorError(this, th, manyOnBackpressureBuffer, this.j.currentContext()));
                                u(coreSubscriber);
                                return;
                            }
                        } catch (Throwable th2) {
                            Exceptions.addThrowable(t, this, Operators.onOperatorError(this, th2, objPoll, this.j.currentContext()));
                            u(coreSubscriber);
                            return;
                        }
                    } else if (num == v) {
                        int i2 = this.l;
                        this.l = i2 + 1;
                        this.e.put(Integer.valueOf(i2), (TRight) objPoll);
                        try {
                            Publisher publisherApply2 = this.g.apply(objPoll);
                            Objects.requireNonNull(publisherApply2, "The rightEnd returned a null Publisher");
                            Publisher publisher2 = publisherApply2;
                            LeftRightEndSubscriber leftRightEndSubscriber2 = new LeftRightEndSubscriber(this, false, i2);
                            this.c.add(leftRightEndSubscriber2);
                            publisher2.subscribe(leftRightEndSubscriber2);
                            if (this.p != null) {
                                queue.clear();
                                this.c.dispose();
                                u(coreSubscriber);
                                return;
                            } else {
                                Iterator<Sinks.Many<TRight>> it3 = this.d.values().iterator();
                                while (it3.hasNext()) {
                                    it3.next().emitNext(objPoll, Sinks.EmitFailureHandler.FAIL_FAST);
                                }
                            }
                        } catch (Throwable th3) {
                            Exceptions.addThrowable(t, this, Operators.onOperatorError(this, th3, objPoll, this.j.currentContext()));
                            u(coreSubscriber);
                            return;
                        }
                    } else if (num == w) {
                        LeftRightEndSubscriber leftRightEndSubscriber3 = (LeftRightEndSubscriber) objPoll;
                        Sinks.Many<TRight> manyRemove = this.d.remove(Integer.valueOf(leftRightEndSubscriber3.c));
                        this.c.remove(leftRightEndSubscriber3);
                        if (manyRemove != null) {
                            manyRemove.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                        }
                    } else if (num == x) {
                        LeftRightEndSubscriber leftRightEndSubscriber4 = (LeftRightEndSubscriber) objPoll;
                        this.e.remove(Integer.valueOf(leftRightEndSubscriber4.c));
                        this.c.remove(leftRightEndSubscriber4);
                    }
                }
            }
            queue.clear();
        }

        @Override // reactor.core.publisher.FluxGroupJoin.JoinSupport
        public void c(boolean z, LeftRightEndSubscriber leftRightEndSubscriber) {
            this.b.test(z ? w : x, leftRightEndSubscriber);
            b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.c.isDisposed()) {
                return;
            }
            this.c.dispose();
            if (q.getAndIncrement(this) == 0) {
                this.a.clear();
            }
        }

        @Override // reactor.core.publisher.FluxGroupJoin.JoinSupport
        public void f(LeftRightSubscriber leftRightSubscriber) {
            this.c.remove(leftRightSubscriber);
            r.decrementAndGet(this);
            b();
        }

        @Override // reactor.core.publisher.FluxGroupJoin.JoinSupport
        public void i(boolean z, Object obj) {
            this.b.test(z ? u : v, obj);
            b();
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.concat(this.d.values().stream().map(new Function() { // from class: reactor.core.publisher.s1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Scannable.from((Sinks.Many) obj);
                }
            }), Scannable.from(this.c).inners());
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(s, this, j);
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.o);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.c.isDisposed());
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.a.size() / 2);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.n == 0);
            }
            return attr == Scannable.Attr.ERROR ? this.p : super.scanUnsafe(attr);
        }

        public void u(Subscriber<?> subscriber) {
            Throwable thTerminate = Exceptions.terminate(t, this);
            Iterator<Sinks.Many<TRight>> it = this.d.values().iterator();
            while (it.hasNext()) {
                it.next().emitError(thTerminate, Sinks.EmitFailureHandler.FAIL_FAST);
            }
            this.d.clear();
            this.e.clear();
            subscriber.onError(thTerminate);
        }
    }

    public interface JoinSupport<T> extends InnerProducer<T> {
        void a(Throwable th);

        void c(boolean z, LeftRightEndSubscriber leftRightEndSubscriber);

        void f(LeftRightSubscriber leftRightSubscriber);

        void i(boolean z, Object obj);
    }

    public static final class LeftRightEndSubscriber implements InnerConsumer<Object>, Disposable {
        public static final AtomicReferenceFieldUpdater<LeftRightEndSubscriber, Subscription> e = AtomicReferenceFieldUpdater.newUpdater(LeftRightEndSubscriber.class, Subscription.class, "d");
        public final JoinSupport<?> a;
        public final boolean b;
        public final int c;
        public volatile Subscription d;

        public LeftRightEndSubscriber(JoinSupport<?> joinSupport, boolean z, int i) {
            this.a = joinSupport;
            this.b = z;
            this.c = i;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.actual().currentContext();
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            Operators.terminate(e, this);
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return Operators.cancelledSubscription() == this.d;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.c(this.b, this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.a(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (Operators.terminate(e, this)) {
                this.a.c(this.b, this);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(e, this, subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(isDisposed());
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public static final class LeftRightSubscriber implements InnerConsumer<Object>, Disposable {
        public static final AtomicReferenceFieldUpdater<LeftRightSubscriber, Subscription> d = AtomicReferenceFieldUpdater.newUpdater(LeftRightSubscriber.class, Subscription.class, "c");
        public final JoinSupport<?> a;
        public final boolean b;
        public volatile Subscription c;

        public LeftRightSubscriber(JoinSupport<?> joinSupport, boolean z) {
            this.a = joinSupport;
            this.b = z;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.actual().currentContext();
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            Operators.terminate(d, this);
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return Operators.cancelledSubscription() == this.c;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.f(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.a(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.a.i(this.b, obj);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(d, this, subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(isDisposed());
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public FluxGroupJoin(Flux<TLeft> flux, Publisher<? extends TRight> publisher, Function<? super TLeft, ? extends Publisher<TLeftEnd>> function, Function<? super TRight, ? extends Publisher<TRightEnd>> function2, BiFunction<? super TLeft, ? super Flux<TRight>, ? extends R> biFunction, Supplier<? extends Queue<Object>> supplier, Supplier<? extends Queue<TRight>> supplier2) {
        super(flux);
        Objects.requireNonNull(publisher, "other");
        this.h = publisher;
        Objects.requireNonNull(function, "leftEnd");
        this.i = function;
        Objects.requireNonNull(function2, "rightEnd");
        this.j = function2;
        Objects.requireNonNull(supplier2, "processorQueueSupplier");
        this.l = supplier2;
        Objects.requireNonNull(biFunction, "resultSelector");
        this.k = biFunction;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super TLeft> u(CoreSubscriber<? super R> coreSubscriber) {
        GroupJoinSubscription groupJoinSubscription = new GroupJoinSubscription(coreSubscriber, this.i, this.j, this.k, this.l);
        coreSubscriber.onSubscribe(groupJoinSubscription);
        LeftRightSubscriber leftRightSubscriber = new LeftRightSubscriber(groupJoinSubscription, true);
        groupJoinSubscription.c.add(leftRightSubscriber);
        LeftRightSubscriber leftRightSubscriber2 = new LeftRightSubscriber(groupJoinSubscription, false);
        groupJoinSubscription.c.add(leftRightSubscriber2);
        this.source.subscribe((CoreSubscriber<? super Object>) leftRightSubscriber);
        this.h.subscribe(leftRightSubscriber2);
        return null;
    }
}
