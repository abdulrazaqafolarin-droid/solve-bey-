package reactor.core.scheduler;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import reactor.core.Disposable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.FluxSink;
import reactor.core.publisher.Mono;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class SchedulerState<T> {

    @Nullable
    public final T a;
    public final T b;
    public final Mono<Void> c;

    public interface DisposeAwaiter<T> {
        boolean b(T t, long j, TimeUnit timeUnit) throws InterruptedException;
    }

    public static class DisposeAwaiterRunnable<T> implements Runnable {
        public static final ScheduledExecutorService f;
        public final DisposeAwaiter<T> a;
        public final T b;
        public final int c;
        public final FluxSink<Void> d;
        public volatile boolean e;

        static {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(0);
            scheduledThreadPoolExecutor.setKeepAliveTime(10L, TimeUnit.SECONDS);
            scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
            scheduledThreadPoolExecutor.setMaximumPoolSize(Schedulers.DEFAULT_POOL_SIZE);
            f = scheduledThreadPoolExecutor;
        }

        public DisposeAwaiterRunnable(DisposeAwaiter<T> disposeAwaiter, T t, FluxSink<Void> fluxSink, int i) {
            this.a = disposeAwaiter;
            this.b = t;
            this.d = fluxSink;
            this.c = i;
            fluxSink.onCancel(new Disposable() { // from class: reactor.core.scheduler.x
                @Override // reactor.core.Disposable
                public final void dispose() {
                    this.a.b();
                }
            });
        }

        public static <R> void a(DisposeAwaiter<R> disposeAwaiter, R r, FluxSink<Void> fluxSink, int i) {
            f.submit(new DisposeAwaiterRunnable(disposeAwaiter, r, fluxSink, i));
        }

        public void b() {
            this.e = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.e) {
                return;
            }
            try {
                if (this.a.b(this.b, this.c, TimeUnit.MILLISECONDS)) {
                    this.d.complete();
                } else if (this.e) {
                } else {
                    f.submit(this);
                }
            } catch (InterruptedException unused) {
            }
        }
    }

    public SchedulerState(@Nullable T t, T t2, Mono<Void> mono) {
        this.a = t;
        this.b = t2;
        this.c = mono;
    }

    public static <T> SchedulerState<T> b(T t) {
        return new SchedulerState<>(t, t, Mono.empty());
    }

    public static <T> SchedulerState<T> d(@Nullable final T t, T t2, final DisposeAwaiter<T> disposeAwaiter) {
        return new SchedulerState<>(t, t2, t == null ? Mono.empty() : Flux.create(new Consumer() { // from class: reactor.core.scheduler.w
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SchedulerState.DisposeAwaiterRunnable.a(disposeAwaiter, t, (FluxSink) obj, 100);
            }
        }).replay().refCount().next());
    }
}
