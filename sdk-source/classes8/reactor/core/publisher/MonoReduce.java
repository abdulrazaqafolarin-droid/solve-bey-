package reactor.core.publisher;

import java.util.Objects;
import java.util.function.BiFunction;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoReduce<T> extends MonoFromFluxOperator<T, T> implements Fuseable {
    public final BiFunction<T, T, T> d;

    public static final class ReduceSubscriber<T> extends Operators.MonoSubscriber<T, T> {
        public final BiFunction<T, T, T> c;
        public Subscription d;
        public boolean e;

        public ReduceSubscriber(CoreSubscriber<? super T> coreSubscriber, BiFunction<T, T, T> biFunction) {
            super(coreSubscriber);
            this.c = biFunction;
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
            O o = this.value;
            if (o != 0) {
                complete(o);
            } else {
                this.actual.onComplete();
            }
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
            if (this.e) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            O o = this.value;
            if (o == 0) {
                setValue(t);
                return;
            }
            try {
                T tApply = this.c.apply((T) o, t);
                Objects.requireNonNull(tApply, "The aggregator returned a null value");
                setValue(tApply);
            } catch (Throwable th) {
                this.e = true;
                Context contextCurrentContext = this.actual.currentContext();
                Operators.onDiscard(t, contextCurrentContext);
                Operators.onDiscard(this.value, contextCurrentContext);
                this.value = null;
                CoreSubscriber<? super O> coreSubscriber = this.actual;
                coreSubscriber.onError(Operators.onOperatorError(this.d, th, t, coreSubscriber.currentContext()));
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
    }

    public MonoReduce(Flux<? extends T> flux, BiFunction<T, T, T> biFunction) {
        super(flux);
        Objects.requireNonNull(biFunction, "aggregator");
        this.d = biFunction;
    }

    @Override // reactor.core.publisher.MonoFromFluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new ReduceSubscriber(coreSubscriber, this.d);
    }
}
