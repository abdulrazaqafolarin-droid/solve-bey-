package reactor.core.publisher;

import java.util.function.Function;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoExpand<T> extends FluxFromMonoOperator<T, T> {
    public final boolean i;
    public final Function<? super T, ? extends Publisher<? extends T>> j;
    public final int k;

    public MonoExpand(Mono<T> mono, Function<? super T, ? extends Publisher<? extends T>> function, boolean z, int i) {
        super(mono);
        this.j = function;
        this.i = z;
        this.k = i;
    }

    @Override // reactor.core.publisher.FluxFromMonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        if (!this.i) {
            FluxExpand.ExpandDepthSubscription expandDepthSubscription = new FluxExpand.ExpandDepthSubscription(coreSubscriber, this.j, this.k);
            expandDepthSubscription.j = this.g;
            coreSubscriber.onSubscribe(expandDepthSubscription);
            return null;
        }
        FluxExpand.ExpandBreathSubscriber expandBreathSubscriber = new FluxExpand.ExpandBreathSubscriber(coreSubscriber, this.j, this.k);
        expandBreathSubscriber.o.offer(this.g);
        coreSubscriber.onSubscribe(expandBreathSubscriber);
        expandBreathSubscriber.L();
        return null;
    }
}
