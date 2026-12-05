package reactor.core.publisher;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoSubscribeOn<T> extends InternalMonoOperator<T, T> {
    public final Scheduler c;

    public static final class SubscribeOnSubscriber<T> implements InnerOperator<T, T>, Runnable {
        public static final AtomicReferenceFieldUpdater<SubscribeOnSubscriber, Subscription> g = AtomicReferenceFieldUpdater.newUpdater(SubscribeOnSubscriber.class, Subscription.class, "d");
        public static final AtomicLongFieldUpdater<SubscribeOnSubscriber> h = AtomicLongFieldUpdater.newUpdater(SubscribeOnSubscriber.class, "e");
        public static final AtomicReferenceFieldUpdater<SubscribeOnSubscriber, Thread> i = AtomicReferenceFieldUpdater.newUpdater(SubscribeOnSubscriber.class, Thread.class, "f");
        public final CoreSubscriber<? super T> a;
        public final Publisher<? extends T> b;
        public final Scheduler.Worker c;
        public volatile Subscription d;
        public volatile long e;
        public volatile Thread f;

        public SubscribeOnSubscriber(Publisher<? extends T> publisher, CoreSubscriber<? super T> coreSubscriber, Scheduler.Worker worker) {
            this.a = coreSubscriber;
            this.b = publisher;
            this.c = worker;
        }

        public void H(final long j, final Subscription subscription) {
            if (Thread.currentThread() == i.get(this)) {
                subscription.request(j);
                return;
            }
            try {
                this.c.schedule(new Runnable() { // from class: reactor.core.publisher.k4
                    @Override // java.lang.Runnable
                    public final void run() {
                        subscription.request(j);
                    }
                });
            } catch (RejectedExecutionException e) {
                if (this.c.isDisposed()) {
                    return;
                }
                CoreSubscriber<? super T> coreSubscriber = this.a;
                coreSubscriber.onError(Operators.onRejectedExecution(e, this, null, null, coreSubscriber.currentContext()));
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Operators.terminate(g, this);
            this.c.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.onComplete();
            this.c.dispose();
            i.lazySet(this, null);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            try {
                this.a.onError(th);
            } finally {
                this.c.dispose();
                i.lazySet(this, null);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(g, this, subscription)) {
                long andSet = h.getAndSet(this, 0L);
                if (andSet != 0) {
                    H(andSet, subscription);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Subscription subscription = this.d;
                if (subscription != null) {
                    H(j, subscription);
                    return;
                }
                AtomicLongFieldUpdater<SubscribeOnSubscriber> atomicLongFieldUpdater = h;
                Operators.addCap(atomicLongFieldUpdater, this, j);
                Subscription subscription2 = this.d;
                if (subscription2 == null || atomicLongFieldUpdater.getAndSet(this, 0L) == 0) {
                    return;
                }
                H(j, subscription2);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            i.lazySet(this, Thread.currentThread());
            this.b.subscribe(this);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.d == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.e);
            }
            if (attr == Scannable.Attr.RUN_ON) {
                return this.c;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }
    }

    public MonoSubscribeOn(Mono<? extends T> mono, Scheduler scheduler) {
        super(mono);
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
        Scheduler.Worker workerCreateWorker = this.c.createWorker();
        SubscribeOnSubscriber subscribeOnSubscriber = new SubscribeOnSubscriber(this.source, coreSubscriber, workerCreateWorker);
        coreSubscriber.onSubscribe(subscribeOnSubscriber);
        try {
            workerCreateWorker.schedule(subscribeOnSubscriber);
        } catch (RejectedExecutionException e) {
            if (subscribeOnSubscriber.d != Operators.cancelledSubscription()) {
                coreSubscriber.onError(Operators.onRejectedExecution(e, subscribeOnSubscriber, null, null, coreSubscriber.currentContext()));
            }
        }
        return null;
    }
}
