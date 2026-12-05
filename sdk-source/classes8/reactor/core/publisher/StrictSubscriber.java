package reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class StrictSubscriber<T> implements Scannable, CoreSubscriber<T>, Subscription {
    public static final AtomicReferenceFieldUpdater<StrictSubscriber, Subscription> g = AtomicReferenceFieldUpdater.newUpdater(StrictSubscriber.class, Subscription.class, "b");
    public static final AtomicLongFieldUpdater<StrictSubscriber> h = AtomicLongFieldUpdater.newUpdater(StrictSubscriber.class, "c");
    public static final AtomicIntegerFieldUpdater<StrictSubscriber> i = AtomicIntegerFieldUpdater.newUpdater(StrictSubscriber.class, "d");
    public static final AtomicReferenceFieldUpdater<StrictSubscriber, Throwable> j = AtomicReferenceFieldUpdater.newUpdater(StrictSubscriber.class, Throwable.class, "e");
    public final Subscriber<? super T> a;
    public volatile Subscription b;
    public volatile long c;
    public volatile int d;
    public volatile Throwable e;
    public volatile boolean f;

    public StrictSubscriber(Subscriber<? super T> subscriber) {
        this.a = subscriber;
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        if (this.f) {
            return;
        }
        Operators.terminate(g, this);
    }

    @Override // reactor.core.CoreSubscriber
    public Context currentContext() {
        return Context.empty();
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        this.f = true;
        if (i.getAndIncrement(this) == 0) {
            Throwable thTerminate = Exceptions.terminate(j, this);
            if (thTerminate != null) {
                this.a.onError(thTerminate);
            } else {
                this.a.onComplete();
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        this.f = true;
        AtomicReferenceFieldUpdater<StrictSubscriber, Throwable> atomicReferenceFieldUpdater = j;
        if (!Exceptions.addThrowable(atomicReferenceFieldUpdater, this, th)) {
            Operators.onErrorDropped(th, Context.empty());
        } else if (i.getAndIncrement(this) == 0) {
            this.a.onError(Exceptions.terminate(atomicReferenceFieldUpdater, this));
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t) {
        AtomicIntegerFieldUpdater<StrictSubscriber> atomicIntegerFieldUpdater = i;
        if (atomicIntegerFieldUpdater.get(this) == 0 && atomicIntegerFieldUpdater.compareAndSet(this, 0, 1)) {
            this.a.onNext(t);
            if (atomicIntegerFieldUpdater.decrementAndGet(this) != 0) {
                Throwable thTerminate = Exceptions.terminate(j, this);
                if (thTerminate != null) {
                    this.a.onError(thTerminate);
                } else {
                    this.a.onComplete();
                }
            }
        }
    }

    @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (!Operators.validate(this.b, subscription)) {
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
            return;
        }
        this.a.onSubscribe(this);
        if (Operators.setOnce(g, this, subscription)) {
            long andSet = h.getAndSet(this, 0L);
            if (andSet != 0) {
                subscription.request(andSet);
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j2) {
        if (j2 <= 0) {
            cancel();
            onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j2));
            return;
        }
        Subscription subscription = this.b;
        if (subscription != null) {
            subscription.request(j2);
            return;
        }
        AtomicLongFieldUpdater<StrictSubscriber> atomicLongFieldUpdater = h;
        Operators.addCap(atomicLongFieldUpdater, this, j2);
        Subscription subscription2 = this.b;
        if (subscription2 == null || atomicLongFieldUpdater.getAndSet(this, 0L) == 0) {
            return;
        }
        subscription2.request(j2);
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.b;
        }
        if (attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(this.b == Operators.cancelledSubscription());
        }
        if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
            return Long.valueOf(this.c);
        }
        if (attr == Scannable.Attr.ACTUAL) {
            return this.a;
        }
        return null;
    }
}
