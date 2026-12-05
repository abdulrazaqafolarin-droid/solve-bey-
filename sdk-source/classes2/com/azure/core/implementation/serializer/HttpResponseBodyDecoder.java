package com.azure.core.implementation.serializer;

import com.azure.core.exception.HttpResponseException;
import com.azure.core.http.HttpMethod;
import com.azure.core.http.HttpResponse;
import com.azure.core.http.rest.Page;
import com.azure.core.http.rest.Response;
import com.azure.core.implementation.ReflectionSerializable;
import com.azure.core.implementation.TypeUtil;
import com.azure.core.util.Base64Url;
import com.azure.core.util.DateTimeRfc1123;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import com.azure.core.util.serializer.SerializerAdapter;
import com.azure.core.util.serializer.SerializerEncoding;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class HttpResponseBodyDecoder {
    public static final ClientLogger a = new ClientLogger((Class<?>) HttpResponseBodyDecoder.class);

    public static Type b(Type type, Type type2) {
        Objects.requireNonNull(type2);
        if (type == byte[].class) {
            return type2 == Base64Url.class ? Base64Url.class : type;
        }
        if (type == OffsetDateTime.class) {
            return type2 == DateTimeRfc1123.class ? DateTimeRfc1123.class : type;
        }
        if (TypeUtil.isTypeOrSubTypeOf(type, List.class)) {
            return TypeUtil.createParameterizedType(((ParameterizedType) type).getRawType(), b(TypeUtil.getTypeArgument(type), type2));
        }
        if (!TypeUtil.isTypeOrSubTypeOf(type, Map.class)) {
            return type;
        }
        Type[] typeArguments = TypeUtil.getTypeArguments(type);
        return TypeUtil.createParameterizedType(((ParameterizedType) type).getRawType(), typeArguments[0], b(typeArguments[1], type2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Map] */
    public static Object c(Object obj, Type type, Type type2) {
        if (type == byte[].class) {
            if (type2 == Base64Url.class) {
                return ((Base64Url) obj).decodedBytes();
            }
        } else if (type != OffsetDateTime.class) {
            if (TypeUtil.isTypeOrSubTypeOf(type, List.class)) {
                Type typeArgument = TypeUtil.getTypeArgument(type);
                List list = (List) obj;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj2 = list.get(i2);
                    Object objC = c(obj2, typeArgument, type2);
                    if (obj2 != objC) {
                        list.set(i2, objC);
                    }
                }
                return list;
            }
            if (TypeUtil.isTypeOrSubTypeOf(type, Map.class)) {
                Type type3 = TypeUtil.getTypeArguments(type)[1];
                obj = (Map) obj;
                for (Map.Entry entry : obj.entrySet()) {
                    Object value = entry.getValue();
                    Object objC2 = c(value, type3, type2);
                    if (value != objC2) {
                        obj.put((String) entry.getKey(), objC2);
                    }
                }
            }
        } else if (type2 == DateTimeRfc1123.class) {
            return ((DateTimeRfc1123) obj).getDateTime();
        }
        return obj;
    }

    public static Object d(byte[] bArr, HttpResponse httpResponse, SerializerAdapter serializerAdapter, HttpResponseDecodeData httpResponseDecodeData) {
        g(httpResponse);
        if (httpResponse.getRequest().getHttpMethod() == HttpMethod.HEAD) {
            return null;
        }
        if (i(httpResponse.getStatusCode(), httpResponseDecodeData)) {
            if (bArr != null) {
                try {
                    if (bArr.length != 0) {
                        return f(bArr, httpResponseDecodeData.getUnexpectedException(httpResponse.getStatusCode()).getExceptionBodyType(), null, serializerAdapter, SerializerEncoding.fromHeaders(httpResponse.getHeaders()));
                    }
                } catch (MalformedValueException | IOException | IllegalStateException e) {
                    a.log(LogLevel.WARNING, new Supplier() { // from class: com.azure.core.implementation.serializer.e
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return HttpResponseBodyDecoder.j();
                        }
                    }, e);
                    return e;
                }
            }
            return null;
        }
        if (!httpResponseDecodeData.isReturnTypeDecodeable()) {
            return null;
        }
        if (bArr == null) {
            bArr = httpResponse.getBodyAsBinaryData().toBytes();
        }
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    return f(bArr, h(httpResponseDecodeData), httpResponseDecodeData.getReturnValueWireType(), serializerAdapter, SerializerEncoding.fromHeaders(httpResponse.getHeaders()));
                }
            } catch (MalformedValueException e2) {
                throw new HttpResponseException("HTTP response has a malformed body.", httpResponse, (Throwable) e2);
            } catch (IOException e3) {
                throw new HttpResponseException("Deserialization Failed.", httpResponse, (Throwable) e3);
            }
        }
        return null;
    }

    public static Object e(byte[] bArr, Type type, SerializerAdapter serializerAdapter, SerializerEncoding serializerEncoding) throws IOException {
        Class<?> rawClass = TypeUtil.getRawClass(type);
        if (serializerEncoding == SerializerEncoding.JSON && ReflectionSerializable.supportsJsonSerializable(rawClass)) {
            return ReflectionSerializable.deserializeAsJsonSerializable(rawClass, bArr);
        }
        return (serializerEncoding == SerializerEncoding.XML && ReflectionSerializable.supportsXmlSerializable(rawClass)) ? ReflectionSerializable.deserializeAsXmlSerializable(rawClass, bArr) : serializerAdapter.deserialize(bArr, type, serializerEncoding);
    }

    public static Object f(byte[] bArr, Type type, Type type2, SerializerAdapter serializerAdapter, SerializerEncoding serializerEncoding) throws IOException {
        if (type2 == null) {
            return e(bArr, type, serializerAdapter, serializerEncoding);
        }
        if (!TypeUtil.isTypeOrSubTypeOf(type2, Page.class)) {
            return c(e(bArr, b(type, type2), serializerAdapter, serializerEncoding), type, type2);
        }
        if (type2 == Page.class) {
            type2 = TypeUtil.createParameterizedType(ItemPage.class, type);
        }
        return e(bArr, type2, serializerAdapter, serializerEncoding);
    }

    public static void g(HttpResponse httpResponse) {
        Objects.requireNonNull(httpResponse.getRequest());
        Objects.requireNonNull(httpResponse.getRequest().getHttpMethod());
    }

    public static Type h(HttpResponseDecodeData httpResponseDecodeData) {
        Type returnType = httpResponseDecodeData.getReturnType();
        if (TypeUtil.isTypeOrSubTypeOf(returnType, Mono.class)) {
            returnType = TypeUtil.getTypeArgument(returnType);
        }
        return TypeUtil.isTypeOrSubTypeOf(returnType, Response.class) ? TypeUtil.getRestResponseBodyType(returnType) : returnType;
    }

    public static boolean i(int i2, HttpResponseDecodeData httpResponseDecodeData) {
        return !httpResponseDecodeData.isExpectedResponseStatusCode(i2);
    }

    public static /* synthetic */ String j() {
        return "Failed to deserialize the error entity.";
    }
}
