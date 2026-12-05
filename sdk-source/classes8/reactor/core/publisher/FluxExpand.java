package reactor.core.publisher;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxExpand<T> extends InternalFluxOperator<T, T> {
    public final boolean h;
    public final Function<? super T, ? extends Publisher<? extends T>> i;
    public final int j;

    public static final class ExpandBreathSubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T> {
        public static final AtomicIntegerFieldUpdater<ExpandBreathSubscriber> s = AtomicIntegerFieldUpdater.newUpdater(ExpandBreathSubscriber.class, "q");
        public final Function<? super T, ? extends Publisher<? extends T>> n;
        public final Queue<Publisher<? extends T>> o;
        public volatile boolean p;
        public volatile int q;
        public long r;

        public ExpandBreathSubscriber(CoreSubscriber<? super T> coreSubscriber, Function<? super T, ? extends Publisher<? extends T>> function, int i) {
            super(coreSubscriber);
            this.n = function;
            this.o = (Queue) Queues.unbounded(i).get();
        }

        public void L() {
            if (s.getAndIncrement(this) == 0) {
                do {
                    Queue<Publisher<? extends T>> queue = this.o;
                    if (isCancelled()) {
                        queue.clear();
                    } else if (!this.p) {
                        if (queue.isEmpty()) {
                            J(Operators.cancelledSubscription());
                            super.cancel();
                            this.a.onComplete();
                        } else {
                            Publisher<? extends T> publisherPoll = queue.poll();
                            long j = this.r;
                            if (j != 0) {
                                this.r = 0L;
                                s(j);
                            }
                            this.p = true;
                            publisherPoll.subscribe(this);
                        }
                    }
                } while (s.decrementAndGet(this) != 0);
            }
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            L();
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            this.p = false;
            L();
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            J(Operators.cancelledSubscription());
            super.cancel();
            this.a.onError(th);
            L();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.r++;
            this.a.onNext((Object) t);
            try {
                Publisher<? extends T> publisherApply = this.n.apply(t);
                Objects.requireNonNull(publisherApply, "The expander returned a null Publisher");
                this.o.offer(publisherApply);
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                super.cancel();
                this.a.onError(th);
                L();
            }
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            J(subscription);
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr != Scannable.Attr.BUFFERED) {
                return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
            }
            Queue<Publisher<? extends T>> queue = this.o;
            return Integer.valueOf(queue != null ? queue.size() : 0);
        }
    }

    public static final class ExpandDepthSubscriber<T> implements InnerConsumer<T> {
        public static final AtomicReferenceFieldUpdater<ExpandDepthSubscriber, Subscription> e = AtomicReferenceFieldUpdater.newUpdater(ExpandDepthSubscriber.class, Subscription.class, "d");
        public ExpandDepthSubscription<T> a;
        public volatile boolean b;
        public volatile T c;
        public volatile Subscription d;

        public ExpandDepthSubscriber(ExpandDepthSubscription<T> expandDepthSubscription) {
            this.a = expandDepthSubscription;
        }

        public void b() {
            Operators.terminate(e, this);
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.actual().currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.d != Operators.cancelledSubscription()) {
                this.a.u(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.d != Operators.cancelledSubscription()) {
                this.a.H(this, th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.d != Operators.cancelledSubscription()) {
                this.c = t;
                this.a.I();
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(e, this, subscription)) {
                subscription.request(1L);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a.a;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.b);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        public void u() {
            this.d.request(1L);
        }
    }

    public static final class ExpandDepthSubscription<T> implements InnerProducer<T> {
        public static final AtomicReferenceFieldUpdater<ExpandDepthSubscription, Throwable> l = AtomicReferenceFieldUpdater.newUpdater(ExpandDepthSubscription.class, Throwable.class, "c");
        public static final AtomicIntegerFieldUpdater<ExpandDepthSubscription> m = AtomicIntegerFieldUpdater.newUpdater(ExpandDepthSubscription.class, "d");
        public static final AtomicLongFieldUpdater<ExpandDepthSubscription> n = AtomicLongFieldUpdater.newUpdater(ExpandDepthSubscription.class, "e");
        public static final AtomicReferenceFieldUpdater<ExpandDepthSubscription, Object> o = AtomicReferenceFieldUpdater.newUpdater(ExpandDepthSubscription.class, Object.class, "f");
        public static final AtomicIntegerFieldUpdater<ExpandDepthSubscription> p = AtomicIntegerFieldUpdater.newUpdater(ExpandDepthSubscription.class, "g");
        public final CoreSubscriber<? super T> a;
        public final Function<? super T, ? extends Publisher<? extends T>> b;
        public volatile Throwable c;
        public volatile int d;
        public volatile long e;
        public volatile Object f;
        public volatile int g;
        public Deque<ExpandDepthSubscriber<T>> h;
        public volatile boolean i;
        public CorePublisher<? extends T> j;
        public long k;

        public ExpandDepthSubscription(CoreSubscriber<? super T> coreSubscriber, Function<? super T, ? extends Publisher<? extends T>> function, int i) {
            this.a = coreSubscriber;
            this.b = function;
            this.h = new ArrayDeque(i);
        }

        public void H(ExpandDepthSubscriber expandDepthSubscriber, Throwable th) {
            Exceptions.addThrowable(l, this, th);
            expandDepthSubscriber.b = true;
            b();
        }

        public void I() {
            b();
        }

        @Nullable
        public ExpandDepthSubscriber<T> J() {
            ExpandDepthSubscriber<T> expandDepthSubscriberPollFirst;
            synchronized (this) {
                try {
                    Deque<ExpandDepthSubscriber<T>> deque = this.h;
                    expandDepthSubscriberPollFirst = deque != null ? deque.pollFirst() : null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return expandDepthSubscriberPollFirst;
        }

        public boolean K(ExpandDepthSubscriber<T> expandDepthSubscriber) {
            synchronized (this) {
                try {
                    Deque<ExpandDepthSubscriber<T>> deque = this.h;
                    if (deque == null) {
                        return false;
                    }
                    deque.offerFirst(expandDepthSubscriber);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public boolean L(ExpandDepthSubscriber<T> expandDepthSubscriber) {
            AtomicReferenceFieldUpdater<ExpandDepthSubscription, Object> atomicReferenceFieldUpdater;
            Object obj;
            do {
                atomicReferenceFieldUpdater = o;
                obj = atomicReferenceFieldUpdater.get(this);
                if (obj == this) {
                    expandDepthSubscriber.b();
                    return false;
                }
            } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, this, obj, expandDepthSubscriber));
            return true;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public void b() {
            if (p.getAndIncrement(this) != 0) {
                return;
            }
            CoreSubscriber<? super T> coreSubscriber = this.a;
            long j = this.k;
            int iAddAndGet = 1;
            while (true) {
                Object obj = this.f;
                Publisher<? extends T> publisher = null;
                if (this.i || obj == this) {
                    break;
                }
                ExpandDepthSubscriber<T> expandDepthSubscriber = (ExpandDepthSubscriber) obj;
                CorePublisher<? extends T> corePublisher = this.j;
                if (expandDepthSubscriber == null && corePublisher != null) {
                    this.j = null;
                    m.getAndIncrement(this);
                    ExpandDepthSubscriber<T> expandDepthSubscriber2 = new ExpandDepthSubscriber<>(this);
                    if (!L(expandDepthSubscriber2)) {
                        return;
                    } else {
                        corePublisher.subscribe((Subscriber<? super Object>) expandDepthSubscriber2);
                    }
                } else {
                    if (expandDepthSubscriber == null) {
                        return;
                    }
                    boolean z = expandDepthSubscriber.b;
                    T t = expandDepthSubscriber.c;
                    boolean z2 = false;
                    if (t != null && j != this.e) {
                        expandDepthSubscriber.c = null;
                        coreSubscriber.onNext(t);
                        j++;
                        try {
                            Publisher<? extends T> publisherApply = this.b.apply(t);
                            Objects.requireNonNull(publisherApply, "The expander returned a null Publisher");
                            publisher = publisherApply;
                        } catch (Throwable th) {
                            Exceptions.throwIfFatal(th);
                            expandDepthSubscriber.b();
                            expandDepthSubscriber.b = true;
                            Exceptions.addThrowable(l, this, th);
                            z = true;
                            t = (T) null;
                        }
                        if (publisher != null && K(expandDepthSubscriber)) {
                            m.getAndIncrement(this);
                            ExpandDepthSubscriber<T> expandDepthSubscriber3 = new ExpandDepthSubscriber<>(this);
                            if (!L(expandDepthSubscriber3)) {
                                return;
                            }
                            publisher.subscribe(expandDepthSubscriber3);
                            z2 = true;
                        }
                    }
                    if (!z2 && z && t == null) {
                        if (m.decrementAndGet(this) == 0) {
                            Throwable thTerminate = Exceptions.terminate(l, this);
                            if (thTerminate != null) {
                                coreSubscriber.onError(thTerminate);
                                return;
                            } else {
                                coreSubscriber.onComplete();
                                return;
                            }
                        }
                        ExpandDepthSubscriber<T> expandDepthSubscriberJ = J();
                        if (expandDepthSubscriberJ == null || !L(expandDepthSubscriberJ)) {
                            return;
                        } else {
                            expandDepthSubscriberJ.u();
                        }
                    }
                }
                int i = this.g;
                if (iAddAndGet == i) {
                    this.k = j;
                    iAddAndGet = p.addAndGet(this, -iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
            this.j = null;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Deque<ExpandDepthSubscriber<T>> deque;
            if (this.i) {
                return;
            }
            this.i = true;
            synchronized (this) {
                deque = this.h;
                this.h = null;
            }
            if (deque != null) {
                while (!deque.isEmpty()) {
                    deque.poll().b();
                }
            }
            Object andSet = o.getAndSet(this, this);
            if (andSet == this || andSet == null) {
                return;
            }
            ((ExpandDepthSubscriber) andSet).b();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(n, this, j);
                b();
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.i);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.e);
            }
            return attr == Scannable.Attr.ERROR ? this.c : super.scanUnsafe(attr);
        }

        public void u(ExpandDepthSubscriber expandDepthSubscriber) {
            expandDepthSubscriber.b = true;
            b();
        }
    }

    public FluxExpand(Flux<T> flux, Function<? super T, ? extends Publisher<? extends T>> function, boolean z, int i) {
        super(flux);
        this.i = function;
        this.h = z;
        this.j = i;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        if (!this.h) {
            ExpandDepthSubscription expandDepthSubscription = new ExpandDepthSubscription(coreSubscriber, this.i, this.j);
            expandDepthSubscription.j = this.source;
            coreSubscriber.onSubscribe(expandDepthSubscription);
            return null;
        }
        ExpandBreathSubscriber expandBreathSubscriber = new ExpandBreathSubscriber(coreSubscriber, this.i, this.j);
        expandBreathSubscriber.o.offer(this.source);
        coreSubscriber.onSubscribe(expandBreathSubscriber);
        expandBreathSubscriber.L();
        return null;
    }
}
