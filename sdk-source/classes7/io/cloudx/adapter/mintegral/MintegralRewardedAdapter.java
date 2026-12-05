package io.cloudx.adapter.mintegral;

import android.content.Context;
import android.os.Bundle;
import com.mbridge.msdk.out.MBBidRewardVideoHandler;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.mbridge.msdk.out.RewardVideoListener;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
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

/* JADX INFO: compiled from: MintegralRewardedAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001-B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, d2 = {"Lio/cloudx/adapter/mintegral/MintegralRewardedAdapter;", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapter;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "serverExtras", "", "adm", "Lio/cloudx/sdk/CloudXReward;", "reward", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "<init>", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;Lio/cloudx/sdk/CloudXReward;Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;Lio/cloudx/sdk/CloudXLogger;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;", "show", "(Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;)V", "", "isAdReady", "()Z", "destroy", "()V", "a", "Landroid/content/Context;", "b", "Landroid/os/Bundle;", "c", "Ljava/lang/String;", "d", "Lio/cloudx/sdk/CloudXReward;", "e", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "f", "Lio/cloudx/sdk/CloudXLogger;", "Lcom/mbridge/msdk/out/MBBidRewardVideoHandler;", "g", "Lcom/mbridge/msdk/out/MBBidRewardVideoHandler;", "adHandler", "MintegralRewardedVideoListener", "adapter-mintegral_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MintegralRewardedAdapter implements CloudXRewardedAdapter {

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
    public MBBidRewardVideoHandler adHandler;

    /* JADX INFO: compiled from: MintegralRewardedAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ#\u0010\r\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\nJ#\u0010\u0010\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\nJ#\u0010\u0014\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u0019\u0010\u0017\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lio/cloudx/adapter/mintegral/MintegralRewardedAdapter$MintegralRewardedVideoListener;", "Lcom/mbridge/msdk/out/RewardVideoListener;", "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "<init>", "(Lio/cloudx/adapter/mintegral/MintegralRewardedAdapter;Ljava/lang/String;)V", "Lcom/mbridge/msdk/out/MBridgeIds;", "ids", "", "onLoadSuccess", "(Lcom/mbridge/msdk/out/MBridgeIds;)V", "onVideoLoadSuccess", "errorMessage", "onVideoLoadFail", "(Lcom/mbridge/msdk/out/MBridgeIds;Ljava/lang/String;)V", "onAdShow", "onShowFail", "onVideoAdClicked", "Lcom/mbridge/msdk/out/RewardInfo;", "rewardInfo", "onAdClose", "(Lcom/mbridge/msdk/out/MBridgeIds;Lcom/mbridge/msdk/out/RewardInfo;)V", "onVideoComplete", "onEndcardShow", "a", "Ljava/lang/String;", "adapter-mintegral_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class MintegralRewardedVideoListener implements RewardVideoListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String placementId;
        public final /* synthetic */ MintegralRewardedAdapter b;

        public MintegralRewardedVideoListener(@NotNull MintegralRewardedAdapter mintegralRewardedAdapter, String placementId) {
            Intrinsics.checkNotNullParameter(placementId, "placementId");
            this.b = mintegralRewardedAdapter;
            this.placementId = placementId;
        }

        public void onAdClose(@Nullable MBridgeIds ids, @Nullable RewardInfo rewardInfo) {
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener;
            boolean z = false;
            if (rewardInfo != null && rewardInfo.isCompleteView()) {
                z = true;
            }
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad closed for Mintegral placement: " + this.placementId + ", isCompleteView: " + z, null, 2, null);
            if (z && (cloudXRewardedAdapterListener = this.b.listener) != null) {
                CloudXRewardedAdapterListener.DefaultImpls.onUserRewarded$default(cloudXRewardedAdapterListener, this.b.reward, null, 2, null);
            }
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = this.b.listener;
            if (cloudXRewardedAdapterListener2 != null) {
                CloudXRewardedAdapterListener.DefaultImpls.onAdHidden$default(cloudXRewardedAdapterListener2, null, 1, null);
            }
        }

        public void onAdShow(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad displayed for Mintegral placement: " + this.placementId, null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener = this.b.listener;
            if (cloudXRewardedAdapterListener != null) {
                CloudXRewardedAdapterListener.DefaultImpls.onAdDisplayed$default(cloudXRewardedAdapterListener, null, 1, null);
            }
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = this.b.listener;
            if (cloudXRewardedAdapterListener2 != null) {
                CloudXRewardedAdapterListener.DefaultImpls.onAdImpression$default(cloudXRewardedAdapterListener2, null, 1, null);
            }
        }

        public void onEndcardShow(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded endcard displayed for Mintegral placement: " + this.placementId, null, 2, null);
        }

        public void onLoadSuccess(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded campaign loaded for Mintegral placement: " + this.placementId, null, 2, null);
        }

        public void onShowFail(@Nullable MBridgeIds ids, @Nullable String errorMessage) {
            CloudXLogger.DefaultImpls.e$default(this.b.logger, "Rewarded ad failed to show for Mintegral placement " + this.placementId + ": " + errorMessage, null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener = this.b.listener;
            if (cloudXRewardedAdapterListener != null) {
                CloudXErrorCode adapter_display_failed = CloudXErrorCode.INSTANCE.getADAPTER_DISPLAY_FAILED();
                StringBuilder sb = new StringBuilder();
                sb.append("[Mintegral] ");
                if (errorMessage == null) {
                    errorMessage = "Ad display failed";
                }
                sb.append(errorMessage);
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, CloudXErrorKt.toCloudXError$default(adapter_display_failed, sb.toString(), null, 2, null), null, 2, null);
            }
        }

        public void onVideoAdClicked(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded ad clicked for Mintegral placement: " + this.placementId, null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener = this.b.listener;
            if (cloudXRewardedAdapterListener != null) {
                CloudXRewardedAdapterListener.DefaultImpls.onAdClicked$default(cloudXRewardedAdapterListener, null, 1, null);
            }
        }

        public void onVideoComplete(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded video complete for Mintegral placement: " + this.placementId, null, 2, null);
        }

        public void onVideoLoadFail(@Nullable MBridgeIds ids, @Nullable String errorMessage) {
            CloudXLogger.DefaultImpls.e$default(this.b.logger, "Rewarded video failed to load for Mintegral placement " + this.placementId + ": " + errorMessage, null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener = this.b.listener;
            if (cloudXRewardedAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, MintegralUtilsKt.toMintegralError(errorMessage), null, 2, null);
            }
        }

        public void onVideoLoadSuccess(@Nullable MBridgeIds ids) {
            MBBidRewardVideoHandler mBBidRewardVideoHandler = this.b.adHandler;
            String creativeIdWithUnitId = mBBidRewardVideoHandler != null ? mBBidRewardVideoHandler.getCreativeIdWithUnitId() : null;
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Rewarded video loaded for Mintegral placement: " + this.placementId + ", creativeId: " + creativeIdWithUnitId, null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener = this.b.listener;
            if (cloudXRewardedAdapterListener != null) {
                CloudXRewardedAdapterListener.DefaultImpls.onAdLoaded$default(cloudXRewardedAdapterListener, null, 1, null);
            }
        }
    }

    public MintegralRewardedAdapter(@NotNull Context context, @NotNull Bundle serverExtras, @NotNull String adm, @NotNull CloudXReward reward, @Nullable CloudXRewardedAdapterListener cloudXRewardedAdapterListener, @NotNull CloudXLogger logger) {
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

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        String mintegralPlacementId = MintegralUtilsKt.getMintegralPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying rewarded ad for Mintegral placement: " + mintegralPlacementId, null, 2, null);
        this.adHandler = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public boolean isAdReady() {
        MBBidRewardVideoHandler mBBidRewardVideoHandler = this.adHandler;
        return mBBidRewardVideoHandler != null && mBBidRewardVideoHandler.isBidReady();
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!MintegralAdapterInitializerKt.isMintegralSdkInitialized()) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Mintegral SDK not initialized", null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener = this.listener;
            if (cloudXRewardedAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED(), "Mintegral SDK not initialized", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        String mintegralPlacementId = MintegralUtilsKt.getMintegralPlacementId(this.serverExtras);
        String mintegralAdUnitId = MintegralUtilsKt.getMintegralAdUnitId(this.serverExtras);
        if (mintegralPlacementId == null || mintegralPlacementId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Mintegral placement ID is null or empty", null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = this.listener;
            if (cloudXRewardedAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Mintegral placement ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        if (mintegralAdUnitId == null || mintegralAdUnitId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Mintegral ad unit ID is null or empty", null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener3 = this.listener;
            if (cloudXRewardedAdapterListener3 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener3, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Mintegral ad unit ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        if (this.adm.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Mintegral bid token (adm) is empty", null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener4 = this.listener;
            if (cloudXRewardedAdapterListener4 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener4, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Mintegral bid token (adm) is empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading rewarded ad for Mintegral placement: " + mintegralPlacementId + ", adUnit: " + mintegralAdUnitId, null, 2, null);
        MBBidRewardVideoHandler orCreateRewardedHandler = MintegralHandlerCache.INSTANCE.getOrCreateRewardedHandler(this.context, mintegralPlacementId, mintegralAdUnitId);
        this.adHandler = orCreateRewardedHandler;
        orCreateRewardedHandler.setRewardVideoListener(new MintegralRewardedVideoListener(this, mintegralPlacementId));
        CloudXLogger.DefaultImpls.d$default(this.logger, "Starting to load rewarded ad from bid for Mintegral placement: " + mintegralPlacementId, null, 2, null);
        orCreateRewardedHandler.loadFromBid(this.adm);
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public void show(@NotNull CloudXAdapterShowParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String mintegralPlacementId = MintegralUtilsKt.getMintegralPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Attempting to show rewarded ad for Mintegral placement: " + mintegralPlacementId, null, 2, null);
        MBBidRewardVideoHandler mBBidRewardVideoHandler = this.adHandler;
        if (mBBidRewardVideoHandler == null) {
            CloudXLogger.DefaultImpls.w$default(this.logger, "Rewarded ad handler is null", null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener = this.listener;
            if (cloudXRewardedAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_AD_NOT_READY(), "Rewarded ad handler is null", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        if (!mBBidRewardVideoHandler.isBidReady()) {
            CloudXLogger.DefaultImpls.w$default(this.logger, "Rewarded ad is not ready to show (isBidReady=false)", null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = this.listener;
            if (cloudXRewardedAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_AD_NOT_READY(), "Rewarded ad is not ready to show (isBidReady=false)", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Showing rewarded ad for Mintegral placement: " + mintegralPlacementId, null, 2, null);
        mBBidRewardVideoHandler.showFromBid(params.getActivity());
    }
}
