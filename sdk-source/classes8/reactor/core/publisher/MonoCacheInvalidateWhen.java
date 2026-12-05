package reactor.core.publisher;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Consumer;
import java.util.function.Function;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.Logger;
import reactor.util.Loggers;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoCacheInvalidateWhen<T> extends InternalMonoOperator<T, T> {
    public static final Logger f = Loggers.getLogger((Class<?>) MonoCacheInvalidateWhen.class);
    public static final AtomicReferenceFieldUpdater<MonoCacheInvalidateWhen, MonoCacheInvalidateIf.State> g = AtomicReferenceFieldUpdater.newUpdater(MonoCacheInvalidateWhen.class, MonoCacheInvalidateIf.State.class, "e");
    public final Function<? super T, Mono<Void>> c;

    @Nullable
    public final Consumer<? super T> d;
    public volatile MonoCacheInvalidateIf.State<T> e;

    public static final class CacheMonoSubscriber<T> extends Operators.MonoSubscriber<T, T> {
        public CoordinatorSubscriber<T> c;

        public CacheMonoSubscriber(CoreSubscriber<? super T> coreSubscriber) {
            super(coreSubscriber);
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            CoordinatorSubscriber<T> coordinatorSubscriber = this.c;
            if (coordinatorSubscriber != null) {
                coordinatorSubscriber.I(this);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.c.a;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public static final class CoordinatorSubscriber<T> implements InnerConsumer<T>, MonoCacheInvalidateIf.State<T> {
        public static final AtomicReferenceFieldUpdater<CoordinatorSubscriber, CacheMonoSubscriber[]> d = AtomicReferenceFieldUpdater.newUpdater(CoordinatorSubscriber.class, CacheMonoSubscriber[].class, "c");
        public static final CacheMonoSubscriber[] e = new CacheMonoSubscriber[0];
        public static final CacheMonoSubscriber[] f = new CacheMonoSubscriber[0];
        public final MonoCacheInvalidateWhen<T> a;
        public Subscription b;
        public volatile CacheMonoSubscriber<T>[] c = f;

        public CoordinatorSubscriber(MonoCacheInvalidateWhen<T> monoCacheInvalidateWhen) {
            this.a = monoCacheInvalidateWhen;
        }

        public boolean H(MonoCacheInvalidateIf.State<T> state, Throwable th) {
            if (!androidx.concurrent.futures.a.a(MonoCacheInvalidateWhen.g, this.a, state, MonoCacheInvalidateIf.e)) {
                return false;
            }
            for (CacheMonoSubscriber cacheMonoSubscriber : d.getAndSet(this, e)) {
                cacheMonoSubscriber.onError(th);
            }
            return true;
        }

        public final void I(CacheMonoSubscriber<T> cacheMonoSubscriber) {
            while (true) {
                CacheMonoSubscriber<T>[] cacheMonoSubscriberArr = this.c;
                if (cacheMonoSubscriberArr == e || cacheMonoSubscriberArr == f) {
                    return;
                }
                int length = cacheMonoSubscriberArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (cacheMonoSubscriberArr[i] == cacheMonoSubscriber) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length != 1) {
                    CacheMonoSubscriber[] cacheMonoSubscriberArr2 = new CacheMonoSubscriber[length - 1];
                    System.arraycopy(cacheMonoSubscriberArr, 0, cacheMonoSubscriberArr2, 0, i);
                    System.arraycopy(cacheMonoSubscriberArr, i + 1, cacheMonoSubscriberArr2, i, (length - i) - 1);
                    if (androidx.concurrent.futures.a.a(d, this, cacheMonoSubscriberArr, cacheMonoSubscriberArr2)) {
                        return;
                    }
                } else if (androidx.concurrent.futures.a.a(d, this, cacheMonoSubscriberArr, e)) {
                    if (this.a.y1(this)) {
                        this.b.cancel();
                        return;
                    }
                    return;
                }
            }
        }

        public final boolean b(CacheMonoSubscriber<T> cacheMonoSubscriber) {
            CacheMonoSubscriber<T>[] cacheMonoSubscriberArr;
            CacheMonoSubscriber[] cacheMonoSubscriberArr2;
            do {
                cacheMonoSubscriberArr = this.c;
                if (cacheMonoSubscriberArr == e) {
                    return false;
                }
                int length = cacheMonoSubscriberArr.length;
                cacheMonoSubscriberArr2 = new CacheMonoSubscriber[length + 1];
                System.arraycopy(cacheMonoSubscriberArr, 0, cacheMonoSubscriberArr2, 0, length);
                cacheMonoSubscriberArr2[length] = cacheMonoSubscriber;
            } while (!androidx.concurrent.futures.a.a(d, this, cacheMonoSubscriberArr, cacheMonoSubscriberArr2));
            return true;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return Operators.o(this.c);
        }

        @Override // reactor.core.publisher.MonoCacheInvalidateIf.State
        @Nullable
        public T get() {
            throw new UnsupportedOperationException("coordinator State#get shouldn't be used");
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.a.e == this) {
                H(this, new NoSuchElementException("cacheInvalidateWhen expects a value, source completed empty"));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.a.e != this) {
                Operators.p(th, this.c);
            } else {
                H(this, th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.a.e != this) {
                Operators.q(t, this.c);
            } else {
                u(t);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.b, subscription)) {
                this.b = subscription;
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        public void u(T t) {
            MonoCacheInvalidateIf.ValueState valueState = new MonoCacheInvalidateIf.ValueState(t);
            if (androidx.concurrent.futures.a.a(MonoCacheInvalidateWhen.g, this.a, this, valueState)) {
                try {
                    Mono<Void> monoApply = this.a.c.apply(t);
                    Objects.requireNonNull(monoApply, "invalidationTriggerGenerator produced a null trigger");
                    Mono<Void> mono = monoApply;
                    for (CacheMonoSubscriber cacheMonoSubscriber : d.getAndSet(this, e)) {
                        cacheMonoSubscriber.complete(t);
                    }
                    mono.subscribe((CoreSubscriber<? super Void>) new TriggerSubscriber(this.a));
                } catch (Throwable th) {
                    if (H(valueState, th)) {
                        this.a.B1(t);
                    }
                }
            }
        }
    }

    public MonoCacheInvalidateWhen(Mono<T> mono, Function<? super T, Mono<Void>> function, @Nullable Consumer<? super T> consumer) {
        super(mono);
        Objects.requireNonNull(function, "invalidationTriggerGenerator");
        this.c = function;
        this.d = consumer;
        this.e = (MonoCacheInvalidateIf.State<T>) MonoCacheInvalidateIf.e;
    }

    public static /* synthetic */ String A1(Object obj, boolean z) {
        if (!z) {
            return "Failed to apply invalidate handler";
        }
        return "Failed to apply invalidate handler on value " + obj;
    }

    public void B1(@Nullable final T t) {
        Consumer<? super T> consumer;
        if (t == null || (consumer = this.d) == null) {
            return;
        }
        try {
            consumer.accept(t);
        } catch (Throwable th) {
            f.warnOrDebug(new Logger.ChoiceOfMessageSupplier() { // from class: reactor.core.publisher.b4
                @Override // reactor.util.Logger.ChoiceOfMessageSupplier
                public final String get(boolean z) {
                    return MonoCacheInvalidateWhen.A1(t, z);
                }
            }, th);
        }
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        CoordinatorSubscriber<T> coordinatorSubscriber;
        boolean z;
        CacheMonoSubscriber<T> cacheMonoSubscriber = new CacheMonoSubscriber<>(coreSubscriber);
        coreSubscriber.onSubscribe(cacheMonoSubscriber);
        while (true) {
            MonoCacheInvalidateIf.State<T> state = this.e;
            MonoCacheInvalidateIf.State<?> state2 = MonoCacheInvalidateIf.e;
            if (state != state2 && !(state instanceof CoordinatorSubscriber)) {
                cacheMonoSubscriber.complete(state.get());
                return null;
            }
            if (state == state2) {
                coordinatorSubscriber = new CoordinatorSubscriber<>(this);
                if (androidx.concurrent.futures.a.a(g, this, state2, coordinatorSubscriber)) {
                    z = true;
                } else {
                    continue;
                }
            } else {
                coordinatorSubscriber = (CoordinatorSubscriber) state;
                z = false;
            }
            if (coordinatorSubscriber.b(cacheMonoSubscriber)) {
                if (cacheMonoSubscriber.isCancelled()) {
                    coordinatorSubscriber.I(cacheMonoSubscriber);
                } else {
                    cacheMonoSubscriber.c = coordinatorSubscriber;
                }
                if (z) {
                    this.source.subscribe((CoreSubscriber<? super Object>) coordinatorSubscriber);
                }
                return null;
            }
        }
    }

    public boolean y1(MonoCacheInvalidateIf.State<T> state) {
        if (!androidx.concurrent.futures.a.a(g, this, state, MonoCacheInvalidateIf.e)) {
            return false;
        }
        if (!(state instanceof MonoCacheInvalidateIf.ValueState)) {
            return true;
        }
        f.trace("invalidated {}", state.get());
        B1(state.get());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void z1() {
        MonoCacheInvalidateIf.State andSet = g.getAndSet(this, MonoCacheInvalidateIf.e);
        if (andSet instanceof MonoCacheInvalidateIf.ValueState) {
            f.trace("invalidated {}", andSet.get());
            B1(andSet.get());
        }
    }

    public static final class TriggerSubscriber implements InnerConsumer<Void> {
        public final MonoCacheInvalidateWhen<?> a;

        public TriggerSubscriber(MonoCacheInvalidateWhen<?> monoCacheInvalidateWhen) {
            this.a = monoCacheInvalidateWhen;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return Context.empty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.z1();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            MonoCacheInvalidateWhen.f.debug("Invalidation triggered by onError(" + th + ")");
            this.a.z1();
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            subscription.request(1L);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.a;
            }
            boolean z = true;
            if (attr != Scannable.Attr.TERMINATED) {
                if (attr == Scannable.Attr.RUN_STYLE) {
                    return Scannable.Attr.RunStyle.SYNC;
                }
                return attr == Scannable.Attr.PREFETCH ? 1 : null;
            }
            if (this.a.e != MonoCacheInvalidateIf.e && !(this.a.e instanceof CoordinatorSubscriber)) {
                z = false;
            }
            return Boolean.valueOf(z);
        }

        @Override // org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onNext(Void r1) {
        }
    }
}
