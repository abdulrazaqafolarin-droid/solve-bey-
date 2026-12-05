package reactor.core.publisher;

import java.util.concurrent.Callable;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxCallableOnAssembly<T> extends InternalFluxOperator<T, T> implements Fuseable, Callable<T>, AssemblyOp {
    public final FluxOnAssembly.AssemblySnapshot h;

    public FluxCallableOnAssembly(Flux<? extends T> flux, FluxOnAssembly.AssemblySnapshot assemblySnapshot) {
        super(flux);
        this.h = assemblySnapshot;
    }

    @Override // java.util.concurrent.Callable
    public T call() throws Exception {
        return (T) ((Callable) this.source).call();
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.ACTUAL_METADATA) {
            return Boolean.valueOf(!this.h.a);
        }
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.Scannable
    public String stepName() {
        return this.h.e();
    }

    @Override // reactor.core.publisher.Flux
    public String toString() {
        return this.h.e();
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return FluxOnAssembly.P1(coreSubscriber, this.source, this, this.h);
    }
}
