package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.BiFunction;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ParallelMergeReduce<T> extends Mono<T> implements Scannable, Fuseable {
    public final ParallelFlux<? extends T> b;
    public final BiFunction<T, T, T> c;

    public static final class MergeReduceInner<T> implements InnerConsumer<T> {
        public static final AtomicReferenceFieldUpdater<MergeReduceInner, Subscription> f = AtomicReferenceFieldUpdater.newUpdater(MergeReduceInner.class, Subscription.class, "c");
        public final MergeReduceMain<T> a;
        public final BiFunction<T, T, T> b;
        public volatile Subscription c;
        public T d;
        public boolean e;

        public MergeReduceInner(MergeReduceMain<T> mergeReduceMain, BiFunction<T, T, T> biFunction) {
            this.a = mergeReduceMain;
            this.b = biFunction;
        }

        public void b() {
            Operators.terminate(f, this);
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.u(this.d);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.e = true;
                this.a.a(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, currentContext());
                return;
            }
            T t2 = this.d;
            if (t2 == null) {
                this.d = t;
                return;
            }
            try {
                T tApply = this.b.apply(t2, t);
                Objects.requireNonNull(tApply, "The reducer returned a null value");
                this.d = tApply;
            } catch (Throwable th) {
                onError(Operators.onOperatorError(this.c, th, t, currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(f, this, subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.c == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.e);
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.d != null ? 1 : 0);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public static final class MergeReduceMain<T> extends Operators.MonoSubscriber<T, T> {
        public static final AtomicReferenceFieldUpdater<MergeReduceMain, SlotPair> h = AtomicReferenceFieldUpdater.newUpdater(MergeReduceMain.class, SlotPair.class, "e");
        public static final AtomicIntegerFieldUpdater<MergeReduceMain> i = AtomicIntegerFieldUpdater.newUpdater(MergeReduceMain.class, "f");
        public static final AtomicReferenceFieldUpdater<MergeReduceMain, Throwable> j = AtomicReferenceFieldUpdater.newUpdater(MergeReduceMain.class, Throwable.class, "g");
        public final MergeReduceInner<T>[] c;
        public final BiFunction<T, T, T> d;
        public volatile SlotPair<T> e;
        public volatile int f;
        public volatile Throwable g;

        public MergeReduceMain(CoreSubscriber<? super T> coreSubscriber, int i2, BiFunction<T, T, T> biFunction) {
            super(coreSubscriber);
            MergeReduceInner<T>[] mergeReduceInnerArr = new MergeReduceInner[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                mergeReduceInnerArr[i3] = new MergeReduceInner<>(this, biFunction);
            }
            this.c = mergeReduceInnerArr;
            this.d = biFunction;
            i.lazySet(this, i2);
        }

        public void a(Throwable th) {
            if (androidx.concurrent.futures.a.a(j, this, (Object) null, th)) {
                cancel();
                this.actual.onError(th);
            } else if (this.g != th) {
                Operators.onErrorDropped(th, this.actual.currentContext());
            }
        }

        @Nullable
        public SlotPair<T> b(T t) {
            SlotPair<T> slotPair;
            int iB;
            while (true) {
                slotPair = this.e;
                if (slotPair == null) {
                    slotPair = new SlotPair<>();
                    if (!androidx.concurrent.futures.a.a(h, this, (Object) null, slotPair)) {
                        continue;
                    }
                }
                iB = slotPair.b();
                if (iB >= 0) {
                    break;
                }
                androidx.concurrent.futures.a.a(h, this, slotPair, (Object) null);
            }
            if (iB == 0) {
                slotPair.a = t;
            } else {
                slotPair.b = t;
            }
            if (!slotPair.a()) {
                return null;
            }
            androidx.concurrent.futures.a.a(h, this, slotPair, (Object) null);
            return slotPair;
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            for (MergeReduceInner<T> mergeReduceInner : this.c) {
                mergeReduceInner.b();
            }
            super.cancel();
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.ERROR) {
                return this.g;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(i.get(this) == 0);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u(@Nullable T t) {
            if (t != null) {
                while (true) {
                    SlotPair<T> slotPairB = b(t);
                    if (slotPairB == null) {
                        break;
                    }
                    try {
                        t = this.d.apply(slotPairB.a, slotPairB.b);
                        Objects.requireNonNull(t, "The reducer returned a null value");
                    } catch (Throwable th) {
                        a(Operators.onOperatorError(this, th, this.actual.currentContext()));
                        return;
                    }
                }
            }
            if (i.decrementAndGet(this) == 0) {
                SlotPair<T> slotPair = this.e;
                h.lazySet(this, null);
                if (slotPair != null) {
                    complete(slotPair.a);
                } else {
                    this.actual.onComplete();
                }
            }
        }
    }

    public static final class SlotPair<T> {
        public static final AtomicIntegerFieldUpdater<SlotPair> e = AtomicIntegerFieldUpdater.newUpdater(SlotPair.class, "c");
        public static final AtomicIntegerFieldUpdater<SlotPair> f = AtomicIntegerFieldUpdater.newUpdater(SlotPair.class, "d");
        public T a;
        public T b;
        public volatile int c;
        public volatile int d;

        public boolean a() {
            return f.incrementAndGet(this) == 2;
        }

        public int b() {
            int i;
            do {
                i = this.c;
                if (i >= 2) {
                    return -1;
                }
            } while (!e.compareAndSet(this, i, i + 1));
            return i;
        }
    }

    public ParallelMergeReduce(ParallelFlux<? extends T> parallelFlux, BiFunction<T, T, T> biFunction) {
        this.b = parallelFlux;
        this.c = biFunction;
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.b;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        MergeReduceMain mergeReduceMain = new MergeReduceMain(coreSubscriber, this.b.parallelism(), this.c);
        coreSubscriber.onSubscribe(mergeReduceMain);
        this.b.subscribe(mergeReduceMain.c);
    }
}
