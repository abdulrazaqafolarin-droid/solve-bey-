package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoDelayUntil<T> extends Mono<T> implements Scannable, OptimizableOperator<T, T> {
    public final Mono<T> b;
    public Function<? super T, ? extends Publisher<?>>[] c;

    @Nullable
    public final OptimizableOperator<?, T> d;

    public static final class DelayUntilCoordinator<T> implements InnerOperator<T, T> {
        public static final AtomicReferenceFieldUpdater<DelayUntilCoordinator, Throwable> j = AtomicReferenceFieldUpdater.newUpdater(DelayUntilCoordinator.class, Throwable.class, "h");
        public static final AtomicIntegerFieldUpdater<DelayUntilCoordinator> k = AtomicIntegerFieldUpdater.newUpdater(DelayUntilCoordinator.class, "i");
        public final Function<? super T, ? extends Publisher<?>>[] a;
        public final CoreSubscriber<? super T> b;
        public int c;
        public T d;
        public boolean e;
        public Subscription f;
        public DelayUntilTrigger<?> g;
        public volatile Throwable h;
        public volatile int i;

        public DelayUntilCoordinator(CoreSubscriber<? super T> coreSubscriber, Function<? super T, ? extends Publisher<?>>[] functionArr) {
            this.b = coreSubscriber;
            this.a = functionArr;
        }

        public int H() {
            int i;
            do {
                i = this.i;
                if (MonoDelayUntil.B1(i)) {
                    return Queues.CAPACITY_UNSURE;
                }
            } while (!k.compareAndSet(this, i, Queues.CAPACITY_UNSURE));
            return i;
        }

        public void I() {
            try {
                Publisher<?> publisherApply = this.a[this.c].apply(this.d);
                Objects.requireNonNull(publisherApply, "mapper returned null value");
                DelayUntilTrigger<?> delayUntilTrigger = this.g;
                if (delayUntilTrigger == null) {
                    delayUntilTrigger = new DelayUntilTrigger<>(this);
                    this.g = delayUntilTrigger;
                }
                publisherApply.subscribe(delayUntilTrigger);
            } catch (Throwable th) {
                onError(th);
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.b;
        }

        public int b() {
            int i;
            int i2;
            do {
                i = this.i;
                boolean zB1 = MonoDelayUntil.B1(i);
                i2 = Queues.CAPACITY_UNSURE;
                if (zB1) {
                    return Queues.CAPACITY_UNSURE;
                }
                if (MonoDelayUntil.y1(i)) {
                    return i;
                }
                if (!MonoDelayUntil.A1(i)) {
                    i2 = i | 4;
                }
            } while (!k.compareAndSet(this, i, i2));
            return i;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            int iH = H();
            if (MonoDelayUntil.B1(iH)) {
                return;
            }
            Throwable thTerminate = Exceptions.terminate(j, this);
            if (thTerminate != null) {
                Operators.onErrorDropped(thTerminate, this.b.currentContext());
            }
            if (MonoDelayUntil.z1(iH)) {
                this.f.cancel();
            }
            if (MonoDelayUntil.x1(iH)) {
                Operators.onDiscard(this.d, this.b.currentContext());
                this.g.b();
            }
        }

        public void complete() {
            int i;
            do {
                i = this.i;
                if (MonoDelayUntil.B1(i)) {
                    return;
                }
                if (MonoDelayUntil.y1(i) && k.compareAndSet(this, i, Queues.CAPACITY_UNSURE)) {
                    CoreSubscriber<? super T> coreSubscriber = this.b;
                    coreSubscriber.onNext(this.d);
                    coreSubscriber.onComplete();
                    return;
                }
            } while (!k.compareAndSet(this, i, i | 8));
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            DelayUntilTrigger<?> delayUntilTrigger = this.g;
            return delayUntilTrigger == null ? Stream.empty() : Stream.of(delayUntilTrigger);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (!this.e && this.d == null) {
                this.e = true;
                this.b.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e) {
                Operators.onErrorDropped(th, this.b.currentContext());
                return;
            }
            this.e = true;
            if (this.d == null) {
                this.b.onError(th);
                return;
            }
            AtomicReferenceFieldUpdater<DelayUntilCoordinator, Throwable> atomicReferenceFieldUpdater = j;
            if (!Exceptions.addThrowable(atomicReferenceFieldUpdater, this, th)) {
                Operators.onErrorDropped(th, this.b.currentContext());
                return;
            }
            int iH = H();
            if (MonoDelayUntil.B1(iH)) {
                return;
            }
            if (MonoDelayUntil.x1(iH)) {
                Operators.onDiscard(this.d, this.b.currentContext());
                this.g.b();
            }
            this.b.onError(Exceptions.terminate(atomicReferenceFieldUpdater, this));
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.e) {
                Operators.onDiscard(t, this.b.currentContext());
            } else {
                this.d = t;
                I();
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.f, subscription)) {
                this.f = subscription;
                if (MonoDelayUntil.B1(u())) {
                    subscription.cancel();
                } else {
                    subscription.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            if (Operators.validate(j2)) {
                int iB = b();
                if (MonoDelayUntil.B1(iB) || MonoDelayUntil.y1(iB) || !MonoDelayUntil.A1(iB)) {
                    return;
                }
                this.e = true;
                CoreSubscriber<? super T> coreSubscriber = this.b;
                coreSubscriber.onNext(this.d);
                coreSubscriber.onComplete();
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            boolean z = false;
            if (attr == Scannable.Attr.CANCELLED) {
                if (MonoDelayUntil.B1(this.i) && !this.e) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            if (attr != Scannable.Attr.TERMINATED) {
                if (attr == Scannable.Attr.PREFETCH) {
                    return Integer.MAX_VALUE;
                }
                return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
            }
            if (MonoDelayUntil.B1(this.i) && this.e) {
                z = true;
            }
            return Boolean.valueOf(z);
        }

        public int u() {
            int i;
            do {
                i = this.i;
                if (MonoDelayUntil.B1(i)) {
                    return Queues.CAPACITY_UNSURE;
                }
            } while (!k.compareAndSet(this, i, i | 1));
            return i;
        }
    }

    public static final class DelayUntilTrigger<T> implements InnerConsumer<T> {
        public final DelayUntilCoordinator<?> a;
        public Subscription b;
        public boolean c;
        public Throwable d;

        public DelayUntilTrigger(DelayUntilCoordinator<?> delayUntilCoordinator) {
            this.a = delayUntilCoordinator;
        }

        public int H() {
            int i;
            DelayUntilCoordinator<?> delayUntilCoordinator = this.a;
            do {
                i = delayUntilCoordinator.i;
                if (MonoDelayUntil.B1(i)) {
                    return Queues.CAPACITY_UNSURE;
                }
                if (!MonoDelayUntil.x1(i)) {
                    return i;
                }
            } while (!DelayUntilCoordinator.k.compareAndSet(delayUntilCoordinator, i, i & (-3)));
            return i;
        }

        public void b() {
            this.b.cancel();
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            DelayUntilCoordinator<?> delayUntilCoordinator = this.a;
            int i = delayUntilCoordinator.c + 1;
            delayUntilCoordinator.c = i;
            if (i == delayUntilCoordinator.a.length) {
                delayUntilCoordinator.complete();
            } else {
                if (MonoDelayUntil.B1(H())) {
                    return;
                }
                this.c = false;
                this.b = null;
                delayUntilCoordinator.I();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.c) {
                Operators.onErrorDropped(th, this.a.currentContext());
                return;
            }
            DelayUntilCoordinator<?> delayUntilCoordinator = this.a;
            this.c = true;
            delayUntilCoordinator.e = true;
            AtomicReferenceFieldUpdater<DelayUntilCoordinator, Throwable> atomicReferenceFieldUpdater = DelayUntilCoordinator.j;
            if (!Exceptions.addThrowable(atomicReferenceFieldUpdater, delayUntilCoordinator, th)) {
                Operators.onErrorDropped(th, delayUntilCoordinator.currentContext());
            } else {
                if (MonoDelayUntil.B1(delayUntilCoordinator.H())) {
                    return;
                }
                Operators.onDiscard(delayUntilCoordinator.d, delayUntilCoordinator.currentContext());
                delayUntilCoordinator.f.cancel();
                delayUntilCoordinator.b.onError(Exceptions.terminate(atomicReferenceFieldUpdater, delayUntilCoordinator));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            Operators.onDiscard(t, this.a.currentContext());
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.b, subscription)) {
                this.b = subscription;
                if (!MonoDelayUntil.B1(u())) {
                    subscription.request(Long.MAX_VALUE);
                    return;
                }
                subscription.cancel();
                DelayUntilCoordinator<?> delayUntilCoordinator = this.a;
                Operators.onDiscard(delayUntilCoordinator.d, delayUntilCoordinator.currentContext());
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(MonoDelayUntil.B1(this.a.i) && !this.c);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.b;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.d;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        public int u() {
            int i;
            DelayUntilCoordinator<?> delayUntilCoordinator = this.a;
            do {
                i = delayUntilCoordinator.i;
                if (MonoDelayUntil.B1(i)) {
                    return Queues.CAPACITY_UNSURE;
                }
                if (MonoDelayUntil.x1(i)) {
                    return i;
                }
            } while (!DelayUntilCoordinator.k.compareAndSet(delayUntilCoordinator, i, i | 2));
            return i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MonoDelayUntil(Mono<T> mono, Function<? super T, ? extends Publisher<?>> function) {
        Objects.requireNonNull(mono, "monoSource");
        this.b = mono;
        Objects.requireNonNull(function, "triggerGenerator");
        this.c = new Function[]{function};
        this.d = mono instanceof OptimizableOperator ? (OptimizableOperator) mono : null;
    }

    public static boolean A1(int i) {
        return (i & 8) == 8;
    }

    public static boolean B1(int i) {
        return i == Integer.MIN_VALUE;
    }

    public static boolean x1(int i) {
        return (i & 2) == 2;
    }

    public static boolean y1(int i) {
        return (i & 4) == 4;
    }

    public static boolean z1(int i) {
        return (i & 1) == 1;
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final OptimizableOperator<?, ? extends T> b() {
        return this.d;
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final CorePublisher<? extends T> source() {
        return this.b;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        try {
            this.b.subscribe((CoreSubscriber) u(coreSubscriber));
        } catch (Throwable th) {
            Operators.error(coreSubscriber, Operators.onOperatorError(th, coreSubscriber.currentContext()));
        }
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) throws Throwable {
        DelayUntilCoordinator delayUntilCoordinator = new DelayUntilCoordinator(coreSubscriber, this.c);
        coreSubscriber.onSubscribe(delayUntilCoordinator);
        return delayUntilCoordinator;
    }

    public MonoDelayUntil<T> w1(boolean z, Function<? super T, ? extends Publisher<?>> function) {
        Objects.requireNonNull(function, "triggerGenerator");
        Function<? super T, ? extends Publisher<?>>[] functionArr = this.c;
        Function[] functionArr2 = new Function[functionArr.length + 1];
        System.arraycopy(functionArr, 0, functionArr2, 0, functionArr.length);
        functionArr2[functionArr.length] = function;
        return new MonoDelayUntil<>(this.b, functionArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MonoDelayUntil(Mono<T> mono, Function<? super T, ? extends Publisher<?>>[] functionArr) {
        Objects.requireNonNull(mono, "monoSource");
        this.b = mono;
        this.c = functionArr;
        if (mono instanceof OptimizableOperator) {
            this.d = (OptimizableOperator) mono;
        } else {
            this.d = null;
        }
    }
}
