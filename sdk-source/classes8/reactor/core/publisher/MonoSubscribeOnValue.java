package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoSubscribeOnValue<T> extends Mono<T> implements Scannable {
    public final T b;
    public final Scheduler c;

    public MonoSubscribeOnValue(@Nullable T t, Scheduler scheduler) {
        this.b = t;
        Objects.requireNonNull(scheduler, "scheduler");
        this.c = scheduler;
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_ON) {
            return this.c;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        T t = this.b;
        if (t != null) {
            coreSubscriber.onSubscribe(new FluxSubscribeOnValue.ScheduledScalar(coreSubscriber, t, this.c));
            return;
        }
        FluxSubscribeOnValue.ScheduledEmpty scheduledEmpty = new FluxSubscribeOnValue.ScheduledEmpty(coreSubscriber);
        coreSubscriber.onSubscribe(scheduledEmpty);
        try {
            scheduledEmpty.d(this.c.schedule(scheduledEmpty));
        } catch (RejectedExecutionException e) {
            if (scheduledEmpty.b != OperatorDisposables.a) {
                coreSubscriber.onError(Operators.onRejectedExecution(e, coreSubscriber.currentContext()));
            }
        }
    }
}
