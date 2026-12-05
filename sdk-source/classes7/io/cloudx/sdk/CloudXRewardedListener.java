package io.cloudx.sdk;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXRewardedListener.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lio/cloudx/sdk/CloudXRewardedListener;", "Lio/cloudx/sdk/CloudXFullscreenAdListener;", "onUserRewarded", "", "cloudXAd", "Lio/cloudx/sdk/CloudXAd;", "reward", "Lio/cloudx/sdk/CloudXReward;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CloudXRewardedListener extends CloudXFullscreenAdListener {
    void onUserRewarded(@NotNull CloudXAd cloudXAd, @NotNull CloudXReward reward);
}
