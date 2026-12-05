package reactor.core.publisher;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.LongConsumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.stream.Collector;
import java.util.stream.Stream;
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
public abstract class Flux<T> implements CorePublisher<T> {
    public static final BiFunction a = new e();
    public static final Supplier b = new Supplier() { // from class: reactor.core.publisher.f
        @Override // java.util.function.Supplier
        public final Object get() {
            return new ArrayList();
        }
    };
    public static final Supplier c = new Supplier() { // from class: reactor.core.publisher.g
        @Override // java.util.function.Supplier
        public final Object get() {
            return new HashSet();
        }
    };
    public static final BooleanSupplier d = new BooleanSupplier() { // from class: reactor.core.publisher.h
        @Override // java.util.function.BooleanSupplier
        public final boolean getAsBoolean() {
            return Flux.q1();
        }
    };
    public static final BiPredicate e = new i();
    public static final Function f = Function.identity();

    /* JADX INFO: renamed from: reactor.core.publisher.Flux$3, reason: invalid class name */
    final class AnonymousClass3 implements Predicate<Object> {
        public long a;
        public final /* synthetic */ long b;
        public final /* synthetic */ Predicate c;

        @Override // java.util.function.Predicate
        public boolean test(Object obj) {
            long j = this.a;
            this.a = 1 + j;
            return j < this.b && this.c.test(obj);
        }
    }

    public static /* synthetic */ Object B1(Function function, Object obj) {
        return function.apply(new Object[]{obj});
    }

    public static BooleanSupplier C0(final BooleanSupplier booleanSupplier, final long j) {
        return j <= 0 ? booleanSupplier : new BooleanSupplier() { // from class: reactor.core.publisher.Flux.2
            public long a;

            @Override // java.util.function.BooleanSupplier
            public boolean getAsBoolean() {
                long j2 = this.a;
                this.a = 1 + j2;
                return j2 < j && booleanSupplier.getAsBoolean();
            }
        };
    }

    public static /* synthetic */ Object C1(Function function, Object obj) {
        return function.apply(new Object[]{obj});
    }

