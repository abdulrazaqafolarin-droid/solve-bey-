package reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxRepeat<T> extends InternalFluxOperator<T, T> {
    public final long h;

    public static final class RepeatSubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T> {
        public static final AtomicIntegerFieldUpdater<RepeatSubscriber> r = AtomicIntegerFieldUpdater.newUpdater(RepeatSubscriber.class, "p");
        public final CorePublisher<? extends T> n;
        public long o;
        public volatile int p;
        public long q;

        public RepeatSubscriber(CorePublisher<? extends T> corePublisher, CoreSubscriber<? super T> coreSubscriber, long j) {
            super(coreSubscriber);
            this.n = corePublisher;
            this.o = j;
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
            long j = this.o;
            if (j != Long.MAX_VALUE) {
                if (j == 0) {
                    this.a.onComplete();
                    return;
                }
                this.o = j - 1;
            }
            L();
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

    public FluxRepeat(Flux<? extends T> flux, long j) {
        super(flux);
        if (j <= 0) {
            throw new IllegalArgumentException("times > 0 required");
        }
        this.h = j;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        RepeatSubscriber repeatSubscriber = new RepeatSubscriber(this.source, coreSubscriber, this.h + 1);
        coreSubscriber.onSubscribe(repeatSubscriber);
        if (repeatSubscriber.isCancelled()) {
            return null;
        }
        repeatSubscriber.onComplete();
        return null;
    }
}
