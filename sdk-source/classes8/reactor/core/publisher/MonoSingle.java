package reactor.core.publisher;

import java.util.NoSuchElementException;
import java.util.Objects;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoSingle<T> extends MonoFromFluxOperator<T, T> {
    public final T d;
    public final boolean e;

    public static final class SingleSubscriber<T> extends Operators.MonoInnerProducerBase<T> implements InnerConsumer<T> {

        @Nullable
        public final T e;
        public final boolean f;
        public Subscription g;
        public int h;
        public boolean i;

        public SingleSubscriber(CoreSubscriber<? super T> coreSubscriber, @Nullable T t, boolean z) {
            super(coreSubscriber);
            this.e = t;
            this.f = z;
        }

        @Override // reactor.core.publisher.Operators.MonoInnerProducerBase
        public void H() {
            this.g.cancel();
        }

        @Override // reactor.core.publisher.Operators.MonoInnerProducerBase
        public void J(long j) {
            this.g.request(Long.MAX_VALUE);
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return actual().currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.i) {
                return;
            }
            this.i = true;
            int i = this.h;
            if (i != 0) {
                if (i == 1) {
                    complete();
                }
            } else {
                if (this.f) {
                    actual().onComplete();
                    return;
                }
                T t = this.e;
                if (t != null) {
                    complete(t);
                } else {
                    actual().onError(Operators.onOperatorError(this, new NoSuchElementException("Source was empty"), actual().currentContext()));
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.i) {
                Operators.onErrorDropped(th, actual().currentContext());
                return;
            }
            this.i = true;
            u();
            actual().onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (isCancelled()) {
                b(t);
                return;
            }
            if (this.i) {
                Operators.onNextDropped(t, actual().currentContext());
                return;
            }
            int i = this.h + 1;
            this.h = i;
            if (i <= 1) {
                O(t);
                return;
            }
            b(t);
            cancel();
            onError(new IndexOutOfBoundsException("Source emitted more than one item"));
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.g, subscription)) {
                this.g = subscription;
                actual().onSubscribe(this);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoInnerProducerBase, reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.i);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public MonoSingle(Flux<? extends T> flux) {
        super(flux);
        this.d = null;
        this.e = false;
    }

    @Override // reactor.core.publisher.MonoFromFluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new SingleSubscriber(coreSubscriber, this.d, this.e);
    }

    public MonoSingle(Flux<? extends T> flux, @Nullable T t, boolean z) {
        super(flux);
        if (!z) {
            Objects.requireNonNull(t, "defaultValue");
        }
        this.d = t;
        this.e = z;
    }
}