    public static <T> Flux<T> D0(Flux<T> flux, @Nullable Consumer<? super Subscription> consumer, @Nullable Consumer<? super T> consumer2, @Nullable Consumer<? super Throwable> consumer3, @Nullable Runnable runnable, @Nullable Runnable runnable2, @Nullable LongConsumer longConsumer, @Nullable Runnable runnable3) {
        return flux instanceof Fuseable ? onAssembly(new FluxPeekFuseable(flux, consumer, consumer2, consumer3, runnable, runnable2, longConsumer, runnable3)) : onAssembly(new FluxPeek(flux, consumer, consumer2, consumer3, runnable, runnable2, longConsumer, runnable3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object D1(BiFunction biFunction, Object[] objArr) {
        return biFunction.apply(objArr[0], objArr[1]);
    }

    public static <U, V> BiPredicate<U, V> E0() {
        return e;
    }

    public static <O> Supplier<List<O>> E1() {
        return b;
    }

    @SafeVarargs
    public static <I> Flux<I> F1(int i, boolean z, Publisher<? extends I>... publisherArr) {
        if (publisherArr.length == 0) {
            return empty();
        }
        return publisherArr.length == 1 ? from(publisherArr[0]) : onAssembly(new FluxMerge(publisherArr, z, publisherArr.length, Queues.get(publisherArr.length), i, Queues.get(i)));
    }

    @SafeVarargs
    public static <I> Flux<I> G1(int i, boolean z, Publisher<? extends I>... publisherArr) {
        if (publisherArr.length == 0) {
            return empty();
        }
        if (publisherArr.length == 1) {
            return from(publisherArr[0]);
        }
        return onAssembly(new FluxMergeSequential(new FluxArray(publisherArr), I0(), publisherArr.length, i, z ? FluxConcatMap.ErrorMode.END : FluxConcatMap.ErrorMode.IMMEDIATE));
    }

    public static <O> Supplier<Set<O>> H0() {
        return c;
    }

    public static <I> Flux<I> H1(Iterable<? extends Publisher<? extends I>> iterable, boolean z, int i, int i2) {
        return onAssembly(new FluxMergeSequential(new FluxIterable(iterable), I0(), i, i2, z ? FluxConcatMap.ErrorMode.END : FluxConcatMap.ErrorMode.IMMEDIATE));
    }

    public static <T> Function<T, T> I0() {
        return f;
    }

    public static <T> Flux<T> I1(Publisher<? extends Publisher<? extends T>> publisher, boolean z, int i, int i2) {
        return onAssembly(new FluxMergeSequential(from(publisher), I0(), i, i2, z ? FluxConcatMap.ErrorMode.END : FluxConcatMap.ErrorMode.IMMEDIATE));
    }

    public static /* synthetic */ Publisher J0(Duration duration, Scheduler scheduler, Long l) {
        return Mono.delay(duration, scheduler);
    }

    public static /* synthetic */ List L0(Object obj) throws Exception {
        List list = (List) E1().get();
        if (obj != null) {
            list.add(obj);
        }
        return list;
    }

    public static <A, B> BiFunction<A, B, Tuple2<A, B>> L1() {
        return a;
    }

    public static /* synthetic */ List M0(Callable callable) throws Exception {
        List list = (List) E1().get();
        Object objCall = callable.call();
        if (objCall != null) {
            list.add(objCall);
        }
        return list;
    }

    public static <I> Flux<I> M1(Publisher<? extends I> publisher) {
        if (publisher instanceof Flux) {
            return (Flux) publisher;
        }
        if (!(publisher instanceof Fuseable.ScalarCallable)) {
            if (publisher instanceof Mono) {
                return publisher instanceof Fuseable ? new FluxSourceMonoFuseable((Mono) publisher) : new FluxSourceMono((Mono) publisher);
            }
            return publisher instanceof Fuseable ? new FluxSourceFuseable(publisher) : new FluxSource(publisher);
        }
        try {
            T tCall = ((Fuseable.ScalarCallable) publisher).call();
            return tCall != null ? new FluxJust(tCall) : FluxEmpty.O1();
        } catch (Exception e3) {
            return new FluxError(Exceptions.unwrap(e3));
        }
    }

    public static /* synthetic */ Map N0() {
        return new HashMap();
    }

    public static <T> Mono<T> N1(Callable<T> callable) {
        if (!(callable instanceof Fuseable.ScalarCallable)) {
            return new MonoCallable(callable);
        }
        try {
            T tCall = ((Fuseable.ScalarCallable) callable).call();
            return tCall == null ? MonoEmpty.w1() : new MonoJust(tCall);
        } catch (Exception e3) {
            return new MonoError(Exceptions.unwrap(e3));
        }
    }

    public static /* synthetic */ void O0(Function function, Function function2, Map map, Object obj) {
        map.put(function.apply(obj), function2.apply(obj));
    }

    public static /* synthetic */ Map P0() {
        return new HashMap();
    }

    public static /* synthetic */ void Q0(Function function, Function function2, Map map, Object obj) {
        ((Collection) map.computeIfAbsent(function.apply(obj), new Function() { // from class: reactor.core.publisher.b1
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                return Flux.f1(obj2);
            }
        })).add(function2.apply(obj));
    }

    public static /* synthetic */ Object S0(Function function, Object obj) {
        return function.apply(new Object[]{obj});
    }

    public static /* synthetic */ Object T0(Function function, Object obj) {
        return function.apply(new Object[]{obj});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object U0(BiFunction biFunction, Object[] objArr) {
        return biFunction.apply(objArr[0], objArr[1]);
    }

    public static /* synthetic */ Context V0(ContextView contextView, Context context) {
        return context.putAll(contextView);
    }

    public static /* synthetic */ Publisher W0(Function function, ContextView contextView) {
        return (Publisher) function.apply(Context.of(contextView));
    }

    public static /* synthetic */ Publisher X0(Duration duration, Scheduler scheduler, Object obj) {
        return Mono.delay(duration, scheduler);
    }

    public static /* synthetic */ Publisher Y0(Function function, Object obj) {
        return Mono.just(obj).delayUntil(function);
    }

    public static /* synthetic */ void Z0(Predicate predicate, Consumer consumer, Throwable th) {
        if (predicate.test(th)) {
            consumer.accept(th);
        }
    }

    @SafeVarargs
    public static <T, V> Flux<V> combineLatest(Function<Object[], V> function, Publisher<? extends T>... publisherArr) {
        return combineLatest(function, Queues.XS_BUFFER_SIZE, publisherArr);
    }

    public static <T> Flux<T> concat(Iterable<? extends Publisher<? extends T>> iterable) {
        return onAssembly(new FluxConcatIterable(iterable));
    }

    public static <T> Flux<T> concatDelayError(Publisher<? extends Publisher<? extends T>> publisher) {
        return concatDelayError(publisher, Queues.XS_BUFFER_SIZE);
    }

    public static <T> Flux<T> create(Consumer<? super FluxSink<T>> consumer) {
        return create(consumer, FluxSink.OverflowStrategy.BUFFER);
    }

    public static <T> Flux<T> defer(Supplier<? extends Publisher<T>> supplier) {
        return onAssembly(new FluxDefer(supplier));
    }

    public static <T> Flux<T> deferContextual(Function<ContextView, ? extends Publisher<T>> function) {
        return onAssembly(new FluxDeferContextual(function));
    }

    @Deprecated
    public static <T> Flux<T> deferWithContext(final Function<Context, ? extends Publisher<T>> function) {
        return deferContextual(new Function() { // from class: reactor.core.publisher.w
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.W0(function, (ContextView) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void e1(Function function, Object obj, SynchronousSink synchronousSink) {
        Object objApply = function.apply(obj);
        if (objApply != null) {
            synchronousSink.next(objApply);
        }
    }

    public static <T> Flux<T> empty() {
        return FluxEmpty.O1();
    }

    public static <T> Flux<T> error(Throwable th) {
        return error(th, false);
    }

    public static /* synthetic */ Collection f1(Object obj) {
        return new ArrayList();
    }

    @SafeVarargs
    @Deprecated
    public static <I> Flux<I> first(Publisher<? extends I>... publisherArr) {
        return firstWithSignal(publisherArr);
    }

    @SafeVarargs
    public static <I> Flux<I> firstWithSignal(Publisher<? extends I>... publisherArr) {
        return onAssembly(new FluxFirstWithSignal(publisherArr));
    }

    public static <I> Flux<I> firstWithValue(Iterable<? extends Publisher<? extends I>> iterable) {
        return onAssembly(new FluxFirstWithValue(iterable));
    }

    public static <T> Flux<T> from(Publisher<? extends T> publisher) {
        return publisher instanceof Flux ? (Flux) publisher : onAssembly(M1(publisher));
    }

    public static <T> Flux<T> fromArray(T[] tArr) {
        if (tArr.length == 0) {
            return empty();
        }
        return tArr.length == 1 ? just(tArr[0]) : onAssembly(new FluxArray(tArr));
    }

    public static <T> Flux<T> fromIterable(Iterable<? extends T> iterable) {
        return onAssembly(new FluxIterable(iterable));
    }

    public static <T> Flux<T> fromStream(final Stream<? extends T> stream) {
        Objects.requireNonNull(stream, "Stream s must be provided");
        return onAssembly(new FluxStream(new Supplier() { // from class: reactor.core.publisher.m0
            @Override // java.util.function.Supplier
            public final Object get() {
                return Flux.b1(stream);
            }
        }));
    }

    public static /* synthetic */ Publisher g1(BiFunction biFunction, ContextView contextView, Publisher publisher) {
        return (Publisher) biFunction.apply(M1(publisher), contextView);
    }

    public static <T> Flux<T> generate(Consumer<SynchronousSink<T>> consumer) {
        Objects.requireNonNull(consumer, "generator");
        return onAssembly(new FluxGenerate(consumer));
    }

    public static /* synthetic */ boolean h1(Class cls, Object obj) {
        return cls.isAssignableFrom(obj.getClass());
    }

    public static /* synthetic */ void i1(Object obj) {
        throw Exceptions.failWithOverflow();
    }

    public static Flux<Long> interval(Duration duration) {
        return interval(duration, Schedulers.parallel());
    }

    public static /* synthetic */ Publisher j1(Function function, Throwable th) {
        return Mono.error((Throwable) function.apply(th));
    }

    @SafeVarargs
    public static <T> Flux<T> just(T... tArr) {
        return fromArray(tArr);
    }

    public static /* synthetic */ Publisher k1(Function function, Throwable th) {
        return Mono.error((Throwable) function.apply(th));
    }

    public static /* synthetic */ Publisher l1(Predicate predicate, Function function, Throwable th) {
        return predicate.test(th) ? (Publisher) function.apply(th) : error(th);
    }

    public static <T> Flux<T> merge(Publisher<? extends Publisher<? extends T>> publisher) {
        return merge(publisher, Queues.SMALL_BUFFER_SIZE, Queues.XS_BUFFER_SIZE);
    }

    @SafeVarargs
    public static <I extends Comparable<? super I>> Flux<I> mergeComparing(Publisher<? extends I>... publisherArr) {
        return mergeComparing(Queues.SMALL_BUFFER_SIZE, Comparator.naturalOrder(), publisherArr);
    }

    @SafeVarargs
    public static <T> Flux<T> mergeComparingDelayError(int i, Comparator<? super T> comparator, Publisher<? extends T>... publisherArr) {
        if (publisherArr.length == 0) {
            return empty();
        }
        return publisherArr.length == 1 ? from(publisherArr[0]) : onAssembly(new FluxMergeComparing(i, comparator, true, true, publisherArr));
    }

    @SafeVarargs
    public static <I> Flux<I> mergeDelayError(int i, Publisher<? extends I>... publisherArr) {
        return F1(i, true, publisherArr);
    }

    @SafeVarargs
    @Deprecated
    public static <I extends Comparable<? super I>> Flux<I> mergeOrdered(Publisher<? extends I>... publisherArr) {
        return mergeOrdered(Queues.SMALL_BUFFER_SIZE, Comparator.naturalOrder(), publisherArr);
    }

    @SafeVarargs
    public static <I extends Comparable<? super I>> Flux<I> mergePriority(Publisher<? extends I>... publisherArr) {
        return mergePriority(Queues.SMALL_BUFFER_SIZE, Comparator.naturalOrder(), publisherArr);
    }

    @SafeVarargs
    public static <T> Flux<T> mergePriorityDelayError(int i, Comparator<? super T> comparator, Publisher<? extends T>... publisherArr) {
        if (publisherArr.length == 0) {
            return empty();
        }
        return publisherArr.length == 1 ? from(publisherArr[0]) : onAssembly(new FluxMergeComparing(i, comparator, true, false, publisherArr));
    }

    public static <T> Flux<T> mergeSequential(Publisher<? extends Publisher<? extends T>> publisher) {
        return I1(publisher, false, Queues.SMALL_BUFFER_SIZE, Queues.XS_BUFFER_SIZE);
    }

    public static <T> Flux<T> mergeSequentialDelayError(Publisher<? extends Publisher<? extends T>> publisher, int i, int i2) {
        return I1(publisher, true, i, i2);
    }

    public static <T> Flux<T> never() {
        return FluxNever.O1();
    }

    public static /* synthetic */ Publisher o1(Duration duration, Object obj) {
        return Mono.delay(duration);
    }

    public static <T> Flux<T> onAssembly(Flux<T> flux) {
        Function<Publisher, Publisher> function = Hooks.a;
        if (function != null) {
            flux = (Flux) function.apply(flux);
        }
        return Hooks.m ? (Flux) Hooks.c(flux, new FluxOnAssembly.AssemblySnapshot(null, Traces.b.get())) : flux;
    }

    public static <T> Flux<T> push(Consumer<? super FluxSink<T>> consumer) {
        return push(consumer, FluxSink.OverflowStrategy.BUFFER);
    }

    public static /* synthetic */ boolean q1() {
        return true;
    }

    public static /* synthetic */ Context r1(Context context, Context context2) {
        return context2.putAll(context.readOnly());
    }

    public static Flux<Integer> range(int i, int i2) {
        if (i2 == 1) {
            return just(Integer.valueOf(i));
        }
        return i2 == 0 ? empty() : onAssembly(new FluxRange(i, i2));
    }

    public static <T> Flux<T> switchOnNext(Publisher<? extends Publisher<? extends T>> publisher) {
        return switchOnNext(publisher, Queues.XS_BUFFER_SIZE);
    }

    public static /* synthetic */ Publisher t1(Object obj) {
        return never();
    }

    public static /* synthetic */ Tuple2 u1(Scheduler scheduler, Object obj) {
        return Tuples.of(Long.valueOf(scheduler.now(TimeUnit.MILLISECONDS)), obj);
    }

    public static <T, D> Flux<T> using(Callable<? extends D> callable, Function<? super D, ? extends Publisher<? extends T>> function, Consumer<? super D> consumer) {
        return using(callable, function, consumer, true);
    }

    public static <T, D> Flux<T> usingWhen(Publisher<D> publisher, Function<? super D, ? extends Publisher<? extends T>> function, final Function<? super D, ? extends Publisher<?>> function2) {
        return usingWhen(publisher, function, function2, new BiFunction() { // from class: reactor.core.publisher.p0
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return Flux.y1(function2, obj, (Throwable) obj2);
            }
        }, function2);
    }

    public static /* synthetic */ Queue v1(Supplier supplier) {
        return Hooks.wrapQueue((Queue) supplier.get());
    }

    public static /* synthetic */ Publisher y1(Function function, Object obj, Throwable th) {
        return (Publisher) function.apply(obj);
    }

    public static /* synthetic */ Publisher z1(Duration duration, Scheduler scheduler, Long l) {
        return Mono.delay(duration, scheduler);
    }

    public static <T1, T2, O> Flux<O> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, BiFunction<? super T1, ? super T2, ? extends O> biFunction) {
        return onAssembly(new FluxZip(publisher, publisher2, biFunction, Queues.xs(), Queues.XS_BUFFER_SIZE));
    }

    public final /* synthetic */ Publisher A1(Function function, BiPredicate biPredicate) {
        return windowUntil(new FluxBufferPredicate.ChangedPredicate(function, biPredicate), true);
    }

    public final <V> Flux<V> F0(Function<? super T, ? extends Publisher<? extends V>> function, boolean z, int i, int i2) {
        return onAssembly(new FluxFlatMap(this, function, z, i, Queues.get(i), i2, Queues.get(i2)));
    }

    public final <R> Flux<R> G0(Function<? super T, ? extends Publisher<? extends R>> function, boolean z, int i, int i2) {
        return onAssembly(new FluxMergeSequential(this, function, i, i2, z ? FluxConcatMap.ErrorMode.END : FluxConcatMap.ErrorMode.IMMEDIATE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Flux<T> J1(Scheduler scheduler, boolean z, int i, int i2) {
        if (!(this instanceof Callable)) {
            return onAssembly(new FluxPublishOn(this, scheduler, z, i, i2, Queues.get(i)));
        }
        if (this instanceof Fuseable.ScalarCallable) {
            try {
                return onAssembly(new FluxSubscribeOnValue(((Fuseable.ScalarCallable) this).call(), scheduler));
            } catch (Exception unused) {
            }
        }
        return onAssembly(new FluxSubscribeOnCallable((Callable) this, scheduler));
    }

    public final /* synthetic */ Publisher K0(Function function, BiPredicate biPredicate) {
        return bufferUntil(new FluxBufferPredicate.ChangedPredicate(function, biPredicate), true);
    }

    public final <U, V> Flux<T> K1(Publisher<U> publisher, Function<? super T, ? extends Publisher<V>> function, String str) {
        return onAssembly(new FluxTimeout(this, publisher, function, str));
    }

    public final Mono<Boolean> all(Predicate<? super T> predicate) {
        return Mono.onAssembly(new MonoAll(this, predicate));
    }

    public final Mono<Boolean> any(Predicate<? super T> predicate) {
        return Mono.onAssembly(new MonoAny(this, predicate));
    }

    public final <P> P as(Function<? super Flux<T>, P> function) {
        return function.apply(this);
    }

    @Nullable
    public final T blockFirst() {
        BlockingFirstSubscriber blockingFirstSubscriber = new BlockingFirstSubscriber();
        subscribe((Subscriber) blockingFirstSubscriber);
        return blockingFirstSubscriber.b();
    }

    @Nullable
    public final T blockLast() {
        BlockingLastSubscriber blockingLastSubscriber = new BlockingLastSubscriber();
        subscribe((Subscriber) blockingLastSubscriber);
        return blockingLastSubscriber.b();
    }

    public final Flux<List<T>> buffer() {
        return buffer(Integer.MAX_VALUE);
    }

    public final Flux<List<T>> bufferTimeout(int i, Duration duration) {
        return (Flux<List<T>>) bufferTimeout(i, duration, E1());
    }

    public final Flux<List<T>> bufferUntil(Predicate<? super T> predicate) {
        return onAssembly(new FluxBufferPredicate(this, predicate, E1(), FluxBufferPredicate.Mode.UNTIL));
    }

    public final <V> Flux<List<T>> bufferUntilChanged() {
        return bufferUntilChanged(I0());
    }

    public final <U, V> Flux<List<T>> bufferWhen(Publisher<U> publisher, Function<? super U, ? extends Publisher<V>> function) {
        return (Flux<List<T>>) bufferWhen(publisher, function, E1());
    }

    public final Flux<List<T>> bufferWhile(Predicate<? super T> predicate) {
        return onAssembly(new FluxBufferPredicate(this, predicate, E1(), FluxBufferPredicate.Mode.WHILE));
    }

    public final Flux<T> cache() {
        return cache(Integer.MAX_VALUE);
    }

    public final Flux<T> cancelOn(Scheduler scheduler) {
        return onAssembly(new FluxCancelOn(this, scheduler));
    }

    public final <E> Flux<E> cast(Class<E> cls) {
        Objects.requireNonNull(cls, "clazz");
        return (Flux<E>) map(new p(cls));
    }

    public final Flux<T> checkpoint() {
        return checkpoint(null, true);
    }

    public final <E> Mono<E> collect(Supplier<E> supplier, BiConsumer<E, ? super T> biConsumer) {
        return Mono.onAssembly(new MonoCollect(this, supplier, biConsumer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Mono<List<T>> collectList() {
        if (!(this instanceof Callable)) {
            return Mono.onAssembly(new MonoCollectList(this));
        }
        if (!(this instanceof Fuseable.ScalarCallable)) {
            final Callable callable = (Callable) this;
            return Mono.onAssembly(new MonoCallable(new Callable() { // from class: reactor.core.publisher.d0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Flux.M0(callable);
                }
            }));
        }
        try {
            final T tCall = ((Fuseable.ScalarCallable) this).call();
            return Mono.onAssembly(new MonoCallable(new Callable() { // from class: reactor.core.publisher.c0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Flux.L0(tCall);
                }
            }));
        } catch (Exception e3) {
            return Mono.error(Exceptions.unwrap(e3));
        }
    }

    public final <K> Mono<Map<K, T>> collectMap(Function<? super T, ? extends K> function) {
        return (Mono<Map<K, T>>) collectMap(function, I0());
    }

    public final <K> Mono<Map<K, Collection<T>>> collectMultimap(Function<? super T, ? extends K> function) {
        return (Mono<Map<K, Collection<T>>>) collectMultimap(function, I0());
    }

    public final Mono<List<T>> collectSortedList() {
        return collectSortedList(null);
    }

    public final <V> Flux<V> concatMap(Function<? super T, ? extends Publisher<? extends V>> function) {
        return concatMap(function, Queues.XS_BUFFER_SIZE);
    }

    public final <V> Flux<V> concatMapDelayError(Function<? super T, ? extends Publisher<? extends V>> function) {
        return concatMapDelayError(function, Queues.XS_BUFFER_SIZE);
    }

    public final <R> Flux<R> concatMapIterable(Function<? super T, ? extends Iterable<? extends R>> function) {
        return concatMapIterable(function, Queues.XS_BUFFER_SIZE);
    }

    public final Flux<T> concatWith(Publisher<? extends T> publisher) {
        return this instanceof FluxConcatArray ? ((FluxConcatArray) this).R1(publisher) : concat(this, publisher);
    }

    @SafeVarargs
    public final Flux<T> concatWithValues(T... tArr) {
        return concatWith(fromArray(tArr));
    }

    public final Flux<T> contextWrite(final ContextView contextView) {
        return contextWrite(new Function() { // from class: reactor.core.publisher.t
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.V0(contextView, (Context) obj);
            }
        });
    }

    public final Mono<Long> count() {
        return Mono.onAssembly(new MonoCount(this));
    }

    public final Flux<T> defaultIfEmpty(T t) {
        return onAssembly(new FluxDefaultIfEmpty(this, t));
    }

    public final Flux<T> delayElements(Duration duration) {
        return delayElements(duration, Schedulers.parallel());
    }

    public final Flux<T> delaySequence(Duration duration) {
        return delaySequence(duration, Schedulers.parallel());
    }

    public final Flux<T> delaySubscription(Duration duration) {
        return delaySubscription(duration, Schedulers.parallel());
    }

    public final Flux<T> delayUntil(final Function<? super T, ? extends Publisher<?>> function) {
        return (Flux<T>) concatMap(new Function() { // from class: reactor.core.publisher.s
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.Y0(function, obj);
            }
        });
    }

    public final <X> Flux<X> dematerialize() {
        return onAssembly(new FluxDematerialize(this));
    }

    public final Flux<T> distinct() {
        return distinct(I0());
    }

    public final Flux<T> distinctUntilChanged() {
        return distinctUntilChanged(I0());
    }

    public final Flux<T> doAfterTerminate(Runnable runnable) {
        Objects.requireNonNull(runnable, "afterTerminate");
        return D0(this, null, null, null, null, runnable, null, null);
    }

    public final Flux<T> doFinally(Consumer<SignalType> consumer) {
        Objects.requireNonNull(consumer, "onFinally");
        return onAssembly(new FluxDoFinally(this, consumer));
    }

    public final Flux<T> doFirst(Runnable runnable) {
        Objects.requireNonNull(runnable, "onFirst");
        return this instanceof Fuseable ? onAssembly(new FluxDoFirstFuseable(this, runnable)) : onAssembly(new FluxDoFirst(this, runnable));
    }

    public final Flux<T> doOnCancel(Runnable runnable) {
        Objects.requireNonNull(runnable, "onCancel");
        return D0(this, null, null, null, null, null, null, runnable);
    }

    public final Flux<T> doOnComplete(Runnable runnable) {
        Objects.requireNonNull(runnable, "onComplete");
        return D0(this, null, null, null, runnable, null, null, null);
    }

    public final <R> Flux<T> doOnDiscard(Class<R> cls, Consumer<? super R> consumer) {
        return subscriberContext(Operators.h(cls, consumer));
    }

    public final Flux<T> doOnEach(Consumer<? super Signal<T>> consumer) {
        return this instanceof Fuseable ? onAssembly(new FluxDoOnEachFuseable(this, consumer)) : onAssembly(new FluxDoOnEach(this, consumer));
    }

    public final Flux<T> doOnError(Consumer<? super Throwable> consumer) {
        Objects.requireNonNull(consumer, "onError");
        return D0(this, null, null, consumer, null, null, null, null);
    }

    public final Flux<T> doOnNext(Consumer<? super T> consumer) {
        Objects.requireNonNull(consumer, "onNext");
        return D0(this, null, consumer, null, null, null, null, null);
    }

    public final Flux<T> doOnRequest(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer, "consumer");
        return D0(this, null, null, null, null, null, longConsumer, null);
    }

    public final Flux<T> doOnSubscribe(Consumer<? super Subscription> consumer) {
        Objects.requireNonNull(consumer, "onSubscribe");
        return D0(this, consumer, null, null, null, null, null, null);
    }

    public final Flux<T> doOnTerminate(final Runnable runnable) {
        Objects.requireNonNull(runnable, "onTerminate");
        return D0(this, null, null, new Consumer() { // from class: reactor.core.publisher.u
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                runnable.run();
            }
        }, runnable, null, null, null);
    }

    public final Flux<Tuple2<Long, T>> elapsed() {
        return elapsed(Schedulers.parallel());
    }

    public final Mono<T> elementAt(int i) {
        return Mono.onAssembly(new MonoElementAt(this, i));
    }

    public final Flux<T> expand(Function<? super T, ? extends Publisher<? extends T>> function, int i) {
        return onAssembly(new FluxExpand(this, function, true, i));
    }

    public final Flux<T> expandDeep(Function<? super T, ? extends Publisher<? extends T>> function, int i) {
        return onAssembly(new FluxExpand(this, function, false, i));
    }

    public final Flux<T> filter(Predicate<? super T> predicate) {
        return this instanceof Fuseable ? onAssembly(new FluxFilterFuseable(this, predicate)) : onAssembly(new FluxFilter(this, predicate));
    }

    public final Flux<T> filterWhen(Function<? super T, ? extends Publisher<Boolean>> function) {
        return filterWhen(function, Queues.SMALL_BUFFER_SIZE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> Flux<R> flatMap(Function<? super T, ? extends Publisher<? extends R>> function) {
        return (Flux<R>) flatMap(function, Queues.SMALL_BUFFER_SIZE, Queues.XS_BUFFER_SIZE);
    }

    public final <V> Flux<V> flatMapDelayError(Function<? super T, ? extends Publisher<? extends V>> function, int i, int i2) {
        return F0(function, true, i, i2);
    }

    public final <R> Flux<R> flatMapIterable(Function<? super T, ? extends Iterable<? extends R>> function) {
        return flatMapIterable(function, Queues.SMALL_BUFFER_SIZE);
    }

    public final <R> Flux<R> flatMapSequential(Function<? super T, ? extends Publisher<? extends R>> function) {
        return flatMapSequential(function, Queues.SMALL_BUFFER_SIZE);
    }

    public final <R> Flux<R> flatMapSequentialDelayError(Function<? super T, ? extends Publisher<? extends R>> function, int i, int i2) {
        return G0(function, true, i, i2);
    }

    public int getPrefetch() {
        return -1;
    }

    public final <K> Flux<GroupedFlux<K, T>> groupBy(Function<? super T, ? extends K> function) {
        return (Flux<GroupedFlux<K, T>>) groupBy(function, I0());
    }

    public final <TRight, TLeftEnd, TRightEnd, R> Flux<R> groupJoin(Publisher<? extends TRight> publisher, Function<? super T, ? extends Publisher<TLeftEnd>> function, Function<? super TRight, ? extends Publisher<TRightEnd>> function2, BiFunction<? super T, ? super Flux<TRight>, ? extends R> biFunction) {
        int i = Queues.XS_BUFFER_SIZE;
        return onAssembly(new FluxGroupJoin(this, publisher, function, function2, biFunction, Queues.unbounded(i), Queues.unbounded(i)));
    }

    public final <R> Flux<R> handle(BiConsumer<? super T, SynchronousSink<R>> biConsumer) {
        return this instanceof Fuseable ? onAssembly(new FluxHandleFuseable(this, biConsumer)) : onAssembly(new FluxHandle(this, biConsumer));
    }

    public final Mono<Boolean> hasElement(final T t) {
        Objects.requireNonNull(t, "value");
        return any(new Predicate() { // from class: reactor.core.publisher.q0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Objects.equals(t, obj);
            }
        });
    }

    public final Mono<Boolean> hasElements() {
        return Mono.onAssembly(new MonoHasElements(this));
    }

    public Flux<T> hide() {
        return new FluxHide(this);
    }

    public final Mono<T> ignoreElements() {
        return Mono.onAssembly(new MonoIgnoreElements(this));
    }

    public final Flux<Tuple2<Long, T>> index() {
        return (Flux<Tuple2<Long, T>>) index(L1());
    }

    public final <TRight, TLeftEnd, TRightEnd, R> Flux<R> join(Publisher<? extends TRight> publisher, Function<? super T, ? extends Publisher<TLeftEnd>> function, Function<? super TRight, ? extends Publisher<TRightEnd>> function2, BiFunction<? super T, ? super TRight, ? extends R> biFunction) {
        return onAssembly(new FluxJoin(this, publisher, function, function2, biFunction));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Mono<T> last() {
        if (!(this instanceof Callable)) {
            return Mono.onAssembly(new MonoTakeLastOne(this));
        }
        Mono monoN1 = N1((Callable) this);
        return monoN1 == Mono.empty() ? Mono.onAssembly(new MonoError(new NoSuchElementException("Flux#last() didn't observe any onNext signal from Callable flux"))) : Mono.onAssembly(monoN1);
    }

    public final Flux<T> limitRate(int i) {
        return onAssembly(publishOn(Schedulers.immediate(), i));
    }

    @Deprecated
    public final Flux<T> limitRequest(long j) {
        return take(j, true);
    }

    public final Flux<T> log() {
        return log(null, Level.INFO, new SignalType[0]);
    }

    public final <V> Flux<V> map(Function<? super T, ? extends V> function) {
        return this instanceof Fuseable ? onAssembly(new FluxMapFuseable(this, function)) : onAssembly(new FluxMap(this, function));
    }

    public final <V> Flux<V> mapNotNull(final Function<? super T, ? extends V> function) {
        return (Flux<V>) handle(new BiConsumer() { // from class: reactor.core.publisher.w0
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Flux.e1(function, obj, (SynchronousSink) obj2);
            }
        });
    }

    public final Flux<Signal<T>> materialize() {
        return onAssembly(new FluxMaterialize(this));
    }

    public final Flux<T> mergeComparingWith(Publisher<? extends T> publisher, Comparator<? super T> comparator) {
        return this instanceof FluxMergeComparing ? ((FluxMergeComparing) this).O1(publisher, comparator) : mergeComparing(comparator, this, publisher);
    }

    @Deprecated
    public final Flux<T> mergeOrderedWith(Publisher<? extends T> publisher, Comparator<? super T> comparator) {
        return this instanceof FluxMergeComparing ? ((FluxMergeComparing) this).O1(publisher, comparator) : mergeOrdered(comparator, this, publisher);
    }

    public final Flux<T> mergeWith(Publisher<? extends T> publisher) {
        return this instanceof FluxMerge ? ((FluxMerge) this).O1(publisher, new IntFunction() { // from class: reactor.core.publisher.z
            @Override // java.util.function.IntFunction
            public final Object apply(int i) {
                return Queues.get(i);
            }
        }) : merge(this, publisher);
    }

    public final Flux<T> metrics() {
        if (Metrics.isInstrumentationAvailable()) {
            return this instanceof Fuseable ? onAssembly(new FluxMetricsFuseable(this)) : onAssembly(new FluxMetrics(this));
        }
        return this;
    }

    public final /* synthetic */ Publisher n1(BooleanSupplier booleanSupplier, long j) {
        return repeat(C0(booleanSupplier, j));
    }

    public final Flux<T> name(String str) {
        return FluxName.O1(this, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Mono<T> next() {
        return this instanceof Callable ? Mono.onAssembly(N1((Callable) this)) : Mono.onAssembly(new MonoNext(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <U> Flux<U> ofType(final Class<U> cls) {
        Objects.requireNonNull(cls, "clazz");
        return (Flux<U>) filter(new Predicate() { // from class: reactor.core.publisher.k
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Flux.h1(cls, obj);
            }
        }).cast(cls);
    }

    public final Flux<T> onBackpressureBuffer() {
        return onAssembly(new FluxOnBackpressureBuffer(this, Queues.SMALL_BUFFER_SIZE, true, null));
    }

    public final Flux<T> onBackpressureDrop() {
        return onAssembly(new FluxOnBackpressureDrop(this));
    }

    public final Flux<T> onBackpressureError() {
        return onBackpressureDrop(new Consumer() { // from class: reactor.core.publisher.x
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Flux.i1(obj);
            }
        });
    }

    public final Flux<T> onBackpressureLatest() {
        return onAssembly(new FluxOnBackpressureLatest(this));
    }

    public final Flux<T> onErrorComplete() {
        return onAssembly(new FluxOnErrorReturn(this, null, null));
    }

    public final Flux<T> onErrorContinue(BiConsumer<Throwable, Object> biConsumer) {
        return subscriberContext(Context.of("reactor.onNextError.localStrategy", OnNextFailureStrategy.a(biConsumer)));
    }

    public final Flux<T> onErrorMap(final Function<? super Throwable, ? extends Throwable> function) {
        return onErrorResume(new Function() { // from class: reactor.core.publisher.g0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.j1(function, (Throwable) obj);
            }
        });
    }

    public final Flux<T> onErrorResume(Function<? super Throwable, ? extends Publisher<? extends T>> function) {
        return onAssembly(new FluxOnErrorResume(this, function));
    }

    public final Flux<T> onErrorReturn(T t) {
        Objects.requireNonNull(t, "fallbackValue must not be null");
        return onAssembly(new FluxOnErrorReturn(this, null, t));
    }

    public final Flux<T> onErrorStop() {
        return subscriberContext(Context.of("reactor.onNextError.localStrategy", OnNextFailureStrategy.stop()));
    }

    public final Flux<T> onTerminateDetach() {
        return new FluxDetach(this);
    }

    public final Flux<T> or(Publisher<? extends T> publisher) {
        FluxFirstWithSignal<T> fluxFirstWithSignalO1;
        return (!(this instanceof FluxFirstWithSignal) || (fluxFirstWithSignalO1 = ((FluxFirstWithSignal) this).O1(publisher)) == null) ? firstWithSignal(this, publisher) : fluxFirstWithSignalO1;
    }

    public final ParallelFlux<T> parallel() {
        return parallel(Schedulers.DEFAULT_POOL_SIZE);
    }

    public final ConnectableFlux<T> publish() {
        return publish(Queues.SMALL_BUFFER_SIZE);
    }

    @Deprecated
    public final Mono<T> publishNext() {
        return shareNext();
    }

    public final Flux<T> publishOn(Scheduler scheduler) {
        return publishOn(scheduler, Queues.SMALL_BUFFER_SIZE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Mono<T> reduce(BiFunction<T, T, T> biFunction) {
        return this instanceof Callable ? Mono.onAssembly(N1((Callable) this)) : Mono.onAssembly(new MonoReduce(this, biFunction));
    }

    public final <A> Mono<A> reduceWith(Supplier<A> supplier, BiFunction<A, ? super T, A> biFunction) {
        return Mono.onAssembly(new MonoReduceSeed(this, supplier, biFunction));
    }

    public final Flux<T> repeat() {
        return repeat(d);
    }

    public final Flux<T> repeatWhen(Function<Flux<Long>, ? extends Publisher<?>> function) {
        return onAssembly(new FluxRepeatWhen(this, function));
    }

    public final ConnectableFlux<T> replay() {
        return replay(Integer.MAX_VALUE);
    }

    public final Flux<T> retry() {
        return retry(Long.MAX_VALUE);
    }

    public final Flux<T> retryWhen(Retry retry) {
        return onAssembly(new FluxRetryWhen(this, retry));
    }

    public final Flux<T> sample(Duration duration) {
        return sample(interval(duration));
    }

    public final Flux<T> sampleFirst(final Duration duration) {
        return sampleFirst(new Function() { // from class: reactor.core.publisher.z0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.o1(duration, obj);
            }
        });
    }

    public final <U> Flux<T> sampleTimeout(Function<? super T, ? extends Publisher<U>> function) {
        return sampleTimeout(function, Queues.XS_BUFFER_SIZE);
    }

    public final Flux<T> scan(BiFunction<T, T, T> biFunction) {
        return onAssembly(new FluxScan(this, biFunction));
    }

    public final <A> Flux<A> scanWith(Supplier<A> supplier, BiFunction<A, ? super T, A> biFunction) {
        return onAssembly(new FluxScanSeed(this, supplier, biFunction));
    }

    public final Flux<T> share() {
        return onAssembly(new FluxRefCount(new FluxPublish(this, Queues.SMALL_BUFFER_SIZE, Queues.small(), true), 1));
    }

    public final Mono<T> shareNext() {
        return Mono.onAssembly(new NextProcessor(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Mono<T> single() {
        if (!(this instanceof Callable)) {
            return Mono.onAssembly(new MonoSingle(this));
        }
        if (!(this instanceof Fuseable.ScalarCallable)) {
            return Mono.onAssembly(new MonoSingleCallable((Callable) this));
        }
        try {
            T tCall = ((Fuseable.ScalarCallable) this).call();
            return tCall == null ? Mono.error(new NoSuchElementException("Source was a (constant) empty")) : Mono.just(tCall);
        } catch (Exception e3) {
            return Mono.error(Exceptions.unwrap(e3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Mono<T> singleOrEmpty() {
        return this instanceof Callable ? Mono.onAssembly(N1((Callable) this)) : Mono.onAssembly(new MonoSingle(this, null, true));
    }

    public final Flux<T> skip(long j) {
        return j == 0 ? this : onAssembly(new FluxSkip(this, j));
    }

    public final Flux<T> skipLast(int i) {
        return i == 0 ? this : onAssembly(new FluxSkipLast(this, i));
    }

    public final Flux<T> skipUntil(Predicate<? super T> predicate) {
        return onAssembly(new FluxSkipUntil(this, predicate));
    }

    public final Flux<T> skipUntilOther(Publisher<?> publisher) {
        return onAssembly(new FluxSkipUntilOther(this, publisher));
    }

    public final Flux<T> skipWhile(Predicate<? super T> predicate) {
        return onAssembly(new FluxSkipWhile(this, predicate));
    }

    public final Flux<T> sort() {
        return (Flux<T>) collectSortedList().flatMapIterable(I0());
    }

    public final Flux<T> startWith(Iterable<? extends T> iterable) {
        return startWith(fromIterable(iterable));
    }

    public final Disposable subscribe() {
        return subscribe(null, null, null);
    }

    @Override // reactor.core.CorePublisher
    public abstract void subscribe(CoreSubscriber<? super T> coreSubscriber);

    public final Flux<T> subscribeOn(Scheduler scheduler) {
        return subscribeOn(scheduler, true);
    }

    public final <E extends Subscriber<? super T>> E subscribeWith(E e3) {
        subscribe(e3);
        return e3;
    }

    @Deprecated
    public final Flux<T> subscriberContext(final Context context) {
        return subscriberContext(new Function() { // from class: reactor.core.publisher.m
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.r1(context, (Context) obj);
            }
        });
    }

    public final Flux<T> switchIfEmpty(Publisher<? extends T> publisher) {
        return onAssembly(new FluxSwitchIfEmpty(this, publisher));
    }

    public final <V> Flux<V> switchMap(Function<? super T, Publisher<? extends V>> function) {
        return switchMap(function, Queues.XS_BUFFER_SIZE);
    }

    public final <V> Flux<V> switchOnFirst(BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends V>> biFunction) {
        return switchOnFirst(biFunction, true);
    }

    public final Flux<T> tag(String str, String str2) {
        return FluxName.P1(this, str, str2);
    }

    public final Flux<T> take(long j) {
        return take(j, false);
    }

    public final Flux<T> takeLast(int i) {
        return i == 1 ? onAssembly(new FluxTakeLastOne(this)) : onAssembly(new FluxTakeLast(this, i));
    }

    public final Flux<T> takeUntil(Predicate<? super T> predicate) {
        return onAssembly(new FluxTakeUntil(this, predicate));
    }

    public final Flux<T> takeUntilOther(Publisher<?> publisher) {
        return onAssembly(new FluxTakeUntilOther(this, publisher));
    }

    public final Flux<T> takeWhile(Predicate<? super T> predicate) {
        return onAssembly(new FluxTakeWhile(this, predicate));
    }

    public final Mono<Void> then() {
        return Mono.onAssembly(new MonoIgnoreElements(this));
    }

    public final Mono<Void> thenEmpty(Publisher<Void> publisher) {
        return then(Mono.fromDirect(publisher));
    }

    public final <V> Flux<V> thenMany(Publisher<V> publisher) {
        return concat(ignoreElements(), publisher);
    }

    public final Flux<Timed<T>> timed() {
        return timed(Schedulers.parallel());
    }

    public final Flux<T> timeout(Duration duration) {
        return timeout(duration, (Publisher) null, Schedulers.parallel());
    }

    public final Flux<Tuple2<Long, T>> timestamp() {
        return timestamp(Schedulers.parallel());
    }

    public final Iterable<T> toIterable() {
        return toIterable(Queues.SMALL_BUFFER_SIZE);
    }

    public final Stream<T> toStream() {
        return toStream(Queues.SMALL_BUFFER_SIZE);
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public final <V> Flux<V> transform(Function<? super Flux<T>, ? extends Publisher<V>> function) {
        if (Hooks.n) {
            function = new ContextTrackingFunctionWrapper(function);
        }
        return onAssembly(from(function.apply(this)));
    }

    public final <V> Flux<V> transformDeferred(final Function<? super Flux<T>, ? extends Publisher<V>> function) {
        return defer(new Supplier() { // from class: reactor.core.publisher.e1
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.w1(function);
            }
        });
    }

    public final <V> Flux<V> transformDeferredContextual(final BiFunction<? super Flux<T>, ? super ContextView, ? extends Publisher<V>> biFunction) {
        return deferContextual(new Function() { // from class: reactor.core.publisher.l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.x1(biFunction, (ContextView) obj);
            }
        });
    }

    public final /* synthetic */ Publisher w1(Function function) {
        return Hooks.n ? new ContextTrackingFunctionWrapper(function).apply(this) : (Publisher) function.apply(this);
    }

    public final Flux<Flux<T>> window(int i) {
        return onAssembly(new FluxWindow(this, i, Queues.get(i)));
    }

    public final Flux<Flux<T>> windowTimeout(int i, Duration duration) {
        return windowTimeout(i, duration, Schedulers.parallel());
    }

    public final Flux<Flux<T>> windowUntil(Predicate<T> predicate) {
        return windowUntil(predicate, false);
    }

    public final <V> Flux<Flux<T>> windowUntilChanged() {
        return windowUntilChanged(I0());
    }

    public final <U, V> Flux<Flux<T>> windowWhen(Publisher<U> publisher, Function<? super U, ? extends Publisher<V>> function) {
        return onAssembly(new FluxWindowWhen(this, publisher, function, Queues.unbounded(Queues.XS_BUFFER_SIZE)));
    }

    public final Flux<Flux<T>> windowWhile(Predicate<T> predicate) {
        return windowWhile(predicate, Queues.SMALL_BUFFER_SIZE);
    }

    public final <U, R> Flux<R> withLatestFrom(Publisher<? extends U> publisher, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        return onAssembly(new FluxWithLatestFrom(this, publisher, biFunction));
    }

    public final /* synthetic */ Publisher x1(final BiFunction biFunction, final ContextView contextView) {
        return Hooks.n ? new ContextTrackingFunctionWrapper(new Function() { // from class: reactor.core.publisher.a1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.g1(biFunction, contextView, (Publisher) obj);
            }
        }, biFunction.toString()).apply(this) : (Publisher) biFunction.apply(this, contextView);
    }

    public final <T2> Flux<Tuple2<T, T2>> zipWith(Publisher<? extends T2> publisher) {
        return (Flux<Tuple2<T, T2>>) zipWith(publisher, L1());
    }

    public final <T2> Flux<Tuple2<T, T2>> zipWithIterable(Iterable<? extends T2> iterable) {
        return (Flux<Tuple2<T, T2>>) zipWithIterable(iterable, L1());
    }

    @SafeVarargs
    public static <T, V> Flux<V> combineLatest(final Function<Object[], V> function, int i, Publisher<? extends T>... publisherArr) {
        if (publisherArr.length == 0) {
            return empty();
        }
        if (publisherArr.length != 1) {
            return onAssembly(new FluxCombineLatest(publisherArr, function, (Supplier<? extends Queue<FluxCombineLatest.SourceAndArray>>) Queues.get(i), i));
        }
        Publisher<? extends T> publisher = publisherArr[0];
        return publisher instanceof Fuseable ? onAssembly(new FluxMapFuseable(from(publisher), new Function() { // from class: reactor.core.publisher.j0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.S0(function, obj);
            }
        })) : onAssembly(new FluxMap(from(publisher), new Function() { // from class: reactor.core.publisher.l0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.T0(function, obj);
            }
        }));
    }

    public static <T> Flux<T> concat(Publisher<? extends Publisher<? extends T>> publisher) {
        return concat(publisher, Queues.XS_BUFFER_SIZE);
    }

    public static <T> Flux<T> concatDelayError(Publisher<? extends Publisher<? extends T>> publisher, int i) {
        return from(publisher).concatMapDelayError(I0(), i);
    }

    public static <T> Flux<T> create(Consumer<? super FluxSink<T>> consumer, FluxSink.OverflowStrategy overflowStrategy) {
        return onAssembly(new FluxCreate(consumer, overflowStrategy, FluxCreate.CreateMode.PUSH_PULL));
    }

    public static <T> Flux<T> error(Supplier<? extends Throwable> supplier) {
        return onAssembly(new FluxErrorSupplied(supplier));
    }

    @Deprecated
    public static <I> Flux<I> first(Iterable<? extends Publisher<? extends I>> iterable) {
        return firstWithSignal(iterable);
    }

    public static <I> Flux<I> firstWithSignal(Iterable<? extends Publisher<? extends I>> iterable) {
        return onAssembly(new FluxFirstWithSignal(iterable));
    }

    @SafeVarargs
    public static <I> Flux<I> firstWithValue(Publisher<? extends I> publisher, Publisher<? extends I>... publisherArr) {
        FluxFirstWithValue<T> fluxFirstWithValueO1;
        return (!(publisher instanceof FluxFirstWithValue) || (fluxFirstWithValueO1 = ((FluxFirstWithValue) publisher).O1(publisherArr)) == null) ? onAssembly(new FluxFirstWithValue(publisher, publisherArr)) : fluxFirstWithValueO1;
    }

    public static Flux<Long> interval(Duration duration, Duration duration2) {
        return interval(duration, duration2, Schedulers.parallel());
    }

    public static <T> Flux<T> just(T t) {
        return onAssembly(new FluxJust(t));
    }

    public static <T> Flux<T> merge(Publisher<? extends Publisher<? extends T>> publisher, int i) {
        return merge(publisher, i, Queues.XS_BUFFER_SIZE);
    }

    @SafeVarargs
    public static <T> Flux<T> mergeComparing(Comparator<? super T> comparator, Publisher<? extends T>... publisherArr) {
        return mergeComparing(Queues.SMALL_BUFFER_SIZE, comparator, publisherArr);
    }

    @SafeVarargs
    @Deprecated
    public static <T> Flux<T> mergeOrdered(Comparator<? super T> comparator, Publisher<? extends T>... publisherArr) {
        return mergeOrdered(Queues.SMALL_BUFFER_SIZE, comparator, publisherArr);
    }

    @SafeVarargs
    public static <T> Flux<T> mergePriority(Comparator<? super T> comparator, Publisher<? extends T>... publisherArr) {
        return mergePriority(Queues.SMALL_BUFFER_SIZE, comparator, publisherArr);
    }

    public static <T> Flux<T> mergeSequential(Publisher<? extends Publisher<? extends T>> publisher, int i, int i2) {
        return I1(publisher, false, i, i2);
    }

    @SafeVarargs
    public static <I> Flux<I> mergeSequentialDelayError(int i, Publisher<? extends I>... publisherArr) {
        return G1(i, true, publisherArr);
    }

    public static <T> Flux<T> push(Consumer<? super FluxSink<T>> consumer, FluxSink.OverflowStrategy overflowStrategy) {
        return onAssembly(new FluxCreate(consumer, overflowStrategy, FluxCreate.CreateMode.PUSH_ONLY));
    }

    @Deprecated
    public static <T> Flux<T> switchOnNext(Publisher<? extends Publisher<? extends T>> publisher, int i) {
        return i == 0 ? onAssembly(new FluxSwitchMapNoPrefetch(from(publisher), I0())) : onAssembly(new FluxSwitchMap(from(publisher), I0(), Queues.unbounded(i), i));
    }

    public static <T, D> Flux<T> using(Callable<? extends D> callable, Function<? super D, ? extends Publisher<? extends T>> function, Consumer<? super D> consumer, boolean z) {
        return onAssembly(new FluxUsing(callable, function, consumer, z));
    }

    public static <T, D> Flux<T> usingWhen(Publisher<D> publisher, Function<? super D, ? extends Publisher<? extends T>> function, Function<? super D, ? extends Publisher<?>> function2, BiFunction<? super D, ? super Throwable, ? extends Publisher<?>> biFunction, Function<? super D, ? extends Publisher<?>> function3) {
        return onAssembly(new FluxUsingWhen(publisher, function, function2, biFunction, function3));
    }

    public final Flux<List<T>> buffer(int i) {
        return (Flux<List<T>>) buffer(i, E1());
    }

    public final <C extends Collection<? super T>> Flux<C> bufferTimeout(int i, Duration duration, Supplier<C> supplier) {
        return bufferTimeout(i, duration, Schedulers.parallel(), supplier);
    }

    public final <V> Flux<List<T>> bufferUntilChanged(Function<? super T, ? extends V> function) {
        return bufferUntilChanged(function, E0());
    }

    public final <U, V, C extends Collection<? super T>> Flux<C> bufferWhen(Publisher<U> publisher, Function<? super U, ? extends Publisher<V>> function, Supplier<C> supplier) {
        return onAssembly(new FluxBufferWhen(this, publisher, function, supplier, Queues.unbounded(Queues.XS_BUFFER_SIZE)));
    }

    public final Flux<T> cache(int i) {
        return replay(i).autoConnect();
    }

    public final Flux<T> checkpoint(String str) {
        Objects.requireNonNull(str);
        return checkpoint(str, false);
    }

    public final <R, A> Mono<R> collect(Collector<? super T, A, ? extends R> collector) {
        return Mono.onAssembly(new MonoStreamCollector(this, collector));
    }

    public final <K, V> Mono<Map<K, V>> collectMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return collectMap(function, function2, new Supplier() { // from class: reactor.core.publisher.c1
            @Override // java.util.function.Supplier
            public final Object get() {
                return Flux.N0();
            }
        });
    }

    public final <K, V> Mono<Map<K, Collection<V>>> collectMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return collectMultimap(function, function2, new Supplier() { // from class: reactor.core.publisher.f1
            @Override // java.util.function.Supplier
            public final Object get() {
                return Flux.P0();
            }
        });
    }

    public final Mono<List<T>> collectSortedList(@Nullable final Comparator<? super T> comparator) {
        return collectList().doOnNext(new Consumer() { // from class: reactor.core.publisher.v
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((List) obj).sort(comparator);
            }
        });
    }

    public final <V> Flux<V> concatMap(Function<? super T, ? extends Publisher<? extends V>> function, int i) {
        return i == 0 ? onAssembly(new FluxConcatMapNoPrefetch(this, function, FluxConcatMap.ErrorMode.IMMEDIATE)) : onAssembly(new FluxConcatMap(this, function, Queues.get(i), i, FluxConcatMap.ErrorMode.IMMEDIATE));
    }

    public final <V> Flux<V> concatMapDelayError(Function<? super T, ? extends Publisher<? extends V>> function, int i) {
        return concatMapDelayError(function, true, i);
    }

    public final <R> Flux<R> concatMapIterable(Function<? super T, ? extends Iterable<? extends R>> function, int i) {
        return onAssembly(new FluxFlattenIterable(this, function, i, Queues.get(i)));
    }

    public final Flux<T> contextWrite(Function<Context, Context> function) {
        return onAssembly(new FluxContextWrite(this, function));
    }

    public final Flux<T> delayElements(final Duration duration, final Scheduler scheduler) {
        return delayUntil(new Function() { // from class: reactor.core.publisher.d1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.X0(duration, scheduler, obj);
            }
        });
    }

    public final Flux<T> delaySequence(Duration duration, Scheduler scheduler) {
        return onAssembly(new FluxDelaySequence(this, duration, scheduler));
    }

    public final Flux<T> delaySubscription(Duration duration, Scheduler scheduler) {
        return delaySubscription(Mono.delay(duration, scheduler));
    }

    public final <V> Flux<T> distinct(Function<? super T, ? extends V> function) {
        return distinct(function, H0());
    }

    public final <V> Flux<T> distinctUntilChanged(Function<? super T, ? extends V> function) {
        return distinctUntilChanged(function, E0());
    }

    public final Flux<Tuple2<Long, T>> elapsed(Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler");
        return onAssembly(new FluxElapsed(this, scheduler));
    }

    public final Mono<T> elementAt(int i, T t) {
        return Mono.onAssembly(new MonoElementAt(this, i, t));
    }

    public final Flux<T> expand(Function<? super T, ? extends Publisher<? extends T>> function) {
        return expand(function, Queues.SMALL_BUFFER_SIZE);
    }

    public final Flux<T> expandDeep(Function<? super T, ? extends Publisher<? extends T>> function) {
        return expandDeep(function, Queues.SMALL_BUFFER_SIZE);
    }

    public final Flux<T> filterWhen(Function<? super T, ? extends Publisher<Boolean>> function, int i) {
        return onAssembly(new FluxFilterWhen(this, function, i));
    }

    public final <V> Flux<V> flatMap(Function<? super T, ? extends Publisher<? extends V>> function, int i) {
        return flatMap(function, i, Queues.XS_BUFFER_SIZE);
    }

    public final <R> Flux<R> flatMapIterable(Function<? super T, ? extends Iterable<? extends R>> function, int i) {
        return onAssembly(new FluxFlattenIterable(this, function, i, Queues.get(i)));
    }

    public final <R> Flux<R> flatMapSequential(Function<? super T, ? extends Publisher<? extends R>> function, int i) {
        return flatMapSequential(function, i, Queues.XS_BUFFER_SIZE);
    }

    public final <K> Flux<GroupedFlux<K, T>> groupBy(Function<? super T, ? extends K> function, int i) {
        return (Flux<GroupedFlux<K, T>>) groupBy(function, I0(), i);
    }

    public final <I> Flux<I> index(BiFunction<? super Long, ? super T, ? extends I> biFunction) {
        return this instanceof Fuseable ? onAssembly(new FluxIndexFuseable(this, biFunction)) : onAssembly(new FluxIndex(this, biFunction));
    }

    public final Flux<T> limitRate(int i, int i2) {
        return onAssembly(J1(Schedulers.immediate(), true, i, i2));
    }

    public final Flux<T> log(String str) {
        return log(str, Level.INFO, new SignalType[0]);
    }

    public final Flux<T> onBackpressureBuffer(int i) {
        return onAssembly(new FluxOnBackpressureBuffer(this, i, false, null));
    }

    public final Flux<T> onBackpressureDrop(Consumer<? super T> consumer) {
        return onAssembly(new FluxOnBackpressureDrop(this, consumer));
    }

    public final Flux<T> onErrorComplete(Class<? extends Throwable> cls) {
        Objects.requireNonNull(cls, "type must not be null");
        return onErrorComplete(new g1(cls));
    }

    public final <E extends Throwable> Flux<T> onErrorMap(Class<E> cls, Function<? super E, ? extends Throwable> function) {
        cls.getClass();
        return onErrorMap(new g1(cls), function);
    }

    public final <E extends Throwable> Flux<T> onErrorResume(Class<E> cls, Function<? super E, ? extends Publisher<? extends T>> function) {
        Objects.requireNonNull(cls, "type");
        return onErrorResume(new g1(cls), function);
    }

    public final ParallelFlux<T> parallel(int i) {
        return parallel(i, Queues.SMALL_BUFFER_SIZE);
    }

    public final ConnectableFlux<T> publish(int i) {
        return onAssembly((ConnectableFlux) new FluxPublish(this, i, Queues.get(i), true));
    }

    public final Flux<T> publishOn(Scheduler scheduler, int i) {
        return publishOn(scheduler, true, i);
    }

    public final Flux<T> repeat(BooleanSupplier booleanSupplier) {
        return onAssembly(new FluxRepeatPredicate(this, booleanSupplier));
    }

    public final ConnectableFlux<T> replay(int i) {
        if (i != 0) {
            return onAssembly((ConnectableFlux) new FluxReplay(this, i, 0L, null));
        }
        int i2 = Queues.SMALL_BUFFER_SIZE;
        return onAssembly((ConnectableFlux) new FluxPublish(this, i2, Queues.get(i2), false));
    }

    public final Flux<T> retry(long j) {
        return onAssembly(new FluxRetry(this, j));
    }

    public final <U> Flux<T> sample(Publisher<U> publisher) {
        return onAssembly(new FluxSample(this, publisher));
    }

    public final <U> Flux<T> sampleFirst(Function<? super T, ? extends Publisher<U>> function) {
        return onAssembly(new FluxSampleFirst(this, function));
    }

    public final <U> Flux<T> sampleTimeout(Function<? super T, ? extends Publisher<U>> function, int i) {
        return onAssembly(new FluxSampleTimeout(this, function, Queues.get(i)));
    }

    public final <A> Flux<A> scan(final A a2, BiFunction<A, ? super T, A> biFunction) {
        Objects.requireNonNull(a2, "seed");
        return scanWith(new Supplier() { // from class: reactor.core.publisher.k0
            @Override // java.util.function.Supplier
            public final Object get() {
                return Flux.p1(a2);
            }
        }, biFunction);
    }

    public final Flux<T> skip(Duration duration) {
        return skip(duration, Schedulers.parallel());
    }

    public final Flux<T> sort(Comparator<? super T> comparator) {
        return (Flux<T>) collectSortedList(comparator).flatMapIterable(I0());
    }

    @SafeVarargs
    public final Flux<T> startWith(T... tArr) {
        return startWith(just((Object[]) tArr));
    }

    public final Disposable subscribe(Consumer<? super T> consumer) {
        Objects.requireNonNull(consumer, "consumer");
        return subscribe(consumer, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Flux<T> subscribeOn(Scheduler scheduler, boolean z) {
        if (!(this instanceof Callable)) {
            return onAssembly(new FluxSubscribeOn(this, scheduler, z));
        }
        if (this instanceof Fuseable.ScalarCallable) {
            try {
                return onAssembly(new FluxSubscribeOnValue(((Fuseable.ScalarCallable) this).call(), scheduler));
            } catch (Exception unused) {
            }
        }
        return onAssembly(new FluxSubscribeOnCallable((Callable) this, scheduler));
    }

    @Deprecated
    public final Flux<T> subscriberContext(Function<Context, Context> function) {
        return contextWrite(function);
    }

    @Deprecated
    public final <V> Flux<V> switchMap(Function<? super T, Publisher<? extends V>> function, int i) {
        return i == 0 ? onAssembly(new FluxSwitchMapNoPrefetch(this, function)) : onAssembly(new FluxSwitchMap(this, function, Queues.unbounded(i), i));
    }

    public final <V> Flux<V> switchOnFirst(BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends V>> biFunction, boolean z) {
        return onAssembly(new FluxSwitchOnFirst(this, biFunction, z));
    }

    public final Flux<T> take(long j, boolean z) {
        if (z) {
            return onAssembly(new FluxLimitRequest(this, j));
        }
        return this instanceof Fuseable ? onAssembly(new FluxTakeFuseable(this, j)) : onAssembly(new FluxTake(this, j));
    }

    public final Flux<Timed<T>> timed(Scheduler scheduler) {
        return onAssembly(new FluxTimed(this, scheduler));
    }

    public final Flux<T> timeout(Duration duration, @Nullable Publisher<? extends T> publisher) {
        return timeout(duration, publisher, Schedulers.parallel());
    }

    public final Flux<Tuple2<Long, T>> timestamp(final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler");
        return (Flux<Tuple2<Long, T>>) map(new Function() { // from class: reactor.core.publisher.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.u1(scheduler, obj);
            }
        });
    }

    public final Iterable<T> toIterable(int i) {
        return toIterable(i, null);
    }

    public final Stream<T> toStream(int i) {
        return new BlockingIterable(this, i, Queues.get(i)).stream();
    }

    public final Flux<Flux<T>> window(int i, int i2) {
        int i3 = Queues.XS_BUFFER_SIZE;
        return onAssembly(new FluxWindow(this, i, i2, Queues.unbounded(i3), Queues.unbounded(i3)));
    }

    public final Flux<Flux<T>> windowTimeout(int i, Duration duration, boolean z) {
        return windowTimeout(i, duration, Schedulers.parallel(), z);
    }

    public final Flux<Flux<T>> windowUntil(Predicate<T> predicate, boolean z) {
        return windowUntil(predicate, z, Queues.SMALL_BUFFER_SIZE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <V> Flux<Flux<T>> windowUntilChanged(Function<? super T, ? super V> function) {
        return windowUntilChanged(function, E0());
    }

    public final Flux<Flux<T>> windowWhile(Predicate<T> predicate, int i) {
        return onAssembly(new FluxWindowPredicate(this, Queues.unbounded(i), Queues.unbounded(i), i, predicate, FluxBufferPredicate.Mode.WHILE));
    }

    public final <T2, V> Flux<V> zipWith(Publisher<? extends T2> publisher, BiFunction<? super T, ? super T2, ? extends V> biFunction) {
        FluxZip fluxZipR1;
        return (!(this instanceof FluxZip) || (fluxZipR1 = ((FluxZip) this).R1(publisher, biFunction)) == null) ? zip(this, publisher, biFunction) : fluxZipR1;
    }

    public final <T2, V> Flux<V> zipWithIterable(Iterable<? extends T2> iterable, BiFunction<? super T, ? super T2, ? extends V> biFunction) {
        return onAssembly(new FluxZipIterable(this, iterable, biFunction));
    }

    public static <T> Flux<T> concat(Publisher<? extends Publisher<? extends T>> publisher, int i) {
        return from(publisher).concatMap(I0(), i);
    }

    public static <T> Flux<T> concatDelayError(Publisher<? extends Publisher<? extends T>> publisher, boolean z, int i) {
        return from(publisher).concatMapDelayError(I0(), z, i);
    }

    public static <O> Flux<O> error(Throwable th, boolean z) {
        if (z) {
            return onAssembly(new FluxErrorOnRequest(th));
        }
        return onAssembly(new FluxError(th));
    }

    public static <T> Flux<T> fromStream(Supplier<Stream<? extends T>> supplier) {
        return onAssembly(new FluxStream(supplier));
    }

    public static <T, S> Flux<T> generate(Callable<S> callable, BiFunction<S, SynchronousSink<T>, S> biFunction) {
        return onAssembly(new FluxGenerate(callable, biFunction));
    }

    public static Flux<Long> interval(Duration duration, Scheduler scheduler) {
        return interval(duration, duration, scheduler);
    }

    public static <T> Flux<T> merge(Publisher<? extends Publisher<? extends T>> publisher, int i, int i2) {
        return onAssembly(new FluxFlatMap(from(publisher), I0(), false, i, Queues.get(i), i2, Queues.get(i2)));
    }

    @SafeVarargs
    public static <T> Flux<T> mergeComparing(int i, Comparator<? super T> comparator, Publisher<? extends T>... publisherArr) {
        if (publisherArr.length == 0) {
            return empty();
        }
        if (publisherArr.length == 1) {
            return from(publisherArr[0]);
        }
        return onAssembly(new FluxMergeComparing(i, comparator, false, true, publisherArr));
    }

    @SafeVarargs
    @Deprecated
    public static <T> Flux<T> mergeOrdered(int i, Comparator<? super T> comparator, Publisher<? extends T>... publisherArr) {
        if (publisherArr.length == 0) {
            return empty();
        }
        if (publisherArr.length == 1) {
            return from(publisherArr[0]);
        }
        return onAssembly(new FluxMergeComparing(i, comparator, true, true, publisherArr));
    }

    @SafeVarargs
    public static <T> Flux<T> mergePriority(int i, Comparator<? super T> comparator, Publisher<? extends T>... publisherArr) {
        if (publisherArr.length == 0) {
            return empty();
        }
        if (publisherArr.length == 1) {
            return from(publisherArr[0]);
        }
        return onAssembly(new FluxMergeComparing(i, comparator, false, false, publisherArr));
    }

    @SafeVarargs
    public static <I> Flux<I> mergeSequential(Publisher<? extends I>... publisherArr) {
        return G1(Queues.XS_BUFFER_SIZE, false, publisherArr);
    }

    public static <I> Flux<I> mergeSequentialDelayError(Iterable<? extends Publisher<? extends I>> iterable, int i, int i2) {
        return H1(iterable, true, i, i2);
    }

    public final <C extends Collection<? super T>> Flux<C> buffer(int i, Supplier<C> supplier) {
        return onAssembly(new FluxBuffer(this, i, supplier));
    }

    public final Flux<List<T>> bufferTimeout(int i, Duration duration, Scheduler scheduler) {
        return (Flux<List<T>>) bufferTimeout(i, duration, scheduler, E1());
    }

    public final <V> Flux<List<T>> bufferUntilChanged(final Function<? super T, ? extends V> function, final BiPredicate<? super V, ? super V> biPredicate) {
        return defer(new Supplier() { // from class: reactor.core.publisher.r
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.K0(function, biPredicate);
            }
        });
    }

    public final Flux<T> cache(Duration duration) {
        return cache(duration, Schedulers.parallel());
    }

    public final Flux<T> checkpoint(@Nullable String str, boolean z) {
        FluxOnAssembly.AssemblySnapshot checkpointHeavySnapshot;
        if (!z) {
            checkpointHeavySnapshot = new FluxOnAssembly.CheckpointLightSnapshot(str);
        } else {
            checkpointHeavySnapshot = new FluxOnAssembly.CheckpointHeavySnapshot(str, Traces.b.get());
        }
        return new FluxOnAssembly(this, checkpointHeavySnapshot);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K, V> Mono<Map<K, V>> collectMap(final Function<? super T, ? extends K> function, final Function<? super T, ? extends V> function2, Supplier<Map<K, V>> supplier) {
        Objects.requireNonNull(function, "Key extractor is null");
        Objects.requireNonNull(function2, "Value extractor is null");
        Objects.requireNonNull(supplier, "Map supplier is null");
        return (Mono<Map<K, V>>) collect(supplier, new BiConsumer() { // from class: reactor.core.publisher.n0
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Flux.O0(function, function2, (Map) obj, obj2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K, V> Mono<Map<K, Collection<V>>> collectMultimap(final Function<? super T, ? extends K> function, final Function<? super T, ? extends V> function2, Supplier<Map<K, Collection<V>>> supplier) {
        Objects.requireNonNull(function, "Key extractor is null");
        Objects.requireNonNull(function2, "Value extractor is null");
        Objects.requireNonNull(supplier, "Map supplier is null");
        return (Mono<Map<K, Collection<V>>>) collect(supplier, new BiConsumer() { // from class: reactor.core.publisher.r0
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Flux.Q0(function, function2, (Map) obj, obj2);
            }
        });
    }

    public final <V> Flux<V> concatMapDelayError(Function<? super T, ? extends Publisher<? extends V>> function, boolean z, int i) {
        FluxConcatMap.ErrorMode errorMode = z ? FluxConcatMap.ErrorMode.END : FluxConcatMap.ErrorMode.BOUNDARY;
        if (i == 0) {
            return onAssembly(new FluxConcatMapNoPrefetch(this, function, errorMode));
        }
        return onAssembly(new FluxConcatMap(this, function, Queues.get(i), i, errorMode));
    }

    public final <U> Flux<T> delaySubscription(Publisher<U> publisher) {
        return onAssembly(new FluxDelaySubscription(this, publisher));
    }

    public final <V, C extends Collection<? super V>> Flux<T> distinct(Function<? super T, ? extends V> function, Supplier<C> supplier) {
        return distinct(function, supplier, new BiPredicate() { // from class: reactor.core.publisher.h0
            @Override // java.util.function.BiPredicate
            public final boolean test(Object obj, Object obj2) {
                return ((Collection) obj).add(obj2);
            }
        }, new Consumer() { // from class: reactor.core.publisher.i0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((Collection) obj).clear();
            }
        });
    }

    public final <V> Flux<T> distinctUntilChanged(Function<? super T, ? extends V> function, BiPredicate<? super V, ? super V> biPredicate) {
        return onAssembly(new FluxDistinctUntilChanged(this, function, biPredicate));
    }

    public final <E extends Throwable> Flux<T> doOnError(Class<E> cls, Consumer<? super E> consumer) {
        Objects.requireNonNull(cls, "type");
        return doOnError(new g1(cls), consumer);
    }

    public final <V> Flux<V> flatMap(Function<? super T, ? extends Publisher<? extends V>> function, int i, int i2) {
        return F0(function, false, i, i2);
    }

    public final <R> Flux<R> flatMapSequential(Function<? super T, ? extends Publisher<? extends R>> function, int i, int i2) {
        return G0(function, false, i, i2);
    }

    public final <K, V> Flux<GroupedFlux<K, V>> groupBy(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return groupBy(function, function2, Queues.SMALL_BUFFER_SIZE);
    }

    public final Flux<T> log(@Nullable String str, Level level, SignalType... signalTypeArr) {
        return log(str, level, false, signalTypeArr);
    }

    public final Flux<T> onBackpressureBuffer(int i, Consumer<? super T> consumer) {
        Objects.requireNonNull(consumer, "onOverflow");
        return onAssembly(new FluxOnBackpressureBuffer(this, i, false, consumer));
    }

    public final Flux<T> onErrorMap(Predicate<? super Throwable> predicate, final Function<? super Throwable, ? extends Throwable> function) {
        return onErrorResume(predicate, new Function() { // from class: reactor.core.publisher.s0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.k1(function, (Throwable) obj);
            }
        });
    }

    public final <E extends Throwable> Flux<T> onErrorReturn(Class<E> cls, T t) {
        Objects.requireNonNull(cls, "type must not be null");
        return onErrorReturn(new g1(cls), t);
    }

    public final ParallelFlux<T> parallel(int i, int i2) {
        return ParallelFlux.from(this, i, i2, Queues.get(i2));
    }

    public final Flux<T> publishOn(Scheduler scheduler, boolean z, int i) {
        return J1(scheduler, z, i, i);
    }

    public final Flux<T> repeat(long j) {
        return j == 0 ? this : onAssembly(new FluxRepeat(this, j));
    }

    public final Flux<T> skip(Duration duration, Scheduler scheduler) {
        return !duration.isZero() ? skipUntilOther(Mono.delay(duration, scheduler)) : this;
    }

    public final Flux<T> startWith(Publisher<? extends T> publisher) {
        return this instanceof FluxConcatArray ? ((FluxConcatArray) this).Q1(publisher) : concat(publisher, this);
    }

    public final <V> Mono<V> then(Mono<V> mono) {
        return Mono.onAssembly(new MonoIgnoreThen(new Publisher[]{this}, mono));
    }

    public final Flux<T> timeout(Duration duration, Scheduler scheduler) {
        return timeout(duration, (Publisher) null, scheduler);
    }

    public final Iterable<T> toIterable(int i, @Nullable final Supplier<Queue<T>> supplier) {
        Supplier supplier2;
        if (supplier == null) {
            supplier2 = Queues.get(i);
        } else {
            supplier2 = new Supplier() { // from class: reactor.core.publisher.u0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return Flux.v1(supplier);
                }
            };
        }
        return new BlockingIterable(this, i, supplier2);
    }

    public final Flux<Flux<T>> windowTimeout(int i, Duration duration, Scheduler scheduler) {
        return windowTimeout(i, duration, scheduler, false);
    }

    public final Flux<Flux<T>> windowUntil(Predicate<T> predicate, boolean z, int i) {
        return onAssembly(new FluxWindowPredicate(this, Queues.unbounded(i), Queues.unbounded(i), i, predicate, z ? FluxBufferPredicate.Mode.UNTIL_CUT_BEFORE : FluxBufferPredicate.Mode.UNTIL));
    }

    public final <V> Flux<Flux<T>> windowUntilChanged(final Function<? super T, ? extends V> function, final BiPredicate<? super V, ? super V> biPredicate) {
        return defer(new Supplier() { // from class: reactor.core.publisher.x0
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.A1(function, biPredicate);
            }
        });
    }

    @SafeVarargs
    public static <T> Flux<T> concat(Publisher<? extends T>... publisherArr) {
        return onAssembly(new FluxConcatArray(false, publisherArr));
    }

    @SafeVarargs
    public static <T> Flux<T> concatDelayError(Publisher<? extends T>... publisherArr) {
        return onAssembly(new FluxConcatArray(true, publisherArr));
    }

    public static <T, S> Flux<T> generate(Callable<S> callable, BiFunction<S, SynchronousSink<T>, S> biFunction, Consumer<? super S> consumer) {
        return onAssembly(new FluxGenerate(callable, biFunction, consumer));
    }

    public static Flux<Long> interval(Duration duration, Duration duration2, Scheduler scheduler) {
        return onAssembly(new FluxInterval(duration.toNanos(), duration2.toNanos(), TimeUnit.NANOSECONDS, scheduler));
    }

    @SafeVarargs
    public static <I> Flux<I> mergeSequential(int i, Publisher<? extends I>... publisherArr) {
        return G1(i, false, publisherArr);
    }

    public static <T1, T2> Flux<Tuple2<T1, T2>> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2) {
        return zip(publisher, publisher2, L1());
    }

    @Nullable
    public final T blockFirst(Duration duration) {
        BlockingFirstSubscriber blockingFirstSubscriber = new BlockingFirstSubscriber();
        subscribe((Subscriber) blockingFirstSubscriber);
        return blockingFirstSubscriber.u(duration.toNanos(), TimeUnit.NANOSECONDS);
    }

    @Nullable
    public final T blockLast(Duration duration) {
        BlockingLastSubscriber blockingLastSubscriber = new BlockingLastSubscriber();
        subscribe((Subscriber) blockingLastSubscriber);
        return blockingLastSubscriber.u(duration.toNanos(), TimeUnit.NANOSECONDS);
    }

    public final Flux<List<T>> buffer(int i, int i2) {
        return (Flux<List<T>>) buffer(i, i2, E1());
    }

    public final <C extends Collection<? super T>> Flux<C> bufferTimeout(int i, Duration duration, Scheduler scheduler, Supplier<C> supplier) {
        return onAssembly(new FluxBufferTimeout(this, i, duration.toNanos(), TimeUnit.NANOSECONDS, scheduler, supplier));
    }

    public final Flux<List<T>> bufferUntil(Predicate<? super T> predicate, boolean z) {
        return onAssembly(new FluxBufferPredicate(this, predicate, E1(), z ? FluxBufferPredicate.Mode.UNTIL_CUT_BEFORE : FluxBufferPredicate.Mode.UNTIL));
    }

    public final Flux<T> cache(Duration duration, Scheduler scheduler) {
        return cache(Integer.MAX_VALUE, duration, scheduler);
    }

    public final <V, C> Flux<T> distinct(Function<? super T, ? extends V> function, Supplier<C> supplier, BiPredicate<C, V> biPredicate, Consumer<C> consumer) {
        if (this instanceof Fuseable) {
            return onAssembly(new FluxDistinctFuseable(this, function, supplier, biPredicate, consumer));
        }
        return onAssembly(new FluxDistinct(this, function, supplier, biPredicate, consumer));
    }

    public final <R> Flux<R> flatMap(@Nullable Function<? super T, ? extends Publisher<? extends R>> function, @Nullable Function<? super Throwable, ? extends Publisher<? extends R>> function2, @Nullable Supplier<? extends Publisher<? extends R>> supplier) {
        FluxMapSignal fluxMapSignal = new FluxMapSignal(this, function, function2, supplier);
        Function functionI0 = I0();
        int i = Queues.XS_BUFFER_SIZE;
        return onAssembly(new FluxFlatMap(fluxMapSignal, functionI0, false, i, Queues.xs(), i, Queues.xs()));
    }

    public final <K, V> Flux<GroupedFlux<K, V>> groupBy(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, int i) {
        return onAssembly(new FluxGroupBy(this, function, function2, Queues.unbounded(i), Queues.unbounded(i), i));
    }

    public final Flux<T> log(@Nullable String str, Level level, boolean z, SignalType... signalTypeArr) {
        SignalLogger signalLogger = new SignalLogger(this, str, level, z, signalTypeArr);
        if (this instanceof Fuseable) {
            return onAssembly(new FluxLogFuseable(this, signalLogger));
        }
        return onAssembly(new FluxLog(this, signalLogger));
    }

    public final Flux<T> onErrorComplete(Predicate<? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate must not be null");
        return onAssembly(new FluxOnErrorReturn(this, predicate, null));
    }

    public final <E extends Throwable> Flux<T> onErrorContinue(Class<E> cls, BiConsumer<Throwable, Object> biConsumer) {
        cls.getClass();
        return onErrorContinue(new g1(cls), biConsumer);
    }

    public final Flux<T> onErrorResume(final Predicate<? super Throwable> predicate, final Function<? super Throwable, ? extends Publisher<? extends T>> function) {
        Objects.requireNonNull(predicate, "predicate");
        return onErrorResume(new Function() { // from class: reactor.core.publisher.b0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.l1(predicate, function, (Throwable) obj);
            }
        });
    }

    public final Flux<T> repeat(final long j, final BooleanSupplier booleanSupplier) {
        if (j >= 0) {
            return j == 0 ? this : defer(new Supplier() { // from class: reactor.core.publisher.q
                @Override // java.util.function.Supplier
                public final Object get() {
                    return this.a.n1(booleanSupplier, j);
                }
            });
        }
        throw new IllegalArgumentException("numRepeat >= 0 required");
    }

    public final Disposable subscribe(@Nullable Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
        Objects.requireNonNull(consumer2, "errorConsumer");
        return subscribe(consumer, consumer2, null);
    }

    public final Flux<T> timeout(Duration duration, @Nullable Publisher<? extends T> publisher, Scheduler scheduler) {
        final Mono<Long> monoOnErrorReturn = Mono.delay(duration, scheduler).onErrorReturn(0L);
        Function<? super T, ? extends Publisher<V>> function = new Function() { // from class: reactor.core.publisher.v0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.s1(monoOnErrorReturn, obj);
            }
        };
        if (publisher == null) {
            return K1(monoOnErrorReturn, function, duration.toMillis() + "ms");
        }
        return timeout(monoOnErrorReturn, function, publisher);
    }

    public final Flux<Flux<T>> windowTimeout(int i, Duration duration, Scheduler scheduler, boolean z) {
        return onAssembly(new FluxWindowTimeout(this, i, duration.toNanos(), TimeUnit.NANOSECONDS, scheduler, z));
    }

    public static <I> Flux<I> mergeSequential(Iterable<? extends Publisher<? extends I>> iterable) {
        return H1(iterable, false, Queues.SMALL_BUFFER_SIZE, Queues.XS_BUFFER_SIZE);
    }

    public static <T1, T2, T3> Flux<Tuple3<T1, T2, T3>> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3) {
        return zip(Tuples.fn3(), publisher, publisher2, publisher3);
    }

    public final <C extends Collection<? super T>> Flux<C> buffer(int i, int i2, Supplier<C> supplier) {
        return onAssembly(new FluxBuffer(this, i, i2, supplier));
    }

    public final Flux<T> cache(int i, Duration duration) {
        return cache(i, duration, Schedulers.parallel());
    }

    public final Flux<T> doOnError(final Predicate<? super Throwable> predicate, final Consumer<? super Throwable> consumer) {
        Objects.requireNonNull(predicate, "predicate");
        return doOnError(new Consumer() { // from class: reactor.core.publisher.o0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Flux.Z0(predicate, consumer, (Throwable) obj);
            }
        });
    }

    public final Flux<T> onBackpressureBuffer(int i, BufferOverflowStrategy bufferOverflowStrategy) {
        Objects.requireNonNull(bufferOverflowStrategy, "bufferOverflowStrategy");
        return onAssembly(new FluxOnBackpressureBufferStrategy(this, i, null, bufferOverflowStrategy));
    }

    public final <E extends Throwable> Flux<T> onErrorContinue(Predicate<E> predicate, BiConsumer<Throwable, Object> biConsumer) {
        return subscriberContext(Context.of("reactor.onNextError.localStrategy", OnNextFailureStrategy.b(predicate, biConsumer)));
    }

    public final Flux<T> onErrorReturn(Predicate<? super Throwable> predicate, T t) {
        Objects.requireNonNull(predicate, "predicate must not be null");
        Objects.requireNonNull(t, "fallbackValue must not be null");
        return onAssembly(new FluxOnErrorReturn(this, predicate, t));
    }

    public final <R> Flux<R> publish(Function<? super Flux<T>, ? extends Publisher<? extends R>> function) {
        return publish(function, Queues.SMALL_BUFFER_SIZE);
    }

    public final <A> Mono<A> reduce(final A a2, BiFunction<A, ? super T, A> biFunction) {
        return reduceWith(new Supplier() { // from class: reactor.core.publisher.t0
            @Override // java.util.function.Supplier
            public final Object get() {
                return Flux.m1(a2);
            }
        }, biFunction);
    }

    public static <I> Flux<I> mergeSequential(Iterable<? extends Publisher<? extends I>> iterable, int i, int i2) {
        return H1(iterable, false, i, i2);
    }

    public static <T> ConnectableFlux<T> onAssembly(ConnectableFlux<T> connectableFlux) {
        Function<Publisher, Publisher> function = Hooks.a;
        if (function != null) {
            connectableFlux = (ConnectableFlux) function.apply(connectableFlux);
        }
        return Hooks.m ? (ConnectableFlux) Hooks.c(connectableFlux, new FluxOnAssembly.AssemblySnapshot(null, Traces.b.get())) : connectableFlux;
    }

    public static <T1, T2, T3, T4> Flux<Tuple4<T1, T2, T3, T4>> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4) {
        return zip(Tuples.fn4(), publisher, publisher2, publisher3, publisher4);
    }

    public final Flux<List<T>> buffer(Publisher<?> publisher) {
        return (Flux<List<T>>) buffer(publisher, E1());
    }

    public final Flux<T> cache(int i, Duration duration, Scheduler scheduler) {
        return replay(i, duration, scheduler).autoConnect();
    }

    public final <R> Flux<R> publish(Function<? super Flux<T>, ? extends Publisher<? extends R>> function, int i) {
        return onAssembly(new FluxPublishMulticast(this, function, i, Queues.get(i)));
    }

    public final ConnectableFlux<T> replay(Duration duration) {
        return replay(Integer.MAX_VALUE, duration);
    }

    public final Disposable subscribe(@Nullable Consumer<? super T> consumer, @Nullable Consumer<? super Throwable> consumer2, @Nullable Runnable runnable) {
        return subscribe(consumer, consumer2, runnable, (Context) null);
    }

    public final Flux<T> take(Duration duration) {
        return take(duration, Schedulers.parallel());
    }

    public final Flux<Flux<T>> window(Publisher<?> publisher) {
        return onAssembly(new FluxWindowBoundary(this, publisher, Queues.unbounded(Queues.XS_BUFFER_SIZE)));
    }

    public final <T2, V> Flux<V> zipWith(Publisher<? extends T2> publisher, int i, final BiFunction<? super T, ? super T2, ? extends V> biFunction) {
        return zip(new Function() { // from class: reactor.core.publisher.j
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.D1(biFunction, (Object[]) obj);
            }
        }, i, this, publisher);
    }

    public static <T1, T2, T3, T4, T5> Flux<Tuple5<T1, T2, T3, T4, T5>> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5) {
        return zip(Tuples.fn5(), publisher, publisher2, publisher3, publisher4, publisher5);
    }

    public final <C extends Collection<? super T>> Flux<C> buffer(Publisher<?> publisher, Supplier<C> supplier) {
        return onAssembly(new FluxBufferBoundary(this, publisher, supplier));
    }

    public final Flux<T> onBackpressureBuffer(int i, Consumer<? super T> consumer, BufferOverflowStrategy bufferOverflowStrategy) {
        Objects.requireNonNull(consumer, "onBufferOverflow");
        Objects.requireNonNull(bufferOverflowStrategy, "bufferOverflowStrategy");
        return onAssembly(new FluxOnBackpressureBufferStrategy(this, i, consumer, bufferOverflowStrategy));
    }

    public final ConnectableFlux<T> replay(int i, Duration duration) {
        return replay(i, duration, Schedulers.parallel());
    }

    @Deprecated
    public final Disposable subscribe(@Nullable Consumer<? super T> consumer, @Nullable Consumer<? super Throwable> consumer2, @Nullable Runnable runnable, @Nullable Consumer<? super Subscription> consumer3) {
        return (Disposable) subscribeWith(new LambdaSubscriber(consumer, consumer2, runnable, consumer3, null));
    }

    public final Flux<T> take(Duration duration, Scheduler scheduler) {
        if (!duration.isZero()) {
            return takeUntilOther(Mono.delay(duration, scheduler));
        }
        return take(0L);
    }

    public final <T2> Flux<Tuple2<T, T2>> zipWith(Publisher<? extends T2> publisher, int i) {
        return (Flux<Tuple2<T, T2>>) zipWith(publisher, i, L1());
    }

    public static <T1, T2, T3, T4, T5, T6> Flux<Tuple6<T1, T2, T3, T4, T5, T6>> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6) {
        return zip(Tuples.fn6(), publisher, publisher2, publisher3, publisher4, publisher5, publisher6);
    }

