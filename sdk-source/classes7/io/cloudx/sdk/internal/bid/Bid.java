package io.cloudx.sdk.internal.bid;

import android.os.Bundle;
import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.internal.AdNetwork;
import io.cloudx.sdk.internal.renderer.CreativeType;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: BidResponse.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b&\b\u0080\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u0019J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u0019J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u0019J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u0019J\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u0019J\u009c\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b.\u0010\u0019J\u0010\u0010/\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b/\u0010 J\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b2\u00103R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u00105\u001a\u0004\b8\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010 R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010\"R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010$R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010&R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bK\u00105\u001a\u0004\bL\u0010\u0019R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bM\u00105\u001a\u0004\bN\u0010\u0019R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bO\u00105\u001a\u0004\bP\u0010\u0019R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bQ\u00105\u001a\u0004\bR\u0010\u0019R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bS\u00105\u001a\u0004\bT\u0010\u0019R\u0013\u0010V\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\bU\u0010\u0019¨\u0006W"}, d2 = {"Lio/cloudx/sdk/internal/bid/Bid;", "", "", "id", "adm", "", "revenue", "Lio/cloudx/sdk/internal/AdNetwork;", "adNetwork", "", "rank", "Landroid/os/Bundle;", "adapterExtras", "Lorg/json/JSONObject;", "rawJson", "Lio/cloudx/sdk/internal/renderer/CreativeType;", "creativeType", "dealId", "creativeId", "roundId", "lineItemId", "bidTelemetryPayload", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLio/cloudx/sdk/internal/AdNetwork;ILandroid/os/Bundle;Lorg/json/JSONObject;Lio/cloudx/sdk/internal/renderer/CreativeType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()D", "component4", "()Lio/cloudx/sdk/internal/AdNetwork;", "component5", "()I", "component6", "()Landroid/os/Bundle;", "component7", "()Lorg/json/JSONObject;", "component8", "()Lio/cloudx/sdk/internal/renderer/CreativeType;", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;DLio/cloudx/sdk/internal/AdNetwork;ILandroid/os/Bundle;Lorg/json/JSONObject;Lio/cloudx/sdk/internal/renderer/CreativeType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/cloudx/sdk/internal/bid/Bid;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "b", "getAdm", "c", "D", "getRevenue", "d", "Lio/cloudx/sdk/internal/AdNetwork;", "getAdNetwork", "e", "I", "getRank", "f", "Landroid/os/Bundle;", "getAdapterExtras", "g", "Lorg/json/JSONObject;", "getRawJson", "h", "Lio/cloudx/sdk/internal/renderer/CreativeType;", "getCreativeType", "i", "getDealId", "j", "getCreativeId", "k", "getRoundId", "l", "getLineItemId", "m", "getBidTelemetryPayload", "getNetworkPlacement", "networkPlacement", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Bid {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String adm;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final double revenue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AdNetwork adNetwork;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int rank;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Bundle adapterExtras;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final JSONObject rawJson;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final CreativeType creativeType;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final String dealId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final String creativeId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final String roundId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final String lineItemId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final String bidTelemetryPayload;

    public Bid(@NotNull String id, @NotNull String adm, double d, @NotNull AdNetwork adNetwork, int i, @NotNull Bundle adapterExtras, @NotNull JSONObject rawJson, @Nullable CreativeType creativeType, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull String bidTelemetryPayload) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(adNetwork, "adNetwork");
        Intrinsics.checkNotNullParameter(adapterExtras, "adapterExtras");
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        Intrinsics.checkNotNullParameter(bidTelemetryPayload, "bidTelemetryPayload");
        this.id = id;
        this.adm = adm;
        this.revenue = d;
        this.adNetwork = adNetwork;
        this.rank = i;
        this.adapterExtras = adapterExtras;
        this.rawJson = rawJson;
        this.creativeType = creativeType;
        this.dealId = str;
        this.creativeId = str2;
        this.roundId = str3;
        this.lineItemId = str4;
        this.bidTelemetryPayload = bidTelemetryPayload;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCreativeId() {
        return this.creativeId;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRoundId() {
        return this.roundId;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLineItemId() {
        return this.lineItemId;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getBidTelemetryPayload() {
        return this.bidTelemetryPayload;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdm() {
        return this.adm;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getRevenue() {
        return this.revenue;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AdNetwork getAdNetwork() {
        return this.adNetwork;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRank() {
        return this.rank;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Bundle getAdapterExtras() {
        return this.adapterExtras;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final JSONObject getRawJson() {
        return this.rawJson;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CreativeType getCreativeType() {
        return this.creativeType;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDealId() {
        return this.dealId;
    }

    @NotNull
    public final Bid copy(@NotNull String id, @NotNull String adm, double revenue, @NotNull AdNetwork adNetwork, int rank, @NotNull Bundle adapterExtras, @NotNull JSONObject rawJson, @Nullable CreativeType creativeType, @Nullable String dealId, @Nullable String creativeId, @Nullable String roundId, @Nullable String lineItemId, @NotNull String bidTelemetryPayload) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(adNetwork, "adNetwork");
        Intrinsics.checkNotNullParameter(adapterExtras, "adapterExtras");
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        Intrinsics.checkNotNullParameter(bidTelemetryPayload, "bidTelemetryPayload");
        return new Bid(id, adm, revenue, adNetwork, rank, adapterExtras, rawJson, creativeType, dealId, creativeId, roundId, lineItemId, bidTelemetryPayload);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Bid)) {
            return false;
        }
        Bid bid = (Bid) other;
        return Intrinsics.areEqual(this.id, bid.id) && Intrinsics.areEqual(this.adm, bid.adm) && Double.compare(this.revenue, bid.revenue) == 0 && Intrinsics.areEqual(this.adNetwork, bid.adNetwork) && this.rank == bid.rank && Intrinsics.areEqual(this.adapterExtras, bid.adapterExtras) && Intrinsics.areEqual(this.rawJson, bid.rawJson) && this.creativeType == bid.creativeType && Intrinsics.areEqual(this.dealId, bid.dealId) && Intrinsics.areEqual(this.creativeId, bid.creativeId) && Intrinsics.areEqual(this.roundId, bid.roundId) && Intrinsics.areEqual(this.lineItemId, bid.lineItemId) && Intrinsics.areEqual(this.bidTelemetryPayload, bid.bidTelemetryPayload);
    }

    @NotNull
    public final AdNetwork getAdNetwork() {
        return this.adNetwork;
    }

    @NotNull
    public final Bundle getAdapterExtras() {
        return this.adapterExtras;
    }

    @NotNull
    public final String getAdm() {
        return this.adm;
    }

    @NotNull
    public final String getBidTelemetryPayload() {
        return this.bidTelemetryPayload;
    }

    @Nullable
    public final String getCreativeId() {
        return this.creativeId;
    }

    @Nullable
    public final CreativeType getCreativeType() {
        return this.creativeType;
    }

    @Nullable
    public final String getDealId() {
        return this.dealId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getLineItemId() {
        return this.lineItemId;
    }

    @Nullable
    public final String getNetworkPlacement() {
        return this.adapterExtras.getString("placement_id");
    }

    public final int getRank() {
        return this.rank;
    }

    @NotNull
    public final JSONObject getRawJson() {
        return this.rawJson;
    }

    public final double getRevenue() {
        return this.revenue;
    }

    @Nullable
    public final String getRoundId() {
        return this.roundId;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.id.hashCode() * 31) + this.adm.hashCode()) * 31) + Double.hashCode(this.revenue)) * 31) + this.adNetwork.hashCode()) * 31) + Integer.hashCode(this.rank)) * 31) + this.adapterExtras.hashCode()) * 31) + this.rawJson.hashCode()) * 31;
        CreativeType creativeType = this.creativeType;
        int iHashCode2 = (iHashCode + (creativeType == null ? 0 : creativeType.hashCode())) * 31;
        String str = this.dealId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.creativeId;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.roundId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lineItemId;
        return ((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.bidTelemetryPayload.hashCode();
    }

    @NotNull
    public String toString() {
        return "Bid(id=" + this.id + ", adm=" + this.adm + ", revenue=" + this.revenue + ", adNetwork=" + this.adNetwork + ", rank=" + this.rank + ", adapterExtras=" + this.adapterExtras + ", rawJson=" + this.rawJson + ", creativeType=" + this.creativeType + ", dealId=" + this.dealId + ", creativeId=" + this.creativeId + ", roundId=" + this.roundId + ", lineItemId=" + this.lineItemId + ", bidTelemetryPayload=" + this.bidTelemetryPayload + ')';
    }

    public /* synthetic */ Bid(String str, String str2, double d, AdNetwork adNetwork, int i, Bundle bundle, JSONObject jSONObject, CreativeType creativeType, String str3, String str4, String str5, String str6, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, d, adNetwork, i, bundle, jSONObject, (i2 & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) != 0 ? null : creativeType, (i2 & 256) != 0 ? null : str3, (i2 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str4, (i2 & 1024) != 0 ? null : str5, (i2 & 2048) != 0 ? null : str6, (i2 & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0 ? "" : str7);
    }
}
