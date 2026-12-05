package reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ParallelGroup<T> extends Flux<GroupedFlux<Integer, T>> implements Scannable, Fuseable {
    public final ParallelFlux<? extends T> g;

    public static final class ParallelInnerGroup<T> extends GroupedFlux<Integer, T> implements InnerOperator<T, T> {
        public static final AtomicIntegerFieldUpdater<ParallelInnerGroup> l = AtomicIntegerFieldUpdater.newUpdater(ParallelInnerGroup.class, "h");
        public static final AtomicReferenceFieldUpdater<ParallelInnerGroup, Subscription> m = AtomicReferenceFieldUpdater.newUpdater(ParallelInnerGroup.class, Subscription.class, "i");
        public static final AtomicLongFieldUpdater<ParallelInnerGroup> n = AtomicLongFieldUpdater.newUpdater(ParallelInnerGroup.class, "j");
        public final int g;
        public volatile int h;
        public volatile Subscription i;
        public volatile long j;
        public CoreSubscriber<? super T> k;

        public ParallelInnerGroup(int i) {
            this.g = i;
        }

        @Override // reactor.core.publisher.GroupedFlux
        /* JADX INFO: renamed from: O1, reason: merged with bridge method [inline-methods] */
        public Integer key() {
            return Integer.valueOf(this.g);
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.k;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Operators.terminate(m, this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.k.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.k.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.k.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(m, this, subscription)) {
                long andSet = n.getAndSet(this, 0L);
                if (andSet != 0) {
                    subscription.request(andSet);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Subscription subscription = this.i;
                if (subscription != null) {
                    subscription.request(j);
                    return;
                }
                AtomicLongFieldUpdater<ParallelInnerGroup> atomicLongFieldUpdater = n;
                Operators.addCap(atomicLongFieldUpdater, this, j);
                Subscription subscription2 = this.i;
                if (subscription2 == null || atomicLongFieldUpdater.getAndSet(this, 0L) == 0) {
                    return;
                }
                subscription2.request(j);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.i;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.j);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.i == Operators.cancelledSubscription());
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
        public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
            if (!l.compareAndSet(this, 0, 1)) {
                Operators.error(coreSubscriber, new IllegalStateException("This ParallelGroup can be subscribed to at most once."));
            } else {
                this.k = coreSubscriber;
                coreSubscriber.onSubscribe(this);
            }
        }
    }

    public ParallelGroup(ParallelFlux<? extends T> parallelFlux) {
        this.g = parallelFlux;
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
    public void subscribe(CoreSubscriber<? super GroupedFlux<Integer, T>> coreSubscriber) {
        int iParallelism = this.g.parallelism();
        ParallelInnerGroup[] parallelInnerGroupArr = new ParallelInnerGroup[iParallelism];
        for (int i = 0; i < iParallelism; i++) {
            parallelInnerGroupArr[i] = new ParallelInnerGroup(i);
        }
        FluxArray.O1(coreSubscriber, parallelInnerGroupArr);
        this.g.subscribe(parallelInnerGroupArr);
    }
}
