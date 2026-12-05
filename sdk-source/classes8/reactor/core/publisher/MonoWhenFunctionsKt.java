package reactor.core.publisher;

import java.util.List;
import java.util.function.Function;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.reactivestreams.Publisher;

/* JADX INFO: compiled from: MonoFunctions.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010 \n\u0000\u001a/\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u001a\u0010\u0003\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004\"\u0006\u0012\u0002\b\u00030\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001aM\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\b0\u0001\"\u0004\b\u0000\u0010\b2\u001a\u0010\t\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\u0004\"\u0006\u0012\u0002\b\u00030\u00012\u0016\u0010\n\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u0002H\b0\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\rH\u0007\u001aG\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\b0\u0001\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u00010\r2\u001a\b\u0004\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u000f\u0012\u0004\u0012\u0002H\b0\u000bH\u0087\b¨\u0006\u0010"}, d2 = {"whenComplete", "Lreactor/core/publisher/Mono;", "Ljava/lang/Void;", "sources", "", "Lorg/reactivestreams/Publisher;", "([Lorg/reactivestreams/Publisher;)Lreactor/core/publisher/Mono;", "zip", "R", "monos", "combinator", "Lkotlin/Function1;", "([Lreactor/core/publisher/Mono;Lkotlin/jvm/functions/Function1;)Lreactor/core/publisher/Mono;", "", "T", "", "reactor-core"}, k = 2, mv = {1, 1, 18})
@JvmName(name = "MonoWhenFunctionsKt")
public final class MonoWhenFunctionsKt {
    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "whenComplete()", imports = {"reactor.kotlin.core.publisher.whenComplete"}))
    @NotNull
    public static final Mono<Void> whenComplete(@NotNull Iterable<? extends Publisher<?>> iterable) {
        Intrinsics.checkParameterIsNotNull(iterable, "$this$whenComplete");
        Mono<Void> monoWhen = Mono.when(iterable);
        Intrinsics.checkExpressionValueIsNotNull(monoWhen, "Mono.`when`(this)");
        return monoWhen;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "zip(combinator)", imports = {"reactor.kotlin.core.publisher.zip"}))
    @NotNull
    public static final <T, R> Mono<R> zip(@NotNull Iterable<? extends Mono<T>> iterable, @NotNull final Function1<? super List<? extends T>, ? extends R> function1) {
        Intrinsics.checkParameterIsNotNull(iterable, "$this$zip");
        Intrinsics.checkParameterIsNotNull(function1, "combinator");
        Mono<R> monoZip = Mono.zip((Iterable<? extends Mono<?>>) iterable, new Function() { // from class: reactor.core.publisher.MonoWhenFunctionsKt.zip.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
            @Override // java.util.function.Function
            public final R apply(Object[] objArr) throws TypeCastException {
                Function1 function2 = function1;
                Intrinsics.checkExpressionValueIsNotNull(objArr, "it");
                List listAsList = ArraysKt.asList(objArr);
                if (listAsList != null) {
                    return (R) function2.invoke(listAsList);
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<T>");
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(monoZip, "Mono.zip(this) { combina…it.asList() as List<T>) }");
        return monoZip;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "whenComplete(*sources)", imports = {"reactor.kotlin.core.publisher.whenComplete"}))
    @NotNull
    public static final Mono<Void> whenComplete(@NotNull Publisher<?>... publisherArr) {
        Intrinsics.checkParameterIsNotNull(publisherArr, "sources");
        Mono<Void> monoA = MonoBridges.a(publisherArr);
        Intrinsics.checkExpressionValueIsNotNull(monoA, "MonoBridges.`when`(sources)");
        return monoA;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions", replaceWith = @ReplaceWith(expression = "zip(*monos, combinator)", imports = {"reactor.kotlin.core.publisher.zip"}))
    @NotNull
    public static final <R> Mono<R> zip(@NotNull Mono<?>[] monoArr, @NotNull final Function1<? super Object[], ? extends R> function1) {
        Intrinsics.checkParameterIsNotNull(monoArr, "monos");
        Intrinsics.checkParameterIsNotNull(function1, "combinator");
        Mono<R> monoB = MonoBridges.b(new Function() { // from class: reactor.core.publisher.MonoWhenFunctionsKt$sam$java_util_function_Function$0
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return function1.invoke(obj);
            }
        }, monoArr);
        Intrinsics.checkExpressionValueIsNotNull(monoB, "MonoBridges.zip(combinator, monos)");
        return monoB;
    }
}
