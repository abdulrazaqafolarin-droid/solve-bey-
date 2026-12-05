package io.cloudx.sdk.adapter;

import android.os.Bundle;
import androidx.annotation.RestrictTo;
import io.cloudx.sdk.CloudXReward;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXRewardedAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\r"}, d2 = {"Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "Lio/cloudx/sdk/adapter/CloudXAdapterErrorListener;", "onAdLoaded", "", "extraInfo", "Landroid/os/Bundle;", "onAdDisplayed", "onAdImpression", "onUserRewarded", "reward", "Lio/cloudx/sdk/CloudXReward;", "onAdHidden", "onAdClicked", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface CloudXRewardedAdapterListener extends CloudXAdapterErrorListener {

    /* JADX INFO: compiled from: CloudXRewardedAdapter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void onAdClicked$default(CloudXRewardedAdapterListener cloudXRewardedAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdClicked");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXRewardedAdapterListener.onAdClicked(bundle);
        }

        public static /* synthetic */ void onAdDisplayed$default(CloudXRewardedAdapterListener cloudXRewardedAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdDisplayed");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXRewardedAdapterListener.onAdDisplayed(bundle);
        }

        public static /* synthetic */ void onAdHidden$default(CloudXRewardedAdapterListener cloudXRewardedAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdHidden");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXRewardedAdapterListener.onAdHidden(bundle);
        }

        public static /* synthetic */ void onAdImpression$default(CloudXRewardedAdapterListener cloudXRewardedAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdImpression");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXRewardedAdapterListener.onAdImpression(bundle);
        }

        public static /* synthetic */ void onAdLoaded$default(CloudXRewardedAdapterListener cloudXRewardedAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdLoaded");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXRewardedAdapterListener.onAdLoaded(bundle);
        }

        public static /* synthetic */ void onUserRewarded$default(CloudXRewardedAdapterListener cloudXRewardedAdapterListener, CloudXReward cloudXReward, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onUserRewarded");
            }
            if ((i & 2) != 0) {
                bundle = null;
            }
            cloudXRewardedAdapterListener.onUserRewarded(cloudXReward, bundle);
        }
    }

    void onAdClicked(@Nullable Bundle extraInfo);

    void onAdDisplayed(@Nullable Bundle extraInfo);

    void onAdHidden(@Nullable Bundle extraInfo);

    void onAdImpression(@Nullable Bundle extraInfo);

    void onAdLoaded(@Nullable Bundle extraInfo);

    void onUserRewarded(@NotNull CloudXReward reward, @Nullable Bundle extraInfo);
}
