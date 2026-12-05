package reactor.core.publisher;

import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.stream.Stream;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
class NextProcessor<O> extends MonoProcessor<O> {
    public static final AtomicReferenceFieldUpdater<NextProcessor, NextInner[]> h = AtomicReferenceFieldUpdater.newUpdater(NextProcessor.class, NextInner[].class, "c");
    public static final NextInner[] i = new NextInner[0];
    public static final NextInner[] j = new NextInner[0];
    public static final NextInner[] k = new NextInner[0];
    public static final AtomicReferenceFieldUpdater<NextProcessor, Subscription> l = AtomicReferenceFieldUpdater.newUpdater(NextProcessor.class, Subscription.class, "d");
    public final boolean b;
    public volatile NextInner<O>[] c;
    public volatile Subscription d;

    @Nullable
    public CorePublisher<? extends O> e;

    @Nullable
    public Throwable f;

    @Nullable
    public O g;

    /* JADX INFO: renamed from: reactor.core.publisher.NextProcessor$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Sinks.EmitResult.values().length];
            a = iArr;
            try {
                iArr[Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Sinks.EmitResult.FAIL_OVERFLOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Sinks.EmitResult.FAIL_CANCELLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Sinks.EmitResult.FAIL_TERMINATED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Sinks.EmitResult.FAIL_NON_SERIALIZED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static final class NextInner<T> extends Operators.MonoSubscriber<T, T> {
        public final NextProcessor<T> c;

        public NextInner(CoreSubscriber<? super T> coreSubscriber, NextProcessor<T> nextProcessor) {
            super(coreSubscriber);
            this.c = nextProcessor;
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            if (Operators.MonoSubscriber.b.getAndSet(this, 4) != 4) {
                this.c.A1(this);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            if (isCancelled()) {
                return;
            }
            this.actual.onComplete();
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (isCancelled()) {
                return;
            }
            this.actual.onError(th);
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public NextProcessor(@Nullable CorePublisher<? extends O> corePublisher) {
        this(corePublisher, false);
    }

    public void A1(NextInner<O> nextInner) {
        NextInner<O>[] nextInnerArr;
        boolean z;
        NextInner[] nextInnerArr2;
        Subscription andSet;
        do {
            nextInnerArr = this.c;
            int length = nextInnerArr.length;
            if (length == 0) {
                return;
            }
            z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                } else if (nextInnerArr[i2] == nextInner) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (length != 1) {
                NextInner[] nextInnerArr3 = new NextInner[length - 1];
                System.arraycopy(nextInnerArr, 0, nextInnerArr3, 0, i2);
                System.arraycopy(nextInnerArr, i2 + 1, nextInnerArr3, i2, (length - i2) - 1);
                nextInnerArr2 = nextInnerArr3;
            } else if (!this.b || this.e == null) {
                nextInnerArr2 = i;
            } else {
                nextInnerArr2 = k;
                z = true;
            }
        } while (!androidx.concurrent.futures.a.a(h, this, nextInnerArr, nextInnerArr2));
        if (!z || (andSet = l.getAndSet(this, null)) == null) {
            return;
        }
        andSet.cancel();
    }

    @Override // reactor.core.publisher.MonoProcessor, reactor.core.publisher.Mono
    @Nullable
    public O block(@Nullable Duration duration) {
        try {
            if (isTerminated()) {
                return peek();
            }
            z1();
            long jNanoTime = duration == null ? 0L : System.nanoTime() + duration.toNanos();
            while (!isTerminated()) {
                if (duration != null && jNanoTime < System.nanoTime()) {
                    cancel();
                    throw new IllegalStateException("Timeout on Mono blocking read");
                }
                Thread.sleep(1L);
            }
            Throwable th = this.f;
            if (th == null) {
                return this.g;
            }
            throw Exceptions.addSuppressed(Exceptions.propagate(th), (Throwable) new Exception("Mono#block terminated with an error"));
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Thread Interruption on Mono blocking read");
        }
    }

    @Override // reactor.core.publisher.MonoProcessor, org.reactivestreams.Subscription
    public void cancel() {
        Subscription andSet;
        if (isTerminated() || (andSet = l.getAndSet(this, Operators.cancelledSubscription())) == Operators.cancelledSubscription()) {
            return;
        }
        this.e = null;
        if (andSet != null) {
            andSet.cancel();
        }
    }

    @Override // reactor.core.publisher.MonoProcessor, reactor.core.CoreSubscriber
    public Context currentContext() {
        return Operators.o(this.c);
    }

    @Override // reactor.core.publisher.MonoProcessor, reactor.core.Disposable
    public void dispose() {
        Subscription andSet = l.getAndSet(this, Operators.cancelledSubscription());
        if (andSet == Operators.cancelledSubscription()) {
            return;
        }
        this.e = null;
        if (andSet != null) {
            andSet.cancel();
        }
        AtomicReferenceFieldUpdater<NextProcessor, NextInner[]> atomicReferenceFieldUpdater = h;
        NextInner[] nextInnerArr = j;
        NextInner[] andSet2 = atomicReferenceFieldUpdater.getAndSet(this, nextInnerArr);
        if (andSet2 != nextInnerArr) {
            CancellationException cancellationException = new CancellationException("Disposed");
            this.f = cancellationException;
            this.g = null;
            for (NextInner nextInner : andSet2) {
                nextInner.onError(cancellationException);
            }
        }
    }

    @Override // reactor.core.publisher.MonoProcessor
    public long downstreamCount() {
        return this.c.length;
    }

    public void emitEmpty(Sinks.EmitFailureHandler emitFailureHandler) {
        Sinks.EmitResult emitResultTryEmitValue;
        do {
            emitResultTryEmitValue = tryEmitValue(null);
            if (emitResultTryEmitValue.isSuccess()) {
                return;
            }
        } while (emitFailureHandler.onEmitFailure(SignalType.ON_COMPLETE, emitResultTryEmitValue));
        int i2 = AnonymousClass1.a[emitResultTryEmitValue.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
            return;
        }
        if (i2 == 5) {
            throw new Sinks.EmissionException(emitResultTryEmitValue, "Spec. Rule 1.3 - onSubscribe, onNext, onError and onComplete signaled to a Subscriber MUST be signaled serially.");
        }
        throw new Sinks.EmissionException(emitResultTryEmitValue, "Unknown emitResult value");
    }

    @Override // reactor.core.publisher.MonoProcessor
    @Nullable
    public Throwable getError() {
        return this.f;
    }

    @Override // reactor.core.publisher.MonoProcessor, reactor.core.Scannable
    public Stream<? extends Scannable> inners() {
        return Stream.of((Object[]) this.c);
    }

    @Override // reactor.core.publisher.MonoProcessor
    public boolean isCancelled() {
        return this.d == Operators.cancelledSubscription() && !isTerminated();
    }

    @Override // reactor.core.publisher.MonoProcessor
    public boolean isTerminated() {
        return this.c == j;
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        tryEmitValue(null);
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        Sinks.EmitResult emitResultTryEmitError;
        do {
            emitResultTryEmitError = tryEmitError(th);
            if (emitResultTryEmitError.isSuccess()) {
                return;
            }
        } while (Sinks.EmitFailureHandler.FAIL_FAST.onEmitFailure(SignalType.ON_ERROR, emitResultTryEmitError));
        int i2 = AnonymousClass1.a[emitResultTryEmitError.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            return;
        }
        if (i2 == 4) {
            Operators.onErrorDropped(th, currentContext());
        } else {
            if (i2 == 5) {
                throw new Sinks.EmissionException(emitResultTryEmitError, "Spec. Rule 1.3 - onSubscribe, onNext, onError and onComplete signaled to a Subscriber MUST be signaled serially.");
            }
            throw new Sinks.EmissionException(emitResultTryEmitError, "Unknown emitResult value");
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(@Nullable O o) {
        Sinks.EmitResult emitResultTryEmitValue;
        if (o == null) {
            emitEmpty(Sinks.EmitFailureHandler.FAIL_FAST);
            return;
        }
        do {
            emitResultTryEmitValue = tryEmitValue(o);
            if (emitResultTryEmitValue.isSuccess()) {
                return;
            }
        } while (Sinks.EmitFailureHandler.FAIL_FAST.onEmitFailure(SignalType.ON_NEXT, emitResultTryEmitValue));
        int i2 = AnonymousClass1.a[emitResultTryEmitValue.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                Operators.onDiscard(o, currentContext());
                onError(Exceptions.failWithOverflow("Backpressure overflow during Sinks.Many#emitNext"));
            } else if (i2 == 3) {
                Operators.onDiscard(o, currentContext());
            } else if (i2 == 4) {
                Operators.onNextDropped(o, currentContext());
            } else {
                if (i2 == 5) {
                    throw new Sinks.EmissionException(emitResultTryEmitValue, "Spec. Rule 1.3 - onSubscribe, onNext, onError and onComplete signaled to a Subscriber MUST be signaled serially.");
                }
                throw new Sinks.EmissionException(emitResultTryEmitValue, "Unknown emitResult value");
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (Operators.setOnce(l, this, subscription)) {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // reactor.core.publisher.MonoProcessor
    public O peek() {
        if (!isTerminated()) {
            return null;
        }
        O o = this.g;
        if (o != null) {
            return o;
        }
        Throwable th = this.f;
        if (th == null) {
            return null;
        }
        throw Exceptions.addSuppressed(Exceptions.propagate(th), (Throwable) new Exception("Mono#peek terminated with an error"));
    }

    @Override // reactor.core.publisher.MonoProcessor, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.PARENT ? this.d : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super O> coreSubscriber) {
        NextInner<O> nextInner = new NextInner<>(coreSubscriber, this);
        coreSubscriber.onSubscribe(nextInner);
        if (y1(nextInner)) {
            if (nextInner.isCancelled()) {
                A1(nextInner);
                return;
            }
            return;
        }
        Throwable th = this.f;
        if (th != null) {
            coreSubscriber.onError(th);
            return;
        }
        O o = this.g;
        if (o != null) {
            nextInner.complete(o);
        } else {
            nextInner.onComplete();
        }
    }

    public Sinks.EmitResult tryEmitError(Throwable th) {
        Objects.requireNonNull(th, "onError cannot be null");
        if (l.getAndSet(this, Operators.cancelledSubscription()) == Operators.cancelledSubscription()) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        this.f = th;
        this.g = null;
        this.e = null;
        for (NextInner nextInner : h.getAndSet(this, j)) {
            nextInner.onError(th);
        }
        return Sinks.EmitResult.OK;
    }

    public Sinks.EmitResult tryEmitValue(@Nullable O o) {
        Subscription andSet = l.getAndSet(this, Operators.cancelledSubscription());
        if (andSet == Operators.cancelledSubscription()) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        this.g = o;
        CorePublisher<? extends O> corePublisher = this.e;
        this.e = null;
        NextInner[] andSet2 = h.getAndSet(this, j);
        int i2 = 0;
        if (o == null) {
            int length = andSet2.length;
            while (i2 < length) {
                andSet2[i2].onComplete();
                i2++;
            }
        } else {
            if (andSet != null && !(corePublisher instanceof Mono)) {
                andSet.cancel();
            }
            int length2 = andSet2.length;
            while (i2 < length2) {
                andSet2[i2].complete(o);
                i2++;
            }
        }
        return Sinks.EmitResult.OK;
    }

    public boolean y1(NextInner<O> nextInner) {
        NextInner<O>[] nextInnerArr;
        NextInner[] nextInnerArr2;
        do {
            nextInnerArr = this.c;
            if (nextInnerArr == j) {
                return false;
            }
            int length = nextInnerArr.length;
            nextInnerArr2 = new NextInner[length + 1];
            System.arraycopy(nextInnerArr, 0, nextInnerArr2, 0, length);
            nextInnerArr2[length] = nextInner;
        } while (!androidx.concurrent.futures.a.a(h, this, nextInnerArr, nextInnerArr2));
        CorePublisher<? extends O> corePublisher = this.e;
        if (corePublisher == null || nextInnerArr != k) {
            return true;
        }
        corePublisher.subscribe((Subscriber<? super Object>) this);
        return true;
    }

    public void z1() {
        CorePublisher<? extends O> corePublisher = this.e;
        if (corePublisher == null || !androidx.concurrent.futures.a.a(h, this, k, i)) {
            return;
        }
        corePublisher.subscribe((Subscriber<? super Object>) this);
    }

    public NextProcessor(@Nullable CorePublisher<? extends O> corePublisher, boolean z) {
        this.e = corePublisher;
        this.b = z;
        h.lazySet(this, corePublisher != null ? k : i);
    }
}
