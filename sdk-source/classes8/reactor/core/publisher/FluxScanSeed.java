package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxScanSeed<T, R> extends InternalFluxOperator<T, R> {
    public final BiFunction<R, ? super T, R> h;
    public final Supplier<R> i;

    public static final class ScanSeedCoordinator<T, R> extends Operators.MultiSubscriptionSubscriber<R, R> {
        public static final AtomicIntegerFieldUpdater<ScanSeedCoordinator> t = AtomicIntegerFieldUpdater.newUpdater(ScanSeedCoordinator.class, "q");
        public final Supplier<R> n;
        public final Flux<? extends T> o;
        public final BiFunction<R, ? super T, R> p;
        public volatile int q;
        public long r;
        public ScanSeedSubscriber<T, R> s;

        public ScanSeedCoordinator(CoreSubscriber<? super R> coreSubscriber, Flux<? extends T> flux, BiFunction<R, ? super T, R> biFunction, Supplier<R> supplier) {
            super(coreSubscriber);
            this.o = flux;
            this.p = biFunction;
            this.n = supplier;
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            if (t.getAndIncrement(this) == 0) {
                while (!isCancelled()) {
                    ScanSeedSubscriber<T, R> scanSeedSubscriber = this.s;
                    if (scanSeedSubscriber != null && this.c == scanSeedSubscriber) {
                        this.a.onComplete();
                        return;
                    }
                    long j = this.r;
                    if (j != 0) {
                        this.r = 0L;
                        s(j);
                    }
                    ScanSeedSubscriber<T, R> scanSeedSubscriber2 = this.s;
                    if (scanSeedSubscriber2 == null) {
                        try {
                            R r = this.n.get();
                            Objects.requireNonNull(r, "The initial value supplied is null");
                            onSubscribe(Operators.scalarSubscription(this, r));
                            this.s = new ScanSeedSubscriber<>(this, this.p, r);
                        } catch (Throwable th) {
                            onError(Operators.onOperatorError(th, this.a.currentContext()));
                            return;
                        }
                    } else {
                        this.o.subscribe((CoreSubscriber<? super Object>) scanSeedSubscriber2);
                    }
                    if (isCancelled() || t.decrementAndGet(this) == 0) {
                        return;
                    }
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public void onNext(R r) {
            this.r++;
            this.a.onNext((Object) r);
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public static final class ScanSeedSubscriber<T, R> implements InnerOperator<T, R> {
        public final CoreSubscriber<? super R> a;
        public final BiFunction<R, ? super T, R> b;
        public Subscription c;
        public R d;
        public boolean e;

        public ScanSeedSubscriber(CoreSubscriber<? super R> coreSubscriber, BiFunction<R, ? super T, R> biFunction, R r) {
            this.a = coreSubscriber;
            this.b = biFunction;
            this.d = r;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super R> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.d = null;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e) {
                Operators.onErrorDropped(th, this.a.currentContext());
                return;
            }
            this.e = true;
            this.d = null;
            this.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            try {
                R rApply = this.b.apply(this.d, t);
                Objects.requireNonNull(rApply, "The accumulator returned a null value");
                this.a.onNext(rApply);
                this.d = rApply;
            } catch (Throwable th) {
                onError(Operators.onOperatorError(this.c, th, t, this.a.currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.c, subscription)) {
                this.c = subscription;
                this.a.onSubscribe(this);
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
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.e);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxScanSeed(Flux<? extends T> flux, Supplier<R> supplier, BiFunction<R, ? super T, R> biFunction) {
        super(flux);
        Objects.requireNonNull(biFunction, "accumulator");
        this.h = biFunction;
        Objects.requireNonNull(supplier, "initialSupplier");
        this.i = supplier;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        ScanSeedCoordinator scanSeedCoordinator = new ScanSeedCoordinator(coreSubscriber, this.source, this.h, this.i);
        coreSubscriber.onSubscribe(scanSeedCoordinator);
        if (scanSeedCoordinator.isCancelled()) {
            return null;
        }
        scanSeedCoordinator.onComplete();
        return null;
    }
}
