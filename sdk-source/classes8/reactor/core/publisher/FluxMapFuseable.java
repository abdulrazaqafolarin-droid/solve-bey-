package reactor.core.publisher;

import java.util.Objects;
import java.util.function.Function;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxMapFuseable<T, R> extends InternalFluxOperator<T, R> implements Fuseable {
    public final Function<? super T, ? extends R> h;

    public static final class MapFuseableConditionalSubscriber<T, R> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, R>, Fuseable.QueueSubscription<R> {
        public final Fuseable.ConditionalSubscriber<? super R> a;
        public final Function<? super T, ? extends R> b;
        public boolean c;
        public Fuseable.QueueSubscription<T> d;
        public int e;

        public MapFuseableConditionalSubscriber(Fuseable.ConditionalSubscriber<? super R> conditionalSubscriber, Function<? super T, ? extends R> function) {
            this.a = conditionalSubscriber;
            this.b = function;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super R> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.d.cancel();
        }

        @Override // java.util.Collection
        public void clear() {
            this.d.clear();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.d.isEmpty();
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
            if (this.e == 2) {
                this.a.onNext(null);
                return;
            }
            if (this.c) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            try {
                R rApply = this.b.apply(t);
                if (rApply != null) {
                    this.a.onNext(rApply);
                    return;
                }
                throw new NullPointerException("The mapper [" + this.b.getClass().getName() + "] returned a null value.");
            } catch (Throwable th) {
                Throwable thOnNextError = Operators.onNextError(t, th, this.a.currentContext(), this.d);
                if (thOnNextError != null) {
                    onError(thOnNextError);
                } else {
                    this.d.request(1L);
                }
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.d, subscription)) {
                this.d = (Fuseable.QueueSubscription) subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public R poll() {
            RuntimeException runtimeExceptionOnNextPollError;
            do {
                T tPoll = this.d.poll();
                if (tPoll == null) {
                    return null;
                }
                try {
                    R rApply = this.b.apply(tPoll);
                    Objects.requireNonNull(rApply);
                    return rApply;
                } catch (Throwable th) {
                    runtimeExceptionOnNextPollError = Operators.onNextPollError(tPoll, th, currentContext());
                }
            } while (runtimeExceptionOnNextPollError == null);
            throw runtimeExceptionOnNextPollError;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.d.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if ((i & 4) != 0) {
                return 0;
            }
            int iRequestFusion = this.d.requestFusion(i);
            this.e = iRequestFusion;
            return iRequestFusion;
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

        @Override // java.util.Collection
        public int size() {
            return this.d.size();
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.c) {
                Operators.onNextDropped(t, this.a.currentContext());
                return true;
            }
            try {
                R rApply = this.b.apply(t);
                if (rApply != null) {
                    return this.a.tryOnNext(rApply);
                }
                throw new NullPointerException("The mapper [" + this.b.getClass().getName() + "] returned a null value.");
            } catch (Throwable th) {
                Throwable thOnNextError = Operators.onNextError(t, th, this.a.currentContext(), this.d);
                if (thOnNextError == null) {
                    return false;
                }
                onError(thOnNextError);
                return true;
            }
        }
    }

    public static final class MapFuseableSubscriber<T, R> implements InnerOperator<T, R>, Fuseable.QueueSubscription<R> {
        public final CoreSubscriber<? super R> a;
        public final Function<? super T, ? extends R> b;
        public boolean c;
        public Fuseable.QueueSubscription<T> d;
        public int e;

        public MapFuseableSubscriber(CoreSubscriber<? super R> coreSubscriber, Function<? super T, ? extends R> function) {
            this.a = coreSubscriber;
            this.b = function;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super R> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.d.cancel();
        }

        @Override // java.util.Collection
        public void clear() {
            this.d.clear();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.d.isEmpty();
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
            if (this.e == 2) {
                this.a.onNext(null);
                return;
            }
            if (this.c) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            try {
                R rApply = this.b.apply(t);
                if (rApply != null) {
                    this.a.onNext(rApply);
                    return;
                }
                throw new NullPointerException("The mapper [" + this.b.getClass().getName() + "] returned a null value.");
            } catch (Throwable th) {
                Throwable thOnNextError = Operators.onNextError(t, th, this.a.currentContext(), this.d);
                if (thOnNextError != null) {
                    onError(thOnNextError);
                } else {
                    this.d.request(1L);
                }
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.d, subscription)) {
                this.d = (Fuseable.QueueSubscription) subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public R poll() {
            RuntimeException runtimeExceptionOnNextPollError;
            do {
                T tPoll = this.d.poll();
                if (tPoll == null) {
                    return null;
                }
                try {
                    R rApply = this.b.apply(tPoll);
                    Objects.requireNonNull(rApply);
                    return rApply;
                } catch (Throwable th) {
                    runtimeExceptionOnNextPollError = Operators.onNextPollError(tPoll, th, currentContext());
                }
            } while (runtimeExceptionOnNextPollError == null);
            throw runtimeExceptionOnNextPollError;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.d.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if ((i & 4) != 0) {
                return 0;
            }
            int iRequestFusion = this.d.requestFusion(i);
            this.e = iRequestFusion;
            return iRequestFusion;
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.c);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.d.size();
        }
    }

    public FluxMapFuseable(Flux<? extends T> flux, Function<? super T, ? extends R> function) {
        super(flux);
        Objects.requireNonNull(function, "mapper");
        this.h = function;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new MapFuseableConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this.h) : new MapFuseableSubscriber(coreSubscriber, this.h);
    }
}
