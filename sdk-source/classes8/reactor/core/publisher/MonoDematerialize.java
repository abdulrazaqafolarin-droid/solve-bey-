package reactor.core.publisher;

import reactor.core.CoreSubscriber;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoDematerialize<T> extends InternalMonoOperator<Signal<T>, T> {
    public MonoDematerialize(Mono<Signal<T>> mono) {
        super(mono);
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super Signal<T>> u(CoreSubscriber<? super T> coreSubscriber) {
        return new FluxDematerialize.DematerializeSubscriber(coreSubscriber, true);
    }
}
