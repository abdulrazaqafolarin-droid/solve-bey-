package reactor.core.publisher;

import java.time.Duration;
import java.time.Instant;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.reflect.json.internal.AbstractJsonLexerKt;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxTimed<T> extends InternalFluxOperator<T, Timed<T>> {
    public final Scheduler h;

    public static final class ImmutableTimed<T> implements Timed<T> {
        public final long a;
        public final long b;
        public final long c;
        public final T d;

        public ImmutableTimed(long j, long j2, long j3, T t) {
            this.a = j;
            this.b = j2;
            this.c = j3;
            this.d = t;
        }

        @Override // reactor.core.publisher.Timed
        public Duration elapsed() {
            return Duration.ofNanos(this.b);
        }

        @Override // reactor.core.publisher.Timed
        public Duration elapsedSinceSubscription() {
            return Duration.ofNanos(this.a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || ImmutableTimed.class != obj.getClass()) {
                return false;
            }
            ImmutableTimed immutableTimed = (ImmutableTimed) obj;
            return this.a == immutableTimed.a && this.b == immutableTimed.b && this.c == immutableTimed.c && this.d.equals(immutableTimed.d);
        }

        @Override // reactor.core.publisher.Timed, java.util.function.Supplier
        public T get() {
            return this.d;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), this.d);
        }

        @Override // reactor.core.publisher.Timed
        public Instant timestamp() {
            return Instant.ofEpochMilli(this.c);
        }

        public String toString() {
            return "Timed(" + this.d + "){eventElapsedNanos=" + this.b + ", eventElapsedSinceSubscriptionNanos=" + this.a + ",  eventTimestampEpochMillis=" + this.c + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public static final class TimedSubscriber<T> implements InnerOperator<T, Timed<T>> {
        public final CoreSubscriber<? super Timed<T>> a;
        public final Scheduler b;
        public long c;
        public long d;
        public boolean e;
        public Subscription f;

        public TimedSubscriber(CoreSubscriber<? super Timed<T>> coreSubscriber, Scheduler scheduler) {
            this.a = coreSubscriber;
            this.b = scheduler;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super Timed<T>> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e) {
                Operators.onErrorDropped(th, currentContext());
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, currentContext());
                return;
            }
            long jNow = this.b.now(TimeUnit.NANOSECONDS);
            ImmutableTimed immutableTimed = new ImmutableTimed(jNow - this.c, jNow - this.d, this.b.now(TimeUnit.MILLISECONDS), t);
            this.d = jNow;
            this.a.onNext(immutableTimed);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.f, subscription)) {
                this.f = subscription;
                long jNow = this.b.now(TimeUnit.NANOSECONDS);
                this.c = jNow;
                this.d = jNow;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                this.f.request(j);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.e);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxTimed(Flux<? extends T> flux, Scheduler scheduler) {
        super(flux);
        this.h = scheduler;
    }

    @Override // reactor.core.publisher.Flux
    public int getPrefetch() {
        return 0;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super Timed<T>> coreSubscriber) {
        return new TimedSubscriber(coreSubscriber, this.h);
    }
}
