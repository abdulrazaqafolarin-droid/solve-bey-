package io.cloudx.sdk.internal;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.CloudXAd;
import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.CloudXNativeAd;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CXAd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\\\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b,\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010)\u001a\u0004\b0\u0010\u0012R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u0019¨\u00067"}, d2 = {"Lio/cloudx/sdk/internal/CloudXAdDto;", "Lio/cloudx/sdk/CloudXAd;", "Lio/cloudx/sdk/CloudXAdFormat;", "adFormat", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "placement", "networkName", "networkPlacement", "", "revenue", "Lio/cloudx/sdk/CloudXNativeAd;", "nativeAd", "<init>", "(Lio/cloudx/sdk/CloudXAdFormat;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLio/cloudx/sdk/CloudXNativeAd;)V", "component1", "()Lio/cloudx/sdk/CloudXAdFormat;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()D", "component7", "()Lio/cloudx/sdk/CloudXNativeAd;", "copy", "(Lio/cloudx/sdk/CloudXAdFormat;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLio/cloudx/sdk/CloudXNativeAd;)Lio/cloudx/sdk/internal/CloudXAdDto;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/CloudXAdFormat;", "getAdFormat", "b", "Ljava/lang/String;", "getAdUnitId", "c", "getPlacement", "d", "getNetworkName", "e", "getNetworkPlacement", "f", "D", "getRevenue", "g", "Lio/cloudx/sdk/CloudXNativeAd;", "getNativeAd", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CloudXAdDto implements CloudXAd {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final CloudXAdFormat adFormat;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String placement;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String networkName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String networkPlacement;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final double revenue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final CloudXNativeAd nativeAd;

    public CloudXAdDto(@NotNull CloudXAdFormat adFormat, @NotNull String adUnitId, @Nullable String str, @NotNull String networkName, @Nullable String str2, double d, @Nullable CloudXNativeAd cloudXNativeAd) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(networkName, "networkName");
        this.adFormat = adFormat;
        this.adUnitId = adUnitId;
        this.placement = str;
        this.networkName = networkName;
        this.networkPlacement = str2;
        this.revenue = d;
        this.nativeAd = cloudXNativeAd;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CloudXAdFormat getAdFormat() {
        return this.adFormat;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlacement() {
        return this.placement;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNetworkName() {
        return this.networkName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNetworkPlacement() {
        return this.networkPlacement;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final double getRevenue() {
        return this.revenue;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CloudXNativeAd getNativeAd() {
        return this.nativeAd;
    }

    @NotNull
    public final CloudXAdDto copy(@NotNull CloudXAdFormat adFormat, @NotNull String adUnitId, @Nullable String placement, @NotNull String networkName, @Nullable String networkPlacement, double revenue, @Nullable CloudXNativeAd nativeAd) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(networkName, "networkName");
        return new CloudXAdDto(adFormat, adUnitId, placement, networkName, networkPlacement, revenue, nativeAd);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudXAdDto)) {
            return false;
        }
        CloudXAdDto cloudXAdDto = (CloudXAdDto) other;
        return Intrinsics.areEqual(this.adFormat, cloudXAdDto.adFormat) && Intrinsics.areEqual(this.adUnitId, cloudXAdDto.adUnitId) && Intrinsics.areEqual(this.placement, cloudXAdDto.placement) && Intrinsics.areEqual(this.networkName, cloudXAdDto.networkName) && Intrinsics.areEqual(this.networkPlacement, cloudXAdDto.networkPlacement) && Double.compare(this.revenue, cloudXAdDto.revenue) == 0 && Intrinsics.areEqual(this.nativeAd, cloudXAdDto.nativeAd);
    }

    @Override // io.cloudx.sdk.CloudXAd
    @NotNull
    public CloudXAdFormat getAdFormat() {
        return this.adFormat;
    }

    @Override // io.cloudx.sdk.CloudXAd
    @NotNull
    public String getAdUnitId() {
        return this.adUnitId;
    }

    @Override // io.cloudx.sdk.CloudXAd
    @Nullable
    public CloudXNativeAd getNativeAd() {
        return this.nativeAd;
    }

    @Override // io.cloudx.sdk.CloudXAd
    @NotNull
    public String getNetworkName() {
        return this.networkName;
    }

    @Override // io.cloudx.sdk.CloudXAd
    @Nullable
    public String getNetworkPlacement() {
        return this.networkPlacement;
    }

    @Override // io.cloudx.sdk.CloudXAd
    @Nullable
    public String getPlacement() {
        return this.placement;
    }

    @Override // io.cloudx.sdk.CloudXAd
    public double getRevenue() {
        return this.revenue;
    }

    public int hashCode() {
        int iHashCode = ((this.adFormat.hashCode() * 31) + this.adUnitId.hashCode()) * 31;
        String str = this.placement;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.networkName.hashCode()) * 31;
        String str2 = this.networkPlacement;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Double.hashCode(this.revenue)) * 31;
        CloudXNativeAd cloudXNativeAd = this.nativeAd;
        return iHashCode3 + (cloudXNativeAd != null ? cloudXNativeAd.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CloudXAdDto(adFormat=" + this.adFormat + ", adUnitId=" + this.adUnitId + ", placement=" + this.placement + ", networkName=" + this.networkName + ", networkPlacement=" + this.networkPlacement + ", revenue=" + this.revenue + ", nativeAd=" + this.nativeAd + ')';
    }

    public /* synthetic */ CloudXAdDto(CloudXAdFormat cloudXAdFormat, String str, String str2, String str3, String str4, double d, CloudXNativeAd cloudXNativeAd, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cloudXAdFormat, str, str2, str3, str4, d, (i & 64) != 0 ? null : cloudXNativeAd);
    }
}
