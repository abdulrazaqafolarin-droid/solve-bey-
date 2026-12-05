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
final class FluxSkipUntilOther<T, U> extends InternalFluxOperator<T, T> {
    public final Publisher<U> h;

    public static final class SkipUntilMainSubscriber<T> implements InnerOperator<T, T> {
        public static final AtomicReferenceFieldUpdater<SkipUntilMainSubscriber, Subscription> f = AtomicReferenceFieldUpdater.newUpdater(SkipUntilMainSubscriber.class, Subscription.class, "c");
        public static final AtomicReferenceFieldUpdater<SkipUntilMainSubscriber, Subscription> g = AtomicReferenceFieldUpdater.newUpdater(SkipUntilMainSubscriber.class, Subscription.class, "d");
        public final CoreSubscriber<? super T> a;
        public final Context b;
        public volatile Subscription c;
        public volatile Subscription d;
        public volatile boolean e;

        public SkipUntilMainSubscriber(CoreSubscriber<? super T> coreSubscriber) {
            this.a = Operators.serialize(coreSubscriber);
            this.b = coreSubscriber.currentContext();
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public void b(Subscription subscription) {
            if (androidx.concurrent.futures.a.a(g, this, (Object) null, subscription)) {
                return;
            }
            subscription.cancel();
            if (this.d != Operators.cancelledSubscription()) {
                Operators.reportSubscriptionSet();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Operators.terminate(f, this);
            Operators.terminate(g, this);
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of(Scannable.from(this.d));
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            Operators.terminate(g, this);
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (androidx.concurrent.futures.a.a(f, this, (Object) null, Operators.cancelledSubscription())) {
                Operators.error(this.a, th);
            } else if (this.c == Operators.cancelledSubscription()) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                cancel();
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.e) {
                this.a.onNext(t);
            } else {
                Operators.onDiscard(t, this.b);
                this.c.request(1L);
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
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.c == Operators.cancelledSubscription());
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public static final class SkipUntilOtherSubscriber<U> implements InnerConsumer<U> {
        public final SkipUntilMainSubscriber<?> a;

        public SkipUntilOtherSubscriber(SkipUntilMainSubscriber<?> skipUntilMainSubscriber) {
            this.a = skipUntilMainSubscriber;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            SkipUntilMainSubscriber<?> skipUntilMainSubscriber = this.a;
            if (skipUntilMainSubscriber.e) {
                return;
            }
            skipUntilMainSubscriber.e = true;
            skipUntilMainSubscriber.d = Operators.cancelledSubscription();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            SkipUntilMainSubscriber<?> skipUntilMainSubscriber = this.a;
            if (skipUntilMainSubscriber.e) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                skipUntilMainSubscriber.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(U u) {
            if (this.a.e) {
                return;
            }
            SkipUntilMainSubscriber<?> skipUntilMainSubscriber = this.a;
            skipUntilMainSubscriber.d.cancel();
            skipUntilMainSubscriber.e = true;
            skipUntilMainSubscriber.d = Operators.cancelledSubscription();
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            this.a.b(subscription);
            subscription.request(Long.MAX_VALUE);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.a.d == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.a.d;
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

    public FluxSkipUntilOther(Flux<? extends T> flux, Publisher<U> publisher) {
        super(flux);
        Objects.requireNonNull(publisher, "other");
        this.h = publisher;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        SkipUntilMainSubscriber skipUntilMainSubscriber = new SkipUntilMainSubscriber(coreSubscriber);
        this.h.subscribe(new SkipUntilOtherSubscriber(skipUntilMainSubscriber));
        return skipUntilMainSubscriber;
    }
}
