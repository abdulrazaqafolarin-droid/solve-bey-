package io.cloudx.sdk.internal.ads.banner;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BannerManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.BannerManager$startRefreshLoop$1", f = "BannerManager.kt", i = {0, 0, 1}, l = {101, 109}, m = "invokeSuspend", n = {"$this$launch", "mark$iv$iv", "$this$launch"}, s = {"L$0", "J$0", "L$0"})
@SourceDebugExtension({"SMAP\nBannerManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager$startRefreshLoop$1\n+ 2 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n1#1,222:1\n95#2:223\n135#2,3:224\n*S KotlinDebug\n*F\n+ 1 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager$startRefreshLoop$1\n*L\n101#1:223\n101#1:224,3\n*E\n"})
public final class BannerManager$startRefreshLoop$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    long J$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BannerManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerManager$startRefreshLoop$1(BannerManager bannerManager, Continuation<? super BannerManager$startRefreshLoop$1> continuation) {
        super(2, continuation);
        this.this$0 = bannerManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BannerManager$startRefreshLoop$1 bannerManager$startRefreshLoop$1 = new BannerManager$startRefreshLoop$1(this.this$0, continuation);
        bannerManager$startRefreshLoop$1.L$0 = obj;
        return bannerManager$startRefreshLoop$1;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x00be A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00bc -> B:7:0x0015). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:18:0x00be
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L29
            if (r1 == r2) goto L1f
            if (r1 != r3) goto L17
            java.lang.Object r1 = r11.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.ResultKt.throwOnFailure(r12)
        L15:
            r12 = r1
            goto L30
        L17:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1f:
            long r4 = r11.J$0
            java.lang.Object r1 = r11.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.ResultKt.throwOnFailure(r12)
            goto L49
        L29:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.L$0
            kotlinx.coroutines.CoroutineScope r12 = (kotlinx.coroutines.CoroutineScope) r12
        L30:
            kotlinx.coroutines.CoroutineScopeKt.ensureActive(r12)
            io.cloudx.sdk.internal.ads.banner.BannerManager r1 = r11.this$0
            kotlin.time.TimeSource$Monotonic r4 = kotlin.time.TimeSource.Monotonic.INSTANCE
            long r4 = r4.markNow-z9LOYto()
            r11.L$0 = r12
            r11.J$0 = r4
            r11.label = r2
            java.lang.Object r1 = io.cloudx.sdk.internal.ads.banner.BannerManager.access$loadBanner(r1, r11)
            if (r1 != r0) goto L48
            return r0
        L48:
            r1 = r12
        L49:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            kotlin.time.TimedValue r6 = new kotlin.time.TimedValue
            long r4 = kotlin.time.TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(r4)
            r7 = 0
            r6.<init>(r12, r4, r7)
            long r4 = r6.component2-UwyO8pc()
            io.cloudx.sdk.internal.ads.banner.BannerManager r12 = r11.this$0
            io.cloudx.sdk.internal.tracker.metrics.MetricsTracker r12 = io.cloudx.sdk.internal.ads.banner.BannerManager.access$getMetricsTracker$p(r12)
            io.cloudx.sdk.internal.tracker.metrics.MetricsType$Method$BannerRefresh r6 = io.cloudx.sdk.internal.tracker.metrics.MetricsType.Method.BannerRefresh.INSTANCE
            io.cloudx.sdk.internal.tracker.metrics.MetricsData r8 = new io.cloudx.sdk.internal.tracker.metrics.MetricsData
            r8.<init>()
            long r9 = kotlin.time.Duration.getInWholeMilliseconds-impl(r4)
            io.cloudx.sdk.internal.tracker.metrics.MetricsData r8 = r8.durationMs(r9)
            r12.trackMethodCall(r6, r8)
            io.cloudx.sdk.internal.ads.banner.BannerManager r12 = r11.this$0
            io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker r12 = io.cloudx.sdk.internal.ads.banner.BannerManager.access$getMetricsTelemetryTracker$p(r12)
            io.cloudx.sdk.internal.telemetry.TelemetryMetric$BannerRefresh r6 = new io.cloudx.sdk.internal.telemetry.TelemetryMetric$BannerRefresh
            long r4 = kotlin.time.Duration.getInWholeMilliseconds-impl(r4)
            r6.<init>(r4)
            r12.track(r6)
            io.cloudx.sdk.internal.ads.banner.BannerManager r12 = r11.this$0
            io.cloudx.sdk.CloudXLogger r12 = io.cloudx.sdk.internal.ads.banner.BannerManager.access$getLogger$p(r12)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Banner refresh scheduled in "
            r4.append(r5)
            io.cloudx.sdk.internal.ads.banner.BannerManager r5 = r11.this$0
            int r5 = io.cloudx.sdk.internal.ads.banner.BannerManager.access$getRefreshSeconds$p(r5)
            r4.append(r5)
            r5 = 115(0x73, float:1.61E-43)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            io.cloudx.sdk.CloudXLogger.DefaultImpls.d$default(r12, r4, r7, r3, r7)
            io.cloudx.sdk.internal.ads.banner.BannerManager r12 = r11.this$0
            io.cloudx.sdk.internal.ads.banner.BannerSuspendableTimer r12 = io.cloudx.sdk.internal.ads.banner.BannerManager.access$getBannerRefreshTimer$p(r12)
            io.cloudx.sdk.internal.ads.banner.BannerManager r4 = r11.this$0
            long r4 = io.cloudx.sdk.internal.ads.banner.BannerManager.access$getRefreshDelayMillis$p(r4)
            r11.L$0 = r1
            r11.label = r3
            java.lang.Object r12 = r12.awaitTimeout(r4, r11)
            if (r12 != r0) goto L15
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.cloudx.sdk.internal.ads.banner.BannerManager$startRefreshLoop$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BannerManager$startRefreshLoop$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
