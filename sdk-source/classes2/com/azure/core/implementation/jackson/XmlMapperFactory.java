package com.azure.core.implementation.jackson;

import com.azure.core.implementation.ReflectionUtils;
import com.azure.core.implementation.ReflectiveInvoker;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import com.azure.core.util.tracing.Tracer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.cfg.MapperBuilder;
import com.fasterxml.jackson.databind.cfg.PackageVersion;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class XmlMapperFactory {
    public final ReflectiveInvoker a;
    public final ReflectiveInvoker b;
    public final ReflectiveInvoker c;
    public final Object d;
    public final ReflectiveInvoker e;
    public final Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1229h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ClientLogger f1227i = new ClientLogger((Class<?>) XmlMapperFactory.class);
    public static final XmlMapperFactory INSTANCE = new XmlMapperFactory();

    public XmlMapperFactory() {
        ClassLoader classLoader = XmlMapperFactory.class.getClassLoader();
        try {
            Class<?> cls = Class.forName("com.fasterxml.jackson.dataformat.xml.XmlMapper", true, classLoader);
            Class<?> cls2 = Class.forName("com.fasterxml.jackson.dataformat.xml.XmlMapper$Builder", true, classLoader);
            Class<?> cls3 = Class.forName("com.fasterxml.jackson.dataformat.xml.deser.FromXmlParser$Feature", true, classLoader);
            Class<?> cls4 = Class.forName("com.fasterxml.jackson.dataformat.xml.ser.ToXmlGenerator$Feature", true, classLoader);
            ReflectiveInvoker methodInvoker = ReflectionUtils.getMethodInvoker(cls, cls.getDeclaredMethod(Tracer.SPAN_BUILDER_KEY, null), false);
            ReflectiveInvoker methodInvoker2 = ReflectionUtils.getMethodInvoker(cls2, cls2.getDeclaredMethod("defaultUseWrapper", Boolean.TYPE), false);
            ReflectiveInvoker methodInvoker3 = ReflectionUtils.getMethodInvoker(cls2, cls2.getDeclaredMethod("enable", Array.newInstance(cls4, 0).getClass()), false);
            Object obj = cls4.getDeclaredField("WRITE_XML_DECLARATION").get(null);
            ReflectiveInvoker methodInvoker4 = ReflectionUtils.getMethodInvoker(cls2, cls2.getDeclaredMethod("enable", Array.newInstance(cls3, 0).getClass()), false);
            Object obj2 = cls3.getDeclaredField("EMPTY_ELEMENT_AS_NULL").get(null);
            this.a = methodInvoker;
            this.b = methodInvoker2;
            this.c = methodInvoker3;
            this.d = obj;
            this.e = methodInvoker4;
            this.f = obj2;
            this.f1228g = PackageVersion.VERSION.getMinorVersion() >= 12;
        } catch (Throwable th) {
            if ((th instanceof Error) && !(th instanceof LinkageError)) {
                throw ((Error) f1227i.logThrowableAsError(th));
            }
            throw f1227i.logExceptionAsError(new IllegalStateException("Failed to retrieve invoker used to create XmlMapper. XML serialization won't be supported until 'com.fasterxml.jackson.dataformat:jackson-dataformat-xml' is added to the classpath or updated to a supported version. " + JacksonVersion.e(), th));
        }
    }

    public ObjectMapper createXmlMapper() {
        try {
            MapperBuilder mapperBuilderI = ObjectMapperFactory.i((MapperBuilder) this.a.invokeStatic(new Object[0]));
            this.b.invokeWithArguments(mapperBuilderI, Boolean.FALSE);
            this.c.invokeWithArguments(mapperBuilderI, this.d);
            this.e.invokeWithArguments(mapperBuilderI, this.f);
            ObjectMapper objectMapperBuild = mapperBuilderI.build();
            if (!this.f1228g || !this.f1229h) {
                return objectMapperBuild;
            }
            try {
                return JacksonDatabind212.a(objectMapperBuild);
            } catch (Throwable th) {
                if (th instanceof LinkageError) {
                    this.f1229h = false;
                    f1227i.log(LogLevel.VERBOSE, new c0(), th);
                }
                throw th;
            }
        } catch (Exception e) {
            if (e instanceof RuntimeException) {
                throw f1227i.logExceptionAsError((RuntimeException) e);
            }
            throw f1227i.logExceptionAsError(new IllegalStateException("Unable to create XmlMapper instance.", e));
        }
    }
}
