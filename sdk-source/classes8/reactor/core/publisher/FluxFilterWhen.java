package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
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
class FluxFilterWhen<T> extends InternalFluxOperator<T, T> {
    public final Function<? super T, ? extends Publisher<Boolean>> h;
    public final int i;

    public static final class FilterWhenInner implements InnerConsumer<Boolean> {
        public static final AtomicReferenceFieldUpdater<FilterWhenInner, Subscription> e = AtomicReferenceFieldUpdater.newUpdater(FilterWhenInner.class, Subscription.class, "d");
        public final FluxFilterWhenSubscriber<?> a;
        public final boolean b;
        public boolean c;
        public volatile Subscription d;

        public FilterWhenInner(FluxFilterWhenSubscriber<?> fluxFilterWhenSubscriber, boolean z) {
            this.a = fluxFilterWhenSubscriber;
            this.b = z;
        }

        public void b() {
            Operators.terminate(e, this);
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.a.k();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.c) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.c = true;
                this.a.a(th);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(e, this, subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.a;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.d;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.d == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.c);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.c ? 0L : 1L);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        @Override // org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void onNext(Boolean bool) {
            if (this.c) {
                return;
            }
            if (this.b) {
                this.d.cancel();
            }
            this.c = true;
            this.a.J(bool);
        }
    }

    public static final class FluxFilterWhenSubscriber<T> implements InnerOperator<T, T> {
        public static final AtomicReferenceFieldUpdater<FluxFilterWhenSubscriber, Throwable> s = AtomicReferenceFieldUpdater.newUpdater(FluxFilterWhenSubscriber.class, Throwable.class, "o");
        public static final AtomicLongFieldUpdater<FluxFilterWhenSubscriber> t = AtomicLongFieldUpdater.newUpdater(FluxFilterWhenSubscriber.class, "p");
        public static final AtomicIntegerFieldUpdater<FluxFilterWhenSubscriber> u = AtomicIntegerFieldUpdater.newUpdater(FluxFilterWhenSubscriber.class, "r");
        public static final AtomicReferenceFieldUpdater<FluxFilterWhenSubscriber, FilterWhenInner> v = AtomicReferenceFieldUpdater.newUpdater(FluxFilterWhenSubscriber.class, FilterWhenInner.class, "m");
        public static final FilterWhenInner w = new FilterWhenInner(null, false);
        public final Function<? super T, ? extends Publisher<Boolean>> a;
        public final int b;
        public final AtomicReferenceArray<T> c;
        public final CoreSubscriber<? super T> d;
        public final Context e;
        public int f;
        public long g;
        public long h;
        public Boolean i;
        public long j;
        public Subscription k;
        public volatile boolean l;
        public volatile FilterWhenInner m;
        public volatile boolean n;
        public volatile Throwable o;
        public volatile long p;
        public volatile int q;
        public volatile int r;

        public FluxFilterWhenSubscriber(CoreSubscriber<? super T> coreSubscriber, Function<? super T, ? extends Publisher<Boolean>> function, int i) {
            this.d = coreSubscriber;
            this.e = coreSubscriber.currentContext();
            this.c = new AtomicReferenceArray<>(Queues.ceilingNextPowerOfTwo(i));
            this.a = function;
            this.b = i;
        }

        public void H() {
            FilterWhenInner filterWhenInner = this.m;
            if (filterWhenInner != w) {
                androidx.concurrent.futures.a.a(v, this, filterWhenInner, (Object) null);
            }
        }

        public void I() {
            Publisher<Boolean> publisher;
            T t2;
            int i;
            Boolean bool;
            if (u.getAndIncrement(this) != 0) {
                return;
            }
            int iT = Operators.t(this.b);
            long j = this.h;
            long j2 = this.g;
            int i2 = this.f;
            int length = this.c.length() - 1;
            CoreSubscriber<? super T> coreSubscriber = this.d;
            int i3 = 1;
            while (true) {
                long j3 = this.p;
                long j4 = j2;
                long j5 = j;
                int i4 = i2;
                while (j5 != j3) {
                    if (this.l) {
                        u();
                        return;
                    }
                    boolean z = this.n;
                    int i5 = ((int) j4) & length;
                    T t3 = this.c.get(i5);
                    boolean z2 = t3 == null;
                    if (!z || !z2) {
                        if (!z2) {
                            int i6 = this.q;
                            long j6 = j3;
                            if (i6 != 0) {
                                if (i6 != 2) {
                                    break;
                                }
                                Boolean bool2 = this.i;
                                this.i = null;
                                if (bool2 == null || !bool2.booleanValue()) {
                                    Operators.onDiscard(t3, this.e);
                                } else {
                                    coreSubscriber.onNext(t3);
                                    j5++;
                                }
                                this.c.lazySet(i5, null);
                                j4++;
                                i4++;
                                if (i4 == iT) {
                                    this.k.request(iT);
                                    i4 = 0;
                                }
                                this.q = 0;
                                j3 = j6;
                            } else {
                                try {
                                    Publisher<Boolean> publisherApply = this.a.apply(t3);
                                    Objects.requireNonNull(publisherApply, "The asyncPredicate returned a null value");
                                    publisher = publisherApply;
                                } catch (Throwable th) {
                                    Exceptions.throwIfFatal(th);
                                    Exceptions.addThrowable(s, this, th);
                                    publisher = null;
                                }
                                if (publisher != null) {
                                    if (!(publisher instanceof Callable)) {
                                        FilterWhenInner filterWhenInner = new FilterWhenInner(this, !(publisher instanceof Mono));
                                        t2 = null;
                                        if (androidx.concurrent.futures.a.a(v, this, (Object) null, filterWhenInner)) {
                                            this.q = 1;
                                            publisher.subscribe(filterWhenInner);
                                            break;
                                        }
                                    } else {
                                        try {
                                            bool = (Boolean) ((Callable) publisher).call();
                                        } catch (Throwable th2) {
                                            Exceptions.throwIfFatal(th2);
                                            Exceptions.addThrowable(s, this, th2);
                                            bool = null;
                                        }
                                        if (bool == null || !bool.booleanValue()) {
                                            Operators.onDiscard(t3, this.e);
                                        } else {
                                            coreSubscriber.onNext(t3);
                                            j5++;
                                        }
                                        t2 = null;
                                    }
                                } else {
                                    t2 = null;
                                }
                                Operators.onDiscard(this.c.getAndSet(i5, t2), this.e);
                                long j7 = j4 + 1;
                                int i7 = i4 + 1;
                                if (i7 == iT) {
                                    this.k.request(iT);
                                    i = 0;
                                } else {
                                    i = i7;
                                }
                                i4 = i;
                                j4 = j7;
                                j3 = j6;
                            }
                        } else {
                            break;
                        }
                    } else {
                        Throwable thTerminate = Exceptions.terminate(s, this);
                        if (thTerminate == null) {
                            coreSubscriber.onComplete();
                            return;
                        } else {
                            coreSubscriber.onError(thTerminate);
                            return;
                        }
                    }
                }
                if (j5 == j3) {
                    if (this.l) {
                        u();
                        return;
                    }
                    boolean z3 = this.n;
                    boolean z4 = this.c.get(((int) j4) & length) == null;
                    if (z3 && z4) {
                        Throwable thTerminate2 = Exceptions.terminate(s, this);
                        if (thTerminate2 == null) {
                            coreSubscriber.onComplete();
                            return;
                        } else {
                            coreSubscriber.onError(thTerminate2);
                            return;
                        }
                    }
                }
                int iAddAndGet = this.r;
                if (i3 == iAddAndGet) {
                    this.f = i4;
                    this.g = j4;
                    this.h = j5;
                    iAddAndGet = u.addAndGet(this, -i3);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
                i3 = iAddAndGet;
                i2 = i4;
                j = j5;
                j2 = j4;
            }
        }

        public void J(Boolean bool) {
            this.i = bool;
            this.q = 2;
            H();
            I();
        }

        public void a(Throwable th) {
            Exceptions.addThrowable(s, this, th);
            this.q = 2;
            H();
            I();
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super T> actual() {
            return this.d;
        }

        public void b() {
            FilterWhenInner andSet;
            AtomicReferenceFieldUpdater<FluxFilterWhenSubscriber, FilterWhenInner> atomicReferenceFieldUpdater = v;
            FilterWhenInner filterWhenInner = atomicReferenceFieldUpdater.get(this);
            FilterWhenInner filterWhenInner2 = w;
            if (filterWhenInner == filterWhenInner2 || (andSet = atomicReferenceFieldUpdater.getAndSet(this, filterWhenInner2)) == null || andSet == filterWhenInner2) {
                return;
            }
            andSet.b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.l) {
                return;
            }
            this.l = true;
            this.k.cancel();
            b();
            if (u.getAndIncrement(this) == 0) {
                u();
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            FilterWhenInner filterWhenInner = this.m;
            return filterWhenInner == null ? Stream.empty() : Stream.of(filterWhenInner);
        }

        public void k() {
            this.q = 2;
            H();
            I();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.n = true;
            I();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            s.set(this, th);
            this.n = true;
            I();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t2) {
            long j = this.j;
            this.c.lazySet((this.c.length() - 1) & ((int) j), t2);
            this.j = j + 1;
            I();
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.k, subscription)) {
                this.k = subscription;
                this.d.onSubscribe(this);
                subscription.request(this.b);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(t, this, j);
                I();
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.k;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.n);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.l);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.o;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.p);
            }
            if (attr == Scannable.Attr.CAPACITY) {
                return Integer.valueOf(this.c.length());
            }
            if (attr == Scannable.Attr.LARGE_BUFFERED) {
                return Long.valueOf(this.j - this.g);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                long j = this.j - this.g;
                return j <= 2147483647L ? Integer.valueOf((int) j) : Integer.valueOf(Queues.CAPACITY_UNSURE);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.b);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u() {
            int length = this.c.length();
            for (int i = 0; i < length; i++) {
                Operators.onDiscard(this.c.getAndSet(i, null), this.e);
            }
            this.i = null;
        }
    }

    public FluxFilterWhen(Flux<T> flux, Function<? super T, ? extends Publisher<Boolean>> function, int i) {
        super(flux);
        this.h = function;
        this.i = i;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new FluxFilterWhenSubscriber(coreSubscriber, this.h, this.i);
    }
}
