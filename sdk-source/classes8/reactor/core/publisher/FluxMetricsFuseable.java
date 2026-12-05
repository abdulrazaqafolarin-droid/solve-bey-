package reactor.core.publisher;

import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tags;
import io.micrometer.core.instrument.Timer;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.Metrics;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxMetricsFuseable<T> extends InternalFluxOperator<T, T> implements Fuseable {
    public final String h;
    public final Tags i;
    public final MeterRegistry j;

    public static final class MetricsFuseableSubscriber<T> extends FluxMetrics.MetricsSubscriber<T> implements Fuseable, Fuseable.QueueSubscription<T> {
        public int l;

        @Nullable
        public Fuseable.QueueSubscription<T> m;

        public MetricsFuseableSubscriber(CoreSubscriber<? super T> coreSubscriber, MeterRegistry meterRegistry, Clock clock, String str, Tags tags) {
            super(coreSubscriber, meterRegistry, clock, str, tags);
        }

        @Override // java.util.Collection
        public void clear() {
            Fuseable.QueueSubscription<T> queueSubscription = this.m;
            if (queueSubscription != null) {
                queueSubscription.clear();
            }
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            Fuseable.QueueSubscription<T> queueSubscription = this.m;
            return queueSubscription == null || queueSubscription.isEmpty();
        }

        @Override // reactor.core.publisher.FluxMetrics.MetricsSubscriber, org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.l == 2) {
                this.a.onNext(null);
                return;
            }
            if (this.j) {
                FluxMetrics.S1(this.c, this.d, this.e);
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            long j = this.i;
            long jMonotonicTime = this.b.monotonicTime();
            this.i = jMonotonicTime;
            this.g.record(jMonotonicTime - j, TimeUnit.NANOSECONDS);
            this.a.onNext(t);
        }

        @Override // reactor.core.publisher.FluxMetrics.MetricsSubscriber, reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.k, subscription)) {
                FluxMetrics.W1(this.c, this.d, this.e);
                this.h = Timer.start(this.b);
                this.i = this.b.monotonicTime();
                this.m = Operators.as(subscription);
                this.k = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            Fuseable.QueueSubscription<T> queueSubscription = this.m;
            if (queueSubscription == null) {
                return null;
            }
            try {
                T tPoll = queueSubscription.poll();
                if (tPoll == null && this.l == 1) {
                    if (this.g.count() == 0) {
                        FluxMetrics.U1(this.c, this.d, this.e, this.h);
                    } else {
                        FluxMetrics.T1(this.c, this.d, this.e, this.h);
                    }
                }
                if (tPoll != null) {
                    long j = this.i;
                    long jMonotonicTime = this.b.monotonicTime();
                    this.i = jMonotonicTime;
                    this.g.record(jMonotonicTime - j, TimeUnit.NANOSECONDS);
                }
                return tPoll;
            } catch (Throwable th) {
                FluxMetrics.V1(this.c, this.d, this.e, this.h, th);
                throw th;
            }
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            Fuseable.QueueSubscription<T> queueSubscription = this.m;
            if (queueSubscription == null) {
                return 0;
            }
            int iRequestFusion = queueSubscription.requestFusion(i);
            this.l = iRequestFusion;
            return iRequestFusion;
        }

        @Override // java.util.Collection
        public int size() {
            Fuseable.QueueSubscription<T> queueSubscription = this.m;
            if (queueSubscription == null) {
                return 0;
            }
            return queueSubscription.size();
        }
    }

    public FluxMetricsFuseable(Flux<? extends T> flux) {
        super(flux);
        this.h = FluxMetrics.X1(flux);
        this.i = FluxMetrics.Y1(flux, FluxMetrics.k);
        this.j = Metrics.MicrometerConfiguration.getRegistry();
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new MetricsFuseableSubscriber(coreSubscriber, this.j, Clock.SYSTEM, this.h, this.i);
    }
}
