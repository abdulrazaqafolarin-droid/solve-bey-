package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Exceptions;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public abstract class BaseSubscriber<T> implements CoreSubscriber<T>, Subscription, Disposable {
    public static AtomicReferenceFieldUpdater<BaseSubscriber, Subscription> b = AtomicReferenceFieldUpdater.newUpdater(BaseSubscriber.class, Subscription.class, "a");
    public volatile Subscription a;

    public void b(SignalType signalType) {
        try {
            hookFinally(signalType);
        } catch (Throwable th) {
            Operators.onErrorDropped(th, currentContext());
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        if (Operators.terminate(b, this)) {
            try {
                hookOnCancel();
            } catch (Throwable th) {
                try {
                    hookOnError(Operators.onOperatorError(this.a, th, currentContext()));
                } finally {
                    b(SignalType.CANCEL);
                }
            }
        }
    }

    @Override // reactor.core.Disposable
    public void dispose() {
        cancel();
    }

    public void hookOnError(Throwable th) {
        throw Exceptions.errorCallbackNotImplemented(th);
    }

    public void hookOnSubscribe(Subscription subscription) {
        subscription.request(Long.MAX_VALUE);
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        return this.a == Operators.cancelledSubscription();
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        if (b.getAndSet(this, Operators.cancelledSubscription()) != Operators.cancelledSubscription()) {
            try {
                hookOnComplete();
            } catch (Throwable th) {
                try {
                    hookOnError(Operators.onOperatorError(th, currentContext()));
                } finally {
                    b(SignalType.ON_COMPLETE);
                }
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        Objects.requireNonNull(th, "onError");
        if (b.getAndSet(this, Operators.cancelledSubscription()) == Operators.cancelledSubscription()) {
            Operators.onErrorDropped(th, currentContext());
            return;
        }
        try {
            hookOnError(th);
        } catch (Throwable th2) {
            try {
                Operators.onErrorDropped(Exceptions.addSuppressed(th2, th), currentContext());
            } finally {
                b(SignalType.ON_ERROR);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        Objects.requireNonNull(t, "onNext");
        try {
            hookOnNext(t);
        } catch (Throwable th) {
            onError(Operators.onOperatorError(this.a, th, t, currentContext()));
        }
    }

    @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (Operators.setOnce(b, this, subscription)) {
            try {
                hookOnSubscribe(subscription);
            } catch (Throwable th) {
                onError(Operators.onOperatorError(subscription, th, currentContext()));
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        Subscription subscription;
        if (!Operators.validate(j) || (subscription = this.a) == null) {
            return;
        }
        subscription.request(j);
    }

    public final void requestUnbounded() {
        request(Long.MAX_VALUE);
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public Subscription upstream() {
        return this.a;
    }

    public void hookOnCancel() {
    }

    public void hookOnComplete() {
    }

    public void hookFinally(SignalType signalType) {
    }

    public void hookOnNext(T t) {
    }
}
