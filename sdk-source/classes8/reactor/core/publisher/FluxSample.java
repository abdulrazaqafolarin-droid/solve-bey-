package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxSample<T, U> extends InternalFluxOperator<T, T> {
    public final Publisher<U> h;

    public static final class SampleMainSubscriber<T> implements InnerOperator<T, T> {
        public static final AtomicReferenceFieldUpdater<SampleMainSubscriber, Object> g = AtomicReferenceFieldUpdater.newUpdater(SampleMainSubscriber.class, Object.class, "c");
        public static final AtomicReferenceFieldUpdater<SampleMainSubscriber, Subscription> h = AtomicReferenceFieldUpdater.newUpdater(SampleMainSubscriber.class, Subscription.class, "d");
        public static final AtomicReferenceFieldUpdater<SampleMainSubscriber, Subscription> i = AtomicReferenceFieldUpdater.newUpdater(SampleMainSubscriber.class, Subscription.class, "e");
        public static final AtomicLongFieldUpdater<SampleMainSubscriber> j = AtomicLongFieldUpdater.newUpdater(SampleMainSubscriber.class, "f");
        public final CoreSubscriber<? super T> a;
        public final Context b;
        public volatile T c;
        public volatile Subscription d;
        public volatile Subscription e;
        public volatile long f;

        public SampleMainSubscriber(CoreSubscriber<? super T> coreSubscriber) {
            this.a = coreSubscriber;
            this.b = coreSubscriber.currentContext();
        }

        public void H() {
            j.decrementAndGet(this);
        }

        @Nullable
        public T I() {
            return (T) g.getAndSet(this, null);
        }

        public void J(Subscription subscription) {
            if (androidx.concurrent.futures.a.a(i, this, (Object) null, subscription)) {
                subscription.request(Long.MAX_VALUE);
                return;
            }
            subscription.cancel();
            if (this.e != Operators.cancelledSubscription()) {
                Operators.reportSubscriptionSet();
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public void b() {
            Subscription andSet;
            if (this.d == Operators.cancelledSubscription() || (andSet = h.getAndSet(this, Operators.cancelledSubscription())) == null || andSet == Operators.cancelledSubscription()) {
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
            return Stream.of(Scannable.from(this.e));
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            u();
            if (this.c != null) {
                this.a.onNext(this.c);
            }
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            u();
            this.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            Object andSet = g.getAndSet(this, t);
            if (andSet != null) {
                Operators.onDiscard(andSet, this.b);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (androidx.concurrent.futures.a.a(h, this, (Object) null, subscription)) {
                subscription.request(Long.MAX_VALUE);
                return;
            }
            subscription.cancel();
            if (this.d != Operators.cancelledSubscription()) {
                Operators.reportSubscriptionSet();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            if (Operators.validate(j2)) {
                Operators.addCap(j, this, j2);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.f);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.d == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.c != null ? 1 : 0);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u() {
            Subscription andSet;
            if (this.e == Operators.cancelledSubscription() || (andSet = i.getAndSet(this, Operators.cancelledSubscription())) == null || andSet == Operators.cancelledSubscription()) {
                return;
            }
            andSet.cancel();
        }
    }

    public static final class SampleOther<T, U> implements InnerConsumer<U> {
        public final SampleMainSubscriber<T> a;

        public SampleOther(SampleMainSubscriber<T> sampleMainSubscriber) {
            this.a = sampleMainSubscriber;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            SampleMainSubscriber<T> sampleMainSubscriber = this.a;
            sampleMainSubscriber.b();
            sampleMainSubscriber.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            SampleMainSubscriber<T> sampleMainSubscriber = this.a;
            sampleMainSubscriber.b();
            sampleMainSubscriber.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(U u) {
            SampleMainSubscriber<T> sampleMainSubscriber = this.a;
            T tI = sampleMainSubscriber.I();
            if (tI != null) {
                if (sampleMainSubscriber.f == 0) {
                    sampleMainSubscriber.cancel();
                    sampleMainSubscriber.a.onError(Exceptions.failWithOverflow("Can't signal value due to lack of requests"));
                    Operators.onDiscard(tI, sampleMainSubscriber.b);
                } else {
                    sampleMainSubscriber.a.onNext(tI);
                    if (sampleMainSubscriber.f != Long.MAX_VALUE) {
                        sampleMainSubscriber.H();
                    }
                }
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            this.a.J(subscription);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.a.e;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.a.e == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public FluxSample(Flux<? extends T> flux, Publisher<U> publisher) {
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
        SampleMainSubscriber sampleMainSubscriber = new SampleMainSubscriber(Operators.serialize(coreSubscriber));
        coreSubscriber.onSubscribe(sampleMainSubscriber);
        this.h.subscribe(new SampleOther(sampleMainSubscriber));
        return sampleMainSubscriber;
    }
}
