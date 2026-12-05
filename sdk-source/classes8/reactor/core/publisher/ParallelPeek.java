package reactor.core.publisher;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ParallelPeek<T> extends ParallelFlux<T> implements SignalPeek<T> {
    public final ParallelFlux<T> a;
    public final Consumer<? super T> b;
    public final Consumer<? super T> c;
    public final Consumer<? super Throwable> d;
    public final Runnable e;
    public final Runnable f;
    public final Consumer<? super Subscription> g;
    public final LongConsumer h;
    public final Runnable i;

    public ParallelPeek(ParallelFlux<T> parallelFlux, @Nullable Consumer<? super T> consumer, @Nullable Consumer<? super T> consumer2, @Nullable Consumer<? super Throwable> consumer3, @Nullable Runnable runnable, @Nullable Runnable runnable2, @Nullable Consumer<? super Subscription> consumer4, @Nullable LongConsumer longConsumer, @Nullable Runnable runnable3) {
        this.a = parallelFlux;
        this.b = consumer;
        this.c = consumer2;
        this.d = consumer3;
        this.e = runnable;
        this.f = runnable2;
        this.g = consumer4;
        this.h = longConsumer;
        this.i = runnable3;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Runnable C() {
        return this.e;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Runnable F() {
        return this.i;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public int getPrefetch() {
        return this.a.getPrefetch();
    }

    @Override // reactor.core.publisher.SignalPeek
    public Runnable p() {
        return this.f;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Consumer<? super T> q() {
        return this.b;
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.a;
        }
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(getPrefetch());
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public void subscribe(CoreSubscriber<? super T>[] coreSubscriberArr) {
        if (validate(coreSubscriberArr)) {
            int length = coreSubscriberArr.length;
            CoreSubscriber<? super T>[] coreSubscriberArr2 = new CoreSubscriber[length];
            boolean z = coreSubscriberArr[0] instanceof Fuseable.ConditionalSubscriber;
            for (int i = 0; i < length; i++) {
                if (z) {
                    coreSubscriberArr2[i] = new FluxPeekFuseable.PeekConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriberArr[i], this);
                } else {
                    coreSubscriberArr2[i] = new FluxPeek.PeekSubscriber(coreSubscriberArr[i], this);
                }
            }
            this.a.subscribe(coreSubscriberArr2);
        }
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Consumer<? super Subscription> w() {
        return this.g;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Consumer<? super Throwable> x() {
        return this.d;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public LongConsumer y() {
        return this.h;
    }
}
