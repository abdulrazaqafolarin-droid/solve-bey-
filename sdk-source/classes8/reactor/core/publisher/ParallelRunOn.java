package reactor.core.publisher;

import java.util.Queue;
import java.util.function.Supplier;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ParallelRunOn<T> extends ParallelFlux<T> implements Scannable {
    public final ParallelFlux<? extends T> a;
    public final Scheduler b;
    public final int c;
    public final Supplier<Queue<T>> d;

    public ParallelRunOn(ParallelFlux<? extends T> parallelFlux, Scheduler scheduler, int i, Supplier<Queue<T>> supplier) {
        if (i <= 0) {
            throw new IllegalArgumentException("prefetch > 0 required but it was " + i);
        }
        this.a = parallelFlux;
        this.b = scheduler;
        this.c = i;
        this.d = supplier;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public int getPrefetch() {
        return this.c;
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
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public void subscribe(CoreSubscriber<? super T>[] coreSubscriberArr) {
        if (validate(coreSubscriberArr)) {
            int length = coreSubscriberArr.length;
            CoreSubscriber<? super Object>[] coreSubscriberArr2 = new CoreSubscriber[length];
            boolean z = coreSubscriberArr[0] instanceof Fuseable.ConditionalSubscriber;
            for (int i = 0; i < length; i++) {
                Scheduler.Worker workerCreateWorker = this.b.createWorker();
                if (z) {
                    Fuseable.ConditionalSubscriber conditionalSubscriber = (Fuseable.ConditionalSubscriber) coreSubscriberArr[i];
                    Scheduler scheduler = this.b;
                    int i2 = this.c;
                    coreSubscriberArr2[i] = new FluxPublishOn.PublishOnConditionalSubscriber(conditionalSubscriber, scheduler, workerCreateWorker, true, i2, i2, this.d);
                } else {
                    CoreSubscriber<? super T> coreSubscriber = coreSubscriberArr[i];
                    Scheduler scheduler2 = this.b;
                    int i3 = this.c;
                    coreSubscriberArr2[i] = new FluxPublishOn.PublishOnSubscriber(coreSubscriber, scheduler2, workerCreateWorker, true, i3, i3, this.d);
                }
            }
            this.a.subscribe(coreSubscriberArr2);
        }
    }
}
