package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoDelay extends Mono<Long> implements Scannable, SourceProducer<Long> {
    public final Scheduler b;
    public final long c;
    public final TimeUnit d;

    public static final class MonoDelayRunnable implements Runnable, InnerProducer<Long> {
        public static final AtomicIntegerFieldUpdater<MonoDelayRunnable> e = AtomicIntegerFieldUpdater.newUpdater(MonoDelayRunnable.class, "d");
        public final CoreSubscriber<? super Long> a;
        public final boolean b;
        public Disposable c;
        public volatile int d;

        public MonoDelayRunnable(CoreSubscriber<? super Long> coreSubscriber, boolean z) {
            this.a = coreSubscriber;
            this.b = z;
        }

        public static int H(MonoDelayRunnable monoDelayRunnable) {
            int i;
            do {
                i = monoDelayRunnable.d;
                if (N(i) || O(i)) {
                    break;
                }
            } while (!e.compareAndSet(monoDelayRunnable, i, i | 2));
            return i;
        }

        public static int I(MonoDelayRunnable monoDelayRunnable) {
            int i;
            do {
                i = monoDelayRunnable.d;
                if (N(i)) {
                    return i;
                }
            } while (!e.compareAndSet(monoDelayRunnable, i, i | 4));
            return i;
        }

        public static int J(MonoDelayRunnable monoDelayRunnable) {
            int i;
            do {
                i = monoDelayRunnable.d;
                if (N(i) || Q(i)) {
                    break;
                }
            } while (!e.compareAndSet(monoDelayRunnable, i, (!O(i) ? 48 : 32) | i));
            return i;
        }

        public static boolean M(int i) {
            return (i & 1) == 1;
        }

        public static boolean N(int i) {
            return (i & 64) == 64;
        }

        public static boolean O(int i) {
            return (i & 2) == 2;
        }

        public static boolean P(int i) {
            return (i & 4) == 4;
        }

        public static boolean Q(int i) {
            return (i & 32) == 32;
        }

        public static int b(MonoDelayRunnable monoDelayRunnable) {
            int i;
            do {
                i = monoDelayRunnable.d;
                if (N(i) || M(i)) {
                    break;
                }
            } while (!e.compareAndSet(monoDelayRunnable, i, i | 1));
            return i;
        }

        public static int u(MonoDelayRunnable monoDelayRunnable) {
            int i;
            do {
                i = monoDelayRunnable.d;
                if (N(i) || P(i)) {
                    break;
                }
            } while (!e.compareAndSet(monoDelayRunnable, i, i | 64));
            return i;
        }

        public final void K() {
            if (N(I(this))) {
                return;
            }
            try {
                this.a.onNext(0L);
                this.a.onComplete();
            } catch (Throwable th) {
                CoreSubscriber<? super Long> coreSubscriber = this.a;
                coreSubscriber.onError(Operators.onOperatorError(th, coreSubscriber.currentContext()));
            }
        }

        public void L(Disposable disposable) {
            Disposable disposable2 = this.c;
            this.c = disposable;
            int iB = b(this);
            if (M(iB)) {
                if (disposable2 != null) {
                    disposable2.dispose();
                }
            } else if (N(iB)) {
                disposable.dispose();
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super Long> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            int iU = u(this);
            if (N(iU) || P(iU) || !M(iU)) {
                return;
            }
            this.c.dispose();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                int iJ = J(this);
                if (N(iJ) || Q(iJ) || !O(iJ) || this.b) {
                    return;
                }
                K();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            int iH = H(this);
            if (N(iH) || O(iH)) {
                return;
            }
            if (Q(iH)) {
                K();
            } else if (this.b) {
                this.a.onError(Exceptions.failWithOverflow("Could not emit value due to lack of requests"));
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(O(this.d) && Q(this.d));
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(Q(this.d) ? 1L : 0L);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(N(this.d));
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }
    }

    public MonoDelay(long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.c = j;
        Objects.requireNonNull(timeUnit, "unit");
        this.d = timeUnit;
        Objects.requireNonNull(scheduler, "timedScheduler");
        this.b = scheduler;
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_ON) {
            return this.b;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super Long> coreSubscriber) {
        MonoDelayRunnable monoDelayRunnable = new MonoDelayRunnable(coreSubscriber, coreSubscriber.currentContext().getOrDefault("reactor.core.publisher.MonoDelay.failOnBackpressure", Boolean.FALSE) == Boolean.TRUE);
        coreSubscriber.onSubscribe(monoDelayRunnable);
        try {
            monoDelayRunnable.L(this.b.schedule(monoDelayRunnable, this.c, this.d));
        } catch (RejectedExecutionException e) {
            if (MonoDelayRunnable.N(monoDelayRunnable.d)) {
                return;
            }
            coreSubscriber.onError(Operators.onRejectedExecution(e, monoDelayRunnable, null, null, coreSubscriber.currentContext()));
        }
    }
}
