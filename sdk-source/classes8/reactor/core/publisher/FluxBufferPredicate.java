package reactor.core.publisher;

import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.BiPredicate;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxBufferPredicate<T, C extends Collection<? super T>> extends InternalFluxOperator<T, C> {
    public final Predicate<? super T> h;
    public final Supplier<C> i;
    public final Mode j;

    public static final class BufferPredicateSubscriber<T, C extends Collection<? super T>> extends AbstractQueue<C> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, C>, BooleanSupplier {
        public static final AtomicLongFieldUpdater<BufferPredicateSubscriber> k = AtomicLongFieldUpdater.newUpdater(BufferPredicateSubscriber.class, "h");
        public static final AtomicLongFieldUpdater<BufferPredicateSubscriber> l = AtomicLongFieldUpdater.newUpdater(BufferPredicateSubscriber.class, "i");
        public static final AtomicReferenceFieldUpdater<BufferPredicateSubscriber, Subscription> m = AtomicReferenceFieldUpdater.newUpdater(BufferPredicateSubscriber.class, Subscription.class, "j");
        public final CoreSubscriber<? super C> a;
        public final Supplier<C> b;
        public final Mode c;
        public final Predicate<? super T> d;

        @Nullable
        public C e;
        public boolean f;
        public volatile boolean g;
        public volatile long h;
        public volatile long i;
        public volatile Subscription j;

        public BufferPredicateSubscriber(CoreSubscriber<? super C> coreSubscriber, C c, Supplier<C> supplier, Predicate<? super T> predicate, Mode mode) {
            this.a = coreSubscriber;
            this.e = c;
            this.b = supplier;
            this.d = predicate;
            this.c = mode;
        }

        @Override // java.util.Queue
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public boolean offer(C c) {
            throw new IllegalArgumentException();
        }

        public final void I() {
            Collection collectionL = L();
            if (collectionL != null) {
                if (this.g) {
                    this.a.onNext(collectionL);
                } else if (k.getAndDecrement(this) > 0) {
                    this.a.onNext(collectionL);
                } else {
                    cancel();
                    this.a.onError(Exceptions.failWithOverflow("Could not emit buffer due to lack of requests"));
                }
            }
        }

        @Override // java.util.Queue
        @Nullable
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public C peek() {
            return this.e;
        }

        @Override // java.util.Queue
        @Nullable
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public C poll() {
            C c = this.e;
            if (c == null || c.isEmpty()) {
                return null;
            }
            synchronized (this) {
                this.e = null;
            }
            return c;
        }

        @Nullable
        public C L() {
            synchronized (this) {
                C c = this.e;
                if (c != null && this.j != Operators.cancelledSubscription()) {
                    if (c.isEmpty()) {
                        return null;
                    }
                    try {
                        C c2 = this.b.get();
                        Objects.requireNonNull(c2, "The bufferSupplier returned a null buffer");
                        C c3 = c2;
                        synchronized (this) {
                            try {
                                if (this.e == null) {
                                    return null;
                                }
                                this.e = c3;
                                return c;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        onError(Operators.onOperatorError(this.j, th2, this.a.currentContext()));
                        return null;
                    }
                }
                return null;
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super C> actual() {
            return this.a;
        }

        public boolean b(T t) {
            synchronized (this) {
                try {
                    C c = this.e;
                    if (c != null && this.j != Operators.cancelledSubscription()) {
                        c.add(t);
                        return false;
                    }
                    Operators.onDiscard(t, this.a.currentContext());
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            synchronized (this) {
                C c = this.e;
                this.e = null;
                Operators.onDiscardMultiple(c, this.a.currentContext());
            }
            u();
            Operators.terminate(m, this);
        }

        @Override // java.util.function.BooleanSupplier
        public boolean getAsBoolean() {
            return this.j == Operators.cancelledSubscription();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<C> iterator() {
            return isEmpty() ? Collections.emptyIterator() : Collections.singleton(this.e).iterator();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            u();
            DrainUtils.a(this.a, this, k, this, this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            C c;
            if (this.f) {
                Operators.onErrorDropped(th, this.a.currentContext());
                return;
            }
            this.f = true;
            synchronized (this) {
                c = this.e;
                this.e = null;
            }
            u();
            Operators.onDiscardMultiple(c, this.a.currentContext());
            this.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.j.request(1L);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(m, this, subscription)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                if (j == Long.MAX_VALUE) {
                    this.g = true;
                    k.set(this, Long.MAX_VALUE);
                    l.set(this, Long.MAX_VALUE);
                    this.j.request(Long.MAX_VALUE);
                    return;
                }
                if (DrainUtils.c(j, this.a, this, k, this, this)) {
                    return;
                }
                Operators.addCap(l, this, j);
                this.j.request(j);
            }
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.j;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.f);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(getAsBoolean());
            }
            if (attr == Scannable.Attr.CAPACITY) {
                C c = this.e;
                return Integer.valueOf(c != null ? c.size() : 0);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.h);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            C c = this.e;
            return (c == null || c.isEmpty()) ? 0 : 1;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "FluxBufferPredicate";
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.f) {
                Operators.onNextDropped(t, this.a.currentContext());
                return true;
            }
            try {
                boolean zTest = this.d.test(t);
                Mode mode = this.c;
                if (mode == Mode.UNTIL && zTest) {
                    if (b(t)) {
                        return true;
                    }
                    I();
                } else if (mode == Mode.UNTIL_CUT_BEFORE && zTest) {
                    I();
                    if (b(t)) {
                        return true;
                    }
                } else if (mode == Mode.WHILE && !zTest) {
                    I();
                } else if (b(t)) {
                    return true;
                }
                if (this.g) {
                    return true;
                }
                AtomicLongFieldUpdater<BufferPredicateSubscriber> atomicLongFieldUpdater = l;
                return (((atomicLongFieldUpdater.decrementAndGet(this) > 0L ? 1 : (atomicLongFieldUpdater.decrementAndGet(this) == 0L ? 0 : -1)) == 0) && ((k.get(this) > 0L ? 1 : (k.get(this) == 0L ? 0 : -1)) > 0) && atomicLongFieldUpdater.compareAndSet(this, 0L, 1L)) ? false : true;
            } catch (Throwable th) {
                Context contextCurrentContext = this.a.currentContext();
                onError(Operators.onOperatorError(this.j, th, t, contextCurrentContext));
                Operators.onDiscard(t, contextCurrentContext);
                return true;
            }
        }

        public void u() {
            Predicate<? super T> predicate = this.d;
            if (predicate instanceof Disposable) {
                ((Disposable) predicate).dispose();
            }
        }
    }

    public static class ChangedPredicate<T, K> implements Predicate<T>, Disposable {
        public Function<? super T, ? extends K> a;
        public BiPredicate<? super K, ? super K> b;
        public K c;

        public ChangedPredicate(Function<? super T, ? extends K> function, BiPredicate<? super K, ? super K> biPredicate) {
            this.a = function;
            this.b = biPredicate;
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            this.c = null;
        }

        @Override // java.util.function.Predicate
        public boolean test(T t) {
            K kApply = this.a.apply(t);
            K k = this.c;
            if (k == null) {
                this.c = kApply;
                return false;
            }
            boolean zTest = this.b.test(k, kApply);
            this.c = kApply;
            return !zTest;
        }
    }

    public enum Mode {
        UNTIL,
        UNTIL_CUT_BEFORE,
        WHILE
    }

    public FluxBufferPredicate(Flux<? extends T> flux, Predicate<? super T> predicate, Supplier<C> supplier, Mode mode) {
        super(flux);
        Objects.requireNonNull(predicate, "predicate");
        this.h = predicate;
        Objects.requireNonNull(supplier, "bufferSupplier");
        this.i = supplier;
        this.j = mode;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return 1;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super C> coreSubscriber) {
        C c = this.i.get();
        Objects.requireNonNull(c, "The bufferSupplier returned a null initial buffer");
        return new BufferPredicateSubscriber(coreSubscriber, c, this.i, this.h, this.j);
    }
}
