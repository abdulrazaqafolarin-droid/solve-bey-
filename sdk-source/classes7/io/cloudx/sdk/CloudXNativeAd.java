package io.cloudx.sdk;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXNativeAd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010'\u001a\u00020!2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00130)2\u0006\u0010*\u001a\u00020+H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0012\u0010\u0018\u001a\u00020\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001dX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0012\u0010 \u001a\u00020!X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\"R\u0014\u0010#\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\"R\u0014\u0010$\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006,"}, d2 = {"Lio/cloudx/sdk/CloudXNativeAd;", "", "title", "", "getTitle", "()Ljava/lang/String;", "advertiser", "getAdvertiser", "body", "getBody", "callToAction", "getCallToAction", "icon", "Lio/cloudx/sdk/CloudXNativeAdImage;", "getIcon", "()Lio/cloudx/sdk/CloudXNativeAdImage;", "mainImage", "getMainImage", "mediaView", "Landroid/view/View;", "getMediaView", "()Landroid/view/View;", "optionsView", "getOptionsView", "mediaContentAspectRatio", "", "getMediaContentAspectRatio", "()F", "starRating", "", "getStarRating", "()Ljava/lang/Double;", "isExpired", "", "()Z", "isVideoContent", "videoDuration", "getVideoDuration", "()D", "prepareForInteraction", "clickableViews", "", "container", "Landroid/view/ViewGroup;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CloudXNativeAd {

    /* JADX INFO: compiled from: CloudXNativeAd.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static double getVideoDuration(@NotNull CloudXNativeAd cloudXNativeAd) {
            return 0.0d;
        }

        public static boolean isVideoContent(@NotNull CloudXNativeAd cloudXNativeAd) {
            return false;
        }
    }

    @Nullable
    String getAdvertiser();

    @Nullable
    String getBody();

    @Nullable
    String getCallToAction();

    @Nullable
    CloudXNativeAdImage getIcon();

    @Nullable
    CloudXNativeAdImage getMainImage();

    float getMediaContentAspectRatio();

    @Nullable
    View getMediaView();

    @Nullable
    View getOptionsView();

    @Nullable
    Double getStarRating();

    @Nullable
    String getTitle();

    double getVideoDuration();

    boolean isExpired();

    boolean isVideoContent();

    boolean prepareForInteraction(@NotNull List<? extends View> clickableViews, @NotNull ViewGroup container);
}
