package io.cloudx.sdk.internal;

import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.adapter.CloudXAdViewSize;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdType.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0000¨\u0006\u0005"}, d2 = {"size", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "Lio/cloudx/sdk/internal/AdType;", "toCloudXAdFormat", "Lio/cloudx/sdk/CloudXAdFormat;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AdTypeKt {
    @NotNull
    public static final CloudXAdViewSize size(@NotNull AdType adType) {
        Intrinsics.checkNotNullParameter(adType, "<this>");
        if (adType instanceof AdType.Banner) {
            return ((AdType.Banner) adType).getSize();
        }
        throw new IllegalStateException(("size() called on non-Banner AdType: " + adType).toString());
    }

    @NotNull
    public static final CloudXAdFormat toCloudXAdFormat(@NotNull AdType adType) {
        Intrinsics.checkNotNullParameter(adType, "<this>");
        if (Intrinsics.areEqual(adType, AdType.Banner.Standard.INSTANCE)) {
            return CloudXAdFormat.INSTANCE.getBANNER();
        }
        if (Intrinsics.areEqual(adType, AdType.Banner.MREC.INSTANCE)) {
            return CloudXAdFormat.INSTANCE.getMREC();
        }
        if (Intrinsics.areEqual(adType, AdType.Interstitial.INSTANCE)) {
            return CloudXAdFormat.INSTANCE.getINTERSTITIAL();
        }
        if (Intrinsics.areEqual(adType, AdType.Rewarded.INSTANCE)) {
            return CloudXAdFormat.INSTANCE.getREWARDED();
        }
        if (Intrinsics.areEqual(adType, AdType.Native.INSTANCE)) {
            return CloudXAdFormat.INSTANCE.getNATIVE();
        }
        throw new NoWhenBranchMatchedException();
    }
}
