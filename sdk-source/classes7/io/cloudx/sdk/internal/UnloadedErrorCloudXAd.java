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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0080\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JP\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010\u0010R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u0015¨\u00060"}, d2 = {"Lio/cloudx/sdk/internal/UnloadedErrorCloudXAd;", "Lio/cloudx/sdk/CloudXAd;", "Lio/cloudx/sdk/CloudXAdFormat;", "adFormat", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "placement", "networkName", "networkPlacement", "", "revenue", "<init>", "(Lio/cloudx/sdk/CloudXAdFormat;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;D)V", "component1", "()Lio/cloudx/sdk/CloudXAdFormat;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()D", "copy", "(Lio/cloudx/sdk/CloudXAdFormat;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;D)Lio/cloudx/sdk/internal/UnloadedErrorCloudXAd;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/cloudx/sdk/CloudXAdFormat;", "getAdFormat", "b", "Ljava/lang/String;", "getAdUnitId", "c", "getPlacement", "d", "getNetworkName", "e", "getNetworkPlacement", "f", "D", "getRevenue", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UnloadedErrorCloudXAd implements CloudXAd {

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

    public UnloadedErrorCloudXAd(@NotNull CloudXAdFormat adFormat, @NotNull String adUnitId, @Nullable String str, @NotNull String networkName, @Nullable String str2, double d) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(networkName, "networkName");
        this.adFormat = adFormat;
        this.adUnitId = adUnitId;
        this.placement = str;
        this.networkName = networkName;
        this.networkPlacement = str2;
        this.revenue = d;
    }

    public static /* synthetic */ UnloadedErrorCloudXAd copy$default(UnloadedErrorCloudXAd unloadedErrorCloudXAd, CloudXAdFormat cloudXAdFormat, String str, String str2, String str3, String str4, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            cloudXAdFormat = unloadedErrorCloudXAd.adFormat;
        }
        if ((i & 2) != 0) {
            str = unloadedErrorCloudXAd.adUnitId;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = unloadedErrorCloudXAd.placement;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = unloadedErrorCloudXAd.networkName;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = unloadedErrorCloudXAd.networkPlacement;
        }
        String str8 = str4;
        if ((i & 32) != 0) {
            d = unloadedErrorCloudXAd.revenue;
        }
        return unloadedErrorCloudXAd.copy(cloudXAdFormat, str5, str6, str7, str8, d);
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

    @NotNull
    public final UnloadedErrorCloudXAd copy(@NotNull CloudXAdFormat adFormat, @NotNull String adUnitId, @Nullable String placement, @NotNull String networkName, @Nullable String networkPlacement, double revenue) {
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(networkName, "networkName");
        return new UnloadedErrorCloudXAd(adFormat, adUnitId, placement, networkName, networkPlacement, revenue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnloadedErrorCloudXAd)) {
            return false;
        }
        UnloadedErrorCloudXAd unloadedErrorCloudXAd = (UnloadedErrorCloudXAd) other;
        return Intrinsics.areEqual(this.adFormat, unloadedErrorCloudXAd.adFormat) && Intrinsics.areEqual(this.adUnitId, unloadedErrorCloudXAd.adUnitId) && Intrinsics.areEqual(this.placement, unloadedErrorCloudXAd.placement) && Intrinsics.areEqual(this.networkName, unloadedErrorCloudXAd.networkName) && Intrinsics.areEqual(this.networkPlacement, unloadedErrorCloudXAd.networkPlacement) && Double.compare(this.revenue, unloadedErrorCloudXAd.revenue) == 0;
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
        return CloudXAd.DefaultImpls.getNativeAd(this);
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
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Double.hashCode(this.revenue);
    }

    @NotNull
    public String toString() {
        return "UnloadedErrorCloudXAd(adFormat=" + this.adFormat + ", adUnitId=" + this.adUnitId + ", placement=" + this.placement + ", networkName=" + this.networkName + ", networkPlacement=" + this.networkPlacement + ", revenue=" + this.revenue + ')';
    }

    public /* synthetic */ UnloadedErrorCloudXAd(CloudXAdFormat cloudXAdFormat, String str, String str2, String str3, String str4, double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cloudXAdFormat, str, str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? 0.0d : d);
    }
}
