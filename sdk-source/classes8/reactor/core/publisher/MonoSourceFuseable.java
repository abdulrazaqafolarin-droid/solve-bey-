package reactor.core.publisher;

import java.util.Objects;
import org.reactivestreams.Publisher;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoSourceFuseable<I> extends Mono<I> implements Fuseable, Scannable, OptimizableOperator<I, I> {
    public final Publisher<? extends I> b;

    @Nullable
    public final OptimizableOperator<?, I> c;

    public MonoSourceFuseable(Publisher<? extends I> publisher) {
        Objects.requireNonNull(publisher);
        this.b = publisher;
        if (publisher instanceof OptimizableOperator) {
            this.c = (OptimizableOperator) publisher;
        } else {
            this.c = null;
        }
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final OptimizableOperator<?, ? extends I> b() {
        return this.c;
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.b;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.from(this.b).scanUnsafe(attr);
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super I> coreSubscriber) {
        this.b.subscribe(coreSubscriber);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final CorePublisher<? extends I> source() {
        return this;
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final CoreSubscriber<? super I> u(CoreSubscriber<? super I> coreSubscriber) {
        return coreSubscriber;
    }
}
