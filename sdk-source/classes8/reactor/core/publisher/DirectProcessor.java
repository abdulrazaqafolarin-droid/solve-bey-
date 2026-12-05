package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.stream.Stream;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@Deprecated
public final class DirectProcessor<T> extends FluxProcessor<T, T> implements DirectInnerContainer<T> {
    public static final AtomicReferenceFieldUpdater<DirectProcessor, SinkManyBestEffort.DirectInner[]> i = AtomicReferenceFieldUpdater.newUpdater(DirectProcessor.class, SinkManyBestEffort.DirectInner[].class, "g");
    public volatile SinkManyBestEffort.DirectInner<T>[] g = SinkManyBestEffort.j;
    public Throwable h;

    /* JADX INFO: renamed from: reactor.core.publisher.DirectProcessor$1, reason: invalid class name */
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
                a[Sinks.EmitResult.OK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void O1(Throwable th) {
        if (tryEmitError(th) == Sinks.EmitResult.FAIL_TERMINATED) {
            Operators.p(th, this.g);
        }
    }

    @Deprecated
    public static <E> DirectProcessor<E> create() {
        return new DirectProcessor<>();
    }

    private Sinks.EmitResult tryEmitComplete() {
        AtomicReferenceFieldUpdater<DirectProcessor, SinkManyBestEffort.DirectInner[]> atomicReferenceFieldUpdater = i;
        SinkManyBestEffort.DirectInner[] directInnerArr = SinkManyBestEffort.k;
        SinkManyBestEffort.DirectInner[] andSet = atomicReferenceFieldUpdater.getAndSet(this, directInnerArr);
        if (andSet == directInnerArr) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        for (SinkManyBestEffort.DirectInner directInner : andSet) {
            directInner.I();
        }
        return Sinks.EmitResult.OK;
    }

    private Sinks.EmitResult tryEmitError(Throwable th) {
        Objects.requireNonNull(th, "t");
        AtomicReferenceFieldUpdater<DirectProcessor, SinkManyBestEffort.DirectInner[]> atomicReferenceFieldUpdater = i;
        SinkManyBestEffort.DirectInner[] directInnerArr = SinkManyBestEffort.k;
        SinkManyBestEffort.DirectInner[] andSet = atomicReferenceFieldUpdater.getAndSet(this, directInnerArr);
        if (andSet == directInnerArr) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        this.h = th;
        for (SinkManyBestEffort.DirectInner directInner : andSet) {
            directInner.J(th);
        }
        return Sinks.EmitResult.OK;
    }

    private Sinks.EmitResult tryEmitNext(T t) {
        Objects.requireNonNull(t, "t");
        SinkManyBestEffort.DirectInner<T>[] directInnerArr = this.g;
        if (directInnerArr == SinkManyBestEffort.k) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        if (directInnerArr == SinkManyBestEffort.j) {
            return Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
        }
        for (SinkManyBestEffort.DirectInner<T> directInner : directInnerArr) {
            directInner.H(t);
        }
        return Sinks.EmitResult.OK;
    }

    public final void P1(T t) {
        int i2 = AnonymousClass1.a[tryEmitNext(t).ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                Operators.onDiscard(t, currentContext());
                O1(Exceptions.failWithOverflow("Backpressure overflow during Sinks.Many#emitNext"));
            } else if (i2 == 3) {
                Operators.onDiscard(t, currentContext());
            } else if (i2 == 4) {
                Operators.q(t, this.g);
            } else if (i2 != 5) {
                throw new IllegalStateException("unexpected return code");
            }
        }
    }

