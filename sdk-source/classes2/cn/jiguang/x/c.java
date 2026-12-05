package cn.jiguang.x;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import cn.jiguang.ar.s;
import cn.jiguang.ar.u;
import cn.jiguang.ar.w;
import cn.jiguang.internal.JConstants;
import com.applovin.sdk.AppLovinEventTypes;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    private static volatile long a = -1;
    private static String b;
    private static AtomicBoolean c;

    public static final class a {
        public long a;
        public String b;
    }

    public static class b {
        private static JSONObject a(int i2, String str) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("e_code", i2);
            if (str == null) {
                str = "";
            }
            jSONObject.put("e_msg", str);
            return jSONObject;
        }

        public static void a(Context context, int i2, String str) {
            if (context == null) {
                context = cn.jiguang.ar.d.a();
            }
            if (context == null) {
                cn.jiguang.r.f.i("ConnectingHelper", "report failed: context is null");
            } else if (((Boolean) cn.jiguang.e.l.a(context, cn.jiguang.e.g.r())).booleanValue()) {
                try {
                    cn.jiguang.v.b.a(context, a(i2, str), "tcp_exception");
                } catch (Throwable th) {
                    cn.jiguang.r.f.d("ConnectingHelper", "Failed to report TCP exception", th);
                }
            }
        }
    }

    public static int a(Context context, cn.jiguang.ac.a aVar, long j2, String str) {
        String str2;
        String str3;
        Object obj;
        int i2;
        String strK = u.k(str);
        String str4 = strK == null ? "" : strK;
        String strE = cn.jiguang.d.a.e(context);
        cn.jiguang.z.c cVarA = cn.jiguang.z.c.a();
        byte b2 = cVarA.b(context);
        String strF = cVarA.f();
        cn.jiguang.r.f.h("ConnectingHelper", "Login with - juid:" + j2 + ", appKey:" + strE + ", sdkVersion:" + strF + ", pluginPlatformType:" + ((int) b2));
        short sC = cVarA.c();
        int iB = cn.jiguang.ar.n.b(context);
        String strA = cn.jiguang.ar.h.a(context);
        Object objA = cn.jiguang.i.a.a(context, "get_loc_info", null);
        JSONObject jSONObject = new JSONObject();
        if (objA instanceof Bundle) {
            try {
                Bundle bundle = (Bundle) objA;
                str2 = strE;
                str3 = str4;
                try {
                    jSONObject.put("lat", bundle.getDouble("lat", 200.0d));
                    jSONObject.put("lng", bundle.getDouble("lot", 200.0d));
                    jSONObject.put("time", bundle.getLong("time"));
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                str3 = str4;
                str2 = strE;
            }
        } else {
            str3 = str4;
            str2 = strE;
        }
        String string = jSONObject.length() > 0 ? jSONObject.toString() : "";
        String strB = u.b(String.format(Locale.ENGLISH, k(context), new Object[0]));
        String upperCase = strB == null ? "" : strB.toUpperCase();
        String strD = cn.jiguang.d.a.d(context);
        int i3 = cn.jiguang.v.b.a;
        StringBuilder sb = new StringBuilder();
        sb.append("login \n juid:");
        sb.append(j2);
        sb.append("\n flag:");
        sb.append((int) sC);
        sb.append("\n netType:");
        sb.append(iB);
        sb.append("\n hasDeviceId:");
        sb.append(!u.a(strA));
        sb.append("\n locInfo:");
        sb.append(string);
        sb.append("\n countryCode:");
        sb.append(upperCase);
        sb.append("\n accountId:");
        sb.append(strD);
        sb.append("\n sdkver:");
        sb.append(strF);
        sb.append("\n userType :");
        sb.append(i3);
        cn.jiguang.r.f.c("ConnectingHelper", sb.toString());
        cn.jiguang.r.f.e("ConnectingHelper", "login with cC:" + upperCase);
        int iA = cn.jiguang.z.h.a();
        cn.jiguang.r.f.e("ConnectingHelper", "login with initPushSdk:" + iA);
        String strA2 = a(cVarA.a(context));
        cn.jiguang.r.f.c("ConnectingHelper", "login gSdkTypeInfo:" + strA2);
        byte[] bArrA = cn.jiguang.ab.b.a(c(context), j2, str3, str2, strF, (long) sC, b2, iB, strA, string, upperCase, strD, i3, iA, strA2);
        cn.jiguang.r.f.f("ConnectingHelper", "pluginPlatformType:0b" + Integer.toBinaryString(b2 & 255));
        cn.jiguang.ab.b.a aVarA = cn.jiguang.ab.b.a(context, j2, str);
        byte[] bArrA2 = cn.jiguang.ab.b.a(context, bArrA, aVarA.a);
        if (bArrA2 == null || bArrA2.length < 1) {
            b.a(context, 1100, "Login failed - encrytor reg info failed");
            return -1;
        }
        long jA = cn.jiguang.ah.e.a(context, 3);
        if (aVar.a(bArrA2) != 0) {
            b.a(context, 1101, "Login send failed");
            cn.jiguang.ah.e.a(context, 3, jA, 1101, "Login send failed");
            return -2;
        }
        cn.jiguang.ah.c.a().b(aVar.f17h + ":" + aVar.f18i, AppLovinEventTypes.USER_LOGGED_IN, bArrA2.length);
        try {
            ByteBuffer byteBufferA = aVar.a(20000);
            if (byteBufferA == null) {
                cn.jiguang.r.f.k("ConnectingHelper", "Login failed - recv buffer null");
                b.a(context, 1105, "Login failed - recv buffer null");
                cn.jiguang.ah.e.a(context, 3, jA, 1105, "Login failed - recv buffer null");
                return -6;
            }
            Pair<cn.jiguang.ab.c, ByteBuffer> pairA = cn.jiguang.ab.a.a(context, byteBufferA.array(), "");
            if (pairA == null || (obj = pairA.first) == null || pairA.second == null || ((cn.jiguang.ab.c) obj).c != 1) {
                cn.jiguang.r.f.k("ConnectingHelper", "Login failed - can't parse a Login Response");
                b.a(context, 1103, "Login failed - can't parse a Login Response");
                cn.jiguang.ah.e.a(context, 3, jA, 1103, "Login failed - can't parse a Login Response");
                cn.jiguang.ah.c.a().c(aVar.f17h + ":" + aVar.f18i, "unknown_login", byteBufferA.array().length);
                return -4;
            }
            cn.jiguang.ah.c.a().c(aVar.f17h + ":" + aVar.f18i, AppLovinEventTypes.USER_LOGGED_IN, byteBufferA.array().length);
            cn.jiguang.ab.d dVar = new cn.jiguang.ab.d((cn.jiguang.ab.c) pairA.first, (ByteBuffer) pairA.second);
            cn.jiguang.r.f.c("ConnectingHelper", dVar.toString());
            int i4 = dVar.a;
            cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.S().a(Integer.valueOf(dVar.d))});
            if (i4 == 0) {
                JConstants.tcpSessionId = dVar.b;
                long j3 = ((long) dVar.c) * 1000;
                cn.jiguang.v.b.a(context, j3);
                cn.jiguang.v.b.a(context, dVar.d);
                cn.jiguang.r.f.g("ConnectingHelper", "Login succeed - sid:" + JConstants.tcpSessionId + ", serverTime;" + j3);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Login  success regID:");
                sb2.append(cn.jiguang.d.a.b(context));
                cn.jiguang.r.f.e("ConnectingHelper", sb2.toString());
                a(context, j2);
                cn.jiguang.ah.e.a(context, 3, jA);
            } else {
                if (1015 == i4 && 1 != (i2 = aVarA.b)) {
                    s.a.a(context, i2);
                    cn.jiguang.z.b.a(context, aVarA, CmcdData.Factory.STREAM_TYPE_LIVE);
                    return a(context, aVar, j2, str);
                }
                cn.jiguang.r.f.j("ConnectingHelper", "Login failed with server error - code:" + cn.jiguang.ae.d.a(i4));
                if (10000 == i4) {
                    b.a(context, 1104, "Login err code bytebuffer parse");
                }
                cn.jiguang.ah.e.a(context, 3, jA, i4, "Login failed with server error");
            }
            return i4;
        } catch (cn.jiguang.z.f e) {
            cn.jiguang.r.f.k("ConnectingHelper", "Login failed - recv msg failed wit error:" + e);
            b.a(context, 1102, "Login recv failed");
            cn.jiguang.ah.e.a(context, 3, jA, 1102, "Login recv failed");
            return -3;
        }
    }

    private static String b(String str, String str2) {
        return !u.a(str) ? str : str2;
    }

    public static synchronized long c(Context context) {
        long j2;
        try {
            long jLongValue = ((Long) cn.jiguang.e.l.a(context, cn.jiguang.e.g.aA())).longValue();
            if (jLongValue == -1 || (a != -1 && !a(jLongValue, a, 10000))) {
                jLongValue = a != -1 ? a : Math.abs(new SecureRandom().nextInt(10000));
            }
            j2 = (jLongValue + (jLongValue % 2 == 0 ? 1L : 2L)) % ((long) 10000);
            a = j2;
            cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aA().a(Long.valueOf(j2))});
        } catch (Throwable th) {
            throw th;
        }
        return j2;
    }

    public static boolean d(Context context) {
        Boolean bool = (Boolean) cn.jiguang.e.l.a(context, cn.jiguang.e.g.l());
        cn.jiguang.r.f.c("ConnectingHelper", "getReportKeyEncrypt reportKeyEncrypt: " + bool);
        return bool.booleanValue();
    }

    public static boolean e(Context context) {
        Boolean bool = (Boolean) cn.jiguang.e.l.a(context, cn.jiguang.e.g.m());
        cn.jiguang.r.f.c("ConnectingHelper", "getConnectTcpKeyEncrypt connect_tcp_key_encrypt: " + bool);
        return bool.booleanValue();
    }

    public static synchronized boolean f(Context context) {
        try {
            if (c == null) {
                if (context == null) {
                    context = cn.jiguang.ar.d.a(null);
                }
                boolean zBooleanValue = ((Boolean) cn.jiguang.e.l.a(context, cn.jiguang.e.g.n())).booleanValue();
                if (zBooleanValue) {
                    zBooleanValue = !TextUtils.isEmpty(cn.jiguang.q.j.a());
                }
                c = new AtomicBoolean(zBooleanValue);
                cn.jiguang.r.f.c("ConnectingHelper", "use connect tcp ssl state: " + c.get());
            }
        } catch (Throwable unused) {
            c = new AtomicBoolean(false);
            cn.jiguang.r.f.i("ConnectingHelper", "use connect tcp ssl default state: false");
        }
        return c.get();
    }

    public static boolean g(Context context) {
        return false;
    }

    private static String h(Context context) {
        String strA = cn.jiguang.ae.e.a(context);
        b = strA;
        return b(strA, " ") + "$$" + b(cn.jiguang.ae.a.a(context).o, " ") + "$$" + context.getPackageName() + "$$" + cn.jiguang.d.a.e(context);
    }

    private static String i(Context context) {
        String strE = cn.jiguang.z.c.a().e();
        cn.jiguang.r.f.c("ConnectingHelper", "regVersion:" + strE);
        cn.jiguang.ae.a aVarA = cn.jiguang.ae.a.a(context);
        return b(aVarA.b, " ") + "$$" + b(aVarA.c, " ") + "$$" + b(aVarA.d, " ") + "$$" + b(aVarA.e, " ") + "$$" + b(cn.jiguang.d.a.h(context), " ") + "$$" + strE + "$$" + aVarA.f23g + "$$" + aVarA.f24h + "$$" + aVarA.l + "$$" + aVarA.q + "&" + aVarA.r + "$$" + cn.jiguang.q.k.a(context);
    }

    private static String j(Context context) {
        String strOptString;
        try {
            String str = cn.jiguang.ae.a.a(context).f26j;
            if ("unknown".equalsIgnoreCase(str)) {
                str = " ";
            }
            String strA = cn.jiguang.ar.h.a(context);
            int i2 = cn.jiguang.ar.h.a;
            String str2 = cn.jiguang.ae.a.a(context).p;
            String str3 = cn.jiguang.ae.a.a(context).f25i;
            String strA2 = cn.jiguang.ar.a.a().a(context, "", false);
            String strV = cn.jiguang.f.b.v();
            String strW = cn.jiguang.f.b.w();
            try {
                JSONObject jSONObjectC = cn.jiguang.f.b.C();
                strOptString = jSONObjectC != null ? jSONObjectC.optString("new_cid_all") : "";
            } catch (Throwable unused) {
            }
            return i2 + "$$" + b(strA, " ") + "$$" + b(str2, " ") + "$$" + b(str3, " ") + "$$" + b(strA2, " ") + "$$" + b(str, " ") + "$$" + b("", " ") + "$$" + b(strV, " ") + "$$" + b("", " ") + "$$" + b("", " ") + "$$" + b(strW, " ") + "$$" + b(strOptString, " ");
        } catch (Exception unused2) {
            return "";
        }
    }

    private static String k(Context context) {
        String str = JConstants.testCountry;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = (String) cn.jiguang.e.l.a(context, cn.jiguang.e.g.W());
        return !TextUtils.isEmpty(str2) ? str2 : cn.jiguang.ar.a.h(context);
    }

    public static int a(Context context, cn.jiguang.ac.a aVar, a aVar2) {
        Object obj;
        int i2;
        String strH = h(context);
        String str = cn.jiguang.ae.a.a(context).a;
        String strI = i(context);
        String strJ = j(context);
        long jB = cn.jiguang.z.c.a().b();
        String strD = cn.jiguang.d.a.d(context);
        cn.jiguang.r.f.c("ConnectingHelper", "Register with: \n key:" + strH + "\n apkVersion:" + str + "\n clientInfo:" + strI + "\n extKey:" + strJ + "\n reg business:" + jB + "\n accountId:" + strD);
        byte[] bArrA = cn.jiguang.ab.b.a(c(context), strH, str, strI, strJ, jB, strD);
        cn.jiguang.ab.b.a aVarB = cn.jiguang.ab.b.b(context);
        byte[] bArrA2 = cn.jiguang.ab.b.a(context, bArrA, aVarB.a);
        cn.jiguang.ah.c cVarA = cn.jiguang.ah.c.a();
        StringBuilder sb = new StringBuilder();
        sb.append(aVar.f17h);
        sb.append(":");
        sb.append(aVar.f18i);
        cVarA.b(sb.toString(), "register", (long) bArrA2.length);
        long jA = cn.jiguang.ah.e.a(context, 2);
        if (aVar.a(bArrA2) != 0) {
            cn.jiguang.r.f.k("ConnectingHelper", "Register failed - send reg info failed");
            b.a(context, 1001, "Register failed - send reg info failed");
            cn.jiguang.ah.e.a(context, 2, jA, 1001, "Register failed - send reg info failed");
            return -2;
        }
        try {
            ByteBuffer byteBufferA = aVar.a(20000);
            if (byteBufferA == null) {
                cn.jiguang.r.f.k("ConnectingHelper", "Register failed - recv buffer null");
                b.a(context, 1005, "Register failed - recv buffer null");
                cn.jiguang.ah.e.a(context, 2, jA, 1005, "Register failed - recv buffer null");
                return -6;
            }
            cn.jiguang.ah.e.a(context, 2, jA);
            Pair<cn.jiguang.ab.c, ByteBuffer> pairA = cn.jiguang.ab.a.a(context, byteBufferA.array(), "");
            if (pairA == null || (obj = pairA.first) == null || pairA.second == null || ((cn.jiguang.ab.c) obj).c != 0) {
                cn.jiguang.r.f.j("ConnectingHelper", "Register failed - can't parse a Register Response");
                b.a(context, AnalyticsListener.EVENT_LOAD_ERROR, "Register failed - can't parse a Register Response");
                cn.jiguang.ah.c.a().c(aVar.f17h + ":" + aVar.f18i, "unknown_register", byteBufferA.array().length);
                return -4;
            }
            cn.jiguang.ah.c.a().c(aVar.f17h + ":" + aVar.f18i, "register", byteBufferA.array().length);
            cn.jiguang.ab.e eVar = new cn.jiguang.ab.e((cn.jiguang.ab.c) pairA.first, (ByteBuffer) pairA.second);
            cn.jiguang.r.f.c("ConnectingHelper", "register response:" + eVar);
            int i3 = eVar.a;
            cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.as().a(Integer.valueOf(i3))});
            if (i3 == 0) {
                long j2 = eVar.b;
                String str2 = eVar.c;
                String str3 = eVar.d;
                String str4 = eVar.e;
                cn.jiguang.r.f.h("ConnectingHelper", "Register succeed - juid:" + j2 + ", registrationId:" + str3 + ", hasDeviceId:" + (true ^ u.a(str4)) + ", ridAssignCode: " + eVar.f);
                if (u.a(str3) || 0 == j2 || u.a(str2)) {
                    cn.jiguang.r.f.n("ConnectingHelper", "Unexpected: empty credentials detected.");
                    return -5;
                }
                if (!cn.jiguang.v.b.a(context, j2, str2, str3, str4)) {
                    cn.jiguang.r.f.j("ConnectingHelper", "register credential not persisted, will re-register after process restart");
                }
                if (aVar2 != null) {
                    aVar2.a = j2;
                    aVar2.b = str2;
                }
                new cn.jiguang.ae.c().e(b).b(context);
            } else if (10000 == i3) {
                b.a(context, AnalyticsListener.EVENT_DOWNSTREAM_FORMAT_CHANGED, "respCode == 10000, err code bytebuffer parse");
            } else if (1015 == i3 && 1 != (i2 = aVarB.b)) {
                s.a.a(context, i2);
                cn.jiguang.z.b.a(context, aVarB, "r");
                return a(context, aVar, aVar2);
            }
            return i3;
        } catch (cn.jiguang.z.f e) {
            cn.jiguang.r.f.k("ConnectingHelper", "Register failed - recv msg failed with error:" + e);
            b.a(context, AnalyticsListener.EVENT_LOAD_CANCELED, "Register failed - recv msg failed with error:" + e);
            cn.jiguang.ah.e.a(context, 2, jA, AnalyticsListener.EVENT_LOAD_CANCELED, "Register failed - recv msg failed with error:" + e);
            return -3;
        }
    }

    public static void b(Context context) {
        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.c(true).a((String) null), cn.jiguang.e.g.c(false).a((String) null)});
    }

    private static String a(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            if (i2 > 0) {
                sb.append("|");
            }
            sb.append(jSONArray.optInt(i2));
        }
        return sb.toString();
    }

    public static void b(Context context, boolean z) {
        cn.jiguang.r.f.c("ConnectingHelper", "setConnectTcpKeyEncrypt state: " + z);
        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.m().a(Boolean.valueOf(z))});
    }

    public static void a(Context context) {
        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aC().a((String) null), cn.jiguang.e.g.aD().a((String) null), cn.jiguang.e.g.d(false).a((String) null), cn.jiguang.e.g.d(true).a((String) null), cn.jiguang.e.g.aH().a((String) null), cn.jiguang.e.g.aE().a((Boolean) null), cn.jiguang.e.g.aF().a((Long) null), cn.jiguang.e.g.b(true).a((String) null), cn.jiguang.e.g.b(false).a((String) null), cn.jiguang.e.g.c(true).a((String) null), cn.jiguang.e.g.c(false).a((String) null)});
        cn.jiguang.v.b.a(context);
    }

    public static void a(Context context, int i2) {
        a(context, i2, true);
    }

    public static void a(Context context, int i2, boolean z) {
        String string;
        StringBuilder sb;
        String str;
        if (z) {
            String strA = cn.jiguang.ae.d.a(i2);
            cn.jiguang.r.f.n("ConnectingHelper", "Register Failed with server error - code:" + i2);
            if (!TextUtils.isEmpty(strA)) {
                cn.jiguang.r.f.k("ConnectingHelper", "Local error description: " + strA);
            }
            cn.jiguang.z.c.a().a(context, 0, i2, strA);
        }
        String strE = cn.jiguang.d.a.e(context);
        if (i2 != 11) {
            if (i2 == 1012) {
                a(context);
                return;
            }
            if (i2 != 10001) {
                switch (i2) {
                    case 1005:
                        sb = new StringBuilder();
                        sb.append("包名: ");
                        sb.append(context.getPackageName());
                        sb.append(" 与 AppKey:");
                        sb.append(strE);
                        str = "不匹配";
                        break;
                    case AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE /* 1006 */:
                        sb = new StringBuilder();
                        sb.append("包名: ");
                        sb.append(context.getPackageName());
                        str = " 不存在";
                        break;
                    case AnalyticsListener.EVENT_AUDIO_ENABLED /* 1007 */:
                        cn.jiguang.r.f.f("ConnectingHelper", "IMEI is duplicated reported by server. Give up now. ");
                        return;
                    case AnalyticsListener.EVENT_AUDIO_DECODER_INITIALIZED /* 1008 */:
                        sb = new StringBuilder();
                        sb.append(" AppKey:");
                        sb.append(strE);
                        str = " 是无效的AppKey,请确认与JIGUANG web端的AppKey一致";
                        break;
                    case AnalyticsListener.EVENT_AUDIO_INPUT_FORMAT_CHANGED /* 1009 */:
                        sb = new StringBuilder();
                        sb.append(" AppKey:");
                        sb.append(strE);
                        str = " 非android AppKey";
                        break;
                    default:
                        cn.jiguang.r.f.h("ConnectingHelper", "Unhandled server response error code - " + i2);
                        return;
                }
                sb.append(str);
                string = sb.toString();
            } else {
                string = " 未在manifest中配置AppKey";
            }
            cn.jiguang.ar.a.a(context, string, -1);
        }
    }

    private static void a(Context context, long j2) {
    }

    public static void a(Context context, boolean z) {
        cn.jiguang.r.f.c("ConnectingHelper", "setReportKeyEncrypt state: " + z);
        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.l().a(Boolean.valueOf(z))});
    }

    public static void a(boolean z) {
        cn.jiguang.r.f.c("ConnectingHelper", "changeLocalConnectTcpSslState, state: " + z);
        AtomicBoolean atomicBoolean = c;
        if (atomicBoolean == null) {
            c = new AtomicBoolean(z);
        } else {
            atomicBoolean.set(z);
        }
    }

    private static boolean a(long j2, long j3, long j4) {
        return ((j2 - j3) + j4) % j4 <= j4 / 2;
    }

    private static synchronized byte[] a(String str, int i2, byte[] bArr, boolean z, int i3) {
        cn.jiguang.ae.b bVar;
        if (TextUtils.isEmpty(str) || str.length() != 2 || bArr == null || bArr.length == 0) {
            throw new IllegalArgumentException("flag or body length error");
        }
        bVar = new cn.jiguang.ae.b(300);
        bVar.b(0);
        bVar.a(str.getBytes());
        bVar.a(i2);
        bVar.b(i3);
        bVar.a(bArr);
        bVar.b(bVar.a(), 0);
        bVar.a((int) ((byte) ((z ? (byte) 1 : (byte) 0) | 16)), 4);
        return bVar.b();
    }

    public static byte[] a(String str, String str2) throws Throwable {
        boolean z;
        byte[] bArrJ = u.j(str2);
        try {
            byte[] bArrA = w.a(bArrJ);
            if (bArrA.length < bArrJ.length) {
                bArrJ = bArrA;
                z = true;
            } else {
                z = false;
            }
        } catch (IOException unused) {
        }
        int length = bArrJ.length;
        int iA = s.a();
        String strA = s.a(iA);
        return a(str, iA, s.a(bArrJ, strA, strA.substring(0, 16), true), z, length);
    }

    public static byte[] a(DatagramSocket datagramSocket, DatagramPacket datagramPacket) throws IOException {
        datagramSocket.setSoTimeout(6000);
        datagramSocket.send(datagramPacket);
        DatagramPacket datagramPacket2 = new DatagramPacket(new byte[1024], 1024);
        cn.jiguang.r.f.d("ConnectingHelper", "udp Receiving...");
        datagramSocket.receive(datagramPacket2);
        int length = datagramPacket2.getLength();
        byte[] bArr = new byte[length];
        System.arraycopy(datagramPacket2.getData(), 0, bArr, 0, length);
        return bArr;
    }

    public static byte[] a(byte[] bArr) throws cn.jiguang.z.f {
        if (bArr == null || bArr.length == 0) {
            throw new cn.jiguang.z.f(4, "response is empty!");
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.getShort();
            byteBufferWrap.getShort();
            int i2 = byteBufferWrap.getInt();
            int i3 = i2 >>> 24;
            long j2 = i2 & 16777215;
            byteBufferWrap.getShort();
            int iRemaining = byteBufferWrap.remaining();
            byte[] bArrA = new byte[iRemaining];
            byteBufferWrap.get(bArrA, 0, iRemaining);
            if (j2 != 0) {
                String strA = s.a(j2);
                try {
                    bArrA = s.a(bArrA, strA, strA.substring(0, 16), false);
                    if (bArrA == null) {
                        throw new cn.jiguang.z.f(5, "decrypt response error");
                    }
                } catch (Exception unused) {
                    throw new cn.jiguang.z.f(5, "decrypt response error");
                }
            }
            if ((i3 & 1) != 1) {
                return bArrA;
            }
            try {
                return w.b(bArrA);
            } catch (IOException unused2) {
                return bArrA;
            }
        } catch (Throwable th) {
            throw new cn.jiguang.z.f(4, "parse head error:" + th.getMessage());
        }
    }
}
