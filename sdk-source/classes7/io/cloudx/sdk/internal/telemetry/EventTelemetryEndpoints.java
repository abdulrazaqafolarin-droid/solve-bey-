package io.cloudx.sdk.internal.telemetry;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.vungle.ads.internal.Constants;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.cloudx.sdk.internal.config.Config;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: EventTelemetryEndpoints.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0080\b\u0018\u0000 12\u00020\u0001:\u00011BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJp\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b*\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b.\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010!\u001a\u0004\b0\u0010\u000e¨\u00062"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/EventTelemetryEndpoints;", "", "", "init", "bidReq", "loadSuccess", "loss", Constants.IMPRESSION, TTEDPEventConstants.EDP_EVENT_NAME_CLICK, "reward", MRAIDPresenter.ERROR, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/cloudx/sdk/internal/telemetry/EventTelemetryEndpoints;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getInit", "b", "getBidReq", "c", "getLoadSuccess", "d", "getLoss", "e", "getImpression", "f", "getClick", "g", "getReward", "h", "getError", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EventTelemetryEndpoints {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final String init;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String bidReq;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String loadSuccess;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String loss;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String impression;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final String click;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String reward;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final String error;

    /* JADX INFO: compiled from: EventTelemetryEndpoints.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/EventTelemetryEndpoints$Companion;", "", "<init>", "()V", "create", "Lio/cloudx/sdk/internal/telemetry/EventTelemetryEndpoints;", "config", "Lio/cloudx/sdk/internal/config/Config;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final EventTelemetryEndpoints create(@NotNull Config config) {
            Intrinsics.checkNotNullParameter(config, "config");
            return new EventTelemetryEndpoints(config.getSdkInitEndpointUrl(), config.getSdkBidReqEndpointUrl(), config.getSdkLoadSuccessEndpointUrl(), config.getSdkLossEndpointUrl(), config.getSdkImpressionEndpointUrl(), config.getSdkClickEndpointUrl(), config.getSdkRewardEndpointUrl(), config.getSdkErrorEndpointUrl());
        }

        public Companion() {
        }
    }

    public EventTelemetryEndpoints(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.init = str;
        this.bidReq = str2;
        this.loadSuccess = str3;
        this.loss = str4;
        this.impression = str5;
        this.click = str6;
        this.reward = str7;
        this.error = str8;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInit() {
        return this.init;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBidReq() {
        return this.bidReq;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLoadSuccess() {
        return this.loadSuccess;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLoss() {
        return this.loss;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImpression() {
        return this.impression;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getClick() {
        return this.click;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReward() {
        return this.reward;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final EventTelemetryEndpoints copy(@Nullable String init, @Nullable String bidReq, @Nullable String loadSuccess, @Nullable String loss, @Nullable String impression, @Nullable String click, @Nullable String reward, @Nullable String error) {
        return new EventTelemetryEndpoints(init, bidReq, loadSuccess, loss, impression, click, reward, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventTelemetryEndpoints)) {
            return false;
        }
        EventTelemetryEndpoints eventTelemetryEndpoints = (EventTelemetryEndpoints) other;
        return Intrinsics.areEqual(this.init, eventTelemetryEndpoints.init) && Intrinsics.areEqual(this.bidReq, eventTelemetryEndpoints.bidReq) && Intrinsics.areEqual(this.loadSuccess, eventTelemetryEndpoints.loadSuccess) && Intrinsics.areEqual(this.loss, eventTelemetryEndpoints.loss) && Intrinsics.areEqual(this.impression, eventTelemetryEndpoints.impression) && Intrinsics.areEqual(this.click, eventTelemetryEndpoints.click) && Intrinsics.areEqual(this.reward, eventTelemetryEndpoints.reward) && Intrinsics.areEqual(this.error, eventTelemetryEndpoints.error);
    }

    @Nullable
    public final String getBidReq() {
        return this.bidReq;
    }

    @Nullable
    public final String getClick() {
        return this.click;
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    @Nullable
    public final String getImpression() {
        return this.impression;
    }

    @Nullable
    public final String getInit() {
        return this.init;
    }

    @Nullable
    public final String getLoadSuccess() {
        return this.loadSuccess;
    }

    @Nullable
    public final String getLoss() {
        return this.loss;
    }

    @Nullable
    public final String getReward() {
        return this.reward;
    }

    public int hashCode() {
        String str = this.init;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bidReq;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.loadSuccess;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.loss;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.impression;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.click;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.reward;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.error;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EventTelemetryEndpoints(init=" + this.init + ", bidReq=" + this.bidReq + ", loadSuccess=" + this.loadSuccess + ", loss=" + this.loss + ", impression=" + this.impression + ", click=" + this.click + ", reward=" + this.reward + ", error=" + this.error + ')';
    }
}
