package com.azure.core.implementation.jackson;

import com.azure.core.util.Configuration;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.cfg.MapperBuilder;
import com.fasterxml.jackson.databind.cfg.PackageVersion;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ObjectMapperFactory {
    public static final ClientLogger c = new ClientLogger((Class<?>) ObjectMapperFactory.class);
    public static final boolean d = Boolean.parseBoolean(Configuration.getGlobalConfiguration().get("AZURE_JACKSON_ADAPTER_USE_ACCESS_HELPER"));
    public static final ObjectMapperFactory e = new ObjectMapperFactory();
    public final boolean a;
    public boolean b = true;

    public ObjectMapperFactory() {
        this.a = PackageVersion.VERSION.getMinorVersion() >= 15 && com.fasterxml.jackson.core.json.PackageVersion.VERSION.getMinorVersion() >= 15;
    }

    public static <S extends MapperBuilder<?, ?>> S i(S s) {
        MapperBuilder mapperBuilderVisibility = s.enable(new SerializationFeature[]{SerializationFeature.WRITE_EMPTY_JSON_ARRAYS}).enable(new DeserializationFeature[]{DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT}).enable(new DeserializationFeature[]{DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY}).disable(new SerializationFeature[]{SerializationFeature.WRITE_DATES_AS_TIMESTAMPS}).disable(new SerializationFeature[]{SerializationFeature.FAIL_ON_EMPTY_BEANS}).disable(new DeserializationFeature[]{DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES}).serializationInclusion(JsonInclude.Include.NON_NULL).addModule(new JavaTimeModule()).addModule(BinaryDataSerializer.d()).addModule(BinaryDataDeserializer.d()).addModule(ByteArraySerializer.d()).addModule(Base64UrlSerializer.d()).addModule(DateTimeSerializer.d()).addModule(DateTimeDeserializer.d()).addModule(DateTimeRfc1123Serializer.d()).addModule(DurationSerializer.d()).addModule(HttpHeadersSerializer.d()).addModule(GeoJsonSerializer.d()).addModule(GeoJsonDeserializer.l()).visibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
        PropertyAccessor propertyAccessor = PropertyAccessor.SETTER;
        JsonAutoDetect.Visibility visibility = JsonAutoDetect.Visibility.NONE;
        mapperBuilderVisibility.visibility(propertyAccessor, visibility).visibility(PropertyAccessor.GETTER, visibility).visibility(PropertyAccessor.IS_GETTER, visibility);
        return s;
    }

    public final ObjectMapper b(final ObjectMapper objectMapper) {
        if (!this.a || !this.b) {
            return objectMapper;
        }
        try {
            if (!d) {
                return JacksonDatabind215.a(objectMapper);
            }
            try {
                return (ObjectMapper) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: com.azure.core.implementation.jackson.d0
                    @Override // java.security.PrivilegedExceptionAction
                    public final Object run() {
                        return JacksonDatabind215.a(objectMapper);
                    }
                });
            } catch (PrivilegedActionException e2) {
                Throwable cause = e2.getCause();
                if (cause instanceof Error) {
                    throw ((Error) c.logThrowableAsError((Error) cause));
                }
                if (cause instanceof RuntimeException) {
                    throw c.logExceptionAsError((RuntimeException) cause);
                }
                throw c.logExceptionAsError(new RuntimeException(e2));
            }
        } catch (Throwable th) {
            if (th instanceof LinkageError) {
                this.b = false;
                c.log(LogLevel.VERBOSE, new c0(), th);
            }
            throw th;
        }
    }

    public ObjectMapper c() {
        return b(new ObjectMapper());
    }

    public ObjectMapper d() {
        return b(i(JsonMapper.builder()).enable(new MapperFeature[]{MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES}).addModule(JsonSerializableSerializer.d()).addModule(JsonSerializableDeserializer.d()).build());
    }

    public ObjectMapper e(ObjectMapper objectMapper) {
        ObjectMapper objectMapperB = b(i(JsonMapper.builder()).addModule(FlatteningSerializer.f(objectMapper)).addModule(FlatteningDeserializer.e(objectMapper)).build());
        return b(i(JsonMapper.builder()).addModule(AdditionalPropertiesSerializer.a(objectMapperB)).addModule(AdditionalPropertiesDeserializer.a(objectMapperB)).addModule(FlatteningSerializer.f(objectMapper)).addModule(FlatteningDeserializer.e(objectMapper)).addModule(JsonSerializableSerializer.d()).addModule(JsonSerializableDeserializer.d()).addModule(ResponseErrorDeserializer.a(objectMapper)).build());
    }

    public ObjectMapper f() {
        return b(new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT));
    }

    public ObjectMapper g() {
        return b(i(JsonMapper.builder()).build());
    }

    public ObjectMapper h() {
        return b(XmlMapperFactory.INSTANCE.createXmlMapper());
    }
}
