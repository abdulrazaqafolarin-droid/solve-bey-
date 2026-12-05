package reactor.core.publisher;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoToCompletableFuture<T> extends CompletableFuture<T> implements CoreSubscriber<T> {
    public final AtomicReference<Subscription> a = new AtomicReference<>();
    public final boolean b;

    public MonoToCompletableFuture(boolean z) {
        this.b = z;
    }

    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
    public boolean cancel(boolean z) {
        Subscription andSet;
        boolean zCancel = super.cancel(z);
        if (zCancel && (andSet = this.a.getAndSet(null)) != null) {
            andSet.cancel();
        }
        return zCancel;
    }

    @Override // reactor.core.CoreSubscriber
    public Context currentContext() {
        return Context.empty();
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.a.getAndSet(null) != null) {
            complete(null);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (this.a.getAndSet(null) != null) {
            completeExceptionally(th);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t) {
        Subscription andSet = this.a.getAndSet(null);
        if (andSet == null) {
            Operators.onNextDropped(t, currentContext());
            return;
        }
        complete(t);
        if (this.b) {
            andSet.cancel();
        }
    }

    @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (Operators.validate(this.a.getAndSet(subscription), subscription)) {
            subscription.request(Long.MAX_VALUE);
        } else {
            subscription.cancel();
        }
    }
}
