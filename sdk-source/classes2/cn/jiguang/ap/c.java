package cn.jiguang.ap;

import cn.jiguang.api.utils.ProtocolUtil;
import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    int a;
    int b;
    int c;
    Long d;
    int e;
    long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f59g;

    public c(boolean z, int i2, int i3, int i4, long j2, int i5, long j3) {
        this.f59g = z;
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = Long.valueOf(j2);
        this.e = i5;
        this.f = j3;
    }

    public int a() {
        return this.c;
    }

    public Long b() {
        return this.d;
    }

    public long c() {
        return this.f;
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.b;
    }

    public byte[] f() {
        if (this.a == 0) {
            throw new IllegalStateException("The head is not initialized yet.");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
        byteBufferAllocate.putShort((short) this.a);
        byteBufferAllocate.put((byte) this.b);
        byteBufferAllocate.put((byte) this.c);
        byteBufferAllocate.putLong(this.d.longValue());
        if (this.f59g) {
            byteBufferAllocate.putInt(this.e);
        }
        byteBufferAllocate.putLong(this.f);
        byteBufferAllocate.flip();
        return ProtocolUtil.getBytesConsumed(byteBufferAllocate);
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
        sb.append(this.d);
        if (this.f59g) {
            str = ", sid:" + this.e;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(", juid:");
        sb.append(this.f);
        return sb.toString();
    }

    public c(boolean z, int i2, int i3, long j2) {
        this(z, 0, i2, i3, j2, 0, 0L);
    }

    public void a(int i2) {
        this.a = i2;
    }

    public void b(int i2) {
        this.e = i2;
    }

    public c(boolean z, byte[] bArr) {
        this.f59g = z;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.a = byteBufferWrap.getShort() & Short.MAX_VALUE;
        this.b = byteBufferWrap.get();
        this.c = byteBufferWrap.get();
        Long lValueOf = Long.valueOf(byteBufferWrap.getLong());
        this.d = lValueOf;
        this.d = Long.valueOf(lValueOf.longValue() & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        if (z) {
            this.e = byteBufferWrap.getInt();
        }
        this.f = byteBufferWrap.getLong();
    }

    public void a(long j2) {
        this.f = j2;
    }
}
