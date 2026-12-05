package reactor.core.publisher;

import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.DistributionSummary;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tag;
import io.micrometer.core.instrument.Tags;
import io.micrometer.core.instrument.Timer;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.Logger;
import reactor.util.Loggers;
import reactor.util.Metrics;
import reactor.util.function.Tuple2;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxMetrics<T> extends InternalFluxOperator<T, T> {
    public static final Tags k = Tags.of("type", "Flux");
    public static final Tags l = Tags.of("type", "Mono");
    public static final Tag m = Tag.of("status", "error");
    public static final Tags n = Tags.of(new String[]{"status", "completed", "exception", ""});
    public static final Tags o = Tags.of(new String[]{"status", "completedEmpty", "exception", ""});
    public static final Tags p = Tags.of(new String[]{"status", "cancelled", "exception", ""});
    public static final Logger q = Loggers.getLogger((Class<?>) FluxMetrics.class);
    public static final BiFunction<Tags, Tuple2<String, String>, Tags> r = new BiFunction() { // from class: reactor.core.publisher.u1
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return FluxMetrics.Q1((Tags) obj, (Tuple2) obj2);
        }
    };
    public static final BinaryOperator<Tags> s = new BinaryOperator() { // from class: reactor.core.publisher.v1
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((Tags) obj).and((Tags) obj2);
        }
    };
    public final String h;
    public final Tags i;
    public final MeterRegistry j;

    public static class MetricsSubscriber<T> implements InnerOperator<T, T> {
        public final CoreSubscriber<? super T> a;
        public final Clock b;
        public final String c;
        public final Tags d;
        public final MeterRegistry e;
        public final DistributionSummary f;
        public final Timer g;
        public Timer.Sample h;
        public long i = -1;
        public boolean j;
        public Subscription k;

        public MetricsSubscriber(CoreSubscriber<? super T> coreSubscriber, MeterRegistry meterRegistry, Clock clock, String str, Tags tags) {
            this.a = coreSubscriber;
            this.b = clock;
            this.c = str;
            this.d = tags;
            this.e = meterRegistry;
            this.g = Timer.builder(str + ".onNext.delay").tags(tags).description("Measures delays between onNext signals (or between onSubscribe and first onNext)").register(meterRegistry);
            if ("reactor".equals(str)) {
                this.f = null;
                return;
            }
            this.f = DistributionSummary.builder(str + ".requested").tags(tags).description("Counts the amount requested to a named Flux by all subscribers, until at least one requests an unbounded amount").register(meterRegistry);
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            FluxMetrics.R1(this.c, this.d, this.e, this.h);
            this.k.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.j) {
                return;
            }
            this.j = true;
            if (this.g.count() == 0) {
                FluxMetrics.U1(this.c, this.d, this.e, this.h);
            } else {
                FluxMetrics.T1(this.c, this.d, this.e, this.h);
            }
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.j) {
                FluxMetrics.S1(this.c, this.d, this.e);
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.j = true;
                FluxMetrics.V1(this.c, this.d, this.e, this.h, th);
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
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

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.k, subscription)) {
                FluxMetrics.W1(this.c, this.d, this.e);
                this.h = Timer.start(this.b);
                this.i = this.b.monotonicTime();
                this.k = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (Operators.validate(j)) {
                DistributionSummary distributionSummary = this.f;
                if (distributionSummary != null) {
                    distributionSummary.record(j);
                }
                this.k.request(j);
            }
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxMetrics(Flux<? extends T> flux) {
        super(flux);
        this.h = X1(flux);
        this.i = Y1(flux, k);
        this.j = Metrics.MicrometerConfiguration.getRegistry();
    }

    public static /* synthetic */ Tags Q1(Tags tags, Tuple2 tuple2) {
        return tags.and(new Tag[]{Tag.of((String) tuple2.getT1(), (String) tuple2.getT2())});
    }

    public static void R1(String str, Tags tags, MeterRegistry meterRegistry, Timer.Sample sample) {
        sample.stop(Timer.builder(str + ".flow.duration").tags(tags.and(p)).description("Times the duration elapsed between a subscription and the cancellation of the sequence").register(meterRegistry));
    }

    public static void S1(String str, Tags tags, MeterRegistry meterRegistry) {
        meterRegistry.counter(str + ".malformed.source", tags).increment();
    }

    public static void T1(String str, Tags tags, MeterRegistry meterRegistry, Timer.Sample sample) {
        sample.stop(Timer.builder(str + ".flow.duration").tags(tags.and(n)).description("Times the duration elapsed between a subscription and the onComplete termination of a sequence that did emit some elements").register(meterRegistry));
    }

    public static void U1(String str, Tags tags, MeterRegistry meterRegistry, Timer.Sample sample) {
        sample.stop(Timer.builder(str + ".flow.duration").tags(tags.and(o)).description("Times the duration elapsed between a subscription and the onComplete termination of a sequence that didn't emit any element").register(meterRegistry));
    }

    public static void V1(String str, Tags tags, MeterRegistry meterRegistry, Timer.Sample sample, Throwable th) {
        sample.stop(Timer.builder(str + ".flow.duration").tags(tags.and(new Tag[]{m})).tag("exception", th.getClass().getName()).description("Times the duration elapsed between a subscription and the onError termination of the sequence, with the exception name as a tag.").register(meterRegistry));
    }

    public static void W1(String str, Tags tags, MeterRegistry meterRegistry) {
        Counter.builder(str + ".subscribed").tags(tags).description("Counts how many Reactor sequences have been subscribed to").register(meterRegistry).increment();
    }

    public static String X1(Publisher<?> publisher) {
        Scannable scannableFrom = Scannable.from(publisher);
        if (scannableFrom.isScanAvailable()) {
            String strName = scannableFrom.name();
            return scannableFrom.stepName().equals(strName) ? "reactor" : strName;
        }
        q.warn("Attempting to activate metrics but the upstream is not Scannable. You might want to use `name()` (and optionally `tags()`) right before `metrics()`");
        return "reactor";
    }

    public static Tags Y1(Publisher<?> publisher, Tags tags) {
        Scannable scannableFrom = Scannable.from(publisher);
        if (!scannableFrom.isScanAvailable()) {
            return tags;
        }
        final LinkedList linkedList = new LinkedList();
        scannableFrom.tags().forEach(new Consumer() { // from class: reactor.core.publisher.t1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                linkedList.push((Tuple2) obj);
            }
        });
        return (Tags) linkedList.stream().reduce(tags, r, s);
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new MetricsSubscriber(coreSubscriber, this.j, Clock.SYSTEM, this.h, this.i);
    }
}
