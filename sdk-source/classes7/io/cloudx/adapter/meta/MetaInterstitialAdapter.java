package io.cloudx.adapter.meta;

import android.content.Context;
import android.os.Bundle;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdExtendedListener;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterErrorListener;
import io.cloudx.sdk.adapter.CloudXAdapterLoadParams;
import io.cloudx.sdk.adapter.CloudXAdapterShowParams;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapter;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapterListener;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MetaInterstitialAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u001c\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010.\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lio/cloudx/adapter/meta/MetaInterstitialAdapter;", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapter;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "serverExtras", "", "adm", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "<init>", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;Lio/cloudx/sdk/CloudXLogger;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;", "show", "(Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;)V", "", "isAdReady", "()Z", "destroy", "()V", "metaPlacementId", "io/cloudx/adapter/meta/MetaInterstitialAdapter$createAdListener$1", "b", "(Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;)Lio/cloudx/adapter/meta/MetaInterstitialAdapter$createAdListener$1;", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "Lcom/facebook/ads/InterstitialAd;", "ad", "a", "(Ljava/lang/String;Lcom/facebook/ads/InterstitialAd;)Z", "Landroid/content/Context;", "Landroid/os/Bundle;", "c", "Ljava/lang/String;", "d", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "e", "Lio/cloudx/sdk/CloudXLogger;", "f", "Lcom/facebook/ads/InterstitialAd;", "interstitialAd", "Ljava/util/concurrent/atomic/AtomicBoolean;", "g", "Ljava/util/concurrent/atomic/AtomicBoolean;", "onAdHiddenCalled", "adapter-meta_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetaInterstitialAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetaInterstitialAdapter.kt\nio/cloudx/adapter/meta/MetaInterstitialAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1#2:188\n*E\n"})
public final class MetaInterstitialAdapter implements CloudXInterstitialAdapter {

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

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean onAdHiddenCalled;

    public MetaInterstitialAdapter(@NotNull Context context, @NotNull Bundle serverExtras, @NotNull String adm, @Nullable CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener, @NotNull CloudXLogger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.context = context;
        this.serverExtras = serverExtras;
        this.adm = adm;
        this.listener = cloudXInterstitialAdapterListener;
        this.logger = logger;
        this.onAdHiddenCalled = new AtomicBoolean(false);
    }

    public final boolean a(String placementId, InterstitialAd ad) {
        if (ad == null || !ad.isAdLoaded() || ad.isAdInvalidated()) {
            return false;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Interstitial ad already loaded for Meta placement: " + placementId, null, 2, null);
        CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.listener;
        if (cloudXInterstitialAdapterListener == null) {
            return true;
        }
        CloudXInterstitialAdapterListener.DefaultImpls.onAdLoaded$default(cloudXInterstitialAdapterListener, null, 1, null);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.cloudx.adapter.meta.MetaInterstitialAdapter$createAdListener$1] */
    public final MetaInterstitialAdapter$createAdListener$1 b(final String metaPlacementId, final CloudXInterstitialAdapterListener listener) {
        return new InterstitialAdExtendedListener() { // from class: io.cloudx.adapter.meta.MetaInterstitialAdapter$createAdListener$1
            public void onAdClicked(Ad ad) {
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad clicked for Meta placement: " + metaPlacementId, null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXInterstitialAdapterListener.DefaultImpls.onAdClicked$default(cloudXInterstitialAdapterListener, null, 1, null);
                }
            }

            public void onAdLoaded(Ad ad) {
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad loaded successfully for Meta placement: " + metaPlacementId, null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXInterstitialAdapterListener.DefaultImpls.onAdLoaded$default(cloudXInterstitialAdapterListener, null, 1, null);
                }
            }

            public void onError(Ad ad, AdError adError) {
                CloudXLogger cloudXLogger = this.a.logger;
                StringBuilder sb = new StringBuilder();
                sb.append("Interstitial ad failed to load for Meta placement ");
                sb.append(metaPlacementId);
                sb.append(" with error: ");
                sb.append(adError != null ? adError.getErrorMessage() : null);
                sb.append(" (");
                sb.append(adError != null ? Integer.valueOf(adError.getErrorCode()) : null);
                sb.append(')');
                CloudXLogger.DefaultImpls.e$default(cloudXLogger, sb.toString(), null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, MetaUtilsKt.toCloudXError(adError), null, 2, null);
                }
            }

