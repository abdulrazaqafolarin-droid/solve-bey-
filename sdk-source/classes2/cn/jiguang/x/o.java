package cn.jiguang.x;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class o implements Callable<l> {
    private final k a;
    private final p b;
    private final f c;
    private Set<String> d;
    private g e;

    public o(k kVar, g gVar, Set<String> set) {
        this.a = kVar;
        this.b = null;
        this.c = null;
        this.e = gVar;
        this.d = set;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public l call() {
        try {
            if (this.c == null) {
                return a(this.e);
            }
            return a(this.c.a(this.a.b()));
        } catch (Throwable th) {
            cn.jiguang.r.f.i("SisTask", "run e:" + th);
            return null;
        }
    }

    public o(k kVar, p pVar, f fVar) {
        this.a = kVar;
        this.b = pVar;
        this.c = fVar;
    }

    public l a(g gVar) {
        DatagramSocket datagramSocket;
        if (gVar == null || gVar.c == null) {
            return null;
        }
        try {
            datagramSocket = new DatagramSocket();
            try {
                if (!TextUtils.isEmpty(cn.jiguang.w.a.l)) {
                    gVar.c = InetAddress.getByName(cn.jiguang.w.a.l);
                }
                int i2 = cn.jiguang.w.a.m;
                if (i2 > 0) {
                    gVar.b = i2;
                }
                cn.jiguang.r.f.c("SisTask", "send sis:" + gVar.c + " port:" + gVar.b);
                Object[] objArrA = a(datagramSocket, gVar.c, gVar.b);
                Object obj = objArrA[0];
                if (obj instanceof l) {
                    boolean z = gVar.c instanceof Inet4Address;
                    this.a.a(z);
                    cn.jiguang.e.l.a(this.a.a, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.b(z).a(gVar.toString())});
                    p pVar = this.b;
                    if (pVar != null) {
                        pVar.a(objArrA[0]);
                    }
                    l lVar = (l) objArrA[0];
                    try {
                        datagramSocket.close();
                    } catch (Throwable unused) {
                    }
                    return lVar;
                }
                int iIntValue = ((Integer) obj).intValue();
                long jLongValue = ((Long) objArrA[1]).longValue();
                cn.jiguang.r.f.i("SisTask", "sis failed(" + iIntValue + "):" + gVar.c + " port:" + gVar.b);
                this.a.a(1, gVar.c.getHostAddress(), gVar.b, cn.jiguang.d.b.b(this.a.a), jLongValue, iIntValue);
                return null;
            } catch (Throwable th) {
                th = th;
                try {
                    cn.jiguang.r.f.i("SisTask", "sis e:" + th);
                    return null;
                } finally {
                    if (datagramSocket != null) {
                        try {
                            datagramSocket.close();
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            datagramSocket = null;
        }
    }

    private static void a(Context context, l lVar) {
        if (lVar == null || lVar.a()) {
            return;
        }
        String strA = g.a(lVar.a);
        String strA2 = g.a(lVar.b);
        String strA3 = cn.jiguang.ar.n.a(context);
        cn.jiguang.r.f.c("SisTask", "updateSisInfo ips=" + strA + " sslIps=" + strA2 + " net=" + strA3);
        a(context, strA, strA2);
        cn.jiguang.e.g<String> gVarA = cn.jiguang.e.g.d(false).a(g.a(lVar.c));
        cn.jiguang.e.g<String> gVarA2 = cn.jiguang.e.g.d(true).a(g.a(lVar.d));
        cn.jiguang.e.g<String> gVarA3 = cn.jiguang.e.g.aH().a(g.a(lVar.e));
        cn.jiguang.e.g<String> gVarAK = cn.jiguang.e.g.aK();
        JSONObject jSONObject = lVar.f;
        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{gVarA, gVarA2, gVarA3, gVarAK.a(jSONObject != null ? jSONObject.toString() : null), cn.jiguang.e.g.aE().a(Boolean.valueOf(lVar.f281h)), cn.jiguang.e.g.aF().a(Long.valueOf(SystemClock.elapsedRealtime()))});
        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.ax().a(strA3)});
        cn.jiguang.q.j.a(context, lVar.f282i);
        cn.jiguang.q.j.b(context, lVar.f283j);
        cn.jiguang.q.j.c(context, lVar.f284k);
    }

    private static void a(Context context, String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str3 = (String) cn.jiguang.e.l.a(context, cn.jiguang.e.g.aD());
        String str4 = (String) cn.jiguang.e.l.a(context, cn.jiguang.e.g.aC());
        if (TextUtils.isEmpty(str4)) {
            cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aC().a(str + "-sis-" + jCurrentTimeMillis)});
        } else {
            String[] strArrSplit = str4.split("-sis-");
            if (strArrSplit == null || strArrSplit.length <= 0) {
                cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aC().a(str + "-sis-" + jCurrentTimeMillis)});
            } else if (!TextUtils.equals(strArrSplit[0], str)) {
                cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aC().a(str + "-sis-" + jCurrentTimeMillis)});
            } else if (strArrSplit.length > 1 && g.b(strArrSplit[1])) {
                cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aC().a(str + "-sis-" + jCurrentTimeMillis)});
            }
        }
        if (TextUtils.isEmpty(str3)) {
            cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aD().a(str2 + "-sis-" + jCurrentTimeMillis)});
            return;
        }
        String[] strArrSplit2 = str3.split("-sis-");
        if (strArrSplit2 == null || strArrSplit2.length <= 0) {
            cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aD().a(str2 + "-sis-" + jCurrentTimeMillis)});
            return;
        }
        if (!TextUtils.equals(strArrSplit2[0], str2)) {
            cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aD().a(str2 + "-sis-" + jCurrentTimeMillis)});
            return;
        }
        if (strArrSplit2.length <= 1 || !g.b(strArrSplit2[1])) {
            return;
        }
        cn.jiguang.e.l.a(context, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aD().a(str2 + "-sis-" + jCurrentTimeMillis)});
    }

    private Object[] a(DatagramSocket datagramSocket, InetAddress inetAddress, int i2) {
        Object[] objArr = new Object[2];
        objArr[1] = 0;
        try {
            byte[] bArrA = this.a.a(this.d);
            String strB = cn.jiguang.ah.d.a().b(inetAddress.getHostAddress(), i2);
            cn.jiguang.ah.c.a().b(inetAddress.getHostAddress() + ":" + i2, "sis", bArrA.length);
            long jA = cn.jiguang.ah.e.a(JConstants.getAppContext(), 4);
            DatagramPacket datagramPacket = new DatagramPacket(bArrA, bArrA.length, inetAddress, i2);
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                byte[] bArrA2 = c.a(datagramSocket, datagramPacket);
                cn.jiguang.ah.e.a(JConstants.getAppContext(), 4, jA);
                cn.jiguang.ah.c.a().c(inetAddress.getHostAddress() + ":" + i2, "sis", bArrA2.length);
                objArr[1] = Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis);
                try {
                    l lVar = new l(new String(c.a(bArrA2)));
                    if (lVar.a()) {
                        objArr[0] = 6;
                        cn.jiguang.ah.d.a().c(strB, 6);
                        return objArr;
                    }
                    cn.jiguang.ah.d.a().c(strB, 0);
                    a(this.a.a, lVar);
                    lVar.f280g = new g(inetAddress, i2);
                    objArr[0] = lVar;
                    return objArr;
                } catch (cn.jiguang.z.f e) {
                    objArr[0] = Integer.valueOf(e.a());
                    cn.jiguang.ah.d.a().c(strB, e.a());
                    return objArr;
                }
            } catch (Exception unused) {
                cn.jiguang.ah.e.a(JConstants.getAppContext(), 4, jA, 3, "");
                cn.jiguang.ah.d.a().c(strB, 3);
                objArr[0] = 3;
                objArr[1] = Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis);
                return objArr;
            }
        } catch (cn.jiguang.z.f e2) {
            objArr[0] = Integer.valueOf(e2.a());
            return objArr;
        }
    }
}
