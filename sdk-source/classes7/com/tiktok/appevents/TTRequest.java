package com.tiktok.appevents;

import android.text.TextUtils;
import com.tiktok.BuildConfig;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.edp.EDPConfig;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.tiktok.util.HttpRequestUtil;
import com.tiktok.util.SystemInfoUtil;
import com.tiktok.util.TTConst;
import com.tiktok.util.TTLogger;
import com.tiktok.util.TTUtil;
import com.tiktok.util.TimeUtil;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import com.unity3d.services.core.properties.MadeWithUnityDetector;
import io.cloudx.sdk.internal.CXConstantsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class TTRequest {
    public static final String a = "com.tiktok.appevents.TTRequest";
    public static final TTLogger b = new TTLogger(TTRequest.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());
    public static int c = 0;
    public static int d = 0;
    public static int e = 0;
    public static final TreeSet<Long> f = new TreeSet<>();
    public static final List<TTAppEvent> g = new ArrayList();
    public static final Map<String, String> h;
    public static final Map<String, String> i;
    public static String j;

    static {
        HashMap map = new HashMap();
        h = map;
        i = new HashMap();
        j = "tiktok-business-android-sdk";
        map.put("Content-Type", "application/json");
        map.put("Connection", "Keep-Alive");
        try {
            Class.forName(MadeWithUnityDetector.UNITY_PLAYER_CLASS_NAME);
            j = "tiktok-business-unity-android-sdk";
        } catch (Throwable unused) {
        }
        String str = String.format("tiktok-business-android-sdk/%s/%s", BuildConfig.VERSION_NAME, TikTokBusinessSdk.getApiAvailableVersion());
        h.put("User-Agent", str);
        Map<String, String> map2 = i;
        map2.put("Connection", "Keep-Alive");
        map2.put("User-Agent", str);
        map2.put("Content-Type", "application/json");
    }

    public static <T> List<List<T>> a(List<T> list, int i2) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i3 = size % i2 == 0 ? size / i2 : (size / i2) + 1;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i4 * i2;
            arrayList.add(new ArrayList(list.subList(i5, Math.min(size, i5 + i2))));
        }
        return arrayList;
    }

    public static String b() {
        return HttpRequestUtil.doPost("https://" + TikTokBusinessSdk.getApiTrackDomain() + "/api/v1/app_sdk/ddl", h, TTRequestBuilder.d().toString(), false);
    }

    public static JSONObject c() {
        JSONObject jSONObject;
        long jCurrentTimeMillis = System.currentTimeMillis();
        b.info("Try to fetch global configs", new Object[0]);
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("id", TikTokBusinessSdk.getAppId());
            jSONObject3.put("tiktok_app_id", TikTokBusinessSdk.getTTAppId());
            jSONObject3.put("version", SystemInfoUtil.getAppVersionName());
            jSONObject2.put("app", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("platform", CXConstantsKt.DEVICE_OS);
            TTIdentifierFactory.AdIdInfo googleAdIdInfo = TikTokBusinessSdk.isGaidCollectionEnabled() ? TTIdentifierFactory.getGoogleAdIdInfo(TikTokBusinessSdk.getApplicationContext()) : null;
            if (googleAdIdInfo != null) {
                jSONObject4.put("gaid", googleAdIdInfo.getAdId());
            }
            jSONObject4.put("version", SystemInfoUtil.getAndroidVersion());
            jSONObject2.put("device", jSONObject4);
            if (TikTokBusinessSdk.isInSdkDebugMode().booleanValue()) {
                jSONObject2.put("debug", "true");
            }
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put(MediationMetaData.KEY_NAME, "tiktok/" + j);
            jSONObject5.put("version", SystemInfoUtil.getSDKVersion());
            jSONObject5.put("smart_sdk_client_flag", TikTokBusinessSdk.isEdpEnable());
            jSONObject2.put("library", jSONObject5);
        } catch (Exception e2) {
            b.error(e2, e2.getMessage(), new Object[0]);
        }
        TTLogger tTLogger = b;
        tTLogger.debug("https://analytics.us.tiktok.com/api/v1/app_sdk/config", new Object[0]);
        if (TextUtils.isEmpty(TikTokBusinessSdk.getTTAppId()) || TextUtils.isEmpty(TikTokBusinessSdk.getAppId())) {
            try {
                TikTokBusinessSdk.getAppEventLogger().monitorMetric("config_api", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis).put("success", false).put("log_id", ""), null);
            } catch (Exception unused) {
            }
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.optBoolean(EDPConfig.ConfigConst.ENABLE_SDK, false);
            return jSONObject6;
        }
        String strDoPost = HttpRequestUtil.doPost("https://analytics.us.tiktok.com/api/v1/app_sdk/config", i, jSONObject2.toString(), false);
        tTLogger.debug(strDoPost, new Object[0]);
        if (strDoPost != null) {
            try {
                JSONObject jSONObject7 = new JSONObject(strDoPost);
                jSONObject = ((Integer) jSONObject7.get(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE)).intValue() == 0 ? (JSONObject) jSONObject7.get(JsonStorageKeyNames.DATA_KEY) : null;
                try {
                    tTLogger.info("Global config fetched: " + TTUtil.ppStr(jSONObject), new Object[0]);
                } catch (Exception e3) {
                    e = e3;
                    TTCrashHandler.handleCrash(a, e, 2);
                }
            } catch (Exception e4) {
                e = e4;
                jSONObject = null;
            }
        } else {
            jSONObject = null;
        }
        try {
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("config_api", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis).put("success", jSONObject != null).put("log_id", HttpRequestUtil.getLogIDFromApi(strDoPost)), null);
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    public static synchronized List<TTAppEvent> d() {
        return g;
    }

    public static void e() {
        TikTokBusinessSdk.NetworkListener networkListener = TikTokBusinessSdk.networkListener;
        if (networkListener != null) {
            networkListener.onNetworkChange(c, e, d, f.size() + TTAppEventsQueue.e(), g.size());
        }
    }

    public static synchronized List<TTAppEvent> f(JSONObject jSONObject, List<TTAppEvent> list, boolean z) {
        try {
            TTUtil.checkThread(a);
            if (list != null && list.size() != 0) {
                c = list.size();
                Iterator<TTAppEvent> it = list.iterator();
                while (it.hasNext()) {
                    f.add(it.next().getUniqueId());
                }
                d = 0;
                e = 0;
                e();
                String str = "https://" + TikTokBusinessSdk.getApiTrackDomain() + "/api/v1/app_sdk/batch";
                ArrayList arrayList = new ArrayList();
                int size = 0;
                for (List list2 : a(list, 50)) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        JSONObject jSONObjectH = h((TTAppEvent) it2.next());
                        if (jSONObjectH != null) {
                            arrayList2.add(jSONObjectH);
                        }
                    }
                    try {
                        jSONObject.put("batch", new JSONArray((Collection) arrayList2));
                        String strDoPost = HttpRequestUtil.doPost(str, h, jSONObject.toString());
                        if (z) {
                            return null;
                        }
                        if (strDoPost == null) {
                            arrayList.addAll(list2);
                            d += list2.size();
                        } else {
                            try {
                                int i2 = new JSONObject(strDoPost).getInt(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE);
                                if (TikTokBusinessSdk.isInSdkDebugMode().booleanValue() || i2 == TTConst.ApiErrorCodes.API_ERROR.code.intValue() || i2 == TTConst.ApiErrorCodes.PARTIAL_SUCCESS.code.intValue()) {
                                    size += list2.size();
                                    d += list2.size();
                                } else if (i2 != 0) {
                                    arrayList.addAll(list2);
                                    d += list2.size();
                                } else {
                                    e += list2.size();
                                    g.addAll(list2);
                                }
                            } catch (JSONException e2) {
                                d += list2.size();
                                arrayList.addAll(list2);
                                TTCrashHandler.handleCrash(a, e2, 2);
                            }
                            b.debug(TTUtil.ppStr(strDoPost), new Object[0]);
                        }
                        e();
                    } catch (Throwable th) {
                        if (!z) {
                            arrayList.addAll(list2);
                        }
                        TTCrashHandler.handleCrash(a, th, 2);
                    }
                }
                TTLogger tTLogger = b;
                tTLogger.debug("Flushed %d events successfully", Integer.valueOf(e));
                if (arrayList.size() != 0) {
                    tTLogger.debug("Failed to flush %d events, will save them to disk", Integer.valueOf(arrayList.size()));
                }
                if (size != 0) {
                    tTLogger.debug("Failed to flush " + size + " events, will discard them", new Object[0]);
                    TTAppEventLogger.o = TTAppEventLogger.o + size;
                    TikTokBusinessSdk.DiskStatusListener diskStatusListener = TikTokBusinessSdk.diskListener;
                    if (diskStatusListener != null) {
                        diskStatusListener.onDumped(TTAppEventLogger.o);
                    }
                }
                tTLogger.debug("Failed to flush %d events in total", Integer.valueOf(d));
                c = 0;
                d = 0;
                e = 0;
                e();
                return arrayList;
            }
            return new ArrayList();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static String g(JSONObject jSONObject) {
        return HttpRequestUtil.doPost("https://" + TikTokBusinessSdk.getApiTrackDomain() + "/api/v1/app_sdk/monitor", h, jSONObject.toString());
    }

    public static JSONObject h(TTAppEvent tTAppEvent) {
        if (tTAppEvent == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", tTAppEvent.getType());
            if (tTAppEvent.getEventName() != null) {
                jSONObject.put("event", tTAppEvent.getEventName());
            }
            if (!TextUtils.isEmpty(tTAppEvent.getEventId())) {
                jSONObject.put("event_id", tTAppEvent.getEventId());
            }
            jSONObject.put("timestamp", TimeUtil.getISO8601Timestamp(tTAppEvent.getTimeStamp()));
            if (TikTokBusinessSdk.isInSdkLDUMode().booleanValue()) {
                jSONObject.put("limited_data_use", true);
            }
            JSONObject jSONObject2 = new JSONObject(tTAppEvent.getPropertiesJson());
            if (jSONObject2.length() != 0) {
                jSONObject.put("properties", jSONObject2);
            }
            jSONObject.put("context", TTRequestBuilder.j(tTAppEvent));
            if (SystemInfoUtil.getInstallReferrer() != null) {
                jSONObject.put("gp_referrer_install_ts", SystemInfoUtil.getInstallReferrer().getGpReferrerInstallTs());
                jSONObject.put("gp_referrer_click_ts", SystemInfoUtil.getInstallReferrer().getGpReferrerClickTs());
            }
            if (tTAppEvent.getScreenShot() != null) {
                jSONObject.put("screenshot", tTAppEvent.getScreenShot());
            }
            return jSONObject;
        } catch (JSONException e2) {
            TTCrashHandler.handleCrash(a, e2, 2);
            return null;
        }
    }
}
