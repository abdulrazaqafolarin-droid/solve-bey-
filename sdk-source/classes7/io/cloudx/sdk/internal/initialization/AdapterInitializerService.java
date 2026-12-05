package io.cloudx.sdk.internal.initialization;

import android.content.Context;
import android.os.Bundle;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterInitializer;
import io.cloudx.sdk.adapter.CloudXAdapterThreadRequirement;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.config.Config;
import io.cloudx.sdk.internal.telemetry.EventTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.TelemetryErrorKt;
import io.cloudx.sdk.internal.telemetry.TelemetryMetric;
import io.cloudx.sdk.internal.tracker.EventTracker;
import io.cloudx.sdk.internal.tracker.metrics.MetricsData;
import io.cloudx.sdk.internal.tracker.metrics.MetricsTracker;
import io.cloudx.sdk.internal.tracker.metrics.MetricsType;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.CXResultKt;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdapterInitializerService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JZ\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\\\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ>\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\tH\u0082@¢\u0006\u0004\b#\u0010$J9\u0010)\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\t2\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010+R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010-¨\u0006/"}, d2 = {"Lio/cloudx/sdk/internal/initialization/AdapterInitializerService;", "", "Lio/cloudx/sdk/internal/initialization/AdapterFactoryResolver;", "adapterResolver", "<init>", "(Lio/cloudx/sdk/internal/initialization/AdapterFactoryResolver;)V", "Landroid/content/Context;", "context", "", "Lio/cloudx/sdk/internal/AdNetwork;", "Lio/cloudx/sdk/internal/config/Config$Bidder;", "bidders", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "eventTracker", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "eventTelemetryTracker", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "metricsTracker", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "metricsTelemetryTracker", "", "testMode", "Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/internal/initialization/AdapterFactories;", "resolveAndInitialize", "(Landroid/content/Context;Ljava/util/Map;Lio/cloudx/sdk/internal/tracker/EventTracker;Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "factories", "", "b", "(Landroid/content/Context;Ljava/util/Map;Lio/cloudx/sdk/internal/initialization/AdapterFactories;Lio/cloudx/sdk/internal/tracker/EventTracker;Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/cloudx/sdk/adapter/CloudXAdapterInitializer;", "initializer", "Landroid/os/Bundle;", "serverExtras", "adNetwork", "a", "(Lio/cloudx/sdk/adapter/CloudXAdapterInitializer;Landroid/content/Context;Landroid/os/Bundle;ZLio/cloudx/sdk/internal/AdNetwork;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "durationMs", "Lio/cloudx/sdk/CloudXError;", MRAIDPresenter.ERROR, "c", "(Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;Lio/cloudx/sdk/internal/AdNetwork;JLio/cloudx/sdk/CloudXError;)V", "Lio/cloudx/sdk/internal/initialization/AdapterFactoryResolver;", "Lio/cloudx/sdk/CloudXLogger;", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdapterInitializerService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdapterInitializerService.kt\nio/cloudx/sdk/internal/initialization/AdapterInitializerService\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n205#2,4:223\n1#3:227\n*S KotlinDebug\n*F\n+ 1 AdapterInitializerService.kt\nio/cloudx/sdk/internal/initialization/AdapterInitializerService\n*L\n72#1:223,4\n*E\n"})
public final class AdapterInitializerService {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AdapterFactoryResolver adapterResolver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.initialization.AdapterInitializerService$resolveAndInitialize$1, reason: invalid class name */
    /* JADX INFO: compiled from: AdapterInitializerService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.initialization.AdapterInitializerService", f = "AdapterInitializerService.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {61, 74}, m = "resolveAndInitialize", n = {"context", "bidders", "eventTracker", "eventTelemetryTracker", "metricsTracker", "metricsTelemetryTracker", "testMode", "metricsTelemetryTracker", "factories", "adapterCount", "start"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "I$0", "J$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AdapterInitializerService.this.resolveAndInitialize(null, null, null, null, null, null, false, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdapterInitializerService() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final Object a(CloudXAdapterInitializer cloudXAdapterInitializer, Context context, Bundle bundle, boolean z, AdNetwork adNetwork, Continuation<? super CXResult<Unit>> continuation) {
        AdapterInitializerService$awaitAdapterInit$block$1 adapterInitializerService$awaitAdapterInit$block$1 = new AdapterInitializerService$awaitAdapterInit$block$1(context, bundle, z, adNetwork, cloudXAdapterInitializer, null);
        CloudXAdapterThreadRequirement initThreadRequirement = cloudXAdapterInitializer.getInitThreadRequirement();
        CloudXAdapterThreadRequirement.Companion companion = CloudXAdapterThreadRequirement.INSTANCE;
        if (Intrinsics.areEqual(initThreadRequirement, companion.getMAIN())) {
            return ThreadUtilsKt.withMainContext(new AdapterInitializerService$awaitAdapterInit$2(adapterInitializerService$awaitAdapterInit$block$1, null), continuation);
        }
        return Intrinsics.areEqual(initThreadRequirement, companion.getBACKGROUND()) ? ThreadUtilsKt.withIOContext(new AdapterInitializerService$awaitAdapterInit$3(adapterInitializerService$awaitAdapterInit$block$1, null), continuation) : adapterInitializerService$awaitAdapterInit$block$1.invoke(continuation);
    }

    public final Object b(Context context, Map<AdNetwork, Config.Bidder> map, AdapterFactories adapterFactories, EventTracker eventTracker, EventTelemetryTracker eventTelemetryTracker, MetricsTracker metricsTracker, MetricsTelemetryTracker metricsTelemetryTracker, boolean z, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AdapterInitializerService$initializeAdapters$2(map, adapterFactories.getInitializers(), this, metricsTracker, metricsTelemetryTracker, eventTracker, eventTelemetryTracker, context, z, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void c(MetricsTracker metricsTracker, MetricsTelemetryTracker metricsTelemetryTracker, AdNetwork adNetwork, long durationMs, CloudXError error) {
        MetricsData metricsDataAdNetwork = new MetricsData().durationMs(durationMs).adNetwork(adNetwork);
        if (error != null) {
            metricsDataAdNetwork.error(error);
        }
        metricsTracker.trackNetworkCall(MetricsType.Network.AdapterInit.INSTANCE, metricsDataAdNetwork);
        metricsTelemetryTracker.track(new TelemetryMetric.AdapterInit(adNetwork.getNetworkName(), durationMs, error != null ? TelemetryErrorKt.toTelemetryError(error) : null));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Nullable
    public final Object resolveAndInitialize(@NotNull Context context, @NotNull Map<AdNetwork, Config.Bidder> map, @NotNull EventTracker eventTracker, @NotNull EventTelemetryTracker eventTelemetryTracker, @NotNull MetricsTracker metricsTracker, @NotNull MetricsTelemetryTracker metricsTelemetryTracker, boolean z, @NotNull Continuation<? super CXResult<AdapterFactories>> continuation) {
        AnonymousClass1 anonymousClass1;
        EventTracker eventTracker2;
        EventTelemetryTracker eventTelemetryTracker2;
        boolean z2;
        Map<AdNetwork, Config.Bidder> map2;
        MetricsTracker metricsTracker2;
        MetricsTelemetryTracker metricsTelemetryTracker2;
        Context context2;
        MetricsTelemetryTracker metricsTelemetryTracker3;
        AdapterFactories adapterFactories;
        int i;
        long j;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objWithIOContext = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass2.label;
        if (i3 != 0) {
            if (i3 == 1) {
                boolean z3 = anonymousClass2.Z$0;
                MetricsTelemetryTracker metricsTelemetryTracker4 = (MetricsTelemetryTracker) anonymousClass2.L$5;
                MetricsTracker metricsTracker3 = (MetricsTracker) anonymousClass2.L$4;
                eventTelemetryTracker2 = (EventTelemetryTracker) anonymousClass2.L$3;
                eventTracker2 = (EventTracker) anonymousClass2.L$2;
                map2 = (Map) anonymousClass2.L$1;
                Context context3 = (Context) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objWithIOContext);
                z2 = z3;
                metricsTracker2 = metricsTracker3;
                metricsTelemetryTracker2 = metricsTelemetryTracker4;
                context2 = context3;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = anonymousClass2.J$0;
                i = anonymousClass2.I$0;
                adapterFactories = (AdapterFactories) anonymousClass2.L$1;
                metricsTelemetryTracker3 = (MetricsTelemetryTracker) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objWithIOContext);
            }
            metricsTelemetryTracker3.track(new TelemetryMetric.AdapterInitAll(Duration.getInWholeMilliseconds-impl(TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j)), i));
            return CXResultKt.toSuccess(adapterFactories);
        }
        ResultKt.throwOnFailure(objWithIOContext);
        AdapterInitializerService$resolveAndInitialize$factoriesResult$1 adapterInitializerService$resolveAndInitialize$factoriesResult$1 = new AdapterInitializerService$resolveAndInitialize$factoriesResult$1(this, map, metricsTelemetryTracker, null);
        anonymousClass2.L$0 = context;
        anonymousClass2.L$1 = map;
        eventTracker2 = eventTracker;
        anonymousClass2.L$2 = eventTracker2;
        anonymousClass2.L$3 = eventTelemetryTracker;
        anonymousClass2.L$4 = metricsTracker;
        anonymousClass2.L$5 = metricsTelemetryTracker;
        anonymousClass2.Z$0 = z;
        anonymousClass2.label = 1;
        objWithIOContext = ThreadUtilsKt.withIOContext(adapterInitializerService$resolveAndInitialize$factoriesResult$1, anonymousClass2);
        if (objWithIOContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        eventTelemetryTracker2 = eventTelemetryTracker;
        z2 = z;
        map2 = map;
        metricsTracker2 = metricsTracker;
        metricsTelemetryTracker2 = metricsTelemetryTracker;
        context2 = context;
        CXResult cXResult = (CXResult) objWithIOContext;
        if (cXResult instanceof CXResult.Failure) {
            return cXResult;
        }
        AdapterFactories adapterFactories2 = (AdapterFactories) cXResult.requireSuccess();
        Map<AdNetwork, CloudXAdapterInitializer> initializers = adapterFactories2.getInitializers();
        int i4 = 0;
        if (!initializers.isEmpty()) {
            Iterator<Map.Entry<AdNetwork, CloudXAdapterInitializer>> it = initializers.entrySet().iterator();
            while (it.hasNext()) {
                if (map2.containsKey(it.next().getKey())) {
                    i4++;
                }
            }
        }
        long j2 = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
        anonymousClass2.L$0 = metricsTelemetryTracker2;
        anonymousClass2.L$1 = adapterFactories2;
        anonymousClass2.L$2 = null;
        anonymousClass2.L$3 = null;
        anonymousClass2.L$4 = null;
        anonymousClass2.L$5 = null;
        anonymousClass2.I$0 = i4;
        anonymousClass2.J$0 = j2;
        anonymousClass2.label = 2;
        int i5 = i4;
        if (b(context2, map2, adapterFactories2, eventTracker2, eventTelemetryTracker2, metricsTracker2, metricsTelemetryTracker2, z2, anonymousClass2) == coroutine_suspended) {
            return coroutine_suspended;
        }
        metricsTelemetryTracker3 = metricsTelemetryTracker2;
        adapterFactories = adapterFactories2;
        i = i5;
        j = j2;
        metricsTelemetryTracker3.track(new TelemetryMetric.AdapterInitAll(Duration.getInWholeMilliseconds-impl(TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j)), i));
        return CXResultKt.toSuccess(adapterFactories);
    }

    public AdapterInitializerService(@NotNull AdapterFactoryResolver adapterResolver) {
        Intrinsics.checkNotNullParameter(adapterResolver, "adapterResolver");
        this.adapterResolver = adapterResolver;
        this.logger = CXLogger.INSTANCE.forComponent("AdapterInitializerService");
    }

    public /* synthetic */ AdapterInitializerService(AdapterFactoryResolver adapterFactoryResolver, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new AdapterFactoryResolver() : adapterFactoryResolver);
    }
}
