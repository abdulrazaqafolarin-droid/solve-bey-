package io.cloudx.adapter.vungle;

import android.content.Context;
import android.os.Bundle;
import com.vungle.ads.BannerAdListener;
import com.vungle.ads.BaseAd;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleBannerView;
import com.vungle.ads.VungleError;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VungleAdViewAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0018\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lio/cloudx/adapter/vungle/VungleAdViewAdapter;", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapter;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "serverExtras", "", "adm", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "adViewSize", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "<init>", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXAdViewSize;Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;Lio/cloudx/sdk/CloudXLogger;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "destroy", "()V", "vunglePlacementId", "io/cloudx/adapter/vungle/VungleAdViewAdapter$createAdListener$1", "a", "(Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;)Lio/cloudx/adapter/vungle/VungleAdViewAdapter$createAdListener$1;", "Landroid/content/Context;", "b", "Landroid/os/Bundle;", "c", "Ljava/lang/String;", "d", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "e", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "f", "Lio/cloudx/sdk/CloudXLogger;", "Lcom/vungle/ads/VungleBannerView;", "g", "Lcom/vungle/ads/VungleBannerView;", "bannerView", "adapter-vungle_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VungleAdViewAdapter implements CloudXAdViewAdapter {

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
    public VungleBannerView bannerView;

    public VungleAdViewAdapter(@NotNull Context context, @NotNull Bundle serverExtras, @NotNull String adm, @NotNull CloudXAdViewSize adViewSize, @Nullable CloudXAdViewAdapterListener cloudXAdViewAdapterListener, @NotNull CloudXLogger logger) {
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

    /* JADX WARN: Type inference failed for: r0v0, types: [io.cloudx.adapter.vungle.VungleAdViewAdapter$createAdListener$1] */
    public final VungleAdViewAdapter$createAdListener$1 a(final String vunglePlacementId, final CloudXAdViewAdapterListener listener) {
        return new BannerAdListener() { // from class: io.cloudx.adapter.vungle.VungleAdViewAdapter$createAdListener$1
            @Override // com.vungle.ads.BaseAdListener
            public void onAdClicked(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad clicked for Vungle placement: " + vunglePlacementId, null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener = listener;
                if (cloudXAdViewAdapterListener != null) {
                    CloudXAdViewAdapterListener.DefaultImpls.onAdClicked$default(cloudXAdViewAdapterListener, null, 1, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdEnd(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad ended for Vungle placement: " + vunglePlacementId, null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener = listener;
                if (cloudXAdViewAdapterListener != null) {
                    CloudXAdViewAdapterListener.DefaultImpls.onAdHidden$default(cloudXAdViewAdapterListener, null, 1, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdFailedToLoad(BaseAd baseAd, VungleError adError) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                Intrinsics.checkNotNullParameter(adError, "adError");
                CloudXLogger.DefaultImpls.e$default(this.a.logger, "Banner ad failed to load for Vungle placement " + vunglePlacementId + " with error: " + adError.getErrorMessage() + " (" + adError.getCode() + ')', null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener = listener;
                if (cloudXAdViewAdapterListener != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener, VungleUtilsKt.convertToCloudXError$default(adError, false, 1, null), null, 2, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdFailedToPlay(BaseAd baseAd, VungleError adError) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                Intrinsics.checkNotNullParameter(adError, "adError");
                CloudXLogger.DefaultImpls.e$default(this.a.logger, "Banner ad failed to play for Vungle placement " + vunglePlacementId + " with error: " + adError.getErrorMessage() + " (" + adError.getCode() + ')', null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener = listener;
                if (cloudXAdViewAdapterListener != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener, VungleUtilsKt.convertToCloudXError(adError, true), null, 2, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdImpression(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad impression logged for Vungle placement: " + vunglePlacementId, null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener = listener;
                if (cloudXAdViewAdapterListener != null) {
                    CloudXAdViewAdapterListener.DefaultImpls.onAdDisplayed$default(cloudXAdViewAdapterListener, null, 1, null);
                }
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener2 = listener;
                if (cloudXAdViewAdapterListener2 != null) {
                    CloudXAdViewAdapterListener.DefaultImpls.onAdImpression$default(cloudXAdViewAdapterListener2, null, 1, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdLeftApplication(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad left application for Vungle placement: " + vunglePlacementId, null, 2, null);
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdLoaded(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad loaded for Vungle placement: " + vunglePlacementId, null, 2, null);
                VungleBannerView vungleBannerView = this.a.bannerView;
                if (vungleBannerView != null) {
                    vungleBannerView.setGravity(17);
                    CloudXAdViewAdapterListener cloudXAdViewAdapterListener = listener;
                    if (cloudXAdViewAdapterListener != null) {
                        CloudXAdViewAdapterListener.DefaultImpls.onAdLoaded$default(cloudXAdViewAdapterListener, vungleBannerView, null, 2, null);
                        return;
                    }
                    return;
                }
                String str = "Vungle onAdLoaded fired but bannerView was null (placement: " + vunglePlacementId + ')';
                CloudXLogger.DefaultImpls.e$default(this.a.logger, str, null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener2 = listener;
                if (cloudXAdViewAdapterListener2 != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_LOAD_STATE(), str, null, 2, null), null, 2, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdStart(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad started for Vungle placement: " + vunglePlacementId, null, 2, null);
            }
        };
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        String vunglePlacementId = VungleUtilsKt.getVunglePlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying banner ad for Vungle placement: " + vunglePlacementId, null, 2, null);
        VungleBannerView vungleBannerView = this.bannerView;
        if (vungleBannerView != null) {
            vungleBannerView.setAdListener(null);
            vungleBannerView.finishAd();
        }
        this.bannerView = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdViewAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!VungleAds.INSTANCE.isInitialized()) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Vungle SDK not initialized", null, 2, null);
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener = this.listener;
            if (cloudXAdViewAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED(), "Vungle SDK not initialized", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        String vunglePlacementId = VungleUtilsKt.getVunglePlacementId(this.serverExtras);
        if (vunglePlacementId == null || vunglePlacementId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Vungle placement ID is null or empty", null, 2, null);
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener2 = this.listener;
            if (cloudXAdViewAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Vungle placement ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading banner ad for Vungle placement: " + vunglePlacementId, null, 2, null);
        CloudXAdViewSize cloudXAdViewSize = this.adViewSize;
        CloudXAdViewSize.Companion companion = CloudXAdViewSize.INSTANCE;
        VungleAdSize vungleAdSize = (!Intrinsics.areEqual(cloudXAdViewSize, companion.getStandard()) && Intrinsics.areEqual(cloudXAdViewSize, companion.getMREC())) ? VungleAdSize.MREC : VungleAdSize.BANNER;
        VungleBannerView vungleBannerView = new VungleBannerView(this.context, vunglePlacementId, vungleAdSize);
        this.bannerView = vungleBannerView;
        vungleBannerView.setAdListener(a(vunglePlacementId, this.listener));
        CloudXLogger.DefaultImpls.d$default(this.logger, "Starting to load banner ad for Vungle placement: " + vunglePlacementId, null, 2, null);
        vungleBannerView.load(this.adm);
    }
}
