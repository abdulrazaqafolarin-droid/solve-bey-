package io.cloudx.adapter.mintegral;

import android.content.Context;
import android.os.Bundle;
import com.mbridge.msdk.newinterstitial.out.MBBidNewInterstitialHandler;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.out.RewardInfo;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterErrorListener;
import io.cloudx.sdk.adapter.CloudXAdapterLoadParams;
import io.cloudx.sdk.adapter.CloudXAdapterShowParams;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapter;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapterListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MintegralInterstitialAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001)B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lio/cloudx/adapter/mintegral/MintegralInterstitialAdapter;", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapter;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "serverExtras", "", "adm", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "<init>", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;Lio/cloudx/sdk/CloudXLogger;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;", "show", "(Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;)V", "", "isAdReady", "()Z", "destroy", "()V", "a", "Landroid/content/Context;", "b", "Landroid/os/Bundle;", "c", "Ljava/lang/String;", "d", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "e", "Lio/cloudx/sdk/CloudXLogger;", "Lcom/mbridge/msdk/newinterstitial/out/MBBidNewInterstitialHandler;", "f", "Lcom/mbridge/msdk/newinterstitial/out/MBBidNewInterstitialHandler;", "adHandler", "MintegralInterstitialListener", "adapter-mintegral_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MintegralInterstitialAdapter implements CloudXInterstitialAdapter {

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
    @Nullable
    public CloudXInterstitialAdapterListener listener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public MBBidNewInterstitialHandler adHandler;

    /* JADX INFO: compiled from: MintegralInterstitialAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ#\u0010\r\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\nJ#\u0010\u0010\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\nJ#\u0010\u0014\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\nJ#\u0010\u0017\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lio/cloudx/adapter/mintegral/MintegralInterstitialAdapter$MintegralInterstitialListener;", "Lcom/mbridge/msdk/newinterstitial/out/NewInterstitialListener;", "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "<init>", "(Lio/cloudx/adapter/mintegral/MintegralInterstitialAdapter;Ljava/lang/String;)V", "Lcom/mbridge/msdk/out/MBridgeIds;", "ids", "", "onLoadCampaignSuccess", "(Lcom/mbridge/msdk/out/MBridgeIds;)V", "onResourceLoadSuccess", "errorMessage", "onResourceLoadFail", "(Lcom/mbridge/msdk/out/MBridgeIds;Ljava/lang/String;)V", "onAdShow", "onShowFail", "onAdClicked", "Lcom/mbridge/msdk/out/RewardInfo;", "rewardInfo", "onAdClose", "(Lcom/mbridge/msdk/out/MBridgeIds;Lcom/mbridge/msdk/out/RewardInfo;)V", "onVideoComplete", "onAdCloseWithNIReward", "onEndcardShow", "a", "Ljava/lang/String;", "adapter-mintegral_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class MintegralInterstitialListener implements NewInterstitialListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String placementId;
        public final /* synthetic */ MintegralInterstitialAdapter b;

        public MintegralInterstitialListener(@NotNull MintegralInterstitialAdapter mintegralInterstitialAdapter, String placementId) {
            Intrinsics.checkNotNullParameter(placementId, "placementId");
            this.b = mintegralInterstitialAdapter;
            this.placementId = placementId;
        }

        public void onAdClicked(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Interstitial ad clicked for Mintegral placement: " + this.placementId, null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.b.listener;
            if (cloudXInterstitialAdapterListener != null) {
                CloudXInterstitialAdapterListener.DefaultImpls.onAdClicked$default(cloudXInterstitialAdapterListener, null, 1, null);
            }
        }

        public void onAdClose(@Nullable MBridgeIds ids, @Nullable RewardInfo rewardInfo) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Interstitial ad closed for Mintegral placement: " + this.placementId, null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.b.listener;
            if (cloudXInterstitialAdapterListener != null) {
                CloudXInterstitialAdapterListener.DefaultImpls.onAdHidden$default(cloudXInterstitialAdapterListener, null, 1, null);
            }
        }

        public void onAdCloseWithNIReward(@Nullable MBridgeIds ids, @Nullable RewardInfo rewardInfo) {
            CloudXLogger.DefaultImpls.w$default(this.b.logger, "Unexpected reward on interstitial ad (not supported): " + rewardInfo, null, 2, null);
        }

        public void onAdShow(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Interstitial ad displayed for Mintegral placement: " + this.placementId, null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.b.listener;
            if (cloudXInterstitialAdapterListener != null) {
                CloudXInterstitialAdapterListener.DefaultImpls.onAdDisplayed$default(cloudXInterstitialAdapterListener, null, 1, null);
            }
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener2 = this.b.listener;
            if (cloudXInterstitialAdapterListener2 != null) {
                CloudXInterstitialAdapterListener.DefaultImpls.onAdImpression$default(cloudXInterstitialAdapterListener2, null, 1, null);
            }
        }

        public void onEndcardShow(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Interstitial endcard displayed for Mintegral placement: " + this.placementId, null, 2, null);
        }

        public void onLoadCampaignSuccess(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Interstitial campaign loaded for Mintegral placement: " + this.placementId, null, 2, null);
        }

        public void onResourceLoadFail(@Nullable MBridgeIds ids, @Nullable String errorMessage) {
            CloudXLogger.DefaultImpls.e$default(this.b.logger, "Interstitial ad failed to load for Mintegral placement " + this.placementId + ": " + errorMessage, null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.b.listener;
            if (cloudXInterstitialAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, MintegralUtilsKt.toMintegralError(errorMessage), null, 2, null);
            }
        }

        public void onResourceLoadSuccess(@Nullable MBridgeIds ids) {
            MBBidNewInterstitialHandler mBBidNewInterstitialHandler = this.b.adHandler;
            String creativeIdWithUnitId = mBBidNewInterstitialHandler != null ? mBBidNewInterstitialHandler.getCreativeIdWithUnitId() : null;
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Interstitial ad resources loaded for Mintegral placement: " + this.placementId + ", creativeId: " + creativeIdWithUnitId, null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.b.listener;
            if (cloudXInterstitialAdapterListener != null) {
                CloudXInterstitialAdapterListener.DefaultImpls.onAdLoaded$default(cloudXInterstitialAdapterListener, null, 1, null);
            }
        }

        public void onShowFail(@Nullable MBridgeIds ids, @Nullable String errorMessage) {
            CloudXLogger.DefaultImpls.e$default(this.b.logger, "Interstitial ad failed to show for Mintegral placement " + this.placementId + ": " + errorMessage, null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.b.listener;
            if (cloudXInterstitialAdapterListener != null) {
                CloudXErrorCode adapter_display_failed = CloudXErrorCode.INSTANCE.getADAPTER_DISPLAY_FAILED();
                StringBuilder sb = new StringBuilder();
                sb.append("[Mintegral] ");
                if (errorMessage == null) {
                    errorMessage = "Ad display failed";
                }
                sb.append(errorMessage);
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, CloudXErrorKt.toCloudXError$default(adapter_display_failed, sb.toString(), null, 2, null), null, 2, null);
            }
        }

        public void onVideoComplete(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Interstitial video complete for Mintegral placement: " + this.placementId, null, 2, null);
        }
    }

    public MintegralInterstitialAdapter(@NotNull Context context, @NotNull Bundle serverExtras, @NotNull String adm, @Nullable CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener, @NotNull CloudXLogger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.context = context;
        this.serverExtras = serverExtras;
        this.adm = adm;
        this.listener = cloudXInterstitialAdapterListener;
        this.logger = logger;
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        String mintegralPlacementId = MintegralUtilsKt.getMintegralPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying interstitial ad for Mintegral placement: " + mintegralPlacementId, null, 2, null);
        this.adHandler = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public boolean isAdReady() {
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler = this.adHandler;
        return mBBidNewInterstitialHandler != null && mBBidNewInterstitialHandler.isBidReady();
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!MintegralAdapterInitializerKt.isMintegralSdkInitialized()) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Mintegral SDK not initialized", null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.listener;
            if (cloudXInterstitialAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED(), "Mintegral SDK not initialized", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        String mintegralPlacementId = MintegralUtilsKt.getMintegralPlacementId(this.serverExtras);
        String mintegralAdUnitId = MintegralUtilsKt.getMintegralAdUnitId(this.serverExtras);
        if (mintegralPlacementId == null || mintegralPlacementId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Mintegral placement ID is null or empty", null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener2 = this.listener;
            if (cloudXInterstitialAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Mintegral placement ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        if (mintegralAdUnitId == null || mintegralAdUnitId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Mintegral ad unit ID is null or empty", null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener3 = this.listener;
            if (cloudXInterstitialAdapterListener3 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener3, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Mintegral ad unit ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        if (this.adm.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Mintegral bid token (adm) is empty", null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener4 = this.listener;
            if (cloudXInterstitialAdapterListener4 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener4, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Mintegral bid token (adm) is empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading interstitial ad for Mintegral placement: " + mintegralPlacementId + ", adUnit: " + mintegralAdUnitId, null, 2, null);
        MBBidNewInterstitialHandler orCreateInterstitialHandler = MintegralHandlerCache.INSTANCE.getOrCreateInterstitialHandler(this.context, mintegralPlacementId, mintegralAdUnitId);
        this.adHandler = orCreateInterstitialHandler;
        orCreateInterstitialHandler.setInterstitialVideoListener(new MintegralInterstitialListener(this, mintegralPlacementId));
        CloudXLogger.DefaultImpls.d$default(this.logger, "Starting to load interstitial ad from bid for Mintegral placement: " + mintegralPlacementId, null, 2, null);
        orCreateInterstitialHandler.loadFromBid(this.adm);
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public void show(@NotNull CloudXAdapterShowParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String mintegralPlacementId = MintegralUtilsKt.getMintegralPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Attempting to show interstitial ad for Mintegral placement: " + mintegralPlacementId, null, 2, null);
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler = this.adHandler;
        if (mBBidNewInterstitialHandler == null) {
            CloudXLogger.DefaultImpls.w$default(this.logger, "Interstitial ad handler is null", null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.listener;
            if (cloudXInterstitialAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_AD_NOT_READY(), "Interstitial ad handler is null", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        if (!mBBidNewInterstitialHandler.isBidReady()) {
            CloudXLogger.DefaultImpls.w$default(this.logger, "Interstitial ad is not ready to show (isBidReady=false)", null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener2 = this.listener;
            if (cloudXInterstitialAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_AD_NOT_READY(), "Interstitial ad is not ready to show (isBidReady=false)", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Showing interstitial ad for Mintegral placement: " + mintegralPlacementId, null, 2, null);
        mBBidNewInterstitialHandler.showFromBid(params.getActivity());
    }
}
