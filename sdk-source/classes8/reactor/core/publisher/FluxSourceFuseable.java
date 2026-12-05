package reactor.core.publisher;

import java.util.Objects;
import org.reactivestreams.Publisher;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxSourceFuseable<I> extends Flux<I> implements Fuseable, SourceProducer<I>, OptimizableOperator<I, I> {
    public final Publisher<? extends I> g;

    @Nullable
    public final OptimizableOperator<?, I> h;

    public FluxSourceFuseable(Publisher<? extends I> publisher) {
        Objects.requireNonNull(publisher);
        this.g = publisher;
        if (publisher instanceof OptimizableOperator) {
            this.h = (OptimizableOperator) publisher;
        } else {
            this.h = null;
        }
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final OptimizableOperator<?, ? extends I> b() {
        return this.h;
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(getPrefetch());
        }
        if (attr == Scannable.Attr.PARENT) {
            return this.g;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.from(this.g).scanUnsafe(attr);
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super I> coreSubscriber) {
        this.g.subscribe(coreSubscriber);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final CorePublisher<? extends I> source() {
        return this;
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super I> u(CoreSubscriber<? super I> coreSubscriber) {
        return coreSubscriber;
    }
}
