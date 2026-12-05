package cn.jiguang.ac;

import cn.jiguang.ar.w;
import cn.jiguang.r.f;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f21j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ByteBuffer f22k = ByteBuffer.allocate(8192);

    public c(int i2, int i3) {
        this.f21j = i2;
        this.f = i3;
    }

    private boolean b(byte[] bArr) {
        try {
            if (!b()) {
                f.k("NioSocketClient", "send error -tcp connect was invalid");
                return false;
            }
            if (bArr != null && bArr.length > 0) {
                int iWrite = this.b.write(ByteBuffer.wrap(bArr));
                if (iWrite > 0) {
                    f.a("NioSocketClient", "isWritable has send len:" + iWrite);
                    return true;
                }
                if (iWrite >= 0) {
                    return true;
                }
                f.a("NioSocketClient", "isWritable error:" + iWrite);
                return false;
            }
            f.c("NioSocketClient", "send error - invalide buffer");
            return false;
        } catch (Exception e) {
            f.j("NioSocketClient", "send data error:" + e);
            close();
            return false;
        }
    }

    @Override // cn.jiguang.ac.a
    public synchronized int a(String str, int i2) {
        super.a(str, i2);
        try {
            this.b = SocketChannel.open();
            this.d = Selector.open();
            this.b.configureBlocking(false);
            this.b.connect(new InetSocketAddress(str, i2));
            f.c("NioSocketClient", "tcp connecting...");
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (!this.b.finishConnect()) {
                if (!this.e) {
                    f.c("NioSocketClient", "has close channel when connect...");
                    return -991;
                }
                Thread.sleep(10L);
                if (System.currentTimeMillis() - jCurrentTimeMillis > 3000) {
                    close();
                    return -994;
                }
            }
            if (!this.e) {
                f.c("NioSocketClient", "has close channel when connected...");
                return -991;
            }
            f.c("NioSocketClient", "tcp connected [" + str + ":" + i2 + "]");
            this.b.register(this.d, 1);
            return 0;
        } catch (Throwable th) {
            f.j("NioSocketClient", "tcp connect has failed:" + th);
            close();
            return th instanceof SocketTimeoutException ? -994 : -1000;
        }
    }

    @Override // cn.jiguang.ac.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        f.c("NioSocketClient", "close this connect");
        super.close();
        Selector selector = this.d;
        if (selector != null) {
            try {
                selector.close();
            } catch (IOException unused) {
            }
        }
        w.a(this.b);
        this.b = null;
    }

    @Override // cn.jiguang.ac.a
    public synchronized int a(byte[] bArr) {
        try {
            if (bArr == null) {
                f.i("NioSocketClient", "sendData failed, send data was null");
                return 103;
            }
            f.c("NioSocketClient", "send data length:" + bArr.length);
            if (bArr.length < this.f21j) {
                return b(bArr) ? 0 : 103;
            }
            f.i("NioSocketClient", "sendData failed, data length must less than " + this.f21j);
            return 6026;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // cn.jiguang.ac.a
    public ByteBuffer a(int i2) throws cn.jiguang.z.f {
        ByteBuffer byteBufferB;
        try {
            if (!b()) {
                throw new cn.jiguang.z.f(-991, "recv error,the connect is invalid");
            }
            int iC = c();
            if (iC > 0 && (byteBufferB = b(iC)) != null) {
                return byteBufferB;
            }
            int i3 = 0;
            int iC2 = 1048576;
            while (b() && this.c < iC2) {
                int iSelect = i2 > 0 ? this.d.select(i2) : this.d.select();
                if (iSelect == 0) {
                    f.c("NioSocketClient", "readSelect:" + iSelect + ",time out:" + i2);
                    if (i2 > 0) {
                        throw new cn.jiguang.z.f(-994, "recv time out");
                    }
                } else {
                    Iterator<SelectionKey> it = this.d.selectedKeys().iterator();
                    while (it.hasNext()) {
                        SelectionKey next = it.next();
                        SocketChannel socketChannel = (SocketChannel) next.channel();
                        if (next.isReadable()) {
                            int i4 = socketChannel.read(this.f22k);
                            if (i4 < 0) {
                                throw new cn.jiguang.z.f(-996, "read len < 0:" + i4);
                            }
                            this.f22k.flip();
                            int iLimit = this.f22k.limit();
                            if (this.a.remaining() < iLimit) {
                                throw new cn.jiguang.z.f(-996, "the total buf remaining less than readLen,remaining:" + this.a.remaining() + ",readLen:" + iLimit);
                            }
                            this.a.put(this.f22k);
                            this.c += iLimit;
                            this.f22k.compact();
                            if (this.c < this.f) {
                                f.c("NioSocketClient", "totalbuf can not parse head:" + this.c + ",peerNetData len:" + iLimit + ",read:" + i4);
                            } else {
                                iC2 = c();
                            }
                            i3 = iLimit;
                        } else {
                            next.isWritable();
                        }
                        it.remove();
                    }
                }
            }
            if (iC2 == 1048576) {
                throw new cn.jiguang.z.f(-997, "recv empty data or tcp has close");
            }
            f.c("NioSocketClient", "read len:" + i3 + ",recvTotalLen:" + this.c + ",shouldLen:" + iC2);
            ByteBuffer byteBufferB2 = b(iC2);
            if (byteBufferB2 != null) {
                return byteBufferB2;
            }
            throw new cn.jiguang.z.f(-1001, "parse error");
        } catch (Throwable th) {
            if (th instanceof SocketTimeoutException) {
                throw new cn.jiguang.z.f(-994, th.getMessage());
            }
            if (th instanceof cn.jiguang.z.f) {
                throw th;
            }
            throw new cn.jiguang.z.f(-997, th.getMessage());
        }
    }
}
