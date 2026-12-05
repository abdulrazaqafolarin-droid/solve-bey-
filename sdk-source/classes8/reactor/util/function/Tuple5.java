package reactor.util.function;

import java.util.Objects;
import java.util.function.Function;
import reactor.util.annotation.NonNull;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public class Tuple5<T1, T2, T3, T4, T5> extends Tuple4<T1, T2, T3, T4> {
    private static final long serialVersionUID = 3541548454198133275L;

    @NonNull
    final T5 t5;

    public Tuple5(T1 t1, T2 t2, T3 t3, T4 t4, T5 t5) {
        super(t1, t2, t3, t4);
        Objects.requireNonNull(t5, "t5");
        this.t5 = t5;
    }

    @Override // reactor.util.function.Tuple4, reactor.util.function.Tuple3, reactor.util.function.Tuple2
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Tuple5) && super.equals(obj)) {
            return this.t5.equals(((Tuple5) obj).t5);
        }
        return false;
    }

    @Override // reactor.util.function.Tuple4, reactor.util.function.Tuple3, reactor.util.function.Tuple2
    @Nullable
    public Object get(int i) {
        if (i == 0) {
            return this.t1;
        }
        if (i == 1) {
            return this.t2;
        }
        if (i == 2) {
            return this.t3;
        }
        if (i == 3) {
            return this.t4;
        }
        if (i != 4) {
            return null;
        }
        return this.t5;
    }

    public T5 getT5() {
        return this.t5;
    }

    @Override // reactor.util.function.Tuple4, reactor.util.function.Tuple3, reactor.util.function.Tuple2
    public int hashCode() {
        return (super.hashCode() * 31) + this.t5.hashCode();
    }

    public <R> Tuple5<T1, T2, T3, T4, R> mapT5(Function<T5, R> function) {
        return new Tuple5<>(this.t1, this.t2, this.t3, this.t4, function.apply(this.t5));
    }

    @Override // reactor.util.function.Tuple4, reactor.util.function.Tuple3, reactor.util.function.Tuple2
    public int size() {
        return 5;
    }

    @Override // reactor.util.function.Tuple4, reactor.util.function.Tuple3, reactor.util.function.Tuple2
    public Object[] toArray() {
        return new Object[]{this.t1, this.t2, this.t3, this.t4, this.t5};
    }

    @Override // reactor.util.function.Tuple4
    public <R> Tuple5<T1, T2, T3, R, T5> mapT4(Function<T4, R> function) {
        return new Tuple5<>(this.t1, this.t2, this.t3, function.apply(this.t4), this.t5);
    }

    @Override // reactor.util.function.Tuple4, reactor.util.function.Tuple3
    public <R> Tuple5<T1, T2, R, T4, T5> mapT3(Function<T3, R> function) {
        return new Tuple5<>(this.t1, this.t2, function.apply(this.t3), this.t4, this.t5);
    }

    @Override // reactor.util.function.Tuple4, reactor.util.function.Tuple3, reactor.util.function.Tuple2
    public <R> Tuple5<R, T2, T3, T4, T5> mapT1(Function<T1, R> function) {
        return new Tuple5<>(function.apply(this.t1), this.t2, this.t3, this.t4, this.t5);
    }

    @Override // reactor.util.function.Tuple4, reactor.util.function.Tuple3, reactor.util.function.Tuple2
    public <R> Tuple5<T1, R, T3, T4, T5> mapT2(Function<T2, R> function) {
        return new Tuple5<>(this.t1, function.apply(this.t2), this.t3, this.t4, this.t5);
    }
}
