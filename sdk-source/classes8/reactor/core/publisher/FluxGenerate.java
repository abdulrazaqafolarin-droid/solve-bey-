package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxGenerate<T, S> extends Flux<T> implements Fuseable, SourceProducer<T> {
    public static final Callable j = new Callable() { // from class: reactor.core.publisher.p1
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return FluxGenerate.T1();
        }
    };
    public final Callable<S> g;
    public final BiFunction<S, SynchronousSink<T>, S> h;
    public final Consumer<? super S> i;

    public static final class GenerateSubscription<T, S> implements Fuseable.QueueSubscription<T>, InnerProducer<T>, SynchronousSink<T> {
        public static final AtomicLongFieldUpdater<GenerateSubscription> l = AtomicLongFieldUpdater.newUpdater(GenerateSubscription.class, "k");
        public final CoreSubscriber<? super T> a;
        public final BiFunction<S, SynchronousSink<T>, S> b;
        public final Consumer<? super S> c;
        public volatile boolean d;
        public S e;
        public boolean f;
        public boolean g;
        public boolean h;
        public T i;
        public Throwable j;
        public volatile long k;

        public GenerateSubscription(CoreSubscriber<? super T> coreSubscriber, S s, BiFunction<S, SynchronousSink<T>, S> biFunction, Consumer<? super S> consumer) {
            this.a = coreSubscriber;
            this.e = s;
            this.b = biFunction;
            this.c = consumer;
        }

        public void H(long j) {
            S sApply = this.e;
            BiFunction<S, SynchronousSink<T>, S> biFunction = this.b;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        j = this.k;
                        if (j == j2) {
                            break;
                        }
                    } else {
                        if (this.d) {
                            b(sApply);
                            return;
                        }
                        try {
                            sApply = biFunction.apply(sApply, this);
                            if (this.f || this.d) {
                                b(sApply);
                                return;
                            } else if (!this.g) {
                                b(sApply);
                                this.a.onError(new IllegalStateException("The generator didn't call any of the SynchronousSink method"));
                                return;
                            } else {
                                j2++;
                                this.g = false;
                            }
                        } catch (Throwable th) {
                            b(sApply);
                            this.a.onError(th);
                            return;
                        }
                    }
                }
                this.e = sApply;
                j = l.addAndGet(this, -j2);
            } while (j != 0);
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public void b(S s) {
            try {
                this.e = null;
                this.c.accept(s);
            } catch (Throwable th) {
                Operators.onErrorDropped(th, this.a.currentContext());
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.d) {
                return;
            }
            this.d = true;
            if (l.getAndIncrement(this) == 0) {
                b(this.e);
            }
        }

        @Override // java.util.Collection
        public void clear() {
            this.j = null;
            this.i = null;
        }

        @Override // reactor.core.publisher.SynchronousSink
        public void complete() {
            if (this.f) {
                return;
            }
            this.f = true;
            if (this.h) {
                return;
            }
            this.a.onComplete();
        }

        @Override // reactor.core.publisher.SynchronousSink
        public ContextView contextView() {
            return this.a.currentContext();
        }

        @Override // reactor.core.publisher.SynchronousSink
        @Deprecated
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // reactor.core.publisher.SynchronousSink
        public void error(Throwable th) {
            if (this.f) {
                return;
            }
            this.f = true;
            if (this.h) {
                this.j = th;
            } else {
                this.a.onError(th);
            }
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.f;
        }

        @Override // reactor.core.publisher.SynchronousSink
        public void next(T t) {
            if (this.f) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            if (this.g) {
                error(new IllegalStateException("More than one call to onNext"));
                return;
            }
            if (t == null) {
                error(new NullPointerException("The generator produced a null value"));
                return;
            }
            this.g = true;
            if (this.h) {
                this.i = t;
            } else {
                this.a.onNext(t);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            S s = this.e;
            if (this.f) {
                b(s);
                Throwable th = this.j;
                if (th == null) {
                    return null;
                }
                this.j = null;
                throw Exceptions.propagate(th);
            }
            try {
                S sApply = this.b.apply(s, this);
                if (this.g) {
                    T t = this.i;
                    this.i = null;
                    this.g = false;
                    this.e = sApply;
                    return t;
                }
                b(sApply);
                if (!this.f) {
                    throw new IllegalStateException("The generator didn't call any of the SynchronousSink method");
                }
                Throwable th2 = this.j;
                if (th2 == null) {
                    return null;
                }
                this.j = null;
                throw Exceptions.propagate(th2);
            } catch (Throwable th3) {
                b(s);
                throw th3;
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j) && Operators.addCap(l, this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    u();
                } else {
                    H(j);
                }
            }
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if ((i & 1) == 0 || (i & 4) != 0) {
                return 0;
            }
            this.h = true;
            return 1;
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.f);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.k);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.d);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.j;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return isEmpty() ? 0 : -1;
        }

        public void u() {
            S sApply = this.e;
            BiFunction<S, SynchronousSink<T>, S> biFunction = this.b;
            while (!this.d) {
                try {
                    sApply = biFunction.apply(sApply, this);
                    if (this.f || this.d) {
                        b(sApply);
                        return;
                    } else {
                        if (!this.g) {
                            b(sApply);
                            this.a.onError(new IllegalStateException("The generator didn't call any of the SynchronousSink method"));
                            return;
                        }
                        this.g = false;
                    }
                } catch (Throwable th) {
                    b(sApply);
                    this.a.onError(Operators.onOperatorError(th, this.a.currentContext()));
                    return;
                }
            }
            b(sApply);
        }
    }

    public FluxGenerate(final Consumer<SynchronousSink<T>> consumer) {
        this(j, new BiFunction() { // from class: reactor.core.publisher.r1
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return FluxGenerate.R1(consumer, obj, (SynchronousSink) obj2);
            }
        });
    }

    public static /* synthetic */ Object R1(Consumer consumer, Object obj, SynchronousSink synchronousSink) {
        consumer.accept(synchronousSink);
        return null;
    }

    public static /* synthetic */ Object T1() throws Exception {
        return null;
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        try {
            coreSubscriber.onSubscribe(new GenerateSubscription(coreSubscriber, this.g.call(), this.h, this.i));
        } catch (Throwable th) {
            Operators.error(coreSubscriber, Operators.onOperatorError(th, coreSubscriber.currentContext()));
        }
    }

    public FluxGenerate(Callable<S> callable, BiFunction<S, SynchronousSink<T>, S> biFunction) {
        this(callable, biFunction, new Consumer() { // from class: reactor.core.publisher.q1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                FluxGenerate.S1(obj);
            }
        });
    }

    public FluxGenerate(Callable<S> callable, BiFunction<S, SynchronousSink<T>, S> biFunction, Consumer<? super S> consumer) {
        Objects.requireNonNull(callable, "stateSupplier");
        this.g = callable;
        Objects.requireNonNull(biFunction, "generator");
        this.h = biFunction;
        Objects.requireNonNull(consumer, "stateConsumer");
        this.i = consumer;
    }

    public static /* synthetic */ void S1(Object obj) {
    }
}
