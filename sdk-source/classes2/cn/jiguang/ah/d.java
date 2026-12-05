package cn.jiguang.ah;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.al.f;
import cn.jiguang.al.g;
import cn.jiguang.al.h;
import cn.jiguang.al.j;
import cn.jiguang.e.l;
import cn.jiguang.net.HttpRequest;
import cn.jiguang.net.HttpResponse;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    private ConcurrentHashMap<String, cn.jiguang.ai.a> a;
    private AtomicBoolean b;
    private Context c;
    private boolean d;
    private String e;

    public static final class a {
        private static final d a = new d();
    }

    private d() {
        this.b = new AtomicBoolean(false);
        this.e = "netmt.catch";
    }

    public static d a() {
        return a.a;
    }

    public String c(String str, int i2, int i3) {
        String strC = "";
        if (!this.b.get()) {
            return "";
        }
        try {
            f fVar = new f(this.c);
            fVar.a(str, i2, i3 + "");
            strC = fVar.c();
            this.a.put(strC, fVar);
            return strC;
        } catch (Throwable th) {
            cn.jiguang.r.f.c("NetMoniterManager", "tcpLoginStart wrong:" + th.getMessage());
            return strC;
        }
    }

    public String d(String str, int i2, int i3) {
        String strC = "";
        if (!this.b.get()) {
            return "";
        }
        try {
            h hVar = new h(this.c);
            hVar.a(str, i2, i3 + "");
            strC = hVar.c();
            this.a.put(strC, hVar);
            return strC;
        } catch (Throwable th) {
            cn.jiguang.r.f.c("NetMoniterManager", "tcpReportStart wrong:" + th.getMessage());
            return strC;
        }
    }

    public void e(String str, int i2) {
        cn.jiguang.ai.a aVarRemove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (aVarRemove = this.a.remove(str)) == null || !(aVarRemove instanceof g)) {
                    return;
                }
                ((g) aVarRemove).a(i2);
                a(aVarRemove);
            } catch (Throwable th) {
                cn.jiguang.r.f.c("NetMoniterManager", "tcpRegisterEnd wrong:" + th.getMessage());
            }
        }
    }

    public void f(String str, int i2) {
        cn.jiguang.ai.a aVarRemove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (aVarRemove = this.a.remove(str)) == null || !(aVarRemove instanceof f)) {
                    return;
                }
                ((f) aVarRemove).a(i2);
                a(aVarRemove);
            } catch (Throwable th) {
                cn.jiguang.r.f.c("NetMoniterManager", "tcpLoginEnd wrong:" + th.getMessage());
            }
        }
    }

    public void g(String str, int i2) {
        cn.jiguang.ai.a aVarRemove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (aVarRemove = this.a.remove(str)) == null || !(aVarRemove instanceof h)) {
                    return;
                }
                ((h) aVarRemove).a(i2);
                a(aVarRemove);
            } catch (Throwable th) {
                cn.jiguang.r.f.c("NetMoniterManager", "tcpReportEnd wrong:" + th.getMessage());
            }
        }
    }

    public String a(Context context, HttpRequest httpRequest, boolean z) {
        String strC = "";
        try {
            if (!b(context)) {
                return "";
            }
            j jVar = new j(this.c);
            jVar.a(httpRequest, z);
            strC = jVar.c();
            this.a.put(strC, jVar);
            return strC;
        } catch (Throwable th) {
            cn.jiguang.r.f.c("NetMoniterManager", "httpStart wrong:" + th.getMessage());
            return strC;
        }
    }

    public String b(String str, int i2) {
        String strC = "";
        if (!this.b.get()) {
            return "";
        }
        try {
            cn.jiguang.al.c cVar = new cn.jiguang.al.c(this.c);
            cVar.a(str, i2);
            strC = cVar.c();
            this.a.put(strC, cVar);
            return strC;
        } catch (Throwable th) {
            cn.jiguang.r.f.c("NetMoniterManager", "sisStart wrong:" + th.getMessage());
            return strC;
        }
    }

    public void c(String str, int i2) {
        cn.jiguang.ai.a aVarRemove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (aVarRemove = this.a.remove(str)) == null || !(aVarRemove instanceof cn.jiguang.al.c)) {
                    return;
                }
                ((cn.jiguang.al.c) aVarRemove).a(i2);
                a(aVarRemove);
            } catch (Throwable th) {
                cn.jiguang.r.f.c("NetMoniterManager", "sisEnd wrong:" + th.getMessage());
            }
        }
    }

    public void d(String str, int i2) {
        cn.jiguang.ai.a aVarRemove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (aVarRemove = this.a.remove(str)) == null || !(aVarRemove instanceof cn.jiguang.al.d)) {
                    return;
                }
                ((cn.jiguang.al.d) aVarRemove).a(i2);
                a(aVarRemove);
            } catch (Throwable th) {
                cn.jiguang.r.f.c("NetMoniterManager", "tcpConnEnd wrong:" + th.getMessage());
            }
        }
    }

    public String b(String str, int i2, int i3) {
        String strC = "";
        if (!this.b.get()) {
            return "";
        }
        try {
            g gVar = new g(this.c);
            gVar.a(str, i2, i3 + "");
            strC = gVar.c();
            this.a.put(strC, gVar);
            return strC;
        } catch (Throwable th) {
            cn.jiguang.r.f.c("NetMoniterManager", "tcpRegisterStart wrong:" + th.getMessage());
            return strC;
        }
    }

    public String a(String str) {
        String strC = "";
        if (!this.b.get()) {
            return "";
        }
        try {
            cn.jiguang.al.a aVar = new cn.jiguang.al.a(this.c);
            aVar.a(str);
            strC = aVar.c();
            this.a.put(strC, aVar);
            return strC;
        } catch (Throwable th) {
            cn.jiguang.r.f.c("NetMoniterManager", "dnsStart wrong:" + th.getMessage());
            return strC;
        }
    }

    public void b() {
        if (this.b.get()) {
            cn.jiguang.aq.d.a("FUTURE_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.ah.d.2
                @Override // cn.jiguang.aq.b
                public void a() {
                    try {
                        synchronized (d.class) {
                            try {
                                JSONObject jSONObjectA = cn.jiguang.ar.j.a(d.this.e);
                                if (jSONObjectA != null && jSONObjectA.has("data")) {
                                    cn.jiguang.r.f.c("NetMoniterManager", "start report moniter data");
                                    cn.jiguang.v.b.a(d.this.c, jSONObjectA, "sdk_moniter");
                                    cn.jiguang.ar.j.d(d.this.e);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        cn.jiguang.r.f.i("NetMoniterManager", "save data error:" + th2.getMessage());
                    }
                }
            });
        }
    }

    private boolean b(Context context) {
        a(context);
        return this.b.get();
    }

    public String a(String str, int i2, int i3) {
        String strC = "";
        if (!this.b.get()) {
            return "";
        }
        try {
            cn.jiguang.al.d dVar = new cn.jiguang.al.d(this.c);
            dVar.a(str, i2, i3 + "");
            strC = dVar.c();
            this.a.put(strC, dVar);
            return strC;
        } catch (Throwable th) {
            cn.jiguang.r.f.c("NetMoniterManager", "tcpConnStart wrong:" + th.getMessage());
            return strC;
        }
    }

    public String a(String str, int i2, int i3, int i4) {
        if (this.b.get()) {
            try {
                cn.jiguang.al.e eVar = new cn.jiguang.al.e(this.c);
                eVar.a(str, i2, i3 + "", i4);
                a(eVar);
            } catch (Throwable th) {
                cn.jiguang.r.f.c("NetMoniterManager", "tcpDisconnect wrong:" + th.getMessage());
            }
        }
        return "";
    }

    public void a(Context context) {
        if (this.d) {
            return;
        }
        this.c = context.getApplicationContext();
        this.b.set(((Boolean) l.a(context, cn.jiguang.e.g.aS())).booleanValue());
        try {
            String strReplace = cn.jiguang.ar.a.a(this.c).replace(this.c.getPackageName(), "");
            if (!TextUtils.isEmpty(strReplace)) {
                if (strReplace.startsWith(":")) {
                    strReplace = strReplace.substring(1);
                }
                if (!this.e.contains(strReplace)) {
                    this.e = "netmt." + strReplace;
                }
            }
        } catch (Throwable unused) {
        }
        cn.jiguang.r.f.c("NetMoniterManager", "init DATAPATH :" + this.e);
        cn.jiguang.r.f.c("NetMoniterManager", "init state :" + this.b.get());
        if (this.b.get()) {
            this.a = new ConcurrentHashMap<>();
        } else {
            cn.jiguang.ar.j.d(this.e);
        }
        this.d = true;
    }

    public void a(Context context, String str, HttpResponse httpResponse) {
        cn.jiguang.ai.a aVarRemove;
        try {
            if (!b(context) || TextUtils.isEmpty(str) || (aVarRemove = this.a.remove(str)) == null || !(aVarRemove instanceof j)) {
                return;
            }
            ((j) aVarRemove).a(httpResponse);
            a(aVarRemove);
        } catch (Throwable th) {
            cn.jiguang.r.f.c("NetMoniterManager", "httpEnd wrong:" + th.getMessage());
        }
    }

    public void a(Context context, boolean z) {
        a(context);
        synchronized (d.class) {
            try {
                if (this.b.get() != z) {
                    this.b.set(z);
                    l.a(this.c, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aS().a(Boolean.valueOf(z))});
                    cn.jiguang.r.f.c("NetMoniterManager", "change state :" + this.b.get());
                    if (this.b.get()) {
                        this.a = new ConcurrentHashMap<>();
                    } else {
                        this.a = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(final cn.jiguang.ai.a aVar) {
        cn.jiguang.aq.d.a("FUTURE_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.ah.d.1
            @Override // cn.jiguang.aq.b
            public void a() {
                JSONArray jSONArray;
                try {
                    synchronized (d.class) {
                        try {
                            JSONObject jSONObjectB = aVar.b();
                            cn.jiguang.r.f.c("NetMoniterManager", "save moniter data:" + jSONObjectB);
                            JSONObject jSONObjectA = cn.jiguang.ar.j.a(d.this.e);
                            if (jSONObjectA == null || !jSONObjectA.has("data")) {
                                jSONObjectA = new JSONObject();
                                jSONObjectA.put("type", "sdk_moniter");
                                jSONArray = new JSONArray();
                            } else {
                                jSONArray = jSONObjectA.optJSONArray("data");
                            }
                            jSONArray.put(jSONObjectB);
                            jSONObjectA.put("data", jSONArray);
                            cn.jiguang.ar.j.a(d.this.e, jSONObjectA);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    cn.jiguang.r.f.i("NetMoniterManager", "save data error:" + th2.getMessage());
                }
            }
        });
    }

    public void a(String str, int i2) {
        cn.jiguang.ai.a aVarRemove;
        if (this.b.get()) {
            try {
                if (TextUtils.isEmpty(str) || (aVarRemove = this.a.remove(str)) == null || !(aVarRemove instanceof cn.jiguang.al.a)) {
                    return;
                }
                ((cn.jiguang.al.a) aVarRemove).a(i2);
                a(aVarRemove);
            } catch (Throwable th) {
                cn.jiguang.r.f.c("NetMoniterManager", "dnsEnd wrong:" + th.getMessage());
            }
        }
    }
}
