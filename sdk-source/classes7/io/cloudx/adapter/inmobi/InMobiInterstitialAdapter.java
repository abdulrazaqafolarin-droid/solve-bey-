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
import io.cloudx.sdk.adapter.CloudXAdapterErrorListener;
import io.cloudx.sdk.adapter.CloudXAdapterLoadParams;
import io.cloudx.sdk.adapter.CloudXAdapterShowParams;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapter;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapterListener;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InMobiInterstitialAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u001e\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010%R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lio/cloudx/adapter/inmobi/InMobiInterstitialAdapter;", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapter;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "serverExtras", "", "adm", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdkVersion", "<init>", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;Lio/cloudx/sdk/CloudXLogger;Ljava/lang/String;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;", "show", "(Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;)V", "", "isAdReady", "()Z", "destroy", "()V", "", "inMobiPlacementId", "io/cloudx/adapter/inmobi/InMobiInterstitialAdapter$createAdListener$1", "a", "(JLio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;)Lio/cloudx/adapter/inmobi/InMobiInterstitialAdapter$createAdListener$1;", "Landroid/content/Context;", "b", "Landroid/os/Bundle;", "c", "Ljava/lang/String;", "d", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "e", "Lio/cloudx/sdk/CloudXLogger;", "f", "Lcom/inmobi/ads/InMobiInterstitial;", "g", "Lcom/inmobi/ads/InMobiInterstitial;", "interstitialAd", "adapter-inmobi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InMobiInterstitialAdapter implements CloudXInterstitialAdapter {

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
    @NotNull
    public final String sdkVersion;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public InMobiInterstitial interstitialAd;

    public InMobiInterstitialAdapter(@NotNull Context context, @NotNull Bundle serverExtras, @NotNull String adm, @Nullable CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener, @NotNull CloudXLogger logger, @NotNull String sdkVersion) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        this.context = context;
        this.serverExtras = serverExtras;
        this.adm = adm;
        this.listener = cloudXInterstitialAdapterListener;
        this.logger = logger;
        this.sdkVersion = sdkVersion;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.cloudx.adapter.inmobi.InMobiInterstitialAdapter$createAdListener$1] */
    public final InMobiInterstitialAdapter$createAdListener$1 a(final long inMobiPlacementId, final CloudXInterstitialAdapterListener listener) {
        return new InterstitialAdEventListener() { // from class: io.cloudx.adapter.inmobi.InMobiInterstitialAdapter$createAdListener$1
            public /* bridge */ /* synthetic */ void onAdClicked(Object obj, Map map) {
                onAdClicked((InMobiInterstitial) obj, (Map<Object, ? extends Object>) map);
            }

            public void onAdDismissed(InMobiInterstitial ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad dismissed for InMobi placement: " + inMobiPlacementId, null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXInterstitialAdapterListener.DefaultImpls.onAdHidden$default(cloudXInterstitialAdapterListener, null, 1, null);
                }
            }

            public void onAdDisplayFailed(InMobiInterstitial ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.e$default(this.a.logger, "Interstitial ad failed to display for InMobi placement: " + inMobiPlacementId, null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_DISPLAY_FAILED(), "Interstitial ad failed to display", null, 2, null), null, 2, null);
                }
            }

            public void onAdDisplayed(InMobiInterstitial ad, AdMetaInfo info) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(info, "info");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad displayed for InMobi placement: " + inMobiPlacementId, null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXInterstitialAdapterListener.DefaultImpls.onAdDisplayed$default(cloudXInterstitialAdapterListener, null, 1, null);
                }
            }

            public void onAdFetchFailed(InMobiInterstitial ad, InMobiAdRequestStatus status) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(status, "status");
                CloudXLogger.DefaultImpls.e$default(this.a.logger, "Interstitial ad fetch failed for InMobi placement " + inMobiPlacementId + ": " + status.getMessage(), null, 2, null);
            }

            public void onAdWillDisplay(InMobiInterstitial ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad will display for InMobi placement: " + inMobiPlacementId, null, 2, null);
            }

            public void onRewardsUnlocked(InMobiInterstitial ad, Map<Object, ? extends Object> rewards) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.w$default(this.a.logger, "Unexpected reward on interstitial ad (not supported): " + rewards, null, 2, null);
            }

            public void onUserLeftApplication(InMobiInterstitial ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad, user left application for InMobi placement: " + inMobiPlacementId, null, 2, null);
            }

            public void onAdClicked(InMobiInterstitial ad, Map<Object, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad clicked for InMobi placement: " + inMobiPlacementId, null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXInterstitialAdapterListener.DefaultImpls.onAdClicked$default(cloudXInterstitialAdapterListener, null, 1, null);
                }
            }

            public void onAdFetchSuccessful(InMobiInterstitial ad, AdMetaInfo info) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(info, "info");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad fetch successful for InMobi placement: " + inMobiPlacementId, null, 2, null);
            }

            public void onAdImpression(InMobiInterstitial ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad impression logged for InMobi placement: " + inMobiPlacementId, null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXInterstitialAdapterListener.DefaultImpls.onAdImpression$default(cloudXInterstitialAdapterListener, null, 1, null);
                }
            }

            public void onAdLoadFailed(InMobiInterstitial ad, InMobiAdRequestStatus status) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(status, "status");
                CloudXLogger.DefaultImpls.e$default(this.a.logger, "Interstitial ad failed to load for InMobi placement " + inMobiPlacementId + " with error: " + status.getMessage() + " (" + status.getStatusCode() + ')', null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, InMobiUtilsKt.convertToCloudXError(status), null, 2, null);
                }
            }

            public void onAdLoadSucceeded(InMobiInterstitial ad, AdMetaInfo info) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(info, "info");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad loaded successfully for InMobi placement: " + inMobiPlacementId, null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXInterstitialAdapterListener.DefaultImpls.onAdLoaded$default(cloudXInterstitialAdapterListener, null, 1, null);
                }
            }
        };
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        Long inMobiPlacementId = InMobiUtilsKt.getInMobiPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying interstitial ad for InMobi placement: " + inMobiPlacementId, null, 2, null);
        this.interstitialAd = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public boolean isAdReady() {
        InMobiInterstitial inMobiInterstitial = this.interstitialAd;
        return inMobiInterstitial != null && inMobiInterstitial.isReady();
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!InMobiSdk.isSDKInitialized()) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "InMobi SDK not initialized", null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.listener;
            if (cloudXInterstitialAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED(), "InMobi SDK not initialized", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        Long inMobiPlacementId = InMobiUtilsKt.getInMobiPlacementId(this.serverExtras);
        if (inMobiPlacementId == null || inMobiPlacementId.longValue() <= 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "InMobi placement ID is null or invalid", null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener2 = this.listener;
            if (cloudXInterstitialAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "InMobi placement ID is null or invalid", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading interstitial ad for InMobi placement: " + inMobiPlacementId, null, 2, null);
        InMobiInterstitial inMobiInterstitial = new InMobiInterstitial(this.context, inMobiPlacementId.longValue(), a(inMobiPlacementId.longValue(), this.listener));
        this.interstitialAd = inMobiInterstitial;
        inMobiInterstitial.setExtras(InMobiUtilsKt.getInMobiExtras(this.sdkVersion));
        byte[] bytes = this.adm.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        inMobiInterstitial.load(bytes);
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public void show(@NotNull CloudXAdapterShowParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Long inMobiPlacementId = InMobiUtilsKt.getInMobiPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Attempting to show interstitial ad for InMobi placement: " + inMobiPlacementId, null, 2, null);
        InMobiInterstitial inMobiInterstitial = this.interstitialAd;
        if (inMobiInterstitial != null && inMobiInterstitial.isReady()) {
            CloudXLogger.DefaultImpls.d$default(this.logger, "Showing interstitial ad for InMobi placement: " + inMobiPlacementId, null, 2, null);
            inMobiInterstitial.show();
            return;
        }
        CloudXLogger.DefaultImpls.w$default(this.logger, "Interstitial ad not ready to show for InMobi placement: " + inMobiPlacementId, null, 2, null);
        CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.listener;
        if (cloudXInterstitialAdapterListener != null) {
            CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_AD_NOT_READY(), "Interstitial ad is not loaded or ready to play", null, 2, null), null, 2, null);
        }
    }
}
