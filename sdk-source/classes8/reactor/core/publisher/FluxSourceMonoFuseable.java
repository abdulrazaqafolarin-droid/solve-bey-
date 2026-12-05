package reactor.core.publisher;

import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxSourceMonoFuseable<I> extends FluxFromMonoOperator<I, I> implements Fuseable {
    public FluxSourceMonoFuseable(Mono<? extends I> mono) {
        super(mono);
    }

    @Override // reactor.core.publisher.FluxFromMonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.from(this.g).scanUnsafe(attr) : super.scanUnsafe(attr);
    }

    @Override // reactor.core.Scannable
    public String stepName() {
        if (this.g instanceof Scannable) {
            return "FluxFromMono(" + Scannable.from(this.g).stepName() + ")";
        }
        return "FluxFromMono(" + this.g.toString() + ")";
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super I> u(CoreSubscriber<? super I> coreSubscriber) {
        return coreSubscriber;
    }
}
