package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxCancelOn<T> extends InternalFluxOperator<T, T> {
    public final Scheduler h;

    public static final class CancelSubscriber<T> implements InnerOperator<T, T>, Runnable {
        public static final AtomicIntegerFieldUpdater<CancelSubscriber> e = AtomicIntegerFieldUpdater.newUpdater(CancelSubscriber.class, "d");
        public final CoreSubscriber<? super T> a;
        public final Scheduler b;
        public Subscription c;
        public volatile int d = 0;

        public CancelSubscriber(CoreSubscriber<? super T> coreSubscriber, Scheduler scheduler) {
            this.a = coreSubscriber;
            this.b = scheduler;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (e.compareAndSet(this, 0, 1)) {
                try {
                    this.b.schedule(this);
                } catch (RejectedExecutionException e3) {
                    throw Operators.onRejectedExecution(e3, this.a.currentContext());
                }
            }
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
            if (Operators.validate(this.c, subscription)) {
                this.c = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.c.request(j);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.cancel();
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.d == 1);
            }
            if (attr == Scannable.Attr.RUN_ON) {
                return this.b;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }
    }

    public FluxCancelOn(Flux<T> flux, Scheduler scheduler) {
        super(flux);
        Objects.requireNonNull(scheduler, "scheduler");
        this.h = scheduler;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_ON) {
            return this.h;
        }
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new CancelSubscriber(coreSubscriber, this.h);
    }
}
