package io.cloudx.sdk.internal.ads.banner;

import android.content.Context;
import com.unity3d.services.UnityAdsConstants;
import io.cloudx.sdk.adapter.CloudXAdViewAdapter;
import io.cloudx.sdk.adapter.CloudXAdViewAdapterFactory;
import io.cloudx.sdk.adapter.CloudXAdViewAdapterListener;
import io.cloudx.sdk.adapter.CloudXAdViewAdapterParams;
import io.cloudx.sdk.adapter.CloudXAdViewSize;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.AdType;
import io.cloudx.sdk.internal.AdTypeKt;
import io.cloudx.sdk.internal.adapter.AdapterParamsFactory;
import io.cloudx.sdk.internal.ads.AdLoader;
import io.cloudx.sdk.internal.ads.AdapterParams;
import io.cloudx.sdk.internal.ads.AuctionCoordinator;
import io.cloudx.sdk.internal.bid.BidApi;
import io.cloudx.sdk.internal.bid.BidRequestProvider;
import io.cloudx.sdk.internal.bid.BidResponseOverrideLoaderFactory;
import io.cloudx.sdk.internal.config.Config;
import io.cloudx.sdk.internal.initialization.AdapterFactories;
import io.cloudx.sdk.internal.renderer.CloudXRendererAdViewFactory;
import io.cloudx.sdk.internal.renderer.CreativeType;
import io.cloudx.sdk.internal.telemetry.EventTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.tracker.EventTracker;
import io.cloudx.sdk.internal.tracker.SessionMetricsTracker;
import io.cloudx.sdk.internal.tracker.TrackingFieldResolver;
import io.cloudx.sdk.internal.tracker.metrics.MetricsTracker;
import io.cloudx.sdk.internal.tracker.winloss.WinLossTracker;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BannerManagerFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0000\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019Ju\u0010+\u001a\u00020*2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020%2\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020%2\u0018\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010(0%¢\u0006\u0004\b+\u0010,J/\u00104\u001a\u0002032\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006K"}, d2 = {"Lio/cloudx/sdk/internal/ads/banner/BannerManagerFactory;", "", "", "appKey", "Lio/cloudx/sdk/internal/config/Config;", "config", "Lio/cloudx/sdk/internal/initialization/AdapterFactories;", "adapterFactories", "Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;", "sessionMetricsTracker", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "metricsTracker", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "eventTracker", "Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;", "winLossTracker", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "eventTelemetryTracker", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "metricsTelemetryTracker", "Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "trackingFieldResolver", "Lio/cloudx/sdk/internal/bid/BidRequestProvider;", "bidRequestProvider", "<init>", "(Ljava/lang/String;Lio/cloudx/sdk/internal/config/Config;Lio/cloudx/sdk/internal/initialization/AdapterFactories;Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;Lio/cloudx/sdk/internal/tracker/EventTracker;Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;Lio/cloudx/sdk/internal/bid/BidRequestProvider;)V", "Landroid/content/Context;", "context", "Lio/cloudx/sdk/internal/config/Config$AdUnit$Banner;", "adUnit", "Lio/cloudx/sdk/internal/AdType;", "adType", "Lio/cloudx/sdk/internal/ads/banner/CXAdViewContainer;", "adViewContainer", "Lkotlinx/coroutines/flow/StateFlow;", "", "bannerVisibility", "Lkotlin/Function0;", "placementProvider", "customDataProvider", "", "pubBidRequestExtrasProvider", "Lio/cloudx/sdk/internal/ads/banner/BannerManager;", "createBannerManager", "(Landroid/content/Context;Lio/cloudx/sdk/internal/config/Config$AdUnit$Banner;Lio/cloudx/sdk/internal/AdType;Lio/cloudx/sdk/internal/ads/banner/CXAdViewContainer;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lio/cloudx/sdk/internal/ads/banner/BannerManager;", "Lio/cloudx/sdk/internal/ads/AdapterParams;", "adapterParams", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "adViewSize", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "listener", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapter;", "a", "(Landroid/content/Context;Lio/cloudx/sdk/internal/ads/AdapterParams;Lio/cloudx/sdk/adapter/CloudXAdViewSize;Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;)Lio/cloudx/sdk/adapter/CloudXAdViewAdapter;", "Ljava/lang/String;", "b", "Lio/cloudx/sdk/internal/config/Config;", "c", "Lio/cloudx/sdk/internal/initialization/AdapterFactories;", "d", "Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;", "e", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "f", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "g", "Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;", "h", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "i", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "j", "Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "k", "Lio/cloudx/sdk/internal/bid/BidRequestProvider;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BannerManagerFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String appKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Config config;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AdapterFactories adapterFactories;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final SessionMetricsTracker sessionMetricsTracker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final MetricsTracker metricsTracker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final EventTracker eventTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final WinLossTracker winLossTracker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final EventTelemetryTracker eventTelemetryTracker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MetricsTelemetryTracker metricsTelemetryTracker;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final TrackingFieldResolver trackingFieldResolver;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final BidRequestProvider bidRequestProvider;

    public BannerManagerFactory(@NotNull String appKey, @NotNull Config config, @NotNull AdapterFactories adapterFactories, @NotNull SessionMetricsTracker sessionMetricsTracker, @NotNull MetricsTracker metricsTracker, @NotNull EventTracker eventTracker, @NotNull WinLossTracker winLossTracker, @NotNull EventTelemetryTracker eventTelemetryTracker, @NotNull MetricsTelemetryTracker metricsTelemetryTracker, @NotNull TrackingFieldResolver trackingFieldResolver, @NotNull BidRequestProvider bidRequestProvider) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(adapterFactories, "adapterFactories");
        Intrinsics.checkNotNullParameter(sessionMetricsTracker, "sessionMetricsTracker");
        Intrinsics.checkNotNullParameter(metricsTracker, "metricsTracker");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        Intrinsics.checkNotNullParameter(winLossTracker, "winLossTracker");
        Intrinsics.checkNotNullParameter(eventTelemetryTracker, "eventTelemetryTracker");
        Intrinsics.checkNotNullParameter(metricsTelemetryTracker, "metricsTelemetryTracker");
        Intrinsics.checkNotNullParameter(trackingFieldResolver, "trackingFieldResolver");
        Intrinsics.checkNotNullParameter(bidRequestProvider, "bidRequestProvider");
        this.appKey = appKey;
        this.config = config;
        this.adapterFactories = adapterFactories;
        this.sessionMetricsTracker = sessionMetricsTracker;
        this.metricsTracker = metricsTracker;
        this.eventTracker = eventTracker;
        this.winLossTracker = winLossTracker;
        this.eventTelemetryTracker = eventTelemetryTracker;
        this.metricsTelemetryTracker = metricsTelemetryTracker;
        this.trackingFieldResolver = trackingFieldResolver;
        this.bidRequestProvider = bidRequestProvider;
    }

    public final CloudXAdViewAdapter a(Context context, AdapterParams adapterParams, CloudXAdViewSize adViewSize, CloudXAdViewAdapterListener listener) {
        if (Intrinsics.areEqual(adapterParams.getBid().getAdNetwork(), AdNetwork.CloudX.INSTANCE)) {
            CloudXRendererAdViewFactory banner = this.adapterFactories.getRenderer().getBanner();
            String adm = adapterParams.getBid().getAdm();
            CreativeType creativeType = adapterParams.getBid().getCreativeType();
            if (creativeType != null) {
                return banner.create(context, adm, listener, creativeType);
            }
            throw new IllegalArgumentException("CloudX bid missing creativeType -- should be filtered in jsonToBidResponse");
        }
        AdapterParamsFactory adapterParamsFactory = AdapterParamsFactory.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        CloudXAdViewAdapterParams cloudXAdViewAdapterParamsCreateAdViewParams = adapterParamsFactory.createAdViewParams(applicationContext, adapterParams.getAdUnitId(), adapterParams.getBid().getAdm(), adapterParams.getBid().getAdapterExtras(), MapsKt.emptyMap(), adViewSize, listener, adapterParams.getBid().getAdNetwork() + "BannerAdapter");
        CloudXAdViewAdapterFactory cloudXAdViewAdapterFactory = this.adapterFactories.getBanners().get(adapterParams.getBid().getAdNetwork());
        Intrinsics.checkNotNull(cloudXAdViewAdapterFactory);
        return cloudXAdViewAdapterFactory.create(cloudXAdViewAdapterParamsCreateAdViewParams);
    }

    @NotNull
    public final BannerManager createBannerManager(@NotNull Context context, @NotNull Config.AdUnit.Banner adUnit, @NotNull AdType adType, @NotNull CXAdViewContainer adViewContainer, @NotNull StateFlow<Boolean> bannerVisibility, @NotNull Function0<String> placementProvider, @NotNull Function0<String> customDataProvider, @NotNull Function0<? extends Map<String, ? extends Object>> pubBidRequestExtrasProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(adViewContainer, "adViewContainer");
        Intrinsics.checkNotNullParameter(bannerVisibility, "bannerVisibility");
        Intrinsics.checkNotNullParameter(placementProvider, "placementProvider");
        Intrinsics.checkNotNullParameter(customDataProvider, "customDataProvider");
        Intrinsics.checkNotNullParameter(pubBidRequestExtrasProvider, "pubBidRequestExtrasProvider");
        int refreshRateMillis = adUnit.getRefreshRateMillis();
        return new BannerManager(adUnit.getId(), new AdLoader(adUnit.getId(), adUnit.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String(), new AuctionCoordinator(this.bidRequestProvider, new BidRequestProvider.Params(adUnit.getId(), adType, this.config.getAccountId(), this.appKey, this.config.getAppId(), Integer.valueOf(adUnit.getBidResponseTimeoutMillis()), pubBidRequestExtrasProvider), new BidApi(context, this.config.getAuctionEndpointUrl(), adUnit.getBidResponseTimeoutMillis(), adUnit.getBidRequestMaxRetries(), this.trackingFieldResolver, this.eventTracker, this.eventTelemetryTracker, BidResponseOverrideLoaderFactory.INSTANCE.create(context), null, 256, null), this.eventTracker, this.eventTelemetryTracker, this.metricsTelemetryTracker, this.trackingFieldResolver, adUnit.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String(), new BannerManagerFactory$createBannerManager$auctionCoordinator$1(placementProvider, customDataProvider, adType, this, adViewContainer, context, AdTypeKt.size(adType), null)), adUnit.getAdapterLoadTimeoutMillis(), this.winLossTracker, this.eventTracker, this.eventTelemetryTracker, this.metricsTracker, this.metricsTelemetryTracker, adType), bannerVisibility, refreshRateMillis / UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, this.metricsTracker, this.metricsTelemetryTracker);
    }
}
