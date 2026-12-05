package reactor.core.publisher;

import java.util.Set;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.function.Tuple2;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxNameFuseable<T> extends InternalFluxOperator<T, T> implements Fuseable {
    public final String h;
    public final Set<Tuple2<String, String>> i;

    public FluxNameFuseable(Flux<? extends T> flux, @Nullable String str, @Nullable Set<Tuple2<String, String>> set) {
        super(flux);
        this.h = str;
        this.i = set;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        Set<Tuple2<String, String>> set;
        if (attr == Scannable.Attr.NAME) {
            return this.h;
        }
        if (attr != Scannable.Attr.TAGS || (set = this.i) == null) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
        return set.stream();
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return coreSubscriber;
    }
}
