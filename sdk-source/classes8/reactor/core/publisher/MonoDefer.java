package reactor.core.publisher;

import java.util.Objects;
import java.util.function.Supplier;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoDefer<T> extends Mono<T> implements SourceProducer<T> {
    public final Supplier<? extends Mono<? extends T>> b;

    public MonoDefer(Supplier<? extends Mono<? extends T>> supplier) {
        Objects.requireNonNull(supplier, "supplier");
        this.b = supplier;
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
        try {
            Mono<? extends T> mono = this.b.get();
            Objects.requireNonNull(mono, "The Mono returned by the supplier is null");
            mono.subscribe((CoreSubscriber<? super Object>) coreSubscriber);
        } catch (Throwable th) {
            Operators.error(coreSubscriber, Operators.onOperatorError(th, coreSubscriber.currentContext()));
        }
    }
}
