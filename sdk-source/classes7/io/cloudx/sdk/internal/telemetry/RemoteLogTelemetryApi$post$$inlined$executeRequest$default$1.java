package io.cloudx.sdk.internal.telemetry;

import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.internal.httpclient.RetryStrategy;
import io.cloudx.sdk.internal.httpclient.RetryStrategyKt;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.CXResultKt;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: HttpExtensions.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\n¨\u0006\u0005"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/util/CXResult;", "T", "Lkotlinx/coroutines/CoroutineScope;", "io/cloudx/sdk/internal/httpclient/HttpExtensionsKt$executeRequest$2", "io/cloudx/sdk/internal/httpclient/HttpExtensionsKt$executeRequest$$inlined$executeRequest$1"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.telemetry.RemoteLogTelemetryApi$post$$inlined$executeRequest$default$1", f = "RemoteLogTelemetryApi.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nHttpExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt$executeRequest$2\n+ 2 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt\n+ 3 RemoteLogTelemetryApi.kt\nio/cloudx/sdk/internal/telemetry/RemoteLogTelemetryApi\n*L\n1#1,123:1\n113#2,3:124\n122#2:128\n116#2:129\n102#2:130\n117#2,4:131\n37#3:127\n*S KotlinDebug\n*F\n+ 1 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt$executeRequest$2\n*L\n69#1:124,3\n69#1:128\n69#1:129\n69#1:131,4\n*E\n"})
public final class RemoteLogTelemetryApi$post$$inlined$executeRequest$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CXResult<? extends Unit>>, Object> {
    final /* synthetic */ OkHttpClient $client;
    final /* synthetic */ Request $request;
    final /* synthetic */ RetryStrategy $retry;
    final /* synthetic */ Long $timeoutMs;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteLogTelemetryApi$post$$inlined$executeRequest$default$1(OkHttpClient okHttpClient, Request request, RetryStrategy retryStrategy, Long l, Continuation continuation) {
        super(2, continuation);
        this.$client = okHttpClient;
        this.$request = request;
        this.$retry = retryStrategy;
        this.$timeoutMs = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RemoteLogTelemetryApi$post$$inlined$executeRequest$default$1(this.$client, this.$request, this.$retry, this.$timeoutMs, continuation);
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
                    failure$default = CXResultKt.toSuccess(Unit.INSTANCE);
                } else if (iCode == 204) {
                    failure$default = CXResultKt.toSuccess(Unit.INSTANCE);
                    Intrinsics.checkNotNull(failure$default, "null cannot be cast to non-null type io.cloudx.sdk.internal.util.CXResult<T of io.cloudx.sdk.internal.httpclient.HttpExtensionsKt.executeRequest>");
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
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CXResult<? extends Unit>> continuation) {
        return ((RemoteLogTelemetryApi$post$$inlined$executeRequest$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
