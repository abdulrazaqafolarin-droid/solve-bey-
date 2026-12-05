package reactor.core.publisher;

import java.util.Objects;
import java.util.function.Predicate;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxFilter<T> extends InternalFluxOperator<T, T> {
    public final Predicate<? super T> h;

    public static final class FilterConditionalSubscriber<T> implements InnerOperator<T, T>, Fuseable.ConditionalSubscriber<T> {
        public final Fuseable.ConditionalSubscriber<? super T> a;
        public final Context b;
        public final Predicate<? super T> c;
        public Subscription d;
        public boolean e;

        public FilterConditionalSubscriber(Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber, Predicate<? super T> predicate) {
            this.a = conditionalSubscriber;
            this.b = conditionalSubscriber.currentContext();
            this.c = predicate;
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
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e) {
                Operators.onErrorDropped(th, this.b);
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, this.b);
                return;
            }
            try {
                if (this.c.test(t)) {
                    this.a.onNext(t);
                } else {
                    this.d.request(1L);
                    Operators.onDiscard(t, this.b);
                }
            } catch (Throwable th) {
                Throwable thOnNextError = Operators.onNextError(t, th, this.b, this.d);
                if (thOnNextError != null) {
                    onError(thOnNextError);
                } else {
                    this.d.request(1L);
                }
                Operators.onDiscard(t, this.b);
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
                return Boolean.valueOf(this.e);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, this.b);
                return false;
            }
            try {
                if (this.c.test(t)) {
                    return this.a.tryOnNext(t);
                }
                Operators.onDiscard(t, this.b);
                return false;
            } catch (Throwable th) {
                Throwable thOnNextError = Operators.onNextError(t, th, this.b, this.d);
                if (thOnNextError != null) {
                    onError(thOnNextError);
                }
                Operators.onDiscard(t, this.b);
                return false;
            }
        }
    }

    public static final class FilterSubscriber<T> implements InnerOperator<T, T>, Fuseable.ConditionalSubscriber<T> {
        public final CoreSubscriber<? super T> a;
        public final Context b;
        public final Predicate<? super T> c;
        public Subscription d;
        public boolean e;

        public FilterSubscriber(CoreSubscriber<? super T> coreSubscriber, Predicate<? super T> predicate) {
            this.a = coreSubscriber;
            this.b = coreSubscriber.currentContext();
            this.c = predicate;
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
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e) {
                Operators.onErrorDropped(th, this.b);
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, this.b);
                return;
            }
            try {
                if (this.c.test(t)) {
                    this.a.onNext(t);
                } else {
                    Operators.onDiscard(t, this.b);
                    this.d.request(1L);
                }
            } catch (Throwable th) {
                Throwable thOnNextError = Operators.onNextError(t, th, this.b, this.d);
                if (thOnNextError != null) {
                    onError(thOnNextError);
                } else {
                    this.d.request(1L);
                }
                Operators.onDiscard(t, this.b);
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
                return Boolean.valueOf(this.e);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, this.b);
                return false;
            }
            try {
                boolean zTest = this.c.test(t);
                if (zTest) {
                    this.a.onNext(t);
                } else {
                    Operators.onDiscard(t, this.b);
                }
                return zTest;
            } catch (Throwable th) {
                Throwable thOnNextError = Operators.onNextError(t, th, this.b, this.d);
                if (thOnNextError != null) {
                    onError(thOnNextError);
                }
                Operators.onDiscard(t, this.b);
                return false;
            }
        }
    }

    public FluxFilter(Flux<? extends T> flux, Predicate<? super T> predicate) {
        super(flux);
        Objects.requireNonNull(predicate, "predicate");
        this.h = predicate;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new FilterConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this.h) : new FilterSubscriber(coreSubscriber, this.h);
    }
}
