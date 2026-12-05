package reactor.core.publisher;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.reactivestreams.Publisher;

/* JADX INFO: compiled from: MonoExtensions.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a#\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u0006\u0012\u0002\b\u00030\u0001H\u0087\b\u001aJ\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0005*\u00020\u0006*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\u000b0\nH\u0007\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u0006\u0012\u0002\b\u00030\u0001H\u0087\b\u001aJ\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0005*\u00020\u0006*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\u00060\nH\u0007\u001aT\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0005*\u00020\u0006*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\b2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u0002H\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010\nH\u0007\u001aG\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0005*\u00020\u0006*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\b2\u0006\u0010\u0012\u001a\u0002H\u0002H\u0007¢\u0006\u0002\u0010\u0013\u001a2\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010\u0016H\u0007\u001a \u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0016H\u0007\u001a!\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0002H\u0002H\u0007¢\u0006\u0002\u0010\u0018\u001a \u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0019H\u0007\u001a\"\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\f\u0012\b\b\u0001\u0012\u0004\u0018\u0001H\u00020\u001aH\u0007\u001a\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0006H\u0007\u001a\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u001bH\u0007¨\u0006\u001c"}, d2 = {"cast", "Lreactor/core/publisher/Mono;", "T", "", "doOnError", "E", "", "exceptionType", "Lkotlin/reflect/KClass;", "onError", "Lkotlin/Function1;", "", "ofType", "onErrorMap", "mapper", "onErrorResume", "fallback", "onErrorReturn", "value", "(Lreactor/core/publisher/Mono;Lkotlin/reflect/KClass;Ljava/lang/Object;)Lreactor/core/publisher/Mono;", "switchIfEmpty", "s", "Lkotlin/Function0;", "toMono", "(Ljava/lang/Object;)Lreactor/core/publisher/Mono;", "Ljava/util/concurrent/Callable;", "Ljava/util/concurrent/CompletableFuture;", "Lorg/reactivestreams/Publisher;", "reactor-core"}, k = 2, mv = {1, 1, 18})
public final class MonoExtensionsKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: reactor.core.publisher.MonoExtensionsKt$toMono$1, reason: invalid class name */
    /* JADX INFO: compiled from: MonoExtensions.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 1, 18})
    public static final /* synthetic */ class AnonymousClass1<T> extends FunctionReference implements Function0<T> {
        public AnonymousClass1(Callable callable) {
            super(0, callable);
        }

        public final String getName() {
            return "call";
        }

        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(Callable.class);
        }

        public final String getSignature() {
            return "call()Ljava/lang/Object;";
        }

        @Nullable
        public final T invoke() {
            return (T) ((Callable) ((CallableReference) this).receiver).call();
        }
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "cast<T>()", imports = {"reactor.kotlin.core.publisher.cast"}))
    public static final /* synthetic */ <T> Mono<T> cast(Mono<?> mono) {
        Intrinsics.checkParameterIsNotNull(mono, "$this$cast");
        Intrinsics.reifiedOperationMarker(4, "T");
        Mono<T> mono2 = (Mono<T>) mono.cast(Object.class);
        Intrinsics.checkExpressionValueIsNotNull(mono2, "cast(T::class.java)");
        return mono2;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "doOnError(exceptionType, onError)", imports = {"reactor.kotlin.core.publisher.doOnError"}))
    @NotNull
    public static final <T, E extends Throwable> Mono<T> doOnError(@NotNull Mono<T> mono, @NotNull KClass<E> kClass, @NotNull final Function1<? super E, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(mono, "$this$doOnError");
        Intrinsics.checkParameterIsNotNull(kClass, "exceptionType");
        Intrinsics.checkParameterIsNotNull(function1, "onError");
        Mono<T> monoDoOnError = mono.doOnError(JvmClassMappingKt.getJavaClass(kClass), new Consumer() { // from class: reactor.core.publisher.MonoExtensionsKt.doOnError.1
            /* JADX WARN: Incorrect types in method signature: (TE;)V */
            @Override // java.util.function.Consumer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void accept(Throwable th) {
                Function1 function2 = function1;
                Intrinsics.checkExpressionValueIsNotNull(th, "it");
                function2.invoke(th);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(monoDoOnError, "doOnError(exceptionType.java) { onError(it) }");
        return monoDoOnError;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "ofType<T>()", imports = {"reactor.kotlin.core.publisher.ofType"}))
    public static final /* synthetic */ <T> Mono<T> ofType(Mono<?> mono) {
        Intrinsics.checkParameterIsNotNull(mono, "$this$ofType");
        Intrinsics.reifiedOperationMarker(4, "T");
        Mono<T> mono2 = (Mono<T>) mono.ofType(Object.class);
        Intrinsics.checkExpressionValueIsNotNull(mono2, "ofType(T::class.java)");
        return mono2;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "onErrorMap(exceptionType, mapper)", imports = {"reactor.kotlin.core.publisher.onErrorMap"}))
    @NotNull
    public static final <T, E extends Throwable> Mono<T> onErrorMap(@NotNull Mono<T> mono, @NotNull KClass<E> kClass, @NotNull final Function1<? super E, ? extends Throwable> function1) {
        Intrinsics.checkParameterIsNotNull(mono, "$this$onErrorMap");
        Intrinsics.checkParameterIsNotNull(kClass, "exceptionType");
        Intrinsics.checkParameterIsNotNull(function1, "mapper");
        Mono<T> monoOnErrorMap = mono.onErrorMap(JvmClassMappingKt.getJavaClass(kClass), new Function() { // from class: reactor.core.publisher.MonoExtensionsKt.onErrorMap.1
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
        Intrinsics.checkExpressionValueIsNotNull(monoOnErrorMap, "onErrorMap(exceptionType.java) { mapper(it) }");
        return monoOnErrorMap;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "onErrorResume(exceptionType, fallback)", imports = {"reactor.kotlin.core.publisher.onErrorResume"}))
    @NotNull
    public static final <T, E extends Throwable> Mono<T> onErrorResume(@NotNull Mono<T> mono, @NotNull KClass<E> kClass, @NotNull final Function1<? super E, ? extends Mono<T>> function1) {
        Intrinsics.checkParameterIsNotNull(mono, "$this$onErrorResume");
        Intrinsics.checkParameterIsNotNull(kClass, "exceptionType");
        Intrinsics.checkParameterIsNotNull(function1, "fallback");
        Mono<T> monoOnErrorResume = mono.onErrorResume(JvmClassMappingKt.getJavaClass(kClass), new Function() { // from class: reactor.core.publisher.MonoExtensionsKt.onErrorResume.1
            /* JADX WARN: Incorrect types in method signature: (TE;)Lreactor/core/publisher/Mono<TT;>; */
            @Override // java.util.function.Function
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Mono apply(Throwable th) {
                Function1 function2 = function1;
                Intrinsics.checkExpressionValueIsNotNull(th, "it");
                return (Mono) function2.invoke(th);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(monoOnErrorResume, "onErrorResume(exceptionType.java) { fallback(it) }");
        return monoOnErrorResume;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "onErrorReturn(exceptionType, value)", imports = {"reactor.kotlin.core.publisher.onErrorReturn"}))
    @NotNull
    public static final <T, E extends Throwable> Mono<T> onErrorReturn(@NotNull Mono<T> mono, @NotNull KClass<E> kClass, @NotNull T t) {
        Intrinsics.checkParameterIsNotNull(mono, "$this$onErrorReturn");
        Intrinsics.checkParameterIsNotNull(kClass, "exceptionType");
        Intrinsics.checkParameterIsNotNull(t, "value");
        Mono<T> monoOnErrorReturn = mono.onErrorReturn(JvmClassMappingKt.getJavaClass(kClass), t);
        Intrinsics.checkExpressionValueIsNotNull(monoOnErrorReturn, "onErrorReturn(exceptionType.java, value)");
        return monoOnErrorReturn;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "switchIfEmpty(s)", imports = {"reactor.kotlin.core.publisher.switchIfEmpty"}))
    @NotNull
    public static final <T> Mono<T> switchIfEmpty(@NotNull Mono<T> mono, @NotNull final Function0<? extends Mono<T>> function0) {
        Intrinsics.checkParameterIsNotNull(mono, "$this$switchIfEmpty");
        Intrinsics.checkParameterIsNotNull(function0, "s");
        Mono<T> monoSwitchIfEmpty = mono.switchIfEmpty(Mono.defer(new Supplier() { // from class: reactor.core.publisher.MonoExtensionsKt.switchIfEmpty.1
            @Override // java.util.function.Supplier
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Mono<T> get() {
                return (Mono) function0.invoke();
            }
        }));
        Intrinsics.checkExpressionValueIsNotNull(monoSwitchIfEmpty, "this.switchIfEmpty(Mono.defer { s() })");
        return monoSwitchIfEmpty;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toMono()", imports = {"reactor.kotlin.core.publisher.toMono"}))
    @NotNull
    public static final <T> Mono<T> toMono(@NotNull Publisher<T> publisher) {
        Intrinsics.checkParameterIsNotNull(publisher, "$this$toMono");
        Mono<T> monoFrom = Mono.from(publisher);
        Intrinsics.checkExpressionValueIsNotNull(monoFrom, "Mono.from(this)");
        return monoFrom;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toMono()", imports = {"reactor.kotlin.core.publisher.toMono"}))
    @NotNull
    public static final <T> Mono<T> toMono(@NotNull final Function0<? extends T> function0) {
        Intrinsics.checkParameterIsNotNull(function0, "$this$toMono");
        Mono<T> monoFromSupplier = Mono.fromSupplier(new Supplier() { // from class: reactor.core.publisher.MonoExtensionsKt$sam$java_util_function_Supplier$0
            @Override // java.util.function.Supplier
            public final /* synthetic */ Object get() {
                return function0.invoke();
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(monoFromSupplier, "Mono.fromSupplier(this)");
        return monoFromSupplier;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toMono()", imports = {"reactor.kotlin.core.publisher.toMono"}))
    @NotNull
    public static final <T> Mono<T> toMono(@NotNull T t) {
        Intrinsics.checkParameterIsNotNull(t, "$this$toMono");
        Mono<T> monoJust = Mono.just(t);
        Intrinsics.checkExpressionValueIsNotNull(monoJust, "Mono.just(this)");
        return monoJust;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toMono()", imports = {"reactor.kotlin.core.publisher.toMono"}))
    @NotNull
    public static final <T> Mono<T> toMono(@NotNull CompletableFuture<? extends T> completableFuture) {
        Intrinsics.checkParameterIsNotNull(completableFuture, "$this$toMono");
        Mono<T> monoFromFuture = Mono.fromFuture(completableFuture);
        Intrinsics.checkExpressionValueIsNotNull(monoFromFuture, "Mono.fromFuture(this)");
        return monoFromFuture;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toMono()", imports = {"reactor.kotlin.core.publisher.toMono"}))
    @NotNull
    public static final <T> Mono<T> toMono(@NotNull Callable<T> callable) {
        Intrinsics.checkParameterIsNotNull(callable, "$this$toMono");
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(callable);
        Mono<T> monoFromCallable = Mono.fromCallable(new Callable() { // from class: reactor.core.publisher.MonoExtensionsKt$sam$java_util_concurrent_Callable$0
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return anonymousClass1.invoke();
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(monoFromCallable, "Mono.fromCallable(this::call)");
        return monoFromCallable;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "toMono<T>()", imports = {"reactor.kotlin.core.publisher.toMono"}))
    @NotNull
    public static final <T> Mono<T> toMono(@NotNull Throwable th) {
        Intrinsics.checkParameterIsNotNull(th, "$this$toMono");
        Mono<T> monoError = Mono.error(th);
        Intrinsics.checkExpressionValueIsNotNull(monoError, "Mono.error(this)");
        return monoError;
    }
}
