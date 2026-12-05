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
import com.azure.core.util.UrlBuilder;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.polling.implementation.PollResult;
import com.azure.core.util.polling.implementation.PollingConstants;
import com.azure.core.util.polling.implementation.PollingUtils;
import com.azure.core.util.serializer.ObjectSerializer;
import com.azure.core.util.serializer.TypeReference;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class SyncOperationResourcePollingStrategy<T, U> implements SyncPollingStrategy<T, U> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ClientLogger f1306g = new ClientLogger((Class<?>) SyncOperationResourcePollingStrategy.class);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HttpHeaderName f1307h = HttpHeaderName.fromString("Operation-Location");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TypeReference<PollResult> f1308i = TypeReference.createInstance(PollResult.class);
    public final HttpPipeline a;
    public final ObjectSerializer b;
    public final String c;
    public final HttpHeaderName d;
    public final Context e;
    public final String f;

    public SyncOperationResourcePollingStrategy(HttpPipeline httpPipeline) {
        this(f1307h, new PollingStrategyOptions(httpPipeline));
    }

    private String a(String str) {
        if (CoreUtils.isNullOrEmpty(this.f)) {
            return str;
        }
        UrlBuilder urlBuilder = UrlBuilder.parse(str);
        urlBuilder.setQueryParameter("api-version", this.f);
        return urlBuilder.toString();
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public boolean canPoll(Response<?> response) {
        return PollingUtil.v(response, this.d, this.c, f1306g);
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public U getResult(PollingContext<T> pollingContext, TypeReference<U> typeReference) {
        if (pollingContext.getLatestResponse().getStatus() == LongRunningOperationStatus.FAILED) {
            throw f1306g.logExceptionAsError(new AzureException("Long running operation failed."));
        }
        if (pollingContext.getLatestResponse().getStatus() == LongRunningOperationStatus.USER_CANCELLED) {
            throw f1306g.logExceptionAsError(new AzureException("Long running operation cancelled."));
        }
        String data = pollingContext.getData(PollingConstants.RESOURCE_LOCATION);
        if (data == null) {
            String data2 = pollingContext.getData(PollingConstants.HTTP_METHOD);
            if (HttpMethod.PUT.name().equalsIgnoreCase(data2) || HttpMethod.PATCH.name().equalsIgnoreCase(data2)) {
                data = pollingContext.getData(PollingConstants.REQUEST_URL);
            } else {
                if (!HttpMethod.POST.name().equalsIgnoreCase(data2)) {
                    throw f1306g.logExceptionAsError(new AzureException("Cannot get final result"));
                }
                data = pollingContext.getData(PollingConstants.LOCATION);
            }
        }
        if (data == null) {
            return (U) PollingUtils.deserializeResponseSync(BinaryData.fromString(pollingContext.getData(PollingConstants.POLL_RESPONSE_BODY)), this.b, typeReference);
        }
        HttpResponse httpResponseSendSync = this.a.sendSync(new HttpRequest(HttpMethod.GET, a(data)), this.e);
        try {
            U u = (U) PollingUtils.deserializeResponseSync(httpResponseSendSync.getBodyAsBinaryData(), this.b, typeReference);
            httpResponseSendSync.close();
            return u;
        } catch (Throwable th) {
            if (httpResponseSendSync != null) {
                try {
                    httpResponseSendSync.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public PollResponse<T> onInitialResponse(Response<?> response, PollingContext<T> pollingContext, TypeReference<T> typeReference) {
        HttpHeader httpHeader = response.getHeaders().get(this.d);
        HttpHeader httpHeader2 = response.getHeaders().get(HttpHeaderName.LOCATION);
        if (httpHeader != null) {
            pollingContext.setData(this.d.getCaseSensitiveName(), PollingUtils.getAbsolutePath(httpHeader.getValue(), this.c, f1306g));
        }
        if (httpHeader2 != null) {
            pollingContext.setData(PollingConstants.LOCATION, PollingUtils.getAbsolutePath(httpHeader2.getValue(), this.c, f1306g));
        }
        pollingContext.setData(PollingConstants.HTTP_METHOD, response.getRequest().getHttpMethod().name());
        pollingContext.setData(PollingConstants.REQUEST_URL, response.getRequest().getUrl().toString());
        if (response.getStatusCode() != 200 && response.getStatusCode() != 201 && response.getStatusCode() != 202 && response.getStatusCode() != 204) {
            throw f1306g.logExceptionAsError(new AzureException(String.format("Operation failed or cancelled with status code %d, '%s' header: %s, and response body: %s", Integer.valueOf(response.getStatusCode()), this.d, httpHeader, PollingUtils.serializeResponseSync(response.getValue(), this.b))));
        }
        return new PollResponse<>(LongRunningOperationStatus.IN_PROGRESS, PollingUtils.convertResponseSync(response.getValue(), this.b, typeReference), ImplUtils.getRetryAfterFromHeaders(response.getHeaders(), new com.azure.core.http.policy.l0()));
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public PollResponse<T> poll(PollingContext<T> pollingContext, TypeReference<T> typeReference) {
        HttpResponse httpResponseSendSync = this.a.sendSync(new HttpRequest(HttpMethod.GET, a(pollingContext.getData(this.d.getCaseSensitiveName()))), this.e);
        try {
            BinaryData bodyAsBinaryData = httpResponseSendSync.getBodyAsBinaryData();
            PollResult pollResult = (PollResult) PollingUtils.deserializeResponseSync(bodyAsBinaryData, this.b, f1308i);
            String resourceLocation = pollResult.getResourceLocation();
            if (resourceLocation != null) {
                pollingContext.setData(PollingConstants.RESOURCE_LOCATION, PollingUtils.getAbsolutePath(resourceLocation, this.c, f1306g));
            }
            pollingContext.setData(PollingConstants.POLL_RESPONSE_BODY, bodyAsBinaryData.toString());
            PollResponse<T> pollResponse = new PollResponse<>(pollResult.getStatus(), PollingUtils.deserializeResponseSync(bodyAsBinaryData, this.b, typeReference), ImplUtils.getRetryAfterFromHeaders(httpResponseSendSync.getHeaders(), new com.azure.core.http.policy.l0()));
            httpResponseSendSync.close();
            return pollResponse;
        } catch (Throwable th) {
            if (httpResponseSendSync != null) {
                try {
                    httpResponseSendSync.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public SyncOperationResourcePollingStrategy(HttpPipeline httpPipeline, ObjectSerializer objectSerializer, String str) {
        this(httpPipeline, objectSerializer, str, Context.NONE);
    }

    public SyncOperationResourcePollingStrategy(HttpPipeline httpPipeline, ObjectSerializer objectSerializer, String str, Context context) {
        this(httpPipeline, null, objectSerializer, str, context);
    }

    public SyncOperationResourcePollingStrategy(HttpPipeline httpPipeline, String str, ObjectSerializer objectSerializer, String str2, Context context) {
        this(str2 == null ? null : HttpHeaderName.fromString(str2), new PollingStrategyOptions(httpPipeline).setEndpoint(str).setSerializer(objectSerializer).setContext(context));
    }

    public SyncOperationResourcePollingStrategy(HttpHeaderName httpHeaderName, PollingStrategyOptions pollingStrategyOptions) {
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
        this.d = httpHeaderName == null ? f1307h : httpHeaderName;
        this.f = pollingStrategyOptions.getServiceVersion();
        this.e = pollingStrategyOptions.getContext() == null ? Context.NONE : pollingStrategyOptions.getContext();
    }
}
