package cn.jiguang.x;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
class q extends cn.jiguang.aq.b {
    private byte[] a;
    private cn.jiguang.ac.a b;
    private Context c;

    public q(cn.jiguang.ac.a aVar, Context context, byte[] bArr) {
        this.c = cn.jiguang.ar.d.a(context);
        this.a = bArr;
        this.f60h = "TcpRecvAction";
        this.b = aVar;
    }

    @Override // cn.jiguang.aq.b
    public void a() {
        try {
            cn.jiguang.z.h.b().a(this.c, "tcp_a22", (Bundle) null);
            cn.jiguang.ab.a.a(this.b, this.c, this.a);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("TcpRecvAction", "TcpRecvAction failed:" + th.getMessage());
        }
    }
}
