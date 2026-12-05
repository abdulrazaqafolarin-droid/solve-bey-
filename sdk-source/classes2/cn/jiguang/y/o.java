package cn.jiguang.y;

import androidx.media3.extractor.ogg.OggPageHeader;
import java.io.EOFException;
import java.io.IOException;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class o {
    protected long a;
    protected SelectionKey b;

    public o(long j2) throws IOException {
        this.a = j2;
        SocketChannel socketChannelOpen = SocketChannel.open();
        try {
            Selector selectorOpen = Selector.open();
            try {
                socketChannelOpen.configureBlocking(false);
                this.b = socketChannelOpen.register(selectorOpen, 1);
                if (selectorOpen != null) {
                    selectorOpen.close();
                }
                socketChannelOpen.close();
            } catch (Throwable th) {
                if (selectorOpen != null) {
                    try {
                        selectorOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (socketChannelOpen != null) {
                try {
                    socketChannelOpen.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    public void a(SocketAddress socketAddress) throws IOException {
        ((SocketChannel) this.b.channel()).socket().bind(socketAddress);
    }

    public void b() throws IOException {
        this.b.selector().close();
        this.b.channel().close();
    }

    public static void a(SelectionKey selectionKey, long j2) throws IOException {
        int iSelectNow;
        long jCurrentTimeMillis = j2 - System.currentTimeMillis();
        if (jCurrentTimeMillis > 0) {
            iSelectNow = selectionKey.selector().select(jCurrentTimeMillis);
        } else {
            iSelectNow = jCurrentTimeMillis == 0 ? selectionKey.selector().selectNow() : 0;
        }
        if (iSelectNow == 0) {
            throw new SocketTimeoutException();
        }
    }

    public void b(SocketAddress socketAddress) {
        SocketChannel socketChannel = (SocketChannel) this.b.channel();
        if (socketChannel.connect(socketAddress)) {
            return;
        }
        this.b.interestOps(8);
        while (true) {
            try {
                if (socketChannel.finishConnect()) {
                    break;
                } else if (!this.b.isConnectable()) {
                    a(this.b, this.a);
                }
            } finally {
                if (this.b.isValid()) {
                    this.b.interestOps(0);
                }
            }
        }
    }

    public void a(byte[] bArr) {
        SocketChannel socketChannel = (SocketChannel) this.b.channel();
        ByteBuffer[] byteBufferArr = {ByteBuffer.wrap(new byte[]{(byte) (bArr.length >>> 8), (byte) (bArr.length & OggPageHeader.MAX_SEGMENT_COUNT)}), ByteBuffer.wrap(bArr)};
        this.b.interestOps(4);
        int i2 = 0;
        while (i2 < bArr.length + 2) {
            try {
                if (this.b.isWritable()) {
                    long jWrite = socketChannel.write(byteBufferArr);
                    if (jWrite < 0) {
                        throw new EOFException();
                    }
                    i2 += (int) jWrite;
                    if (i2 < bArr.length + 2 && System.currentTimeMillis() > this.a) {
                        throw new SocketTimeoutException();
                    }
                } else {
                    a(this.b, this.a);
                }
            } catch (Throwable th) {
                if (this.b.isValid()) {
                    this.b.interestOps(0);
                }
                throw th;
            }
        }
        if (this.b.isValid()) {
            this.b.interestOps(0);
        }
    }

    public byte[] a() {
        byte[] bArrA = a(2);
        byte[] bArrA2 = a(((bArrA[0] & 255) << 8) + (bArrA[1] & 255));
        return bArrA2;
    }

    private byte[] a(int i2) {
        SocketChannel socketChannel = (SocketChannel) this.b.channel();
        byte[] bArr = new byte[i2];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.b.interestOps(1);
        int i3 = 0;
        while (i3 < i2) {
            try {
                if (this.b.isReadable()) {
                    long j2 = socketChannel.read(byteBufferWrap);
                    if (j2 < 0) {
                        throw new EOFException();
                    }
                    i3 += (int) j2;
                    if (i3 < i2 && System.currentTimeMillis() > this.a) {
                        throw new SocketTimeoutException();
                    }
                } else {
                    a(this.b, this.a);
                }
            } catch (Throwable th) {
                if (this.b.isValid()) {
                    this.b.interestOps(0);
                }
                throw th;
            }
        }
        if (this.b.isValid()) {
            this.b.interestOps(0);
        }
        return bArr;
    }

    public static byte[] a(SocketAddress socketAddress, SocketAddress socketAddress2, byte[] bArr, long j2) throws IOException {
        o oVar = new o(j2);
        if (socketAddress != null) {
            try {
                oVar.a(socketAddress);
            } finally {
                oVar.b();
            }
        }
        oVar.b(socketAddress2);
        oVar.a(bArr);
        return oVar.a();
    }
}
