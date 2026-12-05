package com.azure.core.util.serializer;

import com.azure.core.http.HttpHeaders;
import com.azure.core.implementation.AccessibleByteArrayOutputStream;
import com.azure.core.implementation.ImplUtils;
import com.azure.core.implementation.ReflectionSerializable;
import com.azure.core.implementation.TypeUtil;
import com.azure.core.implementation.jackson.ObjectMapperShim;
import com.azure.core.util.Configuration;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.DateTimeRfc1123;
import com.azure.core.util.ExpandableStringEnum;
import com.azure.core.util.Header;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import com.azure.json.JsonSerializable;
import com.azure.xml.XmlSerializable;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.lang.reflect.Type;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class JacksonAdapter implements SerializerAdapter {
    public static final ClientLogger e = new ClientLogger((Class<?>) JacksonAdapter.class);
    public static boolean f = Boolean.parseBoolean(Configuration.getGlobalConfiguration().get("AZURE_JACKSON_ADAPTER_USE_ACCESS_HELPER"));
    public final ObjectMapperShim a;
    public final ObjectMapperShim b;
    public ObjectMapper c;
    public ObjectMapper d;

    public enum GlobalSerializerAdapter {
        SERIALIZER_ADAPTER(new JacksonAdapter());

        private final SerializerAdapter serializerAdapter;

        GlobalSerializerAdapter(SerializerAdapter serializerAdapter) {
            this.serializerAdapter = serializerAdapter;
        }

        public final SerializerAdapter g() {
            return this.serializerAdapter;
        }
    }

    public enum GlobalXmlMapper {
        XML_MAPPER(ObjectMapperShim.createXmlMapper());

        private final ObjectMapperShim xmlMapper;

        GlobalXmlMapper(ObjectMapperShim objectMapperShim) {
            this.xmlMapper = objectMapperShim;
        }

        public final ObjectMapperShim g() {
            return this.xmlMapper;
        }
    }

    @FunctionalInterface
    public interface IOExceptionCallable {
        Object call() throws IOException;
    }

    public JacksonAdapter() {
        this(new BiConsumer() { // from class: com.azure.core.util.serializer.b
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                JacksonAdapter.y((ObjectMapper) obj, (ObjectMapper) obj2);
            }
        });
    }

    public static /* synthetic */ String D(Object obj) {
        return "Failed to serialize " + obj.getClass() + " to JSON.";
    }

    public static String G(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length && str.charAt(i2) == '\"') {
            i2++;
        }
        if (i2 == length) {
            return "";
        }
        int i3 = length - 1;
        while (i3 >= 0 && str.charAt(i3) == '\"') {
            i3--;
        }
        return str.substring(i2, i3 + 1);
    }

    public static Object H(final IOExceptionCallable iOExceptionCallable) throws IOException {
        if (!f) {
            return iOExceptionCallable.call();
        }
        try {
            Objects.requireNonNull(iOExceptionCallable);
            return AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: com.azure.core.util.serializer.d
                @Override // java.security.PrivilegedExceptionAction
                public final Object run() {
                    return iOExceptionCallable.call();
                }
            });
        } catch (PrivilegedActionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw e.logExceptionAsError(new RuntimeException(cause));
        }
    }

    public static SerializerAdapter createDefaultSerializerAdapter() {
        return GlobalSerializerAdapter.SERIALIZER_ADAPTER.g();
    }

    public static Object q(String str, Type type) throws IOException {
        if (type == String.class || type == CharSequence.class) {
            return str;
        }
        if (type == Integer.TYPE || type == Integer.class) {
            return Integer.valueOf(Integer.parseInt(str));
        }
        if (type == Character.TYPE || type == Character.class) {
            if (CoreUtils.isNullOrEmpty(str)) {
                return null;
            }
            return Character.valueOf(str.charAt(0));
        }
        if (type == Byte.TYPE || type == Byte.class) {
            if (CoreUtils.isNullOrEmpty(str)) {
                return null;
            }
            return Byte.valueOf((byte) str.charAt(0));
        }
        if (type == byte[].class) {
            if (CoreUtils.isNullOrEmpty(str)) {
                return null;
            }
            return str.getBytes(StandardCharsets.UTF_8);
        }
        if (type == Long.TYPE || type == Long.class) {
            return Long.valueOf(Long.parseLong(str));
        }
        if (type == Short.TYPE || type == Short.class) {
            return Short.valueOf(Short.parseShort(str));
        }
        if (type == Float.TYPE || type == Float.class) {
            return Float.valueOf(Float.parseFloat(str));
        }
        if (type == Double.TYPE || type == Double.class) {
            return Double.valueOf(Double.parseDouble(str));
        }
        if (type == Boolean.TYPE || type == Boolean.class) {
            return Boolean.valueOf(Boolean.parseBoolean(str));
        }
        if (type == OffsetDateTime.class) {
            return OffsetDateTime.parse(str);
        }
        if (type == DateTimeRfc1123.class) {
            return new DateTimeRfc1123(str);
        }
        if (type == URL.class) {
            try {
                return ImplUtils.createUrl(str);
            } catch (MalformedURLException e2) {
                throw new IOException(e2);
            }
        }
        if (type == URI.class) {
            return URI.create(str);
        }
        if (type == UUID.class) {
            return UUID.fromString(str);
        }
        if (type == LocalDate.class) {
            return LocalDate.parse(str);
        }
        Class cls = (Class) type;
        if (Enum.class.isAssignableFrom(cls)) {
            return Enum.valueOf(cls, str);
        }
        if (ExpandableStringEnum.class.isAssignableFrom(cls)) {
            try {
                return ((Class) type).getDeclaredMethod("fromString", String.class).invoke(null, str);
            } catch (ReflectiveOperationException e3) {
                throw new IOException(e3);
            }
        }
        throw new IllegalStateException("Unsupported text Content-Type Type: " + type);
    }

    public static byte[] s(InputStream inputStream) throws IOException {
        AccessibleByteArrayOutputStream accessibleByteArrayOutputStream = new AccessibleByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return accessibleByteArrayOutputStream.toByteArray();
            }
            accessibleByteArrayOutputStream.write(bArr, 0, i2);
        }
    }

    public final /* synthetic */ Object A(SerializerEncoding serializerEncoding, Object obj) throws IOException {
        if (serializerEncoding == SerializerEncoding.XML) {
            return ReflectionSerializable.supportsXmlSerializable(obj.getClass()) ? ReflectionSerializable.serializeXmlSerializableToString((XmlSerializable) obj) : r().writeValueAsString(obj);
        }
        if (serializerEncoding == SerializerEncoding.TEXT) {
            return obj.toString();
        }
        return ReflectionSerializable.supportsJsonSerializable(obj.getClass()) ? ReflectionSerializable.serializeJsonSerializableToString((JsonSerializable) obj) : this.a.writeValueAsString(obj);
    }

    public final /* synthetic */ Object B(SerializerEncoding serializerEncoding, Object obj, OutputStream outputStream) throws IOException {
        if (serializerEncoding == SerializerEncoding.XML) {
            if (ReflectionSerializable.supportsXmlSerializable(obj.getClass())) {
                ReflectionSerializable.serializeXmlSerializableIntoOutputStream((XmlSerializable) obj, outputStream);
                return null;
            }
            r().writeValue(outputStream, obj);
            return null;
        }
        if (serializerEncoding == SerializerEncoding.TEXT) {
            outputStream.write(obj.toString().getBytes(StandardCharsets.UTF_8));
            return null;
        }
        if (ReflectionSerializable.supportsJsonSerializable(obj.getClass())) {
            ReflectionSerializable.serializeJsonSerializableIntoOutputStream((JsonSerializable) obj, outputStream);
            return null;
        }
        this.a.writeValue(outputStream, obj);
        return null;
    }

    public final /* synthetic */ Object C(List list, CollectionFormat collectionFormat) throws IOException {
        return serializeIterable(list, collectionFormat);
    }

    public final /* synthetic */ Object E(final Object obj) throws IOException {
        try {
            return G(serialize(obj, SerializerEncoding.JSON));
        } catch (IOException e2) {
            e.log(LogLevel.WARNING, new Supplier() { // from class: com.azure.core.util.serializer.e
                @Override // java.util.function.Supplier
                public final Object get() {
                    return JacksonAdapter.D(obj);
                }
            }, e2);
            return null;
        }
    }

    public final /* synthetic */ Object F(SerializerEncoding serializerEncoding, Object obj) throws IOException {
        if (serializerEncoding == SerializerEncoding.XML) {
            return ReflectionSerializable.supportsXmlSerializable(obj.getClass()) ? ReflectionSerializable.serializeXmlSerializableToBytes((XmlSerializable) obj) : r().writeValueAsBytes(obj);
        }
        if (serializerEncoding == SerializerEncoding.TEXT) {
            return obj.toString().getBytes(StandardCharsets.UTF_8);
        }
        return ReflectionSerializable.supportsJsonSerializable(obj.getClass()) ? ReflectionSerializable.serializeJsonSerializableToBytes((JsonSerializable) obj) : this.a.writeValueAsBytes(obj);
    }

    @Override // com.azure.core.util.serializer.SerializerAdapter
    public <T> T deserialize(final String str, final Type type, final SerializerEncoding serializerEncoding) throws IOException {
        if (CoreUtils.isNullOrEmpty(str)) {
            return null;
        }
        return (T) H(new IOExceptionCallable() { // from class: com.azure.core.util.serializer.i
            @Override // com.azure.core.util.serializer.JacksonAdapter.IOExceptionCallable
            public final Object call() {
                return this.a.v(serializerEncoding, type, str);
            }
        });
    }

    @Override // com.azure.core.util.serializer.SerializerAdapter
    public <T> T deserializeHeader(final Header header, final Type type) throws IOException {
        return (T) H(new IOExceptionCallable() { // from class: com.azure.core.util.serializer.g
            @Override // com.azure.core.util.serializer.JacksonAdapter.IOExceptionCallable
            public final Object call() {
                return this.a.x(header, type);
            }
        });
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void z(ObjectMapper objectMapper, ObjectMapper objectMapper2, BiConsumer<ObjectMapper, ObjectMapper> biConsumer) {
        this.c = objectMapper;
        this.d = objectMapper2;
        biConsumer.accept(objectMapper, objectMapper2);
    }

    public final ObjectMapperShim r() {
        return GlobalXmlMapper.XML_MAPPER.g();
    }

    @Override // com.azure.core.util.serializer.SerializerAdapter
    public String serialize(final Object obj, final SerializerEncoding serializerEncoding) throws IOException {
        if (obj == null) {
            return null;
        }
        return (String) H(new IOExceptionCallable() { // from class: com.azure.core.util.serializer.c
            @Override // com.azure.core.util.serializer.JacksonAdapter.IOExceptionCallable
            public final Object call() {
                return this.a.A(serializerEncoding, obj);
            }
        });
    }

    @Override // com.azure.core.util.serializer.SerializerAdapter
    public String serializeList(final List<?> list, final CollectionFormat collectionFormat) {
        try {
            return (String) H(new IOExceptionCallable() { // from class: com.azure.core.util.serializer.h
                @Override // com.azure.core.util.serializer.JacksonAdapter.IOExceptionCallable
                public final Object call() {
                    return this.a.C(list, collectionFormat);
                }
            });
        } catch (IOException e2) {
            throw e.logExceptionAsError(new UncheckedIOException(e2));
        }
    }

    @Override // com.azure.core.util.serializer.SerializerAdapter
    public String serializeRaw(final Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return (String) H(new IOExceptionCallable() { // from class: com.azure.core.util.serializer.n
                @Override // com.azure.core.util.serializer.JacksonAdapter.IOExceptionCallable
                public final Object call() {
                    return this.a.E(obj);
                }
            });
        } catch (IOException e2) {
            throw e.logExceptionAsError(new UncheckedIOException(e2));
        }
    }

    @Override // com.azure.core.util.serializer.SerializerAdapter
    public byte[] serializeToBytes(final Object obj, final SerializerEncoding serializerEncoding) throws IOException {
        if (obj == null) {
            return null;
        }
        return (byte[]) H(new IOExceptionCallable() { // from class: com.azure.core.util.serializer.m
            @Override // com.azure.core.util.serializer.JacksonAdapter.IOExceptionCallable
            public final Object call() {
                return this.a.F(serializerEncoding, obj);
            }
        });
    }

    @Deprecated
    public ObjectMapper serializer() {
        return this.c;
    }

    @Deprecated
    public ObjectMapper simpleMapper() {
        return this.d;
    }

    public final /* synthetic */ Object t(SerializerEncoding serializerEncoding, Type type, InputStream inputStream) throws IOException {
        if (serializerEncoding == SerializerEncoding.XML) {
            Class<?> rawClass = TypeUtil.getRawClass(type);
            return ReflectionSerializable.supportsXmlSerializable(rawClass) ? ReflectionSerializable.deserializeAsXmlSerializable(rawClass, s(inputStream)) : r().readValue(inputStream, type);
        }
        if (serializerEncoding != SerializerEncoding.TEXT) {
            Class<?> rawClass2 = TypeUtil.getRawClass(type);
            return ReflectionSerializable.supportsJsonSerializable(rawClass2) ? ReflectionSerializable.deserializeAsJsonSerializable(rawClass2, s(inputStream)) : this.a.readValue(inputStream, type);
        }
        AccessibleByteArrayOutputStream accessibleByteArrayOutputStream = new AccessibleByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return q(accessibleByteArrayOutputStream.bomAwareToString(null), type);
            }
            accessibleByteArrayOutputStream.write(bArr, 0, i2);
        }
    }

    public final /* synthetic */ Object u(HttpHeaders httpHeaders, Type type) throws IOException {
        return this.b.deserialize(httpHeaders, type);
    }

    public final /* synthetic */ Object v(SerializerEncoding serializerEncoding, Type type, String str) throws IOException {
        if (serializerEncoding == SerializerEncoding.XML) {
            Class<?> rawClass = TypeUtil.getRawClass(type);
            return ReflectionSerializable.supportsXmlSerializable(rawClass) ? ReflectionSerializable.deserializeAsXmlSerializable(rawClass, str.getBytes(StandardCharsets.UTF_8)) : r().readValue(str, type);
        }
        if (serializerEncoding == SerializerEncoding.TEXT) {
            return q(str, type);
        }
        Class<?> rawClass2 = TypeUtil.getRawClass(type);
        return ReflectionSerializable.supportsJsonSerializable(rawClass2) ? ReflectionSerializable.deserializeAsJsonSerializable(rawClass2, str.getBytes(StandardCharsets.UTF_8)) : this.a.readValue(str, type);
    }

    public final /* synthetic */ Object w(SerializerEncoding serializerEncoding, Type type, byte[] bArr) throws IOException {
        if (serializerEncoding == SerializerEncoding.XML) {
            Class<?> rawClass = TypeUtil.getRawClass(type);
            return ReflectionSerializable.supportsXmlSerializable(rawClass) ? ReflectionSerializable.deserializeAsXmlSerializable(rawClass, bArr) : r().readValue(bArr, type);
        }
        if (serializerEncoding == SerializerEncoding.TEXT) {
            return q(CoreUtils.bomAwareToString(bArr, null), type);
        }
        Class<?> rawClass2 = TypeUtil.getRawClass(type);
        return ReflectionSerializable.supportsJsonSerializable(rawClass2) ? ReflectionSerializable.deserializeAsJsonSerializable(rawClass2, bArr) : this.a.readValue(bArr, type);
    }

    public final /* synthetic */ Object x(Header header, Type type) throws IOException {
        return this.b.readValue(header.getValue(), type);
    }

    @Deprecated
    public JacksonAdapter(final BiConsumer<ObjectMapper, ObjectMapper> biConsumer) {
        Objects.requireNonNull(biConsumer, "'configureSerialization' cannot be null.");
        this.b = ObjectMapperShim.createHeaderMapper();
        this.a = ObjectMapperShim.createJsonMapper(ObjectMapperShim.createSimpleMapper(), new BiConsumer() { // from class: com.azure.core.util.serializer.f
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                this.a.z(biConsumer, (ObjectMapper) obj, (ObjectMapper) obj2);
            }
        });
    }

    @Override // com.azure.core.util.serializer.SerializerAdapter
    public void serialize(final Object obj, final SerializerEncoding serializerEncoding, final OutputStream outputStream) throws IOException {
        if (obj == null) {
            return;
        }
        H(new IOExceptionCallable() { // from class: com.azure.core.util.serializer.a
            @Override // com.azure.core.util.serializer.JacksonAdapter.IOExceptionCallable
            public final Object call() {
                return this.a.B(serializerEncoding, obj, outputStream);
            }
        });
    }

    @Override // com.azure.core.util.serializer.SerializerAdapter
    public <T> T deserialize(final byte[] bArr, final Type type, final SerializerEncoding serializerEncoding) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        return (T) H(new IOExceptionCallable() { // from class: com.azure.core.util.serializer.k
            @Override // com.azure.core.util.serializer.JacksonAdapter.IOExceptionCallable
            public final Object call() {
                return this.a.w(serializerEncoding, type, bArr);
            }
        });
    }

    @Override // com.azure.core.util.serializer.SerializerAdapter
    public <T> T deserialize(final InputStream inputStream, final Type type, final SerializerEncoding serializerEncoding) throws IOException {
        if (inputStream == null) {
            return null;
        }
        return (T) H(new IOExceptionCallable() { // from class: com.azure.core.util.serializer.l
            @Override // com.azure.core.util.serializer.JacksonAdapter.IOExceptionCallable
            public final Object call() {
                return this.a.t(serializerEncoding, type, inputStream);
            }
        });
    }

    @Override // com.azure.core.util.serializer.SerializerAdapter
    public <T> T deserialize(final HttpHeaders httpHeaders, final Type type) throws IOException {
        return (T) H(new IOExceptionCallable() { // from class: com.azure.core.util.serializer.j
            @Override // com.azure.core.util.serializer.JacksonAdapter.IOExceptionCallable
            public final Object call() {
                return this.a.u(httpHeaders, type);
            }
        });
    }

    public static /* synthetic */ void y(ObjectMapper objectMapper, ObjectMapper objectMapper2) {
    }
}
