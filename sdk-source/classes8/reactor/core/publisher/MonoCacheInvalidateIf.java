package reactor.core.publisher;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Predicate;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoCacheInvalidateIf<T> extends InternalMonoOperator<T, T> {
    public static final State<?> e = new State<Object>() { // from class: reactor.core.publisher.MonoCacheInvalidateIf.1
        @Override // reactor.core.publisher.MonoCacheInvalidateIf.State
        @Nullable
        public Object get() {
            return null;
        }
    };
    public static final AtomicReferenceFieldUpdater<MonoCacheInvalidateIf, State> f = AtomicReferenceFieldUpdater.newUpdater(MonoCacheInvalidateIf.class, State.class, "d");
    public final Predicate<? super T> c;
    public volatile State<T> d;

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
                coordinatorSubscriber.H(this);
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

    public static final class CoordinatorSubscriber<T> implements InnerConsumer<T>, State<T> {
        public static final AtomicReferenceFieldUpdater<CoordinatorSubscriber, Subscription> f = AtomicReferenceFieldUpdater.newUpdater(CoordinatorSubscriber.class, Subscription.class, "d");
        public static final AtomicReferenceFieldUpdater<CoordinatorSubscriber, CacheMonoSubscriber[]> g = AtomicReferenceFieldUpdater.newUpdater(CoordinatorSubscriber.class, CacheMonoSubscriber[].class, "e");
        public static final CacheMonoSubscriber[] h = new CacheMonoSubscriber[0];
        public static final CacheMonoSubscriber[] i = new CacheMonoSubscriber[0];
        public final MonoCacheInvalidateIf<T> a;
        public final Mono<? extends T> b;
        public volatile Subscription d;
        public boolean c = false;
        public volatile CacheMonoSubscriber<T>[] e = i;

        public CoordinatorSubscriber(MonoCacheInvalidateIf<T> monoCacheInvalidateIf, Mono<? extends T> mono) {
            this.a = monoCacheInvalidateIf;
            this.b = mono;
        }

        public final void H(CacheMonoSubscriber<T> cacheMonoSubscriber) {
            while (true) {
                CacheMonoSubscriber<T>[] cacheMonoSubscriberArr = this.e;
                if (cacheMonoSubscriberArr == h || cacheMonoSubscriberArr == i) {
                    return;
                }
                int length = cacheMonoSubscriberArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        i2 = -1;
                        break;
                    } else if (cacheMonoSubscriberArr[i2] == cacheMonoSubscriber) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 < 0) {
                    return;
                }
                if (length != 1) {
                    CacheMonoSubscriber[] cacheMonoSubscriberArr2 = new CacheMonoSubscriber[length - 1];
                    System.arraycopy(cacheMonoSubscriberArr, 0, cacheMonoSubscriberArr2, 0, i2);
                    System.arraycopy(cacheMonoSubscriberArr, i2 + 1, cacheMonoSubscriberArr2, i2, (length - i2) - 1);
                    if (androidx.concurrent.futures.a.a(g, this, cacheMonoSubscriberArr, cacheMonoSubscriberArr2)) {
                        return;
                    }
                } else if (androidx.concurrent.futures.a.a(g, this, cacheMonoSubscriberArr, h)) {
                    this.d.cancel();
                    androidx.concurrent.futures.a.a(MonoCacheInvalidateIf.f, this.a, this, MonoCacheInvalidateIf.e);
                    return;
                }
            }
        }

        public final boolean b(CacheMonoSubscriber<T> cacheMonoSubscriber) {
            CacheMonoSubscriber<T>[] cacheMonoSubscriberArr;
            CacheMonoSubscriber[] cacheMonoSubscriberArr2;
            do {
                cacheMonoSubscriberArr = this.e;
                if (cacheMonoSubscriberArr == h) {
                    return false;
                }
                int length = cacheMonoSubscriberArr.length;
                cacheMonoSubscriberArr2 = new CacheMonoSubscriber[length + 1];
                System.arraycopy(cacheMonoSubscriberArr, 0, cacheMonoSubscriberArr2, 0, length);
                cacheMonoSubscriberArr2[length] = cacheMonoSubscriber;
            } while (!androidx.concurrent.futures.a.a(g, this, cacheMonoSubscriberArr, cacheMonoSubscriberArr2));
            return true;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return Operators.o(this.e);
        }

        @Override // reactor.core.publisher.MonoCacheInvalidateIf.State
        @Nullable
        public T get() {
            throw new UnsupportedOperationException("coordinator State#get shouldn't be used");
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.c) {
                this.c = false;
                return;
            }
            if (androidx.concurrent.futures.a.a(MonoCacheInvalidateIf.f, this.a, this, MonoCacheInvalidateIf.e)) {
                for (CacheMonoSubscriber cacheMonoSubscriber : g.getAndSet(this, h)) {
                    cacheMonoSubscriber.onError(new NoSuchElementException("cacheInvalidateWhen expects a value, source completed empty"));
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.a.d != this || this.c) {
                Operators.onErrorDropped(th, currentContext());
                return;
            }
            if (androidx.concurrent.futures.a.a(MonoCacheInvalidateIf.f, this.a, this, MonoCacheInvalidateIf.e)) {
                for (CacheMonoSubscriber cacheMonoSubscriber : g.getAndSet(this, h)) {
                    cacheMonoSubscriber.onError(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.a.d != this || this.c) {
                Operators.onNextDropped(t, currentContext());
                return;
            }
            this.c = true;
            if (androidx.concurrent.futures.a.a(MonoCacheInvalidateIf.f, this.a, this, new ValueState(t))) {
                for (CacheMonoSubscriber cacheMonoSubscriber : g.getAndSet(this, h)) {
                    cacheMonoSubscriber.complete(t);
                }
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (androidx.concurrent.futures.a.a(f, this, (Object) null, subscription)) {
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

        public void u() {
            Subscription andSet = f.getAndSet(this, null);
            if (andSet != null && andSet != Operators.cancelledSubscription()) {
                andSet.cancel();
            }
            this.b.subscribe((CoreSubscriber<? super Object>) this);
        }
    }

    public interface State<T> {
        @Nullable
        T get();
    }

    public static final class ValueState<T> implements State<T> {

        @Nullable
        public T a;

        public ValueState(T t) {
            this.a = t;
        }

        @Override // reactor.core.publisher.MonoCacheInvalidateIf.State
        @Nullable
        public T get() {
            return this.a;
        }
    }

    public MonoCacheInvalidateIf(Mono<T> mono, Predicate<? super T> predicate) {
        super(mono);
        Objects.requireNonNull(predicate, "invalidationPredicate");
        this.c = predicate;
        this.d = (State<T>) e;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        State<T> state;
        CoordinatorSubscriber<T> coordinatorSubscriber;
        boolean z;
        CacheMonoSubscriber<T> cacheMonoSubscriber = new CacheMonoSubscriber<>(coreSubscriber);
        while (true) {
            state = this.d;
            State<?> state2 = e;
            if (state == state2 || (state instanceof CoordinatorSubscriber)) {
                if (state == state2) {
                    coordinatorSubscriber = new CoordinatorSubscriber<>(this, this.source);
                    if (androidx.concurrent.futures.a.a(f, this, state2, coordinatorSubscriber)) {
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
                        coordinatorSubscriber.H(cacheMonoSubscriber);
                    } else {
                        cacheMonoSubscriber.c = coordinatorSubscriber;
                        coreSubscriber.onSubscribe(cacheMonoSubscriber);
                    }
                    if (z) {
                        coordinatorSubscriber.u();
                    }
                    return null;
                }
            } else {
                T t = state.get();
                try {
                    if (!this.c.test(t)) {
                        break;
                    }
                    if (androidx.concurrent.futures.a.a(f, this, state, state2)) {
                        Operators.onDiscard(t, coreSubscriber.currentContext());
                    } else {
                        continue;
                    }
                } catch (Throwable th) {
                    if (androidx.concurrent.futures.a.a(f, this, state, e)) {
                        Operators.onDiscard(t, coreSubscriber.currentContext());
                        Operators.error(coreSubscriber, th);
                        return null;
                    }
                }
            }
        }
        coreSubscriber.onSubscribe(cacheMonoSubscriber);
        cacheMonoSubscriber.complete(state.get());
        return null;
    }
}
