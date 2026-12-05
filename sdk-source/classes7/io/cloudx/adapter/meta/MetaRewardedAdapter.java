package io.cloudx.adapter.meta;

import android.content.Context;
import android.os.Bundle;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.RewardedInterstitialAd;
import com.facebook.ads.RewardedInterstitialAdExtendedListener;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.CloudXReward;
import io.cloudx.sdk.adapter.CloudXAdapterErrorListener;
import io.cloudx.sdk.adapter.CloudXAdapterLoadParams;
import io.cloudx.sdk.adapter.CloudXAdapterShowParams;
import io.cloudx.sdk.adapter.CloudXRewardedAdapter;
import io.cloudx.sdk.adapter.CloudXRewardedAdapterListener;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MetaRewardedAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lio/cloudx/adapter/meta/MetaRewardedAdapter;", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapter;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "serverExtras", "", "adm", "Lio/cloudx/sdk/CloudXReward;", "reward", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "<init>", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;Lio/cloudx/sdk/CloudXReward;Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;Lio/cloudx/sdk/CloudXLogger;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;", "show", "(Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;)V", "", "isAdReady", "()Z", "destroy", "()V", "a", "Landroid/content/Context;", "b", "Landroid/os/Bundle;", "c", "Ljava/lang/String;", "d", "Lio/cloudx/sdk/CloudXReward;", "e", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "f", "Lio/cloudx/sdk/CloudXLogger;", "Lcom/facebook/ads/RewardedInterstitialAd;", "g", "Lcom/facebook/ads/RewardedInterstitialAd;", "ad", "Ljava/util/concurrent/atomic/AtomicBoolean;", "h", "Ljava/util/concurrent/atomic/AtomicBoolean;", "onAdHiddenCalled", "adapter-meta_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetaRewardedAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetaRewardedAdapter.kt\nio/cloudx/adapter/meta/MetaRewardedAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n1#2:152\n*E\n"})
public final class MetaRewardedAdapter implements CloudXRewardedAdapter {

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
    public RewardedInterstitialAd ad;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean onAdHiddenCalled;

