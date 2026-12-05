package io.cloudx.sdk.internal.telemetry;

import com.unity3d.services.core.fid.Constants;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TelemetryMetricsCollector.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsCollector;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", "maxPendingMetrics", "<init>", "(Lkotlinx/coroutines/CoroutineScope;I)V", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "metric", "", "track", "(Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;)V", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "metricsTelemetryTracker", "attachTracker", "(Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;)V", "detachTracker", "()V", "a", "Lkotlinx/coroutines/CoroutineScope;", "b", "I", "", "c", "Ljava/util/List;", "pendingMetrics", "d", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "tracker", "Lio/cloudx/sdk/CloudXLogger;", "e", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TelemetryMetricsCollector {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy<TelemetryMetricsCollector> f = LazyKt.lazy(new Function0() { // from class: io.cloudx.sdk.internal.telemetry.j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TelemetryMetricsCollector.b();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int maxPendingMetrics;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<TelemetryMetric> pendingMetrics;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public MetricsTelemetryTracker tracker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: compiled from: TelemetryMetricsCollector.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsCollector$Companion;", "", "<init>", "()V", "MAX_PENDING_METRICS", "", "instance", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsCollector;", Constants.GET_INSTANCE, "()Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsCollector;", "instance$delegate", "Lkotlin/Lazy;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TelemetryMetricsCollector getInstance() {
            return (TelemetryMetricsCollector) TelemetryMetricsCollector.f.getValue();
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.telemetry.TelemetryMetricsCollector$attachTracker$1, reason: invalid class name */
    /* JADX INFO: compiled from: TelemetryMetricsCollector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.telemetry.TelemetryMetricsCollector$attachTracker$1", f = "TelemetryMetricsCollector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTelemetryMetricsCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetricsCollector.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetricsCollector$attachTracker$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n1869#2,2:58\n*S KotlinDebug\n*F\n+ 1 TelemetryMetricsCollector.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetricsCollector$attachTracker$1\n*L\n39#1:58,2\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MetricsTelemetryTracker $metricsTelemetryTracker;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MetricsTelemetryTracker metricsTelemetryTracker, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$metricsTelemetryTracker = metricsTelemetryTracker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TelemetryMetricsCollector.this.new AnonymousClass1(this.$metricsTelemetryTracker, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = TelemetryMetricsCollector.this.pendingMetrics;
            MetricsTelemetryTracker metricsTelemetryTracker = this.$metricsTelemetryTracker;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                metricsTelemetryTracker.track((TelemetryMetric) it.next());
            }
            TelemetryMetricsCollector.this.pendingMetrics.clear();
            TelemetryMetricsCollector.this.tracker = this.$metricsTelemetryTracker;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.telemetry.TelemetryMetricsCollector$detachTracker$1, reason: invalid class name */
    /* JADX INFO: compiled from: TelemetryMetricsCollector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.telemetry.TelemetryMetricsCollector$detachTracker$1", f = "TelemetryMetricsCollector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TelemetryMetricsCollector.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TelemetryMetricsCollector.this.tracker = null;
            TelemetryMetricsCollector.this.pendingMetrics.clear();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.telemetry.TelemetryMetricsCollector$track$1, reason: invalid class name */
    /* JADX INFO: compiled from: TelemetryMetricsCollector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.telemetry.TelemetryMetricsCollector$track$1", f = "TelemetryMetricsCollector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TelemetryMetric $metric;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TelemetryMetric telemetryMetric, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$metric = telemetryMetric;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TelemetryMetricsCollector.this.new AnonymousClass1(this.$metric, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MetricsTelemetryTracker metricsTelemetryTracker = TelemetryMetricsCollector.this.tracker;
            if (metricsTelemetryTracker != null) {
                metricsTelemetryTracker.track(this.$metric);
            } else if (TelemetryMetricsCollector.this.pendingMetrics.size() < TelemetryMetricsCollector.this.maxPendingMetrics) {
                Boxing.boxBoolean(TelemetryMetricsCollector.this.pendingMetrics.add(this.$metric));
            } else {
                CloudXLogger.DefaultImpls.w$default(TelemetryMetricsCollector.this.logger, "Metrics queue full, dropping metric: " + this.$metric.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String(), null, 2, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TelemetryMetricsCollector() {
        CoroutineScope coroutineScope = null;
        this(coroutineScope, 0, 3, coroutineScope);
    }

    public static final TelemetryMetricsCollector b() {
        CoroutineScope coroutineScope = null;
        return new TelemetryMetricsCollector(coroutineScope, 0, 3, coroutineScope);
    }

    public final void attachTracker(@NotNull MetricsTelemetryTracker metricsTelemetryTracker) {
        Intrinsics.checkNotNullParameter(metricsTelemetryTracker, "metricsTelemetryTracker");
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(metricsTelemetryTracker, null), 3, (Object) null);
    }

    public final void detachTracker() {
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void track(@NotNull TelemetryMetric metric) {
        Intrinsics.checkNotNullParameter(metric, "metric");
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(metric, null), 3, (Object) null);
    }

    public TelemetryMetricsCollector(@NotNull CoroutineScope scope, int i) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.maxPendingMetrics = i;
        this.pendingMetrics = new ArrayList();
        this.logger = CXLogger.INSTANCE.forComponent("TelemetryMetricsCollector");
    }

    public /* synthetic */ TelemetryMetricsCollector(CoroutineScope coroutineScope, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ThreadUtils.INSTANCE.createMainScope("TelemetryMetricsCollector") : coroutineScope, (i2 & 2) != 0 ? 100 : i);
    }
}
