package com.azure.core.util;

import com.azure.core.implementation.ReflectionUtils;
import com.azure.core.implementation.ReflectiveInvoker;
import com.azure.core.util.ExpandableStringEnum;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class ExpandableStringEnum<T extends ExpandableStringEnum<T>> {
    public static final Map<Class<?>, ReflectiveInvoker> c = new ConcurrentHashMap();
    public static final Map<Class<?>, ConcurrentHashMap<String, ? extends ExpandableStringEnum<?>>> d = new ConcurrentHashMap();
    public static final ClientLogger e = new ClientLogger((Class<?>) ExpandableStringEnum.class);
    public String a;
    public Class<T> b;

    @Deprecated
    public ExpandableStringEnum() {
    }

    public static <T> ReflectiveInvoker f(final Class<T> cls) {
        try {
            return ReflectionUtils.getConstructorInvoker(cls, cls.getDeclaredConstructor(null));
        } catch (IllegalAccessException e2) {
            e = e2;
            e.log(LogLevel.VERBOSE, new Supplier() { // from class: com.azure.core.util.e0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return ExpandableStringEnum.i(cls);
                }
            }, e);
            return null;
        } catch (NoSuchMethodException e3) {
            e = e3;
            e.log(LogLevel.VERBOSE, new Supplier() { // from class: com.azure.core.util.e0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return ExpandableStringEnum.i(cls);
                }
            }, e);
            return null;
        } catch (Exception e4) {
            e.log(LogLevel.VERBOSE, new Supplier() { // from class: com.azure.core.util.f0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return ExpandableStringEnum.j(cls);
                }
            }, e4);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends ExpandableStringEnum<T>> T fromString(String str, final Class<T> cls) {
        if (str == null) {
            return null;
        }
        T t = (T) d.computeIfAbsent(cls, new Function() { // from class: com.azure.core.util.b0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ExpandableStringEnum.g((Class) obj);
            }
        }).get(str);
        if (t != null) {
            return t;
        }
        Map<Class<?>, ReflectiveInvoker> map = c;
        if (map.size() > 10000) {
            map.clear();
        }
        ReflectiveInvoker reflectiveInvokerComputeIfAbsent = map.computeIfAbsent(cls, new Function() { // from class: com.azure.core.util.c0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ExpandableStringEnum.f((Class) obj);
            }
        });
        if (reflectiveInvokerComputeIfAbsent == null) {
            return null;
        }
        try {
            ExpandableStringEnum expandableStringEnum = (ExpandableStringEnum) reflectiveInvokerComputeIfAbsent.invokeStatic(new Object[0]);
            return (T) expandableStringEnum.k(str, expandableStringEnum, cls);
        } catch (Exception e2) {
            e.log(LogLevel.WARNING, new Supplier() { // from class: com.azure.core.util.d0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return ExpandableStringEnum.h(cls);
                }
            }, e2);
            return null;
        }
    }

    public static /* synthetic */ ConcurrentHashMap g(Class cls) {
        return new ConcurrentHashMap();
    }

    public static /* synthetic */ String h(Class cls) {
        return "Failed to create " + cls.getName() + ", default constructor threw exception";
    }

    public static /* synthetic */ String i(Class cls) {
        return "Can't find or access default constructor for " + cls.getName() + ", make sure corresponding package is open to azure-core";
    }

    public static /* synthetic */ String j(Class cls) {
        return "Failed to get default constructor for " + cls.getName();
    }

    public static <T extends ExpandableStringEnum<T>> Collection<T> values(Class<T> cls) {
        return new ArrayList(d.getOrDefault(cls, new ConcurrentHashMap<>()).values());
    }

    public boolean equals(Object obj) {
        Class<T> cls;
        if (obj == null || (cls = this.b) == null || !cls.isAssignableFrom(obj.getClass())) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        String str = this.a;
        if (str == null) {
            return ((ExpandableStringEnum) obj).a == null;
        }
        return str.equals(((ExpandableStringEnum) obj).a);
    }

    public int hashCode() {
        return Objects.hash(this.b, this.a);
    }

    public T k(String str, T t, Class<T> cls) {
        this.a = str;
        this.b = cls;
        d.get(cls).put(str, t);
        return this;
    }

    @JsonValue
    public String toString() {
        return this.a;
    }
}
