package reactor.core.publisher;

import java.util.Objects;
import java.util.Queue;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxMerge<T> extends Flux<T> implements SourceProducer<T> {
    public final Publisher<? extends T>[] g;
    public final boolean h;
    public final int i;
    public final Supplier<? extends Queue<T>> j;
    public final int k;
    public final Supplier<? extends Queue<T>> l;

    public FluxMerge(Publisher<? extends T>[] publisherArr, boolean z, int i, Supplier<? extends Queue<T>> supplier, int i2, Supplier<? extends Queue<T>> supplier2) {
        if (i2 <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i2);
        }
        if (i <= 0) {
            throw new IllegalArgumentException("maxConcurrency > 0 required but it was " + i);
        }
        Objects.requireNonNull(publisherArr, "sources");
        this.g = publisherArr;
        this.h = z;
        this.i = i;
        this.k = i2;
        Objects.requireNonNull(supplier, "mainQueueSupplier");
        this.j = supplier;
        Objects.requireNonNull(supplier2, "innerQueueSupplier");
        this.l = supplier2;
    }

    public FluxMerge<T> O1(Publisher<? extends T> publisher, IntFunction<Supplier<? extends Queue<T>>> intFunction) {
        Supplier<? extends Queue<T>> supplierApply;
        Publisher<? extends T>[] publisherArr = this.g;
        int length = publisherArr.length;
        Publisher[] publisherArr2 = new Publisher[length + 1];
        System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
        publisherArr2[length] = publisher;
        int i = this.i;
        if (i != Integer.MAX_VALUE) {
            i++;
            supplierApply = intFunction.apply(i);
        } else {
            supplierApply = this.j;
        }
        return new FluxMerge<>(publisherArr2, this.h, i, supplierApply, this.k, this.l);
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.DELAY_ERROR) {
            return Boolean.valueOf(this.h);
        }
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(this.k);
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        FluxFlatMap.FlatMapMain flatMapMain = new FluxFlatMap.FlatMapMain(coreSubscriber, Flux.I0(), this.h, this.i, this.j, this.k, this.l);
        flatMapMain.onSubscribe(new FluxArray.ArraySubscription(flatMapMain, this.g));
    }
}
