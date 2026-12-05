package io.cloudx.adapter.mintegral;

import android.content.Context;
import android.os.Bundle;
import com.mbridge.msdk.out.BannerAdListener;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBridgeIds;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdViewAdapter;
import io.cloudx.sdk.adapter.CloudXAdViewAdapterListener;
import io.cloudx.sdk.adapter.CloudXAdViewSize;
import io.cloudx.sdk.adapter.CloudXAdapterErrorListener;
import io.cloudx.sdk.adapter.CloudXAdapterLoadParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MintegralAdViewAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001'B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, d2 = {"Lio/cloudx/adapter/mintegral/MintegralAdViewAdapter;", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapter;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "serverExtras", "", "adm", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "adViewSize", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "<init>", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXAdViewSize;Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;Lio/cloudx/sdk/CloudXLogger;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "destroy", "()V", "a", "Landroid/content/Context;", "b", "Landroid/os/Bundle;", "c", "Ljava/lang/String;", "d", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "e", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "f", "Lio/cloudx/sdk/CloudXLogger;", "Lcom/mbridge/msdk/out/MBBannerView;", "g", "Lcom/mbridge/msdk/out/MBBannerView;", "bannerView", "MintegralBannerAdListener", "adapter-mintegral_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MintegralAdViewAdapter implements CloudXAdViewAdapter {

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
    public final CloudXAdViewSize adViewSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public CloudXAdViewAdapterListener listener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public MBBannerView bannerView;

    /* JADX INFO: compiled from: MintegralAdViewAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lio/cloudx/adapter/mintegral/MintegralAdViewAdapter$MintegralBannerAdListener;", "Lcom/mbridge/msdk/out/BannerAdListener;", "", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "<init>", "(Lio/cloudx/adapter/mintegral/MintegralAdViewAdapter;Ljava/lang/String;)V", "Lcom/mbridge/msdk/out/MBridgeIds;", "ids", "", "onLoadSuccessed", "(Lcom/mbridge/msdk/out/MBridgeIds;)V", "errorMessage", "onLoadFailed", "(Lcom/mbridge/msdk/out/MBridgeIds;Ljava/lang/String;)V", "onLogImpression", "onClick", "onLeaveApp", "showFullScreen", "closeFullScreen", "onCloseBanner", "a", "Ljava/lang/String;", "adapter-mintegral_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMintegralAdViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MintegralAdViewAdapter.kt\nio/cloudx/adapter/mintegral/MintegralAdViewAdapter$MintegralBannerAdListener\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,185:1\n1#2:186\n*E\n"})
    public final class MintegralBannerAdListener implements BannerAdListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String placementId;
        public final /* synthetic */ MintegralAdViewAdapter b;

        public MintegralBannerAdListener(@NotNull MintegralAdViewAdapter mintegralAdViewAdapter, String placementId) {
            Intrinsics.checkNotNullParameter(placementId, "placementId");
            this.b = mintegralAdViewAdapter;
            this.placementId = placementId;
        }

        public void closeFullScreen(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Banner ad closed fullscreen for Mintegral placement: " + this.placementId, null, 2, null);
        }

        public void onClick(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Banner ad clicked for Mintegral placement: " + this.placementId, null, 2, null);
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener = this.b.listener;
            if (cloudXAdViewAdapterListener != null) {
                CloudXAdViewAdapterListener.DefaultImpls.onAdClicked$default(cloudXAdViewAdapterListener, null, 1, null);
            }
        }

        public void onCloseBanner(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Banner ad close button clicked for Mintegral placement: " + this.placementId, null, 2, null);
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener = this.b.listener;
            if (cloudXAdViewAdapterListener != null) {
                CloudXAdViewAdapterListener.DefaultImpls.onAdHidden$default(cloudXAdViewAdapterListener, null, 1, null);
            }
        }

        public void onLeaveApp(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Banner ad left application for Mintegral placement: " + this.placementId, null, 2, null);
        }

        public void onLoadFailed(@Nullable MBridgeIds ids, @Nullable String errorMessage) {
            CloudXLogger.DefaultImpls.e$default(this.b.logger, "Banner ad failed to load for Mintegral placement " + this.placementId + ": " + errorMessage, null, 2, null);
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener = this.b.listener;
            if (cloudXAdViewAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener, MintegralUtilsKt.toMintegralError(errorMessage), null, 2, null);
            }
        }

        public void onLoadSuccessed(@Nullable MBridgeIds ids) {
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener;
            MBBannerView mBBannerView = this.b.bannerView;
            String creativeIdWithUnitId = mBBannerView != null ? mBBannerView.getCreativeIdWithUnitId() : null;
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Banner ad loaded for Mintegral placement: " + this.placementId + ", creativeId: " + creativeIdWithUnitId, null, 2, null);
            MBBannerView mBBannerView2 = this.b.bannerView;
            if (mBBannerView2 == null || (cloudXAdViewAdapterListener = this.b.listener) == null) {
                return;
            }
            CloudXAdViewAdapterListener.DefaultImpls.onAdLoaded$default(cloudXAdViewAdapterListener, mBBannerView2, null, 2, null);
        }

        public void onLogImpression(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Banner ad impression for Mintegral placement: " + this.placementId, null, 2, null);
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener = this.b.listener;
            if (cloudXAdViewAdapterListener != null) {
                CloudXAdViewAdapterListener.DefaultImpls.onAdDisplayed$default(cloudXAdViewAdapterListener, null, 1, null);
            }
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener2 = this.b.listener;
            if (cloudXAdViewAdapterListener2 != null) {
                CloudXAdViewAdapterListener.DefaultImpls.onAdImpression$default(cloudXAdViewAdapterListener2, null, 1, null);
            }
        }

        public void showFullScreen(@Nullable MBridgeIds ids) {
            CloudXLogger.DefaultImpls.d$default(this.b.logger, "Banner ad expanded to fullscreen for Mintegral placement: " + this.placementId, null, 2, null);
        }
    }

    public MintegralAdViewAdapter(@NotNull Context context, @NotNull Bundle serverExtras, @NotNull String adm, @NotNull CloudXAdViewSize adViewSize, @Nullable CloudXAdViewAdapterListener cloudXAdViewAdapterListener, @NotNull CloudXLogger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(adViewSize, "adViewSize");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.context = context;
        this.serverExtras = serverExtras;
        this.adm = adm;
        this.adViewSize = adViewSize;
        this.listener = cloudXAdViewAdapterListener;
        this.logger = logger;
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        String mintegralPlacementId = MintegralUtilsKt.getMintegralPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying banner ad for Mintegral placement: " + mintegralPlacementId, null, 2, null);
        MBBannerView mBBannerView = this.bannerView;
        if (mBBannerView != null) {
            mBBannerView.release();
        }
        this.bannerView = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdViewAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        BannerSize bannerSize;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!MintegralAdapterInitializerKt.isMintegralSdkInitialized()) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Mintegral SDK not initialized", null, 2, null);
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener = this.listener;
            if (cloudXAdViewAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED(), "Mintegral SDK not initialized", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        String mintegralPlacementId = MintegralUtilsKt.getMintegralPlacementId(this.serverExtras);
        String mintegralAdUnitId = MintegralUtilsKt.getMintegralAdUnitId(this.serverExtras);
        if (mintegralPlacementId == null || mintegralPlacementId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Mintegral placement ID is null or empty", null, 2, null);
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener2 = this.listener;
            if (cloudXAdViewAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Mintegral placement ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        if (mintegralAdUnitId == null || mintegralAdUnitId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Mintegral ad unit ID is null or empty", null, 2, null);
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener3 = this.listener;
            if (cloudXAdViewAdapterListener3 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener3, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Mintegral ad unit ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        if (this.adm.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Mintegral bid token (adm) is empty", null, 2, null);
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener4 = this.listener;
            if (cloudXAdViewAdapterListener4 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener4, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Mintegral bid token (adm) is empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading banner ad for Mintegral placement: " + mintegralPlacementId + ", adUnit: " + mintegralAdUnitId, null, 2, null);
        CloudXAdViewSize cloudXAdViewSize = this.adViewSize;
        CloudXAdViewSize.Companion companion = CloudXAdViewSize.INSTANCE;
        if (Intrinsics.areEqual(cloudXAdViewSize, companion.getStandard())) {
            bannerSize = new BannerSize(4, this.adViewSize.getW(), this.adViewSize.getH());
        } else {
            bannerSize = Intrinsics.areEqual(cloudXAdViewSize, companion.getMREC()) ? new BannerSize(2, this.adViewSize.getW(), this.adViewSize.getH()) : new BannerSize(5, this.adViewSize.getW(), this.adViewSize.getH());
        }
        MBBannerView mBBannerView = new MBBannerView(this.context);
        this.bannerView = mBBannerView;
        mBBannerView.init(bannerSize, mintegralPlacementId, mintegralAdUnitId);
        mBBannerView.setRefreshTime(0);
        mBBannerView.setAllowShowCloseBtn(false);
        mBBannerView.setBannerAdListener(new MintegralBannerAdListener(this, mintegralPlacementId));
        CloudXLogger.DefaultImpls.d$default(this.logger, "Starting to load banner ad from bid for Mintegral placement: " + mintegralPlacementId, null, 2, null);
        mBBannerView.loadFromBid(this.adm);
    }
}
