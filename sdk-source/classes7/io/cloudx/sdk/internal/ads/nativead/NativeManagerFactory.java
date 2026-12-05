package io.cloudx.sdk.internal.ads.nativead;

import android.content.Context;
import io.cloudx.sdk.adapter.CloudXNativeAdAdapter;
import io.cloudx.sdk.adapter.CloudXNativeAdAdapterFactory;
import io.cloudx.sdk.adapter.CloudXNativeAdAdapterListener;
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
import io.cloudx.sdk.internal.telemetry.EventTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.tracker.EventTracker;
import io.cloudx.sdk.internal.tracker.SessionMetricsTracker;
import io.cloudx.sdk.internal.tracker.TrackingFieldResolver;
import io.cloudx.sdk.internal.tracker.metrics.MetricsTracker;
import io.cloudx.sdk.internal.tracker.winloss.WinLossTracker;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NativeManagerFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0000\u0018\u0000 H2\u00020\u0001:\u0001HBg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJi\u0010%\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001e2\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001e2\u0018\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010!0\u001e2\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010!0\u001e¢\u0006\u0004\b%\u0010&J3\u0010-\u001a\u00020,2\u0006\u0010(\u001a\u00020'2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010!2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010/R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001c\u0010G\u001a\n D*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006I"}, d2 = {"Lio/cloudx/sdk/internal/ads/nativead/NativeManagerFactory;", "", "Landroid/content/Context;", "context", "", "appKey", "Lio/cloudx/sdk/internal/config/Config;", "config", "Lio/cloudx/sdk/internal/initialization/AdapterFactories;", "adapterFactories", "Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;", "sessionMetricsTracker", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "metricsTracker", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "eventTracker", "Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;", "winLossTracker", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "eventTelemetryTracker", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "metricsTelemetryTracker", "Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "trackingFieldResolver", "Lio/cloudx/sdk/internal/bid/BidRequestProvider;", "bidRequestProvider", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lio/cloudx/sdk/internal/config/Config;Lio/cloudx/sdk/internal/initialization/AdapterFactories;Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;Lio/cloudx/sdk/internal/tracker/EventTracker;Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;Lio/cloudx/sdk/internal/bid/BidRequestProvider;)V", "Lio/cloudx/sdk/internal/config/Config$AdUnit$Native;", "adUnit", "Lkotlin/Function0;", "placementProvider", "customDataProvider", "", "pubBidRequestExtrasProvider", "adapterLocalExtrasProvider", "Lio/cloudx/sdk/internal/ads/nativead/NativeManager;", "createNativeManager", "(Lio/cloudx/sdk/internal/config/Config$AdUnit$Native;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lio/cloudx/sdk/internal/ads/nativead/NativeManager;", "Lio/cloudx/sdk/internal/ads/AdapterParams;", "adapterParams", "localExtras", "Lio/cloudx/sdk/adapter/CloudXNativeAdAdapterListener;", "listener", "Lio/cloudx/sdk/adapter/CloudXNativeAdAdapter;", "a", "(Lio/cloudx/sdk/internal/ads/AdapterParams;Ljava/util/Map;Lio/cloudx/sdk/adapter/CloudXNativeAdAdapterListener;)Lio/cloudx/sdk/adapter/CloudXNativeAdAdapter;", "Ljava/lang/String;", "b", "Lio/cloudx/sdk/internal/config/Config;", "c", "Lio/cloudx/sdk/internal/initialization/AdapterFactories;", "d", "Lio/cloudx/sdk/internal/tracker/SessionMetricsTracker;", "e", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "f", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "g", "Lio/cloudx/sdk/internal/tracker/winloss/WinLossTracker;", "h", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "i", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "j", "Lio/cloudx/sdk/internal/tracker/TrackingFieldResolver;", "k", "Lio/cloudx/sdk/internal/bid/BidRequestProvider;", "kotlin.jvm.PlatformType", "l", "Landroid/content/Context;", "appContext", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeManagerFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Set<AdNetwork> m = SetsKt.setOf(AdNetwork.Meta.INSTANCE);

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

    /* JADX INFO: compiled from: NativeManagerFactory.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lio/cloudx/sdk/internal/ads/nativead/NativeManagerFactory$Companion;", "", "<init>", "()V", "NATIVE_ENABLED_NETWORKS", "", "Lio/cloudx/sdk/internal/AdNetwork;", "getNATIVE_ENABLED_NETWORKS$sdk_release", "()Ljava/util/Set;", "requireNativeSupport", "", "network", "requireNativeSupport$sdk_release", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final CharSequence b(AdNetwork it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getNetworkName();
        }

        @NotNull
        public final Set<AdNetwork> getNATIVE_ENABLED_NETWORKS$sdk_release() {
            return NativeManagerFactory.m;
        }

        public final void requireNativeSupport$sdk_release(@NotNull AdNetwork network) {
            Intrinsics.checkNotNullParameter(network, "network");
            if (getNATIVE_ENABLED_NETWORKS$sdk_release().contains(network)) {
                return;
            }
            throw new IllegalStateException("Native ads are currently only supported for " + CollectionsKt.joinToString$default(getNATIVE_ENABLED_NETWORKS$sdk_release(), null, null, null, 0, null, new Function1() { // from class: io.cloudx.sdk.internal.ads.nativead.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NativeManagerFactory.Companion.b((AdNetwork) obj);
                }
            }, 31, null) + ". Received bid from '" + network.getNetworkName() + "' which does not yet have native ad support.");
        }

        public Companion() {
        }
    }

    public NativeManagerFactory(@NotNull Context context, @NotNull String appKey, @NotNull Config config, @NotNull AdapterFactories adapterFactories, @NotNull SessionMetricsTracker sessionMetricsTracker, @NotNull MetricsTracker metricsTracker, @NotNull EventTracker eventTracker, @NotNull WinLossTracker winLossTracker, @NotNull EventTelemetryTracker eventTelemetryTracker, @NotNull MetricsTelemetryTracker metricsTelemetryTracker, @NotNull TrackingFieldResolver trackingFieldResolver, @NotNull BidRequestProvider bidRequestProvider) {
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

    public final CloudXNativeAdAdapter a(AdapterParams adapterParams, Map<String, ? extends Object> localExtras, CloudXNativeAdAdapterListener listener) {
        AdNetwork adNetwork = adapterParams.getBid().getAdNetwork();
        INSTANCE.requireNativeSupport$sdk_release(adNetwork);
        CloudXNativeAdAdapterFactory cloudXNativeAdAdapterFactory = this.adapterFactories.getNativeAds().get(adNetwork);
        if (cloudXNativeAdAdapterFactory == null) {
            throw new IllegalStateException("No native ad adapter factory registered for '" + adNetwork.getNetworkName() + "'. Ensure the " + adNetwork.getNetworkName() + " adapter module is included as a dependency.");
        }
        AdapterParamsFactory adapterParamsFactory = AdapterParamsFactory.INSTANCE;
        Context appContext = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        return cloudXNativeAdAdapterFactory.create(adapterParamsFactory.createNativeParams(appContext, adapterParams.getAdUnitId(), adapterParams.getBid().getAdm(), adapterParams.getBid().getAdapterExtras(), localExtras, listener, adapterParams.getBid().getAdNetwork() + "NativeAdapter"));
    }

    @NotNull
    public final NativeManager createNativeManager(@NotNull Config.AdUnit.Native adUnit, @NotNull Function0<String> placementProvider, @NotNull Function0<String> customDataProvider, @NotNull Function0<? extends Map<String, ? extends Object>> pubBidRequestExtrasProvider, @NotNull Function0<? extends Map<String, ? extends Object>> adapterLocalExtrasProvider) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        Intrinsics.checkNotNullParameter(placementProvider, "placementProvider");
        Intrinsics.checkNotNullParameter(customDataProvider, "customDataProvider");
        Intrinsics.checkNotNullParameter(pubBidRequestExtrasProvider, "pubBidRequestExtrasProvider");
        Intrinsics.checkNotNullParameter(adapterLocalExtrasProvider, "adapterLocalExtrasProvider");
        AdType.Native r20 = AdType.Native.INSTANCE;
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
        return new NativeManager(adUnit.getId(), new AdLoader(adUnit.getId(), adUnit.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String(), new AuctionCoordinator(this.bidRequestProvider, new BidRequestProvider.Params(adUnit.getId(), r20, this.config.getAccountId(), this.appKey, this.config.getAppId(), Integer.valueOf(adUnit.getBidResponseTimeoutMillis()), pubBidRequestExtrasProvider), new BidApi(appContext, auctionEndpointUrl, bidResponseTimeoutMillis, bidRequestMaxRetries, trackingFieldResolver, eventTracker, eventTelemetryTracker, bidResponseOverrideLoaderFactory.create(appContext2), null, 256, null), this.eventTracker, this.eventTelemetryTracker, this.metricsTelemetryTracker, this.trackingFieldResolver, adUnit.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String(), new NativeManagerFactory$createNativeManager$auctionCoordinator$1(placementProvider, customDataProvider, r20, this, adapterLocalExtrasProvider, null)), adUnit.getAdapterLoadTimeoutMillis(), this.winLossTracker, this.eventTracker, this.eventTelemetryTracker, this.metricsTracker, this.metricsTelemetryTracker, r20), null, null, 12, null);
    }
}
