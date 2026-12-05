package reactor.core.publisher;

import java.util.Objects;
import java.util.function.Predicate;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoFilterFuseable<T> extends InternalMonoOperator<T, T> implements Fuseable {
    public final Predicate<? super T> c;

    public MonoFilterFuseable(Mono<? extends T> mono, Predicate<? super T> predicate) {
        super(mono);
        Objects.requireNonNull(predicate, "predicate");
        this.c = predicate;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new FluxFilterFuseable.FilterFuseableConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this.c) : new FluxFilterFuseable.FilterFuseableSubscriber(coreSubscriber, this.c);
    }
}
