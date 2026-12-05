package io.cloudx.sdk.internal;

import io.cloudx.sdk.CloudXAd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CXAd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0000¨\u0006\u0002"}, d2 = {"toDto", "Lio/cloudx/sdk/CloudXAd;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CXAdKt {
    @NotNull
    public static final CloudXAd toDto(@NotNull CloudXAd cloudXAd) {
        Intrinsics.checkNotNullParameter(cloudXAd, "<this>");
        return new CloudXAdDto(cloudXAd.getAdFormat(), cloudXAd.getAdUnitId(), cloudXAd.getPlacement(), cloudXAd.getNetworkName(), cloudXAd.getNetworkPlacement(), cloudXAd.getRevenue(), cloudXAd.getNativeAd());
    }
}
