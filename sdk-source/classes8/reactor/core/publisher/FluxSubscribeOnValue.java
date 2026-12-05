package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.reactivestreams.Subscriber;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxSubscribeOnValue<T> extends Flux<T> implements Fuseable, Scannable {
    public final T g;
    public final Scheduler h;

    public static final class ScheduledScalar<T> implements Fuseable.QueueSubscription<T>, InnerProducer<T>, Runnable {
        public static final AtomicIntegerFieldUpdater<ScheduledScalar> g = AtomicIntegerFieldUpdater.newUpdater(ScheduledScalar.class, "d");
        public static final AtomicReferenceFieldUpdater<ScheduledScalar, Disposable> h = AtomicReferenceFieldUpdater.newUpdater(ScheduledScalar.class, Disposable.class, "e");
        public static final Disposable i = Disposables.disposed();
        public final CoreSubscriber<? super T> a;
        public final T b;
        public final Scheduler c;
        public volatile int d;
        public volatile Disposable e;
        public int f;

        public ScheduledScalar(CoreSubscriber<? super T> coreSubscriber, T t, Scheduler scheduler) {
            this.a = coreSubscriber;
            this.b = t;
            this.c = scheduler;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Disposable andSet;
            g.lazySet(this, 1);
            Disposable disposable = this.e;
            Disposable disposable2 = OperatorDisposables.a;
            if (disposable != disposable2) {
                Disposable disposable3 = this.e;
                Disposable disposable4 = i;
                if (disposable3 == disposable4 || (andSet = h.getAndSet(this, disposable2)) == null || andSet == disposable2 || andSet == disposable4) {
                    return;
                }
                andSet.dispose();
            }
        }

        @Override // java.util.Collection
        public void clear() {
            this.f = 3;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.f != 2;
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            if (this.f != 2) {
                return null;
            }
            this.f = 3;
            return this.b;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j) && g.compareAndSet(this, 0, 1)) {
                try {
                    Disposable disposableSchedule = this.c.schedule(this);
                    if (androidx.concurrent.futures.a.a(h, this, (Object) null, disposableSchedule) || this.e == i || this.e == OperatorDisposables.a) {
                        return;
                    }
                    disposableSchedule.dispose();
                } catch (RejectedExecutionException e) {
                    if (this.e == i || this.e == OperatorDisposables.a) {
                        return;
                    }
                    CoreSubscriber<? super T> coreSubscriber = this.a;
                    coreSubscriber.onError(Operators.onRejectedExecution(e, this, null, this.b, coreSubscriber.currentContext()));
                }
            }
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i2) {
            if ((i2 & 2) == 0) {
                return 0;
            }
            this.f = 1;
            return 2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f == 1) {
                    this.f = 2;
                }
                this.a.onNext(this.b);
                this.a.onComplete();
            } finally {
                h.lazySet(this, i);
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.e == OperatorDisposables.a);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.e == i);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return 1;
            }
            if (attr == Scannable.Attr.RUN_ON) {
                return this.c;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return !isEmpty() ? 1 : 0;
        }
    }

    public FluxSubscribeOnValue(@Nullable T t, Scheduler scheduler) {
        this.g = t;
        Objects.requireNonNull(scheduler, "scheduler");
        this.h = scheduler;
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_ON) {
            return this.h;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        T t = this.g;
        if (t != null) {
            coreSubscriber.onSubscribe(new ScheduledScalar(coreSubscriber, t, this.h));
            return;
        }
        ScheduledEmpty scheduledEmpty = new ScheduledEmpty(coreSubscriber);
        coreSubscriber.onSubscribe(scheduledEmpty);
        try {
            scheduledEmpty.d(this.h.schedule(scheduledEmpty));
        } catch (RejectedExecutionException e) {
            if (scheduledEmpty.b != OperatorDisposables.a) {
                coreSubscriber.onError(Operators.onRejectedExecution(e, coreSubscriber.currentContext()));
            }
        }
    }

    public static final class ScheduledEmpty implements Fuseable.QueueSubscription<Void>, Runnable {
        public static final AtomicReferenceFieldUpdater<ScheduledEmpty, Disposable> c = AtomicReferenceFieldUpdater.newUpdater(ScheduledEmpty.class, Disposable.class, "b");
        public static final Disposable d = Disposables.disposed();
        public final Subscriber<?> a;
        public volatile Disposable b;

        public ScheduledEmpty(Subscriber<?> subscriber) {
            this.a = subscriber;
        }

        @Override // java.util.Queue
        @Nullable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void poll() {
            return null;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Disposable disposable;
            Disposable andSet;
            Disposable disposable2 = this.b;
            Disposable disposable3 = OperatorDisposables.a;
            if (disposable2 == disposable3 || disposable2 == (disposable = d) || (andSet = c.getAndSet(this, disposable3)) == null || andSet == disposable3 || andSet == disposable) {
                return;
            }
            andSet.dispose();
        }

        public void d(Disposable disposable) {
            Disposable disposable2;
            if (androidx.concurrent.futures.a.a(c, this, (Object) null, disposable) || (disposable2 = this.b) == d || disposable2 == OperatorDisposables.a) {
                return;
            }
            disposable.dispose();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            Operators.validate(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            return i & 2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.onComplete();
            } finally {
                c.lazySet(this, d);
            }
        }

        @Override // java.util.Collection
        public int size() {
            return 0;
        }

        @Override // java.util.Collection
        public void clear() {
        }
    }
}
