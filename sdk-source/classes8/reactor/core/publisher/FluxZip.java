package reactor.core.publisher;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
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
final class FluxZip<T, R> extends Flux<R> implements SourceProducer<R> {
    public final Publisher<? extends T>[] g;
    public final Iterable<? extends Publisher<? extends T>> h;
    public final Function<? super Object[], ? extends R> i;
    public final Supplier<? extends Queue<T>> j;
    public final int k;

    public static final class PairwiseZipper<R> implements Function<Object[], R> {
        public final BiFunction[] a;

        public PairwiseZipper(BiFunction[] biFunctionArr) {
            this.a = biFunctionArr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.function.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) {
            int i = 1;
            T t = (R) this.a[0].apply(objArr[0], objArr[1]);
            while (true) {
                BiFunction[] biFunctionArr = this.a;
                if (i >= biFunctionArr.length) {
                    return (R) t;
                }
                BiFunction biFunction = biFunctionArr[i];
                i++;
                t = (R) biFunction.apply(t, objArr[i]);
            }
        }

        public PairwiseZipper b(BiFunction biFunction) {
            BiFunction[] biFunctionArr = this.a;
            int length = biFunctionArr.length;
            BiFunction[] biFunctionArr2 = new BiFunction[length + 1];
            System.arraycopy(biFunctionArr, 0, biFunctionArr2, 0, length);
            biFunctionArr2[length] = biFunction;
            return new PairwiseZipper(biFunctionArr2);
        }
    }

    public static final class ZipCoordinator<T, R> implements InnerProducer<R> {
        public static final AtomicIntegerFieldUpdater<ZipCoordinator> i = AtomicIntegerFieldUpdater.newUpdater(ZipCoordinator.class, "d");
        public static final AtomicLongFieldUpdater<ZipCoordinator> j = AtomicLongFieldUpdater.newUpdater(ZipCoordinator.class, "e");
        public static final AtomicReferenceFieldUpdater<ZipCoordinator, Throwable> k = AtomicReferenceFieldUpdater.newUpdater(ZipCoordinator.class, Throwable.class, "f");
        public final CoreSubscriber<? super R> a;
        public final ZipInner<T>[] b;
        public final Function<? super Object[], ? extends R> c;
        public volatile int d;
        public volatile long e;
        public volatile Throwable f;
        public volatile boolean g;
        public final Object[] h;

        public ZipCoordinator(CoreSubscriber<? super R> coreSubscriber, Function<? super Object[], ? extends R> function, int i2, Supplier<? extends Queue<T>> supplier, int i3) {
            this.a = coreSubscriber;
            this.c = function;
            ZipInner<T>[] zipInnerArr = new ZipInner[i2];
            for (int i4 = 0; i4 < i2; i4++) {
                zipInnerArr[i4] = new ZipInner<>(this, i3, i4, supplier);
            }
            this.h = new Object[i2];
            this.b = zipInnerArr;
        }

        public static int b(ZipCoordinator<?, ?> zipCoordinator) {
            int i2;
            do {
                i2 = zipCoordinator.d;
                if (i2 == Integer.MIN_VALUE) {
                    return Queues.CAPACITY_UNSURE;
                }
            } while (!i.compareAndSet(zipCoordinator, i2, i2 + 1));
            return i2;
        }

        public void H(int i2) {
            Context contextCurrentContext = this.a.currentContext();
            Object[] objArr = this.h;
            Operators.onDiscardMultiple(Arrays.asList(objArr), contextCurrentContext);
            Arrays.fill(objArr, (Object) null);
            while (true) {
                for (ZipInner<T> zipInner : this.b) {
                    Queue<T> queue = zipInner.f;
                    int i3 = zipInner.j;
                    if (queue != null) {
                        if (i3 == 2) {
                            queue.clear();
                        } else {
                            Operators.onDiscardQueueWithClear(queue, contextCurrentContext, null);
                        }
                    }
                }
                int i4 = this.d;
                if (i2 != i4) {
                    i2 = i4;
                } else if (i.compareAndSet(this, i2, Queues.CAPACITY_UNSURE)) {
                    return;
                } else {
                    i2 = this.d;
                }
            }
        }

