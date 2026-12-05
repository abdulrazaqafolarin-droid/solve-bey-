package reactor.core.publisher;

import java.util.Objects;
import java.util.function.Function;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoMap<T, R> extends InternalMonoOperator<T, R> {
    public final Function<? super T, ? extends R> c;

    public MonoMap(Mono<? extends T> mono, Function<? super T, ? extends R> function) {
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
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new FluxMap.MapConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this.c) : new FluxMap.MapSubscriber(coreSubscriber, this.c);
    }
}
