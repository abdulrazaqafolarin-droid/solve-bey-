package reactor.core.scheduler;

import io.micrometer.core.instrument.Meter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tags;
import io.micrometer.core.instrument.binder.jvm.ExecutorServiceMetrics;
import io.micrometer.core.instrument.search.Search;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import reactor.core.Disposable;
import reactor.core.Scannable;
import reactor.util.Metrics;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class SchedulerMetricDecorator implements BiFunction<Scheduler, ScheduledExecutorService, ScheduledExecutorService>, Disposable {
    public final WeakHashMap<Scheduler, String> a = new WeakHashMap<>();
    public final Map<String, AtomicInteger> b = new HashMap();
    public final WeakHashMap<Scheduler, AtomicInteger> c = new WeakHashMap<>();
    public final MeterRegistry d = Metrics.MicrometerConfiguration.getRegistry();

    /* JADX INFO: renamed from: reactor.core.scheduler.SchedulerMetricDecorator$1MetricsRemovingScheduledExecutorService, reason: invalid class name */
    public class C1MetricsRemovingScheduledExecutorService extends DelegatingScheduledExecutorService {
        public final /* synthetic */ ScheduledExecutorService b;
        public final /* synthetic */ String c;
        public final /* synthetic */ Tags d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1MetricsRemovingScheduledExecutorService(ScheduledExecutorService scheduledExecutorService, String str, Tags tags) {
            super(ExecutorServiceMetrics.monitor(SchedulerMetricDecorator.this.d, scheduledExecutorService, str, tags));
            this.b = scheduledExecutorService;
            this.c = str;
            this.d = tags;
        }

        public void d() {
            Collection collectionMeters = Search.in(SchedulerMetricDecorator.this.d).tag("name", this.c).meters();
            final MeterRegistry meterRegistry = SchedulerMetricDecorator.this.d;
            meterRegistry.getClass();
            collectionMeters.forEach(new Consumer() { // from class: reactor.core.scheduler.v
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    meterRegistry.remove((Meter) obj);
                }
            });
        }

        @Override // reactor.core.scheduler.DelegatingScheduledExecutorService, java.util.concurrent.ExecutorService
        public void shutdown() {
            d();
            super.shutdown();
        }

        @Override // reactor.core.scheduler.DelegatingScheduledExecutorService, java.util.concurrent.ExecutorService
        public List<Runnable> shutdownNow() {
            d();
            return super.shutdownNow();
        }
    }

    public static /* synthetic */ AtomicInteger i(Scheduler scheduler) {
        return new AtomicInteger(0);
    }

    public static /* synthetic */ AtomicInteger j(String str) {
        return new AtomicInteger(0);
    }

    @Override // reactor.core.Disposable
    public void dispose() {
        Collection collectionMeters = Search.in(this.d).tagKeys(new String[]{"reactor.scheduler.id"}).meters();
        final MeterRegistry meterRegistry = this.d;
        meterRegistry.getClass();
        collectionMeters.forEach(new Consumer() { // from class: reactor.core.scheduler.r
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                meterRegistry.remove((Meter) obj);
            }
        });
        this.a.clear();
        this.b.clear();
        this.c.clear();
    }

    @Override // java.util.function.BiFunction
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public synchronized ScheduledExecutorService apply(Scheduler scheduler, ScheduledExecutorService scheduledExecutorService) {
        String strComputeIfAbsent;
        final String str = (String) Scannable.from(scheduler).scanOrDefault(Scannable.Attr.NAME, scheduler.getClass().getName());
        strComputeIfAbsent = this.a.computeIfAbsent(scheduler, new Function() { // from class: reactor.core.scheduler.s
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.h(str, (Scheduler) obj);
            }
        });
        return new C1MetricsRemovingScheduledExecutorService(scheduledExecutorService, strComputeIfAbsent + "-" + this.c.computeIfAbsent(scheduler, new Function() { // from class: reactor.core.scheduler.t
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return SchedulerMetricDecorator.i((Scheduler) obj);
            }
        }).getAndIncrement(), Tags.of("reactor.scheduler.id", strComputeIfAbsent));
    }

    public final /* synthetic */ String h(String str, Scheduler scheduler) {
        int andIncrement = this.b.computeIfAbsent(str, new Function() { // from class: reactor.core.scheduler.u
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return SchedulerMetricDecorator.j((String) obj);
            }
        }).getAndIncrement();
        if (andIncrement == 0) {
            return str;
        }
        return str + "#" + andIncrement;
    }
}
