package reactor.core.publisher;

import java.util.Objects;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoTakeUntilOther<T, U> extends InternalMonoOperator<T, T> {
    public final Publisher<U> c;

    public MonoTakeUntilOther(Mono<? extends T> mono, Publisher<U> publisher) {
        super(mono);
        Objects.requireNonNull(publisher, "other");
        this.c = publisher;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        FluxTakeUntilOther.TakeUntilMainSubscriber takeUntilMainSubscriber = new FluxTakeUntilOther.TakeUntilMainSubscriber(coreSubscriber);
        this.c.subscribe(new FluxTakeUntilOther.TakeUntilOtherSubscriber(takeUntilMainSubscriber));
        return takeUntilMainSubscriber;
    }
}
