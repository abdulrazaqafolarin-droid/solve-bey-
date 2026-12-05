package reactor.core.publisher;

import java.util.function.Predicate;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoOnErrorReturn<T> extends InternalMonoOperator<T, T> {

    @Nullable
    public final Predicate<? super Throwable> c;

    @Nullable
    public final T d;

    public MonoOnErrorReturn(Mono<? extends T> mono, @Nullable Predicate<? super Throwable> predicate, @Nullable T t) {
        super(mono);
        this.c = predicate;
        this.d = t;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new FluxOnErrorReturn.ReturnSubscriber(coreSubscriber, this.c, this.d, false);
    }
}
