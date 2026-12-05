package io.cloudx.sdk.internal.ads.banner;

import io.cloudx.sdk.CloudXNativeAd;
import io.cloudx.sdk.internal.ads.CXAdapterDelegate;
import kotlin.Metadata;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BannerAdapterDelegate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegate;", "Lio/cloudx/sdk/internal/ads/CXAdapterDelegate;", "event", "Lkotlinx/coroutines/flow/SharedFlow;", "Lio/cloudx/sdk/internal/ads/banner/BannerAdapterDelegateEvent;", "getEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BannerAdapterDelegate extends CXAdapterDelegate {

    /* JADX INFO: compiled from: BannerAdapterDelegate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Nullable
        public static CloudXNativeAd getNativeAd(@NotNull BannerAdapterDelegate bannerAdapterDelegate) {
            return CXAdapterDelegate.DefaultImpls.getNativeAd(bannerAdapterDelegate);
        }
    }

    @NotNull
    SharedFlow<BannerAdapterDelegateEvent> getEvent();
}
