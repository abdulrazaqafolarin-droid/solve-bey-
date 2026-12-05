package com.azure.core.util.polling;

import com.azure.core.exception.AzureException;
import com.azure.core.http.HttpHeader;
import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpMethod;
import com.azure.core.http.HttpPipeline;
import com.azure.core.http.HttpRequest;
import com.azure.core.http.HttpResponse;
import com.azure.core.http.rest.Response;
import com.azure.core.implementation.ImplUtils;
import com.azure.core.implementation.serializer.DefaultJsonSerializer;
import com.azure.core.util.BinaryData;
import com.azure.core.util.Context;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.FluxUtil;
import com.azure.core.util.UrlBuilder;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.polling.implementation.PollResult;
import com.azure.core.util.polling.implementation.PollingConstants;
import com.azure.core.util.polling.implementation.PollingUtils;
import com.azure.core.util.serializer.ObjectSerializer;
import com.azure.core.util.serializer.TypeReference;
import java.time.Duration;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class OperationResourcePollingStrategy<T, U> implements PollingStrategy<T, U> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ClientLogger f1294g = new ClientLogger((Class<?>) OperationResourcePollingStrategy.class);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HttpHeaderName f1295h = HttpHeaderName.fromString("Operation-Location");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TypeReference<PollResult> f1296i = TypeReference.createInstance(PollResult.class);
    public final HttpPipeline a;
    public final ObjectSerializer b;
    public final String c;
    public final HttpHeaderName d;
    public final Context e;
    public final String f;

    public OperationResourcePollingStrategy(HttpPipeline httpPipeline) {
        this(f1295h, new PollingStrategyOptions(httpPipeline));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean l(Response response) {
        return Boolean.valueOf(PollingUtil.v(response, this.d, this.c, f1294g));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PollResponse o(Duration duration, Object obj) {
        return new PollResponse(LongRunningOperationStatus.IN_PROGRESS, obj, duration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PollResponse p(Duration duration) {
        return new PollResponse(LongRunningOperationStatus.IN_PROGRESS, null, duration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Mono q(HttpRequest httpRequest, Context context) {
        return this.a.send(httpRequest, CoreUtils.mergeContexts(context, this.e));
    }

    public static /* synthetic */ PollResponse s(LongRunningOperationStatus longRunningOperationStatus, Duration duration, Object obj) {
        return new PollResponse(longRunningOperationStatus, obj, duration);
    }

    private String w(String str) {
        if (CoreUtils.isNullOrEmpty(this.f)) {
            return str;
        }
        UrlBuilder urlBuilder = UrlBuilder.parse(str);
        urlBuilder.setQueryParameter("api-version", this.f);
        return urlBuilder.toString();
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<Boolean> canPoll(final Response<?> response) {
        return Mono.fromSupplier(new Supplier() { // from class: com.azure.core.util.polling.u
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.l(response);
            }
        });
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<U> getResult(PollingContext<T> pollingContext, final TypeReference<U> typeReference) {
        if (pollingContext.getLatestResponse().getStatus() == LongRunningOperationStatus.FAILED) {
            return Mono.error(new AzureException("Long running operation failed."));
        }
        if (pollingContext.getLatestResponse().getStatus() == LongRunningOperationStatus.USER_CANCELLED) {
            return Mono.error(new AzureException("Long running operation cancelled."));
        }
        String data = pollingContext.getData(PollingConstants.RESOURCE_LOCATION);
        if (data == null) {
            String data2 = pollingContext.getData(PollingConstants.HTTP_METHOD);
            if (HttpMethod.PUT.name().equalsIgnoreCase(data2) || HttpMethod.PATCH.name().equalsIgnoreCase(data2)) {
                data = pollingContext.getData(PollingConstants.REQUEST_URL);
            } else {
                if (!HttpMethod.POST.name().equalsIgnoreCase(data2)) {
                    return Mono.error(new AzureException("Cannot get final result"));
                }
                data = pollingContext.getData(PollingConstants.LOCATION);
            }
        }
        if (data == null) {
            return PollingUtils.deserializeResponse(BinaryData.fromString(pollingContext.getData(PollingConstants.POLL_RESPONSE_BODY)), this.b, typeReference);
        }
        final HttpRequest httpRequest = new HttpRequest(HttpMethod.GET, w(data));
        return FluxUtil.withContext(new Function() { // from class: com.azure.core.util.polling.r
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.n(httpRequest, (Context) obj);
            }
        }).flatMap(new l()).map(new m()).flatMap(new Function() { // from class: com.azure.core.util.polling.t
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.m(typeReference, (BinaryData) obj);
            }
        });
    }

    public final /* synthetic */ Mono m(TypeReference typeReference, BinaryData binaryData) {
        return PollingUtils.deserializeResponse(binaryData, this.b, typeReference);
    }

    public final /* synthetic */ Mono n(HttpRequest httpRequest, Context context) {
        return this.a.send(httpRequest, CoreUtils.mergeContexts(context, this.e));
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<PollResponse<T>> onInitialResponse(Response<?> response, PollingContext<T> pollingContext, TypeReference<T> typeReference) {
        HttpHeader httpHeader = response.getHeaders().get(this.d);
        HttpHeader httpHeader2 = response.getHeaders().get(HttpHeaderName.LOCATION);
        if (httpHeader != null) {
            pollingContext.setData(this.d.getCaseSensitiveName(), PollingUtils.getAbsolutePath(httpHeader.getValue(), this.c, f1294g));
        }
        if (httpHeader2 != null) {
            pollingContext.setData(PollingConstants.LOCATION, PollingUtils.getAbsolutePath(httpHeader2.getValue(), this.c, f1294g));
        }
        pollingContext.setData(PollingConstants.HTTP_METHOD, response.getRequest().getHttpMethod().name());
        pollingContext.setData(PollingConstants.REQUEST_URL, response.getRequest().getUrl().toString());
        if (response.getStatusCode() != 200 && response.getStatusCode() != 201 && response.getStatusCode() != 202 && response.getStatusCode() != 204) {
            return Mono.error(new AzureException(String.format("Operation failed or cancelled with status code %d,, '%s' header: %s, and response body: %s", Integer.valueOf(response.getStatusCode()), this.d, httpHeader, PollingUtils.serializeResponse(response.getValue(), this.b))));
        }
        final Duration retryAfterFromHeaders = ImplUtils.getRetryAfterFromHeaders(response.getHeaders(), new com.azure.core.http.policy.l0());
        return PollingUtils.convertResponse(response.getValue(), this.b, typeReference).map(new Function() { // from class: com.azure.core.util.polling.v
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return OperationResourcePollingStrategy.o(retryAfterFromHeaders, obj);
            }
        }).switchIfEmpty(Mono.fromSupplier(new Supplier() { // from class: com.azure.core.util.polling.w
            @Override // java.util.function.Supplier
            public final Object get() {
                return OperationResourcePollingStrategy.p(retryAfterFromHeaders);
            }
        }));
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<PollResponse<T>> poll(final PollingContext<T> pollingContext, final TypeReference<T> typeReference) {
        final HttpRequest httpRequest = new HttpRequest(HttpMethod.GET, w(pollingContext.getData(this.d.getCaseSensitiveName())));
        return FluxUtil.withContext(new Function() { // from class: com.azure.core.util.polling.x
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.q(httpRequest, (Context) obj);
            }
        }).flatMap(new Function() { // from class: com.azure.core.util.polling.y
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.v(pollingContext, typeReference, (HttpResponse) obj);
            }
        });
    }

    public final /* synthetic */ LongRunningOperationStatus r(PollingContext pollingContext, BinaryData binaryData, PollResult pollResult) {
        String resourceLocation = pollResult.getResourceLocation();
        if (resourceLocation != null) {
            pollingContext.setData(PollingConstants.RESOURCE_LOCATION, PollingUtils.getAbsolutePath(resourceLocation, this.c, f1294g));
        }
        pollingContext.setData(PollingConstants.POLL_RESPONSE_BODY, binaryData.toString());
        return pollResult.getStatus();
    }

    public final /* synthetic */ Mono t(HttpResponse httpResponse, BinaryData binaryData, TypeReference typeReference, final LongRunningOperationStatus longRunningOperationStatus) {
        final Duration retryAfterFromHeaders = ImplUtils.getRetryAfterFromHeaders(httpResponse.getHeaders(), new com.azure.core.http.policy.l0());
        return PollingUtils.deserializeResponse(binaryData, this.b, typeReference).map(new Function() { // from class: com.azure.core.util.polling.s
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return OperationResourcePollingStrategy.s(longRunningOperationStatus, retryAfterFromHeaders, obj);
            }
        });
    }

    public final /* synthetic */ Mono u(final PollingContext pollingContext, final HttpResponse httpResponse, final TypeReference typeReference, final BinaryData binaryData) {
        return PollingUtils.deserializeResponse(binaryData, this.b, f1296i).map(new Function() { // from class: com.azure.core.util.polling.a0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.r(pollingContext, binaryData, (PollResult) obj);
            }
        }).flatMap(new Function() { // from class: com.azure.core.util.polling.b0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.t(httpResponse, binaryData, typeReference, (LongRunningOperationStatus) obj);
            }
        });
    }

    public final /* synthetic */ Mono v(final PollingContext pollingContext, final TypeReference typeReference, final HttpResponse httpResponse) {
        return httpResponse.getBodyAsByteArray().map(new m()).flatMap(new Function() { // from class: com.azure.core.util.polling.z
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.u(pollingContext, httpResponse, typeReference, (BinaryData) obj);
            }
        });
    }

    public OperationResourcePollingStrategy(HttpPipeline httpPipeline, ObjectSerializer objectSerializer, String str) {
        this(httpPipeline, objectSerializer, str, Context.NONE);
    }

    public OperationResourcePollingStrategy(HttpPipeline httpPipeline, ObjectSerializer objectSerializer, String str, Context context) {
        this(httpPipeline, null, objectSerializer, str, context);
    }

    public OperationResourcePollingStrategy(HttpPipeline httpPipeline, String str, ObjectSerializer objectSerializer, String str2, Context context) {
        this(str2 == null ? null : HttpHeaderName.fromString(str2), new PollingStrategyOptions(httpPipeline).setEndpoint(str).setSerializer(objectSerializer).setContext(context));
    }

    public OperationResourcePollingStrategy(HttpHeaderName httpHeaderName, PollingStrategyOptions pollingStrategyOptions) {
        ObjectSerializer defaultJsonSerializer;
        Objects.requireNonNull(pollingStrategyOptions, "'pollingStrategyOptions' cannot be null");
        this.a = pollingStrategyOptions.getHttpPipeline();
        this.c = pollingStrategyOptions.getEndpoint();
        if (pollingStrategyOptions.getSerializer() != null) {
            defaultJsonSerializer = pollingStrategyOptions.getSerializer();
        } else {
            defaultJsonSerializer = new DefaultJsonSerializer();
        }
        this.b = defaultJsonSerializer;
        this.d = httpHeaderName == null ? f1295h : httpHeaderName;
        this.f = pollingStrategyOptions.getServiceVersion();
        this.e = pollingStrategyOptions.getContext() == null ? Context.NONE : pollingStrategyOptions.getContext();
    }
}
