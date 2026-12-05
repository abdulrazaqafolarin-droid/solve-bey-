package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoUsingWhen<T, S> extends Mono<T> implements SourceProducer<T> {
    public final Publisher<S> b;
    public final Function<? super S, ? extends Mono<? extends T>> c;
    public final Function<? super S, ? extends Publisher<?>> d;
    public final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> e;

    @Nullable
    public final Function<? super S, ? extends Publisher<?>> f;

    public static class MonoUsingWhenSubscriber<T, S> extends FluxUsingWhen.UsingWhenSubscriber<T, S> {
        public T k;

        public MonoUsingWhenSubscriber(CoreSubscriber<? super T> coreSubscriber, S s, Function<? super S, ? extends Publisher<?>> function, BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> biFunction, @Nullable Function<? super S, ? extends Publisher<?>> function2, @Nullable Operators.DeferredSubscription deferredSubscription) {
            super(coreSubscriber, s, function, biFunction, function2, deferredSubscription);
        }

        @Override // reactor.core.publisher.FluxUsingWhen.UsingWhenSubscriber, reactor.core.publisher.FluxUsingWhen.UsingWhenParent
        public void e(Throwable th) {
            Operators.onDiscard(this.k, this.a.currentContext());
            this.h = th;
            this.a.onError(th);
        }

        @Override // reactor.core.publisher.FluxUsingWhen.UsingWhenSubscriber, reactor.core.publisher.FluxUsingWhen.UsingWhenParent
        public void m() {
            this.h = Exceptions.TERMINATED;
            T t = this.k;
            if (t != null) {
                this.a.onNext(t);
            }
            this.a.onComplete();
        }

        @Override // reactor.core.publisher.FluxUsingWhen.UsingWhenSubscriber, org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.k = t;
        }
    }

    public static class ResourceSubscriber<S, T> extends Operators.DeferredSubscription implements InnerConsumer<S> {
        public final CoreSubscriber<? super T> d;
        public final Function<? super S, ? extends Mono<? extends T>> e;
        public final Function<? super S, ? extends Publisher<?>> f;
        public final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> g;

        @Nullable
        public final Function<? super S, ? extends Publisher<?>> h;
        public final boolean i;
        public Subscription j;
        public boolean k;

        public ResourceSubscriber(CoreSubscriber<? super T> coreSubscriber, Function<? super S, ? extends Mono<? extends T>> function, Function<? super S, ? extends Publisher<?>> function2, BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> biFunction, @Nullable Function<? super S, ? extends Publisher<?>> function3, boolean z) {
            Objects.requireNonNull(coreSubscriber, "actual");
            this.d = coreSubscriber;
            Objects.requireNonNull(function, "resourceClosure");
            this.e = function;
            Objects.requireNonNull(function2, "asyncComplete");
            this.f = function2;
            Objects.requireNonNull(biFunction, "asyncError");
            this.g = biFunction;
            this.h = function3;
            this.i = z;
        }

        @Override // reactor.core.publisher.Operators.DeferredSubscription, org.reactivestreams.Subscription
        public void cancel() {
            if (!this.k) {
                this.j.cancel();
            }
            super.cancel();
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.d.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.k) {
                return;
            }
            this.d.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.k) {
                Operators.onErrorDropped(th, this.d.currentContext());
            } else {
                this.d.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(S s) {
            if (this.k) {
                Operators.onNextDropped(s, this.d.currentContext());
                return;
            }
            this.k = true;
            MonoUsingWhen.y1(s, this.e).subscribe((CoreSubscriber) MonoUsingWhen.z1(s, this.d, this.f, this.g, this.h, this));
            if (this.i) {
                return;
            }
            this.j.cancel();
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.j, subscription)) {
                this.j = subscription;
                this.d.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.publisher.Operators.DeferredSubscription, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.j;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.d;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.k);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public MonoUsingWhen(Publisher<S> publisher, Function<? super S, ? extends Mono<? extends T>> function, Function<? super S, ? extends Publisher<?>> function2, BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> biFunction, @Nullable Function<? super S, ? extends Publisher<?>> function3) {
        Objects.requireNonNull(publisher, "resourceSupplier");
        this.b = publisher;
        Objects.requireNonNull(function, "resourceClosure");
        this.c = function;
        Objects.requireNonNull(function2, "asyncComplete");
        this.d = function2;
        Objects.requireNonNull(biFunction, "asyncError");
        this.e = biFunction;
        this.f = function3;
    }

    public static <RESOURCE, T> Mono<? extends T> y1(RESOURCE resource, Function<? super RESOURCE, ? extends Mono<? extends T>> function) {
        try {
            Mono<? extends T> monoApply = function.apply(resource);
            Objects.requireNonNull(monoApply, "The resourceClosure function returned a null value");
            return monoApply;
        } catch (Throwable th) {
            return Mono.error(th);
        }
    }

    public static <RESOURCE, T> MonoUsingWhenSubscriber<? super T, RESOURCE> z1(RESOURCE resource, CoreSubscriber<? super T> coreSubscriber, Function<? super RESOURCE, ? extends Publisher<?>> function, BiFunction<? super RESOURCE, ? super Throwable, ? extends Publisher<?>> biFunction, @Nullable Function<? super RESOURCE, ? extends Publisher<?>> function2, @Nullable Operators.DeferredSubscription deferredSubscription) {
        return new MonoUsingWhenSubscriber<>(coreSubscriber, resource, function, biFunction, function2, deferredSubscription);
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        Publisher<S> publisher = this.b;
        if (!(publisher instanceof Callable)) {
            publisher.subscribe(new ResourceSubscriber(coreSubscriber, this.c, this.d, this.e, this.f, this.b instanceof Mono));
            return;
        }
        try {
            Object objCall = ((Callable) publisher).call();
            if (objCall == null) {
                Operators.complete(coreSubscriber);
            } else {
                y1(objCall, this.c).subscribe((CoreSubscriber) z1(objCall, coreSubscriber, this.d, this.e, this.f, null));
            }
        } catch (Throwable th) {
            Operators.error(coreSubscriber, th);
        }
    }
}
