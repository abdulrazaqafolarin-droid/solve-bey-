package cn.jiguang.af;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.exoplayer.upstream.CmcdData;
import cn.jiguang.ar.n;
import cn.jiguang.ar.s;
import cn.jiguang.ar.u;
import cn.jiguang.internal.JConstants;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.net.HttpUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.applovin.shadow.okio.Utf8;
import com.azure.core.http.ContentType;
import com.azure.core.util.AuthorizationChallengeHandler;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class i {
    public static final String a;
    public static final String b;
    public static final String c;
    private static final String d;
    private static final String e;
    private static AtomicBoolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static AtomicBoolean f31g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static AtomicBoolean f32h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static LinkedList<String> f33i;

    static {
        String strB = cn.jiguang.ar.k.b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 83, 69, 42, 109, 33, 36, 84, 21, 55, 98, 102, 100, 67, 72, 55, 107, 120, 62, 83, 90, 54, 106, 46, 36, 86, 68, 45, 109, 35, 39, 8, 24, 42, 59, 115, 40, 2});
        d = strB;
        String strB2 = cn.jiguang.ar.k.b(new byte[]{96, 98, 101, 64, 83, 35, 39, 57, 114, 85, 19, 124, Utf8.REPLACEMENT_BYTE, 35, 117, 5, 13, 112, 120, 96, 39, 30, 74, 105, 125, 101, 121, 30, 67, 119, 39, 117, 107, 31, 66, 33, 61, 112, 117, 4, 69, 44, 62, 46, 41, 3, 19, 124, 49, 36});
        e = strB2;
        f = new AtomicBoolean(false);
        f31g = new AtomicBoolean(false);
        f32h = new AtomicBoolean(false);
        f33i = new LinkedList<>();
        a = cn.jiguang.ar.k.b(new byte[]{33, 0, 16, 41, 56, 38, 33, 0, 16, 41, 56, 38, 33, 0, 16, 41});
        f33i.clear();
        f33i.add(strB);
        f33i.add(strB2);
        b = cn.jiguang.ar.k.b(new byte[]{109, 80, 79, 112, 92, 113, 16, 94, 75, 69, 96, 119, 115, 80, 106, 37, 85, 97, 101, 91, 73, 71, 68, 113, 97, 45, 79, 88, 80, 116, 99, 91, 97, 71, 90, 114, 71, 72, 75, 81, 89, 94, 111, 83, 98, 112, 32, 73, 100, 46, 91, 89, 70, 68, 16, 110, 60, 103, 36, 106, 81, 92, 90, 61, 71, 125, 111, 77, 66, 47, 126, 96, 72, 50, 49, 66, 95, 87, 119, 33, 95, 102, 73, 71, 99, 114, 100, 69, 93, 72, 102, 93, 69, 34, 39, 85, 104, 78, 114, 66, 35, 100, 118, 45, 62, 113, 75, 0, 97, 47, 112, 66, 95, 102, 104, 82, 80, 34, 107, 113, 119, 47, 58, 39, 123, 86, 66, 47, 121, 108, 125, 90, 116, 111, 127, 108, 92, 5, 99, 97, 105, 35, 127, 2, 20, 45, 56, 125, 68, 8, 104, 95, 39, 83, 85, 69, 16, 45, 113, 103, 68, 64, 119, 90, 123, 88, 73, 67, 11, 115, 89, 82, 37, 98, 18, 126, 98, 81, 84, 2, 16, 42, 68, 65, 41, 7, 70, 91, 97, 96, 124, 86, 81, 41, 101, 110, 65, 70, 105, 75, 49, 34, 68, 84, 107, 127, 57, 38, 72, 97, 105, 93, 73, 71, 80, 114});
        c = cn.jiguang.ar.k.b(new byte[]{89, 93, 65, 122, 91, 94, 80, 2, 21, 47});
    }

    public static String a(String str) {
        try {
            return s.b(str, b, s.f);
        } catch (Throwable th) {
            cn.jiguang.r.f.l("SentryEntryHelper", "basic authorization encode failed:" + th);
            return null;
        }
    }

    public static Integer b() {
        return null;
    }

    private static void e() {
        try {
            b.a();
        } catch (Throwable th) {
            cn.jiguang.r.f.i("SentryEntryHelper", "closeAnrWatchDog failed: " + th.getMessage());
        }
    }

    private static boolean g(Context context) {
        if (context == null) {
            cn.jiguang.r.f.i("SentryEntryHelper", "isTimeToUpdate failed: context is null");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue = ((Long) cn.jiguang.e.l.a(context, cn.jiguang.e.g.aQ())).longValue();
        cn.jiguang.r.f.c("SentryEntryHelper", "currentTime is : " + jCurrentTimeMillis + ", lastTime is : " + jLongValue);
        return jCurrentTimeMillis - jLongValue > JConstants.DAY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(Context context) {
        if (a()) {
            h.a().a(context);
            if (b(context)) {
                b.a(context);
            } else {
                e();
            }
        }
        h.a().b();
    }

    public static String a(String str, String str2) {
        try {
            String str3 = c;
            Mac mac = Mac.getInstance(str3);
            Charset charset = StandardCharsets.UTF_8;
            mac.init(new SecretKeySpec(str.getBytes(charset), str3));
            return u.b(mac.doFinal(str2.getBytes(charset))).toLowerCase();
        } catch (Throwable th) {
            cn.jiguang.r.f.l("SentryEntryHelper", "HMAC failed:" + th);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final Context context, boolean z) {
        if (cn.jiguang.q.l.b.a(context, z, System.currentTimeMillis(), ((Long) cn.jiguang.e.l.a(context, cn.jiguang.e.g.aQ())).longValue(), JConstants.DAY, "sentry", new Runnable() { // from class: cn.jiguang.af.i.1
            @Override // java.lang.Runnable
            public void run() {
                cn.jiguang.r.f.c("SentryEntryHelper", "update run");
                i.b(context, false);
            }
        })) {
            return;
        }
        cn.jiguang.aq.d.a("FUTURE_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.af.i.2
            @Override // cn.jiguang.aq.b
            public void a() {
                JSONObject jSONObjectD = i.d(context);
                if (i.f31g.get()) {
                    if (jSONObjectD != null) {
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aQ().a(Long.valueOf(System.currentTimeMillis()))});
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aR().a(Boolean.valueOf(jSONObjectD.optBoolean("crash_switch", false)))});
                        i.f.set(jSONObjectD.optBoolean("crash_switch", false));
                        cn.jiguang.ah.d.a().a(context, jSONObjectD.optBoolean("net_switch", true));
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.n().a(Boolean.valueOf(jSONObjectD.optBoolean("use_connect_tcp_ssl", jSONObjectD.optBoolean("use_tcp_ssl", false))))});
                        cn.jiguang.x.c.a(context, jSONObjectD.optBoolean("report_key_encrypt_v2", true));
                        cn.jiguang.x.c.b(context, jSONObjectD.optBoolean("connect_tcp_key_encrypt", true));
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.c().a(Boolean.valueOf(jSONObjectD.optBoolean("anr_switch", false)))});
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.d().a(Boolean.valueOf(jSONObjectD.optBoolean("notify_mssl_verify", false)))});
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.o().a(Boolean.valueOf(jSONObjectD.optBoolean("use_report_tcp_time_switch", true)))});
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.p().a(Boolean.valueOf(jSONObjectD.optBoolean("count_switch", true)))});
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.q().a(Boolean.valueOf(jSONObjectD.optBoolean("android_tcpreport_switch", true)))});
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.r().a(Boolean.valueOf(jSONObjectD.optBoolean("tcp_exception_switch", false)))});
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.s().a(Boolean.valueOf(jSONObjectD.optBoolean("net_length_switch", false)))});
                        boolean zOptBoolean = jSONObjectD.optBoolean("exception_switch", false);
                        cn.jiguang.ao.a.a().a(zOptBoolean);
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.Z().a(Boolean.valueOf(zOptBoolean))});
                        long jOptLong = jSONObjectD.optLong("net_count_threshold");
                        if (jOptLong < 0) {
                            jOptLong = cn.jiguang.ah.c.b;
                        }
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.t().a(Long.valueOf(jOptLong))});
                        long jOptLong2 = jSONObjectD.optLong("net_conn_count_threshold");
                        if (jOptLong2 < 0) {
                            jOptLong2 = cn.jiguang.ah.c.d;
                        }
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.v().a(Long.valueOf(jOptLong2))});
                        long jOptLong3 = jSONObjectD.optLong("net_length_threshold");
                        long j2 = jOptLong3 > 0 ? jOptLong3 * 1048576 : cn.jiguang.ah.c.a;
                        long jOptLong4 = jSONObjectD.optLong("net_conn_length_threshold");
                        long j3 = jOptLong4 > 0 ? jOptLong4 * 1048576 : cn.jiguang.ah.c.c;
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.u().a(Long.valueOf(j2))});
                        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.w().a(Long.valueOf(j3))});
                    }
                    i.h(context);
                    cn.jiguang.ah.a.a(context, new Bundle());
                }
            }
        });
    }

    public static boolean c(Context context) {
        if (context == null) {
            context = cn.jiguang.ar.d.a();
        }
        if (context == null) {
            return false;
        }
        boolean zBooleanValue = ((Boolean) cn.jiguang.e.l.a(context, cn.jiguang.e.g.d())).booleanValue();
        cn.jiguang.r.f.c("SentryEntryHelper", "isNotifyMSslVerifyEnabled value: " + zBooleanValue);
        return zBooleanValue;
    }

    public static JSONObject d(Context context) {
        f31g.set(false);
        try {
            if (n.a()) {
                String strA = cn.jiguang.q.a.a(context);
                if (!TextUtils.isEmpty(strA)) {
                    u.a(context, f33i);
                    for (String str : f33i) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY);
                        jSONObject.put("app_key", strA);
                        jSONObject.put("core_sdk_ver", cn.jiguang.a.a.c);
                        jSONObject.put("os_ver", Integer.toString(Build.VERSION.SDK_INT));
                        String strR = cn.jiguang.ar.a.a().r(context);
                        if (TextUtils.isEmpty(strR)) {
                            strR = "";
                        }
                        jSONObject.put("brand", strR);
                        String string = jSONObject.toString();
                        cn.jiguang.r.f.c("SentryEntryHelper", "url:" + str + ", param json:" + string);
                        try {
                            byte[] bytes = string.getBytes("UTF-8");
                            HttpRequest httpRequest = new HttpRequest(str);
                            httpRequest.setRequestProperty("Content-Type", ContentType.APPLICATION_JSON);
                            httpRequest.setRequestProperty("Accept", ContentType.APPLICATION_JSON);
                            httpRequest.setRequestProperty("X-Http-Platform", "android");
                            httpRequest.setRequestProperty("X-Http-Appkey", strA);
                            cn.jiguang.t.c.a(httpRequest, context);
                            httpRequest.setRequestProperty("Charset", "UTF-8");
                            String strSubstring = s.a(s.a()).substring(0, 16);
                            if (a(httpRequest, context, bytes, strSubstring)) {
                                HttpResponse httpResponseHttpPost = HttpUtils.httpPost(context, httpRequest);
                                int responseCode = httpResponseHttpPost.getResponseCode();
                                cn.jiguang.r.f.c("SentryEntryHelper", "responseCode:" + responseCode);
                                String responseBody = httpResponseHttpPost.getResponseBody();
                                cn.jiguang.r.f.c("SentryEntryHelper", "responseBody:" + responseBody);
                                if (200 == responseCode && !TextUtils.isEmpty(responseBody)) {
                                    JSONObject jSONObject2 = new JSONObject(responseBody);
                                    String strOptString = jSONObject2.optString("data", null);
                                    if (jSONObject2.has(JThirdPlatFormInterface.KEY_CODE) && jSONObject2.getInt(JThirdPlatFormInterface.KEY_CODE) == 0 && !TextUtils.isEmpty(strOptString)) {
                                        String str2 = new String(s.a(strOptString, strSubstring, a), "UTF-8");
                                        cn.jiguang.r.f.c("SentryEntryHelper", "request sentry sample success, decrypt data:" + str2);
                                        JSONObject jSONObject3 = new JSONObject(str2);
                                        f31g.set(true);
                                        return jSONObject3;
                                    }
                                }
                            } else {
                                cn.jiguang.r.f.c("SentryEntryHelper", "configRequestReport is false");
                            }
                        } catch (Throwable th) {
                            cn.jiguang.r.f.l("SentryEntryHelper", "Throwable UnsupportedEncodingException - " + th.getMessage());
                        }
                    }
                    return null;
                }
                cn.jiguang.r.f.i("SentryEntryHelper", "request sentry sample failed because can't get appKey");
            }
            f31g.set(true);
            return null;
        } catch (Throwable th2) {
            try {
                cn.jiguang.r.f.i("SentryEntryHelper", "sentry sample error is " + th2.getMessage());
            } finally {
                f31g.set(true);
            }
        }
    }

    public static void e(Context context) {
        if (context == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("updateImmediately failed: ");
            sb.append(context == null ? "context is null" : "Sentry feature is disabled");
            cn.jiguang.r.f.i("SentryEntryHelper", sb.toString());
            return;
        }
        if (!g(context)) {
            cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aQ().a(0L)});
            cn.jiguang.r.f.c("SentryEntryHelper", "Reset sentry config last request time");
        }
        a(context);
    }

    public static void a(Context context) {
        if (g(context)) {
            b(context, true);
        } else {
            f.set(((Boolean) cn.jiguang.e.l.a(context, cn.jiguang.e.g.aR())).booleanValue());
            h(context);
            cn.jiguang.ah.d.a().a(context);
        }
        cn.jiguang.ah.b.a().a(context);
        cn.jiguang.ah.c.a().a(true);
    }

    public static boolean b(Context context) {
        if (context == null) {
            context = cn.jiguang.ar.d.a();
        }
        if (context == null) {
            return false;
        }
        boolean zBooleanValue = ((Boolean) cn.jiguang.e.l.a(context, cn.jiguang.e.g.c())).booleanValue();
        cn.jiguang.r.f.c("SentryEntryHelper", "isAnrSwitchEnabled value: " + zBooleanValue);
        return zBooleanValue;
    }

    public static boolean a() {
        Context contextA;
        if (f32h.compareAndSet(false, true) && (contextA = cn.jiguang.ar.d.a()) != null) {
            boolean zBooleanValue = ((Boolean) cn.jiguang.e.l.a(contextA, cn.jiguang.e.g.aR())).booleanValue();
            f.set(zBooleanValue);
            cn.jiguang.r.f.c("SentryEntryHelper", "isSentrySample value: " + zBooleanValue);
        }
        return f.get();
    }

    private static boolean a(HttpRequest httpRequest, Context context, byte[] bArr, String str) {
        httpRequest.setConnectTimeout(30000);
        httpRequest.setReadTimeout(30000);
        httpRequest.setDoOutPut(true);
        httpRequest.setDoInPut(true);
        httpRequest.setUseCaches(false);
        httpRequest.setHaveRspData(true);
        httpRequest.setRspDatazip(true);
        httpRequest.setNeedErrorInput(true);
        String strEncodeToString = Base64.encodeToString(s.a(bArr, str, a, true), 2);
        httpRequest.setBody(strEncodeToString);
        httpRequest.setRequestProperty("Content-Length", String.valueOf(strEncodeToString.length()));
        httpRequest.setNeedRetryIfHttpsFailed(true);
        httpRequest.setRequestProperty("Accept-Encoding", "gzip");
        httpRequest.setRequestProperty("Charset", "UTF-8");
        httpRequest.setRequestProperty("x-jg-version", "1.0");
        String str2 = System.currentTimeMillis() + "";
        httpRequest.setRequestProperty("x-jg-timestamp", str2);
        String strE = cn.jiguang.d.a.e(context);
        String strA = a(str);
        if (strA == null) {
            cn.jiguang.r.f.c("SentryEntryHelper", "authForSentryEntry is null");
            return false;
        }
        String str3 = "Basic " + Base64.encodeToString((strE + ":" + strA).getBytes(), 2);
        httpRequest.setRequestProperty(AuthorizationChallengeHandler.AUTHORIZATION, str3);
        httpRequest.setRequestProperty("x-jg-sign", a(u.d(strE + str2), str3 + str2 + "1.0" + strEncodeToString));
        return true;
    }
}
