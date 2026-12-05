package com.azure.core.implementation.http.rest;

import com.azure.core.exception.ClientAuthenticationException;
import com.azure.core.exception.DecodeException;
import com.azure.core.exception.HttpResponseException;
import com.azure.core.exception.ResourceExistsException;
import com.azure.core.exception.ResourceModifiedException;
import com.azure.core.exception.ResourceNotFoundException;
import com.azure.core.exception.TooManyRedirectsException;
import com.azure.core.http.ContentType;
import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpHeaders;
import com.azure.core.http.HttpPipeline;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.HttpResponse;
import com.azure.core.http.rest.Page;
import com.azure.core.http.rest.PagedResponse;
import com.azure.core.http.rest.PagedResponseBase;
import com.azure.core.http.rest.RequestOptions;
import com.azure.core.http.rest.Response;
import com.azure.core.http.rest.ResponseBase;
import com.azure.core.implementation.TypeUtil;
import com.azure.core.implementation.http.UnexpectedExceptionInformation;
import com.azure.core.implementation.serializer.HttpResponseDecoder;
import com.azure.core.implementation.serializer.MalformedValueException;
import com.azure.core.implementation.util.HttpUtils;
import com.azure.core.util.BinaryData;
import com.azure.core.util.Context;
import com.azure.core.util.FluxUtil;
import com.azure.core.util.UrlBuilder;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.serializer.SerializerAdapter;
import com.azure.core.util.tracing.Tracer;
import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.EnumSet;
import java.util.function.Consumer;
import reactor.core.Exceptions;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class RestProxyBase {
    public static final String e = "Unable to create PagedResponse<T>. Body must be of a type that implements: " + Page.class;
    public static final ResponseConstructorsCache f = new ResponseConstructorsCache();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ResponseExceptionConstructorCache f1218g = new ResponseExceptionConstructorCache();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ClientLogger f1219h = new ClientLogger((Class<?>) RestProxyBase.class);
    public final HttpPipeline a;
    public final SerializerAdapter b;
    public final SwaggerInterfaceParser c;
    public final HttpResponseDecoder d;
    protected final Tracer tracer;

    public RestProxyBase(HttpPipeline httpPipeline, SerializerAdapter serializerAdapter, SwaggerInterfaceParser swaggerInterfaceParser) {
        this.a = httpPipeline;
        this.b = serializerAdapter;
        this.c = swaggerInterfaceParser;
        this.d = new HttpResponseDecoder(serializerAdapter);
        this.tracer = httpPipeline.getTracer();
    }

    public static HttpResponseException instantiateUnexpectedException(UnexpectedExceptionInformation unexpectedExceptionInformation, HttpResponse httpResponse, byte[] bArr, Object obj) {
        StringBuilder sb = new StringBuilder("Status code ");
        sb.append(httpResponse.getStatusCode());
        sb.append(", ");
        if (ContentType.APPLICATION_OCTET_STREAM.equalsIgnoreCase(httpResponse.getHeaderValue(HttpHeaderName.CONTENT_TYPE))) {
            String headerValue = httpResponse.getHeaderValue(HttpHeaderName.CONTENT_LENGTH);
            sb.append("(");
            sb.append(headerValue);
            sb.append("-byte body)");
        } else if (bArr == null || bArr.length == 0) {
            sb.append("(empty body)");
        } else {
            sb.append('\"');
            sb.append(new String(bArr, StandardCharsets.UTF_8));
            sb.append('\"');
        }
        if ((obj instanceof IOException) || (obj instanceof MalformedValueException) || (obj instanceof IllegalStateException)) {
            return new HttpResponseException(sb.toString(), httpResponse, (Throwable) obj);
        }
        Class<? extends HttpResponseException> exceptionType = unexpectedExceptionInformation.getExceptionType();
        if (exceptionType == HttpResponseException.class) {
            return new HttpResponseException(sb.toString(), httpResponse, obj);
        }
        if (exceptionType == ClientAuthenticationException.class) {
            return new ClientAuthenticationException(sb.toString(), httpResponse, obj);
        }
        if (exceptionType == DecodeException.class) {
            return new DecodeException(sb.toString(), httpResponse, obj);
        }
        if (exceptionType == ResourceExistsException.class) {
            return new ResourceExistsException(sb.toString(), httpResponse, obj);
        }
        if (exceptionType == ResourceModifiedException.class) {
            return new ResourceModifiedException(sb.toString(), httpResponse, obj);
        }
        if (exceptionType == ResourceNotFoundException.class) {
            return new ResourceNotFoundException(sb.toString(), httpResponse, obj);
        }
        if (exceptionType == TooManyRedirectsException.class) {
            return new TooManyRedirectsException(sb.toString(), httpResponse, obj);
        }
        try {
            return ResponseExceptionConstructorCache.b(f1218g.get(exceptionType, unexpectedExceptionInformation.getExceptionBodyType()), sb.toString(), httpResponse, obj);
        } catch (RuntimeException e2) {
            sb.append(". An instance of ");
            sb.append(exceptionType.getCanonicalName());
            sb.append(" couldn't be created.");
            HttpResponseException httpResponseException = new HttpResponseException(sb.toString(), httpResponse, obj);
            httpResponseException.addSuppressed(e2);
            return httpResponseException;
        }
    }

    public final HttpRequest a(HttpRequest httpRequest, SwaggerMethodParser swaggerMethodParser, SerializerAdapter serializerAdapter, boolean z, Object[] objArr) throws IOException {
        Object body = swaggerMethodParser.setBody(objArr, this.b);
        if (body == null) {
            httpRequest.setHeader(HttpHeaderName.CONTENT_LENGTH, "0");
        } else {
            String bodyContentType = swaggerMethodParser.getBodyContentType();
            if (bodyContentType == null || bodyContentType.isEmpty()) {
                bodyContentType = ((body instanceof byte[]) || (body instanceof String)) ? ContentType.APPLICATION_OCTET_STREAM : ContentType.APPLICATION_JSON;
            }
            httpRequest.setHeader(HttpHeaderName.CONTENT_TYPE, bodyContentType);
            if (body instanceof BinaryData) {
                BinaryData binaryData = (BinaryData) body;
                if (binaryData.getLength() != null) {
                    httpRequest.setHeader(HttpHeaderName.CONTENT_LENGTH, binaryData.getLength().toString());
                }
                httpRequest.setBody(binaryData);
                return httpRequest;
            }
            boolean z2 = false;
            for (String str : bodyContentType.split(";")) {
                if (str.trim().equalsIgnoreCase(ContentType.APPLICATION_JSON)) {
                    z2 = true;
                    break;
                }
            }
            updateRequest(new RequestDataConfiguration(httpRequest, swaggerMethodParser, z2, body), serializerAdapter);
        }
        return httpRequest;
    }

    public HttpRequest b(SwaggerMethodParser swaggerMethodParser, SerializerAdapter serializerAdapter, boolean z, Object[] objArr) throws IOException {
        String path = swaggerMethodParser.setPath(objArr, this.b);
        UrlBuilder urlBuilder = UrlBuilder.parse(path);
        if (urlBuilder.getScheme() == null) {
            urlBuilder = new UrlBuilder();
            swaggerMethodParser.setSchemeAndHost(objArr, urlBuilder, this.b);
            if (path != null && !path.isEmpty() && !"/".equals(path)) {
                String path2 = urlBuilder.getPath();
                if (path2 == null || path2.isEmpty() || "/".equals(path2) || path.contains("://")) {
                    urlBuilder.setPath(path);
                } else if (path.startsWith("/")) {
                    urlBuilder.setPath(path2 + path);
                } else {
                    urlBuilder.setPath(path2 + "/" + path);
                }
            }
        }
        swaggerMethodParser.setEncodedQueryParameters(objArr, urlBuilder, this.b);
        HttpRequest httpRequestA = a(new HttpRequest(swaggerMethodParser.getHttpMethod(), urlBuilder.toUrl()), swaggerMethodParser, serializerAdapter, z, objArr);
        swaggerMethodParser.setHeaders(objArr, httpRequestA.getHeaders(), this.b);
        return httpRequestA;
    }

    public Context c(SwaggerMethodParser swaggerMethodParser, Context context) {
        if (!isTracingEnabled(context)) {
            return context;
        }
        Object objOrElse = context.getData(Tracer.PARENT_TRACE_CONTEXT_KEY).orElse(null);
        if (objOrElse instanceof Context) {
            context = (Context) objOrElse;
        }
        return this.tracer.start(swaggerMethodParser.getSpanName(), context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Response createResponse(HttpResponseDecoder.HttpDecodedResponse httpDecodedResponse, Type type, Object obj) {
        Class<?> rawClass = TypeUtil.getRawClass(type);
        HttpResponse sourceResponse = httpDecodedResponse.getSourceResponse();
        HttpRequest request = sourceResponse.getRequest();
        int statusCode = sourceResponse.getStatusCode();
        HttpHeaders headers = sourceResponse.getHeaders();
        Object decodedHeaders = httpDecodedResponse.getDecodedHeaders();
        if (rawClass.equals(Response.class)) {
            return (Response) rawClass.cast(new ResponseBase(request, statusCode, headers, obj, decodedHeaders));
        }
        if (!rawClass.equals(PagedResponse.class)) {
            ResponseConstructorsCache responseConstructorsCache = f;
            return responseConstructorsCache.invoke(responseConstructorsCache.get(rawClass), httpDecodedResponse, obj);
        }
        if (obj == null || TypeUtil.isTypeOrSubTypeOf(obj.getClass(), Page.class)) {
            return obj == null ? (Response) rawClass.cast(new PagedResponseBase(request, statusCode, headers, null, null, decodedHeaders)) : (Response) rawClass.cast(new PagedResponseBase(request, statusCode, headers, (Page) obj, decodedHeaders));
        }
        throw f1219h.logExceptionAsError(new RuntimeException(e));
    }

    public abstract Object invoke(Object obj, Method method, RequestOptions requestOptions, EnumSet<ErrorOptions> enumSet, Consumer<HttpRequest> consumer, SwaggerMethodParser swaggerMethodParser, HttpRequest httpRequest, Context context);

    public final Object invoke(Object obj, Method method, RequestOptions requestOptions, EnumSet<ErrorOptions> enumSet, Consumer<HttpRequest> consumer, SwaggerMethodParser swaggerMethodParser, boolean z, Object[] objArr) {
        try {
            HttpRequest httpRequestB = b(swaggerMethodParser, this.b, z, objArr);
            Context contextAddData = RestProxyUtils.mergeRequestOptionsContext(swaggerMethodParser.setContext(objArr), requestOptions).addData("caller-method", swaggerMethodParser.getFullyQualifiedMethodName());
            if (swaggerMethodParser.isResponseEagerlyRead()) {
                contextAddData = contextAddData.addData(HttpUtils.AZURE_EAGERLY_READ_RESPONSE, Boolean.TRUE);
            }
            if (swaggerMethodParser.isResponseBodyIgnored()) {
                contextAddData = contextAddData.addData(HttpUtils.AZURE_IGNORE_RESPONSE_BODY, Boolean.TRUE);
            }
            if (swaggerMethodParser.isHeadersEagerlyConverted()) {
                contextAddData = contextAddData.addData(HttpUtils.AZURE_EAGERLY_CONVERT_HEADERS, Boolean.TRUE);
            }
            return invoke(obj, method, requestOptions, enumSet, consumer, swaggerMethodParser, httpRequestB, contextAddData);
        } catch (IOException e2) {
            if (z) {
                return FluxUtil.monoError(f1219h, Exceptions.propagate(e2));
            }
            throw f1219h.logExceptionAsError(Exceptions.propagate(e2));
        }
    }

    public boolean isTracingEnabled(Context context) {
        return this.tracer.isEnabled() && !((Boolean) context.getData(Tracer.DISABLE_TRACING_KEY).orElse(Boolean.FALSE)).booleanValue();
    }

    public abstract void updateRequest(RequestDataConfiguration requestDataConfiguration, SerializerAdapter serializerAdapter) throws IOException;
}
