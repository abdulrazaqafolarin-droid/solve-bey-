package com.azure.core.implementation.jackson;

import com.azure.core.annotation.HeaderCollection;
import com.azure.core.http.HttpHeader;
import com.azure.core.http.HttpHeaders;
import com.azure.core.implementation.ReflectionSerializable;
import com.azure.core.implementation.ReflectionUtils;
import com.azure.core.implementation.ReflectiveInvoker;
import com.azure.core.implementation.TypeUtil;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ObjectMapperShim {
    public static final ClientLogger c = new ClientLogger((Class<?>) ObjectMapperShim.class);
    public static final Map<Type, JavaType> d = new ConcurrentHashMap();
    public static final Map<Type, ReflectiveInvoker> e = new ConcurrentHashMap();
    public static final ReflectiveInvoker f = ReflectionUtils.createNoOpInvoker();
    public final ObjectMapper a;
    public MemberNameConverterImpl b;

    public ObjectMapperShim(ObjectMapper objectMapper) {
        this.a = objectMapper;
    }

    public static ObjectMapperShim createDefaultMapper() {
        try {
            return new ObjectMapperShim(ObjectMapperFactory.e.c());
        } catch (LinkageError e2) {
            throw ((LinkageError) c.logThrowableAsError(new LinkageError(JacksonVersion.e(), e2)));
        }
    }

    public static ObjectMapperShim createHeaderMapper() {
        try {
            return new ObjectMapperShim(ObjectMapperFactory.e.d());
        } catch (LinkageError e2) {
            throw ((LinkageError) c.logThrowableAsError(new LinkageError(JacksonVersion.e(), e2)));
        }
    }

    public static ObjectMapperShim createJsonMapper(ObjectMapperShim objectMapperShim, BiConsumer<ObjectMapper, ObjectMapper> biConsumer) {
        try {
            ObjectMapper objectMapperE = ObjectMapperFactory.e.e(objectMapperShim.a);
            biConsumer.accept(objectMapperE, objectMapperShim.a);
            return new ObjectMapperShim(objectMapperE);
        } catch (LinkageError e2) {
            throw ((LinkageError) c.logThrowableAsError(new LinkageError(JacksonVersion.e(), e2)));
        }
    }

    public static ObjectMapperShim createPrettyPrintMapper() {
        try {
            return new ObjectMapperShim(ObjectMapperFactory.e.f());
        } catch (LinkageError e2) {
            throw ((LinkageError) c.logThrowableAsError(new LinkageError(JacksonVersion.e(), e2)));
        }
    }

    public static ObjectMapperShim createSimpleMapper() {
        try {
            return new ObjectMapperShim(ObjectMapperFactory.e.g());
        } catch (LinkageError e2) {
            throw ((LinkageError) c.logThrowableAsError(new LinkageError(JacksonVersion.e(), e2)));
        }
    }

    public static ObjectMapperShim createXmlMapper() {
        try {
            return new ObjectMapperShim(ObjectMapperFactory.e.h());
        } catch (LinkageError e2) {
            throw ((LinkageError) c.logThrowableAsError(new LinkageError(JacksonVersion.e(), e2)));
        }
    }

    public static ReflectiveInvoker g(Type type) {
        Map<Type, ReflectiveInvoker> map = e;
        if (map.size() >= 10000) {
            map.clear();
        }
        return map.computeIfAbsent(type, new Function() { // from class: com.azure.core.implementation.jackson.i0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ObjectMapperShim.m((Type) obj);
            }
        });
    }

    public static JavaType h(Type type, Function<Type, JavaType> function) {
        Map<Type, JavaType> map = d;
        if (map.size() >= 10000) {
            map.clear();
        }
        return map.computeIfAbsent(type, function);
    }

    public static /* synthetic */ String k(Type type) {
        return "Failed to find or use invoker Constructor that accepts HttpHeaders for " + type + ".";
    }

    public static /* synthetic */ void l(Object obj, HeaderCollectionHandler headerCollectionHandler) {
        headerCollectionHandler.m(obj, c);
    }

    public static /* synthetic */ ReflectiveInvoker m(Type type) {
        try {
            Class<?> rawClass = TypeUtil.getRawClass(type);
            return ReflectionUtils.getConstructorInvoker(rawClass, rawClass.getDeclaredConstructor(HttpHeaders.class));
        } catch (Throwable th) {
            if (th instanceof Error) {
                throw ((Error) c.logThrowableAsError(th));
            }
            return f;
        }
    }

    public String convertMemberName(Member member) {
        if (this.b == null) {
            this.b = new MemberNameConverterImpl(this.a);
        }
        try {
            return this.b.convertMemberName(member);
        } catch (LinkageError e2) {
            throw ((LinkageError) c.logThrowableAsError(new LinkageError(JacksonVersion.e(), e2)));
        }
    }

    public <T> T deserialize(HttpHeaders httpHeaders, final Type type) throws IOException {
        if (type == null) {
            return null;
        }
        try {
            ReflectiveInvoker reflectiveInvokerG = g(type);
            if (reflectiveInvokerG != f) {
                return (T) reflectiveInvokerG.invokeStatic(httpHeaders);
            }
        } catch (Exception e2) {
            if (e2 instanceof RuntimeException) {
                throw c.logExceptionAsError((RuntimeException) e2);
            }
            c.log(LogLevel.VERBOSE, new Supplier() { // from class: com.azure.core.implementation.jackson.e0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return ObjectMapperShim.k(type);
                }
            });
        }
        final T t = (T) this.a.convertValue(httpHeaders, f(type));
        Field[] declaredFields = TypeUtil.getRawClass(type).getDeclaredFields();
        ArrayList<HeaderCollectionHandler> arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (Field field : declaredFields) {
            if (field.isAnnotationPresent(HeaderCollection.class)) {
                Type genericType = field.getGenericType();
                if (TypeUtil.isTypeOrSubTypeOf(field.getType(), Map.class)) {
                    Type[] typeArguments = TypeUtil.getTypeArguments(genericType);
                    if (typeArguments.length == 2 && typeArguments[0] == String.class && typeArguments[1] == String.class) {
                        String lowerCase = ((HeaderCollection) field.getAnnotation(HeaderCollection.class)).value().toLowerCase(Locale.ROOT);
                        if (lowerCase.length() != 0) {
                            arrayList.add(new HeaderCollectionHandler(lowerCase, field));
                            hashSet.add(Character.valueOf(lowerCase.charAt(0)));
                        }
                    }
                }
            }
        }
        for (HttpHeader httpHeader : httpHeaders) {
            String lowerCase2 = httpHeader.getName().toLowerCase(Locale.ROOT);
            if (hashSet.contains(Character.valueOf(lowerCase2.charAt(0)))) {
                for (HeaderCollectionHandler headerCollectionHandler : arrayList) {
                    if (headerCollectionHandler.l(lowerCase2)) {
                        headerCollectionHandler.i(httpHeader.getName(), httpHeader.getValue());
                    }
                }
            }
        }
        arrayList.forEach(new Consumer() { // from class: com.azure.core.implementation.jackson.f0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ObjectMapperShim.l(t, (HeaderCollectionHandler) obj);
            }
        });
        return t;
    }

    public final JavaType f(Type type) {
        if (type == null) {
            return null;
        }
        if (type instanceof JavaType) {
            return (JavaType) type;
        }
        if (!(type instanceof ParameterizedType)) {
            return h(type, new Function() { // from class: com.azure.core.implementation.jackson.h0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.a.j((Type) obj);
                }
            });
        }
        final ParameterizedType parameterizedType = (ParameterizedType) type;
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        final JavaType[] javaTypeArr = new JavaType[actualTypeArguments.length];
        for (int i2 = 0; i2 != actualTypeArguments.length; i2++) {
            javaTypeArr[i2] = f(actualTypeArguments[i2]);
        }
        return h(type, new Function() { // from class: com.azure.core.implementation.jackson.g0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.i(parameterizedType, javaTypeArr, (Type) obj);
            }
        });
    }

    public final /* synthetic */ JavaType i(ParameterizedType parameterizedType, JavaType[] javaTypeArr, Type type) {
        return this.a.getTypeFactory().constructParametricType((Class) parameterizedType.getRawType(), javaTypeArr);
    }

    public final /* synthetic */ JavaType j(Type type) {
        JavaType javaTypeConstructType = this.a.constructType(type);
        if (!(type instanceof Class)) {
            return javaTypeConstructType;
        }
        Class cls = (Class) type;
        return ReflectionSerializable.supportsJsonSerializable(cls) ? javaTypeConstructType.withValueHandler(new JsonSerializableDeserializer(cls)) : javaTypeConstructType;
    }

    public JsonNode readTree(String str) throws IOException {
        try {
            return this.a.readTree(str);
        } catch (LinkageError e2) {
            throw ((LinkageError) c.logThrowableAsError(new LinkageError(JacksonVersion.e(), e2)));
        }
    }

    public <T> T readValue(String str, Type type) throws IOException {
        try {
            return (T) this.a.readValue(str, f(type));
        } catch (LinkageError e2) {
            throw ((LinkageError) c.logThrowableAsError(new LinkageError(JacksonVersion.e(), e2)));
        }
    }

    public void writeValue(OutputStream outputStream, Object obj) throws IOException {
        try {
            this.a.writeValue(outputStream, obj);
        } catch (LinkageError e2) {
            throw ((LinkageError) c.logThrowableAsError(new LinkageError(JacksonVersion.e(), e2)));
        }
    }

    public byte[] writeValueAsBytes(Object obj) throws IOException {
        try {
            return this.a.writeValueAsBytes(obj);
        } catch (LinkageError e2) {
            throw ((LinkageError) c.logThrowableAsError(new LinkageError(JacksonVersion.e(), e2)));
        }
    }

    public String writeValueAsString(Object obj) throws IOException {
        try {
            return this.a.writeValueAsString(obj);
        } catch (LinkageError e2) {
            throw ((LinkageError) c.logThrowableAsError(new LinkageError(JacksonVersion.e(), e2)));
        }
    }

    public JsonNode readTree(byte[] bArr) throws IOException {
        try {
            return this.a.readTree(bArr);
        } catch (LinkageError e2) {
            throw ((LinkageError) c.logThrowableAsError(new LinkageError(JacksonVersion.e(), e2)));
        }
    }

    public <T> T readValue(byte[] bArr, Type type) throws IOException {
        try {
            return (T) this.a.readValue(bArr, f(type));
        } catch (LinkageError e2) {
            throw ((LinkageError) c.logThrowableAsError(new LinkageError(JacksonVersion.e(), e2)));
        }
    }

    public <T> T readValue(InputStream inputStream, Type type) throws IOException {
        try {
            return (T) this.a.readValue(inputStream, f(type));
        } catch (LinkageError e2) {
            throw ((LinkageError) c.logThrowableAsError(new LinkageError(JacksonVersion.e(), e2)));
        }
    }
}
