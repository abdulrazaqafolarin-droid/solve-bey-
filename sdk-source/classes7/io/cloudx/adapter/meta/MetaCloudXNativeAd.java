package io.cloudx.adapter.meta;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.CloudXNativeAd;
import io.cloudx.sdk.CloudXNativeAdImage;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MetaNativeAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0012\u001a\u00020\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010!\u001a\u0004\u0018\u00010\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010'\u001a\u0004\u0018\u00010\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010+\u001a\u0004\u0018\u00010(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0016\u0010-\u001a\u0004\u0018\u00010(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010*R\u0016\u0010/\u001a\u0004\u0018\u00010(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010*R\u0016\u00101\u001a\u0004\u0018\u00010(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010*R\u0014\u00105\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00106\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010:\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0016\u0010<\u001a\u0004\u0018\u00010\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010&R\u0014\u0010?\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010>R\u0014\u0010B\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u00107¨\u0006C"}, d2 = {"Lio/cloudx/adapter/meta/MetaCloudXNativeAd;", "Lio/cloudx/sdk/CloudXNativeAd;", "Lcom/facebook/ads/NativeAd;", "metaNativeAd", "Lcom/facebook/ads/MediaView;", "metaMediaView", "Lcom/facebook/ads/AdOptionsView;", "metaAdOptionsView", "Lio/cloudx/sdk/CloudXLogger;", "logger", "<init>", "(Lcom/facebook/ads/NativeAd;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/AdOptionsView;Lio/cloudx/sdk/CloudXLogger;)V", "", "Landroid/view/View;", "clickableViews", "Landroid/view/ViewGroup;", "container", "", "prepareForInteraction", "(Ljava/util/List;Landroid/view/ViewGroup;)Z", "a", "Lcom/facebook/ads/NativeAd;", "b", "Lcom/facebook/ads/MediaView;", "c", "Lcom/facebook/ads/AdOptionsView;", "d", "Lio/cloudx/sdk/CloudXLogger;", "", "e", "Ljava/lang/Double;", "getStarRating", "()Ljava/lang/Double;", "starRating", "Lio/cloudx/sdk/CloudXNativeAdImage;", "f", "Lio/cloudx/sdk/CloudXNativeAdImage;", "getMainImage", "()Lio/cloudx/sdk/CloudXNativeAdImage;", "mainImage", "", "getTitle", "()Ljava/lang/String;", "title", "getAdvertiser", "advertiser", "getBody", "body", "getCallToAction", "callToAction", "", "getMediaContentAspectRatio", "()F", "mediaContentAspectRatio", "isVideoContent", "()Z", "getVideoDuration", "()D", "videoDuration", "getIcon", "icon", "getMediaView", "()Landroid/view/View;", "mediaView", "getOptionsView", "optionsView", "isExpired", "adapter-meta_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@VisibleForTesting
@SourceDebugExtension({"SMAP\nMetaNativeAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetaNativeAdapter.kt\nio/cloudx/adapter/meta/MetaCloudXNativeAd\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,320:1\n1#2:321\n*E\n"})
public final class MetaCloudXNativeAd implements CloudXNativeAd {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final NativeAd metaNativeAd;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final MediaView metaMediaView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AdOptionsView metaAdOptionsView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final Double starRating;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final CloudXNativeAdImage mainImage;

    public MetaCloudXNativeAd(@NotNull NativeAd metaNativeAd, @NotNull MediaView metaMediaView, @NotNull AdOptionsView metaAdOptionsView, @NotNull CloudXLogger logger) {
        Intrinsics.checkNotNullParameter(metaNativeAd, "metaNativeAd");
        Intrinsics.checkNotNullParameter(metaMediaView, "metaMediaView");
        Intrinsics.checkNotNullParameter(metaAdOptionsView, "metaAdOptionsView");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.metaNativeAd = metaNativeAd;
        this.metaMediaView = metaMediaView;
        this.metaAdOptionsView = metaAdOptionsView;
        this.logger = logger;
    }

    @Override // io.cloudx.sdk.CloudXNativeAd
    @Nullable
    public String getAdvertiser() {
        return this.metaNativeAd.getAdvertiserName();
    }

    @Override // io.cloudx.sdk.CloudXNativeAd
    @Nullable
    public String getBody() {
        return this.metaNativeAd.getAdBodyText();
    }

    @Override // io.cloudx.sdk.CloudXNativeAd
    @Nullable
    public String getCallToAction() {
        return this.metaNativeAd.getAdCallToAction();
    }

    @Override // io.cloudx.sdk.CloudXNativeAd
    @Nullable
    public CloudXNativeAdImage getIcon() {
        Drawable preloadedIconViewDrawable = this.metaNativeAd.getPreloadedIconViewDrawable();
        if (preloadedIconViewDrawable != null) {
            return new CloudXNativeAdImage(preloadedIconViewDrawable, null, 2, null);
        }
        return null;
    }

    @Override // io.cloudx.sdk.CloudXNativeAd
    @Nullable
    public CloudXNativeAdImage getMainImage() {
        return this.mainImage;
    }

    @Override // io.cloudx.sdk.CloudXNativeAd
    public float getMediaContentAspectRatio() {
        int mediaHeight = this.metaMediaView.getMediaHeight();
        if (mediaHeight <= 0) {
            return 0.0f;
        }
        return this.metaMediaView.getMediaWidth() / mediaHeight;
    }

    @Override // io.cloudx.sdk.CloudXNativeAd
    @NotNull
    public View getMediaView() {
        return this.metaMediaView;
    }

    @Override // io.cloudx.sdk.CloudXNativeAd
    @NotNull
    public View getOptionsView() {
        return this.metaAdOptionsView;
    }

    @Override // io.cloudx.sdk.CloudXNativeAd
    @Nullable
    public Double getStarRating() {
        return this.starRating;
    }

    @Override // io.cloudx.sdk.CloudXNativeAd
    @Nullable
    public String getTitle() {
        return this.metaNativeAd.getAdHeadline();
    }

    @Override // io.cloudx.sdk.CloudXNativeAd
    public double getVideoDuration() {
        int videoDuration = this.metaMediaView.getVideoDuration();
        if (videoDuration > 0) {
            return ((double) videoDuration) / 1000.0d;
        }
        return 0.0d;
    }

    @Override // io.cloudx.sdk.CloudXNativeAd
    public boolean isExpired() {
        return this.metaNativeAd.isAdInvalidated();
    }

    @Override // io.cloudx.sdk.CloudXNativeAd
    public boolean isVideoContent() {
        return this.metaMediaView.isVideoContent();
    }

    @Override // io.cloudx.sdk.CloudXNativeAd
    public boolean prepareForInteraction(@NotNull List<? extends View> clickableViews, @NotNull ViewGroup container) {
        Intrinsics.checkNotNullParameter(clickableViews, "clickableViews");
        Intrinsics.checkNotNullParameter(container, "container");
        try {
            this.metaNativeAd.registerViewForInteraction(container, this.metaMediaView, clickableViews);
            return true;
        } catch (Exception e) {
            this.logger.e("prepareForInteraction failed", e);
            return false;
        }
    }
}
