package cn.jiguang.x;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import androidx.media3.extractor.AacUtil;
import cn.jiguang.ar.w;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class j {
    private k b;
    private h c;
    private o f;
    private LinkedHashSet<g> a = new LinkedHashSet<>();
    private p d = new p(5, DefaultBandwidthMeter.DEFAULT_SLIDING_WINDOW_MAX_WEIGHT, null, "ssn");
    private f e = new f();

    public j(k kVar) {
        this.b = kVar;
    }

    private void b() {
        boolean zD = cn.jiguang.ar.b.d(this.b.a);
        g gVarA = g.a((String) cn.jiguang.e.l.a(this.b.a, cn.jiguang.e.g.c(!zD)));
        StringBuilder sb = new StringBuilder();
        sb.append("connect: use last good");
        sb.append(zD ? "v6" : "v4");
        sb.append(" address=");
        sb.append(gVarA);
        cn.jiguang.r.f.c("SisConn", sb.toString());
        if (a(gVarA)) {
            return;
        }
        g gVarA2 = g.a((String) cn.jiguang.e.l.a(this.b.a, cn.jiguang.e.g.c(zD)));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("connect: use last good");
        sb2.append(zD ? "v4" : "v6");
        sb2.append(" address=");
        sb2.append(gVarA2);
        cn.jiguang.r.f.c("SisConn", sb2.toString());
        if (a(gVarA2)) {
            return;
        }
        LinkedHashSet<g> linkedHashSetC = c();
        if (linkedHashSetC != null) {
            linkedHashSetC.removeAll(this.a);
        }
        LinkedList linkedListA = w.a(linkedHashSetC);
        cn.jiguang.r.f.c("SisConn", "connect: use defaultConn=" + linkedListA);
        Iterator it = linkedListA.iterator();
        while (it.hasNext()) {
            if (a((g) it.next())) {
                return;
            }
        }
        LinkedHashSet<g> linkedHashSetA = cn.jiguang.y.l.a().a(cn.jiguang.w.a.b(this.b.a), 10000L);
        linkedListA.clear();
        if (linkedHashSetA != null) {
            linkedHashSetA.removeAll(this.a);
            linkedListA = w.a(linkedHashSetA);
        }
        cn.jiguang.r.f.c("SisConn", "connect: use srv address" + linkedListA);
        Iterator it2 = linkedListA.iterator();
        while (it2.hasNext() && !a((g) it2.next())) {
        }
    }

    private LinkedHashSet<g> c() {
        LinkedList linkedListA;
        try {
            String strA = cn.jiguang.w.a.a(this.b.a);
            cn.jiguang.r.f.c("SisConn", "load Default Conn, from host=" + strA);
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            cn.jiguang.aa.b bVarA = cn.jiguang.aa.b.a();
            k kVar = this.b;
            InetAddress[] inetAddressArrB = bVarA.b(kVar.a, strA, 3000L, kVar.a());
            if (inetAddressArrB != null && inetAddressArrB.length != 0 && (linkedListA = w.a((Collection) Arrays.asList(inetAddressArrB))) != null && !linkedListA.isEmpty()) {
                String hostAddress = ((InetAddress) linkedListA.get(0)).getHostAddress();
                LinkedHashSet<g> linkedHashSet = new LinkedHashSet<>();
                linkedHashSet.add(new g(hostAddress, AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND));
                linkedHashSet.add(new g(hostAddress, 7002));
                linkedHashSet.add(new g(hostAddress, 7003));
                linkedHashSet.add(new g(hostAddress, 7004));
                linkedHashSet.add(new g(hostAddress, 7005));
                linkedHashSet.add(new g(hostAddress, 7006));
                linkedHashSet.add(new g(hostAddress, 7007));
                linkedHashSet.add(new g(hostAddress, 7008));
                linkedHashSet.add(new g(hostAddress, 7009));
                return linkedHashSet;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public cn.jiguang.ac.a a(h hVar) throws Exception {
        LinkedHashSet<g> linkedHashSet;
        this.c = hVar;
        cn.jiguang.r.f.e("SisConn", "start sisAndConnect...");
        this.e = new f();
        long jUptimeMillis = SystemClock.uptimeMillis() + 12000;
        boolean zF = c.f(this.b.a);
        LinkedHashSet<g> linkedHashSetC = g.c((String) cn.jiguang.e.l.a(this.b.a, zF ? cn.jiguang.e.g.aD() : cn.jiguang.e.g.aC()));
        boolean z = (linkedHashSetC == null || linkedHashSetC.isEmpty()) ? false : true;
        boolean zA = a();
        if (z && zA) {
            a(linkedHashSetC);
        }
        l lVarA = this.b.a(12000L);
        if (lVarA != null) {
            linkedHashSet = zF ? lVarA.b : lVarA.a;
        } else {
            linkedHashSet = null;
        }
        if (linkedHashSet != null && !linkedHashSet.isEmpty()) {
            this.b.a(lVarA.f280g);
            a(linkedHashSet, jUptimeMillis);
        } else if (z && !zA) {
            a(linkedHashSetC);
        }
        b();
        cn.jiguang.r.f.c("SisConn", "wait final result...");
        Object objA = this.d.a(60000L);
        this.d.a(false);
        if (objA instanceof cn.jiguang.ac.a) {
            StringBuilder sb = new StringBuilder();
            sb.append("connect succeed connResult hostName=");
            cn.jiguang.ac.a aVar = (cn.jiguang.ac.a) objA;
            sb.append(aVar.f17h);
            sb.append(" port=");
            sb.append(aVar.f18i);
            cn.jiguang.r.f.e("SisConn", sb.toString());
            return aVar;
        }
        if (objA instanceof Exception) {
            cn.jiguang.r.f.e("SisConn", "all sis and connect failed, e:" + objA);
            c.b.a(this.b.a, 1402, "Exception: " + objA);
            throw ((Exception) objA);
        }
        cn.jiguang.r.f.k("SisConn", "all sis and connect failed:" + objA);
        c.b.a(this.b.a, 1403, "ERR_UNKNOWN: " + objA);
        throw new cn.jiguang.z.f(1, null);
    }

    private void a(LinkedHashSet<g> linkedHashSet) {
        linkedHashSet.removeAll(this.a);
        if (linkedHashSet.isEmpty()) {
            c.b.a(this.b.a, 1405, "没有可用的 IP 地址进行连接-旧");
            return;
        }
        LinkedHashSet<g> linkedHashSetA = e.a(this.b.a, linkedHashSet, 0L);
        cn.jiguang.r.f.c("SisConn", "connect: last good sis info" + linkedHashSetA);
        Iterator<g> it = linkedHashSetA.iterator();
        while (it.hasNext() && !a(it.next())) {
        }
    }

    private void a(LinkedHashSet<g> linkedHashSet, long j2) {
        InetAddress[] inetAddressArrB;
        this.e.a();
        this.d.b();
        linkedHashSet.removeAll(this.a);
        LinkedHashSet<g> linkedHashSetA = e.a(this.b.a, linkedHashSet, System.currentTimeMillis());
        cn.jiguang.r.f.c("SisConn", "connect: new sis info=" + linkedHashSetA);
        if (linkedHashSetA.isEmpty()) {
            c.b.a(this.b.a, 1406, "没有可用的 IP 地址进行连接-新");
            return;
        }
        for (g gVar : linkedHashSetA) {
            if (SystemClock.uptimeMillis() >= j2 || a(gVar)) {
                return;
            }
        }
        cn.jiguang.r.f.c("SisConn", "after connect use new sis, wait connect Result");
        long jUptimeMillis = j2 - SystemClock.uptimeMillis();
        if (jUptimeMillis > 0 && this.d.a(jUptimeMillis) == null && this.f == null) {
            HashSet hashSet = new HashSet();
            for (g gVar2 : linkedHashSetA) {
                if (this.a.contains(gVar2)) {
                    hashSet.add(gVar2.a);
                }
            }
            int iB = this.b.b();
            boolean z = true;
            if (iB != 1 && iB != 0) {
                z = false;
            }
            g gVarA = g.a((String) cn.jiguang.e.l.a(this.b.a, cn.jiguang.e.g.b(z)));
            if (gVarA == null || (inetAddressArrB = cn.jiguang.aa.b.a().b(this.b.a, gVarA.a, 3000L, false)) == null || inetAddressArrB.length <= 0) {
                return;
            }
            gVarA.c = inetAddressArrB[0];
            long jUptimeMillis2 = j2 - SystemClock.uptimeMillis();
            if (jUptimeMillis2 < 10) {
                return;
            }
            this.f = new o(this.b, gVarA, hashSet);
            cn.jiguang.r.f.c("SisConn", "second sis, addr=" + gVarA + ", failIps=" + hashSet);
            FutureTask futureTask = new FutureTask(this.f);
            try {
                cn.jiguang.v.b.d(futureTask);
                l lVar = (l) futureTask.get(jUptimeMillis2, TimeUnit.MILLISECONDS);
                LinkedHashSet<g> linkedHashSet2 = lVar != null ? c.f(this.b.a) ? lVar.b : lVar.a : null;
                if (linkedHashSet2 == null || linkedHashSet2.isEmpty()) {
                    return;
                }
                this.b.a(lVar.f280g);
                a(linkedHashSet2, j2);
            } catch (Throwable th) {
                cn.jiguang.r.f.i("SisConn", "second sis e:" + th);
            }
        }
    }

    private boolean a() {
        return (a(this.b.a, cn.jiguang.ar.n.a(this.b.a)) || w.b(((Long) cn.jiguang.e.l.a(this.b.a, cn.jiguang.e.g.aF())).longValue(), 180000L)) ? false : true;
    }

    private static boolean a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String str2 = (String) cn.jiguang.e.l.a(context, cn.jiguang.e.g.ax());
        cn.jiguang.r.f.c("SisConn", "newType=" + str + " last=" + str2);
        return !str.equalsIgnoreCase(str2);
    }

    private boolean a(g gVar) {
        cn.jiguang.z.f fVar;
        if (!this.c.a) {
            if (this.d.a()) {
                return true;
            }
            if (gVar != null && gVar.a() && !this.a.contains(gVar)) {
                cn.jiguang.aa.b bVarA = cn.jiguang.aa.b.a();
                k kVar = this.b;
                InetAddress[] inetAddressArrB = bVarA.b(kVar.a, gVar.a, 3000L, kVar.a());
                if (inetAddressArrB != null && inetAddressArrB.length != 0) {
                    for (InetAddress inetAddress : w.a(this.b.a, (LinkedList<InetAddress>) w.a((Collection) Arrays.asList(inetAddressArrB)))) {
                        if (this.c.a) {
                            fVar = new cn.jiguang.z.f(-991, null);
                        } else {
                            if (this.d.a()) {
                                return true;
                            }
                            g gVar2 = new g(inetAddress, gVar.b);
                            if (!this.a.contains(gVar2) && this.e.a(gVar2)) {
                                this.a.add(gVar2);
                                p pVar = this.d;
                                pVar.a((Callable<?>) new b(this.b, pVar, this.e, this.c));
                                break;
                            }
                        }
                    }
                    this.a.add(gVar);
                    return false;
                }
                c.b.a(this.b.a, 1404, "DNS解析失败: " + gVar.a);
            }
            return false;
        }
        fVar = new cn.jiguang.z.f(-991, null);
        this.d.a(fVar);
        return true;
    }
}