        public void I(@Nullable ZipInner<T> zipInner, @Nullable Object obj) {
            int iB = b(this);
            if (iB != 0) {
                if (zipInner != null) {
                    if (zipInner.j == 2 && iB == Integer.MIN_VALUE) {
                        zipInner.f.clear();
                        return;
                    } else {
                        if (obj == null || !this.g) {
                            return;
                        }
                        Operators.onDiscard(obj, this.a.currentContext());
                        return;
                    }
                }
                return;
            }
            CoreSubscriber<? super R> coreSubscriber = this.a;
            ZipInner<T>[] zipInnerArr = this.b;
            int length = zipInnerArr.length;
            Object[] objArr = this.h;
            int iAddAndGet = 1;
            do {
                long j2 = this.e;
                long j3 = 0;
                while (j2 != j3) {
                    if (this.g) {
                        H(iAddAndGet);
                        return;
                    }
                    if (this.f != null) {
                        u();
                        H(iAddAndGet);
                        coreSubscriber.onError(Exceptions.terminate(k, this));
                        return;
                    }
                    boolean z = false;
                    for (int i2 = 0; i2 < length; i2++) {
                        ZipInner<T> zipInner2 = zipInnerArr[i2];
                        if (objArr[i2] == null) {
                            try {
                                boolean z2 = zipInner2.i;
                                Queue<T> queue = zipInner2.f;
                                T tPoll = queue != null ? queue.poll() : null;
                                boolean z3 = tPoll == null;
                                if (z2 && z3) {
                                    u();
                                    H(iAddAndGet);
                                    coreSubscriber.onComplete();
                                    return;
                                } else if (z3) {
                                    z = true;
                                } else {
                                    objArr[i2] = tPoll;
                                }
                            } catch (Throwable th) {
                                Throwable thOnOperatorError = Operators.onOperatorError(th, this.a.currentContext());
                                u();
                                H(iAddAndGet);
                                AtomicReferenceFieldUpdater<ZipCoordinator, Throwable> atomicReferenceFieldUpdater = k;
                                Exceptions.addThrowable(atomicReferenceFieldUpdater, this, thOnOperatorError);
                                coreSubscriber.onError(Exceptions.terminate(atomicReferenceFieldUpdater, this));
                                return;
                            }
                        }
                    }
                    if (z) {
                        break;
                    }
                    try {
                        R rApply = this.c.apply(objArr.clone());
                        Objects.requireNonNull(rApply, "The zipper returned a null value");
                        coreSubscriber.onNext(rApply);
                        j3++;
                        Arrays.fill(objArr, (Object) null);
                    } catch (Throwable th2) {
                        Throwable thOnOperatorError2 = Operators.onOperatorError(null, th2, objArr.clone(), this.a.currentContext());
                        u();
                        H(iAddAndGet);
                        AtomicReferenceFieldUpdater<ZipCoordinator, Throwable> atomicReferenceFieldUpdater2 = k;
                        Exceptions.addThrowable(atomicReferenceFieldUpdater2, this, thOnOperatorError2);
                        coreSubscriber.onError(Exceptions.terminate(atomicReferenceFieldUpdater2, this));
                        return;
                    }
                }
                if (j2 == j3) {
                    if (this.g) {
                        return;
                    }
                    if (this.f != null) {
                        u();
                        H(iAddAndGet);
                        coreSubscriber.onError(Exceptions.terminate(k, this));
                        return;
                    }
                    for (int i3 = 0; i3 < length; i3++) {
                        ZipInner<T> zipInner3 = zipInnerArr[i3];
                        if (objArr[i3] == null) {
                            try {
                                boolean z4 = zipInner3.i;
                                Queue<T> queue2 = zipInner3.f;
                                T tPoll2 = queue2 != null ? queue2.poll() : null;
                                boolean z5 = tPoll2 == null;
                                if (z4 && z5) {
                                    u();
                                    H(iAddAndGet);
                                    coreSubscriber.onComplete();
                                    return;
                                } else if (!z5) {
                                    objArr[i3] = tPoll2;
                                }
                            } catch (Throwable th3) {
                                Throwable thOnOperatorError3 = Operators.onOperatorError(null, th3, objArr, this.a.currentContext());
                                u();
                                H(iAddAndGet);
                                AtomicReferenceFieldUpdater<ZipCoordinator, Throwable> atomicReferenceFieldUpdater3 = k;
                                Exceptions.addThrowable(atomicReferenceFieldUpdater3, this, thOnOperatorError3);
                                coreSubscriber.onError(Exceptions.terminate(atomicReferenceFieldUpdater3, this));
                                return;
                            }
                        }
                    }
                }
                if (j3 != 0) {
                    for (ZipInner<T> zipInner4 : zipInnerArr) {
                        zipInner4.u(j3);
                    }
                    if (j2 != Long.MAX_VALUE) {
                        j.addAndGet(this, -j3);
                    }
                }
                iAddAndGet = i.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void J(Throwable th, int i2) {
            if (Exceptions.addThrowable(k, this, th)) {
                I(null, null);
            } else {
                Operators.onErrorDropped(th, this.a.currentContext());
            }
        }

        public void K(Publisher<? extends T>[] publisherArr, int i2) {
            ZipInner<T>[] zipInnerArr = this.b;
            for (int i3 = 0; i3 < i2 && !this.g && this.f == null; i3++) {
                ZipInner<T> zipInner = zipInnerArr[i3];
                try {
                    publisherArr[i3].subscribe(zipInner);
                } catch (Throwable th) {
                    Operators.reportThrowInSubscribe(zipInner, th);
                }
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super R> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.g) {
                return;
            }
            this.g = true;
            u();
            if (i.getAndIncrement(this) == 0) {
                H(1);
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) this.b);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            if (Operators.validate(j2)) {
                Operators.addCap(j, this, j2);
                I(null, null);
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.e);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.f;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.g);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u() {
            for (ZipInner<T> zipInner : this.b) {
                zipInner.b();
            }
        }
    }

