package cn.jiguang.f;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import cn.jiguang.commons.j.c;
import cn.jiguang.commons.j.m;
import cn.jiguang.e.g;
import cn.jiguang.e.j;
import cn.jiguang.e.l;
import cn.jiguang.q.d;
import cn.jiguang.r.f;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    public static String a = "DISABLE_DATA";
    public static String b = "ENABLE_DATA";
    public static String c = "KEY_CHANNEL";
    public static String d = "KEY_PLATFORM_TYPE";
    public static String e = "KEY_PLATFORM_REGID";
    private static AtomicBoolean f = new AtomicBoolean();

    public static class a {
        private static volatile a b;
        private boolean a;
        private Context c;

        private a(Context context) {
            this.a = false;
            this.c = context;
            this.a = ((Boolean) l.a(context, b(context))).booleanValue();
            f.c("DataCollectorDefaultApi", "isConfigControl:" + this.a);
        }

        public static a a(Context context) {
            if (b == null) {
                synchronized (a.class) {
                    try {
                        if (b == null) {
                            b = new a(context);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return b;
        }

        private static g<Boolean> b(Context context) {
            return new g<>("cn.jiguang.sdk.common.core_middle_common_" + d.b(context), "load_config", Boolean.FALSE);
        }

        private static String f() {
            try {
                f.c("DataCollectorDefaultApi", "getBaseBandApi");
                Object objA = b.a(2001, true);
                if (objA instanceof String) {
                    return (String) objA;
                }
                f.i("DataCollectorDefaultApi", "getBaseBandApi() returned non-String object: " + objA);
                return "";
            } catch (Throwable th) {
                f.i("DataCollectorDefaultApi", "Exception in getBaseBandApi: " + th.getMessage());
                return "";
            }
        }

        private static String g() {
            try {
                f.c("DataCollectorDefaultApi", "getAndroidIdApi");
                Object objA = b.a(1001, true);
                if (objA instanceof String) {
                    return (String) objA;
                }
                f.i("DataCollectorDefaultApi", "getAndroidIdApi() returned non-String object: " + objA);
                return "";
            } catch (Throwable th) {
                f.i("DataCollectorDefaultApi", "Exception in getAndroidIdApi: " + th.getMessage());
                return "";
            }
        }

        private static String h() {
            try {
                f.c("DataCollectorDefaultApi", "getAndroidIdApi");
                Object objA = b.a(AnalyticsListener.EVENT_VIDEO_INPUT_FORMAT_CHANGED, true);
                if (objA instanceof String) {
                    return (String) objA;
                }
                f.i("DataCollectorDefaultApi", "getResolutioneApi() returned non-String object: " + objA);
                return "0*0";
            } catch (Throwable th) {
                f.i("DataCollectorDefaultApi", "Exception in getResolutioneApi: " + th.getMessage());
                return "0*0";
            }
        }

        public String c() {
            if (this.a) {
                return b.a();
            }
            f.c("DataCollectorDefaultApi", "getBaseBandApi:" + this.a);
            return f();
        }

        public String d() {
            return this.a ? b.l() : g();
        }

        public String e() {
            if (this.a) {
                return b.g();
            }
            f.c("DataCollectorDefaultApi", "getResolutioneApi:" + this.a);
            return h();
        }

        public void a() {
            f.c("DataCollectorDefaultApi", "setConfigControl:" + this.a);
            if (this.a) {
                return;
            }
            Context context = this.c;
            l.a(context, (g<?>[]) new g[]{b(context).a(Boolean.TRUE)});
            this.a = true;
        }

        public boolean b() {
            return this.a;
        }
    }

    /* JADX INFO: renamed from: cn.jiguang.f.b$b, reason: collision with other inner class name */
    public static class C0020b {
        public static Object a(int i2, String str, Bundle bundle, Object... objArr) {
            f.c("JCommonHelper", "onEvent: " + i2 + ", action:" + str);
            return m.e(cn.jiguang.ar.d.a(), i2, str, bundle, objArr);
        }

        public static Object a(Context context, int i2, String str, Bundle bundle, Object... objArr) {
            f.c("JCommonHelper", "onEvent c: " + i2 + ", action:" + str);
            return m.e(context, i2, str, bundle, objArr);
        }

        public static void a(c cVar) {
            m.a(cVar);
        }
    }

    public static List<String> A() {
        try {
            Object objA = C0020b.a(20, null, null, new Object[0]);
            if (objA instanceof List) {
                return (List) objA;
            }
            f.i("JCommonHelper", "getAppPackageNames() returned non-List object: " + objA);
            return null;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getAppPackageNames: " + th.getMessage());
            return null;
        }
    }

    public static JSONObject B() {
        return e(false);
    }

    public static JSONObject C() {
        try {
            Object objB = b(AnalyticsListener.EVENT_AUDIO_CODEC_ERROR);
            if (objB instanceof JSONObject) {
                return (JSONObject) objB;
            }
            f.i("JCommonHelper", "getNcidBox() returned non-JSONObject object: " + objB);
            return null;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getNcidBox: " + th.getMessage());
            return null;
        }
    }

    public static JSONArray D() {
        try {
            Object objA = C0020b.a(14, null, null, Integer.valueOf(AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED));
            if (objA != null && (objA instanceof JSONArray)) {
                return (JSONArray) objA;
            }
            return null;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in sendAction: " + th.getMessage());
            return null;
        }
    }

    public static PackageInfo a(String str, int i2) {
        try {
            return (PackageInfo) C0020b.a(17, null, null, str, Integer.valueOf(i2));
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getPackageInfo: " + th.getMessage());
            return null;
        }
    }

    public static Object b(int i2) {
        try {
            return C0020b.a(14, null, null, Integer.valueOf(i2));
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getData: " + th.getMessage());
            return null;
        }
    }

    public static String c() {
        try {
            Object objA = a(1013, true);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getModel() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getModel: " + th.getMessage());
            return "";
        }
    }

    public static String d() {
        try {
            Object objB = b(AnalyticsListener.EVENT_VIDEO_DISABLED);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getScreenSize() returned non-String object: " + objB);
            return "0";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getScreenSize: " + th.getMessage());
            return "0";
        }
    }

    public static int e(int i2) {
        try {
            Object objA = C0020b.a(27, null, null, new Object[0]);
            if (objA instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) objA;
                if (jSONObject.optBoolean("isCharging")) {
                    return jSONObject.optInt("plugged", -1);
                }
                return -1;
            }
            f.i("JCommonHelper", "getChargedStatus() returned non-Integer object: " + objA);
            return i2;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getChargedStatus: " + th.getMessage());
            return i2;
        }
    }

    public static String f() {
        try {
            Object objB = b(1601);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getLocalBssid() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getLocalBssid: " + th.getMessage());
            return "";
        }
    }

    public static long g(int i2) {
        JSONObject jSONObjectH = h(i2);
        if (jSONObjectH != null) {
            return jSONObjectH.optLong("sc");
        }
        return 0L;
    }

    public static String h() {
        try {
            Object objB = b(AnalyticsListener.EVENT_AUDIO_ENABLED);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getFingerprint() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getFingerprint: " + th.getMessage());
            return "";
        }
    }

    public static String i() {
        try {
            Object objB = b(AnalyticsListener.EVENT_VIDEO_ENABLED);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getProduct() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getProduct: " + th.getMessage());
            return "";
        }
    }

    public static String j() {
        try {
            Object objB = b(1010);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getMac() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getMac: " + th.getMessage());
            return "";
        }
    }

    public static boolean k() {
        try {
            Object objB = b(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS);
            if (objB instanceof Boolean) {
                return ((Boolean) objB).booleanValue();
            }
            f.i("JCommonHelper", "getRootState() returned non-Boolean object: " + objB);
            return false;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getRootState: " + th.getMessage());
            return false;
        }
    }

    public static String l() {
        try {
            Object objB = b(1001);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getAndroidId() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getAndroidId: " + th.getMessage());
            return "";
        }
    }

    public static String m() {
        return c("");
    }

    public static String n() {
        return d("");
    }

    public static String o() {
        try {
            Object objB = b(AnalyticsListener.EVENT_AUDIO_SINK_ERROR);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getOsVersionName() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getOsVersionName: " + th.getMessage());
            return "";
        }
    }

    public static String p() {
        try {
            Object objB = b(AnalyticsListener.EVENT_DRM_KEYS_REMOVED);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getTimeZone() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getTimeZone: " + th.getMessage());
            return "";
        }
    }

    public static String q() {
        try {
            Object objB = b(AnalyticsListener.EVENT_AUDIO_UNDERRUN);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getManufacturer() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getManufacturer: " + th.getMessage());
            return "";
        }
    }

    public static String r() {
        try {
            Object objA = a(AnalyticsListener.EVENT_AUDIO_UNDERRUN, true);
            if (objA instanceof String) {
                return (String) objA;
            }
            f.i("JCommonHelper", "getManufacturerApi() returned non-String object: " + objA);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getManufacturerApi: " + th.getMessage());
            return "";
        }
    }

    public static String s() {
        try {
            Object objB = b(AnalyticsListener.EVENT_AUDIO_INPUT_FORMAT_CHANGED);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getLanguage() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getLanguage: " + th.getMessage());
            return "";
        }
    }

    public static String t() {
        try {
            Object objB = b(AnalyticsListener.EVENT_LOAD_CANCELED);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getBrand() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getBrand: " + th.getMessage());
            return "";
        }
    }

    public static String u() {
        try {
            Object objB = b(AnalyticsListener.EVENT_VIDEO_DECODER_RELEASED);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getRomVersion() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getRomVersion: " + th.getMessage());
            return "";
        }
    }

    public static String v() {
        try {
            Object objB = b(1900);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getOaid() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getOaid: " + th.getMessage());
            return "";
        }
    }

    public static String w() {
        try {
            Object objB = b(1901);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getGaid() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getGaid: " + th.getMessage());
            return "";
        }
    }

    public static String x() {
        return e("");
    }

    public static int y() {
        return e(-1);
    }

    public static Bundle z() {
        try {
            Object objA = C0020b.a(19, null, null, Boolean.FALSE);
            if (objA instanceof Bundle) {
                return (Bundle) objA;
            }
            f.i("JCommonHelper", "getGps() returned non-Bundle object: " + objA);
            return null;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getGps: " + th.getMessage());
            return null;
        }
    }

    public static Object a(int i2, boolean z) {
        try {
            return C0020b.a(14, null, null, Integer.valueOf(i2), Boolean.valueOf(z));
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getData: " + th.getMessage());
            return null;
        }
    }

    public static String b() {
        try {
            Object objB = b(1013);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getModel() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getModel: " + th.getMessage());
            return "";
        }
    }

    public static String c(String str) {
        try {
            Object objB = b(2004);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getImei() returned non-String object: " + objB);
            return str;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getImei: " + th.getMessage());
            return str;
        }
    }

    public static String d(String str) {
        try {
            Object objB = b(AnalyticsListener.EVENT_AUDIO_TRACK_RELEASED);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getFirstBoot() returned non-String object: " + objB);
            return str;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getFirstBoot: " + th.getMessage());
            return str;
        }
    }

    public static String e() {
        try {
            Object objB = b(1608);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getLocalSsid() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getLocalSsid: " + th.getMessage());
            return "";
        }
    }

    public static String f(String str) {
        try {
            Object objB = b(1504);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getIntNetworkType() returned non-Integer object: " + objB);
            return str;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getIntNetworkType: " + th.getMessage());
            return str;
        }
    }

    public static long g(String str) {
        return 0L;
    }

    public static JSONObject h(int i2) {
        try {
            JSONObject jSONObject = (JSONObject) C0020b.a(24, null, null, Integer.valueOf(i2));
            f.c("JCommonHelper", "getConfig: " + jSONObject);
            return jSONObject;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getConfig: " + th.getMessage());
            return null;
        }
    }

    public static Object a(Bundle bundle, Object... objArr) {
        try {
            return C0020b.a(26, null, bundle, objArr);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in sendAction: " + th.getMessage());
            return null;
        }
    }

    public static String b(String str) {
        try {
            Object objB = b(2005);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getImsi() returned non-String object: " + objB);
            return str;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getImsi: " + th.getMessage());
            return str;
        }
    }

    public static void c(Bundle bundle) {
        try {
            f.c("JCommonHelper", "cm");
            C0020b.a(16, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in cm: " + th.getMessage());
        }
    }

    public static void d(boolean z) {
        if (z) {
            try {
                if (j.a(cn.jiguang.ar.d.a())) {
                    f.c("JCommonHelper", "syncAuthState: push unregistered, force auth=false to jcommon");
                    z = false;
                }
            } catch (Throwable th) {
                f.i("JCommonHelper", "Exception in syncAuthState: " + th.getMessage());
                return;
            }
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("auth", z);
        C0020b.a(11, null, bundle, new Object[0]);
    }

    public static String e(String str) {
        try {
            Object objB = b(1506);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getNetworkOperator() returned non-String object: " + objB);
            return str;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getNetworkOperator: " + th.getMessage());
            return str;
        }
    }

    public static List<String> f(int i2) {
        return a(false, i2);
    }

    public static String g() {
        try {
            Object objB = b(AnalyticsListener.EVENT_VIDEO_INPUT_FORMAT_CHANGED);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getResolutione() returned non-String object: " + objB);
            return "0*0";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getResolutione: " + th.getMessage());
            return "0*0";
        }
    }

    public static void h(String str) {
    }

    public static String a() {
        try {
            Object objB = b(2001);
            if (objB instanceof String) {
                return (String) objB;
            }
            f.i("JCommonHelper", "getBaseBand() returned non-String object: " + objB);
            return "";
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getBaseBand: " + th.getMessage());
            return "";
        }
    }

    public static void b(Context context) {
        try {
            f.c("JCommonHelper", "initServerConfig");
            String strA = cn.jiguang.q.a.a(context);
            if (TextUtils.isEmpty(strA)) {
                f.i("JCommonHelper", "initServerConfig appKey: " + strA);
                return;
            }
            if (f.get()) {
                return;
            }
            f.set(true);
            a(new cn.jiguang.f.a());
            a(context, strA, cn.jiguang.a.a.c, cn.jiguang.a.a.d);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in initServerConfig: " + th.getMessage());
        }
    }

    public static void c(boolean z) {
        try {
            f.c("JCommonHelper", "syncPushState:" + z);
            Bundle bundle = new Bundle();
            bundle.putBoolean("push_state", z);
            C0020b.a(11, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in syncPushState: " + th.getMessage());
        }
    }

    public static boolean d(int i2) {
        return b(i2, true);
    }

    public static JSONObject e(boolean z) {
        try {
            Object objA = C0020b.a(21, null, null, Boolean.valueOf(z));
            if (objA instanceof JSONObject) {
                f.c("JCommonHelper", "getDeviceInfo: " + objA);
                return (JSONObject) objA;
            }
            f.i("JCommonHelper", "getDeviceInfo() returned non-JSONObject object: " + objA);
            return null;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getDeviceInfo: " + th.getMessage());
            return null;
        }
    }

    public static List<String> a(boolean z, int i2) {
        try {
            Object objA = C0020b.a(22, null, null, Boolean.valueOf(z), Integer.valueOf(i2));
            if (objA != null && (objA instanceof List)) {
                return (List) objA;
            }
            return null;
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in getAppList: " + th.getMessage());
            return null;
        }
    }

    public static void b(Bundle bundle) {
        try {
            f.c("JCommonHelper", "si");
            C0020b.a(15, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in si: " + th.getMessage());
        }
    }

    public static boolean c(int i2) {
        return b(i2, true);
    }

    public static void a(int i2) {
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("init_state", i2);
            C0020b.a(11, null, bundle, new Object[0]);
        } catch (Throwable unused) {
        }
    }

    public static void b(boolean z) {
        try {
            f.c("JCommonHelper", "syncConnectedState");
            Bundle bundle = new Bundle();
            bundle.putBoolean("connected", z);
            C0020b.a(11, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in syncConnectedState: " + th.getMessage());
        }
    }

    public static boolean c(int i2, boolean z) {
        return a(i2, z, true, true, false, false);
    }

    public static void a(long j2) {
        try {
            f.c("JCommonHelper", "onLogin");
            Bundle bundle = new Bundle();
            bundle.putLong("serverTime", j2);
            C0020b.a(13, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in onLogin: " + th.getMessage());
        }
    }

    public static boolean b(int i2, boolean z) {
        return a(i2, z, true, false, false, false);
    }

    public static void a(long j2, String str, String str2) {
        try {
            f.c("JCommonHelper", "onRegister");
            Bundle bundle = new Bundle();
            bundle.putLong("uid", j2);
            bundle.putString("regId", str2);
            bundle.putString("password", str);
            C0020b.a(12, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in onRegister: " + th.getMessage());
        }
    }

    public static void a(Context context) {
        try {
            C0020b.a(context, 23, null, null, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in init: " + th.getMessage());
        }
    }

    private static void a(Context context, String str, String str2, int i2) {
        try {
            f.c("JCommonHelper", "initServerConfig imp");
            Bundle bundle = new Bundle();
            bundle.putString("appKey", str);
            bundle.putString("jversion_name", str2);
            bundle.putInt("jversion", i2);
            C0020b.a(context, 10, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in init: " + th.getMessage());
        }
    }

    public static void a(Bundle bundle) {
        try {
            f.c("JCommonHelper", "syncUserConfig");
            C0020b.a(11, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in syncUserConfig: " + th.getMessage());
        }
    }

    private static void a(c cVar) {
        try {
            C0020b.a(cVar);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in addCallback: " + th.getMessage());
        }
    }

    public static void a(String str) {
        try {
            f.c("JCommonHelper", "syncChannel");
            Bundle bundle = new Bundle();
            bundle.putString(c, str);
            C0020b.a(11, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in syncChannel: " + th.getMessage());
        }
    }

    public static void a(String str, Bundle bundle) {
        try {
            C0020b.a(25, str, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in sendAction: " + th.getMessage());
        }
    }

    public static void a(boolean z) {
        try {
            f.c("JCommonHelper", "syncForegroundState");
            Bundle bundle = new Bundle();
            bundle.putBoolean("isForeground", z);
            C0020b.a(11, null, bundle, new Object[0]);
        } catch (Throwable th) {
            f.i("JCommonHelper", "Exception in syncForegroundState: " + th.getMessage());
        }
    }

    @SuppressLint({"DefaultLocale"})
    public static boolean a(int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        try {
            f.c("JCommonHelper", String.format("Checking isConfigEnable, params: configId=%d, useUserConfig=%b, useRegisterPro=%b, useForeground=%b, useMethodFrq=%b, useMethodCount=%b", Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
            Object objA = C0020b.a(18, null, null, Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5));
            if (objA instanceof Boolean) {
                f.c("JCommonHelper", "isConfigEnable result: " + objA);
                return ((Boolean) objA).booleanValue();
            }
            f.i("JCommonHelper", "isConfigEnable returned non-Boolean: " + objA);
            return false;
        } catch (Throwable th) {
            f.i("JCommonHelper", String.format("Exception in isConfigEnable (configId=%d): %s", Integer.valueOf(i2), th.getMessage()));
            return false;
        }
    }
}
