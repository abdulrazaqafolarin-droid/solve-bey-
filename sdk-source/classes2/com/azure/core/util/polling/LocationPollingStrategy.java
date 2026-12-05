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
public class LocationPollingStrategy<T, U> implements PollingStrategy<T, U> {
    public static final ObjectSerializer f = new DefaultJsonSerializer();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ClientLogger f1292g = new ClientLogger((Class<?>) LocationPollingStrategy.class);
    public final String a;
    public final HttpPipeline b;
    public final ObjectSerializer c;
    public final Context d;
    public final String e;

    public LocationPollingStrategy(HttpPipeline httpPipeline) {
        this(httpPipeline, f, Context.NONE);
    }

    public static /* synthetic */ PollResponse m(Duration duration, Object obj) {
        return new PollResponse(LongRunningOperationStatus.IN_PROGRESS, obj, duration);
    }

    public static /* synthetic */ PollResponse n(Duration duration) {
        return new PollResponse(LongRunningOperationStatus.IN_PROGRESS, null, duration);
    }

    public static /* synthetic */ PollResponse p(LongRunningOperationStatus longRunningOperationStatus, Duration duration, Object obj) {
        return new PollResponse(longRunningOperationStatus, obj, duration);
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<Boolean> canPoll(final Response<?> response) {
        return Mono.fromSupplier(new Supplier() { // from class: com.azure.core.util.polling.j
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.j(response);
            }
        });
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<U> getResult(PollingContext<T> pollingContext, final TypeReference<U> typeReference) {
        String data;
        if (pollingContext.getLatestResponse().getStatus() == LongRunningOperationStatus.FAILED) {
            return Mono.error(new AzureException("Long running operation failed."));
        }
        if (pollingContext.getLatestResponse().getStatus() == LongRunningOperationStatus.USER_CANCELLED) {
            return Mono.error(new AzureException("Long running operation cancelled."));
        }
        String data2 = pollingContext.getData(PollingConstants.HTTP_METHOD);
        if (HttpMethod.PUT.name().equalsIgnoreCase(data2) || HttpMethod.PATCH.name().equalsIgnoreCase(data2)) {
            data = pollingContext.getData(PollingConstants.REQUEST_URL);
        } else {
            if (!HttpMethod.POST.name().equalsIgnoreCase(data2)) {
                return Mono.error(new AzureException("Cannot get final result"));
            }
            data = pollingContext.getData(PollingConstants.LOCATION);
        }
        if (data == null) {
            return PollingUtils.deserializeResponse(BinaryData.fromString(pollingContext.getData(PollingConstants.POLL_RESPONSE_BODY)), this.c, typeReference);
        }
        final HttpRequest httpRequest = new HttpRequest(HttpMethod.GET, s(data));
        return FluxUtil.withContext(new Function() { // from class: com.azure.core.util.polling.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.k(httpRequest, (Context) obj);
            }
        }).flatMap(new l()).map(new m()).flatMap(new Function() { // from class: com.azure.core.util.polling.n
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.l(typeReference, (BinaryData) obj);
            }
        });
    }

    public final /* synthetic */ Boolean j(Response response) {
        return Boolean.valueOf(PollingUtil.t(response, this.a, f1292g));
    }

    public final /* synthetic */ Mono k(HttpRequest httpRequest, Context context) {
        return this.b.send(httpRequest, CoreUtils.mergeContexts(context, this.d));
    }

    public final /* synthetic */ Mono l(TypeReference typeReference, BinaryData binaryData) {
        return PollingUtils.deserializeResponse(binaryData, this.c, typeReference);
    }

    public final /* synthetic */ Mono o(HttpRequest httpRequest, Context context) {
        return this.b.send(httpRequest, CoreUtils.mergeContexts(context, this.d));
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<PollResponse<T>> onInitialResponse(Response<?> response, PollingContext<T> pollingContext, TypeReference<T> typeReference) {
        HttpHeader httpHeader = response.getHeaders().get(HttpHeaderName.LOCATION);
        if (httpHeader != null) {
            pollingContext.setData(PollingConstants.LOCATION, PollingUtils.getAbsolutePath(httpHeader.getValue(), this.a, f1292g));
        }
        pollingContext.setData(PollingConstants.HTTP_METHOD, response.getRequest().getHttpMethod().name());
        pollingContext.setData(PollingConstants.REQUEST_URL, response.getRequest().getUrl().toString());
        if (response.getStatusCode() != 200 && response.getStatusCode() != 201 && response.getStatusCode() != 202 && response.getStatusCode() != 204) {
            return Mono.error(new AzureException(String.format("Operation failed or cancelled with status code %d,, 'Location' header: %s, and response body: %s", Integer.valueOf(response.getStatusCode()), httpHeader, PollingUtils.serializeResponse(response.getValue(), this.c))));
        }
        final Duration retryAfterFromHeaders = ImplUtils.getRetryAfterFromHeaders(response.getHeaders(), new com.azure.core.http.policy.l0());
        return PollingUtils.convertResponse(response.getValue(), this.c, typeReference).map(new Function() { // from class: com.azure.core.util.polling.g
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return LocationPollingStrategy.m(retryAfterFromHeaders, obj);
            }
        }).switchIfEmpty(Mono.fromSupplier(new Supplier() { // from class: com.azure.core.util.polling.i
            @Override // java.util.function.Supplier
            public final Object get() {
                return LocationPollingStrategy.n(retryAfterFromHeaders);
            }
        }));
    }

    @Override // com.azure.core.util.polling.PollingStrategy
    public Mono<PollResponse<T>> poll(final PollingContext<T> pollingContext, final TypeReference<T> typeReference) {
        final HttpRequest httpRequest = new HttpRequest(HttpMethod.GET, s(pollingContext.getData(PollingConstants.LOCATION)));
        return FluxUtil.withContext(new Function() { // from class: com.azure.core.util.polling.o
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.o(httpRequest, (Context) obj);
            }
        }).flatMap(new Function() { // from class: com.azure.core.util.polling.p
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.r(pollingContext, typeReference, (HttpResponse) obj);
            }
        });
    }

    public final /* synthetic */ Mono q(PollingContext pollingContext, HttpResponse httpResponse, TypeReference typeReference, final LongRunningOperationStatus longRunningOperationStatus, BinaryData binaryData) {
        pollingContext.setData(PollingConstants.POLL_RESPONSE_BODY, binaryData.toString());
        final Duration retryAfterFromHeaders = ImplUtils.getRetryAfterFromHeaders(httpResponse.getHeaders(), new com.azure.core.http.policy.l0());
        return PollingUtils.deserializeResponse(binaryData, this.c, typeReference).map(new Function() { // from class: com.azure.core.util.polling.h
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return LocationPollingStrategy.p(longRunningOperationStatus, retryAfterFromHeaders, obj);
            }
        });
    }

    public final /* synthetic */ Mono r(final PollingContext pollingContext, final TypeReference typeReference, final HttpResponse httpResponse) {
        LongRunningOperationStatus longRunningOperationStatus;
        HttpHeader httpHeader = httpResponse.getHeaders().get(HttpHeaderName.LOCATION);
        if (httpHeader != null) {
            pollingContext.setData(PollingConstants.LOCATION, httpHeader.getValue());
        }
        if (httpResponse.getStatusCode() == 202) {
            longRunningOperationStatus = LongRunningOperationStatus.IN_PROGRESS;
        } else {
            longRunningOperationStatus = (httpResponse.getStatusCode() < 200 || httpResponse.getStatusCode() > 204) ? LongRunningOperationStatus.FAILED : LongRunningOperationStatus.SUCCESSFULLY_COMPLETED;
        }
        final LongRunningOperationStatus longRunningOperationStatus2 = longRunningOperationStatus;
        return httpResponse.getBodyAsByteArray().map(new m()).flatMap(new Function() { // from class: com.azure.core.util.polling.q
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.q(pollingContext, httpResponse, typeReference, longRunningOperationStatus2, (BinaryData) obj);
            }
        });
    }

    public final String s(String str) {
        if (CoreUtils.isNullOrEmpty(this.e)) {
            return str;
        }
        UrlBuilder urlBuilder = UrlBuilder.parse(str);
        urlBuilder.setQueryParameter("api-version", this.e);
        return urlBuilder.toString();
    }

    public LocationPollingStrategy(HttpPipeline httpPipeline, ObjectSerializer objectSerializer) {
        this(httpPipeline, objectSerializer, Context.NONE);
    }

    public LocationPollingStrategy(HttpPipeline httpPipeline, ObjectSerializer objectSerializer, Context context) {
        this(httpPipeline, null, objectSerializer, context);
    }

    public LocationPollingStrategy(HttpPipeline httpPipeline, String str, ObjectSerializer objectSerializer, Context context) {
        this(new PollingStrategyOptions(httpPipeline).setEndpoint(str).setSerializer(objectSerializer).setContext(context));
    }

    public LocationPollingStrategy(PollingStrategyOptions pollingStrategyOptions) {
        ObjectSerializer serializer;
        Objects.requireNonNull(pollingStrategyOptions, "'pollingStrategyOptions' cannot be null");
        this.b = pollingStrategyOptions.getHttpPipeline();
        this.a = pollingStrategyOptions.getEndpoint();
        if (pollingStrategyOptions.getSerializer() == null) {
            serializer = f;
        } else {
            serializer = pollingStrategyOptions.getSerializer();
        }
        this.c = serializer;
        this.e = pollingStrategyOptions.getServiceVersion();
        this.d = pollingStrategyOptions.getContext() == null ? Context.NONE : pollingStrategyOptions.getContext();
    }
}
