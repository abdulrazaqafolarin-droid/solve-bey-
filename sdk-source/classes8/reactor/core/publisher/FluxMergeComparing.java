package reactor.core.publisher;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxMergeComparing<T> extends Flux<T> implements SourceProducer<T> {
    public final int g;
    public final Comparator<? super T> h;
    public final Publisher<? extends T>[] i;
    public final boolean j;
    public final boolean k;

    public static final class MergeOrderedInnerSubscriber<T> implements InnerOperator<T, T> {
        public static final AtomicReferenceFieldUpdater<MergeOrderedInnerSubscriber, Subscription> h = AtomicReferenceFieldUpdater.newUpdater(MergeOrderedInnerSubscriber.class, Subscription.class, "g");
        public final MergeOrderedMainProducer<T> a;
        public final int b;
        public final int c;
        public final Queue<T> d;
        public int e;
        public volatile boolean f;
        public volatile Subscription g;

        public MergeOrderedInnerSubscriber(MergeOrderedMainProducer<T> mergeOrderedMainProducer, int i) {
            this.a = mergeOrderedMainProducer;
            this.b = i;
            this.c = i - (i >> 2);
            this.d = (Queue) Queues.get(i).get();
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Subscription andSet = h.getAndSet(this, this);
            if (andSet == null || andSet == this) {
                return;
            }
            andSet.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f = true;
            this.a.H();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.I(this, th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.a.g || this.f) {
                Operators.onNextDropped(t, actual().currentContext());
            } else {
                this.d.offer(t);
                this.a.H();
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(h, this, subscription)) {
                subscription.request(this.b);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            int i = this.e + 1;
            if (i != this.c) {
                this.e = i;
                return;
            }
            this.e = 0;
            Subscription subscription = this.g;
            if (subscription != this) {
                subscription.request(i);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.b);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.f);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.d.size());
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public static final class MergeOrderedMainProducer<T> implements InnerProducer<T> {
        public static final Object m = new Object();
        public static final AtomicReferenceFieldUpdater<MergeOrderedMainProducer, Throwable> n = AtomicReferenceFieldUpdater.newUpdater(MergeOrderedMainProducer.class, Throwable.class, "h");
        public static final AtomicIntegerFieldUpdater<MergeOrderedMainProducer> o = AtomicIntegerFieldUpdater.newUpdater(MergeOrderedMainProducer.class, "i");
        public static final AtomicLongFieldUpdater<MergeOrderedMainProducer> p = AtomicLongFieldUpdater.newUpdater(MergeOrderedMainProducer.class, "j");
        public static final AtomicLongFieldUpdater<MergeOrderedMainProducer> q = AtomicLongFieldUpdater.newUpdater(MergeOrderedMainProducer.class, "k");
        public static final AtomicIntegerFieldUpdater<MergeOrderedMainProducer> r = AtomicIntegerFieldUpdater.newUpdater(MergeOrderedMainProducer.class, "l");
        public final CoreSubscriber<? super T> a;
        public final MergeOrderedInnerSubscriber<T>[] b;
        public final Comparator<? super T> c;
        public final Object[] d;
        public final boolean e;
        public final boolean f;
        public boolean g;
        public volatile Throwable h;
        public volatile int i;
        public volatile long j;
        public volatile long k;
        public volatile int l;

        public MergeOrderedMainProducer(CoreSubscriber<? super T> coreSubscriber, Comparator<? super T> comparator, int i, int i2, boolean z, boolean z2) {
            this.a = coreSubscriber;
            this.c = comparator;
            this.e = z;
            this.f = z2;
            this.b = new MergeOrderedInnerSubscriber[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                this.b[i3] = new MergeOrderedInnerSubscriber<>(this, i);
            }
            this.d = new Object[i2];
        }

        public void H() {
            Comparator<? super T> comparator;
            int i;
            Comparator<? super T> comparator2;
            int i2;
            if (r.getAndIncrement(this) != 0) {
                return;
            }
            CoreSubscriber<? super T> coreSubscriber = this.a;
            Comparator<? super T> comparator3 = this.c;
            MergeOrderedInnerSubscriber<T>[] mergeOrderedInnerSubscriberArr = this.b;
            int length = mergeOrderedInnerSubscriberArr.length;
            Object[] objArr = this.d;
            long j = this.k;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.j;
                while (true) {
                    boolean z = this.g;
                    if (this.i != 0) {
                        Arrays.fill(objArr, (Object) null);
                        for (MergeOrderedInnerSubscriber<T> mergeOrderedInnerSubscriber : mergeOrderedInnerSubscriberArr) {
                            mergeOrderedInnerSubscriber.d.clear();
                        }
                        return;
                    }
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
                    while (i3 < length) {
                        Object obj = objArr[i3];
                        Comparator<? super T> comparator4 = comparator3;
                        Object obj2 = m;
                        if (obj == obj2) {
                            i5++;
                            i4++;
                            i2 = iAddAndGet;
                        } else {
                            if (obj == null) {
                                boolean z2 = mergeOrderedInnerSubscriberArr[i3].f;
                                i2 = iAddAndGet;
                                T tPoll = mergeOrderedInnerSubscriberArr[i3].d.poll();
                                if (tPoll != null) {
                                    objArr[i3] = tPoll;
                                } else if (z2) {
                                    objArr[i3] = obj2;
                                    i5++;
                                }
                            } else {
                                i2 = iAddAndGet;
                            }
                            i4++;
                        }
                        i3++;
                        comparator3 = comparator4;
                        iAddAndGet = i2;
                    }
                    comparator = comparator3;
                    i = iAddAndGet;
                    if (b(z || i5 == length, coreSubscriber)) {
                        return;
                    }
                    boolean z3 = this.f;
                    if ((z3 && i4 != length) || ((!z3 && (i4 == 0 || i4 == i5)) || j >= j2)) {
                        break;
                    }
                    int length2 = objArr.length;
                    int i6 = -1;
                    Object obj3 = null;
                    int i7 = 0;
                    int i8 = 0;
                    while (i7 < length2) {
                        Object obj4 = objArr[i7];
                        if (obj4 == m || obj4 == null) {
                            comparator2 = comparator;
                        } else {
                            if (obj3 != null) {
                                comparator2 = comparator;
                                try {
                                    if (comparator2.compare(obj3, obj4) > 0) {
                                    }
                                } catch (Throwable th) {
                                    Exceptions.addThrowable(n, this, th);
                                    cancel();
                                    coreSubscriber.onError(Exceptions.terminate(n, this));
                                    return;
                                }
                            } else {
                                comparator2 = comparator;
                            }
                            obj3 = obj4;
                            i6 = i8;
                        }
                        i8++;
                        i7++;
                        comparator = comparator2;
                    }
                    Comparator<? super T> comparator5 = comparator;
                    if (i6 >= 0) {
                        objArr[i6] = null;
                        coreSubscriber.onNext(obj3);
                        j++;
                        mergeOrderedInnerSubscriberArr[i6].request(1L);
                    }
                    iAddAndGet = i;
                    comparator3 = comparator5;
                }
                this.k = j;
                iAddAndGet = r.addAndGet(this, -i);
                if (iAddAndGet == 0) {
                    return;
                } else {
                    comparator3 = comparator;
                }
            }
        }

        public void I(MergeOrderedInnerSubscriber<T> mergeOrderedInnerSubscriber, Throwable th) {
            Throwable thOnNextInnerError = Operators.onNextInnerError(th, actual().currentContext(), this);
            if (thOnNextInnerError == null) {
                mergeOrderedInnerSubscriber.f = true;
                H();
            } else if (!Exceptions.addThrowable(n, this, thOnNextInnerError)) {
                mergeOrderedInnerSubscriber.f = true;
                Operators.onErrorDropped(thOnNextInnerError, this.a.currentContext());
            } else {
                if (!this.e) {
                    this.g = true;
                }
                mergeOrderedInnerSubscriber.f = true;
                H();
            }
        }

        public void J(Publisher<? extends T>[] publisherArr) {
            if (publisherArr.length != this.b.length) {
                throw new IllegalArgumentException("must subscribe with " + this.b.length + " sources");
            }
            for (int i = 0; i < publisherArr.length; i++) {
                Objects.requireNonNull(publisherArr[i], "subscribed with a null source: sources[" + i + "]");
                publisherArr[i].subscribe(this.b[i]);
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public boolean b(boolean z, Subscriber<?> subscriber) {
            if (this.i != 0) {
                u();
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.e) {
                Throwable th = this.h;
                if (th == null || th == Exceptions.TERMINATED) {
                    subscriber.onComplete();
                } else {
                    subscriber.onError(Exceptions.terminate(n, this));
                }
            } else {
                Throwable th2 = this.h;
                if (th2 == null || th2 == Exceptions.TERMINATED) {
                    subscriber.onComplete();
                } else {
                    Throwable thTerminate = Exceptions.terminate(n, this);
                    cancel();
                    u();
                    subscriber.onError(thTerminate);
                }
            }
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (o.compareAndSet(this, 0, 1)) {
                for (MergeOrderedInnerSubscriber<T> mergeOrderedInnerSubscriber : this.b) {
                    mergeOrderedInnerSubscriber.cancel();
                }
                if (r.getAndIncrement(this) == 0) {
                    u();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            Operators.addCap(p, this, j);
            H();
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.i > 0);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.h;
            }
            if (attr == Scannable.Attr.DELAY_ERROR) {
                return Boolean.valueOf(this.e);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.j - this.k);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        public final void u() {
            Context contextCurrentContext = actual().currentContext();
            for (Object obj : this.d) {
                if (obj != m) {
                    Operators.onDiscard(obj, contextCurrentContext);
                }
            }
            Arrays.fill(this.d, (Object) null);
            for (MergeOrderedInnerSubscriber<T> mergeOrderedInnerSubscriber : this.b) {
                Operators.onDiscardQueueWithClear(mergeOrderedInnerSubscriber.d, contextCurrentContext, null);
            }
        }
    }

    @SafeVarargs
    public FluxMergeComparing(int i, Comparator<? super T> comparator, boolean z, boolean z2, Publisher<? extends T>... publisherArr) {
        if (i <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
        }
        Objects.requireNonNull(publisherArr, "sources must be non-null");
        this.i = publisherArr;
        for (int i2 = 0; i2 < publisherArr.length; i2++) {
            if (publisherArr[i2] == null) {
                throw new NullPointerException("sources[" + i2 + "] is null");
            }
        }
        this.g = i;
        this.h = comparator;
        this.j = z;
        this.k = z2;
    }

    public FluxMergeComparing<T> O1(Publisher<? extends T> publisher, Comparator<? super T> comparator) {
        Publisher<? extends T>[] publisherArr = this.i;
        int length = publisherArr.length;
        Publisher[] publisherArr2 = new Publisher[length + 1];
        System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
        publisherArr2[length] = publisher;
        if (this.h.equals(comparator)) {
            return new FluxMergeComparing<>(this.g, this.h, this.j, this.k, publisherArr2);
        }
        return new FluxMergeComparing<>(this.g, this.h.thenComparing((Comparator<? super Object>) comparator), this.j, this.k, publisherArr2);
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.g;
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            Publisher<? extends T>[] publisherArr = this.i;
            if (publisherArr.length > 0) {
                return publisherArr[0];
            }
            return null;
        }
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(this.g);
        }
        if (attr == Scannable.Attr.DELAY_ERROR) {
            return Boolean.valueOf(this.j);
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        MergeOrderedMainProducer mergeOrderedMainProducer = new MergeOrderedMainProducer(coreSubscriber, this.h, this.g, this.i.length, this.j, this.k);
        coreSubscriber.onSubscribe(mergeOrderedMainProducer);
        mergeOrderedMainProducer.J(this.i);
    }
}
