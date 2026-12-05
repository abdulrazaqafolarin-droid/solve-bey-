package reactor.core.publisher;

import java.util.Objects;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class GroupedLiftFuseable<K, I, O> extends GroupedFlux<K, O> implements Scannable, Fuseable {
    public final Operators.LiftFunction<I, O> g;
    public final GroupedFlux<K, I> h;

    public GroupedLiftFuseable(GroupedFlux<K, I> groupedFlux, Operators.LiftFunction<I, O> liftFunction) {
        Objects.requireNonNull(groupedFlux, "source");
        this.h = groupedFlux;
        this.g = liftFunction;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return this.h.getPrefetch();
    }

    @Override // reactor.core.publisher.GroupedFlux
    public K key() {
        return this.h.key();
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.h;
        }
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(getPrefetch());
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.from(this.h).scanUnsafe(attr);
        }
        if (attr == Scannable.Attr.LIFTER) {
            return this.g.b;
        }
        return null;
    }

    @Override // reactor.core.Scannable
    public String stepName() {
        GroupedFlux<K, I> groupedFlux = this.h;
        return groupedFlux instanceof Scannable ? Scannable.from(groupedFlux).stepName() : super.stepName();
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super O> coreSubscriber) {
        CoreSubscriber<? super I> coreSubscriberApply = this.g.c.apply(this.h, coreSubscriber);
        Objects.requireNonNull(coreSubscriberApply, "Lifted subscriber MUST NOT be null");
        if ((coreSubscriber instanceof Fuseable.QueueSubscription) && !(coreSubscriberApply instanceof Fuseable.QueueSubscription)) {
            coreSubscriberApply = new FluxHide.SuppressFuseableSubscriber(coreSubscriberApply);
        }
        this.h.subscribe((CoreSubscriber) coreSubscriberApply);
    }
}
