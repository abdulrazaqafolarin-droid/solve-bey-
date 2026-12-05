package io.cloudx.sdk.internal.httpclient;

import com.qonversion.android.sdk.internal.api.ApiHeadersProvider;
import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.ui.AdActivity;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.internal.CXConstantsKt;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.CXResultKt;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HttpExtensions.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n\u001aâ\u0001\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122N\b\u0004\u0010\u001b\u001aH\b\u0001\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00142N\b\u0004\u0010\u001c\u001aH\b\u0001\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0014H\u0080H¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0092\u0001\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122N\b\u0004\u0010\u001b\u001aH\b\u0001\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0014H\u0080H¢\u0006\u0004\b\u001d\u0010\u001f\u001aÀ\u0001\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u000b*\u00020\u00012N\b\u0004\u0010\u001b\u001aH\b\u0001\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00142N\b\u0004\u0010\u001c\u001aH\b\u0001\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0014H\u0080H¢\u0006\u0004\b \u0010!\"\u001a\u0010'\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lkotlin/Function2;", "Lokhttp3/Response;", "", "Lio/cloudx/sdk/internal/util/CXResult;", "", "standardCloudXNoContentHandler", "()Lkotlin/jvm/functions/Function2;", "Lokhttp3/Request$Builder;", "appKey", "withBearerAuth", "(Lokhttp3/Request$Builder;Ljava/lang/String;)Lokhttp3/Request$Builder;", "T", "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/Request;", AdActivity.REQUEST_KEY_EXTRA, "Lio/cloudx/sdk/internal/httpclient/RetryStrategy;", "retry", "", "timeoutMs", "Lkotlin/Function3;", "Lkotlin/ParameterName;", MediationMetaData.KEY_NAME, "resp", "body", "Lkotlin/coroutines/Continuation;", "", "onOk", "onNoContent", "executeRequest", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lio/cloudx/sdk/internal/httpclient/RetryStrategy;Ljava/lang/Long;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lio/cloudx/sdk/internal/httpclient/RetryStrategy;Ljava/lang/Long;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toResult", "(Lokhttp3/Response;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/MediaType;", "a", "Lokhttp3/MediaType;", "getJSON_MEDIA_TYPE", "()Lokhttp3/MediaType;", "JSON_MEDIA_TYPE", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHttpExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt\n*L\n1#1,123:1\n66#1:124\n80#1:125\n66#1:126\n80#1:127\n66#1:128\n80#1:129\n*S KotlinDebug\n*F\n+ 1 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt\n*L\n94#1:124\n94#1:125\n94#1:126\n94#1:127\n94#1:128\n94#1:129\n*E\n"})
public final class HttpExtensionsKt {

