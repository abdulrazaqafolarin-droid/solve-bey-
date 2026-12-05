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
import com.azure.core.util.polling.implementation.PollingConstants;
import com.azure.core.util.polling.implementation.PollingUtils;
import com.azure.core.util.serializer.ObjectSerializer;
import com.azure.core.util.serializer.TypeReference;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class SyncLocationPollingStrategy<T, U> implements SyncPollingStrategy<T, U> {
    public static final ObjectSerializer f = new DefaultJsonSerializer();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ClientLogger f1305g = new ClientLogger((Class<?>) SyncLocationPollingStrategy.class);
    public final String a;
    public final HttpPipeline b;
    public final ObjectSerializer c;
    public final Context d;
    public final String e;

    public SyncLocationPollingStrategy(HttpPipeline httpPipeline) {
        this(httpPipeline, f, Context.NONE);
    }

    public final String a(String str) {
        if (CoreUtils.isNullOrEmpty(this.e)) {
            return str;
        }
        UrlBuilder urlBuilder = UrlBuilder.parse(str);
        urlBuilder.setQueryParameter("api-version", this.e);
        return urlBuilder.toString();
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public boolean canPoll(Response<?> response) {
        return PollingUtil.t(response, this.a, f1305g);
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public U getResult(PollingContext<T> pollingContext, TypeReference<U> typeReference) {
        String data;
        if (pollingContext.getLatestResponse().getStatus() == LongRunningOperationStatus.FAILED) {
            throw f1305g.logExceptionAsError(new AzureException("Long-running operation failed."));
        }
        if (pollingContext.getLatestResponse().getStatus() == LongRunningOperationStatus.USER_CANCELLED) {
            throw f1305g.logExceptionAsError(new AzureException("Long-running operation cancelled."));
        }
        String data2 = pollingContext.getData(PollingConstants.HTTP_METHOD);
        if (HttpMethod.PUT.name().equalsIgnoreCase(data2) || HttpMethod.PATCH.name().equalsIgnoreCase(data2)) {
            data = pollingContext.getData(PollingConstants.REQUEST_URL);
        } else {
            if (!HttpMethod.POST.name().equalsIgnoreCase(data2)) {
                throw f1305g.logExceptionAsError(new AzureException("Cannot get final result"));
            }
            data = pollingContext.getData(PollingConstants.LOCATION);
        }
        if (data == null) {
            return (U) PollingUtils.deserializeResponseSync(BinaryData.fromString(pollingContext.getData(PollingConstants.POLL_RESPONSE_BODY)), this.c, typeReference);
        }
        HttpResponse httpResponseSendSync = this.b.sendSync(new HttpRequest(HttpMethod.GET, a(data)), this.d);
        try {
            U u = (U) PollingUtils.deserializeResponseSync(httpResponseSendSync.getBodyAsBinaryData(), this.c, typeReference);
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
        HttpHeader httpHeader = response.getHeaders().get(HttpHeaderName.LOCATION);
        if (httpHeader != null) {
            pollingContext.setData(PollingConstants.LOCATION, PollingUtils.getAbsolutePath(httpHeader.getValue(), this.a, f1305g));
        }
        pollingContext.setData(PollingConstants.HTTP_METHOD, response.getRequest().getHttpMethod().name());
        pollingContext.setData(PollingConstants.REQUEST_URL, response.getRequest().getUrl().toString());
        if (response.getStatusCode() != 200 && response.getStatusCode() != 201 && response.getStatusCode() != 202 && response.getStatusCode() != 204) {
            throw f1305g.logExceptionAsError(new AzureException(String.format("Operation failed or cancelled with status code %d, 'Location' header: %s, and response body: %s", Integer.valueOf(response.getStatusCode()), httpHeader, PollingUtils.serializeResponseSync(response.getValue(), this.c))));
        }
        return new PollResponse<>(LongRunningOperationStatus.IN_PROGRESS, PollingUtils.convertResponseSync(response.getValue(), this.c, typeReference), ImplUtils.getRetryAfterFromHeaders(response.getHeaders(), new com.azure.core.http.policy.l0()));
    }

    @Override // com.azure.core.util.polling.SyncPollingStrategy
    public PollResponse<T> poll(PollingContext<T> pollingContext, TypeReference<T> typeReference) {
        LongRunningOperationStatus longRunningOperationStatus;
        HttpResponse httpResponseSendSync = this.b.sendSync(new HttpRequest(HttpMethod.GET, a(pollingContext.getData(PollingConstants.LOCATION))), this.d);
        try {
            HttpHeader httpHeader = httpResponseSendSync.getHeaders().get(HttpHeaderName.LOCATION);
            if (httpHeader != null) {
                pollingContext.setData(PollingConstants.LOCATION, httpHeader.getValue());
            }
            if (httpResponseSendSync.getStatusCode() == 202) {
                longRunningOperationStatus = LongRunningOperationStatus.IN_PROGRESS;
            } else {
                longRunningOperationStatus = (httpResponseSendSync.getStatusCode() < 200 || httpResponseSendSync.getStatusCode() > 204) ? LongRunningOperationStatus.FAILED : LongRunningOperationStatus.SUCCESSFULLY_COMPLETED;
            }
            BinaryData bodyAsBinaryData = httpResponseSendSync.getBodyAsBinaryData();
            pollingContext.setData(PollingConstants.POLL_RESPONSE_BODY, bodyAsBinaryData.toString());
            PollResponse<T> pollResponse = new PollResponse<>(longRunningOperationStatus, PollingUtils.deserializeResponseSync(bodyAsBinaryData, this.c, typeReference), ImplUtils.getRetryAfterFromHeaders(httpResponseSendSync.getHeaders(), new com.azure.core.http.policy.l0()));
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

    public SyncLocationPollingStrategy(HttpPipeline httpPipeline, ObjectSerializer objectSerializer) {
        this(httpPipeline, objectSerializer, Context.NONE);
    }

    public SyncLocationPollingStrategy(HttpPipeline httpPipeline, ObjectSerializer objectSerializer, Context context) {
        this(httpPipeline, null, objectSerializer, context);
    }

    public SyncLocationPollingStrategy(HttpPipeline httpPipeline, String str, ObjectSerializer objectSerializer, Context context) {
        this(new PollingStrategyOptions(httpPipeline).setEndpoint(str).setSerializer(objectSerializer).setContext(context));
    }

    public SyncLocationPollingStrategy(PollingStrategyOptions pollingStrategyOptions) {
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
