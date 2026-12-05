package reactor.core.publisher;

import java.util.Objects;
import java.util.Queue;
import java.util.function.Function;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ParallelConcatMap<T, R> extends ParallelFlux<R> implements Scannable {
    public final ParallelFlux<T> a;
    public final Function<? super T, ? extends Publisher<? extends R>> b;
    public final Supplier<? extends Queue<T>> c;
    public final int d;
    public final FluxConcatMap.ErrorMode e;

    public ParallelConcatMap(ParallelFlux<T> parallelFlux, Function<? super T, ? extends Publisher<? extends R>> function, Supplier<? extends Queue<T>> supplier, int i, FluxConcatMap.ErrorMode errorMode) {
        this.a = parallelFlux;
        Objects.requireNonNull(function, "mapper");
        this.b = function;
        Objects.requireNonNull(supplier, "queueSupplier");
        this.c = supplier;
        this.d = i;
        Objects.requireNonNull(errorMode, "errorMode");
        this.e = errorMode;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public int getPrefetch() {
        return this.d;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.a;
        }
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(getPrefetch());
        }
        if (attr == Scannable.Attr.DELAY_ERROR) {
            return Boolean.valueOf(this.e != FluxConcatMap.ErrorMode.IMMEDIATE);
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public void subscribe(CoreSubscriber<? super R>[] coreSubscriberArr) {
        if (validate(coreSubscriberArr)) {
            int length = coreSubscriberArr.length;
            CoreSubscriber<? super T>[] coreSubscriberArr2 = new CoreSubscriber[length];
            for (int i = 0; i < length; i++) {
                coreSubscriberArr2[i] = FluxConcatMap.O1(coreSubscriberArr[i], this.b, this.c, this.d, this.e);
            }
            this.a.subscribe(coreSubscriberArr2);
        }
    }
}
