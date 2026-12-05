package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Consumer;
import java.util.stream.Stream;
import kotlin.reflect.json.internal.AbstractJsonLexerKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.reactivestreams.Subscription;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxReplay<T> extends ConnectableFlux<T> implements Scannable, Fuseable, OptimizableOperator<T, T> {
    public static final AtomicReferenceFieldUpdater<FluxReplay, ReplaySubscriber> n = AtomicReferenceFieldUpdater.newUpdater(FluxReplay.class, ReplaySubscriber.class, "l");
    public final CorePublisher<T> h;
    public final int i;
    public final long j;
    public final Scheduler k;
    public volatile ReplaySubscriber<T> l;

    @Nullable
    public final OptimizableOperator<?, T> m;

    public interface ReplayBuffer<T> {
        int a(ReplaySubscription<T> replaySubscription);

        void add(T t);

        void b(ReplaySubscription<T> replaySubscription);

        boolean c(ReplaySubscription<T> replaySubscription);

        int d();

        void e(ReplaySubscription<T> replaySubscription);

        @Nullable
        T f(ReplaySubscription<T> replaySubscription);

        @Nullable
        Throwable getError();

        boolean isDone();

        boolean isExpired();

        void onComplete();

        void onError(Throwable th);

        int size();
    }

    public static final class ReplayInner<T> implements ReplaySubscription<T> {
        public static final AtomicIntegerFieldUpdater<ReplayInner> j = AtomicIntegerFieldUpdater.newUpdater(ReplayInner.class, "h");
        public static final AtomicLongFieldUpdater<ReplayInner> k = AtomicLongFieldUpdater.newUpdater(ReplayInner.class, "i");
        public final CoreSubscriber<? super T> a;
        public final ReplaySubscriber<T> b;
        public int c;
        public int d;
        public Object e;
        public int f;
        public long g;
        public volatile int h;
        public volatile long i;

        public ReplayInner(CoreSubscriber<? super T> coreSubscriber, ReplaySubscriber<T> replaySubscriber) {
            this.a = coreSubscriber;
            this.b = replaySubscriber;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public int A() {
            return this.f;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public int B() {
            return this.d;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public boolean D() {
            return j.getAndIncrement(this) == 0;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public long E() {
            return this.i;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription, reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (k.getAndSet(this, Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.b.R(this);
                if (D()) {
                    this.e = null;
                }
            }
        }

        @Override // java.util.Collection
        public void clear() {
            this.b.b.b(this);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public int index() {
            return this.c;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public boolean isCancelled() {
            return this.i == Long.MIN_VALUE;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.b.b.c(this);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        @Nullable
        public Object l() {
            return this.e;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public void n(@Nullable Object obj) {
            this.e = obj;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public void o(int i) {
            this.c = i;
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            return this.b.b.f(this);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            if (!Operators.validate(j2) || Operators.g(k, this, j2) == Long.MIN_VALUE) {
                return;
            }
            this.g = Operators.addCap(this.g, j2);
            this.b.b.e(this);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.f = 2;
            return 2;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public void s(long j2) {
            k.addAndGet(this, -j2);
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.b;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.b.J());
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(size());
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(isCancelled());
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(Math.max(0L, this.i));
            }
            return attr == Scannable.Attr.RUN_ON ? this.b.a.k : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.b.b.a(this);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public void t(int i) {
            this.c = i;
            long jP = ReplaySubscriber.P(this.b);
            if (ReplaySubscriber.H(jP) || ReplaySubscriber.K(jP)) {
                return;
            }
            this.b.L(jP + 1);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public int v(int i) {
            return j.addAndGet(this, -i);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplaySubscription
        public void z(int i) {
            this.d = i;
        }
    }

    public static final class ReplaySubscriber<T> implements InnerConsumer<T>, Disposable {
        public static final AtomicLongFieldUpdater<ReplaySubscriber> j = AtomicLongFieldUpdater.newUpdater(ReplaySubscriber.class, "i");
        public static final ReplaySubscription[] k = new ReplaySubscription[0];
        public static final ReplaySubscription[] l = new ReplaySubscription[0];
        public final FluxReplay<T> a;
        public final ReplayBuffer<T> b;
        public final long c;
        public final int d;
        public Subscription e;
        public int f;
        public int g;
        public volatile ReplaySubscription<T>[] h = k;
        public volatile long i;

        public ReplaySubscriber(ReplayBuffer<T> replayBuffer, FluxReplay<T> fluxReplay, int i) {
            this.b = replayBuffer;
            this.a = fluxReplay;
            this.c = Operators.v(i);
            int iT = Operators.t(i);
            this.d = iT;
            this.g = iT;
        }

        public static boolean H(long j2) {
            return (j2 & Long.MIN_VALUE) == Long.MIN_VALUE;
        }

        public static boolean I(long j2) {
            return (j2 & LockFreeTaskQueueCore.CLOSED_MASK) == LockFreeTaskQueueCore.CLOSED_MASK;
        }

        public static boolean K(long j2) {
            return (j2 & 1152921504606846975L) > 0;
        }

        public static boolean M(ReplaySubscriber<?> replaySubscriber) {
            long j2;
            do {
                j2 = replaySubscriber.i;
                if (u(j2)) {
                    return false;
                }
            } while (!j.compareAndSet(replaySubscriber, j2, LockFreeTaskQueueCore.FROZEN_MASK | j2));
            return true;
        }

        public static long N(ReplaySubscriber<?> replaySubscriber) {
            long j2;
            do {
                j2 = replaySubscriber.i;
                if (H(j2)) {
                    return j2;
                }
            } while (!j.compareAndSet(replaySubscriber, j2, j2 | Long.MIN_VALUE));
            return j2;
        }

        public static long O(ReplaySubscriber<?> replaySubscriber) {
            long j2;
            do {
                j2 = replaySubscriber.i;
                if (H(j2)) {
                    return j2;
                }
            } while (!j.compareAndSet(replaySubscriber, j2, j2 | LockFreeTaskQueueCore.CLOSED_MASK));
            return j2;
        }

        public static long P(ReplaySubscriber<?> replaySubscriber) {
            long j2;
            do {
                j2 = replaySubscriber.i;
                if (H(j2)) {
                    return j2;
                }
                if ((j2 & 1152921504606846975L) == 1152921504606846975L) {
                    return j2;
                }
            } while (!j.compareAndSet(replaySubscriber, j2, j2 + 1));
            return j2;
        }

        public static long Q(ReplaySubscriber<?> replaySubscriber, long j2) {
            long j3;
            long j4;
            do {
                j3 = replaySubscriber.i;
                if (j2 != j3) {
                    return j3;
                }
                j4 = j3 & (-1152921504606846976L);
            } while (!j.compareAndSet(replaySubscriber, j3, j4));
            return j4;
        }

        public static boolean u(long j2) {
            return (j2 & LockFreeTaskQueueCore.FROZEN_MASK) == LockFreeTaskQueueCore.FROZEN_MASK;
        }

        public boolean J() {
            return this.h == l;
        }

        public void L(long j2) {
            Subscription subscription = this.e;
            do {
                int i = this.g;
                ReplaySubscription<T>[] replaySubscriptionArr = this.h;
                if (replaySubscriptionArr.length <= 0) {
                    if (this.f >= i) {
                        int i2 = this.d;
                        this.g = i + i2;
                        subscription.request(i2);
                        break;
                    }
                } else {
                    int length = replaySubscriptionArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            int i4 = this.d;
                            this.g = i + i4;
                            subscription.request(i4);
                            break;
                        } else if (replaySubscriptionArr[i3].index() < i) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                j2 = Q(this, j2);
                if (H(j2)) {
                    return;
                }
            } while (K(j2));
        }

        public void R(ReplaySubscription<T> replaySubscription) {
            ReplaySubscription<T>[] replaySubscriptionArr;
            ReplaySubscription<T>[] replaySubscriptionArr2;
            ReplaySubscription<T>[] replaySubscriptionArr3 = this.h;
            ReplaySubscription<T>[] replaySubscriptionArr4 = l;
            if (replaySubscriptionArr3 == replaySubscriptionArr4 || replaySubscriptionArr3 == (replaySubscriptionArr = k)) {
                return;
            }
            synchronized (this) {
                try {
                    ReplaySubscription<T>[] replaySubscriptionArr5 = this.h;
                    if (replaySubscriptionArr5 != replaySubscriptionArr4 && replaySubscriptionArr5 != replaySubscriptionArr) {
                        int length = replaySubscriptionArr5.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                i = -1;
                                break;
                            } else if (replaySubscriptionArr5[i] == replaySubscription) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        if (i < 0) {
                            return;
                        }
                        if (length == 1) {
                            replaySubscriptionArr2 = k;
                        } else {
                            ReplayInner[] replayInnerArr = new ReplayInner[length - 1];
                            System.arraycopy(replaySubscriptionArr5, 0, replayInnerArr, 0, i);
                            System.arraycopy(replaySubscriptionArr5, i + 1, replayInnerArr, i, (length - i) - 1);
                            replaySubscriptionArr2 = replayInnerArr;
                        }
                        this.h = replaySubscriptionArr2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public ReplaySubscription<T>[] S() {
            ReplaySubscription<T>[] replaySubscriptionArr;
            ReplaySubscription<T>[] replaySubscriptionArr2 = this.h;
            ReplaySubscription<T>[] replaySubscriptionArr3 = l;
            if (replaySubscriptionArr2 == replaySubscriptionArr3) {
                return replaySubscriptionArr2;
            }
            synchronized (this) {
                try {
                    replaySubscriptionArr = this.h;
                    if (replaySubscriptionArr != replaySubscriptionArr3) {
                        this.h = replaySubscriptionArr3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return replaySubscriptionArr;
        }

        public boolean T() {
            return M(this);
        }

        public boolean b(ReplayInner<T> replayInner) {
            ReplaySubscription<T>[] replaySubscriptionArr = this.h;
            ReplaySubscription<T>[] replaySubscriptionArr2 = l;
            if (replaySubscriptionArr == replaySubscriptionArr2) {
                return false;
            }
            synchronized (this) {
                try {
                    ReplaySubscription<T>[] replaySubscriptionArr3 = this.h;
                    if (replaySubscriptionArr3 == replaySubscriptionArr2) {
                        return false;
                    }
                    int length = replaySubscriptionArr3.length;
                    ReplayInner[] replayInnerArr = new ReplayInner[length + 1];
                    System.arraycopy(replaySubscriptionArr3, 0, replayInnerArr, 0, length);
                    replayInnerArr[length] = replayInner;
                    this.h = replayInnerArr;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return Operators.o(this.h);
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            long jN = N(this);
            if (H(jN)) {
                return;
            }
            if (I(jN)) {
                this.e.cancel();
            }
            FluxReplay.n.lazySet(this.a, null);
            CancellationException cancellationException = new CancellationException("Disconnected");
            ReplayBuffer<T> replayBuffer = this.b;
            replayBuffer.onError(cancellationException);
            for (ReplaySubscription<T> replaySubscription : S()) {
                replayBuffer.e(replaySubscription);
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) this.h);
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return H(this.i);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            ReplayBuffer<T> replayBuffer = this.b;
            if (replayBuffer.isDone()) {
                return;
            }
            replayBuffer.onComplete();
            for (ReplaySubscription<T> replaySubscription : S()) {
                replayBuffer.e(replaySubscription);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            ReplayBuffer<T> replayBuffer = this.b;
            if (replayBuffer.isDone()) {
                Operators.onErrorDropped(th, currentContext());
                return;
            }
            replayBuffer.onError(th);
            for (ReplaySubscription<T> replaySubscription : S()) {
                replayBuffer.e(replaySubscription);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            ReplayBuffer<T> replayBuffer = this.b;
            if (replayBuffer.isDone()) {
                Operators.onNextDropped(t, currentContext());
                return;
            }
            this.f++;
            replayBuffer.add(t);
            ReplaySubscription<T>[] replaySubscriptionArr = this.h;
            if (replaySubscriptionArr.length != 0) {
                for (ReplaySubscription<T> replaySubscription : replaySubscriptionArr) {
                    replayBuffer.e(replaySubscription);
                }
                return;
            }
            if (this.f % this.d == 0) {
                long jP = P(this);
                if (H(jP) || K(jP)) {
                    return;
                }
                L(jP + 1);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (this.b.isDone()) {
                subscription.cancel();
                return;
            }
            if (Operators.validate(this.e, subscription)) {
                this.e = subscription;
                if (H(O(this))) {
                    subscription.cancel();
                } else {
                    subscription.request(this.c);
                }
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (attr == Scannable.Attr.CAPACITY) {
                return Integer.valueOf(this.b.d());
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.b.getError();
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.b.size());
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(J());
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(isDisposed());
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public interface ReplaySubscription<T> extends Fuseable.QueueSubscription<T>, InnerProducer<T> {
        int A();

        int B();

        boolean D();

        long E();

        CoreSubscriber<? super T> actual();

        int index();

        boolean isCancelled();

        @Nullable
        Object l();

        void n(@Nullable Object obj);

        void o(int i);

        void s(long j);

        void t(int i);

        int v(int i);

        void z(int i);
    }

    public static final class SizeAndTimeBoundReplayBuffer<T> implements ReplayBuffer<T> {
        public final int a;
        public final int b;
        public final long c;
        public final Scheduler d;
        public int e;
        public volatile TimedNode<T> f;
        public TimedNode<T> g;
        public Throwable h;
        public volatile long i = Long.MIN_VALUE;

        public static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {
            final int index;
            final long time;
            final T value;

            public TimedNode(int i, @Nullable T t, long j) {
                this.index = i;
                this.value = t;
                this.time = j;
            }

            @Override // java.util.concurrent.atomic.AtomicReference
            public String toString() {
                return "TimedNode{index=" + this.index + ", value=" + this.value + ", time=" + this.time + AbstractJsonLexerKt.END_OBJ;
            }
        }

        public SizeAndTimeBoundReplayBuffer(int i, long j, Scheduler scheduler) {
            this.a = i;
            this.b = Operators.t(i);
            this.c = j;
            this.d = scheduler;
            TimedNode<T> timedNode = new TimedNode<>(-1, null, 0L);
            this.g = timedNode;
            this.f = timedNode;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public int a(ReplaySubscription<T> replaySubscription) {
            TimedNode<T> timedNodeG = g(replaySubscription);
            int i = 0;
            while (true) {
                timedNodeG = timedNodeG.get();
                if (timedNodeG == null || i == Integer.MAX_VALUE) {
                    break;
                }
                i++;
            }
            return i;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public void add(T t) {
            TimedNode<T> timedNode = this.g;
            int i = timedNode.index + 1;
            Scheduler scheduler = this.d;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            TimedNode<T> timedNode2 = new TimedNode<>(i, t, scheduler.now(timeUnit));
            timedNode.set(timedNode2);
            this.g = timedNode2;
            int i2 = this.e;
            if (i2 == this.a) {
                this.f = this.f.get();
            } else {
                this.e = i2 + 1;
            }
            long jNow = this.d.now(timeUnit);
            long j = this.c;
            long j2 = jNow - j;
            if (j == 0) {
                this.f = timedNode2;
                return;
            }
            TimedNode<T> timedNode3 = this.f;
            int i3 = 0;
            while (true) {
                TimedNode<T> timedNode4 = timedNode3.get();
                if (timedNode4 == null) {
                    return;
                }
                if (timedNode4.time > j2 || timedNode4 == timedNode2) {
                    break;
                }
                i3++;
                timedNode3 = timedNode4;
            }
            if (i3 != 0) {
                this.e -= i3;
                this.f = timedNode3;
            }
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public void b(ReplaySubscription<T> replaySubscription) {
            replaySubscription.n(null);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public boolean c(ReplaySubscription<T> replaySubscription) {
            return g(replaySubscription).get() == null;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public int d() {
            return this.a;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public void e(ReplaySubscription<T> replaySubscription) {
            if (replaySubscription.D()) {
                if (replaySubscription.A() == 0) {
                    i(replaySubscription);
                } else {
                    h(replaySubscription);
                }
            }
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        @Nullable
        public T f(ReplaySubscription<T> replaySubscription) {
            TimedNode<T> timedNode;
            TimedNode<T> timedNodeG = g(replaySubscription);
            long jNow = this.d.now(TimeUnit.NANOSECONDS) - this.c;
            while (true) {
                timedNode = timedNodeG.get();
                if (timedNode == null) {
                    break;
                }
                if (timedNode.time > jNow) {
                    timedNodeG = timedNode;
                    break;
                }
                timedNodeG = timedNode;
            }
            if (timedNode != null) {
                replaySubscription.n(timedNode);
                int i = timedNode.index;
                if ((i + 1) % this.b == 0) {
                    replaySubscription.t(i + 1);
                }
                return timedNodeG.value;
            }
            int i2 = timedNodeG.index;
            if (i2 == -1 || (i2 + 1) % this.b != 0) {
                return null;
            }
            replaySubscription.t(i2 + 1);
            return null;
        }

        public TimedNode<T> g(ReplaySubscription<T> replaySubscription) {
            long jNow = this.d.now(TimeUnit.NANOSECONDS) - this.c;
            TimedNode<T> timedNode = (TimedNode) replaySubscription.l();
            if (timedNode == null) {
                timedNode = this.f;
            }
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null || timedNode2.time > jNow) {
                    break;
                }
                timedNode = timedNode2;
            }
            return timedNode;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        @Nullable
        public Throwable getError() {
            return this.h;
        }

        public void h(ReplaySubscription<T> replaySubscription) {
            CoreSubscriber<? super T> coreSubscriberActual = replaySubscription.actual();
            int iV = 1;
            while (!replaySubscription.isCancelled()) {
                boolean z = this.i != Long.MIN_VALUE;
                coreSubscriberActual.onNext(null);
                if (z) {
                    Throwable th = this.h;
                    if (th != null) {
                        coreSubscriberActual.onError(th);
                        return;
                    } else {
                        coreSubscriberActual.onComplete();
                        return;
                    }
                }
                iV = replaySubscription.v(iV);
                if (iV == 0) {
                    return;
                }
            }
            replaySubscription.n(null);
        }

        public void i(ReplaySubscription<T> replaySubscription) {
            CoreSubscriber<? super T> coreSubscriberActual = replaySubscription.actual();
            int iV = 1;
            do {
                TimedNode<T> timedNode = (TimedNode) replaySubscription.l();
                if (timedNode == null) {
                    timedNode = this.f;
                    if (this.i == Long.MIN_VALUE) {
                        long jNow = this.d.now(TimeUnit.NANOSECONDS) - this.c;
                        TimedNode<T> timedNode2 = timedNode;
                        while (timedNode != null && timedNode.time <= jNow) {
                            timedNode2 = timedNode;
                            timedNode = timedNode.get();
                        }
                        timedNode = timedNode2;
                    }
                }
                long jE = replaySubscription.E();
                long j = 0;
                while (true) {
                    if (j == jE) {
                        break;
                    }
                    if (replaySubscription.isCancelled()) {
                        replaySubscription.n(null);
                        return;
                    }
                    boolean z = this.i != Long.MIN_VALUE;
                    TimedNode<T> timedNode3 = timedNode.get();
                    boolean z2 = timedNode3 == null;
                    if (z && z2) {
                        replaySubscription.n(null);
                        Throwable th = this.h;
                        if (th != null) {
                            coreSubscriberActual.onError(th);
                            return;
                        } else {
                            coreSubscriberActual.onComplete();
                            return;
                        }
                    }
                    if (z2) {
                        break;
                    }
                    coreSubscriberActual.onNext(timedNode3.value);
                    j++;
                    int i = timedNode3.index;
                    if ((i + 1) % this.b == 0) {
                        replaySubscription.t(i + 1);
                    }
                    timedNode = timedNode3;
                }
                if (j == jE) {
                    if (replaySubscription.isCancelled()) {
                        replaySubscription.n(null);
                        return;
                    }
                    boolean z3 = this.i != Long.MIN_VALUE;
                    boolean z4 = timedNode.get() == null;
                    if (z3 && z4) {
                        replaySubscription.n(null);
                        Throwable th2 = this.h;
                        if (th2 != null) {
                            coreSubscriberActual.onError(th2);
                            return;
                        } else {
                            coreSubscriberActual.onComplete();
                            return;
                        }
                    }
                }
                if (j != 0 && jE != Long.MAX_VALUE) {
                    replaySubscription.s(j);
                }
                replaySubscription.n(timedNode);
                iV = replaySubscription.v(iV);
            } while (iV != 0);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public boolean isDone() {
            return this.i != Long.MIN_VALUE;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public boolean isExpired() {
            long j = this.i;
            return j != Long.MIN_VALUE && this.d.now(TimeUnit.NANOSECONDS) - this.c > j;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public void onComplete() {
            this.i = this.d.now(TimeUnit.NANOSECONDS);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public void onError(Throwable th) {
            this.i = this.d.now(TimeUnit.NANOSECONDS);
            this.h = th;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public int size() {
            TimedNode<T> timedNode = this.f;
            int i = 0;
            while (true) {
                timedNode = timedNode.get();
                if (timedNode == null || i == Integer.MAX_VALUE) {
                    break;
                }
                i++;
            }
            return i;
        }
    }

    public static final class SizeBoundReplayBuffer<T> implements ReplayBuffer<T> {
        public final int a;
        public final int b;
        public volatile Node<T> c;
        public Node<T> d;
        public int e;
        public volatile boolean f;
        public Throwable g;

        public static final class Node<T> extends AtomicReference<Node<T>> {
            private static final long serialVersionUID = 3713592843205853725L;
            final int index;
            final T value;

            public Node(int i, @Nullable T t) {
                this.index = i;
                this.value = t;
            }

            @Override // java.util.concurrent.atomic.AtomicReference
            public String toString() {
                return "Node(" + this.value + ")";
            }
        }

        public SizeBoundReplayBuffer(int i) {
            if (i < 0) {
                throw new IllegalArgumentException("Limit cannot be negative");
            }
            this.a = i;
            this.b = Operators.t(i);
            Node<T> node = new Node<>(-1, null);
            this.d = node;
            this.c = node;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public int a(ReplaySubscription<T> replaySubscription) {
            Node<T> node = (Node) replaySubscription.l();
            if (node == null) {
                node = this.c;
            }
            int i = 0;
            while (true) {
                node = node.get();
                if (node == null || i == Integer.MAX_VALUE) {
                    break;
                }
                i++;
            }
            return i;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public void add(T t) {
            Node<T> node = this.d;
            Node<T> node2 = new Node<>(node.index + 1, t);
            node.set(node2);
            this.d = node2;
            int i = this.e;
            if (i == this.a) {
                this.c = this.c.get();
            } else {
                this.e = i + 1;
            }
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public void b(ReplaySubscription<T> replaySubscription) {
            replaySubscription.n(null);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public boolean c(ReplaySubscription<T> replaySubscription) {
            Node<T> node = (Node) replaySubscription.l();
            if (node == null) {
                node = this.c;
                replaySubscription.n(node);
            }
            return node.get() == null;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public int d() {
            return this.a;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public void e(ReplaySubscription<T> replaySubscription) {
            if (replaySubscription.D()) {
                if (replaySubscription.A() == 0) {
                    h(replaySubscription);
                } else {
                    g(replaySubscription);
                }
            }
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        @Nullable
        public T f(ReplaySubscription<T> replaySubscription) {
            Node<T> node = (Node) replaySubscription.l();
            if (node == null) {
                node = this.c;
                replaySubscription.n(node);
            }
            Node<T> node2 = node.get();
            if (node2 == null) {
                return null;
            }
            replaySubscription.n(node2);
            int i = node2.index;
            if ((i + 1) % this.b == 0) {
                replaySubscription.t(i + 1);
            }
            return node2.value;
        }

        public void g(ReplaySubscription<T> replaySubscription) {
            CoreSubscriber<? super T> coreSubscriberActual = replaySubscription.actual();
            int iV = 1;
            while (!replaySubscription.isCancelled()) {
                boolean z = this.f;
                coreSubscriberActual.onNext(null);
                if (z) {
                    Throwable th = this.g;
                    if (th != null) {
                        coreSubscriberActual.onError(th);
                        return;
                    } else {
                        coreSubscriberActual.onComplete();
                        return;
                    }
                }
                iV = replaySubscription.v(iV);
                if (iV == 0) {
                    return;
                }
            }
            replaySubscription.n(null);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        @Nullable
        public Throwable getError() {
            return this.g;
        }

        public void h(ReplaySubscription<T> replaySubscription) {
            CoreSubscriber<? super T> coreSubscriberActual = replaySubscription.actual();
            int iV = 1;
            do {
                long jE = replaySubscription.E();
                Node<T> node = (Node) replaySubscription.l();
                if (node == null) {
                    node = this.c;
                }
                long j = 0;
                while (true) {
                    if (j == jE) {
                        break;
                    }
                    if (replaySubscription.isCancelled()) {
                        replaySubscription.n(null);
                        return;
                    }
                    boolean z = this.f;
                    Node<T> node2 = node.get();
                    boolean z2 = node2 == null;
                    if (z && z2) {
                        replaySubscription.n(null);
                        Throwable th = this.g;
                        if (th != null) {
                            coreSubscriberActual.onError(th);
                            return;
                        } else {
                            coreSubscriberActual.onComplete();
                            return;
                        }
                    }
                    if (z2) {
                        break;
                    }
                    coreSubscriberActual.onNext(node2.value);
                    j++;
                    int i = node2.index;
                    if ((i + 1) % this.b == 0) {
                        replaySubscription.t(i + 1);
                    }
                    node = node2;
                }
                if (j == jE) {
                    if (replaySubscription.isCancelled()) {
                        replaySubscription.n(null);
                        return;
                    }
                    boolean z3 = this.f;
                    boolean z4 = node.get() == null;
                    if (z3 && z4) {
                        replaySubscription.n(null);
                        Throwable th2 = this.g;
                        if (th2 != null) {
                            coreSubscriberActual.onError(th2);
                            return;
                        } else {
                            coreSubscriberActual.onComplete();
                            return;
                        }
                    }
                }
                if (j != 0 && jE != Long.MAX_VALUE) {
                    replaySubscription.s(j);
                }
                replaySubscription.n(node);
                iV = replaySubscription.v(iV);
            } while (iV != 0);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public boolean isDone() {
            return this.f;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public boolean isExpired() {
            return false;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public void onComplete() {
            this.f = true;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public void onError(Throwable th) {
            this.g = th;
            this.f = true;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public int size() {
            Node<T> node = this.c;
            int i = 0;
            while (true) {
                node = node.get();
                if (node == null || i == Integer.MAX_VALUE) {
                    break;
                }
                i++;
            }
            return i;
        }
    }

    public static final class UnboundedReplayBuffer<T> implements ReplayBuffer<T> {
        public final int a;
        public final int b;
        public volatile int c;
        public final Object[] d;
        public Object[] e;
        public int f;
        public volatile boolean g;
        public Throwable h;

        public UnboundedReplayBuffer(int i) {
            this.a = i;
            this.b = Operators.t(i);
            Object[] objArr = new Object[i + 1];
            this.e = objArr;
            this.d = objArr;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public int a(ReplaySubscription<T> replaySubscription) {
            return this.c - replaySubscription.index();
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public void add(T t) {
            int i = this.f;
            Object[] objArr = this.e;
            if (i == objArr.length - 1) {
                Object[] objArr2 = new Object[objArr.length];
                objArr2[0] = t;
                this.f = 1;
                objArr[i] = objArr2;
                this.e = objArr2;
            } else {
                objArr[i] = t;
                this.f = i + 1;
            }
            this.c++;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public void b(ReplaySubscription<T> replaySubscription) {
            replaySubscription.n(null);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public boolean c(ReplaySubscription<T> replaySubscription) {
            return replaySubscription.index() == this.c;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public int d() {
            return Integer.MAX_VALUE;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public void e(ReplaySubscription<T> replaySubscription) {
            if (replaySubscription.D()) {
                if (replaySubscription.A() == 0) {
                    h(replaySubscription);
                } else {
                    g(replaySubscription);
                }
            }
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        @Nullable
        public T f(ReplaySubscription<T> replaySubscription) {
            int iIndex = replaySubscription.index();
            if (iIndex == this.c) {
                return null;
            }
            Object[] objArr = (Object[]) replaySubscription.l();
            if (objArr == null) {
                objArr = this.d;
                replaySubscription.n(objArr);
            }
            int iB = replaySubscription.B();
            if (iB == this.a) {
                objArr = (Object[]) objArr[iB];
                replaySubscription.n(objArr);
                iB = 0;
            }
            T t = (T) objArr[iB];
            replaySubscription.z(iB + 1);
            int i = iIndex + 1;
            if (i % this.b == 0) {
                replaySubscription.t(i);
            } else {
                replaySubscription.o(i);
            }
            return t;
        }

        public void g(ReplaySubscription<T> replaySubscription) {
            CoreSubscriber<? super T> coreSubscriberActual = replaySubscription.actual();
            int iV = 1;
            while (!replaySubscription.isCancelled()) {
                boolean z = this.g;
                coreSubscriberActual.onNext(null);
                if (z) {
                    Throwable th = this.h;
                    if (th != null) {
                        coreSubscriberActual.onError(th);
                        return;
                    } else {
                        coreSubscriberActual.onComplete();
                        return;
                    }
                }
                iV = replaySubscription.v(iV);
                if (iV == 0) {
                    return;
                }
            }
            replaySubscription.n(null);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        @Nullable
        public Throwable getError() {
            return this.h;
        }

        public void h(ReplaySubscription<T> replaySubscription) {
            CoreSubscriber<? super T> coreSubscriberActual = replaySubscription.actual();
            int i = this.a;
            int iV = 1;
            do {
                long jE = replaySubscription.E();
                Object[] objArr = (Object[]) replaySubscription.l();
                if (objArr == null) {
                    objArr = this.d;
                }
                int iB = replaySubscription.B();
                int iIndex = replaySubscription.index();
                long j = 0;
                while (true) {
                    if (j == jE) {
                        break;
                    }
                    if (replaySubscription.isCancelled()) {
                        replaySubscription.n(null);
                        return;
                    }
                    boolean z = this.g;
                    boolean z2 = iIndex == this.c;
                    if (z && z2) {
                        replaySubscription.n(null);
                        Throwable th = this.h;
                        if (th != null) {
                            coreSubscriberActual.onError(th);
                            return;
                        } else {
                            coreSubscriberActual.onComplete();
                            return;
                        }
                    }
                    if (z2) {
                        break;
                    }
                    if (iB == i) {
                        objArr = (Object[]) objArr[iB];
                        iB = 0;
                    }
                    coreSubscriberActual.onNext(objArr[iB]);
                    j++;
                    iB++;
                    iIndex++;
                    if (iIndex % this.b == 0) {
                        replaySubscription.t(iIndex);
                    }
                }
                if (j == jE) {
                    if (replaySubscription.isCancelled()) {
                        replaySubscription.n(null);
                        return;
                    }
                    boolean z3 = this.g;
                    boolean z4 = iIndex == this.c;
                    if (z3 && z4) {
                        replaySubscription.n(null);
                        Throwable th2 = this.h;
                        if (th2 != null) {
                            coreSubscriberActual.onError(th2);
                            return;
                        } else {
                            coreSubscriberActual.onComplete();
                            return;
                        }
                    }
                }
                if (j != 0 && jE != Long.MAX_VALUE) {
                    replaySubscription.s(j);
                }
                replaySubscription.o(iIndex);
                replaySubscription.z(iB);
                replaySubscription.n(objArr);
                iV = replaySubscription.v(iV);
            } while (iV != 0);
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public boolean isDone() {
            return this.g;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public boolean isExpired() {
            return false;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public void onComplete() {
            this.g = true;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public void onError(Throwable th) {
            this.h = th;
            this.g = true;
        }

        @Override // reactor.core.publisher.FluxReplay.ReplayBuffer
        public int size() {
            return this.c;
        }
    }

    public FluxReplay(CorePublisher<T> corePublisher, int i, long j, @Nullable Scheduler scheduler) {
        Objects.requireNonNull(corePublisher, "source");
        this.h = corePublisher;
        if (corePublisher instanceof OptimizableOperator) {
            this.m = (OptimizableOperator) corePublisher;
        } else {
            this.m = null;
        }
        if (i <= 0) {
            throw new IllegalArgumentException("History cannot be zero or negative : " + i);
        }
        this.i = i;
        if (scheduler == null || j >= 0) {
            this.j = j;
            this.k = scheduler;
        } else {
            throw new IllegalArgumentException("TTL cannot be negative : " + j);
        }
    }

    public ReplaySubscriber<T> S1() {
        if (this.k != null) {
            return new ReplaySubscriber<>(new SizeAndTimeBoundReplayBuffer(this.i, this.j, this.k), this, this.i);
        }
        if (this.i != Integer.MAX_VALUE) {
            return new ReplaySubscriber<>(new SizeBoundReplayBuffer(this.i), this, this.i);
        }
        int i = Queues.SMALL_BUFFER_SIZE;
        return new ReplaySubscriber<>(new UnboundedReplayBuffer(i), this, i);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final OptimizableOperator<?, ? extends T> b() {
        return this.m;
    }

    @Override // reactor.core.publisher.ConnectableFlux
    public void connect(Consumer<? super Disposable> consumer) {
        ReplaySubscriber<T> replaySubscriberS1;
        do {
            replaySubscriberS1 = this.l;
            if (replaySubscriberS1 != null) {
                break;
            } else {
                replaySubscriberS1 = S1();
            }
        } while (!androidx.concurrent.futures.a.a(n, this, (Object) null, replaySubscriberS1));
        boolean zT = replaySubscriberS1.T();
        consumer.accept(replaySubscriberS1);
        if (zT) {
            try {
                this.h.subscribe((CoreSubscriber) replaySubscriberS1);
            } catch (Throwable th) {
                Operators.reportThrowInSubscribe(replaySubscriberS1, th);
            }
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
        if (attr == Scannable.Attr.RUN_ON) {
            return this.k;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final CorePublisher<? extends T> source() {
        return this.h;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        try {
            CoreSubscriber<? super T> coreSubscriberU = u(coreSubscriber);
            if (coreSubscriberU == null) {
                return;
            }
            this.h.subscribe((CoreSubscriber) coreSubscriberU);
        } catch (Throwable th) {
            Operators.error(coreSubscriber, Operators.onOperatorError(th, coreSubscriber.currentContext()));
        }
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) throws Throwable {
        ReplaySubscriber<T> replaySubscriber;
        boolean z;
        while (true) {
            replaySubscriber = this.l;
            z = (this.k == null || replaySubscriber == null || !replaySubscriber.b.isExpired()) ? false : true;
            if (replaySubscriber != null && !z) {
                break;
            }
            ReplaySubscriber<T> replaySubscriberS1 = S1();
            if (androidx.concurrent.futures.a.a(n, this, replaySubscriber, replaySubscriberS1)) {
                replaySubscriber = replaySubscriberS1;
                break;
            }
        }
        ReplayInner<T> replayInner = new ReplayInner<>(coreSubscriber, replaySubscriber);
        coreSubscriber.onSubscribe(replayInner);
        replaySubscriber.b(replayInner);
        if (replayInner.isCancelled()) {
            replaySubscriber.R(replayInner);
            return null;
        }
        replaySubscriber.b.e(replayInner);
        if (z) {
            return replaySubscriber;
        }
        return null;
    }
}
