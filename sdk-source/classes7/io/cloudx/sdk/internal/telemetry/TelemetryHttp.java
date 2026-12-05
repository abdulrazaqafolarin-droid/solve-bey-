package io.cloudx.sdk.internal.telemetry;

import com.vungle.ads.internal.presenter.MRAIDPresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TelemetryHttp.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0080\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JJ\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b-\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0017¨\u00061"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;", "", "", "duration", "", "httpCode", "requestSize", "responseSize", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", MRAIDPresenter.ERROR, "<init>", "(JLjava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Lio/cloudx/sdk/internal/telemetry/TelemetryError;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()J", "component2", "()Ljava/lang/Integer;", "component3", "()Ljava/lang/Long;", "component4", "component5", "()Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "copy", "(JLjava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Lio/cloudx/sdk/internal/telemetry/TelemetryError;)Lio/cloudx/sdk/internal/telemetry/TelemetryHttp;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getDuration", "b", "Ljava/lang/Integer;", "getHttpCode", "c", "Ljava/lang/Long;", "getRequestSize", "d", "getResponseSize", "e", "Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "getError", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTelemetryHttp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryHttp.kt\nio/cloudx/sdk/internal/telemetry/TelemetryHttp\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,27:1\n1#2:28\n*E\n"})
public final /* data */ class TelemetryHttp {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long duration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer httpCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Long requestSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Long responseSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final TelemetryError error;

    public TelemetryHttp(long j, @Nullable Integer num, @Nullable Long l, @Nullable Long l2, @Nullable TelemetryError telemetryError) {
        this.duration = j;
        this.httpCode = num;
        this.requestSize = l;
        this.responseSize = l2;
        this.error = telemetryError;
    }

    public static /* synthetic */ TelemetryHttp copy$default(TelemetryHttp telemetryHttp, long j, Integer num, Long l, Long l2, TelemetryError telemetryError, int i, Object obj) {
        if ((i & 1) != 0) {
            j = telemetryHttp.duration;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            num = telemetryHttp.httpCode;
        }
        Integer num2 = num;
        if ((i & 4) != 0) {
            l = telemetryHttp.requestSize;
        }
        Long l3 = l;
        if ((i & 8) != 0) {
            l2 = telemetryHttp.responseSize;
        }
        Long l4 = l2;
        if ((i & 16) != 0) {
            telemetryError = telemetryHttp.error;
        }
        return telemetryHttp.copy(j2, num2, l3, l4, telemetryError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getHttpCode() {
        return this.httpCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getRequestSize() {
        return this.requestSize;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getResponseSize() {
        return this.responseSize;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TelemetryError getError() {
        return this.error;
    }

    @NotNull
    public final TelemetryHttp copy(long duration, @Nullable Integer httpCode, @Nullable Long requestSize, @Nullable Long responseSize, @Nullable TelemetryError error) {
        return new TelemetryHttp(duration, httpCode, requestSize, responseSize, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryHttp)) {
            return false;
        }
        TelemetryHttp telemetryHttp = (TelemetryHttp) other;
        return this.duration == telemetryHttp.duration && Intrinsics.areEqual(this.httpCode, telemetryHttp.httpCode) && Intrinsics.areEqual(this.requestSize, telemetryHttp.requestSize) && Intrinsics.areEqual(this.responseSize, telemetryHttp.responseSize) && Intrinsics.areEqual(this.error, telemetryHttp.error);
    }

    public final long getDuration() {
        return this.duration;
    }

    @Nullable
    public final TelemetryError getError() {
        return this.error;
    }

    @Nullable
    public final Integer getHttpCode() {
        return this.httpCode;
    }

    @Nullable
    public final Long getRequestSize() {
        return this.requestSize;
    }

    @Nullable
    public final Long getResponseSize() {
        return this.responseSize;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.duration) * 31;
        Integer num = this.httpCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.requestSize;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.responseSize;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        TelemetryError telemetryError = this.error;
        return iHashCode4 + (telemetryError != null ? telemetryError.hashCode() : 0);
    }

    @NotNull
    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", this.duration);
        Integer num = this.httpCode;
        if (num != null) {
            jSONObject.put("httpCode", num.intValue());
        }
        Long l = this.requestSize;
        if (l != null) {
            jSONObject.put("requestSize", l.longValue());
        }
        Long l2 = this.responseSize;
        if (l2 != null) {
            jSONObject.put("responseSize", l2.longValue());
        }
        TelemetryError telemetryError = this.error;
        if (telemetryError != null) {
            jSONObject.put(MRAIDPresenter.ERROR, telemetryError.toJson());
        }
        return jSONObject;
    }

    @NotNull
    public String toString() {
        return "TelemetryHttp(duration=" + this.duration + ", httpCode=" + this.httpCode + ", requestSize=" + this.requestSize + ", responseSize=" + this.responseSize + ", error=" + this.error + ')';
    }

    public /* synthetic */ TelemetryHttp(long j, Integer num, Long l, Long l2, TelemetryError telemetryError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : l2, (i & 16) != 0 ? null : telemetryError);
    }
}
