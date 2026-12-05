package reactor.core.publisher;

import java.util.Objects;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.retry.Retry;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoRetryWhen<T> extends InternalMonoOperator<T, T> {
    public final Retry c;

    public MonoRetryWhen(Mono<? extends T> mono, Retry retry) {
        super(mono);
        Objects.requireNonNull(retry, "whenSourceFactory");
        this.c = retry;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        FluxRetryWhen.O1(coreSubscriber, this.c, this.source);
        return null;
    }
}
