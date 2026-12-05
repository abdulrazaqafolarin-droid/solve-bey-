package io.cloudx.sdk;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXNativeAdLoader.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0017\u001a\u00020\u0018H&J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0018\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0012\u0010\u001f\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010!H&J\u0012\u0010\"\u001a\u00020\u00182\b\u0010#\u001a\u0004\u0018\u00010!H&J\u001a\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010'H&J\u001a\u0010(\u001a\u00020\u00182\u0006\u0010%\u001a\u00020!2\b\u0010&\u001a\u0004\u0018\u00010'H&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u0018\u0010\u0015\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012¨\u0006)"}, d2 = {"Lio/cloudx/sdk/CloudXNativeAdLoader;", "Lio/cloudx/sdk/CloudXDestroyable;", "nativeAdListener", "Lio/cloudx/sdk/CloudXNativeAdListener;", "getNativeAdListener", "()Lio/cloudx/sdk/CloudXNativeAdListener;", "setNativeAdListener", "(Lio/cloudx/sdk/CloudXNativeAdListener;)V", "revenueListener", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "getRevenueListener", "()Lio/cloudx/sdk/CloudXAdRevenueListener;", "setRevenueListener", "(Lio/cloudx/sdk/CloudXAdRevenueListener;)V", "isVideoFullScreenDisabled", "", "()Z", "setVideoFullScreenDisabled", "(Z)V", "isStartVideoUnmuted", "setStartVideoUnmuted", "isVideoMediaControlsHidden", "setVideoMediaControlsHidden", "loadAd", "", "adView", "Lio/cloudx/sdk/CloudXNativeAdView;", "render", "ad", "Lio/cloudx/sdk/CloudXAd;", "destroy", "setPlacement", "placement", "", "setCustomData", "customData", "setExtraParameter", "key", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "", "setLocalExtraParameter", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CloudXNativeAdLoader extends CloudXDestroyable {
    void destroy(@NotNull CloudXAd ad);

    @Nullable
    CloudXNativeAdListener getNativeAdListener();

    @Nullable
    CloudXAdRevenueListener getRevenueListener();

    boolean isStartVideoUnmuted();

    boolean isVideoFullScreenDisabled();

    boolean isVideoMediaControlsHidden();

    void loadAd();

    void loadAd(@NotNull CloudXNativeAdView adView);

    void render(@NotNull CloudXNativeAdView adView, @NotNull CloudXAd ad);

    void setCustomData(@Nullable String customData);

    void setExtraParameter(@NotNull String key, @Nullable Object value);

    void setLocalExtraParameter(@NotNull String key, @Nullable Object value);

    void setNativeAdListener(@Nullable CloudXNativeAdListener cloudXNativeAdListener);

    void setPlacement(@Nullable String placement);

    void setRevenueListener(@Nullable CloudXAdRevenueListener cloudXAdRevenueListener);

    void setStartVideoUnmuted(boolean z);

    void setVideoFullScreenDisabled(boolean z);

    void setVideoMediaControlsHidden(boolean z);
}
