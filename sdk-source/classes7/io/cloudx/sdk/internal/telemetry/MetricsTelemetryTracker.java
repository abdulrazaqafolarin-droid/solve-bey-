package io.cloudx.sdk.internal.telemetry;

import com.unity3d.services.core.di.ServiceProvider;
import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.time.TrustedClock;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtils;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MetricsTelemetryTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u00017BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001c\u001a\u00020\u0015H\u0080@¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00068"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "", "Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;", "context", "", "configTelemetryPayload", "endpointUrl", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryApi;", "api", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsConfig;", "config", "Lio/cloudx/sdk/internal/time/TrustedClock;", "trustedClock", "Lkotlin/random/Random;", "random", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryApi;Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsConfig;Lio/cloudx/sdk/internal/time/TrustedClock;Lkotlin/random/Random;Lkotlinx/coroutines/CoroutineScope;)V", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "metric", "", "track", "(Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;)V", "stop", "()V", "flush$sdk_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flush", "a", "Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;", "b", "Ljava/lang/String;", "c", "d", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryApi;", "e", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetricsConfig;", "f", "Lio/cloudx/sdk/internal/time/TrustedClock;", "g", "Lkotlin/random/Random;", "Lio/cloudx/sdk/CloudXLogger;", "h", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lkotlin/collections/ArrayDeque;", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker$QueueEntry;", "i", "Lkotlin/collections/ArrayDeque;", "queue", "Lkotlinx/coroutines/Job;", "j", "Lkotlinx/coroutines/Job;", "sendJob", "QueueEntry", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetricsTelemetryTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetricsTelemetryTracker.kt\nio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n*L\n1#1,133:1\n1491#2:134\n1516#2,3:135\n1519#2,3:145\n1869#2,2:149\n384#3,7:138\n216#4:148\n217#4:151\n35#5,4:152\n46#5,4:156\n*S KotlinDebug\n*F\n+ 1 MetricsTelemetryTracker.kt\nio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker\n*L\n116#1:134\n116#1:135,3\n116#1:145,3\n118#1:149,2\n116#1:138,7\n116#1:148\n116#1:151\n129#1:152,4\n130#1:156,4\n*E\n"})
public final class MetricsTelemetryTracker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TelemetrySdkContext context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String configTelemetryPayload;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final String endpointUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final MetricsTelemetryApi api;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TelemetryMetricsConfig config;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TrustedClock trustedClock;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Random random;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<QueueEntry> queue;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public volatile Job sendJob;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker$1, reason: invalid class name */
    /* JADX INFO: compiled from: MetricsTelemetryTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker$1", f = "MetricsTelemetryTracker.kt", i = {0, 1}, l = {51, 52}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = MetricsTelemetryTracker.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0034  */
        /* JADX WARN: Code duplicated, block: B:16:0x0050 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:17:0x0051  */
        /* JADX WARN: Code duplicated, block: B:20:0x005e A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005c -> B:7:0x0015). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r7)
            L15:
                r7 = r1
                goto L2e
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1f:
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L52
            L27:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
            L2e:
                boolean r1 = kotlinx.coroutines.CoroutineScopeKt.isActive(r7)
                if (r1 == 0) goto L5f
                kotlin.time.Duration$Companion r1 = kotlin.time.Duration.Companion
                io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker r1 = io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker.this
                io.cloudx.sdk.internal.telemetry.TelemetryMetricsConfig r1 = io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker.access$getConfig$p(r1)
                long r4 = r1.getSendIntervalSeconds()
                kotlin.time.DurationUnit r1 = kotlin.time.DurationUnit.SECONDS
                long r4 = kotlin.time.DurationKt.toDuration(r4, r1)
                r6.L$0 = r7
                r6.label = r3
                java.lang.Object r1 = kotlinx.coroutines.DelayKt.delay-VtjQ1oo(r4, r6)
                if (r1 != r0) goto L51
                return r0
            L51:
                r1 = r7
            L52:
                io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker r7 = io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker.this
                r6.L$0 = r1
                r6.label = r2
                java.lang.Object r7 = r7.flush$sdk_release(r6)
                if (r7 != r0) goto L15
                return r0
            L5f:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: MetricsTelemetryTracker.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker$QueueEntry;", "", "Lorg/json/JSONObject;", "header", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "metric", "<init>", "(Lorg/json/JSONObject;Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lorg/json/JSONObject;", "()Lorg/json/JSONObject;", "b", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "()Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class QueueEntry {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final JSONObject header;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TelemetryMetric metric;

        public QueueEntry(@NotNull JSONObject header, @NotNull TelemetryMetric metric) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(metric, "metric");
            this.header = header;
            this.metric = metric;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final JSONObject getHeader() {
            return this.header;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TelemetryMetric getMetric() {
            return this.metric;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueueEntry)) {
                return false;
            }
            QueueEntry queueEntry = (QueueEntry) other;
            return Intrinsics.areEqual(this.header, queueEntry.header) && Intrinsics.areEqual(this.metric, queueEntry.metric);
        }

        public int hashCode() {
            return (this.header.hashCode() * 31) + this.metric.hashCode();
        }

        @NotNull
        public String toString() {
            return "QueueEntry(header=" + this.header + ", metric=" + this.metric + ')';
        }
    }

    public MetricsTelemetryTracker(@NotNull TelemetrySdkContext context, @NotNull String configTelemetryPayload, @Nullable String str, @NotNull MetricsTelemetryApi api, @NotNull TelemetryMetricsConfig config, @NotNull TrustedClock trustedClock, @NotNull Random random, @NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configTelemetryPayload, "configTelemetryPayload");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(trustedClock, "trustedClock");
        Intrinsics.checkNotNullParameter(random, "random");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.context = context;
        this.configTelemetryPayload = configTelemetryPayload;
        this.endpointUrl = str;
        this.api = api;
        this.config = config;
        this.trustedClock = trustedClock;
        this.random = random;
        CloudXLogger cloudXLoggerForComponent = CXLogger.INSTANCE.forComponent("MetricsTelemetryTracker");
        this.logger = cloudXLoggerForComponent;
        this.queue = new ArrayDeque<>();
        if (str != null) {
            CloudXLogger.DefaultImpls.d$default(cloudXLoggerForComponent, "Starting metrics tracker (interval=" + config.getSendIntervalSeconds() + "s, maxQueue=" + config.getMaxQueueSize() + ", sampleRate=" + config.getSampleRate() + ", metrics=" + config.getMetrics().keySet() + ')', null, 2, null);
            this.sendJob = BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Nullable
    public final Object flush$sdk_release(@NotNull Continuation<? super Unit> continuation) throws JSONException {
        MetricsTelemetryTracker$flush$1 metricsTelemetryTracker$flush$1;
        List list;
        List list2;
        if (continuation instanceof MetricsTelemetryTracker$flush$1) {
            metricsTelemetryTracker$flush$1 = (MetricsTelemetryTracker$flush$1) continuation;
            int i = metricsTelemetryTracker$flush$1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                metricsTelemetryTracker$flush$1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                metricsTelemetryTracker$flush$1 = new MetricsTelemetryTracker$flush$1(this, continuation);
            }
        } else {
            metricsTelemetryTracker$flush$1 = new MetricsTelemetryTracker$flush$1(this, continuation);
        }
        Object objPost = metricsTelemetryTracker$flush$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = metricsTelemetryTracker$flush$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objPost);
            String str = this.endpointUrl;
            if (str == null) {
                return Unit.INSTANCE;
            }
            synchronized (this) {
                list = CollectionsKt.toList(this.queue);
                this.queue.clear();
            }
            if (list.isEmpty()) {
                return Unit.INSTANCE;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ServiceProvider.NAMED_SDK, this.context.toJson());
            if (this.configTelemetryPayload.length() > 0) {
                jSONObject.put("configTelemetryPayload", this.configTelemetryPayload);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                String name = ((QueueEntry) obj).getMetric().getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String();
                Object arrayList = linkedHashMap.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str2 = (String) entry.getKey();
                List<QueueEntry> list3 = (List) entry.getValue();
                JSONArray jSONArray = new JSONArray();
                for (QueueEntry queueEntry : list3) {
                    JSONObject json = queueEntry.getMetric().toJson();
                    json.put("header", queueEntry.getHeader());
                    jSONArray.put(json);
                }
                Unit unit = Unit.INSTANCE;
                jSONObject.put(str2, jSONArray);
            }
            CloudXLogger.DefaultImpls.d$default(this.logger, "Flushing " + list.size() + " metrics", null, 2, null);
            MetricsTelemetryApi metricsTelemetryApi = this.api;
            metricsTelemetryTracker$flush$1.L$0 = list;
            metricsTelemetryTracker$flush$1.label = 1;
            objPost = metricsTelemetryApi.post(str, jSONObject, metricsTelemetryTracker$flush$1);
            if (objPost == coroutine_suspended) {
                return coroutine_suspended;
            }
            list2 = list;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) metricsTelemetryTracker$flush$1.L$0;
            ResultKt.throwOnFailure(objPost);
        }
        CXResult cXResult = (CXResult) objPost;
        if (cXResult instanceof CXResult.Success) {
            CloudXLogger.DefaultImpls.d$default(this.logger, "Successfully sent " + list2.size() + " metrics (first-party)", null, 2, null);
        }
        if (cXResult instanceof CXResult.Failure) {
            CloudXError error = ((CXResult.Failure) cXResult).getError();
            CloudXLogger.DefaultImpls.w$default(this.logger, "First-party metrics send failed: " + error.getFormattedMessage(), null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public final void stop() {
        CloudXLogger.DefaultImpls.d$default(this.logger, "Stopping metrics tracker", null, 2, null);
        Job job = this.sendJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.sendJob = null;
    }

    public final void track(@NotNull TelemetryMetric metric) {
        Intrinsics.checkNotNullParameter(metric, "metric");
        if (this.endpointUrl == null) {
            return;
        }
        TelemetryMetricConfig telemetryMetricConfig = this.config.getMetrics().get(metric.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String());
        if (telemetryMetricConfig == null) {
            CloudXLogger.DefaultImpls.v$default(this.logger, "Skipping " + metric.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String() + " (not in config)", null, 2, null);
            return;
        }
        if (this.config.getSampleRate() < 1.0d && this.random.nextDouble() > this.config.getSampleRate()) {
            CloudXLogger.DefaultImpls.v$default(this.logger, "Sampled out " + metric.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String() + " (global gate)", null, 2, null);
            return;
        }
        if (telemetryMetricConfig.getSampleRate() < 1.0d && this.random.nextDouble() > telemetryMetricConfig.getSampleRate()) {
            CloudXLogger.DefaultImpls.v$default(this.logger, "Sampled out " + metric.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String() + " (per-metric gate)", null, 2, null);
            return;
        }
        QueueEntry queueEntry = new QueueEntry(TelemetryUtilsKt.newTelemetryHeader(UtilsKt.randomUUID(), metric.getTimestamp(), this.trustedClock.now()), metric);
        synchronized (this) {
            try {
                if (this.queue.size() >= RangesKt.coerceAtLeast(this.config.getMaxQueueSize(), 1)) {
                    QueueEntry queueEntryRemoveFirst = this.queue.removeFirst();
                    CloudXLogger.DefaultImpls.d$default(this.logger, "Queue full, dropped oldest metric: " + queueEntryRemoveFirst.getMetric().getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String(), null, 2, null);
                }
                this.queue.addLast(queueEntry);
                CloudXLogger.DefaultImpls.v$default(this.logger, "Queued " + metric.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String() + " (queue size: " + this.queue.size() + ')', null, 2, null);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ MetricsTelemetryTracker(TelemetrySdkContext telemetrySdkContext, String str, String str2, MetricsTelemetryApi metricsTelemetryApi, TelemetryMetricsConfig telemetryMetricsConfig, TrustedClock trustedClock, Random random, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(telemetrySdkContext, str, str2, metricsTelemetryApi, (i & 16) != 0 ? new TelemetryMetricsConfig(0L, 0, 0.0d, null, 15, null) : telemetryMetricsConfig, trustedClock, (i & 64) != 0 ? Random.INSTANCE : random, (i & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) != 0 ? ThreadUtils.INSTANCE.createIOScope("MetricsTelemetryTracker") : coroutineScope);
    }
}
