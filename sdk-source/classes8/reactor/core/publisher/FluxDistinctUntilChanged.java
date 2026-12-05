package reactor.core.publisher;

import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.function.Function;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxDistinctUntilChanged<T, K> extends InternalFluxOperator<T, T> {
    public final Function<? super T, K> h;
    public final BiPredicate<? super K, ? super K> i;

    public static final class DistinctUntilChangedConditionalSubscriber<T, K> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T> {
        public final Fuseable.ConditionalSubscriber<? super T> a;
        public final Context b;
        public final Function<? super T, K> c;
        public final BiPredicate<? super K, ? super K> d;
        public Subscription e;
        public boolean f;

        @Nullable
        public K g;

        public DistinctUntilChangedConditionalSubscriber(Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber, Function<? super T, K> function, BiPredicate<? super K, ? super K> biPredicate) {
            this.a = conditionalSubscriber;
            this.b = conditionalSubscriber.currentContext();
            this.c = function;
            this.d = biPredicate;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.e.cancel();
            this.g = null;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            this.g = null;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f) {
                Operators.onErrorDropped(th, this.b);
                return;
            }
            this.f = true;
            this.g = null;
            this.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.e.request(1L);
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
            this.e.request(j);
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
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.f) {
                Operators.onNextDropped(t, this.b);
                return true;
            }
            try {
                K kApply = this.c.apply(t);
                Objects.requireNonNull(kApply, "The distinct extractor returned a null value.");
                K k = this.g;
                if (k == null) {
                    this.g = kApply;
                    return this.a.tryOnNext(t);
                }
                try {
                    if (this.d.test(k, kApply)) {
                        Operators.onDiscard(t, this.b);
                        return false;
                    }
                    this.g = kApply;
                    return this.a.tryOnNext(t);
                } catch (Throwable th) {
                    onError(Operators.onOperatorError(this.e, th, t, this.b));
                    Operators.onDiscard(t, this.b);
                    return true;
                }
            } catch (Throwable th2) {
                onError(Operators.onOperatorError(this.e, th2, t, this.b));
                Operators.onDiscard(t, this.b);
                return true;
            }
        }
    }

    public static final class DistinctUntilChangedSubscriber<T, K> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T> {
        public final CoreSubscriber<? super T> a;
        public final Context b;
        public final Function<? super T, K> c;
        public final BiPredicate<? super K, ? super K> d;
        public Subscription e;
        public boolean f;

        @Nullable
        public K g;

        public DistinctUntilChangedSubscriber(CoreSubscriber<? super T> coreSubscriber, Function<? super T, K> function, BiPredicate<? super K, ? super K> biPredicate) {
            this.a = coreSubscriber;
            this.b = coreSubscriber.currentContext();
            this.c = function;
            this.d = biPredicate;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.e.cancel();
            this.g = null;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            this.g = null;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f) {
                Operators.onErrorDropped(th, this.b);
                return;
            }
            this.f = true;
            this.g = null;
            this.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.e.request(1L);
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
            this.e.request(j);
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
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.f) {
                Operators.onNextDropped(t, this.b);
                return true;
            }
            try {
                K kApply = this.c.apply(t);
                Objects.requireNonNull(kApply, "The distinct extractor returned a null value.");
                K k = this.g;
                if (k == null) {
                    this.g = kApply;
                    this.a.onNext(t);
                    return true;
                }
                try {
                    if (this.d.test(k, kApply)) {
                        Operators.onDiscard(t, this.b);
                        return false;
                    }
                    this.g = kApply;
                    this.a.onNext(t);
                    return true;
                } catch (Throwable th) {
                    onError(Operators.onOperatorError(this.e, th, t, this.b));
                    Operators.onDiscard(t, this.b);
                    return true;
                }
            } catch (Throwable th2) {
                onError(Operators.onOperatorError(this.e, th2, t, this.b));
                Operators.onDiscard(t, this.b);
                return true;
            }
        }
    }

    public FluxDistinctUntilChanged(Flux<? extends T> flux, Function<? super T, K> function, BiPredicate<? super K, ? super K> biPredicate) {
        super(flux);
        Objects.requireNonNull(function, "keyExtractor");
        this.h = function;
        Objects.requireNonNull(biPredicate, "keyComparator");
        this.i = biPredicate;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new DistinctUntilChangedConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this.h, this.i) : new DistinctUntilChangedSubscriber(coreSubscriber, this.h, this.i);
    }
}
