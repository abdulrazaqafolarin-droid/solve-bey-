package io.cloudx.adapter.meta;

import android.content.Context;
import android.os.Bundle;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdViewAdapter;
import io.cloudx.sdk.adapter.CloudXAdViewAdapterListener;
import io.cloudx.sdk.adapter.CloudXAdViewSize;
import io.cloudx.sdk.adapter.CloudXAdapterErrorListener;
import io.cloudx.sdk.adapter.CloudXAdapterLoadParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MetaAdViewAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0018\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lio/cloudx/adapter/meta/MetaAdViewAdapter;", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapter;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "serverExtras", "", "adm", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "adViewSize", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "<init>", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXAdViewSize;Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;Lio/cloudx/sdk/CloudXLogger;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "destroy", "()V", "metaPlacementId", "io/cloudx/adapter/meta/MetaAdViewAdapter$createAdListener$1", "a", "(Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;)Lio/cloudx/adapter/meta/MetaAdViewAdapter$createAdListener$1;", "Landroid/content/Context;", "b", "Landroid/os/Bundle;", "c", "Ljava/lang/String;", "d", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "e", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "f", "Lio/cloudx/sdk/CloudXLogger;", "Lcom/facebook/ads/AdView;", "g", "Lcom/facebook/ads/AdView;", "adView", "adapter-meta_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MetaAdViewAdapter implements CloudXAdViewAdapter {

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
    @Nullable
    public AdView adView;

    public MetaAdViewAdapter(@NotNull Context context, @NotNull Bundle serverExtras, @NotNull String adm, @NotNull CloudXAdViewSize adViewSize, @Nullable CloudXAdViewAdapterListener cloudXAdViewAdapterListener, @NotNull CloudXLogger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(adViewSize, "adViewSize");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.context = context;
        this.serverExtras = serverExtras;
        this.adm = adm;
        this.adViewSize = adViewSize;
        this.listener = cloudXAdViewAdapterListener;
        this.logger = logger;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.cloudx.adapter.meta.MetaAdViewAdapter$createAdListener$1] */
    public final MetaAdViewAdapter$createAdListener$1 a(final String metaPlacementId, final CloudXAdViewAdapterListener listener) {
        return new AdListener() { // from class: io.cloudx.adapter.meta.MetaAdViewAdapter$createAdListener$1
            public void onAdClicked(Ad ad) {
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad clicked for Meta placement: " + metaPlacementId, null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener = listener;
                if (cloudXAdViewAdapterListener != null) {
                    CloudXAdViewAdapterListener.DefaultImpls.onAdClicked$default(cloudXAdViewAdapterListener, null, 1, null);
                }
            }

            public void onAdLoaded(Ad ad) {
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener;
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad loaded for Meta placement: " + metaPlacementId, null, 2, null);
                AdView adView = this.a.adView;
                if (adView == null || (cloudXAdViewAdapterListener = listener) == null) {
                    return;
                }
                CloudXAdViewAdapterListener.DefaultImpls.onAdLoaded$default(cloudXAdViewAdapterListener, adView, null, 2, null);
            }

            public void onError(Ad ad, AdError adError) {
                CloudXLogger cloudXLogger = this.a.logger;
                StringBuilder sb = new StringBuilder();
                sb.append("Banner ad error for Meta placement ");
                sb.append(metaPlacementId);
                sb.append(" with error: ");
                sb.append(adError != null ? adError.getErrorMessage() : null);
                sb.append(" (");
                sb.append(adError != null ? Integer.valueOf(adError.getErrorCode()) : null);
                sb.append(')');
                CloudXLogger.DefaultImpls.e$default(cloudXLogger, sb.toString(), null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener = listener;
                if (cloudXAdViewAdapterListener != null) {
                    CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener, MetaUtilsKt.toCloudXError(adError), null, 2, null);
                }
            }

            public void onLoggingImpression(Ad ad) {
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "Banner ad impression logged for Meta placement: " + metaPlacementId, null, 2, null);
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener = listener;
                if (cloudXAdViewAdapterListener != null) {
                    CloudXAdViewAdapterListener.DefaultImpls.onAdDisplayed$default(cloudXAdViewAdapterListener, null, 1, null);
                }
                CloudXAdViewAdapterListener cloudXAdViewAdapterListener2 = listener;
                if (cloudXAdViewAdapterListener2 != null) {
                    CloudXAdViewAdapterListener.DefaultImpls.onAdImpression$default(cloudXAdViewAdapterListener2, null, 1, null);
                }
            }
        };
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        String metaPlacementId = MetaUtilsKt.getMetaPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying banner ad for Meta placement: " + metaPlacementId, null, 2, null);
        AdView adView = this.adView;
        if (adView != null) {
            adView.destroy();
        }
        this.adView = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdViewAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String metaPlacementId = MetaUtilsKt.getMetaPlacementId(this.serverExtras);
        if (metaPlacementId == null || metaPlacementId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Meta placement ID is null or empty", null, 2, null);
            CloudXAdViewAdapterListener cloudXAdViewAdapterListener = this.listener;
            if (cloudXAdViewAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXAdViewAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Meta placement ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading banner ad for Meta placement: " + metaPlacementId, null, 2, null);
        AdView adView = new AdView(this.context, metaPlacementId, Intrinsics.areEqual(this.adViewSize, CloudXAdViewSize.INSTANCE.getStandard()) ? AdSize.BANNER_HEIGHT_50 : AdSize.RECTANGLE_HEIGHT_250);
        this.adView = adView;
        CloudXLogger.DefaultImpls.d$default(this.logger, "Starting to load banner ad for Meta placement: " + metaPlacementId, null, 2, null);
        adView.loadAd(adView.buildLoadAdConfig().withAdListener(a(metaPlacementId, this.listener)).withBid(this.adm).build());
    }
}
