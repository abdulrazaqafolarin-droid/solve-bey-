package io.cloudx.sdk.internal.ilrd.model;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.internal.AdType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IlrdProviderEvent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b#\b\u0080\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0019J\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u0019J\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u0019J\u0012\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010\u0019J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010\u0019J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010\u0019J\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010\u0019J´\u0001\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b*\u0010\u0019J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b;\u00106\u001a\u0004\b<\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b=\u00106\u001a\u0004\b>\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b?\u00106\u001a\u0004\b@\u0010\u0019R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bA\u00106\u001a\u0004\bB\u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bC\u00106\u001a\u0004\bD\u0010\u0019R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bE\u00106\u001a\u0004\bF\u0010\u0019R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010#R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bJ\u00106\u001a\u0004\bK\u0010\u0019R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bL\u00106\u001a\u0004\bM\u0010\u0019R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bN\u00106\u001a\u0004\bO\u0010\u0019R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bP\u00106\u001a\u0004\bQ\u0010\u0019¨\u0006R"}, d2 = {"Lio/cloudx/sdk/internal/ilrd/model/IlrdProviderEvent;", "", "", "timestamp", "", "platform", "", "revenue", "precision", "countryCode", "networkName", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "thirdPartyAdPlacementId", "rawAdFormat", "Lio/cloudx/sdk/internal/AdType;", "adFormat", "creativeId", "networkPlacement", "userSegment", "id", "<init>", "(JLjava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/AdType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Double;", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "()Lio/cloudx/sdk/internal/AdType;", "component11", "component12", "component13", "component14", "copy", "(JLjava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/AdType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/cloudx/sdk/internal/ilrd/model/IlrdProviderEvent;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getTimestamp", "b", "Ljava/lang/String;", "getPlatform", "c", "Ljava/lang/Double;", "getRevenue", "d", "getPrecision", "e", "getCountryCode", "f", "getNetworkName", "g", "getAdUnitId", "h", "getThirdPartyAdPlacementId", "i", "getRawAdFormat", "j", "Lio/cloudx/sdk/internal/AdType;", "getAdFormat", "k", "getCreativeId", "l", "getNetworkPlacement", "m", "getUserSegment", "n", "getId", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class IlrdProviderEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long timestamp;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String platform;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Double revenue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String precision;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String countryCode;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String networkName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String adUnitId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final String thirdPartyAdPlacementId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final String rawAdFormat;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final AdType adFormat;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final String creativeId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final String networkPlacement;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    @Nullable
    public final String userSegment;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    @Nullable
    public final String id;

    public IlrdProviderEvent(long j, @NotNull String platform, @Nullable Double d, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable AdType adType, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.timestamp = j;
        this.platform = platform;
        this.revenue = d;
        this.precision = str;
        this.countryCode = str2;
        this.networkName = str3;
        this.adUnitId = str4;
        this.thirdPartyAdPlacementId = str5;
        this.rawAdFormat = str6;
        this.adFormat = adType;
        this.creativeId = str7;
        this.networkPlacement = str8;
        this.userSegment = str9;
        this.id = str10;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AdType getAdFormat() {
        return this.adFormat;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCreativeId() {
        return this.creativeId;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getNetworkPlacement() {
        return this.networkPlacement;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getUserSegment() {
        return this.userSegment;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getRevenue() {
        return this.revenue;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrecision() {
        return this.precision;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNetworkName() {
        return this.networkName;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getThirdPartyAdPlacementId() {
        return this.thirdPartyAdPlacementId;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRawAdFormat() {
        return this.rawAdFormat;
    }

    @NotNull
    public final IlrdProviderEvent copy(long timestamp, @NotNull String platform, @Nullable Double revenue, @Nullable String precision, @Nullable String countryCode, @Nullable String networkName, @Nullable String adUnitId, @Nullable String thirdPartyAdPlacementId, @Nullable String rawAdFormat, @Nullable AdType adFormat, @Nullable String creativeId, @Nullable String networkPlacement, @Nullable String userSegment, @Nullable String id) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        return new IlrdProviderEvent(timestamp, platform, revenue, precision, countryCode, networkName, adUnitId, thirdPartyAdPlacementId, rawAdFormat, adFormat, creativeId, networkPlacement, userSegment, id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IlrdProviderEvent)) {
            return false;
        }
        IlrdProviderEvent ilrdProviderEvent = (IlrdProviderEvent) other;
        return this.timestamp == ilrdProviderEvent.timestamp && Intrinsics.areEqual(this.platform, ilrdProviderEvent.platform) && Intrinsics.areEqual((Object) this.revenue, (Object) ilrdProviderEvent.revenue) && Intrinsics.areEqual(this.precision, ilrdProviderEvent.precision) && Intrinsics.areEqual(this.countryCode, ilrdProviderEvent.countryCode) && Intrinsics.areEqual(this.networkName, ilrdProviderEvent.networkName) && Intrinsics.areEqual(this.adUnitId, ilrdProviderEvent.adUnitId) && Intrinsics.areEqual(this.thirdPartyAdPlacementId, ilrdProviderEvent.thirdPartyAdPlacementId) && Intrinsics.areEqual(this.rawAdFormat, ilrdProviderEvent.rawAdFormat) && Intrinsics.areEqual(this.adFormat, ilrdProviderEvent.adFormat) && Intrinsics.areEqual(this.creativeId, ilrdProviderEvent.creativeId) && Intrinsics.areEqual(this.networkPlacement, ilrdProviderEvent.networkPlacement) && Intrinsics.areEqual(this.userSegment, ilrdProviderEvent.userSegment) && Intrinsics.areEqual(this.id, ilrdProviderEvent.id);
    }

    @Nullable
    public final AdType getAdFormat() {
        return this.adFormat;
    }

    @Nullable
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @Nullable
    public final String getCountryCode() {
        return this.countryCode;
    }

    @Nullable
    public final String getCreativeId() {
        return this.creativeId;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getNetworkName() {
        return this.networkName;
    }

    @Nullable
    public final String getNetworkPlacement() {
        return this.networkPlacement;
    }

    @NotNull
    public final String getPlatform() {
        return this.platform;
    }

    @Nullable
    public final String getPrecision() {
        return this.precision;
    }

    @Nullable
    public final String getRawAdFormat() {
        return this.rawAdFormat;
    }

    @Nullable
    public final Double getRevenue() {
        return this.revenue;
    }

    @Nullable
    public final String getThirdPartyAdPlacementId() {
        return this.thirdPartyAdPlacementId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    public final String getUserSegment() {
        return this.userSegment;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.timestamp) * 31) + this.platform.hashCode()) * 31;
        Double d = this.revenue;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.precision;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.countryCode;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.networkName;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.adUnitId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.thirdPartyAdPlacementId;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.rawAdFormat;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        AdType adType = this.adFormat;
        int iHashCode9 = (iHashCode8 + (adType == null ? 0 : adType.hashCode())) * 31;
        String str7 = this.creativeId;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.networkPlacement;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.userSegment;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.id;
        return iHashCode12 + (str10 != null ? str10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IlrdProviderEvent(timestamp=" + this.timestamp + ", platform=" + this.platform + ", revenue=" + this.revenue + ", precision=" + this.precision + ", countryCode=" + this.countryCode + ", networkName=" + this.networkName + ", adUnitId=" + this.adUnitId + ", thirdPartyAdPlacementId=" + this.thirdPartyAdPlacementId + ", rawAdFormat=" + this.rawAdFormat + ", adFormat=" + this.adFormat + ", creativeId=" + this.creativeId + ", networkPlacement=" + this.networkPlacement + ", userSegment=" + this.userSegment + ", id=" + this.id + ')';
    }
}
