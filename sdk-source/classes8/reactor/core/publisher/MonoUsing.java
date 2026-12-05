package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.function.Consumer;
import java.util.function.Function;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoUsing<T, S> extends Mono<T> implements Fuseable, SourceProducer<T> {
    public final Callable<S> b;
    public final Function<? super S, ? extends Mono<? extends T>> c;
    public final Consumer<? super S> d;
    public final boolean e;

    public static final class MonoUsingSubscriber<T, S> implements InnerOperator<T, T>, Fuseable.QueueSubscription<T> {
        public static final AtomicIntegerFieldUpdater<MonoUsingSubscriber> k = AtomicIntegerFieldUpdater.newUpdater(MonoUsingSubscriber.class, "h");
        public final CoreSubscriber<? super T> a;
        public final Consumer<? super S> b;
        public final S c;
        public final boolean d;
        public final boolean e;
        public Subscription f;

        @Nullable
        public Fuseable.QueueSubscription<T> g;
        public volatile int h;
        public int i;
        public boolean j;

        public MonoUsingSubscriber(CoreSubscriber<? super T> coreSubscriber, Consumer<? super S> consumer, S s, boolean z, boolean z2) {
            this.a = coreSubscriber;
            this.b = consumer;
            this.c = s;
            this.d = z;
            this.e = z2;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public void b() {
            try {
                this.b.accept(this.c);
            } catch (Throwable th) {
                Operators.onErrorDropped(th, this.a.currentContext());
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (k.compareAndSet(this, 0, 1)) {
                this.f.cancel();
                b();
            }
        }

        @Override // java.util.Collection
        public void clear() {
            Fuseable.QueueSubscription<T> queueSubscription = this.g;
            if (queueSubscription != null) {
                queueSubscription.clear();
            }
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            Fuseable.QueueSubscription<T> queueSubscription = this.g;
            return queueSubscription == null || queueSubscription.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (!this.j || this.i == 2) {
                if (this.d && k.compareAndSet(this, 0, 1)) {
                    try {
                        this.b.accept(this.c);
                    } catch (Throwable th) {
                        CoreSubscriber<? super T> coreSubscriber = this.a;
                        coreSubscriber.onError(Operators.onOperatorError(th, coreSubscriber.currentContext()));
                        return;
                    }
                }
                this.a.onComplete();
                if (this.d || !k.compareAndSet(this, 0, 1)) {
                    return;
                }
                try {
                    this.b.accept(this.c);
                } catch (Throwable th2) {
                    Operators.onErrorDropped(th2, this.a.currentContext());
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.j && this.i != 2) {
                Operators.onErrorDropped(th, this.a.currentContext());
                return;
            }
            if (this.d && k.compareAndSet(this, 0, 1)) {
                try {
                    this.b.accept(this.c);
                } catch (Throwable th2) {
                    th = Exceptions.addSuppressed(Operators.onOperatorError(th2, this.a.currentContext()), th);
                }
            }
            this.a.onError(th);
            if (this.d || !k.compareAndSet(this, 0, 1)) {
                return;
            }
            b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.i == 2) {
                this.a.onNext(null);
                return;
            }
            this.j = true;
            if (this.d && k.compareAndSet(this, 0, 1)) {
                try {
                    this.b.accept(this.c);
                } catch (Throwable th) {
                    Context contextCurrentContext = this.a.currentContext();
                    this.a.onError(Operators.onOperatorError(th, contextCurrentContext));
                    Operators.onDiscard(t, contextCurrentContext);
                    return;
                }
            }
            this.a.onNext(t);
            this.a.onComplete();
            if (this.d || !k.compareAndSet(this, 0, 1)) {
                return;
            }
            try {
                this.b.accept(this.c);
            } catch (Throwable th2) {
                Operators.onErrorDropped(th2, this.a.currentContext());
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.f, subscription)) {
                this.f = subscription;
                if (subscription instanceof Fuseable.QueueSubscription) {
                    this.g = (Fuseable.QueueSubscription) subscription;
                }
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            Fuseable.QueueSubscription<T> queueSubscription;
            if (this.i == 0 || (queueSubscription = this.g) == null) {
                return null;
            }
            T tPoll = queueSubscription.poll();
            if (tPoll != null) {
                this.j = true;
                if (this.d && k.compareAndSet(this, 0, 1)) {
                    try {
                        this.b.accept(this.c);
                    } catch (Throwable th) {
                        Operators.onDiscard(tPoll, this.a.currentContext());
                        throw th;
                    }
                }
            } else if (this.i == 1 && !this.d && k.compareAndSet(this, 0, 1)) {
                try {
                    this.b.accept(this.c);
                } catch (Throwable th2) {
                    if (!this.j) {
                        throw th2;
                    }
                    Operators.onErrorDropped(th2, this.a.currentContext());
                }
            }
            return tPoll;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.f.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            Fuseable.QueueSubscription<T> queueSubscription = this.g;
            if (queueSubscription == null) {
                this.i = 0;
                return 0;
            }
            int iRequestFusion = queueSubscription.requestFusion(i);
            this.i = iRequestFusion;
            return iRequestFusion;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.h == 1);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.f;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            Fuseable.QueueSubscription<T> queueSubscription = this.g;
            if (queueSubscription == null) {
                return 0;
            }
            return queueSubscription.size();
        }
    }

    public MonoUsing(Callable<S> callable, Function<? super S, ? extends Mono<? extends T>> function, Consumer<? super S> consumer, boolean z) {
        Objects.requireNonNull(callable, "resourceSupplier");
        this.b = callable;
        Objects.requireNonNull(function, "sourceFactory");
        this.c = function;
        Objects.requireNonNull(consumer, "resourceCleanup");
        this.d = consumer;
        this.e = z;
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        try {
            S sCall = this.b.call();
            try {
                Mono<? extends T> monoApply = this.c.apply(sCall);
                Objects.requireNonNull(monoApply, "The sourceFactory returned a null value");
                Mono<? extends T> mono = monoApply;
                if (mono instanceof Fuseable) {
                    mono.subscribe((CoreSubscriber<? super Object>) new MonoUsingSubscriber(coreSubscriber, this.d, sCall, this.e, true));
                } else {
                    mono.subscribe((CoreSubscriber<? super Object>) new MonoUsingSubscriber(coreSubscriber, this.d, sCall, this.e, false));
                }
            } catch (Throwable th) {
                th = th;
                try {
                    this.d.accept(sCall);
                } catch (Throwable th2) {
                    th = Exceptions.addSuppressed(th2, Operators.onOperatorError(th, coreSubscriber.currentContext()));
                }
                Operators.error(coreSubscriber, Operators.onOperatorError(th, coreSubscriber.currentContext()));
            }
        } catch (Throwable th3) {
            Operators.error(coreSubscriber, Operators.onOperatorError(th3, coreSubscriber.currentContext()));
        }
    }
}
