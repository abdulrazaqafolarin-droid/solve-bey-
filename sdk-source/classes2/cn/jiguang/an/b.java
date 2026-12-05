package cn.jiguang.an;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jiguang.ar.n;
import cn.jiguang.ar.o;
import cn.jiguang.ar.q;
import cn.jiguang.internal.JConstants;
import cn.jiguang.r.f;
import com.applovin.sdk.AppLovinEventTypes;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class b {
    private static Float a(Intent intent) {
        try {
            int intExtra = intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra != -1 && intExtra2 != -1) {
                return Float.valueOf((intExtra / intExtra2) * 100.0f);
            }
            return null;
        } catch (Exception e) {
            f.a("SentryUtils", "Error getting device battery level.", e);
            return null;
        }
    }

    private static Boolean b(Intent intent) {
        try {
            int intExtra = intent.getIntExtra("plugged", -1);
            boolean z = true;
            if (intExtra != 1 && intExtra != 2) {
                z = false;
            }
            return Boolean.valueOf(z);
        } catch (Exception e) {
            f.a("SentryUtils", "Error getting device charging state.", e);
            return null;
        }
    }

    private static Float c(Intent intent) {
        try {
            int intExtra = intent.getIntExtra("temperature", -1);
            if (intExtra != -1) {
                return Float.valueOf(intExtra / 10.0f);
            }
            return null;
        } catch (Exception e) {
            f.a("SentryUtils", "Error getting battery temperature.", e);
            return null;
        }
    }

    private static JSONArray d() {
        JSONArray jSONArray = new JSONArray();
        for (String str : Build.SUPPORTED_ABIS) {
            jSONArray.put(str);
        }
        return jSONArray;
    }

    private static ActivityManager.MemoryInfo e(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            f.c("SentryUtils", "Error getting MemoryInfo.");
            return null;
        } catch (Exception e) {
            f.a("SentryUtils", "Error getting MemoryInfo.", e);
            return null;
        }
    }

    private static Intent f(Context context) {
        return q.a(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), null, null, false);
    }

    private static String g(Context context) {
        try {
            String strQ = cn.jiguang.ar.a.a().q(context);
            if (TextUtils.isEmpty(strQ)) {
                return null;
            }
            return strQ.split(" ", -1)[0];
        } catch (Exception e) {
            f.a("SentryUtils", "Error getting device family.", e);
            return null;
        }
    }

    private static cn.jiguang.ag.b.a h(Context context) {
        Exception e;
        cn.jiguang.ag.b.a aVarA;
        try {
            aVarA = cn.jiguang.ag.b.a(context.getResources().getConfiguration().orientation);
            if (aVarA == null) {
                try {
                    f.f("SentryUtils", "No device orientation available (ORIENTATION_SQUARE|ORIENTATION_UNDEFINED)");
                    return null;
                } catch (Exception e2) {
                    e = e2;
                    f.a("SentryUtils", "Error getting device orientation.", e);
                    return aVarA;
                }
            }
        } catch (Exception e3) {
            e = e3;
            aVarA = null;
        }
        return aVarA;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    private static Boolean i(Context context) {
        boolean z;
        try {
            boolean z2 = true;
            if (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) {
                z = true;
            } else {
                String str = Build.FINGERPRINT;
                if (str.startsWith("generic") || str.startsWith("unknown")) {
                    z = true;
                } else {
                    String str2 = Build.HARDWARE;
                    if (str2.contains("goldfish") || str2.contains("ranchu")) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            String strM = cn.jiguang.ar.a.a().m(context);
            if (!TextUtils.isEmpty(strM)) {
                z = z || strM.contains("sdk_google") || strM.contains("google_sdk") || strM.contains("sdk") || strM.contains("sdk_x86") || strM.contains("vbox86p") || strM.contains("emulator") || strM.contains("simulator");
            }
            String strT = cn.jiguang.ar.a.a().t(context);
            if (!TextUtils.isEmpty(strT)) {
                z = z || strT.contains("Genymotion");
            }
            String strQ = cn.jiguang.ar.a.a().q(context);
            if (!TextUtils.isEmpty(strQ)) {
                if (!z && !strQ.contains("google_sdk") && !strQ.contains("Emulator") && !strQ.contains("Android SDK built for x86")) {
                    z2 = false;
                }
                z = z2;
            }
            return Boolean.valueOf(z);
        } catch (Exception e) {
            f.b("SentryUtils", "Error checking whether application is running in an emulator.", e);
            return null;
        }
    }

    private static DisplayMetrics j(Context context) {
        try {
            return context.getResources().getDisplayMetrics();
        } catch (Exception e) {
            f.a("SentryUtils", "Error getting DisplayMetrics.", e);
            return null;
        }
    }

    private static Long a(ActivityManager.MemoryInfo memoryInfo) {
        return Long.valueOf(memoryInfo.totalMem);
    }

    private static String b() {
        return Build.CPU_ABI;
    }

    private static String c() {
        return Build.CPU_ABI2;
    }

    public static JSONObject d(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("build", Build.DISPLAY);
            jSONObject.put("kernel_version", cn.jiguang.ar.a.e());
            jSONObject.put("name", "Android");
            jSONObject.put("rooted", cn.jiguang.ar.a.a().l(context));
            jSONObject.put("version", cn.jiguang.ar.a.a().v(context));
            return jSONObject;
        } catch (JSONException e) {
            f.a("SentryUtils", "Error getting OperatingSystem.", e);
            return null;
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.contains("cn.jpush.im")) {
            return "JMessage";
        }
        if (str.contains("cn.jiguang.analytics")) {
            return "JAnalysis";
        }
        if (str.contains("cn.jiguang.share")) {
            return "JShare";
        }
        if (str.contains("cn.jiguang.union.ads") || str.contains("cn.jiguang.ads")) {
            return "JAd";
        }
        if (str.contains("cn.jiguang.verifysdk")) {
            return "JVerification";
        }
        if (str.contains("cn.jiguang.jmlinksdk")) {
            return "JMlink";
        }
        if (str.contains("cn.jiguang.junion")) {
            return "JUnion";
        }
        if (str.contains("cn.jiguang.portrait")) {
            return "JPortrait";
        }
        if (str.contains("cn.jpush.android") || str.contains("cn.jpush")) {
            return "JPush";
        }
        return (str.contains("cn.jiguang.common") || str.contains("cn.jiguang")) ? JConstants.SDK_TYPE : "";
    }

    public static JSONObject b(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TtmlNode.ATTR_ID, cn.jiguang.q.a.a(context) + "|" + cn.jiguang.d.a.b(context));
            return jSONObject;
        } catch (JSONException e) {
            f.a("SentryUtils", "Error getting user.", e);
            return null;
        }
    }

    public static JSONObject c(Context context) {
        ActivityManager.MemoryInfo memoryInfoE;
        try {
            JSONObject jSONObject = new JSONObject();
            if (cn.jiguang.f.b.d(1005)) {
                jSONObject.put("archs", d());
            }
            jSONObject.put("name", cn.jiguang.ar.a.x(context));
            jSONObject.put("manufacturer", cn.jiguang.ar.a.a().t(context));
            jSONObject.put("brand", cn.jiguang.ar.a.a().r(context));
            jSONObject.put("family", g(context));
            jSONObject.put("model", cn.jiguang.ar.a.a().q(context));
            jSONObject.put("model_id", Build.ID);
            Intent intentF = f(context);
            if (intentF != null) {
                jSONObject.put("battery_level", a(intentF));
                jSONObject.put("charging", b(intentF));
                jSONObject.put("battery_temperature", c(intentF));
            }
            jSONObject.put("online", n.a());
            jSONObject.put("orientation", h(context));
            jSONObject.put("simulator", i(context));
            if (cn.jiguang.f.b.d(AnalyticsListener.EVENT_VIDEO_DECODER_INITIALIZED) && (memoryInfoE = e(context)) != null) {
                jSONObject.put("memory_size", a(memoryInfoE));
                jSONObject.put("free_memory", memoryInfoE.availMem);
                jSONObject.put("low_memory", memoryInfoE.lowMemory);
            }
            String strJ = cn.jiguang.ar.a.a().j(context);
            if (!TextUtils.isEmpty(strJ)) {
                String[] strArrSplit = strJ.split("\\*");
                try {
                    jSONObject.put("screen_width_pixels", strArrSplit[0]);
                    jSONObject.put("screen_height_pixels", strArrSplit[1]);
                } catch (Throwable unused) {
                }
            }
            DisplayMetrics displayMetricsJ = j(context);
            if (displayMetricsJ != null) {
                jSONObject.put("screen_density", displayMetricsJ.density);
                jSONObject.put("screen_dpi", displayMetricsJ.densityDpi);
            }
            jSONObject.put("boot_time", cn.jiguang.ar.a.a().w(context));
            jSONObject.put("timezone", cn.jiguang.ar.a.a().u(context));
            jSONObject.put(TtmlNode.ATTR_ID, cn.jiguang.d.a.i(context));
            jSONObject.put("language", cn.jiguang.ar.a.a().s(context));
            jSONObject.put("connection_type", n.c());
            return jSONObject;
        } catch (JSONException e) {
            f.a("SentryUtils", "Error getting Device.", e);
            return null;
        }
    }

    public static JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", "sentry.java.android");
            jSONObject.put("version", "5.0.1");
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", "maven:io.sentry:sentry");
            jSONObject2.put("version", "5.0.1");
            jSONArray.put(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("name", "maven:io.sentry:sentry-android-core");
            jSONObject3.put("version", "5.0.1");
            jSONArray.put(jSONObject3);
            jSONObject.put("packages", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            f.a("SentryUtils", "Error getting SDK version.", e);
            return null;
        }
    }

    public static JSONObject a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            Pair<String, Long> pairD = cn.jiguang.q.a.d(context);
            jSONObject.put("app_build", Long.toString(((Long) pairD.second).longValue()));
            jSONObject.put("app_identifier", o.a(context));
            jSONObject.put("app_name", cn.jiguang.ar.a.i(context));
            jSONObject.put("app_start_time", cn.jiguang.a.a.f3i);
            jSONObject.put("app_version", pairD.first);
            return jSONObject;
        } catch (JSONException e) {
            f.a("SentryUtils", "Error getting App.", e);
            return null;
        }
    }
}
