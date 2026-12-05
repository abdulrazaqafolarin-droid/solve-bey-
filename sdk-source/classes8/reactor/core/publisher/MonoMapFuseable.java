package reactor.core.publisher;

import java.util.Objects;
import java.util.function.Function;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoMapFuseable<T, R> extends InternalMonoOperator<T, R> implements Fuseable {
    public final Function<? super T, ? extends R> c;

    public MonoMapFuseable(Mono<? extends T> mono, Function<? super T, ? extends R> function) {
        super(mono);
        Objects.requireNonNull(function, "mapper");
        this.c = function;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new FluxMapFuseable.MapFuseableConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this.c) : new FluxMapFuseable.MapFuseableSubscriber(coreSubscriber, this.c);
    }
}
