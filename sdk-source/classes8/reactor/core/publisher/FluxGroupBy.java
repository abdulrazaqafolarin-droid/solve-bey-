package reactor.core.publisher;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxGroupBy<T, K, V> extends InternalFluxOperator<T, GroupedFlux<K, V>> implements Fuseable {
    public final Function<? super T, ? extends K> h;
    public final Function<? super T, ? extends V> i;
    public final Supplier<? extends Queue<V>> j;
    public final Supplier<? extends Queue<GroupedFlux<K, V>>> k;
    public final int l;

    public static final class GroupByMain<T, K, V> implements Fuseable.QueueSubscription<GroupedFlux<K, V>>, InnerOperator<T, GroupedFlux<K, V>> {
        public static final AtomicIntegerFieldUpdater<GroupByMain> p = AtomicIntegerFieldUpdater.newUpdater(GroupByMain.class, "h");
        public static final AtomicLongFieldUpdater<GroupByMain> q = AtomicLongFieldUpdater.newUpdater(GroupByMain.class, "i");
        public static final AtomicReferenceFieldUpdater<GroupByMain, Throwable> r = AtomicReferenceFieldUpdater.newUpdater(GroupByMain.class, Throwable.class, "k");
        public static final AtomicIntegerFieldUpdater<GroupByMain> s = AtomicIntegerFieldUpdater.newUpdater(GroupByMain.class, "l");
        public static final AtomicIntegerFieldUpdater<GroupByMain> t = AtomicIntegerFieldUpdater.newUpdater(GroupByMain.class, "m");
        public final Function<? super T, ? extends K> a;
        public final Function<? super T, ? extends V> b;
        public final Queue<GroupedFlux<K, V>> c;
        public final Supplier<? extends Queue<V>> d;
        public final int e;
        public final Map<K, UnicastGroupedFlux<K, V>> f = new ConcurrentHashMap();
        public final CoreSubscriber<? super GroupedFlux<K, V>> g;
        public volatile int h;
        public volatile long i;
        public volatile boolean j;
        public volatile Throwable k;
        public volatile int l;
        public volatile int m;
        public Subscription n;
        public volatile boolean o;

        public GroupByMain(CoreSubscriber<? super GroupedFlux<K, V>> coreSubscriber, Queue<GroupedFlux<K, V>> queue, Supplier<? extends Queue<V>> supplier, int i, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
            this.g = coreSubscriber;
            this.c = queue;
            this.d = supplier;
            this.e = i;
            this.a = function;
            this.b = function2;
            t.lazySet(this, 1);
        }

        public void H() {
            CoreSubscriber<? super GroupedFlux<K, V>> coreSubscriber = this.g;
            Queue<GroupedFlux<K, V>> queue = this.c;
            int iAddAndGet = 1;
            while (this.l == 0) {
                boolean z = this.j;
                coreSubscriber.onNext(null);
                if (z) {
                    if (this.k != null) {
                        L();
                        return;
                    } else {
                        coreSubscriber.onComplete();
                        return;
                    }
                }
                iAddAndGet = p.addAndGet(this, -iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            queue.clear();
        }

        public void I() {
            CoreSubscriber<? super GroupedFlux<K, V>> coreSubscriber = this.g;
            Queue<GroupedFlux<K, V>> queue = this.c;
            int iAddAndGet = 1;
            do {
                long j = this.i;
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.j;
                    GroupedFlux<K, V> groupedFluxPoll = queue.poll();
                    boolean z2 = groupedFluxPoll == null;
                    if (b(z, z2, coreSubscriber, queue)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    coreSubscriber.onNext(groupedFluxPoll);
                    j2++;
                }
                if (j2 == j && b(this.j, queue.isEmpty(), coreSubscriber, queue)) {
                    return;
                }
                if (j2 != 0) {
                    this.n.request(j2);
                    if (j != Long.MAX_VALUE) {
                        q.addAndGet(this, -j2);
                    }
                }
                iAddAndGet = p.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void J(K k) {
            if (this.m == 0) {
                return;
            }
            this.f.remove(k);
            int iDecrementAndGet = t.decrementAndGet(this);
            if (iDecrementAndGet == 0) {
                this.n.cancel();
            } else if (iDecrementAndGet == 1) {
                this.n.request(Operators.v(this.e));
            }
        }

        @Override // java.util.Queue
        @Nullable
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public GroupedFlux<K, V> poll() {
            return this.c.poll();
        }

        public void L() {
            Throwable thTerminate = Exceptions.terminate(r, this);
            if (thTerminate == null) {
                thTerminate = new IllegalStateException("FluxGroupBy.signalAsyncError called without error set");
            }
            this.m = 0;
            Iterator<UnicastGroupedFlux<K, V>> it = this.f.values().iterator();
            while (it.hasNext()) {
                it.next().onError(thTerminate);
            }
            this.g.onError(thTerminate);
            this.f.clear();
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super GroupedFlux<K, V>> actual() {
            return this.g;
        }

        public boolean b(boolean z, boolean z2, Subscriber<?> subscriber, Queue<GroupedFlux<K, V>> queue) {
            if (!z) {
                return false;
            }
            Throwable th = this.k;
            if (th != null && th != Exceptions.TERMINATED) {
                queue.clear();
                L();
                return true;
            }
            if (!z2) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (s.compareAndSet(this, 0, 1)) {
                if (t.decrementAndGet(this) == 0) {
                    this.n.cancel();
                    return;
                }
                if (this.o || p.getAndIncrement(this) != 0) {
                    return;
                }
                while (true) {
                    GroupedFlux<K, V> groupedFluxPoll = this.c.poll();
                    if (groupedFluxPoll == null) {
                        break;
                    } else {
                        ((UnicastGroupedFlux) groupedFluxPoll).cancel();
                    }
                }
                if (p.decrementAndGet(this) == 0) {
                    return;
                }
                I();
            }
        }

        @Override // java.util.Collection
        public void clear() {
            this.c.clear();
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return this.f.values().stream();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.c.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.j) {
                return;
            }
            Iterator<UnicastGroupedFlux<K, V>> it = this.f.values().iterator();
            while (it.hasNext()) {
                it.next().onComplete();
            }
            this.f.clear();
            this.j = true;
            u();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!Exceptions.addThrowable(r, this, th)) {
                Operators.onErrorDropped(th, this.g.currentContext());
            } else {
                this.j = true;
                u();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t2) {
            if (this.j) {
                Operators.onNextDropped(t2, this.g.currentContext());
                return;
            }
            try {
                K kApply = this.a.apply(t2);
                Objects.requireNonNull(kApply, "The keySelector returned a null value");
                V vApply = this.b.apply(t2);
                Objects.requireNonNull(vApply, "The valueSelector returned a null value");
                UnicastGroupedFlux<K, V> unicastGroupedFlux = this.f.get(kApply);
                if (unicastGroupedFlux != null) {
                    unicastGroupedFlux.onNext(vApply);
                    return;
                }
                if (this.l == 0) {
                    Queue<V> queue = this.d.get();
                    t.getAndIncrement(this);
                    UnicastGroupedFlux<K, V> unicastGroupedFlux2 = new UnicastGroupedFlux<>(kApply, queue, this, this.e);
                    unicastGroupedFlux2.onNext(vApply);
                    this.f.put(kApply, unicastGroupedFlux2);
                    this.c.offer(unicastGroupedFlux2);
                    u();
                }
            } catch (Throwable th) {
                onError(Operators.onOperatorError(this.n, th, t2, this.g.currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.n, subscription)) {
                this.n = subscription;
                this.g.onSubscribe(this);
                subscription.request(Operators.v(this.e));
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(q, this, j);
                u();
            }
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.o = true;
            return 2;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.n;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.j);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.i);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.e);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.c.size());
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.l == 1);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.k;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.c.size();
        }

        public void u() {
            if (p.getAndIncrement(this) != 0) {
                return;
            }
            if (this.o) {
                H();
            } else {
                I();
            }
        }
    }

    public static final class UnicastGroupedFlux<K, V> extends GroupedFlux<K, V> implements Fuseable, Fuseable.QueueSubscription<V>, InnerProducer<V> {
        public static final AtomicReferenceFieldUpdater<UnicastGroupedFlux, GroupByMain> v = AtomicReferenceFieldUpdater.newUpdater(UnicastGroupedFlux.class, GroupByMain.class, "k");
        public static final AtomicReferenceFieldUpdater<UnicastGroupedFlux, CoreSubscriber> w = AtomicReferenceFieldUpdater.newUpdater(UnicastGroupedFlux.class, CoreSubscriber.class, "n");
        public static final AtomicIntegerFieldUpdater<UnicastGroupedFlux> x = AtomicIntegerFieldUpdater.newUpdater(UnicastGroupedFlux.class, "p");
        public static final AtomicIntegerFieldUpdater<UnicastGroupedFlux> y = AtomicIntegerFieldUpdater.newUpdater(UnicastGroupedFlux.class, "q");
        public static final AtomicLongFieldUpdater<UnicastGroupedFlux> z = AtomicLongFieldUpdater.newUpdater(UnicastGroupedFlux.class, "r");
        public final K g;
        public final int h;
        public final Context i;
        public final Queue<V> j;
        public volatile GroupByMain<?, K, V> k;
        public volatile boolean l;
        public Throwable m;
        public volatile CoreSubscriber<? super V> n;
        public volatile boolean o;
        public volatile int p;
        public volatile int q;
        public volatile long r;
        public volatile boolean s;
        public int t;
        public boolean u = true;

        public UnicastGroupedFlux(K k, Queue<V> queue, GroupByMain<?, K, V> groupByMain, int i) {
            this.g = k;
            this.j = queue;
            this.i = groupByMain.currentContext();
            this.k = groupByMain;
            this.h = Operators.t(i);
        }

        public boolean O1(boolean z2, boolean z3, Subscriber<?> subscriber, Queue<?> queue) {
            if (this.o) {
                queue.clear();
                this.n = null;
                return true;
            }
            if (!z2 || !z3) {
                return false;
            }
            Throwable th = this.m;
            this.n = null;
            if (th != null) {
                subscriber.onError(th);
            } else {
                subscriber.onComplete();
            }
            return true;
        }

        public void P1() {
            GroupByMain<?, K, V> groupByMain = this.k;
            if (groupByMain == null || !androidx.concurrent.futures.a.a(v, this, groupByMain, (Object) null)) {
                return;
            }
            groupByMain.J(this.g);
        }

        public void Q1() {
            CoreSubscriber<? super V> coreSubscriber = this.n;
            if (coreSubscriber == null || y.getAndIncrement(this) != 0) {
                return;
            }
            if (this.s) {
                R1(coreSubscriber);
            } else {
                S1(coreSubscriber);
            }
        }

        public void R1(Subscriber<? super V> subscriber) {
            Queue<V> queue = this.j;
            int iAddAndGet = 1;
            while (!this.o) {
                boolean z2 = this.l;
                subscriber.onNext(null);
                if (z2) {
                    this.n = null;
                    Throwable th = this.m;
                    if (th != null) {
                        subscriber.onError(th);
                        return;
                    } else {
                        subscriber.onComplete();
                        return;
                    }
                }
                iAddAndGet = y.addAndGet(this, -iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            queue.clear();
            this.n = null;
        }

        public void S1(Subscriber<? super V> subscriber) {
            Queue<V> queue = this.j;
            int iAddAndGet = 1;
            do {
                long j = this.r;
                long j2 = 0;
                while (j != j2) {
                    boolean z2 = this.l;
                    V vPoll = queue.poll();
                    boolean z3 = vPoll == null;
                    if (O1(z2, z3, subscriber, queue)) {
                        return;
                    }
                    if (z3) {
                        break;
                    }
                    subscriber.onNext(vPoll);
                    j2++;
                }
                if (j == j2 && O1(this.l, queue.isEmpty(), subscriber, queue)) {
                    return;
                }
                if (j2 != 0) {
                    GroupByMain<?, K, V> groupByMain = this.k;
                    if (groupByMain != null) {
                        if (this.u) {
                            this.u = false;
                            long j3 = j2 - 1;
                            if (j3 > 0) {
                                groupByMain.n.request(j3);
                            }
                        } else {
                            groupByMain.n.request(j2);
                        }
                    }
                    if (j != Long.MAX_VALUE) {
                        z.addAndGet(this, -j2);
                    }
                }
                iAddAndGet = y.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void T1() {
            int i = this.t;
            if (i != 0) {
                this.t = 0;
                GroupByMain<?, K, V> groupByMain = this.k;
                if (groupByMain != null) {
                    if (!this.u) {
                        groupByMain.n.request(i);
                        return;
                    }
                    this.u = false;
                    int i2 = i - 1;
                    if (i2 > 0) {
                        groupByMain.n.request(i2);
                    }
                }
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super V> actual() {
            return this.n;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.o) {
                return;
            }
            this.o = true;
            P1();
            if (this.s || y.getAndIncrement(this) != 0) {
                return;
            }
            this.j.clear();
        }

        @Override // java.util.Collection
        public void clear() {
            this.j.clear();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            if (!this.j.isEmpty()) {
                return false;
            }
            T1();
            return true;
        }

        @Override // reactor.core.publisher.GroupedFlux
        public K key() {
            return this.g;
        }

        public void onComplete() {
            this.l = true;
            P1();
            Q1();
        }

        public void onError(Throwable th) {
            this.m = th;
            this.l = true;
            P1();
            Q1();
        }

        public void onNext(V v2) {
            CoreSubscriber<? super V> coreSubscriber = this.n;
            if (!this.j.offer(v2)) {
                onError(Operators.onOperatorError(this, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), v2, this.n.currentContext()));
            } else if (!this.s) {
                Q1();
            } else if (coreSubscriber != null) {
                coreSubscriber.onNext(null);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public V poll() {
            V vPoll = this.j.poll();
            if (vPoll != null) {
                this.t++;
            } else {
                T1();
            }
            return vPoll;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(z, this, j);
                Q1();
            }
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.s = true;
            return 2;
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.k;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.l);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.o);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.m;
            }
            if (attr == Scannable.Attr.BUFFERED) {
                Queue<V> queue = this.j;
                return Integer.valueOf(queue != null ? queue.size() : 0);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.r);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.j.size();
        }

        @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
        public void subscribe(CoreSubscriber<? super V> coreSubscriber) {
            if (this.p != 0 || !x.compareAndSet(this, 0, 1)) {
                Operators.error(coreSubscriber, new IllegalStateException("GroupedFlux allows only one Subscriber"));
                return;
            }
            coreSubscriber.onSubscribe(this);
            w.lazySet(this, coreSubscriber);
            Q1();
        }
    }

    public FluxGroupBy(Flux<? extends T> flux, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, Supplier<? extends Queue<GroupedFlux<K, V>>> supplier, Supplier<? extends Queue<V>> supplier2, int i) {
        super(flux);
        if (i <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
        }
        Objects.requireNonNull(function, "keySelector");
        this.h = function;
        Objects.requireNonNull(function2, "valueSelector");
        this.i = function2;
        Objects.requireNonNull(supplier, "mainQueueSupplier");
        this.k = supplier;
        Objects.requireNonNull(supplier2, "groupQueueSupplier");
        this.j = supplier2;
        this.l = i;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.l;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super GroupedFlux<K, V>> coreSubscriber) {
        return new GroupByMain(coreSubscriber, this.k.get(), this.j, this.l, this.h, this.i);
    }
}
