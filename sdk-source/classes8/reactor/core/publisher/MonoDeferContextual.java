package reactor.core.publisher;

import java.util.Objects;
import java.util.function.Function;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.context.Context;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoDeferContextual<T> extends Mono<T> implements SourceProducer<T> {
    public final Function<ContextView, ? extends Mono<? extends T>> b;

    public MonoDeferContextual(Function<ContextView, ? extends Mono<? extends T>> function) {
        Objects.requireNonNull(function, "contextualMonoFactory");
        this.b = function;
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        Context contextCurrentContext = coreSubscriber.currentContext();
        try {
            Mono<? extends T> monoApply = this.b.apply(contextCurrentContext);
            Objects.requireNonNull(monoApply, "The Mono returned by the contextualMonoFactory is null");
            monoApply.subscribe((CoreSubscriber<? super Object>) coreSubscriber);
        } catch (Throwable th) {
            Operators.error(coreSubscriber, Operators.onOperatorError(th, contextCurrentContext));
        }
    }
}
