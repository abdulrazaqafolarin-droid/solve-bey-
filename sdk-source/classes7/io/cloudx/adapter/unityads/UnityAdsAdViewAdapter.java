package io.cloudx.adapter.unityads;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.unity3d.ads.AdExpiredListener;
import com.unity3d.ads.BannerAd;
import com.unity3d.ads.BannerConfiguration;
import com.unity3d.ads.BannerShowListener;
import com.unity3d.ads.BannerSize;
import com.unity3d.ads.LoadListener;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsError;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.adapter.unityads.UnityAdsAdViewAdapter;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdViewAdapter;
import io.cloudx.sdk.adapter.CloudXAdViewAdapterListener;
import io.cloudx.sdk.adapter.CloudXAdViewSize;
import io.cloudx.sdk.adapter.CloudXAdapterErrorListener;
import io.cloudx.sdk.adapter.CloudXAdapterLoadParams;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UnityAdsAdViewAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001bR\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lio/cloudx/adapter/unityads/UnityAdsAdViewAdapter;", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapter;", "Landroid/os/Bundle;", "serverExtras", "", "adm", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "adViewSize", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdkVersion", "<init>", "(Landroid/os/Bundle;Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXAdViewSize;Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;Lio/cloudx/sdk/CloudXLogger;Ljava/lang/String;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "destroy", "()V", "Lcom/unity3d/ads/MediationInfo;", "a", "()Lcom/unity3d/ads/MediationInfo;", "Landroid/os/Bundle;", "b", "Ljava/lang/String;", "c", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "d", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "e", "Lio/cloudx/sdk/CloudXLogger;", "f", "Landroid/os/Handler;", "g", "Landroid/os/Handler;", "mainHandler", "Ljava/util/concurrent/atomic/AtomicBoolean;", "h", "Ljava/util/concurrent/atomic/AtomicBoolean;", "destroyed", "Lcom/unity3d/ads/BannerAd;", "i", "Lcom/unity3d/ads/BannerAd;", "bannerAd", "adapter-unityads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnityAdsAdViewAdapter implements CloudXAdViewAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Bundle serverExtras;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String adm;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CloudXAdViewSize adViewSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public CloudXAdViewAdapterListener listener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String sdkVersion;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean destroyed;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public BannerAd bannerAd;

    /* JADX INFO: renamed from: io.cloudx.adapter.unityads.UnityAdsAdViewAdapter$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: UnityAdsAdViewAdapter.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"io/cloudx/adapter/unityads/UnityAdsAdViewAdapter$load$1", "Lcom/unity3d/ads/LoadListener;", "Lcom/unity3d/ads/BannerAd;", "onAdLoaded", "", "unityAd", MRAIDPresenter.ERROR, "Lcom/unity3d/ads/UnityAdsError;", "adapter-unityads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements LoadListener<BannerAd> {
        public final /* synthetic */ String b;

        public AnonymousClass1(String str) {
            this.b = str;
        }

        public static final void c(UnityAdsAdViewAdapter unityAdsAdViewAdapter, String str, BannerAd it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CloudXLogger.DefaultImpls.d$default(unityAdsAdViewAdapter.logger, "Banner ad expired for Unity Ads placement: " + str, null, 2, null);
            unityAdsAdViewAdapter.bannerAd = null;
        }

        public static final void d(UnityAdsAdViewAdapter unityAdsAdViewAdapter, BannerAd bannerAd) {
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener;
            if (unityAdsAdViewAdapter.destroyed.get() || unityAdsAdViewAdapter.bannerAd != bannerAd || (cloudXAdViewAdapterListener = unityAdsAdViewAdapter.listener) == null) {
                return;
            }
            CloudXAdViewAdapterListener.DefaultImpls.onAdLoaded$default(cloudXAdViewAdapterListener, bannerAd.getView(), null, 2, null);
        }

        @Override // com.unity3d.ads.LoadListener
        public void onAdLoaded(final BannerAd unityAd, UnityAdsError error) {
            CloudXError cloudXError$default;
            if (unityAd == null || error != null) {
                CloudXLogger cloudXLogger = UnityAdsAdViewAdapter.this.logger;
                StringBuilder sb = new StringBuilder();
                sb.append("Banner ad failed to load for Unity Ads placement ");
                sb.append(this.b);
                sb.append(": ");
                sb.append(error != null ? error.getMessage() : null);
                CloudXLogger.DefaultImpls.e$default(cloudXLogger, sb.toString(), null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener = UnityAdsAdViewAdapter.this.listener;
                if (cloudXAdViewAdapterListener != null) {
                    if (error == null || (cloudXError$default = UnityAdsUtilsKt.toCloudXError(error)) == null) {
                        cloudXError$default = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR(), "[Unity Ads] Unknown load error", null, 2, null);
                    }
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener, cloudXError$default, null, 2, null);
                    return;
                }
                return;
            }
            CloudXLogger.DefaultImpls.d$default(UnityAdsAdViewAdapter.this.logger, "Banner ad loaded for Unity Ads placement: " + this.b, null, 2, null);
            if (UnityAdsAdViewAdapter.this.destroyed.get()) {
                CloudXLogger.DefaultImpls.d$default(UnityAdsAdViewAdapter.this.logger, "Ignoring loaded banner after adapter destroy for Unity Ads placement: " + this.b, null, 2, null);
                return;
            }
            UnityAdsAdViewAdapter.this.bannerAd = unityAd;
            final UnityAdsAdViewAdapter unityAdsAdViewAdapter = UnityAdsAdViewAdapter.this;
            final String str = this.b;
            unityAd.setOnAdExpired(new AdExpiredListener() { // from class: x1.c
                @Override // com.unity3d.ads.AdExpiredListener
                public final void onAdExpired(Object obj) {
                    UnityAdsAdViewAdapter.AnonymousClass1.c(unityAdsAdViewAdapter, str, (BannerAd) obj);
                }
            });
            Handler handler = UnityAdsAdViewAdapter.this.mainHandler;
            final UnityAdsAdViewAdapter unityAdsAdViewAdapter2 = UnityAdsAdViewAdapter.this;
            handler.post(new Runnable() { // from class: x1.d
                @Override // java.lang.Runnable
                public final void run() {
                    UnityAdsAdViewAdapter.AnonymousClass1.d(unityAdsAdViewAdapter2, unityAd);
                }
            });
        }
    }

    public UnityAdsAdViewAdapter(@NotNull Bundle serverExtras, @NotNull String adm, @NotNull CloudXAdViewSize adViewSize, @Nullable CloudXAdViewAdapterListener cloudXAdViewAdapterListener, @NotNull CloudXLogger logger, @NotNull String sdkVersion) {
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(adViewSize, "adViewSize");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        this.serverExtras = serverExtras;
        this.adm = adm;
        this.adViewSize = adViewSize;
        this.listener = cloudXAdViewAdapterListener;
        this.logger = logger;
        this.sdkVersion = sdkVersion;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.destroyed = new AtomicBoolean(false);
    }

    public final MediationInfo a() {
        return new MediationInfo("cloudx", this.sdkVersion, "3.2.0");
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        String unityAdsPlacementId = UnityAdsUtilsKt.getUnityAdsPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying banner ad for Unity Ads placement: " + unityAdsPlacementId, null, 2, null);
        this.destroyed.set(true);
        this.bannerAd = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdViewAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        BannerSize bannerSize;
        Intrinsics.checkNotNullParameter(params, "params");
        this.destroyed.set(false);
        if (!UnityAds.isInitialized()) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Unity Ads SDK not initialized", null, 2, null);
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener = this.listener;
            if (cloudXAdViewAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED(), "Unity Ads SDK not initialized", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        final String unityAdsPlacementId = UnityAdsUtilsKt.getUnityAdsPlacementId(this.serverExtras);
        if (unityAdsPlacementId == null || unityAdsPlacementId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Unity Ads placement ID is null or empty", null, 2, null);
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener2 = this.listener;
            if (cloudXAdViewAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Unity Ads placement ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading banner ad for Unity Ads placement: " + unityAdsPlacementId, null, 2, null);
        CloudXAdViewSize cloudXAdViewSize = this.adViewSize;
        CloudXAdViewSize.Companion companion = CloudXAdViewSize.INSTANCE;
        if (Intrinsics.areEqual(cloudXAdViewSize, companion.getStandard())) {
            bannerSize = new BannerSize(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50);
        } else {
            bannerSize = Intrinsics.areEqual(cloudXAdViewSize, companion.getMREC()) ? new BannerSize(300, 250) : new BannerSize(this.adViewSize.getW(), this.adViewSize.getH());
        }
        BannerAd.INSTANCE.load(new BannerConfiguration.Builder(unityAdsPlacementId, bannerSize, new BannerShowListener() { // from class: io.cloudx.adapter.unityads.UnityAdsAdViewAdapter$load$bannerShowListener$1
            @Override // com.unity3d.ads.BannerShowListener
            public void onClicked(BannerAd bannerAd) {
                Intrinsics.checkNotNullParameter(bannerAd, "bannerAd");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad clicked for Unity Ads placement: " + unityAdsPlacementId, null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener3 = this.a.listener;
                if (cloudXAdViewAdapterListener3 != null) {
                    CloudXAdViewAdapterListener.DefaultImpls.onAdClicked$default(cloudXAdViewAdapterListener3, null, 1, null);
                }
            }

            @Override // com.unity3d.ads.BannerShowListener
            public void onFailedToShow(BannerAd bannerAd, UnityAdsError error) {
                Intrinsics.checkNotNullParameter(bannerAd, "bannerAd");
                Intrinsics.checkNotNullParameter(error, "error");
                CloudXLogger.DefaultImpls.e$default(this.a.logger, "Banner ad failed to show for Unity Ads placement " + unityAdsPlacementId + ": " + error.getMessage(), null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener3 = this.a.listener;
                if (cloudXAdViewAdapterListener3 != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener3, UnityAdsUtilsKt.toCloudXError(error), null, 2, null);
                }
            }

            @Override // com.unity3d.ads.BannerShowListener
            public void onImpression(BannerAd bannerAd) {
                Intrinsics.checkNotNullParameter(bannerAd, "bannerAd");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad shown for Unity Ads placement: " + unityAdsPlacementId, null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener3 = this.a.listener;
                if (cloudXAdViewAdapterListener3 != null) {
                    CloudXAdViewAdapterListener.DefaultImpls.onAdDisplayed$default(cloudXAdViewAdapterListener3, null, 1, null);
                }
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener4 = this.a.listener;
                if (cloudXAdViewAdapterListener4 != null) {
                    CloudXAdViewAdapterListener.DefaultImpls.onAdImpression$default(cloudXAdViewAdapterListener4, null, 1, null);
                }
            }
        }).withAdMarkup(this.adm).withMediationInfo(a()).build(), new AnonymousClass1(unityAdsPlacementId));
    }
}
