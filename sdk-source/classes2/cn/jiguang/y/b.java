package cn.jiguang.y;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private ByteBuffer a;
    private int b = -1;
    private int c = -1;

    public b(byte[] bArr) {
        this.a = ByteBuffer.wrap(bArr);
    }

    public int a() {
        return this.a.position();
    }

    public int b() {
        return this.a.remaining();
    }

    public void c() {
        ByteBuffer byteBuffer = this.a;
        byteBuffer.limit(byteBuffer.capacity());
    }

    public void d() {
        this.b = this.a.position();
        this.c = this.a.limit();
    }

    public void e() {
        int i2 = this.b;
        if (i2 < 0) {
            throw new IllegalStateException("no previous state");
        }
        this.a.position(i2);
        this.a.limit(this.c);
        this.b = -1;
        this.c = -1;
    }

    public int f() throws IOException {
        c(1);
        return this.a.get() & 255;
    }

    public int g() throws IOException {
        c(2);
        return this.a.getShort() & 65535;
    }

    public long h() throws IOException {
        c(4);
        return ((long) this.a.getInt()) & 4294967295L;
    }

    private void c(int i2) throws IOException {
        if (i2 > b()) {
            throw new IOException("end of input");
        }
    }

    public void a(int i2) {
        if (i2 > this.a.capacity() - this.a.position()) {
            throw new IllegalArgumentException("cannot set active region past end of input");
        }
        ByteBuffer byteBuffer = this.a;
        byteBuffer.limit(byteBuffer.position() + i2);
    }

    public void b(int i2) {
        if (i2 >= this.a.capacity()) {
            throw new IllegalArgumentException("cannot jump past end of input");
        }
        this.a.position(i2);
        ByteBuffer byteBuffer = this.a;
        byteBuffer.limit(byteBuffer.capacity());
    }

    public void a(byte[] bArr, int i2, int i3) throws IOException {
        c(i3);
        this.a.get(bArr, i2, i3);
    }
}
