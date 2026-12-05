package com.azure.core.implementation.jackson;

import com.azure.core.implementation.ReflectionUtils;
import com.azure.core.implementation.ReflectiveInvoker;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class HeaderCollectionHandler {
    public static final Map<Field, ReflectiveInvoker> e = new ConcurrentHashMap();
    public static final ReflectiveInvoker f = ReflectionUtils.createNoOpInvoker();
    public final String a;
    public final int b;
    public final Map<String, String> c = new HashMap();
    public final Field d;

    public HeaderCollectionHandler(String str, Field field) {
        this.a = str;
        this.b = str.length();
        this.d = field;
    }

    public static ReflectiveInvoker j(Field field, final Class<?> cls, final String str, final String str2, final ClientLogger clientLogger) {
        Map<Field, ReflectiveInvoker> map = e;
        if (map.size() >= 10000) {
            map.clear();
        }
        return map.computeIfAbsent(field, new Function() { // from class: com.azure.core.implementation.jackson.w
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return HeaderCollectionHandler.p(str2, cls, clientLogger, str, (Field) obj);
            }
        });
    }

    public static String k(String str) {
        return "set" + str.substring(0, 1).toUpperCase(Locale.ROOT) + str.substring(1);
    }

    public static /* synthetic */ String n(String str, String str2) {
        return "Using invoker for setter " + str + " on class " + str2 + ".";
    }

    public static /* synthetic */ String o(String str, String str2) {
        return "Failed to retrieve invoker for setter " + str + " on class " + str2 + ". Will attempt to make field accessible. Please consider adding public setter.";
    }

    public static /* synthetic */ ReflectiveInvoker p(String str, Class cls, ClientLogger clientLogger, final String str2, Field field) {
        final String strK = k(str);
        try {
            ReflectiveInvoker methodInvoker = ReflectionUtils.getMethodInvoker(cls, cls.getDeclaredMethod(strK, Map.class));
            clientLogger.log(LogLevel.VERBOSE, new Supplier() { // from class: com.azure.core.implementation.jackson.x
                @Override // java.util.function.Supplier
                public final Object get() {
                    return HeaderCollectionHandler.n(strK, str2);
                }
            });
            return methodInvoker;
        } catch (Exception e2) {
            clientLogger.log(LogLevel.VERBOSE, new Supplier() { // from class: com.azure.core.implementation.jackson.y
                @Override // java.util.function.Supplier
                public final Object get() {
                    return HeaderCollectionHandler.o(strK, str2);
                }
            }, e2);
            return f;
        }
    }

    public static /* synthetic */ String r() {
        return "Failed to inject header collection values into deserialized headers.";
    }

    public static /* synthetic */ String t(String str, String str2) {
        return "Set header collection " + str + " on class " + str2 + " using reflection.";
    }

    public static /* synthetic */ String u(String str, String str2) {
        return "Failed to set header " + str + " collection on class " + str2 + " using reflection.";
    }

    public void i(String str, String str2) {
        this.c.put(str.substring(this.b), str2);
    }

    public boolean l(String str) {
        return str.startsWith(this.a);
    }

    public void m(Object obj, ClientLogger clientLogger) {
        PrivilegedAction privilegedAction;
        if (v(obj, clientLogger)) {
            return;
        }
        boolean zIsAccessible = this.d.isAccessible();
        try {
            if (!zIsAccessible) {
                try {
                    AccessController.doPrivileged(new PrivilegedAction() { // from class: com.azure.core.implementation.jackson.r
                        @Override // java.security.PrivilegedAction
                        public final Object run() {
                            return this.a.q();
                        }
                    });
                } catch (IllegalAccessException e2) {
                    clientLogger.log(LogLevel.WARNING, new Supplier() { // from class: com.azure.core.implementation.jackson.t
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return HeaderCollectionHandler.r();
                        }
                    }, e2);
                    if (zIsAccessible) {
                        return;
                    } else {
                        privilegedAction = new PrivilegedAction() { // from class: com.azure.core.implementation.jackson.s
                            @Override // java.security.PrivilegedAction
                            public final Object run() {
                                return this.a.s();
                            }
                        };
                    }
                }
            }
            this.d.set(obj, this.c);
            clientLogger.verbose("Set header collection by accessing the field directly.");
            if (zIsAccessible) {
                return;
            }
            privilegedAction = new PrivilegedAction() { // from class: com.azure.core.implementation.jackson.s
                @Override // java.security.PrivilegedAction
                public final Object run() {
                    return this.a.s();
                }
            };
            AccessController.doPrivileged(privilegedAction);
        } catch (Throwable th) {
            if (!zIsAccessible) {
                AccessController.doPrivileged(new PrivilegedAction() { // from class: com.azure.core.implementation.jackson.s
                    @Override // java.security.PrivilegedAction
                    public final Object run() {
                        return this.a.s();
                    }
                });
            }
            throw th;
        }
    }

    public final /* synthetic */ Object q() {
        this.d.setAccessible(true);
        return null;
    }

    public final /* synthetic */ Object s() {
        this.d.setAccessible(false);
        return null;
    }

    public final boolean v(Object obj, ClientLogger clientLogger) {
        Class<?> cls = obj.getClass();
        final String simpleName = cls.getSimpleName();
        final String name = this.d.getName();
        ReflectiveInvoker reflectiveInvokerJ = j(this.d, cls, simpleName, name, clientLogger);
        if (reflectiveInvokerJ == f) {
            return false;
        }
        try {
            reflectiveInvokerJ.invokeWithArguments(obj, this.c);
            clientLogger.log(LogLevel.VERBOSE, new Supplier() { // from class: com.azure.core.implementation.jackson.u
                @Override // java.util.function.Supplier
                public final Object get() {
                    return HeaderCollectionHandler.t(name, simpleName);
                }
            });
            return true;
        } catch (Exception e2) {
            clientLogger.log(LogLevel.VERBOSE, new Supplier() { // from class: com.azure.core.implementation.jackson.v
                @Override // java.util.function.Supplier
                public final Object get() {
                    return HeaderCollectionHandler.u(name, simpleName);
                }
            }, e2);
            return false;
        }
    }
}
