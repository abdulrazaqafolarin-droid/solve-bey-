package io.cloudx.sdk.internal.ads.fullscreen.rewarded;

import io.cloudx.sdk.CloudXNativeAd;
import io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdAdapterDelegate;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RewardedAdapterDelegate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedAdapterDelegate;", "Lio/cloudx/sdk/internal/ads/fullscreen/FullscreenAdAdapterDelegate;", "Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedAdapterDelegateEvent;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RewardedAdapterDelegate extends FullscreenAdAdapterDelegate<RewardedAdapterDelegateEvent> {

    /* JADX INFO: compiled from: RewardedAdapterDelegate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Nullable
        public static CloudXNativeAd getNativeAd(@NotNull RewardedAdapterDelegate rewardedAdapterDelegate) {
            return FullscreenAdAdapterDelegate.DefaultImpls.getNativeAd(rewardedAdapterDelegate);
        }
    }
}
