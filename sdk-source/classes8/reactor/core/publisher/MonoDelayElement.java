package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoDelayElement<T> extends InternalMonoOperator<T, T> {
    public final Scheduler c;
    public final long d;
    public final TimeUnit e;

    public static final class DelayElementSubscriber<T> extends Operators.MonoSubscriber<T, T> {
        public final long c;
        public final Scheduler d;
        public final TimeUnit e;
        public Subscription f;
        public volatile Disposable g;
        public boolean h;

        public DelayElementSubscriber(CoreSubscriber<? super T> coreSubscriber, Scheduler scheduler, long j, TimeUnit timeUnit) {
            super(coreSubscriber);
            this.d = scheduler;
            this.c = j;
            this.e = timeUnit;
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            if (this.g != null) {
                this.g.dispose();
            }
            if (this.f != Operators.cancelledSubscription()) {
                this.f.cancel();
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.h) {
                return;
            }
            this.h = true;
            this.actual.onComplete();
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.h) {
                Operators.onErrorDropped(th, this.actual.currentContext());
            } else {
                this.h = true;
                this.actual.onError(th);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onNext(final T t) {
            if (this.h) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            this.h = true;
            try {
                this.g = this.d.schedule(new Runnable() { // from class: reactor.core.publisher.g4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.u(t);
                    }
                }, this.c, this.e);
            } catch (RejectedExecutionException e) {
                CoreSubscriber<? super O> coreSubscriber = this.actual;
                coreSubscriber.onError(Operators.onRejectedExecution(e, this, null, t, coreSubscriber.currentContext()));
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.f, subscription)) {
                this.f = subscription;
                this.actual.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.h);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.f;
            }
            if (attr == Scannable.Attr.RUN_ON) {
                return this.d;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }

        public final /* synthetic */ void u(Object obj) {
            complete(obj);
        }
    }

    public MonoDelayElement(Mono<? extends T> mono, long j, TimeUnit timeUnit, Scheduler scheduler) {
        super(mono);
        this.d = j;
        Objects.requireNonNull(timeUnit, "unit");
        this.e = timeUnit;
        Objects.requireNonNull(scheduler, "timedScheduler");
        this.c = scheduler;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_ON) {
            return this.c;
        }
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new DelayElementSubscriber(coreSubscriber, this.c, this.d, this.e);
    }
}
