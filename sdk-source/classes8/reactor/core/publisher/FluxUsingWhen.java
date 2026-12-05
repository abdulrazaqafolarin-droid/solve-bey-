package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.Loggers;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxUsingWhen<T, S> extends Flux<T> implements SourceProducer<T> {
    public final Publisher<S> g;
    public final Function<? super S, ? extends Publisher<? extends T>> h;
    public final Function<? super S, ? extends Publisher<?>> i;
    public final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> j;

    @Nullable
    public final Function<? super S, ? extends Publisher<?>> k;

    public static class ResourceSubscriber<S, T> extends Operators.DeferredSubscription implements InnerConsumer<S> {
        public final CoreSubscriber<? super T> d;
        public final Function<? super S, ? extends Publisher<? extends T>> e;
        public final Function<? super S, ? extends Publisher<?>> f;
        public final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> g;

        @Nullable
        public final Function<? super S, ? extends Publisher<?>> h;
        public final boolean i;
        public Subscription j;
        public boolean k;

        public ResourceSubscriber(CoreSubscriber<? super T> coreSubscriber, Function<? super S, ? extends Publisher<? extends T>> function, Function<? super S, ? extends Publisher<?>> function2, BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> biFunction, @Nullable Function<? super S, ? extends Publisher<?>> function3, boolean z) {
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
            FluxUsingWhen.Q1(s, this.e).subscribe(FluxUsingWhen.R1(s, this.d, this.f, this.g, this.h, this));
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

    public static final class UsingWhenConditionalSubscriber<T, S> extends UsingWhenSubscriber<T, S> implements Fuseable.ConditionalSubscriber<T> {
        public final Fuseable.ConditionalSubscriber<? super T> k;

        public UsingWhenConditionalSubscriber(Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber, S s, Function<? super S, ? extends Publisher<?>> function, BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> biFunction, @Nullable Function<? super S, ? extends Publisher<?>> function2, @Nullable Operators.DeferredSubscription deferredSubscription) {
            super(conditionalSubscriber, s, function, biFunction, function2, deferredSubscription);
            this.k = conditionalSubscriber;
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            return this.k.tryOnNext(t);
        }
    }

    public interface UsingWhenParent<T> extends InnerOperator<T, T> {
        void e(Throwable th);

        void m();
    }

    public static class UsingWhenSubscriber<T, S> implements UsingWhenParent<T> {
        public static final AtomicIntegerFieldUpdater<UsingWhenSubscriber> j = AtomicIntegerFieldUpdater.newUpdater(UsingWhenSubscriber.class, "g");
        public final CoreSubscriber<? super T> a;
        public final S b;
        public final Function<? super S, ? extends Publisher<?>> c;
        public final BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> d;

        @Nullable
        public final Function<? super S, ? extends Publisher<?>> e;

        @Nullable
        public final Operators.DeferredSubscription f;
        public volatile int g;
        public Throwable h;
        public Subscription i;

        public UsingWhenSubscriber(CoreSubscriber<? super T> coreSubscriber, S s, Function<? super S, ? extends Publisher<?>> function, BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> biFunction, @Nullable Function<? super S, ? extends Publisher<?>> function2, @Nullable Operators.DeferredSubscription deferredSubscription) {
            this.a = coreSubscriber;
            this.b = s;
            this.c = function;
            this.d = biFunction;
            this.e = function2;
            this.f = deferredSubscription;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (j.compareAndSet(this, 0, 3)) {
                this.i.cancel();
                try {
                    Function<? super S, ? extends Publisher<?>> function = this.e;
                    if (function != null) {
                        Flux.from(function.apply(this.b)).subscribe((CoreSubscriber) new CancelInner(this));
                    } else {
                        Flux.from(this.c.apply(this.b)).subscribe((CoreSubscriber) new CancelInner(this));
                    }
                } catch (Throwable th) {
                    Loggers.getLogger((Class<?>) FluxUsingWhen.class).warn("Error generating async resource cleanup during onCancel", th);
                }
            }
        }

        @Override // reactor.core.publisher.FluxUsingWhen.UsingWhenParent
        public void e(Throwable th) {
            this.h = th;
            this.a.onError(th);
        }

        @Override // reactor.core.publisher.FluxUsingWhen.UsingWhenParent
        public void m() {
            this.h = Exceptions.TERMINATED;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (j.compareAndSet(this, 0, 1)) {
                try {
                    Publisher<?> publisherApply = this.c.apply(this.b);
                    Objects.requireNonNull(publisherApply, "The asyncComplete returned a null Publisher");
                    publisherApply.subscribe(new CommitInner(this));
                } catch (Throwable th) {
                    e(Operators.onOperatorError(th, this.a.currentContext()));
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (j.compareAndSet(this, 0, 2)) {
                try {
                    Publisher<?> publisherApply = this.d.apply(this.b, th);
                    Objects.requireNonNull(publisherApply, "The asyncError returned a null Publisher");
                    publisherApply.subscribe(new RollbackInner(this, th));
                } catch (Throwable th2) {
                    this.a.onError(Exceptions.addSuppressed(Operators.onOperatorError(th2, this.a.currentContext()), th));
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.i, subscription)) {
                this.i = subscription;
                Operators.DeferredSubscription deferredSubscription = this.f;
                if (deferredSubscription == null) {
                    this.a.onSubscribe(this);
                } else {
                    deferredSubscription.set(this);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            if (Operators.validate(j2)) {
                this.i.request(j2);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.h != null);
            }
            if (attr == Scannable.Attr.ERROR) {
                Throwable th = this.h;
                if (th == Exceptions.TERMINATED) {
                    return null;
                }
                return th;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.g == 3);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.i;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxUsingWhen(Publisher<S> publisher, Function<? super S, ? extends Publisher<? extends T>> function, Function<? super S, ? extends Publisher<?>> function2, BiFunction<? super S, ? super Throwable, ? extends Publisher<?>> biFunction, @Nullable Function<? super S, ? extends Publisher<?>> function3) {
        Objects.requireNonNull(publisher, "resourceSupplier");
        this.g = publisher;
        Objects.requireNonNull(function, "resourceClosure");
        this.h = function;
        Objects.requireNonNull(function2, "asyncComplete");
        this.i = function2;
        Objects.requireNonNull(biFunction, "asyncError");
        this.j = biFunction;
        this.k = function3;
    }

    public static <RESOURCE, T> Publisher<? extends T> Q1(RESOURCE resource, Function<? super RESOURCE, ? extends Publisher<? extends T>> function) {
        try {
            Publisher<? extends T> publisherApply = function.apply(resource);
            Objects.requireNonNull(publisherApply, "The resourceClosure function returned a null value");
            return publisherApply;
        } catch (Throwable th) {
            return Flux.error(th);
        }
    }

    public static <RESOURCE, T> UsingWhenSubscriber<? super T, RESOURCE> R1(RESOURCE resource, CoreSubscriber<? super T> coreSubscriber, Function<? super RESOURCE, ? extends Publisher<?>> function, BiFunction<? super RESOURCE, ? super Throwable, ? extends Publisher<?>> biFunction, @Nullable Function<? super RESOURCE, ? extends Publisher<?>> function2, @Nullable Operators.DeferredSubscription deferredSubscription) {
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new UsingWhenConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, resource, function, biFunction, function2, deferredSubscription) : new UsingWhenSubscriber<>(coreSubscriber, resource, function, biFunction, function2, deferredSubscription);
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        Publisher<S> publisher = this.g;
        if (!(publisher instanceof Callable)) {
            publisher.subscribe(new ResourceSubscriber(coreSubscriber, this.h, this.i, this.j, this.k, this.g instanceof Mono));
            return;
        }
        try {
            Object objCall = ((Callable) publisher).call();
            if (objCall == null) {
                Operators.complete(coreSubscriber);
            } else {
                Q1(objCall, this.h).subscribe(R1(objCall, coreSubscriber, this.i, this.j, this.k, null));
            }
        } catch (Throwable th) {
            Operators.error(coreSubscriber, th);
        }
    }

    public static final class CancelInner implements InnerConsumer<Object> {
        public final UsingWhenParent a;

        public CancelInner(UsingWhenParent usingWhenParent) {
            this.a = usingWhenParent;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            Loggers.getLogger((Class<?>) FluxUsingWhen.class).warn("Async resource cleanup failed after cancel", th);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            Objects.requireNonNull(subscription, "Subscription cannot be null");
            subscription.request(Long.MAX_VALUE);
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.a;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a.actual();
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
        }
    }

    public static final class CommitInner implements InnerConsumer<Object> {
        public final UsingWhenParent a;
        public boolean b;

        public CommitInner(UsingWhenParent usingWhenParent) {
            this.a = usingWhenParent;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.b = true;
            this.a.m();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.b = true;
            this.a.e(new RuntimeException("Async resource cleanup failed after onComplete", Operators.onOperatorError(th, this.a.currentContext())));
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            Objects.requireNonNull(subscription, "Subscription cannot be null");
            subscription.request(Long.MAX_VALUE);
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.a;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a.actual();
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.b);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
        }
    }

    public static final class RollbackInner implements InnerConsumer<Object> {
        public final UsingWhenParent a;
        public final Throwable b;
        public boolean c;

        public RollbackInner(UsingWhenParent usingWhenParent, Throwable th) {
            this.a = usingWhenParent;
            this.b = th;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.c = true;
            this.a.e(this.b);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.c = true;
            this.a.e(Exceptions.addSuppressed(new RuntimeException("Async resource cleanup failed after onError", th), this.b));
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            Objects.requireNonNull(subscription, "Subscription cannot be null");
            subscription.request(Long.MAX_VALUE);
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.a;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a.actual();
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.b;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.c);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
        }
    }
}
