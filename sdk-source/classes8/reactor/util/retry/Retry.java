package reactor.util.retry;

import java.time.Duration;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.context.Context;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public abstract class Retry {
    public final ContextView retryContext;

    public interface RetrySignal {
        default RetrySignal copy() {
            return new ImmutableRetrySignal(totalRetries(), totalRetriesInARow(), failure(), retryContextView());
        }

        Throwable failure();

        default ContextView retryContextView() {
            return Context.empty();
        }

        long totalRetries();

        long totalRetriesInARow();
    }

    public Retry() {
        this(Context.empty());
    }

    public static RetryBackoffSpec backoff(long j, Duration duration) {
        Context contextEmpty = Context.empty();
        Predicate predicate = new Predicate() { // from class: reactor.util.retry.c
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Retry.f((Throwable) obj);
            }
        };
        Duration duration2 = RetrySpec.f;
        d dVar = new d();
        Consumer<RetrySignal> consumer = RetrySpec.g;
        BiFunction<RetrySignal, Mono<Void>, Mono<Void>> biFunction = RetrySpec.h;
        return new RetryBackoffSpec(contextEmpty, j, predicate, false, duration, duration2, 0.5d, dVar, consumer, consumer, biFunction, biFunction, RetryBackoffSpec.f);
    }

    public static /* synthetic */ boolean f(Throwable th) {
        return true;
    }

    public static RetryBackoffSpec fixedDelay(long j, Duration duration) {
        Context contextEmpty = Context.empty();
        Predicate predicate = new Predicate() { // from class: reactor.util.retry.f
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Retry.g((Throwable) obj);
            }
        };
        d dVar = new d();
        Consumer<RetrySignal> consumer = RetrySpec.g;
        BiFunction<RetrySignal, Mono<Void>, Mono<Void>> biFunction = RetrySpec.h;
        return new RetryBackoffSpec(contextEmpty, j, predicate, false, duration, duration, 0.0d, dVar, consumer, consumer, biFunction, biFunction, RetryBackoffSpec.f);
    }

    public static final Retry from(final Function<Flux<RetrySignal>, ? extends Publisher<?>> function) {
        return new Retry(Context.empty()) { // from class: reactor.util.retry.Retry.1
            @Override // reactor.util.retry.Retry
            public Publisher<?> generateCompanion(Flux<RetrySignal> flux) {
                return (Publisher) function.apply(flux);
            }
        };
    }

    public static /* synthetic */ boolean g(Throwable th) {
        return true;
    }

    public static /* synthetic */ boolean h(Throwable th) {
        return true;
    }

    public static /* synthetic */ boolean i(Throwable th) {
        return true;
    }

    public static RetrySpec indefinitely() {
        Context contextEmpty = Context.empty();
        Predicate predicate = new Predicate() { // from class: reactor.util.retry.e
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Retry.h((Throwable) obj);
            }
        };
        Consumer<RetrySignal> consumer = RetrySpec.g;
        BiFunction<RetrySignal, Mono<Void>, Mono<Void>> biFunction = RetrySpec.h;
        return new RetrySpec(contextEmpty, Long.MAX_VALUE, predicate, false, consumer, consumer, biFunction, biFunction, RetrySpec.i);
    }

    public static /* synthetic */ boolean j(Throwable th) {
        return true;
    }

    public static RetrySpec max(long j) {
        Context contextEmpty = Context.empty();
        Predicate predicate = new Predicate() { // from class: reactor.util.retry.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Retry.i((Throwable) obj);
            }
        };
        Consumer<RetrySignal> consumer = RetrySpec.g;
        BiFunction<RetrySignal, Mono<Void>, Mono<Void>> biFunction = RetrySpec.h;
        return new RetrySpec(contextEmpty, j, predicate, false, consumer, consumer, biFunction, biFunction, RetrySpec.i);
    }

    public static RetrySpec maxInARow(long j) {
        Context contextEmpty = Context.empty();
        Predicate predicate = new Predicate() { // from class: reactor.util.retry.a
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Retry.j((Throwable) obj);
            }
        };
        Consumer<RetrySignal> consumer = RetrySpec.g;
        BiFunction<RetrySignal, Mono<Void>, Mono<Void>> biFunction = RetrySpec.h;
        return new RetrySpec(contextEmpty, j, predicate, true, consumer, consumer, biFunction, biFunction, RetrySpec.i);
    }

    public static final Retry withThrowable(final Function<Flux<Throwable>, ? extends Publisher<?>> function) {
        return new Retry(Context.empty()) { // from class: reactor.util.retry.Retry.2
            @Override // reactor.util.retry.Retry
            public Publisher<?> generateCompanion(Flux<RetrySignal> flux) {
                return (Publisher) function.apply(flux.map(new Function() { // from class: reactor.util.retry.g
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((Retry.RetrySignal) obj).failure();
                    }
                }));
            }
        };
    }

    public abstract Publisher<?> generateCompanion(Flux<RetrySignal> flux);

    public ContextView retryContext() {
        return this.retryContext;
    }

    public Retry(ContextView contextView) {
        this.retryContext = contextView;
    }
}
