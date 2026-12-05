package com.azure.core.util;

import com.azure.core.util.logging.ClientLogger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class Context {
    public static final Context NONE;
    public static final ClientLogger f = new ClientLogger((Class<?>) Context.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Context[] f1255g = new Context[0];
    public final Context a;
    public final Object b;
    public final Object c;
    public final int d;
    public Map<Object, Object> e;

    static {
        Context context = null;
        NONE = new Context(context, context, context, 0) { // from class: com.azure.core.util.Context.1
            @Override // com.azure.core.util.Context
            public Context[] c() {
                return Context.f1255g;
            }

            @Override // com.azure.core.util.Context
            public Optional<Object> getData(Object obj) {
                if (obj != null) {
                    return Optional.empty();
                }
                throw Context.f.logExceptionAsError(new IllegalArgumentException("key cannot be null"));
            }

            @Override // com.azure.core.util.Context
            public Map<Object, Object> getValues() {
                return Collections.emptyMap();
            }
        };
    }

    public static Context of(Map<Object, Object> map) {
        if (CoreUtils.isNullOrEmpty((Map<?, ?>) map)) {
            throw new IllegalArgumentException("Key value map cannot be null or empty");
        }
        Context context = null;
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            context = context == null ? new Context(entry.getKey(), entry.getValue()) : context.addData(entry.getKey(), entry.getValue());
        }
        return context;
    }

    public Context addData(Object obj, Object obj2) {
        if (obj != null) {
            return new Context(this, obj, obj2, this.d + 1);
        }
        throw f.logExceptionAsError(new IllegalArgumentException("key cannot be null"));
    }

    public Context[] c() {
        int i2 = this.d;
        Context[] contextArr = new Context[i2];
        int i3 = i2 - 1;
        Context context = this;
        while (context != null) {
            int i4 = i3 - 1;
            contextArr[i3] = context;
            if (context.d == 1) {
                break;
            }
            context = context.a;
            i3 = i4;
        }
        return contextArr;
    }

    public Object d() {
        return this.b;
    }

    public Object e() {
        return this.c;
    }

    public Optional<Object> getData(Object obj) {
        if (obj == null) {
            throw f.logExceptionAsError(new IllegalArgumentException("key cannot be null"));
        }
        for (Context context = this; context != null; context = context.a) {
            if (obj.equals(context.b)) {
                return Optional.ofNullable(context.c);
            }
            if (context.d == 1) {
                return Optional.empty();
            }
        }
        return Optional.empty();
    }

    public Map<Object, Object> getValues() {
        Map<Object, Object> map = this.e;
        if (map != null) {
            return map;
        }
        if (this.d == 1) {
            Map<Object, Object> mapSingletonMap = Collections.singletonMap(this.b, this.c);
            this.e = mapSingletonMap;
            return mapSingletonMap;
        }
        HashMap map2 = new HashMap((int) Math.ceil(this.d / 0.75f));
        for (Context context = this; context != null; context = context.a) {
            Object obj = context.b;
            if (obj != null) {
                map2.putIfAbsent(obj, context.c);
            }
            if (context.d == 1) {
                break;
            }
        }
        Map<Object, Object> mapUnmodifiableMap = Collections.unmodifiableMap(map2);
        this.e = mapUnmodifiableMap;
        return mapUnmodifiableMap;
    }

    public Context(Object obj, Object obj2) {
        this.a = null;
        Objects.requireNonNull(obj, "'key' cannot be null.");
        this.b = obj;
        this.c = obj2;
        this.d = 1;
    }

    public Context(Context context, Object obj, Object obj2, int i2) {
        this.a = context;
        this.b = obj;
        this.c = obj2;
        this.d = i2;
    }
}
