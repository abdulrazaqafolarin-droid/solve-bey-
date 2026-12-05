package io.cloudx.sdk.internal.telemetry;

import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TelemetryMetric.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u001a\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u001a-./0123456789:;<=>?@ABCDEF¨\u0006G"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "", MediationMetaData.KEY_NAME, "<init>", "(Ljava/lang/String;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "", "b", "J", "getTimestamp", "()J", "timestamp", "SdkInit", "CreateBanner", "CreateMrec", "CreateInterstitial", "CreateRewarded", "CreateNative", "BannerRefresh", "MethodLoad", "MethodShow", "LoadToBid", "BidToAuction", "SetHashedUserId", "SetUserKeyValues", "SetAppKeyValues", "SetHasUserConsent", "SetDoNotSell", "SdkInitRequest", "GeoRequest", "BidRequest", "AdapterInitAll", "AdapterInit", "BidTokenCollection", "AdapterLoad", "AdapterError", "AdapterDiscoveryFailure", "TimeToFirstAd", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterDiscoveryFailure;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterError;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterInit;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterInitAll;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterLoad;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$BannerRefresh;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$BidRequest;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$BidToAuction;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$BidTokenCollection;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateBanner;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateInterstitial;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateMrec;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateNative;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateRewarded;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$GeoRequest;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$LoadToBid;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$MethodLoad;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$MethodShow;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SdkInit;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SdkInitRequest;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SetAppKeyValues;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SetDoNotSell;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SetHasUserConsent;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SetHashedUserId;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SetUserKeyValues;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$TimeToFirstAd;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class TelemetryMetric {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long timestamp;

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000e¨\u0006 "}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterDiscoveryFailure;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "className", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", MRAIDPresenter.ERROR, "<init>", "(Ljava/lang/String;Lio/cloudx/sdk/internal/telemetry/TelemetryError;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()Ljava/lang/String;", "component2", "()Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "copy", "(Ljava/lang/String;Lio/cloudx/sdk/internal/telemetry/TelemetryError;)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterDiscoveryFailure;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Ljava/lang/String;", "getClassName", "d", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "getError", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AdapterDiscoveryFailure extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String className;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TelemetryError error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdapterDiscoveryFailure(@NotNull String className, @NotNull TelemetryError error) {
            super("adapter_discovery_failure", null);
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(error, "error");
            this.className = className;
            this.error = error;
        }

        public static /* synthetic */ AdapterDiscoveryFailure copy$default(AdapterDiscoveryFailure adapterDiscoveryFailure, String str, TelemetryError telemetryError, int i, Object obj) {
            if ((i & 1) != 0) {
                str = adapterDiscoveryFailure.className;
            }
            if ((i & 2) != 0) {
                telemetryError = adapterDiscoveryFailure.error;
            }
            return adapterDiscoveryFailure.copy(str, telemetryError);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getClassName() {
            return this.className;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TelemetryError getError() {
            return this.error;
        }

        @NotNull
        public final AdapterDiscoveryFailure copy(@NotNull String className, @NotNull TelemetryError error) {
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(error, "error");
            return new AdapterDiscoveryFailure(className, error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdapterDiscoveryFailure)) {
                return false;
            }
            AdapterDiscoveryFailure adapterDiscoveryFailure = (AdapterDiscoveryFailure) other;
            return Intrinsics.areEqual(this.className, adapterDiscoveryFailure.className) && Intrinsics.areEqual(this.error, adapterDiscoveryFailure.error);
        }

        @NotNull
        public final String getClassName() {
            return this.className;
        }

        @NotNull
        public final TelemetryError getError() {
            return this.error;
        }

        public int hashCode() {
            return (this.className.hashCode() * 31) + this.error.hashCode();
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("className", this.className);
            jSONObject.put(MRAIDPresenter.ERROR, this.error.toJson());
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "AdapterDiscoveryFailure(className=" + this.className + ", error=" + this.error + ')';
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J8\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0014¨\u0006+"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterError;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "auction", "", "auctionTelemetryPayload", "bidTelemetryPayload", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", MRAIDPresenter.ERROR, "<init>", "(Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/telemetry/TelemetryError;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "copy", "(Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/telemetry/TelemetryError;)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterError;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "getAuction", "d", "Ljava/lang/String;", "getAuctionTelemetryPayload", "e", "getBidTelemetryPayload", "f", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "getError", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AdapterError extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final TelemetryAuctionContext auction;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String auctionTelemetryPayload;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String bidTelemetryPayload;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final TelemetryError error;

        public /* synthetic */ AdapterError(TelemetryAuctionContext telemetryAuctionContext, String str, String str2, TelemetryError telemetryError, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(telemetryAuctionContext, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, telemetryError);
        }

        public static /* synthetic */ AdapterError copy$default(AdapterError adapterError, TelemetryAuctionContext telemetryAuctionContext, String str, String str2, TelemetryError telemetryError, int i, Object obj) {
            if ((i & 1) != 0) {
                telemetryAuctionContext = adapterError.auction;
            }
            if ((i & 2) != 0) {
                str = adapterError.auctionTelemetryPayload;
            }
            if ((i & 4) != 0) {
                str2 = adapterError.bidTelemetryPayload;
            }
            if ((i & 8) != 0) {
                telemetryError = adapterError.error;
            }
            return adapterError.copy(telemetryAuctionContext, str, str2, telemetryError);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TelemetryAuctionContext getAuction() {
            return this.auction;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAuctionTelemetryPayload() {
            return this.auctionTelemetryPayload;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBidTelemetryPayload() {
            return this.bidTelemetryPayload;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TelemetryError getError() {
            return this.error;
        }

        @NotNull
        public final AdapterError copy(@NotNull TelemetryAuctionContext auction, @NotNull String auctionTelemetryPayload, @NotNull String bidTelemetryPayload, @NotNull TelemetryError error) {
            Intrinsics.checkNotNullParameter(auction, "auction");
            Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
            Intrinsics.checkNotNullParameter(bidTelemetryPayload, "bidTelemetryPayload");
            Intrinsics.checkNotNullParameter(error, "error");
            return new AdapterError(auction, auctionTelemetryPayload, bidTelemetryPayload, error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdapterError)) {
                return false;
            }
            AdapterError adapterError = (AdapterError) other;
            return Intrinsics.areEqual(this.auction, adapterError.auction) && Intrinsics.areEqual(this.auctionTelemetryPayload, adapterError.auctionTelemetryPayload) && Intrinsics.areEqual(this.bidTelemetryPayload, adapterError.bidTelemetryPayload) && Intrinsics.areEqual(this.error, adapterError.error);
        }

        @NotNull
        public final TelemetryAuctionContext getAuction() {
            return this.auction;
        }

        @NotNull
        public final String getAuctionTelemetryPayload() {
            return this.auctionTelemetryPayload;
        }

        @NotNull
        public final String getBidTelemetryPayload() {
            return this.bidTelemetryPayload;
        }

        @NotNull
        public final TelemetryError getError() {
            return this.error;
        }

        public int hashCode() {
            return (((((this.auction.hashCode() * 31) + this.auctionTelemetryPayload.hashCode()) * 31) + this.bidTelemetryPayload.hashCode()) * 31) + this.error.hashCode();
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("auction", this.auction.toJson());
            if (this.auctionTelemetryPayload.length() > 0) {
                jSONObject.put("auctionTelemetryPayload", this.auctionTelemetryPayload);
            }
            if (this.bidTelemetryPayload.length() > 0) {
                jSONObject.put("bidTelemetryPayload", this.bidTelemetryPayload);
            }
            jSONObject.put(MRAIDPresenter.ERROR, this.error.toJson());
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "AdapterError(auction=" + this.auction + ", auctionTelemetryPayload=" + this.auctionTelemetryPayload + ", bidTelemetryPayload=" + this.bidTelemetryPayload + ", error=" + this.error + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdapterError(@NotNull TelemetryAuctionContext auction, @NotNull String auctionTelemetryPayload, @NotNull String bidTelemetryPayload, @NotNull TelemetryError error) {
            super("network_call_adapter_error", null);
            Intrinsics.checkNotNullParameter(auction, "auction");
            Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
            Intrinsics.checkNotNullParameter(bidTelemetryPayload, "bidTelemetryPayload");
            Intrinsics.checkNotNullParameter(error, "error");
            this.auction = auction;
            this.auctionTelemetryPayload = auctionTelemetryPayload;
            this.bidTelemetryPayload = bidTelemetryPayload;
            this.error = error;
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J0\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000eJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0012¨\u0006'"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterInit;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "adNetwork", "", "duration", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", MRAIDPresenter.ERROR, "<init>", "(Ljava/lang/String;JLio/cloudx/sdk/internal/telemetry/TelemetryError;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()Ljava/lang/String;", "component2", "()J", "component3", "()Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "copy", "(Ljava/lang/String;JLio/cloudx/sdk/internal/telemetry/TelemetryError;)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterInit;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Ljava/lang/String;", "getAdNetwork", "d", "J", "getDuration", "e", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "getError", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelemetryMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetric.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterInit\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final /* data */ class AdapterInit extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String adNetwork;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final long duration;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final TelemetryError error;

        public /* synthetic */ AdapterInit(String str, long j, TelemetryError telemetryError, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j, (i & 4) != 0 ? null : telemetryError);
        }

        public static /* synthetic */ AdapterInit copy$default(AdapterInit adapterInit, String str, long j, TelemetryError telemetryError, int i, Object obj) {
            if ((i & 1) != 0) {
                str = adapterInit.adNetwork;
            }
            if ((i & 2) != 0) {
                j = adapterInit.duration;
            }
            if ((i & 4) != 0) {
                telemetryError = adapterInit.error;
            }
            return adapterInit.copy(str, j, telemetryError);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAdNetwork() {
            return this.adNetwork;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TelemetryError getError() {
            return this.error;
        }

        @NotNull
        public final AdapterInit copy(@NotNull String adNetwork, long duration, @Nullable TelemetryError error) {
            Intrinsics.checkNotNullParameter(adNetwork, "adNetwork");
            return new AdapterInit(adNetwork, duration, error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdapterInit)) {
                return false;
            }
            AdapterInit adapterInit = (AdapterInit) other;
            return Intrinsics.areEqual(this.adNetwork, adapterInit.adNetwork) && this.duration == adapterInit.duration && Intrinsics.areEqual(this.error, adapterInit.error);
        }

        @NotNull
        public final String getAdNetwork() {
            return this.adNetwork;
        }

        public final long getDuration() {
            return this.duration;
        }

        @Nullable
        public final TelemetryError getError() {
            return this.error;
        }

        public int hashCode() {
            int iHashCode = ((this.adNetwork.hashCode() * 31) + Long.hashCode(this.duration)) * 31;
            TelemetryError telemetryError = this.error;
            return iHashCode + (telemetryError == null ? 0 : telemetryError.hashCode());
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adNetwork", this.adNetwork);
            jSONObject.put("duration", this.duration);
            TelemetryError telemetryError = this.error;
            if (telemetryError != null) {
                jSONObject.put(MRAIDPresenter.ERROR, telemetryError.toJson());
            }
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "AdapterInit(adNetwork=" + this.adNetwork + ", duration=" + this.duration + ", error=" + this.error + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdapterInit(@NotNull String adNetwork, long j, @Nullable TelemetryError telemetryError) {
            super("network_call_adapter_init", null);
            Intrinsics.checkNotNullParameter(adNetwork, "adNetwork");
            this.adNetwork = adNetwork;
            this.duration = j;
            this.error = telemetryError;
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000e¨\u0006 "}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterInitAll;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "duration", "", "adapterCount", "<init>", "(JI)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()J", "component2", "()I", "copy", "(JI)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterInitAll;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "J", "getDuration", "d", "I", "getAdapterCount", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AdapterInitAll extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long duration;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final int adapterCount;

        public AdapterInitAll(long j, int i) {
            super("adapter_init_all", null);
            this.duration = j;
            this.adapterCount = i;
        }

        public static /* synthetic */ AdapterInitAll copy$default(AdapterInitAll adapterInitAll, long j, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = adapterInitAll.duration;
            }
            if ((i2 & 2) != 0) {
                i = adapterInitAll.adapterCount;
            }
            return adapterInitAll.copy(j, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAdapterCount() {
            return this.adapterCount;
        }

        @NotNull
        public final AdapterInitAll copy(long duration, int adapterCount) {
            return new AdapterInitAll(duration, adapterCount);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdapterInitAll)) {
                return false;
            }
            AdapterInitAll adapterInitAll = (AdapterInitAll) other;
            return this.duration == adapterInitAll.duration && this.adapterCount == adapterInitAll.adapterCount;
        }

        public final int getAdapterCount() {
            return this.adapterCount;
        }

        public final long getDuration() {
            return this.duration;
        }

        public int hashCode() {
            return (Long.hashCode(this.duration) * 31) + Integer.hashCode(this.adapterCount);
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", this.duration);
            jSONObject.put("adapterCount", this.adapterCount);
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "AdapterInitAll(duration=" + this.duration + ", adapterCount=" + this.adapterCount + ')';
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JD\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0013J\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0016R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0018¨\u00062"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterLoad;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "auction", "", "auctionTelemetryPayload", "bidTelemetryPayload", "", "duration", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", MRAIDPresenter.ERROR, "<init>", "(Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;Ljava/lang/String;Ljava/lang/String;JLio/cloudx/sdk/internal/telemetry/TelemetryError;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "component2", "()Ljava/lang/String;", "component3", "component4", "()J", "component5", "()Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "copy", "(Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;Ljava/lang/String;Ljava/lang/String;JLio/cloudx/sdk/internal/telemetry/TelemetryError;)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterLoad;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "getAuction", "d", "Ljava/lang/String;", "getAuctionTelemetryPayload", "e", "getBidTelemetryPayload", "f", "J", "getDuration", "g", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "getError", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelemetryMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetric.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetric$AdapterLoad\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final /* data */ class AdapterLoad extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final TelemetryAuctionContext auction;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String auctionTelemetryPayload;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String bidTelemetryPayload;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final long duration;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final TelemetryError error;

        public /* synthetic */ AdapterLoad(TelemetryAuctionContext telemetryAuctionContext, String str, String str2, long j, TelemetryError telemetryError, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(telemetryAuctionContext, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, j, (i & 16) != 0 ? null : telemetryError);
        }

        public static /* synthetic */ AdapterLoad copy$default(AdapterLoad adapterLoad, TelemetryAuctionContext telemetryAuctionContext, String str, String str2, long j, TelemetryError telemetryError, int i, Object obj) {
            if ((i & 1) != 0) {
                telemetryAuctionContext = adapterLoad.auction;
            }
            if ((i & 2) != 0) {
                str = adapterLoad.auctionTelemetryPayload;
            }
            String str3 = str;
            if ((i & 4) != 0) {
                str2 = adapterLoad.bidTelemetryPayload;
            }
            String str4 = str2;
            if ((i & 8) != 0) {
                j = adapterLoad.duration;
            }
            long j2 = j;
            if ((i & 16) != 0) {
                telemetryError = adapterLoad.error;
            }
            return adapterLoad.copy(telemetryAuctionContext, str3, str4, j2, telemetryError);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TelemetryAuctionContext getAuction() {
            return this.auction;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAuctionTelemetryPayload() {
            return this.auctionTelemetryPayload;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBidTelemetryPayload() {
            return this.bidTelemetryPayload;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TelemetryError getError() {
            return this.error;
        }

        @NotNull
        public final AdapterLoad copy(@NotNull TelemetryAuctionContext auction, @NotNull String auctionTelemetryPayload, @NotNull String bidTelemetryPayload, long duration, @Nullable TelemetryError error) {
            Intrinsics.checkNotNullParameter(auction, "auction");
            Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
            Intrinsics.checkNotNullParameter(bidTelemetryPayload, "bidTelemetryPayload");
            return new AdapterLoad(auction, auctionTelemetryPayload, bidTelemetryPayload, duration, error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdapterLoad)) {
                return false;
            }
            AdapterLoad adapterLoad = (AdapterLoad) other;
            return Intrinsics.areEqual(this.auction, adapterLoad.auction) && Intrinsics.areEqual(this.auctionTelemetryPayload, adapterLoad.auctionTelemetryPayload) && Intrinsics.areEqual(this.bidTelemetryPayload, adapterLoad.bidTelemetryPayload) && this.duration == adapterLoad.duration && Intrinsics.areEqual(this.error, adapterLoad.error);
        }

        @NotNull
        public final TelemetryAuctionContext getAuction() {
            return this.auction;
        }

        @NotNull
        public final String getAuctionTelemetryPayload() {
            return this.auctionTelemetryPayload;
        }

        @NotNull
        public final String getBidTelemetryPayload() {
            return this.bidTelemetryPayload;
        }

        public final long getDuration() {
            return this.duration;
        }

        @Nullable
        public final TelemetryError getError() {
            return this.error;
        }

        public int hashCode() {
            int iHashCode = ((((((this.auction.hashCode() * 31) + this.auctionTelemetryPayload.hashCode()) * 31) + this.bidTelemetryPayload.hashCode()) * 31) + Long.hashCode(this.duration)) * 31;
            TelemetryError telemetryError = this.error;
            return iHashCode + (telemetryError == null ? 0 : telemetryError.hashCode());
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("auction", this.auction.toJson());
            if (this.auctionTelemetryPayload.length() > 0) {
                jSONObject.put("auctionTelemetryPayload", this.auctionTelemetryPayload);
            }
            if (this.bidTelemetryPayload.length() > 0) {
                jSONObject.put("bidTelemetryPayload", this.bidTelemetryPayload);
            }
            jSONObject.put("duration", this.duration);
            TelemetryError telemetryError = this.error;
            if (telemetryError != null) {
                jSONObject.put(MRAIDPresenter.ERROR, telemetryError.toJson());
            }
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "AdapterLoad(auction=" + this.auction + ", auctionTelemetryPayload=" + this.auctionTelemetryPayload + ", bidTelemetryPayload=" + this.bidTelemetryPayload + ", duration=" + this.duration + ", error=" + this.error + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdapterLoad(@NotNull TelemetryAuctionContext auction, @NotNull String auctionTelemetryPayload, @NotNull String bidTelemetryPayload, long j, @Nullable TelemetryError telemetryError) {
            super("network_call_adapter_load", null);
            Intrinsics.checkNotNullParameter(auction, "auction");
            Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
            Intrinsics.checkNotNullParameter(bidTelemetryPayload, "bidTelemetryPayload");
            this.auction = auction;
            this.auctionTelemetryPayload = auctionTelemetryPayload;
            this.bidTelemetryPayload = bidTelemetryPayload;
            this.duration = j;
            this.error = telemetryError;
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$BannerRefresh;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "duration", "<init>", "(J)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()J", "copy", "(J)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$BannerRefresh;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "J", "getDuration", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelemetryMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetric.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetric$BannerRefresh\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final /* data */ class BannerRefresh extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long duration;

        public BannerRefresh(long j) {
            super("method_banner_refresh", null);
            this.duration = j;
        }

        public static /* synthetic */ BannerRefresh copy$default(BannerRefresh bannerRefresh, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = bannerRefresh.duration;
            }
            return bannerRefresh.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @NotNull
        public final BannerRefresh copy(long duration) {
            return new BannerRefresh(duration);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BannerRefresh) && this.duration == ((BannerRefresh) other).duration;
        }

        public final long getDuration() {
            return this.duration;
        }

        public int hashCode() {
            return Long.hashCode(this.duration);
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", this.duration);
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "BannerRefresh(duration=" + this.duration + ')';
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$BidRequest;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;", "http", "<init>", "(Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;", "copy", "(Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$BidRequest;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;", "getHttp", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BidRequest extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final TelemetryHttp http;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BidRequest(@NotNull TelemetryHttp http) {
            super("network_call_bid_req", null);
            Intrinsics.checkNotNullParameter(http, "http");
            this.http = http;
        }

        public static /* synthetic */ BidRequest copy$default(BidRequest bidRequest, TelemetryHttp telemetryHttp, int i, Object obj) {
            if ((i & 1) != 0) {
                telemetryHttp = bidRequest.http;
            }
            return bidRequest.copy(telemetryHttp);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TelemetryHttp getHttp() {
            return this.http;
        }

        @NotNull
        public final BidRequest copy(@NotNull TelemetryHttp http) {
            Intrinsics.checkNotNullParameter(http, "http");
            return new BidRequest(http);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BidRequest) && Intrinsics.areEqual(this.http, ((BidRequest) other).http);
        }

        @NotNull
        public final TelemetryHttp getHttp() {
            return this.http;
        }

        public int hashCode() {
            return this.http.hashCode();
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() {
            return this.http.toJson();
        }

        @NotNull
        public String toString() {
            return "BidRequest(http=" + this.http + ')';
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$BidToAuction;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "duration", "<init>", "(J)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()J", "copy", "(J)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$BidToAuction;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "J", "getDuration", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelemetryMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetric.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetric$BidToAuction\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final /* data */ class BidToAuction extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long duration;

        public BidToAuction(long j) {
            super("bid_to_auction_latency", null);
            this.duration = j;
        }

        public static /* synthetic */ BidToAuction copy$default(BidToAuction bidToAuction, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = bidToAuction.duration;
            }
            return bidToAuction.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @NotNull
        public final BidToAuction copy(long duration) {
            return new BidToAuction(duration);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BidToAuction) && this.duration == ((BidToAuction) other).duration;
        }

        public final long getDuration() {
            return this.duration;
        }

        public int hashCode() {
            return Long.hashCode(this.duration);
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", this.duration);
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "BidToAuction(duration=" + this.duration + ')';
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J0\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000eJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0012¨\u0006'"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$BidTokenCollection;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "adNetwork", "", "duration", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", MRAIDPresenter.ERROR, "<init>", "(Ljava/lang/String;JLio/cloudx/sdk/internal/telemetry/TelemetryError;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()Ljava/lang/String;", "component2", "()J", "component3", "()Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "copy", "(Ljava/lang/String;JLio/cloudx/sdk/internal/telemetry/TelemetryError;)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$BidTokenCollection;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Ljava/lang/String;", "getAdNetwork", "d", "J", "getDuration", "e", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "getError", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelemetryMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetric.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetric$BidTokenCollection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final /* data */ class BidTokenCollection extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String adNetwork;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final long duration;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final TelemetryError error;

        public /* synthetic */ BidTokenCollection(String str, long j, TelemetryError telemetryError, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j, (i & 4) != 0 ? null : telemetryError);
        }

        public static /* synthetic */ BidTokenCollection copy$default(BidTokenCollection bidTokenCollection, String str, long j, TelemetryError telemetryError, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bidTokenCollection.adNetwork;
            }
            if ((i & 2) != 0) {
                j = bidTokenCollection.duration;
            }
            if ((i & 4) != 0) {
                telemetryError = bidTokenCollection.error;
            }
            return bidTokenCollection.copy(str, j, telemetryError);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAdNetwork() {
            return this.adNetwork;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TelemetryError getError() {
            return this.error;
        }

        @NotNull
        public final BidTokenCollection copy(@NotNull String adNetwork, long duration, @Nullable TelemetryError error) {
            Intrinsics.checkNotNullParameter(adNetwork, "adNetwork");
            return new BidTokenCollection(adNetwork, duration, error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BidTokenCollection)) {
                return false;
            }
            BidTokenCollection bidTokenCollection = (BidTokenCollection) other;
            return Intrinsics.areEqual(this.adNetwork, bidTokenCollection.adNetwork) && this.duration == bidTokenCollection.duration && Intrinsics.areEqual(this.error, bidTokenCollection.error);
        }

        @NotNull
        public final String getAdNetwork() {
            return this.adNetwork;
        }

        public final long getDuration() {
            return this.duration;
        }

        @Nullable
        public final TelemetryError getError() {
            return this.error;
        }

        public int hashCode() {
            int iHashCode = ((this.adNetwork.hashCode() * 31) + Long.hashCode(this.duration)) * 31;
            TelemetryError telemetryError = this.error;
            return iHashCode + (telemetryError == null ? 0 : telemetryError.hashCode());
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adNetwork", this.adNetwork);
            jSONObject.put("duration", this.duration);
            TelemetryError telemetryError = this.error;
            if (telemetryError != null) {
                jSONObject.put(MRAIDPresenter.ERROR, telemetryError.toJson());
            }
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "BidTokenCollection(adNetwork=" + this.adNetwork + ", duration=" + this.duration + ", error=" + this.error + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BidTokenCollection(@NotNull String adNetwork, long j, @Nullable TelemetryError telemetryError) {
            super("network_call_bid_token", null);
            Intrinsics.checkNotNullParameter(adNetwork, "adNetwork");
            this.adNetwork = adNetwork;
            this.duration = j;
            this.error = telemetryError;
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateBanner;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "duration", "<init>", "(J)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()J", "copy", "(J)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateBanner;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "J", "getDuration", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelemetryMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetric.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateBanner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final /* data */ class CreateBanner extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long duration;

        public CreateBanner(long j) {
            super("method_create_banner", null);
            this.duration = j;
        }

        public static /* synthetic */ CreateBanner copy$default(CreateBanner createBanner, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = createBanner.duration;
            }
            return createBanner.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @NotNull
        public final CreateBanner copy(long duration) {
            return new CreateBanner(duration);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreateBanner) && this.duration == ((CreateBanner) other).duration;
        }

        public final long getDuration() {
            return this.duration;
        }

        public int hashCode() {
            return Long.hashCode(this.duration);
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", this.duration);
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "CreateBanner(duration=" + this.duration + ')';
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateInterstitial;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "duration", "<init>", "(J)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()J", "copy", "(J)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateInterstitial;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "J", "getDuration", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelemetryMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetric.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateInterstitial\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final /* data */ class CreateInterstitial extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long duration;

        public CreateInterstitial(long j) {
            super("method_create_interstitial", null);
            this.duration = j;
        }

        public static /* synthetic */ CreateInterstitial copy$default(CreateInterstitial createInterstitial, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = createInterstitial.duration;
            }
            return createInterstitial.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @NotNull
        public final CreateInterstitial copy(long duration) {
            return new CreateInterstitial(duration);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreateInterstitial) && this.duration == ((CreateInterstitial) other).duration;
        }

        public final long getDuration() {
            return this.duration;
        }

        public int hashCode() {
            return Long.hashCode(this.duration);
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", this.duration);
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "CreateInterstitial(duration=" + this.duration + ')';
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateMrec;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "duration", "<init>", "(J)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()J", "copy", "(J)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateMrec;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "J", "getDuration", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelemetryMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetric.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateMrec\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final /* data */ class CreateMrec extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long duration;

        public CreateMrec(long j) {
            super("method_create_mrec", null);
            this.duration = j;
        }

        public static /* synthetic */ CreateMrec copy$default(CreateMrec createMrec, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = createMrec.duration;
            }
            return createMrec.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @NotNull
        public final CreateMrec copy(long duration) {
            return new CreateMrec(duration);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreateMrec) && this.duration == ((CreateMrec) other).duration;
        }

        public final long getDuration() {
            return this.duration;
        }

        public int hashCode() {
            return Long.hashCode(this.duration);
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", this.duration);
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "CreateMrec(duration=" + this.duration + ')';
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateNative;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "duration", "<init>", "(J)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()J", "copy", "(J)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateNative;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "J", "getDuration", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelemetryMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetric.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateNative\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final /* data */ class CreateNative extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long duration;

        public CreateNative(long j) {
            super("method_create_native", null);
            this.duration = j;
        }

        public static /* synthetic */ CreateNative copy$default(CreateNative createNative, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = createNative.duration;
            }
            return createNative.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @NotNull
        public final CreateNative copy(long duration) {
            return new CreateNative(duration);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreateNative) && this.duration == ((CreateNative) other).duration;
        }

        public final long getDuration() {
            return this.duration;
        }

        public int hashCode() {
            return Long.hashCode(this.duration);
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", this.duration);
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "CreateNative(duration=" + this.duration + ')';
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateRewarded;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "duration", "<init>", "(J)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()J", "copy", "(J)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateRewarded;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "J", "getDuration", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelemetryMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetric.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetric$CreateRewarded\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final /* data */ class CreateRewarded extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long duration;

        public CreateRewarded(long j) {
            super("method_create_rewarded", null);
            this.duration = j;
        }

        public static /* synthetic */ CreateRewarded copy$default(CreateRewarded createRewarded, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = createRewarded.duration;
            }
            return createRewarded.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @NotNull
        public final CreateRewarded copy(long duration) {
            return new CreateRewarded(duration);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreateRewarded) && this.duration == ((CreateRewarded) other).duration;
        }

        public final long getDuration() {
            return this.duration;
        }

        public int hashCode() {
            return Long.hashCode(this.duration);
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", this.duration);
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "CreateRewarded(duration=" + this.duration + ')';
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$GeoRequest;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;", "http", "<init>", "(Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;", "copy", "(Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$GeoRequest;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;", "getHttp", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GeoRequest extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final TelemetryHttp http;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GeoRequest(@NotNull TelemetryHttp http) {
            super("network_call_geo_req", null);
            Intrinsics.checkNotNullParameter(http, "http");
            this.http = http;
        }

        public static /* synthetic */ GeoRequest copy$default(GeoRequest geoRequest, TelemetryHttp telemetryHttp, int i, Object obj) {
            if ((i & 1) != 0) {
                telemetryHttp = geoRequest.http;
            }
            return geoRequest.copy(telemetryHttp);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TelemetryHttp getHttp() {
            return this.http;
        }

        @NotNull
        public final GeoRequest copy(@NotNull TelemetryHttp http) {
            Intrinsics.checkNotNullParameter(http, "http");
            return new GeoRequest(http);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GeoRequest) && Intrinsics.areEqual(this.http, ((GeoRequest) other).http);
        }

        @NotNull
        public final TelemetryHttp getHttp() {
            return this.http;
        }

        public int hashCode() {
            return this.http.hashCode();
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() {
            return this.http.toJson();
        }

        @NotNull
        public String toString() {
            return "GeoRequest(http=" + this.http + ')';
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$LoadToBid;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "duration", "<init>", "(J)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()J", "copy", "(J)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$LoadToBid;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "J", "getDuration", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelemetryMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetric.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetric$LoadToBid\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final /* data */ class LoadToBid extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long duration;

        public LoadToBid(long j) {
            super("ad_load_to_bid_latency", null);
            this.duration = j;
        }

        public static /* synthetic */ LoadToBid copy$default(LoadToBid loadToBid, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = loadToBid.duration;
            }
            return loadToBid.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @NotNull
        public final LoadToBid copy(long duration) {
            return new LoadToBid(duration);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadToBid) && this.duration == ((LoadToBid) other).duration;
        }

        public final long getDuration() {
            return this.duration;
        }

        public int hashCode() {
            return Long.hashCode(this.duration);
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", this.duration);
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "LoadToBid(duration=" + this.duration + ')';
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SdkInit;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "duration", "<init>", "(J)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()J", "copy", "(J)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SdkInit;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "J", "getDuration", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelemetryMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetric.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetric$SdkInit\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final /* data */ class SdkInit extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long duration;

        public SdkInit(long j) {
            super("method_init", null);
            this.duration = j;
        }

        public static /* synthetic */ SdkInit copy$default(SdkInit sdkInit, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = sdkInit.duration;
            }
            return sdkInit.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @NotNull
        public final SdkInit copy(long duration) {
            return new SdkInit(duration);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SdkInit) && this.duration == ((SdkInit) other).duration;
        }

        public final long getDuration() {
            return this.duration;
        }

        public int hashCode() {
            return Long.hashCode(this.duration);
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", this.duration);
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "SdkInit(duration=" + this.duration + ')';
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SdkInitRequest;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;", "http", "<init>", "(Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;", "copy", "(Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SdkInitRequest;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;", "getHttp", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SdkInitRequest extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final TelemetryHttp http;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SdkInitRequest(@NotNull TelemetryHttp http) {
            super("network_call_sdk_init_req", null);
            Intrinsics.checkNotNullParameter(http, "http");
            this.http = http;
        }

        public static /* synthetic */ SdkInitRequest copy$default(SdkInitRequest sdkInitRequest, TelemetryHttp telemetryHttp, int i, Object obj) {
            if ((i & 1) != 0) {
                telemetryHttp = sdkInitRequest.http;
            }
            return sdkInitRequest.copy(telemetryHttp);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TelemetryHttp getHttp() {
            return this.http;
        }

        @NotNull
        public final SdkInitRequest copy(@NotNull TelemetryHttp http) {
            Intrinsics.checkNotNullParameter(http, "http");
            return new SdkInitRequest(http);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SdkInitRequest) && Intrinsics.areEqual(this.http, ((SdkInitRequest) other).http);
        }

        @NotNull
        public final TelemetryHttp getHttp() {
            return this.http;
        }

        public int hashCode() {
            return this.http.hashCode();
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() {
            return this.http.toJson();
        }

        @NotNull
        public String toString() {
            return "SdkInitRequest(http=" + this.http + ')';
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SetAppKeyValues;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "<init>", "()V", "toJson", "Lorg/json/JSONObject;", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetAppKeyValues extends TelemetryMetric {

        @NotNull
        public static final SetAppKeyValues INSTANCE = new SetAppKeyValues();

        public SetAppKeyValues() {
            super("method_set_app_key_values", null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof SetAppKeyValues);
        }

        public int hashCode() {
            return 1941579790;
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() {
            return new JSONObject();
        }

        @NotNull
        public String toString() {
            return "SetAppKeyValues";
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SetDoNotSell;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "<init>", "()V", "toJson", "Lorg/json/JSONObject;", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetDoNotSell extends TelemetryMetric {

        @NotNull
        public static final SetDoNotSell INSTANCE = new SetDoNotSell();

        public SetDoNotSell() {
            super("method_set_do_not_sell", null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof SetDoNotSell);
        }

        public int hashCode() {
            return 2132807596;
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() {
            return new JSONObject();
        }

        @NotNull
        public String toString() {
            return "SetDoNotSell";
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SetHasUserConsent;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "<init>", "()V", "toJson", "Lorg/json/JSONObject;", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetHasUserConsent extends TelemetryMetric {

        @NotNull
        public static final SetHasUserConsent INSTANCE = new SetHasUserConsent();

        public SetHasUserConsent() {
            super("method_set_has_user_consent", null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof SetHasUserConsent);
        }

        public int hashCode() {
            return 2118844451;
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() {
            return new JSONObject();
        }

        @NotNull
        public String toString() {
            return "SetHasUserConsent";
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SetHashedUserId;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "<init>", "()V", "toJson", "Lorg/json/JSONObject;", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetHashedUserId extends TelemetryMetric {

        @NotNull
        public static final SetHashedUserId INSTANCE = new SetHashedUserId();

        public SetHashedUserId() {
            super("method_set_hashed_user_id", null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof SetHashedUserId);
        }

        public int hashCode() {
            return 1093586849;
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() {
            return new JSONObject();
        }

        @NotNull
        public String toString() {
            return "SetHashedUserId";
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$SetUserKeyValues;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "<init>", "()V", "toJson", "Lorg/json/JSONObject;", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SetUserKeyValues extends TelemetryMetric {

        @NotNull
        public static final SetUserKeyValues INSTANCE = new SetUserKeyValues();

        public SetUserKeyValues() {
            super("method_set_user_key_values", null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof SetUserKeyValues);
        }

        public int hashCode() {
            return -1983644216;
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() {
            return new JSONObject();
        }

        @NotNull
        public String toString() {
            return "SetUserKeyValues";
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$TimeToFirstAd;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "duration", "<init>", "(J)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()J", "copy", "(J)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$TimeToFirstAd;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "J", "getDuration", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelemetryMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetric.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetric$TimeToFirstAd\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final /* data */ class TimeToFirstAd extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long duration;

        public TimeToFirstAd(long j) {
            super("network_call_time_to_first_ad", null);
            this.duration = j;
        }

        public static /* synthetic */ TimeToFirstAd copy$default(TimeToFirstAd timeToFirstAd, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = timeToFirstAd.duration;
            }
            return timeToFirstAd.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @NotNull
        public final TimeToFirstAd copy(long duration) {
            return new TimeToFirstAd(duration);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TimeToFirstAd) && this.duration == ((TimeToFirstAd) other).duration;
        }

        public final long getDuration() {
            return this.duration;
        }

        public int hashCode() {
            return Long.hashCode(this.duration);
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", this.duration);
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "TimeToFirstAd(duration=" + this.duration + ')';
        }
    }

    public /* synthetic */ TelemetryMetric(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public abstract JSONObject toJson();

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J<\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u0016¨\u0006."}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$MethodLoad;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "duration", "Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "auction", "", "auctionTelemetryPayload", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", MRAIDPresenter.ERROR, "<init>", "(JLio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;Ljava/lang/String;Lio/cloudx/sdk/internal/telemetry/TelemetryError;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()J", "component2", "()Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "component3", "()Ljava/lang/String;", "component4", "()Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "copy", "(JLio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;Ljava/lang/String;Lio/cloudx/sdk/internal/telemetry/TelemetryError;)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$MethodLoad;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "J", "getDuration", "d", "Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "getAuction", "e", "Ljava/lang/String;", "getAuctionTelemetryPayload", "f", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "getError", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelemetryMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetric.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetric$MethodLoad\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final /* data */ class MethodLoad extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long duration;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final TelemetryAuctionContext auction;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String auctionTelemetryPayload;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final TelemetryError error;

        public /* synthetic */ MethodLoad(long j, TelemetryAuctionContext telemetryAuctionContext, String str, TelemetryError telemetryError, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, (i & 2) != 0 ? null : telemetryAuctionContext, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? null : telemetryError);
        }

        public static /* synthetic */ MethodLoad copy$default(MethodLoad methodLoad, long j, TelemetryAuctionContext telemetryAuctionContext, String str, TelemetryError telemetryError, int i, Object obj) {
            if ((i & 1) != 0) {
                j = methodLoad.duration;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                telemetryAuctionContext = methodLoad.auction;
            }
            TelemetryAuctionContext telemetryAuctionContext2 = telemetryAuctionContext;
            if ((i & 4) != 0) {
                str = methodLoad.auctionTelemetryPayload;
            }
            String str2 = str;
            if ((i & 8) != 0) {
                telemetryError = methodLoad.error;
            }
            return methodLoad.copy(j2, telemetryAuctionContext2, str2, telemetryError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TelemetryAuctionContext getAuction() {
            return this.auction;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAuctionTelemetryPayload() {
            return this.auctionTelemetryPayload;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TelemetryError getError() {
            return this.error;
        }

        @NotNull
        public final MethodLoad copy(long duration, @Nullable TelemetryAuctionContext auction, @NotNull String auctionTelemetryPayload, @Nullable TelemetryError error) {
            Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
            return new MethodLoad(duration, auction, auctionTelemetryPayload, error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MethodLoad)) {
                return false;
            }
            MethodLoad methodLoad = (MethodLoad) other;
            return this.duration == methodLoad.duration && Intrinsics.areEqual(this.auction, methodLoad.auction) && Intrinsics.areEqual(this.auctionTelemetryPayload, methodLoad.auctionTelemetryPayload) && Intrinsics.areEqual(this.error, methodLoad.error);
        }

        @Nullable
        public final TelemetryAuctionContext getAuction() {
            return this.auction;
        }

        @NotNull
        public final String getAuctionTelemetryPayload() {
            return this.auctionTelemetryPayload;
        }

        public final long getDuration() {
            return this.duration;
        }

        @Nullable
        public final TelemetryError getError() {
            return this.error;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.duration) * 31;
            TelemetryAuctionContext telemetryAuctionContext = this.auction;
            int iHashCode2 = (((iHashCode + (telemetryAuctionContext == null ? 0 : telemetryAuctionContext.hashCode())) * 31) + this.auctionTelemetryPayload.hashCode()) * 31;
            TelemetryError telemetryError = this.error;
            return iHashCode2 + (telemetryError != null ? telemetryError.hashCode() : 0);
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", this.duration);
            TelemetryAuctionContext telemetryAuctionContext = this.auction;
            if (telemetryAuctionContext != null) {
                jSONObject.put("auction", telemetryAuctionContext.toJson());
            }
            if (this.auctionTelemetryPayload.length() > 0) {
                jSONObject.put("auctionTelemetryPayload", this.auctionTelemetryPayload);
            }
            TelemetryError telemetryError = this.error;
            if (telemetryError != null) {
                jSONObject.put(MRAIDPresenter.ERROR, telemetryError.toJson());
            }
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "MethodLoad(duration=" + this.duration + ", auction=" + this.auction + ", auctionTelemetryPayload=" + this.auctionTelemetryPayload + ", error=" + this.error + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MethodLoad(long j, @Nullable TelemetryAuctionContext telemetryAuctionContext, @NotNull String auctionTelemetryPayload, @Nullable TelemetryError telemetryError) {
            super("method_load", null);
            Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
            this.duration = j;
            this.auction = telemetryAuctionContext;
            this.auctionTelemetryPayload = auctionTelemetryPayload;
            this.error = telemetryError;
        }
    }

    /* JADX INFO: compiled from: TelemetryMetric.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J<\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u0016¨\u0006."}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$MethodShow;", "Lio/cloudx/sdk/internal/telemetry/TelemetryMetric;", "", "duration", "Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "auction", "", "auctionTelemetryPayload", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", MRAIDPresenter.ERROR, "<init>", "(JLio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;Ljava/lang/String;Lio/cloudx/sdk/internal/telemetry/TelemetryError;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()J", "component2", "()Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "component3", "()Ljava/lang/String;", "component4", "()Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "copy", "(JLio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;Ljava/lang/String;Lio/cloudx/sdk/internal/telemetry/TelemetryError;)Lio/cloudx/sdk/internal/telemetry/TelemetryMetric$MethodShow;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "J", "getDuration", "d", "Lio/cloudx/sdk/internal/telemetry/TelemetryAuctionContext;", "getAuction", "e", "Ljava/lang/String;", "getAuctionTelemetryPayload", "f", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "getError", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelemetryMetric.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryMetric.kt\nio/cloudx/sdk/internal/telemetry/TelemetryMetric$MethodShow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1#2:260\n*E\n"})
    public static final /* data */ class MethodShow extends TelemetryMetric {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long duration;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final TelemetryAuctionContext auction;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String auctionTelemetryPayload;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final TelemetryError error;

        public /* synthetic */ MethodShow(long j, TelemetryAuctionContext telemetryAuctionContext, String str, TelemetryError telemetryError, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, (i & 2) != 0 ? null : telemetryAuctionContext, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? null : telemetryError);
        }

        public static /* synthetic */ MethodShow copy$default(MethodShow methodShow, long j, TelemetryAuctionContext telemetryAuctionContext, String str, TelemetryError telemetryError, int i, Object obj) {
            if ((i & 1) != 0) {
                j = methodShow.duration;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                telemetryAuctionContext = methodShow.auction;
            }
            TelemetryAuctionContext telemetryAuctionContext2 = telemetryAuctionContext;
            if ((i & 4) != 0) {
                str = methodShow.auctionTelemetryPayload;
            }
            String str2 = str;
            if ((i & 8) != 0) {
                telemetryError = methodShow.error;
            }
            return methodShow.copy(j2, telemetryAuctionContext2, str2, telemetryError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TelemetryAuctionContext getAuction() {
            return this.auction;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAuctionTelemetryPayload() {
            return this.auctionTelemetryPayload;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TelemetryError getError() {
            return this.error;
        }

        @NotNull
        public final MethodShow copy(long duration, @Nullable TelemetryAuctionContext auction, @NotNull String auctionTelemetryPayload, @Nullable TelemetryError error) {
            Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
            return new MethodShow(duration, auction, auctionTelemetryPayload, error);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MethodShow)) {
                return false;
            }
            MethodShow methodShow = (MethodShow) other;
            return this.duration == methodShow.duration && Intrinsics.areEqual(this.auction, methodShow.auction) && Intrinsics.areEqual(this.auctionTelemetryPayload, methodShow.auctionTelemetryPayload) && Intrinsics.areEqual(this.error, methodShow.error);
        }

        @Nullable
        public final TelemetryAuctionContext getAuction() {
            return this.auction;
        }

        @NotNull
        public final String getAuctionTelemetryPayload() {
            return this.auctionTelemetryPayload;
        }

        public final long getDuration() {
            return this.duration;
        }

        @Nullable
        public final TelemetryError getError() {
            return this.error;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.duration) * 31;
            TelemetryAuctionContext telemetryAuctionContext = this.auction;
            int iHashCode2 = (((iHashCode + (telemetryAuctionContext == null ? 0 : telemetryAuctionContext.hashCode())) * 31) + this.auctionTelemetryPayload.hashCode()) * 31;
            TelemetryError telemetryError = this.error;
            return iHashCode2 + (telemetryError != null ? telemetryError.hashCode() : 0);
        }

        @Override // io.cloudx.sdk.internal.telemetry.TelemetryMetric
        @NotNull
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", this.duration);
            TelemetryAuctionContext telemetryAuctionContext = this.auction;
            if (telemetryAuctionContext != null) {
                jSONObject.put("auction", telemetryAuctionContext.toJson());
            }
            if (this.auctionTelemetryPayload.length() > 0) {
                jSONObject.put("auctionTelemetryPayload", this.auctionTelemetryPayload);
            }
            TelemetryError telemetryError = this.error;
            if (telemetryError != null) {
                jSONObject.put(MRAIDPresenter.ERROR, telemetryError.toJson());
            }
            return jSONObject;
        }

        @NotNull
        public String toString() {
            return "MethodShow(duration=" + this.duration + ", auction=" + this.auction + ", auctionTelemetryPayload=" + this.auctionTelemetryPayload + ", error=" + this.error + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MethodShow(long j, @Nullable TelemetryAuctionContext telemetryAuctionContext, @NotNull String auctionTelemetryPayload, @Nullable TelemetryError telemetryError) {
            super("method_show", null);
            Intrinsics.checkNotNullParameter(auctionTelemetryPayload, "auctionTelemetryPayload");
            this.duration = j;
            this.auction = telemetryAuctionContext;
            this.auctionTelemetryPayload = auctionTelemetryPayload;
            this.error = telemetryError;
        }
    }

    public TelemetryMetric(String str) {
        this.name = str;
        this.timestamp = System.currentTimeMillis();
    }
}
