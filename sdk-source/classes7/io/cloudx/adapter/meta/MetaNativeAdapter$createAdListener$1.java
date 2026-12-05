package io.cloudx.adapter.meta;

import com.facebook.ads.Ad;
import com.facebook.ads.AdClosedListener;
import com.facebook.ads.AdError;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdListener;
import io.cloudx.adapter.meta.MetaNativeAdapter$createAdListener$1;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterErrorListener;
import io.cloudx.sdk.adapter.CloudXNativeAdAdapterListener;
import kotlin.Metadata;

/* JADX INFO: compiled from: MetaNativeAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\f"}, d2 = {"io/cloudx/adapter/meta/MetaNativeAdapter$createAdListener$1", "Lcom/facebook/ads/NativeAdListener;", "onError", "", "ad", "Lcom/facebook/ads/Ad;", "adError", "Lcom/facebook/ads/AdError;", "onAdLoaded", "onAdClicked", "onLoggingImpression", "onMediaDownloaded", "adapter-meta_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MetaNativeAdapter$createAdListener$1 implements NativeAdListener {
    public final /* synthetic */ MetaNativeAdapter a;
    public final /* synthetic */ String b;

    public MetaNativeAdapter$createAdListener$1(MetaNativeAdapter metaNativeAdapter, String str) {
        this.a = metaNativeAdapter;
        this.b = str;
    }

    public static final void b(MetaNativeAdapter metaNativeAdapter) {
        if (metaNativeAdapter.closedFired) {
            return;
        }
        metaNativeAdapter.closedFired = true;
        CloudXLogger.DefaultImpls.i$default(metaNativeAdapter.logger, "User completed AdChoices opt-out (reported/hid the ad)", null, 2, null);
        CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener = metaNativeAdapter.listener;
        if (cloudXNativeAdAdapterListener != null) {
            CloudXNativeAdAdapterListener.DefaultImpls.onAdClosed$default(cloudXNativeAdAdapterListener, null, 1, null);
        }
    }

    public void onAdClicked(Ad ad) {
        CloudXLogger.DefaultImpls.d$default(this.a.logger, "Native ad clicked for Meta placement: " + this.b, null, 2, null);
        CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener = this.a.listener;
        if (cloudXNativeAdAdapterListener != null) {
            CloudXNativeAdAdapterListener.DefaultImpls.onAdClicked$default(cloudXNativeAdAdapterListener, null, 1, null);
        }
    }

    public void onAdLoaded(Ad ad) {
        CloudXLogger.DefaultImpls.d$default(this.a.logger, "Native ad loaded for Meta placement: " + this.b, null, 2, null);
        NativeAd nativeAd = this.a.nativeAd;
        if (nativeAd == null) {
            CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener = this.a.listener;
            if (cloudXNativeAdAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXNativeAdAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INTERNAL_ERROR(), "Native ad reference lost after load", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        MediaView mediaView = new MediaView(this.a.context);
        mediaView.setListener(this.a.c(this.b));
        AdOptionsView adOptionsView = new AdOptionsView(this.a.context, nativeAd, (NativeAdLayout) null);
        final MetaNativeAdapter metaNativeAdapter = this.a;
        adOptionsView.setOnAdClosedListener(new AdClosedListener() { // from class: w1.b
            public final void onAdClosed() {
                MetaNativeAdapter$createAdListener$1.b(metaNativeAdapter);
            }
        });
        MetaCloudXNativeAd metaCloudXNativeAd = new MetaCloudXNativeAd(nativeAd, mediaView, adOptionsView, this.a.logger);
        CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener2 = this.a.listener;
        if (cloudXNativeAdAdapterListener2 != null) {
            CloudXNativeAdAdapterListener.DefaultImpls.onNativeAdLoaded$default(cloudXNativeAdAdapterListener2, metaCloudXNativeAd, null, 2, null);
        }
    }

    public void onError(Ad ad, AdError adError) {
        CloudXLogger cloudXLogger = this.a.logger;
        StringBuilder sb = new StringBuilder();
        sb.append("Native ad error for Meta placement ");
        sb.append(this.b);
        sb.append(": ");
        sb.append(adError != null ? adError.getErrorMessage() : null);
        sb.append(" (");
        sb.append(adError != null ? Integer.valueOf(adError.getErrorCode()) : null);
        sb.append(')');
        CloudXLogger.DefaultImpls.e$default(cloudXLogger, sb.toString(), null, 2, null);
        CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener = this.a.listener;
        if (cloudXNativeAdAdapterListener != null) {
            CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXNativeAdAdapterListener, MetaUtilsKt.toCloudXError(adError), null, 2, null);
        }
    }

    public void onLoggingImpression(Ad ad) {
        CloudXLogger.DefaultImpls.d$default(this.a.logger, "Native ad impression for Meta placement: " + this.b, null, 2, null);
        CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener = this.a.listener;
        if (cloudXNativeAdAdapterListener != null) {
            CloudXNativeAdAdapterListener.DefaultImpls.onAdImpression$default(cloudXNativeAdAdapterListener, null, 1, null);
        }
    }

    public void onMediaDownloaded(Ad ad) {
        CloudXLogger.DefaultImpls.d$default(this.a.logger, "Native ad media downloaded for Meta placement: " + this.b, null, 2, null);
    }
}
