package io.cloudx.sdk.internal.tracker.bulk;

import com.vungle.ads.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: EventAM.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/tracker/bulk/EventAM;", "", Constants.IMPRESSION, "", "campaignId", "eventName", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImpression", "()Ljava/lang/String;", "getCampaignId", "getEventName", "getType", "toJsonLine", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EventAM {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String campaignId;

    @NotNull
    private final String eventName;

    @NotNull
    private final String impression;

    @NotNull
    private final String type;

    /* JADX INFO: compiled from: EventAM.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lio/cloudx/sdk/internal/tracker/bulk/EventAM$Companion;", "", "<init>", "()V", "fromJsonLine", "Lio/cloudx/sdk/internal/tracker/bulk/EventAM;", "line", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final EventAM fromJsonLine(@NotNull String line) {
            Intrinsics.checkNotNullParameter(line, "line");
            try {
                JSONObject jSONObject = new JSONObject(line);
                String string = jSONObject.getString(Constants.IMPRESSION);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = jSONObject.getString("campaignId");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = jSONObject.getString("eventName");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = jSONObject.getString("type");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return new EventAM(string, string2, string3, string4);
            } catch (Exception unused) {
                return null;
            }
        }

        private Companion() {
        }
    }

    public EventAM(@NotNull String impression, @NotNull String campaignId, @NotNull String eventName, @NotNull String type) {
        Intrinsics.checkNotNullParameter(impression, "impression");
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(type, "type");
        this.impression = impression;
        this.campaignId = campaignId;
        this.eventName = eventName;
        this.type = type;
    }

    public static /* synthetic */ EventAM copy$default(EventAM eventAM, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eventAM.impression;
        }
        if ((i & 2) != 0) {
            str2 = eventAM.campaignId;
        }
        if ((i & 4) != 0) {
            str3 = eventAM.eventName;
        }
        if ((i & 8) != 0) {
            str4 = eventAM.type;
        }
        return eventAM.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImpression() {
        return this.impression;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCampaignId() {
        return this.campaignId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final EventAM copy(@NotNull String impression, @NotNull String campaignId, @NotNull String eventName, @NotNull String type) {
        Intrinsics.checkNotNullParameter(impression, "impression");
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(type, "type");
        return new EventAM(impression, campaignId, eventName, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventAM)) {
            return false;
        }
        EventAM eventAM = (EventAM) other;
        return Intrinsics.areEqual(this.impression, eventAM.impression) && Intrinsics.areEqual(this.campaignId, eventAM.campaignId) && Intrinsics.areEqual(this.eventName, eventAM.eventName) && Intrinsics.areEqual(this.type, eventAM.type);
    }

    @NotNull
    public final String getCampaignId() {
        return this.campaignId;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    public final String getImpression() {
        return this.impression;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((this.impression.hashCode() * 31) + this.campaignId.hashCode()) * 31) + this.eventName.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public final String toJsonLine() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.IMPRESSION, this.impression);
        jSONObject.put("campaignId", this.campaignId);
        jSONObject.put("eventName", this.eventName);
        jSONObject.put("type", this.type);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public String toString() {
        return "EventAM(impression=" + this.impression + ", campaignId=" + this.campaignId + ", eventName=" + this.eventName + ", type=" + this.type + ')';
    }
}
