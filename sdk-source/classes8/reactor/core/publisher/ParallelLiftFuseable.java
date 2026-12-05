package reactor.core.publisher;

import java.util.Objects;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ParallelLiftFuseable<I, O> extends ParallelFlux<O> implements Scannable, Fuseable {
    public final Operators.LiftFunction<I, O> a;
    public final ParallelFlux<I> b;

    public ParallelLiftFuseable(ParallelFlux<I> parallelFlux, Operators.LiftFunction<I, O> liftFunction) {
        Objects.requireNonNull(parallelFlux, "source");
        this.b = parallelFlux;
        this.a = liftFunction;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public int getPrefetch() {
        return this.b.getPrefetch();
    }

    @Override // reactor.core.publisher.ParallelFlux
    public int parallelism() {
        return this.b.parallelism();
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.b;
        }
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(getPrefetch());
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.from(this.b).scanUnsafe(attr);
        }
        if (attr == Scannable.Attr.LIFTER) {
            return this.a.b;
        }
        return null;
    }

    @Override // reactor.core.Scannable
    public String stepName() {
        ParallelFlux<I> parallelFlux = this.b;
        return parallelFlux instanceof Scannable ? Scannable.from(parallelFlux).stepName() : super.stepName();
    }

    @Override // reactor.core.publisher.ParallelFlux
    public void subscribe(CoreSubscriber<? super O>[] coreSubscriberArr) {
        int iParallelism = parallelism();
        CoreSubscriber<? super I>[] coreSubscriberArr2 = new CoreSubscriber[iParallelism];
        for (int i = 0; i < iParallelism; i++) {
            CoreSubscriber<? super O> coreSubscriber = coreSubscriberArr[i];
            CoreSubscriber<? super I> coreSubscriberApply = this.a.c.apply(this.b, coreSubscriber);
            Objects.requireNonNull(coreSubscriberApply, "Lifted subscriber MUST NOT be null");
            CoreSubscriber<? super I> suppressFuseableSubscriber = coreSubscriberApply;
            if ((coreSubscriber instanceof Fuseable.QueueSubscription) && !(suppressFuseableSubscriber instanceof Fuseable.QueueSubscription)) {
                suppressFuseableSubscriber = new FluxHide.SuppressFuseableSubscriber(suppressFuseableSubscriber);
            }
            coreSubscriberArr2[i] = suppressFuseableSubscriber;
        }
        this.b.subscribe(coreSubscriberArr2);
    }
}
