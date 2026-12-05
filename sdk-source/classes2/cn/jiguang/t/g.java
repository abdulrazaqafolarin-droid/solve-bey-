package cn.jiguang.t;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.exoplayer.upstream.CmcdData;
import cn.jiguang.analytics.page.PushSA;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.ar.k;
import cn.jiguang.ar.m;
import cn.jiguang.ar.n;
import cn.jiguang.ar.s;
import cn.jiguang.ar.u;
import cn.jiguang.ar.w;
import cn.jiguang.e.l;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.q.j;
import cn.jiguang.z.i;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.applovin.sdk.AppLovinEventTypes;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class g {
    public static final String e;
    public static final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f264i;
    private static LinkedList<String> p;
    private static boolean q;
    private static Map<String, Long> r;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f265j = k.b(new byte[]{62, 82, 38, 113, 19, 93, 73, 85, 84, 2, 23, 92, 58, 34, 40, 115, 19, 47, 78, 84, 32, 3, 19, 40, 57, 83, 32, 114, 23, 93, 49, 82});

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f266k = "";
    private static String l = "/ver/v4/report";
    public static final String a = k.b(new byte[]{33, 1, 16, 43, 56, 37, 33, 4, 16, 44, 56, 32, 33, 7, 16, 33});
    public static final String b = k.b(new byte[]{120, 95, 80, 43, 56, 37, 33, 4, 16, 44, 56, 32, 112, 96, 75, 56});
    public static JSONObject c = null;
    public static boolean d = true;
    private static boolean m = true;
    private static ConcurrentHashMap<String, b> n = new ConcurrentHashMap<>();
    private static Handler o = new Handler(c());

    public static class a {
        private static final String a = k.b(new byte[]{92, 118, 75, 110, 77, 97, 72, 120, 107, 118, 82, 95, 107, 90, 16, 90, 73, 71, 72, 121, 107, 118, 82, 95, 107, 90, 16, 93, 73, 71, 114, 116, 113, 126, 73, 83, 40, 88, 83, 45, 125, 127, 75, 93, 11, 42, 57, 83, 122, 121, 114, 65, 121, 110, 66, 68, 103, 117, 66, 33, 98, 64, 102, 107, 94, 82, 72, 7, 110, 99, 71, 98, 120, 123, 118, 47, 57, 95, 35, 68, 75, 123, 106, 81, 90, 4, 83, 125, 106, 97, 90, 5, 23, 122, 92, 114, 125, 122, 111, 109, 66, 96, 93, 101, 118, 111, 99, 71, 103, 120, 87, 122, 114, 98, 92, 92, 65, 32, 109, 97, 40, 87, 29, 36});
        private static final String b = k.b(new byte[]{109, 80, 79, 112, 92, 113, 16, 94, 75, 69, 96, 119, 115, 80, 106, 37, 85, 97, 101, 91, 73, 71, 68, 113, 97, 45, 79, 88, 80, 116, 99, 91, 97, 71, 90, 114, 71, 72, 75, 61, 102, 9, 110, 96, 82, 38, 85, 90, 85, 75, 110, 87, 89, 120, 71, 99, 67, 66, 90, 8, 76, 91, 123, 94, 40, 92, 69, 86, 74, 103, 40, 87, 106, 86, 48, 64, 114, 70, 117, 97, 120, 85, 125, 3, 18, 64, 113, 90, 101, 5, 70, 118, 78, 76, 82, 113, 98, 85, 76, 92, 97, 104, 110, 78, 49, 89, 96, 116, 65, 83, 99, 36, 64, 31, 108, 94, 49, 93, 37, 73, 16, 76, 74, 99, 121, 122, 86, 97, 121, 89, 86, 82, 22, 67, 56, 119, 105, 99, 105, 106, 110, 101, 72, 1, 23, 73, 68, 84, 101, 2, 76, 78, 35, 83, 105, 74, 102, 92, 113, 68, 124, 65, 65, 76, 94, 125, 33, 66, 79, 73, 62, 35, 120, 31, 17, 119, 109, 82, 71, 69, 66, 80, 106, 46, 95, 99, 117, 96, 93, 69, 107, 73, 103, 124, 106, 83, 84, 127, 106, 93, 64, 47, 62, 113, 107, 122, 122, 82, 38, 97, 105, 93, 73, 71, 80, 114});
        private static final String c = k.b(new byte[]{92, 118, 75, 110, 77, 97, 72, 120, 107, 118, 82, 95, 107, 90, 16, 90, 73, 71, 72, 121, 107, 118, 82, 95, 107, 90, 16, 93, 73, 71, 114, 116, 113, 126, 73, 83, 96, 117, 72, 85, 89, 125, 70, 116, 104, 88, 99, 83, 89, 31, 78, 65, 103, 100, 121, 116, 80, 113, 100, 64, 71, 89, 19, 119, 124, 71, 39, 119, 16, 93, 62, 88, 84, 71, 87, 32, 125, 38, 103, 106, 83, 43, 69, 84, 97, 0, 22, 93, 89, 67, 115, 71, 107, 72, 98, 114, 124, 126, 115, 64, 110, 36, 80, 27, 83, 50, 120, 85, 121, 66, 84, 75, 127, 91, 95, 113, 104, 85, 71, 35, 41, 97, 29, 36});
        private static final String d = k.b(new byte[]{109, 80, 79, 112, 92, 113, 16, 94, 75, 69, 96, 119, 115, 80, 106, 37, 85, 97, 101, 91, 73, 71, 68, 113, 97, 45, 79, 88, 80, 116, 99, 91, 97, 71, 90, 114, 71, 72, 76, 94, 62, 101, 65, 46, 56, 46, 94, 85, 11, 42, 57, 115, 35, 125, 21, 117, 66, 88, 123, 66, 83, 87, 105, 70, 33, 127, 108, 67, 76, 64, 85, 73, 122, 33, 99, 110, 85, 118, 69, 118, 39, 65, 104, 27, 120, 44, 124, 36, 71, 119, 118, 124, 100, 78, 115, 123, 25, 75, 95, 85, 72, 5, 87, 82, 62, 71, 115, 85, 105, 106, 78, 90, 91, 5, 69, 45, 65, 38, 37, 81, 88, 54, 99, 97, 83, 118, 18, 107, 89, 67, 118, 9, 85, 91, 103, 98, 122, 82, 73, 126, 103, 36, 95, 119, 86, 112, 101, 103, 94, 68, 105, 84, 112, 66, 96, 104, 67, 46, 95, 69, 115, 124, 122, 83, 74, 89, 62, 119, 120, 97, 108, 89, 122, 4, 16, 110, 105, 88, 96, 101, 78, 107, 68, 96, 35, 73, 25, 73, 124, 99, 102, 74, 114, 64, 98, 113, 116, 102, 116, 118, 64, 94, 84, 118, 15, 104, 65, 64, 89, 97, 105, 93, 73, 71, 80, 114});
        private String e;
        private byte[] f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f267g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private s.a f268h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f269i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f270j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f271k;

        private static int a(Set<String> set) {
            if (set != null && set.size() == 1) {
                if (set.contains("sc_status")) {
                    return 1;
                }
                if (set.contains("scenarios_state")) {
                    return 2;
                }
                if (set.contains("android_notification_state")) {
                    return 3;
                }
                if (set.contains("scenarios_msg")) {
                    return 4;
                }
            }
            return 0;
        }

        public String b() {
            return this.f270j;
        }

        public String c() {
            return this.e;
        }

        public byte[] d() {
            return this.f;
        }

        public int e() {
            return this.f267g;
        }

        public s.a f() {
            return this.f268h;
        }

        public int g() {
            return this.f271k;
        }

        public String toString() {
            return "ReportData{body=" + Arrays.toString(this.f) + ", type=" + this.f267g + ", secureKey=" + this.f268h + '}';
        }

        public long a() {
            return this.f269i;
        }

        public static a a(Context context, String str, Set<String> set, boolean z) {
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            int i2;
            String str8 = g.b;
            long jF = cn.jiguang.d.a.f(context);
            String strJ = cn.jiguang.d.a.j(context);
            if (jF > 0 && !TextUtils.isEmpty(strJ)) {
                j.a aVarA = j.a(z);
                if (z) {
                    if (aVarA != null) {
                        str4 = aVarA.b;
                        str5 = aVarA.c;
                        str6 = str4;
                        i2 = aVarA.a;
                        str7 = str5;
                    } else {
                        str2 = a;
                        str3 = b;
                        str6 = str2;
                        str7 = str3;
                        i2 = 0;
                    }
                } else if (aVarA != null) {
                    str4 = aVarA.d;
                    str5 = aVarA.e;
                    str6 = str4;
                    i2 = aVarA.a;
                    str7 = str5;
                } else {
                    str2 = c;
                    str3 = d;
                    str6 = str2;
                    str7 = str3;
                    i2 = 0;
                }
                s.a aVarA2 = s.a.a(context, jF + "", strJ, str6, str7, cn.jiguang.x.c.d(context));
                try {
                    byte[] bArrA = s.a(a(str), aVarA2.b(), str8, true);
                    a aVar = new a();
                    aVar.e = str;
                    aVar.f268h = aVarA2;
                    aVar.f = bArrA;
                    aVar.f267g = a(set);
                    aVar.f269i = jF;
                    aVar.f270j = strJ;
                    aVar.f271k = i2;
                    return aVar;
                } catch (Throwable unused) {
                }
            }
            return null;
        }

        private static byte[] a(String str) {
            try {
                return w.a(str.getBytes());
            } catch (Throwable th) {
                cn.jiguang.r.f.b("ReportUtils", "Exception in getBytes", th);
                return null;
            }
        }
    }

    public static class b extends cn.jiguang.aq.b {
        public Context a;
        public String b;
        public String c;
        public JSONObject d;
        public File e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f272g = false;
        public long f = SystemClock.elapsedRealtime();

        public b(Context context, String str, String str2, JSONObject jSONObject) {
            this.a = context;
            this.b = str;
            this.c = str2;
            this.d = jSONObject;
        }

        private void d() {
            File file = this.e;
            if (file != null) {
                e.a(file);
            }
        }

        @Override // cn.jiguang.aq.b
        public synchronized void a() {
            b bVar;
            if (this.f272g) {
                cn.jiguang.r.f.c("ReportUtils", "task id is : " + this.b + " running save file is End");
                return;
            }
            this.f272g = true;
            File fileA = e.a(this.a, this.c, this.d, true);
            this.e = fileA;
            if (fileA != null && (bVar = (b) g.n.get(this.b)) != null) {
                bVar.e = this.e;
                g.n.replace(this.b, bVar);
            }
        }

        public synchronized void b() {
            try {
                cn.jiguang.r.f.c("ReportUtils", "onTaskSuccess task id is : " + this.b);
                this.f272g = true;
                File file = this.e;
                if (file != null) {
                    cn.jiguang.ar.j.b(file);
                }
                d();
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void c() {
            cn.jiguang.r.f.c("ReportUtils", "onTaskFailed task id is : " + this.b);
            a();
            d();
        }
    }

    static {
        String strB = k.b(new byte[]{123, 98, 112, 68, 83, 55, 98, 102, 100, 67, 72, 55, 107, 120});
        e = strB;
        String strB2 = k.b(new byte[]{106, 124, 119, 101, 67, 13, 112, 120, 96, 39, 30, 74, 105, 125, 101, 121, 30, 67, 119});
        f = strB2;
        f262g = "";
        f263h = "";
        LinkedList<String> linkedList = new LinkedList<>();
        p = linkedList;
        linkedList.clear();
        p.add(strB);
        p.add(strB2);
        q = false;
        f264i = true;
        r = new HashMap();
    }

    private static int a(Context context, String str, Set<String> set) {
        StringBuilder sb;
        String strB;
        if (cn.jiguang.e.j.a(context)) {
            cn.jiguang.r.f.c("ReportUtils", "push unregistered, skip http upload types=" + set);
            return -1;
        }
        a aVarA = a.a(context, str, set, false);
        if (aVarA == null) {
            cn.jiguang.r.f.i("ReportUtils", "package body failed, give up upload");
            return -1;
        }
        LinkedHashSet<String> linkedHashSetA = a(context, set);
        if (linkedHashSetA == null || linkedHashSetA.isEmpty()) {
            cn.jiguang.r.f.i("ReportUtils", "can't get url, give up upload");
            return -2;
        }
        if (c(set)) {
            cn.jiguang.r.f.c("ReportUtils", "types=" + set + " support tcp report only");
            return -2;
        }
        String str2 = " type=" + set;
        for (String str3 : linkedHashSetA) {
            if (TextUtils.isEmpty(str3)) {
                cn.jiguang.r.f.i("ReportUtils", "can't get url, give up upload");
            } else if (Build.VERSION.SDK_INT < 28 || str3.startsWith(cn.jiguang.h.c.a.d)) {
                String str4 = str3.endsWith(l) ? str3 : str3 + l;
                cn.jiguang.r.f.c("ReportUtils", "upload" + str2 + " to url:" + str4);
                h hVarA = c.a(context, str4, aVarA, 3, set);
                cn.jiguang.r.f.c("ReportUtils", "Uploading" + str2 + " to url: " + str4 + ". Response : " + hVarA);
                int iA = hVarA.a();
                if (iA == -3) {
                    e.a(context, cn.jiguang.d.a.e(context));
                    return -2;
                }
                if (iA == -1) {
                    sb = new StringBuilder();
                    sb.append("upload");
                    sb.append(str2);
                    sb.append(" error:");
                    strB = hVarA.b();
                } else {
                    if (iA == 0) {
                        return 0;
                    }
                    sb = new StringBuilder();
                    sb.append("upload");
                    sb.append(str2);
                    strB = " failed";
                }
                sb.append(strB);
                cn.jiguang.r.f.c("ReportUtils", sb.toString());
                a(str3);
            } else {
                cn.jiguang.r.f.i("ReportUtils", "won't use http at device since 28");
            }
        }
        return -1;
    }

    public static String b(String str) {
        try {
            return s.b(str, cn.jiguang.ar.g.a(), cn.jiguang.ar.g.a);
        } catch (Throwable unused) {
            cn.jiguang.r.f.l("getBasicAuthorization", "basic authorization encode failed");
            return null;
        }
    }

    private static Looper c() {
        HandlerThread handlerThread = new HandlerThread("jg_timer") { // from class: cn.jiguang.t.g.2
            @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    super.run();
                } catch (Throwable unused) {
                }
            }
        };
        handlerThread.start();
        return handlerThread.getLooper();
    }

    private static LinkedList<String> d() {
        return p;
    }

    private static void e() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<Map.Entry<String, Long>> it = r.entrySet().iterator();
            while (it.hasNext()) {
                if (jCurrentTimeMillis - it.next().getValue().longValue() > 600000) {
                    it.remove();
                }
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.d("ReportUtils", "clean expired failed urls error", th);
        }
    }

    public static int a(Context context, Set<String> set, JSONObject jSONObject, File file, ReportCallBack reportCallBack) {
        return a(context, set, jSONObject, file, reportCallBack, "");
    }

    private static String b(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optString("type");
        }
        return null;
    }

    public static String c(String str) {
        try {
            return s.b(str, cn.jiguang.ar.g.b(), cn.jiguang.ar.g.b);
        } catch (Throwable unused) {
            cn.jiguang.r.f.l("getBasicAuthorization", "basic authorization encode failed");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Context context, JSONArray jSONArray, Set<String> set) {
        try {
            String strA = cn.jiguang.t.a.b().b(context).a(set);
            JSONObject jSONObjectA = a(context);
            boolean z = jSONObjectA != null;
            StringBuilder sb = new StringBuilder();
            String str = File.separator;
            sb.append(str);
            sb.append(strA);
            sb.append(str);
            sb.append(z ? "tmp" : "nowrap");
            String string = sb.toString();
            Iterator<JSONArray> it = a(jSONArray, 40960, 204800).iterator();
            Integer numValueOf = null;
            while (it.hasNext()) {
                try {
                    JSONObject jSONObjectA2 = a(it.next(), jSONObjectA);
                    if (z) {
                        String string2 = UUID.randomUUID().toString();
                        a(string, jSONObjectA2, string2);
                        numValueOf = Integer.valueOf(a(context, set, jSONObjectA2, null, null, string2));
                    } else {
                        e.a(context, string, jSONObjectA2, false);
                    }
                } catch (Throwable th) {
                    cn.jiguang.r.f.c("ReportUtils", "buildReport [for item]", th);
                }
            }
            if (numValueOf == null || numValueOf.intValue() != 0) {
                return;
            }
            e.b(context);
        } catch (Throwable th2) {
            cn.jiguang.r.f.l("ReportUtils", "report exception:" + th2);
        }
    }

    public static int a(Context context, Set<String> set, JSONObject jSONObject, File file, ReportCallBack reportCallBack, String str) {
        int iA;
        if (jSONObject != null) {
            try {
                if (jSONObject.length() != 0) {
                    if (cn.jiguang.e.j.a(context)) {
                        cn.jiguang.r.f.c("ReportUtils", "push unregistered, skip upload types=" + set);
                        a(str, false);
                        if (TextUtils.isEmpty(str)) {
                            e.a(file);
                        }
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(-1);
                        }
                        return -1;
                    }
                    if (!n.a()) {
                        cn.jiguang.r.f.i("ReportUtils", "no network, give up upload");
                        a(str, false);
                        if (TextUtils.isEmpty(str)) {
                            e.a(file);
                        }
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(-2);
                        }
                        return -2;
                    }
                    if (!cn.jiguang.ah.c.a().a(context)) {
                        cn.jiguang.r.f.i("NetDataMonitorManager", "report sdk limit");
                        a(str, false);
                        if (TextUtils.isEmpty(str)) {
                            e.a(file);
                        }
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(-2);
                        }
                        return -2;
                    }
                    jSONObject.put("g_r_time", cn.jiguang.d.b.b(context));
                    a aVarA = a.a(context, jSONObject.toString(), set, true);
                    if (aVarA == null) {
                        cn.jiguang.r.f.i("ReportUtils", "package body failed, give up upload");
                        a(str, false);
                        if (TextUtils.isEmpty(str)) {
                            e.a(file);
                        }
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(-1);
                        }
                        return -1;
                    }
                    cn.jiguang.r.f.c("ReportUtils", "will upload reportData=" + aVarA);
                    cn.jiguang.r.f.c("ReportUtils", "will upload length=" + aVarA.d().length);
                    if (a(context, aVarA.d().length)) {
                        i.a().a(context, i.a().a(context, jSONObject, aVarA, file, set, reportCallBack, str));
                        return 1;
                    }
                    iA = a(context, aVarA.c(), set);
                    if (iA == 0) {
                        try {
                            cn.jiguang.r.f.c("ReportUtils", "http upload success json=" + m.a(jSONObject));
                            if (TextUtils.isEmpty(str)) {
                                cn.jiguang.ar.j.b(file);
                            } else {
                                a(str, true);
                            }
                        } catch (Throwable th) {
                            th = th;
                            try {
                                cn.jiguang.r.f.i("ReportUtils", "upload failed, error:" + th);
                                a(str, false);
                                if (TextUtils.isEmpty(str)) {
                                    e.a(file);
                                }
                                if (reportCallBack != null) {
                                    reportCallBack.onFinish(-1);
                                }
                                return -1;
                            } catch (Throwable th2) {
                                if (iA != 1) {
                                    if (iA == 0) {
                                        a(str, true);
                                    } else {
                                        a(str, false);
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        e.a(file);
                                    }
                                    if (reportCallBack != null) {
                                        reportCallBack.onFinish(iA);
                                    }
                                }
                                throw th2;
                            }
                        }
                    }
                    if (iA != 1) {
                        if (iA == 0) {
                            a(str, true);
                        } else {
                            a(str, false);
                        }
                        if (TextUtils.isEmpty(str)) {
                            e.a(file);
                        }
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(iA);
                        }
                    }
                    return iA;
                }
            } catch (Throwable th3) {
                th = th3;
                iA = 0;
            }
        }
        cn.jiguang.r.f.i("ReportUtils", "upload content is empty, do nothing");
        a(str, false);
        if (TextUtils.isEmpty(str)) {
            e.a(file);
        }
        if (reportCallBack != null) {
            reportCallBack.onFinish(-1);
        }
        return -1;
    }

    public static LinkedHashSet<String> b(Context context, Set<String> set) {
        StringBuilder sb;
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        LinkedList<String> linkedListD = d();
        if (JCoreManager.isTestEnv() && linkedListD != null) {
            linkedHashSet.addAll(linkedListD);
            return linkedHashSet;
        }
        Set<String> setB = cn.jiguang.t.a.b().a(context, true).b(set);
        if (setB != null) {
            for (String str : setB) {
                if (!TextUtils.isEmpty(str)) {
                    linkedHashSet.add(str);
                }
            }
        }
        String str2 = cn.jiguang.h.c.a.d;
        for (String str3 : linkedListD) {
            if (!TextUtils.isEmpty(str3)) {
                linkedHashSet.add(str2 + str3);
            }
        }
        String str4 = (String) l.a(context, cn.jiguang.e.g.a(true));
        if (!TextUtils.isEmpty(str4)) {
            for (String str5 : str4.split(",")) {
                if (u.g(str5)) {
                    if (f264i) {
                        sb = new StringBuilder();
                        sb.append(str2);
                        sb.append(str5);
                        linkedHashSet.add(sb.toString());
                    }
                } else if (!u.h(str5) || !f264i) {
                    sb = new StringBuilder();
                    sb.append(str2);
                    sb.append(str5);
                    linkedHashSet.add(sb.toString());
                }
            }
        }
        LinkedHashSet<String> linkedHashSetA = w.a(context, linkedHashSet);
        cn.jiguang.r.f.c("ReportUtils", "types=" + set + " find after urls=" + linkedHashSetA);
        return linkedHashSetA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Set<String> c(JSONArray jSONArray) {
        HashSet hashSet = new HashSet();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String strB = b(jSONArray.optJSONObject(i2));
                if (strB == null) {
                    strB = "";
                }
                hashSet.add(strB);
            }
        }
        return hashSet;
    }

    public static String a(Context context, String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        long jF = cn.jiguang.d.a.f(context);
        if (jF <= 0) {
            cn.jiguang.r.f.c("ReportUtils", " miss uid,generate report token failed");
            return null;
        }
        String strL = u.l(jF + (z ? f265j : u.f(cn.jiguang.d.a.j(context))) + str);
        if (u.a(strL)) {
            return null;
        }
        try {
            return Base64.encodeToString((jF + ":" + strL + ":" + str2).getBytes(), 10);
        } catch (Exception unused) {
            cn.jiguang.r.f.l("getBasicAuthorization", "basic authorization encode failed");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONArray c(Object obj) {
        JSONArray jSONArrayPut;
        try {
            if (obj instanceof String) {
                try {
                    try {
                        jSONArrayPut = new JSONArray((String) obj);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    jSONArrayPut = new JSONArray().put(new JSONObject((String) obj));
                }
            } else if (obj instanceof JSONObject) {
                jSONArrayPut = new JSONArray().put(obj);
            } else {
                jSONArrayPut = obj instanceof JSONArray ? (JSONArray) obj : null;
            }
            JSONArray jSONArrayB = b(jSONArrayPut);
            if (jSONArrayB == null || jSONArrayB.length() <= 0) {
                return null;
            }
            return jSONArrayB;
        } catch (Throwable th) {
            cn.jiguang.r.f.i("ReportUtils", "adapt JSONArray e:" + th);
        }
    }

    private static ArrayList<JSONArray> a(JSONArray jSONArray, int i2, int i3) {
        ArrayList<JSONArray> arrayList = new ArrayList<>();
        if (jSONArray != null && jSONArray.length() != 0) {
            if (jSONArray.length() == 1) {
                arrayList.add(jSONArray);
                return arrayList;
            }
            JSONArray jSONArray2 = new JSONArray();
            int i4 = 0;
            int i5 = 0;
            for (int length = jSONArray.length() - 1; length >= 0; length--) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(length);
                try {
                    int iB = m.b(jSONObjectOptJSONObject);
                    if (iB != 0) {
                        int i6 = i4 + iB;
                        if (i6 > i3) {
                            break;
                        }
                        int i7 = i5 + iB;
                        if (i7 > i2) {
                            if (jSONArray2.length() > 0) {
                                arrayList.add(jSONArray2);
                            }
                            JSONArray jSONArray3 = new JSONArray();
                            try {
                                jSONArray3.put(jSONObjectOptJSONObject);
                                jSONArray2 = jSONArray3;
                            } catch (Throwable th) {
                                th = th;
                                jSONArray2 = jSONArray3;
                                cn.jiguang.r.f.i("ReportUtils", "partition exception:" + th);
                            }
                        } else {
                            jSONArray2.put(jSONObjectOptJSONObject);
                            iB = i7;
                        }
                        i5 = iB;
                        i4 = i6;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (jSONArray2.length() > 0) {
                arrayList.add(jSONArray2);
            }
        }
        return arrayList;
    }

    private static JSONArray b(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return jSONArray;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                jSONArray2.put(jSONObjectOptJSONObject);
            }
        }
        return jSONArray2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, JSONArray jSONArray, Set<String> set) {
        try {
            String strA = cn.jiguang.t.a.b().b(context).a(set);
            JSONObject jSONObjectA = a(context);
            boolean z = jSONObjectA != null;
            StringBuilder sb = new StringBuilder();
            String str = File.separator;
            sb.append(str);
            sb.append(strA);
            sb.append(str);
            sb.append(z ? "tmp" : "nowrap");
            String string = sb.toString();
            Iterator<JSONArray> it = a(jSONArray, 40960, 204800).iterator();
            Integer numValueOf = null;
            while (it.hasNext()) {
                try {
                    JSONObject jSONObjectA2 = a(it.next(), jSONObjectA);
                    File fileA = e.a(context, string, jSONObjectA2, z);
                    if (z) {
                        numValueOf = Integer.valueOf(a(context, set, jSONObjectA2, fileA, null));
                    }
                } catch (Throwable th) {
                    cn.jiguang.r.f.c("ReportUtils", "buildReport [for item]", th);
                }
            }
            if (numValueOf == null || numValueOf.intValue() != 0) {
                return;
            }
            e.b(context);
        } catch (Throwable th2) {
            cn.jiguang.r.f.l("ReportUtils", "report exception:" + th2);
        }
    }

    public static LinkedHashSet<String> a(Context context, Set<String> set) {
        return a(b(context, set));
    }

    private static boolean c(Set<String> set) {
        return set.contains("sdk_jid") && set.size() == 1;
    }

    private static LinkedHashSet<String> a(LinkedHashSet<String> linkedHashSet) {
        if (linkedHashSet == null || linkedHashSet.isEmpty()) {
            return linkedHashSet;
        }
        e();
        LinkedHashSet<String> linkedHashSet2 = new LinkedHashSet<>();
        for (String str : linkedHashSet) {
            if (!r.containsKey(str)) {
                linkedHashSet2.add(str);
            }
        }
        if (linkedHashSet2.isEmpty()) {
            cn.jiguang.r.f.c("ReportUtils", "all urls are in blacklist, return original urls");
            return linkedHashSet;
        }
        cn.jiguang.r.f.c("ReportUtils", "removed " + (linkedHashSet.size() - linkedHashSet2.size()) + " failed urls from " + linkedHashSet.size() + " total urls");
        return linkedHashSet2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003f A[Catch: all -> 0x001d, TRY_LEAVE, TryCatch #0 {all -> 0x001d, blocks: (B:4:0x0004, B:6:0x000a, B:8:0x0010, B:10:0x0018, B:13:0x001f, B:15:0x003f), top: B:20:0x0004 }] */
    private static void b(Context context, JSONObject jSONObject, ReportCallBack reportCallBack) {
        if (jSONObject != null) {
            try {
                if (jSONObject.length() <= 0) {
                    e.b(context);
                } else {
                    JSONObject jSONObjectA = a(context);
                    if (jSONObjectA == null) {
                        cn.jiguang.r.f.l("ReportUtils", "wrap data failed");
                        if (reportCallBack != null) {
                            reportCallBack.onFinish(-1);
                        }
                    } else {
                        String strB = b(jSONObject);
                        JSONObject jSONObjectA2 = a(new JSONArray().put(jSONObject), jSONObjectA);
                        HashSet hashSet = new HashSet();
                        hashSet.add(strB);
                        if (a(context, hashSet, jSONObjectA2, null, reportCallBack) == 0) {
                            e.b(context);
                        }
                    }
                }
            } catch (Throwable th) {
                cn.jiguang.r.f.l("ReportUtils", "reportWithoutStore exception:" + th);
            }
        } else {
            e.b(context);
        }
    }

    private static boolean b(Object obj) {
        if (obj instanceof String) {
            return ((String) obj).length() > 2;
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).length() > 0;
        }
        return (obj instanceof JSONArray) && b((JSONArray) obj).length() > 0;
    }

    public static Set<String> a(JSONObject jSONObject) {
        return jSONObject == null ? new HashSet() : c(jSONObject.optJSONArray(AppLovinEventTypes.USER_VIEWED_CONTENT));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Set<String> set) {
        if (set == null) {
            return false;
        }
        return set.contains(PushSA.REPORT_ACTIVE_LAUNCH) || set.contains(PushSA.REPORT_ACTIVE_TERMINATE) || set.contains("sdk_type") || set.contains("android_notification_state") || set.contains("sc_status") || set.contains("scenarios_state") || set.contains("scenarios_msg") || set.contains("operate_event");
    }

    public static JSONObject a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY);
            long jF = cn.jiguang.d.a.f(context);
            if (jF <= 0) {
                cn.jiguang.r.f.i("ReportUtils", "miss uid when wrap container info");
                return null;
            }
            jSONObject.put("uid", jF);
            String strE = cn.jiguang.d.a.e(context);
            if (u.a(strE)) {
                cn.jiguang.r.f.l("ReportUtils", "miss app_key when wrap container info");
                return null;
            }
            jSONObject.put("app_key", strE);
            ActionManager.getInstance().wrapSdkVersionInfo(jSONObject);
            jSONObject.put("core_sdk_ver", cn.jiguang.a.a.c);
            String strH = cn.jiguang.d.a.h(context);
            if (u.a(strH)) {
                cn.jiguang.r.f.j("ReportUtils", "miss channel when wrap container info,but continue report...");
            } else {
                jSONObject.put("channel", strH);
            }
            String strA = cn.jiguang.c.b.a(context);
            if (TextUtils.isEmpty(strA)) {
                cn.jiguang.r.f.j("ReportUtils", "miss app version when wrap container info,but continue report...");
            } else {
                jSONObject.put("app_version", strA);
            }
            String strC = n.c(context);
            if (TextUtils.isEmpty(strC)) {
                strC = n.a(context);
            }
            if (!TextUtils.isEmpty(strC)) {
                jSONObject.put("network_type", strC);
            }
            jSONObject.put("g_sdk_type", cn.jiguang.z.c.a().a(context));
            return jSONObject;
        } catch (Throwable th) {
            cn.jiguang.r.f.i("ReportUtils", "wrapContainerInfo exception:" + th);
            return null;
        }
    }

    private static JSONObject a(JSONArray jSONArray, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(AppLovinEventTypes.USER_VIEWED_CONTENT, jSONArray);
        } catch (JSONException unused) {
        }
        m.a(jSONObject2, jSONObject);
        return jSONObject2;
    }

    public static void a(Context context, int i2, JSONObject jSONObject, a aVar, File file, Set<String> set, ReportCallBack reportCallBack, String str) {
        a(context, i2, jSONObject, aVar, file, set, reportCallBack, str, null);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004d A[Catch: all -> 0x0088, PHI: r5
  0x004d: PHI (r5v3 int) = (r5v0 int), (r5v6 int) binds: [B:18:0x0061, B:11:0x0047] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0088, blocks: (B:3:0x0002, B:7:0x0037, B:8:0x003b, B:10:0x0041, B:12:0x0049, B:14:0x0050, B:13:0x004d, B:15:0x0054, B:16:0x0057, B:17:0x005b, B:20:0x0064), top: B:39:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d A[ORIG_RETURN, RETURN] */
    private static void a(Context context, int i2, JSONObject jSONObject, a aVar, File file, Set<String> set, ReportCallBack reportCallBack, String str, String str2) {
        try {
            cn.jiguang.r.f.c("ReportUtils", "onTcpReportResult, types=" + set + " code=" + i2 + " id=" + str + " ,store:" + file);
            if (i2 != -3) {
                if (i2 != 0) {
                    if (aVar != null) {
                        str2 = aVar.c();
                    }
                    i2 = a(context, str2, set);
                    if (i2 == 0) {
                        String str3 = JConstants.APP_KEY;
                        if (TextUtils.isEmpty(str)) {
                            cn.jiguang.ar.j.b(file);
                        } else {
                            a(str, true);
                        }
                    } else {
                        a(str, false);
                    }
                } else {
                    String str4 = JConstants.APP_KEY;
                    if (TextUtils.isEmpty(str)) {
                        cn.jiguang.ar.j.b(file);
                    } else {
                        a(str, true);
                    }
                }
                e.b(context);
                if (i2 == 0) {
                    a(str, true);
                } else {
                    a(str, false);
                }
                if (reportCallBack != null) {
                    reportCallBack.onFinish(i2);
                }
                if (!TextUtils.isEmpty(str)) {
                    return;
                }
                e.a(file);
            }
            e.a(context, cn.jiguang.d.a.e(context));
            e.a(true);
            if (i2 == 0) {
                a(str, true);
            } else {
                a(str, false);
            }
            if (reportCallBack != null) {
                reportCallBack.onFinish(i2);
            }
            if (!TextUtils.isEmpty(str)) {
                return;
            }
        } catch (Throwable unused) {
            if (i2 == 0) {
                a(str, true);
            } else {
                a(str, false);
            }
            if (reportCallBack != null) {
                reportCallBack.onFinish(i2);
            }
            if (!TextUtils.isEmpty(str)) {
                return;
            }
        }
        e.a(file);
    }

    public static void a(Context context, int i2, JSONObject jSONObject, File file, Set<String> set, ReportCallBack reportCallBack, String str, String str2) {
        a(context, i2, jSONObject, null, file, set, reportCallBack, str, str2);
    }

    public static void a(final Context context, final Object obj) {
        try {
            if (cn.jiguang.e.j.a(context)) {
                cn.jiguang.r.f.c("ReportUtils", "push unregistered, drop report");
            } else if (b(obj)) {
                cn.jiguang.aq.d.a("UPLOAD_REPORT", new cn.jiguang.aq.b("ReportUtils#report") { // from class: cn.jiguang.t.g.1
                    @Override // cn.jiguang.aq.b
                    public void a() {
                        try {
                            JSONArray jSONArrayC = g.c(obj);
                            if (jSONArrayC != null) {
                                Set setC = g.c(jSONArrayC);
                                if (g.b((Set<String>) setC)) {
                                    g.c(context, jSONArrayC, setC);
                                } else {
                                    g.d(context, jSONArrayC, setC);
                                }
                            } else {
                                cn.jiguang.r.f.c("ReportUtils", "data" + obj + " is empty");
                            }
                        } catch (Throwable unused) {
                        }
                    }
                });
            } else {
                cn.jiguang.r.f.c("ReportUtils", "data is invalid or empty");
                e.b(context);
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.i("ReportUtils", "report e:" + th);
        }
    }

    public static void a(Context context, String str, Object obj) {
        try {
            cn.jiguang.r.f.c("ReportUtils", "going to report data at push service");
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("sdk_type", str);
            }
            if (b(obj)) {
                bundle.putString("report_data", obj.toString());
            }
            cn.jiguang.a.a.a(context, "a1", bundle);
        } catch (Throwable th) {
            try {
                cn.jiguang.r.f.d("ReportUtils", "reportAtPushService", th);
            } catch (Throwable th2) {
                cn.jiguang.r.f.d("ReportUtils", "reportAtPushService", th2);
            }
        }
    }

    public static void a(Context context, JSONObject jSONObject, ReportCallBack reportCallBack) {
        if (!cn.jiguang.e.j.a(context)) {
            b(context, jSONObject, reportCallBack);
            return;
        }
        cn.jiguang.r.f.c("ReportUtils", "push unregistered, drop single channel report");
        if (reportCallBack != null) {
            reportCallBack.onFinish(-1);
        }
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        r.put(str, Long.valueOf(System.currentTimeMillis()));
        cn.jiguang.r.f.c("ReportUtils", "add failed http url to blacklist: " + str);
    }

    private static void a(String str, JSONObject jSONObject, String str2) {
        Context contextA = cn.jiguang.ar.d.a(null);
        if (contextA == null) {
            return;
        }
        try {
            b bVar = new b(contextA, str2, str, jSONObject);
            n.put(bVar.b, bVar);
            o.postDelayed(bVar, 500L);
        } catch (Throwable unused) {
        }
    }

    private static void a(String str, boolean z) {
        b bVar;
        if (TextUtils.isEmpty(str) || (bVar = n.get(str)) == null) {
            return;
        }
        o.removeCallbacks(bVar);
        if (z) {
            bVar.b();
        } else {
            bVar.c();
        }
        n.remove(bVar.b);
    }

    public static boolean a() {
        return m;
    }

    private static boolean a(Context context, int i2) {
        return d && ((Boolean) l.a(context, cn.jiguang.e.g.q())).booleanValue() && i2 < 204624;
    }
}
