package reactor.core.publisher;

import java.util.Iterator;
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
final class FluxCombineLatest<T, R> extends Flux<R> implements Fuseable, SourceProducer<R> {
    public final Publisher<? extends T>[] g;
    public final Iterable<? extends Publisher<? extends T>> h;
    public final Function<Object[], R> i;
    public final Supplier<? extends Queue<SourceAndArray>> j;
    public final int k;

    public static final class CombineLatestCoordinator<T, R> implements Fuseable.QueueSubscription<R>, InnerProducer<R> {
        public static final AtomicLongFieldUpdater<CombineLatestCoordinator> n = AtomicLongFieldUpdater.newUpdater(CombineLatestCoordinator.class, "j");
        public static final AtomicIntegerFieldUpdater<CombineLatestCoordinator> o = AtomicIntegerFieldUpdater.newUpdater(CombineLatestCoordinator.class, "k");
        public static final AtomicReferenceFieldUpdater<CombineLatestCoordinator, Throwable> p = AtomicReferenceFieldUpdater.newUpdater(CombineLatestCoordinator.class, Throwable.class, "m");
        public final Function<Object[], R> a;
        public final CombineLatestInner<T>[] b;
        public final Queue<SourceAndArray> c;
        public final Object[] d;
        public final CoreSubscriber<? super R> e;
        public boolean f;
        public int g;
        public int h;
        public volatile boolean i;
        public volatile long j;
        public volatile int k;
        public volatile boolean l;
        public volatile Throwable m;

        public CombineLatestCoordinator(CoreSubscriber<? super R> coreSubscriber, Function<Object[], R> function, int i, Queue<SourceAndArray> queue, int i2) {
            this.e = coreSubscriber;
            this.a = function;
            CombineLatestInner<T>[] combineLatestInnerArr = new CombineLatestInner[i];
            for (int i3 = 0; i3 < i; i3++) {
                combineLatestInnerArr[i3] = new CombineLatestInner<>(this, i3, i2);
            }
            this.b = combineLatestInnerArr;
            this.d = new Object[i];
            this.c = queue;
        }

        public final void H(Queue<SourceAndArray> queue) {
            Operators.onDiscardQueueWithClear(queue, this.e.currentContext(), new Function() { // from class: reactor.core.publisher.l1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((FluxCombineLatest.SourceAndArray) obj).a();
                }
            });
        }

        public void I() {
            if (o.getAndIncrement(this) != 0) {
                return;
            }
            if (this.f) {
                K();
            } else {
                J();
            }
        }

