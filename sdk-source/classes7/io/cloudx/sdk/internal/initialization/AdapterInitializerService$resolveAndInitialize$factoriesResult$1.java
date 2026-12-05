package io.cloudx.sdk.internal.initialization;

import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.config.Config;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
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
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/internal/initialization/AdapterFactories;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.initialization.AdapterInitializerService$resolveAndInitialize$factoriesResult$1", f = "AdapterInitializerService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class AdapterInitializerService$resolveAndInitialize$factoriesResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CXResult<? extends AdapterFactories>>, Object> {
    final /* synthetic */ Map<AdNetwork, Config.Bidder> $bidders;
    final /* synthetic */ MetricsTelemetryTracker $metricsTelemetryTracker;
    int label;
    final /* synthetic */ AdapterInitializerService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdapterInitializerService$resolveAndInitialize$factoriesResult$1(AdapterInitializerService adapterInitializerService, Map<AdNetwork, Config.Bidder> map, MetricsTelemetryTracker metricsTelemetryTracker, Continuation<? super AdapterInitializerService$resolveAndInitialize$factoriesResult$1> continuation) {
        super(2, continuation);
        this.this$0 = adapterInitializerService;
        this.$bidders = map;
        this.$metricsTelemetryTracker = metricsTelemetryTracker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdapterInitializerService$resolveAndInitialize$factoriesResult$1(this.this$0, this.$bidders, this.$metricsTelemetryTracker, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super CXResult<? extends AdapterFactories>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super CXResult<AdapterFactories>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.adapterResolver.resolveAdapterFactories(this.$bidders.keySet(), this.$metricsTelemetryTracker);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super CXResult<AdapterFactories>> continuation) {
        return ((AdapterInitializerService$resolveAndInitialize$factoriesResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
