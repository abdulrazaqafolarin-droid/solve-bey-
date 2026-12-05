package reactor.util.retry;

import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import reactor.core.Exceptions;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Scheduler;
import reactor.util.annotation.Nullable;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public final class RetryBackoffSpec extends Retry {
    public static final BiFunction<RetryBackoffSpec, Retry.RetrySignal, Throwable> f = new BiFunction() { // from class: reactor.util.retry.k
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return RetryBackoffSpec.v((RetryBackoffSpec) obj, (Retry.RetrySignal) obj2);
        }
    };
    public final Consumer<Retry.RetrySignal> a;
    public final Consumer<Retry.RetrySignal> b;
    public final Supplier<Scheduler> backoffSchedulerSupplier;
    public final BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> c;
    public final BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> d;
    public final BiFunction<RetryBackoffSpec, Retry.RetrySignal, Throwable> e;
    public final Predicate<Throwable> errorFilter;
    public final boolean isTransientErrors;
    public final double jitterFactor;
    public final long maxAttempts;
    public final Duration maxBackoff;
    public final Duration minBackoff;

    public RetryBackoffSpec(ContextView contextView, long j, Predicate<? super Throwable> predicate, boolean z, Duration duration, Duration duration2, double d, Supplier<Scheduler> supplier, Consumer<Retry.RetrySignal> consumer, Consumer<Retry.RetrySignal> consumer2, BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> biFunction, BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> biFunction2, BiFunction<RetryBackoffSpec, Retry.RetrySignal, Throwable> biFunction3) {
        super(contextView);
        this.maxAttempts = j;
        predicate.getClass();
        this.errorFilter = new l(predicate);
        this.isTransientErrors = z;
        this.minBackoff = duration;
        this.maxBackoff = duration2;
        this.jitterFactor = d;
        this.backoffSchedulerSupplier = supplier;
        this.a = consumer;
        this.b = consumer2;
        this.c = biFunction;
        this.d = biFunction2;
        this.e = biFunction3;
    }

    public static /* synthetic */ Throwable v(RetryBackoffSpec retryBackoffSpec, Retry.RetrySignal retrySignal) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Retries exhausted: ");
        if (retryBackoffSpec.isTransientErrors) {
            str = retrySignal.totalRetriesInARow() + "/" + retryBackoffSpec.maxAttempts + " in a row (" + retrySignal.totalRetries() + " total)";
        } else {
            str = retrySignal.totalRetries() + "/" + retryBackoffSpec.maxAttempts;
        }
        sb.append(str);
        return Exceptions.retryExhausted(sb.toString(), retrySignal.failure());
    }

    public RetryBackoffSpec doAfterRetry(Consumer<Retry.RetrySignal> consumer) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.a, this.b.andThen(consumer), this.c, this.d, this.e);
    }

    public RetryBackoffSpec doAfterRetryAsync(final Function<Retry.RetrySignal, Mono<Void>> function) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.a, this.b, this.c, new BiFunction() { // from class: reactor.util.retry.h
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return this.a.q(function, (Retry.RetrySignal) obj, (Mono) obj2);
            }
        }, this.e);
    }

    public RetryBackoffSpec doBeforeRetry(Consumer<Retry.RetrySignal> consumer) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.a.andThen(consumer), this.b, this.c, this.d, this.e);
    }

    public RetryBackoffSpec doBeforeRetryAsync(final Function<Retry.RetrySignal, Mono<Void>> function) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.a, this.b, new BiFunction() { // from class: reactor.util.retry.j
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return this.a.r(function, (Retry.RetrySignal) obj, (Mono) obj2);
            }
        }, this.d, this.e);
    }

    public RetryBackoffSpec filter(Predicate<? super Throwable> predicate) {
        ContextView contextView = this.retryContext;
        long j = this.maxAttempts;
        Objects.requireNonNull(predicate, "errorFilter");
        return new RetryBackoffSpec(contextView, j, predicate, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.a, this.b, this.c, this.d, this.e);
    }

    @Override // reactor.util.retry.Retry
    public /* bridge */ /* synthetic */ Publisher generateCompanion(Flux flux) {
        return generateCompanion((Flux<Retry.RetrySignal>) flux);
    }

    public RetryBackoffSpec jitter(double d) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, d, this.backoffSchedulerSupplier, this.a, this.b, this.c, this.d, this.e);
    }

    public RetryBackoffSpec maxAttempts(long j) {
        return new RetryBackoffSpec(this.retryContext, j, this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.a, this.b, this.c, this.d, this.e);
    }

    public RetryBackoffSpec maxBackoff(Duration duration) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, duration, this.jitterFactor, this.backoffSchedulerSupplier, this.a, this.b, this.c, this.d, this.e);
    }

    public RetryBackoffSpec minBackoff(Duration duration) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, duration, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.a, this.b, this.c, this.d, this.e);
    }

    public RetryBackoffSpec modifyErrorFilter(Function<Predicate<Throwable>, Predicate<? super Throwable>> function) {
        Objects.requireNonNull(function, "predicateAdjuster");
        Predicate<? super Throwable> predicateApply = function.apply(this.errorFilter);
        Objects.requireNonNull(predicateApply, "predicateAdjuster must return a new predicate");
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, predicateApply, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.a, this.b, this.c, this.d, this.e);
    }

    public RetryBackoffSpec onRetryExhaustedThrow(BiFunction<RetryBackoffSpec, Retry.RetrySignal, Throwable> biFunction) {
        ContextView contextView = this.retryContext;
        long j = this.maxAttempts;
        Predicate<Throwable> predicate = this.errorFilter;
        boolean z = this.isTransientErrors;
        Duration duration = this.minBackoff;
        Duration duration2 = this.maxBackoff;
        double d = this.jitterFactor;
        Supplier<Scheduler> supplier = this.backoffSchedulerSupplier;
        Consumer<Retry.RetrySignal> consumer = this.a;
        Consumer<Retry.RetrySignal> consumer2 = this.b;
        BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> biFunction2 = this.c;
        BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> biFunction3 = this.d;
        Objects.requireNonNull(biFunction, "retryExhaustedGenerator");
        return new RetryBackoffSpec(contextView, j, predicate, z, duration, duration2, d, supplier, consumer, consumer2, biFunction2, biFunction3, biFunction);
    }

    public final /* synthetic */ Mono q(Function function, Retry.RetrySignal retrySignal, Mono mono) {
        return this.d.apply(retrySignal, mono).then((Mono) function.apply(retrySignal));
    }

    public final /* synthetic */ Mono r(Function function, Retry.RetrySignal retrySignal, Mono mono) {
        return this.c.apply(retrySignal, mono).then((Mono) function.apply(retrySignal));
    }

    public final /* synthetic */ Publisher s(Flux flux, final ContextView contextView) {
        return flux.contextWrite(contextView).concatMap(new Function() { // from class: reactor.util.retry.n
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.t(contextView, (Retry.RetrySignal) obj);
            }
        }).onErrorStop();
    }

    public RetryBackoffSpec scheduler(@Nullable final Scheduler scheduler) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, scheduler == null ? new d() : new Supplier() { // from class: reactor.util.retry.i
            @Override // java.util.function.Supplier
            public final Object get() {
                return RetryBackoffSpec.u(scheduler);
            }
        }, this.a, this.b, this.c, this.d, this.e);
    }

    public final /* synthetic */ Publisher t(ContextView contextView, Retry.RetrySignal retrySignal) {
        Duration durationMultipliedBy;
        long jRound;
        long jNextLong;
        Retry.RetrySignal retrySignalCopy = retrySignal.copy();
        Throwable thFailure = retrySignalCopy.failure();
        long j = this.isTransientErrors ? retrySignalCopy.totalRetriesInARow() : retrySignalCopy.totalRetries();
        if (thFailure == null) {
            return Mono.error(new IllegalStateException("Retry.RetrySignal#failure() not expected to be null"));
        }
        if (!this.errorFilter.test(thFailure)) {
            return Mono.error(thFailure);
        }
        if (j >= this.maxAttempts) {
            return Mono.error(this.e.apply(this, retrySignalCopy));
        }
        try {
            durationMultipliedBy = this.minBackoff.multipliedBy((long) Math.pow(2.0d, j));
            if (durationMultipliedBy.compareTo(this.maxBackoff) > 0) {
                durationMultipliedBy = this.maxBackoff;
            }
        } catch (ArithmeticException unused) {
            durationMultipliedBy = this.maxBackoff;
        }
        if (durationMultipliedBy.isZero()) {
            return RetrySpec.s(retrySignalCopy, Mono.just(Long.valueOf(j)), this.a, this.b, this.c, this.d, contextView);
        }
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        try {
            jRound = durationMultipliedBy.multipliedBy((long) (this.jitterFactor * 100.0d)).dividedBy(100L).toMillis();
        } catch (ArithmeticException unused2) {
            jRound = Math.round(this.jitterFactor * 9.223372036854776E18d);
        }
        long jMax = Math.max(this.minBackoff.minus(durationMultipliedBy).toMillis(), -jRound);
        long jMin = Math.min(this.maxBackoff.minus(durationMultipliedBy).toMillis(), jRound);
        if (jMin == jMax) {
            jNextLong = 0;
            if (jMin != 0) {
                jNextLong = threadLocalRandomCurrent.nextLong(jMin);
            }
        } else {
            jNextLong = threadLocalRandomCurrent.nextLong(jMax, jMin);
        }
        return RetrySpec.s(retrySignalCopy, Mono.delay(durationMultipliedBy.plusMillis(jNextLong), this.backoffSchedulerSupplier.get()), this.a, this.b, this.c, this.d, contextView);
    }

    public RetryBackoffSpec transientErrors(boolean z) {
        return new RetryBackoffSpec(this.retryContext, this.maxAttempts, this.errorFilter, z, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.a, this.b, this.c, this.d, this.e);
    }

    public void validateArguments() {
        double d = this.jitterFactor;
        if (d < 0.0d || d > 1.0d) {
            throw new IllegalArgumentException("jitterFactor must be between 0 and 1 (default 0.5)");
        }
    }

    public RetryBackoffSpec withRetryContext(ContextView contextView) {
        return new RetryBackoffSpec(contextView, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.minBackoff, this.maxBackoff, this.jitterFactor, this.backoffSchedulerSupplier, this.a, this.b, this.c, this.d, this.e);
    }

    @Override // reactor.util.retry.Retry
    public Flux<Long> generateCompanion(final Flux<Retry.RetrySignal> flux) {
        validateArguments();
        return Flux.deferContextual(new Function() { // from class: reactor.util.retry.m
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.s(flux, (ContextView) obj);
            }
        });
    }

    public static /* synthetic */ Scheduler u(Scheduler scheduler) {
        return scheduler;
    }
}
