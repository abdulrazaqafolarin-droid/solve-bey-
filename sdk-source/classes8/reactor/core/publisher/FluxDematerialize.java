package reactor.core.publisher;

import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxDematerialize<T> extends InternalFluxOperator<Signal<T>, T> {

    public static final class DematerializeSubscriber<T> implements InnerOperator<Signal<T>, T> {
        public final CoreSubscriber<? super T> a;
        public final boolean b;
        public Subscription c;
        public boolean d;
        public volatile boolean e;

        public DematerializeSubscriber(CoreSubscriber<? super T> coreSubscriber, boolean z) {
            this.a = coreSubscriber;
            this.b = z;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onNext(Signal<T> signal) {
            if (this.d) {
                Operators.onNextDropped(signal, this.a.currentContext());
                return;
            }
            if (signal.isOnComplete()) {
                this.c.cancel();
                onComplete();
            } else if (signal.isOnError()) {
                this.c.cancel();
                onError(signal.getThrowable());
            } else if (signal.isOnNext()) {
                this.a.onNext(signal.get());
                if (this.b) {
                    onComplete();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.d) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.d = true;
                this.a.onError(th);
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
            if (Operators.validate(j)) {
                this.c.request(j);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.d);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.e);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return 0;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxDematerialize(Flux<Signal<T>> flux) {
        super(flux);
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super Signal<T>> u(CoreSubscriber<? super T> coreSubscriber) {
        return new DematerializeSubscriber(coreSubscriber, false);
    }
}