    public MetaRewardedAdapter(@NotNull Context context, @NotNull Bundle serverExtras, @NotNull String adm, @NotNull CloudXReward reward, @Nullable CloudXRewardedAdapterListener cloudXRewardedAdapterListener, @NotNull CloudXLogger logger) {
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
        this.onAdHiddenCalled = new AtomicBoolean(false);
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        String metaPlacementId = MetaUtilsKt.getMetaPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying rewarded ad for Meta placement: " + metaPlacementId, null, 2, null);
        RewardedInterstitialAd rewardedInterstitialAd = this.ad;
        if (rewardedInterstitialAd != null) {
            rewardedInterstitialAd.destroy();
        }
        this.ad = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public boolean isAdReady() {
        RewardedInterstitialAd rewardedInterstitialAd = this.ad;
        return (rewardedInterstitialAd == null || !rewardedInterstitialAd.isAdLoaded() || rewardedInterstitialAd.isAdInvalidated()) ? false : true;
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final String metaPlacementId = MetaUtilsKt.getMetaPlacementId(this.serverExtras);
        if (metaPlacementId == null || metaPlacementId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Meta placement ID is null or empty", null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener = this.listener;
            if (cloudXRewardedAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Meta placement ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        this.onAdHiddenCalled.set(false);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading rewarded ad for Meta placement: " + metaPlacementId, null, 2, null);
        RewardedInterstitialAd rewardedInterstitialAd = new RewardedInterstitialAd(this.context, metaPlacementId);
        this.ad = rewardedInterstitialAd;
        rewardedInterstitialAd.loadAd(rewardedInterstitialAd.buildLoadAdConfig().withAdListener(new RewardedInterstitialAdExtendedListener() { // from class: io.cloudx.adapter.meta.MetaRewardedAdapter.load.1
            public void onAdClicked(Ad ad) {
                CloudXLogger.DefaultImpls.d$default(MetaRewardedAdapter.this.logger, "Rewarded ad clicked for Meta placement: " + metaPlacementId, null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = MetaRewardedAdapter.this.listener;
                if (cloudXRewardedAdapterListener2 != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onAdClicked$default(cloudXRewardedAdapterListener2, null, 1, null);
                }
            }

            public void onAdLoaded(Ad ad) {
                CloudXLogger.DefaultImpls.d$default(MetaRewardedAdapter.this.logger, "Rewarded ad loaded successfully for Meta placement: " + metaPlacementId, null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = MetaRewardedAdapter.this.listener;
                if (cloudXRewardedAdapterListener2 != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onAdLoaded$default(cloudXRewardedAdapterListener2, null, 1, null);
                }
            }

            public void onError(Ad ad, AdError adError) {
                CloudXLogger cloudXLogger = MetaRewardedAdapter.this.logger;
                StringBuilder sb = new StringBuilder();
                sb.append("Rewarded ad error for Meta placement ");
                sb.append(metaPlacementId);
                sb.append(" with error: ");
                sb.append(adError != null ? adError.getErrorMessage() : null);
                sb.append(" (");
                sb.append(adError != null ? Integer.valueOf(adError.getErrorCode()) : null);
                sb.append(')');
                CloudXLogger.DefaultImpls.e$default(cloudXLogger, sb.toString(), null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = MetaRewardedAdapter.this.listener;
                if (cloudXRewardedAdapterListener2 != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener2, MetaUtilsKt.toCloudXError(adError), null, 2, null);
                }
            }

            public void onLoggingImpression(Ad ad) {
                CloudXLogger.DefaultImpls.d$default(MetaRewardedAdapter.this.logger, "Rewarded ad impression logged for Meta placement: " + metaPlacementId, null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = MetaRewardedAdapter.this.listener;
                if (cloudXRewardedAdapterListener2 != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onAdImpression$default(cloudXRewardedAdapterListener2, null, 1, null);
                }
            }

            public void onRewardedInterstitialActivityDestroyed() {
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener2;
                CloudXLogger.DefaultImpls.d$default(MetaRewardedAdapter.this.logger, "Rewarded ad Activity destroyed for Meta placement: " + metaPlacementId, null, 2, null);
                if (!MetaRewardedAdapter.this.onAdHiddenCalled.compareAndSet(false, true) || (cloudXRewardedAdapterListener2 = MetaRewardedAdapter.this.listener) == null) {
                    return;
                }
                CloudXRewardedAdapterListener.DefaultImpls.onAdHidden$default(cloudXRewardedAdapterListener2, null, 1, null);
            }

            public void onRewardedInterstitialClosed() {
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener2;
                CloudXLogger.DefaultImpls.d$default(MetaRewardedAdapter.this.logger, "Rewarded ad closed for Meta placement: " + metaPlacementId, null, 2, null);
                if (!MetaRewardedAdapter.this.onAdHiddenCalled.compareAndSet(false, true) || (cloudXRewardedAdapterListener2 = MetaRewardedAdapter.this.listener) == null) {
                    return;
                }
                CloudXRewardedAdapterListener.DefaultImpls.onAdHidden$default(cloudXRewardedAdapterListener2, null, 1, null);
            }

            public void onRewardedInterstitialCompleted() {
                CloudXLogger.DefaultImpls.d$default(MetaRewardedAdapter.this.logger, "Rewarded ad completed for Meta placement: " + metaPlacementId, null, 2, null);
                CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = MetaRewardedAdapter.this.listener;
                if (cloudXRewardedAdapterListener2 != null) {
                    CloudXRewardedAdapterListener.DefaultImpls.onUserRewarded$default(cloudXRewardedAdapterListener2, MetaRewardedAdapter.this.reward, null, 2, null);
                }
            }
        }).withBid(this.adm).build());
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public void show(@NotNull CloudXAdapterShowParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String metaPlacementId = MetaUtilsKt.getMetaPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Attempting to show rewarded ad for Meta placement: " + metaPlacementId, null, 2, null);
        RewardedInterstitialAd rewardedInterstitialAd = this.ad;
        if (rewardedInterstitialAd == null || !rewardedInterstitialAd.isAdLoaded()) {
            CloudXLogger.DefaultImpls.w$default(this.logger, "Rewarded ad not ready to show for Meta placement: " + metaPlacementId + " (ad not loaded)", null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener = this.listener;
            if (cloudXRewardedAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_AD_NOT_READY(), "Rewarded ad is not loaded", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        if (rewardedInterstitialAd.isAdInvalidated()) {
            CloudXLogger.DefaultImpls.w$default(this.logger, "Rewarded ad invalidated for Meta placement: " + metaPlacementId, null, 2, null);
            CloudXRewardedAdapterListener cloudXRewardedAdapterListener2 = this.listener;
            if (cloudXRewardedAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXRewardedAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_AD_EXPIRED(), "Rewarded ad is invalidated", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Showing rewarded ad for Meta placement: " + metaPlacementId, null, 2, null);
        rewardedInterstitialAd.show();
        CloudXRewardedAdapterListener cloudXRewardedAdapterListener3 = this.listener;
        if (cloudXRewardedAdapterListener3 != null) {
            CloudXRewardedAdapterListener.DefaultImpls.onAdDisplayed$default(cloudXRewardedAdapterListener3, null, 1, null);
        }
    }
}
