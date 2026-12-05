package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxTimeout<T, U, V> extends InternalFluxOperator<T, T> {
    public final Publisher<U> h;
    public final Function<? super T, ? extends Publisher<V>> i;
    public final Publisher<? extends T> j;
    public final String k;

    public interface IndexedCancellable {
        void cancel();

        long index();
    }

    public static final class TimeoutMainSubscriber<T, V> extends Operators.MultiSubscriptionSubscriber<T, T> {
        public static final AtomicReferenceFieldUpdater<TimeoutMainSubscriber, IndexedCancellable> u = AtomicReferenceFieldUpdater.newUpdater(TimeoutMainSubscriber.class, IndexedCancellable.class, "s");
        public static final AtomicLongFieldUpdater<TimeoutMainSubscriber> v = AtomicLongFieldUpdater.newUpdater(TimeoutMainSubscriber.class, "t");
        public final Publisher<?> n;
        public final Function<? super T, ? extends Publisher<V>> o;
        public final Publisher<? extends T> p;
        public final String q;
        public Subscription r;
        public volatile IndexedCancellable s;
        public volatile long t;

        public TimeoutMainSubscriber(CoreSubscriber<? super T> coreSubscriber, Publisher<?> publisher, Function<? super T, ? extends Publisher<V>> function, @Nullable Publisher<? extends T> publisher2, @Nullable String str) {
            super(Operators.serialize(coreSubscriber));
            this.o = function;
            this.p = publisher2;
            this.q = str;
            this.n = publisher;
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber
        public boolean K() {
            return true;
        }

        public void L() {
            IndexedCancellable andSet;
            IndexedCancellable indexedCancellable = this.s;
            CancelledIndexedCancellable cancelledIndexedCancellable = CancelledIndexedCancellable.INSTANCE;
            if (indexedCancellable == cancelledIndexedCancellable || (andSet = u.getAndSet(this, cancelledIndexedCancellable)) == null || andSet == cancelledIndexedCancellable) {
                return;
            }
            andSet.cancel();
        }

        public void M(long j, Throwable th) {
            if (this.t == j && v.compareAndSet(this, j, Long.MIN_VALUE)) {
                super.cancel();
                this.a.onError(th);
            }
        }

        public void N(long j) {
            if (this.t == j && v.compareAndSet(this, j, Long.MIN_VALUE)) {
                O();
            }
        }

        public void O() {
            if (this.p != null) {
                J(Operators.emptySubscription());
                this.p.subscribe(new TimeoutOtherSubscriber(this.a, this));
                return;
            }
            super.cancel();
            this.a.onError(new TimeoutException("Did not observe any item or terminal signal within " + this.q + " (and no fallback has been configured)"));
        }

        public boolean P(IndexedCancellable indexedCancellable) {
            IndexedCancellable indexedCancellable2;
            do {
                indexedCancellable2 = this.s;
                if (indexedCancellable2 == CancelledIndexedCancellable.INSTANCE) {
                    indexedCancellable.cancel();
                    return false;
                }
                if (indexedCancellable2 != null && indexedCancellable2.index() >= indexedCancellable.index()) {
                    indexedCancellable.cancel();
                    return false;
                }
            } while (!androidx.concurrent.futures.a.a(u, this, indexedCancellable2, indexedCancellable));
            if (indexedCancellable2 == null) {
                return true;
            }
            indexedCancellable2.cancel();
            return true;
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            this.t = Long.MIN_VALUE;
            L();
            super.cancel();
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            long j = this.t;
            if (j != Long.MIN_VALUE && v.compareAndSet(this, j, Long.MIN_VALUE)) {
                L();
                this.a.onComplete();
            }
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            long j = this.t;
            if (j == Long.MIN_VALUE) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else if (!v.compareAndSet(this, j, Long.MIN_VALUE)) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                L();
                this.a.onError(th);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.s.cancel();
            long j = this.t;
            if (j == Long.MIN_VALUE) {
                this.r.cancel();
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            long j2 = j + 1;
            if (!v.compareAndSet(this, j, j2)) {
                this.r.cancel();
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            this.a.onNext((Object) t);
            I();
            try {
                Publisher<V> publisherApply = this.o.apply(t);
                Objects.requireNonNull(publisherApply, "The itemTimeout returned a null Publisher");
                Publisher<V> publisher = publisherApply;
                TimeoutTimeoutSubscriber timeoutTimeoutSubscriber = new TimeoutTimeoutSubscriber(this, j2);
                if (P(timeoutTimeoutSubscriber)) {
                    publisher.subscribe(timeoutTimeoutSubscriber);
                }
            } catch (Throwable th) {
                CoreSubscriber<? super O> coreSubscriber = this.a;
                coreSubscriber.onError(Operators.onOperatorError(this, th, t, coreSubscriber.currentContext()));
            }
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.r, subscription)) {
                this.r = subscription;
                J(subscription);
                TimeoutTimeoutSubscriber timeoutTimeoutSubscriber = new TimeoutTimeoutSubscriber(this, 0L);
                this.s = timeoutTimeoutSubscriber;
                this.a.onSubscribe(this);
                this.n.subscribe(timeoutTimeoutSubscriber);
            }
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public static final class TimeoutOtherSubscriber<T> implements InnerConsumer<T> {
        public final CoreSubscriber<? super T> a;
        public final Operators.MultiSubscriptionSubscriber<T, T> b;

        public TimeoutOtherSubscriber(CoreSubscriber<? super T> coreSubscriber, Operators.MultiSubscriptionSubscriber<T, T> multiSubscriptionSubscriber) {
            this.a = coreSubscriber;
            this.b = multiSubscriptionSubscriber;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            this.b.J(subscription);
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public static final class TimeoutTimeoutSubscriber implements InnerConsumer<Object>, IndexedCancellable {
        public static final AtomicReferenceFieldUpdater<TimeoutTimeoutSubscriber, Subscription> d = AtomicReferenceFieldUpdater.newUpdater(TimeoutTimeoutSubscriber.class, Subscription.class, "c");
        public final TimeoutMainSubscriber<?, ?> a;
        public final long b;
        public volatile Subscription c;

        public TimeoutTimeoutSubscriber(TimeoutMainSubscriber<?, ?> timeoutMainSubscriber, long j) {
            this.a = timeoutMainSubscriber;
            this.b = j;
        }

        @Override // reactor.core.publisher.FluxTimeout.IndexedCancellable
        public void cancel() {
            Subscription andSet;
            if (this.c == Operators.cancelledSubscription() || (andSet = d.getAndSet(this, Operators.cancelledSubscription())) == null || andSet == Operators.cancelledSubscription()) {
                return;
            }
            andSet.cancel();
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // reactor.core.publisher.FluxTimeout.IndexedCancellable
        public long index() {
            return this.b;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.N(this.b);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.M(this.b, th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.c.cancel();
            this.a.N(this.b);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (androidx.concurrent.futures.a.a(d, this, (Object) null, subscription)) {
                subscription.request(Long.MAX_VALUE);
                return;
            }
            subscription.cancel();
            if (this.c != Operators.cancelledSubscription()) {
                Operators.reportSubscriptionSet();
            }
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public FluxTimeout(Flux<? extends T> flux, Publisher<U> publisher, Function<? super T, ? extends Publisher<V>> function, String str) {
        super(flux);
        Objects.requireNonNull(publisher, "firstTimeout");
        this.h = publisher;
        Objects.requireNonNull(function, "itemTimeout");
        this.i = function;
        this.j = null;
        Objects.requireNonNull(str, "timeoutDescription is needed when no fallback");
        this.k = O1(flux, str);
    }

    @Nullable
    public static String O1(Publisher<?> publisher, @Nullable String str) {
        if (str == null) {
            return null;
        }
        Scannable scannableFrom = Scannable.from(publisher);
        if (!scannableFrom.isScanAvailable()) {
            return str;
        }
        return str + " in '" + scannableFrom.name() + "'";
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new TimeoutMainSubscriber(coreSubscriber, this.h, this.i, this.j, this.k);
    }

    public FluxTimeout(Flux<? extends T> flux, Publisher<U> publisher, Function<? super T, ? extends Publisher<V>> function, Publisher<? extends T> publisher2) {
        super(flux);
        Objects.requireNonNull(publisher, "firstTimeout");
        this.h = publisher;
        Objects.requireNonNull(function, "itemTimeout");
        this.i = function;
        Objects.requireNonNull(publisher2, "other");
        this.j = publisher2;
        this.k = null;
    }

    public enum CancelledIndexedCancellable implements IndexedCancellable {
        INSTANCE;

        @Override // reactor.core.publisher.FluxTimeout.IndexedCancellable
        public long index() {
            return Long.MAX_VALUE;
        }

        @Override // reactor.core.publisher.FluxTimeout.IndexedCancellable
        public void cancel() {
        }
    }
}