        public void J() {
            Queue<SourceAndArray> queue = this.c;
            int iAddAndGet = 1;
            do {
                long j = this.j;
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.l;
                    SourceAndArray sourceAndArrayPoll = queue.poll();
                    boolean z2 = sourceAndArrayPoll == null;
                    if (u(z, z2, queue)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    try {
                        R rApply = this.a.apply(sourceAndArrayPoll.b);
                        Objects.requireNonNull(rApply, "Combiner returned null");
                        this.e.onNext(rApply);
                        sourceAndArrayPoll.a.u();
                        j2++;
                    } catch (Throwable th) {
                        Context contextCurrentContext = this.e.currentContext();
                        Operators.onDiscardMultiple((Stream<?>) Stream.of(sourceAndArrayPoll.b), contextCurrentContext);
                        Throwable thOnOperatorError = Operators.onOperatorError(this, th, sourceAndArrayPoll.b, contextCurrentContext);
                        AtomicReferenceFieldUpdater<CombineLatestCoordinator, Throwable> atomicReferenceFieldUpdater = p;
                        Exceptions.addThrowable(atomicReferenceFieldUpdater, this, thOnOperatorError);
                        this.e.onError(Exceptions.terminate(atomicReferenceFieldUpdater, this));
                        return;
                    }
                }
                if (j2 == j && u(this.l, queue.isEmpty(), queue)) {
                    return;
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    n.addAndGet(this, -j2);
                }
                iAddAndGet = o.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void K() {
            CoreSubscriber<? super R> coreSubscriber = this.e;
            Queue<SourceAndArray> queue = this.c;
            int iAddAndGet = 1;
            while (!this.i) {
                Throwable th = this.m;
                if (th != null) {
                    H(queue);
                    coreSubscriber.onError(th);
                    return;
                }
                boolean z = this.l;
                boolean zIsEmpty = queue.isEmpty();
                if (!zIsEmpty) {
                    coreSubscriber.onNext(null);
                }
                if (z && zIsEmpty) {
                    coreSubscriber.onComplete();
                    return;
                } else {
                    iAddAndGet = o.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            H(queue);
        }

        public void L(int i) {
            int i2;
            synchronized (this) {
                try {
                    Object[] objArr = this.d;
                    if (objArr[i] != null && (i2 = this.h + 1) != objArr.length) {
                        this.h = i2;
                    } else {
                        this.l = true;
                        I();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void M(int i, T t) {
            boolean z;
            synchronized (this) {
                try {
                    Object[] objArr = this.d;
                    int i2 = this.g;
                    if (objArr[i] == null) {
                        i2++;
                        this.g = i2;
                    }
                    objArr[i] = t;
                    if (objArr.length == i2) {
                        if (!this.c.offer(new SourceAndArray(this.b[i], (Object[]) objArr.clone()))) {
                            a(Operators.onOperatorError(this, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), this.e.currentContext()));
                            return;
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        this.b[i].u();
                    } else {
                        I();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void N(Publisher<? extends T>[] publisherArr, int i) {
            CombineLatestInner<T>[] combineLatestInnerArr = this.b;
            for (int i2 = 0; i2 < i && !this.l && !this.i; i2++) {
                publisherArr[i2].subscribe(combineLatestInnerArr[i2]);
            }
        }

        public void a(Throwable th) {
            if (Exceptions.addThrowable(p, this, th)) {
                this.l = true;
                I();
            } else {
                H(this.c);
                Operators.onErrorDropped(th, this.e.currentContext());
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super R> actual() {
            return this.e;
        }

        public void b() {
            for (CombineLatestInner<T> combineLatestInner : this.b) {
                combineLatestInner.b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.i) {
                return;
            }
            this.i = true;
            b();
            if (o.getAndIncrement(this) == 0) {
                clear();
            }
        }

        @Override // java.util.Collection
        public void clear() {
            H(this.c);
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) this.b);
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.c.isEmpty();
        }

        @Override // java.util.Queue
        @Nullable
        public R poll() {
            SourceAndArray sourceAndArrayPoll = this.c.poll();
            if (sourceAndArrayPoll == null) {
                return null;
            }
            R rApply = this.a.apply(sourceAndArrayPoll.b);
            sourceAndArrayPoll.a.u();
            return rApply;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(n, this, j);
                I();
            }
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if ((i & 4) != 0) {
                return 0;
            }
            int i2 = i & 2;
            this.f = i2 != 0;
            return i2;
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.l);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.i);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.m;
            }
            return attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM ? Long.valueOf(this.j) : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.c.size();
        }

        public boolean u(boolean z, boolean z2, Queue<SourceAndArray> queue) {
            if (this.i) {
                b();
                H(queue);
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable thTerminate = Exceptions.terminate(p, this);
            if (thTerminate != null && thTerminate != Exceptions.TERMINATED) {
                b();
                H(queue);
                this.e.onError(thTerminate);
                return true;
            }
            if (!z2) {
                return false;
            }
            b();
            this.e.onComplete();
            return true;
        }
    }

    public static final class CombineLatestInner<T> implements InnerConsumer<T> {
        public static final AtomicReferenceFieldUpdater<CombineLatestInner, Subscription> g = AtomicReferenceFieldUpdater.newUpdater(CombineLatestInner.class, Subscription.class, "e");
        public final CombineLatestCoordinator<T, ?> a;
        public final int b;
        public final int c;
        public final int d;
        public volatile Subscription e;
        public int f;

        public CombineLatestInner(CombineLatestCoordinator<T, ?> combineLatestCoordinator, int i, int i2) {
            this.a = combineLatestCoordinator;
            this.b = i;
            this.c = i2;
            this.d = Operators.t(i2);
        }

        public void b() {
            Operators.terminate(g, this);
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.e.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.L(this.b);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.a(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.M(this.b, t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(g, this, subscription)) {
                subscription.request(Operators.v(this.c));
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.e == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.c);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        public void u() {
            int i = this.f + 1;
            if (i != this.d) {
                this.f = i;
            } else {
                this.f = 0;
                this.e.request(i);
            }
        }
    }

    public static final class SourceAndArray {
        public final CombineLatestInner<?> a;
        public final Object[] b;

        public SourceAndArray(CombineLatestInner<?> combineLatestInner, Object[] objArr) {
            this.a = combineLatestInner;
            this.b = objArr;
        }

        public final Stream<?> a() {
            return Stream.of(this.b);
        }
    }

    public FluxCombineLatest(Publisher<? extends T>[] publisherArr, Function<Object[], R> function, Supplier<? extends Queue<SourceAndArray>> supplier, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
        }
        Objects.requireNonNull(publisherArr, "array");
        this.g = publisherArr;
        this.h = null;
        Objects.requireNonNull(function, "combiner");
        this.i = function;
        Objects.requireNonNull(supplier, "queueSupplier");
        this.j = supplier;
        this.k = i;
    }

    public final /* synthetic */ Object P1(Object obj) {
        return this.i.apply(new Object[]{obj});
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
        int length;
        Publisher<? extends T>[] publisherArr = this.g;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            try {
                Iterator<? extends Publisher<? extends T>> it = this.h.iterator();
                Objects.requireNonNull(it, "The iterator returned is null");
                Iterator<? extends Publisher<? extends T>> it2 = it;
                length = 0;
                while (it2.hasNext()) {
                    try {
                        try {
                            Publisher<? extends T> next = it2.next();
                            Objects.requireNonNull(next, "The Publisher returned by the iterator is null");
                            Publisher<? extends T> publisher = next;
                            if (length == publisherArr.length) {
                                Publisher<? extends T>[] publisherArr2 = new Publisher[(length >> 2) + length];
                                System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
                                publisherArr = publisherArr2;
                            }
                            publisherArr[length] = publisher;
                            length++;
                        } catch (Throwable th) {
                            Operators.error(coreSubscriber, Operators.onOperatorError(th, coreSubscriber.currentContext()));
                            return;
                        }
                    } catch (Throwable th2) {
                        Operators.error(coreSubscriber, Operators.onOperatorError(th2, coreSubscriber.currentContext()));
                        return;
                    }
                }
            } catch (Throwable th3) {
                Operators.error(coreSubscriber, Operators.onOperatorError(th3, coreSubscriber.currentContext()));
                return;
            }
        } else {
            length = publisherArr.length;
        }
        int i = length;
        if (i == 0) {
            Operators.complete(coreSubscriber);
            return;
        }
        if (i == 1) {
            Function function = new Function() { // from class: reactor.core.publisher.k1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.a.P1(obj);
                }
            };
            Publisher<? extends T> publisher2 = publisherArr[0];
            if (publisher2 instanceof Fuseable) {
                new FluxMapFuseable(Flux.from(publisher2), function).subscribe((CoreSubscriber) coreSubscriber);
                return;
            } else if (!(coreSubscriber instanceof Fuseable.QueueSubscription)) {
                new FluxMap(Flux.from(publisher2), function).subscribe((CoreSubscriber) coreSubscriber);
                return;
            }
        }
        CombineLatestCoordinator combineLatestCoordinator = new CombineLatestCoordinator(coreSubscriber, this.i, i, this.j.get(), this.k);
        coreSubscriber.onSubscribe(combineLatestCoordinator);
        combineLatestCoordinator.N(publisherArr, i);
    }

    public FluxCombineLatest(Iterable<? extends Publisher<? extends T>> iterable, Function<Object[], R> function, Supplier<? extends Queue<SourceAndArray>> supplier, int i) {
        if (i >= 0) {
            this.g = null;
            Objects.requireNonNull(iterable, "iterable");
            this.h = iterable;
            Objects.requireNonNull(function, "combiner");
            this.i = function;
            Objects.requireNonNull(supplier, "queueSupplier");
            this.j = supplier;
            this.k = i;
            return;
        }
        throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
    }
}
