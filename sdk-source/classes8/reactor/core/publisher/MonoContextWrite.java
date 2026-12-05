package reactor.core.publisher;

import java.util.Objects;
import java.util.function.Function;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoContextWrite<T> extends InternalMonoOperator<T, T> implements Fuseable {
    public final Function<Context, Context> c;

    public MonoContextWrite(Mono<? extends T> mono, Function<Context, Context> function) {
        super(mono);
        Objects.requireNonNull(function, "doOnContext");
        this.c = function;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new FluxContextWrite.ContextWriteSubscriber(coreSubscriber, this.c.apply(coreSubscriber.currentContext()));
    }
}
