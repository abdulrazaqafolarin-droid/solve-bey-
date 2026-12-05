package com.azure.core.implementation.http.rest;

import com.azure.core.http.HttpMethod;
import com.azure.core.http.HttpPipeline;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.HttpResponse;
import com.azure.core.http.rest.RequestOptions;
import com.azure.core.http.rest.Response;
import com.azure.core.http.rest.StreamResponse;
import com.azure.core.implementation.ImplUtils;
import com.azure.core.implementation.ReflectionSerializable;
import com.azure.core.implementation.TypeUtil;
import com.azure.core.implementation.serializer.HttpResponseDecoder;
import com.azure.core.util.Base64Url;
import com.azure.core.util.BinaryData;
import com.azure.core.util.Context;
import com.azure.core.util.serializer.SerializerAdapter;
import com.azure.core.util.serializer.SerializerEncoding;
import com.azure.json.JsonSerializable;
import com.azure.xml.XmlSerializable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.util.EnumSet;
import java.util.function.Consumer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class SyncRestProxy extends RestProxyBase {
    public SyncRestProxy(HttpPipeline httpPipeline, SerializerAdapter serializerAdapter, SwaggerInterfaceParser swaggerInterfaceParser) {
        super(httpPipeline, serializerAdapter, swaggerInterfaceParser);
    }

    public final HttpResponseDecoder.HttpDecodedResponse d(HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse, SwaggerMethodParser swaggerMethodParser, RequestOptions requestOptions, EnumSet<ErrorOptions> enumSet) {
        int statusCode = httpDecodedResponse.getSourceResponse().getStatusCode();
        if (swaggerMethodParser.isExpectedResponseStatusCode(statusCode) || (requestOptions != null && enumSet.contains(ErrorOptions.NO_THROW))) {
            return httpDecodedResponse;
        }
        BinaryData bodyAsBinaryData = httpDecodedResponse.getSourceResponse().getBodyAsBinaryData();
        byte[] bytes = bodyAsBinaryData == null ? null : bodyAsBinaryData.toBytes();
        if (bytes == null || bytes.length == 0) {
            throw RestProxyBase.instantiateUnexpectedException(swaggerMethodParser.getUnexpectedException(statusCode), httpDecodedResponse.getSourceResponse(), null, null);
        }
        throw RestProxyBase.instantiateUnexpectedException(swaggerMethodParser.getUnexpectedException(statusCode), httpDecodedResponse.getSourceResponse(), bytes, httpDecodedResponse.getDecodedBody(bytes));
    }

    public final Object e(HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse, SwaggerMethodParser swaggerMethodParser, Type type) {
        int statusCode = httpDecodedResponse.getSourceResponse().getStatusCode();
        HttpMethod httpMethod = swaggerMethodParser.getHttpMethod();
        Type returnValueWireType = swaggerMethodParser.getReturnValueWireType();
        if (httpMethod == HttpMethod.HEAD && (TypeUtil.isTypeOrSubTypeOf(type, Boolean.TYPE) || TypeUtil.isTypeOrSubTypeOf(type, Boolean.class))) {
            return Boolean.valueOf(statusCode / 100 == 2);
        }
        if (!TypeUtil.isTypeOrSubTypeOf(type, byte[].class)) {
            if (TypeUtil.isTypeOrSubTypeOf(type, InputStream.class)) {
                return httpDecodedResponse.getSourceResponse().getBodyAsInputStream().block();
            }
            return TypeUtil.isTypeOrSubTypeOf(type, BinaryData.class) ? httpDecodedResponse.getSourceResponse().getBodyAsBinaryData() : httpDecodedResponse.getDecodedBody(null);
        }
        BinaryData bodyAsBinaryData = httpDecodedResponse.getSourceResponse().getBodyAsBinaryData();
        byte[] bytes = bodyAsBinaryData != null ? bodyAsBinaryData.toBytes() : null;
        if (returnValueWireType == Base64Url.class) {
            bytes = new Base64Url(bytes).decodedBytes();
        }
        if (bytes == null || bytes.length == 0) {
            return null;
        }
        return bytes;
    }

    public final Object f(HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse, SwaggerMethodParser swaggerMethodParser, Type type) {
        if (swaggerMethodParser.isStreamResponse()) {
            return new StreamResponse(httpDecodedResponse.getSourceResponse());
        }
        if (!TypeUtil.isTypeOrSubTypeOf(type, Response.class)) {
            return e(httpDecodedResponse, swaggerMethodParser, type);
        }
        Type restResponseBodyType = TypeUtil.getRestResponseBodyType(type);
        if (TypeUtil.isTypeOrSubTypeOf(restResponseBodyType, Void.class)) {
            httpDecodedResponse.getSourceResponse().close();
            return createResponse(httpDecodedResponse, type, null);
        }
        Response responseCreateResponse = createResponse(httpDecodedResponse, type, e(httpDecodedResponse, swaggerMethodParser, restResponseBodyType));
        return responseCreateResponse == null ? createResponse(httpDecodedResponse, type, null) : responseCreateResponse;
    }

    public final Object g(HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse, SwaggerMethodParser swaggerMethodParser, Type type, Context context, RequestOptions requestOptions, EnumSet<ErrorOptions> enumSet) {
        HttpResponseDecoder.HttpDecodedResponse httpDecodedResponseD = d(httpDecodedResponse, swaggerMethodParser, requestOptions, enumSet);
        if (!TypeUtil.isTypeOrSubTypeOf(type, Void.TYPE) && !TypeUtil.isTypeOrSubTypeOf(type, Void.class)) {
            return f(httpDecodedResponse, swaggerMethodParser, type);
        }
        httpDecodedResponseD.close();
        return null;
    }

    public HttpResponse h(HttpRequest httpRequest, Context context) {
        return this.a.sendSync(httpRequest, context);
    }

    @Override // com.azure.core.implementation.http.rest.RestProxyBase
    public Object invoke(Object obj, Method method, RequestOptions requestOptions, EnumSet<ErrorOptions> enumSet, Consumer<HttpRequest> consumer, SwaggerMethodParser swaggerMethodParser, HttpRequest httpRequest, Context context) throws Throwable {
        Context contextC = c(swaggerMethodParser, context);
        try {
            AutoCloseable autoCloseableMakeSpanCurrent = this.tracer.makeSpanCurrent(contextC);
            if (requestOptions != null && consumer != null) {
                try {
                    consumer.accept(httpRequest);
                } catch (Throwable th) {
                    if (autoCloseableMakeSpanCurrent != null) {
                        try {
                            autoCloseableMakeSpanCurrent.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            if (httpRequest.getBodyAsBinaryData() != null) {
                httpRequest.setBody(RestProxyUtils.validateLengthSync(httpRequest));
            }
            HttpResponseDecoder.HttpDecodedResponse httpDecodedResponseDecodeSync = this.d.decodeSync(h(httpRequest, contextC), swaggerMethodParser);
            Object objG = g(httpDecodedResponseDecodeSync, swaggerMethodParser, swaggerMethodParser.getReturnType(), contextC, requestOptions, enumSet);
            int statusCode = httpDecodedResponseDecodeSync.getSourceResponse().getStatusCode();
            this.tracer.end(statusCode >= 400 ? String.valueOf(statusCode) : null, (Throwable) null, contextC);
            if (autoCloseableMakeSpanCurrent != null) {
                autoCloseableMakeSpanCurrent.close();
            }
            return objG;
        } catch (Exception e) {
            this.tracer.end((String) null, e, contextC);
            ImplUtils.sneakyThrows(e);
            return null;
        }
    }

    @Override // com.azure.core.implementation.http.rest.RestProxyBase
    public void updateRequest(RequestDataConfiguration requestDataConfiguration, SerializerAdapter serializerAdapter) throws IOException {
        boolean zIsJson = requestDataConfiguration.isJson();
        HttpRequest httpRequest = requestDataConfiguration.getHttpRequest();
        Object bodyContent = requestDataConfiguration.getBodyContent();
        if (bodyContent == null) {
            return;
        }
        if (ReflectionSerializable.supportsJsonSerializable(bodyContent.getClass())) {
            httpRequest.setBody(ReflectionSerializable.serializeJsonSerializableToBytes((JsonSerializable) bodyContent));
            return;
        }
        if (ReflectionSerializable.supportsXmlSerializable(bodyContent.getClass())) {
            httpRequest.setBody(ReflectionSerializable.serializeXmlSerializableToBytes((XmlSerializable) bodyContent));
            return;
        }
        if (zIsJson) {
            httpRequest.setBody(serializerAdapter.serializeToBytes(bodyContent, SerializerEncoding.JSON));
            return;
        }
        if (bodyContent instanceof byte[]) {
            httpRequest.setBody((byte[]) bodyContent);
            return;
        }
        if (bodyContent instanceof String) {
            String str = (String) bodyContent;
            if (str.isEmpty()) {
                return;
            }
            httpRequest.setBody(str);
            return;
        }
        if (bodyContent instanceof ByteBuffer) {
            httpRequest.setBody(BinaryData.fromByteBuffer((ByteBuffer) bodyContent));
        } else if (bodyContent instanceof InputStream) {
            httpRequest.setBody(BinaryData.fromStream((InputStream) bodyContent));
        } else {
            httpRequest.setBody(serializerAdapter.serializeToBytes(bodyContent, SerializerEncoding.fromHeaders(httpRequest.getHeaders())));
        }
    }
}
