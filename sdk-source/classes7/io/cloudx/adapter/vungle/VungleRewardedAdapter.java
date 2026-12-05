package io.cloudx.adapter.vungle;

import android.content.Context;
import android.os.Bundle;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseAd;
import com.vungle.ads.RewardedAd;
import com.vungle.ads.RewardedAdListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.CloudXReward;
import io.cloudx.sdk.adapter.CloudXAdapterErrorListener;
import io.cloudx.sdk.adapter.CloudXAdapterLoadParams;
import io.cloudx.sdk.adapter.CloudXAdapterShowParams;
import io.cloudx.sdk.adapter.CloudXRewardedAdapter;
import io.cloudx.sdk.adapter.CloudXRewardedAdapterListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VungleRewardedAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u001e\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lio/cloudx/adapter/vungle/VungleRewardedAdapter;", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapter;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "serverExtras", "", "adm", "Lio/cloudx/sdk/CloudXReward;", "reward", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "<init>", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;Lio/cloudx/sdk/CloudXReward;Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;Lio/cloudx/sdk/CloudXLogger;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;", "show", "(Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;)V", "", "isAdReady", "()Z", "destroy", "()V", "vunglePlacementId", "io/cloudx/adapter/vungle/VungleRewardedAdapter$createAdListener$1", "a", "(Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;)Lio/cloudx/adapter/vungle/VungleRewardedAdapter$createAdListener$1;", "Landroid/content/Context;", "b", "Landroid/os/Bundle;", "c", "Ljava/lang/String;", "d", "Lio/cloudx/sdk/CloudXReward;", "e", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "f", "Lio/cloudx/sdk/CloudXLogger;", "Lcom/vungle/ads/RewardedAd;", "g", "Lcom/vungle/ads/RewardedAd;", "rewardedAd", "adapter-vungle_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VungleRewardedAdapter implements CloudXRewardedAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Bundle serverExtras;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String adm;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CloudXReward reward;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public CloudXRewardedAdapterListener listener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public RewardedAd rewardedAd;

    public VungleRewardedAdapter(@NotNull Context context, @NotNull Bundle serverExtras, @NotNull String adm, @NotNull CloudXReward reward, @Nullable CloudXRewardedAdapterListener cloudXRewardedAdapterListener, @NotNull CloudXLogger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.context = context;
        this.serverExtras = serverExtras;
        this.adm = adm;
        this.reward = reward;
        this.listener = cloudXRewardedAdapterListener;
        this.logger = logger;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.cloudx.adapter.vungle.VungleRewardedAdapter$createAdListener$1] */
    public final VungleRewardedAdapter$createAdListener$1 a(final String vunglePlacementId, final CloudXRewardedAdapterListener listener) {
        return new RewardedAdListener() { // from class: io.cloudx.adapter.vungle.VungleRewardedAdapter$createAdListener$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public boolean hasGrantedReward;

            public final boolean getHasGrantedReward() {
                return this.hasGrantedReward;
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdClicked(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad clicked for Vungle placement: " + vunglePlacementId, null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener = listener;
                if (cloudXRewardedAdapterListener != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onAdClicked$default(cloudXRewardedAdapterListener, null, 1, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdEnd(BaseAd baseAd) {
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener;
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad ended for Vungle placement: " + vunglePlacementId, null, 2, null);
                if (this.hasGrantedReward && (cloudXRewardedAdapterListener = listener) != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onUserRewarded$default(cloudXRewardedAdapterListener, this.b.reward, null, 2, null);
                }
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = listener;
                if (cloudXRewardedAdapterListener2 != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onAdHidden$default(cloudXRewardedAdapterListener2, null, 1, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdFailedToLoad(BaseAd baseAd, VungleError adError) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                Intrinsics.checkNotNullParameter(adError, "adError");
                CloudXLogger.DefaultImpls.e$default(this.b.logger, "Rewarded ad failed to load for Vungle placement " + vunglePlacementId + " with error: " + adError.getErrorMessage() + " (" + adError.getCode() + ')', null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener = listener;
                if (cloudXRewardedAdapterListener != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, VungleUtilsKt.convertToCloudXError$default(adError, false, 1, null), null, 2, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdFailedToPlay(BaseAd baseAd, VungleError adError) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                Intrinsics.checkNotNullParameter(adError, "adError");
                CloudXLogger.DefaultImpls.e$default(this.b.logger, "Rewarded ad failed to play for Vungle placement " + vunglePlacementId + " with error: " + adError.getErrorMessage() + " (" + adError.getCode() + ')', null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener = listener;
                if (cloudXRewardedAdapterListener != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, VungleUtilsKt.convertToCloudXError(adError, true), null, 2, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdImpression(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad impression logged for Vungle placement: " + vunglePlacementId, null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener = listener;
                if (cloudXRewardedAdapterListener != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onAdDisplayed$default(cloudXRewardedAdapterListener, null, 1, null);
                }
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = listener;
                if (cloudXRewardedAdapterListener2 != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onAdImpression$default(cloudXRewardedAdapterListener2, null, 1, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdLeftApplication(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad left application for Vungle placement: " + vunglePlacementId, null, 2, null);
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdLoaded(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad loaded successfully for Vungle placement: " + vunglePlacementId, null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener = listener;
                if (cloudXRewardedAdapterListener != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onAdLoaded$default(cloudXRewardedAdapterListener, null, 1, null);
                }
            }

            @Override // com.vungle.ads.RewardedAdListener
            public void onAdRewarded(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "User rewarded for Vungle placement: " + vunglePlacementId, null, 2, null);
                this.hasGrantedReward = true;
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdStart(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad started for Vungle placement: " + vunglePlacementId, null, 2, null);
            }

            public final void setHasGrantedReward(boolean z) {
                this.hasGrantedReward = z;
            }
        };
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        String vunglePlacementId = VungleUtilsKt.getVunglePlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying rewarded ad for Vungle placement: " + vunglePlacementId, null, 2, null);
        RewardedAd rewardedAd = this.rewardedAd;
        if (rewardedAd != null) {
            rewardedAd.setAdListener(null);
        }
        this.rewardedAd = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public boolean isAdReady() {
        RewardedAd rewardedAd = this.rewardedAd;
        return rewardedAd != null && rewardedAd.canPlayAd().booleanValue();
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!VungleAds.INSTANCE.isInitialized()) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Vungle SDK not initialized", null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener = this.listener;
            if (cloudXRewardedAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED(), "Vungle SDK not initialized", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        String vunglePlacementId = VungleUtilsKt.getVunglePlacementId(this.serverExtras);
        if (vunglePlacementId == null || vunglePlacementId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Vungle placement ID is null or empty", null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = this.listener;
            if (cloudXRewardedAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Vungle placement ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading rewarded ad for Vungle placement: " + vunglePlacementId, null, 2, null);
        RewardedAd rewardedAd = new RewardedAd(this.context, vunglePlacementId, new AdConfig());
        this.rewardedAd = rewardedAd;
        rewardedAd.setAdListener(a(vunglePlacementId, this.listener));
        rewardedAd.load(this.adm);
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public void show(@NotNull CloudXAdapterShowParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String vunglePlacementId = VungleUtilsKt.getVunglePlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Attempting to show rewarded ad for Vungle placement: " + vunglePlacementId, null, 2, null);
        RewardedAd rewardedAd = this.rewardedAd;
        if (rewardedAd != null && rewardedAd.canPlayAd().booleanValue()) {
            CloudXLogger.DefaultImpls.d$default(this.logger, "Showing rewarded ad for Vungle placement: " + vunglePlacementId, null, 2, null);
            rewardedAd.play(params.getActivity());
            return;
        }
        CloudXLogger.DefaultImpls.w$default(this.logger, "Rewarded ad not ready to show for Vungle placement: " + vunglePlacementId, null, 2, null);
        CloudXRewardedAdapterListener cloudXRewardedAdapterListener = this.listener;
        if (cloudXRewardedAdapterListener != null) {
            CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_AD_NOT_READY(), "Rewarded ad is not loaded or ready to play", null, 2, null), null, 2, null);
        }
    }
}
