package io.cloudx.sdk.internal.initialization;

import io.cloudx.sdk.adapter.CloudXAdViewAdapterFactory;
import io.cloudx.sdk.adapter.CloudXAdapterBidRequestExtrasProvider;
import io.cloudx.sdk.adapter.CloudXAdapterInitializer;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapterFactory;
import io.cloudx.sdk.adapter.CloudXNativeAdAdapterFactory;
import io.cloudx.sdk.adapter.CloudXRewardedAdapterFactory;
import io.cloudx.sdk.internal.AdNetwork;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdapterFactories.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0002\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\u0002\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u0002\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017R#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\u0017R#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u0017R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lio/cloudx/sdk/internal/initialization/AdapterFactories;", "", "", "Lio/cloudx/sdk/internal/AdNetwork;", "Lio/cloudx/sdk/adapter/CloudXAdapterInitializer;", "initializers", "Lio/cloudx/sdk/adapter/CloudXAdapterBidRequestExtrasProvider;", "adapterBidRequestExtrasProviders", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterFactory;", "banners", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterFactory;", "interstitials", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterFactory;", "rewardedAds", "Lio/cloudx/sdk/adapter/CloudXNativeAdAdapterFactory;", "nativeAds", "Lio/cloudx/sdk/internal/initialization/CloudXRendererFactorySet;", "renderer", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Lio/cloudx/sdk/internal/initialization/CloudXRendererFactorySet;)V", "a", "Ljava/util/Map;", "getInitializers", "()Ljava/util/Map;", "b", "getAdapterBidRequestExtrasProviders", "c", "getBanners", "d", "getInterstitials", "e", "getRewardedAds", "f", "getNativeAds", "g", "Lio/cloudx/sdk/internal/initialization/CloudXRendererFactorySet;", "getRenderer", "()Lio/cloudx/sdk/internal/initialization/CloudXRendererFactorySet;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdapterFactories {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<AdNetwork, CloudXAdapterInitializer> initializers;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<AdNetwork, CloudXAdapterBidRequestExtrasProvider> adapterBidRequestExtrasProviders;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<AdNetwork, CloudXAdViewAdapterFactory> banners;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<AdNetwork, CloudXInterstitialAdapterFactory> interstitials;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<AdNetwork, CloudXRewardedAdapterFactory> rewardedAds;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<AdNetwork, CloudXNativeAdAdapterFactory> nativeAds;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final CloudXRendererFactorySet renderer;

    /* JADX WARN: Multi-variable type inference failed */
    public AdapterFactories(@NotNull Map<AdNetwork, ? extends CloudXAdapterInitializer> initializers, @NotNull Map<AdNetwork, ? extends CloudXAdapterBidRequestExtrasProvider> adapterBidRequestExtrasProviders, @NotNull Map<AdNetwork, ? extends CloudXAdViewAdapterFactory> banners, @NotNull Map<AdNetwork, ? extends CloudXInterstitialAdapterFactory> interstitials, @NotNull Map<AdNetwork, ? extends CloudXRewardedAdapterFactory> rewardedAds, @NotNull Map<AdNetwork, ? extends CloudXNativeAdAdapterFactory> nativeAds, @NotNull CloudXRendererFactorySet renderer) {
        Intrinsics.checkNotNullParameter(initializers, "initializers");
        Intrinsics.checkNotNullParameter(adapterBidRequestExtrasProviders, "adapterBidRequestExtrasProviders");
        Intrinsics.checkNotNullParameter(banners, "banners");
        Intrinsics.checkNotNullParameter(interstitials, "interstitials");
        Intrinsics.checkNotNullParameter(rewardedAds, "rewardedAds");
        Intrinsics.checkNotNullParameter(nativeAds, "nativeAds");
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        this.initializers = initializers;
        this.adapterBidRequestExtrasProviders = adapterBidRequestExtrasProviders;
        this.banners = banners;
        this.interstitials = interstitials;
        this.rewardedAds = rewardedAds;
        this.nativeAds = nativeAds;
        this.renderer = renderer;
    }

    @NotNull
    public final Map<AdNetwork, CloudXAdapterBidRequestExtrasProvider> getAdapterBidRequestExtrasProviders() {
        return this.adapterBidRequestExtrasProviders;
    }

    @NotNull
    public final Map<AdNetwork, CloudXAdViewAdapterFactory> getBanners() {
        return this.banners;
    }

    @NotNull
    public final Map<AdNetwork, CloudXAdapterInitializer> getInitializers() {
        return this.initializers;
    }

    @NotNull
    public final Map<AdNetwork, CloudXInterstitialAdapterFactory> getInterstitials() {
        return this.interstitials;
    }

    @NotNull
    public final Map<AdNetwork, CloudXNativeAdAdapterFactory> getNativeAds() {
        return this.nativeAds;
    }

    @NotNull
    public final CloudXRendererFactorySet getRenderer() {
        return this.renderer;
    }

    @NotNull
    public final Map<AdNetwork, CloudXRewardedAdapterFactory> getRewardedAds() {
        return this.rewardedAds;
    }
}
