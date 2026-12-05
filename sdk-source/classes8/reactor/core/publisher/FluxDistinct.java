package reactor.core.publisher;

import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxDistinct<T, K, C> extends InternalFluxOperator<T, T> {
    public final Function<? super T, ? extends K> h;
    public final Supplier<C> i;
    public final BiPredicate<C, K> j;
    public final Consumer<C> k;

    public static final class DistinctConditionalSubscriber<T, K, C> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T> {
        public final Fuseable.ConditionalSubscriber<? super T> a;
        public final Context b;
        public final C c;
        public final Function<? super T, ? extends K> d;
        public final BiPredicate<C, K> e;
        public final Consumer<C> f;
        public Subscription g;
        public boolean h;

        public DistinctConditionalSubscriber(Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber, C c, Function<? super T, ? extends K> function, BiPredicate<C, K> biPredicate, Consumer<C> consumer) {
            this.a = conditionalSubscriber;
            this.b = conditionalSubscriber.currentContext();
            this.c = c;
            this.d = function;
            this.e = biPredicate;
            this.f = consumer;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.g.cancel();
            C c = this.c;
            if (c != null) {
                this.f.accept(c);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.h) {
                return;
            }
            this.h = true;
            this.f.accept(this.c);
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.h) {
                Operators.onErrorDropped(th, this.b);
                return;
            }
            this.h = true;
            this.f.accept(this.c);
            this.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.h) {
                Operators.onNextDropped(t, this.b);
                return;
            }
            try {
                K kApply = this.d.apply(t);
                Objects.requireNonNull(kApply, "The distinct extractor returned a null value.");
                try {
                    if (this.e.test(this.c, kApply)) {
                        this.a.onNext(t);
                    } else {
                        Operators.onDiscard(t, this.b);
                        this.g.request(1L);
                    }
                } catch (Throwable th) {
                    onError(Operators.onOperatorError(this.g, th, t, this.b));
                    Operators.onDiscard(t, this.b);
                }
            } catch (Throwable th2) {
                onError(Operators.onOperatorError(this.g, th2, t, this.b));
                Operators.onDiscard(t, this.b);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.g, subscription)) {
                this.g = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.g.request(j);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.h);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.h) {
                Operators.onNextDropped(t, this.b);
                return true;
            }
            try {
                K kApply = this.d.apply(t);
                Objects.requireNonNull(kApply, "The distinct extractor returned a null value.");
                try {
                    if (this.e.test(this.c, kApply)) {
                        return this.a.tryOnNext(t);
                    }
                    Operators.onDiscard(t, this.b);
                    return false;
                } catch (Throwable th) {
                    onError(Operators.onOperatorError(this.g, th, t, this.b));
                    Operators.onDiscard(t, this.b);
                    return true;
                }
            } catch (Throwable th2) {
                onError(Operators.onOperatorError(this.g, th2, t, this.b));
                Operators.onDiscard(t, this.b);
                return true;
            }
        }
    }

    public static final class DistinctFuseableSubscriber<T, K, C> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T>, Fuseable.QueueSubscription<T> {
        public final CoreSubscriber<? super T> a;
        public final Context b;
        public final C c;
        public final Function<? super T, ? extends K> d;
        public final BiPredicate<C, K> e;
        public final Consumer<C> f;
        public Fuseable.QueueSubscription<T> g;
        public boolean h;
        public int i;

        public DistinctFuseableSubscriber(CoreSubscriber<? super T> coreSubscriber, C c, Function<? super T, ? extends K> function, BiPredicate<C, K> biPredicate, Consumer<C> consumer) {
            this.a = coreSubscriber;
            this.b = coreSubscriber.currentContext();
            this.c = c;
            this.d = function;
            this.e = biPredicate;
            this.f = consumer;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.g.cancel();
            C c = this.c;
            if (c != null) {
                this.f.accept(c);
            }
        }

        @Override // java.util.Collection
        public void clear() {
            this.g.clear();
            this.f.accept(this.c);
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.g.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.h) {
                return;
            }
            this.h = true;
            this.f.accept(this.c);
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.h) {
                Operators.onErrorDropped(th, this.b);
                return;
            }
            this.h = true;
            this.f.accept(this.c);
            this.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.g.request(1L);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.g, subscription)) {
                this.g = (Fuseable.QueueSubscription) subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            if (this.i == 2) {
                long j = 0;
                while (true) {
                    T tPoll = this.g.poll();
                    if (tPoll == null) {
                        return null;
                    }
                    try {
                        K kApply = this.d.apply(tPoll);
                        Objects.requireNonNull(kApply, "The keyExtractor returned a null collection");
                        if (this.e.test(this.c, kApply)) {
                            if (j != 0) {
                                request(j);
                            }
                            return tPoll;
                        }
                        Operators.onDiscard(tPoll, this.b);
                        j++;
                    } catch (Throwable th) {
                        Operators.onDiscard(tPoll, this.b);
                        throw th;
                    }
                }
            } else {
                while (true) {
                    T tPoll2 = this.g.poll();
                    if (tPoll2 == null) {
                        return null;
                    }
                    try {
                        K kApply2 = this.d.apply(tPoll2);
                        Objects.requireNonNull(kApply2, "The keyExtractor returned a null collection");
                        if (this.e.test(this.c, kApply2)) {
                            return tPoll2;
                        }
                        Operators.onDiscard(tPoll2, this.b);
                    } catch (Throwable th2) {
                        Operators.onDiscard(tPoll2, this.b);
                        throw th2;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.g.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            int iRequestFusion = this.g.requestFusion(i);
            this.i = iRequestFusion;
            return iRequestFusion;
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.h);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.g.size();
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.i == 2) {
                this.a.onNext(null);
                return true;
            }
            if (this.h) {
                Operators.onNextDropped(t, this.b);
                return true;
            }
            try {
                K kApply = this.d.apply(t);
                Objects.requireNonNull(kApply, "The distinct extractor returned a null value.");
                try {
                    if (this.e.test(this.c, kApply)) {
                        this.a.onNext(t);
                        return true;
                    }
                    Operators.onDiscard(t, this.b);
                    return false;
                } catch (Throwable th) {
                    onError(Operators.onOperatorError(this.g, th, t, this.b));
                    Operators.onDiscard(t, this.b);
                    return true;
                }
            } catch (Throwable th2) {
                onError(Operators.onOperatorError(this.g, th2, t, this.b));
                Operators.onDiscard(t, this.b);
                return true;
            }
        }
    }

    public static final class DistinctSubscriber<T, K, C> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T> {
        public final CoreSubscriber<? super T> a;
        public final Context b;
        public final C c;
        public final Function<? super T, ? extends K> d;
        public final BiPredicate<C, K> e;
        public final Consumer<C> f;
        public Subscription g;
        public boolean h;

        public DistinctSubscriber(CoreSubscriber<? super T> coreSubscriber, C c, Function<? super T, ? extends K> function, BiPredicate<C, K> biPredicate, Consumer<C> consumer) {
            this.a = coreSubscriber;
            this.b = coreSubscriber.currentContext();
            this.c = c;
            this.d = function;
            this.e = biPredicate;
            this.f = consumer;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.g.cancel();
            C c = this.c;
            if (c != null) {
                this.f.accept(c);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.h) {
                return;
            }
            this.h = true;
            this.f.accept(this.c);
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.h) {
                Operators.onErrorDropped(th, this.b);
                return;
            }
            this.h = true;
            this.f.accept(this.c);
            this.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.g.request(1L);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.g, subscription)) {
                this.g = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.g.request(j);
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.h);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.h) {
                Operators.onNextDropped(t, this.b);
                return true;
            }
            try {
                K kApply = this.d.apply(t);
                Objects.requireNonNull(kApply, "The distinct extractor returned a null value.");
                try {
                    if (this.e.test(this.c, kApply)) {
                        this.a.onNext(t);
                        return true;
                    }
                    Operators.onDiscard(t, this.b);
                    return false;
                } catch (Throwable th) {
                    onError(Operators.onOperatorError(this.g, th, t, this.b));
                    Operators.onDiscard(t, this.b);
                    return true;
                }
            } catch (Throwable th2) {
                onError(Operators.onOperatorError(this.g, th2, t, this.b));
                Operators.onDiscard(t, this.b);
                return true;
            }
        }
    }

    public FluxDistinct(Flux<? extends T> flux, Function<? super T, ? extends K> function, Supplier<C> supplier, BiPredicate<C, K> biPredicate, Consumer<C> consumer) {
        super(flux);
        Objects.requireNonNull(function, "keyExtractor");
        this.h = function;
        Objects.requireNonNull(supplier, "collectionSupplier");
        this.i = supplier;
        Objects.requireNonNull(biPredicate, "distinctPredicate");
        this.j = biPredicate;
        Objects.requireNonNull(consumer, "cleanupCallback");
        this.k = consumer;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        C c = this.i.get();
        Objects.requireNonNull(c, "The collectionSupplier returned a null collection");
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new DistinctConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, c, this.h, this.j, this.k) : new DistinctSubscriber(coreSubscriber, c, this.h, this.j, this.k);
    }
}
