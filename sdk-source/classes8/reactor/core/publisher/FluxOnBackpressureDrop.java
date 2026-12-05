package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.Consumer;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxOnBackpressureDrop<T> extends InternalFluxOperator<T, T> {
    public static final Consumer<Object> i = new Consumer() { // from class: reactor.core.publisher.b2
        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            FluxOnBackpressureDrop.P1(obj);
        }
    };
    public final Consumer<? super T> h;

    public static final class DropSubscriber<T> implements InnerOperator<T, T> {
        public static final AtomicLongFieldUpdater<DropSubscriber> g = AtomicLongFieldUpdater.newUpdater(DropSubscriber.class, "e");
        public final CoreSubscriber<? super T> a;
        public final Context b;
        public final Consumer<? super T> c;
        public Subscription d;
        public volatile long e;
        public boolean f;

        public DropSubscriber(CoreSubscriber<? super T> coreSubscriber, Consumer<? super T> consumer) {
            this.a = coreSubscriber;
            this.b = coreSubscriber.currentContext();
            this.c = consumer;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.f = true;
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.f) {
                try {
                    this.c.accept(t);
                } catch (Throwable th) {
                    Operators.onErrorDropped(th, this.b);
                }
                Operators.onDiscard(t, this.b);
                return;
            }
            long j = this.e;
            if (j != 0) {
                this.a.onNext(t);
                if (j != Long.MAX_VALUE) {
                    Operators.produced(g, this, 1L);
                    return;
                }
                return;
            }
            try {
                this.c.accept(t);
            } catch (Throwable th2) {
                onError(Operators.onOperatorError(this.d, th2, t, this.b));
            }
            Operators.onDiscard(t, this.b);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.d, subscription)) {
                this.d = subscription;
                this.a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(g, this, j);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.e);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.f);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxOnBackpressureDrop(Flux<? extends T> flux) {
        super(flux);
        this.h = i;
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
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new DropSubscriber(coreSubscriber, this.h);
    }

    public FluxOnBackpressureDrop(Flux<? extends T> flux, Consumer<? super T> consumer) {
        super(flux);
        Objects.requireNonNull(consumer, "onDrop");
        this.h = consumer;
    }

    public static /* synthetic */ void P1(Object obj) {
    }
}
