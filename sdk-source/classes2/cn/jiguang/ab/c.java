package cn.jiguang.ab;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    public int a;
    public int b;
    public int c;
    public byte d;
    public long e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f6g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f7h;

    public c(boolean z, byte[] bArr) {
        try {
            this.f7h = z;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            this.a = byteBufferWrap.getShort() & Short.MAX_VALUE;
            this.b = byteBufferWrap.get();
            this.c = byteBufferWrap.get();
            this.d = byteBufferWrap.get();
            byteBufferWrap.get();
            byteBufferWrap.getInt();
            this.e = byteBufferWrap.getShort();
            if (z) {
                this.f = byteBufferWrap.getInt();
            }
            this.f6g = byteBufferWrap.getLong();
        } catch (Throwable unused) {
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("[JHead] - len:");
        sb.append(this.a);
        sb.append(", version:");
        sb.append(this.b);
        sb.append(", command:");
        sb.append(this.c);
        sb.append(", rid:");
        sb.append(this.e);
        if (this.f7h) {
            str = ", sid:" + this.f;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(", juid:");
        sb.append(this.f6g);
        return sb.toString();
    }
}
