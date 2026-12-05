package reactor.core.publisher;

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
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends InternalFluxOperator<TLeft, R> {
    public final Publisher<? extends TRight> h;
    public final Function<? super TLeft, ? extends Publisher<TLeftEnd>> i;
    public final Function<? super TRight, ? extends Publisher<TRightEnd>> j;
    public final BiFunction<? super TLeft, ? super TRight, ? extends R> k;

    public static final class JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> implements FluxGroupJoin.JoinSupport<R> {
        public static final AtomicIntegerFieldUpdater<JoinSubscription> p = AtomicIntegerFieldUpdater.newUpdater(JoinSubscription.class, "j");
        public static final AtomicIntegerFieldUpdater<JoinSubscription> q = AtomicIntegerFieldUpdater.newUpdater(JoinSubscription.class, "k");
        public static final AtomicLongFieldUpdater<JoinSubscription> r = AtomicLongFieldUpdater.newUpdater(JoinSubscription.class, "l");
        public static final AtomicReferenceFieldUpdater<JoinSubscription, Throwable> s = AtomicReferenceFieldUpdater.newUpdater(JoinSubscription.class, Throwable.class, "m");
        public static final Integer t = 1;
        public static final Integer u = 2;
        public static final Integer v = 3;
        public static final Integer w = 4;
        public final Queue<Object> a;
        public final BiPredicate<Object, Object> b;
        public final Disposable.Composite c = Disposables.composite();
        public final Map<Integer, TLeft> d;
        public final Map<Integer, TRight> e;
        public final Function<? super TLeft, ? extends Publisher<TLeftEnd>> f;
        public final Function<? super TRight, ? extends Publisher<TRightEnd>> g;
        public final BiFunction<? super TLeft, ? super TRight, ? extends R> h;
        public final CoreSubscriber<? super R> i;
        public volatile int j;
        public volatile int k;
        public volatile long l;
        public volatile Throwable m;
        public int n;
        public int o;

        public JoinSubscription(CoreSubscriber<? super R> coreSubscriber, Function<? super TLeft, ? extends Publisher<TLeftEnd>> function, Function<? super TRight, ? extends Publisher<TRightEnd>> function2, BiFunction<? super TLeft, ? super TRight, ? extends R> biFunction) {
            this.i = coreSubscriber;
            Queue<Object> queue = (Queue) Queues.unboundedMultiproducer().get();
            this.a = queue;
            this.b = (BiPredicate) queue;
            this.d = new LinkedHashMap();
            this.e = new LinkedHashMap();
            this.f = function;
            this.g = function2;
            this.h = biFunction;
            q.lazySet(this, 2);
        }

        @Override // reactor.core.publisher.FluxGroupJoin.JoinSupport
        public void a(Throwable th) {
            if (!Exceptions.addThrowable(s, this, th)) {
                Operators.onErrorDropped(th, this.i.currentContext());
            } else {
                q.decrementAndGet(this);
                b();
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super R> actual() {
            return this.i;
        }

        public void b() {
            int i;
            if (p.getAndIncrement(this) != 0) {
                return;
            }
            Queue<Object> queue = this.a;
            CoreSubscriber<? super R> coreSubscriber = this.i;
            boolean z = true;
            int iAddAndGet = 1;
            while (!this.c.isDisposed()) {
                if (this.m != null) {
                    queue.clear();
                    this.c.dispose();
                    u(coreSubscriber);
                    return;
                }
                boolean z2 = this.k == 0 ? z : false;
                Integer num = (Integer) queue.poll();
                boolean z3 = num == null ? z : false;
                if (z2 && z3) {
                    this.d.clear();
                    this.e.clear();
                    this.c.dispose();
                    coreSubscriber.onComplete();
                    return;
                }
                if (z3) {
                    iAddAndGet = p.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = queue.poll();
                    if (num == t) {
                        int i2 = this.n;
                        this.n = i2 + 1;
                        this.d.put(Integer.valueOf(i2), (TLeft) objPoll);
                        try {
                            Publisher publisherApply = this.f.apply(objPoll);
                            Objects.requireNonNull(publisherApply, "The leftEnd returned a null Publisher");
                            Publisher publisher = publisherApply;
                            FluxGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber = new FluxGroupJoin.LeftRightEndSubscriber(this, z, i2);
                            this.c.add(leftRightEndSubscriber);
                            publisher.subscribe(leftRightEndSubscriber);
                            if (this.m != null) {
                                queue.clear();
                                this.c.dispose();
                                u(coreSubscriber);
                                return;
                            }
                            long j = this.l;
                            i = iAddAndGet;
                            long j2 = 0;
                            for (TRight tright : this.e.values()) {
                                try {
                                    R rApply = this.h.apply(objPoll, tright);
                                    Objects.requireNonNull(rApply, "The resultSelector returned a null value");
                                    if (j2 == j) {
                                        Exceptions.addThrowable(s, this, Exceptions.failWithOverflow("Could not emit value due to lack of requests"));
                                        queue.clear();
                                        this.c.dispose();
                                        u(coreSubscriber);
                                        return;
                                    }
                                    coreSubscriber.onNext(rApply);
                                    j2++;
                                } catch (Throwable th) {
                                    Exceptions.addThrowable(s, this, Operators.onOperatorError(this, th, tright, this.i.currentContext()));
                                    u(coreSubscriber);
                                    return;
                                }
                            }
                            if (j2 != 0) {
                                Operators.produced(r, this, j2);
                            }
                        } catch (Throwable th2) {
                            Exceptions.addThrowable(s, this, Operators.onOperatorError(this, th2, objPoll, this.i.currentContext()));
                            u(coreSubscriber);
                            return;
                        }
                    } else {
                        i = iAddAndGet;
                        if (num == u) {
                            int i3 = this.o;
                            this.o = i3 + 1;
                            this.e.put(Integer.valueOf(i3), (TRight) objPoll);
                            try {
                                Publisher publisherApply2 = this.g.apply(objPoll);
                                Objects.requireNonNull(publisherApply2, "The rightEnd returned a null Publisher");
                                Publisher publisher2 = publisherApply2;
                                FluxGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber2 = new FluxGroupJoin.LeftRightEndSubscriber(this, false, i3);
                                this.c.add(leftRightEndSubscriber2);
                                publisher2.subscribe(leftRightEndSubscriber2);
                                if (this.m != null) {
                                    queue.clear();
                                    this.c.dispose();
                                    u(coreSubscriber);
                                    return;
                                }
                                long j3 = this.l;
                                long j4 = 0;
                                for (TLeft tleft : this.d.values()) {
                                    try {
                                        R rApply2 = this.h.apply(tleft, objPoll);
                                        Objects.requireNonNull(rApply2, "The resultSelector returned a null value");
                                        if (j4 == j3) {
                                            Exceptions.addThrowable(s, this, Exceptions.failWithOverflow("Could not emit value due to lack of requests"));
                                            queue.clear();
                                            this.c.dispose();
                                            u(coreSubscriber);
                                            return;
                                        }
                                        coreSubscriber.onNext(rApply2);
                                        j4++;
                                    } catch (Throwable th3) {
                                        Exceptions.addThrowable(s, this, Operators.onOperatorError(this, th3, tleft, this.i.currentContext()));
                                        u(coreSubscriber);
                                        return;
                                    }
                                }
                                if (j4 != 0) {
                                    Operators.produced(r, this, j4);
                                }
                            } catch (Throwable th4) {
                                Exceptions.addThrowable(s, this, Operators.onOperatorError(this, th4, objPoll, this.i.currentContext()));
                                u(coreSubscriber);
                                return;
                            }
                        } else if (num == v) {
                            FluxGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber3 = (FluxGroupJoin.LeftRightEndSubscriber) objPoll;
                            this.d.remove(Integer.valueOf(leftRightEndSubscriber3.c));
                            this.c.remove(leftRightEndSubscriber3);
                        } else if (num == w) {
                            FluxGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber4 = (FluxGroupJoin.LeftRightEndSubscriber) objPoll;
                            this.e.remove(Integer.valueOf(leftRightEndSubscriber4.c));
                            this.c.remove(leftRightEndSubscriber4);
                        }
                    }
                    iAddAndGet = i;
                    z = true;
                }
            }
            queue.clear();
        }

        @Override // reactor.core.publisher.FluxGroupJoin.JoinSupport
        public void c(boolean z, FluxGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber) {
            this.b.test(z ? v : w, leftRightEndSubscriber);
            b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.c.isDisposed()) {
                return;
            }
            this.c.dispose();
            if (p.getAndIncrement(this) == 0) {
                this.a.clear();
            }
        }

        @Override // reactor.core.publisher.FluxGroupJoin.JoinSupport
        public void f(FluxGroupJoin.LeftRightSubscriber leftRightSubscriber) {
            this.c.remove(leftRightSubscriber);
            q.decrementAndGet(this);
            b();
        }

        @Override // reactor.core.publisher.FluxGroupJoin.JoinSupport
        public void i(boolean z, Object obj) {
            this.b.test(z ? t : u, obj);
            b();
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Scannable.from(this.c).inners();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(r, this, j);
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.l);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.c.isDisposed());
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.a.size() / 2);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.k == 0);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.m;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u(Subscriber<?> subscriber) {
            Throwable thTerminate = Exceptions.terminate(s, this);
            this.d.clear();
            this.e.clear();
            subscriber.onError(thTerminate);
        }
    }

    public FluxJoin(Flux<TLeft> flux, Publisher<? extends TRight> publisher, Function<? super TLeft, ? extends Publisher<TLeftEnd>> function, Function<? super TRight, ? extends Publisher<TRightEnd>> function2, BiFunction<? super TLeft, ? super TRight, ? extends R> biFunction) {
        super(flux);
        Objects.requireNonNull(publisher, "other");
        this.h = publisher;
        Objects.requireNonNull(function, "leftEnd");
        this.i = function;
        Objects.requireNonNull(function2, "rightEnd");
        this.j = function2;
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
        JoinSubscription joinSubscription = new JoinSubscription(coreSubscriber, this.i, this.j, this.k);
        coreSubscriber.onSubscribe(joinSubscription);
        FluxGroupJoin.LeftRightSubscriber leftRightSubscriber = new FluxGroupJoin.LeftRightSubscriber(joinSubscription, true);
        joinSubscription.c.add(leftRightSubscriber);
        FluxGroupJoin.LeftRightSubscriber leftRightSubscriber2 = new FluxGroupJoin.LeftRightSubscriber(joinSubscription, false);
        joinSubscription.c.add(leftRightSubscriber2);
        this.source.subscribe((CoreSubscriber<? super Object>) leftRightSubscriber);
        this.h.subscribe(leftRightSubscriber2);
        return null;
    }
}
