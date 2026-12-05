package reactor.core.publisher;

import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.internal.Sequence;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.reactivestreams.Publisher;

/* JADX INFO: compiled from: FluxExtensions.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@Metadata(d1 = {"\u0000\u009f\u0001\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0017\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0013\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001%\u001a)\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\u0004\u0010\u0007\u001a)\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\u0004\u0010\t\u001a)\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\nH\u0007¢\u0006\u0004\b\u0004\u0010\u000b\u001a)\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\fH\u0007¢\u0006\u0004\b\u0004\u0010\r\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003*\u00020\u000eH\u0007¢\u0006\u0004\b\u0004\u0010\u0010\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003*\u00020\u0011H\u0007¢\u0006\u0004\b\u0004\u0010\u0013\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00150\u0003*\u00020\u0014H\u0007¢\u0006\u0004\b\u0004\u0010\u0016\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00180\u0003*\u00020\u0017H\u0007¢\u0006\u0004\b\u0004\u0010\u0019\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0003*\u00020\u001aH\u0007¢\u0006\u0004\b\u0004\u0010\u001c\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0003*\u00020\u001dH\u0007¢\u0006\u0004\b\u0004\u0010\u001f\u001a\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020!0\u0003*\u00020 H\u0007¢\u0006\u0004\b\u0004\u0010\"\u001a'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\b\u0001\u0012\u00028\u00000#H\u0007¢\u0006\u0004\b\u0004\u0010$\u001a%\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0002¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0001*\u00020(H\u0007¢\u0006\u0004\b\u0004\u0010)\u001a*\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u0006\u0012\u0002\b\u00030\u0003H\u0087\b¢\u0006\u0004\b*\u0010+\u001aQ\u00102\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0001\"\b\b\u0001\u0010,*\u00020(*\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00010-2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u0002000/H\u0007¢\u0006\u0004\b2\u00103\u001aQ\u00105\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0001\"\b\b\u0001\u0010,*\u00020(*\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00010-2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020(0/H\u0007¢\u0006\u0004\b5\u00103\u001a*\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u0006\u0012\u0002\b\u00030\u0003H\u0087\b¢\u0006\u0004\b6\u0010+\u001a[\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010,*\u00020(*\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00010-2\u0018\u00107\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020/H\u0007¢\u0006\u0004\b8\u00103\u001aI\u0010:\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010,*\u00020(*\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00010-2\u0006\u00109\u001a\u00028\u0000H\u0007¢\u0006\u0004\b:\u0010;\u001a1\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0003H\u0007¢\u0006\u0004\b<\u0010+\u001a9\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0012\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020=H\u0007¢\u0006\u0004\b?\u0010@¨\u0006A"}, d2 = {"", "T", "Lorg/reactivestreams/Publisher;", "Lreactor/core/publisher/Flux;", "toFlux", "(Lorg/reactivestreams/Publisher;)Lreactor/core/publisher/Flux;", "", "(Ljava/util/Iterator;)Lreactor/core/publisher/Flux;", "", "(Ljava/lang/Iterable;)Lreactor/core/publisher/Flux;", "Lkotlin/sequences/Sequence;", "(Lkotlin/sequences/Sequence;)Lreactor/core/publisher/Flux;", "Ljava/util/stream/Stream;", "(Ljava/util/stream/Stream;)Lreactor/core/publisher/Flux;", "", "", "([Z)Lreactor/core/publisher/Flux;", "", "", "([B)Lreactor/core/publisher/Flux;", "", "", "([S)Lreactor/core/publisher/Flux;", "", "", "([I)Lreactor/core/publisher/Flux;", "", "", "([J)Lreactor/core/publisher/Flux;", "", "", "([F)Lreactor/core/publisher/Flux;", "", "", "([D)Lreactor/core/publisher/Flux;", "", "([Ljava/lang/Object;)Lreactor/core/publisher/Flux;", "reactor/core/publisher/FluxExtensionsKt$toIterable$1", "a", "(Ljava/util/Iterator;)Lreactor/core/publisher/FluxExtensionsKt$toIterable$1;", "", "(Ljava/lang/Throwable;)Lreactor/core/publisher/Flux;", "cast", "(Lreactor/core/publisher/Flux;)Lreactor/core/publisher/Flux;", "E", "Lkotlin/reflect/KClass;", "exceptionType", "Lkotlin/Function1;", "", "onError", "doOnError", "(Lreactor/core/publisher/Flux;Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)Lreactor/core/publisher/Flux;", "mapper", "onErrorMap", "ofType", "fallback", "onErrorResume", "value", "onErrorReturn", "(Lreactor/core/publisher/Flux;Lkotlin/reflect/KClass;Ljava/lang/Object;)Lreactor/core/publisher/Flux;", "split", "Lkotlin/Function0;", "s", "switchIfEmpty", "(Lreactor/core/publisher/Flux;Lkotlin/jvm/functions/Function0;)Lreactor/core/publisher/Flux;", "reactor-core"}, k = 2, mv = {1, 4, 0})
public final class FluxExtensionsKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: reactor.core.publisher.FluxExtensionsKt$toFlux$1, reason: invalid class name */
    /* JADX INFO: compiled from: FluxExtensions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¨\u0006\u0004"}, d2 = {"reactor/core/publisher/FluxExtensionsKt$toFlux$1", "", "iterator", "", "reactor-core"}, k = 1, mv = {1, 1, 18})
    public static final class AnonymousClass1<T> implements Iterable<T>, KMappedMarker {
        public final /* synthetic */ Sequence a;

        public AnonymousClass1(Sequence<? extends T> sequence) {
            this.a = sequence;
        }

        @Override // java.lang.Iterable
        @NotNull
        public Iterator<T> iterator() {
            return this.a.iterator();
        }
    }

    public static final FluxExtensionsKt$toIterable$1 a(Iterator it) {
        return new FluxExtensionsKt$toIterable$1(it);
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "cast<T>()", imports = {"reactor.kotlin.core.publisher.cast"}))
    public static final /* synthetic */ <T> Flux<T> cast(Flux<?> flux) {
        Intrinsics.checkParameterIsNotNull(flux, "$this$cast");
        Intrinsics.reifiedOperationMarker(4, "T");
        Flux<T> flux2 = (Flux<T>) flux.cast(Object.class);
        Intrinsics.checkExpressionValueIsNotNull(flux2, "cast(T::class.java)");
        return flux2;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "doOnError(exceptionType, onError)", imports = {"reactor.kotlin.core.publisher.doOnError"}))
    @NotNull
    public static final <T, E extends Throwable> Flux<T> doOnError(@NotNull Flux<T> flux, @NotNull KClass<E> kClass, @NotNull final Function1<? super E, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(flux, "$this$doOnError");
        Intrinsics.checkParameterIsNotNull(kClass, "exceptionType");
        Intrinsics.checkParameterIsNotNull(function1, "onError");
        Flux<T> fluxDoOnError = flux.doOnError(JvmClassMappingKt.getJavaClass(kClass), new Consumer() { // from class: reactor.core.publisher.FluxExtensionsKt.doOnError.1
            /* JADX WARN: Incorrect types in method signature: (TE;)V */
            @Override // java.util.function.Consumer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void accept(Throwable th) {
                Function1 function2 = function1;
                Intrinsics.checkExpressionValueIsNotNull(th, "it");
                function2.invoke(th);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(fluxDoOnError, "doOnError(exceptionType.java) { onError(it) }");
        return fluxDoOnError;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "ofType<T>()", imports = {"reactor.kotlin.core.publisher.ofType"}))
    public static final /* synthetic */ <T> Flux<T> ofType(Flux<?> flux) {
        Intrinsics.checkParameterIsNotNull(flux, "$this$ofType");
        Intrinsics.reifiedOperationMarker(4, "T");
        Flux<T> flux2 = (Flux<T>) flux.ofType(Object.class);
        Intrinsics.checkExpressionValueIsNotNull(flux2, "ofType(T::class.java)");
        return flux2;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "onErrorMap(exceptionType, mapper)", imports = {"reactor.kotlin.core.publisher.onErrorMap"}))
    @NotNull
    public static final <T, E extends Throwable> Flux<T> onErrorMap(@NotNull Flux<T> flux, @NotNull KClass<E> kClass, @NotNull final Function1<? super E, ? extends Throwable> function1) {
        Intrinsics.checkParameterIsNotNull(flux, "$this$onErrorMap");
        Intrinsics.checkParameterIsNotNull(kClass, "exceptionType");
        Intrinsics.checkParameterIsNotNull(function1, "mapper");
        Flux<T> fluxOnErrorMap = flux.onErrorMap(JvmClassMappingKt.getJavaClass(kClass), new Function() { // from class: reactor.core.publisher.FluxExtensionsKt.onErrorMap.1
            /* JADX WARN: Incorrect types in method signature: (TE;)Ljava/lang/Throwable; */
            @Override // java.util.function.Function
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Throwable apply(Throwable th) {
                Function1 function2 = function1;
                Intrinsics.checkExpressionValueIsNotNull(th, "it");
                return (Throwable) function2.invoke(th);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(fluxOnErrorMap, "onErrorMap(exceptionType.java) { mapper(it) }");
        return fluxOnErrorMap;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "onErrorResume(exceptionType, fallback)", imports = {"reactor.kotlin.core.publisher.onErrorResume"}))
    @NotNull
    public static final <T, E extends Throwable> Flux<T> onErrorResume(@NotNull Flux<T> flux, @NotNull KClass<E> kClass, @NotNull final Function1<? super E, ? extends Publisher<T>> function1) {
        Intrinsics.checkParameterIsNotNull(flux, "$this$onErrorResume");
        Intrinsics.checkParameterIsNotNull(kClass, "exceptionType");
        Intrinsics.checkParameterIsNotNull(function1, "fallback");
        Flux<T> fluxOnErrorResume = flux.onErrorResume(JvmClassMappingKt.getJavaClass(kClass), new Function() { // from class: reactor.core.publisher.FluxExtensionsKt.onErrorResume.1
            /* JADX WARN: Incorrect types in method signature: (TE;)Lorg/reactivestreams/Publisher<TT;>; */
            @Override // java.util.function.Function
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Publisher apply(Throwable th) {
                Function1 function2 = function1;
                Intrinsics.checkExpressionValueIsNotNull(th, "it");
                return (Publisher) function2.invoke(th);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(fluxOnErrorResume, "onErrorResume(exceptionType.java) { fallback(it) }");
        return fluxOnErrorResume;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "onErrorReturn(exceptionType, value)", imports = {"reactor.kotlin.core.publisher.onErrorReturn"}))
    @NotNull
    public static final <T, E extends Throwable> Flux<T> onErrorReturn(@NotNull Flux<T> flux, @NotNull KClass<E> kClass, @NotNull T t) {
        Intrinsics.checkParameterIsNotNull(flux, "$this$onErrorReturn");
        Intrinsics.checkParameterIsNotNull(kClass, "exceptionType");
        Intrinsics.checkParameterIsNotNull(t, "value");
        Flux<T> fluxOnErrorReturn = flux.onErrorReturn(JvmClassMappingKt.getJavaClass(kClass), t);
        Intrinsics.checkExpressionValueIsNotNull(fluxOnErrorReturn, "onErrorReturn(exceptionType.java, value)");
        return fluxOnErrorReturn;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "split()", imports = {"reactor.kotlin.core.publisher.split"}))
    @NotNull
    public static final <T> Flux<T> split(@NotNull Flux<? extends Iterable<? extends T>> flux) {
        Intrinsics.checkParameterIsNotNull(flux, "$this$split");
        Flux<T> flux2 = (Flux<T>) flux.flatMapIterable(new Function() { // from class: reactor.core.publisher.FluxExtensionsKt.split.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.function.Function
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Iterable<T> apply(Iterable<? extends T> iterable) {
                return iterable;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(flux2, "this.flatMapIterable { it }");
        return flux2;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "switchIfEmpty(s)", imports = {"reactor.kotlin.core.publisher.switchIfEmpty"}))
    @NotNull
    public static final <T> Flux<T> switchIfEmpty(@NotNull Flux<T> flux, @NotNull final Function0<? extends Publisher<T>> function0) {
        Intrinsics.checkParameterIsNotNull(flux, "$this$switchIfEmpty");
        Intrinsics.checkParameterIsNotNull(function0, "s");
        Flux<T> fluxSwitchIfEmpty = flux.switchIfEmpty(Flux.defer(new Supplier() { // from class: reactor.core.publisher.FluxExtensionsKt.switchIfEmpty.1
            @Override // java.util.function.Supplier
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Publisher<T> get() {
                return (Publisher) function0.invoke();
            }
        }));
        Intrinsics.checkExpressionValueIsNotNull(fluxSwitchIfEmpty, "this.switchIfEmpty(Flux.defer { s() })");
        return fluxSwitchIfEmpty;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toFlux()", imports = {"reactor.kotlin.core.publisher.toFlux"}))
    @NotNull
    public static final <T> Flux<T> toFlux(@NotNull Publisher<T> publisher) {
        Intrinsics.checkParameterIsNotNull(publisher, "$this$toFlux");
        Flux<T> fluxFrom = Flux.from(publisher);
        Intrinsics.checkExpressionValueIsNotNull(fluxFrom, "Flux.from(this)");
        return fluxFrom;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toFlux()", imports = {"reactor.kotlin.core.publisher.toFlux"}))
    @NotNull
    public static final <T> Flux<T> toFlux(@NotNull Iterator<? extends T> it) {
        Intrinsics.checkParameterIsNotNull(it, "$this$toFlux");
        return toFlux(a(it));
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toFlux()", imports = {"reactor.kotlin.core.publisher.toFlux"}))
    @NotNull
    public static final <T> Flux<T> toFlux(@NotNull Iterable<? extends T> iterable) {
        Intrinsics.checkParameterIsNotNull(iterable, "$this$toFlux");
        Flux<T> fluxFromIterable = Flux.fromIterable(iterable);
        Intrinsics.checkExpressionValueIsNotNull(fluxFromIterable, "Flux.fromIterable(this)");
        return fluxFromIterable;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toFlux()", imports = {"reactor.kotlin.core.publisher.toFlux"}))
    @NotNull
    public static final <T> Flux<T> toFlux(@NotNull Sequence<? extends T> sequence) {
        Intrinsics.checkParameterIsNotNull(sequence, "$this$toFlux");
        Flux<T> fluxFromIterable = Flux.fromIterable(new AnonymousClass1(sequence));
        Intrinsics.checkExpressionValueIsNotNull(fluxFromIterable, "Flux.fromIterable(object…this@toFlux.iterator()\n})");
        return fluxFromIterable;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toFlux()", imports = {"reactor.kotlin.core.publisher.toFlux"}))
    @NotNull
    public static final <T> Flux<T> toFlux(@NotNull Stream<T> stream) {
        Intrinsics.checkParameterIsNotNull(stream, "$this$toFlux");
        Flux<T> fluxFromStream = Flux.fromStream(stream);
        Intrinsics.checkExpressionValueIsNotNull(fluxFromStream, "Flux.fromStream(this)");
        return fluxFromStream;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toFlux()", imports = {"reactor.kotlin.core.publisher.toFlux"}))
    @NotNull
    public static final Flux<Boolean> toFlux(@NotNull boolean[] zArr) {
        Intrinsics.checkParameterIsNotNull(zArr, "$this$toFlux");
        return toFlux(ArraysKt.toList(zArr));
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toFlux()", imports = {"reactor.kotlin.core.publisher.toFlux"}))
    @NotNull
    public static final Flux<Byte> toFlux(@NotNull byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, "$this$toFlux");
        return toFlux(ArraysKt.toList(bArr));
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toFlux()", imports = {"reactor.kotlin.core.publisher.toFlux"}))
    @NotNull
    public static final Flux<Short> toFlux(@NotNull short[] sArr) {
        Intrinsics.checkParameterIsNotNull(sArr, "$this$toFlux");
        return toFlux(ArraysKt.toList(sArr));
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toFlux()", imports = {"reactor.kotlin.core.publisher.toFlux"}))
    @NotNull
    public static final Flux<Integer> toFlux(@NotNull int[] iArr) {
        Intrinsics.checkParameterIsNotNull(iArr, "$this$toFlux");
        return toFlux(ArraysKt.toList(iArr));
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toFlux()", imports = {"reactor.kotlin.core.publisher.toFlux"}))
    @NotNull
    public static final Flux<Long> toFlux(@NotNull long[] jArr) {
        Intrinsics.checkParameterIsNotNull(jArr, "$this$toFlux");
        return toFlux(ArraysKt.toList(jArr));
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toFlux()", imports = {"reactor.kotlin.core.publisher.toFlux"}))
    @NotNull
    public static final Flux<Float> toFlux(@NotNull float[] fArr) {
        Intrinsics.checkParameterIsNotNull(fArr, "$this$toFlux");
        return toFlux(ArraysKt.toList(fArr));
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toFlux()", imports = {"reactor.kotlin.core.publisher.toFlux"}))
    @NotNull
    public static final Flux<Double> toFlux(@NotNull double[] dArr) {
        Intrinsics.checkParameterIsNotNull(dArr, "$this$toFlux");
        return toFlux(ArraysKt.toList(dArr));
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toFlux()", imports = {"reactor.kotlin.core.publisher.toFlux"}))
    @NotNull
    public static final <T> Flux<T> toFlux(@NotNull T[] tArr) {
        Intrinsics.checkParameterIsNotNull(tArr, "$this$toFlux");
        Flux<T> fluxFromArray = Flux.fromArray(tArr);
        Intrinsics.checkExpressionValueIsNotNull(fluxFromArray, "Flux.fromArray(this)");
        return fluxFromArray;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toFlux<T>()", imports = {"reactor.kotlin.core.publisher.toFlux"}))
    @NotNull
    public static final <T> Flux<T> toFlux(@NotNull Throwable th) {
        Intrinsics.checkParameterIsNotNull(th, "$this$toFlux");
        Flux<T> fluxError = Flux.error(th);
        Intrinsics.checkExpressionValueIsNotNull(fluxError, "Flux.error(this)");
        return fluxError;
    }
}
