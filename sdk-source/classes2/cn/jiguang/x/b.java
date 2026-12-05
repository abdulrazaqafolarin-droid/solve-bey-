package cn.jiguang.x;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.jiguang.ar.u;
import cn.jiguang.ar.w;
import cn.jiguang.internal.JConstants;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b implements Callable<cn.jiguang.ac.a> {
    private final k a;
    private final p b;
    private final f c;
    private final h d;

    public b(k kVar, p pVar, f fVar, h hVar) {
        this.b = pVar;
        this.a = kVar;
        this.c = fVar;
        this.d = hVar;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public cn.jiguang.ac.a call() {
        try {
            if (this.c == null) {
                return null;
            }
            return a(this.c.a(this.a.b()));
        } catch (Throwable th) {
            String str = "run e:" + th;
            cn.jiguang.r.f.i("ConnTask", str);
            c.b.a(this.a.a, 1408, "连接某个ip 未知异常: " + str);
            return null;
        }
    }

    public cn.jiguang.ac.a a(g gVar) {
        cn.jiguang.ac.a cVar;
        if (this.b.a()) {
            return null;
        }
        h hVar = this.d;
        if (hVar == null || hVar.a) {
            this.b.a(new cn.jiguang.z.f(-991, null));
            return null;
        }
        if (gVar == null) {
            return null;
        }
        if (!TextUtils.isEmpty(cn.jiguang.w.a.n)) {
            String str = cn.jiguang.w.a.n;
            gVar.a = str;
            gVar.c = InetAddress.getByName(str);
        }
        int i2 = cn.jiguang.w.a.o;
        if (i2 > 0) {
            gVar.b = i2;
        }
        cn.jiguang.r.f.d("ConnTask", "Open connection with ip=" + gVar.c + ", port:" + gVar.b);
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (c.f(this.a.a)) {
            cn.jiguang.r.f.d("ConnTask", "start connect ssl socket");
            cVar = new cn.jiguang.ac.b(8128, 20);
        } else {
            cVar = new cn.jiguang.ac.c(8128, 20);
        }
        String strA = cn.jiguang.ah.d.a().a(gVar.a, gVar.b, cVar.f16g);
        long jA = cn.jiguang.ah.e.a(JConstants.getAppContext(), 1);
        int iA = cVar.a(gVar.a, gVar.b);
        Context appContext = JConstants.getAppContext();
        if (iA == 0) {
            cn.jiguang.ah.e.a(appContext, 1, jA);
        } else {
            cn.jiguang.ah.e.a(appContext, 1, jA, iA, "");
        }
        if (this.b.a()) {
            w.a(cVar);
            cn.jiguang.ah.d.a().d(strA, -991);
            return null;
        }
        if (this.d.a) {
            this.b.a(new cn.jiguang.z.f(-991, null));
            w.a(cVar);
            cn.jiguang.ah.d.a().d(strA, -991);
            return null;
        }
        cn.jiguang.ah.d.a().d(strA, iA);
        if (iA == 0) {
            cn.jiguang.e.l.a(this.a.a, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.c((gVar.c instanceof Inet4Address) || u.g(gVar.a)).a(gVar.toString())});
            cn.jiguang.r.f.g("ConnTask", "Succeed to open connection - ip:" + gVar.c + ", port:" + gVar.b);
            this.b.a(cVar);
            e.a(this.a.a, gVar, 1, 0L);
            return cVar;
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        this.a.a(2, gVar.a, gVar.b, cn.jiguang.d.b.b(this.a.a), jUptimeMillis2, iA);
        String str2 = "Failed(" + iA + ") to open connection - ip:" + gVar.c + ", port:" + gVar.b + ", cost:" + jUptimeMillis2;
        cn.jiguang.r.f.f("ConnTask", str2);
        e.a(this.a.a, gVar, -1, jUptimeMillis2);
        w.a(cVar);
        c.b.a(this.a.a, 1407, "连接某个ip失败: " + str2);
        return null;
    }
}
