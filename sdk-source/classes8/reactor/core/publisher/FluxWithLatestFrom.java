package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.BiFunction;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxWithLatestFrom<T, U, R> extends InternalFluxOperator<T, R> {
    public final Publisher<? extends U> h;
    public final BiFunction<? super T, ? super U, ? extends R> i;

    public static final class WithLatestFromOtherSubscriber<U> implements InnerConsumer<U> {
        public final WithLatestFromSubscriber<?, U, ?> a;

        public WithLatestFromOtherSubscriber(WithLatestFromSubscriber<?, U, ?> withLatestFromSubscriber) {
            this.a = withLatestFromSubscriber;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.H();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.I(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(U u) {
            this.a.e = u;
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            this.a.J(subscription);
            subscription.request(Long.MAX_VALUE);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public static final class WithLatestFromSubscriber<T, U, R> implements InnerOperator<T, R> {
        public static final AtomicReferenceFieldUpdater<WithLatestFromSubscriber, Subscription> f = AtomicReferenceFieldUpdater.newUpdater(WithLatestFromSubscriber.class, Subscription.class, "c");
        public static final AtomicReferenceFieldUpdater<WithLatestFromSubscriber, Subscription> g = AtomicReferenceFieldUpdater.newUpdater(WithLatestFromSubscriber.class, Subscription.class, "d");
        public final CoreSubscriber<? super R> a;
        public final BiFunction<? super T, ? super U, ? extends R> b;
        public volatile Subscription c;
        public volatile Subscription d;
        public volatile U e;

        public WithLatestFromSubscriber(CoreSubscriber<? super R> coreSubscriber, BiFunction<? super T, ? super U, ? extends R> biFunction) {
            this.a = coreSubscriber;
            this.b = biFunction;
        }

        public void H() {
            if (this.e == null) {
                if (this.c == null && androidx.concurrent.futures.a.a(f, this, (Object) null, Operators.cancelledSubscription())) {
                    b();
                    Operators.complete(this.a);
                } else {
                    b();
                    this.a.onComplete();
                }
            }
        }

        public void I(Throwable th) {
            if (this.c == null && androidx.concurrent.futures.a.a(f, this, (Object) null, Operators.cancelledSubscription())) {
                b();
                Operators.error(this.a, th);
            } else {
                b();
                this.e = null;
                this.a.onError(th);
            }
        }

        public void J(Subscription subscription) {
            if (androidx.concurrent.futures.a.a(g, this, (Object) null, subscription)) {
                return;
            }
            subscription.cancel();
            if (this.d != Operators.cancelledSubscription()) {
                Operators.reportSubscriptionSet();
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super R> actual() {
            return this.a;
        }

        public void b() {
            Subscription andSet;
            if (this.c == Operators.cancelledSubscription() || (andSet = f.getAndSet(this, Operators.cancelledSubscription())) == null || andSet == Operators.cancelledSubscription()) {
                return;
            }
            andSet.cancel();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            b();
            u();
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of(Scannable.from(this.d));
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            u();
            this.e = null;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.c == null && androidx.concurrent.futures.a.a(f, this, (Object) null, Operators.cancelledSubscription())) {
                u();
                Operators.error(this.a, th);
            } else {
                u();
                this.e = null;
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            U u = this.e;
            if (u == null) {
                this.c.request(1L);
                return;
            }
            try {
                R rApply = this.b.apply(t, u);
                Objects.requireNonNull(rApply, "The combiner returned a null value");
                this.a.onNext(rApply);
            } catch (Throwable th) {
                onError(Operators.onOperatorError(this, th, t, this.a.currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (androidx.concurrent.futures.a.a(f, this, (Object) null, subscription)) {
                this.a.onSubscribe(this);
                return;
            }
            subscription.cancel();
            if (this.c != Operators.cancelledSubscription()) {
                Operators.reportSubscriptionSet();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.c.request(j);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.c == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u() {
            Subscription andSet;
            if (this.d == Operators.cancelledSubscription() || (andSet = g.getAndSet(this, Operators.cancelledSubscription())) == null || andSet == Operators.cancelledSubscription()) {
                return;
            }
            andSet.cancel();
        }
    }

    public FluxWithLatestFrom(Flux<? extends T> flux, Publisher<? extends U> publisher, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        super(flux);
        Objects.requireNonNull(publisher, "other");
        this.h = publisher;
        Objects.requireNonNull(biFunction, "combiner");
        this.i = biFunction;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        WithLatestFromSubscriber withLatestFromSubscriber = new WithLatestFromSubscriber(Operators.serialize(coreSubscriber), this.i);
        this.h.subscribe(new WithLatestFromOtherSubscriber(withLatestFromSubscriber));
        return withLatestFromSubscriber;
    }
}
