package io.cloudx.sdk.internal.ads.banner;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.cloudx.sdk.CloudXAdRevenueListener;
import io.cloudx.sdk.CloudXAdViewListener;
import io.cloudx.sdk.CloudXDestroyable;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXAdKt;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.ads.AdLoader;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.TelemetryAuctionContext;
import io.cloudx.sdk.internal.telemetry.TelemetryErrorKt;
import io.cloudx.sdk.internal.telemetry.TelemetryMetric;
import io.cloudx.sdk.internal.tracker.metrics.MetricsTracker;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtils;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BannerManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u0018J\u0010\u0010\u001d\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010&R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R$\u00107\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010?\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006U"}, d2 = {"Lio/cloudx/sdk/internal/ads/banner/BannerManager;", "Lio/cloudx/sdk/CloudXDestroyable;", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "Lio/cloudx/sdk/internal/ads/AdLoader;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegate;", "adLoader", "Lkotlinx/coroutines/flow/StateFlow;", "", "bannerVisibility", "", "refreshSeconds", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "metricsTracker", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "metricsTelemetryTracker", "<init>", "(Ljava/lang/String;Lio/cloudx/sdk/internal/ads/AdLoader;Lkotlinx/coroutines/flow/StateFlow;ILio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;)V", "Lio/cloudx/sdk/CloudXError;", MRAIDPresenter.ERROR, "", "d", "(Lio/cloudx/sdk/CloudXError;)V", "load", "()V", "startAutoRefresh", "stopAutoRefresh", "destroy", "f", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "banner", "c", "(Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegate;)V", "a", "Ljava/lang/String;", "Lio/cloudx/sdk/internal/ads/AdLoader;", "I", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "e", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "Lio/cloudx/sdk/CloudXLogger;", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lkotlinx/coroutines/CoroutineScope;", "g", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lio/cloudx/sdk/CloudXAdViewListener;", "h", "Lio/cloudx/sdk/CloudXAdViewListener;", "getListener", "()Lio/cloudx/sdk/CloudXAdViewListener;", "setListener", "(Lio/cloudx/sdk/CloudXAdViewListener;)V", "listener", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "i", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "getRevenueListener", "()Lio/cloudx/sdk/CloudXAdRevenueListener;", "setRevenueListener", "(Lio/cloudx/sdk/CloudXAdRevenueListener;)V", "revenueListener", "", "j", "J", "refreshDelayMillis", "Lio/cloudx/sdk/internal/ads/banner/BannerSuspendableTimer;", "k", "Lio/cloudx/sdk/internal/ads/banner/BannerSuspendableTimer;", "bannerRefreshTimer", "l", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegate;", "currentBanner", "Lkotlinx/coroutines/Job;", "m", "Lkotlinx/coroutines/Job;", "refreshJob", "n", "eventObserverJob", "Ljava/util/concurrent/atomic/AtomicLong;", "o", "Ljava/util/concurrent/atomic/AtomicLong;", "loadStartTimeMs", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBannerManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager\n+ 2 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n24#2,2:223\n26#2,3:226\n1#3:225\n*S KotlinDebug\n*F\n+ 1 BannerManager.kt\nio/cloudx/sdk/internal/ads/banner/BannerManager\n*L\n120#1:223,2\n120#1:226,3\n*E\n"})
public final class BannerManager implements CloudXDestroyable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AdLoader<BannerAdapterDelegate> adLoader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int refreshSeconds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final MetricsTracker metricsTracker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final MetricsTelemetryTracker metricsTelemetryTracker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public CloudXAdViewListener listener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public CloudXAdRevenueListener revenueListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final long refreshDelayMillis;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final BannerSuspendableTimer bannerRefreshTimer;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public BannerAdapterDelegate currentBanner;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Job refreshJob;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    public Job eventObserverJob;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final AtomicLong loadStartTimeMs;

    public BannerManager(@NotNull String adUnitId, @NotNull AdLoader<BannerAdapterDelegate> adLoader, @NotNull StateFlow<Boolean> bannerVisibility, int i, @NotNull MetricsTracker metricsTracker, @NotNull MetricsTelemetryTracker metricsTelemetryTracker) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adLoader, "adLoader");
        Intrinsics.checkNotNullParameter(bannerVisibility, "bannerVisibility");
        Intrinsics.checkNotNullParameter(metricsTracker, "metricsTracker");
        Intrinsics.checkNotNullParameter(metricsTelemetryTracker, "metricsTelemetryTracker");
        this.adUnitId = adUnitId;
        this.adLoader = adLoader;
        this.refreshSeconds = i;
        this.metricsTracker = metricsTracker;
        this.metricsTelemetryTracker = metricsTelemetryTracker;
        this.logger = CXLogger.INSTANCE.forAdUnit("BannerManager", adUnitId);
        this.scope = ThreadUtils.INSTANCE.createMainScope("BannerManager");
        this.refreshDelayMillis = TimeUnit.SECONDS.toMillis(i);
        this.bannerRefreshTimer = new BannerSuspendableTimer(bannerVisibility, null, null, 6, null);
        this.loadStartTimeMs = new AtomicLong(0L);
        f();
    }

    private final void d(CloudXError error) {
        long andSet = this.loadStartTimeMs.getAndSet(0L);
        if (andSet > 0) {
            AdLoader.AuctionSnapshot lastAuctionSnapshot = this.adLoader.getLastAuctionSnapshot();
            this.metricsTelemetryTracker.track(new TelemetryMetric.MethodLoad(System.currentTimeMillis() - andSet, lastAuctionSnapshot.getContext(), lastAuctionSnapshot.getTelemetryPayload(), error != null ? TelemetryErrorKt.toTelemetryError(error) : null));
        }
    }

    public static /* synthetic */ void e(BannerManager bannerManager, CloudXError cloudXError, int i, Object obj) {
        if ((i & 1) != 0) {
            cloudXError = null;
        }
        bannerManager.d(cloudXError);
    }

    public final void a() {
        Job job = this.eventObserverJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.eventObserverJob = null;
        BannerAdapterDelegate bannerAdapterDelegate = this.currentBanner;
        if (bannerAdapterDelegate != null) {
            CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying current banner", null, 2, null);
            bannerAdapterDelegate.destroy();
        }
        this.currentBanner = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Continuation<? super Unit> continuation) {
        BannerManager$loadBanner$1 bannerManager$loadBanner$1;
        String str;
        if (continuation instanceof BannerManager$loadBanner$1) {
            bannerManager$loadBanner$1 = (BannerManager$loadBanner$1) continuation;
            int i = bannerManager$loadBanner$1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                bannerManager$loadBanner$1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                bannerManager$loadBanner$1 = new BannerManager$loadBanner$1(this, continuation);
            }
        } else {
            bannerManager$loadBanner$1 = new BannerManager$loadBanner$1(this, continuation);
        }
        Object obj = bannerManager$loadBanner$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bannerManager$loadBanner$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                CloudXLogger.DefaultImpls.d$default(this.logger, "Loading banner", null, 2, null);
                TelemetryAuctionContext context = this.adLoader.getLastAuctionSnapshot().getContext();
                String auctionId = context != null ? context.getAuctionId() : null;
                AdLoader<BannerAdapterDelegate> adLoader = this.adLoader;
                long j = this.loadStartTimeMs.get();
                bannerManager$loadBanner$1.L$0 = auctionId;
                bannerManager$loadBanner$1.label = 1;
                Object objLoad = adLoader.load(j, bannerManager$loadBanner$1);
                if (objLoad == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = auctionId;
                obj = objLoad;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) bannerManager$loadBanner$1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            CXResult cXResult = (CXResult) obj;
            if (cXResult instanceof CXResult.Success) {
                BannerAdapterDelegate bannerAdapterDelegate = (BannerAdapterDelegate) ((CXResult.Success) cXResult).getValue();
                this.bannerRefreshTimer.setBypassVisibilityCheck(false);
                if (str != null) {
                    this.adLoader.clearAuctionDedup(str);
                }
                a();
                e(this, null, 1, null);
                CloudXAdViewListener cloudXAdViewListener = this.listener;
                if (cloudXAdViewListener != null) {
                    cloudXAdViewListener.onAdLoaded(CXAdKt.toDto(bannerAdapterDelegate));
                }
                c(bannerAdapterDelegate);
            } else {
                if (!(cXResult instanceof CXResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                CloudXError error = ((CXResult.Failure) cXResult).getError();
                this.bannerRefreshTimer.setBypassVisibilityCheck(true);
                d(error);
                CloudXAdViewListener cloudXAdViewListener2 = this.listener;
                if (cloudXAdViewListener2 != null) {
                    cloudXAdViewListener2.onAdLoadFailed(this.adUnitId, error);
                }
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.logger.e("Unexpected error during banner load", e2);
            this.bannerRefreshTimer.setBypassVisibilityCheck(true);
            CloudXError cloudXError = CloudXErrorKt.toCloudXError(e2);
            d(cloudXError);
            CloudXAdViewListener cloudXAdViewListener3 = this.listener;
            if (cloudXAdViewListener3 != null) {
                cloudXAdViewListener3.onAdLoadFailed(this.adUnitId, cloudXError);
            }
        }
        return Unit.INSTANCE;
    }

    public final void c(BannerAdapterDelegate banner) {
        CloudXLogger.DefaultImpls.d$default(this.logger, "Observing new banner", null, 2, null);
        this.currentBanner = banner;
        Job job = this.eventObserverJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.eventObserverJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new BannerManager$observeBannerEvents$1(banner, this, null), 3, (Object) null);
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
        this.listener = null;
        this.revenueListener = null;
        this.adLoader.clearAuctionDedup();
        a();
        this.bannerRefreshTimer.destroy();
    }

    public final void f() {
        Job job = this.refreshJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.refreshJob = BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new BannerManager$startRefreshLoop$1(this, null), 3, (Object) null);
    }

    @Nullable
    public final CloudXAdViewListener getListener() {
        return this.listener;
    }

    @Nullable
    public final CloudXAdRevenueListener getRevenueListener() {
        return this.revenueListener;
    }

    public final void load() {
        if (this.bannerRefreshTimer.getIsAutoRefreshEnabled()) {
            CloudXLogger.DefaultImpls.w$default(this.logger, "Unable to load a new ad. Auto-refresh is enabled.", null, 2, null);
        } else {
            this.loadStartTimeMs.compareAndSet(0L, System.currentTimeMillis());
            f();
        }
    }

    public final void setListener(@Nullable CloudXAdViewListener cloudXAdViewListener) {
        this.listener = cloudXAdViewListener;
    }

    public final void setRevenueListener(@Nullable CloudXAdRevenueListener cloudXAdRevenueListener) {
        this.revenueListener = cloudXAdRevenueListener;
    }

    public final void startAutoRefresh() {
        CloudXLogger.DefaultImpls.i$default(this.logger, "Starting auto-refresh", null, 2, null);
        this.bannerRefreshTimer.resume();
    }

    public final void stopAutoRefresh() {
        CloudXLogger.DefaultImpls.i$default(this.logger, "Stopping auto-refresh", null, 2, null);
        this.bannerRefreshTimer.pause();
    }
}
