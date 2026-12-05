package reactor.core.publisher;

import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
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
public final class EmitterProcessor<T> extends FluxProcessor<T, T> implements InternalManySink<T>, Sinks.ManyWithUpstream<T> {
    public static final FluxPublish.PubSubInner[] q = new FluxPublish.PublishInner[0];
    public static final AtomicReferenceFieldUpdater<EmitterProcessor, Subscription> r = AtomicReferenceFieldUpdater.newUpdater(EmitterProcessor.class, Subscription.class, "i");
    public static final AtomicReferenceFieldUpdater<EmitterProcessor, FluxPublish.PubSubInner[]> s = AtomicReferenceFieldUpdater.newUpdater(EmitterProcessor.class, FluxPublish.PubSubInner[].class, "j");
    public static final AtomicReferenceFieldUpdater<EmitterProcessor, EmitterDisposable> t = AtomicReferenceFieldUpdater.newUpdater(EmitterProcessor.class, EmitterDisposable.class, "k");
    public static final AtomicIntegerFieldUpdater<EmitterProcessor> u = AtomicIntegerFieldUpdater.newUpdater(EmitterProcessor.class, "l");
    public static final AtomicReferenceFieldUpdater<EmitterProcessor, Throwable> v = AtomicReferenceFieldUpdater.newUpdater(EmitterProcessor.class, Throwable.class, "p");
    public final int g;
    public final boolean h;
    public volatile Subscription i;
    public volatile FluxPublish.PubSubInner<T>[] j;
    public volatile EmitterDisposable k;
    public volatile int l;
    public volatile Queue<T> m;
    public int n;
    public volatile boolean o;
    public volatile Throwable p;

    public static final class EmitterDisposable implements Disposable {

        @Nullable
        public EmitterProcessor<?> a;

        public EmitterDisposable(EmitterProcessor<?> emitterProcessor) {
            this.a = emitterProcessor;
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            EmitterProcessor<?> emitterProcessor = this.a;
            if (emitterProcessor == null) {
                return;
            }
            if (emitterProcessor.S1() || emitterProcessor.U1()) {
                this.a = null;
            }
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            EmitterProcessor<?> emitterProcessor = this.a;
            return emitterProcessor == null || emitterProcessor.U1();
        }
    }

    public static final class EmitterInner<T> extends FluxPublish.PubSubInner<T> {
        public final EmitterProcessor<T> d;

        public EmitterInner(CoreSubscriber<? super T> coreSubscriber, EmitterProcessor<T> emitterProcessor) {
            super(coreSubscriber);
            this.d = emitterProcessor;
        }

        @Override // reactor.core.publisher.FluxPublish.PubSubInner
        public void b() {
            this.d.T1();
        }

        @Override // reactor.core.publisher.FluxPublish.PubSubInner
        public void u() {
            this.d.V1(this);
            this.d.T1();
        }
    }

    public EmitterProcessor(boolean z, int i) {
        if (i >= 1) {
            this.h = z;
            this.g = i;
            s.lazySet(this, q);
        } else {
            throw new IllegalArgumentException("bufferSize must be strictly positive, was: " + i);
        }
    }

    @Deprecated
    public static <E> EmitterProcessor<E> create() {
        return create(Queues.SMALL_BUFFER_SIZE, true);
    }

    public final boolean Q1(EmitterInner<T> emitterInner) {
        FluxPublish.PubSubInner<T>[] pubSubInnerArr;
        FluxPublish.PubSubInner[] pubSubInnerArr2;
        do {
            pubSubInnerArr = this.j;
            if (pubSubInnerArr == FluxPublish.PublishSubscriber.q) {
                return false;
            }
            int length = pubSubInnerArr.length;
            pubSubInnerArr2 = new FluxPublish.PubSubInner[length + 1];
            System.arraycopy(pubSubInnerArr, 0, pubSubInnerArr2, 0, length);
            pubSubInnerArr2[length] = emitterInner;
        } while (!androidx.concurrent.futures.a.a(s, this, pubSubInnerArr, pubSubInnerArr2));
        return true;
    }