    public static final class ZipInner<T> implements InnerConsumer<T> {
        public static final AtomicReferenceFieldUpdater<ZipInner, Subscription> k = AtomicReferenceFieldUpdater.newUpdater(ZipInner.class, Subscription.class, "g");
        public final ZipCoordinator<T, ?> a;
        public final int b;
        public final int c;
        public final int d;
        public final Supplier<? extends Queue<T>> e;
        public volatile Queue<T> f;
        public volatile Subscription g;
        public long h;
        public volatile boolean i;
        public int j;

        public ZipInner(ZipCoordinator<T, ?> zipCoordinator, int i, int i2, Supplier<? extends Queue<T>> supplier) {
            this.a = zipCoordinator;
            this.b = i;
            this.d = i2;
            this.e = supplier;
            this.c = Operators.t(i);
        }

        public void b() {
            Operators.terminate(k, this);
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.i = true;
            this.a.I(this, null);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.i) {
                Operators.onErrorDropped(th, currentContext());
            } else {
                this.i = true;
                this.a.J(th, this.d);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.j == 2 || this.f.offer(t)) {
                this.a.I(this, t);
            } else {
                Operators.onDiscard(t, currentContext());
                onError(Operators.onOperatorError(this.g, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(k, this, subscription)) {
                if (subscription instanceof Fuseable.QueueSubscription) {
                    Fuseable.QueueSubscription queueSubscription = (Fuseable.QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.j = 1;
                        this.f = queueSubscription;
                        this.i = true;
                        this.a.I(this, null);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.j = 2;
                        this.f = queueSubscription;
                    } else {
                        this.f = this.e.get();
                    }
                } else {
                    this.f = this.e.get();
                }
                subscription.request(Operators.v(this.b));
                this.a.I(this, null);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.g == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.f != null ? this.f.size() : 0);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.i && this.g != Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.b);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        public void u(long j) {
            if (this.j != 1) {
                long j2 = this.h + j;
                if (j2 < this.c) {
                    this.h = j2;
                } else {
                    this.h = 0L;
                    this.g.request(j2);
                }
            }
        }
    }

