package reactor.core.publisher;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.BooleanSupplier;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxMaterialize<T> extends InternalFluxOperator<T, Signal<T>> {

    public static final class MaterializeSubscriber<T> extends AbstractQueue<Signal<T>> implements InnerOperator<T, Signal<T>>, BooleanSupplier {
        public static final AtomicLongFieldUpdater<MaterializeSubscriber> h = AtomicLongFieldUpdater.newUpdater(MaterializeSubscriber.class, "e");
        public static final Signal i = new ImmutableSignal(Context.empty(), SignalType.ON_NEXT, null, null, null);
        public final CoreSubscriber<? super Signal<T>> a;
        public final Context b;
        public Signal<T> c;
        public volatile boolean d;
        public volatile long e;
        public long f;
        public Subscription g;

        public MaterializeSubscriber(CoreSubscriber<? super Signal<T>> coreSubscriber) {
            this.a = coreSubscriber;
            this.b = coreSubscriber.currentContext();
        }

        @Override // java.util.Queue
        @Nullable
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public Signal<T> poll() {
            Signal<T> signal;
            Signal<T> signal2 = this.c;
            if (signal2 == null || signal2 == (signal = i)) {
                return null;
            }
            this.c = signal;
            return signal2;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super Signal<T>> actual() {
            return this.a;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean offer(Signal<T> signal) {
            throw new UnsupportedOperationException();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.g.cancel();
        }

        @Override // reactor.core.publisher.InnerOperator, reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.b;
        }

        @Override // java.util.function.BooleanSupplier
        public boolean getAsBoolean() {
            return this.d;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Signal<T>> iterator() {
            throw new UnsupportedOperationException();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.c != null) {
                return;
            }
            this.c = Signal.complete(this.b);
            long j = this.f;
            if (j != 0) {
                Operators.addCap(h, this, -j);
            }
            DrainUtils.a(this.a, this, h, this, this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.c != null) {
                Operators.onErrorDropped(th, this.b);
                return;
            }
            this.c = Signal.error(th, this.b);
            long j = this.f;
            if (j != 0) {
                Operators.addCap(h, this, -j);
            }
            DrainUtils.a(this.a, this, h, this, this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.c != null) {
                Operators.onNextDropped(t, this.b);
            } else {
                this.f++;
                this.a.onNext(Signal.next(t, this.b));
            }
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
            if (!Operators.validate(j) || DrainUtils.c(j, this.a, this, h, this, this)) {
                return;
            }
            this.g.request(j);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.c != null);
            }
            if (attr == Scannable.Attr.ERROR) {
                Signal<T> signal = this.c;
                if (signal != null) {
                    return signal.getThrowable();
                }
                return null;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(getAsBoolean());
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.e);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(size());
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            Signal<T> signal = this.c;
            return (signal == null || signal == i) ? 0 : 1;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "MaterializeSubscriber";
        }

        @Override // java.util.Queue
        @Nullable
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Signal<T> peek() {
            Signal<T> signal = i;
            Signal<T> signal2 = this.c;
            if (signal == signal2) {
                return null;
            }
            return signal2;
        }
    }

    public FluxMaterialize(Flux<T> flux) {
        super(flux);
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super Signal<T>> coreSubscriber) {
        return new MaterializeSubscriber(coreSubscriber);
    }
}
