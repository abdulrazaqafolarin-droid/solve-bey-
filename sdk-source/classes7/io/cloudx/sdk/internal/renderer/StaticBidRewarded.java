package io.cloudx.sdk.internal.renderer;

import android.content.Context;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXReward;
import io.cloudx.sdk.adapter.CloudXAdapterErrorListener;
import io.cloudx.sdk.adapter.CloudXAdapterLoadParams;
import io.cloudx.sdk.adapter.CloudXAdapterShowParams;
import io.cloudx.sdk.adapter.CloudXRewardedAdapter;
import io.cloudx.sdk.adapter.CloudXRewardedAdapterListener;
import io.cloudx.sdk.internal.common.service.TimeProviderService;
import io.cloudx.sdk.internal.common.service.TimeProviderServiceKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StaticBidRewarded.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 ,2\u00020\u0001:\u0001-B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Lio/cloudx/sdk/internal/renderer/StaticBidRewarded;", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapter;", "Landroid/content/Context;", "context", "", "adm", "Lio/cloudx/sdk/CloudXReward;", "reward", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "listener", "Lio/cloudx/sdk/internal/common/service/TimeProviderService;", "timeProviderService", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lio/cloudx/sdk/CloudXReward;Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;Lio/cloudx/sdk/internal/common/service/TimeProviderService;)V", "", "loadedAt", "", "a", "(J)Z", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;", "show", "(Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;)V", "isAdReady", "()Z", "destroy", "()V", "Lio/cloudx/sdk/CloudXReward;", "b", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "c", "Lio/cloudx/sdk/internal/common/service/TimeProviderService;", "d", "Ljava/lang/Long;", "loadedAtCurrentTime", "Lio/cloudx/sdk/internal/renderer/FullscreenAd;", "Lio/cloudx/sdk/internal/renderer/FullscreenAd$Listener;", "e", "Lio/cloudx/sdk/internal/renderer/FullscreenAd;", "staticFullscreenAd", "f", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StaticBidRewarded implements CloudXRewardedAdapter {
    public static final long g;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CloudXReward reward;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CloudXRewardedAdapterListener listener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final TimeProviderService timeProviderService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Long loadedAtCurrentTime;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final FullscreenAd<FullscreenAd.Listener> staticFullscreenAd;

    static {
        Duration.Companion companion = Duration.Companion;
        g = DurationKt.toDuration(1, DurationUnit.HOURS);
    }

    public StaticBidRewarded(@NotNull Context context, @NotNull String adm, @NotNull CloudXReward reward, @NotNull CloudXRewardedAdapterListener listener, @NotNull TimeProviderService timeProviderService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(timeProviderService, "timeProviderService");
        this.reward = reward;
        this.listener = listener;
        this.timeProviderService = timeProviderService;
        this.staticFullscreenAd = StaticFullscreenAdKt.StaticFullscreenAd(context, adm, new FullscreenAd.Listener() { // from class: io.cloudx.sdk.internal.renderer.StaticBidRewarded$staticFullscreenAd$1
            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onClick() {
                CloudXRewardedAdapterListener.DefaultImpls.onAdClicked$default(this.a.listener, null, 1, null);
            }

            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onComplete() {
                CloudXRewardedAdapterListener.DefaultImpls.onUserRewarded$default(this.a.listener, this.a.reward, null, 2, null);
            }

            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onHide() {
                this.a.loadedAtCurrentTime = null;
                CloudXRewardedAdapterListener.DefaultImpls.onAdHidden$default(this.a.listener, null, 1, null);
            }

            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onImpression() {
                CloudXRewardedAdapterListener.DefaultImpls.onAdImpression$default(this.a.listener, null, 1, null);
            }

            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onLoad() {
                StaticBidRewarded staticBidRewarded = this.a;
                staticBidRewarded.loadedAtCurrentTime = Long.valueOf(staticBidRewarded.timeProviderService.currentTime());
                CloudXRewardedAdapterListener.DefaultImpls.onAdLoaded$default(this.a.listener, null, 1, null);
            }

            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onLoadError() {
                this.a.loadedAtCurrentTime = null;
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(this.a.listener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR(), null, null, 3, null), null, 2, null);
            }

            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onShow() {
                CloudXRewardedAdapterListener.DefaultImpls.onAdDisplayed$default(this.a.listener, null, 1, null);
            }

            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onShowError() {
                this.a.loadedAtCurrentTime = null;
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(this.a.listener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR(), null, null, 3, null), null, 2, null);
            }
        });
    }

    private final boolean a(long loadedAt) {
        Duration.Companion companion = Duration.Companion;
        return Duration.compareTo-LRDsOJo(DurationKt.toDuration(this.timeProviderService.currentTime() - loadedAt, DurationUnit.MILLISECONDS), g) >= 0;
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        this.loadedAtCurrentTime = null;
        this.staticFullscreenAd.destroy();
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public boolean isAdReady() {
        Long l = this.loadedAtCurrentTime;
        if (l == null) {
            return false;
        }
        if (!a(l.longValue())) {
            return true;
        }
        this.loadedAtCurrentTime = null;
        return false;
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.staticFullscreenAd.load();
    }

    @Override // io.cloudx.sdk.adapter.CloudXRewardedAdapter
    public void show(@NotNull CloudXAdapterShowParams params) {
        CloudXErrorCode adapter_ad_expired;
        Intrinsics.checkNotNullParameter(params, "params");
        Long l = this.loadedAtCurrentTime;
        if (l == null) {
            adapter_ad_expired = CloudXErrorCode.INSTANCE.getADAPTER_AD_NOT_READY();
        } else {
            adapter_ad_expired = a(l.longValue()) ? CloudXErrorCode.INSTANCE.getADAPTER_AD_EXPIRED() : null;
        }
        if (adapter_ad_expired == null) {
            this.staticFullscreenAd.show();
        } else {
            CloudXAdapterErrorListener.DefaultImpls.onAdError$default(this.listener, CloudXErrorKt.toCloudXError$default(adapter_ad_expired, null, null, 3, null), null, 2, null);
        }
        this.loadedAtCurrentTime = null;
    }

    public /* synthetic */ StaticBidRewarded(Context context, String str, CloudXReward cloudXReward, CloudXRewardedAdapterListener cloudXRewardedAdapterListener, TimeProviderService timeProviderService, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, cloudXReward, cloudXRewardedAdapterListener, (i & 16) != 0 ? TimeProviderServiceKt.TimeProviderService() : timeProviderService);
    }
}
