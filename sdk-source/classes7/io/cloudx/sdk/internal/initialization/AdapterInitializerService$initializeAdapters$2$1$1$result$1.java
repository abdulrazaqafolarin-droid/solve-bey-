package io.cloudx.sdk.internal.initialization;

import android.content.Context;
import android.os.Bundle;
import io.cloudx.sdk.adapter.CloudXAdapterInitializer;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.config.Config;
import io.cloudx.sdk.internal.util.CXResult;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AdapterInitializerService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/util/CXResult;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.initialization.AdapterInitializerService$initializeAdapters$2$1$1$result$1", f = "AdapterInitializerService.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
public final class AdapterInitializerService$initializeAdapters$2$1$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CXResult<? extends Unit>>, Object> {
    final /* synthetic */ AdNetwork $adNetwork;
    final /* synthetic */ Map.Entry<AdNetwork, Config.Bidder> $bidderCfg;
    final /* synthetic */ Context $context;
    final /* synthetic */ CloudXAdapterInitializer $initializer;
    final /* synthetic */ boolean $testMode;
    int label;
    final /* synthetic */ AdapterInitializerService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AdapterInitializerService$initializeAdapters$2$1$1$result$1(AdapterInitializerService adapterInitializerService, CloudXAdapterInitializer cloudXAdapterInitializer, Context context, Map.Entry<? extends AdNetwork, Config.Bidder> entry, boolean z, AdNetwork adNetwork, Continuation<? super AdapterInitializerService$initializeAdapters$2$1$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = adapterInitializerService;
        this.$initializer = cloudXAdapterInitializer;
        this.$context = context;
        this.$bidderCfg = entry;
        this.$testMode = z;
        this.$adNetwork = adNetwork;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdapterInitializerService$initializeAdapters$2$1$1$result$1(this.this$0, this.$initializer, this.$context, this.$bidderCfg, this.$testMode, this.$adNetwork, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super CXResult<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super CXResult<Unit>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AdapterInitializerService adapterInitializerService = this.this$0;
            CloudXAdapterInitializer cloudXAdapterInitializer = this.$initializer;
            Context context = this.$context;
            Bundle initData = this.$bidderCfg.getValue().getInitData();
            boolean z = this.$testMode;
            AdNetwork adNetwork = this.$adNetwork;
            this.label = 1;
            obj = adapterInitializerService.a(cloudXAdapterInitializer, context, initData, z, adNetwork, this);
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
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super CXResult<Unit>> continuation) {
        return ((AdapterInitializerService$initializeAdapters$2$1$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
