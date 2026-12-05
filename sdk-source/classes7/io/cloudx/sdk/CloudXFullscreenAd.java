package io.cloudx.sdk;

import android.app.Activity;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import io.cloudx.sdk.CloudXFullscreenAdListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXFullscreenAd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\b\u0010\u0012\u001a\u00020\u0013H&J$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H&J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001a\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH&R\u001a\u0010\u0004\u001a\u0004\u0018\u00018\u0000X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u0004\u0018\u00010\nX¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u001e"}, d2 = {"Lio/cloudx/sdk/CloudXFullscreenAd;", "T", "Lio/cloudx/sdk/CloudXFullscreenAdListener;", "Lio/cloudx/sdk/CloudXDestroyable;", "listener", "getListener", "()Lio/cloudx/sdk/CloudXFullscreenAdListener;", "setListener", "(Lio/cloudx/sdk/CloudXFullscreenAdListener;)V", "revenueListener", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "getRevenueListener", "()Lio/cloudx/sdk/CloudXAdRevenueListener;", "setRevenueListener", "(Lio/cloudx/sdk/CloudXAdRevenueListener;)V", "isAdReady", "", "()Z", "load", "", "show", "activity", "Landroid/app/Activity;", "placement", "", "customData", "setExtraParameter", "key", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CloudXFullscreenAd<T extends CloudXFullscreenAdListener> extends CloudXDestroyable {

    /* JADX INFO: compiled from: CloudXFullscreenAd.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static <T extends CloudXFullscreenAdListener> void show(@NotNull CloudXFullscreenAd<T> cloudXFullscreenAd, @NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            cloudXFullscreenAd.show(activity, null, null);
        }

        public static <T extends CloudXFullscreenAdListener> void show(@NotNull CloudXFullscreenAd<T> cloudXFullscreenAd, @NotNull Activity activity, @Nullable String str) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            cloudXFullscreenAd.show(activity, str, null);
        }
    }

    @Nullable
    T getListener();

    @Nullable
    CloudXAdRevenueListener getRevenueListener();

    boolean isAdReady();

    void load();

    void setExtraParameter(@NotNull String key, @Nullable Object value);

    void setListener(@Nullable T t);

    void setRevenueListener(@Nullable CloudXAdRevenueListener cloudXAdRevenueListener);

    void show(@NotNull Activity activity);

    void show(@NotNull Activity activity, @Nullable String placement);

    void show(@NotNull Activity activity, @Nullable String placement, @Nullable String customData);
}
