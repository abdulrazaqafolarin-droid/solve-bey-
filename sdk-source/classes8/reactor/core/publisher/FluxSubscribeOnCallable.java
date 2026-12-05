package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxSubscribeOnCallable<T> extends Flux<T> implements Fuseable, Scannable {
    public final Callable<? extends T> g;
    public final Scheduler h;

    public static final class CallableSubscribeOnSubscription<T> implements Fuseable.QueueSubscription<T>, InnerProducer<T>, Runnable {
        public static final AtomicIntegerFieldUpdater<CallableSubscribeOnSubscription> i = AtomicIntegerFieldUpdater.newUpdater(CallableSubscribeOnSubscription.class, "d");
        public static final AtomicReferenceFieldUpdater<CallableSubscribeOnSubscription, Disposable> j = AtomicReferenceFieldUpdater.newUpdater(CallableSubscribeOnSubscription.class, Disposable.class, "g");
        public static final AtomicReferenceFieldUpdater<CallableSubscribeOnSubscription, Disposable> k = AtomicReferenceFieldUpdater.newUpdater(CallableSubscribeOnSubscription.class, Disposable.class, "h");
        public final CoreSubscriber<? super T> a;
        public final Callable<? extends T> b;
        public final Scheduler c;
        public volatile int d;
        public T e;
        public int f;
        public volatile Disposable g;
        public volatile Disposable h;

        public CallableSubscribeOnSubscription(CoreSubscriber<? super T> coreSubscriber, Callable<? extends T> callable, Scheduler scheduler) {
            this.a = coreSubscriber;
            this.b = callable;
            this.c = scheduler;
        }

        public void H(Disposable disposable) {
            Disposable disposable2;
            do {
                disposable2 = this.h;
                if (disposable2 == OperatorDisposables.a) {
                    disposable.dispose();
                    return;
                }
            } while (!androidx.concurrent.futures.a.a(k, this, disposable2, disposable));
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public void b() {
            if (this.f == 1) {
                this.f = 2;
            }
            T t = this.e;
            clear();
            if (t != null) {
                this.a.onNext(t);
            }
            if (this.d != 4) {
                this.a.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Disposable andSet;
            Disposable andSet2;
            this.d = 4;
            this.f = 3;
            Disposable disposable = this.g;
            Disposable disposable2 = OperatorDisposables.a;
            if (disposable != disposable2 && (andSet2 = j.getAndSet(this, disposable2)) != null && andSet2 != disposable2) {
                andSet2.dispose();
            }
            if (this.h == disposable2 || (andSet = k.getAndSet(this, disposable2)) == null || andSet == disposable2) {
                return;
            }
            andSet.dispose();
        }

        @Override // java.util.Collection
        public void clear() {
            this.e = null;
            this.f = 3;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.f == 3;
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            if (this.f != 2) {
                return null;
            }
            this.f = 3;
            return this.e;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            int i2;
            if (Operators.validate(j2)) {
                do {
                    i2 = this.d;
                    if (i2 == 4 || i2 == 2 || i2 == 3) {
                        return;
                    }
                    if (i2 == 1) {
                        if (i.compareAndSet(this, i2, 3)) {
                            try {
                                H(this.c.schedule(new Runnable() { // from class: reactor.core.publisher.f2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.a.b();
                                    }
                                }));
                                return;
                            } catch (RejectedExecutionException e) {
                                CoreSubscriber<? super T> coreSubscriber = this.a;
                                coreSubscriber.onError(Operators.onRejectedExecution(e, coreSubscriber.currentContext()));
                                return;
                            }
                        }
                        return;
                    }
                } while (!i.compareAndSet(this, i2, 2));
            }
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i2) {
            if ((i2 & 2) == 0 || (i2 & 4) != 0) {
                return 0;
            }
            this.f = 1;
            return 2;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            try {
                T tCall = this.b.call();
                if (tCall == null) {
                    this.f = 3;
                    this.a.onComplete();
                    return;
                }
                do {
                    i2 = this.d;
                    if (i2 == 4 || i2 == 3 || i2 == 1) {
                        return;
                    }
                    if (i2 == 2) {
                        if (this.f == 1) {
                            this.e = tCall;
                            this.f = 2;
                        }
                        this.a.onNext(tCall);
                        if (this.d != 4) {
                            this.a.onComplete();
                            return;
                        }
                        return;
                    }
                    this.e = tCall;
                } while (!i.compareAndSet(this, i2, 1));
            } catch (Throwable th) {
                CoreSubscriber<? super T> coreSubscriber = this.a;
                coreSubscriber.onError(Operators.onOperatorError(this, th, coreSubscriber.currentContext()));
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.d == 4);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.e != null ? 1 : 0);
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

        public void u(Disposable disposable) {
            Disposable disposable2;
            do {
                disposable2 = this.g;
                if (disposable2 == OperatorDisposables.a) {
                    disposable.dispose();
                    return;
                }
            } while (!androidx.concurrent.futures.a.a(j, this, disposable2, disposable));
        }
    }

    public FluxSubscribeOnCallable(Callable<? extends T> callable, Scheduler scheduler) {
        Objects.requireNonNull(callable, "callable");
        this.g = callable;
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
        CallableSubscribeOnSubscription callableSubscribeOnSubscription = new CallableSubscribeOnSubscription(coreSubscriber, this.g, this.h);
        coreSubscriber.onSubscribe(callableSubscribeOnSubscription);
        try {
            callableSubscribeOnSubscription.u(this.h.schedule(callableSubscribeOnSubscription));
        } catch (RejectedExecutionException e) {
            if (callableSubscribeOnSubscription.d != 4) {
                coreSubscriber.onError(Operators.onRejectedExecution(e, coreSubscriber.currentContext()));
            }
        }
    }
}
