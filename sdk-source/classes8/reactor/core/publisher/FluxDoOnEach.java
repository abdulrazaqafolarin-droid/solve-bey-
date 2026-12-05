package reactor.core.publisher;

import java.util.Objects;
import java.util.function.Consumer;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxDoOnEach<T> extends InternalFluxOperator<T, T> {
    public final Consumer<? super Signal<T>> h;

    public static final class DoOnEachConditionalSubscriber<T> extends DoOnEachSubscriber<T> implements Fuseable.ConditionalSubscriber<T> {
        public DoOnEachConditionalSubscriber(Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber, Consumer<? super Signal<T>> consumer, boolean z) {
            super(conditionalSubscriber, consumer, z);
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            boolean zTryOnNext = ((Fuseable.ConditionalSubscriber) this.a).tryOnNext(t);
            if (zTryOnNext) {
                this.d = t;
                this.c.accept(this);
            }
            return zTryOnNext;
        }
    }

    public static final class DoOnEachFuseableConditionalSubscriber<T> extends DoOnEachFuseableSubscriber<T> implements Fuseable.ConditionalSubscriber<T> {
        public DoOnEachFuseableConditionalSubscriber(Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber, Consumer<? super Signal<T>> consumer, boolean z) {
            super(conditionalSubscriber, consumer, z);
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            boolean zTryOnNext = ((Fuseable.ConditionalSubscriber) this.a).tryOnNext(t);
            if (zTryOnNext) {
                this.d = t;
                this.c.accept(this);
            }
            return zTryOnNext;
        }
    }

    public static class DoOnEachFuseableSubscriber<T> extends DoOnEachSubscriber<T> implements Fuseable, Fuseable.QueueSubscription<T> {
        public int h;

        public DoOnEachFuseableSubscriber(CoreSubscriber<? super T> coreSubscriber, Consumer<? super Signal<T>> consumer, boolean z) {
            super(coreSubscriber, consumer, z);
        }

        @Override // java.util.Collection
        public void clear() {
            this.f.clear();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            Fuseable.QueueSubscription<T> queueSubscription = this.f;
            return queueSubscription == null || queueSubscription.isEmpty();
        }

        @Override // reactor.core.publisher.FluxDoOnEach.DoOnEachSubscriber, org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.h == 2) {
                this.a.onNext(null);
            } else {
                super.onNext(t);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            Fuseable.QueueSubscription<T> queueSubscription = this.f;
            if (queueSubscription == null) {
                return null;
            }
            T tPoll = queueSubscription.poll();
            if (tPoll == null && this.h == 1) {
                this.g = (short) 3;
                this.c.accept(Signal.complete(this.b));
            } else if (tPoll != null) {
                this.d = tPoll;
                this.c.accept(this);
            }
            return tPoll;
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            int iRequestFusion;
            Fuseable.QueueSubscription<T> queueSubscription = this.f;
            if (queueSubscription != null && (i & 4) == 0 && ((iRequestFusion = queueSubscription.requestFusion(i)) == 1 || iRequestFusion == 2)) {
                this.h = iRequestFusion;
                return iRequestFusion;
            }
            this.h = 0;
            return 0;
        }

        @Override // java.util.Collection
        public int size() {
            Fuseable.QueueSubscription<T> queueSubscription = this.f;
            if (queueSubscription == null) {
                return 0;
            }
            return queueSubscription.size();
        }
    }

    public static class DoOnEachSubscriber<T> implements InnerOperator<T, T>, Signal<T> {
        public final CoreSubscriber<? super T> a;
        public final Context b;
        public final Consumer<? super Signal<T>> c;
        public T d;
        public Subscription e;

        @Nullable
        public Fuseable.QueueSubscription<T> f;
        public short g;

        public DoOnEachSubscriber(CoreSubscriber<? super T> coreSubscriber, Consumer<? super Signal<T>> consumer, boolean z) {
            this.a = coreSubscriber;
            this.b = coreSubscriber.currentContext();
            this.c = consumer;
            this.g = z ? (short) 1 : (short) 0;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.e.cancel();
        }

        @Override // reactor.core.publisher.InnerOperator, reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.b;
        }

        @Override // reactor.core.publisher.Signal, java.util.function.Supplier
        @Nullable
        public T get() {
            return this.d;
        }

        @Override // reactor.core.publisher.Signal
        public ContextView getContextView() {
            return this.b;
        }

        @Override // reactor.core.publisher.Signal
        @Nullable
        public Subscription getSubscription() {
            return null;
        }

        @Override // reactor.core.publisher.Signal
        @Nullable
        public Throwable getThrowable() {
            return null;
        }

        @Override // reactor.core.publisher.Signal
        public SignalType getType() {
            return SignalType.ON_NEXT;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            short s = this.g;
            if (s == 3) {
                return;
            }
            this.g = (short) 3;
            if (s < 2) {
                try {
                    this.c.accept(Signal.complete(this.b));
                } catch (Throwable th) {
                    this.g = s;
                    onError(Operators.onOperatorError(this.e, th, this.b));
                    return;
                }
            }
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            short s = this.g;
            if (s == 3) {
                Operators.onErrorDropped(th, this.b);
                return;
            }
            boolean z = s < 2;
            this.g = (short) 3;
            if (z) {
                try {
                    this.c.accept(Signal.error(th, this.b));
                } catch (Throwable th2) {
                    th = Operators.onOperatorError(null, th2, th, this.b);
                }
            }
            try {
                this.a.onError(th);
            } catch (UnsupportedOperationException e) {
                if (!Exceptions.isErrorCallbackNotImplemented(e) && e.getCause() != th) {
                    throw e;
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.g == 3) {
                Operators.onNextDropped(t, this.b);
                return;
            }
            try {
                this.d = t;
                this.c.accept(this);
                if (this.g == 1) {
                    this.g = (short) 2;
                    try {
                        this.c.accept(Signal.complete(this.b));
                    } catch (Throwable th) {
                        this.g = (short) 1;
                        onError(Operators.onOperatorError(this.e, th, this.b));
                        return;
                    }
                }
                this.a.onNext(t);
            } catch (Throwable th2) {
                onError(Operators.onOperatorError(this.e, th2, t, this.b));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.e, subscription)) {
                this.e = subscription;
                this.f = Operators.as(subscription);
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.e.request(j);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.g == 3);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public String toString() {
            return "doOnEach_onNext(" + this.d + ")";
        }
    }

    public FluxDoOnEach(Flux<? extends T> flux, Consumer<? super Signal<T>> consumer) {
        super(flux);
        Objects.requireNonNull(consumer, "onSignal");
        this.h = consumer;
    }

    public static <T> DoOnEachSubscriber<T> O1(CoreSubscriber<? super T> coreSubscriber, Consumer<? super Signal<T>> consumer, boolean z, boolean z2) {
        if (z) {
            return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new DoOnEachFuseableConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, consumer, z2) : new DoOnEachFuseableSubscriber(coreSubscriber, consumer, z2);
        }
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new DoOnEachConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, consumer, z2) : new DoOnEachSubscriber<>(coreSubscriber, consumer, z2);
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return O1(coreSubscriber, this.h, false, false);
    }
}
