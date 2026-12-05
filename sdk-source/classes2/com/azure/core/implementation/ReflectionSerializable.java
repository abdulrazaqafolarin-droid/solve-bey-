package com.azure.core.implementation;

import com.azure.core.util.logging.ClientLogger;
import com.azure.json.JsonProviders;
import com.azure.json.JsonReader;
import com.azure.json.JsonSerializable;
import com.azure.json.JsonWriter;
import com.azure.xml.XmlReader;
import com.azure.xml.XmlSerializable;
import com.azure.xml.XmlWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import javax.xml.stream.XMLStreamException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ReflectionSerializable {
    public static final ClientLogger a = new ClientLogger((Class<?>) ReflectionSerializable.class);
    public static final Map<Class<?>, ReflectiveInvoker> b = new ConcurrentHashMap();
    public static final Map<Class<?>, ReflectiveInvoker> c = new ConcurrentHashMap();

    public static Object deserializeAsJsonSerializable(final Class<?> cls, byte[] bArr) throws IOException {
        Map<Class<?>, ReflectiveInvoker> map = b;
        if (map.size() >= 10000) {
            map.clear();
        }
        ReflectiveInvoker reflectiveInvokerComputeIfAbsent = map.computeIfAbsent(cls, new Function() { // from class: com.azure.core.implementation.s
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ReflectionSerializable.e(cls, (Class) obj);
            }
        });
        try {
            JsonReader jsonReaderCreateReader = JsonProviders.createReader(bArr);
            try {
                Object objInvokeStatic = reflectiveInvokerComputeIfAbsent.invokeStatic(jsonReaderCreateReader);
                if (jsonReaderCreateReader != null) {
                    jsonReaderCreateReader.close();
                }
                return objInvokeStatic;
            } catch (Throwable th) {
                if (jsonReaderCreateReader != null) {
                    try {
                        jsonReaderCreateReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (th3 instanceof IOException) {
                throw ((IOException) th3);
            }
            if (th3 instanceof Exception) {
                throw new IOException(th3);
            }
            throw ((Error) th3);
        }
    }

    public static Object deserializeAsXmlSerializable(final Class<?> cls, byte[] bArr) throws IOException {
        Map<Class<?>, ReflectiveInvoker> map = c;
        if (map.size() >= 10000) {
            map.clear();
        }
        ReflectiveInvoker reflectiveInvokerComputeIfAbsent = map.computeIfAbsent(cls, new Function() { // from class: com.azure.core.implementation.u
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ReflectionSerializable.f(cls, (Class) obj);
            }
        });
        try {
            XmlReader xmlReaderFromBytes = XmlReader.fromBytes(bArr);
            try {
                Object objInvokeStatic = reflectiveInvokerComputeIfAbsent.invokeStatic(xmlReaderFromBytes);
                if (xmlReaderFromBytes != null) {
                    xmlReaderFromBytes.close();
                }
                return objInvokeStatic;
            } catch (Throwable th) {
                if (xmlReaderFromBytes != null) {
                    try {
                        xmlReaderFromBytes.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (th3 instanceof IOException) {
                throw ((IOException) th3);
            }
            if (th3 instanceof Exception) {
                throw new IOException(th3);
            }
            throw ((Error) th3);
        }
    }

    public static /* synthetic */ ReflectiveInvoker e(Class cls, Class cls2) {
        try {
            return ReflectionUtils.getMethodInvoker(cls2, cls.getDeclaredMethod("fromJson", JsonReader.class));
        } catch (Exception e) {
            throw a.logExceptionAsError(new IllegalStateException(e));
        }
    }

    public static /* synthetic */ ReflectiveInvoker f(Class cls, Class cls2) {
        try {
            return ReflectionUtils.getMethodInvoker(cls, cls.getDeclaredMethod("fromXml", XmlReader.class));
        } catch (Exception e) {
            throw a.logExceptionAsError(new IllegalStateException(e));
        }
    }

    public static /* synthetic */ String g(AccessibleByteArrayOutputStream accessibleByteArrayOutputStream) {
        return accessibleByteArrayOutputStream.toString(StandardCharsets.UTF_8);
    }

    public static /* synthetic */ String h(AccessibleByteArrayOutputStream accessibleByteArrayOutputStream) {
        return accessibleByteArrayOutputStream.toString(StandardCharsets.UTF_8);
    }

    public static <T> T i(JsonSerializable<?> jsonSerializable, Function<AccessibleByteArrayOutputStream, T> function) throws IOException {
        AccessibleByteArrayOutputStream accessibleByteArrayOutputStream = new AccessibleByteArrayOutputStream();
        try {
            JsonWriter jsonWriterCreateWriter = JsonProviders.createWriter(accessibleByteArrayOutputStream);
            try {
                jsonWriterCreateWriter.writeJson(jsonSerializable).flush();
                T tApply = function.apply(accessibleByteArrayOutputStream);
                jsonWriterCreateWriter.close();
                accessibleByteArrayOutputStream.close();
                return tApply;
            } catch (Throwable th) {
                if (jsonWriterCreateWriter != null) {
                    try {
                        jsonWriterCreateWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                accessibleByteArrayOutputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static <T> T j(XmlSerializable<?> xmlSerializable, Function<AccessibleByteArrayOutputStream, T> function) throws IOException {
        try {
            AccessibleByteArrayOutputStream accessibleByteArrayOutputStream = new AccessibleByteArrayOutputStream();
            try {
                XmlWriter stream = XmlWriter.toStream(accessibleByteArrayOutputStream);
                try {
                    stream.writeStartDocument();
                    stream.writeXml(xmlSerializable);
                    stream.flush();
                    T tApply = function.apply(accessibleByteArrayOutputStream);
                    stream.close();
                    accessibleByteArrayOutputStream.close();
                    return tApply;
                } catch (Throwable th) {
                    if (stream != null) {
                        try {
                            stream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    accessibleByteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (XMLStreamException e) {
            throw new IOException((Throwable) e);
        }
    }

    public static void serializeJsonSerializableIntoOutputStream(JsonSerializable<?> jsonSerializable, OutputStream outputStream) throws IOException {
        JsonWriter jsonWriterCreateWriter = JsonProviders.createWriter(outputStream);
        try {
            jsonWriterCreateWriter.writeJson(jsonSerializable).flush();
            jsonWriterCreateWriter.close();
        } catch (Throwable th) {
            if (jsonWriterCreateWriter != null) {
                try {
                    jsonWriterCreateWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static ByteBuffer serializeJsonSerializableToByteBuffer(JsonSerializable<?> jsonSerializable) throws IOException {
        return (ByteBuffer) i(jsonSerializable, new r());
    }

    public static byte[] serializeJsonSerializableToBytes(JsonSerializable<?> jsonSerializable) throws IOException {
        return (byte[]) i(jsonSerializable, new t());
    }

    public static String serializeJsonSerializableToString(JsonSerializable<?> jsonSerializable) throws IOException {
        return (String) i(jsonSerializable, new Function() { // from class: com.azure.core.implementation.v
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ReflectionSerializable.g((AccessibleByteArrayOutputStream) obj);
            }
        });
    }

    public static void serializeXmlSerializableIntoOutputStream(XmlSerializable<?> xmlSerializable, OutputStream outputStream) throws IOException {
        try {
            XmlWriter stream = XmlWriter.toStream(outputStream);
            try {
                stream.writeStartDocument();
                stream.writeXml(xmlSerializable);
                stream.flush();
                stream.close();
            } catch (Throwable th) {
                if (stream != null) {
                    try {
                        stream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (XMLStreamException e) {
            throw new IOException((Throwable) e);
        }
    }

    public static ByteBuffer serializeXmlSerializableToByteBuffer(XmlSerializable<?> xmlSerializable) throws IOException {
        return (ByteBuffer) j(xmlSerializable, new r());
    }

    public static byte[] serializeXmlSerializableToBytes(XmlSerializable<?> xmlSerializable) throws IOException {
        return (byte[]) j(xmlSerializable, new t());
    }

    public static String serializeXmlSerializableToString(XmlSerializable<?> xmlSerializable) throws IOException {
        return (String) j(xmlSerializable, new Function() { // from class: com.azure.core.implementation.w
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ReflectionSerializable.h((AccessibleByteArrayOutputStream) obj);
            }
        });
    }

    public static boolean supportsJsonSerializable(Class<?> cls) {
        if (b.containsKey(cls)) {
            return true;
        }
        if (!JsonSerializable.class.isAssignableFrom(cls)) {
            return false;
        }
        boolean z = false;
        boolean z2 = false;
        for (Method method : cls.getDeclaredMethods()) {
            if (method.getName().equals("fromJson") && (method.getModifiers() & 8) != 0 && method.getParameterCount() == 1 && method.getParameterTypes()[0].equals(JsonReader.class)) {
                z = true;
            } else if (method.getName().equals("toJson") && method.getParameterCount() == 1 && method.getParameterTypes()[0].equals(JsonWriter.class)) {
                z2 = true;
            }
            if (z && z2) {
                return true;
            }
        }
        return false;
    }

    public static boolean supportsXmlSerializable(Class<?> cls) {
        if (c.containsKey(cls)) {
            return true;
        }
        if (!XmlSerializable.class.isAssignableFrom(cls)) {
            return false;
        }
        boolean z = false;
        boolean z2 = false;
        for (Method method : cls.getDeclaredMethods()) {
            if (method.getName().equals("fromXml") && (method.getModifiers() & 8) != 0 && method.getParameterCount() == 2 && method.getParameterTypes()[0].equals(XmlReader.class) && method.getParameterTypes()[1].equals(String.class)) {
                z = true;
            } else if (method.getName().equals("toXml") && method.getParameterCount() == 2 && method.getParameterTypes()[0].equals(XmlWriter.class) && method.getParameterTypes()[1].equals(String.class)) {
                z2 = true;
            }
            if (z && z2) {
                return true;
            }
        }
        return false;
    }
}
