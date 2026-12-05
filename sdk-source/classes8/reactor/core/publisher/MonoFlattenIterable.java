package reactor.core.publisher;

import java.util.Objects;
import java.util.Queue;
import java.util.Spliterator;
import java.util.concurrent.Callable;
import java.util.function.Function;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoFlattenIterable<T, R> extends FluxFromMonoOperator<T, R> implements Fuseable {
    public final Function<? super T, ? extends Iterable<? extends R>> i;
    public final int j;
    public final Supplier<Queue<T>> k;

    public MonoFlattenIterable(Mono<? extends T> mono, Function<? super T, ? extends Iterable<? extends R>> function, int i, Supplier<Queue<T>> supplier) {
        super(mono);
        if (i <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
        }
        Objects.requireNonNull(function, "mapper");
        this.i = function;
        this.j = i;
        Objects.requireNonNull(supplier, "queueSupplier");
        this.k = supplier;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.j;
    }

    @Override // reactor.core.publisher.FluxFromMonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) throws Exception {
        Publisher publisher = this.g;
        if (!(publisher instanceof Callable)) {
            return new FluxFlattenIterable.FlattenIterableSubscriber(coreSubscriber, this.i, this.j, this.k);
        }
        Object objCall = ((Callable) publisher).call();
        if (objCall == null) {
            Operators.complete(coreSubscriber);
            return null;
        }
        Spliterator<? extends R> spliterator = this.i.apply(objCall).spliterator();
        FluxIterable.P1(coreSubscriber, spliterator, FluxIterable.O1(spliterator));
        return null;
    }
}
