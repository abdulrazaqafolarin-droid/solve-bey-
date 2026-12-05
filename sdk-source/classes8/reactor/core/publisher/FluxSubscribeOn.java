package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.reactivestreams.Subscription;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxSubscribeOn<T> extends InternalFluxOperator<T, T> {
    public final Scheduler h;
    public final boolean i;

    public static final class SubscribeOnSubscriber<T> implements InnerOperator<T, T>, Runnable {
        public static final AtomicReferenceFieldUpdater<SubscribeOnSubscriber, Subscription> h = AtomicReferenceFieldUpdater.newUpdater(SubscribeOnSubscriber.class, Subscription.class, "e");
        public static final AtomicLongFieldUpdater<SubscribeOnSubscriber> i = AtomicLongFieldUpdater.newUpdater(SubscribeOnSubscriber.class, "f");
        public static final AtomicReferenceFieldUpdater<SubscribeOnSubscriber, Thread> j = AtomicReferenceFieldUpdater.newUpdater(SubscribeOnSubscriber.class, Thread.class, "g");
        public final CoreSubscriber<? super T> a;
        public final CorePublisher<? extends T> b;
        public final Scheduler.Worker c;
        public final boolean d;
        public volatile Subscription e;
        public volatile long f;
        public volatile Thread g;

        public SubscribeOnSubscriber(CorePublisher<? extends T> corePublisher, CoreSubscriber<? super T> coreSubscriber, Scheduler.Worker worker, boolean z) {
            this.a = coreSubscriber;
            this.c = worker;
            this.b = corePublisher;
            this.d = z;
        }

        public void H(final long j2, final Subscription subscription) {
            if (!this.d || Thread.currentThread() == j.get(this)) {
                subscription.request(j2);
                return;
            }
            try {
                this.c.schedule(new Runnable() { // from class: reactor.core.publisher.e2
                    @Override // java.lang.Runnable
                    public final void run() {
                        subscription.request(j2);
                    }
                });
            } catch (RejectedExecutionException e) {
                if (!this.c.isDisposed()) {
                    throw Operators.onRejectedExecution(e, this, null, null, this.a.currentContext());
                }
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Subscription andSet;
            if (this.e != Operators.cancelledSubscription() && (andSet = h.getAndSet(this, Operators.cancelledSubscription())) != null && andSet != Operators.cancelledSubscription()) {
                andSet.cancel();
            }
            this.c.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.onComplete();
            this.c.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            try {
                this.a.onError(th);
            } finally {
                this.c.dispose();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(h, this, subscription)) {
                long andSet = i.getAndSet(this, 0L);
                if (andSet != 0) {
                    H(andSet, subscription);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            if (Operators.validate(j2)) {
                AtomicReferenceFieldUpdater<SubscribeOnSubscriber, Subscription> atomicReferenceFieldUpdater = h;
                Subscription subscription = atomicReferenceFieldUpdater.get(this);
                if (subscription != null) {
                    H(j2, subscription);
                    return;
                }
                AtomicLongFieldUpdater<SubscribeOnSubscriber> atomicLongFieldUpdater = i;
                Operators.addCap(atomicLongFieldUpdater, this, j2);
                Subscription subscription2 = atomicReferenceFieldUpdater.get(this);
                if (subscription2 != null) {
                    long andSet = atomicLongFieldUpdater.getAndSet(this, 0L);
                    if (andSet != 0) {
                        H(andSet, subscription2);
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            j.lazySet(this, Thread.currentThread());
            this.b.subscribe((CoreSubscriber<? super Object>) this);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.e == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.f);
            }
            if (attr == Scannable.Attr.RUN_ON) {
                return this.c;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }
    }

    public FluxSubscribeOn(Flux<? extends T> flux, Scheduler scheduler, boolean z) {
        super(flux);
        Objects.requireNonNull(scheduler, "scheduler");
        this.h = scheduler;
        this.i = z;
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
        Scheduler.Worker workerCreateWorker = this.h.createWorker();
        Objects.requireNonNull(workerCreateWorker, "The scheduler returned a null Function");
        Scheduler.Worker worker = workerCreateWorker;
        SubscribeOnSubscriber subscribeOnSubscriber = new SubscribeOnSubscriber(this.source, coreSubscriber, worker, this.i);
        coreSubscriber.onSubscribe(subscribeOnSubscriber);
        try {
            worker.schedule(subscribeOnSubscriber);
        } catch (RejectedExecutionException e) {
            if (subscribeOnSubscriber.e != Operators.cancelledSubscription()) {
                coreSubscriber.onError(Operators.onRejectedExecution(e, subscribeOnSubscriber, null, null, coreSubscriber.currentContext()));
            }
        }
        return null;
    }
}
