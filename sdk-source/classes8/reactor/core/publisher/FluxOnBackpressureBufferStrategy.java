package reactor.core.publisher;

import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.Consumer;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxOnBackpressureBufferStrategy<O> extends InternalFluxOperator<O, O> {
    public final Consumer<? super O> h;
    public final int i;
    public final boolean j;
    public final BufferOverflowStrategy k;

    /* JADX INFO: renamed from: reactor.core.publisher.FluxOnBackpressureBufferStrategy$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BufferOverflowStrategy.values().length];
            a = iArr;
            try {
                iArr[BufferOverflowStrategy.DROP_OLDEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BufferOverflowStrategy.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[BufferOverflowStrategy.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static final class BackpressureBufferDropOldestSubscriber<T> extends ArrayDeque<T> implements InnerOperator<T, T> {
        public static final AtomicIntegerFieldUpdater<BackpressureBufferDropOldestSubscriber> a = AtomicIntegerFieldUpdater.newUpdater(BackpressureBufferDropOldestSubscriber.class, "wip");
        public static final AtomicLongFieldUpdater<BackpressureBufferDropOldestSubscriber> b = AtomicLongFieldUpdater.newUpdater(BackpressureBufferDropOldestSubscriber.class, "requested");
        final CoreSubscriber<? super T> actual;
        final int bufferSize;
        volatile boolean cancelled;
        final Context ctx;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final Consumer<? super T> onOverflow;
        final BufferOverflowStrategy overflowStrategy;
        volatile long requested;
        Subscription s;
        volatile int wip;

        public BackpressureBufferDropOldestSubscriber(CoreSubscriber<? super T> coreSubscriber, int i, boolean z, @Nullable Consumer<? super T> consumer, BufferOverflowStrategy bufferOverflowStrategy) {
            this.actual = coreSubscriber;
            this.ctx = coreSubscriber.currentContext();
            this.delayError = z;
            this.onOverflow = consumer;
            this.overflowStrategy = bufferOverflowStrategy;
            this.bufferSize = i;
        }

        public boolean H(boolean z, boolean z2, Subscriber<? super T> subscriber) {
            if (this.cancelled) {
                this.s.cancel();
                synchronized (this) {
                    clear();
                }
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.delayError) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.error;
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onComplete();
                }
                return true;
            }
            Throwable th2 = this.error;
            if (th2 != null) {
                synchronized (this) {
                    clear();
                }
                subscriber.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        public void I() {
            if (a.getAndIncrement(this) != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                CoreSubscriber<? super T> coreSubscriber = this.actual;
                if (coreSubscriber != null) {
                    J(coreSubscriber);
                    return;
                }
                iAddAndGet = a.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void J(Subscriber<? super T> subscriber) {
            boolean zIsEmpty;
            T tPoll;
            int iAddAndGet = 1;
            do {
                long j = this.requested;
                long j2 = 0;
                while (j != j2) {
                    boolean z = this.done;
                    synchronized (this) {
                        tPoll = poll();
                    }
                    boolean z2 = tPoll == null;
                    if (H(z, z2, subscriber)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    subscriber.onNext(tPoll);
                    j2++;
                }
                if (j == j2) {
                    synchronized (this) {
                        zIsEmpty = isEmpty();
                    }
                    if (H(this.done, zIsEmpty, subscriber)) {
                        return;
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    Operators.produced(b, this, j2);
                }
                iAddAndGet = a.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.s.cancel();
            if (a.getAndIncrement(this) == 0) {
                synchronized (this) {
                    clear();
                }
            }
        }

        @Override // java.util.ArrayDeque, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            Operators.onDiscardMultiple(this, this.ctx);
            super.clear();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            I();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.done) {
                Operators.onErrorDropped(th, this.ctx);
                return;
            }
            this.error = th;
            this.done = true;
            I();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            boolean z;
            boolean z2;
            if (this.done) {
                Operators.onNextDropped(t, this.ctx);
                return;
            }
            synchronized (this) {
                try {
                    z = false;
                    if (size() == this.bufferSize) {
                        int i = AnonymousClass1.a[this.overflowStrategy.ordinal()];
                        z2 = true;
                        if (i == 1) {
                            T tPollFirst = pollFirst();
                            offer(t);
                            t = tPollFirst;
                        } else if (i != 2) {
                            z = true;
                        }
                        z = true;
                        z2 = false;
                    } else {
                        offer(t);
                        z2 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                Consumer<? super T> consumer = this.onOverflow;
                if (consumer != null) {
                    try {
                        consumer.accept(t);
                        Operators.onDiscard(t, this.ctx);
                    } catch (Throwable th2) {
                        try {
                            onError(Operators.onOperatorError(this.s, th2, t, this.ctx));
                            return;
                        } finally {
                            Operators.onDiscard(t, this.ctx);
                        }
                    }
                } else {
                    Operators.onDiscard(t, this.ctx);
                }
            }
            if (z2) {
                onError(Operators.onOperatorError(this.s, Exceptions.failWithOverflow(), t, this.ctx));
            }
            if (z2 || z) {
                return;
            }
            I();
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.s, subscription)) {
                this.s = subscription;
                this.actual.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(b, this, j);
                I();
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.requested);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.done && isEmpty());
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.cancelled);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(size());
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (attr == Scannable.Attr.DELAY_ERROR) {
                return Boolean.valueOf(this.delayError);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxOnBackpressureBufferStrategy(Flux<? extends O> flux, int i, @Nullable Consumer<? super O> consumer, BufferOverflowStrategy bufferOverflowStrategy) {
        super(flux);
        boolean z = true;
        if (i < 1) {
            throw new IllegalArgumentException("Buffer Size must be strictly positive");
        }
        this.i = i;
        this.h = consumer;
        this.k = bufferOverflowStrategy;
        if (consumer == null && bufferOverflowStrategy != BufferOverflowStrategy.ERROR) {
            z = false;
        }
        this.j = z;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super O> u(CoreSubscriber<? super O> coreSubscriber) {
        return new BackpressureBufferDropOldestSubscriber(coreSubscriber, this.i, this.j, this.h, this.k);
    }
}
