package reactor.core.publisher;

import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscription;
import reactor.core.Disposable;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.core.scheduler.Schedulers;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class BlockingOptionalMonoSubscriber<T> extends CountDownLatch implements InnerConsumer<T>, Disposable {
    public T a;
    public Throwable b;
    public Subscription c;
    public volatile boolean d;

    public BlockingOptionalMonoSubscriber() {
        super(1);
    }

    public final Optional<T> b() {
        if (Schedulers.isInNonBlockingThread()) {
            throw new IllegalStateException("blockOptional() is blocking, which is not supported in thread " + Thread.currentThread().getName());
        }
        if (getCount() != 0) {
            try {
                await();
            } catch (InterruptedException e) {
                dispose();
                RuntimeException runtimeExceptionPropagate = Exceptions.propagate(e);
                runtimeExceptionPropagate.addSuppressed(new Exception("#blockOptional() has been interrupted"));
                Thread.currentThread().interrupt();
                throw runtimeExceptionPropagate;
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return Optional.ofNullable(this.a);
        }
        RuntimeException runtimeExceptionPropagate2 = Exceptions.propagate(th);
        runtimeExceptionPropagate2.addSuppressed(new Exception("#block terminated with an error"));
        throw runtimeExceptionPropagate2;
    }

    @Override // reactor.core.CoreSubscriber
    public Context currentContext() {
        return Context.empty();
    }

    @Override // reactor.core.Disposable
    public final void dispose() {
        this.d = true;
        Subscription subscription = this.c;
        if (subscription != null) {
            this.c = null;
            subscription.cancel();
        }
    }

    @Override // reactor.core.Disposable
    public boolean isDisposed() {
        return this.d || getCount() == 0;
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        countDown();
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (this.a == null) {
            this.b = th;
        }
        countDown();
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t) {
        if (this.a == null) {
            this.a = t;
            countDown();
        }
    }

    @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        this.c = subscription;
        if (this.d) {
            return;
        }
        subscription.request(Long.MAX_VALUE);
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.TERMINATED) {
            return Boolean.valueOf(getCount() == 0);
        }
        if (attr == Scannable.Attr.PARENT) {
            return this.c;
        }
        if (attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(this.d);
        }
        if (attr == Scannable.Attr.ERROR) {
            return this.b;
        }
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.MAX_VALUE;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.Scannable
    public String stepName() {
        return "blockOptional";
    }

    public final Optional<T> u(long j, TimeUnit timeUnit) {
        if (Schedulers.isInNonBlockingThread()) {
            throw new IllegalStateException("blockOptional() is blocking, which is not supported in thread " + Thread.currentThread().getName());
        }
        if (getCount() != 0) {
            try {
                if (!await(j, timeUnit)) {
                    dispose();
                    throw new IllegalStateException("Timeout on blocking read for " + j + " " + timeUnit);
                }
            } catch (InterruptedException e) {
                dispose();
                RuntimeException runtimeExceptionPropagate = Exceptions.propagate(e);
                runtimeExceptionPropagate.addSuppressed(new Exception("#blockOptional(timeout) has been interrupted"));
                Thread.currentThread().interrupt();
                throw runtimeExceptionPropagate;
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return Optional.ofNullable(this.a);
        }
        RuntimeException runtimeExceptionPropagate2 = Exceptions.propagate(th);
        runtimeExceptionPropagate2.addSuppressed(new Exception("#block terminated with an error"));
        throw runtimeExceptionPropagate2;
    }
}
