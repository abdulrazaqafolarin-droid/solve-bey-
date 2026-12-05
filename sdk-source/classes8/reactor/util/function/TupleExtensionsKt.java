package reactor.util.function;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TupleExtensions.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\f\u0012\u0004\u0012\u0002H\u0001\u0012\u0002\b\u00030\u0002H\u0087\u0002¢\u0006\u0002\u0010\u0003\u001a\"\u0010\u0004\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u0002H\u00010\u0002H\u0087\u0002¢\u0006\u0002\u0010\u0003\u001a&\u0010\u0005\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u0010\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0004\u0012\u0002H\u00010\u0006H\u0087\u0002¢\u0006\u0002\u0010\u0007\u001a*\u0010\b\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0004\u0012\u0002H\u00010\tH\u0087\u0002¢\u0006\u0002\u0010\n\u001a.\u0010\u000b\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u0018\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0004\u0012\u0002H\u00010\fH\u0087\u0002¢\u0006\u0002\u0010\r\u001a2\u0010\u000e\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u001c\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0004\u0012\u0002H\u00010\u000fH\u0087\u0002¢\u0006\u0002\u0010\u0010\u001a6\u0010\u0011\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001* \u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0004\u0012\u0002H\u00010\u0012H\u0087\u0002¢\u0006\u0002\u0010\u0013\u001a:\u0010\u0014\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*$\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0004\u0012\u0002H\u00010\u0015H\u0087\u0002¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"component1", "T", "Lreactor/util/function/Tuple2;", "(Lreactor/util/function/Tuple2;)Ljava/lang/Object;", "component2", "component3", "Lreactor/util/function/Tuple3;", "(Lreactor/util/function/Tuple3;)Ljava/lang/Object;", "component4", "Lreactor/util/function/Tuple4;", "(Lreactor/util/function/Tuple4;)Ljava/lang/Object;", "component5", "Lreactor/util/function/Tuple5;", "(Lreactor/util/function/Tuple5;)Ljava/lang/Object;", "component6", "Lreactor/util/function/Tuple6;", "(Lreactor/util/function/Tuple6;)Ljava/lang/Object;", "component7", "Lreactor/util/function/Tuple7;", "(Lreactor/util/function/Tuple7;)Ljava/lang/Object;", "component8", "Lreactor/util/function/Tuple8;", "(Lreactor/util/function/Tuple8;)Ljava/lang/Object;", "reactor-core"}, k = 2, mv = {1, 1, 18})
public final class TupleExtensionsKt {
    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions and import reactor.kotlin.core.util.function.component1", replaceWith = @ReplaceWith(expression = "component1()", imports = {"reactor.kotlin.core.util.function.component1"}))
    public static final <T> T component1(@NotNull Tuple2<T, ?> tuple2) {
        Intrinsics.checkParameterIsNotNull(tuple2, "$this$component1");
        return tuple2.t1;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions and import reactor.kotlin.core.util.function.component2", replaceWith = @ReplaceWith(expression = "component2()", imports = {"reactor.kotlin.core.util.function.component2"}))
    public static final <T> T component2(@NotNull Tuple2<?, T> tuple2) {
        Intrinsics.checkParameterIsNotNull(tuple2, "$this$component2");
        return tuple2.t2;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions and import reactor.kotlin.core.util.function.component3", replaceWith = @ReplaceWith(expression = "component3()", imports = {"reactor.kotlin.core.util.function.component3"}))
    public static final <T> T component3(@NotNull Tuple3<?, ?, T> tuple3) {
        Intrinsics.checkParameterIsNotNull(tuple3, "$this$component3");
        return tuple3.t3;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions and import reactor.kotlin.core.util.function.component4", replaceWith = @ReplaceWith(expression = "component4()", imports = {"reactor.kotlin.core.util.function.component4"}))
    public static final <T> T component4(@NotNull Tuple4<?, ?, ?, T> tuple4) {
        Intrinsics.checkParameterIsNotNull(tuple4, "$this$component4");
        return tuple4.t4;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions and import reactor.kotlin.core.util.function.component5", replaceWith = @ReplaceWith(expression = "component5()", imports = {"reactor.kotlin.core.util.function.component5"}))
    public static final <T> T component5(@NotNull Tuple5<?, ?, ?, ?, T> tuple5) {
        Intrinsics.checkParameterIsNotNull(tuple5, "$this$component5");
        return tuple5.t5;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions and import reactor.kotlin.core.util.function.component6", replaceWith = @ReplaceWith(expression = "component6()", imports = {"reactor.kotlin.core.util.function.component6"}))
    public static final <T> T component6(@NotNull Tuple6<?, ?, ?, ?, ?, T> tuple6) {
        Intrinsics.checkParameterIsNotNull(tuple6, "$this$component6");
        return tuple6.t6;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions and import reactor.kotlin.core.util.function.component7", replaceWith = @ReplaceWith(expression = "component7()", imports = {"reactor.kotlin.core.util.function.component7"}))
    public static final <T> T component7(@NotNull Tuple7<?, ?, ?, ?, ?, ?, T> tuple7) {
        Intrinsics.checkParameterIsNotNull(tuple7, "$this$component7");
        return tuple7.t7;
    }

    @Deprecated(message = "To be removed in 3.3.0.RELEASE, replaced by module reactor-kotlin-extensions and import reactor.kotlin.core.util.function.component8", replaceWith = @ReplaceWith(expression = "component8()", imports = {"reactor.kotlin.core.util.function.component8"}))
    public static final <T> T component8(@NotNull Tuple8<?, ?, ?, ?, ?, ?, ?, T> tuple8) {
        Intrinsics.checkParameterIsNotNull(tuple8, "$this$component8");
        return tuple8.t8;
    }
}
