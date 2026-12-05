package cn.jiguang.ab;

import cn.jiguang.api.JCoreManager;
import cn.jiguang.r.f;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class e {
    public int a;
    public long b;
    public String c;
    public String d;
    public String e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c f11g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ByteBuffer f12h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f13i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f14j;

    public e(c cVar, ByteBuffer byteBuffer) {
        this.f11g = cVar;
        if (byteBuffer == null) {
            f.i("RegisterResponse", "No body to parse.");
        } else {
            this.f12h = byteBuffer;
            a();
        }
    }

    private void a() {
        try {
            this.a = this.f12h.getShort();
        } catch (Throwable unused) {
            this.a = 10000;
        }
        if (this.a > 0) {
            f.l("RegisterResponse", "Response error - code:" + this.a);
        }
        ByteBuffer byteBuffer = this.f12h;
        int i2 = this.a;
        try {
            if (i2 == 0) {
                this.b = byteBuffer.getLong();
                this.c = b.a(byteBuffer);
                this.d = b.a(byteBuffer);
                if (byteBuffer.remaining() >= 4) {
                    this.f = byteBuffer.getInt();
                }
            } else {
                if (i2 != 1007) {
                    if (i2 == 1012) {
                        try {
                            this.f14j = b.a(byteBuffer);
                        } catch (Throwable unused2) {
                            this.a = 10000;
                        }
                        cn.jiguang.w.a.a(JCoreManager.getAppContext(null), this.f14j);
                        return;
                    }
                    return;
                }
                this.f13i = b.a(byteBuffer);
            }
        } catch (Throwable unused3) {
            this.a = 10000;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[RegisterResponse] - code:");
        sb.append(this.a);
        sb.append(", juid:");
        sb.append(this.b);
        sb.append(", hasPassword:");
        sb.append(!a(this.c));
        sb.append(", regId:");
        sb.append(this.d);
        sb.append(", hasDeviceId:");
        sb.append(!a(this.e));
        sb.append(", ridAssignCode:");
        sb.append(this.f);
        sb.append(", connectInfo:");
        sb.append(this.f14j);
        return sb.toString();
    }

    private boolean a(String str) {
        return str == null || str.length() == 0;
    }
}
