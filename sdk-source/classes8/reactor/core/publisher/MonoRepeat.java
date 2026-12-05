package reactor.core.publisher;

import reactor.core.CoreSubscriber;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoRepeat<T> extends FluxFromMonoOperator<T, T> {
    public final long i;

    public MonoRepeat(Mono<? extends T> mono, long j) {
        super(mono);
        if (j <= 0) {
            throw new IllegalArgumentException("times > 0 required");
        }
        this.i = j;
    }

    @Override // reactor.core.publisher.FluxFromMonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        FluxRepeat.RepeatSubscriber repeatSubscriber = new FluxRepeat.RepeatSubscriber(this.g, coreSubscriber, this.i + 1);
        coreSubscriber.onSubscribe(repeatSubscriber);
        if (repeatSubscriber.isCancelled()) {
            return null;
        }
        repeatSubscriber.onComplete();
        return null;
    }
}
