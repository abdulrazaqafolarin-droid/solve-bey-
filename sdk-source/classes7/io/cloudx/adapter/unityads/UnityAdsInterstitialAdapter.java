package io.cloudx.adapter.unityads;

import android.os.Bundle;
import com.unity3d.ads.AdExpiredListener;
import com.unity3d.ads.InterstitialAd;
import com.unity3d.ads.InterstitialShowListener;
import com.unity3d.ads.LoadConfiguration;
import com.unity3d.ads.LoadListener;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.ShowConfiguration;
import com.unity3d.ads.ShowFinishState;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsError;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.cloudx.adapter.unityads.UnityAdsInterstitialAdapter;
import io.cloudx.sdk.CloudXError;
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

/* JADX INFO: compiled from: UnityAdsInterstitialAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lio/cloudx/adapter/unityads/UnityAdsInterstitialAdapter;", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapter;", "Landroid/os/Bundle;", "serverExtras", "", "adm", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdkVersion", "<init>", "(Landroid/os/Bundle;Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;Lio/cloudx/sdk/CloudXLogger;Ljava/lang/String;)V", "Lcom/unity3d/ads/MediationInfo;", "a", "()Lcom/unity3d/ads/MediationInfo;", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;", "show", "(Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;)V", "", "isAdReady", "()Z", "destroy", "()V", "Landroid/os/Bundle;", "b", "Ljava/lang/String;", "c", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "d", "Lio/cloudx/sdk/CloudXLogger;", "e", "Lcom/unity3d/ads/InterstitialAd;", "f", "Lcom/unity3d/ads/InterstitialAd;", "interstitialAd", "adapter-unityads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnityAdsInterstitialAdapter implements CloudXInterstitialAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Bundle serverExtras;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String adm;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public CloudXInterstitialAdapterListener listener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String sdkVersion;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public InterstitialAd interstitialAd;

    /* JADX INFO: renamed from: io.cloudx.adapter.unityads.UnityAdsInterstitialAdapter$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: UnityAdsInterstitialAdapter.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"io/cloudx/adapter/unityads/UnityAdsInterstitialAdapter$load$1", "Lcom/unity3d/ads/LoadListener;", "Lcom/unity3d/ads/InterstitialAd;", "onAdLoaded", "", "unityAd", MRAIDPresenter.ERROR, "Lcom/unity3d/ads/UnityAdsError;", "adapter-unityads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements LoadListener<InterstitialAd> {
        public final /* synthetic */ String b;

        public AnonymousClass1(String str) {
            this.b = str;
        }

        public static final void b(UnityAdsInterstitialAdapter unityAdsInterstitialAdapter, String str, InterstitialAd it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CloudXLogger.DefaultImpls.d$default(unityAdsInterstitialAdapter.logger, "Interstitial ad expired for Unity Ads placement: " + str, null, 2, null);
            unityAdsInterstitialAdapter.interstitialAd = null;
        }

        @Override // com.unity3d.ads.LoadListener
        public void onAdLoaded(InterstitialAd unityAd, UnityAdsError error) {
            CloudXError cloudXError$default;
            if (unityAd != null && error == null) {
                CloudXLogger.DefaultImpls.d$default(UnityAdsInterstitialAdapter.this.logger, "Interstitial ad loaded for Unity Ads placement: " + this.b, null, 2, null);
                UnityAdsInterstitialAdapter.this.interstitialAd = unityAd;
                final UnityAdsInterstitialAdapter unityAdsInterstitialAdapter = UnityAdsInterstitialAdapter.this;
                final String str = this.b;
                unityAd.setOnAdExpired(new AdExpiredListener() { // from class: x1.e
                    @Override // com.unity3d.ads.AdExpiredListener
                    public final void onAdExpired(Object obj) {
                        UnityAdsInterstitialAdapter.AnonymousClass1.b(unityAdsInterstitialAdapter, str, (InterstitialAd) obj);
                    }
                });
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = UnityAdsInterstitialAdapter.this.listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXInterstitialAdapterListener.DefaultImpls.onAdLoaded$default(cloudXInterstitialAdapterListener, null, 1, null);
                    return;
                }
                return;
            }
            CloudXLogger cloudXLogger = UnityAdsInterstitialAdapter.this.logger;
            StringBuilder sb = new StringBuilder();
            sb.append("Interstitial ad failed to load for Unity Ads placement ");
            sb.append(this.b);
            sb.append(": ");
            sb.append(error != null ? error.getMessage() : null);
            CloudXLogger.DefaultImpls.e$default(cloudXLogger, sb.toString(), null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener2 = UnityAdsInterstitialAdapter.this.listener;
            if (cloudXInterstitialAdapterListener2 != null) {
                if (error == null || (cloudXError$default = UnityAdsUtilsKt.toCloudXError(error)) == null) {
                    cloudXError$default = CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR(), "[Unity Ads] Unknown load error", null, 2, null);
                }
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener2, cloudXError$default, null, 2, null);
            }
        }
    }

    public UnityAdsInterstitialAdapter(@NotNull Bundle serverExtras, @NotNull String adm, @Nullable CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener, @NotNull CloudXLogger logger, @NotNull String sdkVersion) {
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        this.serverExtras = serverExtras;
        this.adm = adm;
        this.listener = cloudXInterstitialAdapterListener;
        this.logger = logger;
        this.sdkVersion = sdkVersion;
    }

    private final MediationInfo a() {
        return new MediationInfo("cloudx", this.sdkVersion, "3.2.0");
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying interstitial ad", null, 2, null);
        this.interstitialAd = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public boolean isAdReady() {
        return this.interstitialAd != null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!UnityAds.isInitialized()) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Unity Ads SDK not initialized", null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.listener;
            if (cloudXInterstitialAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED(), "Unity Ads SDK not initialized", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        String unityAdsPlacementId = UnityAdsUtilsKt.getUnityAdsPlacementId(this.serverExtras);
        if (unityAdsPlacementId == null || unityAdsPlacementId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Unity Ads placement ID is null or empty", null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener2 = this.listener;
            if (cloudXInterstitialAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Unity Ads placement ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading interstitial ad for Unity Ads placement: " + unityAdsPlacementId, null, 2, null);
        InterstitialAd.INSTANCE.load(new LoadConfiguration.Builder(unityAdsPlacementId).withAdMarkup(this.adm).withMediationInfo(a()).build(), new AnonymousClass1(unityAdsPlacementId));
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public void show(@NotNull CloudXAdapterShowParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterstitialAd interstitialAd = this.interstitialAd;
        if (interstitialAd != null) {
            CloudXLogger.DefaultImpls.d$default(this.logger, "Showing interstitial ad", null, 2, null);
            interstitialAd.show(params.getActivity(), new ShowConfiguration.Builder().build(), new InterstitialShowListener() { // from class: io.cloudx.adapter.unityads.UnityAdsInterstitialAdapter.show.1
                @Override // com.unity3d.ads.ShowListener
                public void onClicked(InterstitialAd unityAd) {
                    Intrinsics.checkNotNullParameter(unityAd, "unityAd");
                    CloudXLogger.DefaultImpls.d$default(UnityAdsInterstitialAdapter.this.logger, "Interstitial ad clicked", null, 2, null);
                    CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = UnityAdsInterstitialAdapter.this.listener;
                    if (cloudXInterstitialAdapterListener != null) {
                        CloudXInterstitialAdapterListener.DefaultImpls.onAdClicked$default(cloudXInterstitialAdapterListener, null, 1, null);
                    }
                }

                @Override // com.unity3d.ads.ShowListener
                public void onCompleted(InterstitialAd unityAd, ShowFinishState state) {
                    Intrinsics.checkNotNullParameter(unityAd, "unityAd");
                    Intrinsics.checkNotNullParameter(state, "state");
                    CloudXLogger.DefaultImpls.d$default(UnityAdsInterstitialAdapter.this.logger, "Interstitial ad hidden, state: " + state, null, 2, null);
                    CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = UnityAdsInterstitialAdapter.this.listener;
                    if (cloudXInterstitialAdapterListener != null) {
                        CloudXInterstitialAdapterListener.DefaultImpls.onAdHidden$default(cloudXInterstitialAdapterListener, null, 1, null);
                    }
                }

                @Override // com.unity3d.ads.ShowListener
                public void onFailed(InterstitialAd unityAd, UnityAdsError error) {
                    Intrinsics.checkNotNullParameter(unityAd, "unityAd");
                    Intrinsics.checkNotNullParameter(error, "error");
                    CloudXLogger.DefaultImpls.e$default(UnityAdsInterstitialAdapter.this.logger, "Interstitial ad failed to show: " + error.getMessage(), null, 2, null);
                    CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = UnityAdsInterstitialAdapter.this.listener;
                    if (cloudXInterstitialAdapterListener != null) {
                        CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, UnityAdsUtilsKt.toCloudXError(error), null, 2, null);
                    }
                }

                @Override // com.unity3d.ads.ShowListener
                public void onStarted(InterstitialAd unityAd) {
                    Intrinsics.checkNotNullParameter(unityAd, "unityAd");
                    CloudXLogger.DefaultImpls.d$default(UnityAdsInterstitialAdapter.this.logger, "Interstitial ad shown", null, 2, null);
                    CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = UnityAdsInterstitialAdapter.this.listener;
                    if (cloudXInterstitialAdapterListener != null) {
                        CloudXInterstitialAdapterListener.DefaultImpls.onAdDisplayed$default(cloudXInterstitialAdapterListener, null, 1, null);
                    }
                    CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener2 = UnityAdsInterstitialAdapter.this.listener;
                    if (cloudXInterstitialAdapterListener2 != null) {
                        CloudXInterstitialAdapterListener.DefaultImpls.onAdImpression$default(cloudXInterstitialAdapterListener2, null, 1, null);
                    }
                }
            });
        } else {
            CloudXLogger.DefaultImpls.w$default(this.logger, "Interstitial ad not ready to show", null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.listener;
            if (cloudXInterstitialAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_AD_NOT_READY(), "Interstitial ad is not loaded or ready to play", null, 2, null), null, 2, null);
            }
        }
    }
}
