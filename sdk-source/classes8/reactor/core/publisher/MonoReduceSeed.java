package reactor.core.publisher;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoReduceSeed<T, R> extends MonoFromFluxOperator<T, R> implements Fuseable {
    public final Supplier<R> d;
    public final BiFunction<R, ? super T, R> e;

    public MonoReduceSeed(Flux<? extends T> flux, Supplier<R> supplier, BiFunction<R, ? super T, R> biFunction) {
        super(flux);
        Objects.requireNonNull(supplier, "initialSupplier");
        this.d = supplier;
        Objects.requireNonNull(biFunction, "accumulator");
        this.e = biFunction;
    }

    @Override // reactor.core.publisher.MonoFromFluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        R r = this.d.get();
        Objects.requireNonNull(r, "The initial value supplied is null");
        return new ReduceSeedSubscriber(coreSubscriber, this.e, r);
    }

    public static final class ReduceSeedSubscriber<T, R> extends Operators.MonoSubscriber<T, R> {
        public final BiFunction<R, ? super T, R> c;
        public Subscription d;
        public boolean e;

        /* JADX WARN: Multi-variable type inference failed */
        public ReduceSeedSubscriber(CoreSubscriber<? super R> coreSubscriber, BiFunction<R, ? super T, R> biFunction, R r) {
            super(coreSubscriber);
            this.c = biFunction;
            this.value = r;
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.d.cancel();
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            complete(this.value);
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e) {
                Operators.onErrorDropped(th, this.actual.currentContext());
                return;
            }
            this.e = true;
            discard(this.value);
            this.value = null;
            this.actual.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onNext(T t) {
            O o = this.value;
            if (o == 0) {
                Operators.onDiscard(t, this.actual.currentContext());
                return;
            }
            try {
                R rApply = this.c.apply((R) o, (Object) t);
                Objects.requireNonNull(rApply, "The accumulator returned a null value");
                if (Operators.MonoSubscriber.b.get(this) != 4) {
                    this.value = rApply;
                } else {
                    discard(rApply);
                    this.value = null;
                }
            } catch (Throwable th) {
                onError(Operators.onOperatorError(this, th, t, this.actual.currentContext()));
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.d, subscription)) {
                this.d = subscription;
                this.actual.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.e);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber
        public void setValue(R r) {
        }
    }
}
