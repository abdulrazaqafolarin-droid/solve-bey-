package com.azure.core.implementation;

import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ReflectionUtilsMethodHandle implements ReflectionUtilsApi {
    public static final ClientLogger a = new ClientLogger((Class<?>) ReflectionUtilsMethodHandle.class);
    public static final boolean b;
    public static final MethodHandle c;
    public static final MethodHandle d;
    public static final MethodHandle e;
    public static final MethodHandle f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final MethodHandle f1208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final MethodHandle f1209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final MethodHandles.Lookup f1210i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f1211j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final MethodHandle f1212k;

    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3 A[Catch: ReflectiveOperationException -> 0x00b7, TryCatch #6 {ReflectiveOperationException -> 0x00b7, blocks: (B:32:0x00a5, B:34:0x00b3, B:37:0x00b9), top: B:57:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        MethodHandle methodHandleUnreflect;
        MethodHandle methodHandleUnreflect2;
        MethodHandle methodHandleUnreflect3;
        MethodHandle methodHandleUnreflect4;
        MethodHandle methodHandleFindStatic;
        MethodHandle methodHandleUnreflect5;
        boolean z;
        Object objInvokeWithArguments;
        Constructor<?> declaredConstructor;
        MethodHandles.Lookup lookup = MethodHandles.lookup();
        MethodHandle methodHandleUnreflectConstructor = null;
        try {
            Class<?> cls = Class.forName("java.lang.Module");
            methodHandleUnreflect2 = lookup.unreflect(Class.class.getDeclaredMethod("getModule", null));
            try {
                methodHandleUnreflect3 = lookup.unreflect(cls.getDeclaredMethod("isNamed", null));
                try {
                    methodHandleUnreflect4 = lookup.unreflect(cls.getDeclaredMethod("addReads", cls));
                    try {
                        methodHandleFindStatic = lookup.findStatic(MethodHandles.class, "privateLookupIn", MethodType.methodType(MethodHandles.Lookup.class, Class.class, MethodHandles.Lookup.class));
                        try {
                            methodHandleUnreflect5 = lookup.unreflect(cls.getDeclaredMethod("isOpen", String.class));
                            try {
                                methodHandleUnreflect = lookup.unreflect(cls.getDeclaredMethod("isOpen", String.class, cls));
                                try {
                                    objInvokeWithArguments = methodHandleUnreflect2.invokeWithArguments(ReflectionUtils.class);
                                    z = true;
                                } catch (Throwable th) {
                                    th = th;
                                    if (!(th instanceof Error)) {
                                        throw th;
                                    }
                                    a.log(LogLevel.INFORMATIONAL, new Supplier() { // from class: com.azure.core.implementation.x
                                        @Override // java.util.function.Supplier
                                        public final Object get() {
                                            return ReflectionUtilsMethodHandle.h();
                                        }
                                    }, th);
                                    z = false;
                                    objInvokeWithArguments = null;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                methodHandleUnreflect = null;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            methodHandleUnreflect = null;
                            methodHandleUnreflect5 = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        methodHandleUnreflect = null;
                        methodHandleFindStatic = null;
                        methodHandleUnreflect5 = methodHandleFindStatic;
                        if (!(th instanceof Error)) {
                            throw th;
                        }
                        a.log(LogLevel.INFORMATIONAL, new Supplier() { // from class: com.azure.core.implementation.x
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                return ReflectionUtilsMethodHandle.h();
                            }
                        }, th);
                        z = false;
                        objInvokeWithArguments = null;
                        if (!z) {
                            try {
                                declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class);
                                if (!declaredConstructor.isAccessible()) {
                                    declaredConstructor.setAccessible(true);
                                }
                                methodHandleUnreflectConstructor = lookup.unreflectConstructor(declaredConstructor);
                            } catch (ReflectiveOperationException e2) {
                                throw a.logExceptionAsError(new RuntimeException("Unable to use package-private MethodHandles.Lookup constructor.", e2));
                            }
                        }
                        b = z;
                        c = methodHandleUnreflect2;
                        d = methodHandleUnreflect3;
                        e = methodHandleUnreflect4;
                        f = methodHandleFindStatic;
                        f1208g = methodHandleUnreflect5;
                        f1209h = methodHandleUnreflect;
                        f1210i = lookup;
                        f1211j = objInvokeWithArguments;
                        f1212k = methodHandleUnreflectConstructor;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    methodHandleUnreflect = null;
                    methodHandleUnreflect4 = null;
                    methodHandleFindStatic = methodHandleUnreflect4;
                    methodHandleUnreflect5 = methodHandleFindStatic;
                    if (!(th instanceof Error)) {
                        throw th;
                    }
                    a.log(LogLevel.INFORMATIONAL, new Supplier() { // from class: com.azure.core.implementation.x
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return ReflectionUtilsMethodHandle.h();
                        }
                    }, th);
                    z = false;
                    objInvokeWithArguments = null;
                    if (!z) {
                        declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class);
                        if (!declaredConstructor.isAccessible()) {
                            declaredConstructor.setAccessible(true);
                        }
                        methodHandleUnreflectConstructor = lookup.unreflectConstructor(declaredConstructor);
                    }
                    b = z;
                    c = methodHandleUnreflect2;
                    d = methodHandleUnreflect3;
                    e = methodHandleUnreflect4;
                    f = methodHandleFindStatic;
                    f1208g = methodHandleUnreflect5;
                    f1209h = methodHandleUnreflect;
                    f1210i = lookup;
                    f1211j = objInvokeWithArguments;
                    f1212k = methodHandleUnreflectConstructor;
                }
            } catch (Throwable th6) {
                th = th6;
                methodHandleUnreflect = null;
                methodHandleUnreflect3 = null;
                methodHandleUnreflect4 = methodHandleUnreflect3;
                methodHandleFindStatic = methodHandleUnreflect4;
                methodHandleUnreflect5 = methodHandleFindStatic;
                if (!(th instanceof Error)) {
                    throw th;
                }
                a.log(LogLevel.INFORMATIONAL, new Supplier() { // from class: com.azure.core.implementation.x
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return ReflectionUtilsMethodHandle.h();
                    }
                }, th);
                z = false;
                objInvokeWithArguments = null;
                if (!z) {
                    declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class);
                    if (!declaredConstructor.isAccessible()) {
                        declaredConstructor.setAccessible(true);
                    }
                    methodHandleUnreflectConstructor = lookup.unreflectConstructor(declaredConstructor);
                }
                b = z;
                c = methodHandleUnreflect2;
                d = methodHandleUnreflect3;
                e = methodHandleUnreflect4;
                f = methodHandleFindStatic;
                f1208g = methodHandleUnreflect5;
                f1209h = methodHandleUnreflect;
                f1210i = lookup;
                f1211j = objInvokeWithArguments;
                f1212k = methodHandleUnreflectConstructor;
            }
        } catch (Throwable th7) {
            th = th7;
            methodHandleUnreflect = null;
            methodHandleUnreflect2 = null;
            methodHandleUnreflect3 = null;
        }
        if (!z) {
            declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            methodHandleUnreflectConstructor = lookup.unreflectConstructor(declaredConstructor);
        }
        b = z;
        c = methodHandleUnreflect2;
        d = methodHandleUnreflect3;
        e = methodHandleUnreflect4;
        f = methodHandleFindStatic;
        f1208g = methodHandleUnreflect5;
        f1209h = methodHandleUnreflect;
        f1210i = lookup;
        f1211j = objInvokeWithArguments;
        f1212k = methodHandleUnreflectConstructor;
    }

    public static MethodHandles.Lookup f(Class<?> cls, boolean z) throws Exception {
        try {
            if (!b) {
                return (MethodHandles.Lookup) f1212k.invoke(cls);
            }
            if (!z) {
                return MethodHandles.publicLookup();
            }
            Object objInvoke = (Object) c.invoke(cls);
            if (!(boolean) d.invoke(objInvoke)) {
                e.invokeWithArguments(f1211j, objInvoke);
                return i(cls);
            }
            Object obj = f1211j;
            if (objInvoke == obj) {
                return f1210i;
            }
            String name = cls.getPackage().getName();
            if (!((Boolean) f1208g.invokeWithArguments(objInvoke, name)).booleanValue() && !((Boolean) f1209h.invokeWithArguments(objInvoke, name, obj)).booleanValue()) {
                return MethodHandles.publicLookup();
            }
            e.invokeWithArguments(obj, objInvoke);
            return i(cls);
        } catch (Throwable th) {
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw ((Exception) th);
        }
    }

    public static /* synthetic */ MethodHandles.Lookup g(Class cls) throws Exception {
        try {
            return (MethodHandles.Lookup) f.invokeExact(cls, f1210i);
        } catch (Throwable th) {
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw ((Exception) th);
        }
    }

    public static /* synthetic */ String h() {
        return "Unable to create MethodHandles to use Java 9+ MethodHandles.privateLookupIn. Will attempt to fallback to using the package-private constructor.";
    }

    public static MethodHandles.Lookup i(final Class<?> cls) throws Throwable {
        return System.getSecurityManager() == null ? (MethodHandles.Lookup) f.invokeExact(cls, f1210i) : (MethodHandles.Lookup) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: com.azure.core.implementation.y
            @Override // java.security.PrivilegedExceptionAction
            public final Object run() {
                return ReflectionUtilsMethodHandle.g(cls);
            }
        });
    }

    @Override // com.azure.core.implementation.ReflectionUtilsApi
    public ReflectiveInvoker a(Class<?> cls, Method method, boolean z) throws Exception {
        return new MethodHandleReflectiveInvoker(f(cls, z).unreflect(method));
    }

    @Override // com.azure.core.implementation.ReflectionUtilsApi
    public ReflectiveInvoker b(Class<?> cls, Constructor<?> constructor, boolean z) throws Exception {
        return new MethodHandleReflectiveInvoker(f(cls, z).unreflectConstructor(constructor));
    }

    @Override // com.azure.core.implementation.ReflectionUtilsApi
    public boolean c() {
        return b;
    }
}
