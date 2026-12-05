package reactor.util.context;

import java.util.AbstractMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.stream.Stream;
import kotlin.reflect.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class Context2 implements CoreContext {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;

    public Context2(Object obj, Object obj2, Object obj3, Object obj4) {
        Objects.requireNonNull(obj, "key1");
        if (obj.equals(obj3)) {
            throw new IllegalArgumentException("Key #1 (" + obj + ") is duplicated");
        }
        this.a = obj;
        Objects.requireNonNull(obj2, "value1");
        this.b = obj2;
        Objects.requireNonNull(obj3, "key2");
        this.c = obj3;
        Objects.requireNonNull(obj4, "value2");
        this.d = obj4;
    }

    @Override // reactor.util.context.CoreContext
    public Context c(Context context) {
        return context.put(this.a, this.b).put(this.c, this.d);
    }

    @Override // reactor.util.context.Context
    public Context delete(Object obj) {
        Objects.requireNonNull(obj, "key");
        if (this.a.equals(obj)) {
            return new Context1(this.c, this.d);
        }
        return this.c.equals(obj) ? new Context1(this.a, this.b) : this;
    }

    @Override // reactor.util.context.CoreContext
    public void e(ContextN contextN) {
        contextN.accept(this.a, this.b);
        contextN.accept(this.c, this.d);
    }

    @Override // reactor.util.context.ContextView
    public void forEach(BiConsumer<Object, Object> biConsumer) {
        biConsumer.accept(this.a, this.b);
        biConsumer.accept(this.c, this.d);
    }

    @Override // reactor.util.context.ContextView
    public <T> T get(Object obj) {
        if (this.a.equals(obj)) {
            return (T) this.b;
        }
        if (this.c.equals(obj)) {
            return (T) this.d;
        }
        throw new NoSuchElementException("Context does not contain key: " + obj);
    }

    @Override // reactor.util.context.ContextView
    public boolean hasKey(Object obj) {
        return this.a.equals(obj) || this.c.equals(obj);
    }

    @Override // reactor.util.context.Context
    public Context put(Object obj, Object obj2) {
        Objects.requireNonNull(obj, "key");
        Objects.requireNonNull(obj2, "value");
        if (this.a.equals(obj)) {
            return new Context2(obj, obj2, this.c, this.d);
        }
        return this.c.equals(obj) ? new Context2(this.a, this.b, obj, obj2) : new Context3(this.a, this.b, this.c, this.d, obj, obj2);
    }

    @Override // reactor.util.context.ContextView
    public int size() {
        return 2;
    }

    @Override // reactor.util.context.ContextView
    public Stream<Map.Entry<Object, Object>> stream() {
        return Stream.of((Object[]) new Map.Entry[]{new AbstractMap.SimpleImmutableEntry(this.a, this.b), new AbstractMap.SimpleImmutableEntry(this.c, this.d)});
    }

    public String toString() {
        return "Context2{" + this.a + '=' + this.b + ", " + this.c + '=' + this.d + AbstractJsonLexerKt.END_OBJ;
    }
}
