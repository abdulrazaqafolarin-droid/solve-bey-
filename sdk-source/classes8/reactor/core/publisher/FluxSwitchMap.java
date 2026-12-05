package reactor.core.publisher;

import android.R;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxSwitchMap<T, R> extends InternalFluxOperator<T, R> {
    public static final SwitchMapInner<Object> k = new SwitchMapInner<>(null, 0, Long.MAX_VALUE);
    public final Function<? super T, ? extends Publisher<? extends R>> h;
    public final Supplier<? extends Queue<Object>> i;
    public final int j;

    public static final class SwitchMapInner<R> implements InnerConsumer<R>, Subscription {
        public static final AtomicIntegerFieldUpdater<SwitchMapInner> h = AtomicIntegerFieldUpdater.newUpdater(SwitchMapInner.class, "e");
        public static final AtomicReferenceFieldUpdater<SwitchMapInner, Subscription> i = AtomicReferenceFieldUpdater.newUpdater(SwitchMapInner.class, Subscription.class, "f");
        public final SwitchMapMain<?, R> a;
        public final int b;
        public final int c;
        public final long d;
        public volatile int e;
        public volatile Subscription f;
        public int g;

        public SwitchMapInner(SwitchMapMain<?, R> switchMapMain, int i2, long j) {
            this.a = switchMapMain;
            this.b = i2;
            this.c = Operators.t(i2);
            this.d = j;
        }

        public void b() {
            if (h.compareAndSet(this, 0, 1)) {
                this.a.I();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Subscription andSet;
            if (this.f == Operators.cancelledSubscription() || (andSet = i.getAndSet(this, Operators.cancelledSubscription())) == null || andSet == Operators.cancelledSubscription()) {
                return;
            }
            andSet.cancel();
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.K(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.L(this, th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(R r) {
            this.a.M(this, r);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            Subscription subscription2 = this.f;
            if (subscription2 == Operators.cancelledSubscription()) {
                subscription.cancel();
            }
            if (subscription2 != null) {
                subscription.cancel();
                Operators.reportSubscriptionSet();
            } else if (androidx.concurrent.futures.a.a(i, this, (Object) null, subscription)) {
                subscription.request(Operators.v(this.b));
            } else if (this.f != Operators.cancelledSubscription()) {
                subscription.cancel();
                Operators.reportSubscriptionSet();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            long j2 = ((long) this.g) + j;
            if (j2 < this.c) {
                this.g = (int) j2;
            } else {
                this.g = 0;
                this.f.request(j2);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.f == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.f;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.b);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        public void u() {
            int i2 = this.g + 1;
            if (i2 != this.c) {
                this.g = i2;
            } else {
                this.g = 0;
                this.f.request(i2);
            }
        }
    }

    public static final class SwitchMapMain<T, R> implements InnerOperator<T, R> {
        public static final AtomicReferenceFieldUpdater<SwitchMapMain, Throwable> p = AtomicReferenceFieldUpdater.newUpdater(SwitchMapMain.class, Throwable.class, "h");
        public static final AtomicIntegerFieldUpdater<SwitchMapMain> q = AtomicIntegerFieldUpdater.newUpdater(SwitchMapMain.class, "j");
        public static final AtomicLongFieldUpdater<SwitchMapMain> r = AtomicLongFieldUpdater.newUpdater(SwitchMapMain.class, "k");
        public static final AtomicIntegerFieldUpdater<SwitchMapMain> s = AtomicIntegerFieldUpdater.newUpdater(SwitchMapMain.class, "l");
        public static final AtomicReferenceFieldUpdater<SwitchMapMain, SwitchMapInner> t = AtomicReferenceFieldUpdater.newUpdater(SwitchMapMain.class, SwitchMapInner.class, "m");
        public static final AtomicLongFieldUpdater<SwitchMapMain> u = AtomicLongFieldUpdater.newUpdater(SwitchMapMain.class, "n");
        public static final AtomicIntegerFieldUpdater<SwitchMapMain> v = AtomicIntegerFieldUpdater.newUpdater(SwitchMapMain.class, "o");
        public final Function<? super T, ? extends Publisher<? extends R>> a;
        public final Queue<Object> b;
        public final BiPredicate<Object, Object> c;
        public final int d;
        public final CoreSubscriber<? super R> e;
        public Subscription f;
        public volatile boolean g;
        public volatile Throwable h;
        public volatile boolean i;
        public volatile int j;
        public volatile long k;
        public volatile int l;
        public volatile SwitchMapInner<R> m;
        public volatile long n;
        public volatile int o = 1;

        public SwitchMapMain(CoreSubscriber<? super R> coreSubscriber, Function<? super T, ? extends Publisher<? extends R>> function, Queue<Object> queue, int i) {
            this.e = coreSubscriber;
            this.a = function;
            this.b = queue;
            this.d = i;
            if (queue instanceof BiPredicate) {
                this.c = (BiPredicate) queue;
            } else {
                this.c = null;
            }
        }

        public boolean H(boolean z, boolean z2, Subscriber<?> subscriber, Queue<?> queue) {
            if (this.i) {
                b(queue);
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable thTerminate = Exceptions.terminate(p, this);
            if (thTerminate != null && thTerminate != Exceptions.TERMINATED) {
                b(queue);
                subscriber.onError(thTerminate);
                return true;
            }
            if (!z2) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        public void I() {
            v.decrementAndGet(this);
        }

        public void J() {
            R.bool boolVar;
            if (s.getAndIncrement(this) != 0) {
                return;
            }
            CoreSubscriber<? super R> coreSubscriber = this.e;
            Queue<?> queue = this.b;
            int iAddAndGet = 1;
            do {
                long j = this.k;
                long j2 = 0;
                while (true) {
                    if (j == j2) {
                        break;
                    }
                    boolean z = this.o == 0;
                    SwitchMapInner switchMapInner = (SwitchMapInner) queue.poll();
                    boolean z2 = switchMapInner == null;
                    if (H(z, z2, coreSubscriber, queue)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    do {
                        boolVar = (Object) queue.poll();
                    } while (boolVar == null);
                    int i = iAddAndGet;
                    if (this.n == switchMapInner.d) {
                        coreSubscriber.onNext(boolVar);
                        switchMapInner.u();
                        j2++;
                    }
                    iAddAndGet = i;
                }
                int i2 = iAddAndGet;
                if (j == j2) {
                    if (H(this.o == 0, queue.isEmpty(), coreSubscriber, queue)) {
                        return;
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    r.addAndGet(this, -j2);
                }
                iAddAndGet = s.addAndGet(this, -i2);
            } while (iAddAndGet != 0);
        }

        public void K(SwitchMapInner<R> switchMapInner) {
            switchMapInner.b();
            J();
        }

        public void L(SwitchMapInner<R> switchMapInner, Throwable th) {
            if (!Exceptions.addThrowable(p, this, th)) {
                Operators.onErrorDropped(th, this.e.currentContext());
                return;
            }
            this.f.cancel();
            if (q.compareAndSet(this, 0, 1)) {
                I();
            }
            switchMapInner.b();
            J();
        }

        public void M(SwitchMapInner<R> switchMapInner, R r2) {
            BiPredicate<Object, Object> biPredicate = this.c;
            if (biPredicate != null) {
                biPredicate.test(switchMapInner, r2);
            } else {
                this.b.offer(switchMapInner);
                this.b.offer(r2);
            }
            J();
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super R> actual() {
            return this.e;
        }

        public void b(Queue<?> queue) {
            this.f.cancel();
            u();
            queue.clear();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.i) {
                return;
            }
            this.i = true;
            if (s.getAndIncrement(this) == 0) {
                b(this.b);
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of(this.m);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.g) {
                return;
            }
            if (q.compareAndSet(this, 0, 1)) {
                I();
            }
            this.g = true;
            J();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.g) {
                Operators.onErrorDropped(th, this.e.currentContext());
                return;
            }
            if (!Exceptions.addThrowable(p, this, th)) {
                Operators.onErrorDropped(th, this.e.currentContext());
                return;
            }
            if (q.compareAndSet(this, 0, 1)) {
                I();
            }
            u();
            this.g = true;
            J();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t2) {
            if (this.g) {
                Operators.onNextDropped(t2, this.e.currentContext());
                return;
            }
            long jIncrementAndGet = u.incrementAndGet(this);
            SwitchMapInner<R> switchMapInner = this.m;
            if (switchMapInner != null) {
                switchMapInner.b();
                switchMapInner.cancel();
            }
            try {
                Publisher<? extends R> publisherApply = this.a.apply(t2);
                Objects.requireNonNull(publisherApply, "The mapper returned a null publisher");
                Publisher<? extends R> publisher = publisherApply;
                SwitchMapInner switchMapInner2 = new SwitchMapInner(this, this.d, jIncrementAndGet);
                if (androidx.concurrent.futures.a.a(t, this, switchMapInner, switchMapInner2)) {
                    v.getAndIncrement(this);
                    publisher.subscribe(switchMapInner2);
                }
            } catch (Throwable th) {
                onError(Operators.onOperatorError(this.f, th, t2, this.e.currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.f, subscription)) {
                this.f = subscription;
                this.e.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(r, this, j);
                J();
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.i);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.f;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.g);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.h;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.d);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.b.size());
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.k);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u() {
            AtomicReferenceFieldUpdater<SwitchMapMain, SwitchMapInner> atomicReferenceFieldUpdater = t;
            SwitchMapInner<Object> switchMapInner = FluxSwitchMap.k;
            SwitchMapInner<Object> andSet = atomicReferenceFieldUpdater.getAndSet(this, switchMapInner);
            if (andSet == null || andSet == switchMapInner) {
                return;
            }
            andSet.cancel();
            andSet.b();
        }
    }

    public FluxSwitchMap(Flux<? extends T> flux, Function<? super T, ? extends Publisher<? extends R>> function, Supplier<? extends Queue<Object>> supplier, int i) {
        super(flux);
        if (i <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
        }
        Objects.requireNonNull(function, "mapper");
        this.h = function;
        Objects.requireNonNull(supplier, "queueSupplier");
        this.i = supplier;
        this.j = i;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        if (FluxFlatMap.O1(this.source, coreSubscriber, this.h, false, false)) {
            return null;
        }
        return new SwitchMapMain(coreSubscriber, this.h, this.i.get(), this.j);
    }
}
