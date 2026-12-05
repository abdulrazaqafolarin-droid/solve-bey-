package io.cloudx.sdk.internal.ads.fullscreen.rewarded;

import android.app.Activity;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.CloudXAd;
import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.CloudXAdRevenueListener;
import io.cloudx.sdk.CloudXRewardedAd;
import io.cloudx.sdk.CloudXRewardedListener;
import io.cloudx.sdk.internal.ads.AdLoader;
import io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdEvent;
import io.cloudx.sdk.internal.ads.fullscreen.FullscreenAdManager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RewardedManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR#\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R.\u0010*\u001a\u0004\u0018\u00010#2\b\u0010\u000b\u001a\u0004\u0018\u00010#8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u00102\u001a\u0004\u0018\u00010+2\b\u0010\u000b\u001a\u0004\u0018\u00010+8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0014\u00104\u001a\u0002038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00066"}, d2 = {"Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedManager;", "Lio/cloudx/sdk/CloudXRewardedAd;", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "Lio/cloudx/sdk/internal/ads/AdLoader;", "Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedAdapterDelegate;", "adLoader", "<init>", "(Ljava/lang/String;Lio/cloudx/sdk/internal/ads/AdLoader;)V", "key", "", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "", "setExtraParameter", "(Ljava/lang/String;Ljava/lang/Object;)V", "load", "()V", "Landroid/app/Activity;", "activity", "placement", "customData", "show", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "destroy", "a", "Ljava/lang/String;", "b", "Lio/cloudx/sdk/internal/ads/AdLoader;", "Lio/cloudx/sdk/internal/ads/fullscreen/FullscreenAdManager;", "Lio/cloudx/sdk/internal/ads/fullscreen/rewarded/RewardedAdapterDelegateEvent;", "c", "Lio/cloudx/sdk/internal/ads/fullscreen/FullscreenAdManager;", "getFullscreenAdManager", "()Lio/cloudx/sdk/internal/ads/fullscreen/FullscreenAdManager;", "fullscreenAdManager", "Lio/cloudx/sdk/CloudXRewardedListener;", "d", "Lio/cloudx/sdk/CloudXRewardedListener;", "getListener", "()Lio/cloudx/sdk/CloudXRewardedListener;", "setListener", "(Lio/cloudx/sdk/CloudXRewardedListener;)V", "listener", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "e", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "getRevenueListener", "()Lio/cloudx/sdk/CloudXAdRevenueListener;", "setRevenueListener", "(Lio/cloudx/sdk/CloudXAdRevenueListener;)V", "revenueListener", "", "isAdReady", "()Z", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RewardedManager implements CloudXRewardedAd {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AdLoader<RewardedAdapterDelegate> adLoader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final FullscreenAdManager<RewardedAdapterDelegate, RewardedAdapterDelegateEvent> fullscreenAdManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public CloudXRewardedListener listener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public CloudXAdRevenueListener revenueListener;

    public RewardedManager(@NotNull String adUnitId, @NotNull AdLoader<RewardedAdapterDelegate> adLoader) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adLoader, "adLoader");
        this.adUnitId = adUnitId;
        this.adLoader = adLoader;
        this.fullscreenAdManager = new FullscreenAdManager<>("RewardedManager", adUnitId, CloudXAdFormat.INSTANCE.getREWARDED(), adLoader, new Function2() { // from class: io.cloudx.sdk.internal.ads.fullscreen.rewarded.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RewardedManager.b(this.a, (RewardedAdapterDelegateEvent) obj, (CloudXAd) obj2);
            }
        });
    }

    public static final FullscreenAdEvent b(RewardedManager rewardedManager, RewardedAdapterDelegateEvent FullscreenAdManager, CloudXAd cloudXAd) {
        CloudXRewardedListener listener;
        Intrinsics.checkNotNullParameter(FullscreenAdManager, "$this$FullscreenAdManager");
        Intrinsics.checkNotNullParameter(cloudXAd, "cloudXAd");
        if (Intrinsics.areEqual(FullscreenAdManager, RewardedAdapterDelegateEvent.Show.INSTANCE)) {
            return FullscreenAdEvent.Show;
        }
        if (FullscreenAdManager instanceof RewardedAdapterDelegateEvent.Click) {
            return FullscreenAdEvent.Click;
        }
        if (Intrinsics.areEqual(FullscreenAdManager, RewardedAdapterDelegateEvent.Hide.INSTANCE)) {
            return FullscreenAdEvent.Hide;
        }
        if (Intrinsics.areEqual(FullscreenAdManager, RewardedAdapterDelegateEvent.Impression.INSTANCE)) {
            return FullscreenAdEvent.Impression;
        }
        if ((FullscreenAdManager instanceof RewardedAdapterDelegateEvent.Reward) && (listener = rewardedManager.getListener()) != null) {
            listener.onUserRewarded(cloudXAd, ((RewardedAdapterDelegateEvent.Reward) FullscreenAdManager).getReward());
        }
        return null;
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        this.fullscreenAdManager.destroy();
    }

    @NotNull
    public final FullscreenAdManager<RewardedAdapterDelegate, RewardedAdapterDelegateEvent> getFullscreenAdManager() {
        return this.fullscreenAdManager;
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    @Nullable
    public CloudXAdRevenueListener getRevenueListener() {
        return this.revenueListener;
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public boolean isAdReady() {
        return this.fullscreenAdManager.isAdReady();
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void load() {
        this.fullscreenAdManager.load();
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void setExtraParameter(@NotNull String key, @Nullable Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.fullscreenAdManager.setExtraParameter(key, value);
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void setRevenueListener(@Nullable CloudXAdRevenueListener cloudXAdRevenueListener) {
        this.revenueListener = cloudXAdRevenueListener;
        this.fullscreenAdManager.setRevenueListener(cloudXAdRevenueListener);
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void show(@NotNull Activity activity) {
        CloudXRewardedAd.DefaultImpls.show(this, activity);
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    @Nullable
    public CloudXRewardedListener getListener() {
        return this.listener;
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void setListener(@Nullable CloudXRewardedListener cloudXRewardedListener) {
        this.listener = cloudXRewardedListener;
        this.fullscreenAdManager.setListener(cloudXRewardedListener);
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void show(@NotNull Activity activity, @Nullable String str) {
        CloudXRewardedAd.DefaultImpls.show(this, activity, str);
    }

    @Override // io.cloudx.sdk.CloudXFullscreenAd
    public void show(@NotNull Activity activity, @Nullable String placement, @Nullable String customData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.fullscreenAdManager.show(activity, placement, customData);
    }
}
