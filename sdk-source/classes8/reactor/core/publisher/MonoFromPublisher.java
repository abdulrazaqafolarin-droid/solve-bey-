package reactor.core.publisher;

import java.util.Objects;
import org.reactivestreams.Publisher;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoFromPublisher<T> extends Mono<T> implements Scannable, OptimizableOperator<T, T> {
    public final Publisher<? extends T> b;

    @Nullable
    public final OptimizableOperator<?, T> c;

    public MonoFromPublisher(Publisher<? extends T> publisher) {
        Objects.requireNonNull(publisher, "publisher");
        this.b = publisher;
        if (publisher instanceof OptimizableOperator) {
            this.c = (OptimizableOperator) publisher;
        } else {
            this.c = null;
        }
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final OptimizableOperator<?, ? extends T> b() {
        return this.c;
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.b;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        try {
            CoreSubscriber<? super T> coreSubscriberU = u(coreSubscriber);
            if (coreSubscriberU == null) {
                return;
            }
            this.b.subscribe(coreSubscriberU);
        } catch (Throwable th) {
            Operators.error(coreSubscriber, Operators.onOperatorError(th, coreSubscriber.currentContext()));
        }
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) throws Throwable {
        return new MonoNext.NextSubscriber(coreSubscriber);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final CorePublisher<? extends T> source() {
        return this;
    }
}
