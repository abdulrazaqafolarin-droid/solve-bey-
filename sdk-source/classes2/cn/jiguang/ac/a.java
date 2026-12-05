package cn.jiguang.ac;

import java.io.Closeable;
import java.nio.ByteBuffer;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class a implements Closeable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static AtomicInteger f15j = new AtomicInteger(0);
    protected SocketChannel b;
    protected int c;
    protected Selector d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f17h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f18i;
    protected int f = 20;
    protected ByteBuffer a = ByteBuffer.allocate(49152);
    protected volatile boolean e = false;

    public a() {
        this.f16g = 0;
        this.f16g = f15j.incrementAndGet();
    }

    public int a(String str, int i2) {
        if (this.a == null) {
            this.a = ByteBuffer.allocate(49152);
        }
        this.a.clear();
        this.c = 0;
        this.e = true;
        this.f17h = str;
        this.f18i = i2;
        return 0;
    }

    public abstract int a(byte[] bArr);

    public abstract ByteBuffer a(int i2);

    public ByteBuffer b(int i2) {
        int i3 = this.c;
        if (i3 < i2) {
            return null;
        }
        this.c = i3 - i2;
        byte[] bArr = new byte[i2];
        this.a.flip();
        this.a.get(bArr, 0, i2);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.a.compact();
        return byteBufferWrap;
    }

    public int c() {
        if (this.c < this.f) {
            return 0;
        }
        int iPosition = this.a.position();
        this.a.position(0);
        int i2 = this.a.getShort() & Short.MAX_VALUE;
        this.a.position(iPosition);
        return i2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.e = false;
        ByteBuffer byteBuffer = this.a;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        this.c = 0;
    }

    public ByteBuffer a() {
        return a(0);
    }

    public boolean b() {
        SocketChannel socketChannel;
        return this.e && (socketChannel = this.b) != null && socketChannel.isConnected();
    }
}
