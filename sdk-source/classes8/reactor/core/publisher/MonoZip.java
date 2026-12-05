package reactor.core.publisher;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoZip<T, R> extends Mono<R> implements SourceProducer<R> {
    public final boolean b;
    public final Publisher<?>[] c;
    public final Iterable<? extends Publisher<?>> d;
    public final Function<? super Object[], ? extends R> e;

    public static final class ZipCoordinator<R> extends Operators.MonoSubscriber<Object, R> {
        public static final AtomicIntegerFieldUpdater<ZipCoordinator> g = AtomicIntegerFieldUpdater.newUpdater(ZipCoordinator.class, "f");
        public final ZipInner<R>[] c;
        public final boolean d;
        public final Function<? super Object[], ? extends R> e;
        public volatile int f;

        public ZipCoordinator(CoreSubscriber<? super R> coreSubscriber, int i, boolean z, Function<? super Object[], ? extends R> function) {
            super(coreSubscriber);
            this.d = z;
            this.e = function;
            this.c = new ZipInner[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.c[i2] = new ZipInner<>(this);
            }
        }

        public void b(ZipInner<R> zipInner) {
            if (isCancelled()) {
                return;
            }
            super.cancel();
            for (ZipInner<R> zipInner2 : this.c) {
                if (zipInner2 != zipInner) {
                    zipInner2.b();
                }
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            if (g.getAndSet(this, Queues.CAPACITY_UNSURE) < 0) {
                return;
            }
            super.cancel();
            for (ZipInner<R> zipInner : this.c) {
                zipInner.b();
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
                return Boolean.valueOf(this.f == this.c.length);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.c.length);
            }
            if (attr == Scannable.Attr.DELAY_ERROR) {
                return Boolean.valueOf(this.d);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public boolean u() {
            ZipInner<R>[] zipInnerArr = this.c;
            int length = zipInnerArr.length;
            int iIncrementAndGet = g.incrementAndGet(this);
            if (iIncrementAndGet <= 0) {
                return false;
            }
            if (iIncrementAndGet != length) {
                return true;
            }
            Object[] objArr = new Object[length];
            Throwable thMultiple = null;
            Throwable th = null;
            boolean z = false;
            for (int i = 0; i < zipInnerArr.length; i++) {
                ZipInner<R> zipInner = zipInnerArr[i];
                Object obj = zipInner.c;
                if (obj != null) {
                    objArr[i] = obj;
                } else {
                    Throwable th2 = zipInner.d;
                    if (th2 == null) {
                        z = true;
                    } else if (thMultiple != null) {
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
            } else if (z) {
                this.actual.onComplete();
            } else {
                try {
                    R rApply = this.e.apply(objArr);
                    Objects.requireNonNull(rApply, "zipper produced a null value");
                    complete(rApply);
                } catch (Throwable th3) {
                    Operators.onDiscardMultiple(Arrays.asList(objArr), this.actual.currentContext());
                    CoreSubscriber<? super O> coreSubscriber = this.actual;
                    coreSubscriber.onError(Operators.onOperatorError(null, th3, objArr, coreSubscriber.currentContext()));
                    return true;
                }
            }
            return true;
        }
    }

    public static final class ZipInner<R> implements InnerConsumer<Object> {
        public static final AtomicReferenceFieldUpdater<ZipInner, Subscription> e = AtomicReferenceFieldUpdater.newUpdater(ZipInner.class, Subscription.class, "b");
        public final ZipCoordinator<R> a;
        public volatile Subscription b;
        public Object c;
        public Throwable d;

        public ZipInner(ZipCoordinator<R> zipCoordinator) {
            this.a = zipCoordinator;
        }

        public void b() {
            Operators.terminate(e, this);
            Object obj = this.c;
            if (obj != null) {
                Operators.onDiscard(obj, currentContext());
            }
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.c == null) {
                ZipCoordinator<R> zipCoordinator = this.a;
                if (zipCoordinator.d) {
                    zipCoordinator.u();
                    return;
                }
                int length = zipCoordinator.c.length;
                if (ZipCoordinator.g.getAndSet(zipCoordinator, length) != length) {
                    this.a.b(this);
                    this.a.actual.onComplete();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.d = th;
            ZipCoordinator<R> zipCoordinator = this.a;
            if (zipCoordinator.d) {
                zipCoordinator.u();
                return;
            }
            int length = zipCoordinator.c.length;
            if (ZipCoordinator.g.getAndSet(zipCoordinator, length) != length) {
                this.a.b(this);
                this.a.actual.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.c == null) {
                this.c = obj;
                if (this.a.u()) {
                    return;
                }
                Operators.onDiscard(obj, this.a.actual.currentContext());
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(e, this, subscription)) {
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
                return this.d;
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public <U> MonoZip(boolean z, Publisher<? extends T> publisher, Publisher<? extends U> publisher2, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        Objects.requireNonNull(biFunction, "zipper2");
        FluxZip.PairwiseZipper pairwiseZipper = new FluxZip.PairwiseZipper(new BiFunction[]{biFunction});
        Objects.requireNonNull(publisher, "p1");
        Objects.requireNonNull(publisher2, "p2");
        this(z, pairwiseZipper, (Publisher<?>[]) new Publisher[]{publisher, publisher2});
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
    public void subscribe(CoreSubscriber<? super R> coreSubscriber) {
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
        ZipCoordinator zipCoordinator = new ZipCoordinator(coreSubscriber, length, this.b, this.e);
        coreSubscriber.onSubscribe(zipCoordinator);
        ZipInner<R>[] zipInnerArr = zipCoordinator.c;
        for (int i2 = 0; i2 < length; i2++) {
            publisherArr[i2].subscribe(zipInnerArr[i2]);
        }
    }

    @Nullable
    public Mono<R> w1(Publisher publisher, BiFunction biFunction) {
        Publisher<?>[] publisherArr = this.c;
        if (publisherArr == null || !(this.e instanceof FluxZip.PairwiseZipper)) {
            return null;
        }
        int length = publisherArr.length;
        Publisher[] publisherArr2 = new Publisher[length + 1];
        System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
        publisherArr2[length] = publisher;
        return new MonoZip(this.b, ((FluxZip.PairwiseZipper) this.e).b(biFunction), (Publisher<?>[]) publisherArr2);
    }

    public MonoZip(boolean z, Function<? super Object[], ? extends R> function, Publisher<?>... publisherArr) {
        this.b = z;
        Objects.requireNonNull(function, "zipper");
        this.e = function;
        Objects.requireNonNull(publisherArr, "sources");
        this.c = publisherArr;
        this.d = null;
    }

    public MonoZip(boolean z, Function<? super Object[], ? extends R> function, Iterable<? extends Publisher<?>> iterable) {
        this.b = z;
        Objects.requireNonNull(function, "zipper");
        this.e = function;
        this.c = null;
        Objects.requireNonNull(iterable, "sourcesIterable");
        this.d = iterable;
    }
}
