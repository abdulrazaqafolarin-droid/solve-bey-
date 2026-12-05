package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;
import reactor.util.context.ContextView;
import reactor.util.retry.Retry;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxRetryWhen<T> extends InternalFluxOperator<T, T> {
    public final Retry h;

    public static final class RetryWhenMainSubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T> implements Retry.RetrySignal {
        public static final AtomicIntegerFieldUpdater<RetryWhenMainSubscriber> x = AtomicIntegerFieldUpdater.newUpdater(RetryWhenMainSubscriber.class, "v");
        public final Operators.DeferredSubscription n;
        public final Sinks.Many<Retry.RetrySignal> o;
        public final CorePublisher<? extends T> p;
        public long q;
        public long r;

        @Nullable
        public Throwable s;
        public final ContextView t;
        public Context u;
        public volatile int v;
        public long w;

        public RetryWhenMainSubscriber(CoreSubscriber<? super T> coreSubscriber, Sinks.Many<Retry.RetrySignal> many, CorePublisher<? extends T> corePublisher, ContextView contextView) {
            super(coreSubscriber);
            this.q = 0L;
            this.r = 0L;
            this.s = null;
            this.o = many;
            this.p = corePublisher;
            this.n = new Operators.DeferredSubscription();
            this.u = coreSubscriber.currentContext();
            this.t = contextView;
        }

        public void L(Object obj) {
            if (x.getAndIncrement(this) == 0) {
                while (!this.i) {
                    if (obj instanceof ContextView) {
                        this.u = this.u.putAll((ContextView) obj);
                    }
                    this.p.subscribe((CoreSubscriber<? super Object>) this);
                    if (x.decrementAndGet(this) == 0) {
                        return;
                    }
                }
            }
        }

        public void M(Subscription subscription) {
            this.n.set(subscription);
        }

        public void N() {
            super.cancel();
            this.a.onComplete();
        }

        public void O(Throwable th) {
            super.cancel();
            this.a.onError(th);
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            if (this.i) {
                return;
            }
            this.n.cancel();
            super.cancel();
        }

        @Override // reactor.core.publisher.InnerOperator, reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.u;
        }

        @Override // reactor.util.retry.Retry.RetrySignal
        public Throwable failure() {
            return this.s;
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) new Scannable[]{Scannable.from(this.o), this.n});
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            this.s = null;
            this.n.cancel();
            this.a.onComplete();
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.q++;
            this.r++;
            this.s = th;
            long j = this.w;
            if (j != 0) {
                this.w = 0L;
                s(j);
            }
            this.o.emitNext(this, Sinks.EmitFailureHandler.FAIL_FAST);
            this.n.request(1L);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.r = 0L;
            this.a.onNext((Object) t);
            this.w++;
        }

        @Override // reactor.util.retry.Retry.RetrySignal
        public ContextView retryContextView() {
            return this.t;
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // reactor.util.retry.Retry.RetrySignal
        public long totalRetries() {
            return this.q - 1;
        }

        @Override // reactor.util.retry.Retry.RetrySignal
        public long totalRetriesInARow() {
            return this.r - 1;
        }
    }

    public FluxRetryWhen(Flux<? extends T> flux, Retry retry) {
        super(flux);
        Objects.requireNonNull(retry, "whenSourceFactory");
        this.h = retry;
    }

    public static <T> void O1(CoreSubscriber<? super T> coreSubscriber, Retry retry, CorePublisher<? extends T> corePublisher) {
        RetryWhenOtherSubscriber retryWhenOtherSubscriber = new RetryWhenOtherSubscriber();
        CoreSubscriber coreSubscriberSerialize = Operators.serialize(coreSubscriber);
        RetryWhenMainSubscriber<?> retryWhenMainSubscriber = new RetryWhenMainSubscriber<>(coreSubscriberSerialize, retryWhenOtherSubscriber.h, corePublisher, retry.retryContext());
        retryWhenOtherSubscriber.g = retryWhenMainSubscriber;
        coreSubscriberSerialize.onSubscribe(retryWhenMainSubscriber);
        try {
            Publisher<?> publisherGenerateCompanion = retry.generateCompanion(retryWhenOtherSubscriber);
            Objects.requireNonNull(publisherGenerateCompanion, "The whenSourceFactory returned a null Publisher");
            publisherGenerateCompanion.subscribe(retryWhenOtherSubscriber);
            if (retryWhenMainSubscriber.i) {
                return;
            }
            corePublisher.subscribe((CoreSubscriber<? super Object>) retryWhenMainSubscriber);
        } catch (Throwable th) {
            coreSubscriber.onError(Operators.onOperatorError(th, coreSubscriber.currentContext()));
        }
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        O1(coreSubscriber, this.h, this.source);
        return null;
    }

    public static final class RetryWhenOtherSubscriber extends Flux<Retry.RetrySignal> implements InnerConsumer<Object>, OptimizableOperator<Retry.RetrySignal, Retry.RetrySignal> {
        public RetryWhenMainSubscriber<?> g;
        public final Sinks.Many<Retry.RetrySignal> h = Sinks.many().multicast().onBackpressureBuffer();

        @Override // reactor.core.publisher.OptimizableOperator
        public OptimizableOperator<?, ? extends Retry.RetrySignal> b() {
            return null;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.g.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.g.N();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.g.O(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.g.L(obj);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            this.g.M(subscription);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.g.n;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.g;
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        @Override // reactor.core.publisher.OptimizableOperator
        public CorePublisher<? extends Retry.RetrySignal> source() {
            return this.h.asFlux();
        }

        @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
        public void subscribe(CoreSubscriber<? super Retry.RetrySignal> coreSubscriber) {
            this.h.asFlux().subscribe(coreSubscriber);
        }

        @Override // reactor.core.publisher.OptimizableOperator
        public CoreSubscriber<? super Retry.RetrySignal> u(CoreSubscriber<? super Retry.RetrySignal> coreSubscriber) {
            return coreSubscriber;
        }
    }
}
