package com.azure.core.implementation.jackson;

import com.azure.core.implementation.ReflectionUtils;
import com.azure.core.implementation.ReflectiveInvoker;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.tracing.Tracer;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.databind.ObjectMapper;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class JacksonDatabind215 {
    public static final ClientLogger a = new ClientLogger((Class<?>) JacksonDatabind215.class);
    public static final ReflectiveInvoker b;
    public static final ReflectiveInvoker c;
    public static final ReflectiveInvoker d;
    public static final ReflectiveInvoker e;
    public static final boolean f;

    static {
        ReflectiveInvoker methodInvoker;
        ReflectiveInvoker methodInvoker2;
        ReflectiveInvoker methodInvoker3;
        ClassLoader classLoader = JacksonDatabind215.class.getClassLoader();
        ReflectiveInvoker methodInvoker4 = null;
        boolean z = false;
        try {
            Class<?> cls = Class.forName("com.fasterxml.jackson.core.StreamReadConstraints", true, classLoader);
            Class<?> cls2 = Class.forName("com.fasterxml.jackson.core.StreamReadConstraints$Builder", true, classLoader);
            methodInvoker2 = ReflectionUtils.getMethodInvoker(cls, cls.getDeclaredMethod(Tracer.SPAN_BUILDER_KEY, null), false);
            try {
                methodInvoker3 = ReflectionUtils.getMethodInvoker(cls2, cls2.getDeclaredMethod("maxStringLength", Integer.TYPE), false);
                try {
                    methodInvoker = ReflectionUtils.getMethodInvoker(cls2, cls2.getDeclaredMethod("build", null), false);
                    try {
                        methodInvoker4 = ReflectionUtils.getMethodInvoker(JsonFactory.class, JsonFactory.class.getDeclaredMethod("setStreamReadConstraints", cls), false);
                        z = true;
                    } catch (Throwable th) {
                        th = th;
                        if (!(th instanceof LinkageError)) {
                            if (!(th instanceof Error)) {
                                throw a.logExceptionAsError(new IllegalStateException(th));
                            }
                            throw th;
                        }
                        a.info("Attempted to create invoker for Jackson 2.15 features but failed. It's possible that your application will run without error even with this failure. The Azure SDKs only set updated StreamReadConstraints to allow for larger payloads to be handled.");
                    }
                } catch (Throwable th2) {
                    th = th2;
                    methodInvoker = null;
                }
            } catch (Throwable th3) {
                th = th3;
                methodInvoker = null;
                methodInvoker3 = null;
            }
        } catch (Throwable th4) {
            th = th4;
            methodInvoker = null;
            methodInvoker2 = null;
            methodInvoker3 = null;
        }
        b = methodInvoker2;
        c = methodInvoker3;
        d = methodInvoker;
        e = methodInvoker4;
        f = z;
    }

    public static ObjectMapper a(ObjectMapper objectMapper) {
        if (!f) {
            return objectMapper;
        }
        try {
            Object objInvokeStatic = b.invokeStatic(new Object[0]);
            c.invokeWithArguments(objInvokeStatic, 52428800);
            e.invokeWithArguments(objectMapper.tokenStreamFactory(), d.invokeWithArguments(objInvokeStatic, new Object[0]));
            return objectMapper;
        } catch (Exception e2) {
            if (e2 instanceof RuntimeException) {
                throw a.logExceptionAsError((RuntimeException) e2);
            }
            throw a.logExceptionAsError(new IllegalStateException(e2));
        }
    }
}
