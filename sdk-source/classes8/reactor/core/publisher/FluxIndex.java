package reactor.core.publisher;

import java.util.Objects;
import java.util.function.BiFunction;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxIndex<T, I> extends InternalFluxOperator<T, I> {
    public final BiFunction<? super Long, ? super T, ? extends I> h;

    public static final class IndexConditionalSubscriber<T, I> implements InnerOperator<T, I>, Fuseable.ConditionalSubscriber<T> {
        public final Fuseable.ConditionalSubscriber<? super I> a;
        public final BiFunction<? super Long, ? super T, ? extends I> b;
        public Subscription c;
        public boolean d;
        public long e;

        public IndexConditionalSubscriber(Fuseable.ConditionalSubscriber<? super I> conditionalSubscriber, BiFunction<? super Long, ? super T, ? extends I> biFunction) {
            this.a = conditionalSubscriber;
            this.b = biFunction;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super I> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.c.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.d) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.d = true;
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.d) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            long j = this.e;
            try {
                I iApply = this.b.apply(Long.valueOf(j), t);
                this.e = j + 1;
                this.a.onNext(iApply);
            } catch (Throwable th) {
                onError(Operators.onOperatorError(this.c, th, t, this.a.currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.c, subscription)) {
                this.c = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.c.request(j);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.d);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.d) {
                Operators.onNextDropped(t, this.a.currentContext());
                return true;
            }
            long j = this.e;
            try {
                I iApply = this.b.apply(Long.valueOf(j), t);
                this.e = j + 1;
                return this.a.tryOnNext(iApply);
            } catch (Throwable th) {
                onError(Operators.onOperatorError(this.c, th, t, this.a.currentContext()));
                return true;
            }
        }
    }

    public static final class IndexSubscriber<T, I> implements InnerOperator<T, I> {
        public final CoreSubscriber<? super I> a;
        public final BiFunction<? super Long, ? super T, ? extends I> b;
        public boolean c;
        public Subscription d;
        public long e = 0;

        public IndexSubscriber(CoreSubscriber<? super I> coreSubscriber, BiFunction<? super Long, ? super T, ? extends I> biFunction) {
            this.a = coreSubscriber;
            this.b = biFunction;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super I> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.c) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.c = true;
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.c) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            long j = this.e;
            try {
                I iApply = this.b.apply(Long.valueOf(j), t);
                this.e = j + 1;
                this.a.onNext(iApply);
            } catch (Throwable th) {
                onError(Operators.onOperatorError(this.d, th, t, this.a.currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.d, subscription)) {
                this.d = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.d.request(j);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.c);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public static class NullSafeIndexMapper<T, I> implements BiFunction<Long, T, I> {
        public final BiFunction<? super Long, ? super T, ? extends I> a;

        public NullSafeIndexMapper(BiFunction<? super Long, ? super T, ? extends I> biFunction) {
            this.a = biFunction;
        }

        public static <T, I> BiFunction<? super Long, ? super T, ? extends I> d(BiFunction<? super Long, ? super T, ? extends I> biFunction) {
            return biFunction == Flux.a ? biFunction : new NullSafeIndexMapper(biFunction);
        }

        @Override // java.util.function.BiFunction
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public I apply(Long l, T t) {
            I iApply = this.a.apply(l, t);
            if (iApply != null) {
                return iApply;
            }
            throw new NullPointerException("indexMapper returned a null value at raw index " + l + " for value " + t);
        }
    }

    public FluxIndex(Flux<T> flux, BiFunction<? super Long, ? super T, ? extends I> biFunction) {
        super(flux);
        Objects.requireNonNull(biFunction, "indexMapper must be non null");
        this.h = NullSafeIndexMapper.d(biFunction);
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super I> coreSubscriber) {
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new IndexConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this.h) : new IndexSubscriber(coreSubscriber, this.h);
    }
}
