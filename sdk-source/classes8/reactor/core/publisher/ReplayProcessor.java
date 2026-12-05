package reactor.core.publisher;

import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.stream.Stream;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@Deprecated
public final class ReplayProcessor<T> extends FluxProcessor<T, T> implements Fuseable, InternalManySink<T> {
    public static final AtomicReferenceFieldUpdater<ReplayProcessor, FluxReplay.ReplaySubscription[]> j = AtomicReferenceFieldUpdater.newUpdater(ReplayProcessor.class, FluxReplay.ReplaySubscription[].class, "i");
    public final FluxReplay.ReplayBuffer<T> g;
    public Subscription h;
    public volatile FluxReplay.ReplaySubscription<T>[] i;

    public static final class ReplayInner<T> implements FluxReplay.ReplaySubscription<T> {
        public static final AtomicIntegerFieldUpdater<ReplayInner> j = AtomicIntegerFieldUpdater.newUpdater(ReplayInner.class, "g");
        public static final AtomicLongFieldUpdater<ReplayInner> k = AtomicLongFieldUpdater.newUpdater(ReplayInner.class, "h");
        public final CoreSubscriber<? super T> a;
        public final ReplayProcessor<T> b;
        public final FluxReplay.ReplayBuffer<T> c;
        public int d;
        public int e;
        public Object f;
        public volatile int g;
        public volatile long h;
        public int i;

