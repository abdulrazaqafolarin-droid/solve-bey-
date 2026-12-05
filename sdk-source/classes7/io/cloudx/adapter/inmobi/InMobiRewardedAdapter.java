package io.cloudx.adapter.inmobi;

import android.content.Context;
import android.os.Bundle;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.sdk.InMobiSdk;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.CloudXReward;
import io.cloudx.sdk.adapter.CloudXAdapterErrorListener;
import io.cloudx.sdk.adapter.CloudXAdapterLoadParams;
import io.cloudx.sdk.adapter.CloudXAdapterShowParams;
import io.cloudx.sdk.adapter.CloudXRewardedAdapter;
import io.cloudx.sdk.adapter.CloudXRewardedAdapterListener;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InMobiRewardedAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001 \b\u0000\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010'R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lio/cloudx/adapter/inmobi/InMobiRewardedAdapter;", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapter;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "serverExtras", "", "adm", "Lio/cloudx/sdk/CloudXReward;", "reward", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdkVersion", "<init>", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;Lio/cloudx/sdk/CloudXReward;Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;Lio/cloudx/sdk/CloudXLogger;Ljava/lang/String;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;", "show", "(Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;)V", "", "isAdReady", "()Z", "destroy", "()V", "", "inMobiPlacementId", "io/cloudx/adapter/inmobi/InMobiRewardedAdapter$createAdListener$1", "a", "(JLio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;)Lio/cloudx/adapter/inmobi/InMobiRewardedAdapter$createAdListener$1;", "Landroid/content/Context;", "b", "Landroid/os/Bundle;", "c", "Ljava/lang/String;", "d", "Lio/cloudx/sdk/CloudXReward;", "e", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "f", "Lio/cloudx/sdk/CloudXLogger;", "g", "Lcom/inmobi/ads/InMobiInterstitial;", "h", "Lcom/inmobi/ads/InMobiInterstitial;", "interstitialAd", "adapter-inmobi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InMobiRewardedAdapter implements CloudXRewardedAdapter {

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
    @NotNull
    public final String sdkVersion;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public InMobiInterstitial interstitialAd;

    public InMobiRewardedAdapter(@NotNull Context context, @NotNull Bundle serverExtras, @NotNull String adm, @NotNull CloudXReward reward, @Nullable CloudXRewardedAdapterListener cloudXRewardedAdapterListener, @NotNull CloudXLogger logger, @NotNull String sdkVersion) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        this.context = context;
        this.serverExtras = serverExtras;
        this.adm = adm;
        this.reward = reward;
        this.listener = cloudXRewardedAdapterListener;
        this.logger = logger;
        this.sdkVersion = sdkVersion;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.cloudx.adapter.inmobi.InMobiRewardedAdapter$createAdListener$1] */
    public final InMobiRewardedAdapter$createAdListener$1 a(final long inMobiPlacementId, final CloudXRewardedAdapterListener listener) {
        return new InterstitialAdEventListener() { // from class: io.cloudx.adapter.inmobi.InMobiRewardedAdapter$createAdListener$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public boolean hasGrantedReward;

            public final boolean getHasGrantedReward() {
                return this.hasGrantedReward;
            }

            public /* bridge */ /* synthetic */ void onAdClicked(Object obj, Map map) {
                onAdClicked((InMobiInterstitial) obj, (Map<Object, ? extends Object>) map);
            }

            public void onAdDismissed(InMobiInterstitial ad) {
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener;
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad dismissed for InMobi placement: " + inMobiPlacementId, null, 2, null);
                if (this.hasGrantedReward && (cloudXRewardedAdapterListener = listener) != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onUserRewarded$default(cloudXRewardedAdapterListener, this.b.reward, null, 2, null);
                }
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = listener;
                if (cloudXRewardedAdapterListener2 != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onAdHidden$default(cloudXRewardedAdapterListener2, null, 1, null);
                }
            }

            public void onAdDisplayFailed(InMobiInterstitial ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.e$default(this.b.logger, "Rewarded ad failed to display for InMobi placement: " + inMobiPlacementId, null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener = listener;
                if (cloudXRewardedAdapterListener != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_DISPLAY_FAILED(), "Rewarded ad failed to display", null, 2, null), null, 2, null);
                }
            }

            public void onAdDisplayed(InMobiInterstitial ad, AdMetaInfo info) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(info, "info");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad displayed for InMobi placement: " + inMobiPlacementId, null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener = listener;
                if (cloudXRewardedAdapterListener != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onAdDisplayed$default(cloudXRewardedAdapterListener, null, 1, null);
                }
            }

            public void onAdFetchFailed(InMobiInterstitial ad, InMobiAdRequestStatus status) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(status, "status");
                CloudXLogger.DefaultImpls.e$default(this.b.logger, "Rewarded ad fetch failed for InMobi placement " + inMobiPlacementId + ": " + status.getMessage(), null, 2, null);
            }

            public void onAdWillDisplay(InMobiInterstitial ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad will display for InMobi placement: " + inMobiPlacementId, null, 2, null);
            }

            public void onRewardsUnlocked(InMobiInterstitial ad, Map<Object, ? extends Object> rewards) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad rewards unlocked for InMobi placement: " + inMobiPlacementId + ", rewards: " + rewards, null, 2, null);
                this.hasGrantedReward = true;
            }

            public void onUserLeftApplication(InMobiInterstitial ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad left application for InMobi placement: " + inMobiPlacementId, null, 2, null);
            }

            public final void setHasGrantedReward(boolean z) {
                this.hasGrantedReward = z;
            }

            public void onAdClicked(InMobiInterstitial ad, Map<Object, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad clicked for InMobi placement: " + inMobiPlacementId, null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener = listener;
                if (cloudXRewardedAdapterListener != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onAdClicked$default(cloudXRewardedAdapterListener, null, 1, null);
                }
            }

            public void onAdFetchSuccessful(InMobiInterstitial ad, AdMetaInfo info) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(info, "info");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad fetch successful for InMobi placement: " + inMobiPlacementId, null, 2, null);
            }

            public void onAdImpression(InMobiInterstitial ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad impression logged for InMobi placement: " + inMobiPlacementId, null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener = listener;
                if (cloudXRewardedAdapterListener != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onAdImpression$default(cloudXRewardedAdapterListener, null, 1, null);
                }
            }

            public void onAdLoadFailed(InMobiInterstitial ad, InMobiAdRequestStatus status) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(status, "status");
                CloudXLogger.DefaultImpls.e$default(this.b.logger, "Rewarded ad failed to load for InMobi placement " + inMobiPlacementId + " with error: " + status.getMessage() + " (" + status.getStatusCode() + ')', null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener = listener;
                if (cloudXRewardedAdapterListener != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, InMobiUtilsKt.convertToCloudXError(status), null, 2, null);
                }
            }

            public void onAdLoadSucceeded(InMobiInterstitial ad, AdMetaInfo info) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(info, "info");
                CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad loaded successfully for InMobi placement: " + inMobiPlacementId, null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener = listener;
                if (cloudXRewardedAdapterListener != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onAdLoaded$default(cloudXRewardedAdapterListener, null, 1, null);
                }
            }
        };
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        Long inMobiPlacementId = InMobiUtilsKt.getInMobiPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying rewarded ad for InMobi placement: " + inMobiPlacementId, null, 2, null);
        this.interstitialAd = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public boolean isAdReady() {
        InMobiInterstitial inMobiInterstitial = this.interstitialAd;
        return inMobiInterstitial != null && inMobiInterstitial.isReady();
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!InMobiSdk.isSDKInitialized()) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "InMobi SDK not initialized", null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener = this.listener;
            if (cloudXRewardedAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED(), "InMobi SDK not initialized", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        Long inMobiPlacementId = InMobiUtilsKt.getInMobiPlacementId(this.serverExtras);
        if (inMobiPlacementId == null || inMobiPlacementId.longValue() <= 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "InMobi placement ID is null or invalid", null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = this.listener;
            if (cloudXRewardedAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "InMobi placement ID is null or invalid", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading rewarded ad for InMobi placement: " + inMobiPlacementId, null, 2, null);
        InMobiInterstitial inMobiInterstitial = new InMobiInterstitial(this.context, inMobiPlacementId.longValue(), a(inMobiPlacementId.longValue(), this.listener));
        this.interstitialAd = inMobiInterstitial;
        inMobiInterstitial.setExtras(InMobiUtilsKt.getInMobiExtras(this.sdkVersion));
        byte[] bytes = this.adm.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        inMobiInterstitial.load(bytes);
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public void show(@NotNull CloudXAdapterShowParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Long inMobiPlacementId = InMobiUtilsKt.getInMobiPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Attempting to show rewarded ad for InMobi placement: " + inMobiPlacementId, null, 2, null);
        InMobiInterstitial inMobiInterstitial = this.interstitialAd;
        if (inMobiInterstitial != null && inMobiInterstitial.isReady()) {
            CloudXLogger.DefaultImpls.d$default(this.logger, "Showing rewarded ad for InMobi placement: " + inMobiPlacementId, null, 2, null);
            inMobiInterstitial.show();
            return;
        }
        CloudXLogger.DefaultImpls.w$default(this.logger, "Rewarded ad not ready to show for InMobi placement: " + inMobiPlacementId, null, 2, null);
        CloudXRewardedAdapterListener cloudXRewardedAdapterListener = this.listener;
        if (cloudXRewardedAdapterListener != null) {
            CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_AD_NOT_READY(), "Rewarded ad is not loaded or ready to play", null, 2, null), null, 2, null);
        }
    }
}
