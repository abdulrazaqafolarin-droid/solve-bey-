package reactor.core.publisher;

import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
interface OptimizableOperator<IN, OUT> extends CorePublisher<IN> {
    @Nullable
    OptimizableOperator<?, ? extends OUT> b();

    CorePublisher<? extends OUT> source();

    @Nullable
    CoreSubscriber<? super OUT> u(CoreSubscriber<? super IN> coreSubscriber) throws Throwable;
}
