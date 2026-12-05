package reactor.util.function;

import java.util.function.Function;
import kotlin.reflect.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public abstract class Tuples implements Function {
    public static final Tuples a = new Tuples() { // from class: reactor.util.function.Tuples.1
        @Override // reactor.util.function.Tuples, java.util.function.Function
        public /* bridge */ /* synthetic */ Object apply(Object obj) {
            return super.apply(obj);
        }
    };

    public static <T1, T2> Function<Object[], Tuple2<T1, T2>> fn2() {
        return a;
    }

    public static <T1, T2, T3> Function<Object[], Tuple3<T1, T2, T3>> fn3() {
        return a;
    }

    public static <T1, T2, T3, T4> Function<Object[], Tuple4<T1, T2, T3, T4>> fn4() {
        return a;
    }

    public static <T1, T2, T3, T4, T5> Function<Object[], Tuple5<T1, T2, T3, T4, T5>> fn5() {
        return a;
    }

    public static <T1, T2, T3, T4, T5, T6> Function<Object[], Tuple6<T1, T2, T3, T4, T5, T6>> fn6() {
        return a;
    }

    public static <T1, T2, T3, T4, T5, T6, T7> Function<Object[], Tuple7<T1, T2, T3, T4, T5, T6, T7>> fn7() {
        return a;
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8> Function<Object[], Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>> fn8() {
        return a;
    }

    public static Function<Object[], Tuple2> fnAny() {
        return a;
    }

    public static Tuple2 fromArray(Object[] objArr) {
        if (objArr == null || objArr.length < 2) {
            throw new IllegalArgumentException("null or too small array, need between 2 and 8 values");
        }
        switch (objArr.length) {
            case 2:
                return of(objArr[0], objArr[1]);
            case 3:
                return of(objArr[0], objArr[1], objArr[2]);
            case 4:
                return of(objArr[0], objArr[1], objArr[2], objArr[3]);
            case 5:
                return of(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            case 6:
                return of(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
            case 7:
                return of(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6]);
            case 8:
                return of(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7]);
            default:
                throw new IllegalArgumentException("too many arguments (" + objArr.length + "), need between 2 and 8 values");
        }
    }

    public static /* synthetic */ Object h(Function function, Object[] objArr) {
        return function.apply(fn3().apply(objArr));
    }

    public static /* synthetic */ Object i(Function function, Object[] objArr) {
        return function.apply(fn4().apply(objArr));
    }

    public static /* synthetic */ Object j(Function function, Object[] objArr) {
        return function.apply(fn5().apply(objArr));
    }

    public static /* synthetic */ Object k(Function function, Object[] objArr) {
        return function.apply(fn6().apply(objArr));
    }

    public static /* synthetic */ Object l(Function function, Object[] objArr) {
        return function.apply(fn7().apply(objArr));
    }

    public static /* synthetic */ Object m(Function function, Object[] objArr) {
        return function.apply(fn8().apply(objArr));
    }

    public static /* synthetic */ Object n(Function function, Object[] objArr) {
        return function.apply(fnAny().apply(objArr));
    }

    public static StringBuilder o(Object... objArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (i != 0) {
                sb.append(AbstractJsonLexerKt.COMMA);
            }
            if (obj != null) {
                sb.append(obj);
            }
        }
        return sb;
    }

    public static <T1, T2> Tuple2<T1, T2> of(T1 t1, T2 t2) {
        return new Tuple2<>(t1, t2);
    }

    public static <T1, T2, T3, R> Function<Object[], R> fn3(final Function<Tuple3<T1, T2, T3>, R> function) {
        return new Function() { // from class: reactor.util.function.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Tuples.h(function, (Object[]) obj);
            }
        };
    }

    public static <T1, T2, T3, T4, R> Function<Object[], R> fn4(final Function<Tuple4<T1, T2, T3, T4>, R> function) {
        return new Function() { // from class: reactor.util.function.g
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Tuples.i(function, (Object[]) obj);
            }
        };
    }

    public static <T1, T2, T3, T4, T5, R> Function<Object[], R> fn5(final Function<Tuple5<T1, T2, T3, T4, T5>, R> function) {
        return new Function() { // from class: reactor.util.function.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Tuples.j(function, (Object[]) obj);
            }
        };
    }

    public static <T1, T2, T3, T4, T5, T6, R> Function<Object[], R> fn6(final Function<Tuple6<T1, T2, T3, T4, T5, T6>, R> function) {
        return new Function() { // from class: reactor.util.function.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Tuples.k(function, (Object[]) obj);
            }
        };
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> Function<Object[], R> fn7(final Function<Tuple7<T1, T2, T3, T4, T5, T6, T7>, R> function) {
        return new Function() { // from class: reactor.util.function.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Tuples.l(function, (Object[]) obj);
            }
        };
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Function<Object[], R> fn8(final Function<Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>, R> function) {
        return new Function() { // from class: reactor.util.function.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Tuples.m(function, (Object[]) obj);
            }
        };
    }

    public static <R> Function<Object[], R> fnAny(final Function<Tuple2, R> function) {
        return new Function() { // from class: reactor.util.function.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Tuples.n(function, (Object[]) obj);
            }
        };
    }

    public static <T1, T2, T3> Tuple3<T1, T2, T3> of(T1 t1, T2 t2, T3 t3) {
        return new Tuple3<>(t1, t2, t3);
    }

    @Override // java.util.function.Function
    public Tuple2 apply(Object obj) {
        return fromArray((Object[]) obj);
    }

    public static <T1, T2, T3, T4> Tuple4<T1, T2, T3, T4> of(T1 t1, T2 t2, T3 t3, T4 t4) {
        return new Tuple4<>(t1, t2, t3, t4);
    }

    public static <T1, T2, T3, T4, T5> Tuple5<T1, T2, T3, T4, T5> of(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5) {
        return new Tuple5<>(t1, t2, t3, t4, t5);
    }

    public static <T1, T2, T3, T4, T5, T6> Tuple6<T1, T2, T3, T4, T5, T6> of(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5, T6 t6) {
        return new Tuple6<>(t1, t2, t3, t4, t5, t6);
    }

    public static <T1, T2, T3, T4, T5, T6, T7> Tuple7<T1, T2, T3, T4, T5, T6, T7> of(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5, T6 t6, T7 t7) {
        return new Tuple7<>(t1, t2, t3, t4, t5, t6, t7);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8> Tuple8<T1, T2, T3, T4, T5, T6, T7, T8> of(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5, T6 t6, T7 t7, T8 t8) {
        return new Tuple8<>(t1, t2, t3, t4, t5, t6, t7, t8);
    }
}
