package reactor.core.publisher;

import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
abstract class InternalMonoOperator<I, O> extends MonoOperator<I, O> implements Scannable, OptimizableOperator<O, I> {

    @Nullable
    public final OptimizableOperator<?, I> b;

    /* JADX WARN: Multi-variable type inference failed */
    public InternalMonoOperator(Mono<? extends I> mono) {
        super(mono);
        if (mono instanceof OptimizableOperator) {
            this.b = (OptimizableOperator) mono;
        } else {
            this.b = null;
        }
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final OptimizableOperator<?, ? extends I> b() {
        return this.b;
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final CorePublisher<? extends I> source() {
        return this.source;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public final void subscribe(CoreSubscriber<? super O> coreSubscriber) {
        OptimizableOperator optimizableOperator = this;
        while (true) {
            try {
                coreSubscriber = optimizableOperator.u(coreSubscriber);
                if (coreSubscriber == null) {
                    return;
                }
                OptimizableOperator optimizableOperatorB = optimizableOperator.b();
                if (optimizableOperatorB == null) {
                    optimizableOperator.source().subscribe((CoreSubscriber) coreSubscriber);
                    return;
                }
                optimizableOperator = optimizableOperatorB;
            } catch (Throwable th) {
                Operators.reportThrowInSubscribe(coreSubscriber, th);
                return;
            }
        }
    }
}