    public final Flux<List<T>> buffer(Duration duration) {
        return buffer(duration, Schedulers.parallel());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Mono<T> last(T t) {
        if (this instanceof Callable) {
            Callable callable = (Callable) this;
            if (callable instanceof Fuseable.ScalarCallable) {
                try {
                    T tCall = ((Fuseable.ScalarCallable) callable).call();
                    if (tCall == null) {
                        return Mono.just(t);
                    }
                    return Mono.just(tCall);
                } catch (Exception e3) {
                    return Mono.error(Exceptions.unwrap(e3));
                }
            }
            Mono.onAssembly(new MonoCallable(callable));
        }
        return Mono.onAssembly(new MonoTakeLastOne(this, t));
    }

    public final Flux<T> log(Logger logger) {
        return log(logger, Level.INFO, false, new SignalType[0]);
    }

    public final ConnectableFlux<T> replay(Duration duration, Scheduler scheduler) {
        return replay(Integer.MAX_VALUE, duration, scheduler);
    }

    public final Disposable subscribe(@Nullable Consumer<? super T> consumer, @Nullable Consumer<? super Throwable> consumer2, @Nullable Runnable runnable, @Nullable Context context) {
        return (Disposable) subscribeWith(new LambdaSubscriber(consumer, consumer2, runnable, null, context));
    }

    public final <U> Flux<T> timeout(Publisher<U> publisher) {
        return timeout(publisher, new Function() { // from class: reactor.core.publisher.y0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.t1(obj);
            }
        });
    }

