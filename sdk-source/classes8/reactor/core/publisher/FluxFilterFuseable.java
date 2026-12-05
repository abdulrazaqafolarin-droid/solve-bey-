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
final class FluxFilterFuseable<T> extends InternalFluxOperator<T, T> implements Fuseable {
    public final Predicate<? super T> h;

    public static final class FilterFuseableConditionalSubscriber<T> implements InnerOperator<T, T>, Fuseable.ConditionalSubscriber<T>, Fuseable.QueueSubscription<T> {
        public final Fuseable.ConditionalSubscriber<? super T> a;
        public final Context b;
        public final Predicate<? super T> c;
        public Fuseable.QueueSubscription<T> d;
        public boolean e;
        public int f;

        public FilterFuseableConditionalSubscriber(Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber, Predicate<? super T> predicate) {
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
            if (this.f == 2) {
                this.a.onNext(null);
                return;
            }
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
                this.d = (Fuseable.QueueSubscription) subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            T tPoll;
            T tPoll2;
            if (this.f != 2) {
                while (true) {
                    tPoll = this.d.poll();
                    if (tPoll == null) {
                        break;
                    }
                    try {
                        if (this.c.test(tPoll)) {
                            break;
                        }
                        Operators.onDiscard(tPoll, this.b);
                    } catch (Throwable th) {
                        RuntimeException runtimeExceptionOnNextPollError = Operators.onNextPollError(tPoll, th, this.b);
                        Operators.onDiscard(tPoll, this.b);
                        if (runtimeExceptionOnNextPollError != null) {
                            throw runtimeExceptionOnNextPollError;
                        }
                    }
                }
                return tPoll;
            }
            long j = 0;
            while (true) {
                tPoll2 = this.d.poll();
                if (tPoll2 != null) {
                    try {
                        if (!this.c.test(tPoll2)) {
                            Operators.onDiscard(tPoll2, this.b);
                            j++;
                        }
                    } catch (Throwable th2) {
                        RuntimeException runtimeExceptionOnNextPollError2 = Operators.onNextPollError(tPoll2, th2, this.b);
                        Operators.onDiscard(tPoll2, this.b);
                        if (runtimeExceptionOnNextPollError2 != null) {
                            throw runtimeExceptionOnNextPollError2;
                        }
                    }
                }
                if (j == 0) {
                    break;
                }
                request(j);
                break;
            }
            return tPoll2;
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
            this.f = iRequestFusion;
            return iRequestFusion;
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

        @Override // java.util.Collection
        public int size() {
            return this.d.size();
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

    public static final class FilterFuseableSubscriber<T> implements InnerOperator<T, T>, Fuseable.QueueSubscription<T>, Fuseable.ConditionalSubscriber<T> {
        public final CoreSubscriber<? super T> a;
        public final Context b;
        public final Predicate<? super T> c;
        public Fuseable.QueueSubscription<T> d;
        public boolean e;
        public int f;

        public FilterFuseableSubscriber(CoreSubscriber<? super T> coreSubscriber, Predicate<? super T> predicate) {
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
            if (this.f == 2) {
                this.a.onNext(null);
                return;
            }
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
                this.d = (Fuseable.QueueSubscription) subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            T tPoll;
            T tPoll2;
            if (this.f != 2) {
                while (true) {
                    tPoll = this.d.poll();
                    if (tPoll == null) {
                        break;
                    }
                    try {
                        if (this.c.test(tPoll)) {
                            break;
                        }
                        Operators.onDiscard(tPoll, this.b);
                    } catch (Throwable th) {
                        RuntimeException runtimeExceptionOnNextPollError = Operators.onNextPollError(tPoll, th, currentContext());
                        Operators.onDiscard(tPoll, this.b);
                        if (runtimeExceptionOnNextPollError != null) {
                            throw runtimeExceptionOnNextPollError;
                        }
                    }
                }
                return tPoll;
            }
            long j = 0;
            while (true) {
                tPoll2 = this.d.poll();
                if (tPoll2 != null) {
                    try {
                        if (!this.c.test(tPoll2)) {
                            Operators.onDiscard(tPoll2, this.b);
                            j++;
                        }
                    } catch (Throwable th2) {
                        RuntimeException runtimeExceptionOnNextPollError2 = Operators.onNextPollError(tPoll2, th2, currentContext());
                        Operators.onDiscard(tPoll2, this.b);
                        if (runtimeExceptionOnNextPollError2 != null) {
                            throw runtimeExceptionOnNextPollError2;
                        }
                    }
                }
                if (j == 0) {
                    break;
                }
                request(j);
                break;
            }
            return tPoll2;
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
            this.f = iRequestFusion;
            return iRequestFusion;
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

        @Override // java.util.Collection
        public int size() {
            return this.d.size();
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, this.b);
                return false;
            }
            try {
                if (this.c.test(t)) {
                    this.a.onNext(t);
                    return true;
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

    public FluxFilterFuseable(Flux<? extends T> flux, Predicate<? super T> predicate) {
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
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new FilterFuseableConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this.h) : new FilterFuseableSubscriber(coreSubscriber, this.h);
    }
}
