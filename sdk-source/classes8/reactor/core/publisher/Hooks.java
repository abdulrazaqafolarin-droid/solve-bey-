package reactor.core.publisher;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import org.reactivestreams.Publisher;
import reactor.core.Exceptions;
import reactor.util.Logger;
import reactor.util.Loggers;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public abstract class Hooks {
    public static Function<Publisher, Publisher> a;
    public static volatile Function<Publisher, Publisher> b;
    public static volatile BiFunction<? super Throwable, Object, ? extends Throwable> c;
    public static volatile Consumer<? super Throwable> d;
    public static volatile Consumer<Object> e;
    public static volatile OnNextFailureStrategy f;
    public static final LinkedHashMap<String, Function<Queue<?>, Queue<?>>> j = new LinkedHashMap<>(1);
    public static Function<Queue<?>, Queue<?>> k = Function.identity();
    public static final Logger l = Loggers.getLogger((Class<?>) Hooks.class);
    public static boolean m = f();
    public static boolean n = false;
    public static final LinkedHashMap<String, Function<? super Publisher<Object>, ? extends Publisher<Object>>> g = new LinkedHashMap<>(1);
    public static final LinkedHashMap<String, Function<? super Publisher<Object>, ? extends Publisher<Object>>> h = new LinkedHashMap<>(1);
    public static final LinkedHashMap<String, BiFunction<? super Throwable, Object, ? extends Throwable>> i = new LinkedHashMap<>(1);

    @Nullable
    @Deprecated
    public static <T, P extends Publisher<T>> Publisher<T> addCallSiteInfo(@Nullable P p, String str) {
        if (p == null) {
            return null;
        }
        return c(p, new FluxOnAssembly.AssemblySnapshot(str));
    }

    public static void addQueueWrapper(String str, Function<Queue<?>, Queue<?>> function) {
        LinkedHashMap<String, Function<Queue<?>, Queue<?>>> linkedHashMap = j;
        synchronized (linkedHashMap) {
            try {
                linkedHashMap.put(str, function);
                Function<Queue<?>, Queue<?>> functionAndThen = null;
                for (Function<Queue<?>, Queue<?>> function2 : linkedHashMap.values()) {
                    functionAndThen = functionAndThen == null ? function2 : functionAndThen.andThen(function2);
                }
                k = functionAndThen;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    @Deprecated
    public static <T, P extends Publisher<T>> Publisher<T> addReturnInfo(@Nullable P p, String str) {
        if (p == null) {
            return null;
        }
        return c(p, new FluxOnAssembly.MethodReturnSnapshot(str));
    }

    public static <T, P extends Publisher<T>> Publisher<T> c(P p, FluxOnAssembly.AssemblySnapshot assemblySnapshot) {
        if (p instanceof Callable) {
            return p instanceof Mono ? new MonoCallableOnAssembly((Mono) p, assemblySnapshot) : new FluxCallableOnAssembly((Flux) p, assemblySnapshot);
        }
        if (p instanceof Mono) {
            return new MonoOnAssembly((Mono) p, assemblySnapshot);
        }
        if (p instanceof ParallelFlux) {
            return new ParallelFluxOnAssembly((ParallelFlux) p, assemblySnapshot);
        }
        return p instanceof ConnectableFlux ? new ConnectableFluxOnAssembly((ConnectableFlux) p, assemblySnapshot) : new FluxOnAssembly((Flux) p, assemblySnapshot);
    }

    public static <T> Flux<T> convertToFluxBypassingHooks(Publisher<T> publisher) {
        return Flux.M1(publisher);
    }

    public static <T> Mono<T> convertToMonoBypassingHooks(Publisher<T> publisher, boolean z) {
        return Mono.v1(publisher, z);
    }

    @Nullable
    public static BiFunction<? super Throwable, Object, ? extends Throwable> d(Collection<BiFunction<? super Throwable, Object, ? extends Throwable>> collection) {
        final BiFunction<? super Throwable, Object, ? extends Throwable> biFunction = null;
        for (final BiFunction<? super Throwable, Object, ? extends Throwable> biFunction2 : collection) {
            biFunction = biFunction != null ? new BiFunction() { // from class: reactor.core.publisher.h2
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return Hooks.g(biFunction2, biFunction, (Throwable) obj, obj2);
                }
            } : biFunction2;
        }
        return biFunction;
    }

    public static void disableContextLossTracking() {
        n = false;
    }

    @Nullable
    public static Function<Publisher, Publisher> e(Collection<Function<? super Publisher<Object>, ? extends Publisher<Object>>> collection) {
        Function functionAndThen = null;
        for (Function<? super Publisher<Object>, ? extends Publisher<Object>> function : collection) {
            functionAndThen = functionAndThen != null ? functionAndThen.andThen(function) : function;
        }
        return functionAndThen;
    }

    public static void enableContextLossTracking() {
        n = true;
    }

    public static boolean f() {
        return Boolean.parseBoolean(System.getProperty("reactor.trace.operatorStacktrace", "false"));
    }

    public static /* synthetic */ Throwable g(BiFunction biFunction, BiFunction biFunction2, Throwable th, Object obj) {
        return (Throwable) biFunction.apply(biFunction2.apply(th, obj), obj);
    }

    public static /* synthetic */ void h(Object obj) {
        throw Exceptions.failWithCancel();
    }

    public static void onEachOperator(Function<? super Publisher<Object>, ? extends Publisher<Object>> function) {
        onEachOperator(function.toString(), function);
    }

    public static void onErrorDropped(Consumer<? super Throwable> consumer) {
        Objects.requireNonNull(consumer, "onErrorDroppedHook");
        Logger logger = l;
        logger.debug("Hooking new default : onErrorDropped");
        synchronized (logger) {
            try {
                if (d != null) {
                    d = d.andThen(consumer);
                } else {
                    d = consumer;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onLastOperator(Function<? super Publisher<Object>, ? extends Publisher<Object>> function) {
        onLastOperator(function.toString(), function);
    }

    public static void onNextDropped(Consumer<Object> consumer) {
        Objects.requireNonNull(consumer, "onNextDroppedHook");
        Logger logger = l;
        logger.debug("Hooking new default : onNextDropped");
        synchronized (logger) {
            try {
                if (e != null) {
                    e = e.andThen(consumer);
                } else {
                    e = consumer;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onNextDroppedFail() {
        Logger logger = l;
        logger.debug("Enabling failure mode for onNextDropped");
        synchronized (logger) {
            e = new Consumer() { // from class: reactor.core.publisher.g2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    Hooks.h(obj);
                }
            };
        }
    }

    public static void onNextError(BiFunction<? super Throwable, Object, ? extends Throwable> biFunction) {
        Objects.requireNonNull(biFunction, "onNextError");
        Logger logger = l;
        logger.debug("Hooking new default : onNextError");
        if (biFunction instanceof OnNextFailureStrategy) {
            synchronized (logger) {
                f = (OnNextFailureStrategy) biFunction;
            }
        } else {
            synchronized (logger) {
                f = new OnNextFailureStrategy.LambdaOnNextErrorStrategy(biFunction);
            }
        }
    }

    public static void onOperatorDebug() {
        l.debug("Enabling stacktrace debugging via onOperatorDebug");
        m = true;
    }

    public static void onOperatorError(BiFunction<? super Throwable, Object, ? extends Throwable> biFunction) {
        onOperatorError(biFunction.toString(), biFunction);
    }

    public static void removeQueueWrapper(String str) {
        LinkedHashMap<String, Function<Queue<?>, Queue<?>>> linkedHashMap = j;
        synchronized (linkedHashMap) {
            try {
                linkedHashMap.remove(str);
                if (linkedHashMap.isEmpty()) {
                    k = Function.identity();
                } else {
                    Function<Queue<?>, Queue<?>> functionAndThen = null;
                    for (Function<Queue<?>, Queue<?>> function : linkedHashMap.values()) {
                        functionAndThen = functionAndThen == null ? function : functionAndThen.andThen(function);
                    }
                    k = functionAndThen;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void removeQueueWrappers() {
        LinkedHashMap<String, Function<Queue<?>, Queue<?>>> linkedHashMap = j;
        synchronized (linkedHashMap) {
            linkedHashMap.clear();
            k = Function.identity();
        }
    }

    public static void resetOnEachOperator(String str) {
        Objects.requireNonNull(str, "key");
        Logger logger = l;
        logger.debug("Reset onEachOperator: {}", str);
        synchronized (logger) {
            LinkedHashMap<String, Function<? super Publisher<Object>, ? extends Publisher<Object>>> linkedHashMap = g;
            linkedHashMap.remove(str);
            a = e(linkedHashMap.values());
        }
    }

    public static void resetOnErrorDropped() {
        Logger logger = l;
        logger.debug("Reset to factory defaults : onErrorDropped");
        synchronized (logger) {
            d = null;
        }
    }

    public static void resetOnLastOperator(String str) {
        Objects.requireNonNull(str, "key");
        Logger logger = l;
        logger.debug("Reset onLastOperator: {}", str);
        synchronized (logger) {
            LinkedHashMap<String, Function<? super Publisher<Object>, ? extends Publisher<Object>>> linkedHashMap = h;
            linkedHashMap.remove(str);
            b = e(linkedHashMap.values());
        }
    }

    public static void resetOnNextDropped() {
        Logger logger = l;
        logger.debug("Reset to factory defaults : onNextDropped");
        synchronized (logger) {
            e = null;
        }
    }

    public static void resetOnNextError() {
        Logger logger = l;
        logger.debug("Reset to factory defaults : onNextError");
        synchronized (logger) {
            f = null;
        }
    }

    public static void resetOnOperatorDebug() {
        m = false;
    }

    public static void resetOnOperatorError(String str) {
        Objects.requireNonNull(str, "key");
        Logger logger = l;
        logger.debug("Reset onOperatorError: {}", str);
        synchronized (logger) {
            LinkedHashMap<String, BiFunction<? super Throwable, Object, ? extends Throwable>> linkedHashMap = i;
            linkedHashMap.remove(str);
            c = d(linkedHashMap.values());
        }
    }

    public static <T> Queue<T> wrapQueue(Queue<T> queue) {
        return (Queue) k.apply(queue);
    }

    public static void onEachOperator(String str, Function<? super Publisher<Object>, ? extends Publisher<Object>> function) {
        Objects.requireNonNull(str, "key");
        Objects.requireNonNull(function, "onEachOperator");
        Logger logger = l;
        logger.debug("Hooking onEachOperator: {}", str);
        synchronized (logger) {
            LinkedHashMap<String, Function<? super Publisher<Object>, ? extends Publisher<Object>>> linkedHashMap = g;
            linkedHashMap.put(str, function);
            a = e(linkedHashMap.values());
        }
    }

    public static void onLastOperator(String str, Function<? super Publisher<Object>, ? extends Publisher<Object>> function) {
        Objects.requireNonNull(str, "key");
        Objects.requireNonNull(function, "onLastOperator");
        Logger logger = l;
        logger.debug("Hooking onLastOperator: {}", str);
        synchronized (logger) {
            LinkedHashMap<String, Function<? super Publisher<Object>, ? extends Publisher<Object>>> linkedHashMap = h;
            linkedHashMap.put(str, function);
            b = e(linkedHashMap.values());
        }
    }

    public static void onOperatorError(String str, BiFunction<? super Throwable, Object, ? extends Throwable> biFunction) {
        Objects.requireNonNull(str, "key");
        Objects.requireNonNull(biFunction, "onOperatorError");
        Logger logger = l;
        logger.debug("Hooking onOperatorError: {}", str);
        synchronized (logger) {
            LinkedHashMap<String, BiFunction<? super Throwable, Object, ? extends Throwable>> linkedHashMap = i;
            linkedHashMap.put(str, biFunction);
            c = d(linkedHashMap.values());
        }
    }

    public static void resetOnEachOperator() {
        Logger logger = l;
        logger.debug("Reset to factory defaults : onEachOperator");
        synchronized (logger) {
            g.clear();
            a = null;
        }
    }

    public static void resetOnLastOperator() {
        Logger logger = l;
        logger.debug("Reset to factory defaults : onLastOperator");
        synchronized (logger) {
            h.clear();
            b = null;
        }
    }

    public static void resetOnOperatorError() {
        Logger logger = l;
        logger.debug("Reset to factory defaults : onOperatorError");
        synchronized (logger) {
            i.clear();
            c = null;
        }
    }
}