    public boolean add(SinkManyBestEffort.DirectInner<T> directInner) {
        SinkManyBestEffort.DirectInner<T>[] directInnerArr = this.g;
        SinkManyBestEffort.DirectInner<T>[] directInnerArr2 = SinkManyBestEffort.k;
        if (directInnerArr == directInnerArr2) {
            return false;
        }
        synchronized (this) {
            try {
                SinkManyBestEffort.DirectInner<T>[] directInnerArr3 = this.g;
                if (directInnerArr3 == directInnerArr2) {
                    return false;
                }
                int length = directInnerArr3.length;
                SinkManyBestEffort.DirectInner<T>[] directInnerArr4 = new SinkManyBestEffort.DirectInner[length + 1];
                System.arraycopy(directInnerArr3, 0, directInnerArr4, 0, length);
                directInnerArr4[length] = directInner;
                this.g = directInnerArr4;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // reactor.core.publisher.FluxProcessor, reactor.core.CoreSubscriber
    public Context currentContext() {
        return Operators.o(this.g);
    }

    @Override // reactor.core.publisher.FluxProcessor
    public long downstreamCount() {
        return this.g.length;
    }

    @Override // reactor.core.publisher.FluxProcessor
    @Nullable
    public Throwable getError() {
        if (this.g == SinkManyBestEffort.k) {
            return this.h;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }

    @Override // reactor.core.publisher.FluxProcessor
    public boolean hasDownstreams() {
        SinkManyBestEffort.DirectInner<T>[] directInnerArr = this.g;
        return (directInnerArr == SinkManyBestEffort.j || directInnerArr == SinkManyBestEffort.k) ? false : true;
    }

    @Override // reactor.core.publisher.FluxProcessor, reactor.core.Scannable
    public Stream<? extends Scannable> inners() {
        return Stream.of((Object[]) this.g);
    }

    @Override // reactor.core.publisher.FluxProcessor
    public boolean isIdentityProcessor() {
        return true;
    }

    @Override // reactor.core.publisher.FluxProcessor
    public boolean isTerminated() {
        return SinkManyBestEffort.k == this.g;
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        tryEmitComplete();
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        O1(th);
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t) {
        P1(t);
    }

    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        Objects.requireNonNull(subscription, "s");
        if (this.g != SinkManyBestEffort.k) {
            subscription.request(Long.MAX_VALUE);
        } else {
            subscription.cancel();
        }
    }

    @Override // reactor.core.publisher.DirectInnerContainer
    public void remove(SinkManyBestEffort.DirectInner<T> directInner) {
        SinkManyBestEffort.DirectInner<T>[] directInnerArr;
        SinkManyBestEffort.DirectInner<T>[] directInnerArr2 = this.g;
        SinkManyBestEffort.DirectInner<T>[] directInnerArr3 = SinkManyBestEffort.k;
        if (directInnerArr2 == directInnerArr3 || directInnerArr2 == (directInnerArr = SinkManyBestEffort.j)) {
            return;
        }
        synchronized (this) {
            try {
                SinkManyBestEffort.DirectInner<T>[] directInnerArr4 = this.g;
                if (directInnerArr4 != directInnerArr3 && directInnerArr4 != directInnerArr) {
                    int length = directInnerArr4.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            i2 = -1;
                            break;
                        } else if (directInnerArr4[i2] == directInner) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (i2 < 0) {
                        return;
                    }
                    if (length == 1) {
                        this.g = SinkManyBestEffort.j;
                        return;
                    }
                    SinkManyBestEffort.DirectInner<T>[] directInnerArr5 = new SinkManyBestEffort.DirectInner[length - 1];
                    System.arraycopy(directInnerArr4, 0, directInnerArr5, 0, i2);
                    System.arraycopy(directInnerArr4, i2 + 1, directInnerArr5, i2, (length - i2) - 1);
                    this.g = directInnerArr5;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        Objects.requireNonNull(coreSubscriber, "subscribe");
        SinkManyBestEffort.DirectInner<T> directInner = new SinkManyBestEffort.DirectInner<>(coreSubscriber, this);
        coreSubscriber.onSubscribe(directInner);
        if (add(directInner)) {
            if (directInner.isCancelled()) {
                remove(directInner);
            }
        } else {
            Throwable th = this.h;
            if (th != null) {
                coreSubscriber.onError(th);
            } else {
                coreSubscriber.onComplete();
            }
        }
    }
}
