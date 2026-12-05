package io.cloudx.sdk.internal.renderer;

import android.content.Context;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.adapter.CloudXAdapterErrorListener;
import io.cloudx.sdk.adapter.CloudXAdapterLoadParams;
import io.cloudx.sdk.adapter.CloudXAdapterShowParams;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapter;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapterListener;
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

/* JADX INFO: compiled from: StaticBidInterstitial.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001)B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lio/cloudx/sdk/internal/renderer/StaticBidInterstitial;", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapter;", "Landroid/content/Context;", "context", "", "adm", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "listener", "Lio/cloudx/sdk/internal/common/service/TimeProviderService;", "timeProviderService", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;Lio/cloudx/sdk/internal/common/service/TimeProviderService;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;", "show", "(Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;)V", "", "isAdReady", "()Z", "destroy", "()V", "", "loadedAt", "a", "(J)Z", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "b", "Lio/cloudx/sdk/internal/common/service/TimeProviderService;", "c", "Ljava/lang/Long;", "loadedAtCurrentTime", "Lio/cloudx/sdk/internal/renderer/FullscreenAd;", "Lio/cloudx/sdk/internal/renderer/FullscreenAd$Listener;", "d", "Lio/cloudx/sdk/internal/renderer/FullscreenAd;", "staticFullscreenAd", "e", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StaticBidInterstitial implements CloudXInterstitialAdapter {
    public static final long f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CloudXInterstitialAdapterListener listener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TimeProviderService timeProviderService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Long loadedAtCurrentTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final FullscreenAd<FullscreenAd.Listener> staticFullscreenAd;

    static {
        Duration.Companion companion = Duration.Companion;
        f = DurationKt.toDuration(1, DurationUnit.HOURS);
    }

    public StaticBidInterstitial(@NotNull Context context, @NotNull String adm, @NotNull CloudXInterstitialAdapterListener listener, @NotNull TimeProviderService timeProviderService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(timeProviderService, "timeProviderService");
        this.listener = listener;
        this.timeProviderService = timeProviderService;
        this.staticFullscreenAd = StaticFullscreenAdKt.StaticFullscreenAd(context, adm, new FullscreenAd.Listener() { // from class: io.cloudx.sdk.internal.renderer.StaticBidInterstitial$staticFullscreenAd$1
            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onClick() {
                CloudXInterstitialAdapterListener.DefaultImpls.onAdClicked$default(this.a.listener, null, 1, null);
            }

            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onHide() {
                this.a.loadedAtCurrentTime = null;
                CloudXInterstitialAdapterListener.DefaultImpls.onAdHidden$default(this.a.listener, null, 1, null);
            }

            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onImpression() {
                CloudXInterstitialAdapterListener.DefaultImpls.onAdImpression$default(this.a.listener, null, 1, null);
            }

            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onLoad() {
                StaticBidInterstitial staticBidInterstitial = this.a;
                staticBidInterstitial.loadedAtCurrentTime = Long.valueOf(staticBidInterstitial.timeProviderService.currentTime());
                CloudXInterstitialAdapterListener.DefaultImpls.onAdLoaded$default(this.a.listener, null, 1, null);
            }

            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onLoadError() {
                this.a.loadedAtCurrentTime = null;
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(this.a.listener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR(), null, null, 3, null), null, 2, null);
            }

            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onShow() {
                CloudXInterstitialAdapterListener.DefaultImpls.onAdDisplayed$default(this.a.listener, null, 1, null);
            }

            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onShowError() {
                this.a.loadedAtCurrentTime = null;
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(this.a.listener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR(), null, null, 3, null), null, 2, null);
            }

            @Override // io.cloudx.sdk.internal.renderer.FullscreenAd.Listener
            public void onComplete() {
            }
        });
    }

    public final boolean a(long loadedAt) {
        Duration.Companion companion = Duration.Companion;
        return Duration.compareTo-LRDsOJo(DurationKt.toDuration(this.timeProviderService.currentTime() - loadedAt, DurationUnit.MILLISECONDS), f) >= 0;
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        this.loadedAtCurrentTime = null;
        this.staticFullscreenAd.destroy();
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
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

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.staticFullscreenAd.load();
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapter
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

    public /* synthetic */ StaticBidInterstitial(Context context, String str, CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener, TimeProviderService timeProviderService, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, cloudXInterstitialAdapterListener, (i & 8) != 0 ? TimeProviderServiceKt.TimeProviderService() : timeProviderService);
    }
}
