package cn.jiguang.x;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.ar.w;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class h extends cn.jiguang.aq.b {
    private static final AtomicInteger f = new AtomicInteger(0);
    public volatile boolean a;
    private Context b;
    private cn.jiguang.ac.a c;
    private boolean d = false;
    private final AtomicBoolean e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f279g = f.incrementAndGet();

    public h(Context context) {
        this.b = context;
        this.c = c.f(context) ? new cn.jiguang.ac.b(8128, 20) : new cn.jiguang.ac.c(8128, 20);
        this.f60h = "NetworkingClient";
    }

    private c.a g() {
        boolean zC = cn.jiguang.q.k.c(this.b);
        long jF = cn.jiguang.d.a.f(this.b);
        String strJ = cn.jiguang.d.a.j(this.b);
        if (!zC && cn.jiguang.d.b.a(this.b) && !TextUtils.isEmpty(strJ) && jF > 0) {
            c.a aVar = new c.a();
            aVar.a = jF;
            aVar.b = strJ;
            return aVar;
        }
        c.a aVar2 = new c.a();
        cn.jiguang.ah.d dVarA = cn.jiguang.ah.d.a();
        cn.jiguang.ac.a aVar3 = this.c;
        String strB = dVarA.b(aVar3.f17h, aVar3.f18i, aVar3.f16g);
        int iA = c.a(this.b, this.c, aVar2);
        cn.jiguang.ah.d.a().e(strB, iA);
        if (iA == 0) {
            cn.jiguang.q.k.b(this.b);
            cn.jiguang.z.h.b().a(this.b, "tcp_a11", (Bundle) null);
            return aVar2;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("resCode", iA);
        cn.jiguang.z.h.b().a(this.b, "tcp_a13", bundle);
        h();
        a(3);
        return null;
    }

    private void h() {
        c.b(this.b);
    }

    @Override // cn.jiguang.aq.b
    public void a() {
        cn.jiguang.r.f.g("NetworkingClient", "Begin to run in ConnectingThread - id:" + Thread.currentThread().getId());
        try {
            boolean zA = a(this.b);
            this.e.set(false);
            if (!zA) {
                cn.jiguang.r.f.d("NetworkingClient", "prepare Push Channel failed , returned");
                this.e.set(false);
                return;
            }
            while (!this.a) {
                cn.jiguang.r.f.e("NetworkingClient", "Network listening...");
                try {
                    ByteBuffer byteBufferA = this.c.a();
                    a(this.c, byteBufferA);
                    cn.jiguang.r.f.d("NetworkingClient", "Received bytes - len:" + byteBufferA.array().length + ", pkg:" + cn.jiguang.ar.o.a(this.b));
                } catch (cn.jiguang.z.f e) {
                    cn.jiguang.r.f.k("NetworkingClient", " recv failed with error:" + e + " ,No Break!!");
                    c.b.a(this.b, 1200, " recv failed with error:" + e + " ,No Break!!");
                }
            }
        } catch (Throwable th) {
            try {
                this.e.set(false);
                cn.jiguang.r.f.f("NetworkingClient", "run exception", th);
            } catch (Throwable th2) {
                this.e.set(false);
                throw th2;
            }
        }
        this.e.set(false);
        if (this.a) {
            cn.jiguang.r.f.d("NetworkingClient", "Break receiving by wantStop");
        }
        a(1);
    }

    public synchronized void b() {
        try {
            this.e.set(true);
            cn.jiguang.aq.d.a("TCP_CONN_TASK", this);
        } catch (Throwable th) {
            cn.jiguang.r.f.j("NetworkingClient", "execute networkingClient exception :" + th);
        }
    }

    public synchronized void c() {
        cn.jiguang.r.f.d("NetworkingClient", "Action - stop");
        this.a = true;
        this.e.set(false);
        w.a(this.c);
        cn.jiguang.aq.d.a("TCP_CONN_TASK");
    }

    public boolean d() {
        return this.e.get();
    }

    public cn.jiguang.ac.a e() {
        return this.c;
    }

    public int f() {
        return this.f279g;
    }

    private boolean b(int i2) {
        int i3;
        if (this.a) {
            return false;
        }
        if (i2 <= 0) {
            cn.jiguang.r.f.d("NetworkingClient", "login error,retry login too many times");
            h();
            i3 = 4;
        } else {
            cn.jiguang.r.f.c("NetworkingClient", "loginTimes:" + i2);
            c.a aVarG = g();
            if (aVarG == null) {
                return false;
            }
            cn.jiguang.ah.d dVarA = cn.jiguang.ah.d.a();
            cn.jiguang.ac.a aVar = this.c;
            String strC = dVarA.c(aVar.f17h, aVar.f18i, aVar.f16g);
            int iA = c.a(this.b, this.c, aVarG.a, aVarG.b);
            cn.jiguang.ah.d.a().f(strC, iA);
            if (iA >= 0) {
                if (iA <= 0) {
                    cn.jiguang.z.h.b().a(this.b, "tcp_a10", (Bundle) null);
                    return true;
                }
                h();
                if (iA == 108) {
                    cn.jiguang.v.b.a(this.b);
                    return b(i2 - 1);
                }
                c(iA);
                return false;
            }
            i3 = 2;
        }
        a(i3);
        return false;
    }

    private void c(int i2) {
        cn.jiguang.r.f.a("NetworkingClient", "Action - onLoginFailed - respCode:" + i2);
        Bundle bundle = new Bundle();
        bundle.putInt("resCode", i2);
        cn.jiguang.z.h.b().a(this.b, "tcp_a12", bundle);
    }

    public void a(int i2) {
        cn.jiguang.r.f.d("NetworkingClient", "Action - closeConnection");
        w.a(this.c);
        Bundle bundle = new Bundle();
        bundle.putBoolean("connect_state", this.d);
        bundle.putInt("connect_instance_id", this.f279g);
        bundle.putInt("connect_code", i2);
        cn.jiguang.z.h.b().a(this.b, "tcp_a19", bundle);
        cn.jiguang.ah.d dVarA = cn.jiguang.ah.d.a();
        cn.jiguang.ac.a aVar = this.c;
        dVarA.a(aVar.f17h, aVar.f18i, aVar.f16g, i2);
    }

    private void a(cn.jiguang.ac.a aVar, ByteBuffer byteBuffer) {
        cn.jiguang.v.b.b(new q(aVar, this.b, byteBuffer.array()));
    }

    private boolean a(Context context) {
        String str;
        cn.jiguang.r.f.c("NetworkingClient", "google:true");
        cn.jiguang.ae.a.a(context);
        try {
            this.c = new j(new k(context)).a(this);
            if (b(2)) {
                return true;
            }
            str = "login failed";
            cn.jiguang.r.f.i("NetworkingClient", str);
            return false;
        } catch (Exception e) {
            if (e instanceof cn.jiguang.z.f) {
                String str2 = "connect failed, errCode: " + ((cn.jiguang.z.f) e).a();
                cn.jiguang.r.f.j("NetworkingClient", str2);
                c.b.a(this.b, 1400, "内部异常：" + str2);
            } else {
                c.b.a(this.b, 1401, "未知异常：" + e);
            }
            this.d = true;
            a(1);
            str = "sis and connect failed:" + e;
        }
    }
}
