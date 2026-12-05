package reactor.core.publisher;

import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tags;
import io.micrometer.core.instrument.Timer;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.Metrics;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoMetricsFuseable<T> extends InternalMonoOperator<T, T> implements Fuseable {
    public final String c;
    public final Tags d;
    public final MeterRegistry e;

    public static final class MetricsFuseableSubscriber<T> extends MonoMetrics.MetricsSubscriber<T> implements Fuseable, Fuseable.QueueSubscription<T> {
        public int i;

        @Nullable
        public Fuseable.QueueSubscription<T> j;

        public MetricsFuseableSubscriber(CoreSubscriber<? super T> coreSubscriber, MeterRegistry meterRegistry, Clock clock, String str, Tags tags) {
            super(coreSubscriber, meterRegistry, clock, str, tags);
        }

        @Override // java.util.Collection
        public void clear() {
            Fuseable.QueueSubscription<T> queueSubscription = this.j;
            if (queueSubscription != null) {
                queueSubscription.clear();
            }
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            Fuseable.QueueSubscription<T> queueSubscription = this.j;
            return queueSubscription == null || queueSubscription.isEmpty();
        }

        @Override // reactor.core.publisher.MonoMetrics.MetricsSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.i == 2) {
                if (!this.g) {
                    FluxMetrics.U1(this.c, this.d, this.e, this.f);
                }
                this.a.onComplete();
            } else {
                if (this.g) {
                    return;
                }
                this.g = true;
                FluxMetrics.U1(this.c, this.d, this.e, this.f);
                this.a.onComplete();
            }
        }

        @Override // reactor.core.publisher.MonoMetrics.MetricsSubscriber, org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.i == 2) {
                this.a.onNext(null);
                return;
            }
            if (this.g) {
                FluxMetrics.S1(this.c, this.d, this.e);
                Operators.onNextDropped(t, this.a.currentContext());
            } else {
                this.g = true;
                FluxMetrics.T1(this.c, this.d, this.e, this.f);
                this.a.onNext(t);
                this.a.onComplete();
            }
        }

        @Override // reactor.core.publisher.MonoMetrics.MetricsSubscriber, reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.h, subscription)) {
                FluxMetrics.W1(this.c, this.d, this.e);
                this.f = Timer.start(this.b);
                this.j = Operators.as(subscription);
                this.h = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            Fuseable.QueueSubscription<T> queueSubscription = this.j;
            if (queueSubscription == null) {
                return null;
            }
            try {
                T tPoll = queueSubscription.poll();
                if (!this.g) {
                    if (tPoll == null && this.i == 1) {
                        FluxMetrics.U1(this.c, this.d, this.e, this.f);
                    } else if (tPoll != null) {
                        FluxMetrics.T1(this.c, this.d, this.e, this.f);
                    }
                }
                this.g = true;
                return tPoll;
            } catch (Throwable th) {
                FluxMetrics.V1(this.c, this.d, this.e, this.f, th);
                throw th;
            }
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            Fuseable.QueueSubscription<T> queueSubscription = this.j;
            if (queueSubscription == null) {
                return 0;
            }
            int iRequestFusion = queueSubscription.requestFusion(i);
            this.i = iRequestFusion;
            return iRequestFusion;
        }

        @Override // reactor.core.publisher.MonoMetrics.MetricsSubscriber, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            Fuseable.QueueSubscription<T> queueSubscription = this.j;
            if (queueSubscription == null) {
                return 0;
            }
            return queueSubscription.size();
        }
    }

    public MonoMetricsFuseable(Mono<? extends T> mono) {
        super(mono);
        this.c = FluxMetrics.X1(mono);
        this.d = FluxMetrics.Y1(mono, FluxMetrics.l);
        this.e = Metrics.MicrometerConfiguration.getRegistry();
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new MetricsFuseableSubscriber(coreSubscriber, this.e, Clock.SYSTEM, this.c, this.d);
    }
}
