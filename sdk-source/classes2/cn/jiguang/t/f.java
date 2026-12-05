package cn.jiguang.t;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.ar.k;
import cn.jiguang.ar.n;
import cn.jiguang.ar.v;
import cn.jiguang.ar.w;
import cn.jiguang.e.l;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.LinkedHashSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class f {
    private static a a;
    private static volatile FutureTask<?> b;
    private static final Object c = new Object();
    private static final LinkedHashSet<String> d;
    private static final String e;
    private static final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final LinkedHashSet<String> f261g;

    public static class a extends cn.jiguang.aq.b {
        private final Context a;

        private a(Context context) {
            this.a = context;
            this.f60h = "SisTask";
        }

        @Override // cn.jiguang.aq.b
        public void a() {
            try {
                String strC = f.c(this.a);
                LinkedHashSet linkedHashSetD = f.d(this.a);
                linkedHashSetD.addAll(f.a());
                LinkedHashSet<String> linkedHashSetA = w.a(this.a, (LinkedHashSet<String>) linkedHashSetD);
                cn.jiguang.r.f.c("ReportSis", "sis urls=" + linkedHashSetA.toString() + " post json=" + strC);
                if (!n.a()) {
                    cn.jiguang.r.f.i("ReportSis", "give up sis, because network is not connected");
                    return;
                }
                for (String str : linkedHashSetA) {
                    if (!TextUtils.isEmpty(str)) {
                        if (Build.VERSION.SDK_INT >= 28 && !str.startsWith(cn.jiguang.h.c.a.d)) {
                            cn.jiguang.r.f.i("ReportSis", "won't use http at device since 28");
                        } else if (f.b(this.a, str, strC)) {
                            return;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    static {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        d = linkedHashSet;
        String strB = k.b(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 68, 83, 112, 123, 56, 123, 64, 85, 106, 96, 56, 114, 94});
        e = strB;
        String strB2 = k.b(new byte[]{96, 98, 101, 64, 83, 35, 39, 57, 101, 67, 73, 106, 37, 127, 97, 70, 22, 55, 98, 102, 100, 67, 72, 55, 107, 120});
        f = strB2;
        linkedHashSet.add(strB);
        linkedHashSet.add(strB2);
        f261g = new LinkedHashSet<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(Context context) {
        double d2;
        JSONObject jSONObject = new JSONObject();
        try {
            String strE = cn.jiguang.d.a.e(context);
            long jF = cn.jiguang.d.a.f(context);
            int iB = n.b(context);
            String strA = v.a(context, false);
            jSONObject.put("type", iB);
            jSONObject.put("appkey", strE);
            jSONObject.put("sdkver", cn.jiguang.a.a.c);
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, 0);
            long j2 = 0;
            if (jF != 0) {
                jSONObject.put("uid", jF);
            }
            if (strA != null) {
                jSONObject.put("opera", strA);
            }
            Object objA = cn.jiguang.i.a.a(context, "get_loc_info", null);
            double d3 = 200.0d;
            if (objA instanceof Bundle) {
                try {
                    Bundle bundle = (Bundle) objA;
                    double d4 = bundle.getDouble("lat");
                    try {
                        d3 = bundle.getDouble("lot");
                        j2 = bundle.getLong("time");
                    } catch (Throwable unused) {
                    }
                    double d5 = d3;
                    d3 = d4;
                    d2 = d5;
                } catch (Throwable unused2) {
                    d2 = 200.0d;
                }
            } else {
                d2 = 200.0d;
            }
            if (d3 > -90.0d && d3 < 90.0d && d2 > -180.0d && d2 < 180.0d) {
                jSONObject.put("lat", d3);
                jSONObject.put("lng", d2);
                jSONObject.put("time", j2);
            }
        } catch (Throwable unused3) {
        }
        return jSONObject.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static LinkedHashSet<String> d(Context context) {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        String str = (String) l.a(context, cn.jiguang.e.g.ai());
        if (TextUtils.isEmpty(str)) {
            return linkedHashSet;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                linkedHashSet.add(jSONArray.optString(i2));
            }
        } catch (JSONException unused) {
        }
        return linkedHashSet;
    }

    public static LinkedHashSet<String> a() {
        if (JConstants.isTestEnv()) {
            LinkedHashSet<String> linkedHashSet = f261g;
            if (!linkedHashSet.isEmpty()) {
                return linkedHashSet;
            }
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Context context, String str, String str2) {
        h hVarA = c.a(str, str2, context, true, 3, 2);
        cn.jiguang.r.f.c("ReportSis", "report sis code[" + hVarA.a() + "] from url=" + str + "\n body=" + hVarA.b());
        if (hVarA.a() != 0) {
            return false;
        }
        String strB = hVarA.b();
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        try {
            cn.jiguang.t.a.b().a(context, new JSONObject(strB).getJSONObject("ret"));
            return true;
        } catch (Throwable th) {
            cn.jiguang.r.f.i("ReportSis", "getUrls e:" + th);
            return false;
        }
    }

    public static void a(Context context, boolean z) {
        String str;
        StringBuilder sb;
        if (a == null) {
            a = new a(context);
        }
        if (b == null || b.isCancelled() || b.isDone()) {
            synchronized (c) {
                if (b == null || b.isCancelled() || b.isDone()) {
                    try {
                        b = new FutureTask<>(a, null);
                        cn.jiguang.aq.d.a("FUTURE_TASK", b);
                    } catch (Throwable th) {
                        cn.jiguang.r.f.i("ReportSis", "new sis task e:" + th);
                    }
                }
            }
        }
        if (z) {
            try {
                b.get(10L, TimeUnit.SECONDS);
            } catch (InterruptedException e2) {
                e = e2;
                str = "ReportSis";
                sb = new StringBuilder();
                sb.append("sis task e:");
                sb.append(e);
                cn.jiguang.r.f.i(str, sb.toString());
            } catch (ExecutionException e3) {
                e = e3;
                str = "ReportSis";
                sb = new StringBuilder();
                sb.append("sis task e:");
                sb.append(e);
                cn.jiguang.r.f.i(str, sb.toString());
            } catch (TimeoutException e4) {
                e = e4;
                str = "ReportSis";
                sb = new StringBuilder();
                sb.append("sis task e:");
                sb.append(e);
                cn.jiguang.r.f.i(str, sb.toString());
            } catch (Throwable th2) {
                e = th2;
                str = "ReportSis";
                sb = new StringBuilder();
                sb.append("sis task e:");
                sb.append(e);
                cn.jiguang.r.f.i(str, sb.toString());
            }
        }
    }
}
