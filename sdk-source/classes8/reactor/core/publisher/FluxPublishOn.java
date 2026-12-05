package reactor.core.publisher;

import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.Supplier;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxPublishOn<T> extends InternalFluxOperator<T, T> implements Fuseable {
    public final Scheduler h;
    public final boolean i;
    public final Supplier<? extends Queue<T>> j;
    public final int k;
    public final int l;

    public static final class PublishOnConditionalSubscriber<T> implements Fuseable.QueueSubscription<T>, Runnable, InnerOperator<T, T> {
        public static final AtomicIntegerFieldUpdater<PublishOnConditionalSubscriber> t = AtomicIntegerFieldUpdater.newUpdater(PublishOnConditionalSubscriber.class, "m");
        public static final AtomicIntegerFieldUpdater<PublishOnConditionalSubscriber> u = AtomicIntegerFieldUpdater.newUpdater(PublishOnConditionalSubscriber.class, "n");
        public static final AtomicLongFieldUpdater<PublishOnConditionalSubscriber> v = AtomicLongFieldUpdater.newUpdater(PublishOnConditionalSubscriber.class, "o");
        public final Fuseable.ConditionalSubscriber<? super T> a;
        public final Scheduler.Worker b;
        public final Scheduler c;
        public final boolean d;
        public final int e;
        public final int f;
        public final Supplier<? extends Queue<T>> g;
        public Subscription h;
        public Queue<T> i;
        public volatile boolean j;
        public volatile boolean k;
        public Throwable l;
        public volatile int m;
        public volatile int n;
        public volatile long o;
        public int p;
        public long q;
        public long r;
        public boolean s;

        public PublishOnConditionalSubscriber(Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber, Scheduler scheduler, Scheduler.Worker worker, boolean z, int i, int i2, Supplier<? extends Queue<T>> supplier) {
            this.a = conditionalSubscriber;
            this.b = worker;
            this.c = scheduler;
            this.d = z;
            this.e = i;
            this.g = supplier;
            this.f = Operators.u(i, i2);
        }

        public void H(Subscriber<?> subscriber, Throwable th) {
            try {
                subscriber.onError(th);
            } finally {
                this.b.dispose();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void I() {
            Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber = this.a;
            Queue<T> queue = this.i;
            long j = this.q;
            long j2 = this.r;
            int iAddAndGet = 1;
            while (true) {
                long j3 = this.o;
                while (j != j3) {
                    boolean z = this.k;
                    try {
                        T tPoll = queue.poll();
                        boolean z2 = tPoll == 0;
                        if (b(z, z2, conditionalSubscriber, tPoll)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        if (conditionalSubscriber.tryOnNext(tPoll)) {
                            j++;
                        }
                        j2++;
                        if (j2 == this.f) {
                            this.h.request(j2);
                            j2 = 0;
                        }
                    } catch (Throwable th) {
                        Exceptions.throwIfFatal(th);
                        this.h.cancel();
                        queue.clear();
                        H(conditionalSubscriber, Operators.onOperatorError(th, this.a.currentContext()));
                        return;
                    }
                }
                if (j == j3 && b(this.k, queue.isEmpty(), conditionalSubscriber, null)) {
                    return;
                }
                int i = this.m;
                if (iAddAndGet == i) {
                    this.q = j;
                    this.r = j2;
                    iAddAndGet = t.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        public void J() {
            int iAddAndGet = 1;
            while (!this.j) {
                boolean z = this.k;
                this.a.onNext(null);
                if (z) {
                    Throwable th = this.l;
                    if (th != null) {
                        H(this.a, th);
                        return;
                    } else {
                        u(this.a);
                        return;
                    }
                }
                iAddAndGet = t.addAndGet(this, -iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            clear();
        }

        public void K() {
            Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber = this.a;
            Queue<T> queue = this.i;
            long j = this.q;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.o;
                while (j != j2) {
                    try {
                        T tPoll = queue.poll();
                        if (this.j) {
                            Operators.onDiscard(tPoll, this.a.currentContext());
                            Operators.onDiscardQueueWithClear(queue, this.a.currentContext(), null);
                            return;
                        } else if (tPoll == null) {
                            u(conditionalSubscriber);
                            return;
                        } else if (conditionalSubscriber.tryOnNext(tPoll)) {
                            j++;
                        }
                    } catch (Throwable th) {
                        H(conditionalSubscriber, Operators.onOperatorError(this.h, th, this.a.currentContext()));
                        return;
                    }
                }
                if (this.j) {
                    Operators.onDiscardQueueWithClear(queue, this.a.currentContext(), null);
                    return;
                }
                if (queue.isEmpty()) {
                    u(conditionalSubscriber);
                    return;
                }
                int i = this.m;
                if (iAddAndGet == i) {
                    this.q = j;
                    iAddAndGet = t.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        public void L(@Nullable Subscription subscription, @Nullable Throwable th, @Nullable Object obj) {
            if (t.getAndIncrement(this) != 0) {
                if (this.j) {
                    if (this.p == 2) {
                        this.i.clear();
                        return;
                    } else {
                        Operators.onDiscard(obj, this.a.currentContext());
                        return;
                    }
                }
                return;
            }
            try {
                this.b.schedule(this);
            } catch (RejectedExecutionException e) {
                if (this.p == 2) {
                    this.i.clear();
                } else if (this.s) {
                    clear();
                } else {
                    Operators.onDiscardQueueWithClear(this.i, this.a.currentContext(), null);
                }
                Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber = this.a;
                conditionalSubscriber.onError(Operators.onRejectedExecution(e, subscription, th, obj, conditionalSubscriber.currentContext()));
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public boolean b(boolean z, boolean z2, Subscriber<?> subscriber, @Nullable T t2) {
            if (this.j) {
                Operators.onDiscard(t2, this.a.currentContext());
                if (this.p == 2) {
                    this.i.clear();
                } else {
                    Operators.onDiscardQueueWithClear(this.i, this.a.currentContext(), null);
                }
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.d) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.l;
                if (th != null) {
                    H(subscriber, th);
                } else {
                    u(subscriber);
                }
                return true;
            }
            Throwable th2 = this.l;
            if (th2 == null) {
                if (!z2) {
                    return false;
                }
                u(subscriber);
                return true;
            }
            Operators.onDiscard(t2, this.a.currentContext());
            if (this.p == 2) {
                this.i.clear();
            } else {
                Operators.onDiscardQueueWithClear(this.i, this.a.currentContext(), null);
            }
            H(subscriber, th2);
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.j) {
                return;
            }
            this.j = true;
            this.h.cancel();
            this.b.dispose();
            if (t.getAndIncrement(this) == 0) {
                if (this.p == 2) {
                    this.i.clear();
                } else {
                    if (this.s) {
                        return;
                    }
                    Operators.onDiscardQueueWithClear(this.i, this.a.currentContext(), null);
                }
            }
        }

        @Override // java.util.Collection
        public void clear() {
            if (u.getAndIncrement(this) != 0) {
                return;
            }
            int iAddAndGet = 1;
            while (true) {
                Operators.onDiscardQueueWithClear(this.i, this.a.currentContext(), null);
                int i = this.n;
                if (iAddAndGet == i) {
                    iAddAndGet = u.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.i.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.k) {
                return;
            }
            this.k = true;
            L(null, null, null);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.k) {
                Operators.onErrorDropped(th, this.a.currentContext());
                return;
            }
            this.l = th;
            this.k = true;
            L(null, th, null);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t2) {
            if (this.p == 2) {
                L(this, null, null);
                return;
            }
            if (this.k) {
                Operators.onNextDropped(t2, this.a.currentContext());
                return;
            }
            if (this.j) {
                Operators.onDiscard(t2, this.a.currentContext());
                return;
            }
            if (!this.i.offer(t2)) {
                Operators.onDiscard(t2, this.a.currentContext());
                this.l = Operators.onOperatorError(this.h, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), t2, this.a.currentContext());
                this.k = true;
            }
            L(this, null, t2);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.h, subscription)) {
                this.h = subscription;
                if (subscription instanceof Fuseable.QueueSubscription) {
                    Fuseable.QueueSubscription queueSubscription = (Fuseable.QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.p = 1;
                        this.i = queueSubscription;
                        this.k = true;
                        this.a.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.p = 2;
                        this.i = queueSubscription;
                        this.a.onSubscribe(this);
                        subscription.request(Operators.v(this.e));
                        return;
                    }
                }
                this.i = this.g.get();
                this.a.onSubscribe(this);
                subscription.request(Operators.v(this.e));
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            T tPoll = this.i.poll();
            if (tPoll != null && this.p != 1) {
                long j = this.r + 1;
                if (j == this.f) {
                    this.r = 0L;
                    this.h.request(j);
                } else {
                    this.r = j;
                }
            }
            return tPoll;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(v, this, j);
                L(this, null, null);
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

        @Override // java.lang.Runnable
        public void run() {
            if (this.s) {
                J();
            } else if (this.p == 1) {
                K();
            } else {
                I();
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.o);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.h;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.j);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.k);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                Queue<T> queue = this.i;
                return Integer.valueOf(queue != null ? queue.size() : 0);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.l;
            }
            if (attr == Scannable.Attr.DELAY_ERROR) {
                return Boolean.valueOf(this.d);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.e);
            }
            if (attr == Scannable.Attr.RUN_ON) {
                return this.b;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.i.size();
        }

        public void u(Subscriber<?> subscriber) {
            subscriber.onComplete();
            this.b.dispose();
        }
    }

    public static final class PublishOnSubscriber<T> implements Fuseable.QueueSubscription<T>, Runnable, InnerOperator<T, T> {
        public static final AtomicIntegerFieldUpdater<PublishOnSubscriber> s = AtomicIntegerFieldUpdater.newUpdater(PublishOnSubscriber.class, "m");
        public static final AtomicIntegerFieldUpdater<PublishOnSubscriber> t = AtomicIntegerFieldUpdater.newUpdater(PublishOnSubscriber.class, "n");
        public static final AtomicLongFieldUpdater<PublishOnSubscriber> u = AtomicLongFieldUpdater.newUpdater(PublishOnSubscriber.class, "o");
        public final CoreSubscriber<? super T> a;
        public final Scheduler b;
        public final Scheduler.Worker c;
        public final boolean d;
        public final int e;
        public final int f;
        public final Supplier<? extends Queue<T>> g;
        public Subscription h;
        public Queue<T> i;
        public volatile boolean j;
        public volatile boolean k;
        public Throwable l;
        public volatile int m;
        public volatile int n;
        public volatile long o;
        public int p;
        public long q;
        public boolean r;

        public PublishOnSubscriber(CoreSubscriber<? super T> coreSubscriber, Scheduler scheduler, Scheduler.Worker worker, boolean z, int i, int i2, Supplier<? extends Queue<T>> supplier) {
            this.a = coreSubscriber;
            this.c = worker;
            this.b = scheduler;
            this.d = z;
            this.e = i;
            this.g = supplier;
            this.f = Operators.u(i, i2);
        }

        public void H(Subscriber<?> subscriber, Throwable th) {
            try {
                subscriber.onError(th);
            } finally {
                this.c.dispose();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void I() {
            Subscriber<?> subscriber = this.a;
            Queue<T> queue = this.i;
            long j = this.q;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.o;
                while (j != jAddAndGet) {
                    boolean z = this.k;
                    try {
                        T tPoll = queue.poll();
                        boolean z2 = tPoll == 0;
                        if (b(z, z2, subscriber, tPoll)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        subscriber.onNext(tPoll);
                        j++;
                        if (j == this.f) {
                            if (jAddAndGet != Long.MAX_VALUE) {
                                jAddAndGet = u.addAndGet(this, -j);
                            }
                            this.h.request(j);
                            j = 0;
                        }
                    } catch (Throwable th) {
                        Exceptions.throwIfFatal(th);
                        this.h.cancel();
                        if (this.p == 2) {
                            this.i.clear();
                        } else {
                            Operators.onDiscardQueueWithClear(this.i, this.a.currentContext(), null);
                        }
                        H(subscriber, Operators.onOperatorError(th, this.a.currentContext()));
                        return;
                    }
                }
                if (j == jAddAndGet && b(this.k, queue.isEmpty(), subscriber, null)) {
                    return;
                }
                int i = this.m;
                if (iAddAndGet == i) {
                    this.q = j;
                    iAddAndGet = s.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        public void J() {
            int iAddAndGet = 1;
            while (!this.j) {
                boolean z = this.k;
                this.a.onNext(null);
                if (z) {
                    Throwable th = this.l;
                    if (th != null) {
                        H(this.a, th);
                        return;
                    } else {
                        u(this.a);
                        return;
                    }
                }
                iAddAndGet = s.addAndGet(this, -iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            clear();
        }

        public void K() {
            CoreSubscriber<? super T> coreSubscriber = this.a;
            Queue<T> queue = this.i;
            long j = this.q;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.o;
                while (j != j2) {
                    try {
                        T tPoll = queue.poll();
                        if (this.j) {
                            Operators.onDiscard(tPoll, this.a.currentContext());
                            Operators.onDiscardQueueWithClear(queue, this.a.currentContext(), null);
                            return;
                        } else if (tPoll == null) {
                            u(coreSubscriber);
                            return;
                        } else {
                            coreSubscriber.onNext(tPoll);
                            j++;
                        }
                    } catch (Throwable th) {
                        H(coreSubscriber, Operators.onOperatorError(this.h, th, this.a.currentContext()));
                        return;
                    }
                }
                if (this.j) {
                    Operators.onDiscardQueueWithClear(queue, this.a.currentContext(), null);
                    return;
                }
                if (queue.isEmpty()) {
                    u(coreSubscriber);
                    return;
                }
                int i = this.m;
                if (iAddAndGet == i) {
                    this.q = j;
                    iAddAndGet = s.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        public void L(@Nullable Subscription subscription, @Nullable Throwable th, @Nullable Object obj) {
            if (s.getAndIncrement(this) != 0) {
                if (this.j) {
                    if (this.p == 2) {
                        this.i.clear();
                        return;
                    } else {
                        Operators.onDiscard(obj, this.a.currentContext());
                        return;
                    }
                }
                return;
            }
            try {
                this.c.schedule(this);
            } catch (RejectedExecutionException e) {
                if (this.p == 2) {
                    this.i.clear();
                } else if (this.r) {
                    clear();
                } else {
                    Operators.onDiscardQueueWithClear(this.i, this.a.currentContext(), null);
                }
                CoreSubscriber<? super T> coreSubscriber = this.a;
                coreSubscriber.onError(Operators.onRejectedExecution(e, subscription, th, obj, coreSubscriber.currentContext()));
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public boolean b(boolean z, boolean z2, Subscriber<?> subscriber, @Nullable T t2) {
            if (this.j) {
                Operators.onDiscard(t2, this.a.currentContext());
                if (this.p == 2) {
                    this.i.clear();
                } else {
                    Operators.onDiscardQueueWithClear(this.i, this.a.currentContext(), null);
                }
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.d) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.l;
                if (th != null) {
                    H(subscriber, th);
                } else {
                    u(subscriber);
                }
                return true;
            }
            Throwable th2 = this.l;
            if (th2 == null) {
                if (!z2) {
                    return false;
                }
                u(subscriber);
                return true;
            }
            Operators.onDiscard(t2, this.a.currentContext());
            if (this.p == 2) {
                this.i.clear();
            } else {
                Operators.onDiscardQueueWithClear(this.i, this.a.currentContext(), null);
            }
            H(subscriber, th2);
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.j) {
                return;
            }
            this.j = true;
            this.h.cancel();
            this.c.dispose();
            if (s.getAndIncrement(this) == 0) {
                if (this.p == 2) {
                    this.i.clear();
                } else {
                    if (this.r) {
                        return;
                    }
                    Operators.onDiscardQueueWithClear(this.i, this.a.currentContext(), null);
                }
            }
        }

        @Override // java.util.Collection
        public void clear() {
            if (t.getAndIncrement(this) != 0) {
                return;
            }
            int iAddAndGet = 1;
            while (true) {
                Operators.onDiscardQueueWithClear(this.i, this.a.currentContext(), null);
                int i = this.n;
                if (iAddAndGet == i) {
                    iAddAndGet = t.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.i.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.k) {
                return;
            }
            this.k = true;
            L(null, null, null);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.k) {
                Operators.onErrorDropped(th, this.a.currentContext());
                return;
            }
            this.l = th;
            this.k = true;
            L(null, th, null);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t2) {
            if (this.p == 2) {
                L(this, null, null);
                return;
            }
            if (this.k) {
                Operators.onNextDropped(t2, this.a.currentContext());
                return;
            }
            if (this.j) {
                Operators.onDiscard(t2, this.a.currentContext());
                return;
            }
            if (!this.i.offer(t2)) {
                Operators.onDiscard(t2, this.a.currentContext());
                this.l = Operators.onOperatorError(this.h, Exceptions.failWithOverflow(Exceptions.BACKPRESSURE_ERROR_QUEUE_FULL), t2, this.a.currentContext());
                this.k = true;
            }
            L(this, null, t2);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.h, subscription)) {
                this.h = subscription;
                if (subscription instanceof Fuseable.QueueSubscription) {
                    Fuseable.QueueSubscription queueSubscription = (Fuseable.QueueSubscription) subscription;
                    int iRequestFusion = queueSubscription.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.p = 1;
                        this.i = queueSubscription;
                        this.k = true;
                        this.a.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.p = 2;
                        this.i = queueSubscription;
                        this.a.onSubscribe(this);
                        subscription.request(Operators.v(this.e));
                        return;
                    }
                }
                this.i = this.g.get();
                this.a.onSubscribe(this);
                subscription.request(Operators.v(this.e));
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            T tPoll = this.i.poll();
            if (tPoll != null && this.p != 1) {
                long j = this.q + 1;
                if (j == this.f) {
                    this.q = 0L;
                    this.h.request(j);
                } else {
                    this.q = j;
                }
            }
            return tPoll;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(u, this, j);
                L(this, null, null);
            }
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.r = true;
            return 2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.r) {
                J();
            } else if (this.p == 1) {
                K();
            } else {
                I();
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.o);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.h;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.j);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.k);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                Queue<T> queue = this.i;
                return Integer.valueOf(queue != null ? queue.size() : 0);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.l;
            }
            if (attr == Scannable.Attr.DELAY_ERROR) {
                return Boolean.valueOf(this.d);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.valueOf(this.e);
            }
            if (attr == Scannable.Attr.RUN_ON) {
                return this.c;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.i.size();
        }

        public void u(Subscriber<?> subscriber) {
            subscriber.onComplete();
            this.c.dispose();
        }
    }

    public FluxPublishOn(Flux<? extends T> flux, Scheduler scheduler, boolean z, int i, int i2, Supplier<? extends Queue<T>> supplier) {
        super(flux);
        if (i <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
        }
        Objects.requireNonNull(scheduler, "scheduler");
        this.h = scheduler;
        this.i = z;
        this.k = i;
        this.l = i2;
        Objects.requireNonNull(supplier, "queueSupplier");
        this.j = supplier;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.k;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_ON) {
            return this.h;
        }
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        Scheduler.Worker workerCreateWorker = this.h.createWorker();
        Objects.requireNonNull(workerCreateWorker, "The scheduler returned a null worker");
        Scheduler.Worker worker = workerCreateWorker;
        if (!(coreSubscriber instanceof Fuseable.ConditionalSubscriber)) {
            return new PublishOnSubscriber(coreSubscriber, this.h, worker, this.i, this.k, this.l, this.j);
        }
        this.source.subscribe((CoreSubscriber<? super Object>) new PublishOnConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this.h, worker, this.i, this.k, this.l, this.j));
        return null;
    }
}
