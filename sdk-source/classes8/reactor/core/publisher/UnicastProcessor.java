package reactor.core.publisher;

import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Consumer;
import java.util.stream.Stream;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@Deprecated
public final class UnicastProcessor<T> extends FluxProcessor<T, T> implements Fuseable.QueueSubscription<T>, Fuseable, InnerOperator<T, T>, InternalManySink<T> {
    public static final AtomicReferenceFieldUpdater<UnicastProcessor, Disposable> t = AtomicReferenceFieldUpdater.newUpdater(UnicastProcessor.class, Disposable.class, "i");
    public static final AtomicIntegerFieldUpdater<UnicastProcessor> u = AtomicIntegerFieldUpdater.newUpdater(UnicastProcessor.class, "o");
    public static final AtomicIntegerFieldUpdater<UnicastProcessor> v = AtomicIntegerFieldUpdater.newUpdater(UnicastProcessor.class, "p");
    public static final AtomicIntegerFieldUpdater<UnicastProcessor> w = AtomicIntegerFieldUpdater.newUpdater(UnicastProcessor.class, "q");
    public static final AtomicLongFieldUpdater<UnicastProcessor> x = AtomicLongFieldUpdater.newUpdater(UnicastProcessor.class, "r");
    public final Queue<T> g;
    public final Consumer<? super T> h;
    public volatile Disposable i;
    public volatile boolean j;
    public Throwable k;
    public boolean l;
    public volatile CoreSubscriber<? super T> m;
    public volatile boolean n;
    public volatile int o;
    public volatile int p;
    public volatile int q;
    public volatile long r;
    public boolean s;

