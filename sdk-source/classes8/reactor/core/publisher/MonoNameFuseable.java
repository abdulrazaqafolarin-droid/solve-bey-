package reactor.core.publisher;

import java.util.Set;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.function.Tuple2;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoNameFuseable<T> extends InternalMonoOperator<T, T> implements Fuseable {
    public final String c;
    public final Set<Tuple2<String, String>> d;

    public MonoNameFuseable(Mono<? extends T> mono, @Nullable String str, @Nullable Set<Tuple2<String, String>> set) {
        super(mono);
        this.c = str;
        this.d = set;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        Set<Tuple2<String, String>> set;
        if (attr == Scannable.Attr.NAME) {
            return this.c;
        }
        if (attr != Scannable.Attr.TAGS || (set = this.d) == null) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
        return set.stream();
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return coreSubscriber;
    }
}
