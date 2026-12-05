package io.cloudx.sdk.internal.tracker.metrics;

import androidx.annotation.VisibleForTesting;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.config.Config;
import io.cloudx.sdk.internal.tracker.EventType;
import io.cloudx.sdk.internal.tracker.PayloadBuilder;
import io.cloudx.sdk.internal.tracker.XorEncryption;
import io.cloudx.sdk.internal.tracker.bulk.EventAM;
import io.cloudx.sdk.internal.tracker.bulk.EventTrackerBulkApi;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtils;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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

/* JADX INFO: compiled from: MetricsTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001+B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0017\u001a\u00020\u0018J\u001a\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001a\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001a\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u001a\u0010\"\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u0010\u0010#\u001a\u00020\u0018H\u0081@¢\u0006\u0004\b$\u0010%J\f\u0010&\u001a\u00020'*\u00020\u0014H\u0002J\r\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracking;", "accountId", "", "metricConfig", "Lio/cloudx/sdk/internal/config/Config$MetricsConfig;", "payloadBuilder", "Lio/cloudx/sdk/internal/tracker/PayloadBuilder;", "eventTrackerBulkApi", "Lio/cloudx/sdk/internal/tracker/bulk/EventTrackerBulkApi;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "random", "Lkotlin/random/Random;", "<init>", "(Ljava/lang/String;Lio/cloudx/sdk/internal/config/Config$MetricsConfig;Lio/cloudx/sdk/internal/tracker/PayloadBuilder;Lio/cloudx/sdk/internal/tracker/bulk/EventTrackerBulkApi;Lkotlinx/coroutines/CoroutineScope;Lkotlin/random/Random;)V", "logger", "Lio/cloudx/sdk/CloudXLogger;", "queue", "Lkotlin/collections/ArrayDeque;", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker$Metric;", "sendJob", "Lkotlinx/coroutines/Job;", "stop", "", "trackMethodCall", "type", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Method;", JsonStorageKeyNames.DATA_KEY, "Lio/cloudx/sdk/internal/tracker/metrics/MetricsData;", "trackNetworkCall", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsType$Network;", "enqueueMetric", MediationMetaData.KEY_NAME, "enqueueDirectly", "flush", "flush$sdk_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toLegacyEvent", "Lio/cloudx/sdk/internal/tracker/bulk/EventAM;", "queueSize", "", "queueSize$sdk_release", "Metric", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetricsTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetricsTracker.kt\nio/cloudx/sdk/internal/tracker/metrics/MetricsTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n1563#2:168\n1634#2,3:169\n35#3,4:172\n46#3,4:176\n1#4:180\n*S KotlinDebug\n*F\n+ 1 MetricsTracker.kt\nio/cloudx/sdk/internal/tracker/metrics/MetricsTracker\n*L\n138#1:168\n138#1:169,3\n140#1:172,4\n141#1:176,4\n*E\n"})
public final class MetricsTracker implements MetricsTracking {

    @NotNull
    private final String accountId;

    @NotNull
    private final EventTrackerBulkApi eventTrackerBulkApi;

    @NotNull
    private final CloudXLogger logger;

    @NotNull
    private final Config.MetricsConfig metricConfig;

    @NotNull
    private final PayloadBuilder payloadBuilder;

    @NotNull
    private final ArrayDeque<Metric> queue;

    @NotNull
    private final Random random;

    @Nullable
    private Job sendJob;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.tracker.metrics.MetricsTracker$1, reason: invalid class name */
    /* JADX INFO: compiled from: MetricsTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.tracker.metrics.MetricsTracker$1", f = "MetricsTracker.kt", i = {0, 1}, l = {54, 55}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $sendIntervalInSeconds;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MetricsTracker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, MetricsTracker metricsTracker, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$sendIntervalInSeconds = j;
            this.this$0 = metricsTracker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$sendIntervalInSeconds, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0034  */
        /* JADX WARN: Code duplicated, block: B:16:0x0048 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:17:0x0049  */
        /* JADX WARN: Code duplicated, block: B:20:0x0056 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0054 -> B:7:0x0015). Please report as a decompilation issue!!! */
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
                goto L4a
            L27:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
            L2e:
                boolean r1 = kotlinx.coroutines.CoroutineScopeKt.isActive(r7)
                if (r1 == 0) goto L57
                kotlin.time.Duration$Companion r1 = kotlin.time.Duration.Companion
                long r4 = r6.$sendIntervalInSeconds
                kotlin.time.DurationUnit r1 = kotlin.time.DurationUnit.SECONDS
                long r4 = kotlin.time.DurationKt.toDuration(r4, r1)
                r6.L$0 = r7
                r6.label = r3
                java.lang.Object r1 = kotlinx.coroutines.DelayKt.delay-VtjQ1oo(r4, r6)
                if (r1 != r0) goto L49
                return r0
            L49:
                r1 = r7
            L4a:
                io.cloudx.sdk.internal.tracker.metrics.MetricsTracker r7 = r6.this$0
                r6.L$0 = r1
                r6.label = r2
                java.lang.Object r7 = r7.flush$sdk_release(r6)
                if (r7 != r0) goto L15
                return r0
            L57:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.cloudx.sdk.internal.tracker.metrics.MetricsTracker.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MetricsTracker(@NotNull String accountId, @NotNull Config.MetricsConfig metricConfig, @NotNull PayloadBuilder payloadBuilder, @NotNull EventTrackerBulkApi eventTrackerBulkApi, @NotNull CoroutineScope scope, @NotNull Random random) {
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        Intrinsics.checkNotNullParameter(metricConfig, "metricConfig");
        Intrinsics.checkNotNullParameter(payloadBuilder, "payloadBuilder");
        Intrinsics.checkNotNullParameter(eventTrackerBulkApi, "eventTrackerBulkApi");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(random, "random");
        this.accountId = accountId;
        this.metricConfig = metricConfig;
        this.payloadBuilder = payloadBuilder;
        this.eventTrackerBulkApi = eventTrackerBulkApi;
        this.random = random;
        CloudXLogger cloudXLoggerForComponent = CXLogger.INSTANCE.forComponent("MetricsTracker");
        this.logger = cloudXLoggerForComponent;
        this.queue = new ArrayDeque<>();
        long sendIntervalSeconds = metricConfig.getSendIntervalSeconds();
        CloudXLogger.DefaultImpls.d$default(cloudXLoggerForComponent, "Starting metrics tracker with cycle duration: " + sendIntervalSeconds + " seconds, maxQueueSize: " + metricConfig.getMaxQueueSize() + ", sampleRate: " + metricConfig.getSampleRate(), null, 2, null);
        this.sendJob = BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(sendIntervalSeconds, this, null), 3, (Object) null);
    }

    private final void enqueueDirectly(String name, MetricsData data) {
        synchronized (this) {
            try {
                if (this.queue.size() >= RangesKt.coerceAtLeast(this.metricConfig.getMaxQueueSize(), 1)) {
                    Metric metricRemoveFirst = this.queue.removeFirst();
                    CloudXLogger.DefaultImpls.d$default(this.logger, "Queue full, dropped oldest metric: " + metricRemoveFirst.getName(), null, 2, null);
                }
                this.queue.addLast(new Metric(name, data, null, 0L, 12, null));
                CloudXLogger.DefaultImpls.d$default(this.logger, "Metric queued: " + name + " (queue size: " + this.queue.size() + ')', null, 2, null);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void enqueueMetric(String name, MetricsData data) {
        double dCoerceIn = RangesKt.coerceIn(this.metricConfig.getSampleRate(), 0.0d, 1.0d);
        if (dCoerceIn >= 1.0d || this.random.nextDouble() <= dCoerceIn) {
            enqueueDirectly(name, data);
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Metric " + name + " dropped due to sample rate (" + dCoerceIn + ')', null, 2, null);
    }

    private final EventAM toLegacyEvent(Metric metric) {
        String json;
        MetricsData data = metric.getData();
        if (data == null || (json = data.toJson()) == null) {
            json = "{}";
        }
        String strBuildMetricPayload = this.payloadBuilder.buildMetricPayload(metric.getEventId(), metric.getName(), json);
        XorEncryption xorEncryption = XorEncryption.INSTANCE;
        byte[] bArrGenerateXorSecret = xorEncryption.generateXorSecret(this.accountId);
        String strGenerateCampaignIdBase64 = xorEncryption.generateCampaignIdBase64(this.accountId);
        String strEncrypt = xorEncryption.encrypt(strBuildMetricPayload, bArrGenerateXorSecret);
        EventType eventType = EventType.SDK_METRICS;
        return new EventAM(strEncrypt, strGenerateCampaignIdBase64, eventType.getPathSegment(), eventType.getPathSegment());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @VisibleForTesting
    @Nullable
    public final Object flush$sdk_release(@NotNull Continuation<? super Unit> continuation) {
        MetricsTracker$flush$1 metricsTracker$flush$1;
        List list;
        List list2;
        if (continuation instanceof MetricsTracker$flush$1) {
            metricsTracker$flush$1 = (MetricsTracker$flush$1) continuation;
            int i = metricsTracker$flush$1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                metricsTracker$flush$1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                metricsTracker$flush$1 = new MetricsTracker$flush$1(this, continuation);
            }
        } else {
            metricsTracker$flush$1 = new MetricsTracker$flush$1(this, continuation);
        }
        Object objSend = metricsTracker$flush$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = metricsTracker$flush$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSend);
            synchronized (this) {
                list = CollectionsKt.toList(this.queue);
                this.queue.clear();
            }
            if (list.isEmpty()) {
                CloudXLogger.DefaultImpls.d$default(this.logger, "No metrics to send", null, 2, null);
                return Unit.INSTANCE;
            }
            CloudXLogger.DefaultImpls.d$default(this.logger, "Flushing " + list.size() + " metrics", null, 2, null);
            List list3 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(toLegacyEvent((Metric) it.next()));
            }
            EventTrackerBulkApi eventTrackerBulkApi = this.eventTrackerBulkApi;
            metricsTracker$flush$1.L$0 = arrayList;
            metricsTracker$flush$1.label = 1;
            objSend = eventTrackerBulkApi.send(arrayList, metricsTracker$flush$1);
            if (objSend == coroutine_suspended) {
                return coroutine_suspended;
            }
            list2 = arrayList;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) metricsTracker$flush$1.L$0;
            ResultKt.throwOnFailure(objSend);
        }
        CXResult cXResult = (CXResult) objSend;
        if (cXResult instanceof CXResult.Success) {
            CloudXLogger.DefaultImpls.d$default(this.logger, "Successfully sent " + list2.size() + " metrics", null, 2, null);
        }
        if (cXResult instanceof CXResult.Failure) {
            CloudXError error = ((CXResult.Failure) cXResult).getError();
            CloudXLogger.DefaultImpls.w$default(this.logger, "Metrics send failed: " + error.getFormattedMessage(), null, 2, null);
        }
        return Unit.INSTANCE;
    }

    @VisibleForTesting
    public final int queueSize$sdk_release() {
        int size;
        synchronized (this) {
            size = this.queue.size();
        }
        return size;
    }

    public final void stop() {
        Job job = this.sendJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.sendJob = null;
    }

    @Override // io.cloudx.sdk.internal.tracker.metrics.MetricsTracking
    public void trackMethodCall(@NotNull MetricsType.Method type, @Nullable MetricsData data) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Intrinsics.areEqual(this.metricConfig.getSdkApiCallsEnabled(), Boolean.TRUE)) {
            CloudXLogger.DefaultImpls.d$default(this.logger, "SDK API call metrics tracking is disabled for " + type.getTypeCode(), null, 2, null);
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Tracking SDK API call: " + type.getTypeCode(), null, 2, null);
        enqueueMetric(type.getTypeCode(), data);
    }

    @Override // io.cloudx.sdk.internal.tracker.metrics.MetricsTracking
    public void trackNetworkCall(@NotNull MetricsType.Network type, @Nullable MetricsData data) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(type, "type");
        Boolean networkCallsEnabled = this.metricConfig.getNetworkCallsEnabled();
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual2 = Intrinsics.areEqual(networkCallsEnabled, bool);
        if (Intrinsics.areEqual(type, MetricsType.Network.SdkInit.INSTANCE)) {
            zAreEqual = Intrinsics.areEqual(this.metricConfig.getNetworkCallsInitSdkReqEnabled(), bool);
        } else if (Intrinsics.areEqual(type, MetricsType.Network.GeoApi.INSTANCE)) {
            zAreEqual = Intrinsics.areEqual(this.metricConfig.getNetworkCallsGeoReqEnabled(), bool);
        } else if (Intrinsics.areEqual(type, MetricsType.Network.BidRequest.INSTANCE)) {
            zAreEqual = Intrinsics.areEqual(this.metricConfig.getNetworkCallsBidReqEnabled(), bool);
        } else if (Intrinsics.areEqual(type, MetricsType.Network.AdapterInit.INSTANCE)) {
            zAreEqual = Intrinsics.areEqual(this.metricConfig.getNetworkCallsAdapterInitEnabled(), bool);
        } else if (Intrinsics.areEqual(type, MetricsType.Network.AdapterLoad.INSTANCE)) {
            zAreEqual = Intrinsics.areEqual(this.metricConfig.getNetworkCallsAdapterLoadEnabled(), bool);
        } else if (Intrinsics.areEqual(type, MetricsType.Network.AdapterError.INSTANCE)) {
            zAreEqual = Intrinsics.areEqual(this.metricConfig.getNetworkCallsAdapterErrorEnabled(), bool);
        } else if (Intrinsics.areEqual(type, MetricsType.Network.TimeToFirstAd.INSTANCE)) {
            zAreEqual = Intrinsics.areEqual(this.metricConfig.getNetworkCallsTimeToFirstAdEnabled(), bool);
        } else {
            if (!Intrinsics.areEqual(type, MetricsType.Network.BidTokenCollection.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            zAreEqual = Intrinsics.areEqual(this.metricConfig.getNetworkCallsBidTokenEnabled(), bool);
        }
        if (!zAreEqual2 || !zAreEqual) {
            CloudXLogger.DefaultImpls.d$default(this.logger, "Network call metrics tracking is disabled for " + type.getTypeCode(), null, 2, null);
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Tracking network request: " + type.getTypeCode(), null, 2, null);
        enqueueMetric(type.getTypeCode(), data);
    }

    /* JADX INFO: compiled from: MetricsTracker.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker$Metric;", "", MediationMetaData.KEY_NAME, "", JsonStorageKeyNames.DATA_KEY, "Lio/cloudx/sdk/internal/tracker/metrics/MetricsData;", "eventId", "timestamp", "", "<init>", "(Ljava/lang/String;Lio/cloudx/sdk/internal/tracker/metrics/MetricsData;Ljava/lang/String;J)V", "getName", "()Ljava/lang/String;", "getData", "()Lio/cloudx/sdk/internal/tracker/metrics/MetricsData;", "getEventId", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Metric {

        @Nullable
        private final MetricsData data;

        @NotNull
        private final String eventId;

        @NotNull
        private final String name;
        private final long timestamp;

        public Metric(@NotNull String name, @Nullable MetricsData metricsData, @NotNull String eventId, long j) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(eventId, "eventId");
            this.name = name;
            this.data = metricsData;
            this.eventId = eventId;
            this.timestamp = j;
        }

        public static /* synthetic */ Metric copy$default(Metric metric, String str, MetricsData metricsData, String str2, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = metric.name;
            }
            if ((i & 2) != 0) {
                metricsData = metric.data;
            }
            MetricsData metricsData2 = metricsData;
            if ((i & 4) != 0) {
                str2 = metric.eventId;
            }
            String str3 = str2;
            if ((i & 8) != 0) {
                j = metric.timestamp;
            }
            return metric.copy(str, metricsData2, str3, j);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MetricsData getData() {
            return this.data;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getEventId() {
            return this.eventId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        @NotNull
        public final Metric copy(@NotNull String name, @Nullable MetricsData data, @NotNull String eventId, long timestamp) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(eventId, "eventId");
            return new Metric(name, data, eventId, timestamp);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Metric)) {
                return false;
            }
            Metric metric = (Metric) other;
            return Intrinsics.areEqual(this.name, metric.name) && Intrinsics.areEqual(this.data, metric.data) && Intrinsics.areEqual(this.eventId, metric.eventId) && this.timestamp == metric.timestamp;
        }

        @Nullable
        public final MetricsData getData() {
            return this.data;
        }

        @NotNull
        public final String getEventId() {
            return this.eventId;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            MetricsData metricsData = this.data;
            return ((((iHashCode + (metricsData == null ? 0 : metricsData.hashCode())) * 31) + this.eventId.hashCode()) * 31) + Long.hashCode(this.timestamp);
        }

        @NotNull
        public String toString() {
            return "Metric(name=" + this.name + ", data=" + this.data + ", eventId=" + this.eventId + ", timestamp=" + this.timestamp + ')';
        }

        public /* synthetic */ Metric(String str, MetricsData metricsData, String str2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, metricsData, (i & 4) != 0 ? UtilsKt.randomUUID() : str2, (i & 8) != 0 ? System.currentTimeMillis() : j);
        }
    }

    public /* synthetic */ MetricsTracker(String str, Config.MetricsConfig metricsConfig, PayloadBuilder payloadBuilder, EventTrackerBulkApi eventTrackerBulkApi, CoroutineScope coroutineScope, Random random, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, metricsConfig, payloadBuilder, eventTrackerBulkApi, (i & 16) != 0 ? ThreadUtils.INSTANCE.createIOScope("MetricsTracker") : coroutineScope, (i & 32) != 0 ? Random.INSTANCE : random);
    }
}
