package cn.jiguang.x;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.jiguang.ar.v;
import cn.jiguang.ar.w;
import cn.jiguang.internal.JConstants;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class k {
    Context a;
    public final LinkedList<m> b;
    private int c = 0;
    private byte[] d;
    private int e;

    public k(Context context) {
        this.a = context;
        this.b = m.a((String) cn.jiguang.e.l.a(context, cn.jiguang.e.g.ay()));
    }

    public l a(long j2) {
        FutureTask futureTask = new FutureTask(new i(this));
        this.c = 0;
        cn.jiguang.v.b.d(futureTask);
        if (j2 < 10) {
            j2 = 10;
        }
        try {
            return (l) futureTask.get(j2, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException unused) {
            return null;
        }
    }

    public int b() {
        this.c = 3;
        int iB = cn.jiguang.ar.b.d(this.a) ? 3 : cn.jiguang.aa.c.a().b(this.c);
        cn.jiguang.r.f.c("SisConnContext", "ipvsupport=" + this.c + ", prefer=" + iB);
        return iB;
    }

    private n a(int i2) {
        double d;
        long j2;
        double d2;
        String strE = cn.jiguang.d.a.e(this.a);
        long jF = cn.jiguang.d.a.f(this.a);
        String strA = v.a(this.a, false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object objA = cn.jiguang.i.a.a(this.a, "get_loc_info", null);
        double d3 = 200.0d;
        if (objA instanceof Bundle) {
            try {
                Bundle bundle = (Bundle) objA;
                double d4 = bundle.getDouble("lat");
                try {
                    d3 = bundle.getDouble("lot");
                    d2 = d4;
                    j2 = bundle.getLong("time");
                } catch (Throwable unused) {
                    double d5 = d3;
                    d3 = d4;
                    d = d5;
                    double d6 = d3;
                    d3 = d;
                    j2 = jCurrentTimeMillis;
                    d2 = d6;
                }
            } catch (Throwable unused2) {
                d = 200.0d;
            }
        } else {
            j2 = jCurrentTimeMillis;
            d2 = 200.0d;
        }
        return new n(i2, strE, cn.jiguang.a.a.c, jF, strA, d2, d3, j2).a(c.f(this.a) ? cn.jiguang.q.j.b() : 0);
    }

    public void a(int i2, String str, int i3, long j2, long j3, int i4) {
        if (g.a(str, i3)) {
            m mVar = new m();
            mVar.a = cn.jiguang.d.a.e(this.a);
            mVar.b = i2;
            mVar.c = new g(str, i3);
            mVar.e = j2;
            mVar.f = j3;
            mVar.f289k = i4;
            mVar.f285g = cn.jiguang.ar.n.b(this.a);
            mVar.d = cn.jiguang.d.a.f(this.a);
            mVar.f286h = 200.0d;
            mVar.f287i = 200.0d;
            mVar.f288j = System.currentTimeMillis();
            Object objA = cn.jiguang.i.a.a(this.a, "get_loc_info", null);
            if (objA instanceof Bundle) {
                try {
                    Bundle bundle = (Bundle) objA;
                    mVar.f286h = bundle.getDouble("lat");
                    mVar.f287i = bundle.getDouble("lot");
                    mVar.f288j = bundle.getLong("time");
                } catch (Throwable unused) {
                }
            }
            a(mVar);
        }
    }

    public void a(final g gVar) {
        if (((Boolean) cn.jiguang.e.l.a(this.a, cn.jiguang.e.g.aE())).booleanValue()) {
            if (w.b(((Long) cn.jiguang.e.l.a(this.a, cn.jiguang.e.g.aG())).longValue(), JConstants.HOUR)) {
                cn.jiguang.v.b.b(new cn.jiguang.aq.b("SisConnContext#asyncSisReportIfNeed") { // from class: cn.jiguang.x.k.1
                    @Override // cn.jiguang.aq.b
                    public void a() {
                        DatagramSocket datagramSocket;
                        Object th;
                        StringBuilder sb;
                        try {
                            datagramSocket = new DatagramSocket();
                            try {
                                String str = (String) cn.jiguang.e.l.a(k.this.a, cn.jiguang.e.g.ay());
                                if (TextUtils.isEmpty(str)) {
                                    cn.jiguang.r.f.c("SisConnContext", "reportInfo is Empty, quit report");
                                    try {
                                        datagramSocket.close();
                                        return;
                                    } catch (Throwable th2) {
                                        cn.jiguang.r.f.i("SisConnContext", "sisReport ,close udpsocket error:" + th2.getMessage());
                                        return;
                                    }
                                }
                                byte[] bArrA = c.a("DG", str);
                                cn.jiguang.r.f.c("SisConnContext", "sis report data(" + bArrA.length + ") at " + gVar.c + ":" + gVar.b);
                                k kVar = k.this;
                                g gVar2 = gVar;
                                if (kVar.a(gVar2.c, gVar2.b, datagramSocket, bArrA)) {
                                    cn.jiguang.r.f.c("SisConnContext", "report succeed : " + str);
                                    cn.jiguang.e.l.a(k.this.a, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.aG().a(Long.valueOf(SystemClock.elapsedRealtime()))});
                                    cn.jiguang.e.l.a(k.this.a, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.ay().a((String) null)});
                                } else {
                                    cn.jiguang.r.f.i("SisConnContext", "report failed" + str);
                                }
                                try {
                                    datagramSocket.close();
                                } catch (Throwable th3) {
                                    th = th3;
                                    sb = new StringBuilder();
                                    sb.append("sisReport ,close udpsocket error:");
                                    sb.append(th.getMessage());
                                    String string = sb.toString();
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    cn.jiguang.r.f.i("SisConnContext", "sisReport failed, error:" + th);
                                    if (datagramSocket != null) {
                                        try {
                                        } catch (Throwable th5) {
                                            th = th5;
                                            sb = new StringBuilder();
                                            sb.append("sisReport ,close udpsocket error:");
                                            sb.append(th.getMessage());
                                            String string2 = sb.toString();
                                        }
                                    }
                                } finally {
                                    if (datagramSocket != null) {
                                        try {
                                            datagramSocket.close();
                                        } catch (Throwable th6) {
                                            cn.jiguang.r.f.i("SisConnContext", "sisReport ,close udpsocket error:" + th6.getMessage());
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th7) {
                            datagramSocket = null;
                            th = th7;
                        }
                    }
                });
            } else {
                cn.jiguang.r.f.c("SisConnContext", "sis report: not yet");
            }
        }
    }

    private synchronized void a(m mVar) {
        try {
            this.b.add(mVar);
            cn.jiguang.r.f.c("SisConnContext", "addSisReportInfo:" + mVar.a().toString());
            while (this.b.size() > 30) {
                this.b.removeFirst();
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<m> it = this.b.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().a());
            }
            cn.jiguang.e.l.a(this.a, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.ay().a(jSONArray.toString())});
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(boolean z) {
        this.c = (z ? 1 : 2) | this.c;
        cn.jiguang.aa.c.a().a(this.a, this.c);
    }

    public boolean a() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(InetAddress inetAddress, int i2, DatagramSocket datagramSocket, byte[] bArr) {
        try {
            return w.c(c.a(c.a(datagramSocket, new DatagramPacket(bArr, bArr.length, inetAddress, i2)))) == 0;
        } catch (Throwable th) {
            cn.jiguang.r.f.l("SisConnContext", "report failed : " + th);
            return false;
        }
    }

    public byte[] a(Set<String> set) throws cn.jiguang.z.f {
        int iB = cn.jiguang.ar.n.b(this.a);
        if (this.d == null || iB != this.e) {
            this.e = iB;
            try {
                this.d = c.a("UG", a(iB).a(set).toString());
            } catch (Exception e) {
                throw new cn.jiguang.z.f(2, "Failed to package data - " + e);
            }
        }
        return this.d;
    }
}
