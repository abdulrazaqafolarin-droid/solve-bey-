package io.cloudx.sdk.adapter;

import android.os.Bundle;
import androidx.annotation.RestrictTo;
import io.cloudx.sdk.CloudXNativeAd;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXNativeAdAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0014\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0014\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0014\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0014\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/adapter/CloudXNativeAdAdapterListener;", "Lio/cloudx/sdk/adapter/CloudXAdapterErrorListener;", "onNativeAdLoaded", "", "nativeAd", "Lio/cloudx/sdk/CloudXNativeAd;", "extraInfo", "Landroid/os/Bundle;", "onAdImpression", "onAdClicked", "onAdClosed", "onAdExpired", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface CloudXNativeAdAdapterListener extends CloudXAdapterErrorListener {
    void onAdClicked(@Nullable Bundle extraInfo);

    void onAdClosed(@Nullable Bundle extraInfo);

    void onAdExpired(@Nullable Bundle extraInfo);

    void onAdImpression(@Nullable Bundle extraInfo);

    void onNativeAdLoaded(@NotNull CloudXNativeAd nativeAd, @Nullable Bundle extraInfo);

    /* JADX INFO: compiled from: CloudXNativeAdAdapter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void onAdClicked$default(CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdClicked");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXNativeAdAdapterListener.onAdClicked(bundle);
        }

        public static /* synthetic */ void onAdClosed$default(CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdClosed");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXNativeAdAdapterListener.onAdClosed(bundle);
        }

        public static /* synthetic */ void onAdExpired$default(CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdExpired");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXNativeAdAdapterListener.onAdExpired(bundle);
        }

        public static /* synthetic */ void onAdImpression$default(CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdImpression");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXNativeAdAdapterListener.onAdImpression(bundle);
        }

        public static /* synthetic */ void onNativeAdLoaded$default(CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener, CloudXNativeAd cloudXNativeAd, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onNativeAdLoaded");
            }
            if ((i & 2) != 0) {
                bundle = null;
            }
            cloudXNativeAdAdapterListener.onNativeAdLoaded(cloudXNativeAd, bundle);
        }

        public static void onAdClosed(@NotNull CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener, @Nullable Bundle bundle) {
        }

        public static void onAdExpired(@NotNull CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener, @Nullable Bundle bundle) {
        }
    }
}
