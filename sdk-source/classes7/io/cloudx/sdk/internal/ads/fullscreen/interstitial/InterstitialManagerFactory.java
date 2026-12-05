package io.cloudx.sdk.internal.ads.fullscreen.interstitial;

import android.content.Context;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapter;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapterFactory;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapterListener;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapterParams;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.AdType;
import io.cloudx.sdk.internal.adapter.AdapterParamsFactory;
import io.cloudx.sdk.internal.ads.AdLoader;
import io.cloudx.sdk.internal.ads.AdapterParams;
import io.cloudx.sdk.internal.ads.AuctionCoordinator;
import io.cloudx.sdk.internal.bid.BidApi;
import io.cloudx.sdk.internal.bid.BidRequestProvider;
import io.cloudx.sdk.internal.bid.BidResponseOverrideLoaderFactory;
import io.cloudx.sdk.internal.config.Config;
import io.cloudx.sdk.internal.initialization.AdapterFactories;
import io.cloudx.sdk.internal.renderer.CloudXRendererInterstitialFactory;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: InterstitialManagerFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0000\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001c2\u0018\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u001f0\u001e¢\u0006\u0004\b\"\u0010#J\u001f\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001c\u0010C\u001a\n @*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lio/cloudx/sdk/internal/ads/fullscreen/interstitial/InterstitialManagerFactory;", "", "Landroid/content/Context;", "context", "", "appKey", "Lio/cloudx/sdk/internal/config/Config;", "config", "Lio/cloudx/sdk/internal/initialization/AdapterFactories;", "adapterFactories", "Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;", "sessionMetricsTracker", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "metricsTracker", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "eventTracker", "Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;", "winLossTracker", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "eventTelemetryTracker", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "metricsTelemetryTracker", "Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "trackingFieldResolver", "Lio/cloudx/sdk/internal/bid/BidRequestProvider;", "bidRequestProvider", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lio/cloudx/sdk/internal/config/Config;Lio/cloudx/sdk/internal/initialization/AdapterFactories;Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;Lio/cloudx/sdk/internal/tracker/EventTracker;Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;Lio/cloudx/sdk/internal/bid/BidRequestProvider;)V", "Lio/cloudx/sdk/internal/config/Config$AdUnit$Interstitial;", "adUnit", "Lkotlin/Function0;", "", "pubBidRequestExtrasProvider", "Lio/cloudx/sdk/internal/ads/fullscreen/interstitial/InterstitialManager;", "createInterstitialManager", "(Lio/cloudx/sdk/internal/config/Config$AdUnit$Interstitial;Lkotlin/jvm/functions/Function0;)Lio/cloudx/sdk/internal/ads/fullscreen/interstitial/InterstitialManager;", "Lio/cloudx/sdk/internal/ads/AdapterParams;", "adapterParams", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "listener", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapter;", "a", "(Lio/cloudx/sdk/internal/ads/AdapterParams;Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;)Lio/cloudx/sdk/adapter/CloudXInterstitialAdapter;", "Ljava/lang/String;", "b", "Lio/cloudx/sdk/internal/config/Config;", "c", "Lio/cloudx/sdk/internal/initialization/AdapterFactories;", "d", "Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;", "e", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "f", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "g", "Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;", "h", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "i", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "j", "Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "k", "Lio/cloudx/sdk/internal/bid/BidRequestProvider;", "kotlin.jvm.PlatformType", "l", "Landroid/content/Context;", "appContext", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InterstitialManagerFactory {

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

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Context appContext;

    public InterstitialManagerFactory(@NotNull Context context, @NotNull String appKey, @NotNull Config config, @NotNull AdapterFactories adapterFactories, @NotNull SessionMetricsTracker sessionMetricsTracker, @NotNull MetricsTracker metricsTracker, @NotNull EventTracker eventTracker, @NotNull WinLossTracker winLossTracker, @NotNull EventTelemetryTracker eventTelemetryTracker, @NotNull MetricsTelemetryTracker metricsTelemetryTracker, @NotNull TrackingFieldResolver trackingFieldResolver, @NotNull BidRequestProvider bidRequestProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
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
        this.appContext = context.getApplicationContext();
    }

    public final CloudXInterstitialAdapter a(AdapterParams adapterParams, CloudXInterstitialAdapterListener listener) {
        if (Intrinsics.areEqual(adapterParams.getBid().getAdNetwork(), AdNetwork.CloudX.INSTANCE)) {
            CloudXRendererInterstitialFactory interstitial = this.adapterFactories.getRenderer().getCom.vungle.ads.internal.Constants.PLACEMENT_TYPE_INTERSTITIAL java.lang.String();
            Context appContext = this.appContext;
            Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
            String adm = adapterParams.getBid().getAdm();
            CreativeType creativeType = adapterParams.getBid().getCreativeType();
            if (creativeType != null) {
                return interstitial.create(appContext, adm, listener, creativeType);
            }
            throw new IllegalArgumentException("CloudX bid missing creativeType -- should be filtered in jsonToBidResponse");
        }
        AdapterParamsFactory adapterParamsFactory = AdapterParamsFactory.INSTANCE;
        Context appContext2 = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext2, "appContext");
        CloudXInterstitialAdapterParams cloudXInterstitialAdapterParamsCreateInterstitialParams = adapterParamsFactory.createInterstitialParams(appContext2, adapterParams.getAdUnitId(), adapterParams.getBid().getAdm(), adapterParams.getBid().getAdapterExtras(), MapsKt.emptyMap(), listener, adapterParams.getBid().getAdNetwork() + "InterstitialAdapter");
        CloudXInterstitialAdapterFactory cloudXInterstitialAdapterFactory = this.adapterFactories.getInterstitials().get(adapterParams.getBid().getAdNetwork());
        Intrinsics.checkNotNull(cloudXInterstitialAdapterFactory);
        return cloudXInterstitialAdapterFactory.create(cloudXInterstitialAdapterParamsCreateInterstitialParams);
    }

    @NotNull
    public final InterstitialManager createInterstitialManager(@NotNull Config.AdUnit.Interstitial adUnit, @NotNull Function0<? extends Map<String, ? extends Object>> pubBidRequestExtrasProvider) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(pubBidRequestExtrasProvider, "pubBidRequestExtrasProvider");
        AdType.Interstitial interstitial = AdType.Interstitial.INSTANCE;
        Context appContext = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        String auctionEndpointUrl = this.config.getAuctionEndpointUrl();
        long bidResponseTimeoutMillis = adUnit.getBidResponseTimeoutMillis();
        int bidRequestMaxRetries = adUnit.getBidRequestMaxRetries();
        TrackingFieldResolver trackingFieldResolver = this.trackingFieldResolver;
        EventTracker eventTracker = this.eventTracker;
        EventTelemetryTracker eventTelemetryTracker = this.eventTelemetryTracker;
        BidResponseOverrideLoaderFactory bidResponseOverrideLoaderFactory = BidResponseOverrideLoaderFactory.INSTANCE;
        Context appContext2 = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext2, "appContext");
        return new InterstitialManager(adUnit.getId(), new AdLoader(adUnit.getId(), adUnit.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String(), new AuctionCoordinator(this.bidRequestProvider, new BidRequestProvider.Params(adUnit.getId(), interstitial, this.config.getAccountId(), this.appKey, this.config.getAppId(), Integer.valueOf(adUnit.getBidResponseTimeoutMillis()), pubBidRequestExtrasProvider), new BidApi(appContext, auctionEndpointUrl, bidResponseTimeoutMillis, bidRequestMaxRetries, trackingFieldResolver, eventTracker, eventTelemetryTracker, bidResponseOverrideLoaderFactory.create(appContext2), null, 256, null), this.eventTracker, this.eventTelemetryTracker, this.metricsTelemetryTracker, this.trackingFieldResolver, adUnit.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String(), new InterstitialManagerFactory$createInterstitialManager$auctionCoordinator$1(this, interstitial, null)), adUnit.getAdapterLoadTimeoutMillis(), this.winLossTracker, this.eventTracker, this.eventTelemetryTracker, this.metricsTracker, this.metricsTelemetryTracker, interstitial));
    }
}