        public ReplayInner(CoreSubscriber<? super T> coreSubscriber, ReplayProcessor<T> replayProcessor) {
            this.a = coreSubscriber;
            this.b = replayProcessor;
            this.c = replayProcessor.g;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public int A() {
            return this.i;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public int B() {
            return this.e;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public boolean D() {
            return j.getAndIncrement(this) == 0;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public long E() {
            return this.h;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription, reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (k.getAndSet(this, Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.b.P1(this);
                if (D()) {
                    this.f = null;
                }
            }
        }

        @Override // java.util.Collection
        public void clear() {
            this.c.b(this);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public int index() {
            return this.d;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public boolean isCancelled() {
            return this.h == Long.MIN_VALUE;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.c.c(this);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        @Nullable
        public Object l() {
            return this.f;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public void n(@Nullable Object obj) {
            this.f = obj;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public void o(int i) {
            this.d = i;
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            return this.c.f(this);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            if (Operators.validate(j2)) {
                if (A() == 0) {
                    Operators.g(k, this, j2);
                }
                this.c.e(this);
            }
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.i = 2;
            return 2;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public void s(long j2) {
            k.addAndGet(this, -j2);
        }

        @Override // java.util.Collection
        public int size() {
            return this.c.a(this);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public void t(int i) {
            this.d = i;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public int v(int i) {
            return j.addAndGet(this, -i);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public void z(int i) {
            this.e = i;
        }
    }

    public ReplayProcessor(FluxReplay.ReplayBuffer<T> replayBuffer) {
        this.g = replayBuffer;
        j.lazySet(this, FluxReplay.ReplaySubscriber.k);
    }

    @Deprecated
    public static <T> ReplayProcessor<T> cacheLast() {
        return cacheLastOrDefault(null);
    }

    @Deprecated
    public static <T> ReplayProcessor<T> cacheLastOrDefault(@Nullable T t) {
        ReplayProcessor<T> replayProcessorCreate = create(1);
        if (t != null) {
            replayProcessorCreate.onNext(t);
        }
        return replayProcessorCreate;
    }

    @Deprecated
    public static <E> ReplayProcessor<E> create() {
        return create(Queues.SMALL_BUFFER_SIZE, true);
    }

    @Deprecated
    public static <T> ReplayProcessor<T> createSizeAndTimeout(int i, Duration duration) {
        return createSizeAndTimeout(i, duration, Schedulers.parallel());
    }

    @Deprecated
    public static <T> ReplayProcessor<T> createTimeout(Duration duration) {
        return createTimeout(duration, Schedulers.parallel());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean O1(FluxReplay.ReplaySubscription<T> replaySubscription) {
        FluxReplay.ReplaySubscription<T>[] replaySubscriptionArr;
        ReplayInner[] replayInnerArr;
        do {
            replaySubscriptionArr = this.i;
            if (replaySubscriptionArr == FluxReplay.ReplaySubscriber.l) {
                return false;
            }
            int length = replaySubscriptionArr.length;
            replayInnerArr = new ReplayInner[length + 1];
            System.arraycopy(replaySubscriptionArr, 0, replayInnerArr, 0, length);
            replayInnerArr[length] = replaySubscription;
        } while (!androidx.concurrent.futures.a.a(j, this, replaySubscriptionArr, replayInnerArr));
        return true;
    }

    public void P1(FluxReplay.ReplaySubscription<T> replaySubscription) {
        FluxReplay.ReplaySubscription<T>[] replaySubscriptionArr;
        FluxReplay.ReplaySubscription[] replaySubscriptionArr2;
        do {
            replaySubscriptionArr = this.i;
            if (replaySubscriptionArr == FluxReplay.ReplaySubscriber.l || replaySubscriptionArr == FluxReplay.ReplaySubscriber.k) {
                return;
            }
            int length = replaySubscriptionArr.length;
            for (int i = 0; i < length; i++) {
                if (replaySubscriptionArr[i] == replaySubscription) {
                    if (length == 1) {
                        replaySubscriptionArr2 = FluxReplay.ReplaySubscriber.k;
                    } else {
                        ReplayInner[] replayInnerArr = new ReplayInner[length - 1];
                        System.arraycopy(replaySubscriptionArr, 0, replayInnerArr, 0, i);
                        System.arraycopy(replaySubscriptionArr, i + 1, replayInnerArr, i, (length - i) - 1);
                        replaySubscriptionArr2 = replayInnerArr;
                    }
                }
            }
            return;
        } while (!androidx.concurrent.futures.a.a(j, this, replaySubscriptionArr, replaySubscriptionArr2));
    }

    @Override // reactor.core.publisher.FluxProcessor, reactor.core.CoreSubscriber
    public Context currentContext() {
        return Operators.o(this.i);
    }

    @Override // reactor.core.publisher.Sinks.Many
    public int currentSubscriberCount() {
        return this.i.length;
    }

    @Override // reactor.core.publisher.FluxProcessor
    public long downstreamCount() {
        return this.i.length;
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
    @Nullable
    public Throwable getError() {
        return this.g.getError();
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }

    @Override // reactor.core.publisher.FluxProcessor, reactor.core.Scannable
    public Stream<? extends Scannable> inners() {
        return Stream.of((Object[]) this.i);
    }

    @Override // reactor.core.publisher.FluxProcessor
    public boolean isIdentityProcessor() {
        return true;
    }

    @Override // reactor.core.publisher.FluxProcessor
    public boolean isTerminated() {
        return this.g.isDone();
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
    public void onNext(T t) {
        emitNext(t, Sinks.EmitFailureHandler.FAIL_FAST);
    }

    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (this.g.isDone()) {
            subscription.cancel();
        } else if (Operators.validate(this.h, subscription)) {
            this.h = subscription;
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // reactor.core.publisher.FluxProcessor, reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.h;
        }
        return attr == Scannable.Attr.CAPACITY ? Integer.valueOf(this.g.d()) : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        Objects.requireNonNull(coreSubscriber, "subscribe");
        ReplayInner replayInner = new ReplayInner(coreSubscriber, this);
        coreSubscriber.onSubscribe(replayInner);
        if (O1(replayInner) && replayInner.isCancelled()) {
            P1(replayInner);
        } else {
            this.g.e(replayInner);
        }
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Sinks.EmitResult tryEmitComplete() {
        FluxReplay.ReplayBuffer<T> replayBuffer = this.g;
        if (replayBuffer.isDone()) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        replayBuffer.onComplete();
        for (FluxReplay.ReplaySubscription<T> replaySubscription : j.getAndSet(this, FluxReplay.ReplaySubscriber.l)) {
            replayBuffer.e(replaySubscription);
        }
        return Sinks.EmitResult.OK;
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Sinks.EmitResult tryEmitError(Throwable th) {
        FluxReplay.ReplayBuffer<T> replayBuffer = this.g;
        if (replayBuffer.isDone()) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        replayBuffer.onError(th);
        for (FluxReplay.ReplaySubscription<T> replaySubscription : j.getAndSet(this, FluxReplay.ReplaySubscriber.l)) {
            replayBuffer.e(replaySubscription);
        }
        return Sinks.EmitResult.OK;
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Sinks.EmitResult tryEmitNext(T t) {
        FluxReplay.ReplayBuffer<T> replayBuffer = this.g;
        if (replayBuffer.isDone()) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        replayBuffer.add(t);
        for (FluxReplay.ReplaySubscription<T> replaySubscription : this.i) {
            replayBuffer.e(replaySubscription);
        }
        return Sinks.EmitResult.OK;
    }

    @Deprecated
    public static <E> ReplayProcessor<E> create(int i) {
        return create(i, false);
    }

    @Deprecated
    public static <T> ReplayProcessor<T> createSizeAndTimeout(int i, Duration duration, Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        if (i > 0) {
            return new ReplayProcessor<>(new FluxReplay.SizeAndTimeBoundReplayBuffer(i, duration.toNanos(), scheduler));
        }
        throw new IllegalArgumentException("size > 0 required but it was " + i);
    }

    @Deprecated
    public static <T> ReplayProcessor<T> createTimeout(Duration duration, Scheduler scheduler) {
        return createSizeAndTimeout(Integer.MAX_VALUE, duration, scheduler);
    }

    @Deprecated
    public static <E> ReplayProcessor<E> create(int i, boolean z) {
        FluxReplay.ReplayBuffer sizeBoundReplayBuffer;
        if (z) {
            sizeBoundReplayBuffer = new FluxReplay.UnboundedReplayBuffer(i);
        } else {
            sizeBoundReplayBuffer = new FluxReplay.SizeBoundReplayBuffer(i);
        }
        return new ReplayProcessor<>(sizeBoundReplayBuffer);
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Flux<T> asFlux() {
        return this;
    }
}