    public static final class ZipSingleCoordinator<T, R> extends Operators.MonoSubscriber<R, R> {
        public static final AtomicIntegerFieldUpdater<ZipSingleCoordinator> g = AtomicIntegerFieldUpdater.newUpdater(ZipSingleCoordinator.class, "f");
        public final Function<? super Object[], ? extends R> c;
        public final Object[] d;
        public final ZipSingleSubscriber<T>[] e;
        public volatile int f;

        public ZipSingleCoordinator(CoreSubscriber<? super R> coreSubscriber, Object[] objArr, int i, int i2, Function<? super Object[], ? extends R> function) {
            super(coreSubscriber);
            this.c = function;
            this.d = objArr;
            ZipSingleSubscriber<T>[] zipSingleSubscriberArr = new ZipSingleSubscriber[i];
            for (int i3 = 0; i3 < i; i3++) {
                if (objArr[i3] == null) {
                    zipSingleSubscriberArr[i3] = new ZipSingleSubscriber<>(this, i3);
                }
            }
            this.e = zipSingleSubscriberArr;
            g.lazySet(this, i - i2);
        }

        public void H(Throwable th, int i) {
            if (g.getAndSet(this, 0) <= 0) {
                Operators.onErrorDropped(th, this.actual.currentContext());
            } else {
                b();
                this.actual.onError(th);
            }
        }

        public void I(T t, int i) {
            Object[] objArr = this.d;
            objArr[i] = t;
            int iDecrementAndGet = g.decrementAndGet(this);
            if (iDecrementAndGet != 0) {
                if (iDecrementAndGet < 0) {
                    Operators.onDiscard(t, this.actual.currentContext());
                    return;
                }
                return;
            }
            try {
                R rApply = this.c.apply(objArr);
                Objects.requireNonNull(rApply, "The zipper returned a null value");
                complete(rApply);
            } catch (Throwable th) {
                CoreSubscriber<? super O> coreSubscriber = this.actual;
                coreSubscriber.onError(Operators.onOperatorError(this, th, t, coreSubscriber.currentContext()));
            }
        }

        public void J(int i, Publisher<? extends T>[] publisherArr) {
            ZipSingleSubscriber<T>[] zipSingleSubscriberArr = this.e;
            for (int i2 = 0; i2 < i && this.f > 0 && !isCancelled(); i2++) {
                ZipSingleSubscriber<T> zipSingleSubscriber = zipSingleSubscriberArr[i2];
                if (zipSingleSubscriber != null) {
                    try {
                        publisherArr[i2].subscribe(zipSingleSubscriber);
                    } catch (Throwable th) {
                        Operators.reportThrowInSubscribe(zipSingleSubscriber, th);
                    }
                }
            }
        }

