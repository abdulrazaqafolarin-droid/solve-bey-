package reactor.core.publisher;

import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxPublishMulticast<T, R> extends InternalFluxOperator<T, R> implements Fuseable {
    public final Function<? super Flux<T>, ? extends Publisher<? extends R>> h;
    public final Supplier<? extends Queue<T>> i;
    public final int j;

    public static final class CancelFuseableMulticaster<T> implements InnerOperator<T, T>, Fuseable.QueueSubscription<T> {
        public final CoreSubscriber<? super T> a;
        public final PublishMulticasterParent b;
        public Fuseable.QueueSubscription<T> c;

        public CancelFuseableMulticaster(CoreSubscriber<? super T> coreSubscriber, PublishMulticasterParent publishMulticasterParent) {
            this.a = coreSubscriber;
            this.b = publishMulticasterParent;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.c.cancel();
            this.b.terminate();
        }

        @Override // java.util.Collection
        public void clear() {
            this.c.clear();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.c.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.onComplete();
            this.b.terminate();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.onError(th);
            this.b.terminate();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.c, subscription)) {
                this.c = Operators.as(subscription);
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            return this.c.poll();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.c.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            return this.c.requestFusion(i);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.c.size();
        }
    }

    public static final class FluxPublishMulticaster<T> extends Flux<T> implements InnerConsumer<T>, PublishMulticasterParent {
        public static final AtomicReferenceFieldUpdater<FluxPublishMulticaster, Subscription> t = AtomicReferenceFieldUpdater.newUpdater(FluxPublishMulticaster.class, Subscription.class, "k");
        public static final AtomicIntegerFieldUpdater<FluxPublishMulticaster> u = AtomicIntegerFieldUpdater.newUpdater(FluxPublishMulticaster.class, "l");
        public static final AtomicReferenceFieldUpdater<FluxPublishMulticaster, PublishMulticastInner[]> v = AtomicReferenceFieldUpdater.newUpdater(FluxPublishMulticaster.class, PublishMulticastInner[].class, "m");
        public static final PublishMulticastInner[] w = new PublishMulticastInner[0];
        public static final PublishMulticastInner[] x = new PublishMulticastInner[0];
        public final int g;
        public final int h;
        public final Supplier<? extends Queue<T>> i;
        public Queue<T> j;
        public volatile Subscription k;
        public volatile int l;
        public volatile PublishMulticastInner<T>[] m;
        public volatile boolean n;
        public volatile boolean o;
        public Throwable p;
        public final Context q;
        public int r;
        public int s;

        public FluxPublishMulticaster(int i, Supplier<? extends Queue<T>> supplier, Context context) {
            this.h = i;
            this.g = Operators.t(i);
            this.i = supplier;
            v.lazySet(this, w);
            this.q = context;
        }

        public boolean O1(PublishMulticastInner<T> publishMulticastInner) {
            PublishMulticastInner<T>[] publishMulticastInnerArr;
            PublishMulticastInner[] publishMulticastInnerArr2;
            do {
                publishMulticastInnerArr = this.m;
                if (publishMulticastInnerArr == x) {
                    return false;
                }
                int length = publishMulticastInnerArr.length;
                publishMulticastInnerArr2 = new PublishMulticastInner[length + 1];
                System.arraycopy(publishMulticastInnerArr, 0, publishMulticastInnerArr2, 0, length);
                publishMulticastInnerArr2[length] = publishMulticastInner;
            } while (!androidx.concurrent.futures.a.a(v, this, publishMulticastInnerArr, publishMulticastInnerArr2));
            return true;
        }

        public void P1() {
            if (u.getAndIncrement(this) != 0) {
                return;
            }
            if (this.s == 1) {
                R1();
            } else {
                Q1();
            }
        }

        public void Q1() {
            int i = this.r;
            int iAddAndGet = 1;
            do {
                if (this.o) {
                    if (this.k == Operators.cancelledSubscription()) {
                        this.j.clear();
                        return;
                    }
                    Queue<T> queue = this.j;
                    PublishMulticastInner<T>[] publishMulticastInnerArr = this.m;
                    int length = publishMulticastInnerArr.length;
                    if (length != 0) {
                        int i2 = 0;
                        long jMin = Long.MAX_VALUE;
                        for (PublishMulticastInner<T> publishMulticastInner : publishMulticastInnerArr) {
                            long j = publishMulticastInner.c;
                            if (j != Long.MIN_VALUE) {
                                jMin = Math.min(jMin, j);
                            }
                        }
                        long j2 = 0;
                        while (j2 != jMin) {
                            if (this.k == Operators.cancelledSubscription()) {
                                queue.clear();
                                return;
                            }
                            boolean z = this.n;
                            try {
                                T tPoll = queue.poll();
                                boolean z2 = tPoll == null;
                                if (z) {
                                    Throwable th = this.p;
                                    if (th != null) {
                                        queue.clear();
                                        PublishMulticastInner[] andSet = v.getAndSet(this, x);
                                        int length2 = andSet.length;
                                        while (i2 < length2) {
                                            andSet[i2].b.onError(th);
                                            i2++;
                                        }
                                        return;
                                    }
                                    if (z2) {
                                        PublishMulticastInner[] andSet2 = v.getAndSet(this, x);
                                        int length3 = andSet2.length;
                                        while (i2 < length3) {
                                            andSet2[i2].b.onComplete();
                                            i2++;
                                        }
                                        return;
                                    }
                                }
                                if (z2) {
                                    break;
                                }
                                for (PublishMulticastInner<T> publishMulticastInner2 : publishMulticastInnerArr) {
                                    publishMulticastInner2.b.onNext(tPoll);
                                }
                                j2++;
                                i++;
                                if (i == this.g) {
                                    this.k.request(i);
                                    i = 0;
                                }
                            } catch (Throwable th2) {
                                queue.clear();
                                this.p = Operators.onOperatorError(this.k, th2, this.q);
                                PublishMulticastInner[] andSet3 = v.getAndSet(this, x);
                                int length4 = andSet3.length;
                                while (i2 < length4) {
                                    andSet3[i2].b.onError(th2);
                                    i2++;
                                }
                                return;
                            }
                        }
                        if (j2 == jMin) {
                            if (this.k == Operators.cancelledSubscription()) {
                                queue.clear();
                                return;
                            }
                            if (this.n) {
                                Throwable th3 = this.p;
                                if (th3 != null) {
                                    queue.clear();
                                    PublishMulticastInner[] andSet4 = v.getAndSet(this, x);
                                    int length5 = andSet4.length;
                                    while (i2 < length5) {
                                        andSet4[i2].b.onError(th3);
                                        i2++;
                                    }
                                    return;
                                }
                                if (queue.isEmpty()) {
                                    PublishMulticastInner[] andSet5 = v.getAndSet(this, x);
                                    int length6 = andSet5.length;
                                    while (i2 < length6) {
                                        andSet5[i2].b.onComplete();
                                        i2++;
                                    }
                                    return;
                                }
                            }
                        }
                        if (j2 != 0) {
                            while (i2 < length) {
                                publishMulticastInnerArr[i2].s(j2);
                                i2++;
                            }
                        }
                    }
                }
                this.r = i;
                iAddAndGet = u.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void R1() {
            int iAddAndGet = 1;
            do {
                if (this.o) {
                    if (this.k == Operators.cancelledSubscription()) {
                        this.j.clear();
                        return;
                    }
                    Queue<T> queue = this.j;
                    PublishMulticastInner<T>[] publishMulticastInnerArr = this.m;
                    int length = publishMulticastInnerArr.length;
                    if (length != 0) {
                        int i = 0;
                        long jMin = Long.MAX_VALUE;
                        for (PublishMulticastInner<T> publishMulticastInner : publishMulticastInnerArr) {
                            long j = publishMulticastInner.c;
                            if (j != Long.MIN_VALUE) {
                                jMin = Math.min(jMin, j);
                            }
                        }
                        long j2 = 0;
                        while (j2 != jMin) {
                            if (this.k == Operators.cancelledSubscription()) {
                                queue.clear();
                                return;
                            }
                            try {
                                T tPoll = queue.poll();
                                if (tPoll == null) {
                                    PublishMulticastInner[] andSet = v.getAndSet(this, x);
                                    int length2 = andSet.length;
                                    while (i < length2) {
                                        andSet[i].b.onComplete();
                                        i++;
                                    }
                                    return;
                                }
                                for (PublishMulticastInner<T> publishMulticastInner2 : publishMulticastInnerArr) {
                                    publishMulticastInner2.b.onNext(tPoll);
                                }
                                j2++;
                            } catch (Throwable th) {
                                this.p = Operators.onOperatorError(this.k, th, this.q);
                                queue.clear();
                                PublishMulticastInner[] andSet2 = v.getAndSet(this, x);
                                int length3 = andSet2.length;
                                while (i < length3) {
                                    andSet2[i].b.onError(th);
                                    i++;
                                }
                                return;
                            }
                        }
                        if (this.k == Operators.cancelledSubscription()) {
                            queue.clear();
                            return;
                        }
                        if (queue.isEmpty()) {
                            PublishMulticastInner[] andSet3 = v.getAndSet(this, x);
                            int length4 = andSet3.length;
                            while (i < length4) {
                                andSet3[i].b.onComplete();
                                i++;
                            }
                            return;
                        }
                        if (j2 != 0) {
                            while (i < length) {
                                publishMulticastInnerArr[i].s(j2);
                                i++;
                            }
                        }
                    }
                }
                iAddAndGet = u.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void S1(PublishMulticastInner<T> publishMulticastInner) {
            PublishMulticastInner<T>[] publishMulticastInnerArr;
            PublishMulticastInner[] publishMulticastInnerArr2;
            do {
                publishMulticastInnerArr = this.m;
                if (publishMulticastInnerArr == x || publishMulticastInnerArr == w) {
                    return;
                }
                int length = publishMulticastInnerArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (publishMulticastInnerArr[i] == publishMulticastInner) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    publishMulticastInnerArr2 = w;
                } else {
                    PublishMulticastInner[] publishMulticastInnerArr3 = new PublishMulticastInner[length - 1];
                    System.arraycopy(publishMulticastInnerArr, 0, publishMulticastInnerArr3, 0, i);
                    System.arraycopy(publishMulticastInnerArr, i + 1, publishMulticastInnerArr3, i, (length - i) - 1);
                    publishMulticastInnerArr2 = publishMulticastInnerArr3;
                }
            } while (!androidx.concurrent.futures.a.a(v, this, publishMulticastInnerArr, publishMulticastInnerArr2));
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.q;
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) this.m);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.n = true;
            P1();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.n) {
                Operators.onErrorDropped(th, this.q);
                return;
            }
            this.p = th;
            this.n = true;
            P1();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t2) {
            if (this.n) {
                Operators.onNextDropped(t2, this.q);
            } else if (this.s == 2 || this.j.offer(t2)) {
                P1();
            } else {
                onError(Operators.onOperatorError(this.k, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), t2, this.q));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(t, this, subscription)) {
                if (subscription instanceof Fuseable.QueueSubscription) {
                    Fuseable.QueueSubscription queueSubscription = (Fuseable.QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.s = iRequestFusion;
                        this.j = queueSubscription;
                        this.n = true;
                        this.o = true;
                        P1();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.s = iRequestFusion;
                        this.j = queueSubscription;
                        this.o = true;
                        subscription.request(Operators.v(this.h));
                        return;
                    }
                }
                this.j = this.i.get();
                this.o = true;
                subscription.request(Operators.v(this.h));
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.k;
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.p;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.k == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.n);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.h);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                Queue<T> queue = this.j;
                return Integer.valueOf(queue != null ? queue.size() : 0);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
        public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
            PublishMulticastInner<T> publishMulticastInner = new PublishMulticastInner<>(this, coreSubscriber);
            coreSubscriber.onSubscribe(publishMulticastInner);
            if (O1(publishMulticastInner)) {
                if (publishMulticastInner.c == Long.MIN_VALUE) {
                    S1(publishMulticastInner);
                    return;
                } else {
                    P1();
                    return;
                }
            }
            Throwable th = this.p;
            if (th != null) {
                coreSubscriber.onError(th);
            } else {
                coreSubscriber.onComplete();
            }
        }

        @Override // reactor.core.publisher.FluxPublishMulticast.PublishMulticasterParent
        public void terminate() {
            Operators.terminate(t, this);
            if (u.getAndIncrement(this) == 0 && this.o) {
                this.j.clear();
            }
        }
    }

    public static final class PublishMulticastInner<T> implements InnerProducer<T> {
        public static final AtomicLongFieldUpdater<PublishMulticastInner> d = AtomicLongFieldUpdater.newUpdater(PublishMulticastInner.class, "c");
        public final FluxPublishMulticaster<T> a;
        public final CoreSubscriber<? super T> b;
        public volatile long c;

        public PublishMulticastInner(FluxPublishMulticaster<T> fluxPublishMulticaster, CoreSubscriber<? super T> coreSubscriber) {
            this.a = fluxPublishMulticaster;
            this.b = coreSubscriber;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.b;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (d.getAndSet(this, Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.a.S1(this);
                this.a.P1();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.g(d, this, j);
                this.a.P1();
            }
        }

        public void s(long j) {
            Operators.s(d, this, j);
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(Math.max(0L, this.c));
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.a;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(Long.MIN_VALUE == this.c);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public interface PublishMulticasterParent {
        void terminate();
    }

    public FluxPublishMulticast(Flux<? extends T> flux, Function<? super Flux<T>, ? extends Publisher<? extends R>> function, int i, Supplier<? extends Queue<T>> supplier) {
        super(flux);
        if (i < 1) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
        }
        this.j = i;
        Objects.requireNonNull(function, "transform");
        this.h = function;
        Objects.requireNonNull(supplier, "queueSupplier");
        this.i = supplier;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.j;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        FluxPublishMulticaster fluxPublishMulticaster = new FluxPublishMulticaster(this.j, this.i, coreSubscriber.currentContext());
        Publisher<? extends R> publisherApply = this.h.apply(fluxPublishMulticaster);
        Objects.requireNonNull(publisherApply, "The transform returned a null Publisher");
        Publisher<? extends R> publisher = publisherApply;
        if (publisher instanceof Fuseable) {
            publisher.subscribe(new CancelFuseableMulticaster(coreSubscriber, fluxPublishMulticaster));
        } else {
            publisher.subscribe(new CancelMulticaster(coreSubscriber, fluxPublishMulticaster));
        }
        return fluxPublishMulticaster;
    }

    public static final class CancelMulticaster<T> implements InnerOperator<T, T>, Fuseable.QueueSubscription<T> {
        public final CoreSubscriber<? super T> a;
        public final PublishMulticasterParent b;
        public Subscription c;

        public CancelMulticaster(CoreSubscriber<? super T> coreSubscriber, PublishMulticasterParent publishMulticasterParent) {
            this.a = coreSubscriber;
            this.b = publishMulticasterParent;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.c.cancel();
            this.b.terminate();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.onComplete();
            this.b.terminate();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.onError(th);
            this.b.terminate();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.c, subscription)) {
                this.c = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            return null;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.c.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            return 0;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return 0;
        }

        @Override // java.util.Collection
        public void clear() {
        }
    }
}
