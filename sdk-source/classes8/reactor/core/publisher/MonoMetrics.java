package reactor.core.publisher;

import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tags;
import io.micrometer.core.instrument.Timer;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.Metrics;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoMetrics<T> extends InternalMonoOperator<T, T> {
    public final String c;
    public final Tags d;
    public final MeterRegistry e;

    public static class MetricsSubscriber<T> implements InnerOperator<T, T> {
        public final CoreSubscriber<? super T> a;
        public final Clock b;
        public final String c;
        public final Tags d;
        public final MeterRegistry e;
        public Timer.Sample f;
        public boolean g;
        public Subscription h;

        public MetricsSubscriber(CoreSubscriber<? super T> coreSubscriber, MeterRegistry meterRegistry, Clock clock, String str, Tags tags) {
            this.a = coreSubscriber;
            this.b = clock;
            this.c = str;
            this.d = tags;
            this.e = meterRegistry;
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            FluxMetrics.R1(this.c, this.d, this.e, this.f);
            this.h.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.g) {
                return;
            }
            this.g = true;
            FluxMetrics.U1(this.c, this.d, this.e, this.f);
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.g) {
                FluxMetrics.S1(this.c, this.d, this.e);
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.g = true;
                FluxMetrics.V1(this.c, this.d, this.e, this.f, th);
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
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

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.h, subscription)) {
                FluxMetrics.W1(this.c, this.d, this.e);
                this.f = Timer.start(this.b);
                this.h = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (Operators.validate(j)) {
                this.h.request(j);
            }
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public MonoMetrics(Mono<? extends T> mono) {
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
        return new MetricsSubscriber(coreSubscriber, this.e, Clock.SYSTEM, this.c, this.d);
    }
}