    public static <I> Flux<I> merge(Iterable<? extends Publisher<? extends I>> iterable) {
        return merge(fromIterable(iterable));
    }

    public static <T1, T2, T3, T4, T5, T6, T7> Flux<Tuple7<T1, T2, T3, T4, T5, T6, T7>> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Publisher<? extends T7> publisher7) {
        return zip(Tuples.fn7(), publisher, publisher2, publisher3, publisher4, publisher5, publisher6, publisher7);
    }

    public final Flux<List<T>> buffer(Duration duration, Duration duration2) {
        return buffer(duration, duration2, Schedulers.parallel());
    }

    public final Flux<T> log(final Logger logger, Level level, boolean z, SignalType... signalTypeArr) {
        SignalLogger signalLogger = new SignalLogger(this, "IGNORED", level, z, new Function() { // from class: reactor.core.publisher.o
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.d1(logger, (String) obj);
            }
        }, signalTypeArr);
        if (this instanceof Fuseable) {
            return onAssembly(new FluxLogFuseable(this, signalLogger));
        }
        return onAssembly(new FluxLog(this, signalLogger));
    }

    public final ConnectableFlux<T> replay(int i, Duration duration, Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "timer");
        if (i == 0) {
            int i2 = Queues.SMALL_BUFFER_SIZE;
            return onAssembly((ConnectableFlux) new FluxPublish(this, i2, Queues.get(i2), true));
        }
        return onAssembly((ConnectableFlux) new FluxReplay(this, i, duration.toNanos(), scheduler));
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

    public final <U, V> Flux<T> timeout(Publisher<U> publisher, Function<? super T, ? extends Publisher<V>> function) {
        return K1(publisher, function, "first signal from a Publisher");
    }

    public final Flux<Flux<T>> window(Duration duration) {
        return window(duration, Schedulers.parallel());
    }

    @SafeVarargs
    public static <I> Flux<I> merge(Publisher<? extends I>... publisherArr) {
        return merge(Queues.XS_BUFFER_SIZE, publisherArr);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8> Flux<Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Publisher<? extends T7> publisher7, Publisher<? extends T8> publisher8) {
        return zip(Tuples.fn8(), publisher, publisher2, publisher3, publisher4, publisher5, publisher6, publisher7, publisher8);
    }

    public final Flux<List<T>> buffer(Duration duration, Scheduler scheduler) {
        return buffer(interval(duration, scheduler));
    }

    public final Flux<T> onBackpressureBuffer(Duration duration, int i, Consumer<? super T> consumer) {
        return onBackpressureBuffer(duration, i, consumer, Schedulers.parallel());
    }

    public final <U, V> Flux<T> timeout(Publisher<U> publisher, Function<? super T, ? extends Publisher<V>> function, Publisher<? extends T> publisher2) {
        return onAssembly(new FluxTimeout(this, publisher, function, publisher2));
    }

    public final Flux<Flux<T>> window(Duration duration, Duration duration2) {
        return window(duration, duration2, Schedulers.parallel());
    }

    @SafeVarargs
    public static <I> Flux<I> merge(int i, Publisher<? extends I>... publisherArr) {
        return F1(i, false, publisherArr);
    }

    public static <O> Flux<O> zip(Iterable<? extends Publisher<?>> iterable, Function<? super Object[], ? extends O> function) {
        return zip(iterable, Queues.XS_BUFFER_SIZE, function);
    }

    public final Flux<List<T>> buffer(final Duration duration, Duration duration2, final Scheduler scheduler) {
        if (duration.equals(duration2)) {
            return buffer(duration, scheduler);
        }
        return bufferWhen(interval(Duration.ZERO, duration2, scheduler), new Function() { // from class: reactor.core.publisher.n
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.J0(duration, scheduler, (Long) obj);
            }
        });
    }

    public final Flux<T> onBackpressureBuffer(Duration duration, int i, Consumer<? super T> consumer, Scheduler scheduler) {
        Objects.requireNonNull(duration, "ttl");
        Objects.requireNonNull(consumer, "onBufferEviction");
        return onAssembly(new FluxOnBackpressureBufferTimeout(this, duration, scheduler, i, consumer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Mono<T> single(T t) {
        if (this instanceof Callable) {
            if (this instanceof Fuseable.ScalarCallable) {
                try {
                    T tCall = ((Fuseable.ScalarCallable) this).call();
                    if (tCall == null) {
                        return Mono.just(t);
                    }
                    return Mono.just(tCall);
                } catch (Exception e3) {
                    return Mono.error(Exceptions.unwrap(e3));
                }
            }
            return Mono.onAssembly(new MonoSingleCallable((Callable) this, t));
        }
        return Mono.onAssembly(new MonoSingle(this, t, false));
    }

    public final Flux<Flux<T>> window(Duration duration, Scheduler scheduler) {
        return window(interval(duration, scheduler));
    }

    public static <T1, T2, V> Flux<V> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, final BiFunction<? super T1, ? super T2, ? extends V> biFunction) {
        return combineLatest(new Function() { // from class: reactor.core.publisher.a0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.U0(biFunction, (Object[]) obj);
            }
        }, publisher, publisher2);
    }

    public static <O> Flux<O> zip(Iterable<? extends Publisher<?>> iterable, int i, Function<? super Object[], ? extends O> function) {
        return onAssembly(new FluxZip(iterable, function, Queues.get(i), i));
    }

    public final Flux<Flux<T>> window(final Duration duration, Duration duration2, final Scheduler scheduler) {
        if (duration2.equals(duration)) {
            return window(duration);
        }
        return windowWhen(interval(Duration.ZERO, duration2, scheduler), new Function() { // from class: reactor.core.publisher.y
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Flux.z1(duration, scheduler, (Long) obj);
            }
        });
    }

    public static <T1, T2, T3, V> Flux<V> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Function<Object[], V> function) {
        return combineLatest(function, publisher, publisher2, publisher3);
    }

    public static <T1, T2, T3, T4, V> Flux<V> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Function<Object[], V> function) {
        return combineLatest(function, publisher, publisher2, publisher3, publisher4);
    }

    public static <T1, T2, T3, T4, T5, V> Flux<V> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Function<Object[], V> function) {
        return combineLatest(function, publisher, publisher2, publisher3, publisher4, publisher5);
    }

    @SafeVarargs
    public static <I, O> Flux<O> zip(Function<? super Object[], ? extends O> function, Publisher<? extends I>... publisherArr) {
        return zip(function, Queues.XS_BUFFER_SIZE, publisherArr);
    }

    public static <T1, T2, T3, T4, T5, T6, V> Flux<V> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Function<Object[], V> function) {
        return combineLatest(function, publisher, publisher2, publisher3, publisher4, publisher5, publisher6);
    }

    @SafeVarargs
    public static <I, O> Flux<O> zip(final Function<? super Object[], ? extends O> function, int i, Publisher<? extends I>... publisherArr) {
        if (publisherArr.length == 0) {
            return empty();
        }
        if (publisherArr.length == 1) {
            Publisher<? extends I> publisher = publisherArr[0];
            if (publisher instanceof Fuseable) {
                return onAssembly(new FluxMapFuseable(from(publisher), new Function() { // from class: reactor.core.publisher.e0
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return Flux.B1(function, obj);
                    }
                }));
            }
            return onAssembly(new FluxMap(from(publisher), new Function() { // from class: reactor.core.publisher.f0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Flux.C1(function, obj);
                }
            }));
        }
        return onAssembly(new FluxZip(publisherArr, function, Queues.get(i), i));
    }

    public static <T, V> Flux<V> combineLatest(Iterable<? extends Publisher<? extends T>> iterable, Function<Object[], V> function) {
        return combineLatest(iterable, Queues.XS_BUFFER_SIZE, function);
    }

    public static <T, V> Flux<V> combineLatest(Iterable<? extends Publisher<? extends T>> iterable, int i, Function<Object[], V> function) {
        return onAssembly(new FluxCombineLatest(iterable, function, (Supplier<? extends Queue<FluxCombineLatest.SourceAndArray>>) Queues.get(i), i));
    }

    public static <TUPLE extends Tuple2, V> Flux<V> zip(Publisher<? extends Publisher<?>> publisher, final Function<? super TUPLE, ? extends V> function) {
        return onAssembly(new FluxBuffer(from(publisher), Integer.MAX_VALUE, E1()).flatMap(new Function<List<? extends Publisher<?>>, Publisher<V>>() { // from class: reactor.core.publisher.Flux.1
            @Override // java.util.function.Function
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Publisher<V> apply(List<? extends Publisher<?>> list) {
                return Flux.zip(Tuples.fnAny(function), (Publisher[]) list.toArray(new Publisher[list.size()]));
            }
        }));
    }

    public static /* synthetic */ Stream b1(Stream stream) {
        return stream;
    }

    public static /* synthetic */ Object m1(Object obj) {
        return obj;
    }

    public static /* synthetic */ Object p1(Object obj) {
        return obj;
    }

    public static /* synthetic */ Logger d1(Logger logger, String str) {
        return logger;
    }

    public static /* synthetic */ Publisher s1(Mono mono, Object obj) {
        return mono;
    }
}
