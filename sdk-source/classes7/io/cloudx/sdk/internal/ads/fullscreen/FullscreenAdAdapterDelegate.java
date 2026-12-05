package io.cloudx.sdk.internal.ads.fullscreen;

import android.app.Activity;
import io.cloudx.sdk.CloudXNativeAd;
import io.cloudx.sdk.internal.ads.CXAdapterDelegate;
import kotlin.Metadata;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FullscreenAdAdapterDelegate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH&J\b\u0010\n\u001a\u00020\u000bH&R\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lio/cloudx/sdk/internal/ads/fullscreen/FullscreenAdAdapterDelegate;", "Event", "Lio/cloudx/sdk/internal/ads/CXAdapterDelegate;", "show", "", "activity", "Landroid/app/Activity;", "placement", "", "customData", "isAdReady", "", "event", "Lkotlinx/coroutines/flow/SharedFlow;", "getEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FullscreenAdAdapterDelegate<Event> extends CXAdapterDelegate {

    /* JADX INFO: compiled from: FullscreenAdAdapterDelegate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Nullable
        public static <Event> CloudXNativeAd getNativeAd(@NotNull FullscreenAdAdapterDelegate<Event> fullscreenAdAdapterDelegate) {
            return CXAdapterDelegate.DefaultImpls.getNativeAd(fullscreenAdAdapterDelegate);
        }
    }

    @NotNull
    SharedFlow<Event> getEvent();

    boolean isAdReady();

    void show(@NotNull Activity activity, @Nullable String placement, @Nullable String customData);
}
