package reactor.core.publisher;

import java.util.Objects;
import java.util.function.Function;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.context.Context;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxDeferContextual<T> extends Flux<T> implements SourceProducer<T> {
    public final Function<ContextView, ? extends Publisher<? extends T>> g;

    public FluxDeferContextual(Function<ContextView, ? extends Publisher<? extends T>> function) {
        Objects.requireNonNull(function, "contextualPublisherFactory");
        this.g = function;
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        Context contextCurrentContext = coreSubscriber.currentContext();
        try {
            Publisher<? extends T> publisherApply = this.g.apply(contextCurrentContext.readOnly());
            Objects.requireNonNull(publisherApply, "The Publisher returned by the contextualPublisherFactory is null");
            Flux.from(publisherApply).subscribe((CoreSubscriber) coreSubscriber);
        } catch (Throwable th) {
            Operators.error(coreSubscriber, Operators.onOperatorError(th, contextCurrentContext));
        }
    }
}
