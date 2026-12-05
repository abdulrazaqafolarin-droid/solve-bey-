package com.tiktok.appevents;

import android.os.Build;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.SystemInfoUtil;
import com.tiktok.util.TTUtil;
import com.tiktok.util.TimeUtil;
import com.unity3d.ads.metadata.MediationMetaData;
import io.cloudx.sdk.internal.CXConstantsKt;
import java.util.Date;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class TTRequestBuilder {
    public static final String a = "com.tiktok.appevents.TTRequestBuilder";
    public static JSONObject b = null;
    public static JSONObject c = null;
    public static boolean d = false;
    public static JSONObject e;

    public static void a(JSONObject jSONObject) {
        try {
            jSONObject.put("locale", i());
            int[] screenWidthAndHeight = SystemInfoUtil.getScreenWidthAndHeight();
            jSONObject.put("screen_width", screenWidthAndHeight[0]);
            jSONObject.put("screen_height", screenWidthAndHeight[1]);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("version", Build.VERSION.RELEASE);
            jSONObject.put("scale", TikTokBusinessSdk.getApplicationContext().getResources().getDisplayMetrics().density);
        } catch (Throwable unused) {
        }
    }

    public static JSONObject b(@Nullable TTIdentifierFactory.AdIdInfo adIdInfo, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (TikTokBusinessSdk.bothIdsProvided()) {
            jSONObject.put("id", TikTokBusinessSdk.getAppId());
        }
        jSONObject.put(MediationMetaData.KEY_NAME, SystemInfoUtil.getAppName());
        jSONObject.put("namespace", SystemInfoUtil.getPackageName());
        jSONObject.put("version", SystemInfoUtil.getAppVersionName());
        jSONObject.put("build", SystemInfoUtil.getAppVersionCode() + "");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("platform", CXConstantsKt.DEVICE_OS);
        jSONObject2.put("os_version", SystemInfoUtil.getAndroidVersion());
        if (adIdInfo != null) {
            jSONObject2.put("gaid", adIdInfo.getAdId());
        }
        a(jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject.put("tiktok_app_id", TikTokBusinessSdk.getTTAppId());
        jSONObject.put("app_session_id", SystemInfoUtil.getAppSessionId());
        jSONObject.put("anonymous_id", TTUserInfo.sharedInstance.anonymousId);
        jSONObject3.put("app", jSONObject);
        jSONObject3.put("device", jSONObject2);
        if (SystemInfoUtil.getInstallReferrer() != null) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("gp_referrer", SystemInfoUtil.getInstallReferrer().getGoogleInstallReferrer());
            jSONObject3.put("ad", jSONObject4);
        }
        if (z) {
            return jSONObject3;
        }
        jSONObject3.put("ip", SystemInfoUtil.getLocalIpAddress());
        String userAgent = SystemInfoUtil.getUserAgent();
        if (userAgent != null) {
            jSONObject3.put("user_agent", userAgent);
        }
        return jSONObject3;
    }

    public static JSONObject c(@Nullable TTIdentifierFactory.AdIdInfo adIdInfo) throws JSONException {
        JSONObject jSONObjectB = b(adIdInfo, false);
        jSONObjectB.put("locale", i());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(MediationMetaData.KEY_NAME, "tiktok/" + TTRequest.j);
        jSONObject.put("version", SystemInfoUtil.getSDKVersion());
        jSONObjectB.put("library", jSONObject);
        return jSONObjectB;
    }

    public static JSONObject d() {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObjectB = b(TikTokBusinessSdk.isGaidCollectionEnabled() ? TTIdentifierFactory.getGoogleAdIdInfo(TikTokBusinessSdk.getApplicationContext()) : null, true);
            jSONObjectB.put("user", TTUserInfo.sharedInstance.toJsonObject());
            jSONObject.put("tiktok_app_id", TikTokBusinessSdk.getTTAppId());
            jSONObject.put("context", jSONObjectB);
            jSONObject.put("timestamp", TimeUtil.getISO8601Timestamp(new Date(System.currentTimeMillis())));
            jSONObject.put("ip", SystemInfoUtil.getLocalIpAddress());
            String userAgent = SystemInfoUtil.getUserAgent();
            if (userAgent != null) {
                jSONObject.put("user_agent", userAgent);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static JSONObject e(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
        jSONObject2.put("id", TTUtil.getOrGenAnoId(TikTokBusinessSdk.getApplicationContext(), false));
        jSONObject2.put("user_agent", SystemInfoUtil.getUserAgent());
        jSONObject2.put("ip", SystemInfoUtil.getLocalIpAddress());
        jSONObject2.put("network", SystemInfoUtil.getNetworkClass(TikTokBusinessSdk.getApplicationContext()));
        jSONObject2.put("session", TikTokBusinessSdk.getSessionID());
        jSONObject2.put("locale", i());
        jSONObject2.put("ts", System.currentTimeMillis() - SystemClock.elapsedRealtime());
        a(jSONObject2);
        return jSONObject2;
    }

    public static void f(JSONObject jSONObject, TTAppEvent tTAppEvent) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("device");
            if (tTAppEvent == null || jSONObject2 == null) {
                jSONObject2.put("version", SystemInfoUtil.getAndroidVersion());
                jSONObject2.remove("os_version");
            } else {
                jSONObject2.put("os_version", SystemInfoUtil.getAndroidVersion());
                jSONObject2.remove("version");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static JSONObject g() {
        TTUtil.checkThread(a);
        boolean z = TikTokBusinessSdk.isInSdkDebugMode().booleanValue() || TikTokBusinessSdk.isEnableDebugMode().booleanValue();
        try {
            JSONObject jSONObject = b;
            if (jSONObject != null) {
                if (z != d) {
                    if (z) {
                        jSONObject.put("test_event_code", String.valueOf(TikTokBusinessSdk.getTTAppId()));
                        d = true;
                    } else {
                        jSONObject.remove("test_event_code");
                        d = false;
                    }
                }
                return b;
            }
            JSONObject jSONObject2 = new JSONObject();
            if (TikTokBusinessSdk.onlyAppIdProvided()) {
                jSONObject2.put("app_id", TikTokBusinessSdk.getAppId());
            } else {
                jSONObject2.put("tiktok_app_id", TikTokBusinessSdk.getFirstTTAppIds());
            }
            if (z) {
                jSONObject2.put("test_event_code", String.valueOf(TikTokBusinessSdk.getTTAppId()));
                d = true;
            }
            jSONObject2.put("event_source", "APP_EVENTS_SDK");
            b = jSONObject2;
            return jSONObject2;
        } catch (Exception e2) {
            TTCrashHandler.handleCrash(a, e2, 2);
            JSONObject jSONObject3 = new JSONObject();
            b = jSONObject3;
            return jSONObject3;
        }
    }

    public static JSONObject h() {
        JSONObject jSONObjectG = g();
        try {
            jSONObjectG.put("timestamp", TimeUtil.getISO8601Timestamp(new Date()));
        } catch (Exception unused) {
        }
        return jSONObjectG;
    }

    public static String i() {
        return k().toLanguageTag();
    }

    public static JSONObject j(TTAppEvent tTAppEvent) throws JSONException {
        JSONObject jSONObject = new JSONObject(m(tTAppEvent).toString());
        jSONObject.put("user", tTAppEvent.getUserInfo().toJsonObject());
        return jSONObject;
    }

    public static Locale k() {
        return TikTokBusinessSdk.getApplicationContext().getResources().getConfiguration().getLocales().get(0);
    }

    public static JSONObject l() throws JSONException {
        JSONObject jSONObject = c;
        if (jSONObject != null) {
            jSONObject.put("device", e(jSONObject.getJSONObject("device")));
            c.put("timestamp", TimeUtil.getISO8601Timestamp(new Date()));
            return c;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject(m(null).getJSONObject("app").toString());
        jSONObject3.put("app_namespace", SystemInfoUtil.getPackageName());
        jSONObject2.put("app", jSONObject3);
        jSONObject2.put("library", m(null).get("library"));
        jSONObject2.put("device", e(m(null).getJSONObject("device")));
        jSONObject2.put("log_extra", (Object) null);
        c = jSONObject2;
        jSONObject2.put("timestamp", TimeUtil.getISO8601Timestamp(new Date()));
        return c;
    }

    public static JSONObject m(TTAppEvent tTAppEvent) throws JSONException {
        TTIdentifierFactory.AdIdInfo googleAdIdInfo;
        JSONObject jSONObject = e;
        if (jSONObject != null) {
            f(jSONObject, tTAppEvent);
            return e;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        TTIdentifierFactory.AdIdInfo adIdInfo = null;
        try {
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("did_start", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)), null);
            googleAdIdInfo = TikTokBusinessSdk.isGaidCollectionEnabled() ? TTIdentifierFactory.getGoogleAdIdInfo(TikTokBusinessSdk.getApplicationContext()) : null;
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                TikTokBusinessSdk.getAppEventLogger().monitorMetric("did_end", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis2)).put("latency", jCurrentTimeMillis2 - jCurrentTimeMillis).put("success", (googleAdIdInfo.getAdId() == null || googleAdIdInfo.getAdId() == "") ? false : true), null);
            } catch (Exception unused) {
                adIdInfo = googleAdIdInfo;
                googleAdIdInfo = adIdInfo;
            }
        } catch (Exception unused2) {
        }
        JSONObject jSONObjectC = c(googleAdIdInfo);
        e = jSONObjectC;
        f(jSONObjectC, tTAppEvent);
        return e;
    }
}
