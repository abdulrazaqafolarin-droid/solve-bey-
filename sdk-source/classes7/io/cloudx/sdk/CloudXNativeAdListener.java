package io.cloudx.sdk;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXNativeAdListener.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u0010"}, d2 = {"Lio/cloudx/sdk/CloudXNativeAdListener;", "", "onNativeAdLoaded", "", "adView", "Lio/cloudx/sdk/CloudXNativeAdView;", "ad", "Lio/cloudx/sdk/CloudXAd;", "onNativeAdLoadFailed", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", MRAIDPresenter.ERROR, "Lio/cloudx/sdk/CloudXError;", "onNativeAdClicked", "onNativeAdExpired", "onNativeAdClosed", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CloudXNativeAdListener {

    /* JADX INFO: compiled from: CloudXNativeAdListener.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onNativeAdClosed(@NotNull CloudXNativeAdListener cloudXNativeAdListener, @NotNull CloudXAd ad) {
            Intrinsics.checkNotNullParameter(ad, "ad");
        }

        public static void onNativeAdExpired(@NotNull CloudXNativeAdListener cloudXNativeAdListener, @NotNull CloudXAd ad) {
            Intrinsics.checkNotNullParameter(ad, "ad");
        }
    }

    void onNativeAdClicked(@NotNull CloudXAd ad);

    void onNativeAdClosed(@NotNull CloudXAd ad);

    void onNativeAdExpired(@NotNull CloudXAd ad);

    void onNativeAdLoadFailed(@NotNull String adUnitId, @NotNull CloudXError error);

    void onNativeAdLoaded(@Nullable CloudXNativeAdView adView, @NotNull CloudXAd ad);
}