    public boolean R1(boolean z, boolean z2) {
        if (this.i == Operators.cancelledSubscription()) {
            if (this.h) {
                W1();
                Queue<T> queue = this.m;
                if (queue != null) {
                    queue.clear();
                }
            }
            return true;
        }
        int i = 0;
        if (z) {
            Throwable th = this.p;
            if (th != null && th != Exceptions.TERMINATED) {
                Queue<T> queue2 = this.m;
                if (queue2 != null) {
                    queue2.clear();
                }
                FluxPublish.PubSubInner<T>[] pubSubInnerArrW1 = W1();
                int length = pubSubInnerArrW1.length;
                while (i < length) {
                    pubSubInnerArrW1[i].a.onError(th);
                    i++;
                }
                return true;
            }
            if (z2) {
                FluxPublish.PubSubInner<T>[] pubSubInnerArrW2 = W1();
                int length2 = pubSubInnerArrW2.length;
                while (i < length2) {
                    pubSubInnerArrW2[i].a.onComplete();
                    i++;
                }
                return true;
            }
        }
        return false;
    }

    public final boolean S1() {
        if (Operators.terminate(r, this)) {
            this.o = true;
            CancellationException cancellationException = new CancellationException("the ManyWithUpstream sink had a Subscription to an upstream which has been manually cancelled");
            if (androidx.concurrent.futures.a.a(v, this, (Object) null, cancellationException)) {
                Queue<T> queue = this.m;
                if (queue != null) {
                    queue.clear();
                }
                for (FluxPublish.PubSubInner<T> pubSubInner : W1()) {
                    pubSubInner.a.onError(cancellationException);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x000c A[SYNTHETIC] */
    public final void T1() {
        int i;
        T tPoll;
        long j;
        T tPoll2;
        if (u.getAndIncrement(this) != 0) {
            return;
        }
        int iAddAndGet = 1;
        while (true) {
            boolean z = this.o;
            Queue<T> queue = this.m;
            boolean z2 = queue == null || queue.isEmpty();
            if (R1(z, z2)) {
                return;
            }
            FluxPublish.PubSubInner<T>[] pubSubInnerArr = this.j;
            if (pubSubInnerArr == q || z2) {
                i = iAddAndGet;
                if (this.n == 1) {
                    this.o = true;
                    if (R1(true, z2)) {
                        return;
                    }
                }
                iAddAndGet = u.addAndGet(this, -i);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                int length = pubSubInnerArr.length;
                int length2 = pubSubInnerArr.length;
                long jMin = Long.MAX_VALUE;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length2) {
                    int i4 = iAddAndGet;
                    long j2 = pubSubInnerArr[i2].b;
                    if (j2 >= 0) {
                        jMin = Math.min(jMin, j2);
                    } else {
                        i3++;
                    }
                    i2++;
                    iAddAndGet = i4;
                }
                i = iAddAndGet;
                if (length == i3) {
                    try {
                        tPoll = queue.poll();
                    } catch (Throwable th) {
                        Exceptions.addThrowable(v, this, Operators.onOperatorError(this.i, th, currentContext()));
                        z = true;
                        tPoll = null;
                    }
                    if (R1(z, tPoll == null)) {
                        return;
                    }
                    if (this.n != 1) {
                        this.i.request(1L);
                    }
                } else {
                    boolean z3 = z2;
                    int i5 = 0;
                    while (true) {
                        j = i5;
                        if (j >= jMin || i3 == Integer.MIN_VALUE) {
                            break;
                        }
                        boolean z4 = this.o;
                        try {
                            tPoll2 = queue.poll();
                        } catch (Throwable th2) {
                            Exceptions.addThrowable(v, this, Operators.onOperatorError(this.i, th2, currentContext()));
                            z4 = true;
                            tPoll2 = null;
                        }
                        boolean z5 = tPoll2 == null;
                        if (R1(z4, z5)) {
                            return;
                        }
                        if (z5) {
                            if (this.n == 1) {
                                this.o = true;
                                R1(true, true);
                            }
                            z3 = z5;
                            break;
                        }
                        for (FluxPublish.PubSubInner<T> pubSubInner : pubSubInnerArr) {
                            pubSubInner.a.onNext(tPoll2);
                            if (Operators.s(FluxPublish.PubSubInner.c, pubSubInner, 1L) == Long.MIN_VALUE) {
                                i3 = Queues.CAPACITY_UNSURE;
                            }
                        }
                        i5++;
                        z3 = z5;
                    }
                    if (i5 != 0 && this.n != 1) {
                        this.i.request(j);
                    }
                    if (jMin == 0 || z3) {
                        iAddAndGet = u.addAndGet(this, -i);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                }
                iAddAndGet = i;
            }
        }
    }

    public final boolean U1() {
        return this.i == Operators.cancelledSubscription() && this.o && (this.p instanceof CancellationException);
    }

    public final void V1(FluxPublish.PubSubInner<T> pubSubInner) {
        FluxPublish.PubSubInner<T>[] pubSubInnerArr;
        FluxPublish.PubSubInner[] pubSubInnerArr2;
        do {
            pubSubInnerArr = this.j;
            if (pubSubInnerArr == FluxPublish.PublishSubscriber.q || pubSubInnerArr == q) {
                return;
            }
            int length = pubSubInnerArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (pubSubInnerArr[i] == pubSubInner) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                pubSubInnerArr2 = q;
            } else {
                FluxPublish.PubSubInner[] pubSubInnerArr3 = new FluxPublish.PubSubInner[length - 1];
                System.arraycopy(pubSubInnerArr, 0, pubSubInnerArr3, 0, i);
                System.arraycopy(pubSubInnerArr, i + 1, pubSubInnerArr3, i, (length - i) - 1);
                pubSubInnerArr2 = pubSubInnerArr3;
            }
        } while (!androidx.concurrent.futures.a.a(s, this, pubSubInnerArr, pubSubInnerArr2));
        if (this.h && pubSubInnerArr2 == q && Operators.terminate(r, this) && u.getAndIncrement(this) == 0) {
            W1();
            Queue<T> queue = this.m;
            if (queue != null) {
                queue.clear();
            }
        }
    }

    public FluxPublish.PubSubInner<T>[] W1() {
        return s.getAndSet(this, FluxPublish.PublishSubscriber.q);
    }

    @Override // reactor.core.publisher.FluxProcessor, reactor.core.CoreSubscriber
    public Context currentContext() {
        return Operators.o(this.j);
    }

    @Override // reactor.core.publisher.Sinks.Many
    public int currentSubscriberCount() {
        return this.j.length;
    }

    @Override // reactor.core.publisher.FluxProcessor
    public long downstreamCount() {
        return this.j.length;
    }

    @Override // reactor.core.publisher.InternalManySink, reactor.core.publisher.Sinks.Many
    public /* bridge */ /* synthetic */ void emitComplete(Sinks.EmitFailureHandler emitFailureHandler) {
        super.emitComplete(emitFailureHandler);
    }

    @Override // reactor.core.publisher.InternalManySink, reactor.core.publisher.Sinks.Many
    public /* bridge */ /* synthetic */ void emitError(Throwable th, Sinks.EmitFailureHandler emitFailureHandler) {
        super.emitError(th, emitFailureHandler);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // reactor.core.publisher.InternalManySink, reactor.core.publisher.Sinks.Many
    public /* bridge */ /* synthetic */ void emitNext(Object obj, Sinks.EmitFailureHandler emitFailureHandler) {
        super.emitNext(obj, emitFailureHandler);
    }

    @Override // reactor.core.publisher.FluxProcessor
    public final int getBufferSize() {
        return this.g;
    }

    @Override // reactor.core.publisher.FluxProcessor
    @Nullable
    public Throwable getError() {
        return this.p;
    }

    public int getPending() {
        Queue<T> queue = this.m;
        if (queue != null) {
            return queue.size();
        }
        return 0;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.g;
    }

    @Override // reactor.core.publisher.FluxProcessor, reactor.core.Scannable
    public Stream<? extends Scannable> inners() {
        return Stream.of((Object[]) this.j);
    }

    public boolean isCancelled() {
        return Operators.cancelledSubscription() == this.i;
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        return isTerminated() || isCancelled();
    }

    @Override // reactor.core.publisher.FluxProcessor
    public boolean isIdentityProcessor() {
        return true;
    }

    @Override // reactor.core.publisher.FluxProcessor
    public boolean isTerminated() {
        return this.o && getPending() == 0;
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
        if (this.n == 2) {
            T1();
        } else {
            emitNext(t2, Sinks.EmitFailureHandler.FAIL_FAST);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (Operators.setOnce(r, this, subscription)) {
            if (subscription instanceof Fuseable.QueueSubscription) {
                Fuseable.QueueSubscription queueSubscription = (Fuseable.QueueSubscription) subscription;
                int iRequestFusion = queueSubscription.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.n = iRequestFusion;
                    this.m = queueSubscription;
                    T1();
                    return;
                } else if (iRequestFusion == 2) {
                    this.n = iRequestFusion;
                    this.m = queueSubscription;
                    subscription.request(Operators.v(this.g));
                    return;
                }
            }
            this.m = (Queue) Queues.get(this.g).get();
            subscription.request(Operators.v(this.g));
        }
    }

    @Override // reactor.core.publisher.FluxProcessor, reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.i;
        }
        if (attr == Scannable.Attr.BUFFERED) {
            return Integer.valueOf(getPending());
        }
        if (attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(isCancelled());
        }
        return attr == Scannable.Attr.PREFETCH ? Integer.valueOf(getPrefetch()) : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        Objects.requireNonNull(coreSubscriber, "subscribe");
        EmitterInner<T> emitterInner = new EmitterInner<>(coreSubscriber, this);
        coreSubscriber.onSubscribe(emitterInner);
        if (emitterInner.isCancelled()) {
            return;
        }
        if (Q1(emitterInner)) {
            if (emitterInner.isCancelled()) {
                V1(emitterInner);
            }
            T1();
        } else {
            Throwable th = this.p;
            if (th != null) {
                emitterInner.a.onError(th);
            } else {
                emitterInner.a.onComplete();
            }
        }
    }

    @Override // reactor.core.publisher.Sinks.ManyWithUpstream
    public Disposable subscribeTo(Publisher<? extends T> publisher) {
        EmitterDisposable emitterDisposable = new EmitterDisposable(this);
        if (!androidx.concurrent.futures.a.a(t, this, (Object) null, emitterDisposable)) {
            throw new IllegalStateException("A Sinks.ManyWithUpstream must be subscribed to a source only once");
        }
        publisher.subscribe(this);
        return emitterDisposable;
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Sinks.EmitResult tryEmitComplete() {
        if (this.o) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        this.o = true;
        T1();
        return Sinks.EmitResult.OK;
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Sinks.EmitResult tryEmitError(Throwable th) {
        Objects.requireNonNull(th, "onError");
        if (this.o) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        if (!Exceptions.addThrowable(v, this, th)) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        this.o = true;
        T1();
        return Sinks.EmitResult.OK;
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Sinks.EmitResult tryEmitNext(T t2) {
        if (this.o) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        Objects.requireNonNull(t2, "onNext");
        Queue<T> queue = this.m;
        if (queue == null) {
            if (!Operators.setOnce(r, this, Operators.emptySubscription())) {
                while (!isCancelled()) {
                    queue = this.m;
                    if (queue != null) {
                    }
                }
                return Sinks.EmitResult.FAIL_CANCELLED;
            }
            queue = (Queue) Queues.get(this.g).get();
            this.m = queue;
        }
        if (!queue.offer(t2)) {
            return this.j == q ? Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER : Sinks.EmitResult.FAIL_OVERFLOW;
        }
        T1();
        return Sinks.EmitResult.OK;
    }

    @Deprecated
    public static <E> EmitterProcessor<E> create(boolean z) {
        return create(Queues.SMALL_BUFFER_SIZE, z);
    }

    @Deprecated
    public static <E> EmitterProcessor<E> create(int i) {
        return create(i, true);
    }

    @Deprecated
    public static <E> EmitterProcessor<E> create(int i, boolean z) {
        return new EmitterProcessor<>(z, i);
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Flux<T> asFlux() {
        return this;
    }
}
