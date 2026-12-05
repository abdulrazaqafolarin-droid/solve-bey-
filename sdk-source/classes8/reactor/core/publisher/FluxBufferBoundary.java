package reactor.core.publisher;

import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxBufferBoundary<T, U, C extends Collection<? super T>> extends InternalFluxOperator<T, C> {
    public final Publisher<U> h;
    public final Supplier<C> i;

    public static final class BufferBoundaryMain<T, U, C extends Collection<? super T>> implements InnerOperator<T, C> {
        public static final AtomicReferenceFieldUpdater<BufferBoundaryMain, Subscription> h = AtomicReferenceFieldUpdater.newUpdater(BufferBoundaryMain.class, Subscription.class, "f");
        public static final AtomicLongFieldUpdater<BufferBoundaryMain> i = AtomicLongFieldUpdater.newUpdater(BufferBoundaryMain.class, "g");
        public final Supplier<C> a;
        public final CoreSubscriber<? super C> b;
        public final Context c;
        public final BufferBoundaryOther<U> d = new BufferBoundaryOther<>(this);
        public C e;
        public volatile Subscription f;
        public volatile long g;

        public BufferBoundaryMain(CoreSubscriber<? super C> coreSubscriber, C c, Supplier<C> supplier) {
            this.b = coreSubscriber;
            this.c = coreSubscriber.currentContext();
            this.e = c;
            this.a = supplier;
        }

        public void H(Throwable th) {
            C c;
            Subscription andSet = h.getAndSet(this, Operators.cancelledSubscription());
            if (andSet == Operators.cancelledSubscription()) {
                Operators.onErrorDropped(th, this.c);
                return;
            }
            synchronized (this) {
                c = this.e;
                this.e = null;
            }
            if (andSet != null) {
                andSet.cancel();
            }
            this.b.onError(th);
            Operators.onDiscardMultiple(c, this.c);
        }

        public void I() {
            C c;
            try {
                C c2 = this.a.get();
                Objects.requireNonNull(c2, "The bufferSupplier returned a null buffer");
                C c3 = c2;
                synchronized (this) {
                    c = this.e;
                    this.e = c3;
                }
                if (c == null || c.isEmpty()) {
                    return;
                }
                b(c);
            } catch (Throwable th) {
                H(Operators.onOperatorError(this.d, th, this.c));
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super C> actual() {
            return this.b;
        }

        public boolean b(C c) {
            long j = this.g;
            if (j == 0) {
                this.b.onError(Operators.onOperatorError(this, Exceptions.failWithOverflow(), c, this.c));
                Operators.onDiscardMultiple(c, this.c);
                return false;
            }
            this.b.onNext(c);
            if (j == Long.MAX_VALUE) {
                return true;
            }
            i.decrementAndGet(this);
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Operators.terminate(h, this);
            Operators.onDiscardMultiple(this.e, this.c);
            this.d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            C c;
            if (Operators.terminate(h, this)) {
                synchronized (this) {
                    c = this.e;
                    this.e = null;
                }
                this.d.cancel();
                if (c.isEmpty()) {
                    this.b.onComplete();
                } else if (b(c)) {
                    this.b.onComplete();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            C c;
            if (!Operators.terminate(h, this)) {
                Operators.onErrorDropped(th, this.c);
                return;
            }
            synchronized (this) {
                c = this.e;
                this.e = null;
            }
            this.d.cancel();
            this.b.onError(th);
            Operators.onDiscardMultiple(c, this.c);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            synchronized (this) {
                try {
                    C c = this.e;
                    if (c != null) {
                        c.add(t);
                    } else {
                        Operators.onNextDropped(t, this.c);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(h, this, subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(i, this, j);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.f;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.f == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.CAPACITY) {
                C c = this.e;
                return Integer.valueOf(c != null ? c.size() : 0);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.g);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u() {
            C c;
            Subscription andSet = h.getAndSet(this, Operators.cancelledSubscription());
            if (andSet != Operators.cancelledSubscription()) {
                synchronized (this) {
                    c = this.e;
                    this.e = null;
                }
                if (andSet != null) {
                    andSet.cancel();
                }
                if (c == null || c.isEmpty()) {
                    this.b.onComplete();
                } else if (b(c)) {
                    this.b.onComplete();
                }
            }
        }
    }

    public static final class BufferBoundaryOther<U> extends Operators.DeferredSubscription implements InnerConsumer<U> {
        public final BufferBoundaryMain<?, U, ?> d;

        public BufferBoundaryOther(BufferBoundaryMain<?, U, ?> bufferBoundaryMain) {
            this.d = bufferBoundaryMain;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.d.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.d.u();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.d.H(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(U u) {
            this.d.I();
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (set(subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.publisher.Operators.DeferredSubscription, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.ACTUAL) {
                return this.d;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxBufferBoundary(Flux<? extends T> flux, Publisher<U> publisher, Supplier<C> supplier) {
        super(flux);
        Objects.requireNonNull(publisher, "other");
        this.h = publisher;
        Objects.requireNonNull(supplier, "bufferSupplier");
        this.i = supplier;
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
    public CoreSubscriber<? super T> u(CoreSubscriber<? super C> coreSubscriber) {
        C c = this.i.get();
        Objects.requireNonNull(c, "The bufferSupplier returned a null buffer");
        BufferBoundaryMain bufferBoundaryMain = new BufferBoundaryMain(this.source instanceof FluxInterval ? coreSubscriber : Operators.serialize(coreSubscriber), c, this.i);
        coreSubscriber.onSubscribe(bufferBoundaryMain);
        this.h.subscribe(bufferBoundaryMain.d);
        return bufferBoundaryMain;
    }
}
