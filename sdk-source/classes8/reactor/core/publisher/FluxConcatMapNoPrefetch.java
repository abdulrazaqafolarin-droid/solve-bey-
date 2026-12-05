package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxConcatMapNoPrefetch<T, R> extends InternalFluxOperator<T, R> {
    public final Function<? super T, ? extends Publisher<? extends R>> h;
    public final FluxConcatMap.ErrorMode i;

    /* JADX INFO: renamed from: reactor.core.publisher.FluxConcatMapNoPrefetch$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FluxConcatMapNoPrefetchSubscriber.State.values().length];
            a = iArr;
            try {
                iArr[FluxConcatMapNoPrefetchSubscriber.State.CANCELLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[FluxConcatMapNoPrefetchSubscriber.State.TERMINATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[FluxConcatMapNoPrefetchSubscriber.State.INITIAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[FluxConcatMapNoPrefetchSubscriber.State.REQUESTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[FluxConcatMapNoPrefetchSubscriber.State.ACTIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[FluxConcatMapNoPrefetchSubscriber.State.LAST_ACTIVE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static final class FluxConcatMapNoPrefetchSubscriber<T, R> implements FluxConcatMap.FluxConcatMapSupport<T, R> {
        public static final AtomicReferenceFieldUpdater<FluxConcatMapNoPrefetchSubscriber, State> h = AtomicReferenceFieldUpdater.newUpdater(FluxConcatMapNoPrefetchSubscriber.class, State.class, "a");
        public static final AtomicReferenceFieldUpdater<FluxConcatMapNoPrefetchSubscriber, Throwable> i = AtomicReferenceFieldUpdater.newUpdater(FluxConcatMapNoPrefetchSubscriber.class, Throwable.class, "b");
        public volatile State a;
        public volatile Throwable b;
        public final CoreSubscriber<? super R> c;
        public final FluxConcatMap.ConcatMapInner<R> d = new FluxConcatMap.ConcatMapInner<>(this);
        public final Function<? super T, ? extends Publisher<? extends R>> e;
        public final FluxConcatMap.ErrorMode f;
        public Subscription g;

        public enum State {
            INITIAL,
            REQUESTED,
            ACTIVE,
            LAST_ACTIVE,
            TERMINATED,
            CANCELLED
        }

        public FluxConcatMapNoPrefetchSubscriber(CoreSubscriber<? super R> coreSubscriber, Function<? super T, ? extends Publisher<? extends R>> function, FluxConcatMap.ErrorMode errorMode) {
            this.c = coreSubscriber;
            this.e = function;
            this.f = errorMode;
            h.lazySet(this, State.INITIAL);
        }

        @Override // reactor.core.publisher.FluxConcatMap.FluxConcatMapSupport
        public void a(Throwable th) {
            Context contextCurrentContext = currentContext();
            if (b(Operators.onNextInnerError(th, contextCurrentContext, null), contextCurrentContext, this.g)) {
                return;
            }
            k();
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super R> actual() {
            return this.c;
        }

        public final boolean b(@Nullable Throwable th, Context context, Subscription subscription) {
            State state;
            if (th == null) {
                return false;
            }
            if (!androidx.concurrent.futures.a.a(i, this, (Object) null, th)) {
                Operators.onErrorDropped(th, context);
            }
            if (this.f == FluxConcatMap.ErrorMode.END) {
                return false;
            }
            do {
                state = this.a;
                int i2 = AnonymousClass1.a[state.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    return true;
                }
            } while (!androidx.concurrent.futures.a.a(h, this, state, State.TERMINATED));
            subscription.cancel();
            synchronized (this) {
                this.c.onError(this.b);
            }
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            int i2 = AnonymousClass1.a[h.getAndSet(this, State.CANCELLED).ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    this.d.cancel();
                } else {
                    this.d.cancel();
                    this.g.cancel();
                }
            }
        }

        @Override // reactor.core.publisher.FluxConcatMap.FluxConcatMapSupport
        public void k() {
            while (true) {
                State state = this.a;
                int i2 = AnonymousClass1.a[state.ordinal()];
                if (i2 != 5) {
                    if (i2 != 6) {
                        return;
                    }
                    if (androidx.concurrent.futures.a.a(h, this, state, State.TERMINATED)) {
                        Throwable th = this.b;
                        if (th != null) {
                            this.c.onError(th);
                            return;
                        } else {
                            this.c.onComplete();
                            return;
                        }
                    }
                } else if (androidx.concurrent.futures.a.a(h, this, state, State.REQUESTED)) {
                    this.g.request(1L);
                    return;
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            while (true) {
                State state = this.a;
                int i2 = AnonymousClass1.a[state.ordinal()];
                if (i2 == 3 || i2 == 4) {
                    if (androidx.concurrent.futures.a.a(h, this, state, State.TERMINATED)) {
                        Throwable th = this.b;
                        if (th != null) {
                            this.c.onError(th);
                            return;
                        } else {
                            this.c.onComplete();
                            return;
                        }
                    }
                } else if (i2 != 5 || androidx.concurrent.futures.a.a(h, this, state, State.LAST_ACTIVE)) {
                    return;
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (b(th, currentContext(), this.d)) {
                return;
            }
            onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (!androidx.concurrent.futures.a.a(h, this, State.REQUESTED, State.ACTIVE)) {
                int i2 = AnonymousClass1.a[this.a.ordinal()];
                if (i2 == 1) {
                    Operators.onDiscard(t, currentContext());
                    return;
                } else {
                    if (i2 != 2) {
                        return;
                    }
                    Operators.onNextDropped(t, currentContext());
                    return;
                }
            }
            try {
                Publisher<? extends R> publisherApply = this.e.apply(t);
                Objects.requireNonNull(publisherApply, "The mapper returned a null Publisher");
                if (!(publisherApply instanceof Callable)) {
                    publisherApply.subscribe(this.d);
                    return;
                }
                Object objCall = ((Callable) publisherApply).call();
                if (objCall == null) {
                    k();
                } else if (this.d.H()) {
                    this.c.onNext(objCall);
                    k();
                } else {
                    FluxConcatMap.ConcatMapInner<R> concatMapInner = this.d;
                    concatMapInner.J(new FluxConcatMap.WeakScalarSubscription(objCall, concatMapInner));
                }
            } catch (Throwable th) {
                Context contextCurrentContext = this.c.currentContext();
                Operators.onDiscard(t, contextCurrentContext);
                if (b(Operators.onNextError(t, th, contextCurrentContext), contextCurrentContext, this.g)) {
                    return;
                }
                k();
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.g, subscription)) {
                this.g = subscription;
                this.c.onSubscribe(this);
            }
        }

        @Override // reactor.core.publisher.FluxConcatMap.FluxConcatMapSupport
        public synchronized void r(R r) {
            try {
                int i2 = AnonymousClass1.a[this.a.ordinal()];
                if (i2 == 5 || i2 == 6) {
                    this.c.onNext(r);
                } else {
                    Operators.onDiscard(r, currentContext());
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (androidx.concurrent.futures.a.a(h, this, State.INITIAL, State.REQUESTED)) {
                this.g.request(1L);
            }
            this.d.request(j);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.a == State.TERMINATED);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.a == State.CANCELLED);
            }
            if (attr == Scannable.Attr.DELAY_ERROR) {
                return Boolean.valueOf(this.f != FluxConcatMap.ErrorMode.IMMEDIATE);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxConcatMapNoPrefetch(Flux<? extends T> flux, Function<? super T, ? extends Publisher<? extends R>> function, FluxConcatMap.ErrorMode errorMode) {
        super(flux);
        Objects.requireNonNull(function, "mapper");
        this.h = function;
        this.i = errorMode;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return 0;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        if (FluxFlatMap.O1(this.source, coreSubscriber, this.h, false, true)) {
            return null;
        }
        return new FluxConcatMapNoPrefetchSubscriber(coreSubscriber, this.h, this.i);
    }
}
