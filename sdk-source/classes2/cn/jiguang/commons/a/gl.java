package cn.jiguang.commons.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.RoomDatabase;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.azure.core.http.ContentType;
import com.azure.core.implementation.logging.LoggingKeys;
import com.azure.core.util.AuthorizationChallengeHandler;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class gl {
    public static String a = "";
    private static final String b = hf.a(new byte[]{88, 99, 23, 33, 91, 70, 122, 67, 18, 113, 127, 85, 75, 114, 108, 120});
    private static final String c = hf.a(new byte[]{65, 8, 65, 72, 109, 123, 93, 64, 118, 122, 88, 68, 82, 67, 76, 43});
    private static final String d;
    private static final String e;
    private static final String f;
    private static LinkedList<String> l;
    private static final go m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Context f155i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f156j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f157k;

    static {
        String strA = hf.a(new byte[]{88, 84, 109, 120, 101, 43, 31, 15, 122, 109, 37, 116, 7, 21, 125, 61, 56, 123, 64, 85, 106, 96, 56, 114, 94, 15, 110, 97, 57});
        d = strA;
        String strA2 = hf.a(new byte[]{121, 68, 84, 105, 123, 44, 62, 31, 67, 124, 59, 115, 38, 5, 68, 44, 37, 127, 97, 70, 22, 55, 98, 102, 100, 67, 72, 55, 107, 120, 62, 71, 73, 54});
        e = strA2;
        f = strA;
        l = new LinkedList<>();
        m = new go((byte) 0);
        l.clear();
        l.add(strA);
        l.add(strA2);
    }

    private gl() {
        StringBuilder sb = new StringBuilder();
        String str = f;
        sb.append(str);
        sb.append(hf.a(new byte[]{82, 120, 56, 117, 117, 85}));
        this.f153g = sb.toString();
        this.f154h = str + hf.a(new byte[]{66, 125, 56, 100, 32, 65});
        this.f156j = 0L;
        this.f157k = JConstants.DAY;
    }

    private dm a(Network network, String str, String str2, JSONObject jSONObject, String str3) {
        dl dlVar = new dl(str2);
        dlVar.b(str);
        be beVarA = be.a();
        String strJ = be.j();
        long jF = beVarA.f();
        if (jF > 0) {
            dlVar.a("X-UDD", be.a(jF));
        }
        if (!TextUtils.isEmpty(strJ)) {
            dlVar.a("X-App-Key", strJ);
        }
        if (network != null) {
            dlVar.a(network);
        }
        str.hashCode();
        switch (str) {
            case "GET":
                return dn.b(dlVar);
            case "PUT":
            case "POST":
                a(dlVar, jSONObject);
                dlVar.a(str3);
                return dn.b(dlVar);
            default:
                ec.b().a((Object) 1038);
                return null;
        }
    }

    private static String b(String str) {
        try {
            return Base64.encodeToString(hx.a(str.getBytes("UTF-8"), c, b, true), 2);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static ConnectivityManager d() {
        ec ecVarB;
        int i2;
        Context contextA = gy.a();
        if (contextA == null) {
            ecVarB = ec.b();
            i2 = 1001;
        } else {
            if (hv.a("android.permission.ACCESS_NETWORK_STATE")) {
                return (ConnectivityManager) contextA.getSystemService("connectivity");
            }
            ecVarB = ec.b();
            i2 = AnalyticsListener.EVENT_LOAD_CANCELED;
        }
        ecVarB.a(Integer.valueOf(i2));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e() {
        ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_AUDIO_CODEC_ERROR));
    }

    private JSONObject f() {
        try {
            JSONObject jSONObjectG = g();
            if (jSONObjectG == null) {
                ec.b().a((Object) 1035);
                return null;
            }
            be.a();
            jSONObjectG.put("core_sdk_ver", be.g());
            di.a("JUaidManager", "req url internal, jlen=" + jSONObjectG.length());
            return a(this.f154h, jSONObjectG, true);
        } catch (Throwable unused) {
            ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_VIDEO_INPUT_FORMAT_CHANGED));
            return null;
        }
    }

    private static JSONObject g() {
        ec ecVarB;
        int iValueOf;
        JSONObject jSONObject = new JSONObject();
        try {
            be beVarA = be.a();
            String strJ = be.j();
            long jF = beVarA.f();
            if (a(strJ, jF, be.i())) {
                jSONObject.put("appkey", strJ);
                jSONObject.put("uid", jF);
                jSONObject.put("os_ver", ay.a().b(AnalyticsListener.EVENT_AUDIO_SINK_ERROR, false));
                jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY);
                return jSONObject;
            }
            if (TextUtils.isEmpty(strJ)) {
                di.d("JUaidManager", "appKey is null, no need req");
                ecVarB = ec.b();
                iValueOf = 1013;
            } else {
                if (jF > 0) {
                    di.d("JUaidManager", "registration credentials unavailable, no need req");
                    return null;
                }
                di.d("JUaidManager", "uid is invalid, no need req");
                ecVarB = ec.b();
                iValueOf = Integer.valueOf(AnalyticsListener.EVENT_AUDIO_SINK_ERROR);
            }
            ecVarB.a(iValueOf);
            return null;
        } catch (Throwable unused) {
        }
    }

    public /* synthetic */ gl(byte b2) {
        this();
    }

    public static gl a() {
        return gp.a;
    }

    public final void b() {
        ec ecVarB;
        Object obj;
        try {
            if (this.f157k == JConstants.DAY) {
                ecVarB = ec.b();
                obj = 1056;
            } else {
                ecVarB = ec.b();
                obj = "stime" + this.f157k;
            }
            ecVarB.a(obj);
            boolean zB = hv.b("android.permission.CHANGE_NETWORK_STATE");
            ec.b().a(Integer.valueOf(zB ? 1045 : 1046));
            ConnectivityManager connectivityManagerD = d();
            if (connectivityManagerD == null) {
                ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_LOAD_ERROR));
                di.a("JUaidManager", "no connectivityManager hadChangePermission= " + zB);
                a(zB);
                return;
            }
            Network activeNetwork = connectivityManagerD.getActiveNetwork();
            if (activeNetwork == null) {
                ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_DOWNSTREAM_FORMAT_CHANGED));
                a(connectivityManagerD, zB);
                return;
            }
            NetworkCapabilities networkCapabilities = connectivityManagerD.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities == null) {
                ec.b().a((Object) 1005);
                a(connectivityManagerD, zB);
                return;
            }
            boolean z = false;
            boolean zHasTransport = networkCapabilities.hasTransport(0);
            try {
                boolean zHasTransport2 = networkCapabilities.hasTransport(1);
                StringBuilder sb = new StringBuilder("n");
                if (zHasTransport2) {
                    sb.append(1);
                    ec.b().a((Object) 1043);
                }
                if (zHasTransport) {
                    sb.append(0);
                    ec.b().a((Object) 1042);
                }
                if (networkCapabilities.hasTransport(3)) {
                    sb.append(3);
                }
                if (networkCapabilities.hasTransport(2)) {
                    sb.append(2);
                }
                if (networkCapabilities.hasTransport(4)) {
                    sb.append(4);
                }
                if (networkCapabilities.hasTransport(5)) {
                    sb.append(5);
                }
                if (networkCapabilities.hasTransport(6)) {
                    sb.append(6);
                }
                ec.b().a(sb.toString());
            } catch (Throwable unused) {
                ec.b().a((Object) 1044);
            }
            boolean zHasCapability = networkCapabilities.hasCapability(12);
            boolean zHasCapability2 = networkCapabilities.hasCapability(16);
            if (!zHasCapability) {
                ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE));
                a(connectivityManagerD, zB);
                return;
            }
            if (!zHasCapability2) {
                ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_AUDIO_ENABLED));
                a(connectivityManagerD, zB);
                return;
            }
            ec.b().a((Object) 1048);
            di.a("JUaidManager", "new network, hadChangePermission= " + zB + " hasTransportCell=" + zHasTransport);
            if (zB && !zHasTransport) {
                z = true;
            }
            a(z);
        } catch (Throwable unused2) {
            ec.b().a((Object) 1044);
        }
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new String(hx.a(Base64.decode(str, 2), c, b, false));
        } catch (Throwable unused) {
            return "";
        }
    }

    public final void b(Context context) {
        if (context == null) {
            di.d("JUaidManager", "updateImmediately failed: context is null");
            return;
        }
        boolean zA = dq.a("JUaidManager", this.f156j, this.f157k);
        di.a("JUaidManager", "updateImmediately: businessCondition=" + zA);
        if (!zA) {
            di.a("JUaidManager", "Reset request time and continue update");
            a(0L, this.f157k);
        }
        a(context);
    }

    private JSONObject a(String str, JSONObject jSONObject, boolean z) {
        ec ecVarB;
        int i2;
        if (jSONObject == null) {
            return null;
        }
        try {
            String strOptString = jSONObject.optString("appkey");
            long jOptLong = jSONObject.optLong("uid", 0L);
            be beVarA = be.a();
            String strJ = be.j();
            long jF = beVarA.f();
            String strI = be.i();
            if (a(strJ, jF, strI) && be.a(strJ, jF, strOptString, jOptLong)) {
                String strValueOf = String.valueOf(jF);
                String upperCase = ha.a(strValueOf + ha.a(strI).toUpperCase()).toUpperCase();
                if (TextUtils.isEmpty(upperCase)) {
                    return null;
                }
                String strEncodeToString = Base64.encodeToString((strValueOf + ":" + upperCase).getBytes(), 10);
                if (TextUtils.isEmpty(strEncodeToString)) {
                    return null;
                }
                String strReplace = str;
                int i3 = 0;
                boolean z2 = false;
                while (i3 < l.size()) {
                    if (z2) {
                        strReplace = (z2 || i3 != l.size() - 1) ? str : str.replace(d, e);
                    } else {
                        strReplace = strReplace.replace(d, e);
                        z2 = true;
                    }
                    di.a("JUaidManager", "url req, plen=" + jSONObject.length());
                    dl dlVar = new dl(strReplace);
                    dlVar.a("Content-Type", ContentType.APPLICATION_JSON);
                    dlVar.a("Accept", ContentType.APPLICATION_JSON);
                    dlVar.a("X-Http-Platform", "android");
                    dlVar.a("X-Http-Appkey", jSONObject.optString("appkey"));
                    dlVar.a(AuthorizationChallengeHandler.AUTHORIZATION, "Basic " + strEncodeToString);
                    dlVar.a("Charset", "UTF-8");
                    dlVar.a("X-UDD", be.a(jF));
                    dlVar.a(b(jSONObject.toString()));
                    dm dmVarA = dn.a(dlVar);
                    int iC = dmVarA.c();
                    di.a("JUaidManager", "responseCode:" + iC);
                    String strA = dmVarA.a();
                    StringBuilder sb = new StringBuilder("rsp len=");
                    sb.append(TextUtils.isEmpty(strA) ? 0 : strA.length());
                    di.a("JUaidManager", sb.toString());
                    if (200 != iC) {
                        ecVarB = ec.b();
                        i2 = z ? AnalyticsListener.EVENT_VIDEO_DECODER_INITIALIZED : AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES;
                    } else if (TextUtils.isEmpty(strA)) {
                        ecVarB = ec.b();
                        i2 = z ? AnalyticsListener.EVENT_VIDEO_DECODER_RELEASED : AnalyticsListener.EVENT_AUDIO_TRACK_RELEASED;
                    } else {
                        String strA2 = a(strA);
                        StringBuilder sb2 = new StringBuilder("req ok, body len=");
                        sb2.append(TextUtils.isEmpty(strA2) ? 0 : strA2.length());
                        di.a("JUaidManager", sb2.toString());
                        JSONObject jSONObject2 = new JSONObject(strA2);
                        if (2000 == jSONObject2.optInt(JThirdPlatFormInterface.KEY_CODE)) {
                            return jSONObject2;
                        }
                        ecVarB = ec.b();
                        i2 = z ? AnalyticsListener.EVENT_VIDEO_DISABLED : 1033;
                    }
                    ecVarB.a(Integer.valueOf(i2));
                    i3++;
                }
                return null;
            }
            di.d("JUaidManager", "registration credentials changed, skip uaid request");
            return null;
        } catch (Throwable unused) {
            ec.b().a(Integer.valueOf(z ? 1036 : 1037));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, String str2, JSONObject jSONObject, String str3, String str4) {
        a((Network) null, str, str2, jSONObject, str3, str4);
    }

    private static JSONObject a(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (TextUtils.isEmpty(key)) {
                    key = TextUtils.isEmpty(value) ? "空key" : value;
                }
                jSONObject.put(key, value);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    private void a(long j2) {
        a(System.currentTimeMillis(), j2);
    }

    private void a(long j2, long j3) {
        this.f156j = j2;
        if (j3 <= 0) {
            j3 = JConstants.DAY;
        }
        SharedPreferences sharedPreferences = this.f155i.getSharedPreferences("cn.jiguang.common", 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("uaid_last_time", this.f156j).putLong("uaid_internal_time", j3).apply();
        }
        this.f157k = j3;
        di.a("JUaidManager", "save reqTime requestTime=" + this.f156j + " next_time=" + this.f157k);
    }

    public final void a(Context context) {
        SharedPreferences sharedPreferences;
        if (be.a().d()) {
            return;
        }
        if (this.f155i == null) {
            this.f155i = context;
        }
        if ((this.f156j <= 0 || this.f157k <= 0) && (sharedPreferences = this.f155i.getSharedPreferences("cn.jiguang.common", 0)) != null) {
            this.f156j = sharedPreferences.getLong("uaid_last_time", 0L);
            this.f157k = sharedPreferences.getLong("uaid_internal_time", JConstants.DAY);
        }
        di.a("JUaidManager", "getUaidAsyn");
        ec.b().a(Integer.valueOf(RoomDatabase.MAX_BIND_PARAMETER_CNT));
        if (!ar.a().a(2201)) {
            ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_DRM_KEYS_REMOVED));
            return;
        }
        ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_DRM_KEYS_RESTORED));
        if (!dq.a("JUaidManager", this.f156j, this.f157k)) {
            ec.b().a((Object) 1012);
        } else {
            if (dq.a("JUaidManager", this.f156j, this.f157k, new gm(this))) {
                return;
            }
            ei.a().a(m, ep.DEVICE_INFO);
        }
    }

    private void a(ConnectivityManager connectivityManager, boolean z) {
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_AUDIO_INPUT_FORMAT_CHANGED));
                di.a("JUaidManager", "old network no activeNetworkInfo, hadChangePermission= " + z);
                a(z);
                return;
            }
            int type = activeNetworkInfo.getType();
            boolean zA = a(type);
            boolean z2 = false;
            boolean z3 = 1 == type;
            if (zA) {
                try {
                    ec.b().a((Object) 1040);
                } catch (Throwable unused) {
                    ec.b().a((Object) 1044);
                }
            }
            if (z3) {
                ec.b().a((Object) 1041);
            }
            ec.b().a("o" + type);
            if (!activeNetworkInfo.isConnected()) {
                ec.b().a((Object) 1010);
                return;
            }
            ec.b().a((Object) 1048);
            di.a("JUaidManager", "old net ok, hadChangePermission= " + z + " mobileNetworkType=" + zA);
            if (z && !zA) {
                z2 = true;
            }
            a(z2);
        } catch (Throwable unused2) {
            ec.b().a((Object) 1044);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Network network, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        dm dmVarA = a(network, str, str2, jSONObject, str3);
        StringBuilder sb = new StringBuilder("performRequest code=");
        sb.append(dmVarA != null ? dmVarA.c() : -1);
        di.a("JUaidManager", sb.toString());
        a(dmVarA, str4);
    }

    private static void a(dl dlVar, JSONObject jSONObject) {
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                dlVar.a(next, jSONObject.getString(next));
            }
        } catch (Throwable unused) {
        }
    }

    private void a(dm dmVar, String str) {
        ec ecVarB;
        int iValueOf;
        ec ecVarB2;
        int iValueOf2;
        try {
            if (dmVar != null) {
                int iC = dmVar.c();
                String strA = dmVar.a();
                di.a("JUaidManager", "token code:" + iC);
                StringBuilder sb = new StringBuilder("token resp len=");
                sb.append(TextUtils.isEmpty(strA) ? 0 : strA.length());
                di.a("JUaidManager", sb.toString());
                if (200 != iC) {
                    ecVarB2 = ec.b();
                    iValueOf2 = Integer.valueOf(AnalyticsListener.EVENT_VIDEO_CODEC_ERROR);
                } else if (TextUtils.isEmpty(strA)) {
                    ecVarB = ec.b();
                    iValueOf = Integer.valueOf(AnalyticsListener.EVENT_AUDIO_TRACK_INITIALIZED);
                } else {
                    JSONObject jSONObjectG = g();
                    if (jSONObjectG == null) {
                        ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_VIDEO_ENABLED));
                        return;
                    }
                    jSONObjectG.put("channelId", str);
                    be.a();
                    jSONObjectG.put("core_sdk_ver", be.g());
                    jSONObjectG.put("respBody", strA);
                    jSONObjectG.put("respHeader", a(dmVar.d()));
                    di.a("JUaidManager", "rpt token start, jlen=" + jSONObjectG.length());
                    JSONObject jSONObjectA = a(this.f153g, jSONObjectG, false);
                    StringBuilder sb2 = new StringBuilder("rpt token rsp code=");
                    sb2.append(jSONObjectA != null ? jSONObjectA.optInt(JThirdPlatFormInterface.KEY_CODE) : -1);
                    di.a("JUaidManager", sb2.toString());
                    if (jSONObjectA == null) {
                        ecVarB = ec.b();
                        iValueOf = Integer.valueOf(AnalyticsListener.EVENT_AUDIO_TRACK_RELEASED);
                    } else if (jSONObjectA.optInt(JThirdPlatFormInterface.KEY_CODE) == 2000) {
                        di.a("JUaidManager", "reportToken success");
                        ecVarB = ec.b();
                        iValueOf = 1000;
                    } else {
                        di.a("JUaidManager", "reportToken fail");
                        ecVarB2 = ec.b();
                        iValueOf2 = 1033;
                    }
                }
                ecVarB2.a(iValueOf2);
                return;
            }
            ecVarB = ec.b();
            iValueOf = Integer.valueOf(AnalyticsListener.EVENT_PLAYER_RELEASED);
            ecVarB.a(iValueOf);
        } catch (Throwable unused) {
            ec.b().a((Object) 1034);
        }
    }

    private void a(String str, String str2, JSONObject jSONObject, String str3, String str4) {
        try {
            ConnectivityManager connectivityManagerD = d();
            if (connectivityManagerD == null) {
                di.a("JUaidManager", "No connectivity manager available");
                b(str, str2, jSONObject, str3, str4);
                return;
            }
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(12);
            builder.addTransportType(0);
            connectivityManagerD.requestNetwork(builder.build(), new gn(this, str, str2, jSONObject, str3, str4, connectivityManagerD), 15000);
        } catch (Throwable unused) {
            e();
        }
    }

    private void a(JSONObject jSONObject, boolean z) {
        ec ecVarB;
        int i2;
        try {
            boolean zA = au.a().a(1037);
            boolean z2 = zA && z;
            di.a("JUaidManager", "first enable=" + z + " server enable=" + zA + " final enable=" + z2);
            StringBuilder sb = new StringBuilder("req token from operator, data=");
            sb.append(jSONObject != null ? "json(" + jSONObject.length() + ")" : "null");
            di.a("JUaidManager", sb.toString());
            if (jSONObject == null) {
                ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_DRM_KEYS_LOADED));
                return;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
            if (jSONArrayOptJSONArray == null) {
                ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_DRM_SESSION_RELEASED));
                return;
            }
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i3);
                String strOptString = jSONObject2.optString("channelId");
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("headers");
                String strOptString2 = jSONObject2.optString(LoggingKeys.HTTP_METHOD_KEY);
                String strOptString3 = jSONObject2.optString("requestBody");
                String strOptString4 = jSONObject2.optString(LoggingKeys.URL_KEY);
                String upperCase = strOptString2.toUpperCase();
                ec.b().a((Object) 1055);
                if (z2) {
                    a(upperCase, strOptString4, jSONObjectOptJSONObject, strOptString3, strOptString);
                    ecVarB = ec.b();
                    i2 = 1051;
                } else {
                    b(upperCase, strOptString4, jSONObjectOptJSONObject, strOptString3, strOptString);
                    ecVarB = ec.b();
                    i2 = 1052;
                }
                ecVarB.a(i2);
            }
        } catch (Throwable unused) {
            ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_AUDIO_CODEC_ERROR));
        }
    }

    private void a(boolean z) {
        try {
            JSONObject jSONObjectF = f();
            if (jSONObjectF == null) {
                ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED));
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObjectF.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                a(this.f157k);
                ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_DRM_KEYS_LOADED));
                return;
            }
            boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("token_switch");
            long jOptLong = jSONObjectOptJSONObject.optLong("next_time") * 1000;
            di.a("JUaidManager", "mSwitch=" + zOptBoolean + " internalTime=" + jOptLong);
            a(jOptLong);
            dq.a("JUaidManager");
            if (!zOptBoolean) {
                ec.b().a(Integer.valueOf(AnalyticsListener.EVENT_VIDEO_FRAME_PROCESSING_OFFSET));
            } else {
                ec.b().a((Object) 1053);
                a(jSONObjectOptJSONObject, z);
            }
        } catch (Throwable th) {
            ec.b().a((Object) 1024);
            di.d("JUaidManager", "startReq err:" + th.getMessage());
        }
    }

    private static boolean a(int i2) {
        return i2 == 0 || i2 == 4 || i2 == 5 || i2 == 2 || i2 == 6 || i2 == 3;
    }

    private static boolean a(String str, long j2, String str2) {
        return (TextUtils.isEmpty(str) || j2 <= 0 || TextUtils.isEmpty(str2)) ? false : true;
    }
}
