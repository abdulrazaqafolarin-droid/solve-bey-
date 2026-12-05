package reactor.core.publisher;

import java.util.Objects;
import java.util.function.Consumer;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ConnectableLiftFuseable<I, O> extends InternalConnectableFluxOperator<I, O> implements Scannable, Fuseable {
    public final Operators.LiftFunction<I, O> j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectableLiftFuseable(ConnectableFlux<I> connectableFlux, Operators.LiftFunction<I, O> liftFunction) {
        super(connectableFlux);
        Objects.requireNonNull(connectableFlux, "source");
        this.j = liftFunction;
    }

    @Override // reactor.core.publisher.ConnectableFlux
    public void connect(Consumer<? super Disposable> consumer) {
        this.h.connect(consumer);
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.h.getPrefetch();
    }

    @Override // reactor.core.publisher.InternalConnectableFluxOperator, reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(this.h.getPrefetch());
        }
        if (attr == Scannable.Attr.PARENT) {
            return this.h;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.from(this.h).scanUnsafe(attr);
        }
        if (attr == Scannable.Attr.LIFTER) {
            return this.j.b;
        }
        return null;
    }

    @Override // reactor.core.Scannable
    public String stepName() {
        ConnectableFlux<I> connectableFlux = this.h;
        return connectableFlux instanceof Scannable ? Scannable.from(connectableFlux).stepName() : super.stepName();
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final CoreSubscriber<? super I> u(CoreSubscriber<? super O> coreSubscriber) {
        CoreSubscriber<? super I> coreSubscriberApply = this.j.c.apply(this.h, coreSubscriber);
        Objects.requireNonNull(coreSubscriberApply, "Lifted subscriber MUST NOT be null");
        return (!(coreSubscriber instanceof Fuseable.QueueSubscription) || (coreSubscriberApply instanceof Fuseable.QueueSubscription)) ? coreSubscriberApply : new FluxHide.SuppressFuseableSubscriber(coreSubscriberApply);
    }
}
