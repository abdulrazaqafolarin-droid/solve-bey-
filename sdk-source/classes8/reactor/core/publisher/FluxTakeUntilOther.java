package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxTakeUntilOther<T, U> extends InternalFluxOperator<T, T> {
    public final Publisher<U> h;

    public static final class TakeUntilMainSubscriber<T> implements InnerOperator<T, T> {
        public static final AtomicReferenceFieldUpdater<TakeUntilMainSubscriber, Subscription> d = AtomicReferenceFieldUpdater.newUpdater(TakeUntilMainSubscriber.class, Subscription.class, "b");
        public static final AtomicReferenceFieldUpdater<TakeUntilMainSubscriber, Subscription> e = AtomicReferenceFieldUpdater.newUpdater(TakeUntilMainSubscriber.class, Subscription.class, "c");
        public final CoreSubscriber<? super T> a;
        public volatile Subscription b;
        public volatile Subscription c;

        public TakeUntilMainSubscriber(CoreSubscriber<? super T> coreSubscriber) {
            this.a = Operators.serialize(coreSubscriber);
        }

        public void H(Subscription subscription) {
            if (androidx.concurrent.futures.a.a(e, this, (Object) null, subscription)) {
                return;
            }
            subscription.cancel();
            if (this.c != Operators.cancelledSubscription()) {
                Operators.reportSubscriptionSet();
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public void b() {
            if (this.b != Operators.cancelledSubscription()) {
                Subscription andSet = d.getAndSet(this, Operators.cancelledSubscription());
                if (andSet != null && andSet != Operators.cancelledSubscription()) {
                    andSet.cancel();
                }
                if (andSet == null) {
                    Operators.complete(this.a);
                } else {
                    this.a.onComplete();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Subscription andSet;
            if (this.b != Operators.cancelledSubscription() && (andSet = d.getAndSet(this, Operators.cancelledSubscription())) != null && andSet != Operators.cancelledSubscription()) {
                andSet.cancel();
            }
            u();
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of(Scannable.from(this.c));
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.b == null && androidx.concurrent.futures.a.a(d, this, (Object) null, Operators.cancelledSubscription())) {
                Operators.complete(this.a);
            } else {
                u();
                this.a.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.b == null && androidx.concurrent.futures.a.a(d, this, (Object) null, Operators.cancelledSubscription())) {
                Operators.error(this.a, th);
            } else {
                u();
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (androidx.concurrent.futures.a.a(d, this, (Object) null, subscription)) {
                this.a.onSubscribe(this);
                return;
            }
            subscription.cancel();
            if (this.b != Operators.cancelledSubscription()) {
                Operators.reportSubscriptionSet();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.b.request(j);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.b;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.b == Operators.cancelledSubscription());
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u() {
            Subscription andSet;
            if (this.c == Operators.cancelledSubscription() || (andSet = e.getAndSet(this, Operators.cancelledSubscription())) == null || andSet == Operators.cancelledSubscription()) {
                return;
            }
            andSet.cancel();
        }
    }

    public static final class TakeUntilOtherSubscriber<U> implements InnerConsumer<U> {
        public final TakeUntilMainSubscriber<?> a;
        public boolean b;

        public TakeUntilOtherSubscriber(TakeUntilMainSubscriber<?> takeUntilMainSubscriber) {
            this.a = takeUntilMainSubscriber;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.b) {
                return;
            }
            this.b = true;
            this.a.b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.b) {
                return;
            }
            this.b = true;
            this.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(U u) {
            if (this.b) {
                return;
            }
            this.b = true;
            this.a.u();
            this.a.b();
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            this.a.H(subscription);
            subscription.request(Long.MAX_VALUE);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.a.c == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.a.c;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public FluxTakeUntilOther(Flux<? extends T> flux, Publisher<U> publisher) {
        super(flux);
        Objects.requireNonNull(publisher, "other");
        this.h = publisher;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        TakeUntilMainSubscriber takeUntilMainSubscriber = new TakeUntilMainSubscriber(coreSubscriber);
        this.h.subscribe(new TakeUntilOtherSubscriber(takeUntilMainSubscriber));
        return takeUntilMainSubscriber;
    }
}
