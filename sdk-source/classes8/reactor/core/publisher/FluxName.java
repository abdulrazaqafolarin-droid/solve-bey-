package reactor.core.publisher;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.function.Tuple2;
import reactor.util.function.Tuples;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxName<T> extends InternalFluxOperator<T, T> {
    public final String h;
    public final Set<Tuple2<String, String>> i;

    public FluxName(Flux<? extends T> flux, @Nullable String str, @Nullable Set<Tuple2<String, String>> set) {
        super(flux);
        this.h = str;
        this.i = set;
    }

    public static <T> Flux<T> O1(Flux<T> flux, String str) {
        Objects.requireNonNull(str, "name");
        if (flux instanceof FluxName) {
            FluxName fluxName = (FluxName) flux;
            return new FluxName(fluxName.source, str, fluxName.i);
        }
        if (!(flux instanceof FluxNameFuseable)) {
            return flux instanceof Fuseable ? new FluxNameFuseable(flux, str, null) : new FluxName(flux, str, null);
        }
        FluxNameFuseable fluxNameFuseable = (FluxNameFuseable) flux;
        return new FluxNameFuseable(fluxNameFuseable.source, str, fluxNameFuseable.i);
    }

    public static <T> Flux<T> P1(Flux<T> flux, String str, String str2) {
        Objects.requireNonNull(str, "tagName");
        Objects.requireNonNull(str2, "tagValue");
        Set setSingleton = Collections.singleton(Tuples.of(str, str2));
        if (flux instanceof FluxName) {
            FluxName fluxName = (FluxName) flux;
            if (fluxName.i != null) {
                HashSet hashSet = new HashSet(setSingleton);
                hashSet.addAll(fluxName.i);
                setSingleton = hashSet;
            }
            return new FluxName(fluxName.source, fluxName.h, setSingleton);
        }
        if (!(flux instanceof FluxNameFuseable)) {
            return flux instanceof Fuseable ? new FluxNameFuseable(flux, null, setSingleton) : new FluxName(flux, null, setSingleton);
        }
        FluxNameFuseable fluxNameFuseable = (FluxNameFuseable) flux;
        if (fluxNameFuseable.i != null) {
            HashSet hashSet2 = new HashSet(setSingleton);
            hashSet2.addAll(fluxNameFuseable.i);
            setSingleton = hashSet2;
        }
        return new FluxNameFuseable(fluxNameFuseable.source, fluxNameFuseable.h, setSingleton);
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
