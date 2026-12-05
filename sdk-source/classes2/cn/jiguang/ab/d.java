package cn.jiguang.ab;

import cn.jiguang.api.JCoreManager;
import cn.jiguang.r.f;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    public int a;
    public int b;
    public int c;
    public int d;
    private final c e;
    private ByteBuffer f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f8g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f9h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f10i;

    public d(c cVar, ByteBuffer byteBuffer) {
        this.e = cVar;
        if (byteBuffer == null) {
            f.i("LoginResponse", "No body to parse.");
        } else {
            this.f = byteBuffer;
            a();
        }
    }

    private void a() {
        try {
            this.a = this.f.getShort();
        } catch (Throwable unused) {
            this.a = 10000;
        }
        if (this.a > 0) {
            f.l("LoginResponse", "Response error - code:" + this.a);
        }
        ByteBuffer byteBuffer = this.f;
        this.d = -1;
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 == 1012) {
                try {
                    this.f10i = b.a(byteBuffer);
                } catch (Throwable unused2) {
                    this.a = 10000;
                }
                cn.jiguang.w.a.a(JCoreManager.getAppContext(null), this.f10i);
                return;
            }
            return;
        }
        try {
            this.b = byteBuffer.getInt();
            this.f8g = byteBuffer.getShort();
            this.f9h = b.a(byteBuffer);
            this.c = byteBuffer.getInt();
        } catch (Throwable unused3) {
            this.a = 10000;
        }
        try {
            this.d = byteBuffer.get();
            f.c("LoginResponse", "idc parse success, value:" + this.d);
        } catch (Throwable th) {
            f.i("LoginResponse", "parse idc failed, error:" + th);
        }
    }

    public String toString() {
        return "[LoginResponse] - code:" + this.a + ",sid:" + this.b + ", serverVersion:" + this.f8g + ", sessionKey:" + this.f9h + ", serverTime:" + this.c + ", idc:" + this.d + ", connectInfo:" + this.f10i;
    }
}
