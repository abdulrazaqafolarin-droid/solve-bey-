package cn.jiguang.e;

import android.content.Context;
import android.system.Os;
import cn.jiguang.ar.w;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedByInterruptException;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class k {
    private final File a;
    private final Object b = new Object();
    private volatile b c;
    private final a d;

    public interface a {
        void a(String str, String str2, long j2, String str3);
    }

    public static final class b {
        final String a;
        final long b;
        final String c;

        public b(String str, long j2, String str2) {
            this.a = str;
            this.b = j2;
            this.c = str2;
        }
    }

    public k(File file, String str, a aVar) {
        this.a = new File(file, str);
        this.d = aVar;
    }

    private long a(FileInputStream fileInputStream) {
        return Os.fstat(fileInputStream.getFD()).st_size;
    }

    private byte[] d() {
        FileInputStream fileInputStream;
        this.c = null;
        if (!this.a.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(this.a);
            try {
                long jA = a(fileInputStream);
                if (jA >= 15 && jA <= 65536) {
                    int i2 = (int) jA;
                    byte[] bArr = new byte[i2];
                    int i3 = 0;
                    while (i3 < i2) {
                        int i4 = fileInputStream.read(bArr, i3, i2 - i3);
                        if (i4 < 0) {
                            cn.jiguang.r.f.i("RecordFile", "read reject, unexpected eof at " + i3);
                            this.c = new b("eof", jA, "at " + i3);
                            w.a((Closeable) fileInputStream);
                            return null;
                        }
                        i3 += i4;
                    }
                    byte[] bArrA = a(bArr);
                    w.a((Closeable) fileInputStream);
                    return bArrA;
                }
                cn.jiguang.r.f.i("RecordFile", "read reject, bad file len=" + jA);
                this.c = new b("len", jA, null);
                w.a((Closeable) fileInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                try {
                    cn.jiguang.r.f.i("RecordFile", "read failed, " + th.getMessage());
                    this.c = new b(a(th) ? "interrupted" : "io", -1L, th.toString());
                    return null;
                } finally {
                    w.a((Closeable) fileInputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    public byte[] b() {
        b bVar;
        byte[] bArrA = a();
        if (bArrA != null) {
            return bArrA;
        }
        byte[] bArrA2 = a();
        if (bArrA2 == null && (bVar = this.c) != null) {
            a("read", bVar.a, bVar.b, bVar.c);
        }
        return bArrA2;
    }

    public boolean c() {
        return this.a.exists();
    }

    public static File a(Context context, String str) {
        return new File(context.getNoBackupFilesDir(), str);
    }

    private void a(String str, String str2, long j2, String str3) {
        a aVar = this.d;
        if (aVar == null) {
            return;
        }
        try {
            aVar.a(str, str2, j2, str3);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("RecordFile", "error listener threw, " + th.getMessage());
        }
    }

    private static boolean a(Throwable th) {
        while (th != null) {
            if ((th instanceof ClosedByInterruptException) || (th instanceof InterruptedIOException) || (th instanceof InterruptedException)) {
                return true;
            }
            if (th.getCause() == th) {
                return false;
            }
            th = th.getCause();
        }
        return false;
    }

    public byte[] a() {
        byte[] bArrD;
        synchronized (this.b) {
            bArrD = d();
        }
        return bArrD;
    }

    private byte[] a(byte[] bArr) {
        b bVar;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (byteBufferWrap.getInt() != 1245925958) {
            cn.jiguang.r.f.i("RecordFile", "decode reject, bad magic");
            bVar = new b("magic", bArr.length, null);
        } else {
            short s = byteBufferWrap.getShort();
            if (s != 1) {
                cn.jiguang.r.f.i("RecordFile", "decode reject, schema=" + ((int) s));
                bVar = new b("schema", (long) bArr.length, "schema=" + ((int) s));
            } else {
                int i2 = byteBufferWrap.getInt();
                int length = ((bArr.length - 10) - i2) - 4;
                if (i2 <= 0 || length < 0 || length > 9) {
                    cn.jiguang.r.f.i("RecordFile", "decode reject, bad payloadLen=" + i2 + ", len=" + bArr.length);
                    long length2 = (long) bArr.length;
                    StringBuilder sb = new StringBuilder();
                    sb.append("payloadLen=");
                    sb.append(i2);
                    bVar = new b("frame", length2, sb.toString());
                } else {
                    int length3 = bArr.length - 4;
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr, 0, length3);
                    if (((int) crc32.getValue()) == byteBufferWrap.getInt(length3)) {
                        byte[] bArr2 = new byte[i2];
                        System.arraycopy(bArr, 10, bArr2, 0, i2);
                        return bArr2;
                    }
                    cn.jiguang.r.f.i("RecordFile", "decode reject, crc mismatch, len=" + bArr.length + ", pad=" + length);
                    long length4 = (long) bArr.length;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("pad=");
                    sb2.append(length);
                    bVar = new b("crc", length4, sb2.toString());
                }
            }
        }
        this.c = bVar;
        return null;
    }
}
