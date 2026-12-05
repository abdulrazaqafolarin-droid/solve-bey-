package reactor.core.publisher;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import java.util.function.Supplier;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxMapSignal<T, R> extends InternalFluxOperator<T, R> {
    public final Function<? super T, ? extends R> h;
    public final Function<? super Throwable, ? extends R> i;
    public final Supplier<? extends R> j;

    public static final class FluxMapSignalSubscriber<T, R> extends AbstractQueue<R> implements InnerOperator<T, R>, BooleanSupplier {
        public static final AtomicLongFieldUpdater<FluxMapSignalSubscriber> k = AtomicLongFieldUpdater.newUpdater(FluxMapSignalSubscriber.class, "h");
        public final CoreSubscriber<? super R> a;
        public final Function<? super T, ? extends R> b;
        public final Function<? super Throwable, ? extends R> c;
        public final Supplier<? extends R> d;
        public boolean e;
        public Subscription f;
        public R g;
        public volatile long h;
        public volatile boolean i;
        public long j;

        public FluxMapSignalSubscriber(CoreSubscriber<? super R> coreSubscriber, @Nullable Function<? super T, ? extends R> function, @Nullable Function<? super Throwable, ? extends R> function2, @Nullable Supplier<? extends R> supplier) {
            this.a = coreSubscriber;
            this.b = function;
            this.c = function2;
            this.d = supplier;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super R> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.i = true;
            this.f.cancel();
        }

        @Override // java.util.function.BooleanSupplier
        public boolean getAsBoolean() {
            return this.i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<R> iterator() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Queue
        public boolean offer(R r) {
            throw new UnsupportedOperationException();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            Supplier<? extends R> supplier = this.d;
            if (supplier == null) {
                this.a.onComplete();
                return;
            }
            try {
                R r = supplier.get();
                if (r == null) {
                    throw new NullPointerException("The mapper [" + this.d.getClass().getName() + "] returned a null value.");
                }
                this.g = r;
                long j = this.j;
                if (j != 0) {
                    Operators.addCap(k, this, -j);
                }
                DrainUtils.a(this.a, this, k, this, this);
            } catch (Throwable th) {
                this.e = true;
                CoreSubscriber<? super R> coreSubscriber = this.a;
                coreSubscriber.onError(Operators.onOperatorError(this.f, th, coreSubscriber.currentContext()));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e) {
                Operators.onErrorDropped(th, this.a.currentContext());
                return;
            }
            this.e = true;
            Function<? super Throwable, ? extends R> function = this.c;
            if (function == null) {
                this.a.onError(th);
                return;
            }
            try {
                R rApply = function.apply(th);
                if (rApply == null) {
                    throw new NullPointerException("The mapper [" + this.c.getClass().getName() + "] returned a null value.");
                }
                this.g = rApply;
                long j = this.j;
                if (j != 0) {
                    Operators.addCap(k, this, -j);
                }
                DrainUtils.a(this.a, this, k, this, this);
            } catch (Throwable th2) {
                this.e = true;
                CoreSubscriber<? super R> coreSubscriber = this.a;
                coreSubscriber.onError(Operators.onOperatorError(this.f, th2, th, coreSubscriber.currentContext()));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            Function<? super T, ? extends R> function = this.b;
            if (function == null) {
                return;
            }
            try {
                R rApply = function.apply(t);
                if (rApply != null) {
                    this.j++;
                    this.a.onNext(rApply);
                } else {
                    throw new NullPointerException("The mapper [" + this.b.getClass().getName() + "] returned a null value.");
                }
            } catch (Throwable th) {
                this.e = true;
                CoreSubscriber<? super R> coreSubscriber = this.a;
                coreSubscriber.onError(Operators.onOperatorError(this.f, th, t, coreSubscriber.currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.f, subscription)) {
                this.f = subscription;
                this.a.onSubscribe(this);
                if (this.b == null) {
                    subscription.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // java.util.Queue
        @Nullable
        public R peek() {
            return this.g;
        }

        @Override // java.util.Queue
        @Nullable
        public R poll() {
            R r = this.g;
            if (r == null) {
                return null;
            }
            this.g = null;
            return r;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (!Operators.validate(j) || DrainUtils.c(j, this.a, this, k, this, this)) {
                return;
            }
            this.f.request(j);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.f;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.e);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(getAsBoolean());
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.h);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(size());
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.g == null ? 0 : 1;
        }
    }

    public FluxMapSignal(Flux<? extends T> flux, @Nullable Function<? super T, ? extends R> function, @Nullable Function<? super Throwable, ? extends R> function2, @Nullable Supplier<? extends R> supplier) {
        super(flux);
        if (function == null && function2 == null && supplier == null) {
            throw new IllegalArgumentException("Map Signal needs at least one valid mapper");
        }
        this.h = function;
        this.i = function2;
        this.j = supplier;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        return new FluxMapSignalSubscriber(coreSubscriber, this.h, this.i, this.j);
    }
}
