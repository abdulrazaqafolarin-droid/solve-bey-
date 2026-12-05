package reactor.core.publisher;

import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxDistinctFuseable<T, K, C> extends InternalFluxOperator<T, T> implements Fuseable {
    public final Function<? super T, ? extends K> h;
    public final Supplier<C> i;
    public final BiPredicate<C, K> j;
    public final Consumer<C> k;

    public FluxDistinctFuseable(Flux<? extends T> flux, Function<? super T, ? extends K> function, Supplier<C> supplier, BiPredicate<C, K> biPredicate, Consumer<C> consumer) {
        super(flux);
        Objects.requireNonNull(function, "keyExtractor");
        this.h = function;
        Objects.requireNonNull(supplier, "collectionSupplier");
        this.i = supplier;
        Objects.requireNonNull(biPredicate, "distinctPredicate");
        this.j = biPredicate;
        Objects.requireNonNull(consumer, "cleanupCallback");
        this.k = consumer;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        C c = this.i.get();
        Objects.requireNonNull(c, "The collectionSupplier returned a null collection");
        return new FluxDistinct.DistinctFuseableSubscriber(coreSubscriber, c, this.h, this.j, this.k);
    }
}
