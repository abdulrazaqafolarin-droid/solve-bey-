package reactor.core.publisher;

import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Spliterator;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.Consumer;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.function.Tuple2;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxIterable<T> extends Flux<T> implements Fuseable, SourceProducer<T> {
    public final Iterable<? extends T> g;

    @Nullable
    public final Runnable h;

    public static final class IterableSubscription<T> implements InnerProducer<T>, Fuseable.SynchronousSubscription<T>, Consumer<T> {
        public static final AtomicLongFieldUpdater<IterableSubscription> l = AtomicLongFieldUpdater.newUpdater(IterableSubscription.class, "f");
        public final CoreSubscriber<? super T> a;
        public final Spliterator<? extends T> b;
        public final boolean c;
        public final Runnable d;
        public volatile boolean e;
        public volatile long f;
        public int g;
        public T h;
        public boolean i = false;
        public T j;
        public Throwable k;

        public IterableSubscription(CoreSubscriber<? super T> coreSubscriber, Spliterator<? extends T> spliterator, boolean z, @Nullable Runnable runnable) {
            this.a = coreSubscriber;
            this.b = spliterator;
            this.c = z;
            this.d = runnable;
        }

        public boolean H() {
            if (!this.i) {
                this.b.tryAdvance(this);
            }
            return this.i;
        }

        public T I() {
            if (!this.i && !H()) {
                throw new NoSuchElementException();
            }
            this.i = false;
            T t = this.j;
            this.j = null;
            return t;
        }

        public final void J() {
            Runnable runnable = this.d;
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Throwable th) {
                    Operators.onErrorDropped(th, this.a.currentContext());
                }
            }
        }

        public void K(long j) {
            CoreSubscriber<? super T> coreSubscriber = this.a;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 != j) {
                        try {
                            T tI = I();
                            Objects.requireNonNull(tI, "The iterator returned a null value");
                            if (this.e) {
                                return;
                            }
                            coreSubscriber.onNext(tI);
                            if (this.e) {
                                return;
                            }
                            try {
                                boolean zH = H();
                                if (this.e) {
                                    return;
                                }
                                if (!zH) {
                                    coreSubscriber.onComplete();
                                    J();
                                    return;
                                }
                                j2++;
                            } catch (Throwable th) {
                                coreSubscriber.onError(th);
                                J();
                                return;
                            }
                        } catch (Throwable th2) {
                            coreSubscriber.onError(th2);
                            J();
                            return;
                        }
                    } else {
                        j = this.f;
                        if (j == j2) {
                            break;
                        }
                    }
                }
                j = l.addAndGet(this, -j2);
            } while (j != 0);
        }

        @Override // java.util.function.Consumer
        public void accept(T t) {
            this.i = true;
            this.j = t;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            J();
            this.e = true;
            Operators.onDiscard(this.j, this.a.currentContext());
            Operators.onDiscardMultiple(this.b, this.c, this.a.currentContext());
        }

        @Override // java.util.Collection
        public void clear() {
            Operators.onDiscard(this.j, this.a.currentContext());
            Operators.onDiscardMultiple(this.b, this.c, this.a.currentContext());
            this.g = 2;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            int i = this.g;
            if (i == 2) {
                return true;
            }
            if (this.e && !this.c) {
                return true;
            }
            if (i != 1 && i != 0) {
                try {
                    if (H()) {
                        this.g = 0;
                        return false;
                    }
                    this.g = 2;
                    return true;
                } catch (Throwable th) {
                    this.g = 0;
                    this.k = th;
                }
            }
            return false;
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            T tI;
            Throwable th = this.k;
            if (th != null) {
                this.g = 2;
                throw Exceptions.propagate(th);
            }
            if (isEmpty()) {
                J();
                return null;
            }
            if (this.g == 0) {
                tI = I();
            } else {
                tI = this.h;
                this.h = null;
            }
            this.g = 3;
            if (tI != null) {
                return tI;
            }
            J();
            throw new NullPointerException("iterator returned a null value");
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j) && Operators.addCap(l, this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    u();
                } else {
                    K(j);
                }
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.e);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.f);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.g == 2);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.g == 2 ? 0 : 1;
        }

        public void u() {
            CoreSubscriber<? super T> coreSubscriber = this.a;
            while (!this.e) {
                try {
                    T tI = I();
                    Objects.requireNonNull(tI, "The iterator returned a null value");
                    if (this.e) {
                        return;
                    }
                    coreSubscriber.onNext(tI);
                    if (this.e) {
                        return;
                    }
                    try {
                        boolean zH = H();
                        if (this.e) {
                            return;
                        }
                        if (!zH) {
                            coreSubscriber.onComplete();
                            J();
                            return;
                        }
                    } catch (Exception e) {
                        coreSubscriber.onError(e);
                        J();
                        return;
                    }
                } catch (Exception e3) {
                    coreSubscriber.onError(e3);
                    J();
                    return;
                }
            }
        }
    }

    public static final class IterableSubscriptionConditional<T> implements InnerProducer<T>, Fuseable.SynchronousSubscription<T>, Consumer<T> {
        public static final AtomicLongFieldUpdater<IterableSubscriptionConditional> l = AtomicLongFieldUpdater.newUpdater(IterableSubscriptionConditional.class, "f");
        public final Fuseable.ConditionalSubscriber<? super T> a;
        public final Spliterator<? extends T> b;
        public final boolean c;
        public final Runnable d;
        public volatile boolean e;
        public volatile long f;
        public int g;
        public T h;
        public boolean i = false;
        public T j;
        public Throwable k;

        public IterableSubscriptionConditional(Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber, Spliterator<? extends T> spliterator, boolean z, @Nullable Runnable runnable) {
            this.a = conditionalSubscriber;
            this.b = spliterator;
            this.c = z;
            this.d = runnable;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void J() {
            Runnable runnable = this.d;
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Throwable th) {
                    Operators.onErrorDropped(th, this.a.currentContext());
                }
            }
        }

        public boolean H() {
            if (!this.i) {
                this.b.tryAdvance(this);
            }
            return this.i;
        }

        public T I() {
            if (!this.i && !H()) {
                throw new NoSuchElementException();
            }
            this.i = false;
            T t = this.j;
            this.j = null;
            return t;
        }

        public void K(long j) {
            Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber = this.a;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 != j) {
                        try {
                            T tI = I();
                            Objects.requireNonNull(tI, "The iterator returned a null value");
                            if (this.e) {
                                return;
                            }
                            boolean zTryOnNext = conditionalSubscriber.tryOnNext(tI);
                            if (this.e) {
                                return;
                            }
                            try {
                                boolean zH = H();
                                if (this.e) {
                                    return;
                                }
                                if (!zH) {
                                    conditionalSubscriber.onComplete();
                                    J();
                                    return;
                                } else if (zTryOnNext) {
                                    j2++;
                                }
                            } catch (Throwable th) {
                                conditionalSubscriber.onError(th);
                                J();
                                return;
                            }
                        } catch (Throwable th2) {
                            conditionalSubscriber.onError(th2);
                            J();
                            return;
                        }
                    } else {
                        j = this.f;
                        if (j == j2) {
                            break;
                        }
                    }
                }
                j = l.addAndGet(this, -j2);
            } while (j != 0);
        }

        @Override // java.util.function.Consumer
        public void accept(T t) {
            this.i = true;
            this.j = t;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            J();
            this.e = true;
            Operators.onDiscard(this.j, this.a.currentContext());
            Operators.onDiscardMultiple(this.b, this.c, this.a.currentContext());
        }

        @Override // java.util.Collection
        public void clear() {
            Operators.onDiscard(this.j, this.a.currentContext());
            Operators.onDiscardMultiple(this.b, this.c, this.a.currentContext());
            this.g = 2;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            int i = this.g;
            if (i == 2) {
                return true;
            }
            if (this.e && !this.c) {
                return true;
            }
            if (i != 1 && i != 0) {
                try {
                    if (H()) {
                        this.g = 0;
                        return false;
                    }
                    this.g = 2;
                    return true;
                } catch (Throwable th) {
                    this.g = 0;
                    this.k = th;
                }
            }
            return false;
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            T tI;
            Throwable th = this.k;
            if (th != null) {
                this.g = 2;
                throw Exceptions.propagate(th);
            }
            if (isEmpty()) {
                J();
                return null;
            }
            if (this.g == 0) {
                tI = I();
            } else {
                tI = this.h;
                this.h = null;
            }
            this.g = 3;
            return tI;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j) && Operators.addCap(l, this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    u();
                } else {
                    K(j);
                }
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.e);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.f);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.g == 2);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.g == 2 ? 0 : 1;
        }

        public void u() {
            Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber = this.a;
            while (!this.e) {
                try {
                    T tI = I();
                    Objects.requireNonNull(tI, "The iterator returned a null value");
                    if (this.e) {
                        return;
                    }
                    conditionalSubscriber.tryOnNext(tI);
                    if (this.e) {
                        return;
                    }
                    try {
                        boolean zH = H();
                        if (this.e) {
                            return;
                        }
                        if (!zH) {
                            conditionalSubscriber.onComplete();
                            J();
                            return;
                        }
                    } catch (Exception e) {
                        conditionalSubscriber.onError(e);
                        J();
                        return;
                    }
                } catch (Exception e3) {
                    conditionalSubscriber.onError(e3);
                    J();
                    return;
                }
            }
        }
    }

    public FluxIterable(Iterable<? extends T> iterable) {
        Objects.requireNonNull(iterable, "iterable");
        this.g = iterable;
        this.h = null;
    }

    public static <T> boolean O1(Spliterator<? extends T> spliterator) {
        return spliterator.hasCharacteristics(64);
    }

    public static <T> void P1(CoreSubscriber<? super T> coreSubscriber, Spliterator<? extends T> spliterator, boolean z) {
        Q1(coreSubscriber, spliterator, z, null);
    }

    public static <T> void Q1(CoreSubscriber<? super T> coreSubscriber, Spliterator<? extends T> spliterator, boolean z, @Nullable Runnable runnable) {
        if (spliterator == null) {
            Operators.error(coreSubscriber, new NullPointerException("The iterator is null"));
            return;
        }
        if (z) {
            try {
                if (spliterator.estimateSize() == 0) {
                    Operators.complete(coreSubscriber);
                    if (runnable != null) {
                        try {
                            runnable.run();
                            return;
                        } catch (Throwable th) {
                            Operators.onErrorDropped(th, coreSubscriber.currentContext());
                            return;
                        }
                    }
                    return;
                }
            } catch (Throwable th2) {
                Operators.error(coreSubscriber, Operators.onOperatorError(th2, coreSubscriber.currentContext()));
                if (runnable != null) {
                    try {
                        runnable.run();
                        return;
                    } catch (Throwable th3) {
                        Operators.onErrorDropped(th3, coreSubscriber.currentContext());
                        return;
                    }
                }
                return;
            }
        }
        if (coreSubscriber instanceof Fuseable.ConditionalSubscriber) {
            IterableSubscriptionConditional iterableSubscriptionConditional = new IterableSubscriptionConditional((Fuseable.ConditionalSubscriber) coreSubscriber, spliterator, z, runnable);
            try {
                if (iterableSubscriptionConditional.H()) {
                    coreSubscriber.onSubscribe(iterableSubscriptionConditional);
                    return;
                } else {
                    Operators.complete(coreSubscriber);
                    iterableSubscriptionConditional.J();
                    return;
                }
            } catch (Throwable th4) {
                Operators.error(coreSubscriber, th4);
                iterableSubscriptionConditional.J();
                return;
            }
        }
        IterableSubscription iterableSubscription = new IterableSubscription(coreSubscriber, spliterator, z, runnable);
        try {
            if (iterableSubscription.H()) {
                coreSubscriber.onSubscribe(iterableSubscription);
            } else {
                Operators.complete(coreSubscriber);
                iterableSubscription.J();
            }
        } catch (Throwable th5) {
            Operators.error(coreSubscriber, th5);
            iterableSubscription.J();
        }
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.BUFFERED) {
            Iterable<? extends T> iterable = this.g;
            if (iterable instanceof Collection) {
                return Integer.valueOf(((Collection) iterable).size());
            }
            if (iterable instanceof Tuple2) {
                return Integer.valueOf(((Tuple2) iterable).size());
            }
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        try {
            Spliterator<? extends T> spliterator = this.g.spliterator();
            Q1(coreSubscriber, spliterator, O1(spliterator), this.h);
        } catch (Throwable th) {
            Operators.error(coreSubscriber, Operators.onOperatorError(th, coreSubscriber.currentContext()));
        }
    }
}
