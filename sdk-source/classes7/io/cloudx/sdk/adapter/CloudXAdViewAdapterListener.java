package io.cloudx.sdk.adapter;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.RestrictTo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXAdViewAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0014\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0014\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0014\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0014\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0014\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0014\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\u000e"}, d2 = {"Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "Lio/cloudx/sdk/adapter/CloudXAdapterErrorListener;", "onAdLoaded", "", "view", "Landroid/view/View;", "extraInfo", "Landroid/os/Bundle;", "onAdDisplayed", "onAdImpression", "onAdClicked", "onAdHidden", "onAdExpanded", "onAdCollapsed", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface CloudXAdViewAdapterListener extends CloudXAdapterErrorListener {
    void onAdClicked(@Nullable Bundle extraInfo);

    void onAdCollapsed(@Nullable Bundle extraInfo);

    void onAdDisplayed(@Nullable Bundle extraInfo);

    void onAdExpanded(@Nullable Bundle extraInfo);

    void onAdHidden(@Nullable Bundle extraInfo);

    void onAdImpression(@Nullable Bundle extraInfo);

    void onAdLoaded(@NotNull View view, @Nullable Bundle extraInfo);

    /* JADX INFO: compiled from: CloudXAdViewAdapter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void onAdClicked$default(CloudXAdViewAdapterListener cloudXAdViewAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdClicked");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXAdViewAdapterListener.onAdClicked(bundle);
        }

        public static /* synthetic */ void onAdCollapsed$default(CloudXAdViewAdapterListener cloudXAdViewAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdCollapsed");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXAdViewAdapterListener.onAdCollapsed(bundle);
        }

        public static /* synthetic */ void onAdDisplayed$default(CloudXAdViewAdapterListener cloudXAdViewAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdDisplayed");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXAdViewAdapterListener.onAdDisplayed(bundle);
        }

        public static /* synthetic */ void onAdExpanded$default(CloudXAdViewAdapterListener cloudXAdViewAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdExpanded");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXAdViewAdapterListener.onAdExpanded(bundle);
        }

        public static /* synthetic */ void onAdHidden$default(CloudXAdViewAdapterListener cloudXAdViewAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdHidden");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXAdViewAdapterListener.onAdHidden(bundle);
        }

        public static /* synthetic */ void onAdImpression$default(CloudXAdViewAdapterListener cloudXAdViewAdapterListener, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdImpression");
            }
            if ((i & 1) != 0) {
                bundle = null;
            }
            cloudXAdViewAdapterListener.onAdImpression(bundle);
        }

        public static /* synthetic */ void onAdLoaded$default(CloudXAdViewAdapterListener cloudXAdViewAdapterListener, View view, Bundle bundle, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdLoaded");
            }
            if ((i & 2) != 0) {
                bundle = null;
            }
            cloudXAdViewAdapterListener.onAdLoaded(view, bundle);
        }

        public static void onAdCollapsed(@NotNull CloudXAdViewAdapterListener cloudXAdViewAdapterListener, @Nullable Bundle bundle) {
        }

        public static void onAdExpanded(@NotNull CloudXAdViewAdapterListener cloudXAdViewAdapterListener, @Nullable Bundle bundle) {
        }
    }
}
