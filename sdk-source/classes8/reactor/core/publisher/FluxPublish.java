package reactor.core.publisher;

import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxPublish<T> extends ConnectableFlux<T> implements Scannable {
    public static final AtomicReferenceFieldUpdater<FluxPublish, PublishSubscriber> m = AtomicReferenceFieldUpdater.newUpdater(FluxPublish.class, PublishSubscriber.class, "l");
    public final Flux<? extends T> h;
    public final int i;
    public final Supplier<? extends Queue<T>> j;
    public final boolean k;
    public volatile PublishSubscriber<T> l;

    public static abstract class PubSubInner<T> implements InnerProducer<T> {
        public static final AtomicLongFieldUpdater<PubSubInner> c = AtomicLongFieldUpdater.newUpdater(PubSubInner.class, "b");
        public final CoreSubscriber<? super T> a;
        public volatile long b;

        public PubSubInner(CoreSubscriber<? super T> coreSubscriber) {
            this.a = coreSubscriber;
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public abstract void b();

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.b == Long.MIN_VALUE || c.getAndSet(this, Long.MIN_VALUE) == Long.MIN_VALUE) {
                return;
            }
            u();
        }

        public final boolean isCancelled() {
            return this.b == Long.MIN_VALUE;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (Operators.validate(j)) {
                Operators.g(c, this, j);
                b();
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(isCancelled());
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(isCancelled() ? 0L : this.b);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public abstract void u();
    }

    public static final class PublishInner<T> extends PubSubInner<T> {
        public PublishSubscriber<T> d;

        public PublishInner(CoreSubscriber<? super T> coreSubscriber) {
            super(coreSubscriber);
        }

        @Override // reactor.core.publisher.FluxPublish.PubSubInner
        public void b() {
            PublishSubscriber<T> publishSubscriber = this.d;
            if (publishSubscriber != null) {
                publishSubscriber.I();
            }
        }

        @Override // reactor.core.publisher.FluxPublish.PubSubInner, reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            if (attr != Scannable.Attr.TERMINATED) {
                return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
            }
            PublishSubscriber<T> publishSubscriber = this.d;
            return Boolean.valueOf(publishSubscriber != null && publishSubscriber.J());
        }

        @Override // reactor.core.publisher.FluxPublish.PubSubInner
        public void u() {
            PublishSubscriber<T> publishSubscriber = this.d;
            if (publishSubscriber != null) {
                publishSubscriber.K(this);
                publishSubscriber.I();
            }
        }
    }

    public static final class PublishSubscriber<T> implements InnerConsumer<T>, Disposable {
        public static final AtomicReferenceFieldUpdater<PublishSubscriber, Subscription> k = AtomicReferenceFieldUpdater.newUpdater(PublishSubscriber.class, Subscription.class, "c");
        public static final AtomicReferenceFieldUpdater<PublishSubscriber, PubSubInner[]> l = AtomicReferenceFieldUpdater.newUpdater(PublishSubscriber.class, PubSubInner[].class, "d");
        public static final AtomicIntegerFieldUpdater<PublishSubscriber> m = AtomicIntegerFieldUpdater.newUpdater(PublishSubscriber.class, "e");
        public static final AtomicIntegerFieldUpdater<PublishSubscriber> n = AtomicIntegerFieldUpdater.newUpdater(PublishSubscriber.class, "f");
        public static final PubSubInner[] o = new PublishInner[0];
        public static final PubSubInner[] p = new PublishInner[0];
        public static final PubSubInner[] q = new PublishInner[0];
        public static final AtomicReferenceFieldUpdater<PublishSubscriber, Throwable> r = AtomicReferenceFieldUpdater.newUpdater(PublishSubscriber.class, Throwable.class, "j");
        public final int a;
        public final FluxPublish<T> b;
        public volatile Subscription c;
        public volatile PubSubInner<T>[] d;
        public volatile int e;
        public volatile int f;
        public volatile Queue<T> g;
        public int h;
        public volatile boolean i;
        public volatile Throwable j;

        public PublishSubscriber(int i, FluxPublish<T> fluxPublish) {
            this.a = i;
            this.b = fluxPublish;
            l.lazySet(this, o);
        }

        public void H() {
            PubSubInner[] andSet = l.getAndSet(this, p);
            if (andSet.length > 0) {
                this.g.clear();
                CancellationException cancellationException = new CancellationException("Disconnected");
                for (PubSubInner pubSubInner : andSet) {
                    pubSubInner.a.onError(cancellationException);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0119 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:104:0x000c A[SYNTHETIC] */
        public final void I() {
            int i;
            T tPoll;
            long j;
            T tPoll2;
            if (m.getAndIncrement(this) != 0) {
                return;
            }
            int iAddAndGet = 1;
            while (true) {
                boolean z = this.i;
                Queue<T> queue = this.g;
                int i2 = this.h;
                boolean z2 = queue == null || queue.isEmpty();
                if (u(z, z2)) {
                    return;
                }
                PubSubInner<T>[] pubSubInnerArr = this.d;
                if (pubSubInnerArr == p || z2) {
                    i = iAddAndGet;
                    if (queue != null) {
                        if (i2 == 1) {
                            this.i = true;
                            if (u(true, z2)) {
                                return;
                            }
                        }
                    }
                    iAddAndGet = m.addAndGet(this, -i);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    int length = pubSubInnerArr.length;
                    int length2 = pubSubInnerArr.length;
                    long jMin = Long.MAX_VALUE;
                    int i3 = 0;
                    int i4 = 0;
                    while (i3 < length2) {
                        int i5 = iAddAndGet;
                        long j2 = pubSubInnerArr[i3].b;
                        if (j2 >= 0) {
                            jMin = Math.min(jMin, j2);
                        } else {
                            i4++;
                        }
                        i3++;
                        iAddAndGet = i5;
                    }
                    i = iAddAndGet;
                    if (length == i4) {
                        try {
                            tPoll = queue.poll();
                        } catch (Throwable th) {
                            Exceptions.addThrowable(r, this, Operators.onOperatorError(this.c, th, currentContext()));
                            z = true;
                            tPoll = null;
                        }
                        if (u(z, tPoll == null)) {
                            return;
                        }
                        if (i2 != 1) {
                            this.c.request(1L);
                        }
                    } else {
                        boolean z3 = z2;
                        int i6 = 0;
                        while (true) {
                            j = i6;
                            if (j >= jMin || i4 == Integer.MIN_VALUE) {
                                break;
                            }
                            boolean z4 = this.i;
                            try {
                                tPoll2 = queue.poll();
                            } catch (Throwable th2) {
                                Exceptions.addThrowable(r, this, Operators.onOperatorError(this.c, th2, currentContext()));
                                z4 = true;
                                tPoll2 = null;
                            }
                            boolean z5 = tPoll2 == null;
                            if (u(z4, z5)) {
                                return;
                            }
                            if (z5) {
                                if (i2 == 1) {
                                    this.i = true;
                                    u(true, true);
                                }
                                z3 = z5;
                                break;
                            }
                            for (PubSubInner<T> pubSubInner : pubSubInnerArr) {
                                pubSubInner.a.onNext(tPoll2);
                                if (Operators.s(PubSubInner.c, pubSubInner, 1L) == Long.MIN_VALUE) {
                                    i4 = Queues.CAPACITY_UNSURE;
                                }
                            }
                            i6++;
                            z3 = z5;
                        }
                        if (i6 != 0 && i2 != 1) {
                            this.c.request(j);
                        }
                        if (jMin == 0 || z3) {
                            iAddAndGet = m.addAndGet(this, -i);
                            if (iAddAndGet == 0) {
                                return;
                            }
                        }
                    }
                    iAddAndGet = i;
                }
            }
        }

        public boolean J() {
            return this.d == q;
        }

        public void K(PubSubInner<T> pubSubInner) {
            PubSubInner<T>[] pubSubInnerArr;
            PubSubInner[] pubSubInnerArr2;
            do {
                pubSubInnerArr = this.d;
                if (pubSubInnerArr == q || pubSubInnerArr == p) {
                    return;
                }
                int length = pubSubInnerArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (pubSubInnerArr[i] == pubSubInner) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    pubSubInnerArr2 = p;
                } else {
                    PubSubInner[] pubSubInnerArr3 = new PubSubInner[length - 1];
                    System.arraycopy(pubSubInnerArr, 0, pubSubInnerArr3, 0, i);
                    System.arraycopy(pubSubInnerArr, i + 1, pubSubInnerArr3, i, (length - i) - 1);
                    pubSubInnerArr2 = pubSubInnerArr3;
                }
            } while (!androidx.concurrent.futures.a.a(l, this, pubSubInnerArr, pubSubInnerArr2));
        }

        public PubSubInner<T>[] L() {
            return l.getAndSet(this, q);
        }

        public boolean M() {
            return this.f == 0 && n.compareAndSet(this, 0, 1);
        }

        public boolean b(PublishInner<T> publishInner) {
            PubSubInner<T>[] pubSubInnerArr;
            PubSubInner[] pubSubInnerArr2;
            do {
                pubSubInnerArr = this.d;
                if (pubSubInnerArr == q) {
                    return false;
                }
                int length = pubSubInnerArr.length;
                pubSubInnerArr2 = new PubSubInner[length + 1];
                System.arraycopy(pubSubInnerArr, 0, pubSubInnerArr2, 0, length);
                pubSubInnerArr2[length] = publishInner;
            } while (!androidx.concurrent.futures.a.a(l, this, pubSubInnerArr, pubSubInnerArr2));
            return true;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return Operators.o(this.d);
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            if (l.get(this) != q && androidx.concurrent.futures.a.a(FluxPublish.m, this.b, this, (Object) null)) {
                Operators.terminate(k, this);
                if (m.getAndIncrement(this) != 0) {
                    return;
                }
                H();
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) this.d);
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return this.c == Operators.cancelledSubscription() || this.i;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.i) {
                return;
            }
            this.i = true;
            I();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.i) {
                Operators.p(th, this.d);
            } else if (!Exceptions.addThrowable(r, this, th)) {
                Operators.p(th, this.d);
            } else {
                this.i = true;
                I();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.i) {
                if (t != null) {
                    Operators.onNextDropped(t, currentContext());
                }
            } else {
                if (this.h == 2) {
                    I();
                    return;
                }
                if (!this.g.offer(t)) {
                    Throwable thOnOperatorError = Operators.onOperatorError(this.c, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), t, currentContext());
                    if (!Exceptions.addThrowable(r, this, thOnOperatorError)) {
                        Operators.p(thOnOperatorError, this.d);
                        return;
                    }
                    this.i = true;
                }
                I();
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(k, this, subscription)) {
                if (subscription instanceof Fuseable.QueueSubscription) {
                    Fuseable.QueueSubscription queueSubscription = (Fuseable.QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.h = iRequestFusion;
                        this.g = queueSubscription;
                        I();
                        return;
                    } else if (iRequestFusion == 2) {
                        this.h = iRequestFusion;
                        this.g = queueSubscription;
                        subscription.request(Operators.v(this.a));
                        return;
                    }
                }
                this.g = this.b.j.get();
                subscription.request(Operators.v(this.a));
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.a);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.j;
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.g != null ? this.g.size() : 0);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(J());
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.c == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        public boolean u(boolean z, boolean z2) {
            if (this.c == Operators.cancelledSubscription()) {
                H();
                return true;
            }
            int i = 0;
            if (z) {
                Throwable thTerminate = this.j;
                if (thTerminate != null && thTerminate != Exceptions.TERMINATED) {
                    FluxPublish<T> fluxPublish = this.b;
                    if (fluxPublish.k) {
                        androidx.concurrent.futures.a.a(FluxPublish.m, fluxPublish, this, (Object) null);
                        thTerminate = Exceptions.terminate(r, this);
                    }
                    this.g.clear();
                    PubSubInner<T>[] pubSubInnerArrL = L();
                    int length = pubSubInnerArrL.length;
                    while (i < length) {
                        pubSubInnerArrL[i].a.onError(thTerminate);
                        i++;
                    }
                    return true;
                }
                if (z2) {
                    FluxPublish<T> fluxPublish2 = this.b;
                    if (fluxPublish2.k) {
                        androidx.concurrent.futures.a.a(FluxPublish.m, fluxPublish2, this, (Object) null);
                    }
                    PubSubInner<T>[] pubSubInnerArrL2 = L();
                    int length2 = pubSubInnerArrL2.length;
                    while (i < length2) {
                        pubSubInnerArrL2[i].a.onComplete();
                        i++;
                    }
                    return true;
                }
            }
            return false;
        }
    }

    public FluxPublish(Flux<? extends T> flux, int i, Supplier<? extends Queue<T>> supplier, boolean z) {
        if (i <= 0) {
            throw new IllegalArgumentException("bufferSize > 0 required but it was " + i);
        }
        Objects.requireNonNull(flux, "source");
        this.h = flux;
        this.i = i;
        Objects.requireNonNull(supplier, "queueSupplier");
        this.j = supplier;
        this.k = z;
    }

    @Override // reactor.core.publisher.ConnectableFlux
    public void connect(Consumer<? super Disposable> consumer) {
        PublishSubscriber<T> publishSubscriber;
        while (true) {
            publishSubscriber = this.l;
            if (publishSubscriber != null && !publishSubscriber.J()) {
                break;
            }
            PublishSubscriber<T> publishSubscriber2 = new PublishSubscriber<>(this.i, this);
            if (androidx.concurrent.futures.a.a(m, this, publishSubscriber, publishSubscriber2)) {
                publishSubscriber = publishSubscriber2;
                break;
            }
        }
        boolean zM = publishSubscriber.M();
        consumer.accept(publishSubscriber);
        if (zM) {
            this.h.subscribe((CoreSubscriber<? super Object>) publishSubscriber);
        }
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.i;
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(getPrefetch());
        }
        if (attr == Scannable.Attr.PARENT) {
            return this.h;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        PublishInner<T> publishInner = new PublishInner<>(coreSubscriber);
        coreSubscriber.onSubscribe(publishInner);
        while (!publishInner.isCancelled()) {
            PublishSubscriber<T> publishSubscriber = this.l;
            if (publishSubscriber == null || (this.k && publishSubscriber.J())) {
                PublishSubscriber<T> publishSubscriber2 = new PublishSubscriber<>(this.i, this);
                if (androidx.concurrent.futures.a.a(m, this, publishSubscriber, publishSubscriber2)) {
                    publishSubscriber = publishSubscriber2;
                } else {
                    continue;
                }
            }
            if (publishSubscriber.b(publishInner)) {
                if (publishInner.isCancelled()) {
                    publishSubscriber.K(publishInner);
                } else {
                    publishInner.d = publishSubscriber;
                }
                publishSubscriber.I();
                return;
            }
            if (!this.k) {
                if (publishSubscriber.j != null) {
                    publishInner.a.onError(publishSubscriber.j);
                    return;
                } else {
                    publishInner.a.onComplete();
                    return;
                }
            }
        }
    }
}
