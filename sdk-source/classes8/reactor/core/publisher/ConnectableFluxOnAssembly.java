package reactor.core.publisher;

import java.util.function.Consumer;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ConnectableFluxOnAssembly<T> extends InternalConnectableFluxOperator<T, T> implements Fuseable, AssemblyOp, Scannable {
    public final FluxOnAssembly.AssemblySnapshot j;

    public ConnectableFluxOnAssembly(ConnectableFlux<T> connectableFlux, FluxOnAssembly.AssemblySnapshot assemblySnapshot) {
        super(connectableFlux);
        this.j = assemblySnapshot;
    }

    @Override // reactor.core.publisher.ConnectableFlux
    public void connect(Consumer<? super Disposable> consumer) {
        this.h.connect(consumer);
    }

    @Override // reactor.core.publisher.InternalConnectableFluxOperator, reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(getPrefetch());
        }
        if (attr == Scannable.Attr.PARENT) {
            return this.h;
        }
        if (attr == Scannable.Attr.ACTUAL_METADATA) {
            return Boolean.valueOf(!this.j.a);
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.Scannable
    public String stepName() {
        return this.j.e();
    }

    @Override // reactor.core.publisher.Flux
    public String toString() {
        return this.j.e();
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public final CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return FluxOnAssembly.P1(coreSubscriber, this.h, this, this.j);
    }
}
