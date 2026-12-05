package reactor.core.publisher;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxBuffer<T, C extends Collection<? super T>> extends InternalFluxOperator<T, C> {
    public final int h;
    public final int i;
    public final Supplier<C> j;

    public static final class BufferExactSubscriber<T, C extends Collection<? super T>> implements InnerOperator<T, C> {
        public final CoreSubscriber<? super C> a;
        public final Supplier<C> b;
        public final int c;
        public C d;
        public Subscription e;
        public boolean f;

        public BufferExactSubscriber(CoreSubscriber<? super C> coreSubscriber, int i, Supplier<C> supplier) {
            this.a = coreSubscriber;
            this.c = i;
            this.b = supplier;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super C> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.e.cancel();
            Operators.onDiscardMultiple(this.d, this.a.currentContext());
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            C c = this.d;
            if (c != null && !c.isEmpty()) {
                this.a.onNext(c);
            }
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f) {
                Operators.onErrorDropped(th, this.a.currentContext());
                return;
            }
            this.f = true;
            this.a.onError(th);
            Operators.onDiscardMultiple(this.d, this.a.currentContext());
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.f) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            C c = this.d;
            if (c == null) {
                try {
                    C c2 = this.b.get();
                    Objects.requireNonNull(c2, "The bufferSupplier returned a null buffer");
                    c = c2;
                    this.d = c;
                } catch (Throwable th) {
                    Context contextCurrentContext = this.a.currentContext();
                    onError(Operators.onOperatorError(this.e, th, t, contextCurrentContext));
                    Operators.onDiscard(t, contextCurrentContext);
                    return;
                }
            }
            c.add(t);
            if (c.size() == this.c) {
                this.d = null;
                this.a.onNext(c);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.e, subscription)) {
                this.e = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                this.e.request(Operators.multiplyCap(j, this.c));
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.f);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                C c = this.d;
                return Integer.valueOf(c != null ? c.size() : 0);
            }
            if (attr == Scannable.Attr.CAPACITY) {
                return Integer.valueOf(this.c);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.c);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public static final class BufferOverlappingSubscriber<T, C extends Collection<? super T>> extends ArrayDeque<C> implements BooleanSupplier, InnerOperator<T, C> {
        public static final AtomicIntegerFieldUpdater<BufferOverlappingSubscriber> a = AtomicIntegerFieldUpdater.newUpdater(BufferOverlappingSubscriber.class, "once");
        public static final AtomicLongFieldUpdater<BufferOverlappingSubscriber> b = AtomicLongFieldUpdater.newUpdater(BufferOverlappingSubscriber.class, "requested");
        final CoreSubscriber<? super C> actual;
        final Supplier<C> bufferSupplier;
        volatile boolean cancelled;
        boolean done;
        long index;
        volatile int once;
        long produced;
        volatile long requested;
        Subscription s;
        final int size;
        final int skip;

        public BufferOverlappingSubscriber(CoreSubscriber<? super C> coreSubscriber, int i, int i2, Supplier<C> supplier) {
            this.actual = coreSubscriber;
            this.size = i;
            this.skip = i2;
            this.bufferSupplier = supplier;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super C> actual() {
            return this.actual;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.cancelled = true;
            this.s.cancel();
            clear();
        }

        @Override // java.util.ArrayDeque, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            Context contextCurrentContext = this.actual.currentContext();
            Iterator<C> it = iterator();
            while (it.hasNext()) {
                Operators.onDiscardMultiple(it.next(), contextCurrentContext);
            }
            super.clear();
        }

        @Override // java.util.function.BooleanSupplier
        public boolean getAsBoolean() {
            return this.cancelled;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            long j = this.produced;
            if (j != 0) {
                Operators.produced(b, this, j);
            }
            DrainUtils.a(this.actual, this, b, this, this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.done) {
                Operators.onErrorDropped(th, this.actual.currentContext());
                return;
            }
            this.done = true;
            clear();
            this.actual.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            long j = this.index;
            if (j % ((long) this.skip) == 0) {
                try {
                    C c = this.bufferSupplier.get();
                    Objects.requireNonNull(c, "The bufferSupplier returned a null buffer");
                    offer(c);
                } catch (Throwable th) {
                    Context contextCurrentContext = this.actual.currentContext();
                    onError(Operators.onOperatorError(this.s, th, t, contextCurrentContext));
                    Operators.onDiscard(t, contextCurrentContext);
                    return;
                }
            }
            C cPeek = peek();
            if (cPeek != null && cPeek.size() + 1 == this.size) {
                poll();
                cPeek.add(t);
                this.actual.onNext(cPeek);
                this.produced++;
            }
            Iterator<C> it = iterator();
            while (it.hasNext()) {
                it.next().add(t);
            }
            this.index = j + 1;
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
            if (Operators.validate(j) && !DrainUtils.c(j, this.actual, this, b, this, this)) {
                if (this.once != 0 || !a.compareAndSet(this, 0, 1)) {
                    this.s.request(Operators.multiplyCap(this.skip, j));
                } else {
                    this.s.request(Operators.addCap(this.size, Operators.multiplyCap(this.skip, j - 1)));
                }
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.done);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.cancelled);
            }
            if (attr == Scannable.Attr.CAPACITY) {
                return Integer.valueOf(size() * this.size);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(stream().mapToInt(new h1()).sum());
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.requested);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public static final class BufferSkipSubscriber<T, C extends Collection<? super T>> implements InnerOperator<T, C> {
        public static final AtomicIntegerFieldUpdater<BufferSkipSubscriber> k = AtomicIntegerFieldUpdater.newUpdater(BufferSkipSubscriber.class, "j");
        public final CoreSubscriber<? super C> a;
        public final Context b;
        public final Supplier<C> c;
        public final int d;
        public final int e;
        public C f;
        public Subscription g;
        public boolean h;
        public long i;
        public volatile int j;

        public BufferSkipSubscriber(CoreSubscriber<? super C> coreSubscriber, int i, int i2, Supplier<C> supplier) {
            this.a = coreSubscriber;
            this.b = coreSubscriber.currentContext();
            this.d = i;
            this.e = i2;
            this.c = supplier;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super C> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.g.cancel();
            Operators.onDiscardMultiple(this.f, this.b);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.h) {
                return;
            }
            this.h = true;
            C c = this.f;
            this.f = null;
            if (c != null) {
                this.a.onNext(c);
            }
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.h) {
                Operators.onErrorDropped(th, this.b);
                return;
            }
            this.h = true;
            C c = this.f;
            this.f = null;
            this.a.onError(th);
            Operators.onDiscardMultiple(c, this.b);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.h) {
                Operators.onNextDropped(t, this.b);
                return;
            }
            C c = this.f;
            long j = this.i;
            if (j % ((long) this.e) == 0) {
                try {
                    C c2 = this.c.get();
                    Objects.requireNonNull(c2, "The bufferSupplier returned a null buffer");
                    c = c2;
                    this.f = c;
                } catch (Throwable th) {
                    onError(Operators.onOperatorError(this.g, th, t, this.b));
                    Operators.onDiscard(t, this.b);
                    return;
                }
            }
            if (c != null) {
                c.add(t);
                if (c.size() == this.d) {
                    this.f = null;
                    this.a.onNext(c);
                }
            } else {
                Operators.onDiscard(t, this.b);
            }
            this.i = j + 1;
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.g, subscription)) {
                this.g = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                if (this.j != 0 || !k.compareAndSet(this, 0, 1)) {
                    this.g.request(Operators.multiplyCap(this.e, j));
                    return;
                }
                this.g.request(Operators.addCap(Operators.multiplyCap(j, this.d), Operators.multiplyCap(this.e - this.d, j - 1)));
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.h);
            }
            if (attr == Scannable.Attr.CAPACITY) {
                return Integer.valueOf(this.d);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                C c = this.f;
                return Integer.valueOf(c != null ? c.size() : 0);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.d);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxBuffer(Flux<? extends T> flux, int i, Supplier<C> supplier) {
        this(flux, i, i, supplier);
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super C> coreSubscriber) {
        int i = this.h;
        int i2 = this.i;
        if (i == i2) {
            return new BufferExactSubscriber(coreSubscriber, i, this.j);
        }
        return i2 > i ? new BufferSkipSubscriber(coreSubscriber, this.h, this.i, this.j) : new BufferOverlappingSubscriber(coreSubscriber, this.h, this.i, this.j);
    }

    public FluxBuffer(Flux<? extends T> flux, int i, int i2, Supplier<C> supplier) {
        super(flux);
        if (i <= 0) {
            throw new IllegalArgumentException("size > 0 required but it was " + i);
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("skip > 0 required but it was " + i2);
        }
        this.h = i;
        this.i = i2;
        Objects.requireNonNull(supplier, "bufferSupplier");
        this.j = supplier;
    }
}
