package reactor.core.publisher;

import java.util.Queue;
import java.util.function.Function;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ParallelFlatMap<T, R> extends ParallelFlux<R> implements Scannable {
    public final ParallelFlux<T> a;
    public final Function<? super T, ? extends Publisher<? extends R>> b;
    public final boolean c;
    public final int d;
    public final Supplier<? extends Queue<R>> e;
    public final int f;
    public final Supplier<? extends Queue<R>> g;

    public ParallelFlatMap(ParallelFlux<T> parallelFlux, Function<? super T, ? extends Publisher<? extends R>> function, boolean z, int i, Supplier<? extends Queue<R>> supplier, int i2, Supplier<? extends Queue<R>> supplier2) {
        this.a = parallelFlux;
        this.b = function;
        this.c = z;
        this.d = i;
        this.e = supplier;
        this.f = i2;
        this.g = supplier2;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public int getPrefetch() {
        return this.f;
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
            return Boolean.valueOf(this.c);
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
                coreSubscriberArr2[i] = new FluxFlatMap.FlatMapMain(coreSubscriberArr[i], this.b, this.c, this.d, this.e, this.f, this.g);
            }
            this.a.subscribe(coreSubscriberArr2);
        }
    }
}
