package io.cloudx.sdk.internal.telemetry;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TelemetryAuctionContext.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0080\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J`\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0010J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b)\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\"\u001a\u0004\b/\u0010\u0010¨\u00060"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "", "", "auctionId", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "adUnitType", "adUnitName", "placement", "customData", "winningBidderName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAuctionId", "b", "getAdUnitId", "c", "getAdUnitType", "d", "getAdUnitName", "e", "getPlacement", "f", "getCustomData", "g", "getWinningBidderName", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTelemetryAuctionContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryAuctionContext.kt\nio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
public final /* data */ class TelemetryAuctionContext {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String auctionId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String adUnitType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String adUnitName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String placement;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String customData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String winningBidderName;

    public TelemetryAuctionContext(@NotNull String auctionId, @NotNull String adUnitId, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        this.auctionId = auctionId;
        this.adUnitId = adUnitId;
        this.adUnitType = str;
        this.adUnitName = str2;
        this.placement = str3;
        this.customData = str4;
        this.winningBidderName = str5;
    }

    public static /* synthetic */ TelemetryAuctionContext copy$default(TelemetryAuctionContext telemetryAuctionContext, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = telemetryAuctionContext.auctionId;
        }
        if ((i & 2) != 0) {
            str2 = telemetryAuctionContext.adUnitId;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = telemetryAuctionContext.adUnitType;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = telemetryAuctionContext.adUnitName;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = telemetryAuctionContext.placement;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = telemetryAuctionContext.customData;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = telemetryAuctionContext.winningBidderName;
        }
        return telemetryAuctionContext.copy(str, str8, str9, str10, str11, str12, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAuctionId() {
        return this.auctionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAdUnitType() {
        return this.adUnitType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAdUnitName() {
        return this.adUnitName;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlacement() {
        return this.placement;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCustomData() {
        return this.customData;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getWinningBidderName() {
        return this.winningBidderName;
    }

    @NotNull
    public final TelemetryAuctionContext copy(@NotNull String auctionId, @NotNull String adUnitId, @Nullable String adUnitType, @Nullable String adUnitName, @Nullable String placement, @Nullable String customData, @Nullable String winningBidderName) {
        Intrinsics.checkNotNullParameter(auctionId, "auctionId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        return new TelemetryAuctionContext(auctionId, adUnitId, adUnitType, adUnitName, placement, customData, winningBidderName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryAuctionContext)) {
            return false;
        }
        TelemetryAuctionContext telemetryAuctionContext = (TelemetryAuctionContext) other;
        return Intrinsics.areEqual(this.auctionId, telemetryAuctionContext.auctionId) && Intrinsics.areEqual(this.adUnitId, telemetryAuctionContext.adUnitId) && Intrinsics.areEqual(this.adUnitType, telemetryAuctionContext.adUnitType) && Intrinsics.areEqual(this.adUnitName, telemetryAuctionContext.adUnitName) && Intrinsics.areEqual(this.placement, telemetryAuctionContext.placement) && Intrinsics.areEqual(this.customData, telemetryAuctionContext.customData) && Intrinsics.areEqual(this.winningBidderName, telemetryAuctionContext.winningBidderName);
    }

    @NotNull
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @Nullable
    public final String getAdUnitName() {
        return this.adUnitName;
    }

    @Nullable
    public final String getAdUnitType() {
        return this.adUnitType;
    }

    @NotNull
    public final String getAuctionId() {
        return this.auctionId;
    }

    @Nullable
    public final String getCustomData() {
        return this.customData;
    }

    @Nullable
    public final String getPlacement() {
        return this.placement;
    }

    @Nullable
    public final String getWinningBidderName() {
        return this.winningBidderName;
    }

    public int hashCode() {
        int iHashCode = ((this.auctionId.hashCode() * 31) + this.adUnitId.hashCode()) * 31;
        String str = this.adUnitType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.adUnitName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.placement;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.customData;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.winningBidderName;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("auctionId", this.auctionId);
        jSONObject.put(HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, this.adUnitId);
        String str = this.adUnitType;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                jSONObject.put("adUnitType", str);
            }
        }
        String str2 = this.adUnitName;
        if (str2 != null) {
            if (StringsKt.isBlank(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                jSONObject.put("adUnitName", str2);
            }
        }
        String str3 = this.placement;
        if (str3 != null) {
            if (StringsKt.isBlank(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                jSONObject.put("placement", str3);
            }
        }
        String str4 = this.customData;
        if (str4 != null) {
            if (StringsKt.isBlank(str4)) {
                str4 = null;
            }
            if (str4 != null) {
                jSONObject.put("customData", str4);
            }
        }
        String str5 = this.winningBidderName;
        if (str5 != null) {
            String str6 = StringsKt.isBlank(str5) ? null : str5;
            if (str6 != null) {
                jSONObject.put("winningBidderName", str6);
            }
        }
        return jSONObject;
    }

    @NotNull
    public String toString() {
        return "TelemetryAuctionContext(auctionId=" + this.auctionId + ", adUnitId=" + this.adUnitId + ", adUnitType=" + this.adUnitType + ", adUnitName=" + this.adUnitName + ", placement=" + this.placement + ", customData=" + this.customData + ", winningBidderName=" + this.winningBidderName + ')';
    }

    public /* synthetic */ TelemetryAuctionContext(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7);
    }
}