        public void b() {
            for (ZipSingleSubscriber<T> zipSingleSubscriber : this.e) {
                if (zipSingleSubscriber != null) {
                    zipSingleSubscriber.dispose();
                }
            }
            Operators.onDiscardMultiple(Arrays.asList(this.d), this.actual.currentContext());
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            if (g.getAndSet(this, 0) > 0) {
                b();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // reactor.core.publisher.Operators.MonoSubscriber
        public void discard(R r) {
            if (r != 0) {
                if (r instanceof Iterable) {
                    Operators.onDiscardMultiple((Iterator<?>) ((Iterable) r).iterator(), true, this.actual.currentContext());
                } else if (r.getClass().isArray()) {
                    Operators.onDiscardMultiple(Arrays.asList((Object[]) r), this.actual.currentContext());
                } else {
                    Operators.onDiscard(r, this.actual.currentContext());
                }
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) this.e);
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            z = false;
            boolean z = false;
            if (attr != Scannable.Attr.TERMINATED) {
                if (attr == Scannable.Attr.BUFFERED) {
                    return Integer.valueOf(this.f > 0 ? this.d.length : 0);
                }
                return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
            }
            if (this.f == 0 && !isCancelled()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }

        public void u(int i) {
            if (g.getAndSet(this, 0) > 0) {
                b();
                this.actual.onComplete();
            }
        }
    }

    public static final class ZipSingleSubscriber<T> implements InnerConsumer<T>, Disposable {
        public static final AtomicReferenceFieldUpdater<ZipSingleSubscriber, Subscription> f = AtomicReferenceFieldUpdater.newUpdater(ZipSingleSubscriber.class, Subscription.class, "c");
        public final ZipSingleCoordinator<T, ?> a;
        public final int b;
        public volatile Subscription c;
        public boolean d;
        public boolean e;

        public ZipSingleSubscriber(ZipSingleCoordinator<T, ?> zipSingleCoordinator, int i) {
            this.a = zipSingleCoordinator;
            this.b = i;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            Operators.terminate(f, this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.e || this.d) {
                return;
            }
            this.d = true;
            this.a.u(this.b);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e || this.d) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.d = true;
                this.a.H(th, this.b);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.d) {
                Operators.onNextDropped(t, this.a.currentContext());
            }
            if (this.e) {
                Operators.onDiscard(t, this.a.currentContext());
                return;
            }
            this.e = true;
            Operators.terminate(f, this);
            this.a.I(t, this.b);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(f, this, subscription)) {
                this.c = subscription;
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            z = true;
            boolean z = true;
            if (attr == Scannable.Attr.TERMINATED) {
                if (!this.d && !this.e) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.c == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.a.d[this.b] == null ? 0 : 1);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public <U> FluxZip(Publisher<? extends T> publisher, Publisher<? extends U> publisher2, BiFunction<? super T, ? super U, ? extends R> biFunction, Supplier<? extends Queue<T>> supplier, int i) {
        this(new Publisher[]{publisher, publisher2}, new PairwiseZipper(new BiFunction[]{biFunction}), supplier, i);
        Objects.requireNonNull(publisher, "p1");
        Objects.requireNonNull(publisher2, "p2");
        Objects.requireNonNull(biFunction, "zipper2");
    }

    public void O1(CoreSubscriber<? super R> coreSubscriber, Publisher<? extends T>[] publisherArr) {
        int length = publisherArr.length;
        Object[] objArr = null;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            Publisher<? extends T> publisher = publisherArr[i2];
            if (publisher == null) {
                Operators.error(coreSubscriber, new NullPointerException("The sources contained a null Publisher"));
                return;
            }
            if (publisher instanceof Callable) {
                try {
                    Object objCall = ((Callable) publisher).call();
                    if (objCall == null) {
                        Operators.complete(coreSubscriber);
                        return;
                    }
                    if (objArr == null) {
                        objArr = new Object[length];
                    }
                    objArr[i2] = objCall;
                    i++;
                } catch (Throwable th) {
                    Operators.error(coreSubscriber, Operators.onOperatorError(th, coreSubscriber.currentContext()));
                    return;
                }
            }
        }
        P1(coreSubscriber, publisherArr, objArr, length, i);
    }

    public void P1(CoreSubscriber<? super R> coreSubscriber, Publisher<? extends T>[] publisherArr, @Nullable Object[] objArr, int i, int i2) {
        if (i2 == 0 || objArr == null) {
            ZipCoordinator zipCoordinator = new ZipCoordinator(coreSubscriber, this.i, i, this.j, this.k);
            coreSubscriber.onSubscribe(zipCoordinator);
            zipCoordinator.K(publisherArr, i);
        } else {
            if (i != i2) {
                ZipSingleCoordinator zipSingleCoordinator = new ZipSingleCoordinator(coreSubscriber, objArr, i, i2, this.i);
                coreSubscriber.onSubscribe(zipSingleCoordinator);
                zipSingleCoordinator.J(i, publisherArr);
                return;
            }
            Operators.MonoSubscriber monoSubscriber = new Operators.MonoSubscriber(coreSubscriber);
            coreSubscriber.onSubscribe(monoSubscriber);
            try {
                R rApply = this.i.apply(objArr);
                Objects.requireNonNull(rApply, "The zipper returned a null value");
                monoSubscriber.complete(rApply);
            } catch (Throwable th) {
                coreSubscriber.onError(Operators.onOperatorError(th, coreSubscriber.currentContext()));
            }
        }
    }

