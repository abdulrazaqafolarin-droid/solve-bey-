package cn.jiguang.y;

import com.applovin.shadow.okhttp3.internal.http2.Settings;
import java.security.SecureRandom;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d implements Cloneable {
    private static SecureRandom d = new SecureRandom();
    private int a;
    private int b;
    private int[] c;

    public d() {
        this.b = 256;
        d();
    }

    public int a() {
        int i2;
        int i3 = this.a;
        if (i3 >= 0) {
            return i3;
        }
        synchronized (this) {
            try {
                if (this.a < 0) {
                    this.a = d.nextInt(Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                }
                i2 = this.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i2;
    }

    public int b() {
        return this.b & 15;
    }

    public int c() {
        return this.b;
    }

    public Object clone() {
        d dVar = new d();
        dVar.a = this.a;
        dVar.b = this.b;
        int[] iArr = this.c;
        System.arraycopy(iArr, 0, dVar.c, 0, iArr.length);
        return dVar;
    }

    public String d(int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(";; ->>HEADER<<- ");
        stringBuffer.append(", id: " + a());
        stringBuffer.append("\n");
        stringBuffer.append("; ");
        for (int i3 = 0; i3 < 4; i3++) {
            stringBuffer.append(n.a(i3) + ": " + c(i3) + " ");
        }
        return stringBuffer.toString();
    }

    public String toString() {
        return d(b());
    }

    public d(int i2) {
        this.b = 256;
        d();
        a(i2);
    }

    private void d() {
        this.c = new int[4];
        this.b = 256;
        this.a = -1;
    }

    public void a(int i2) {
        if (i2 >= 0 && i2 <= 65535) {
            this.a = i2;
            return;
        }
        throw new IllegalArgumentException("DNS message ID " + i2 + " is out of range");
    }

    public void b(int i2) {
        int[] iArr = this.c;
        int i3 = iArr[i2];
        if (i3 == 65535) {
            throw new IllegalStateException("DNS section count cannot be incremented");
        }
        iArr[i2] = i3 + 1;
    }

    public int c(int i2) {
        return this.c[i2];
    }

    public d(b bVar) {
        this(bVar.g());
        this.b = bVar.g();
        int i2 = 0;
        while (true) {
            int[] iArr = this.c;
            if (i2 >= iArr.length) {
                return;
            }
            iArr[i2] = bVar.g();
            i2++;
        }
    }

    public void a(c cVar) {
        cVar.c(a());
        cVar.c(this.b);
        int i2 = 0;
        while (true) {
            int[] iArr = this.c;
            if (i2 >= iArr.length) {
                return;
            }
            cVar.c(iArr[i2]);
            i2++;
        }
    }
}
