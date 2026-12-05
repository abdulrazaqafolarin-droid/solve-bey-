package cn.jiguang.ac;

import cn.jiguang.ar.k;
import cn.jiguang.ar.w;
import cn.jiguang.net.JGTrustManager;
import cn.jiguang.q.j;
import cn.jiguang.r.f;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.security.SecureRandom;
import java.util.Iterator;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b extends a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f19k = k.b(new byte[]{66, 93, 99});

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected SSLContext f20j;
    private SSLEngine l;
    private ByteBuffer m;
    private ByteBuffer n;
    private ByteBuffer o = ByteBuffer.allocate(8192);
    private ByteBuffer p;
    private final int q;
    private boolean r;

    /* JADX INFO: renamed from: cn.jiguang.ac.b$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[SSLEngineResult.HandshakeStatus.values().length];
            b = iArr;
            try {
                iArr[SSLEngineResult.HandshakeStatus.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[SSLEngineResult.HandshakeStatus.NEED_TASK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[SSLEngineResult.HandshakeStatus.NEED_UNWRAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[SSLEngineResult.HandshakeStatus.NEED_WRAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[SSLEngineResult.Status.values().length];
            a = iArr2;
            try {
                iArr2[SSLEngineResult.Status.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[SSLEngineResult.Status.BUFFER_OVERFLOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[SSLEngineResult.Status.BUFFER_UNDERFLOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[SSLEngineResult.Status.CLOSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public b(int i2, int i3) {
        this.q = i2;
        this.f = i3;
    }

    private ByteBuffer b(SSLEngine sSLEngine, ByteBuffer byteBuffer) {
        return a(byteBuffer, sSLEngine.getSession().getApplicationBufferSize());
    }

    private ByteBuffer c(SSLEngine sSLEngine, ByteBuffer byteBuffer) {
        if (sSLEngine.getSession().getPacketBufferSize() < byteBuffer.limit()) {
            return byteBuffer;
        }
        ByteBuffer byteBufferA = a(sSLEngine, byteBuffer);
        byteBuffer.flip();
        byteBufferA.put(byteBuffer);
        return byteBufferA;
    }

    private SSLEngineResult.HandshakeStatus e() {
        Runnable delegatedTask;
        while (this.e && (delegatedTask = this.l.getDelegatedTask()) != null) {
            f.a("NioSSLSocketClient", "running delegated task...");
            delegatedTask.run();
        }
        SSLEngineResult.HandshakeStatus handshakeStatus = this.l.getHandshakeStatus();
        if (handshakeStatus == SSLEngineResult.HandshakeStatus.NEED_TASK) {
            f.a("NioSSLSocketClient", "handshake shouldn't need additional tasks");
        }
        return handshakeStatus;
    }

    private SSLEngineResult.HandshakeStatus f() throws SSLException {
        SSLEngineResult.HandshakeStatus handshakeStatusE;
        do {
            SSLEngineResult sSLEngineResultUnwrap = this.l.unwrap(this.o, this.p);
            handshakeStatusE = e();
            if (sSLEngineResultUnwrap.getStatus() == SSLEngineResult.Status.BUFFER_UNDERFLOW || !this.e || handshakeStatusE != SSLEngineResult.HandshakeStatus.NEED_UNWRAP) {
                break;
            }
        } while (this.o.remaining() > 0);
        this.o.compact();
        return handshakeStatusE;
    }

    private SSLEngineResult.HandshakeStatus g() throws SSLException {
        this.l.wrap(ByteBuffer.wrap("".getBytes()), this.n);
        SSLEngineResult.HandshakeStatus handshakeStatusE = e();
        this.n.flip();
        return handshakeStatusE;
    }

    @Override // cn.jiguang.ac.a
    public synchronized int a(String str, int i2) {
        super.a(str, i2);
        int i3 = 3;
        try {
            if (!d()) {
                f.a("NioSSLSocketClient", "#unexcepted - create SSL failed");
                return -992;
            }
            f.a("NioSSLSocketClient", "tcp connecting...");
            this.b = SocketChannel.open();
            this.d = Selector.open();
            this.b.configureBlocking(false);
            this.b.connect(new InetSocketAddress(str, i2));
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (!this.b.finishConnect()) {
                if (!this.e) {
                    f.c("NioSSLSocketClient", "has close channel when connect...");
                    return -991;
                }
                Thread.sleep(10L);
                if (System.currentTimeMillis() - jCurrentTimeMillis > 3000) {
                    close();
                    cn.jiguang.ao.a.a().a(2);
                    return -994;
                }
            }
            if (!this.e) {
                f.c("NioSSLSocketClient", "has close channel when connected...");
                return -991;
            }
            f.c("NioSSLSocketClient", "begin doHandShake");
            boolean zA = a(this.b);
            this.r = zA;
            if (!zA) {
                f.c("NioSSLSocketClient", "handShake failed");
                cn.jiguang.ao.a.a().a(3);
                return -992;
            }
            this.o.clear();
            f.c("NioSSLSocketClient", "tcp connected [" + str + ":" + i2 + "]");
            return 0;
        } catch (Throwable th) {
            f.j("NioSSLSocketClient", "tcp connect has failed:" + th);
            cn.jiguang.ao.a aVarA = cn.jiguang.ao.a.a();
            if (!(th instanceof SocketTimeoutException)) {
                i3 = 4;
            }
            aVarA.a(i3);
            close();
            return th instanceof SocketTimeoutException ? -994 : -1000;
        }
    }

    @Override // cn.jiguang.ac.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        f.a("NioSSLSocketClient", "close this connect...");
        super.close();
        ByteBuffer byteBuffer = this.m;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.n;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        ByteBuffer byteBuffer3 = this.p;
        if (byteBuffer3 != null) {
            byteBuffer3.clear();
        }
        ByteBuffer byteBuffer4 = this.o;
        if (byteBuffer4 != null) {
            byteBuffer4.clear();
        }
        Selector selector = this.d;
        if (selector != null) {
            try {
                selector.close();
            } catch (Exception e) {
                f.c("NioSSLSocketClient", "selector close error：" + e.getMessage());
            }
        }
        w.a(this.b);
        this.b = null;
        f.a("NioSSLSocketClient", "tcp has closed");
    }

    public boolean d() {
        try {
            SSLContext sSLContext = SSLContext.getInstance(f19k);
            this.f20j = sSLContext;
            sSLContext.init(null, new TrustManager[]{new JGTrustManager(j.a())}, new SecureRandom());
            SSLEngine sSLEngineCreateSSLEngine = this.f20j.createSSLEngine();
            this.l = sSLEngineCreateSSLEngine;
            sSLEngineCreateSSLEngine.setUseClientMode(true);
            SSLSession session = this.l.getSession();
            int applicationBufferSize = session.getApplicationBufferSize();
            int packetBufferSize = session.getPacketBufferSize();
            this.p = ByteBuffer.allocate(applicationBufferSize + 10);
            this.o = ByteBuffer.allocate(packetBufferSize);
            this.m = ByteBuffer.allocate(packetBufferSize);
            this.n = ByteBuffer.allocate(packetBufferSize);
            f.a("NioSSLSocketClient", "application size:" + session.getApplicationBufferSize() + ",package size:" + session.getPacketBufferSize());
            return true;
        } catch (Throwable th) {
            cn.jiguang.ao.a.a().a(1);
            f.j("NioSSLSocketClient", "NioSSLSocketClient create ssl error, cur time is:" + System.currentTimeMillis() + ",error:" + th);
            return false;
        }
    }

    private int a(SocketChannel socketChannel, SSLEngine sSLEngine) throws IOException, cn.jiguang.z.f {
        this.p.clear();
        int i2 = socketChannel.read(this.o);
        if (i2 < 0) {
            cn.jiguang.ao.a.a().a(12);
            throw new cn.jiguang.z.f(-996, "read len < 0: " + i2);
        }
        while (this.o.hasRemaining()) {
            try {
                this.o.flip();
                SSLEngineResult sSLEngineResultUnwrap = sSLEngine.unwrap(this.o, this.p);
                this.o.compact();
                int i3 = AnonymousClass1.a[sSLEngineResultUnwrap.getStatus().ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            this.o = c(sSLEngine, this.o);
                            return 0;
                        }
                        if (i3 != 4) {
                            cn.jiguang.ao.a.a().a(11);
                            throw new IllegalStateException("Invalid SSL status: " + sSLEngineResultUnwrap.getStatus());
                        }
                        f.i("NioSSLSocketClient", "ssl connect need to close[" + this.f17h + ":" + this.f18i + "]");
                        return -1;
                    }
                    this.p = b(sSLEngine, this.p);
                }
            } catch (Throwable th) {
                f.i("NioSSLSocketClient", "recv data failed for unwrap net data, " + th);
                cn.jiguang.ao.a.a().a(10);
                throw new SSLException("unwrap ssl net data failed: " + th.getMessage());
            }
        }
        return 0;
    }

    private boolean c(byte[] bArr) throws Exception {
        this.m.clear();
        this.m.put(bArr);
        this.m.flip();
        while (this.m.hasRemaining()) {
            this.n.clear();
            SSLEngineResult sSLEngineResultWrap = this.l.wrap(this.m, this.n);
            int i2 = AnonymousClass1.a[sSLEngineResultWrap.getStatus().ordinal()];
            if (i2 == 1) {
                this.n.flip();
                int iWrite = 0;
                while (this.n.hasRemaining()) {
                    iWrite += this.b.write(this.n);
                }
                f.c("NioSSLSocketClient", "send data to server, writeLen: " + iWrite + ", isRemaining: " + this.m.hasRemaining());
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        cn.jiguang.ao.a.a().a(13);
                        throw new SSLException("Buffer underflow occured after a wrap. I don't think we should ever get here.");
                    }
                    if (i2 == 4) {
                        throw new Exception("connect close");
                    }
                    cn.jiguang.ao.a.a().a(11);
                    throw new IllegalStateException("Invalid SSL status: " + sSLEngineResultWrap.getStatus());
                }
                this.n = a(this.l, this.n);
            }
        }
        return true;
    }

    @Override // cn.jiguang.ac.a
    public boolean b() {
        return super.b() && this.r;
    }

    private boolean b(byte[] bArr) {
        try {
            if (!b()) {
                f.k("NioSSLSocketClient", "send error - connect was invalid");
                return false;
            }
            if (bArr != null && bArr.length > 0) {
                return c(bArr);
            }
            f.c("NioSSLSocketClient", "send error - invalide buffer");
            return false;
        } catch (Exception e) {
            f.j("NioSSLSocketClient", "send data error:" + e.getMessage());
            close();
            return false;
        }
    }

    @Override // cn.jiguang.ac.a
    public synchronized int a(byte[] bArr) {
        try {
            if (bArr == null) {
                f.c("NioSSLSocketClient", "sendData failed, send data was null");
                return 103;
            }
            f.c("NioSSLSocketClient", "send data length:" + bArr.length);
            if (bArr.length < this.q) {
                return b(bArr) ? 0 : 103;
            }
            f.c("NioSSLSocketClient", "sendData failed, data length must less than " + this.q);
            return 6026;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // cn.jiguang.ac.a
    public ByteBuffer a(int i2) throws cn.jiguang.z.f {
        ByteBuffer byteBufferB;
        if (!b()) {
            throw new cn.jiguang.z.f(-991, "recv error,the connect is invalid");
        }
        int iC = c();
        if (iC > 0 && (byteBufferB = b(iC)) != null) {
            cn.jiguang.ao.a.a().a(0);
            return byteBufferB;
        }
        try {
            int i3 = 4;
            if (!b()) {
                f.c("NioSSLSocketClient", "recv register error,the connect is invalid");
                cn.jiguang.ao.a.a().a(4);
                return null;
            }
            int iLimit = 0;
            int iC2 = 1048576;
            while (b() && this.c < iC2) {
                int iSelect = i2 > 0 ? this.d.select(i2) : this.d.select();
                if (iSelect == 0) {
                    f.c("NioSSLSocketClient", "readSelect:" + iSelect + ", time out:" + i2);
                    if (i2 > 0) {
                        cn.jiguang.ao.a.a().a(2);
                        throw new cn.jiguang.z.f(-994, "recv time out");
                    }
                } else {
                    Iterator<SelectionKey> it = this.d.selectedKeys().iterator();
                    while (it.hasNext()) {
                        SelectionKey next = it.next();
                        it.remove();
                        SocketChannel socketChannel = (SocketChannel) next.channel();
                        if (!b()) {
                            f.c("NioSSLSocketClient", "tcp connect has set false in select key");
                            cn.jiguang.ao.a.a().a(i3);
                            return null;
                        }
                        if (!next.isReadable()) {
                            next.isWritable();
                        } else if (this.l.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
                            continue;
                        } else {
                            int iA = a(socketChannel, this.l);
                            if (iA != 0) {
                                next.cancel();
                                return null;
                            }
                            this.p.flip();
                            iLimit = this.p.limit();
                            if (this.a.remaining() >= iLimit) {
                                this.a.put(this.p);
                                this.c += iLimit;
                                this.p.compact();
                                if (this.c < this.f) {
                                    cn.jiguang.ao.a.a().a(6);
                                    f.c("NioSSLSocketClient", "totalbuf can not parse head:" + this.c + ",peerNetData len:" + iLimit + ",read:" + iA);
                                } else {
                                    iC2 = c();
                                }
                            } else {
                                cn.jiguang.ao.a.a().a(5);
                                throw new cn.jiguang.z.f(-996, "the total buf remaining less than readLen,remaining:" + this.a.remaining() + ",readLen:" + iLimit);
                            }
                        }
                        i3 = 4;
                    }
                }
            }
            if (iC2 == 1048576) {
                cn.jiguang.ao.a.a().a(9);
                throw new cn.jiguang.z.f(-997, "recv empty data or tcp has close");
            }
            f.c("NioSSLSocketClient", "read len:" + iLimit + ",recvTotalLen:" + this.c + ",shouldLen:" + iC2);
            ByteBuffer byteBufferB2 = b(iC2);
            if (byteBufferB2 != null) {
                cn.jiguang.ao.a.a().a(0);
                return byteBufferB2;
            }
            cn.jiguang.ao.a.a().a(8);
            throw new cn.jiguang.z.f(-1001, "parse error");
        } catch (Throwable th) {
            if (th instanceof SocketTimeoutException) {
                cn.jiguang.ao.a.a().a(2);
                throw new cn.jiguang.z.f(-994, th.getMessage());
            }
            if (th instanceof cn.jiguang.z.f) {
                throw th;
            }
            cn.jiguang.ao.a.a().a(7);
            throw new cn.jiguang.z.f(-997, th.getMessage());
        }
    }

    private ByteBuffer a(ByteBuffer byteBuffer, int i2) {
        return i2 > byteBuffer.capacity() ? ByteBuffer.allocate(i2) : ByteBuffer.allocate(byteBuffer.capacity() * 2);
    }

    private ByteBuffer a(SSLEngine sSLEngine, ByteBuffer byteBuffer) {
        return a(byteBuffer, sSLEngine.getSession().getPacketBufferSize());
    }

    private boolean a(SocketChannel socketChannel) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.l.beginHandshake();
        SSLEngineResult.HandshakeStatus handshakeStatus = this.l.getHandshakeStatus();
        while (this.e) {
            if (System.currentTimeMillis() - jCurrentTimeMillis > 15000) {
                f.c("NioSSLSocketClient", "ssl hand shake time out");
                cn.jiguang.ao.a.a().a(14);
                return false;
            }
            int i2 = AnonymousClass1.b[handshakeStatus.ordinal()];
            if (i2 == 2) {
                handshakeStatus = e();
            } else if (i2 == 3) {
                if (socketChannel.read(this.o) > 0) {
                    f.c("NioSSLSocketClient", "NEED_UNWRAP read:" + this.o.toString());
                }
                this.o.flip();
                handshakeStatus = f();
            } else if (i2 == 4) {
                handshakeStatus = g();
                socketChannel.write(this.n);
                this.n.clear();
            } else if (i2 == 5) {
                socketChannel.configureBlocking(false);
                socketChannel.register(this.d, 1);
                return true;
            }
        }
        return false;
    }
}