    public void Q1(CoreSubscriber<? super R> coreSubscriber, Iterable<? extends Publisher<? extends T>> iterable) {
        Object[] objArr = new Object[8];
        Publisher<? extends T>[] publisherArr = new Publisher[8];
        int i = 0;
        int i2 = 0;
        for (Publisher<? extends T> publisher : iterable) {
            if (publisher == null) {
                Operators.error(coreSubscriber, Operators.onOperatorError(new NullPointerException("The sourcesIterable returned a null Publisher"), coreSubscriber.currentContext()));
                return;
            }
            if (publisher instanceof Callable) {
                try {
                    Object objCall = ((Callable) publisher).call();
                    if (objCall == null) {
                        Operators.complete(coreSubscriber);
                        return;
                    }
                    if (i == objArr.length) {
                        int i3 = (i >> 1) + i;
                        Object[] objArr2 = new Object[i3];
                        System.arraycopy(objArr, 0, objArr2, 0, i);
                        Publisher<? extends T>[] publisherArr2 = new Publisher[i3];
                        System.arraycopy(publisherArr, 0, publisherArr2, 0, i);
                        publisherArr = publisherArr2;
                        objArr = objArr2;
                    }
                    objArr[i] = objCall;
                    i2++;
                } catch (Throwable th) {
                    Operators.error(coreSubscriber, Operators.onOperatorError(th, coreSubscriber.currentContext()));
                    return;
                }
            } else {
                if (i == publisherArr.length) {
                    int i4 = (i >> 1) + i;
                    Object[] objArr3 = new Object[i4];
                    System.arraycopy(objArr, 0, objArr3, 0, i);
                    Publisher<? extends T>[] publisherArr3 = new Publisher[i4];
                    System.arraycopy(publisherArr, 0, publisherArr3, 0, i);
                    publisherArr = publisherArr3;
                    objArr = objArr3;
                }
                publisherArr[i] = publisher;
            }
            i++;
        }
        if (i == 0) {
            Operators.complete(coreSubscriber);
        } else {
            P1(coreSubscriber, publisherArr, i < objArr.length ? Arrays.copyOfRange(objArr, 0, i, objArr.getClass()) : objArr, i, i2);
        }
    }

    @Nullable
    public FluxZip<T, R> R1(Publisher publisher, BiFunction biFunction) {
        Publisher<? extends T>[] publisherArr = this.g;
        if (publisherArr == null || !(this.i instanceof PairwiseZipper)) {
            return null;
        }
        int length = publisherArr.length;
        Publisher[] publisherArr2 = new Publisher[length + 1];
        System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
        publisherArr2[length] = publisher;
        return new FluxZip<>(publisherArr2, ((PairwiseZipper) this.i).b(biFunction), this.j, this.k);
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.k;
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(this.k);
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super R> coreSubscriber) {
        Publisher<? extends T>[] publisherArr = this.g;
        try {
            if (publisherArr != null) {
                O1(coreSubscriber, publisherArr);
            } else {
                Q1(coreSubscriber, this.h);
            }
        } catch (Throwable th) {
            Operators.reportThrowInSubscribe(coreSubscriber, th);
        }
    }

    public FluxZip(Publisher<? extends T>[] publisherArr, Function<? super Object[], ? extends R> function, Supplier<? extends Queue<T>> supplier, int i) {
        if (i > 0) {
            Objects.requireNonNull(publisherArr, "sources");
            this.g = publisherArr;
            if (publisherArr.length != 0) {
                this.h = null;
                Objects.requireNonNull(function, "zipper");
                this.i = function;
                Objects.requireNonNull(supplier, "queueSupplier");
                this.j = supplier;
                this.k = i;
                return;
            }
            throw new IllegalArgumentException("at least one source is required");
        }
        throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
    }

    public FluxZip(Iterable<? extends Publisher<? extends T>> iterable, Function<? super Object[], ? extends R> function, Supplier<? extends Queue<T>> supplier, int i) {
        if (i > 0) {
            this.g = null;
            Objects.requireNonNull(iterable, "sourcesIterable");
            this.h = iterable;
            Objects.requireNonNull(function, "zipper");
            this.i = function;
            Objects.requireNonNull(supplier, "queueSupplier");
            this.j = supplier;
            this.k = i;
            return;
        }
        throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
    }
}
