package reactor.util.context;

import java.util.AbstractMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.stream.Stream;
import kotlin.reflect.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class Context3 implements CoreContext {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public Context3(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Objects.requireNonNull(obj, "key1");
        if (obj.equals(obj3) || obj.equals(obj5)) {
            throw new IllegalArgumentException("Key #1 (" + obj + ") is duplicated");
        }
        Objects.requireNonNull(obj3, "key2");
        if (obj3.equals(obj5)) {
            throw new IllegalArgumentException("Key #2 (" + obj3 + ") is duplicated");
        }
        this.a = obj;
        Objects.requireNonNull(obj2, "value1");
        this.b = obj2;
        this.c = obj3;
        Objects.requireNonNull(obj4, "value2");
        this.d = obj4;
        Objects.requireNonNull(obj5, "key3");
        this.e = obj5;
        Objects.requireNonNull(obj6, "value3");
        this.f = obj6;
    }

    @Override // reactor.util.context.CoreContext
    public Context c(Context context) {
        return context.put(this.a, this.b).put(this.c, this.d).put(this.e, this.f);
    }

    @Override // reactor.util.context.Context
    public Context delete(Object obj) {
        Objects.requireNonNull(obj, "key");
        if (this.a.equals(obj)) {
            return new Context2(this.c, this.d, this.e, this.f);
        }
        if (this.c.equals(obj)) {
            return new Context2(this.a, this.b, this.e, this.f);
        }
        return this.e.equals(obj) ? new Context2(this.a, this.b, this.c, this.d) : this;
    }

    @Override // reactor.util.context.CoreContext
    public void e(ContextN contextN) {
        contextN.accept(this.a, this.b);
        contextN.accept(this.c, this.d);
        contextN.accept(this.e, this.f);
    }

    @Override // reactor.util.context.ContextView
    public void forEach(BiConsumer<Object, Object> biConsumer) {
        biConsumer.accept(this.a, this.b);
        biConsumer.accept(this.c, this.d);
        biConsumer.accept(this.e, this.f);
    }

    @Override // reactor.util.context.ContextView
    public <T> T get(Object obj) {
        if (this.a.equals(obj)) {
            return (T) this.b;
        }
        if (this.c.equals(obj)) {
            return (T) this.d;
        }
        if (this.e.equals(obj)) {
            return (T) this.f;
        }
        throw new NoSuchElementException("Context does not contain key: " + obj);
    }

    @Override // reactor.util.context.ContextView
    public boolean hasKey(Object obj) {
        return this.a.equals(obj) || this.c.equals(obj) || this.e.equals(obj);
    }

    @Override // reactor.util.context.Context
    public Context put(Object obj, Object obj2) {
        Objects.requireNonNull(obj, "key");
        Objects.requireNonNull(obj2, "value");
        if (this.a.equals(obj)) {
            return new Context3(obj, obj2, this.c, this.d, this.e, this.f);
        }
        if (this.c.equals(obj)) {
            return new Context3(this.a, this.b, obj, obj2, this.e, this.f);
        }
        return this.e.equals(obj) ? new Context3(this.a, this.b, this.c, this.d, obj, obj2) : new Context4(this.a, this.b, this.c, this.d, this.e, this.f, obj, obj2);
    }

    @Override // reactor.util.context.ContextView
    public int size() {
        return 3;
    }

    @Override // reactor.util.context.ContextView
    public Stream<Map.Entry<Object, Object>> stream() {
        return Stream.of((Object[]) new Map.Entry[]{new AbstractMap.SimpleImmutableEntry(this.a, this.b), new AbstractMap.SimpleImmutableEntry(this.c, this.d), new AbstractMap.SimpleImmutableEntry(this.e, this.f)});
    }

    public String toString() {
        return "Context3{" + this.a + '=' + this.b + ", " + this.c + '=' + this.d + ", " + this.e + '=' + this.f + AbstractJsonLexerKt.END_OBJ;
    }
}
