package reactor.core.publisher;

import java.util.Objects;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoDefaultIfEmpty<T> extends InternalMonoOperator<T, T> {
    public final T c;

    public MonoDefaultIfEmpty(Mono<? extends T> mono, T t) {
        super(mono);
        Objects.requireNonNull(t, "defaultValue");
        this.c = t;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new FluxDefaultIfEmpty.DefaultIfEmptySubscriber(coreSubscriber, this.c);
    }
}
