package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.function.Consumer;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxAutoConnectFuseable<T> extends Flux<T> implements Scannable, Fuseable {
    public static final AtomicIntegerFieldUpdater<FluxAutoConnectFuseable> j = AtomicIntegerFieldUpdater.newUpdater(FluxAutoConnectFuseable.class, "i");
    public final ConnectableFlux<? extends T> g;
    public final Consumer<? super Disposable> h;
    public volatile int i;

    public FluxAutoConnectFuseable(ConnectableFlux<? extends T> connectableFlux, int i, Consumer<? super Disposable> consumer) {
        if (i <= 0) {
            throw new IllegalArgumentException("n > required but it was " + i);
        }
        Objects.requireNonNull(connectableFlux, "source");
        this.g = connectableFlux;
        Objects.requireNonNull(consumer, "cancelSupport");
        this.h = consumer;
        j.lazySet(this, i);
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.g.getPrefetch();
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(getPrefetch());
        }
        if (attr == Scannable.Attr.PARENT) {
            return this.g;
        }
        if (attr == Scannable.Attr.CAPACITY) {
            return Integer.valueOf(this.i);
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        this.g.subscribe((CoreSubscriber<? super Object>) coreSubscriber);
        if (this.i <= 0 || j.decrementAndGet(this) != 0) {
            return;
        }
        this.g.connect(this.h);
    }
}
