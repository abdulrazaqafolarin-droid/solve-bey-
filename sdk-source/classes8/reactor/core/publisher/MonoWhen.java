package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoWhen extends Mono<Void> implements SourceProducer<Void> {
    public final boolean b;
    public final Publisher<?>[] c;
    public final Iterable<? extends Publisher<?>> d;

    public static final class WhenCoordinator extends Operators.MonoSubscriber<Object, Void> {
        public static final AtomicIntegerFieldUpdater<WhenCoordinator> f = AtomicIntegerFieldUpdater.newUpdater(WhenCoordinator.class, "e");
        public final WhenInner[] c;
        public final boolean d;
        public volatile int e;

        public WhenCoordinator(CoreSubscriber<? super Void> coreSubscriber, int i, boolean z) {
            super(coreSubscriber);
            this.d = z;
            this.c = new WhenInner[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.c[i2] = new WhenInner(this);
            }
        }

        public void H(Publisher<?>[] publisherArr) {
            WhenInner[] whenInnerArr = this.c;
            for (int i = 0; i < whenInnerArr.length; i++) {
                publisherArr[i].subscribe(whenInnerArr[i]);
            }
        }

        public void b() {
            WhenInner[] whenInnerArr = this.c;
            if (f.incrementAndGet(this) != whenInnerArr.length) {
                return;
            }
            Throwable thMultiple = null;
            Throwable th = null;
            for (WhenInner whenInner : whenInnerArr) {
                Throwable th2 = whenInner.c;
                if (th2 != null) {
                    if (thMultiple != null) {
                        thMultiple.addSuppressed(th2);
                    } else if (th != null) {
                        thMultiple = Exceptions.multiple(th, th2);
                    } else {
                        th = th2;
                    }
                }
            }
            if (thMultiple != null) {
                this.actual.onError(thMultiple);
            } else if (th != null) {
                this.actual.onError(th);
            } else {
                this.actual.onComplete();
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            if (isCancelled()) {
                return;
            }
            super.cancel();
            for (WhenInner whenInner : this.c) {
                whenInner.b();
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) this.c);
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.e == this.c.length);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.c.length);
            }
            if (attr == Scannable.Attr.DELAY_ERROR) {
                return Boolean.valueOf(this.d);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u(Throwable th) {
            if (this.d) {
                b();
                return;
            }
            int length = this.c.length;
            if (f.getAndSet(this, length) != length) {
                cancel();
                this.actual.onError(th);
            }
        }
    }

    public MonoWhen(boolean z, Publisher<?>... publisherArr) {
        this.b = z;
        Objects.requireNonNull(publisherArr, "sources");
        this.c = publisherArr;
        this.d = null;
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.DELAY_ERROR) {
            return Boolean.valueOf(this.b);
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super Void> coreSubscriber) {
        int length;
        Publisher<?>[] publisherArr = this.c;
        if (publisherArr != null) {
            length = publisherArr.length;
        } else {
            publisherArr = new Publisher[8];
            int i = 0;
            for (Publisher<?> publisher : this.d) {
                if (i == publisherArr.length) {
                    Publisher<?>[] publisherArr2 = new Publisher[(i >> 2) + i];
                    System.arraycopy(publisherArr, 0, publisherArr2, 0, i);
                    publisherArr = publisherArr2;
                }
                publisherArr[i] = publisher;
                i++;
            }
            length = i;
        }
        if (length == 0) {
            Operators.complete(coreSubscriber);
            return;
        }
        WhenCoordinator whenCoordinator = new WhenCoordinator(coreSubscriber, length, this.b);
        coreSubscriber.onSubscribe(whenCoordinator);
        whenCoordinator.H(publisherArr);
    }

    @Nullable
    public Mono<Void> w1(Publisher<?> publisher) {
        Publisher<?>[] publisherArr = this.c;
        if (publisherArr == null) {
            return null;
        }
        int length = publisherArr.length;
        Publisher[] publisherArr2 = new Publisher[length + 1];
        System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
        publisherArr2[length] = publisher;
        return new MonoWhen(this.b, (Publisher<?>[]) publisherArr2);
    }

    public MonoWhen(boolean z, Iterable<? extends Publisher<?>> iterable) {
        this.b = z;
        this.c = null;
        Objects.requireNonNull(iterable, "sourcesIterable");
        this.d = iterable;
    }

    public static final class WhenInner implements InnerConsumer<Object> {
        public static final AtomicReferenceFieldUpdater<WhenInner, Subscription> d = AtomicReferenceFieldUpdater.newUpdater(WhenInner.class, Subscription.class, "b");
        public final WhenCoordinator a;
        public volatile Subscription b;
        public Throwable c;

        public WhenInner(WhenCoordinator whenCoordinator) {
            this.a = whenCoordinator;
        }

        public void b() {
            Operators.terminate(d, this);
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.c = th;
            this.a.u(th);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(d, this, subscription)) {
                subscription.request(Long.MAX_VALUE);
            } else {
                subscription.cancel();
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.b == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.b;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.c;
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
