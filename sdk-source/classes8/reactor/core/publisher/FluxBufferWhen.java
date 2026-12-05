package reactor.core.publisher;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxBufferWhen<T, OPEN, CLOSE, BUFFER extends Collection<? super T>> extends InternalFluxOperator<T, BUFFER> {
    public final Publisher<OPEN> h;
    public final Function<? super OPEN, ? extends Publisher<CLOSE>> i;
    public final Supplier<BUFFER> j;
    public final Supplier<? extends Queue<BUFFER>> k;

    public static final class BufferWhenCloseSubscriber<T, BUFFER extends Collection<? super T>> implements Disposable, InnerConsumer<Object> {
        public static final AtomicReferenceFieldUpdater<BufferWhenCloseSubscriber, Subscription> d = AtomicReferenceFieldUpdater.newUpdater(BufferWhenCloseSubscriber.class, Subscription.class, "a");
        public volatile Subscription a;
        public final BufferWhenMainSubscriber<T, ?, ?, BUFFER> b;
        public final long c;

        public BufferWhenCloseSubscriber(BufferWhenMainSubscriber<T, ?, ?, BUFFER> bufferWhenMainSubscriber, long j) {
            this.b = bufferWhenMainSubscriber;
            this.c = j;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.b.currentContext();
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            Operators.terminate(d, this);
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return this.a == Operators.cancelledSubscription();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.a != Operators.cancelledSubscription()) {
                d.lazySet(this, Operators.cancelledSubscription());
                this.b.u(this, this.c);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.a == Operators.cancelledSubscription()) {
                Operators.onErrorDropped(th, this.b.b);
            } else {
                d.lazySet(this, Operators.cancelledSubscription());
                this.b.b(this, th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            Subscription subscription = this.a;
            if (subscription != Operators.cancelledSubscription()) {
                d.lazySet(this, Operators.cancelledSubscription());
                subscription.cancel();
                this.b.u(this, this.c);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(d, this, subscription)) {
                this.a.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.ACTUAL) {
                return this.b;
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.a;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.MAX_VALUE;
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

    public static final class BufferWhenMainSubscriber<T, OPEN, CLOSE, BUFFER extends Collection<? super T>> implements InnerOperator<T, BUFFER> {
        public static final AtomicLongFieldUpdater<BufferWhenMainSubscriber> q = AtomicLongFieldUpdater.newUpdater(BufferWhenMainSubscriber.class, "h");
        public static final AtomicReferenceFieldUpdater<BufferWhenMainSubscriber, Subscription> r = AtomicReferenceFieldUpdater.newUpdater(BufferWhenMainSubscriber.class, Subscription.class, "i");
        public static final AtomicReferenceFieldUpdater<BufferWhenMainSubscriber, Throwable> s = AtomicReferenceFieldUpdater.newUpdater(BufferWhenMainSubscriber.class, Throwable.class, "j");
        public static final AtomicIntegerFieldUpdater<BufferWhenMainSubscriber> t = AtomicIntegerFieldUpdater.newUpdater(BufferWhenMainSubscriber.class, "k");
        public final CoreSubscriber<? super BUFFER> a;
        public final Context b;
        public final Publisher<? extends OPEN> c;
        public final Function<? super OPEN, ? extends Publisher<? extends CLOSE>> d;
        public final Supplier<BUFFER> e;
        public final Queue<BUFFER> g;
        public volatile long h;
        public volatile Subscription i;
        public volatile Throwable j;
        public volatile int k;
        public volatile boolean l;
        public volatile boolean m;
        public long n;
        public long p;
        public LinkedHashMap<Long, BUFFER> o = new LinkedHashMap<>();
        public final Disposable.Composite f = Disposables.composite();

        public BufferWhenMainSubscriber(CoreSubscriber<? super BUFFER> coreSubscriber, Supplier<BUFFER> supplier, Supplier<? extends Queue<BUFFER>> supplier2, Publisher<? extends OPEN> publisher, Function<? super OPEN, ? extends Publisher<? extends CLOSE>> function) {
            this.a = coreSubscriber;
            this.b = coreSubscriber.currentContext();
            this.c = publisher;
            this.d = function;
            this.e = supplier;
            this.g = supplier2.get();
        }

        public void H() {
            if (t.getAndIncrement(this) != 0) {
                return;
            }
            long j = this.p;
            CoreSubscriber<? super BUFFER> coreSubscriber = this.a;
            Queue<BUFFER> queue = this.g;
            int iAddAndGet = 1;
            do {
                long j2 = this.h;
                while (j != j2) {
                    if (this.m) {
                        Operators.onDiscardQueueWithClear(queue, this.b, new j1());
                        return;
                    }
                    boolean z = this.l;
                    if (z && this.j != null) {
                        Operators.onDiscardQueueWithClear(queue, this.b, new j1());
                        coreSubscriber.onError(Exceptions.terminate(s, this));
                        return;
                    }
                    BUFFER bufferPoll = queue.poll();
                    boolean z2 = bufferPoll == null;
                    if (z && z2) {
                        coreSubscriber.onComplete();
                        return;
                    } else {
                        if (z2) {
                            break;
                        }
                        coreSubscriber.onNext(bufferPoll);
                        j++;
                    }
                }
                if (j == j2) {
                    if (this.m) {
                        Operators.onDiscardQueueWithClear(queue, this.b, new j1());
                        return;
                    }
                    if (this.l) {
                        if (this.j != null) {
                            Operators.onDiscardQueueWithClear(queue, this.b, new j1());
                            coreSubscriber.onError(Exceptions.terminate(s, this));
                            return;
                        } else if (queue.isEmpty()) {
                            coreSubscriber.onComplete();
                            return;
                        }
                    }
                }
                this.p = j;
                iAddAndGet = t.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void I(OPEN open) {
            try {
                BUFFER buffer = this.e.get();
                Objects.requireNonNull(buffer, "The bufferSupplier returned a null Collection");
                BUFFER buffer2 = buffer;
                Publisher<? extends CLOSE> publisherApply = this.d.apply(open);
                Objects.requireNonNull(publisherApply, "The bufferClose returned a null Publisher");
                Publisher<? extends CLOSE> publisher = publisherApply;
                long j = this.n;
                this.n = 1 + j;
                synchronized (this) {
                    try {
                        LinkedHashMap<Long, BUFFER> linkedHashMap = this.o;
                        if (linkedHashMap == null) {
                            return;
                        }
                        linkedHashMap.put(Long.valueOf(j), buffer2);
                        BufferWhenCloseSubscriber bufferWhenCloseSubscriber = new BufferWhenCloseSubscriber(this, j);
                        this.f.add(bufferWhenCloseSubscriber);
                        publisher.subscribe(bufferWhenCloseSubscriber);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                Operators.terminate(r, this);
                if (!Exceptions.addThrowable(s, this, th2)) {
                    Operators.onErrorDropped(th2, this.b);
                    return;
                }
                this.f.dispose();
                synchronized (this) {
                    LinkedHashMap<Long, BUFFER> linkedHashMap2 = this.o;
                    this.o = null;
                    this.l = true;
                    H();
                    if (linkedHashMap2 != null) {
                        Iterator<BUFFER> it = linkedHashMap2.values().iterator();
                        while (it.hasNext()) {
                            Operators.onDiscardMultiple(it.next(), this.b);
                        }
                    }
                }
            }
        }

        public void J(BufferWhenOpenSubscriber<OPEN> bufferWhenOpenSubscriber) {
            this.f.remove(bufferWhenOpenSubscriber);
            if (this.f.size() == 0) {
                Operators.terminate(r, this);
                this.l = true;
                H();
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super BUFFER> actual() {
            return this.a;
        }

        public void b(Disposable disposable, Throwable th) {
            LinkedHashMap<Long, BUFFER> linkedHashMap;
            Operators.terminate(r, this);
            this.f.remove(disposable);
            if (!Exceptions.addThrowable(s, this, th)) {
                Operators.onErrorDropped(th, this.b);
                return;
            }
            this.f.dispose();
            synchronized (this) {
                linkedHashMap = this.o;
                this.o = null;
            }
            this.l = true;
            H();
            if (linkedHashMap != null) {
                Iterator<BUFFER> it = linkedHashMap.values().iterator();
                while (it.hasNext()) {
                    Operators.onDiscardMultiple(it.next(), this.b);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            LinkedHashMap<Long, BUFFER> linkedHashMap;
            if (Operators.terminate(r, this)) {
                this.m = true;
                this.f.dispose();
                synchronized (this) {
                    linkedHashMap = this.o;
                    this.o = null;
                }
                if (t.getAndIncrement(this) == 0) {
                    Operators.onDiscardQueueWithClear(this.g, this.b, new j1());
                }
                if (linkedHashMap == null || linkedHashMap.isEmpty()) {
                    return;
                }
                Iterator<BUFFER> it = linkedHashMap.values().iterator();
                while (it.hasNext()) {
                    Operators.onDiscardMultiple(it.next(), this.b);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f.dispose();
            synchronized (this) {
                try {
                    LinkedHashMap<Long, BUFFER> linkedHashMap = this.o;
                    if (linkedHashMap == null) {
                        return;
                    }
                    Iterator<BUFFER> it = linkedHashMap.values().iterator();
                    while (it.hasNext()) {
                        this.g.offer(it.next());
                    }
                    this.o = null;
                    this.l = true;
                    H();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            LinkedHashMap<Long, BUFFER> linkedHashMap;
            if (!Exceptions.addThrowable(s, this, th)) {
                Operators.onErrorDropped(th, this.b);
                return;
            }
            this.f.dispose();
            synchronized (this) {
                linkedHashMap = this.o;
                this.o = null;
            }
            this.l = true;
            H();
            if (linkedHashMap != null) {
                Iterator<BUFFER> it = linkedHashMap.values().iterator();
                while (it.hasNext()) {
                    Operators.onDiscardMultiple(it.next(), this.b);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t2) {
            synchronized (this) {
                try {
                    LinkedHashMap<Long, BUFFER> linkedHashMap = this.o;
                    if (linkedHashMap == null) {
                        return;
                    }
                    if (linkedHashMap.isEmpty()) {
                        Operators.onDiscard(t2, this.b);
                        return;
                    }
                    Iterator<BUFFER> it = linkedHashMap.values().iterator();
                    while (it.hasNext()) {
                        it.next().add(t2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(r, this, subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            Operators.addCap(q, this, j);
            H();
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.i;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.o.values().stream().mapToInt(new h1()).sum());
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.m);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.l);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.h);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.j;
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        public void u(BufferWhenCloseSubscriber<T, BUFFER> bufferWhenCloseSubscriber, long j) {
            boolean z;
            this.f.remove(bufferWhenCloseSubscriber);
            if (this.f.size() == 0) {
                Operators.terminate(r, this);
                z = true;
            } else {
                z = false;
            }
            synchronized (this) {
                try {
                    LinkedHashMap<Long, BUFFER> linkedHashMap = this.o;
                    if (linkedHashMap == null) {
                        return;
                    }
                    this.g.offer(linkedHashMap.remove(Long.valueOf(j)));
                    if (z) {
                        this.l = true;
                    }
                    H();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class BufferWhenOpenSubscriber<OPEN> implements Disposable, InnerConsumer<OPEN> {
        public static final AtomicReferenceFieldUpdater<BufferWhenOpenSubscriber, Subscription> c = AtomicReferenceFieldUpdater.newUpdater(BufferWhenOpenSubscriber.class, Subscription.class, "a");
        public volatile Subscription a;
        public final BufferWhenMainSubscriber<?, OPEN, ?, ?> b;

        public BufferWhenOpenSubscriber(BufferWhenMainSubscriber<?, OPEN, ?, ?> bufferWhenMainSubscriber) {
            this.b = bufferWhenMainSubscriber;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.b.currentContext();
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            Operators.terminate(c, this);
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return this.a == Operators.cancelledSubscription();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            c.lazySet(this, Operators.cancelledSubscription());
            this.b.J(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            c.lazySet(this, Operators.cancelledSubscription());
            this.b.b(this, th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(OPEN open) {
            this.b.I(open);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(c, this, subscription)) {
                this.a.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.ACTUAL) {
                return this.b;
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.a;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.MAX_VALUE;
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

    public FluxBufferWhen(Flux<? extends T> flux, Publisher<OPEN> publisher, Function<? super OPEN, ? extends Publisher<CLOSE>> function, Supplier<BUFFER> supplier, Supplier<? extends Queue<BUFFER>> supplier2) {
        super(flux);
        Objects.requireNonNull(publisher, "start");
        this.h = publisher;
        Objects.requireNonNull(function, "end");
        this.i = function;
        Objects.requireNonNull(supplier, "bufferSupplier");
        this.j = supplier;
        Objects.requireNonNull(supplier2, "queueSupplier");
        this.k = supplier2;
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
    public CoreSubscriber<? super T> u(CoreSubscriber<? super BUFFER> coreSubscriber) {
        BufferWhenMainSubscriber bufferWhenMainSubscriber = new BufferWhenMainSubscriber(coreSubscriber, this.j, this.k, this.h, this.i);
        coreSubscriber.onSubscribe(bufferWhenMainSubscriber);
        BufferWhenOpenSubscriber bufferWhenOpenSubscriber = new BufferWhenOpenSubscriber(bufferWhenMainSubscriber);
        if (!bufferWhenMainSubscriber.f.add(bufferWhenOpenSubscriber)) {
            return null;
        }
        this.h.subscribe(bufferWhenOpenSubscriber);
        return bufferWhenMainSubscriber;
    }
}
