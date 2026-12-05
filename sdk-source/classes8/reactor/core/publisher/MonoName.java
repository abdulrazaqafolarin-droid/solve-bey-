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
final class MonoName<T> extends InternalMonoOperator<T, T> {
    public final String c;
    public final Set<Tuple2<String, String>> d;

    public MonoName(Mono<? extends T> mono, @Nullable String str, @Nullable Set<Tuple2<String, String>> set) {
        super(mono);
        this.c = str;
        this.d = set;
    }

    public static <T> Mono<T> w1(Mono<T> mono, String str) {
        Objects.requireNonNull(str, "name");
        if (mono instanceof MonoName) {
            MonoName monoName = (MonoName) mono;
            return new MonoName(monoName.source, str, monoName.d);
        }
        if (!(mono instanceof MonoNameFuseable)) {
            return mono instanceof Fuseable ? new MonoNameFuseable(mono, str, null) : new MonoName(mono, str, null);
        }
        MonoNameFuseable monoNameFuseable = (MonoNameFuseable) mono;
        return new MonoNameFuseable(monoNameFuseable.source, str, monoNameFuseable.d);
    }

    public static <T> Mono<T> x1(Mono<T> mono, String str, String str2) {
        Objects.requireNonNull(str, "tagName");
        Objects.requireNonNull(str2, "tagValue");
        Set setSingleton = Collections.singleton(Tuples.of(str, str2));
        if (mono instanceof MonoName) {
            MonoName monoName = (MonoName) mono;
            if (monoName.d != null) {
                HashSet hashSet = new HashSet(setSingleton);
                hashSet.addAll(monoName.d);
                setSingleton = hashSet;
            }
            return new MonoName(monoName.source, monoName.c, setSingleton);
        }
        if (!(mono instanceof MonoNameFuseable)) {
            return mono instanceof Fuseable ? new MonoNameFuseable(mono, null, setSingleton) : new MonoName(mono, null, setSingleton);
        }
        MonoNameFuseable monoNameFuseable = (MonoNameFuseable) mono;
        if (monoNameFuseable.d != null) {
            HashSet hashSet2 = new HashSet(setSingleton);
            hashSet2.addAll(monoNameFuseable.d);
            setSingleton = hashSet2;
        }
        return new MonoNameFuseable(monoNameFuseable.source, monoNameFuseable.c, setSingleton);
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
