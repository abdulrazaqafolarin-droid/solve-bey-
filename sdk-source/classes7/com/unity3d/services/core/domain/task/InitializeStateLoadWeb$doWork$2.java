package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.extensions.TaskExtensionsKt;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.RequestType;
import com.unity3d.services.core.properties.SdkProperties;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InitializeStateLoadWeb.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/unity3d/services/core/domain/task/InitializeStateLoadWeb$LoadWebResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.unity3d.services.core.domain.task.InitializeStateLoadWeb$doWork$2", f = "InitializeStateLoadWeb.kt", i = {0, 0, 1}, l = {46, 64, 71}, m = "invokeSuspend", n = {"$this$withContext", AdActivity.REQUEST_KEY_EXTRA, AdActivity.REQUEST_KEY_EXTRA}, s = {"L$0", "L$3", "L$2"})
@SourceDebugExtension({"SMAP\nInitializeStateLoadWeb.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitializeStateLoadWeb.kt\ncom/unity3d/services/core/domain/task/InitializeStateLoadWeb$doWork$2\n+ 2 CoroutineExtensions.kt\ncom/unity3d/services/core/extensions/CoroutineExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n24#2:110\n14#2,12:111\n26#2:124\n1#3:123\n*S KotlinDebug\n*F\n+ 1 InitializeStateLoadWeb.kt\ncom/unity3d/services/core/domain/task/InitializeStateLoadWeb$doWork$2\n*L\n40#1:110\n40#1:111,12\n40#1:124\n40#1:123\n*E\n"})
public final class InitializeStateLoadWeb$doWork$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends InitializeStateLoadWeb.LoadWebResult>>, Object> {
    final /* synthetic */ InitializeStateLoadWeb.Params $params;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ InitializeStateLoadWeb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateLoadWeb$doWork$2(InitializeStateLoadWeb.Params params, InitializeStateLoadWeb initializeStateLoadWeb, Continuation<? super InitializeStateLoadWeb$doWork$2> continuation) {
        super(2, continuation);
        this.$params = params;
        this.this$0 = initializeStateLoadWeb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        InitializeStateLoadWeb$doWork$2 initializeStateLoadWeb$doWork$2 = new InitializeStateLoadWeb$doWork$2(this.$params, this.this$0, continuation);
        initializeStateLoadWeb$doWork$2.L$0 = obj;
        return initializeStateLoadWeb$doWork$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends InitializeStateLoadWeb.LoadWebResult>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<InitializeStateLoadWeb.LoadWebResult>>) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x016e A[Catch: all -> 0x0020, CancellationException -> 0x0023, TryCatch #6 {CancellationException -> 0x0023, all -> 0x0020, blocks: (B:8:0x0018, B:54:0x018d, B:58:0x01b0, B:60:0x01ba, B:63:0x01c5, B:64:0x01d7, B:66:0x01da, B:67:0x01e6, B:49:0x0168, B:51:0x016e, B:55:0x0190, B:56:0x01a2, B:48:0x015e, B:41:0x0130, B:57:0x01a3, B:40:0x0126, B:27:0x0075, B:17:0x003d, B:46:0x0155, B:43:0x0136), top: B:83:0x000c, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x018c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0190 A[Catch: all -> 0x0020, CancellationException -> 0x0023, TryCatch #6 {CancellationException -> 0x0023, all -> 0x0020, blocks: (B:8:0x0018, B:54:0x018d, B:58:0x01b0, B:60:0x01ba, B:63:0x01c5, B:64:0x01d7, B:66:0x01da, B:67:0x01e6, B:49:0x0168, B:51:0x016e, B:55:0x0190, B:56:0x01a2, B:48:0x015e, B:41:0x0130, B:57:0x01a3, B:40:0x0126, B:27:0x0075, B:17:0x003d, B:46:0x0155, B:43:0x0136), top: B:83:0x000c, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01da A[Catch: all -> 0x0020, CancellationException -> 0x0023, TryCatch #6 {CancellationException -> 0x0023, all -> 0x0020, blocks: (B:8:0x0018, B:54:0x018d, B:58:0x01b0, B:60:0x01ba, B:63:0x01c5, B:64:0x01d7, B:66:0x01da, B:67:0x01e6, B:49:0x0168, B:51:0x016e, B:55:0x0190, B:56:0x01a2, B:48:0x015e, B:41:0x0130, B:57:0x01a3, B:40:0x0126, B:27:0x0075, B:17:0x003d, B:46:0x0155, B:43:0x0136), top: B:83:0x000c, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0204  */
    /* JADX WARN: Code duplicated, block: B:73:0x0209  */
    /* JADX WARN: Code duplicated, block: B:75:0x020f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.unity3d.services.core.network.model.HttpRequest] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM282constructorimpl;
        Object objM282constructorimpl2;
        ?? r1;
        Object objWithContext;
        Throwable thM285exceptionOrNullimpl;
        InitializeStateLoadWeb.Params params;
        String string;
        String webViewHash;
        HttpRequest httpRequest;
        HttpRequest httpRequest2;
        InitializeStateLoadWeb initializeStateLoadWeb;
        Object objWithRetry;
        Object objM282constructorimpl3;
        HttpRequest httpRequest3;
        Object objMo33invokegIAlus;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ?? r2 = 1;
        try {
            try {
                if (i != 0) {
                    if (i == 1) {
                        httpRequest2 = (HttpRequest) this.L$3;
                        initializeStateLoadWeb = (InitializeStateLoadWeb) this.L$2;
                        params = (InitializeStateLoadWeb.Params) this.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objWithRetry = obj;
                            httpRequest2 = httpRequest2;
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion = Result.INSTANCE;
                            objM282constructorimpl3 = Result.m282constructorimpl(ResultKt.createFailure(th));
                            httpRequest3 = httpRequest2;
                        }
                    } else if (i == 2) {
                        HttpRequest httpRequest4 = (HttpRequest) this.L$2;
                        initializeStateLoadWeb = (InitializeStateLoadWeb) this.L$1;
                        params = (InitializeStateLoadWeb.Params) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objMo33invokegIAlus = ((Result) obj).getValue();
                        r2 = httpRequest4;
                        r2 = httpRequest3;
                        objM282constructorimpl2 = Result.m282constructorimpl(Result.m281boximpl(objMo33invokegIAlus));
                        r1 = r2;
                        if (Result.m288isSuccessimpl(objM282constructorimpl2)) {
                            throw new InitializationException(ErrorState.NetworkWebviewRequest, new Exception("No connected events within the timeout!"), params.getConfig());
                        }
                        CoroutineDispatcher io2 = initializeStateLoadWeb.dispatchers.getIo();
                        InitializeStateLoadWeb$doWork$2$1$webViewData$1 initializeStateLoadWeb$doWork$2$1$webViewData$1 = new InitializeStateLoadWeb$doWork$2$1$webViewData$1(initializeStateLoadWeb, r1, null);
                        this.L$0 = params;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 3;
                        objWithContext = BuildersKt.withContext(io2, initializeStateLoadWeb$doWork$2$1$webViewData$1, this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        InitializeStateLoadWeb.Params params2 = (InitializeStateLoadWeb.Params) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        params = params2;
                        objWithContext = obj;
                    }
                    string = (String) objWithContext;
                    webViewHash = params.getConfig().getWebViewHash();
                    if (webViewHash != null && !Intrinsics.areEqual(Utilities.Sha256(string), webViewHash)) {
                        throw new InitializationException(ErrorState.InvalidHash, new Exception("Invalid webViewHash"), params.getConfig());
                    }
                    if (webViewHash != null) {
                        Utilities.writeFile(new File(SdkProperties.getLocalWebViewFile()), string);
                    }
                    objM282constructorimpl = Result.m282constructorimpl(new InitializeStateLoadWeb.LoadWebResult(params.getConfig(), string));
                    if (Result.m288isSuccessimpl(objM282constructorimpl)) {
                        objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
                    } else {
                        thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
                        if (thM285exceptionOrNullimpl != null) {
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
                        }
                    }
                    return Result.m281boximpl(objM282constructorimpl);
                }
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                InitializeStateLoadWeb.Params params3 = this.$params;
                InitializeStateLoadWeb initializeStateLoadWeb2 = this.this$0;
                Result.Companion companion2 = Result.INSTANCE;
                DeviceLog.info("Unity Ads init: loading webapp from " + params3.getConfig().getWebViewUrl());
                String webViewUrl = params3.getConfig().getWebViewUrl();
                Intrinsics.checkNotNullExpressionValue(webViewUrl, "params.config.webViewUrl");
                HttpRequest httpRequest5 = new HttpRequest(webViewUrl, null, RequestType.GET, null, null, null, null, null, null, 0, 0, 0, 0, false, null, null, 0, 131066, null);
                try {
                    int maxRetries = params3.getConfig().getMaxRetries();
                    double retryScalingFactor = params3.getConfig().getRetryScalingFactor();
                    long retryDelay = params3.getConfig().getRetryDelay();
                    InitializationException initializationException = new InitializationException(ErrorState.NetworkWebviewRequest, new Exception(), params3.getConfig());
                    InitializeStateLoadWeb$doWork$2$1$webViewDataResult$1$1 initializeStateLoadWeb$doWork$2$1$webViewDataResult$1$1 = new InitializeStateLoadWeb$doWork$2$1$webViewDataResult$1$1(initializeStateLoadWeb2, httpRequest5, null);
                    this.L$0 = coroutineScope;
                    this.L$1 = params3;
                    this.L$2 = initializeStateLoadWeb2;
                    this.L$3 = httpRequest5;
                    this.label = 1;
                    httpRequest = httpRequest5;
                    try {
                        objWithRetry = TaskExtensionsKt.withRetry(retryDelay, maxRetries, retryScalingFactor, initializationException, initializeStateLoadWeb$doWork$2$1$webViewDataResult$1$1, this);
                        if (objWithRetry == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        httpRequest2 = httpRequest;
                        params = params3;
                        initializeStateLoadWeb = initializeStateLoadWeb2;
                    } catch (Throwable th2) {
                        th = th2;
                        httpRequest2 = httpRequest;
                        params = params3;
                        initializeStateLoadWeb = initializeStateLoadWeb2;
                        Result.Companion companion3 = Result.INSTANCE;
                        objM282constructorimpl3 = Result.m282constructorimpl(ResultKt.createFailure(th));
                        httpRequest3 = httpRequest2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    httpRequest = httpRequest5;
                }
                objM282constructorimpl3 = Result.m282constructorimpl((HttpResponse) objWithRetry);
                httpRequest3 = httpRequest2;
                if (Result.m287isFailureimpl(objM282constructorimpl3)) {
                    InitializeStateNetworkError initializeStateNetworkError = initializeStateLoadWeb.initializeStateNetworkError;
                    InitializeStateNetworkError.Params params4 = new InitializeStateNetworkError.Params(params.getConfig());
                    this.L$0 = params;
                    this.L$1 = initializeStateLoadWeb;
                    this.L$2 = httpRequest3;
                    this.L$3 = null;
                    this.label = 2;
                    objMo33invokegIAlus = initializeStateNetworkError.mo33invokegIAlus(params4, this);
                    if (objMo33invokegIAlus == coroutine_suspended) {
                        r2 = httpRequest3;
                        return coroutine_suspended;
                    }
                    r2 = httpRequest3;
                    objM282constructorimpl2 = Result.m282constructorimpl(Result.m281boximpl(objMo33invokegIAlus));
                    r1 = r2;
                    if (Result.m288isSuccessimpl(objM282constructorimpl2)) {
                        throw new InitializationException(ErrorState.NetworkWebviewRequest, new Exception("No connected events within the timeout!"), params.getConfig());
                    }
                    CoroutineDispatcher io3 = initializeStateLoadWeb.dispatchers.getIo();
                    InitializeStateLoadWeb$doWork$2$1$webViewData$1 initializeStateLoadWeb$doWork$2$1$webViewData$2 = new InitializeStateLoadWeb$doWork$2$1$webViewData$1(initializeStateLoadWeb, r1, null);
                    this.L$0 = params;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 3;
                    objWithContext = BuildersKt.withContext(io3, initializeStateLoadWeb$doWork$2$1$webViewData$2, this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    string = (String) objWithContext;
                } else {
                    ResultKt.throwOnFailure(objM282constructorimpl3);
                    string = ((HttpResponse) objM282constructorimpl3).getBody().toString();
                }
            } catch (Throwable th4) {
                Result.Companion companion4 = Result.INSTANCE;
                objM282constructorimpl2 = Result.m282constructorimpl(ResultKt.createFailure(th4));
                r1 = r2;
            }
            webViewHash = params.getConfig().getWebViewHash();
            if (webViewHash != null) {
                throw new InitializationException(ErrorState.InvalidHash, new Exception("Invalid webViewHash"), params.getConfig());
            }
            if (webViewHash != null) {
                Utilities.writeFile(new File(SdkProperties.getLocalWebViewFile()), string);
            }
            objM282constructorimpl = Result.m282constructorimpl(new InitializeStateLoadWeb.LoadWebResult(params.getConfig(), string));
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th5) {
            Result.Companion companion5 = Result.INSTANCE;
            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(th5));
        }
        if (Result.m288isSuccessimpl(objM282constructorimpl)) {
            objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
        } else {
            thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
            if (thM285exceptionOrNullimpl != null) {
                objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
            }
        }
        return Result.m281boximpl(objM282constructorimpl);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Result<InitializeStateLoadWeb.LoadWebResult>> continuation) {
        return ((InitializeStateLoadWeb$doWork$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
