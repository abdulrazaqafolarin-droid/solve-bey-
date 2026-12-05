package io.cloudx.sdk.internal.geo;

import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.httpclient.RetryStrategy;
import io.cloudx.sdk.internal.httpclient.RetryStrategyKt;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.CXResultKt;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: HttpExtensions.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\n¨\u0006\u0004"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/util/CXResult;", "T", "Lkotlinx/coroutines/CoroutineScope;", "io/cloudx/sdk/internal/httpclient/HttpExtensionsKt$executeRequest$2"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.geo.GeoApi$fetchGeoHeaders$$inlined$executeRequest$default$1", f = "GeoApi.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nHttpExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt$executeRequest$2\n+ 2 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt\n+ 3 GeoApi.kt\nio/cloudx/sdk/internal/geo/GeoApi\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n113#2,3:124\n122#2:141\n116#2:142\n117#2,4:146\n39#3:127\n40#3,7:134\n49#3,3:143\n1193#4,2:128\n1267#4,4:130\n*S KotlinDebug\n*F\n+ 1 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt$executeRequest$2\n+ 2 GeoApi.kt\nio/cloudx/sdk/internal/geo/GeoApi\n*L\n69#1:124,3\n69#1:141\n69#1:142\n69#1:146,4\n39#2:128,2\n39#2:130,4\n*E\n"})
public final class GeoApi$fetchGeoHeaders$$inlined$executeRequest$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CXResult<? extends Map<String, ? extends String>>>, Object> {
    final /* synthetic */ OkHttpClient $client;
    final /* synthetic */ Request $request;
    final /* synthetic */ RetryStrategy $retry;
    final /* synthetic */ Long $timeoutMs;
    Object L$0;
    int label;
    final /* synthetic */ GeoApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeoApi$fetchGeoHeaders$$inlined$executeRequest$default$1(OkHttpClient okHttpClient, Request request, RetryStrategy retryStrategy, Long l, Continuation continuation, GeoApi geoApi) {
        super(2, continuation);
        this.$client = okHttpClient;
        this.$request = request;
        this.$retry = retryStrategy;
        this.$timeoutMs = l;
        this.this$0 = geoApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeoApi$fetchGeoHeaders$$inlined$executeRequest$default$1(this.$client, this.$request, this.$retry, this.$timeoutMs, continuation, this.this$0);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strString;
        Object failure$default;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OkHttpClient okHttpClient = this.$client;
                Request request = this.$request;
                RetryStrategy retryStrategy = this.$retry;
                Long l = this.$timeoutMs;
                this.label = 1;
                obj = RetryStrategyKt.executeWithRetry(okHttpClient, request, retryStrategy, l, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Response response = (Closeable) obj;
            try {
                Response response2 = response;
                ResponseBody responseBodyBody = response2.body();
                if (responseBodyBody == null || (strString = responseBodyBody.string()) == null) {
                    strString = "";
                }
                int iCode = response2.code();
                if (iCode == 200) {
                    Headers<Pair> headers = response2.headers();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(headers, 10)), 16));
                    for (Pair pair : headers) {
                        Pair pair2 = TuplesKt.to((String) pair.component1(), (String) pair.component2());
                        linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
                    }
                    if (linkedHashMap.isEmpty()) {
                        CloudXLogger.DefaultImpls.w$default(this.this$0.logger, "No headers found in response", null, 2, null);
                        failure$default = CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_INVALID_RESPONSE(), "No headers found in response", null, 2, null);
                    } else {
                        failure$default = CXResultKt.toSuccess(linkedHashMap);
                    }
                } else if (iCode == 204) {
                    failure$default = CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getINTERNAL_ERROR(), "Unexpected status: " + response2.code(), null, 2, null);
                } else if (iCode == 429) {
                    failure$default = CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_TOO_MANY_REQUESTS(), null, null, 3, null);
                } else if (400 <= iCode && iCode < 500) {
                    failure$default = CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_CLIENT_ERROR(), "HTTP " + response2.code() + ": " + strString, null, 2, null);
                } else if (500 > iCode || iCode >= 600) {
                    failure$default = CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_ERROR(), "HTTP " + response2.code() + ": " + strString, null, 2, null);
                } else {
                    failure$default = CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_SERVER_ERROR(), "HTTP " + response2.code() + ": " + strString, null, 2, null);
                }
                CloseableKt.closeFinally(response, null);
                return failure$default;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(response, th);
                    throw th2;
                }
            }
        } catch (InterruptedIOException e) {
            return CXResultKt.toFailure(CloudXErrorCode.INSTANCE.getNETWORK_TIMEOUT(), e.getMessage(), e);
        } catch (IOException e2) {
            return CXResultKt.toFailure(CloudXErrorCode.INSTANCE.getNETWORK_ERROR(), e2.getMessage(), e2);
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
            return CXResultKt.toFailure(CloudXErrorCode.INSTANCE.getINTERNAL_ERROR(), e4.getMessage(), e4);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CXResult<? extends Map<String, ? extends String>>> continuation) {
        return ((GeoApi$fetchGeoHeaders$$inlined$executeRequest$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
