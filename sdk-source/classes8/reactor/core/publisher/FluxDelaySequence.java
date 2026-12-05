package reactor.core.publisher;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxDelaySequence<T> extends InternalFluxOperator<T, T> {
    public final Duration h;
    public final Scheduler i;

    public static final class DelaySubscriber<T> implements InnerOperator<T, T> {
        public static final AtomicLongFieldUpdater<DelaySubscriber> h = AtomicLongFieldUpdater.newUpdater(DelaySubscriber.class, "g");
        public final CoreSubscriber<? super T> a;
        public final long b;
        public final TimeUnit c = TimeUnit.NANOSECONDS;
        public final Scheduler.Worker d;
        public Subscription e;
        public volatile boolean f;
        public volatile long g;

        public final class OnComplete implements Runnable {
            public OnComplete() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    DelaySubscriber.this.a.onComplete();
                } finally {
                    DelaySubscriber.this.d.dispose();
                }
            }
        }

        public final class OnError implements Runnable {
            public final Throwable a;

            public OnError(Throwable th) {
                this.a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    DelaySubscriber.this.a.onError(this.a);
                } finally {
                    DelaySubscriber.this.d.dispose();
                }
            }
        }

        public DelaySubscriber(CoreSubscriber<? super T> coreSubscriber, Duration duration, Scheduler.Worker worker) {
            this.a = Operators.serialize(coreSubscriber);
            this.d = worker;
            this.b = duration.toNanos();
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.e.cancel();
            this.d.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            if (h.compareAndSet(this, 0L, -1L)) {
                this.a.onComplete();
            } else {
                this.d.schedule(new OnComplete(), this.b, this.c);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f) {
                Operators.onErrorDropped(th, currentContext());
                return;
            }
            this.f = true;
            if (h.compareAndSet(this, 0L, -1L)) {
                this.a.onError(th);
            } else {
                this.d.schedule(new OnError(th), this.b, this.c);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(final T t) {
            if (this.f || this.g < 0) {
                Operators.onNextDropped(t, currentContext());
            } else {
                h.incrementAndGet(this);
                this.d.schedule(new Runnable() { // from class: reactor.core.publisher.n1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.H(t);
                    }
                }, this.b, this.c);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.e, subscription)) {
                this.e = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.e.request(j);
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            if (attr == Scannable.Attr.RUN_ON) {
                return this.d;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.f);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.d.isDisposed() && !this.f);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }

        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public final void H(T t) {
            h.decrementAndGet(this);
            this.a.onNext(t);
        }
    }

    public FluxDelaySequence(Flux<T> flux, Duration duration, Scheduler scheduler) {
        super(flux);
        this.h = duration;
        this.i = scheduler;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_ON) {
            return this.i;
        }
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new DelaySubscriber(coreSubscriber, this.h, this.i.createWorker());
    }
}
