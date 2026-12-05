package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.function.BooleanSupplier;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxRepeatPredicate<T> extends InternalFluxOperator<T, T> {
    public final BooleanSupplier h;

    public static final class RepeatPredicateSubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T> {
        public static final AtomicIntegerFieldUpdater<RepeatPredicateSubscriber> r = AtomicIntegerFieldUpdater.newUpdater(RepeatPredicateSubscriber.class, "p");
        public final CorePublisher<? extends T> n;
        public final BooleanSupplier o;
        public volatile int p;
        public long q;

        public RepeatPredicateSubscriber(CorePublisher<? extends T> corePublisher, CoreSubscriber<? super T> coreSubscriber, BooleanSupplier booleanSupplier) {
            super(coreSubscriber);
            this.n = corePublisher;
            this.o = booleanSupplier;
        }

        public void L() {
            if (r.getAndIncrement(this) == 0) {
                while (!isCancelled()) {
                    long j = this.q;
                    if (j != 0) {
                        this.q = 0L;
                        s(j);
                    }
                    this.n.subscribe((CoreSubscriber<? super Object>) this);
                    if (r.decrementAndGet(this) == 0) {
                        return;
                    }
                }
            }
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            try {
                if (this.o.getAsBoolean()) {
                    L();
                } else {
                    this.a.onComplete();
                }
            } catch (Throwable th) {
                CoreSubscriber<? super O> coreSubscriber = this.a;
                coreSubscriber.onError(Operators.onOperatorError(th, coreSubscriber.currentContext()));
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.q++;
            this.a.onNext((Object) t);
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxRepeatPredicate(Flux<? extends T> flux, BooleanSupplier booleanSupplier) {
        super(flux);
        Objects.requireNonNull(booleanSupplier, "predicate");
        this.h = booleanSupplier;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        RepeatPredicateSubscriber repeatPredicateSubscriber = new RepeatPredicateSubscriber(this.source, coreSubscriber, this.h);
        coreSubscriber.onSubscribe(repeatPredicateSubscriber);
        if (repeatPredicateSubscriber.isCancelled()) {
            return null;
        }
        repeatPredicateSubscriber.L();
        return null;
    }
}
