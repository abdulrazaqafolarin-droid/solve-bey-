package reactor.core.publisher;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.LongConsumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.logging.Level;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;
import reactor.util.Logger;
import reactor.util.Metrics;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;
import reactor.util.context.ContextView;
import reactor.util.function.Tuple2;
import reactor.util.function.Tuple3;
import reactor.util.function.Tuple4;
import reactor.util.function.Tuple5;
import reactor.util.function.Tuple6;
import reactor.util.function.Tuple7;
import reactor.util.function.Tuple8;
import reactor.util.function.Tuples;
import reactor.util.retry.Retry;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public abstract class Mono<T> implements CorePublisher<T> {
    public static final BiPredicate a = new i();

    public static <T> Mono<T> A0(Mono<T> mono, @Nullable Consumer<? super T> consumer, @Nullable Consumer<? super Throwable> consumer2, @Nullable BiConsumer<? super T, Throwable> biConsumer) {
        return onAssembly(new MonoPeekTerminal(mono, consumer, consumer2, biConsumer));
    }

    public static <T> Mono<Void> B0(Publisher<T> publisher) {
        return ignoreElements(publisher);
    }

    public static <T> BiPredicate<? super T, ? super T> C0() {
        return a;
    }

    public static /* synthetic */ Context D0(ContextView contextView, Context context) {
        return context.putAll(contextView);
    }

    public static /* synthetic */ Mono E0(Function function, ContextView contextView) {
        return (Mono) function.apply(Context.of(contextView));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void G0(Class cls, Consumer consumer, Throwable th) {
        if (cls.isInstance(th)) {
            consumer.accept(cls.cast(th));
        }
    }

    public static /* synthetic */ void H0(Predicate predicate, Consumer consumer, Throwable th) {
        if (predicate.test(th)) {
            consumer.accept(th);
        }
    }

    public static /* synthetic */ Mono M0(Supplier supplier) {
        return onAssembly(new MonoCompletionStage((CompletionStage) supplier.get(), false));
    }

    public static /* synthetic */ Mono N0(Supplier supplier, boolean z) {
        return onAssembly(new MonoCompletionStage((CompletionStage) supplier.get(), z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void P0(Function function, Object obj, SynchronousSink synchronousSink) {
        Object objApply = function.apply(obj);
        if (objApply != null) {
            synchronousSink.next(objApply);
        }
    }

    public static /* synthetic */ Throwable Q0() {
        return new IllegalStateException("Exceeded maximum number of repeats");
    }

    public static /* synthetic */ Publisher R0(int i, Function function, Flux flux) {
        return i == Integer.MAX_VALUE ? (Publisher) function.apply(flux.index().map(new Function() { // from class: reactor.core.publisher.t3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (Long) ((Tuple2) obj).getT1();
            }
        })) : (Publisher) function.apply(flux.index().map(new Function() { // from class: reactor.core.publisher.t3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (Long) ((Tuple2) obj).getT1();
            }
        }).take(i).concatWith(Flux.error((Supplier<? extends Throwable>) new Supplier() { // from class: reactor.core.publisher.u3
            @Override // java.util.function.Supplier
            public final Object get() {
                return Mono.Q0();
            }
        })));
    }

    public static /* synthetic */ Publisher S0(BiFunction biFunction, ContextView contextView, Publisher publisher) {
        return (Publisher) biFunction.apply(v1(publisher, false), contextView);
    }

    public static /* synthetic */ boolean U0(Class cls, Object obj) {
        return cls.isAssignableFrom(obj.getClass());
    }

    public static /* synthetic */ Mono V0(Function function, Throwable th) {
        return error((Throwable) function.apply(th));
    }

    public static /* synthetic */ Mono W0(Function function, Throwable th) {
        return error((Throwable) function.apply(th));
    }

    public static /* synthetic */ Mono X0(Predicate predicate, Function function, Throwable th) {
        return predicate.test(th) ? (Mono) function.apply(th) : error(th);
    }

    public static /* synthetic */ Context a1(Context context, Context context2) {
        return context2.putAll(context.readOnly());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Tuple2 b1(Scheduler scheduler, Object obj) {
        return Tuples.of(Long.valueOf(scheduler.now(TimeUnit.MILLISECONDS)), obj);
    }

    public static <T> Mono<T> create(Consumer<MonoSink<T>> consumer) {
        return onAssembly(new MonoCreate(consumer));
    }

    public static <T> Mono<T> defer(Supplier<? extends Mono<? extends T>> supplier) {
        return onAssembly(new MonoDefer(supplier));
    }

    public static <T> Mono<T> deferContextual(Function<ContextView, ? extends Mono<? extends T>> function) {
        return onAssembly(new MonoDeferContextual(function));
    }

    @Deprecated
    public static <T> Mono<T> deferWithContext(final Function<Context, ? extends Mono<? extends T>> function) {
        return deferContextual(new Function() { // from class: reactor.core.publisher.u2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.E0(function, (ContextView) obj);
            }
        });
    }

    public static Mono<Long> delay(Duration duration) {
        return delay(duration, Schedulers.parallel());
    }

    public static /* synthetic */ Publisher e1(Function function, Object obj, Throwable th) {
        return (Publisher) function.apply(obj);
    }

    public static <T> Mono<T> empty() {
        return MonoEmpty.w1();
    }

    public static <T> Mono<T> error(Throwable th) {
        return onAssembly(new MonoError(th));
    }

    public static /* synthetic */ Object f1(Function function, Object obj) {
        return function.apply(new Object[]{obj});
    }

    @SafeVarargs
    @Deprecated
    public static <T> Mono<T> first(Mono<? extends T>... monoArr) {
        return firstWithSignal(monoArr);
    }

    @SafeVarargs
    public static <T> Mono<T> firstWithSignal(Mono<? extends T>... monoArr) {
        return onAssembly(new MonoFirstWithSignal(monoArr));
    }

    public static <T> Mono<T> firstWithValue(Iterable<? extends Mono<? extends T>> iterable) {
        return onAssembly(new MonoFirstWithValue(iterable));
    }

    public static <T> Mono<T> from(Publisher<? extends T> publisher) {
        if (publisher instanceof Mono) {
            return (Mono) publisher;
        }
        return ((publisher instanceof FluxSourceMono) || (publisher instanceof FluxSourceMonoFuseable)) ? (Mono<T>) ((FluxFromMonoOperator) publisher).g : onAssembly(v1(publisher, true));
    }

    public static <T> Mono<T> fromCallable(Callable<? extends T> callable) {
        return onAssembly(new MonoCallable(callable));
    }

    public static <T> Mono<T> fromCompletionStage(CompletionStage<? extends T> completionStage) {
        return onAssembly(new MonoCompletionStage(completionStage, false));
    }

    public static <I> Mono<I> fromDirect(Publisher<? extends I> publisher) {
        if (publisher instanceof Mono) {
            return (Mono) publisher;
        }
        return ((publisher instanceof FluxSourceMono) || (publisher instanceof FluxSourceMonoFuseable)) ? ((FluxFromMonoOperator) publisher).g : onAssembly(v1(publisher, false));
    }

    public static <T> Mono<T> fromFuture(CompletableFuture<? extends T> completableFuture) {
        return fromFuture((CompletableFuture) completableFuture, false);
    }

    public static <T> Mono<T> fromRunnable(Runnable runnable) {
        return onAssembly(new MonoRunnable(runnable));
    }

    public static <T> Mono<T> fromSupplier(Supplier<? extends T> supplier) {
        return onAssembly(new MonoSupplier(supplier));
    }

    public static /* synthetic */ Object g1(Object obj) {
        return Tuples.fromArray((Object[]) obj);
    }

    public static /* synthetic */ Object h1(Object obj) {
        return Tuples.fromArray((Object[]) obj);
    }

    public static /* synthetic */ Object i1(Object obj) {
        return Tuples.fromArray((Object[]) obj);
    }

    public static <T> Mono<T> ignoreElements(Publisher<T> publisher) {
        return onAssembly(new MonoIgnorePublisher(publisher));
    }

    public static /* synthetic */ Object j1(Object obj) {
        return Tuples.fromArray((Object[]) obj);
    }

    public static <T> Mono<T> just(T t) {
        return onAssembly(new MonoJust(t));
    }

    public static <T> Mono<T> justOrEmpty(@Nullable Optional<? extends T> optional) {
        return (optional == null || !optional.isPresent()) ? empty() : just(optional.get());
    }

    public static /* synthetic */ Object k1(Object obj) {
        return Tuples.fromArray((Object[]) obj);
    }

    public static /* synthetic */ Object l1(Object obj) {
        return Tuples.fromArray((Object[]) obj);
    }

    public static /* synthetic */ Object m1(Object obj) {
        return Tuples.fromArray((Object[]) obj);
    }

    public static /* synthetic */ Object n1(Object obj) {
        return Tuples.fromArray((Object[]) obj);
    }

    public static <T> Mono<T> never() {
        return MonoNever.w1();
    }

    public static /* synthetic */ Object o1(Object obj) {
        return Tuples.fromArray((Object[]) obj);
    }

    public static <T> Mono<T> onAssembly(Mono<T> mono) {
        Function<Publisher, Publisher> function = Hooks.a;
        if (function != null) {
            mono = (Mono) function.apply(mono);
        }
        return Hooks.m ? (Mono) Hooks.c(mono, new FluxOnAssembly.AssemblySnapshot(null, Traces.b.get())) : mono;
    }

    public static /* synthetic */ Object p1(Object obj) {
        return Tuples.fromArray((Object[]) obj);
    }

    public static /* synthetic */ Object q1(Object obj) {
        return Tuples.fromArray((Object[]) obj);
    }

    public static /* synthetic */ Object r1(Object obj) {
        return Tuples.fromArray((Object[]) obj);
    }

    public static /* synthetic */ Object s1(Object obj) {
        return Tuples.fromArray((Object[]) obj);
    }

    public static <T> Mono<Boolean> sequenceEqual(Publisher<? extends T> publisher, Publisher<? extends T> publisher2) {
        return sequenceEqual(publisher, publisher2, C0(), Queues.SMALL_BUFFER_SIZE);
    }

    @Deprecated
    public static Mono<Context> subscriberContext() {
        return onAssembly(MonoCurrentContext.b);
    }

    public static /* synthetic */ Object t1(Function function, Object obj) {
        return function.apply(new Object[]{obj});
    }

    public static /* synthetic */ Mono u1(Function function, final BiFunction biFunction, final Object obj) {
        return ((Mono) function.apply(obj)).map(new Function() { // from class: reactor.core.publisher.r3
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                return biFunction.apply(obj, obj2);
            }
        });
    }

    public static <T, D> Mono<T> using(Callable<? extends D> callable, Function<? super D, ? extends Mono<? extends T>> function, Consumer<? super D> consumer, boolean z) {
        return onAssembly(new MonoUsing(callable, function, consumer, z));
    }

    public static <T, D> Mono<T> usingWhen(Publisher<D> publisher, Function<? super D, ? extends Mono<? extends T>> function, final Function<? super D, ? extends Publisher<?>> function2) {
        return usingWhen(publisher, function, function2, new BiFunction() { // from class: reactor.core.publisher.q2
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return Mono.e1(function2, obj, (Throwable) obj2);
            }
        }, function2);
    }

    public static <T> Mono<T> v1(Publisher<T> publisher, boolean z) {
        if (publisher instanceof Mono) {
            return (Mono) publisher;
        }
        if ((publisher instanceof FluxSourceMono) || (publisher instanceof FluxSourceMonoFuseable)) {
            return (Mono<T>) ((FluxFromMonoOperator) publisher).g;
        }
        if (z) {
            boolean z2 = publisher instanceof Flux;
            if (z2 && (publisher instanceof Callable)) {
                return Flux.N1((Callable) publisher);
            }
            return z2 ? new MonoNext((Flux) publisher) : new MonoFromPublisher(publisher);
        }
        boolean z3 = publisher instanceof Flux;
        if (z3 && (publisher instanceof Fuseable)) {
            return new MonoSourceFluxFuseable((Flux) publisher);
        }
        if (z3) {
            return new MonoSourceFlux((Flux) publisher);
        }
        return publisher instanceof Fuseable ? new MonoSourceFuseable(publisher) : new MonoSource(publisher);
    }

    public static Mono<Void> when(Publisher<?>... publisherArr) {
        if (publisherArr.length == 0) {
            return empty();
        }
        return publisherArr.length == 1 ? B0(publisherArr[0]) : onAssembly(new MonoWhen(false, publisherArr));
    }

    public static Mono<Void> whenDelayError(Iterable<? extends Publisher<?>> iterable) {
        return onAssembly(new MonoWhen(true, iterable));
    }

    public static <T> Mono<T> z0(Mono<T> mono, @Nullable Consumer<? super Subscription> consumer, @Nullable Consumer<? super T> consumer2, @Nullable LongConsumer longConsumer, @Nullable Runnable runnable) {
        return mono instanceof Fuseable ? onAssembly(new MonoPeekFuseable(mono, consumer, consumer2, longConsumer, runnable)) : onAssembly(new MonoPeek(mono, consumer, consumer2, longConsumer, runnable));
    }

    public static <T1, T2> Mono<Tuple2<T1, T2>> zip(Mono<? extends T1> mono, Mono<? extends T2> mono2) {
        return zip(mono, mono2, Flux.L1());
    }

    public static <T1, T2> Mono<Tuple2<T1, T2>> zipDelayError(Mono<? extends T1> mono, Mono<? extends T2> mono2) {
        return onAssembly(new MonoZip(true, new Function() { // from class: reactor.core.publisher.k2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.m1(obj);
            }
        }, (Publisher<?>[]) new Publisher[]{mono, mono2}));
    }

    public final /* synthetic */ Publisher Y0(BooleanSupplier booleanSupplier, long j) {
        return repeat(Flux.C0(booleanSupplier, j));
    }

    public final /* synthetic */ Mono Z0(final int i, final Function function) {
        return repeatWhen(new Function() { // from class: reactor.core.publisher.s3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.R0(i, function, (Flux) obj);
            }
        }).next();
    }

    public final Mono<Void> and(Publisher<?> publisher) {
        Mono<Void> monoW1;
        return (!(this instanceof MonoWhen) || (monoW1 = ((MonoWhen) this).w1(publisher)) == null) ? when((Publisher<?>[]) new Publisher[]{this, publisher}) : monoW1;
    }

    public final <P> P as(Function<? super Mono<T>, P> function) {
        return function.apply(this);
    }

    @Nullable
    public T block() {
        BlockingMonoSubscriber blockingMonoSubscriber = new BlockingMonoSubscriber();
        subscribe((Subscriber) blockingMonoSubscriber);
        return blockingMonoSubscriber.b();
    }

    public Optional<T> blockOptional() {
        BlockingOptionalMonoSubscriber blockingOptionalMonoSubscriber = new BlockingOptionalMonoSubscriber();
        subscribe((Subscriber) blockingOptionalMonoSubscriber);
        return blockingOptionalMonoSubscriber.b();
    }

    public final /* synthetic */ Mono c1(Function function) {
        return Hooks.n ? from(new ContextTrackingFunctionWrapper(function).apply(this)) : from((Publisher) function.apply(this));
    }

    public final Mono<T> cache() {
        return onAssembly(new MonoCacheTime(this));
    }

    public final Mono<T> cacheInvalidateIf(Predicate<? super T> predicate) {
        return onAssembly(new MonoCacheInvalidateIf(this, predicate));
    }

    public final Mono<T> cacheInvalidateWhen(Function<? super T, Mono<Void>> function) {
        return onAssembly(new MonoCacheInvalidateWhen(this, function, null));
    }

    public final Mono<T> cancelOn(Scheduler scheduler) {
        return onAssembly(new MonoCancelOn(this, scheduler));
    }

    public final <E> Mono<E> cast(Class<E> cls) {
        Objects.requireNonNull(cls, "clazz");
        return (Mono<E>) map(new p(cls));
    }

    public final Mono<T> checkpoint() {
        return checkpoint(null, true);
    }

    public final Flux<T> concatWith(Publisher<? extends T> publisher) {
        return Flux.concat(this, publisher);
    }

    public final Mono<T> contextWrite(final ContextView contextView) {
        return contextWrite(new Function() { // from class: reactor.core.publisher.p3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.D0(contextView, (Context) obj);
            }
        });
    }

    public final /* synthetic */ Mono d1(final BiFunction biFunction, final ContextView contextView) {
        return Hooks.n ? v1(new ContextTrackingFunctionWrapper(new Function() { // from class: reactor.core.publisher.q3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.S0(biFunction, contextView, (Publisher) obj);
            }
        }, biFunction.toString()).apply(this), true) : from((Publisher) biFunction.apply(this, contextView));
    }

    public final Mono<T> defaultIfEmpty(T t) {
        if (!(this instanceof Fuseable.ScalarCallable)) {
            return onAssembly(new MonoDefaultIfEmpty(this, t));
        }
        try {
            if (block() == null) {
                return just(t);
            }
        } catch (Throwable unused) {
        }
        return this;
    }

    public final Mono<T> delayElement(Duration duration) {
        return delayElement(duration, Schedulers.parallel());
    }

    public final Mono<T> delaySubscription(Duration duration) {
        return delaySubscription(duration, Schedulers.parallel());
    }

    public final Mono<T> delayUntil(Function<? super T, ? extends Publisher<?>> function) {
        Objects.requireNonNull(function, "triggerProvider required");
        return this instanceof MonoDelayUntil ? ((MonoDelayUntil) this).w1(false, function) : onAssembly(new MonoDelayUntil(this, function));
    }

    public final <X> Mono<X> dematerialize() {
        return onAssembly(new MonoDematerialize(this));
    }

    @Deprecated
    public final Mono<T> doAfterSuccessOrError(BiConsumer<? super T, Throwable> biConsumer) {
        return A0(this, null, null, biConsumer);
    }

    public final Mono<T> doAfterTerminate(final Runnable runnable) {
        Objects.requireNonNull(runnable, "afterTerminate");
        return onAssembly(new MonoPeekTerminal(this, null, null, new BiConsumer() { // from class: reactor.core.publisher.a3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                runnable.run();
            }
        }));
    }

    public final Mono<T> doFinally(Consumer<SignalType> consumer) {
        Objects.requireNonNull(consumer, "onFinally");
        return onAssembly(new MonoDoFinally(this, consumer));
    }

    public final Mono<T> doFirst(Runnable runnable) {
        Objects.requireNonNull(runnable, "onFirst");
        return this instanceof Fuseable ? onAssembly(new MonoDoFirstFuseable(this, runnable)) : onAssembly(new MonoDoFirst(this, runnable));
    }

    public final Mono<T> doOnCancel(Runnable runnable) {
        Objects.requireNonNull(runnable, "onCancel");
        return z0(this, null, null, null, runnable);
    }

    public final <R> Mono<T> doOnDiscard(Class<R> cls, Consumer<? super R> consumer) {
        return subscriberContext(Operators.h(cls, consumer));
    }

    public final Mono<T> doOnEach(Consumer<? super Signal<T>> consumer) {
        Objects.requireNonNull(consumer, "signalConsumer");
        return this instanceof Fuseable ? onAssembly(new MonoDoOnEachFuseable(this, consumer)) : onAssembly(new MonoDoOnEach(this, consumer));
    }

    public final Mono<T> doOnError(Consumer<? super Throwable> consumer) {
        Objects.requireNonNull(consumer, "onError");
        return A0(this, null, consumer, null);
    }

    public final Mono<T> doOnNext(Consumer<? super T> consumer) {
        Objects.requireNonNull(consumer, "onNext");
        return z0(this, null, consumer, null, null);
    }

    public final Mono<T> doOnRequest(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer, "consumer");
        return z0(this, null, null, longConsumer, null);
    }

    public final Mono<T> doOnSubscribe(Consumer<? super Subscription> consumer) {
        Objects.requireNonNull(consumer, "onSubscribe");
        return z0(this, consumer, null, null, null);
    }

    public final Mono<T> doOnSuccess(Consumer<? super T> consumer) {
        Objects.requireNonNull(consumer, "onSuccess");
        return A0(this, consumer, null, null);
    }

    @Deprecated
    public final Mono<T> doOnSuccessOrError(final BiConsumer<? super T, Throwable> biConsumer) {
        Objects.requireNonNull(biConsumer, "onSuccessOrError");
        return A0(this, new Consumer() { // from class: reactor.core.publisher.m3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                biConsumer.accept(obj, null);
            }
        }, new Consumer() { // from class: reactor.core.publisher.n3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                biConsumer.accept(null, (Throwable) obj);
            }
        }, null);
    }

    public final Mono<T> doOnTerminate(final Runnable runnable) {
        Objects.requireNonNull(runnable, "onTerminate");
        return A0(this, new Consumer() { // from class: reactor.core.publisher.x3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                runnable.run();
            }
        }, new Consumer() { // from class: reactor.core.publisher.y3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                runnable.run();
            }
        }, null);
    }

    public final Mono<Tuple2<Long, T>> elapsed() {
        return elapsed(Schedulers.parallel());
    }

    public final Flux<T> expand(Function<? super T, ? extends Publisher<? extends T>> function, int i) {
        return Flux.onAssembly(new MonoExpand(this, function, true, i));
    }

    public final Flux<T> expandDeep(Function<? super T, ? extends Publisher<? extends T>> function, int i) {
        return Flux.onAssembly(new MonoExpand(this, function, false, i));
    }

    public final Mono<T> filter(Predicate<? super T> predicate) {
        return this instanceof Fuseable ? onAssembly(new MonoFilterFuseable(this, predicate)) : onAssembly(new MonoFilter(this, predicate));
    }

    public final Mono<T> filterWhen(Function<? super T, ? extends Publisher<Boolean>> function) {
        return onAssembly(new MonoFilterWhen(this, function));
    }

    public final <R> Mono<R> flatMap(Function<? super T, ? extends Mono<? extends R>> function) {
        return onAssembly(new MonoFlatMap(this, function));
    }

    public final <R> Flux<R> flatMapIterable(Function<? super T, ? extends Iterable<? extends R>> function) {
        return Flux.onAssembly(new MonoFlattenIterable(this, function, Integer.MAX_VALUE, Queues.one()));
    }

    public final <R> Flux<R> flatMapMany(Function<? super T, ? extends Publisher<? extends R>> function) {
        return Flux.onAssembly(new MonoFlatMapMany(this, function));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Flux<T> flux() {
        return (!(this instanceof Callable) || (this instanceof Fuseable.ScalarCallable)) ? Flux.from(this) : Flux.onAssembly(new FluxCallable((Callable) this));
    }

    public final <R> Mono<R> handle(BiConsumer<? super T, SynchronousSink<R>> biConsumer) {
        return this instanceof Fuseable ? onAssembly(new MonoHandleFuseable(this, biConsumer)) : onAssembly(new MonoHandle(this, biConsumer));
    }

    public final Mono<Boolean> hasElement() {
        return onAssembly(new MonoHasElement(this));
    }

    public final Mono<T> hide() {
        return onAssembly(new MonoHide(this));
    }

    public final Mono<T> ignoreElement() {
        return onAssembly(new MonoIgnoreElement(this));
    }

    public final Mono<T> log() {
        return log(null, Level.INFO, new SignalType[0]);
    }

    public final <R> Mono<R> map(Function<? super T, ? extends R> function) {
        return this instanceof Fuseable ? onAssembly(new MonoMapFuseable(this, function)) : onAssembly(new MonoMap(this, function));
    }

    public final <R> Mono<R> mapNotNull(final Function<? super T, ? extends R> function) {
        return handle(new BiConsumer() { // from class: reactor.core.publisher.j3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Mono.P0(function, obj, (SynchronousSink) obj2);
            }
        });
    }

    public final Mono<Signal<T>> materialize() {
        return onAssembly(new MonoMaterialize(this));
    }

    public final Flux<T> mergeWith(Publisher<? extends T> publisher) {
        return Flux.merge(this, publisher);
    }

    public final Mono<T> metrics() {
        if (Metrics.isInstrumentationAvailable()) {
            return this instanceof Fuseable ? onAssembly(new MonoMetricsFuseable(this)) : onAssembly(new MonoMetrics(this));
        }
        return this;
    }

    public final Mono<T> name(String str) {
        return MonoName.w1(this, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <U> Mono<U> ofType(final Class<U> cls) {
        Objects.requireNonNull(cls, "clazz");
        return (Mono<U>) filter(new Predicate() { // from class: reactor.core.publisher.v2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Mono.U0(cls, obj);
            }
        }).cast(cls);
    }

    public final Mono<T> onErrorComplete() {
        return onAssembly(new MonoOnErrorReturn(this, null, null));
    }

    public final Mono<T> onErrorContinue(BiConsumer<Throwable, Object> biConsumer) {
        return subscriberContext(Context.of("reactor.onNextError.localStrategy", OnNextFailureStrategy.a(biConsumer)));
    }

    public final Mono<T> onErrorMap(Predicate<? super Throwable> predicate, final Function<? super Throwable, ? extends Throwable> function) {
        return onErrorResume(predicate, new Function() { // from class: reactor.core.publisher.h3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.V0(function, (Throwable) obj);
            }
        });
    }

    public final Mono<T> onErrorResume(Function<? super Throwable, ? extends Mono<? extends T>> function) {
        return onAssembly(new MonoOnErrorResume(this, function));
    }

    public final Mono<T> onErrorReturn(T t) {
        Objects.requireNonNull(t, "fallbackValue must not be null");
        return onAssembly(new MonoOnErrorReturn(this, null, t));
    }

    public final Mono<T> onErrorStop() {
        return subscriberContext(Context.of("reactor.onNextError.localStrategy", OnNextFailureStrategy.stop()));
    }

    public final Mono<T> onTerminateDetach() {
        return new MonoDetach(this);
    }

    public final Mono<T> or(Mono<? extends T> mono) {
        Mono<T> monoW1;
        return (!(this instanceof MonoFirstWithSignal) || (monoW1 = ((MonoFirstWithSignal) this).w1(mono)) == null) ? firstWithSignal(this, mono) : monoW1;
    }

    public final <R> Mono<R> publish(Function<? super Mono<T>, ? extends Mono<? extends R>> function) {
        return onAssembly(new MonoPublishMulticast(this, function));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Mono<T> publishOn(Scheduler scheduler) {
        if (!(this instanceof Callable)) {
            return onAssembly(new MonoPublishOn(this, scheduler));
        }
        if (this instanceof Fuseable.ScalarCallable) {
            try {
                return onAssembly(new MonoSubscribeOnValue(block(), scheduler));
            } catch (Throwable unused) {
            }
        }
        return onAssembly(new MonoSubscribeOnCallable((Callable) this, scheduler));
    }

    public final Flux<T> repeat() {
        return repeat(Flux.d);
    }

    public final Flux<T> repeatWhen(Function<Flux<Long>, ? extends Publisher<?>> function) {
        return Flux.onAssembly(new MonoRepeatWhen(this, function));
    }

    public final Mono<T> repeatWhenEmpty(Function<Flux<Long>, ? extends Publisher<?>> function) {
        return repeatWhenEmpty(Integer.MAX_VALUE, function);
    }

    public final Mono<T> retry() {
        return retry(Long.MAX_VALUE);
    }

    public final Mono<T> retryWhen(Retry retry) {
        return onAssembly(new MonoRetryWhen(this, retry));
    }

    public final Mono<T> share() {
        if (this instanceof Fuseable.ScalarCallable) {
            return this;
        }
        return ((this instanceof NextProcessor) && ((NextProcessor) this).b) ? this : new NextProcessor(this, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Mono<T> single() {
        if (!(this instanceof Callable)) {
            return onAssembly(new MonoSingleMono(this));
        }
        if (!(this instanceof Fuseable.ScalarCallable)) {
            return onAssembly(new MonoSingleCallable((Callable) this));
        }
        try {
            T tCall = ((Fuseable.ScalarCallable) this).call();
            return tCall == null ? error(new NoSuchElementException("Source was a (constant) empty")) : just(tCall);
        } catch (Exception e) {
            return error(Exceptions.unwrap(e));
        }
    }

    public final Disposable subscribe() {
        if (this instanceof NextProcessor) {
            NextProcessor nextProcessor = (NextProcessor) this;
            if (nextProcessor.e != null && !nextProcessor.b) {
                nextProcessor.subscribe((CoreSubscriber) new LambdaMonoSubscriber(null, null, null, null, null));
                nextProcessor.z1();
                return nextProcessor;
            }
        }
        return (Disposable) subscribeWith(new LambdaMonoSubscriber(null, null, null, null, null));
    }

    @Override // reactor.core.CorePublisher
    public abstract void subscribe(CoreSubscriber<? super T> coreSubscriber);

    /* JADX WARN: Multi-variable type inference failed */
    public final Mono<T> subscribeOn(Scheduler scheduler) {
        if (!(this instanceof Callable)) {
            return onAssembly(new MonoSubscribeOn(this, scheduler));
        }
        if (this instanceof Fuseable.ScalarCallable) {
            try {
                return onAssembly(new MonoSubscribeOnValue(block(), scheduler));
            } catch (Throwable unused) {
            }
        }
        return onAssembly(new MonoSubscribeOnCallable((Callable) this, scheduler));
    }

    public final <E extends Subscriber<? super T>> E subscribeWith(E e) {
        subscribe(e);
        return e;
    }

    public final Mono<T> switchIfEmpty(Mono<? extends T> mono) {
        return onAssembly(new MonoSwitchIfEmpty(this, mono));
    }

    public final Mono<T> tag(String str, String str2) {
        return MonoName.x1(this, str, str2);
    }

    public final Mono<T> take(Duration duration) {
        return take(duration, Schedulers.parallel());
    }

    public final Mono<T> takeUntilOther(Publisher<?> publisher) {
        return onAssembly(new MonoTakeUntilOther(this, publisher));
    }

    public final Mono<Void> then() {
        return B0(this);
    }

    public final Mono<Void> thenEmpty(Publisher<Void> publisher) {
        return then(fromDirect(publisher));
    }

    public final <V> Flux<V> thenMany(Publisher<V> publisher) {
        return Flux.onAssembly(Flux.concat(ignoreElement(), publisher));
    }

    public final <V> Mono<V> thenReturn(V v) {
        return then(just(v));
    }

    public final Mono<Timed<T>> timed() {
        return timed(Schedulers.parallel());
    }

    public final Mono<T> timeout(Duration duration) {
        return timeout(duration, Schedulers.parallel());
    }

    public final Mono<Tuple2<Long, T>> timestamp() {
        return timestamp(Schedulers.parallel());
    }

    public final CompletableFuture<T> toFuture() {
        return (CompletableFuture) subscribeWith(new MonoToCompletableFuture(false));
    }

    @Deprecated
    public final MonoProcessor<T> toProcessor() {
        if (this instanceof MonoProcessor) {
            return (MonoProcessor) this;
        }
        NextProcessor nextProcessor = new NextProcessor(this);
        nextProcessor.z1();
        return nextProcessor;
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public final <V> Mono<V> transform(Function<? super Mono<T>, ? extends Publisher<V>> function) {
        if (Hooks.n) {
            function = new ContextTrackingFunctionWrapper(function);
        }
        return onAssembly(from(function.apply(this)));
    }

    public final <V> Mono<V> transformDeferred(final Function<? super Mono<T>, ? extends Publisher<V>> function) {
        return defer(new Supplier() { // from class: reactor.core.publisher.s2
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.c1(function);
            }
        });
    }

    public final <V> Mono<V> transformDeferredContextual(final BiFunction<? super Mono<T>, ? super ContextView, ? extends Publisher<V>> biFunction) {
        return deferContextual(new Function() { // from class: reactor.core.publisher.z2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.d1(biFunction, (ContextView) obj);
            }
        });
    }

    public final <T2> Mono<Tuple2<T, T2>> zipWhen(Function<T, Mono<? extends T2>> function) {
        return (Mono<Tuple2<T, T2>>) zipWhen(function, new e());
    }

    public final <T2> Mono<Tuple2<T, T2>> zipWith(Mono<? extends T2> mono) {
        return (Mono<Tuple2<T, T2>>) zipWith(mono, Flux.L1());
    }

    public static Mono<Long> delay(Duration duration, Scheduler scheduler) {
        return onAssembly(new MonoDelay(duration.toNanos(), TimeUnit.NANOSECONDS, scheduler));
    }

    public static <T> Mono<T> error(Supplier<? extends Throwable> supplier) {
        return onAssembly(new MonoErrorSupplied(supplier));
    }

    @Deprecated
    public static <T> Mono<T> first(Iterable<? extends Mono<? extends T>> iterable) {
        return firstWithSignal(iterable);
    }

    public static <T> Mono<T> firstWithSignal(Iterable<? extends Mono<? extends T>> iterable) {
        return onAssembly(new MonoFirstWithSignal(iterable));
    }

    @SafeVarargs
    public static <T> Mono<T> firstWithValue(Mono<? extends T> mono, Mono<? extends T>... monoArr) {
        MonoFirstWithValue<T> monoFirstWithValueW1;
        return (!(mono instanceof MonoFirstWithValue) || (monoFirstWithValueW1 = ((MonoFirstWithValue) mono).w1(monoArr)) == null) ? onAssembly(new MonoFirstWithValue(mono, monoArr)) : monoFirstWithValueW1;
    }

    public static <T> Mono<T> fromCompletionStage(final Supplier<? extends CompletionStage<? extends T>> supplier) {
        return defer(new Supplier() { // from class: reactor.core.publisher.b3
            @Override // java.util.function.Supplier
            public final Object get() {
                return Mono.M0(supplier);
            }
        });
    }

    public static <T> Mono<T> fromFuture(CompletableFuture<? extends T> completableFuture, boolean z) {
        return onAssembly(new MonoCompletionStage(completableFuture, z));
    }

    public static <T> Mono<T> justOrEmpty(@Nullable T t) {
        return t != null ? just(t) : empty();
    }

    public static <T> Mono<Boolean> sequenceEqual(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, BiPredicate<? super T, ? super T> biPredicate) {
        return sequenceEqual(publisher, publisher2, biPredicate, Queues.SMALL_BUFFER_SIZE);
    }

    public static <T, D> Mono<T> using(Callable<? extends D> callable, Function<? super D, ? extends Mono<? extends T>> function, Consumer<? super D> consumer) {
        return using(callable, function, consumer, true);
    }

    public static <T, D> Mono<T> usingWhen(Publisher<D> publisher, Function<? super D, ? extends Mono<? extends T>> function, Function<? super D, ? extends Publisher<?>> function2, BiFunction<? super D, ? super Throwable, ? extends Publisher<?>> biFunction, Function<? super D, ? extends Publisher<?>> function3) {
        return onAssembly(new MonoUsingWhen(publisher, function, function2, biFunction, function3));
    }

    public static Mono<Void> whenDelayError(Publisher<?>... publisherArr) {
        if (publisherArr.length == 0) {
            return empty();
        }
        return publisherArr.length == 1 ? B0(publisherArr[0]) : onAssembly(new MonoWhen(true, publisherArr));
    }

    public static <T1, T2, O> Mono<O> zip(Mono<? extends T1> mono, Mono<? extends T2> mono2, BiFunction<? super T1, ? super T2, ? extends O> biFunction) {
        return onAssembly(new MonoZip(false, mono, mono2, biFunction));
    }

    public static <T1, T2, T3> Mono<Tuple3<T1, T2, T3>> zipDelayError(Mono<? extends T1> mono, Mono<? extends T2> mono2, Mono<? extends T3> mono3) {
        return onAssembly(new MonoZip(true, new Function() { // from class: reactor.core.publisher.p2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.n1(obj);
            }
        }, (Publisher<?>[]) new Publisher[]{mono, mono2, mono3}));
    }

    public final Mono<T> cache(Duration duration) {
        return cache(duration, Schedulers.parallel());
    }

    public final Mono<T> cacheInvalidateWhen(Function<? super T, Mono<Void>> function, Consumer<? super T> consumer) {
        return onAssembly(new MonoCacheInvalidateWhen(this, function, consumer));
    }

    public final Mono<T> checkpoint(String str) {
        Objects.requireNonNull(str);
        return checkpoint(str, false);
    }

    public final Mono<T> contextWrite(Function<Context, Context> function) {
        return onAssembly(new MonoContextWrite(this, function));
    }

    public final Mono<T> delayElement(Duration duration, Scheduler scheduler) {
        return onAssembly(new MonoDelayElement(this, duration.toNanos(), TimeUnit.NANOSECONDS, scheduler));
    }

    public final Mono<T> delaySubscription(Duration duration, Scheduler scheduler) {
        return delaySubscription(delay(duration, scheduler));
    }

    public final Mono<Tuple2<Long, T>> elapsed(Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler");
        return onAssembly(new MonoElapsed(this, scheduler));
    }

    public final Flux<T> expand(Function<? super T, ? extends Publisher<? extends T>> function) {
        return expand(function, Queues.SMALL_BUFFER_SIZE);
    }

    public final Flux<T> expandDeep(Function<? super T, ? extends Publisher<? extends T>> function) {
        return expandDeep(function, Queues.SMALL_BUFFER_SIZE);
    }

    public final <R> Flux<R> flatMapMany(Function<? super T, ? extends Publisher<? extends R>> function, Function<? super Throwable, ? extends Publisher<? extends R>> function2, Supplier<? extends Publisher<? extends R>> supplier) {
        return flux().flatMap(function, function2, supplier);
    }

    public final Mono<T> log(@Nullable String str) {
        return log(str, Level.INFO, new SignalType[0]);
    }

    public final Mono<T> onErrorComplete(Class<? extends Throwable> cls) {
        Objects.requireNonNull(cls, "type must not be null");
        return onErrorComplete(new g1(cls));
    }

    public final Mono<T> onErrorMap(final Function<? super Throwable, ? extends Throwable> function) {
        return onErrorResume(new Function() { // from class: reactor.core.publisher.e3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.W0(function, (Throwable) obj);
            }
        });
    }

    public final <E extends Throwable> Mono<T> onErrorResume(Class<E> cls, Function<? super E, ? extends Mono<? extends T>> function) {
        Objects.requireNonNull(cls, "type");
        return onErrorResume(new g1(cls), function);
    }

    public final Flux<T> repeat(BooleanSupplier booleanSupplier) {
        return Flux.onAssembly(new MonoRepeatPredicate(this, booleanSupplier));
    }

    public final Mono<T> repeatWhenEmpty(final int i, final Function<Flux<Long>, ? extends Publisher<?>> function) {
        return defer(new Supplier() { // from class: reactor.core.publisher.z3
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.Z0(i, function);
            }
        });
    }

    public final Mono<T> retry(long j) {
        return onAssembly(new MonoRetry(this, j));
    }

    @Deprecated
    public final Mono<T> subscriberContext(final Context context) {
        return subscriberContext(new Function() { // from class: reactor.core.publisher.n2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.a1(context, (Context) obj);
            }
        });
    }

    public final Mono<T> take(Duration duration, Scheduler scheduler) {
        return takeUntilOther(delay(duration, scheduler));
    }

    public final <V> Mono<V> then(Mono<V> mono) {
        return this instanceof MonoIgnoreThen ? ((MonoIgnoreThen) this).w1(mono) : onAssembly(new MonoIgnoreThen(new Publisher[]{this}, mono));
    }

    public final Mono<Timed<T>> timed(Scheduler scheduler) {
        return onAssembly(new MonoTimed(this, scheduler));
    }

    public final Mono<T> timeout(Duration duration, Mono<? extends T> mono) {
        return timeout(duration, mono, Schedulers.parallel());
    }

    public final Mono<Tuple2<Long, T>> timestamp(final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler");
        return (Mono<Tuple2<Long, T>>) map(new Function() { // from class: reactor.core.publisher.t2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.b1(scheduler, obj);
            }
        });
    }

    public final <T2, O> Mono<O> zipWhen(final Function<T, Mono<? extends T2>> function, final BiFunction<T, T2, O> biFunction) {
        Objects.requireNonNull(function, "rightGenerator function is mandatory to get the right-hand side Mono");
        Objects.requireNonNull(biFunction, "combinator function is mandatory to combine results from both Monos");
        return (Mono<O>) flatMap(new Function() { // from class: reactor.core.publisher.j2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.u1(function, biFunction, obj);
            }
        });
    }

    public final <T2, O> Mono<O> zipWith(Mono<? extends T2> mono, BiFunction<? super T, ? super T2, ? extends O> biFunction) {
        Mono<O> monoW1;
        return (!(this instanceof MonoZip) || (monoW1 = ((MonoZip) this).w1(mono, biFunction)) == null) ? zip(this, mono, biFunction) : monoW1;
    }

    public static <T> Mono<T> fromFuture(Supplier<? extends CompletableFuture<? extends T>> supplier) {
        return fromFuture((Supplier) supplier, false);
    }

    public static <T> Mono<Boolean> sequenceEqual(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, BiPredicate<? super T, ? super T> biPredicate, int i) {
        return onAssembly(new MonoSequenceEqual(publisher, publisher2, biPredicate, i));
    }

    public static <T1, T2, T3> Mono<Tuple3<T1, T2, T3>> zip(Mono<? extends T1> mono, Mono<? extends T2> mono2, Mono<? extends T3> mono3) {
        return onAssembly(new MonoZip(false, new Function() { // from class: reactor.core.publisher.a4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.g1(obj);
            }
        }, (Publisher<?>[]) new Publisher[]{mono, mono2, mono3}));
    }

    public static <T1, T2, T3, T4> Mono<Tuple4<T1, T2, T3, T4>> zipDelayError(Mono<? extends T1> mono, Mono<? extends T2> mono2, Mono<? extends T3> mono3, Mono<? extends T4> mono4) {
        return onAssembly(new MonoZip(true, new Function() { // from class: reactor.core.publisher.w2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.o1(obj);
            }
        }, (Publisher<?>[]) new Publisher[]{mono, mono2, mono3, mono4}));
    }

    public final Mono<T> cache(Duration duration, Scheduler scheduler) {
        return onAssembly(new MonoCacheTime(this, duration, scheduler));
    }

    public final Mono<T> checkpoint(@Nullable String str, boolean z) {
        FluxOnAssembly.AssemblySnapshot checkpointHeavySnapshot;
        if (!z) {
            checkpointHeavySnapshot = new FluxOnAssembly.CheckpointLightSnapshot(str);
        } else {
            checkpointHeavySnapshot = new FluxOnAssembly.CheckpointHeavySnapshot(str, Traces.b.get());
        }
        return new MonoOnAssembly(this, checkpointHeavySnapshot);
    }

    public final <U> Mono<T> delaySubscription(Publisher<U> publisher) {
        return onAssembly(new MonoDelaySubscription(this, publisher));
    }

    public final <E extends Throwable> Mono<T> doOnError(final Class<E> cls, final Consumer<? super E> consumer) {
        Objects.requireNonNull(cls, "type");
        Objects.requireNonNull(consumer, "onError");
        return A0(this, null, new Consumer() { // from class: reactor.core.publisher.x2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Mono.G0(cls, consumer, (Throwable) obj);
            }
        }, null);
    }

    public final Mono<T> log(@Nullable String str, Level level, SignalType... signalTypeArr) {
        return log(str, level, false, signalTypeArr);
    }

    public final <E extends Throwable> Mono<T> onErrorMap(Class<E> cls, Function<? super E, ? extends Throwable> function) {
        cls.getClass();
        return onErrorMap(new g1(cls), function);
    }

    public final <E extends Throwable> Mono<T> onErrorReturn(Class<E> cls, T t) {
        Objects.requireNonNull(cls, "type must not be null");
        Objects.requireNonNull(t, "fallbackValue must not be null");
        return onErrorReturn(new g1(cls), t);
    }

    public final Flux<T> repeat(long j) {
        if (j == 0) {
            return flux();
        }
        return Flux.onAssembly(new MonoRepeat(this, j));
    }

    @Deprecated
    public final Mono<T> subscriberContext(Function<Context, Context> function) {
        return new MonoContextWrite(this, function);
    }

    public final Mono<T> timeout(Duration duration, Scheduler scheduler) {
        return timeout(duration, null, scheduler);
    }

    public static <T> Mono<T> fromFuture(final Supplier<? extends CompletableFuture<? extends T>> supplier, final boolean z) {
        return defer(new Supplier() { // from class: reactor.core.publisher.i3
            @Override // java.util.function.Supplier
            public final Object get() {
                return Mono.N0(supplier, z);
            }
        });
    }

    public static <T1, T2, T3, T4> Mono<Tuple4<T1, T2, T3, T4>> zip(Mono<? extends T1> mono, Mono<? extends T2> mono2, Mono<? extends T3> mono3, Mono<? extends T4> mono4) {
        return onAssembly(new MonoZip(false, new Function() { // from class: reactor.core.publisher.i2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.h1(obj);
            }
        }, (Publisher<?>[]) new Publisher[]{mono, mono2, mono3, mono4}));
    }

    public static <T1, T2, T3, T4, T5> Mono<Tuple5<T1, T2, T3, T4, T5>> zipDelayError(Mono<? extends T1> mono, Mono<? extends T2> mono2, Mono<? extends T3> mono3, Mono<? extends T4> mono4, Mono<? extends T5> mono5) {
        return onAssembly(new MonoZip(true, new Function() { // from class: reactor.core.publisher.o3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.p1(obj);
            }
        }, (Publisher<?>[]) new Publisher[]{mono, mono2, mono3, mono4, mono5}));
    }

    @Nullable
    public T block(Duration duration) {
        BlockingMonoSubscriber blockingMonoSubscriber = new BlockingMonoSubscriber();
        subscribe((Subscriber) blockingMonoSubscriber);
        return blockingMonoSubscriber.u(duration.toNanos(), TimeUnit.NANOSECONDS);
    }

    public Optional<T> blockOptional(Duration duration) {
        BlockingOptionalMonoSubscriber blockingOptionalMonoSubscriber = new BlockingOptionalMonoSubscriber();
        subscribe((Subscriber) blockingOptionalMonoSubscriber);
        return blockingOptionalMonoSubscriber.u(duration.toNanos(), TimeUnit.NANOSECONDS);
    }

    public final Mono<T> cache(Function<? super T, Duration> function, Function<Throwable, Duration> function2, Supplier<Duration> supplier) {
        return cache(function, function2, supplier, Schedulers.parallel());
    }

    public final Mono<T> log(@Nullable String str, Level level, boolean z, SignalType... signalTypeArr) {
        SignalLogger signalLogger = new SignalLogger(this, str, level, z, signalTypeArr);
        if (this instanceof Fuseable) {
            return onAssembly(new MonoLogFuseable(this, signalLogger));
        }
        return onAssembly(new MonoLog(this, signalLogger));
    }

    public final Mono<T> onErrorComplete(Predicate<? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate must not be null");
        return onAssembly(new MonoOnErrorReturn(this, predicate, null));
    }

    public final <E extends Throwable> Mono<T> onErrorContinue(Class<E> cls, BiConsumer<Throwable, Object> biConsumer) {
        cls.getClass();
        return onErrorContinue(new g1(cls), biConsumer);
    }

    public final Mono<T> onErrorResume(final Predicate<? super Throwable> predicate, final Function<? super Throwable, ? extends Mono<? extends T>> function) {
        Objects.requireNonNull(predicate, "predicate");
        return onErrorResume(new Function() { // from class: reactor.core.publisher.f3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.X0(predicate, function, (Throwable) obj);
            }
        });
    }

    public final Mono<T> timeout(Duration duration, @Nullable Mono<? extends T> mono, Scheduler scheduler) {
        Mono<Long> monoOnErrorReturn = delay(duration, scheduler).onErrorReturn(0L);
        if (mono == null) {
            return onAssembly(new MonoTimeout(this, monoOnErrorReturn, duration.toMillis() + "ms"));
        }
        return onAssembly(new MonoTimeout(this, monoOnErrorReturn, mono));
    }

    public static <T1, T2, T3, T4, T5> Mono<Tuple5<T1, T2, T3, T4, T5>> zip(Mono<? extends T1> mono, Mono<? extends T2> mono2, Mono<? extends T3> mono3, Mono<? extends T4> mono4, Mono<? extends T5> mono5) {
        return onAssembly(new MonoZip(false, new Function() { // from class: reactor.core.publisher.o2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.i1(obj);
            }
        }, (Publisher<?>[]) new Publisher[]{mono, mono2, mono3, mono4, mono5}));
    }

    public static <T1, T2, T3, T4, T5, T6> Mono<Tuple6<T1, T2, T3, T4, T5, T6>> zipDelayError(Mono<? extends T1> mono, Mono<? extends T2> mono2, Mono<? extends T3> mono3, Mono<? extends T4> mono4, Mono<? extends T5> mono5, Mono<? extends T6> mono6) {
        return onAssembly(new MonoZip(true, new Function() { // from class: reactor.core.publisher.k3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.q1(obj);
            }
        }, (Publisher<?>[]) new Publisher[]{mono, mono2, mono3, mono4, mono5, mono6}));
    }

    public final Mono<T> cache(Function<? super T, Duration> function, Function<Throwable, Duration> function2, Supplier<Duration> supplier, Scheduler scheduler) {
        return onAssembly(new MonoCacheTime(this, function, function2, supplier, scheduler));
    }

    public final <E extends Throwable> Mono<T> onErrorContinue(Predicate<E> predicate, BiConsumer<Throwable, Object> biConsumer) {
        return subscriberContext(Context.of("reactor.onNextError.localStrategy", OnNextFailureStrategy.b(predicate, biConsumer)));
    }

    public final Flux<T> repeat(final long j, final BooleanSupplier booleanSupplier) {
        if (j < 0) {
            throw new IllegalArgumentException("numRepeat >= 0 required");
        }
        if (j == 0) {
            return flux();
        }
        return Flux.defer(new Supplier() { // from class: reactor.core.publisher.d3
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.Y0(booleanSupplier, j);
            }
        });
    }

    public static Mono<Void> when(Iterable<? extends Publisher<?>> iterable) {
        return onAssembly(new MonoWhen(false, iterable));
    }

    public static <T1, T2, T3, T4, T5, T6> Mono<Tuple6<T1, T2, T3, T4, T5, T6>> zip(Mono<? extends T1> mono, Mono<? extends T2> mono2, Mono<? extends T3> mono3, Mono<? extends T4> mono4, Mono<? extends T5> mono5, Mono<? extends T6> mono6) {
        return onAssembly(new MonoZip(false, new Function() { // from class: reactor.core.publisher.g3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.j1(obj);
            }
        }, (Publisher<?>[]) new Publisher[]{mono, mono2, mono3, mono4, mono5, mono6}));
    }

    public static <T1, T2, T3, T4, T5, T6, T7> Mono<Tuple7<T1, T2, T3, T4, T5, T6, T7>> zipDelayError(Mono<? extends T1> mono, Mono<? extends T2> mono2, Mono<? extends T3> mono3, Mono<? extends T4> mono4, Mono<? extends T5> mono5, Mono<? extends T6> mono6, Mono<? extends T7> mono7) {
        return onAssembly(new MonoZip(true, new Function() { // from class: reactor.core.publisher.w3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.r1(obj);
            }
        }, (Publisher<?>[]) new Publisher[]{mono, mono2, mono3, mono4, mono5, mono6, mono7}));
    }

    public final Mono<T> doOnError(final Predicate<? super Throwable> predicate, final Consumer<? super Throwable> consumer) {
        Objects.requireNonNull(predicate, "predicate");
        Objects.requireNonNull(consumer, "onError");
        return A0(this, null, new Consumer() { // from class: reactor.core.publisher.v3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Mono.H0(predicate, consumer, (Throwable) obj);
            }
        }, null);
    }

    public final Mono<T> onErrorReturn(Predicate<? super Throwable> predicate, T t) {
        Objects.requireNonNull(predicate, "predicate must not be null");
        Objects.requireNonNull(t, "fallbackValue must not be null");
        return onAssembly(new MonoOnErrorReturn(this, predicate, t));
    }

    public static <T1, T2, T3, T4, T5, T6, T7> Mono<Tuple7<T1, T2, T3, T4, T5, T6, T7>> zip(Mono<? extends T1> mono, Mono<? extends T2> mono2, Mono<? extends T3> mono3, Mono<? extends T4> mono4, Mono<? extends T5> mono5, Mono<? extends T6> mono6, Mono<? extends T7> mono7) {
        return onAssembly(new MonoZip(false, new Function() { // from class: reactor.core.publisher.m2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.k1(obj);
            }
        }, (Publisher<?>[]) new Publisher[]{mono, mono2, mono3, mono4, mono5, mono6, mono7}));
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8> Mono<Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>> zipDelayError(Mono<? extends T1> mono, Mono<? extends T2> mono2, Mono<? extends T3> mono3, Mono<? extends T4> mono4, Mono<? extends T5> mono5, Mono<? extends T6> mono6, Mono<? extends T7> mono7, Mono<? extends T8> mono8) {
        return onAssembly(new MonoZip(true, new Function() { // from class: reactor.core.publisher.r2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.s1(obj);
            }
        }, (Publisher<?>[]) new Publisher[]{mono, mono2, mono3, mono4, mono5, mono6, mono7, mono8}));
    }

    public final Disposable subscribe(Consumer<? super T> consumer) {
        Objects.requireNonNull(consumer, "consumer");
        return subscribe(consumer, null, null);
    }

    public final <U> Mono<T> timeout(Publisher<U> publisher) {
        return onAssembly(new MonoTimeout(this, publisher, "first signal from a Publisher"));
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8> Mono<Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>> zip(Mono<? extends T1> mono, Mono<? extends T2> mono2, Mono<? extends T3> mono3, Mono<? extends T4> mono4, Mono<? extends T5> mono5, Mono<? extends T6> mono6, Mono<? extends T7> mono7, Mono<? extends T8> mono8) {
        return onAssembly(new MonoZip(false, new Function() { // from class: reactor.core.publisher.l2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.l1(obj);
            }
        }, (Publisher<?>[]) new Publisher[]{mono, mono2, mono3, mono4, mono5, mono6, mono7, mono8}));
    }

    public static <R> Mono<R> zipDelayError(Iterable<? extends Mono<?>> iterable, Function<? super Object[], ? extends R> function) {
        return onAssembly(new MonoZip(true, (Function) function, (Iterable<? extends Publisher<?>>) iterable));
    }

    public final Mono<T> log(Logger logger) {
        return log(logger, Level.INFO, false, new SignalType[0]);
    }

    public final <U> Mono<T> timeout(Publisher<U> publisher, Mono<? extends T> mono) {
        return onAssembly(new MonoTimeout(this, publisher, mono));
    }

    public static <R> Mono<R> zip(Iterable<? extends Mono<?>> iterable, Function<? super Object[], ? extends R> function) {
        return onAssembly(new MonoZip(false, (Function) function, (Iterable<? extends Publisher<?>>) iterable));
    }

    public static <R> Mono<R> zipDelayError(final Function<? super Object[], ? extends R> function, Mono<?>... monoArr) {
        if (monoArr.length == 0) {
            return empty();
        }
        if (monoArr.length == 1) {
            return monoArr[0].map(new Function() { // from class: reactor.core.publisher.y2
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Mono.t1(function, obj);
                }
            });
        }
        return onAssembly(new MonoZip(true, (Function) function, (Publisher<?>[]) monoArr));
    }

    public final Mono<T> log(final Logger logger, Level level, boolean z, SignalType... signalTypeArr) {
        SignalLogger signalLogger = new SignalLogger(this, "IGNORED", level, z, new Function() { // from class: reactor.core.publisher.l3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Mono.O0(logger, (String) obj);
            }
        }, signalTypeArr);
        if (this instanceof Fuseable) {
            return onAssembly(new MonoLogFuseable(this, signalLogger));
        }
        return onAssembly(new MonoLog(this, signalLogger));
    }

    public final Disposable subscribe(@Nullable Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
        Objects.requireNonNull(consumer2, "errorConsumer");
        return subscribe(consumer, consumer2, null);
    }

    public static <R> Mono<R> zip(final Function<? super Object[], ? extends R> function, Mono<?>... monoArr) {
        if (monoArr.length == 0) {
            return empty();
        }
        if (monoArr.length == 1) {
            return monoArr[0].map(new Function() { // from class: reactor.core.publisher.c3
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Mono.f1(function, obj);
                }
            });
        }
        return onAssembly(new MonoZip(false, (Function) function, (Publisher<?>[]) monoArr));
    }

    public final Disposable subscribe(@Nullable Consumer<? super T> consumer, @Nullable Consumer<? super Throwable> consumer2, @Nullable Runnable runnable) {
        return subscribe(consumer, consumer2, runnable, (Context) null);
    }

    public final Disposable subscribe(@Nullable Consumer<? super T> consumer, @Nullable Consumer<? super Throwable> consumer2, @Nullable Runnable runnable, @Nullable Consumer<? super Subscription> consumer3) {
        return (Disposable) subscribeWith(new LambdaMonoSubscriber(consumer, consumer2, runnable, consumer3, null));
    }

    public final Disposable subscribe(@Nullable Consumer<? super T> consumer, @Nullable Consumer<? super Throwable> consumer2, @Nullable Runnable runnable, @Nullable Context context) {
        return (Disposable) subscribeWith(new LambdaMonoSubscriber(consumer, consumer2, runnable, null, context));
    }

    @Override // org.reactivestreams.Publisher
    public final void subscribe(Subscriber<? super T> subscriber) {
        CorePublisher corePublisherOnLastAssembly = Operators.onLastAssembly(this);
        CoreSubscriber<? super T> coreSubscriber = Operators.toCoreSubscriber(subscriber);
        if ((coreSubscriber instanceof Fuseable.QueueSubscription) && this != corePublisherOnLastAssembly && (this instanceof Fuseable) && !(corePublisherOnLastAssembly instanceof Fuseable)) {
            coreSubscriber = new FluxHide.SuppressFuseableSubscriber(coreSubscriber);
        }
        try {
            if (corePublisherOnLastAssembly instanceof OptimizableOperator) {
                OptimizableOperator optimizableOperator = (OptimizableOperator) corePublisherOnLastAssembly;
                while (true) {
                    coreSubscriber = optimizableOperator.u(coreSubscriber);
                    if (coreSubscriber == null) {
                        return;
                    }
                    OptimizableOperator optimizableOperatorB = optimizableOperator.b();
                    if (optimizableOperatorB == null) {
                        corePublisherOnLastAssembly = optimizableOperator.source();
                        break;
                    }
                    optimizableOperator = optimizableOperatorB;
                }
            }
            corePublisherOnLastAssembly.subscribe((CoreSubscriber) coreSubscriber);
        } catch (Throwable th) {
            Operators.reportThrowInSubscribe(coreSubscriber, th);
        }
    }

    public static /* synthetic */ Logger O0(Logger logger, String str) {
        return logger;
    }
}
