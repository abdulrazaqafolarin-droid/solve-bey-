package reactor.core.publisher;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.stream.Stream;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ParallelMergeSort<T> extends Flux<T> implements Scannable {
    public final ParallelFlux<List<T>> g;
    public final Comparator<? super T> h;

    public static final class MergeSortMain<T> implements InnerProducer<T> {
        public static final AtomicIntegerFieldUpdater<MergeSortMain> k = AtomicIntegerFieldUpdater.newUpdater(MergeSortMain.class, "f");
        public static final AtomicLongFieldUpdater<MergeSortMain> l = AtomicLongFieldUpdater.newUpdater(MergeSortMain.class, "g");
        public static final AtomicIntegerFieldUpdater<MergeSortMain> m = AtomicIntegerFieldUpdater.newUpdater(MergeSortMain.class, "i");
        public static final AtomicReferenceFieldUpdater<MergeSortMain, Throwable> n = AtomicReferenceFieldUpdater.newUpdater(MergeSortMain.class, Throwable.class, "j");
        public final MergeSortInner<T>[] a;
        public final List<T>[] b;
        public final int[] c;
        public final Comparator<? super T> d;
        public final CoreSubscriber<? super T> e;
        public volatile int f;
        public volatile long g;
        public volatile boolean h;
        public volatile int i;
        public volatile Throwable j;

        public MergeSortMain(CoreSubscriber<? super T> coreSubscriber, int i, Comparator<? super T> comparator) {
            this.d = comparator;
            this.e = coreSubscriber;
            MergeSortInner<T>[] mergeSortInnerArr = new MergeSortInner[i];
            for (int i2 = 0; i2 < i; i2++) {
                mergeSortInnerArr[i2] = new MergeSortInner<>(this, i2);
            }
            this.a = mergeSortInnerArr;
            this.b = new List[i];
            this.c = new int[i];
            m.lazySet(this, i);
        }

        public void H(List<T> list, int i) {
            this.b[i] = list;
            if (m.decrementAndGet(this) == 0) {
                u();
            }
        }

        public void a(Throwable th) {
            if (androidx.concurrent.futures.a.a(n, this, (Object) null, th)) {
                b();
                u();
            } else if (this.j != th) {
                Operators.onErrorDropped(th, this.e.currentContext());
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super T> actual() {
            return this.e;
        }

        public void b() {
            for (MergeSortInner<T> mergeSortInner : this.a) {
                mergeSortInner.b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.h) {
                return;
            }
            this.h = true;
            b();
            if (k.getAndIncrement(this) == 0) {
                Arrays.fill(this.b, (Object) null);
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) this.a);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(l, this, j);
                if (this.i == 0) {
                    u();
                }
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.ERROR) {
                return this.j;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.g);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.h);
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.a.length - this.i);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u() {
            int i;
            if (k.getAndIncrement(this) != 0) {
                return;
            }
            CoreSubscriber<? super T> coreSubscriber = this.e;
            List<T>[] listArr = this.b;
            int[] iArr = this.c;
            int length = iArr.length;
            int i2 = 1;
            while (true) {
                long j = this.g;
                long j2 = 0;
                while (true) {
                    i = 0;
                    if (j2 != j) {
                        if (this.h) {
                            Arrays.fill(listArr, (Object) null);
                            return;
                        }
                        Throwable th = this.j;
                        if (th != null) {
                            b();
                            Arrays.fill(listArr, (Object) null);
                            coreSubscriber.onError(th);
                            return;
                        }
                        int i3 = -1;
                        T t = null;
                        while (i < length) {
                            List<T> list = listArr[i];
                            int i4 = iArr[i];
                            if (list.size() != i4) {
                                if (t == null) {
                                    t = list.get(i4);
                                } else {
                                    T t2 = list.get(i4);
                                    if (this.d.compare(t, t2) > 0) {
                                        t = t2;
                                    }
                                }
                                i3 = i;
                            }
                            i++;
                        }
                        if (t == null) {
                            Arrays.fill(listArr, (Object) null);
                            coreSubscriber.onComplete();
                            return;
                        } else {
                            coreSubscriber.onNext(t);
                            iArr[i3] = iArr[i3] + 1;
                            j2++;
                        }
                    }
                }
                if (j2 == j) {
                    if (this.h) {
                        Arrays.fill(listArr, (Object) null);
                        return;
                    }
                    Throwable th2 = this.j;
                    if (th2 != null) {
                        b();
                        Arrays.fill(listArr, (Object) null);
                        coreSubscriber.onError(th2);
                        return;
                    } else {
                        while (true) {
                            if (i >= length) {
                                Arrays.fill(listArr, (Object) null);
                                coreSubscriber.onComplete();
                                return;
                            } else if (iArr[i] != listArr[i].size()) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    l.addAndGet(this, -j2);
                }
                int iAddAndGet = this.f;
                if (iAddAndGet == i2 && (iAddAndGet = k.addAndGet(this, -i2)) == 0) {
                    return;
                } else {
                    i2 = iAddAndGet;
                }
            }
        }
    }

    public ParallelMergeSort(ParallelFlux<List<T>> parallelFlux, Comparator<? super T> comparator) {
        this.g = parallelFlux;
        this.h = comparator;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.g;
        }
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(getPrefetch());
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        MergeSortMain mergeSortMain = new MergeSortMain(coreSubscriber, this.g.parallelism(), this.h);
        coreSubscriber.onSubscribe(mergeSortMain);
        this.g.subscribe(mergeSortMain.a);
    }

    public static final class MergeSortInner<T> implements InnerConsumer<List<T>> {
        public static final AtomicReferenceFieldUpdater<MergeSortInner, Subscription> d = AtomicReferenceFieldUpdater.newUpdater(MergeSortInner.class, Subscription.class, "c");
        public final MergeSortMain<T> a;
        public final int b;
        public volatile Subscription c;

        public MergeSortInner(MergeSortMain<T> mergeSortMain, int i) {
            this.a = mergeSortMain;
            this.b = i;
        }

        public void b() {
            Operators.terminate(d, this);
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.e.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.a(th);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(d, this, subscription)) {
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
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        @Override // org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void onNext(List<T> list) {
            this.a.H(list, this.b);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
        }
    }
}
