package cn.jiguang.ah;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import cn.jiguang.ar.j;
import cn.jiguang.ar.w;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.internal.JConstants;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import cn.jiguang.r.f;
import cn.jiguang.z.h;
import cn.jiguang.z.i;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.service.WakedResultReceiver;
import com.azure.core.implementation.logging.LoggingKeys;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    public static long a = 314572800;
    public static long b = 7000;
    public static long c = 104857600;
    public static long d = 3000;
    public static String e = "sync_net_monitor";
    private JSONObject f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f46g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f47h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f48i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f49j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f50k;
    private long l;
    private Context m;
    private Boolean n;
    private long o;
    private long p;
    private long q;

    public static final class a {
        private static final c a = new c();
    }

    private c() {
        this.p = 0L;
        this.q = 3000L;
        this.m = cn.jiguang.ar.d.a();
        a(false);
    }

    private long a(String str, String str2) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(simpleDateFormat.parse(str));
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(simpleDateFormat.parse(str2));
            return (calendar.getTimeInMillis() - calendar2.getTimeInMillis()) / JConstants.DAY;
        } catch (Exception unused) {
            return Long.MAX_VALUE;
        }
    }

    private String c(String str) {
        if (str.contains("wi/cjc4sa")) {
            return "1";
        }
        if (str.contains("wi/d8n3hj")) {
            return WakedResultReceiver.WAKE_TYPE_KEY;
        }
        if (str.contains("v1/status")) {
            return "3";
        }
        if (str.contains("tsis")) {
            return "4";
        }
        if (str.contains("ali-stats")) {
            return "6";
        }
        if (str.contains("gd-stats")) {
            return "7";
        }
        if (str.contains("stats")) {
            return "5";
        }
        if (str.contains("v1/version-check")) {
            return "8";
        }
        if (str.contains("wi/plp8j0k")) {
            return "9";
        }
        if (str.contains("wi/spoml")) {
            return "10";
        }
        if (str.contains("qiniup")) {
            return "11";
        }
        if (str.contains("1/getEvent")) {
            return "12";
        }
        if (str.contains("1/setUserInfo")) {
            return "13";
        }
        if (str.contains("1/setChannel")) {
            return "14";
        }
        if (str.contains("1/updateUserProperties")) {
            return "15";
        }
        if (str.contains("1/switcUserProperties")) {
            return "16";
        }
        if (str.contains("v1/user")) {
            return "17";
        }
        if (str.contains("wi/qj18op")) {
            return "18";
        }
        if (str.contains("wi/op8jdu")) {
            return "19";
        }
        if (str.contains("v1/reqtime")) {
            return "20";
        }
        if (str.contains("appgwc/status")) {
            return "21";
        }
        if (str.contains("appawake/status")) {
            return "22";
        }
        if (str.contains("jx/6ae71c")) {
            return "23";
        }
        if (str.contains("wi/swelbv")) {
            return "24";
        }
        if (str.contains("wi/ysdiox")) {
            return "25";
        }
        return str.startsWith(ProxyConfig.MATCH_HTTP) ? "1000" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject e() {
        try {
            if (this.f == null) {
                this.f = new JSONObject(a(this.m, false));
            }
            return this.f;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject f() {
        try {
            return new JSONObject(a(this.m, true));
        } catch (Throwable unused) {
            return null;
        }
    }

    private void g() {
        if (this.f48i > b || this.f47h + this.f46g > a) {
            StringBuilder sb = new StringBuilder();
            sb.append("check business count is more than COUNT= ");
            sb.append(this.f48i > b);
            f.i("NetDataMonitorManager", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("check business data length is more than NET_LENGTH_THRESHOLD= ");
            sb2.append(this.f47h + this.f46g > a);
            f.i("NetDataMonitorManager", sb2.toString());
            c();
            i.a().a(this.m);
        }
        if (this.l > d || this.f50k + this.f49j > c) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("check conn count is more than CONN_COUNT= ");
            sb3.append(this.l > d);
            f.i("NetDataMonitorManager", sb3.toString());
            StringBuilder sb4 = new StringBuilder();
            sb4.append("check conn data length is more than NET_CONN_LENGTH_THRESHOLD= ");
            sb4.append(this.f50k + this.f49j > c);
            f.i("NetDataMonitorManager", sb4.toString());
            c();
            h.b().a(this.m, "tcp_a23", (Bundle) null);
        }
    }

    private synchronized void h() {
        long jLongValue = ((Long) l.a(this.m, g.D())).longValue();
        long j2 = this.o;
        if (j2 > 0) {
            jLongValue = j2;
        }
        long jA = w.a();
        if (jLongValue == 0 || jLongValue != jA) {
            f.i("NetDataMonitorManager", "checkCurrentDayTime saveCurrentDayTime " + jLongValue);
            f.i("NetDataMonitorManager", "checkCurrentDayTime currentDayTime " + jA);
            f.i("NetDataMonitorManager", "recover all data");
            this.f48i = 0L;
            this.f46g = 0L;
            this.f47h = 0L;
            this.l = 0L;
            this.f49j = 0L;
            this.f50k = 0L;
            l.a(this.m, (g<?>[]) new g[]{g.D().a(Long.valueOf(jA))});
            this.o = jA;
            l.a(this.m, (g<?>[]) new g[]{g.y().a(Long.valueOf(this.f48i))});
            l.a(this.m, (g<?>[]) new g[]{g.z().a(Long.valueOf(this.f47h))});
            l.a(this.m, (g<?>[]) new g[]{g.x().a(Long.valueOf(this.f46g))});
            l.a(this.m, (g<?>[]) new g[]{g.B().a(Long.valueOf(this.l))});
            l.a(this.m, (g<?>[]) new g[]{g.C().a(Long.valueOf(this.f50k))});
            l.a(this.m, (g<?>[]) new g[]{g.A().a(Long.valueOf(this.f49j))});
            this.f = null;
            this.f = e();
        }
    }

    public static c a() {
        return a.a;
    }

    private void d() {
        cn.jiguang.aq.d.a("FUTURE_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.ah.c.1
            @Override // cn.jiguang.aq.b
            public void a() {
                try {
                    synchronized (c.class) {
                        try {
                            f.c("NetDataMonitorManager", "real start ");
                            JSONObject jSONObjectF = c.this.f();
                            f.c("NetDataMonitorManager", "start report lastJson: " + jSONObjectF);
                            if (jSONObjectF != null && jSONObjectF.has("data")) {
                                f.c("NetDataMonitorManager", "start report net data monitor");
                                cn.jiguang.v.b.a(c.this.m, jSONObjectF, "sdk_moniter");
                                l.a(c.this.m, (g<?>[]) new g[]{g.g().a(Long.valueOf(System.currentTimeMillis()))});
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    f.i("NetDataMonitorManager", "save data error:" + th2.getMessage());
                }
            }
        });
    }

    public void b() {
        long jLongValue = ((Long) l.a(this.m, g.g())).longValue();
        if (0 == jLongValue) {
            jLongValue = System.currentTimeMillis();
            l.a(this.m, (g<?>[]) new g[]{g.g().a(Long.valueOf(jLongValue))});
        }
        f.c("NetDataMonitorManager", "lastReportTime " + jLongValue + " BuildConfig.INTERNAL_USE=false");
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append(" currentTimestamp ");
        sb.append(jCurrentTimeMillis);
        f.c("NetDataMonitorManager", sb.toString());
        if (jCurrentTimeMillis - jLongValue < JConstants.DAY) {
            f.c("NetDataMonitorManager", "it not business time, interval: 86400000");
        } else {
            f.c("NetDataMonitorManager", "need to  report");
            d();
        }
    }

    private String a(Context context, boolean z) {
        try {
            Calendar calendar = Calendar.getInstance();
            if (z) {
                calendar.add(5, -1);
            }
            String str = new SimpleDateFormat("yyyyMMdd").format(calendar.getTime());
            return j.c(new File(new File(context.getFilesDir() + "/nes"), str + ".l"));
        } catch (Throwable th) {
            f.i("NetDataMonitorManager", "read Throwable " + th);
            return "";
        }
    }

    public void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            f.i("NetDataMonitorManager", "syncMessage json=" + jSONObject);
            long jOptLong = jSONObject.optLong("count");
            if (jOptLong > 0) {
                this.f48i = jOptLong;
            }
            long jOptLong2 = jSONObject.optLong("res_l");
            if (jOptLong2 > 0) {
                this.f47h = jOptLong2;
            }
            long jOptLong3 = jSONObject.optLong("req_l");
            if (jOptLong > 0) {
                this.f46g = jOptLong3;
            }
            long jOptLong4 = jSONObject.optLong("count_th");
            if (jOptLong4 > 0) {
                b = jOptLong4;
            }
            long jOptLong5 = jSONObject.optLong("l_th");
            if (jOptLong5 > 0) {
                a = jOptLong5;
            }
            long jOptLong6 = jSONObject.optLong("conn_count");
            if (jOptLong6 > 0) {
                this.l = jOptLong6;
            }
            long jOptLong7 = jSONObject.optLong("conn_res_l");
            if (jOptLong7 > 0) {
                this.f50k = jOptLong7;
            }
            long jOptLong8 = jSONObject.optLong("conn_req_l");
            if (jOptLong8 > 0) {
                this.f49j = jOptLong8;
            }
            long jOptLong9 = jSONObject.optLong("conn_count_th");
            if (jOptLong9 > 0) {
                d = jOptLong9;
            }
            long jOptLong10 = jSONObject.optLong("conn_length_th");
            if (jOptLong10 > 0) {
                c = jOptLong10;
            }
        } catch (Throwable unused) {
        }
    }

    public void c() {
        try {
            if (this.m.getPackageName().equals(cn.jiguang.ar.a.a(this.m))) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("count", this.f48i);
            jSONObject.put("res_l", this.f47h);
            jSONObject.put("req_l", this.f46g);
            jSONObject.put("count_th", b);
            jSONObject.put("l_th", a);
            jSONObject.put("conn_count", this.l);
            jSONObject.put("conn_res_l", this.f50k);
            jSONObject.put("conn_req_l", this.f49j);
            jSONObject.put("conn_count_th", d);
            jSONObject.put("conn_length_th", c);
            f.i("NetDataMonitorManager", "sendMessageToMain json=" + jSONObject);
            cn.jiguang.ar.a.b(this.m, e, jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    public void b(String str, String str2, long j2) {
        cn.jiguang.al.i iVar = new cn.jiguang.al.i(this.m);
        iVar.a(str);
        iVar.b(str2);
        iVar.b(j2);
        iVar.c(1L);
        a(iVar);
    }

    public void c(String str, String str2, long j2) {
        cn.jiguang.al.i iVar = new cn.jiguang.al.i(this.m);
        iVar.a(str);
        iVar.b(str2);
        iVar.a(j2);
        a(iVar);
    }

    public boolean b(Context context) {
        String str;
        int i2;
        if (!((Boolean) l.a(this.m, g.s())).booleanValue()) {
            return true;
        }
        h();
        if (this.l > d) {
            str = "conn count is more than count: " + d + ",so sdk limit";
            f.i("NetDataMonitorManager", str);
            i2 = 1409;
        } else {
            if (this.f50k + this.f49j <= c) {
                return true;
            }
            str = "conn data length is more than data threshold: " + c + ",so sdk limit";
            f.i("NetDataMonitorManager", str);
            i2 = 1410;
        }
        cn.jiguang.x.c.b.a(context, i2, str);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j2, long j3, long j4, String str) {
        StringBuilder sb;
        long j5;
        h();
        boolean z = System.currentTimeMillis() - this.p >= this.q;
        if (TextUtils.isEmpty(str) || !str.contains("conn")) {
            this.f48i += j4;
            this.f47h += j3;
            this.f46g += j2;
            l.a(this.m, (g<?>[]) new g[]{g.y().a(Long.valueOf(this.f48i))});
            l.a(this.m, (g<?>[]) new g[]{g.z().a(Long.valueOf(this.f47h))});
            l.a(this.m, (g<?>[]) new g[]{g.x().a(Long.valueOf(this.f46g))});
            if (!z) {
                return;
            }
            f.i("NetDataMonitorManager", "current data mAllReqLength, " + this.f46g);
            f.i("NetDataMonitorManager", "current data mAllResLength, " + this.f47h);
            sb = new StringBuilder();
            sb.append("current  mAllCount, ");
            j5 = this.f48i;
        } else {
            this.l += j4;
            this.f49j += j2;
            this.f50k += j3;
            l.a(this.m, (g<?>[]) new g[]{g.B().a(Long.valueOf(this.l))});
            l.a(this.m, (g<?>[]) new g[]{g.C().a(Long.valueOf(this.f50k))});
            l.a(this.m, (g<?>[]) new g[]{g.A().a(Long.valueOf(this.f49j))});
            if (!z) {
                return;
            }
            f.i("NetDataMonitorManager", "current conn data mAllReqLength, " + this.f49j);
            f.i("NetDataMonitorManager", "current conn data mAllResLength, " + this.f50k);
            sb = new StringBuilder();
            sb.append("current conn mAllCount, ");
            j5 = this.l;
        }
        sb.append(j5);
        f.i("NetDataMonitorManager", sb.toString());
        this.p = System.currentTimeMillis();
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, JSONObject jSONObject) {
        try {
            File file = new File(context.getFilesDir() + "/nes");
            if (!file.exists()) {
                file.mkdirs();
            }
            String str = new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime());
            File file2 = new File(file, str + ".l");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            j.b(file2, jSONObject != null ? jSONObject.toString() : "");
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length <= 15) {
                return;
            }
            for (File file3 : fileArrListFiles) {
                if (a(str, file3.getName()) > 15) {
                    j.b(file3);
                }
            }
        } catch (IOException unused) {
        }
    }

    public void a(Bundle bundle) {
        try {
            String string = bundle.getString(LoggingKeys.URL_KEY);
            long j2 = bundle.getLong("req");
            long j3 = bundle.getLong("res");
            String string2 = bundle.getString("type");
            cn.jiguang.al.i iVar = new cn.jiguang.al.i(this.m);
            iVar.a(c(string));
            iVar.b(string2);
            iVar.b(j2);
            iVar.a(j3);
            iVar.c(1L);
            a(iVar);
        } catch (Throwable unused) {
        }
    }

    private void a(cn.jiguang.ai.a aVar) {
        try {
            Bundle bundle = new Bundle();
            JSONObject jSONObjectB = aVar.b();
            if (cn.jiguang.ar.a.b(this.m)) {
                bundle.putString("save_data", jSONObjectB.toString());
                cn.jiguang.a.a.a(this.m, "a12", bundle);
            } else {
                a().a(jSONObjectB.toString());
            }
        } catch (Throwable unused) {
        }
    }

    public void a(HttpRequest httpRequest, boolean z) {
        String url;
        long length;
        try {
            if (z) {
                url = httpRequest.getUrl();
                length = httpRequest.getParas().length;
            } else {
                String[] strArrSplit = httpRequest.getUrl().split(" \\?");
                String str = strArrSplit[0];
                long length2 = strArrSplit.length > 1 ? strArrSplit[1].getBytes().length : -1L;
                url = str;
                length = length2;
            }
            b(c(url), httpRequest.getType(), length);
        } catch (Throwable unused) {
        }
    }

    public void a(HttpRequest httpRequest, boolean z, HttpResponse httpResponse) {
        c(c(z ? httpRequest.getUrl() : httpRequest.getUrl().split(" \\?")[0]), httpRequest.getType(), !TextUtils.isEmpty(httpResponse.getResponseBody()) ? httpResponse.getResponseBody().getBytes().length : 0L);
    }

    public synchronized void a(final String str) {
        if (((Boolean) l.a(this.m, g.s())).booleanValue()) {
            cn.jiguang.aq.d.a("FUTURE_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.ah.c.2
                @Override // cn.jiguang.aq.b
                public void a() {
                    JSONArray jSONArray;
                    JSONObject jSONObjectOptJSONObject;
                    try {
                        synchronized (c.class) {
                            try {
                                JSONObject jSONObject = new JSONObject(str);
                                String strOptString = jSONObject.optString("moniter_type");
                                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(JThirdPlatFormInterface.KEY_EXTRA);
                                String strOptString2 = jSONObjectOptJSONObject2.optString("type");
                                String strOptString3 = jSONObjectOptJSONObject2.optString(LoggingKeys.URL_KEY);
                                long jOptLong = jSONObjectOptJSONObject2.optLong("count");
                                long jOptLong2 = jSONObjectOptJSONObject2.optLong("req");
                                long jOptLong3 = jSONObjectOptJSONObject2.optLong("res");
                                f.c("NetDataMonitorManager", "save new data:" + jSONObject);
                                c.this.a(jOptLong2, jOptLong3, jOptLong, strOptString2);
                                JSONObject jSONObjectE = c.this.e();
                                if (jSONObjectE == null || !jSONObjectE.has("data")) {
                                    jSONObjectE = new JSONObject();
                                    jSONObjectE.put("type", "sdk_moniter");
                                    jSONArray = new JSONArray();
                                } else {
                                    jSONArray = jSONObjectE.optJSONArray("data");
                                }
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= jSONArray.length()) {
                                        jSONObject.put("uuid", "");
                                        jSONObject.put("moniter_id", "");
                                        jSONArray.put(jSONObject);
                                        break;
                                    }
                                    JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(i2);
                                    if (jSONObjectOptJSONObject3 != null && TextUtils.equals(strOptString, jSONObjectOptJSONObject3.optString("moniter_type")) && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(JThirdPlatFormInterface.KEY_EXTRA)) != null) {
                                        String strOptString4 = jSONObjectOptJSONObject.optString("type");
                                        String strOptString5 = jSONObjectOptJSONObject.optString(LoggingKeys.URL_KEY);
                                        long jOptLong4 = jSONObjectOptJSONObject.optLong("req");
                                        long jOptLong5 = jSONObjectOptJSONObject.optLong("res");
                                        long jOptLong6 = jSONObjectOptJSONObject.optLong("count");
                                        if (TextUtils.equals(strOptString2, strOptString4) && TextUtils.equals(strOptString5, strOptString3)) {
                                            jSONObjectOptJSONObject.put("req", jOptLong4 + jOptLong2);
                                            jSONObjectOptJSONObject.put("res", jOptLong5 + jOptLong3);
                                            jSONObjectOptJSONObject.put("count", jOptLong6 + jOptLong);
                                            break;
                                        }
                                    }
                                    i2++;
                                }
                                jSONObjectE.put("data", jSONArray);
                                c.this.f = jSONObjectE;
                                c cVar = c.this;
                                cVar.a(cVar.m, c.this.f);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        f.i("NetDataMonitorManager", "save data failed, " + th2.getMessage());
                    }
                }
            });
        }
    }

    public void a(String str, String str2, long j2) {
        cn.jiguang.al.i iVar = new cn.jiguang.al.i(this.m);
        iVar.a(str);
        iVar.b(str2);
        iVar.a(j2);
        iVar.c(1L);
        a(iVar);
    }

    public void a(boolean z) {
        if (((Boolean) l.a(this.m, g.s())).booleanValue()) {
            if (z || this.n == null) {
                this.n = Boolean.TRUE;
                long jLongValue = ((Long) l.a(this.m, g.t())).longValue();
                if (jLongValue > 0) {
                    b = jLongValue;
                }
                long jLongValue2 = ((Long) l.a(this.m, g.u())).longValue();
                if (jLongValue2 > 0) {
                    a = jLongValue2;
                }
                long jLongValue3 = ((Long) l.a(this.m, g.v())).longValue();
                if (jLongValue3 > 0) {
                    d = jLongValue3;
                }
                long jLongValue4 = ((Long) l.a(this.m, g.w())).longValue();
                if (jLongValue4 > 0) {
                    c = jLongValue4;
                }
                f.c("NetDataMonitorManager", "use count=" + b + " net threshold=" + a);
                f.c("NetDataMonitorManager", "use conn count=" + d + " net conn threshold=" + c);
                this.f48i = ((Long) l.a(this.m, g.y())).longValue();
                this.f46g = ((Long) l.a(this.m, g.x())).longValue();
                this.f47h = ((Long) l.a(this.m, g.z())).longValue();
                this.l = ((Long) l.a(this.m, g.B())).longValue();
                this.f49j = ((Long) l.a(this.m, g.A())).longValue();
                this.f50k = ((Long) l.a(this.m, g.C())).longValue();
                f.c("NetDataMonitorManager", "init first mAllCount=" + this.f48i + " mAllReqLength=" + this.f46g + " mAllResLength=" + this.f47h);
                f.c("NetDataMonitorManager", "init first conn mAllCount=" + this.l + " mAllReqLength=" + this.f49j + " mAllResLength=" + this.f50k);
                h();
                c();
            }
        }
    }

    public boolean a(Context context) {
        StringBuilder sb;
        long j2;
        if (!((Boolean) l.a(this.m, g.s())).booleanValue()) {
            return true;
        }
        h();
        if (this.f48i > b) {
            sb = new StringBuilder();
            sb.append("business count is more than count: ");
            j2 = b;
        } else {
            if (this.f47h + this.f46g <= a) {
                return true;
            }
            sb = new StringBuilder();
            sb.append("business data length is more than data threshold: ");
            j2 = a;
        }
        sb.append(j2);
        sb.append(",so sdk limit");
        f.i("NetDataMonitorManager", sb.toString());
        return false;
    }
}
