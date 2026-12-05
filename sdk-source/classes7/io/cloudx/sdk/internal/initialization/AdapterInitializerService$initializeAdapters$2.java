package io.cloudx.sdk.internal.initialization;

import android.content.Context;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterInitializer;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.config.Config;
import io.cloudx.sdk.internal.telemetry.EventTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.tracker.EventTracker;
import io.cloudx.sdk.internal.tracker.metrics.MetricsTracker;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: AdapterInitializerService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.initialization.AdapterInitializerService$initializeAdapters$2", f = "AdapterInitializerService.kt", i = {}, l = {163}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAdapterInitializerService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdapterInitializerService.kt\nio/cloudx/sdk/internal/initialization/AdapterInitializerService$initializeAdapters$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,222:1\n126#2:223\n153#2,3:224\n*S KotlinDebug\n*F\n+ 1 AdapterInitializerService.kt\nio/cloudx/sdk/internal/initialization/AdapterInitializerService$initializeAdapters$2\n*L\n106#1:223\n106#1:224,3\n*E\n"})
public final class AdapterInitializerService$initializeAdapters$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Unit>>, Object> {
    final /* synthetic */ Map<AdNetwork, CloudXAdapterInitializer> $adapterInitializers;
    final /* synthetic */ Map<AdNetwork, Config.Bidder> $bidders;
    final /* synthetic */ Context $context;
    final /* synthetic */ EventTelemetryTracker $eventTelemetryTracker;
    final /* synthetic */ EventTracker $eventTracker;
    final /* synthetic */ MetricsTelemetryTracker $metricsTelemetryTracker;
    final /* synthetic */ MetricsTracker $metricsTracker;
    final /* synthetic */ boolean $testMode;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AdapterInitializerService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AdapterInitializerService$initializeAdapters$2(Map<AdNetwork, Config.Bidder> map, Map<AdNetwork, ? extends CloudXAdapterInitializer> map2, AdapterInitializerService adapterInitializerService, MetricsTracker metricsTracker, MetricsTelemetryTracker metricsTelemetryTracker, EventTracker eventTracker, EventTelemetryTracker eventTelemetryTracker, Context context, boolean z, Continuation<? super AdapterInitializerService$initializeAdapters$2> continuation) {
        super(2, continuation);
        this.$bidders = map;
        this.$adapterInitializers = map2;
        this.this$0 = adapterInitializerService;
        this.$metricsTracker = metricsTracker;
        this.$metricsTelemetryTracker = metricsTelemetryTracker;
        this.$eventTracker = eventTracker;
        this.$eventTelemetryTracker = eventTelemetryTracker;
        this.$context = context;
        this.$testMode = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AdapterInitializerService$initializeAdapters$2 adapterInitializerService$initializeAdapters$2 = new AdapterInitializerService$initializeAdapters$2(this.$bidders, this.$adapterInitializers, this.this$0, this.$metricsTracker, this.$metricsTelemetryTracker, this.$eventTracker, this.$eventTelemetryTracker, this.$context, this.$testMode, continuation);
        adapterInitializerService$initializeAdapters$2.L$0 = obj;
        return adapterInitializerService$initializeAdapters$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<Unit>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Context context;
        Deferred deferredAsync$default;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Map<AdNetwork, Config.Bidder> map = this.$bidders;
        Map<AdNetwork, CloudXAdapterInitializer> map2 = this.$adapterInitializers;
        AdapterInitializerService adapterInitializerService = this.this$0;
        MetricsTracker metricsTracker = this.$metricsTracker;
        MetricsTelemetryTracker metricsTelemetryTracker = this.$metricsTelemetryTracker;
        EventTracker eventTracker = this.$eventTracker;
        EventTelemetryTracker eventTelemetryTracker = this.$eventTelemetryTracker;
        Context context2 = this.$context;
        boolean z2 = this.$testMode;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<AdNetwork, Config.Bidder> entry : map.entrySet()) {
            AdNetwork key = entry.getKey();
            CloudXAdapterInitializer cloudXAdapterInitializer = map2.get(key);
            if (cloudXAdapterInitializer == null) {
                deferredAsync$default = null;
                CloudXLogger.DefaultImpls.w$default(adapterInitializerService.logger, "No initializer found for " + key, null, 2, null);
                z = z2;
                context = context2;
            } else {
                z = z2;
                context = context2;
                deferredAsync$default = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AdapterInitializerService$initializeAdapters$2$1$1(entry, adapterInitializerService, key, metricsTracker, metricsTelemetryTracker, eventTracker, eventTelemetryTracker, cloudXAdapterInitializer, context, z, null), 3, (Object) null);
            }
            arrayList.add(deferredAsync$default);
            metricsTracker = metricsTracker;
            adapterInitializerService = adapterInitializerService;
            eventTracker = eventTracker;
            metricsTelemetryTracker = metricsTelemetryTracker;
            eventTelemetryTracker = eventTelemetryTracker;
            z2 = z;
            context2 = context;
            arrayList = arrayList;
            map2 = map2;
        }
        List listFilterNotNull = CollectionsKt.filterNotNull(arrayList);
        this.label = 1;
        Object objAwaitAll = AwaitKt.awaitAll(listFilterNotNull, this);
        return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Unit>> continuation) {
        return ((AdapterInitializerService$initializeAdapters$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
