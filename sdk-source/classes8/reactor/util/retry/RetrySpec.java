package reactor.util.retry;

import java.time.Duration;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import org.reactivestreams.Publisher;
import reactor.core.Exceptions;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public final class RetrySpec extends Retry {
    public static final Duration f = Duration.ofMillis(Long.MAX_VALUE);
    public static final Consumer<Retry.RetrySignal> g = new Consumer() { // from class: reactor.util.retry.p
        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            RetrySpec.y((Retry.RetrySignal) obj);
        }
    };
    public static final BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> h = new BiFunction() { // from class: reactor.util.retry.q
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return RetrySpec.z((Retry.RetrySignal) obj, (Mono) obj2);
        }
    };
    public static final BiFunction<RetrySpec, Retry.RetrySignal, Throwable> i = new BiFunction() { // from class: reactor.util.retry.r
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return RetrySpec.A((RetrySpec) obj, (Retry.RetrySignal) obj2);
        }
    };
    public final Consumer<Retry.RetrySignal> a;
    public final Consumer<Retry.RetrySignal> b;
    public final BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> c;
    public final BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> d;
    public final BiFunction<RetrySpec, Retry.RetrySignal, Throwable> e;
    public final Predicate<Throwable> errorFilter;
    public final boolean isTransientErrors;
    public final long maxAttempts;

    public RetrySpec(ContextView contextView, long j, Predicate<? super Throwable> predicate, boolean z, Consumer<Retry.RetrySignal> consumer, Consumer<Retry.RetrySignal> consumer2, BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> biFunction, BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> biFunction2, BiFunction<RetrySpec, Retry.RetrySignal, Throwable> biFunction3) {
        super(contextView);
        this.maxAttempts = j;
        predicate.getClass();
        this.errorFilter = new l(predicate);
        this.isTransientErrors = z;
        this.a = consumer;
        this.b = consumer2;
        this.c = biFunction;
        this.d = biFunction2;
        this.e = biFunction3;
    }

    public static /* synthetic */ Throwable A(RetrySpec retrySpec, Retry.RetrySignal retrySignal) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Retries exhausted: ");
        if (retrySpec.isTransientErrors) {
            str = retrySignal.totalRetriesInARow() + "/" + retrySpec.maxAttempts + " in a row (" + retrySignal.totalRetries() + " total)";
        } else {
            str = retrySignal.totalRetries() + "/" + retrySpec.maxAttempts;
        }
        sb.append(str);
        return Exceptions.retryExhausted(sb.toString(), retrySignal.failure());
    }

    public static <T> Mono<T> s(final Retry.RetrySignal retrySignal, Mono<T> mono, Consumer<Retry.RetrySignal> consumer, final Consumer<Retry.RetrySignal> consumer2, BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> biFunction, BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> biFunction2, ContextView contextView) {
        Consumer<Retry.RetrySignal> consumer3 = g;
        if (consumer != consumer3) {
            try {
                consumer.accept(retrySignal);
            } catch (Throwable th) {
                return Mono.error(th);
            }
        }
        final Mono<Void> monoFromRunnable = consumer2 != consumer3 ? Mono.fromRunnable(new Runnable() { // from class: reactor.util.retry.v
            @Override // java.lang.Runnable
            public final void run() {
                consumer2.accept(retrySignal);
            }
        }) : Mono.empty();
        BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> biFunction3 = h;
        Mono<Void> monoEmpty = biFunction == biFunction3 ? Mono.empty() : biFunction.apply(retrySignal, Mono.empty());
        if (biFunction2 != biFunction3) {
            monoFromRunnable = biFunction2.apply(retrySignal, monoFromRunnable);
        }
        Mono<V> monoThen = monoEmpty.then(mono);
        monoFromRunnable.getClass();
        return monoThen.flatMap(new Function() { // from class: reactor.util.retry.w
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return monoFromRunnable.thenReturn(obj);
            }
        }).contextWrite(contextView);
    }

    public RetrySpec doAfterRetry(Consumer<Retry.RetrySignal> consumer) {
        return new RetrySpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.a, this.b.andThen(consumer), this.c, this.d, this.e);
    }

    public RetrySpec doAfterRetryAsync(final Function<Retry.RetrySignal, Mono<Void>> function) {
        return new RetrySpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.a, this.b, this.c, new BiFunction() { // from class: reactor.util.retry.s
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return this.a.u(function, (Retry.RetrySignal) obj, (Mono) obj2);
            }
        }, this.e);
    }

    public RetrySpec doBeforeRetry(Consumer<Retry.RetrySignal> consumer) {
        return new RetrySpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.a.andThen(consumer), this.b, this.c, this.d, this.e);
    }

    public RetrySpec doBeforeRetryAsync(final Function<Retry.RetrySignal, Mono<Void>> function) {
        return new RetrySpec(this.retryContext, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.a, this.b, new BiFunction() { // from class: reactor.util.retry.o
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return this.a.v(function, (Retry.RetrySignal) obj, (Mono) obj2);
            }
        }, this.d, this.e);
    }

    public RetrySpec filter(Predicate<? super Throwable> predicate) {
        ContextView contextView = this.retryContext;
        long j = this.maxAttempts;
        Objects.requireNonNull(predicate, "errorFilter");
        return new RetrySpec(contextView, j, predicate, this.isTransientErrors, this.a, this.b, this.c, this.d, this.e);
    }

    @Override // reactor.util.retry.Retry
    public /* bridge */ /* synthetic */ Publisher generateCompanion(Flux flux) {
        return generateCompanion((Flux<Retry.RetrySignal>) flux);
    }

    public RetrySpec maxAttempts(long j) {
        return new RetrySpec(this.retryContext, j, this.errorFilter, this.isTransientErrors, this.a, this.b, this.c, this.d, this.e);
    }

    public RetrySpec modifyErrorFilter(Function<Predicate<Throwable>, Predicate<? super Throwable>> function) {
        Objects.requireNonNull(function, "predicateAdjuster");
        Predicate<? super Throwable> predicateApply = function.apply(this.errorFilter);
        Objects.requireNonNull(predicateApply, "predicateAdjuster must return a new predicate");
        return new RetrySpec(this.retryContext, this.maxAttempts, predicateApply, this.isTransientErrors, this.a, this.b, this.c, this.d, this.e);
    }

    public RetrySpec onRetryExhaustedThrow(BiFunction<RetrySpec, Retry.RetrySignal, Throwable> biFunction) {
        ContextView contextView = this.retryContext;
        long j = this.maxAttempts;
        Predicate<Throwable> predicate = this.errorFilter;
        boolean z = this.isTransientErrors;
        Consumer<Retry.RetrySignal> consumer = this.a;
        Consumer<Retry.RetrySignal> consumer2 = this.b;
        BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> biFunction2 = this.c;
        BiFunction<Retry.RetrySignal, Mono<Void>, Mono<Void>> biFunction3 = this.d;
        Objects.requireNonNull(biFunction, "retryExhaustedGenerator");
        return new RetrySpec(contextView, j, predicate, z, consumer, consumer2, biFunction2, biFunction3, biFunction);
    }

    public RetrySpec transientErrors(boolean z) {
        return new RetrySpec(this.retryContext, this.maxAttempts, this.errorFilter, z, this.a, this.b, this.c, this.d, this.e);
    }

    public final /* synthetic */ Mono u(Function function, Retry.RetrySignal retrySignal, Mono mono) {
        return this.d.apply(retrySignal, mono).then((Mono) function.apply(retrySignal));
    }

    public final /* synthetic */ Mono v(Function function, Retry.RetrySignal retrySignal, Mono mono) {
        return this.c.apply(retrySignal, mono).then((Mono) function.apply(retrySignal));
    }

    public final /* synthetic */ Publisher w(Flux flux, final ContextView contextView) {
        return flux.contextWrite(contextView).concatMap(new Function() { // from class: reactor.util.retry.u
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.x(contextView, (Retry.RetrySignal) obj);
            }
        }).onErrorStop();
    }

    public RetrySpec withRetryContext(ContextView contextView) {
        return new RetrySpec(contextView, this.maxAttempts, this.errorFilter, this.isTransientErrors, this.a, this.b, this.c, this.d, this.e);
    }

    public final /* synthetic */ Publisher x(ContextView contextView, Retry.RetrySignal retrySignal) {
        Retry.RetrySignal retrySignalCopy = retrySignal.copy();
        Throwable thFailure = retrySignalCopy.failure();
        long j = this.isTransientErrors ? retrySignalCopy.totalRetriesInARow() : retrySignalCopy.totalRetries();
        if (thFailure == null) {
            return Mono.error(new IllegalStateException("RetryWhenState#failure() not expected to be null"));
        }
        if (this.errorFilter.test(thFailure)) {
            return j >= this.maxAttempts ? Mono.error(this.e.apply(this, retrySignalCopy)) : s(retrySignalCopy, Mono.just(Long.valueOf(j)), this.a, this.b, this.c, this.d, contextView);
        }
        return Mono.error(thFailure);
    }

    @Override // reactor.util.retry.Retry
    public Flux<Long> generateCompanion(final Flux<Retry.RetrySignal> flux) {
        return Flux.deferContextual(new Function() { // from class: reactor.util.retry.t
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.w(flux, (ContextView) obj);
            }
        });
    }

    public static /* synthetic */ void y(Retry.RetrySignal retrySignal) {
    }

    public static /* synthetic */ Mono z(Retry.RetrySignal retrySignal, Mono mono) {
        return mono;
    }
}
