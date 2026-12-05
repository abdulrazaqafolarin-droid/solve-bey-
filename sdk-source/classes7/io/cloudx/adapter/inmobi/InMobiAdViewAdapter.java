package io.cloudx.adapter.inmobi;

import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.listeners.BannerAdEventListener;
import com.inmobi.sdk.InMobiSdk;
import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdViewAdapter;
import io.cloudx.sdk.adapter.CloudXAdViewAdapterListener;
import io.cloudx.sdk.adapter.CloudXAdViewSize;
import io.cloudx.sdk.adapter.CloudXAdapterErrorListener;
import io.cloudx.sdk.adapter.CloudXAdapterLoadParams;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InMobiAdViewAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u001a\b\u0000\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010!R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lio/cloudx/adapter/inmobi/InMobiAdViewAdapter;", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapter;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "serverExtras", "", "adm", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "adViewSize", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdkVersion", "<init>", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXAdViewSize;Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;Lio/cloudx/sdk/CloudXLogger;Ljava/lang/String;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "destroy", "()V", "", "inMobiPlacementId", "io/cloudx/adapter/inmobi/InMobiAdViewAdapter$createAdListener$1", "a", "(JLio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;)Lio/cloudx/adapter/inmobi/InMobiAdViewAdapter$createAdListener$1;", "Landroid/content/Context;", "b", "Landroid/os/Bundle;", "c", "Ljava/lang/String;", "d", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "e", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "f", "Lio/cloudx/sdk/CloudXLogger;", "g", "Lcom/inmobi/ads/InMobiBanner;", "h", "Lcom/inmobi/ads/InMobiBanner;", "bannerView", "adapter-inmobi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InMobiAdViewAdapter implements CloudXAdViewAdapter {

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
    @NotNull
    public final String sdkVersion;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public InMobiBanner bannerView;

    public InMobiAdViewAdapter(@NotNull Context context, @NotNull Bundle serverExtras, @NotNull String adm, @NotNull CloudXAdViewSize adViewSize, @Nullable CloudXAdViewAdapterListener cloudXAdViewAdapterListener, @NotNull CloudXLogger logger, @NotNull String sdkVersion) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(adViewSize, "adViewSize");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        this.context = context;
        this.serverExtras = serverExtras;
        this.adm = adm;
        this.adViewSize = adViewSize;
        this.listener = cloudXAdViewAdapterListener;
        this.logger = logger;
        this.sdkVersion = sdkVersion;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.cloudx.adapter.inmobi.InMobiAdViewAdapter$createAdListener$1] */
    public final InMobiAdViewAdapter$createAdListener$1 a(final long inMobiPlacementId, final CloudXAdViewAdapterListener listener) {
        return new BannerAdEventListener() { // from class: io.cloudx.adapter.inmobi.InMobiAdViewAdapter$createAdListener$1
            public /* bridge */ /* synthetic */ void onAdClicked(Object obj, Map map) {
                onAdClicked((InMobiBanner) obj, (Map<Object, ? extends Object>) map);
            }

            public void onAdDismissed(InMobiBanner ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad dismissed for InMobi placement: " + inMobiPlacementId, null, 2, null);
            }

            public void onAdDisplayed(InMobiBanner ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad displayed for InMobi placement: " + inMobiPlacementId, null, 2, null);
            }

            public void onAdFetchFailed(InMobiBanner ad, InMobiAdRequestStatus status) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(status, "status");
                CloudXLogger.DefaultImpls.e$default(this.a.logger, "Banner ad fetch failed for InMobi placement " + inMobiPlacementId + ": " + status.getMessage(), null, 2, null);
            }

            public void onRewardsUnlocked(InMobiBanner ad, Map<Object, ? extends Object> rewards) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.w$default(this.a.logger, "Unexpected reward on banner ad (not supported): " + rewards, null, 2, null);
            }

            public void onUserLeftApplication(InMobiBanner ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "User left application for InMobi placement: " + inMobiPlacementId, null, 2, null);
            }

            public void onAdClicked(InMobiBanner ad, Map<Object, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad clicked for InMobi placement: " + inMobiPlacementId, null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener = listener;
                if (cloudXAdViewAdapterListener != null) {
                    CloudXAdViewAdapterListener.DefaultImpls.onAdClicked$default(cloudXAdViewAdapterListener, null, 1, null);
                }
            }

            public void onAdFetchSuccessful(InMobiBanner ad, AdMetaInfo info) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(info, "info");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad fetched for InMobi placement: " + inMobiPlacementId, null, 2, null);
            }

            public void onAdImpression(InMobiBanner ad) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad impression logged for InMobi placement: " + inMobiPlacementId, null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener = listener;
                if (cloudXAdViewAdapterListener != null) {
                    CloudXAdViewAdapterListener.DefaultImpls.onAdDisplayed$default(cloudXAdViewAdapterListener, null, 1, null);
                }
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener2 = listener;
                if (cloudXAdViewAdapterListener2 != null) {
                    CloudXAdViewAdapterListener.DefaultImpls.onAdImpression$default(cloudXAdViewAdapterListener2, null, 1, null);
                }
            }

            public void onAdLoadFailed(InMobiBanner ad, InMobiAdRequestStatus status) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(status, "status");
                CloudXLogger.DefaultImpls.e$default(this.a.logger, "Banner ad failed to load for InMobi placement " + inMobiPlacementId + " with error: " + status.getMessage() + " (" + status.getStatusCode() + ')', null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener = listener;
                if (cloudXAdViewAdapterListener != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener, InMobiUtilsKt.convertToCloudXError(status), null, 2, null);
                }
            }

            public void onAdLoadSucceeded(InMobiBanner ad, AdMetaInfo info) {
                Intrinsics.checkNotNullParameter(ad, "ad");
                Intrinsics.checkNotNullParameter(info, "info");
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad loaded for InMobi placement: " + inMobiPlacementId, null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener = listener;
                if (cloudXAdViewAdapterListener != null) {
                    CloudXAdViewAdapterListener.DefaultImpls.onAdLoaded$default(cloudXAdViewAdapterListener, ad, null, 2, null);
                }
            }
        };
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        Long inMobiPlacementId = InMobiUtilsKt.getInMobiPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying banner ad for InMobi placement: " + inMobiPlacementId, null, 2, null);
        InMobiBanner inMobiBanner = this.bannerView;
        if (inMobiBanner != null) {
            inMobiBanner.destroy();
        }
        this.bannerView = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdViewAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!InMobiSdk.isSDKInitialized()) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "InMobi SDK not initialized", null, 2, null);
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener = this.listener;
            if (cloudXAdViewAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_NOT_INITIALIZED(), "InMobi SDK not initialized", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        Long inMobiPlacementId = InMobiUtilsKt.getInMobiPlacementId(this.serverExtras);
        if (inMobiPlacementId == null || inMobiPlacementId.longValue() <= 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "InMobi placement ID is null or invalid", null, 2, null);
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener2 = this.listener;
            if (cloudXAdViewAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "InMobi placement ID is null or invalid", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading banner ad for InMobi placement: " + inMobiPlacementId, null, 2, null);
        InMobiBanner inMobiBanner = new InMobiBanner(this.context, inMobiPlacementId.longValue());
        this.bannerView = inMobiBanner;
        inMobiBanner.setExtras(InMobiUtilsKt.getInMobiExtras(this.sdkVersion));
        inMobiBanner.setAnimationType(InMobiBanner.AnimationType.ANIMATION_OFF);
        inMobiBanner.setEnableAutoRefresh(false);
        inMobiBanner.setListener(a(inMobiPlacementId.longValue(), this.listener));
        CloudXAdViewSize cloudXAdViewSize = this.adViewSize;
        CloudXAdViewSize.Companion companion = CloudXAdViewSize.INSTANCE;
        if (Intrinsics.areEqual(cloudXAdViewSize, companion.getStandard())) {
            pair = TuplesKt.to(Integer.valueOf(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE), 50);
        } else {
            pair = Intrinsics.areEqual(cloudXAdViewSize, companion.getMREC()) ? TuplesKt.to(300, 250) : TuplesKt.to(Integer.valueOf(this.adViewSize.getW()), Integer.valueOf(this.adViewSize.getH()));
        }
        inMobiBanner.setLayoutParams(new FrameLayout.LayoutParams((int) (((Number) pair.component1()).intValue() * this.context.getResources().getDisplayMetrics().density), (int) (((Number) pair.component2()).intValue() * this.context.getResources().getDisplayMetrics().density)));
        CloudXLogger.DefaultImpls.d$default(this.logger, "Starting to load banner ad for InMobi placement: " + inMobiPlacementId, null, 2, null);
        byte[] bytes = this.adm.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        inMobiBanner.load(bytes);
    }
}