    /* JADX INFO: renamed from: reactor.core.publisher.UnicastProcessor$1, reason: invalid class name */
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
        }
    }

    public UnicastProcessor(Queue<T> queue) {
        Objects.requireNonNull(queue, "queue");
        this.g = queue;
        this.i = null;
        this.h = null;
    }

    @Deprecated
    public static <E> UnicastProcessor<E> create() {
        return new UnicastProcessor<>((Queue) Queues.unbounded().get());
    }

    public boolean P1(boolean z, boolean z2, CoreSubscriber<? super T> coreSubscriber, Queue<T> queue, @Nullable T t2) {
        if (this.n) {
            Operators.onDiscard(t2, coreSubscriber.currentContext());
            Operators.onDiscardQueueWithClear(queue, coreSubscriber.currentContext(), null);
            this.l = false;
            return true;
        }
        if (!z || !z2) {
            return false;
        }
        Throwable th = this.k;
        this.l = false;
        if (th != null) {
            coreSubscriber.onError(th);
        } else {
            coreSubscriber.onComplete();
        }
        return true;
    }

    public void Q1() {
        Disposable disposable = this.i;
        if (disposable == null || !androidx.concurrent.futures.a.a(t, this, disposable, (Object) null)) {
            return;
        }
        disposable.dispose();
    }

    public void R1(@Nullable T t2) {
        if (v.getAndIncrement(this) != 0) {
            if (t2 != null) {
                if (this.n) {
                    Operators.onDiscard(t2, this.m.currentContext());
                    return;
                } else {
                    if (this.j) {
                        Operators.onNextDropped(t2, currentContext());
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int iAddAndGet = 1;
        do {
            CoreSubscriber<? super T> coreSubscriber = this.m;
            if (coreSubscriber != null) {
                if (this.s) {
                    S1(coreSubscriber);
                    return;
                } else {
                    T1(coreSubscriber);
                    return;
                }
            }
            iAddAndGet = v.addAndGet(this, -iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public void S1(CoreSubscriber<? super T> coreSubscriber) {
        int iAddAndGet = 1;
        while (!this.n) {
            boolean z = this.j;
            coreSubscriber.onNext(null);
            if (z) {
                this.l = false;
                Throwable th = this.k;
                if (th != null) {
                    coreSubscriber.onError(th);
                    return;
                } else {
                    coreSubscriber.onComplete();
                    return;
                }
            }
            iAddAndGet = v.addAndGet(this, -iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        clear();
        this.l = false;
    }

    public void T1(CoreSubscriber<? super T> coreSubscriber) {
        Queue<T> queue = this.g;
        int iAddAndGet = 1;
        do {
            long j = this.r;
            long j2 = 0;
            while (j != j2) {
                boolean z = this.j;
                T tPoll = queue.poll();
                boolean z2 = tPoll == null;
                if (P1(z, z2, coreSubscriber, queue, tPoll)) {
                    return;
                }
                if (z2) {
                    break;
                }
                coreSubscriber.onNext(tPoll);
                j2++;
            }
            if (j == j2 && P1(this.j, queue.isEmpty(), coreSubscriber, queue, null)) {
                return;
            }
            if (j2 != 0 && j != Long.MAX_VALUE) {
                x.addAndGet(this, -j2);
            }
            iAddAndGet = v.addAndGet(this, -iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public final /* synthetic */ boolean U1(Sinks.EmitFailureHandler emitFailureHandler, Object obj, SignalType signalType, Sinks.EmitResult emitResult) {
        int i;
        boolean zOnEmitFailure = emitFailureHandler.onEmitFailure(SignalType.ON_NEXT, emitResult);
        if (!zOnEmitFailure && ((i = AnonymousClass1.a[emitResult.ordinal()]) == 1 || i == 2)) {
            try {
                this.h.accept(obj);
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                emitError(th, Sinks.EmitFailureHandler.FAIL_FAST);
            }
        }
        return zOnEmitFailure;
    }

    @Override // reactor.core.publisher.InnerProducer
    public CoreSubscriber<? super T> actual() {
        return this.m;
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        if (this.n) {
            return;
        }
        this.n = true;
        Q1();
        if (v.getAndIncrement(this) == 0) {
            if (!this.s) {
                Operators.onDiscardQueueWithClear(this.g, currentContext(), null);
            }
            this.l = false;
        }
    }

    @Override // java.util.Collection
    public void clear() {
        if (w.getAndIncrement(this) != 0) {
            return;
        }
        int iAddAndGet = 1;
        while (true) {
            Operators.onDiscardQueueWithClear(this.g, currentContext(), null);
            int i = this.q;
            if (iAddAndGet == i) {
                iAddAndGet = w.addAndGet(this, -iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                iAddAndGet = i;
            }
        }
    }

    @Override // reactor.core.publisher.FluxProcessor, reactor.core.CoreSubscriber
    public Context currentContext() {
        CoreSubscriber<? super T> coreSubscriber = this.m;
        return coreSubscriber != null ? coreSubscriber.currentContext() : Context.empty();
    }

    @Override // reactor.core.publisher.Sinks.Many
    public int currentSubscriberCount() {
        return this.l ? 1 : 0;
    }

    @Override // reactor.core.publisher.FluxProcessor
    public long downstreamCount() {
        return hasDownstreams() ? 1L : 0L;
    }

    @Override // reactor.core.publisher.InternalManySink, reactor.core.publisher.Sinks.Many
    public /* bridge */ /* synthetic */ void emitComplete(Sinks.EmitFailureHandler emitFailureHandler) {
        super.emitComplete(emitFailureHandler);
    }

    @Override // reactor.core.publisher.InternalManySink, reactor.core.publisher.Sinks.Many
    public /* bridge */ /* synthetic */ void emitError(Throwable th, Sinks.EmitFailureHandler emitFailureHandler) {
        super.emitError(th, emitFailureHandler);
    }

    @Override // reactor.core.publisher.InternalManySink, reactor.core.publisher.Sinks.Many
    public void emitNext(final T t2, final Sinks.EmitFailureHandler emitFailureHandler) {
        if (this.h == null) {
            super.emitNext(t2, emitFailureHandler);
        } else {
            super.emitNext(t2, new Sinks.EmitFailureHandler() { // from class: reactor.core.publisher.k6
                @Override // reactor.core.publisher.Sinks.EmitFailureHandler
                public final boolean onEmitFailure(SignalType signalType, Sinks.EmitResult emitResult) {
                    return this.a.U1(emitFailureHandler, t2, signalType, emitResult);
                }
            });
        }
    }

    @Override // reactor.core.publisher.FluxProcessor
    public int getBufferSize() {
        return Queues.capacity(this.g);
    }

    @Override // reactor.core.publisher.FluxProcessor
    @Nullable
    public Throwable getError() {
        return this.k;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }

    @Override // reactor.core.publisher.FluxProcessor
    public boolean hasDownstreams() {
        return this.l;
    }

    @Override // reactor.core.publisher.FluxProcessor, reactor.core.Scannable
    public Stream<Scannable> inners() {
        return this.l ? Stream.of(Scannable.from(this.m)) : Stream.empty();
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        return this.n || this.j;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.g.isEmpty();
    }

    @Override // reactor.core.publisher.FluxProcessor
    public boolean isIdentityProcessor() {
        return true;
    }

    @Override // reactor.core.publisher.FluxProcessor
    public boolean isTerminated() {
        return this.j;
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        tryEmitComplete();
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        emitError(th, Sinks.EmitFailureHandler.FAIL_FAST);
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t2) {
        emitNext(t2, Sinks.EmitFailureHandler.FAIL_FAST);
    }

    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (this.j || this.n) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // java.util.Queue
    @Nullable
    public T poll() {
        return this.g.poll();
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j) {
        if (Operators.validate(j)) {
            Operators.addCap(x, this, j);
            R1(null);
        }
    }

    @Override // reactor.core.Fuseable.QueueSubscription
    public int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        this.s = true;
        return 2;
    }

    @Override // reactor.core.publisher.FluxProcessor, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (Scannable.Attr.ACTUAL == attr) {
            return actual();
        }
        if (Scannable.Attr.BUFFERED == attr) {
            return Integer.valueOf(this.g.size());
        }
        if (Scannable.Attr.PREFETCH == attr) {
            return Integer.MAX_VALUE;
        }
        return Scannable.Attr.CANCELLED == attr ? Boolean.valueOf(this.n) : super.scanUnsafe(attr);
    }

    @Override // java.util.Collection
    public int size() {
        return this.g.size();
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        Objects.requireNonNull(coreSubscriber, "subscribe");
        if (this.o != 0 || !u.compareAndSet(this, 0, 1)) {
            Operators.error(coreSubscriber, new IllegalStateException("UnicastProcessor allows only a single Subscriber"));
            return;
        }
        this.l = true;
        coreSubscriber.onSubscribe(this);
        this.m = coreSubscriber;
        if (this.n) {
            this.l = false;
        } else {
            R1(null);
        }
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Sinks.EmitResult tryEmitComplete() {
        if (this.j) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        if (this.n) {
            return Sinks.EmitResult.FAIL_CANCELLED;
        }
        this.j = true;
        Q1();
        R1(null);
        return Sinks.EmitResult.OK;
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Sinks.EmitResult tryEmitError(Throwable th) {
        if (this.j) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        if (this.n) {
            return Sinks.EmitResult.FAIL_CANCELLED;
        }
        this.k = th;
        this.j = true;
        Q1();
        R1(null);
        return Sinks.EmitResult.OK;
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Sinks.EmitResult tryEmitNext(T t2) {
        if (this.j) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        if (this.n) {
            return Sinks.EmitResult.FAIL_CANCELLED;
        }
        if (!this.g.offer(t2)) {
            return this.o > 0 ? Sinks.EmitResult.FAIL_OVERFLOW : Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
        }
        R1(t2);
        return Sinks.EmitResult.OK;
    }

    @Deprecated
    public static <E> UnicastProcessor<E> create(Queue<E> queue) {
        return new UnicastProcessor<>(Hooks.wrapQueue(queue));
    }

    @Deprecated
    public static <E> UnicastProcessor<E> create(Queue<E> queue, Disposable disposable) {
        return new UnicastProcessor<>(Hooks.wrapQueue(queue), disposable);
    }

    @Deprecated
    public static <E> UnicastProcessor<E> create(Queue<E> queue, Consumer<? super E> consumer, Disposable disposable) {
        return new UnicastProcessor<>(Hooks.wrapQueue(queue), consumer, disposable);
    }

    public UnicastProcessor(Queue<T> queue, Disposable disposable) {
        Objects.requireNonNull(queue, "queue");
        this.g = queue;
        Objects.requireNonNull(disposable, "onTerminate");
        this.i = disposable;
        this.h = null;
    }

    @Deprecated
    public UnicastProcessor(Queue<T> queue, Consumer<? super T> consumer, Disposable disposable) {
        Objects.requireNonNull(queue, "queue");
        this.g = queue;
        Objects.requireNonNull(consumer, "onOverflow");
        this.h = consumer;
        Objects.requireNonNull(disposable, "onTerminate");
        this.i = disposable;
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Flux<T> asFlux() {
        return this;
    }
}
