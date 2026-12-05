package io.cloudx.sdk.internal.tracker.bulk;

import com.vungle.ads.internal.Constants;
import java.net.URLEncoder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: EventBulkRequestToJson.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¨\u0006\u0004"}, d2 = {"toJson", "", "", "Lio/cloudx/sdk/internal/tracker/bulk/EventAM;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EventBulkRequestToJsonKt {
    @NotNull
    public static final String toJson(@NotNull List<EventAM> list) throws JSONException {
        Intrinsics.checkNotNullParameter(list, "<this>");
        JSONArray jSONArray = new JSONArray();
        for (EventAM eventAM : list) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("eventName", eventAM.getEventName());
            jSONObject.put("campaignId", URLEncoder.encode(eventAM.getCampaignId(), "UTF-8"));
            jSONObject.put("type", eventAM.getType());
            jSONObject.put(Constants.IMPRESSION, URLEncoder.encode(eventAM.getImpression(), "UTF-8"));
            jSONArray.put(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("items", jSONArray);
        String string = jSONObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
