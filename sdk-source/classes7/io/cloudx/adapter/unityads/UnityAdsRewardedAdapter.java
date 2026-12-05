package io.cloudx.adapter.unityads;

import android.os.Bundle;
import com.unity3d.ads.AdExpiredListener;
import com.unity3d.ads.LoadConfiguration;
import com.unity3d.ads.LoadListener;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.RewardedAd;
import com.unity3d.ads.RewardedShowListener;
import com.unity3d.ads.ShowConfiguration;
import com.unity3d.ads.ShowFinishState;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsError;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.cloudx.adapter.unityads.UnityAdsRewardedAdapter;
import io.cloudx.sdk.CloudXError;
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
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UnityAdsRewardedAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010!R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lio/cloudx/adapter/unityads/UnityAdsRewardedAdapter;", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapter;", "Landroid/os/Bundle;", "serverExtras", "", "adm", "Lio/cloudx/sdk/CloudXReward;", "reward", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdkVersion", "<init>", "(Landroid/os/Bundle;Ljava/lang/String;Lio/cloudx/sdk/CloudXReward;Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;Lio/cloudx/sdk/CloudXLogger;Ljava/lang/String;)V", "Lcom/unity3d/ads/MediationInfo;", "a", "()Lcom/unity3d/ads/MediationInfo;", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;", "show", "(Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;)V", "", "isAdReady", "()Z", "destroy", "()V", "Landroid/os/Bundle;", "b", "Ljava/lang/String;", "c", "Lio/cloudx/sdk/CloudXReward;", "d", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "e", "Lio/cloudx/sdk/CloudXLogger;", "f", "Lcom/unity3d/ads/RewardedAd;", "g", "Lcom/unity3d/ads/RewardedAd;", "rewardedAd", "adapter-unityads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnityAdsRewardedAdapter implements CloudXRewardedAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Bundle serverExtras;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String adm;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CloudXReward reward;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public CloudXRewardedAdapterListener listener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String sdkVersion;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public RewardedAd rewardedAd;

    /* JADX INFO: renamed from: io.cloudx.adapter.unityads.UnityAdsRewardedAdapter$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: UnityAdsRewardedAdapter.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"io/cloudx/adapter/unityads/UnityAdsRewardedAdapter$load$1", "Lcom/unity3d/ads/LoadListener;", "Lcom/unity3d/ads/RewardedAd;", "onAdLoaded", "", "unityAd", MRAIDPresenter.ERROR, "Lcom/unity3d/ads/UnityAdsError;", "adapter-unityads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements LoadListener<RewardedAd> {
        public final /* synthetic */ String b;

        public AnonymousClass1(String str) {
            this.b = str;
        }

        public static final void b(UnityAdsRewardedAdapter unityAdsRewardedAdapter, String str, RewardedAd it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CloudXLogger.DefaultImpls.d$default(unityAdsRewardedAdapter.logger, "Rewarded ad expired for Unity Ads placement: " + str, null, 2, null);
            unityAdsRewardedAdapter.rewardedAd = null;
        }

        @Override // com.unity3d.ads.LoadListener
        public void onAdLoaded(RewardedAd unityAd, UnityAdsError error) {
            CloudXError cloudXError$default;
            if (unityAd != null && error == null) {
                CloudXLogger.DefaultImpls.d$default(UnityAdsRewardedAdapter.this.logger, "Rewarded ad loaded for Unity Ads placement: " + this.b, null, 2, null);
                UnityAdsRewardedAdapter.this.rewardedAd = unityAd;
                final UnityAdsRewardedAdapter unityAdsRewardedAdapter = UnityAdsRewardedAdapter.this;
                final String str = this.b;
                unityAd.setOnAdExpired(new AdExpiredListener() { // from class: x1.f
                    @Override // com.unity3d.ads.AdExpiredListener
                    public final void onAdExpired(Object obj) {
                        UnityAdsRewardedAdapter.AnonymousClass1.b(unityAdsRewardedAdapter, str, (RewardedAd) obj);
                    }
                });
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener = UnityAdsRewardedAdapter.this.listener;
                if (cloudXRewardedAdapterListener != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onAdLoaded$default(cloudXRewardedAdapterListener, null, 1, null);
                    return;
                }
                return;
            }
            CloudXLogger cloudXLogger = UnityAdsRewardedAdapter.this.logger;
            StringBuilder sb = new StringBuilder();
            sb.append("Rewarded ad failed to load for Unity Ads placement ");
            sb.append(this.b);
            sb.append(": ");
            sb.append(error != null ? error.getMessage() : null);
            CloudXLogger.DefaultImpls.e$default(cloudXLogger, sb.toString(), null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = UnityAdsRewardedAdapter.this.listener;
            if (cloudXRewardedAdapterListener2 != null) {
                if (error == null || (cloudXError$default = UnityAdsUtilsKt.toCloudXError(error)) == null) {
                    cloudXError$default = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR(), "[Unity Ads] Unknown load error", null, 2, null);
                }
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener2, cloudXError$default, null, 2, null);
            }
        }
    }

    public UnityAdsRewardedAdapter(@NotNull Bundle serverExtras, @NotNull String adm, @NotNull CloudXReward reward, @Nullable CloudXRewardedAdapterListener cloudXRewardedAdapterListener, @NotNull CloudXLogger logger, @NotNull String sdkVersion) {
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        this.serverExtras = serverExtras;
        this.adm = adm;
        this.reward = reward;
        this.listener = cloudXRewardedAdapterListener;
        this.logger = logger;
        this.sdkVersion = sdkVersion;
    }

    private final MediationInfo a() {
        return new MediationInfo("cloudx", this.sdkVersion, "3.2.0");
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying rewarded ad", null, 2, null);
        this.rewardedAd = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public boolean isAdReady() {
        return this.rewardedAd != null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!UnityAds.isInitialized()) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Unity Ads SDK not initialized", null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener = this.listener;
            if (cloudXRewardedAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED(), "Unity Ads SDK not initialized", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        String unityAdsPlacementId = UnityAdsUtilsKt.getUnityAdsPlacementId(this.serverExtras);
        if (unityAdsPlacementId == null || unityAdsPlacementId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Unity Ads placement ID is null or empty", null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = this.listener;
            if (cloudXRewardedAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Unity Ads placement ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading rewarded ad for Unity Ads placement: " + unityAdsPlacementId, null, 2, null);
        RewardedAd.INSTANCE.load(new LoadConfiguration.Builder(unityAdsPlacementId).withAdMarkup(this.adm).withMediationInfo(a()).build(), new AnonymousClass1(unityAdsPlacementId));
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public void show(@NotNull CloudXAdapterShowParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        RewardedAd rewardedAd = this.rewardedAd;
        if (rewardedAd != null) {
            CloudXLogger.DefaultImpls.d$default(this.logger, "Showing rewarded ad", null, 2, null);
            ShowConfiguration showConfigurationBuild = new ShowConfiguration.Builder().build();
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            rewardedAd.show(params.getActivity(), showConfigurationBuild, new RewardedShowListener() { // from class: io.cloudx.adapter.unityads.UnityAdsRewardedAdapter.show.1
                @Override // com.unity3d.ads.RewardedShowListener
                public void onRewarded(RewardedAd unityAd) {
                    Intrinsics.checkNotNullParameter(unityAd, "unityAd");
                    CloudXLogger.DefaultImpls.d$default(UnityAdsRewardedAdapter.this.logger, "Rewarded ad user earned reward", null, 2, null);
                    booleanRef.element = true;
                }

                @Override // com.unity3d.ads.ShowListener
                public void onClicked(RewardedAd unityAd) {
                    Intrinsics.checkNotNullParameter(unityAd, "unityAd");
                    CloudXLogger.DefaultImpls.d$default(UnityAdsRewardedAdapter.this.logger, "Rewarded ad clicked", null, 2, null);
                    CloudXRewardedAdapterListener cloudXRewardedAdapterListener = UnityAdsRewardedAdapter.this.listener;
                    if (cloudXRewardedAdapterListener != null) {
                        CloudXRewardedAdapterListener.DefaultImpls.onAdClicked$default(cloudXRewardedAdapterListener, null, 1, null);
                    }
                }

                @Override // com.unity3d.ads.ShowListener
                public void onCompleted(RewardedAd unityAd, ShowFinishState state) {
                    CloudXRewardedAdapterListener cloudXRewardedAdapterListener;
                    Intrinsics.checkNotNullParameter(unityAd, "unityAd");
                    Intrinsics.checkNotNullParameter(state, "state");
                    CloudXLogger.DefaultImpls.d$default(UnityAdsRewardedAdapter.this.logger, "Rewarded ad completed, state: " + state + ", rewarded: " + booleanRef.element, null, 2, null);
                    if (booleanRef.element && (cloudXRewardedAdapterListener = UnityAdsRewardedAdapter.this.listener) != null) {
                        CloudXRewardedAdapterListener.DefaultImpls.onUserRewarded$default(cloudXRewardedAdapterListener, UnityAdsRewardedAdapter.this.reward, null, 2, null);
                    }
                    CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = UnityAdsRewardedAdapter.this.listener;
                    if (cloudXRewardedAdapterListener2 != null) {
                        CloudXRewardedAdapterListener.DefaultImpls.onAdHidden$default(cloudXRewardedAdapterListener2, null, 1, null);
                    }
                }

                @Override // com.unity3d.ads.ShowListener
                public void onFailed(RewardedAd unityAd, UnityAdsError error) {
                    Intrinsics.checkNotNullParameter(unityAd, "unityAd");
                    Intrinsics.checkNotNullParameter(error, "error");
                    CloudXLogger.DefaultImpls.e$default(UnityAdsRewardedAdapter.this.logger, "Rewarded ad failed to show: " + error.getMessage(), null, 2, null);
                    CloudXRewardedAdapterListener cloudXRewardedAdapterListener = UnityAdsRewardedAdapter.this.listener;
                    if (cloudXRewardedAdapterListener != null) {
                        CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, UnityAdsUtilsKt.toCloudXError(error), null, 2, null);
                    }
                }

                @Override // com.unity3d.ads.ShowListener
                public void onStarted(RewardedAd unityAd) {
                    Intrinsics.checkNotNullParameter(unityAd, "unityAd");
                    CloudXLogger.DefaultImpls.d$default(UnityAdsRewardedAdapter.this.logger, "Rewarded ad shown", null, 2, null);
                    CloudXRewardedAdapterListener cloudXRewardedAdapterListener = UnityAdsRewardedAdapter.this.listener;
                    if (cloudXRewardedAdapterListener != null) {
                        CloudXRewardedAdapterListener.DefaultImpls.onAdDisplayed$default(cloudXRewardedAdapterListener, null, 1, null);
                    }
                    CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = UnityAdsRewardedAdapter.this.listener;
                    if (cloudXRewardedAdapterListener2 != null) {
                        CloudXRewardedAdapterListener.DefaultImpls.onAdImpression$default(cloudXRewardedAdapterListener2, null, 1, null);
                    }
                }
            });
            return;
        }
        CloudXLogger.DefaultImpls.w$default(this.logger, "Rewarded ad not ready to show", null, 2, null);
        CloudXRewardedAdapterListener cloudXRewardedAdapterListener = this.listener;
        if (cloudXRewardedAdapterListener != null) {
            CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_AD_NOT_READY(), "Rewarded ad is not loaded or ready to play", null, 2, null), null, 2, null);
        }
    }
}
