package reactor.core.publisher;

import java.util.Objects;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoLiftFuseable<I, O> extends InternalMonoOperator<I, O> implements Fuseable {
    public final Operators.LiftFunction<I, O> c;

    public MonoLiftFuseable(Publisher<I> publisher, Operators.LiftFunction<I, O> liftFunction) {
        super(Mono.from(publisher));
        this.c = liftFunction;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.from(this.source).scanUnsafe(attr);
        }
        return attr == Scannable.Attr.LIFTER ? this.c.b : super.scanUnsafe(attr);
    }

    @Override // reactor.core.Scannable
    public String stepName() {
        Mono<? extends I> mono = this.source;
        return mono instanceof Scannable ? Scannable.from(mono).stepName() : super.stepName();
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super I> u(CoreSubscriber<? super O> coreSubscriber) {
        CoreSubscriber<? super I> coreSubscriberApply = this.c.c.apply(this.source, coreSubscriber);
        Objects.requireNonNull(coreSubscriberApply, "Lifted subscriber MUST NOT be null");
        return (!(coreSubscriber instanceof Fuseable.QueueSubscription) || (coreSubscriberApply instanceof Fuseable.QueueSubscription)) ? coreSubscriberApply : new FluxHide.SuppressFuseableSubscriber(coreSubscriberApply);
    }
}
