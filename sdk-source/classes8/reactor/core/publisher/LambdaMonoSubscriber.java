package reactor.core.publisher;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Consumer;
import org.reactivestreams.Subscription;
import reactor.core.Disposable;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class LambdaMonoSubscriber<T> implements InnerConsumer<T>, Disposable {
    public static final AtomicReferenceFieldUpdater<LambdaMonoSubscriber, Subscription> g = AtomicReferenceFieldUpdater.newUpdater(LambdaMonoSubscriber.class, Subscription.class, "f");
    public final Consumer<? super T> a;
    public final Consumer<? super Throwable> b;
    public final Runnable c;
    public final Consumer<? super Subscription> d;
    public final Context e;
    public volatile Subscription f;

    public LambdaMonoSubscriber(@Nullable Consumer<? super T> consumer, @Nullable Consumer<? super Throwable> consumer2, @Nullable Runnable runnable, @Nullable Consumer<? super Subscription> consumer3, @Nullable Context context) {
        this.a = consumer;
        this.b = consumer2;
        this.c = runnable;
        this.d = consumer3;
        this.e = context == null ? Context.empty() : context;
    }

    public void b(Throwable th) {
        Consumer<? super Throwable> consumer = this.b;
        if (consumer != null) {
            consumer.accept(th);
        } else {
            Operators.onErrorDropped(Exceptions.errorCallbackNotImplemented(th), this.e);
        }
    }

    @Override // reactor.core.CoreSubscriber
    public Context currentContext() {
        return this.e;
    }

    @Override // reactor.core.Disposable
    public void dispose() {
        Subscription andSet = g.getAndSet(this, Operators.cancelledSubscription());
        if (andSet == null || andSet == Operators.cancelledSubscription()) {
            return;
        }
        andSet.cancel();
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        return this.f == Operators.cancelledSubscription();
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        Runnable runnable;
        if (g.getAndSet(this, Operators.cancelledSubscription()) == Operators.cancelledSubscription() || (runnable = this.c) == null) {
            return;
        }
        try {
            runnable.run();
        } catch (Throwable th) {
            Operators.onErrorDropped(th, this.e);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        if (g.getAndSet(this, Operators.cancelledSubscription()) == Operators.cancelledSubscription()) {
            Operators.onErrorDropped(th, this.e);
        } else {
            b(th);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        Subscription andSet = g.getAndSet(this, Operators.cancelledSubscription());
        if (andSet == Operators.cancelledSubscription()) {
            Operators.onNextDropped(t, this.e);
            return;
        }
        Consumer<? super T> consumer = this.a;
        if (consumer != null) {
            try {
                consumer.accept(t);
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                andSet.cancel();
                b(th);
            }
        }
        Runnable runnable = this.c;
        if (runnable != null) {
            try {
                runnable.run();
            } catch (Throwable th2) {
                Operators.onErrorDropped(th2, this.e);
            }
        }
    }

    @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (Operators.validate(this.f, subscription)) {
            this.f = subscription;
            Consumer<? super Subscription> consumer = this.d;
            if (consumer == null) {
                subscription.request(Long.MAX_VALUE);
                return;
            }
            try {
                consumer.accept(subscription);
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                subscription.cancel();
                onError(th);
            }
        }
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.f;
        }
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.MAX_VALUE;
        }
        if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(isDisposed());
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }
}
