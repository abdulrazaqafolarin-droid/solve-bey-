package reactor.core.publisher;

import java.util.Comparator;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ParallelMergeOrdered<T> extends Flux<T> implements Scannable {
    public final ParallelFlux<? extends T> g;
    public final int h;
    public final Comparator<? super T> i;

    public ParallelMergeOrdered(ParallelFlux<? extends T> parallelFlux, int i, Comparator<? super T> comparator) {
        if (i > 0) {
            this.g = parallelFlux;
            this.h = i;
            this.i = comparator;
        } else {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
        }
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.h;
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.g;
        }
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(this.h);
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        FluxMergeComparing.MergeOrderedMainProducer mergeOrderedMainProducer = new FluxMergeComparing.MergeOrderedMainProducer(coreSubscriber, this.i, this.h, this.g.parallelism(), true, true);
        coreSubscriber.onSubscribe(mergeOrderedMainProducer);
        this.g.subscribe(mergeOrderedMainProducer.b);
    }
}
