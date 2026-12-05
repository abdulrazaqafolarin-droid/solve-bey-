package io.cloudx.sdk.internal.initialization;

import android.content.Context;
import android.os.Bundle;
import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.adapter.CloudXAdapterInitListener;
import io.cloudx.sdk.adapter.CloudXAdapterInitializer;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.adapter.AdapterParamsFactory;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.CXResultKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: AdapterInitializerService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/util/CXResult;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.initialization.AdapterInitializerService$awaitAdapterInit$block$1", f = "AdapterInitializerService.kt", i = {}, l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAdapterInitializerService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdapterInitializerService.kt\nio/cloudx/sdk/internal/initialization/AdapterInitializerService$awaitAdapterInit$block$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,222:1\n426#2,11:223\n*S KotlinDebug\n*F\n+ 1 AdapterInitializerService.kt\nio/cloudx/sdk/internal/initialization/AdapterInitializerService$awaitAdapterInit$block$1\n*L\n175#1:223,11\n*E\n"})
public final class AdapterInitializerService$awaitAdapterInit$block$1 extends SuspendLambda implements Function1<Continuation<? super CXResult<? extends Unit>>, Object> {
    final /* synthetic */ AdNetwork $adNetwork;
    final /* synthetic */ Context $context;
    final /* synthetic */ CloudXAdapterInitializer $initializer;
    final /* synthetic */ Bundle $serverExtras;
    final /* synthetic */ boolean $testMode;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdapterInitializerService$awaitAdapterInit$block$1(Context context, Bundle bundle, boolean z, AdNetwork adNetwork, CloudXAdapterInitializer cloudXAdapterInitializer, Continuation<? super AdapterInitializerService$awaitAdapterInit$block$1> continuation) {
        super(1, continuation);
        this.$context = context;
        this.$serverExtras = bundle;
        this.$testMode = z;
        this.$adNetwork = adNetwork;
        this.$initializer = cloudXAdapterInitializer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AdapterInitializerService$awaitAdapterInit$block$1(this.$context, this.$serverExtras, this.$testMode, this.$adNetwork, this.$initializer, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super CXResult<? extends Unit>> continuation) {
        return invoke2((Continuation<? super CXResult<Unit>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            Bundle bundle = this.$serverExtras;
            boolean z = this.$testMode;
            AdNetwork adNetwork = this.$adNetwork;
            CloudXAdapterInitializer cloudXAdapterInitializer = this.$initializer;
            this.L$0 = context;
            this.L$1 = bundle;
            this.L$2 = adNetwork;
            this.L$3 = cloudXAdapterInitializer;
            this.Z$0 = z;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            cloudXAdapterInitializer.initialize(AdapterParamsFactory.INSTANCE.createInitParams(context, bundle, z, new CloudXAdapterInitListener() { // from class: io.cloudx.sdk.internal.initialization.AdapterInitializerService$awaitAdapterInit$block$1$1$initParams$1
                @Override // io.cloudx.sdk.adapter.CloudXAdapterInitListener
                public void onInitializationFailed(CloudXError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<CXResult<Unit>> cancellableContinuation = cancellableContinuationImpl;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m282constructorimpl(new CXResult.Failure(error)));
                    }
                }

                @Override // io.cloudx.sdk.adapter.CloudXAdapterInitListener
                public void onInitialized() {
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<CXResult<Unit>> cancellableContinuation = cancellableContinuationImpl;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m282constructorimpl(CXResultKt.toSuccess(Unit.INSTANCE)));
                    }
                }
            }, adNetwork + "AdapterInitializer"));
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super CXResult<Unit>> continuation) {
        return ((AdapterInitializerService$awaitAdapterInit$block$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
