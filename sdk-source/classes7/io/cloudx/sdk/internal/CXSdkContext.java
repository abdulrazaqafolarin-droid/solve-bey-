package io.cloudx.sdk.internal;

import io.cloudx.sdk.internal.ads.banner.BannerManagerFactory;
import io.cloudx.sdk.internal.ads.fullscreen.interstitial.InterstitialManagerFactory;
import io.cloudx.sdk.internal.ads.fullscreen.rewarded.RewardedManagerFactory;
import io.cloudx.sdk.internal.ads.nativead.NativeManagerFactory;
import io.cloudx.sdk.internal.config.Config;
import io.cloudx.sdk.internal.ilrd.IlrdTracker;
import io.cloudx.sdk.internal.privacy.AdapterPrivacyForwarder;
import io.cloudx.sdk.internal.telemetry.EventTelemetryTracker;
import io.cloudx.sdk.internal.telemetry.MetricsTelemetryTracker;
import io.cloudx.sdk.internal.tracker.EventTracker;
import io.cloudx.sdk.internal.tracker.metrics.MetricsTracker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CXSdkContext.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b$\b\u0080\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\bHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0080\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u000202HÖ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00106\u001a\u000205HÖ\u0001¢\u0006\u0004\b6\u00107J\u001a\u0010:\u001a\u0002092\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b:\u0010;R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010#R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010%R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010'R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010)R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010+R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010-R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010/¨\u0006]"}, d2 = {"Lio/cloudx/sdk/internal/CXSdkContext;", "", "Lio/cloudx/sdk/internal/config/Config;", "config", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "metricsTracker", "Lio/cloudx/sdk/internal/ads/banner/BannerManagerFactory;", "bannerManagerFactory", "Lio/cloudx/sdk/internal/ads/fullscreen/interstitial/InterstitialManagerFactory;", "interstitialManagerFactory", "Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedManagerFactory;", "rewardedManagerFactory", "Lio/cloudx/sdk/internal/ads/nativead/NativeManagerFactory;", "nativeManagerFactory", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "eventTracker", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "eventTelemetryTracker", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "metricsTelemetryTracker", "Lio/cloudx/sdk/internal/privacy/AdapterPrivacyForwarder;", "adapterPrivacyForwarder", "Lio/cloudx/sdk/internal/ilrd/IlrdTracker;", "ilrdTracker", "<init>", "(Lio/cloudx/sdk/internal/config/Config;Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;Lio/cloudx/sdk/internal/ads/banner/BannerManagerFactory;Lio/cloudx/sdk/internal/ads/fullscreen/interstitial/InterstitialManagerFactory;Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedManagerFactory;Lio/cloudx/sdk/internal/ads/nativead/NativeManagerFactory;Lio/cloudx/sdk/internal/tracker/EventTracker;Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;Lio/cloudx/sdk/internal/privacy/AdapterPrivacyForwarder;Lio/cloudx/sdk/internal/ilrd/IlrdTracker;)V", "component1", "()Lio/cloudx/sdk/internal/config/Config;", "component2", "()Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "component3", "()Lio/cloudx/sdk/internal/ads/banner/BannerManagerFactory;", "component4", "()Lio/cloudx/sdk/internal/ads/fullscreen/interstitial/InterstitialManagerFactory;", "component5", "()Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedManagerFactory;", "component6", "()Lio/cloudx/sdk/internal/ads/nativead/NativeManagerFactory;", "component7", "()Lio/cloudx/sdk/internal/tracker/EventTracker;", "component8", "()Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "component9", "()Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "component10", "()Lio/cloudx/sdk/internal/privacy/AdapterPrivacyForwarder;", "component11", "()Lio/cloudx/sdk/internal/ilrd/IlrdTracker;", "copy", "(Lio/cloudx/sdk/internal/config/Config;Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;Lio/cloudx/sdk/internal/ads/banner/BannerManagerFactory;Lio/cloudx/sdk/internal/ads/fullscreen/interstitial/InterstitialManagerFactory;Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedManagerFactory;Lio/cloudx/sdk/internal/ads/nativead/NativeManagerFactory;Lio/cloudx/sdk/internal/tracker/EventTracker;Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;Lio/cloudx/sdk/internal/privacy/AdapterPrivacyForwarder;Lio/cloudx/sdk/internal/ilrd/IlrdTracker;)Lio/cloudx/sdk/internal/CXSdkContext;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/internal/config/Config;", "getConfig", "b", "Lio/cloudx/sdk/internal/tracker/metrics/MetricsTracker;", "getMetricsTracker", "c", "Lio/cloudx/sdk/internal/ads/banner/BannerManagerFactory;", "getBannerManagerFactory", "d", "Lio/cloudx/sdk/internal/ads/fullscreen/interstitial/InterstitialManagerFactory;", "getInterstitialManagerFactory", "e", "Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedManagerFactory;", "getRewardedManagerFactory", "f", "Lio/cloudx/sdk/internal/ads/nativead/NativeManagerFactory;", "getNativeManagerFactory", "g", "Lio/cloudx/sdk/internal/tracker/EventTracker;", "getEventTracker", "h", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryTracker;", "getEventTelemetryTracker", "i", "Lio/cloudx/sdk/internal/telemetry/MetricsTelemetryTracker;", "getMetricsTelemetryTracker", "j", "Lio/cloudx/sdk/internal/privacy/AdapterPrivacyForwarder;", "getAdapterPrivacyForwarder", "k", "Lio/cloudx/sdk/internal/ilrd/IlrdTracker;", "getIlrdTracker", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CXSdkContext {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Config config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final MetricsTracker metricsTracker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final BannerManagerFactory bannerManagerFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterstitialManagerFactory interstitialManagerFactory;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final RewardedManagerFactory rewardedManagerFactory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final NativeManagerFactory nativeManagerFactory;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final EventTracker eventTracker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final EventTelemetryTracker eventTelemetryTracker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final MetricsTelemetryTracker metricsTelemetryTracker;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AdapterPrivacyForwarder adapterPrivacyForwarder;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final IlrdTracker ilrdTracker;

    public CXSdkContext(@NotNull Config config, @NotNull MetricsTracker metricsTracker, @NotNull BannerManagerFactory bannerManagerFactory, @NotNull InterstitialManagerFactory interstitialManagerFactory, @NotNull RewardedManagerFactory rewardedManagerFactory, @NotNull NativeManagerFactory nativeManagerFactory, @NotNull EventTracker eventTracker, @NotNull EventTelemetryTracker eventTelemetryTracker, @NotNull MetricsTelemetryTracker metricsTelemetryTracker, @NotNull AdapterPrivacyForwarder adapterPrivacyForwarder, @Nullable IlrdTracker ilrdTracker) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(metricsTracker, "metricsTracker");
        Intrinsics.checkNotNullParameter(bannerManagerFactory, "bannerManagerFactory");
        Intrinsics.checkNotNullParameter(interstitialManagerFactory, "interstitialManagerFactory");
        Intrinsics.checkNotNullParameter(rewardedManagerFactory, "rewardedManagerFactory");
        Intrinsics.checkNotNullParameter(nativeManagerFactory, "nativeManagerFactory");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        Intrinsics.checkNotNullParameter(eventTelemetryTracker, "eventTelemetryTracker");
        Intrinsics.checkNotNullParameter(metricsTelemetryTracker, "metricsTelemetryTracker");
        Intrinsics.checkNotNullParameter(adapterPrivacyForwarder, "adapterPrivacyForwarder");
        this.config = config;
        this.metricsTracker = metricsTracker;
        this.bannerManagerFactory = bannerManagerFactory;
        this.interstitialManagerFactory = interstitialManagerFactory;
        this.rewardedManagerFactory = rewardedManagerFactory;
        this.nativeManagerFactory = nativeManagerFactory;
        this.eventTracker = eventTracker;
        this.eventTelemetryTracker = eventTelemetryTracker;
        this.metricsTelemetryTracker = metricsTelemetryTracker;
        this.adapterPrivacyForwarder = adapterPrivacyForwarder;
        this.ilrdTracker = ilrdTracker;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Config getConfig() {
        return this.config;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AdapterPrivacyForwarder getAdapterPrivacyForwarder() {
        return this.adapterPrivacyForwarder;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final IlrdTracker getIlrdTracker() {
        return this.ilrdTracker;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MetricsTracker getMetricsTracker() {
        return this.metricsTracker;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BannerManagerFactory getBannerManagerFactory() {
        return this.bannerManagerFactory;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final InterstitialManagerFactory getInterstitialManagerFactory() {
        return this.interstitialManagerFactory;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final RewardedManagerFactory getRewardedManagerFactory() {
        return this.rewardedManagerFactory;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final NativeManagerFactory getNativeManagerFactory() {
        return this.nativeManagerFactory;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final EventTracker getEventTracker() {
        return this.eventTracker;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final EventTelemetryTracker getEventTelemetryTracker() {
        return this.eventTelemetryTracker;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MetricsTelemetryTracker getMetricsTelemetryTracker() {
        return this.metricsTelemetryTracker;
    }

    @NotNull
    public final CXSdkContext copy(@NotNull Config config, @NotNull MetricsTracker metricsTracker, @NotNull BannerManagerFactory bannerManagerFactory, @NotNull InterstitialManagerFactory interstitialManagerFactory, @NotNull RewardedManagerFactory rewardedManagerFactory, @NotNull NativeManagerFactory nativeManagerFactory, @NotNull EventTracker eventTracker, @NotNull EventTelemetryTracker eventTelemetryTracker, @NotNull MetricsTelemetryTracker metricsTelemetryTracker, @NotNull AdapterPrivacyForwarder adapterPrivacyForwarder, @Nullable IlrdTracker ilrdTracker) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(metricsTracker, "metricsTracker");
        Intrinsics.checkNotNullParameter(bannerManagerFactory, "bannerManagerFactory");
        Intrinsics.checkNotNullParameter(interstitialManagerFactory, "interstitialManagerFactory");
        Intrinsics.checkNotNullParameter(rewardedManagerFactory, "rewardedManagerFactory");
        Intrinsics.checkNotNullParameter(nativeManagerFactory, "nativeManagerFactory");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        Intrinsics.checkNotNullParameter(eventTelemetryTracker, "eventTelemetryTracker");
        Intrinsics.checkNotNullParameter(metricsTelemetryTracker, "metricsTelemetryTracker");
        Intrinsics.checkNotNullParameter(adapterPrivacyForwarder, "adapterPrivacyForwarder");
        return new CXSdkContext(config, metricsTracker, bannerManagerFactory, interstitialManagerFactory, rewardedManagerFactory, nativeManagerFactory, eventTracker, eventTelemetryTracker, metricsTelemetryTracker, adapterPrivacyForwarder, ilrdTracker);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CXSdkContext)) {
            return false;
        }
        CXSdkContext cXSdkContext = (CXSdkContext) other;
        return Intrinsics.areEqual(this.config, cXSdkContext.config) && Intrinsics.areEqual(this.metricsTracker, cXSdkContext.metricsTracker) && Intrinsics.areEqual(this.bannerManagerFactory, cXSdkContext.bannerManagerFactory) && Intrinsics.areEqual(this.interstitialManagerFactory, cXSdkContext.interstitialManagerFactory) && Intrinsics.areEqual(this.rewardedManagerFactory, cXSdkContext.rewardedManagerFactory) && Intrinsics.areEqual(this.nativeManagerFactory, cXSdkContext.nativeManagerFactory) && Intrinsics.areEqual(this.eventTracker, cXSdkContext.eventTracker) && Intrinsics.areEqual(this.eventTelemetryTracker, cXSdkContext.eventTelemetryTracker) && Intrinsics.areEqual(this.metricsTelemetryTracker, cXSdkContext.metricsTelemetryTracker) && Intrinsics.areEqual(this.adapterPrivacyForwarder, cXSdkContext.adapterPrivacyForwarder) && Intrinsics.areEqual(this.ilrdTracker, cXSdkContext.ilrdTracker);
    }

    @NotNull
    public final AdapterPrivacyForwarder getAdapterPrivacyForwarder() {
        return this.adapterPrivacyForwarder;
    }

    @NotNull
    public final BannerManagerFactory getBannerManagerFactory() {
        return this.bannerManagerFactory;
    }

    @NotNull
    public final Config getConfig() {
        return this.config;
    }

    @NotNull
    public final EventTelemetryTracker getEventTelemetryTracker() {
        return this.eventTelemetryTracker;
    }

    @NotNull
    public final EventTracker getEventTracker() {
        return this.eventTracker;
    }

    @Nullable
    public final IlrdTracker getIlrdTracker() {
        return this.ilrdTracker;
    }

    @NotNull
    public final InterstitialManagerFactory getInterstitialManagerFactory() {
        return this.interstitialManagerFactory;
    }

    @NotNull
    public final MetricsTelemetryTracker getMetricsTelemetryTracker() {
        return this.metricsTelemetryTracker;
    }

    @NotNull
    public final MetricsTracker getMetricsTracker() {
        return this.metricsTracker;
    }

    @NotNull
    public final NativeManagerFactory getNativeManagerFactory() {
        return this.nativeManagerFactory;
    }

    @NotNull
    public final RewardedManagerFactory getRewardedManagerFactory() {
        return this.rewardedManagerFactory;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.config.hashCode() * 31) + this.metricsTracker.hashCode()) * 31) + this.bannerManagerFactory.hashCode()) * 31) + this.interstitialManagerFactory.hashCode()) * 31) + this.rewardedManagerFactory.hashCode()) * 31) + this.nativeManagerFactory.hashCode()) * 31) + this.eventTracker.hashCode()) * 31) + this.eventTelemetryTracker.hashCode()) * 31) + this.metricsTelemetryTracker.hashCode()) * 31) + this.adapterPrivacyForwarder.hashCode()) * 31;
        IlrdTracker ilrdTracker = this.ilrdTracker;
        return iHashCode + (ilrdTracker == null ? 0 : ilrdTracker.hashCode());
    }

    @NotNull
    public String toString() {
        return "CXSdkContext(config=" + this.config + ", metricsTracker=" + this.metricsTracker + ", bannerManagerFactory=" + this.bannerManagerFactory + ", interstitialManagerFactory=" + this.interstitialManagerFactory + ", rewardedManagerFactory=" + this.rewardedManagerFactory + ", nativeManagerFactory=" + this.nativeManagerFactory + ", eventTracker=" + this.eventTracker + ", eventTelemetryTracker=" + this.eventTelemetryTracker + ", metricsTelemetryTracker=" + this.metricsTelemetryTracker + ", adapterPrivacyForwarder=" + this.adapterPrivacyForwarder + ", ilrdTracker=" + this.ilrdTracker + ')';
    }
}
