package com.facebook.gamingservices;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import com.facebook.bolts.AppLinks;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class GamingPayload {
    public static final String a = "GamingPayload";
    public static Map<String, String> b;

    @Nullable
    public static String getGameRequestID() {
        Map<String, String> map = b;
        if (map != null && map.containsKey("game_request_id")) {
            return b.get("game_request_id");
        }
        return null;
    }

    @Nullable
    public static String getPayload() {
        Map<String, String> map = b;
        if (map != null && map.containsKey("payload")) {
            return b.get("payload");
        }
        return null;
    }

    @Nullable
    public static String getTournamentId() {
        Map<String, String> map = b;
        if (map != null && map.containsKey(SDKConstants.PARAM_TOURNAMENTS_ID)) {
            return b.get(SDKConstants.PARAM_TOURNAMENTS_ID);
        }
        return null;
    }

    public static void loadPayloadFromCloudGame(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            map.put("game_request_id", jSONObject.optString("game_request_id"));
            map.put("payload", jSONObject.optString("payload"));
            map.put(SDKConstants.PARAM_TOURNAMENTS_ID, jSONObject.optString(SDKConstants.PARAM_TOURNAMENTS_ID));
            b = map;
        } catch (JSONException e) {
            Log.e(a, e.toString(), e);
        }
    }

    public static void loadPayloadFromIntent(Intent intent) {
        Bundle extras;
        Bundle bundle;
        HashMap map = new HashMap();
        if (intent == null || (extras = intent.getExtras()) == null || !extras.containsKey(AppLinks.KEY_NAME_APPLINK_DATA) || (bundle = extras.getBundle(AppLinks.KEY_NAME_APPLINK_DATA).getBundle("extras")) == null) {
            return;
        }
        String string = bundle.getString("game_request_id");
        String string2 = bundle.getString("payload");
        String string3 = bundle.getString("context_token_id");
        String string4 = bundle.getString(SDKConstants.PARAM_TOURNAMENTS_ID);
        if (string3 != null) {
            GamingContext.setCurrentGamingContext(new GamingContext(string3));
        }
        map.put("game_request_id", string);
        map.put("payload", string2);
        map.put(SDKConstants.PARAM_TOURNAMENTS_ID, string4);
        b = map;
    }
}
