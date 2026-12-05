package io.cloudx.sdk.internal.telemetry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: PendingTelemetryEvent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\bJ$\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/PendingTelemetryEvent;", "", "", "endpointUrl", "event", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toJsonLine", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lio/cloudx/sdk/internal/telemetry/PendingTelemetryEvent;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getEndpointUrl", "b", "getEvent", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PendingTelemetryEvent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String endpointUrl;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String event;

    /* JADX INFO: compiled from: PendingTelemetryEvent.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/PendingTelemetryEvent$Companion;", "", "<init>", "()V", "fromJsonLine", "Lio/cloudx/sdk/internal/telemetry/PendingTelemetryEvent;", "json", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final PendingTelemetryEvent fromJsonLine(@NotNull String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            JSONObject jSONObject = new JSONObject(json);
            String strOptString = jSONObject.optString("endpointUrl");
            String strOptString2 = jSONObject.optString("event");
            Intrinsics.checkNotNull(strOptString);
            if (StringsKt.isBlank(strOptString)) {
                return null;
            }
            Intrinsics.checkNotNull(strOptString2);
            if (StringsKt.isBlank(strOptString2)) {
                return null;
            }
            return new PendingTelemetryEvent(strOptString, strOptString2);
        }

        public Companion() {
        }
    }

    public PendingTelemetryEvent(@NotNull String endpointUrl, @NotNull String event) {
        Intrinsics.checkNotNullParameter(endpointUrl, "endpointUrl");
        Intrinsics.checkNotNullParameter(event, "event");
        this.endpointUrl = endpointUrl;
        this.event = event;
    }

    public static /* synthetic */ PendingTelemetryEvent copy$default(PendingTelemetryEvent pendingTelemetryEvent, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pendingTelemetryEvent.endpointUrl;
        }
        if ((i & 2) != 0) {
            str2 = pendingTelemetryEvent.event;
        }
        return pendingTelemetryEvent.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEndpointUrl() {
        return this.endpointUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEvent() {
        return this.event;
    }

    @NotNull
    public final PendingTelemetryEvent copy(@NotNull String endpointUrl, @NotNull String event) {
        Intrinsics.checkNotNullParameter(endpointUrl, "endpointUrl");
        Intrinsics.checkNotNullParameter(event, "event");
        return new PendingTelemetryEvent(endpointUrl, event);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingTelemetryEvent)) {
            return false;
        }
        PendingTelemetryEvent pendingTelemetryEvent = (PendingTelemetryEvent) other;
        return Intrinsics.areEqual(this.endpointUrl, pendingTelemetryEvent.endpointUrl) && Intrinsics.areEqual(this.event, pendingTelemetryEvent.event);
    }

    @NotNull
    public final String getEndpointUrl() {
        return this.endpointUrl;
    }

    @NotNull
    public final String getEvent() {
        return this.event;
    }

    public int hashCode() {
        return (this.endpointUrl.hashCode() * 31) + this.event.hashCode();
    }

    @NotNull
    public final String toJsonLine() {
        String string = new JSONObject().put("endpointUrl", this.endpointUrl).put("event", this.event).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public String toString() {
        return "PendingTelemetryEvent(endpointUrl=" + this.endpointUrl + ", event=" + this.event + ')';
    }
}
