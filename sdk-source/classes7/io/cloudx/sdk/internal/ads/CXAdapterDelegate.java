package io.cloudx.sdk.internal.ads;

import io.cloudx.sdk.CloudXAd;
import io.cloudx.sdk.CloudXDestroyable;
import io.cloudx.sdk.CloudXNativeAd;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CXAdapterDelegate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u000e\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/cloudx/sdk/internal/ads/CXAdapterDelegate;", "Lio/cloudx/sdk/internal/ads/LastErrorEvent;", "Lio/cloudx/sdk/CloudXDestroyable;", "Lio/cloudx/sdk/CloudXAd;", "load", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CXAdapterDelegate extends LastErrorEvent, CloudXDestroyable, CloudXAd {

    /* JADX INFO: compiled from: CXAdapterDelegate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Nullable
        public static CloudXNativeAd getNativeAd(@NotNull CXAdapterDelegate cXAdapterDelegate) {
            return CloudXAd.DefaultImpls.getNativeAd(cXAdapterDelegate);
        }
    }

    @Nullable
    Object load(@NotNull Continuation<? super Boolean> continuation);
}
