package reactor.core.publisher;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxWindow<T> extends InternalFluxOperator<T, Flux<T>> {
    public final int h;
    public final int i;
    public final Supplier<? extends Queue<T>> j;
    public final Supplier<? extends Queue<Sinks.Many<T>>> k;

    public static final class WindowExactSubscriber<T> implements Disposable, InnerOperator<T, Flux<T>> {
        public static final AtomicIntegerFieldUpdater<WindowExactSubscriber> j = AtomicIntegerFieldUpdater.newUpdater(WindowExactSubscriber.class, "d");
        public static final AtomicIntegerFieldUpdater<WindowExactSubscriber> k = AtomicIntegerFieldUpdater.newUpdater(WindowExactSubscriber.class, "e");
        public final CoreSubscriber<? super Flux<T>> a;
        public final Supplier<? extends Queue<T>> b;
        public final int c;
        public volatile int d;
        public volatile int e;
        public int f;
        public Subscription g;
        public Sinks.Many<T> h;
        public boolean i;

        public WindowExactSubscriber(CoreSubscriber<? super Flux<T>> coreSubscriber, int i, Supplier<? extends Queue<T>> supplier) {
            this.a = coreSubscriber;
            this.c = i;
            this.b = supplier;
            k.lazySet(this, 1);
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super Flux<T>> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (j.compareAndSet(this, 0, 1)) {
                dispose();
            }
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            if (k.decrementAndGet(this) == 0) {
                this.g.cancel();
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of(Scannable.from(this.h));
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return this.d == 1 || this.i;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.i) {
                return;
            }
            this.i = true;
            Sinks.Many<T> many = this.h;
            if (many != null) {
                this.h = null;
                many.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
            }
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.i) {
                Operators.onErrorDropped(th, this.a.currentContext());
                return;
            }
            this.i = true;
            Sinks.Many<T> many = this.h;
            if (many != null) {
                this.h = null;
                many.emitError(th, Sinks.EmitFailureHandler.FAIL_FAST);
            }
            this.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.i) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            int i = this.f;
            Sinks.Many<T> manyOnBackpressureBuffer = this.h;
            if (this.d == 0 && i == 0) {
                k.getAndIncrement(this);
                manyOnBackpressureBuffer = Sinks.unsafe().many().unicast().onBackpressureBuffer(this.b.get(), this);
                this.h = manyOnBackpressureBuffer;
                this.a.onNext(manyOnBackpressureBuffer.asFlux());
            }
            int i2 = i + 1;
            Sinks.EmitFailureHandler emitFailureHandler = Sinks.EmitFailureHandler.FAIL_FAST;
            manyOnBackpressureBuffer.emitNext(t, emitFailureHandler);
            if (i2 != this.c) {
                this.f = i2;
                return;
            }
            this.f = 0;
            this.h = null;
            manyOnBackpressureBuffer.emitComplete(emitFailureHandler);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.g, subscription)) {
                this.g = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            if (Operators.validate(j2)) {
                this.g.request(Operators.multiplyCap(this.c, j2));
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.d == 1);
            }
            if (attr == Scannable.Attr.CAPACITY) {
                return Integer.valueOf(this.c);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.i);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public static final class WindowOverlapSubscriber<T> extends ArrayDeque<Sinks.Many<T>> implements Disposable, InnerOperator<T, Flux<T>> {
        public static final AtomicIntegerFieldUpdater<WindowOverlapSubscriber> a = AtomicIntegerFieldUpdater.newUpdater(WindowOverlapSubscriber.class, "cancelled");
        public static final AtomicIntegerFieldUpdater<WindowOverlapSubscriber> b = AtomicIntegerFieldUpdater.newUpdater(WindowOverlapSubscriber.class, "windowCount");
        public static final AtomicIntegerFieldUpdater<WindowOverlapSubscriber> c = AtomicIntegerFieldUpdater.newUpdater(WindowOverlapSubscriber.class, "firstRequest");
        public static final AtomicLongFieldUpdater<WindowOverlapSubscriber> d = AtomicLongFieldUpdater.newUpdater(WindowOverlapSubscriber.class, "requested");
        public static final AtomicIntegerFieldUpdater<WindowOverlapSubscriber> e = AtomicIntegerFieldUpdater.newUpdater(WindowOverlapSubscriber.class, "wip");
        final CoreSubscriber<? super Flux<T>> actual;
        volatile int cancelled;
        volatile boolean done;
        Throwable error;
        volatile int firstRequest;
        int index;
        final Supplier<? extends Queue<T>> processorQueueSupplier;
        int produced;
        final Queue<Sinks.Many<T>> queue;
        volatile long requested;
        Subscription s;
        final int size;
        final int skip;
        volatile int windowCount;
        volatile int wip;

        public WindowOverlapSubscriber(CoreSubscriber<? super Flux<T>> coreSubscriber, int i, int i2, Supplier<? extends Queue<T>> supplier, Queue<Sinks.Many<T>> queue) {
            this.actual = coreSubscriber;
            this.size = i;
            this.skip = i2;
            this.processorQueueSupplier = supplier;
            b.lazySet(this, 1);
            this.queue = queue;
        }

        public boolean H(boolean z, boolean z2, Subscriber<?> subscriber, Queue<?> queue) {
            if (this.cancelled == 1) {
                queue.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.error;
            if (th != null) {
                queue.clear();
                subscriber.onError(th);
                return true;
            }
            if (!z2) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        public void I() {
            if (e.getAndIncrement(this) != 0) {
                return;
            }
            CoreSubscriber<? super Flux<T>> coreSubscriber = this.actual;
            Queue<Sinks.Many<T>> queue = this.queue;
            int iAddAndGet = 1;
            do {
                long j = this.requested;
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.done;
                    Sinks.Many<T> manyPoll = queue.poll();
                    boolean z2 = manyPoll == null;
                    if (H(z, z2, coreSubscriber, queue)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    coreSubscriber.onNext(manyPoll.asFlux());
                    j2++;
                }
                if (j2 == j && H(this.done, queue.isEmpty(), coreSubscriber, queue)) {
                    return;
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    d.addAndGet(this, -j2);
                }
                iAddAndGet = e.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super Flux<T>> actual() {
            return this.actual;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (a.compareAndSet(this, 0, 1)) {
                dispose();
            }
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            if (b.decrementAndGet(this) == 0) {
                this.s.cancel();
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of(toArray()).map(new reactor.core.e());
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return this.cancelled == 1 || this.done;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            Iterator<Sinks.Many<T>> it = iterator();
            while (it.hasNext()) {
                it.next().emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
            }
            clear();
            I();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.done) {
                Operators.onErrorDropped(th, this.actual.currentContext());
                return;
            }
            this.done = true;
            Iterator<Sinks.Many<T>> it = iterator();
            while (it.hasNext()) {
                it.next().emitError(th, Sinks.EmitFailureHandler.FAIL_FAST);
            }
            clear();
            this.error = th;
            I();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            int i = this.index;
            if (i == 0 && this.cancelled == 0) {
                b.getAndIncrement(this);
                Sinks.Many<T> manyOnBackpressureBuffer = Sinks.unsafe().many().unicast().onBackpressureBuffer(this.processorQueueSupplier.get(), this);
                offer(manyOnBackpressureBuffer);
                this.queue.offer(manyOnBackpressureBuffer);
                I();
            }
            int i2 = i + 1;
            Iterator<Sinks.Many<T>> it = iterator();
            while (it.hasNext()) {
                it.next().emitNext(t, Sinks.EmitFailureHandler.FAIL_FAST);
            }
            int i3 = this.produced + 1;
            if (i3 == this.size) {
                this.produced = i3 - this.skip;
                Sinks.Many<T> manyPoll = poll();
                if (manyPoll != null) {
                    manyPoll.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                }
            } else {
                this.produced = i3;
            }
            if (i2 == this.skip) {
                this.index = 0;
            } else {
                this.index = i2;
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.s, subscription)) {
                this.s = subscription;
                this.actual.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(d, this, j);
                if (this.firstRequest == 0 && c.compareAndSet(this, 0, 1)) {
                    this.s.request(Operators.addCap(this.size, Operators.multiplyCap(this.skip, j - 1)));
                } else {
                    this.s.request(Operators.multiplyCap(this.skip, j));
                }
                I();
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.cancelled == 1);
            }
            if (attr == Scannable.Attr.CAPACITY) {
                return Integer.valueOf(this.size);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.done);
            }
            if (attr == Scannable.Attr.LARGE_BUFFERED) {
                return Long.valueOf(((long) this.queue.size()) + ((long) size()));
            }
            if (attr == Scannable.Attr.BUFFERED) {
                long size = ((long) this.queue.size()) + ((long) size());
                return size < 2147483647L ? Integer.valueOf((int) size) : Integer.valueOf(Queues.CAPACITY_UNSURE);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.requested);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public static final class WindowSkipSubscriber<T> implements Disposable, InnerOperator<T, Flux<T>> {
        public static final AtomicIntegerFieldUpdater<WindowSkipSubscriber> m = AtomicIntegerFieldUpdater.newUpdater(WindowSkipSubscriber.class, "f");
        public static final AtomicIntegerFieldUpdater<WindowSkipSubscriber> n = AtomicIntegerFieldUpdater.newUpdater(WindowSkipSubscriber.class, "g");
        public static final AtomicIntegerFieldUpdater<WindowSkipSubscriber> o = AtomicIntegerFieldUpdater.newUpdater(WindowSkipSubscriber.class, "h");
        public final CoreSubscriber<? super Flux<T>> a;
        public final Context b;
        public final Supplier<? extends Queue<T>> c;
        public final int d;
        public final int e;
        public volatile int f;
        public volatile int g;
        public volatile int h;
        public int i;
        public Subscription j;
        public Sinks.Many<T> k;
        public boolean l;

        public WindowSkipSubscriber(CoreSubscriber<? super Flux<T>> coreSubscriber, int i, int i2, Supplier<? extends Queue<T>> supplier) {
            this.a = coreSubscriber;
            this.b = coreSubscriber.currentContext();
            this.d = i;
            this.e = i2;
            this.c = supplier;
            n.lazySet(this, 1);
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super Flux<T>> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (m.compareAndSet(this, 0, 1)) {
                dispose();
            }
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            if (n.decrementAndGet(this) == 0) {
                this.j.cancel();
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of(Scannable.from(this.k));
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return this.f == 1 || this.l;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.l) {
                return;
            }
            this.l = true;
            Sinks.Many<T> many = this.k;
            if (many != null) {
                this.k = null;
                many.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
            }
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.l) {
                Operators.onErrorDropped(th, this.b);
                return;
            }
            this.l = true;
            Sinks.Many<T> many = this.k;
            if (many != null) {
                this.k = null;
                many.emitError(th, Sinks.EmitFailureHandler.FAIL_FAST);
            }
            this.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.l) {
                Operators.onNextDropped(t, this.b);
                return;
            }
            int i = this.i;
            Sinks.Many<T> manyOnBackpressureBuffer = this.k;
            if (i == 0) {
                n.getAndIncrement(this);
                manyOnBackpressureBuffer = Sinks.unsafe().many().unicast().onBackpressureBuffer(this.c.get(), this);
                this.k = manyOnBackpressureBuffer;
                this.a.onNext(manyOnBackpressureBuffer.asFlux());
            }
            int i2 = i + 1;
            if (manyOnBackpressureBuffer != null) {
                manyOnBackpressureBuffer.emitNext(t, Sinks.EmitFailureHandler.FAIL_FAST);
            } else {
                Operators.onDiscard(t, this.b);
            }
            if (i2 == this.d) {
                this.k = null;
                if (manyOnBackpressureBuffer != null) {
                    manyOnBackpressureBuffer.emitComplete(Sinks.EmitFailureHandler.FAIL_FAST);
                }
            }
            if (i2 == this.e) {
                this.i = 0;
            } else {
                this.i = i2;
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.j, subscription)) {
                this.j = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                if (this.h == 0 && o.compareAndSet(this, 0, 1)) {
                    this.j.request(Operators.addCap(Operators.multiplyCap(this.d, j), Operators.multiplyCap(this.e - this.d, j - 1)));
                } else {
                    this.j.request(Operators.multiplyCap(this.e, j));
                }
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.j;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.f == 1);
            }
            if (attr == Scannable.Attr.CAPACITY) {
                return Integer.valueOf(this.d);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.l);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxWindow(Flux<? extends T> flux, int i, Supplier<? extends Queue<T>> supplier) {
        super(flux);
        if (i <= 0) {
            throw new IllegalArgumentException("size > 0 required but it was " + i);
        }
        this.h = i;
        this.i = i;
        Objects.requireNonNull(supplier, "processorQueueSupplier");
        this.j = supplier;
        this.k = null;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super Flux<T>> coreSubscriber) {
        int i = this.i;
        int i2 = this.h;
        if (i == i2) {
            return new WindowExactSubscriber(coreSubscriber, this.h, this.j);
        }
        return i > i2 ? new WindowSkipSubscriber(coreSubscriber, this.h, this.i, this.j) : new WindowOverlapSubscriber(coreSubscriber, this.h, this.i, this.j, this.k.get());
    }

    public FluxWindow(Flux<? extends T> flux, int i, int i2, Supplier<? extends Queue<T>> supplier, Supplier<? extends Queue<Sinks.Many<T>>> supplier2) {
        super(flux);
        if (i <= 0) {
            throw new IllegalArgumentException("size > 0 required but it was " + i);
        }
        if (i2 > 0) {
            this.h = i;
            this.i = i2;
            Objects.requireNonNull(supplier, "processorQueueSupplier");
            this.j = supplier;
            Objects.requireNonNull(supplier2, "overflowQueueSupplier");
            this.k = supplier2;
            return;
        }
        throw new IllegalArgumentException("skip > 0 required but it was " + i2);
    }
}
