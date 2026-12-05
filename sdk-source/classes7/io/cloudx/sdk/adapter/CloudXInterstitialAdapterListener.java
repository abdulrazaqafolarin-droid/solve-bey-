package io.cloudx.sdk.adapter;

import android.os.Bundle;
import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXInterstitialAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0014\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "Lio/cloudx/sdk/adapter/CloudXAdapterErrorListener;", "onAdLoaded", "", "extraInfo", "Landroid/os/Bundle;", "onAdDisplayed", "onAdImpression", "onAdClicked", "onAdHidden", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface CloudXInterstitialAdapterListener extends CloudXAdapterErrorListener {

    /* JADX INFO: compiled from: CloudXInterstitialAdapter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void onAdClicked$default(CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdClicked");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXInterstitialAdapterListener.onAdClicked(bundle);
        }

        public static /* synthetic */ void onAdDisplayed$default(CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdDisplayed");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXInterstitialAdapterListener.onAdDisplayed(bundle);
        }

        public static /* synthetic */ void onAdHidden$default(CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdHidden");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXInterstitialAdapterListener.onAdHidden(bundle);
        }

        public static /* synthetic */ void onAdImpression$default(CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdImpression");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXInterstitialAdapterListener.onAdImpression(bundle);
        }

        public static /* synthetic */ void onAdLoaded$default(CloudXInterstitialAdapterListener cloudXInterstitialAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdLoaded");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXInterstitialAdapterListener.onAdLoaded(bundle);
        }
    }

    void onAdClicked(@Nullable Bundle extraInfo);

    void onAdDisplayed(@Nullable Bundle extraInfo);

    void onAdHidden(@Nullable Bundle extraInfo);

    void onAdImpression(@Nullable Bundle extraInfo);

    void onAdLoaded(@Nullable Bundle extraInfo);
}
