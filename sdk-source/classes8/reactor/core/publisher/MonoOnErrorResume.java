package reactor.core.publisher;

import java.util.Objects;
import java.util.function.Function;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoOnErrorResume<T> extends InternalMonoOperator<T, T> {
    public final Function<? super Throwable, ? extends Publisher<? extends T>> c;

    public MonoOnErrorResume(Mono<? extends T> mono, Function<? super Throwable, ? extends Mono<? extends T>> function) {
        super(mono);
        Objects.requireNonNull(function, "nextFactory");
        this.c = function;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new FluxOnErrorResume.ResumeSubscriber(coreSubscriber, this.c);
    }
}
