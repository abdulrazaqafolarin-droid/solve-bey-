package cn.jiguang.q;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.ar.s;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.LinkedList;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class j {
    private static final String a;
    private static final String b;
    private static String c;
    private static Integer d;
    private static a e;
    private static a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final LinkedList<String> f257g;

    public static class a {
        public final int a;
        public final String b;
        public final String c;
        public final String d;
        public final String e;
        public final String f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f258g;

        public a(int i2, String str, String str2, String str3, String str4, String str5, String str6) {
            this.a = i2;
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = str5;
            this.f258g = str6;
        }

        public boolean a() {
            return (TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.c)) ? false : true;
        }

        public boolean b() {
            return (TextUtils.isEmpty(this.d) || TextUtils.isEmpty(this.e)) ? false : true;
        }

        public boolean c() {
            return a() && b();
        }

        public boolean d() {
            return (TextUtils.isEmpty(this.f) || TextUtils.isEmpty(this.f258g)) ? false : true;
        }
    }

    static {
        String strB = cn.jiguang.ar.k.b(new byte[]{72, 109, 124, 102, 98, 10, 15, 54, 123, 101, 125, 83, 69, 107, 124, 56, 123, 64, 85, 106, 96, 56, 114, 94});
        a = strB;
        String strB2 = cn.jiguang.ar.k.b(new byte[]{88, 84, 109, 120, 101, 43, 31, 15, 106, 123, 122, 114, 85, 82, 109, 37, 127, 97, 70, 22, 55, 98, 102, 100, 67, 72, 55, 107, 120});
        b = strB2;
        LinkedList<String> linkedList = new LinkedList<>();
        f257g = linkedList;
        linkedList.add(strB);
        linkedList.add(strB2);
    }

    public static a a(boolean z) {
        c(2);
        a aVar = e;
        if (aVar == null) {
            return null;
        }
        if (z) {
            if (!aVar.a()) {
                return null;
            }
        } else if (!aVar.b()) {
            return null;
        }
        return e;
    }

    public static int b() {
        d();
        Integer num = d;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static a c() {
        c(3);
        a aVar = f;
        if (aVar == null || !aVar.d()) {
            return null;
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String e(int i2) {
        if (i2 == 1) {
            return "ccp.catch.ssl";
        }
        if (i2 == 2) {
            return "ccp.catch.report";
        }
        return i2 == 3 ? "ccp.catch.conn" : "ccp.catch.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String f(Context context, int i2) {
        try {
            String strA = cn.jiguang.q.a.a(context);
            if (TextUtils.isEmpty(strA)) {
                cn.jiguang.r.f.i("JSslCertUpdateManager", "appKey is empty, return");
                return null;
            }
            for (String str : f257g) {
                if (TextUtils.isEmpty(str)) {
                    cn.jiguang.r.f.i("JSslCertUpdateManager", "url is empty, return it");
                } else {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("appkey", strA);
                    jSONObject.put("sdkver", cn.jiguang.a.a.c);
                    jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, 0);
                    jSONObject.put("type", i2);
                    cn.jiguang.t.h hVarA = cn.jiguang.t.c.a(str, jSONObject.toString(), context, true, 3, 2);
                    cn.jiguang.r.f.c("JSslCertUpdateManager", "update cert code[" + hVarA.a() + "] from url=" + str + "\n body=" + hVarA.b());
                    if (hVarA.a() == 0) {
                        String strB = hVarA.b();
                        if (!TextUtils.isEmpty(strB)) {
                            if (new JSONObject(strB).optInt(JThirdPlatFormInterface.KEY_CODE) != 200) {
                                return null;
                            }
                            return strB;
                        }
                    } else {
                        continue;
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JSslCertUpdateManager", "request crt failed, " + th.getMessage());
        }
    }

    public static String a() {
        d();
        return !TextUtils.isEmpty(c) ? c : "";
    }

    private static int b(int i2) {
        a aVar;
        a aVar2;
        c(i2);
        if (i2 == 2 && (aVar2 = e) != null) {
            return aVar2.a;
        }
        if (i2 != 3 || (aVar = f) == null) {
            return 0;
        }
        return aVar.a;
    }

    private static void c(int i2) {
        if (i2 != 2 || e == null) {
            if (i2 != 3 || f == null) {
                synchronized (j.class) {
                    JSONObject jSONObjectA = cn.jiguang.ar.j.a(e(i2));
                    if (jSONObjectA != null && !JsonUtils.EMPTY_JSON.equals(jSONObjectA.toString())) {
                        String strOptString = jSONObjectA.optString("cert", "");
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        b(i2, jSONObjectA.optInt("ver", 0), s.b(strOptString, cn.jiguang.a.a.f4j));
                    }
                }
            }
        }
    }

    private static void d() {
        if (d == null && TextUtils.isEmpty(c)) {
            synchronized (j.class) {
                try {
                    cn.jiguang.ar.d.a(null);
                    JSONObject jSONObjectA = cn.jiguang.ar.j.a(e(1));
                    if (jSONObjectA == null || JsonUtils.EMPTY_JSON.equals(jSONObjectA.toString())) {
                        jSONObjectA = cn.jiguang.ar.j.a("ccp.catch.");
                    }
                    if (jSONObjectA != null && !JsonUtils.EMPTY_JSON.equals(jSONObjectA.toString())) {
                        String strOptString = jSONObjectA.optString("cert", "");
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        b(1, jSONObjectA.optInt("ver", 0), s.b(strOptString, cn.jiguang.a.a.f4j));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static boolean e(Context context, int i2) {
        if (!((Boolean) cn.jiguang.e.l.a(context, cn.jiguang.e.g.n())).booleanValue()) {
            cn.jiguang.r.f.c("JSslCertUpdateManager", "not use tcp ssl, so need not update cert.");
            return false;
        }
        int iB = b();
        if (iB >= i2) {
            cn.jiguang.r.f.c("JSslCertUpdateManager", "it need not update cert, l_cert_ver: " + iB + ", new_cert_ver: " + i2);
            return false;
        }
        cn.jiguang.x.c.a(false);
        synchronized (j.class) {
            d(1);
            cn.jiguang.ar.j.d(e(1));
            cn.jiguang.ar.j.d("ccp.catch.");
            cn.jiguang.r.f.c("JSslCertUpdateManager", "should update, clear cert");
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(int i2, int i3) {
        if (i2 == 1) {
            cn.jiguang.ao.a.a().a(i3);
        }
    }

    public static void c(Context context, int i2) {
        b(context, i2, 3);
    }

    private static void d(int i2) {
        if (i2 == 1) {
            c = null;
            d = null;
        } else if (i2 == 2) {
            e = null;
        } else if (i2 == 3) {
            f = null;
        }
    }

    public static void b(Context context, int i2) {
        b(context, i2, 2);
    }

    public static void a(Context context, int i2) {
        b(context, i2, 1);
    }

    private static void b(final Context context, int i2, final int i3) {
        if (a(context, i2, i3)) {
            cn.jiguang.aq.d.a("FUTURE_TASK", new cn.jiguang.aq.b("JSslCertUpdateManager") { // from class: cn.jiguang.q.j.1
                @Override // cn.jiguang.aq.b
                public void a() {
                    try {
                        String strF = j.f(context, i3);
                        if (TextUtils.isEmpty(strF)) {
                            j.b(i3, 15);
                            return;
                        }
                        synchronized (j.class) {
                            try {
                                JSONObject jSONObject = new JSONObject(strF);
                                int iOptInt = jSONObject.optInt("ver", 0);
                                String strOptString = jSONObject.optString("cert", "");
                                if (TextUtils.isEmpty(strOptString)) {
                                    j.b(i3, 19);
                                    return;
                                }
                                if (j.b(i3, iOptInt, s.b(strOptString, cn.jiguang.a.a.f4j))) {
                                    boolean zA = cn.jiguang.ar.j.a(j.e(i3), jSONObject);
                                    j.b(i3, zA ? 18 : 17);
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("update cert status: ");
                                    sb.append(zA ? "succeed" : "failed");
                                    sb.append(", type: ");
                                    sb.append(i3);
                                    cn.jiguang.r.f.c("JSslCertUpdateManager", sb.toString());
                                } else {
                                    j.b(i3, 17);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        j.b(i3, 16);
                        cn.jiguang.r.f.i("JSslCertUpdateManager", "checkCrtUpdate failed, type: " + i3 + ", " + th2.getMessage());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(int i2, int i3, String str) {
        if (!TextUtils.isEmpty(str) && i3 > 0) {
            if (i2 == 1) {
                c = str;
                d = Integer.valueOf(i3);
                return true;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                a aVar = new a(i3, jSONObject.optString("tcp_ecc", ""), jSONObject.optString("tcp_rsa", ""), jSONObject.optString("http_ecc", ""), jSONObject.optString("http_rsa", ""), jSONObject.optString("conn_ecc", ""), jSONObject.optString("conn_rsa", ""));
                if (i2 == 2 && aVar.c()) {
                    e = aVar;
                    return true;
                }
                if (i2 == 3 && aVar.d()) {
                    f = aVar;
                    return true;
                }
            } catch (Throwable th) {
                cn.jiguang.r.f.i("JSslCertUpdateManager", "parse cert content failed, type: " + i2 + ", " + th.getMessage());
            }
        }
        return false;
    }

    private static boolean a(Context context, int i2, int i3) {
        if (i2 <= 0) {
            return false;
        }
        if (i3 == 1) {
            return e(context, i2);
        }
        int iB = b(i3);
        if (iB < i2) {
            synchronized (j.class) {
                d(i3);
                cn.jiguang.ar.j.d(e(i3));
                cn.jiguang.r.f.c("JSslCertUpdateManager", "should update, clear cert, type: " + i3);
            }
            return true;
        }
        cn.jiguang.r.f.c("JSslCertUpdateManager", "it need not update cert, type: " + i3 + ", l_cert_ver: " + iB + ", new_cert_ver: " + i2);
        return false;
    }
}
