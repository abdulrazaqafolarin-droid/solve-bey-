package reactor.core.publisher;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.function.Tuple2;
import reactor.util.function.Tuples;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ParallelFluxName<T> extends ParallelFlux<T> implements Scannable {
    public final ParallelFlux<T> a;
    public final String b;
    public final Set<Tuple2<String, String>> c;

    public ParallelFluxName(ParallelFlux<T> parallelFlux, @Nullable String str, @Nullable Set<Tuple2<String, String>> set) {
        this.a = parallelFlux;
        this.b = str;
        this.c = set;
    }

    public static <T> ParallelFlux<T> h0(ParallelFlux<T> parallelFlux, String str) {
        Objects.requireNonNull(str, "name");
        if (!(parallelFlux instanceof ParallelFluxName)) {
            return new ParallelFluxName(parallelFlux, str, null);
        }
        ParallelFluxName parallelFluxName = (ParallelFluxName) parallelFlux;
        return new ParallelFluxName(parallelFluxName.a, str, parallelFluxName.c);
    }

    public static <T> ParallelFlux<T> i0(ParallelFlux<T> parallelFlux, String str, String str2) {
        Objects.requireNonNull(str, "tagName");
        Objects.requireNonNull(str2, "tagValue");
        Set setSingleton = Collections.singleton(Tuples.of(str, str2));
        if (!(parallelFlux instanceof ParallelFluxName)) {
            return new ParallelFluxName(parallelFlux, null, setSingleton);
        }
        ParallelFluxName parallelFluxName = (ParallelFluxName) parallelFlux;
        if (parallelFluxName.c != null) {
            HashSet hashSet = new HashSet(setSingleton);
            hashSet.addAll(parallelFluxName.c);
            setSingleton = hashSet;
        }
        return new ParallelFluxName(parallelFluxName.a, parallelFluxName.b, setSingleton);
    }

    @Override // reactor.core.publisher.ParallelFlux
    public int getPrefetch() {
        return this.a.getPrefetch();
    }

    @Override // reactor.core.publisher.ParallelFlux
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        Set<Tuple2<String, String>> set;
        if (attr == Scannable.Attr.NAME) {
            return this.b;
        }
        if (attr == Scannable.Attr.TAGS && (set = this.c) != null) {
            return set.stream();
        }
        if (attr == Scannable.Attr.PARENT) {
            return this.a;
        }
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(getPrefetch());
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public void subscribe(CoreSubscriber<? super T>[] coreSubscriberArr) {
        this.a.subscribe(coreSubscriberArr);
    }
}
