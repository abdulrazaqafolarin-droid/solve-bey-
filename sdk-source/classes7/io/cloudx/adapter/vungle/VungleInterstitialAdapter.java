package io.cloudx.adapter.vungle;

import android.content.Context;
import android.os.Bundle;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BaseAd;
import com.vungle.ads.InterstitialAd;
import com.vungle.ads.InterstitialAdListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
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

/* JADX INFO: compiled from: VungleInterstitialAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000U\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u001c\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lio/cloudx/adapter/vungle/VungleInterstitialAdapter;", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapter;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "serverExtras", "", "adm", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "<init>", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;Lio/cloudx/sdk/CloudXLogger;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;", "show", "(Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;)V", "", "isAdReady", "()Z", "destroy", "()V", "vunglePlacementId", "io/cloudx/adapter/vungle/VungleInterstitialAdapter$createAdListener$1", "a", "(Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;)Lio/cloudx/adapter/vungle/VungleInterstitialAdapter$createAdListener$1;", "Landroid/content/Context;", "b", "Landroid/os/Bundle;", "c", "Ljava/lang/String;", "d", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "e", "Lio/cloudx/sdk/CloudXLogger;", "Lcom/vungle/ads/InterstitialAd;", "f", "Lcom/vungle/ads/InterstitialAd;", "interstitialAd", "adapter-vungle_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VungleInterstitialAdapter implements CloudXInterstitialAdapter {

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
    public InterstitialAd interstitialAd;

    public VungleInterstitialAdapter(@NotNull Context context, @NotNull Bundle serverExtras, @NotNull String adm, @Nullable CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener, @NotNull CloudXLogger logger) {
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

    /* JADX WARN: Type inference failed for: r0v0, types: [io.cloudx.adapter.vungle.VungleInterstitialAdapter$createAdListener$1] */
    public final VungleInterstitialAdapter$createAdListener$1 a(final String vunglePlacementId, final CloudXInterstitialAdapterListener listener) {
        return new InterstitialAdListener() { // from class: io.cloudx.adapter.vungle.VungleInterstitialAdapter$createAdListener$1
            @Override // com.vungle.ads.BaseAdListener
            public void onAdClicked(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad clicked for Vungle placement: " + vunglePlacementId, null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXInterstitialAdapterListener.DefaultImpls.onAdClicked$default(cloudXInterstitialAdapterListener, null, 1, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdEnd(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad hidden for Vungle placement: " + vunglePlacementId, null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXInterstitialAdapterListener.DefaultImpls.onAdHidden$default(cloudXInterstitialAdapterListener, null, 1, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdFailedToLoad(BaseAd baseAd, VungleError adError) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                Intrinsics.checkNotNullParameter(adError, "adError");
                CloudXLogger.DefaultImpls.e$default(this.a.logger, "Interstitial ad failed to load for Vungle placement " + vunglePlacementId + " with error: " + adError.getErrorMessage() + " (" + adError.getCode() + ')', null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, VungleUtilsKt.convertToCloudXError$default(adError, false, 1, null), null, 2, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdFailedToPlay(BaseAd baseAd, VungleError adError) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                Intrinsics.checkNotNullParameter(adError, "adError");
                CloudXLogger.DefaultImpls.e$default(this.a.logger, "Interstitial ad failed to play for Vungle placement " + vunglePlacementId + " with error: " + adError.getErrorMessage() + " (" + adError.getCode() + ')', null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, VungleUtilsKt.convertToCloudXError(adError, true), null, 2, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdImpression(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad impression logged for Vungle placement: " + vunglePlacementId, null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXInterstitialAdapterListener.DefaultImpls.onAdDisplayed$default(cloudXInterstitialAdapterListener, null, 1, null);
                }
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener2 = listener;
                if (cloudXInterstitialAdapterListener2 != null) {
                    CloudXInterstitialAdapterListener.DefaultImpls.onAdImpression$default(cloudXInterstitialAdapterListener2, null, 1, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdLeftApplication(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad left application for Vungle placement: " + vunglePlacementId, null, 2, null);
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdLoaded(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad loaded successfully for Vungle placement: " + vunglePlacementId, null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXInterstitialAdapterListener.DefaultImpls.onAdLoaded$default(cloudXInterstitialAdapterListener, null, 1, null);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdStart(BaseAd baseAd) {
                Intrinsics.checkNotNullParameter(baseAd, "baseAd");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad started for Vungle placement: " + vunglePlacementId, null, 2, null);
            }
        };
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        String vunglePlacementId = VungleUtilsKt.getVunglePlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying interstitial ad for Vungle placement: " + vunglePlacementId, null, 2, null);
        InterstitialAd interstitialAd = this.interstitialAd;
        if (interstitialAd != null) {
            interstitialAd.setAdListener(null);
        }
        this.interstitialAd = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public boolean isAdReady() {
        InterstitialAd interstitialAd = this.interstitialAd;
        return interstitialAd != null && interstitialAd.canPlayAd().booleanValue();
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!VungleAds.INSTANCE.isInitialized()) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Vungle SDK not initialized", null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.listener;
            if (cloudXInterstitialAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED(), "Vungle SDK not initialized", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        String vunglePlacementId = VungleUtilsKt.getVunglePlacementId(this.serverExtras);
        if (vunglePlacementId == null || vunglePlacementId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Vungle placement ID is null or empty", null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener2 = this.listener;
            if (cloudXInterstitialAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Vungle placement ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading interstitial ad for Vungle placement: " + vunglePlacementId, null, 2, null);
        InterstitialAd interstitialAd = new InterstitialAd(this.context, vunglePlacementId, new AdConfig());
        this.interstitialAd = interstitialAd;
        interstitialAd.setAdListener(a(vunglePlacementId, this.listener));
        interstitialAd.load(this.adm);
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public void show(@NotNull CloudXAdapterShowParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String vunglePlacementId = VungleUtilsKt.getVunglePlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Attempting to show interstitial ad for Vungle placement: " + vunglePlacementId, null, 2, null);
        InterstitialAd interstitialAd = this.interstitialAd;
        if (interstitialAd != null && interstitialAd.canPlayAd().booleanValue()) {
            CloudXLogger.DefaultImpls.d$default(this.logger, "Showing interstitial ad for Vungle placement: " + vunglePlacementId, null, 2, null);
            interstitialAd.play(params.getActivity());
            return;
        }
        CloudXLogger.DefaultImpls.w$default(this.logger, "Interstitial ad not ready to show for Vungle placement: " + vunglePlacementId, null, 2, null);
        CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.listener;
        if (cloudXInterstitialAdapterListener != null) {
            CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_AD_NOT_READY(), "Interstitial ad is not loaded or ready to play", null, 2, null), null, 2, null);
        }
    }
}
