package reactor.core.publisher;

import java.util.Objects;
import java.util.function.BiFunction;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxIndexFuseable<T, I> extends InternalFluxOperator<T, I> implements Fuseable {
    public final BiFunction<? super Long, ? super T, ? extends I> h;

    public static final class IndexFuseableConditionalSubscriber<I, T> implements InnerOperator<T, I>, Fuseable.ConditionalSubscriber<T>, Fuseable.QueueSubscription<I> {
        public final Fuseable.ConditionalSubscriber<? super I> a;
        public final BiFunction<? super Long, ? super T, ? extends I> b;
        public boolean c;
        public long d;
        public Fuseable.QueueSubscription<T> e;
        public int f;

        public IndexFuseableConditionalSubscriber(Fuseable.ConditionalSubscriber<? super I> conditionalSubscriber, BiFunction<? super Long, ? super T, ? extends I> biFunction) {
            this.a = conditionalSubscriber;
            this.b = biFunction;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super I> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.e.cancel();
        }

        @Override // java.util.Collection
        public void clear() {
            this.e.clear();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.e.isEmpty();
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
            if (this.f == 2) {
                this.a.onNext(null);
                return;
            }
            if (this.c) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            long j = this.d;
            try {
                I iApply = this.b.apply(Long.valueOf(j), t);
                this.d = j + 1;
                this.a.onNext(iApply);
            } catch (Throwable th) {
                onError(Operators.onOperatorError(this.e, th, t, this.a.currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.e, subscription)) {
                this.e = (Fuseable.QueueSubscription) subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public I poll() {
            T tPoll = this.e.poll();
            if (tPoll == null) {
                return null;
            }
            long j = this.d;
            I iApply = this.b.apply(Long.valueOf(j), tPoll);
            this.d = j + 1;
            return iApply;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.e.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if (this.b != Flux.a && (i & 4) != 0) {
                return 0;
            }
            int iRequestFusion = this.e.requestFusion(i);
            this.f = iRequestFusion;
            return iRequestFusion;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.c);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.e.size();
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.c) {
                Operators.onNextDropped(t, this.a.currentContext());
                return true;
            }
            long j = this.d;
            try {
                I iApply = this.b.apply(Long.valueOf(j), t);
                this.d = j + 1;
                return this.a.tryOnNext(iApply);
            } catch (Throwable th) {
                onError(Operators.onOperatorError(this.e, th, t, this.a.currentContext()));
                return true;
            }
        }
    }

    public static final class IndexFuseableSubscriber<I, T> implements InnerOperator<T, I>, Fuseable.QueueSubscription<I> {
        public final CoreSubscriber<? super I> a;
        public final BiFunction<? super Long, ? super T, ? extends I> b;
        public boolean c;
        public long d;
        public Fuseable.QueueSubscription<T> e;
        public int f;

        public IndexFuseableSubscriber(CoreSubscriber<? super I> coreSubscriber, BiFunction<? super Long, ? super T, ? extends I> biFunction) {
            this.a = coreSubscriber;
            this.b = biFunction;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super I> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.e.cancel();
        }

        @Override // java.util.Collection
        public void clear() {
            this.e.clear();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.e.isEmpty();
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
            if (this.f == 2) {
                this.a.onNext(null);
                return;
            }
            if (this.c) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            long j = this.d;
            try {
                I iApply = this.b.apply(Long.valueOf(j), t);
                this.d = j + 1;
                this.a.onNext(iApply);
            } catch (Throwable th) {
                onError(Operators.onOperatorError(this.e, th, t, this.a.currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.e, subscription)) {
                this.e = (Fuseable.QueueSubscription) subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public I poll() {
            T tPoll = this.e.poll();
            if (tPoll == null) {
                return null;
            }
            long j = this.d;
            I iApply = this.b.apply(Long.valueOf(j), tPoll);
            this.d = j + 1;
            return iApply;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.e.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if (this.b != Flux.a && (i & 4) != 0) {
                return 0;
            }
            int iRequestFusion = this.e.requestFusion(i);
            this.f = iRequestFusion;
            return iRequestFusion;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.c);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.e.size();
        }
    }

    public FluxIndexFuseable(Flux<T> flux, BiFunction<? super Long, ? super T, ? extends I> biFunction) {
        super(flux);
        Objects.requireNonNull(biFunction, "indexMapper must be non null");
        this.h = FluxIndex.NullSafeIndexMapper.d(biFunction);
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super I> coreSubscriber) {
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new IndexFuseableConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this.h) : new IndexFuseableSubscriber(coreSubscriber, this.h);
    }
}
