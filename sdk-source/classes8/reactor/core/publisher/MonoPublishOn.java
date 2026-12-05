package reactor.core.publisher;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoPublishOn<T> extends InternalMonoOperator<T, T> {
    public final Scheduler c;

    public static final class PublishOnSubscriber<T> implements InnerOperator<T, T>, Runnable {
        public static final AtomicReferenceFieldUpdater<PublishOnSubscriber, Disposable> g = AtomicReferenceFieldUpdater.newUpdater(PublishOnSubscriber.class, Disposable.class, "d");
        public static final AtomicReferenceFieldUpdater<PublishOnSubscriber, Object> h = AtomicReferenceFieldUpdater.newUpdater(PublishOnSubscriber.class, Object.class, "e");
        public final CoreSubscriber<? super T> a;
        public final Scheduler b;
        public Subscription c;
        public volatile Disposable d;
        public volatile T e;
        public volatile Throwable f;

        public PublishOnSubscriber(CoreSubscriber<? super T> coreSubscriber, Scheduler scheduler) {
            this.a = coreSubscriber;
            this.b = scheduler;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public void b(@Nullable Subscription subscription, @Nullable Throwable th, @Nullable Object obj) {
            if (this.d != null) {
                return;
            }
            try {
                this.d = this.b.schedule(this);
            } catch (RejectedExecutionException e) {
                CoreSubscriber<? super T> coreSubscriber = this.a;
                coreSubscriber.onError(Operators.onRejectedExecution(e, subscription, th, obj, coreSubscriber.currentContext()));
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Disposable disposable = this.d;
            Disposable disposable2 = OperatorDisposables.a;
            if (disposable != disposable2) {
                Disposable andSet = g.getAndSet(this, disposable2);
                if (andSet != null && !OperatorDisposables.b(andSet)) {
                    andSet.dispose();
                }
                this.e = null;
            }
            this.c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.e == null) {
                b(null, null, null);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f = th;
            b(null, th, null);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.e = t;
            b(this, null, t);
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
            if (OperatorDisposables.b(this.d)) {
                return;
            }
            Object andSet = h.getAndSet(this, null);
            if (andSet != null) {
                this.a.onNext(andSet);
                this.a.onComplete();
                return;
            }
            Throwable th = this.f;
            if (th != null) {
                this.a.onError(th);
            } else {
                this.a.onComplete();
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.d == OperatorDisposables.a);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.f;
            }
            if (attr == Scannable.Attr.RUN_ON) {
                return this.b;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }
    }

    public MonoPublishOn(Mono<? extends T> mono, Scheduler scheduler) {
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
        return new PublishOnSubscriber(coreSubscriber, this.c);
    }
}
