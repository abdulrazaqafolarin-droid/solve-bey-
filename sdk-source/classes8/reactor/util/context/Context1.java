package reactor.util.context;

import java.util.AbstractMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.stream.Stream;
import kotlin.reflect.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class Context1 implements CoreContext {
    public final Object a;
    public final Object b;

    public Context1(Object obj, Object obj2) {
        Objects.requireNonNull(obj, "key");
        this.a = obj;
        Objects.requireNonNull(obj2, "value");
        this.b = obj2;
    }

    @Override // reactor.util.context.CoreContext
    public Context c(Context context) {
        return context.put(this.a, this.b);
    }

    @Override // reactor.util.context.Context
    public Context delete(Object obj) {
        Objects.requireNonNull(obj, "key");
        return this.a.equals(obj) ? Context.empty() : this;
    }

    @Override // reactor.util.context.CoreContext
    public void e(ContextN contextN) {
        contextN.accept(this.a, this.b);
    }

    @Override // reactor.util.context.ContextView
    public void forEach(BiConsumer<Object, Object> biConsumer) {
        biConsumer.accept(this.a, this.b);
    }

    @Override // reactor.util.context.ContextView
    public <T> T get(Object obj) {
        if (hasKey(obj)) {
            return (T) this.b;
        }
        throw new NoSuchElementException("Context does not contain key: " + obj);
    }

    @Override // reactor.util.context.ContextView
    public boolean hasKey(Object obj) {
        return this.a.equals(obj);
    }

    @Override // reactor.util.context.Context
    public Context put(Object obj, Object obj2) {
        Objects.requireNonNull(obj, "key");
        Objects.requireNonNull(obj2, "value");
        return this.a.equals(obj) ? new Context1(obj, obj2) : new Context2(this.a, this.b, obj, obj2);
    }

    @Override // reactor.util.context.ContextView
    public int size() {
        return 1;
    }

    @Override // reactor.util.context.ContextView
    public Stream<Map.Entry<Object, Object>> stream() {
        return Stream.of(new AbstractMap.SimpleImmutableEntry(this.a, this.b));
    }

    public String toString() {
        return "Context1{" + this.a + '=' + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
