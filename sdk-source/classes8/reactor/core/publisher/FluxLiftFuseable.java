package reactor.core.publisher;

import java.util.Objects;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxLiftFuseable<I, O> extends InternalFluxOperator<I, O> implements Fuseable {
    public final Operators.LiftFunction<I, O> h;

    public FluxLiftFuseable(Publisher<I> publisher, Operators.LiftFunction<I, O> liftFunction) {
        super(Flux.from(publisher));
        this.h = liftFunction;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.from(this.source).scanUnsafe(attr);
        }
        return attr == Scannable.Attr.LIFTER ? this.h.b : super.scanUnsafe(attr);
    }

    @Override // reactor.core.Scannable
    public String stepName() {
        Flux<? extends I> flux = this.source;
        return flux instanceof Scannable ? Scannable.from(flux).stepName() : super.stepName();
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super I> u(CoreSubscriber<? super O> coreSubscriber) {
        CoreSubscriber<? super I> coreSubscriberApply = this.h.c.apply(this.source, coreSubscriber);
        Objects.requireNonNull(coreSubscriberApply, "Lifted subscriber MUST NOT be null");
        return (!(coreSubscriber instanceof Fuseable.QueueSubscription) || (coreSubscriberApply instanceof Fuseable.QueueSubscription)) ? coreSubscriberApply : new FluxHide.SuppressFuseableSubscriber(coreSubscriberApply);
    }
}
