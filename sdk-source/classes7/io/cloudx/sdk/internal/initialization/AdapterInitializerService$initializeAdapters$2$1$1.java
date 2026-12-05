package io.cloudx.sdk.internal.initialization;

import android.content.Context;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterInitializer;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.config.Config;
import io.cloudx.sdk.internal.telemetry.EventTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.tracker.EventTracker;
import io.cloudx.sdk.internal.tracker.metrics.MetricsTracker;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.CXResultKt;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: AdapterInitializerService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.initialization.AdapterInitializerService$initializeAdapters$2$1$1", f = "AdapterInitializerService.kt", i = {0, 0}, l = {118}, m = "invokeSuspend", n = {"start", "timeoutMs"}, s = {"J$0", "J$1"})
public final class AdapterInitializerService$initializeAdapters$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AdNetwork $adNetwork;
    final /* synthetic */ Map.Entry<AdNetwork, Config.Bidder> $bidderCfg;
    final /* synthetic */ Context $context;
    final /* synthetic */ EventTelemetryTracker $eventTelemetryTracker;
    final /* synthetic */ EventTracker $eventTracker;
    final /* synthetic */ CloudXAdapterInitializer $initializer;
    final /* synthetic */ MetricsTelemetryTracker $metricsTelemetryTracker;
    final /* synthetic */ MetricsTracker $metricsTracker;
    final /* synthetic */ boolean $testMode;
    long J$0;
    long J$1;
    int label;
    final /* synthetic */ AdapterInitializerService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AdapterInitializerService$initializeAdapters$2$1$1(Map.Entry<? extends AdNetwork, Config.Bidder> entry, AdapterInitializerService adapterInitializerService, AdNetwork adNetwork, MetricsTracker metricsTracker, MetricsTelemetryTracker metricsTelemetryTracker, EventTracker eventTracker, EventTelemetryTracker eventTelemetryTracker, CloudXAdapterInitializer cloudXAdapterInitializer, Context context, boolean z, Continuation<? super AdapterInitializerService$initializeAdapters$2$1$1> continuation) {
        super(2, continuation);
        this.$bidderCfg = entry;
        this.this$0 = adapterInitializerService;
        this.$adNetwork = adNetwork;
        this.$metricsTracker = metricsTracker;
        this.$metricsTelemetryTracker = metricsTelemetryTracker;
        this.$eventTracker = eventTracker;
        this.$eventTelemetryTracker = eventTelemetryTracker;
        this.$initializer = cloudXAdapterInitializer;
        this.$context = context;
        this.$testMode = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdapterInitializerService$initializeAdapters$2$1$1(this.$bidderCfg, this.this$0, this.$adNetwork, this.$metricsTracker, this.$metricsTelemetryTracker, this.$eventTracker, this.$eventTelemetryTracker, this.$initializer, this.$context, this.$testMode, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        Object objWithTimeoutOrNull;
        long j2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                j = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                Long initTimeoutMs = this.$bidderCfg.getValue().getInitTimeoutMs();
                long jLongValue = initTimeoutMs != null ? initTimeoutMs.longValue() : LongCompanionObject.MAX_VALUE;
                AdapterInitializerService$initializeAdapters$2$1$1$result$1 adapterInitializerService$initializeAdapters$2$1$1$result$1 = new AdapterInitializerService$initializeAdapters$2$1$1$result$1(this.this$0, this.$initializer, this.$context, this.$bidderCfg, this.$testMode, this.$adNetwork, null);
                this.J$0 = j;
                this.J$1 = jLongValue;
                this.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jLongValue, adapterInitializerService$initializeAdapters$2$1$1$result$1, this);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j2 = jLongValue;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = this.J$1;
                j = this.J$0;
                ResultKt.throwOnFailure(obj);
                objWithTimeoutOrNull = obj;
            }
            CXResult failure$default = (CXResult) objWithTimeoutOrNull;
            if (failure$default == null) {
                failure$default = CXResultKt.toFailure$default(CloudXErrorCode.INSTANCE.getADAPTER_INITIALIZATION_TIMEOUT(), "Adapter initialization timed out after " + j2 + "ms", null, 2, null);
            }
            long j3 = Duration.getInWholeMilliseconds-impl(TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j));
            CloudXError cloudXErrorFailureOrNull = failure$default.failureOrNull();
            if (cloudXErrorFailureOrNull != null) {
                CloudXLogger.DefaultImpls.e$default(this.this$0.logger, "Failed to initialize adapter for " + this.$adNetwork + ": " + cloudXErrorFailureOrNull.getFormattedMessage(), null, 2, null);
            }
            this.this$0.c(this.$metricsTracker, this.$metricsTelemetryTracker, this.$adNetwork, j3, cloudXErrorFailureOrNull);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            long j4 = Duration.getInWholeMilliseconds-impl(TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j));
            this.this$0.logger.e("Failed to initialize adapter for " + this.$adNetwork, e2);
            EventTracker eventTracker = this.$eventTracker;
            String str = "Adapter initialization failed: " + this.$adNetwork;
            String message = e2.getMessage();
            if (message == null) {
                message = "";
            }
            eventTracker.trackError(str, message);
            this.$eventTelemetryTracker.trackError("Adapter initialization failed: " + this.$adNetwork, ExceptionsKt.stackTraceToString(e2));
            this.this$0.c(this.$metricsTracker, this.$metricsTelemetryTracker, this.$adNetwork, j4, CloudXErrorKt.toCloudXError(e2));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AdapterInitializerService$initializeAdapters$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
