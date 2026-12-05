package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.function.Function;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxRepeatWhen<T> extends InternalFluxOperator<T, T> {
    public final Function<? super Flux<Long>, ? extends Publisher<?>> h;

    public static final class RepeatWhenMainSubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T> {
        public static final AtomicIntegerFieldUpdater<RepeatWhenMainSubscriber> t = AtomicIntegerFieldUpdater.newUpdater(RepeatWhenMainSubscriber.class, "q");
        public final Operators.DeferredSubscription n;
        public final Sinks.Many<Long> o;
        public final CorePublisher<? extends T> p;
        public volatile int q;
        public Context r;
        public long s;

        public RepeatWhenMainSubscriber(CoreSubscriber<? super T> coreSubscriber, Sinks.Many<Long> many, CorePublisher<? extends T> corePublisher) {
            super(coreSubscriber);
            this.o = many;
            this.p = corePublisher;
            this.n = new Operators.DeferredSubscription();
            this.r = coreSubscriber.currentContext();
        }

        public void L(Object obj) {
            if (t.getAndIncrement(this) == 0) {
                while (!this.i) {
                    if (obj instanceof ContextView) {
                        this.r = this.r.putAll((ContextView) obj);
                    }
                    this.p.subscribe((CoreSubscriber<? super Object>) this);
                    if (t.decrementAndGet(this) == 0) {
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
            return this.r;
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) new Scannable[]{Scannable.from(this.o), this.n});
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            long j = this.s;
            if (j != 0) {
                this.s = 0L;
                s(j);
            }
            this.o.emitNext(Long.valueOf(j), Sinks.EmitFailureHandler.FAIL_FAST);
            this.n.request(1L);
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.n.cancel();
            this.a.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t2) {
            this.a.onNext((Object) t2);
            this.s++;
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxRepeatWhen(Flux<? extends T> flux, Function<? super Flux<Long>, ? extends Publisher<?>> function) {
        super(flux);
        Objects.requireNonNull(function, "whenSourceFactory");
        this.h = function;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        RepeatWhenOtherSubscriber repeatWhenOtherSubscriber = new RepeatWhenOtherSubscriber();
        CoreSubscriber coreSubscriberSerialize = Operators.serialize(coreSubscriber);
        RepeatWhenMainSubscriber<?> repeatWhenMainSubscriber = new RepeatWhenMainSubscriber<>(coreSubscriberSerialize, repeatWhenOtherSubscriber.h, this.source);
        repeatWhenOtherSubscriber.g = repeatWhenMainSubscriber;
        coreSubscriberSerialize.onSubscribe(repeatWhenMainSubscriber);
        try {
            Publisher<?> publisherApply = this.h.apply(repeatWhenOtherSubscriber);
            Objects.requireNonNull(publisherApply, "The whenSourceFactory returned a null Publisher");
            publisherApply.subscribe(repeatWhenOtherSubscriber);
            if (repeatWhenMainSubscriber.i) {
                return null;
            }
            return repeatWhenMainSubscriber;
        } catch (Throwable th) {
            coreSubscriber.onError(Operators.onOperatorError(th, coreSubscriber.currentContext()));
            return null;
        }
    }

    public static final class RepeatWhenOtherSubscriber extends Flux<Long> implements InnerConsumer<Object>, OptimizableOperator<Long, Long> {
        public RepeatWhenMainSubscriber<?> g;
        public final Sinks.Many<Long> h = Sinks.many().multicast().onBackpressureBuffer();

        @Override // reactor.core.publisher.OptimizableOperator
        /* JADX INFO: renamed from: O1, reason: merged with bridge method [inline-methods] */
        public Flux<Long> source() {
            return this.h.asFlux();
        }

        @Override // reactor.core.publisher.OptimizableOperator
        public OptimizableOperator<?, ? extends Long> b() {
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

        @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
        public void subscribe(CoreSubscriber<? super Long> coreSubscriber) {
            this.h.asFlux().subscribe(coreSubscriber);
        }

        @Override // reactor.core.publisher.OptimizableOperator
        public CoreSubscriber<? super Long> u(CoreSubscriber<? super Long> coreSubscriber) {
            return coreSubscriber;
        }
    }
}
