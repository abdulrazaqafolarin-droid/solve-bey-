package com.facebook.gamingservices.cloudgaming;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.Nullable;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKLogger;
import java.net.HttpURLConnection;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class DaemonReceiver {

    @Nullable
    public static DaemonReceiver a;
    public static ConcurrentHashMap<String, CompletableFuture<GraphResponse>> b;
    public static SDKLogger c;

    public static class DaemonBroadcastReceiver extends BroadcastReceiver {
        public DaemonBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            CompletableFuture completableFuture;
            try {
                JSONObject jSONObject = new JSONObject(intent.getStringExtra(SDKConstants.RECEIVER_PAYLOAD));
                String string = jSONObject.getString(SDKConstants.REQUEST_ID);
                if (!DaemonReceiver.b.containsKey(string) || (completableFuture = (CompletableFuture) DaemonReceiver.b.remove(string)) == null) {
                    return;
                }
                completableFuture.complete(DaemonReceiver.i(jSONObject, string));
            } catch (JSONException unused) {
            }
        }
    }

    public DaemonReceiver(Context context) {
        IntentFilter intentFilter = new IntentFilter(SDKConstants.RECEIVER_INTENT);
        HandlerThread handlerThread = new HandlerThread(SDKConstants.RECEIVER_HANDLER);
        handlerThread.start();
        context.registerReceiver(new DaemonBroadcastReceiver(), intentFilter, null, new Handler(handlerThread.getLooper()));
        b = new ConcurrentHashMap<>();
        c = SDKLogger.getInstance(context);
    }

    public static GraphResponse c(String str) {
        return d(new FacebookRequestError(20, "UNSUPPORTED_FORMAT", "The response format is invalid."), str);
    }

    public static GraphResponse d(FacebookRequestError facebookRequestError, @Nullable String str) {
        c.logSendingErrorResponse(facebookRequestError, str);
        return new GraphResponse(new GraphRequest(), null, facebookRequestError);
    }

    public static GraphResponse e(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
        return jSONObjectOptJSONObject != null ? d(new FacebookRequestError(jSONObjectOptJSONObject.optInt("code"), jSONObjectOptJSONObject.optString("type"), jSONObjectOptJSONObject.optString("message")), str) : c(str);
    }

    public static GraphResponse f(JSONObject jSONObject, String str) {
        if (jSONObject.optJSONObject(GraphResponse.SUCCESS_KEY) != null) {
            c.logSendingSuccessResponse(str);
            return new GraphResponse(new GraphRequest(), (HttpURLConnection) null, "", jSONObject.optJSONObject(GraphResponse.SUCCESS_KEY));
        }
        if (jSONObject.optJSONArray(GraphResponse.SUCCESS_KEY) == null) {
            return c(str);
        }
        c.logSendingSuccessResponse(str);
        return new GraphResponse(new GraphRequest(), (HttpURLConnection) null, "", jSONObject.optJSONArray(GraphResponse.SUCCESS_KEY));
    }

    public static synchronized DaemonReceiver g(Context context) {
        try {
            if (a == null) {
                a = new DaemonReceiver(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a;
    }

    public static GraphResponse i(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(GraphResponse.SUCCESS_KEY)) {
            return !jSONObject.isNull("error") ? e(jSONObject, str) : c(str);
        }
        return f(jSONObject, str);
    }

    public synchronized ConcurrentHashMap<String, CompletableFuture<GraphResponse>> h() {
        return b;
    }
}