            public void onInterstitialActivityDestroyed() {
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener;
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad Activity destroyed for Meta placement: " + metaPlacementId, null, 2, null);
                if (!this.a.onAdHiddenCalled.compareAndSet(false, true) || (cloudXInterstitialAdapterListener = listener) == null) {
                    return;
                }
                CloudXInterstitialAdapterListener.DefaultImpls.onAdHidden$default(cloudXInterstitialAdapterListener, null, 1, null);
            }

            public void onInterstitialDismissed(Ad ad) {
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener;
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad dismissed for Meta placement: " + metaPlacementId, null, 2, null);
                if (!this.a.onAdHiddenCalled.compareAndSet(false, true) || (cloudXInterstitialAdapterListener = listener) == null) {
                    return;
                }
                CloudXInterstitialAdapterListener.DefaultImpls.onAdHidden$default(cloudXInterstitialAdapterListener, null, 1, null);
            }

            public void onInterstitialDisplayed(Ad ad) {
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad displayed for Meta placement: " + metaPlacementId, null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXInterstitialAdapterListener.DefaultImpls.onAdDisplayed$default(cloudXInterstitialAdapterListener, null, 1, null);
                }
            }

            public void onLoggingImpression(Ad ad) {
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Interstitial ad impression logged for Meta placement: " + metaPlacementId, null, 2, null);
                CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = listener;
                if (cloudXInterstitialAdapterListener != null) {
                    CloudXInterstitialAdapterListener.DefaultImpls.onAdImpression$default(cloudXInterstitialAdapterListener, null, 1, null);
                }
            }

            public void onRewardedAdCompleted() {
            }

            public void onRewardedAdServerFailed() {
            }

            public void onRewardedAdServerSucceeded() {
            }
        };
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        String metaPlacementId = MetaUtilsKt.getMetaPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying interstitial ad for Meta placement: " + metaPlacementId, null, 2, null);
        InterstitialAd interstitialAd = this.interstitialAd;
        if (interstitialAd != null) {
            interstitialAd.destroy();
        }
        this.interstitialAd = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public boolean isAdReady() {
        InterstitialAd interstitialAd = this.interstitialAd;
        return (interstitialAd == null || !interstitialAd.isAdLoaded() || interstitialAd.isAdInvalidated()) ? false : true;
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.onAdHiddenCalled.set(false);
        String metaPlacementId = MetaUtilsKt.getMetaPlacementId(this.serverExtras);
        if (metaPlacementId == null || metaPlacementId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Meta placement ID is null or empty", null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.listener;
            if (cloudXInterstitialAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Meta placement ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        if (a(metaPlacementId, this.interstitialAd)) {
            return;
        }
        InterstitialAd interstitialAd = new InterstitialAd(this.context, metaPlacementId);
        this.interstitialAd = interstitialAd;
        if (a(metaPlacementId, interstitialAd)) {
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading interstitial ad for Meta placement: " + metaPlacementId, null, 2, null);
        interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(b(metaPlacementId, this.listener)).withBid(this.adm).build());
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public void show(@NotNull CloudXAdapterShowParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String metaPlacementId = MetaUtilsKt.getMetaPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Attempting to show interstitial ad for Meta placement: " + metaPlacementId, null, 2, null);
        InterstitialAd interstitialAd = this.interstitialAd;
        if (interstitialAd == null || !interstitialAd.isAdLoaded()) {
            CloudXLogger.DefaultImpls.w$default(this.logger, "Interstitial ad not ready to show for Meta placement: " + metaPlacementId, null, 2, null);
            CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener = this.listener;
            if (cloudXInterstitialAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_AD_NOT_READY(), "Interstitial ad is not loaded", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        if (!interstitialAd.isAdInvalidated()) {
            CloudXLogger.DefaultImpls.d$default(this.logger, "Showing interstitial ad for Meta placement: " + metaPlacementId, null, 2, null);
            interstitialAd.show();
            return;
        }
        CloudXLogger.DefaultImpls.w$default(this.logger, "Interstitial ad invalidated for Meta placement: " + metaPlacementId, null, 2, null);
        CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener2 = this.listener;
        if (cloudXInterstitialAdapterListener2 != null) {
            CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXInterstitialAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_AD_EXPIRED(), "Interstitial ad is invalidated", null, 2, null), null, 2, null);
        }
    }
}
