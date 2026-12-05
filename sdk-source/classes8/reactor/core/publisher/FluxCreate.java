package reactor.core.publisher;

import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxCreate<T> extends Flux<T> implements SourceProducer<T> {
    public final Consumer<? super FluxSink<T>> g;
    public final FluxSink.OverflowStrategy h;
    public final CreateMode i;

    /* JADX INFO: renamed from: reactor.core.publisher.FluxCreate$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FluxSink.OverflowStrategy.values().length];
            a = iArr;
            try {
                iArr[FluxSink.OverflowStrategy.IGNORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[FluxSink.OverflowStrategy.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[FluxSink.OverflowStrategy.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[FluxSink.OverflowStrategy.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class BufferAsyncSink<T> extends BaseSink<T> {
        public static final AtomicIntegerFieldUpdater<BufferAsyncSink> g = AtomicIntegerFieldUpdater.newUpdater(BufferAsyncSink.class, "wip");
        volatile boolean done;
        Throwable error;
        final Queue<T> queue;
        volatile int wip;

        public BufferAsyncSink(CoreSubscriber<? super T> coreSubscriber, int i) {
            super(coreSubscriber);
            this.queue = (Queue) Queues.unbounded(i).get();
        }

        @Override // reactor.core.publisher.FluxCreate.BaseSink
        public void O() {
            T();
        }

        @Override // reactor.core.publisher.FluxCreate.BaseSink
        public void R() {
            T();
        }

        public void T() {
            if (g.getAndIncrement(this) != 0) {
                return;
            }
            CoreSubscriber<? super T> coreSubscriber = this.actual;
            Queue<T> queue = this.queue;
            while (true) {
                long jRequestedFromDownstream = requestedFromDownstream();
                long j = 0;
                while (j != jRequestedFromDownstream) {
                    if (isCancelled()) {
                        Operators.onDiscardQueueWithClear(queue, this.ctx, null);
                        if (g.decrementAndGet(this) == 0) {
                            return;
                        }
                    } else {
                        boolean z = this.done;
                        T tPoll = queue.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            Throwable th = this.error;
                            if (th != null) {
                                super.error(th);
                                return;
                            } else {
                                super.complete();
                                return;
                            }
                        }
                        if (z2) {
                            break;
                        }
                        coreSubscriber.onNext(tPoll);
                        j++;
                    }
                }
                if (j == jRequestedFromDownstream) {
                    if (isCancelled()) {
                        Operators.onDiscardQueueWithClear(queue, this.ctx, null);
                        if (g.decrementAndGet(this) == 0) {
                            return;
                        }
                    } else {
                        boolean z3 = this.done;
                        boolean zIsEmpty = queue.isEmpty();
                        if (z3 && zIsEmpty) {
                            Throwable th2 = this.error;
                            if (th2 != null) {
                                super.error(th2);
                                return;
                            } else {
                                super.complete();
                                return;
                            }
                        }
                    }
                }
                if (j != 0) {
                    BaseSink.S(this, j);
                }
                if (g.decrementAndGet(this) == 0) {
                    return;
                }
            }
        }

        @Override // reactor.core.publisher.FluxCreate.BaseSink, reactor.core.publisher.FluxSink
        public void complete() {
            this.done = true;
            T();
        }

        @Override // reactor.core.publisher.FluxCreate.BaseSink, reactor.core.publisher.FluxSink
        public void error(Throwable th) {
            this.error = th;
            this.done = true;
            T();
        }

        @Override // reactor.core.publisher.FluxSink
        public FluxSink<T> next(T t) {
            this.queue.offer(t);
            T();
            return this;
        }

        @Override // reactor.core.publisher.FluxCreate.BaseSink, reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.queue.size());
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.done);
            }
            return attr == Scannable.Attr.ERROR ? this.error : super.scanUnsafe(attr);
        }

        @Override // reactor.core.publisher.FluxCreate.BaseSink, java.util.concurrent.atomic.AtomicBoolean
        public String toString() {
            return "FluxSink(" + FluxSink.OverflowStrategy.BUFFER + ")";
        }
    }

    public enum CreateMode {
        PUSH_ONLY,
        PUSH_PULL
    }

    public static final class ErrorAsyncSink<T> extends NoOverflowBaseAsyncSink<T> {
        public ErrorAsyncSink(CoreSubscriber<? super T> coreSubscriber) {
            super(coreSubscriber);
        }

        @Override // reactor.core.publisher.FluxCreate.NoOverflowBaseAsyncSink
        public void T() {
            error(Exceptions.failWithOverflow());
        }

        @Override // reactor.core.publisher.FluxCreate.BaseSink, java.util.concurrent.atomic.AtomicBoolean
        public String toString() {
            return "FluxSink(" + FluxSink.OverflowStrategy.ERROR + ")";
        }
    }

    public static final class IgnoreSink<T> extends BaseSink<T> {
        public IgnoreSink(CoreSubscriber<? super T> coreSubscriber) {
            super(coreSubscriber);
        }

        @Override // reactor.core.publisher.FluxSink
        public FluxSink<T> next(T t) {
            long j;
            long j2;
            if (L()) {
                Operators.onNextDropped(t, this.ctx);
                return this;
            }
            if (isCancelled()) {
                Operators.onDiscard(t, this.ctx);
                return this;
            }
            this.actual.onNext(t);
            do {
                j = this.requested;
                j2 = Long.MAX_VALUE & j;
                if (j2 == 0) {
                    break;
                }
            } while (!BaseSink.e.compareAndSet(this, j, (Long.MIN_VALUE & j) | (j2 - 1)));
            return this;
        }

        @Override // reactor.core.publisher.FluxCreate.BaseSink, java.util.concurrent.atomic.AtomicBoolean
        public String toString() {
            return "FluxSink(" + FluxSink.OverflowStrategy.IGNORE + ")";
        }
    }

    public static final class LatestAsyncSink<T> extends BaseSink<T> {
        public static final AtomicIntegerFieldUpdater<LatestAsyncSink> g = AtomicIntegerFieldUpdater.newUpdater(LatestAsyncSink.class, "wip");
        volatile boolean done;
        Throwable error;
        final AtomicReference<T> queue;
        volatile int wip;

        public LatestAsyncSink(CoreSubscriber<? super T> coreSubscriber) {
            super(coreSubscriber);
            this.queue = new AtomicReference<>();
        }

        @Override // reactor.core.publisher.FluxCreate.BaseSink
        public void O() {
            T();
        }

        @Override // reactor.core.publisher.FluxCreate.BaseSink
        public void R() {
            T();
        }

        public void T() {
            if (g.getAndIncrement(this) != 0) {
                return;
            }
            CoreSubscriber<? super T> coreSubscriber = this.actual;
            AtomicReference<T> atomicReference = this.queue;
            while (true) {
                long jRequestedFromDownstream = requestedFromDownstream();
                long j = 0;
                while (true) {
                    if (j == jRequestedFromDownstream) {
                        break;
                    }
                    if (isCancelled()) {
                        Operators.onDiscard(atomicReference.getAndSet(null), this.ctx);
                        if (g.decrementAndGet(this) == 0) {
                            return;
                        }
                    } else {
                        boolean z = this.done;
                        T andSet = atomicReference.getAndSet(null);
                        boolean z2 = andSet == null;
                        if (z && z2) {
                            Throwable th = this.error;
                            if (th != null) {
                                super.error(th);
                                return;
                            } else {
                                super.complete();
                                return;
                            }
                        }
                        if (z2) {
                            break;
                        }
                        coreSubscriber.onNext(andSet);
                        j++;
                    }
                }
                if (j == jRequestedFromDownstream) {
                    if (isCancelled()) {
                        Operators.onDiscard(atomicReference.getAndSet(null), this.ctx);
                        if (g.decrementAndGet(this) == 0) {
                            return;
                        }
                    } else {
                        boolean z3 = this.done;
                        boolean z4 = atomicReference.get() == null;
                        if (z3 && z4) {
                            Throwable th2 = this.error;
                            if (th2 != null) {
                                super.error(th2);
                                return;
                            } else {
                                super.complete();
                                return;
                            }
                        }
                    }
                }
                if (j != 0) {
                    BaseSink.S(this, j);
                }
                if (g.decrementAndGet(this) == 0) {
                    return;
                }
            }
        }

        @Override // reactor.core.publisher.FluxCreate.BaseSink, reactor.core.publisher.FluxSink
        public void complete() {
            this.done = true;
            T();
        }

        @Override // reactor.core.publisher.FluxCreate.BaseSink, reactor.core.publisher.FluxSink
        public void error(Throwable th) {
            this.error = th;
            this.done = true;
            T();
        }

        @Override // reactor.core.publisher.FluxSink
        public FluxSink<T> next(T t) {
            Operators.onDiscard(this.queue.getAndSet(t), this.ctx);
            T();
            return this;
        }

        @Override // reactor.core.publisher.FluxCreate.BaseSink, reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.queue.get() == null ? 0 : 1);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.done);
            }
            return attr == Scannable.Attr.ERROR ? this.error : super.scanUnsafe(attr);
        }

        @Override // reactor.core.publisher.FluxCreate.BaseSink, java.util.concurrent.atomic.AtomicBoolean
        public String toString() {
            return "FluxSink(" + FluxSink.OverflowStrategy.LATEST + ")";
        }
    }

    public static abstract class NoOverflowBaseAsyncSink<T> extends BaseSink<T> {
        public NoOverflowBaseAsyncSink(CoreSubscriber<? super T> coreSubscriber) {
            super(coreSubscriber);
        }

        public abstract void T();

        @Override // reactor.core.publisher.FluxSink
        public final FluxSink<T> next(T t) {
            if (L()) {
                Operators.onNextDropped(t, this.ctx);
                return this;
            }
            if (requestedFromDownstream() != 0) {
                this.actual.onNext(t);
                BaseSink.S(this, 1L);
            } else {
                T();
                Operators.onDiscard(t, this.ctx);
            }
            return this;
        }
    }

    public static class SerializeOnRequestSink<T> implements FluxSink<T>, Scannable {
        public final BaseSink<T> a;
        public SerializedFluxSink<T> b;
        public FluxSink<T> c;

        public SerializeOnRequestSink(BaseSink<T> baseSink) {
            this.a = baseSink;
            this.c = baseSink;
        }

        @Override // reactor.core.publisher.FluxSink
        public void complete() {
            this.c.complete();
        }

        @Override // reactor.core.publisher.FluxSink
        public ContextView contextView() {
            return this.c.contextView();
        }

        @Override // reactor.core.publisher.FluxSink
        @Deprecated
        public Context currentContext() {
            return this.c.currentContext();
        }

        @Override // reactor.core.publisher.FluxSink
        public void error(Throwable th) {
            this.c.error(th);
        }

        @Override // reactor.core.publisher.FluxSink
        public boolean isCancelled() {
            return this.c.isCancelled();
        }

        @Override // reactor.core.publisher.FluxSink
        public FluxSink<T> next(T t) {
            this.c.next(t);
            SerializedFluxSink<T> serializedFluxSink = this.b;
            return serializedFluxSink == null ? this : serializedFluxSink;
        }

        @Override // reactor.core.publisher.FluxSink
        public FluxSink<T> onCancel(Disposable disposable) {
            this.c.onCancel(disposable);
            return this.c;
        }

        @Override // reactor.core.publisher.FluxSink
        public FluxSink<T> onDispose(Disposable disposable) {
            this.c.onDispose(disposable);
            return this;
        }

        @Override // reactor.core.publisher.FluxSink
        public FluxSink<T> onRequest(LongConsumer longConsumer) {
            if (this.b == null) {
                SerializedFluxSink<T> serializedFluxSink = new SerializedFluxSink<>(this.a);
                this.b = serializedFluxSink;
                this.c = serializedFluxSink;
            }
            return this.c.onRequest(longConsumer);
        }

        @Override // reactor.core.publisher.FluxSink
        public long requestedFromDownstream() {
            return this.c.requestedFromDownstream();
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            SerializedFluxSink<T> serializedFluxSink = this.b;
            return serializedFluxSink != null ? serializedFluxSink.scanUnsafe(attr) : this.a.scanUnsafe(attr);
        }

        public String toString() {
            return this.a.toString();
        }
    }

    public static final class SerializedFluxSink<T> implements FluxSink<T>, Scannable {
        public static final AtomicReferenceFieldUpdater<SerializedFluxSink, Throwable> f = AtomicReferenceFieldUpdater.newUpdater(SerializedFluxSink.class, Throwable.class, "b");
        public static final AtomicIntegerFieldUpdater<SerializedFluxSink> g = AtomicIntegerFieldUpdater.newUpdater(SerializedFluxSink.class, "c");
        public final BaseSink<T> a;
        public volatile Throwable b;
        public volatile int c;
        public final Queue<T> d = (Queue) Queues.unboundedMultiproducer().get();
        public volatile boolean e;

        public SerializedFluxSink(BaseSink<T> baseSink) {
            this.a = baseSink;
        }

        public void b() {
            if (g.getAndIncrement(this) == 0) {
                u();
            }
        }

        @Override // reactor.core.publisher.FluxSink
        public void complete() {
            if (this.a.L() || this.e) {
                return;
            }
            this.e = true;
            b();
        }

        @Override // reactor.core.publisher.FluxSink
        public ContextView contextView() {
            return this.a.contextView();
        }

        @Override // reactor.core.publisher.FluxSink
        @Deprecated
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // reactor.core.publisher.FluxSink
        public void error(Throwable th) {
            Objects.requireNonNull(th, "t is null in sink.error(t)");
            if (this.a.L() || this.e) {
                Operators.onOperatorError(th, this.a.currentContext());
                return;
            }
            if (Exceptions.addThrowable(f, this, th)) {
                this.e = true;
                b();
            } else {
                Context contextCurrentContext = this.a.currentContext();
                Operators.onDiscardQueueWithClear(this.d, contextCurrentContext, null);
                Operators.onOperatorError(th, contextCurrentContext);
            }
        }

        @Override // reactor.core.publisher.FluxSink
        public boolean isCancelled() {
            return this.a.isCancelled();
        }

        @Override // reactor.core.publisher.FluxSink
        public FluxSink<T> next(T t) {
            Objects.requireNonNull(t, "t is null in sink.next(t)");
            if (this.a.L() || this.e) {
                Operators.onNextDropped(t, this.a.currentContext());
                return this;
            }
            AtomicIntegerFieldUpdater<SerializedFluxSink> atomicIntegerFieldUpdater = g;
            if (atomicIntegerFieldUpdater.get(this) == 0 && atomicIntegerFieldUpdater.compareAndSet(this, 0, 1)) {
                try {
                    this.a.next(t);
                } catch (Throwable th) {
                    BaseSink<T> baseSink = this.a;
                    Operators.onOperatorError(baseSink, th, t, baseSink.currentContext());
                }
                if (g.decrementAndGet(this) == 0) {
                    return this;
                }
            } else {
                this.d.offer(t);
                if (atomicIntegerFieldUpdater.getAndIncrement(this) != 0) {
                    return this;
                }
            }
            u();
            return this;
        }

        @Override // reactor.core.publisher.FluxSink
        public FluxSink<T> onCancel(Disposable disposable) {
            this.a.onCancel(disposable);
            return this;
        }

        @Override // reactor.core.publisher.FluxSink
        public FluxSink<T> onDispose(Disposable disposable) {
            this.a.onDispose(disposable);
            return this;
        }

        @Override // reactor.core.publisher.FluxSink
        public FluxSink<T> onRequest(LongConsumer longConsumer) {
            this.a.P(longConsumer);
            return this;
        }

        @Override // reactor.core.publisher.FluxSink
        public long requestedFromDownstream() {
            return this.a.requestedFromDownstream();
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.d.size());
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.b;
            }
            return attr == Scannable.Attr.TERMINATED ? Boolean.valueOf(this.e) : this.a.scanUnsafe(attr);
        }

        public String toString() {
            return this.a.toString();
        }

        public void u() {
            Context contextCurrentContext = this.a.currentContext();
            BaseSink<T> baseSink = this.a;
            Queue<T> queue = this.d;
            while (true) {
                if (baseSink.isCancelled()) {
                    Operators.onDiscardQueueWithClear(queue, contextCurrentContext, null);
                    if (g.decrementAndGet(this) == 0) {
                        return;
                    }
                } else {
                    AtomicReferenceFieldUpdater<SerializedFluxSink, Throwable> atomicReferenceFieldUpdater = f;
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        Operators.onDiscardQueueWithClear(queue, contextCurrentContext, null);
                        baseSink.error(Exceptions.terminate(atomicReferenceFieldUpdater, this));
                        return;
                    }
                    boolean z = this.e;
                    T tPoll = queue.poll();
                    boolean z2 = tPoll == null;
                    if (z && z2) {
                        baseSink.complete();
                        return;
                    } else if (!z2) {
                        try {
                            baseSink.next(tPoll);
                        } catch (Throwable th) {
                            Operators.onOperatorError(this.a, th, tPoll, this.a.currentContext());
                        }
                    } else if (g.decrementAndGet(this) == 0) {
                        return;
                    }
                }
            }
        }
    }

    public static final class SinkDisposable implements Disposable {
        public Disposable a;
        public Disposable b;

        public SinkDisposable(@Nullable Disposable disposable, @Nullable Disposable disposable2) {
            this.b = disposable;
            this.a = disposable2;
        }

        public void a() {
            Disposable disposable = this.a;
            if (disposable != null) {
                disposable.dispose();
            }
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            Disposable disposable = this.b;
            if (disposable != null) {
                disposable.dispose();
            }
        }
    }

    public FluxCreate(Consumer<? super FluxSink<T>> consumer, FluxSink.OverflowStrategy overflowStrategy, CreateMode createMode) {
        Objects.requireNonNull(consumer, "source");
        this.g = consumer;
        Objects.requireNonNull(overflowStrategy, "backpressure");
        this.h = overflowStrategy;
        this.i = createMode;
    }

    public static <T> BaseSink<T> O1(CoreSubscriber<? super T> coreSubscriber, FluxSink.OverflowStrategy overflowStrategy) {
        int i = AnonymousClass1.a[overflowStrategy.ordinal()];
        if (i == 1) {
            return new IgnoreSink(coreSubscriber);
        }
        if (i == 2) {
            return new ErrorAsyncSink(coreSubscriber);
        }
        if (i != 3) {
            return i != 4 ? new BufferAsyncSink(coreSubscriber, Queues.SMALL_BUFFER_SIZE) : new LatestAsyncSink(coreSubscriber);
        }
        return new DropAsyncSink(coreSubscriber);
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        BaseSink baseSinkO1 = O1(coreSubscriber, this.h);
        coreSubscriber.onSubscribe(baseSinkO1);
        try {
            this.g.accept(this.i == CreateMode.PUSH_PULL ? new SerializedFluxSink(baseSinkO1) : baseSinkO1);
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            baseSinkO1.error(Operators.onOperatorError(th, coreSubscriber.currentContext()));
        }
    }

    public static abstract class BaseSink<T> extends AtomicBoolean implements FluxSink<T>, InnerProducer<T> {
        public static final Disposable a = OperatorDisposables.a;
        public static final Disposable b = Disposables.disposed();
        public static final LongConsumer c = new LongConsumer() { // from class: reactor.core.publisher.m1
            @Override // java.util.function.LongConsumer
            public final void accept(long j) {
                FluxCreate.BaseSink.M(j);
            }
        };
        public static final AtomicReferenceFieldUpdater<BaseSink, Disposable> d = AtomicReferenceFieldUpdater.newUpdater(BaseSink.class, Disposable.class, "disposable");
        public static final AtomicLongFieldUpdater<BaseSink> e = AtomicLongFieldUpdater.newUpdater(BaseSink.class, "requested");
        public static final AtomicReferenceFieldUpdater<BaseSink, LongConsumer> f = AtomicReferenceFieldUpdater.newUpdater(BaseSink.class, LongConsumer.class, "requestConsumer");
        final CoreSubscriber<? super T> actual;
        final Context ctx;
        volatile Disposable disposable;
        volatile LongConsumer requestConsumer;
        volatile long requested;

        public BaseSink(CoreSubscriber<? super T> coreSubscriber) {
            this.actual = coreSubscriber;
            this.ctx = coreSubscriber.currentContext();
            e.lazySet(this, Long.MIN_VALUE);
        }

        public static <T> long I(BaseSink<T> baseSink, long j) {
            long j2;
            long j3;
            do {
                j2 = baseSink.requested;
                j3 = j2 & Long.MAX_VALUE;
                if (j3 == Long.MAX_VALUE) {
                    return j2;
                }
            } while (!e.compareAndSet(baseSink, j2, Operators.addCap(j3, j) | (Long.MIN_VALUE & j2)));
            return j2;
        }

        public static boolean K(long j) {
            return (j & Long.MIN_VALUE) == 0;
        }

        public static <T> long N(BaseSink<T> baseSink) {
            long j;
            long j2;
            do {
                j = baseSink.requested;
                if (K(j)) {
                    return j;
                }
                j2 = j & Long.MAX_VALUE;
            } while (!e.compareAndSet(baseSink, j, j2));
            return j2;
        }

        public static <T> void S(BaseSink<T> baseSink, long j) {
            long j2;
            long j3;
            do {
                j2 = baseSink.requested;
                j3 = j2 & Long.MAX_VALUE;
                if (j3 == 0 || j3 == Long.MAX_VALUE) {
                    return;
                }
            } while (!e.compareAndSet(baseSink, j2, (Long.MIN_VALUE & j2) | Operators.subOrZero(j3, j)));
        }

        public void J(boolean z) {
            Disposable disposable;
            Disposable andSet;
            Disposable disposable2 = z ? b : a;
            Disposable disposable3 = this.disposable;
            Disposable disposable4 = a;
            if (disposable3 == disposable4 || disposable3 == (disposable = b) || (andSet = d.getAndSet(this, disposable2)) == null || andSet == disposable4 || andSet == disposable) {
                return;
            }
            if (z && (andSet instanceof SinkDisposable)) {
                ((SinkDisposable) andSet).a();
            }
            andSet.dispose();
        }

        public final boolean L() {
            return this.disposable == a;
        }

        public void P(LongConsumer longConsumer) {
            if (!androidx.concurrent.futures.a.a(f, this, (Object) null, longConsumer)) {
                throw new IllegalStateException("A consumer has already been assigned to consume requests");
            }
            long jN = N(this);
            if (jN > 0) {
                longConsumer.accept(jN);
            }
        }

        public void Q(LongConsumer longConsumer) {
            if (!androidx.concurrent.futures.a.a(f, this, (Object) null, c)) {
                throw new IllegalStateException("A consumer has already been assigned to consume requests");
            }
            longConsumer.accept(Long.MAX_VALUE);
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            J(true);
            O();
        }

        @Override // reactor.core.publisher.FluxSink
        public void complete() {
            if (L()) {
                return;
            }
            try {
                this.actual.onComplete();
            } finally {
                J(false);
            }
        }

        @Override // reactor.core.publisher.FluxSink
        public ContextView contextView() {
            return this.actual.currentContext();
        }

        @Override // reactor.core.publisher.FluxSink
        @Deprecated
        public Context currentContext() {
            return this.actual.currentContext();
        }

        @Override // reactor.core.publisher.FluxSink
        public void error(Throwable th) {
            if (L()) {
                Operators.onOperatorError(th, this.ctx);
                return;
            }
            try {
                this.actual.onError(th);
            } finally {
                J(false);
            }
        }

        @Override // reactor.core.publisher.FluxSink
        public final boolean isCancelled() {
            return this.disposable == b;
        }

        @Override // reactor.core.publisher.FluxSink
        public final FluxSink<T> onCancel(Disposable disposable) {
            Objects.requireNonNull(disposable, "onCancel");
            if (!androidx.concurrent.futures.a.a(d, this, (Object) null, new SinkDisposable(null, disposable))) {
                Disposable disposable2 = this.disposable;
                if (disposable2 == b) {
                    disposable.dispose();
                } else if (disposable2 instanceof SinkDisposable) {
                    SinkDisposable sinkDisposable = (SinkDisposable) disposable2;
                    if (sinkDisposable.a == null) {
                        sinkDisposable.a = disposable;
                    } else {
                        disposable.dispose();
                    }
                }
            }
            return this;
        }

        @Override // reactor.core.publisher.FluxSink
        public final FluxSink<T> onDispose(Disposable disposable) {
            Objects.requireNonNull(disposable, "onDispose");
            if (!androidx.concurrent.futures.a.a(d, this, (Object) null, new SinkDisposable(disposable, null))) {
                Disposable disposable2 = this.disposable;
                if (disposable2 == a || disposable2 == b) {
                    disposable.dispose();
                } else if (disposable2 instanceof SinkDisposable) {
                    SinkDisposable sinkDisposable = (SinkDisposable) disposable2;
                    if (sinkDisposable.b == null) {
                        sinkDisposable.b = disposable;
                    } else {
                        disposable.dispose();
                    }
                }
            }
            return this;
        }

        @Override // reactor.core.publisher.FluxSink
        public FluxSink<T> onRequest(LongConsumer longConsumer) {
            Objects.requireNonNull(longConsumer, "onRequest");
            Q(longConsumer);
            return this;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (Operators.validate(j)) {
                if (K(I(this, j))) {
                    LongConsumer longConsumer = this.requestConsumer;
                    if (!isCancelled()) {
                        longConsumer.accept(j);
                    }
                }
                R();
            }
        }

        @Override // reactor.core.publisher.FluxSink
        public long requestedFromDownstream() {
            return this.requested & Long.MAX_VALUE;
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.disposable == a);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.disposable == b);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(requestedFromDownstream());
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.concurrent.atomic.AtomicBoolean
        public String toString() {
            return "FluxSink";
        }

        public void O() {
        }

        public void R() {
        }

        public static /* synthetic */ void M(long j) {
        }
    }

    public static final class DropAsyncSink<T> extends NoOverflowBaseAsyncSink<T> {
        public DropAsyncSink(CoreSubscriber<? super T> coreSubscriber) {
            super(coreSubscriber);
        }

        @Override // reactor.core.publisher.FluxCreate.BaseSink, java.util.concurrent.atomic.AtomicBoolean
        public String toString() {
            return "FluxSink(" + FluxSink.OverflowStrategy.DROP + ")";
        }

        @Override // reactor.core.publisher.FluxCreate.NoOverflowBaseAsyncSink
        public void T() {
        }
    }
}