    @NotNull
    public static final MediaType a = MediaType.Companion.get("application/json; charset=utf-8");

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: io.cloudx.sdk.internal.httpclient.HttpExtensionsKt$executeRequest$2, reason: invalid class name */
    /* JADX INFO: compiled from: HttpExtensions.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/util/CXResult;", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 176)
    @DebugMetadata(c = "io.cloudx.sdk.internal.httpclient.HttpExtensionsKt$executeRequest$2", f = "HttpExtensions.kt", i = {}, l = {68, 126, Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nHttpExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt$executeRequest$2\n+ 2 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt\n*L\n1#1,123:1\n113#2,10:124\n*S KotlinDebug\n*F\n+ 1 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt$executeRequest$2\n*L\n69#1:124,10\n*E\n"})
    public static final class AnonymousClass2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CXResult<? extends T>>, Object> {
        final /* synthetic */ OkHttpClient $client;
        final /* synthetic */ Function3<Response, String, Continuation<? super CXResult<? extends T>>, Object> $onNoContent;
        final /* synthetic */ Function3<Response, String, Continuation<? super CXResult<? extends T>>, Object> $onOk;
        final /* synthetic */ Request $request;
        final /* synthetic */ RetryStrategy $retry;
        final /* synthetic */ Long $timeoutMs;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OkHttpClient okHttpClient, Request request, RetryStrategy retryStrategy, Long l, Function3<? super Response, ? super String, ? super Continuation<? super CXResult<? extends T>>, ? extends Object> function3, Function3<? super Response, ? super String, ? super Continuation<? super CXResult<? extends T>>, ? extends Object> function4, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$client = okHttpClient;
            this.$request = request;
            this.$retry = retryStrategy;
            this.$timeoutMs = l;
            this.$onOk = function3;
            this.$onNoContent = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$client, this.$request, this.$retry, this.$timeoutMs, this.$onOk, this.$onNoContent, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Closeable closeable;
            Function3<Response, String, Continuation<? super CXResult<? extends T>>, Object> function3;
            Function3<Response, String, Continuation<? super CXResult<? extends T>>, Object> function4;
            Closeable closeable2;
            Throwable th;
            String strString;
            CXResult.Failure failure$default;
            Object objInvoke;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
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
                            if (i != 2 && i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            closeable2 = (Closeable) this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                CXResult cXResult = (CXResult) obj;
                                CloseableKt.closeFinally(closeable2, null);
                                return cXResult;
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    CloseableKt.closeFinally(closeable2, th);
                                    throw th3;
                                }
                            }
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Response response = (Response) closeable;
                    ResponseBody responseBodyBody = response.body();
                    if (responseBodyBody == null || (strString = responseBodyBody.string()) == null) {
                        strString = "";
                    }
                    int iCode = response.code();
                    if (iCode != 200) {
                        if (iCode == 204) {
                            this.L$0 = closeable;
                            this.label = 3;
                            objInvoke = function4.invoke(response, strString, this);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (iCode == 429) {
                                failure$default = CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_TOO_MANY_REQUESTS(), null, null, 3, null);
                            } else if (400 <= iCode && iCode < 500) {
                                failure$default = CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_CLIENT_ERROR(), "HTTP " + response.code() + ": " + strString, null, 2, null);
                            } else if (500 > iCode || iCode >= 600) {
                                failure$default = CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_ERROR(), "HTTP " + response.code() + ": " + strString, null, 2, null);
                            } else {
                                failure$default = CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_SERVER_ERROR(), "HTTP " + response.code() + ": " + strString, null, 2, null);
                            }
                            CXResult.Failure failure = failure$default;
                            closeable2 = closeable;
                            obj = failure;
                        }
                        CXResult cXResult2 = (CXResult) obj;
                        CloseableKt.closeFinally(closeable2, null);
                        return cXResult2;
                    }
                    this.L$0 = closeable;
                    this.label = 2;
                    objInvoke = function3.invoke(response, strString, this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    closeable2 = closeable;
                    obj = objInvoke;
                    CXResult cXResult3 = (CXResult) obj;
                    CloseableKt.closeFinally(closeable2, null);
                    return cXResult3;
                } catch (Throwable th4) {
                    closeable2 = closeable;
                    th = th4;
                    throw th;
                }
                closeable = (Closeable) obj;
                function3 = this.$onOk;
                function4 = this.$onNoContent;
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

        public final Object invokeSuspend$$forInline(Object obj) {
            String strString;
            Object failure$default;
            try {
                OkHttpClient okHttpClient = this.$client;
                Request request = this.$request;
                RetryStrategy retryStrategy = this.$retry;
                Long l = this.$timeoutMs;
                InlineMarker.mark(0);
                Object objExecuteWithRetry = RetryStrategyKt.executeWithRetry(okHttpClient, request, retryStrategy, l, this);
                InlineMarker.mark(1);
                Response response = (Closeable) objExecuteWithRetry;
                Function3<Response, String, Continuation<? super CXResult<? extends T>>, Object> function3 = this.$onOk;
                Function3<Response, String, Continuation<? super CXResult<? extends T>>, Object> function4 = this.$onNoContent;
                try {
                    Response response2 = response;
                    InlineMarker.mark(3);
                    ResponseBody responseBodyBody = response2.body();
                    if (responseBodyBody == null || (strString = responseBodyBody.string()) == null) {
                        strString = "";
                    }
                    int iCode = response2.code();
                    if (iCode == 200) {
                        failure$default = function3.invoke(response2, strString, null);
                    } else if (iCode == 204) {
                        failure$default = function4.invoke(response2, strString, null);
                    } else if (iCode == 429) {
                        failure$default = CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_TOO_MANY_REQUESTS(), null, null, 3, null);
                    } else if (400 <= iCode && iCode < 500) {
                        failure$default = CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_CLIENT_ERROR(), "HTTP " + response2.code() + ": " + strString, null, 2, null);
                    } else if (500 > iCode || iCode >= 600) {
                        failure$default = CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_ERROR(), "HTTP " + response2.code() + ": " + strString, null, 2, null);
                    } else {
                        failure$default = CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_SERVER_ERROR(), "HTTP " + response2.code() + ": " + strString, null, 2, null);
                    }
                    CXResult cXResult = (CXResult) failure$default;
                    CloseableKt.closeFinally(response, null);
                    return cXResult;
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
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CXResult<? extends T>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final CXResult b(Response response, String str) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        String strHeader$default = Response.header$default(response, CXConstantsKt.HEADER_CLOUDX_STATUS, (String) null, 2, (Object) null);
        if (Intrinsics.areEqual(strHeader$default, CXConstantsKt.STATUS_SDK_DISABLED)) {
            return CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getSDK_DISABLED(), null, null, 3, null);
        }
        return Intrinsics.areEqual(strHeader$default, CXConstantsKt.STATUS_ADS_DISABLED) ? CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getADS_DISABLED(), null, null, 3, null) : CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNO_FILL(), null, null, 3, null);
    }

    @Nullable
    public static final <T> Object executeRequest(@NotNull OkHttpClient okHttpClient, @NotNull Request request, @NotNull RetryStrategy retryStrategy, @Nullable Long l, @NotNull Function3<? super Response, ? super String, ? super Continuation<? super CXResult<? extends T>>, ? extends Object> function3, @NotNull Function3<? super Response, ? super String, ? super Continuation<? super CXResult<? extends T>>, ? extends Object> function4, @NotNull Continuation<? super CXResult<? extends T>> continuation) {
        return ThreadUtilsKt.withIOContext(new AnonymousClass2(okHttpClient, request, retryStrategy, l, function3, function4, null), continuation);
    }

    public static /* synthetic */ Object executeRequest$default(OkHttpClient okHttpClient, Request request, RetryStrategy retryStrategy, Long l, Function3 function3, Function3 function4, Continuation continuation, int i, Object obj) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(okHttpClient, request, (i & 4) != 0 ? RetryStrategy.None.INSTANCE : retryStrategy, (i & 8) != 0 ? null : l, function3, function4, null);
        InlineMarker.mark(0);
        Object objWithIOContext = ThreadUtilsKt.withIOContext(anonymousClass2, continuation);
        InlineMarker.mark(1);
        return objWithIOContext;
    }

    @NotNull
    public static final MediaType getJSON_MEDIA_TYPE() {
        return a;
    }

    @NotNull
    public static final Function2<Response, String, CXResult> standardCloudXNoContentHandler() {
        return new Function2() { // from class: io.cloudx.sdk.internal.httpclient.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HttpExtensionsKt.b((Response) obj, (String) obj2);
            }
        };
    }

    @Nullable
    public static final <T> Object toResult(@NotNull Response response, @NotNull Function3<? super Response, ? super String, ? super Continuation<? super CXResult<? extends T>>, ? extends Object> function3, @NotNull Function3<? super Response, ? super String, ? super Continuation<? super CXResult<? extends T>>, ? extends Object> function4, @NotNull Continuation<? super CXResult<? extends T>> continuation) {
        String strString;
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null || (strString = responseBodyBody.string()) == null) {
            strString = "";
        }
        int iCode = response.code();
        if (iCode == 200) {
            return function3.invoke(response, strString, continuation);
        }
        if (iCode == 204) {
            return function4.invoke(response, strString, continuation);
        }
        if (iCode == 429) {
            return CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_TOO_MANY_REQUESTS(), null, null, 3, null);
        }
        if (400 <= iCode && iCode < 500) {
            return CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_CLIENT_ERROR(), "HTTP " + response.code() + ": " + strString, null, 2, null);
        }
        if (500 > iCode || iCode >= 600) {
            return CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_ERROR(), "HTTP " + response.code() + ": " + strString, null, 2, null);
        }
        return CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getNETWORK_SERVER_ERROR(), "HTTP " + response.code() + ": " + strString, null, 2, null);
    }

    @NotNull
    public static final Request.Builder withBearerAuth(@NotNull Request.Builder builder, @NotNull String appKey) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        return builder.header(ApiHeadersProvider.AUTHORIZATION, "Bearer " + appKey);
    }

    @Nullable
    public static final <T> Object executeRequest(@NotNull OkHttpClient okHttpClient, @NotNull Request request, @NotNull RetryStrategy retryStrategy, @Nullable Long l, @NotNull Function3<? super Response, ? super String, ? super Continuation<? super CXResult<? extends T>>, ? extends Object> function3, @NotNull Continuation<? super CXResult<? extends T>> continuation) {
        return ThreadUtilsKt.withIOContext(new HttpExtensionsKt$executeRequest$$inlined$executeRequest$1(okHttpClient, request, retryStrategy, l, function3, null), continuation);
    }

    public static /* synthetic */ Object executeRequest$default(OkHttpClient okHttpClient, Request request, RetryStrategy retryStrategy, Long l, Function3 function3, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            retryStrategy = RetryStrategy.None.INSTANCE;
        }
        RetryStrategy retryStrategy2 = retryStrategy;
        if ((i & 8) != 0) {
            l = null;
        }
        HttpExtensionsKt$executeRequest$$inlined$executeRequest$1 httpExtensionsKt$executeRequest$$inlined$executeRequest$1 = new HttpExtensionsKt$executeRequest$$inlined$executeRequest$1(okHttpClient, request, retryStrategy2, l, function3, null);
        InlineMarker.mark(0);
        Object objWithIOContext = ThreadUtilsKt.withIOContext(httpExtensionsKt$executeRequest$$inlined$executeRequest$1, continuation);
        InlineMarker.mark(1);
        return objWithIOContext;
    }
}
