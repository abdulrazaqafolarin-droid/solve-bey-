package io.cloudx.sdk.internal.ads.nativead;

import io.cloudx.sdk.CloudXNativeAd;
import io.cloudx.sdk.internal.ads.CXAdapterDelegate;
import kotlin.Metadata;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NativeAdapterDelegate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegate;", "Lio/cloudx/sdk/internal/ads/CXAdapterDelegate;", "event", "Lkotlinx/coroutines/flow/SharedFlow;", "Lio/cloudx/sdk/internal/ads/nativead/NativeAdapterDelegateEvent;", "getEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "loadedNativeAd", "Lio/cloudx/sdk/CloudXNativeAd;", "getLoadedNativeAd", "()Lio/cloudx/sdk/CloudXNativeAd;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface NativeAdapterDelegate extends CXAdapterDelegate {

    /* JADX INFO: compiled from: NativeAdapterDelegate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Nullable
        public static CloudXNativeAd getNativeAd(@NotNull NativeAdapterDelegate nativeAdapterDelegate) {
            return CXAdapterDelegate.DefaultImpls.getNativeAd(nativeAdapterDelegate);
        }
    }

    @NotNull
    SharedFlow<NativeAdapterDelegateEvent> getEvent();

    @Nullable
    CloudXNativeAd getLoadedNativeAd();
}
