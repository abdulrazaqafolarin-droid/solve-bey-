package io.cloudx.sdk.internal.initialization;

import com.vungle.ads.internal.Constants;
import io.cloudx.sdk.internal.renderer.CloudXRendererAdViewFactory;
import io.cloudx.sdk.internal.renderer.CloudXRendererInterstitialFactory;
import io.cloudx.sdk.internal.renderer.CloudXRendererRewardedFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdapterFactories.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lio/cloudx/sdk/internal/initialization/CloudXRendererFactorySet;", "", "Lio/cloudx/sdk/internal/renderer/CloudXRendererAdViewFactory;", "banner", "Lio/cloudx/sdk/internal/renderer/CloudXRendererInterstitialFactory;", Constants.PLACEMENT_TYPE_INTERSTITIAL, "Lio/cloudx/sdk/internal/renderer/CloudXRendererRewardedFactory;", Constants.PLACEMENT_TYPE_REWARDED, "<init>", "(Lio/cloudx/sdk/internal/renderer/CloudXRendererAdViewFactory;Lio/cloudx/sdk/internal/renderer/CloudXRendererInterstitialFactory;Lio/cloudx/sdk/internal/renderer/CloudXRendererRewardedFactory;)V", "a", "Lio/cloudx/sdk/internal/renderer/CloudXRendererAdViewFactory;", "getBanner", "()Lio/cloudx/sdk/internal/renderer/CloudXRendererAdViewFactory;", "b", "Lio/cloudx/sdk/internal/renderer/CloudXRendererInterstitialFactory;", "getInterstitial", "()Lio/cloudx/sdk/internal/renderer/CloudXRendererInterstitialFactory;", "c", "Lio/cloudx/sdk/internal/renderer/CloudXRendererRewardedFactory;", "getRewarded", "()Lio/cloudx/sdk/internal/renderer/CloudXRendererRewardedFactory;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloudXRendererFactorySet {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CloudXRendererAdViewFactory banner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CloudXRendererInterstitialFactory interstitial;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CloudXRendererRewardedFactory rewarded;

    public CloudXRendererFactorySet(@NotNull CloudXRendererAdViewFactory banner, @NotNull CloudXRendererInterstitialFactory interstitial, @NotNull CloudXRendererRewardedFactory rewarded) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        Intrinsics.checkNotNullParameter(interstitial, "interstitial");
        Intrinsics.checkNotNullParameter(rewarded, "rewarded");
        this.banner = banner;
        this.interstitial = interstitial;
        this.rewarded = rewarded;
    }

    @NotNull
    public final CloudXRendererAdViewFactory getBanner() {
        return this.banner;
    }

    @NotNull
    public final CloudXRendererInterstitialFactory getInterstitial() {
        return this.interstitial;
    }

    @NotNull
    public final CloudXRendererRewardedFactory getRewarded() {
        return this.rewarded;
    }
}
