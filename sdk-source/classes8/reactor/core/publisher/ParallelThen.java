package reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ParallelThen extends Mono<Void> implements Scannable, Fuseable {
    public final ParallelFlux<?> b;

    public static final class ThenInner implements InnerConsumer<Object> {
        public static final AtomicReferenceFieldUpdater<ThenInner, Subscription> c = AtomicReferenceFieldUpdater.newUpdater(ThenInner.class, Subscription.class, "b");
        public final ThenMain a;
        public volatile Subscription b;

        public ThenInner(ThenMain thenMain) {
            this.a = thenMain;
        }

        public void b() {
            Operators.terminate(c, this);
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.k();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.a(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            Operators.onDiscard(obj, this.a.currentContext());
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(c, this, subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.b == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.b;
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
    }

    public static final class ThenMain extends Operators.MonoSubscriber<Object, Void> {
        public static final AtomicIntegerFieldUpdater<ThenMain> f = AtomicIntegerFieldUpdater.newUpdater(ThenMain.class, "d");
        public static final AtomicReferenceFieldUpdater<ThenMain, Throwable> g = AtomicReferenceFieldUpdater.newUpdater(ThenMain.class, Throwable.class, "e");
        public final ThenInner[] c;
        public volatile int d;
        public volatile Throwable e;

        public ThenMain(CoreSubscriber<? super Void> coreSubscriber, int i) {
            super(coreSubscriber);
            ThenInner[] thenInnerArr = new ThenInner[i];
            for (int i2 = 0; i2 < i; i2++) {
                thenInnerArr[i2] = new ThenInner(this);
            }
            this.c = thenInnerArr;
            f.lazySet(this, i);
        }

        public void a(Throwable th) {
            if (androidx.concurrent.futures.a.a(g, this, (Object) null, th)) {
                cancel();
                this.actual.onError(th);
            } else if (this.e != th) {
                Operators.onErrorDropped(th, this.actual.currentContext());
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            for (ThenInner thenInner : this.c) {
                thenInner.b();
            }
            super.cancel();
        }

        public void k() {
            if (f.decrementAndGet(this) == 0) {
                this.actual.onComplete();
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.ERROR) {
                return this.e;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(f.get(this) == 0);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public ParallelThen(ParallelFlux<?> parallelFlux) {
        this.b = parallelFlux;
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
    public void subscribe(CoreSubscriber<? super Void> coreSubscriber) {
        ThenMain thenMain = new ThenMain(coreSubscriber, this.b.parallelism());
        coreSubscriber.onSubscribe(thenMain);
        this.b.subscribe(thenMain.c);
    }
}
