package reactor.util.function;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import kotlin.reflect.json.internal.AbstractJsonLexerKt;
import reactor.util.annotation.NonNull;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public class Tuple2<T1, T2> implements Iterable<Object>, Serializable {
    private static final long serialVersionUID = -3518082018884860684L;

    @NonNull
    final T1 t1;

    @NonNull
    final T2 t2;

    public Tuple2(T1 t1, T2 t2) {
        Objects.requireNonNull(t1, "t1");
        this.t1 = t1;
        Objects.requireNonNull(t2, "t2");
        this.t2 = t2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Tuple2 tuple2 = (Tuple2) obj;
        return this.t1.equals(tuple2.t1) && this.t2.equals(tuple2.t2);
    }

    @Nullable
    public Object get(int i) {
        if (i == 0) {
            return this.t1;
        }
        if (i != 1) {
            return null;
        }
        return this.t2;
    }

    public T1 getT1() {
        return this.t1;
    }

    public T2 getT2() {
        return this.t2;
    }

    public int hashCode() {
        return (((size() * 31) + this.t1.hashCode()) * 31) + this.t2.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<Object> iterator() {
        return Collections.unmodifiableList(toList()).iterator();
    }

    public <R> Tuple2<R, T2> mapT1(Function<T1, R> function) {
        return new Tuple2<>(function.apply(this.t1), this.t2);
    }

    public <R> Tuple2<T1, R> mapT2(Function<T2, R> function) {
        return new Tuple2<>(this.t1, function.apply(this.t2));
    }

    public int size() {
        return 2;
    }

    public Object[] toArray() {
        return new Object[]{this.t1, this.t2};
    }

    public List<Object> toList() {
        return Arrays.asList(toArray());
    }

    public final String toString() {
        StringBuilder sbInsert = Tuples.o(toArray()).insert(0, AbstractJsonLexerKt.BEGIN_LIST);
        sbInsert.append(AbstractJsonLexerKt.END_LIST);
        return sbInsert.toString();
    }
}
