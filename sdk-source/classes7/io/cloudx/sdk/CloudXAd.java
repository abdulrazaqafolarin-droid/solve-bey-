package io.cloudx.sdk;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXAd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lio/cloudx/sdk/CloudXAd;", "", "adFormat", "Lio/cloudx/sdk/CloudXAdFormat;", "getAdFormat", "()Lio/cloudx/sdk/CloudXAdFormat;", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", "getAdUnitId", "()Ljava/lang/String;", "placement", "getPlacement", "networkName", "getNetworkName", "networkPlacement", "getNetworkPlacement", "revenue", "", "getRevenue", "()D", "nativeAd", "Lio/cloudx/sdk/CloudXNativeAd;", "getNativeAd", "()Lio/cloudx/sdk/CloudXNativeAd;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CloudXAd {

    /* JADX INFO: compiled from: CloudXAd.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Nullable
        public static CloudXNativeAd getNativeAd(@NotNull CloudXAd cloudXAd) {
            return null;
        }
    }

    @NotNull
    CloudXAdFormat getAdFormat();

    @NotNull
    String getAdUnitId();

    @Nullable
    CloudXNativeAd getNativeAd();

    @NotNull
    String getNetworkName();

    @Nullable
    String getNetworkPlacement();

    @Nullable
    String getPlacement();

    double getRevenue();
}
