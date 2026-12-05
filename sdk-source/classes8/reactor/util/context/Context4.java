package reactor.util.context;

import java.util.AbstractMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.stream.Stream;
import kotlin.reflect.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class Context4 implements CoreContext {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public Context4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        b(obj, obj3, obj5, obj7);
        Objects.requireNonNull(obj, "key1");
        this.a = obj;
        Objects.requireNonNull(obj2, "value1");
        this.b = obj2;
        Objects.requireNonNull(obj3, "key2");
        this.c = obj3;
        Objects.requireNonNull(obj4, "value2");
        this.d = obj4;
        Objects.requireNonNull(obj5, "key3");
        this.e = obj5;
        Objects.requireNonNull(obj6, "value3");
        this.f = obj6;
        Objects.requireNonNull(obj7, "key4");
        this.g = obj7;
        Objects.requireNonNull(obj8, "value4");
        this.h = obj8;
    }

    public static void b(Object... objArr) {
        int length = objArr.length;
        int i = 0;
        while (true) {
            int i2 = length - 1;
            if (i >= i2) {
                if (length != 0) {
                    Objects.requireNonNull(objArr[i2], "key" + length);
                    return;
                }
                return;
            }
            Object obj = objArr[i];
            StringBuilder sb = new StringBuilder();
            sb.append("key");
            i++;
            sb.append(i);
            Objects.requireNonNull(obj, sb.toString());
            for (int i3 = i; i3 < length; i3++) {
                if (obj.equals(objArr[i3])) {
                    throw new IllegalArgumentException("Key #" + i + " (" + obj + ") is duplicated");
                }
            }
        }
    }

    @Override // reactor.util.context.CoreContext
    public Context c(Context context) {
        return context.put(this.a, this.b).put(this.c, this.d).put(this.e, this.f).put(this.g, this.h);
    }

    @Override // reactor.util.context.Context
    public Context delete(Object obj) {
        Objects.requireNonNull(obj, "key");
        if (this.a.equals(obj)) {
            return new Context3(this.c, this.d, this.e, this.f, this.g, this.h);
        }
        if (this.c.equals(obj)) {
            return new Context3(this.a, this.b, this.e, this.f, this.g, this.h);
        }
        if (this.e.equals(obj)) {
            return new Context3(this.a, this.b, this.c, this.d, this.g, this.h);
        }
        return this.g.equals(obj) ? new Context3(this.a, this.b, this.c, this.d, this.e, this.f) : this;
    }

    @Override // reactor.util.context.CoreContext
    public void e(ContextN contextN) {
        contextN.accept(this.a, this.b);
        contextN.accept(this.c, this.d);
        contextN.accept(this.e, this.f);
        contextN.accept(this.g, this.h);
    }

    @Override // reactor.util.context.ContextView
    public void forEach(BiConsumer<Object, Object> biConsumer) {
        biConsumer.accept(this.a, this.b);
        biConsumer.accept(this.c, this.d);
        biConsumer.accept(this.e, this.f);
        biConsumer.accept(this.g, this.h);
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
        if (this.g.equals(obj)) {
            return (T) this.h;
        }
        throw new NoSuchElementException("Context does not contain key: " + obj);
    }

    @Override // reactor.util.context.ContextView
    public boolean hasKey(Object obj) {
        return this.a.equals(obj) || this.c.equals(obj) || this.e.equals(obj) || this.g.equals(obj);
    }

    @Override // reactor.util.context.Context
    public Context put(Object obj, Object obj2) {
        Objects.requireNonNull(obj, "key");
        Objects.requireNonNull(obj2, "value");
        if (this.a.equals(obj)) {
            return new Context4(obj, obj2, this.c, this.d, this.e, this.f, this.g, this.h);
        }
        if (this.c.equals(obj)) {
            return new Context4(this.a, this.b, obj, obj2, this.e, this.f, this.g, this.h);
        }
        if (this.e.equals(obj)) {
            return new Context4(this.a, this.b, this.c, this.d, obj, obj2, this.g, this.h);
        }
        return this.g.equals(obj) ? new Context4(this.a, this.b, this.c, this.d, this.e, this.f, obj, obj2) : new Context5(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, obj, obj2);
    }

    @Override // reactor.util.context.ContextView
    public int size() {
        return 4;
    }

    @Override // reactor.util.context.ContextView
    public Stream<Map.Entry<Object, Object>> stream() {
        return Stream.of((Object[]) new Map.Entry[]{new AbstractMap.SimpleImmutableEntry(this.a, this.b), new AbstractMap.SimpleImmutableEntry(this.c, this.d), new AbstractMap.SimpleImmutableEntry(this.e, this.f), new AbstractMap.SimpleImmutableEntry(this.g, this.h)});
    }

    public String toString() {
        return "Context4{" + this.a + '=' + this.b + ", " + this.c + '=' + this.d + ", " + this.e + '=' + this.f + ", " + this.g + '=' + this.h + AbstractJsonLexerKt.END_OBJ;
    }
}
