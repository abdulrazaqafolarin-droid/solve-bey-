package cn.jiguang.e;

import android.content.Context;
import android.system.Os;
import android.util.AtomicFile;
import cn.jiguang.ar.w;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedByInterruptException;
import java.util.Arrays;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class h {
    private final File a;
    private final File b;
    private final AtomicFile c;
    private int d = 0;
    private final Object e = new Object();
    private volatile c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f217g;

    public interface a {
        void a(String str, String str2, long j2, String str3);
    }

    public static final class b {
        public final long a;
        public final long b;
        public final long c;
        public final long d;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d;
        }

        public int hashCode() {
            long j2 = this.a;
            return (int) ((((j2 ^ (j2 >>> 32)) ^ this.b) ^ this.c) ^ this.d);
        }
    }

    public static final class c {
        final String a;
        final long b;
        final String c;

        public c(String str, long j2, String str2) {
            this.a = str;
            this.b = j2;
            this.c = str2;
        }
    }

    public h(File file, String str, a aVar) {
        this.a = new File(file, str);
        File file2 = new File(file, str + ".mid");
        this.b = file2;
        this.c = new AtomicFile(file2);
        this.f217g = aVar;
    }

    private long a(FileInputStream fileInputStream) {
        return Os.fstat(fileInputStream.getFD()).st_size;
    }

    private boolean e() {
        try {
            return this.b.renameTo(this.a);
        } catch (Throwable unused) {
            return false;
        }
    }

    private byte[] f() {
        FileInputStream fileInputStream;
        this.f = null;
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
                            cn.jiguang.r.f.i("ProbeRecordFile", "read reject, unexpected eof at " + i3);
                            this.f = new c("eof", jA, "at " + i3);
                            w.a((Closeable) fileInputStream);
                            return null;
                        }
                        i3 += i4;
                    }
                    byte[] bArrD = d(bArr);
                    if (bArrD != null) {
                        this.d = (i2 + 1) % 10;
                    }
                    w.a((Closeable) fileInputStream);
                    return bArrD;
                }
                cn.jiguang.r.f.i("ProbeRecordFile", "read reject, bad file len=" + jA);
                this.f = new c("len", jA, null);
                w.a((Closeable) fileInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                try {
                    cn.jiguang.r.f.i("ProbeRecordFile", "read failed, " + th.getMessage());
                    this.f = new c(a(th) ? "interrupted" : "io", -1L, th.toString());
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

    public boolean b(byte[] bArr) {
        String string;
        String str;
        boolean z = false;
        if (!a(bArr)) {
            return false;
        }
        byte[] bArrA = a();
        if (bArrA != null && Arrays.equals(bArr, bArrA)) {
            z = true;
        }
        if (!z) {
            cn.jiguang.r.f.i("ProbeRecordFile", "publish read-back verify fail");
            c cVar = bArrA == null ? this.f : null;
            if (bArrA != null) {
                string = "mismatch";
            } else if (cVar != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("read ");
                sb.append(cVar.a);
                if (cVar.c == null) {
                    str = "";
                } else {
                    str = ": " + cVar.c;
                }
                sb.append(str);
                string = sb.toString();
            } else {
                string = "missing";
            }
            a("publish", "verify", string);
        }
        return z;
    }

    public boolean c() {
        return this.a.exists();
    }

    public long d() {
        try {
            if (this.a.exists()) {
                return this.a.length();
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public static File a(Context context, String str) {
        File filesDir = context.getFilesDir();
        if (filesDir != null) {
            return new File(filesDir, str);
        }
        throw new IllegalStateException("filesDir unavailable");
    }

    private boolean c(byte[] bArr) {
        File parentFile = this.a.getParentFile();
        FileOutputStream fileOutputStream = null;
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            cn.jiguang.r.f.i("ProbeRecordFile", "publish failed, mkdirs fail");
            a("publish", "mkdir", null);
            return false;
        }
        int i2 = this.d;
        byte[] bArrA = a(bArr, ((i2 - ((bArr.length + 14) % 10)) + 10) % 10);
        try {
            FileOutputStream fileOutputStreamStartWrite = this.c.startWrite();
            try {
                fileOutputStreamStartWrite.write(bArrA);
                this.c.finishWrite(fileOutputStreamStartWrite);
                if (e()) {
                    this.d = (i2 + 1) % 10;
                    return true;
                }
                cn.jiguang.r.f.i("ProbeRecordFile", "publish failed, final rename fail");
                a("publish", "rename", null);
                return false;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStreamStartWrite;
                cn.jiguang.r.f.i("ProbeRecordFile", "publish failed at mid stage, " + th.getMessage());
                if (fileOutputStream != null) {
                    this.c.failWrite(fileOutputStream);
                }
                a("publish", "mid", th.toString());
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private byte[] d(byte[] bArr) {
        c cVar;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (byteBufferWrap.getInt() != 1245925958) {
            cn.jiguang.r.f.i("ProbeRecordFile", "decode reject, bad magic");
            cVar = new c("magic", bArr.length, null);
        } else {
            short s = byteBufferWrap.getShort();
            if (s != 1) {
                cn.jiguang.r.f.i("ProbeRecordFile", "decode reject, schema=" + ((int) s));
                cVar = new c("schema", (long) bArr.length, "schema=" + ((int) s));
            } else {
                int i2 = byteBufferWrap.getInt();
                int length = ((bArr.length - 10) - i2) - 4;
                if (i2 <= 0 || length < 0 || length > 9) {
                    cn.jiguang.r.f.i("ProbeRecordFile", "decode reject, bad payloadLen=" + i2 + ", len=" + bArr.length);
                    long length2 = (long) bArr.length;
                    StringBuilder sb = new StringBuilder();
                    sb.append("payloadLen=");
                    sb.append(i2);
                    cVar = new c("frame", length2, sb.toString());
                } else {
                    int length3 = bArr.length - 4;
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr, 0, length3);
                    if (((int) crc32.getValue()) == byteBufferWrap.getInt(length3)) {
                        byte[] bArr2 = new byte[i2];
                        System.arraycopy(bArr, 10, bArr2, 0, i2);
                        return bArr2;
                    }
                    cn.jiguang.r.f.i("ProbeRecordFile", "decode reject, crc mismatch, len=" + bArr.length + ", pad=" + length);
                    long length4 = (long) bArr.length;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("pad=");
                    sb2.append(length);
                    cVar = new c("crc", length4, sb2.toString());
                }
            }
        }
        this.f = cVar;
        return null;
    }

    public byte[] b() {
        c cVar;
        byte[] bArrA = a();
        if (bArrA != null) {
            return bArrA;
        }
        byte[] bArrA2 = a();
        if (bArrA2 == null && (cVar = this.f) != null) {
            a("read", cVar.a, cVar.b, cVar.c);
        }
        return bArrA2;
    }

    private void a(String str, String str2, long j2, String str3) {
        a aVar = this.f217g;
        if (aVar == null) {
            return;
        }
        try {
            aVar.a(str, str2, j2, str3);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("ProbeRecordFile", "error listener threw, " + th.getMessage());
        }
    }

    private void a(String str, String str2, String str3) {
        a(str, str2, d(), str3);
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

    public boolean a(byte[] bArr) {
        boolean zC;
        if (bArr != null && bArr.length != 0 && bArr.length <= 65513) {
            synchronized (this.e) {
                zC = c(bArr);
            }
            return zC;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("publish reject, invalid payload len=");
        sb.append(bArr == null ? -1 : bArr.length);
        cn.jiguang.r.f.i("ProbeRecordFile", sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("len=");
        sb2.append(bArr != null ? bArr.length : -1);
        a("publish", "payload", sb2.toString());
        return false;
    }

    public byte[] a() {
        byte[] bArrF;
        synchronized (this.e) {
            bArrF = f();
        }
        return bArrF;
    }

    private static byte[] a(byte[] bArr, int i2) {
        int length = bArr.length + 10 + i2;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 4);
        byteBufferAllocate.putInt(1245925958);
        byteBufferAllocate.putShort((short) 1);
        byteBufferAllocate.putInt(bArr.length);
        byteBufferAllocate.put(bArr);
        for (int i3 = 0; i3 < i2; i3++) {
            byteBufferAllocate.put((byte) 80);
        }
        CRC32 crc32 = new CRC32();
        crc32.update(byteBufferAllocate.array(), 0, length);
        byteBufferAllocate.putInt((int) crc32.getValue());
        return byteBufferAllocate.array();
    }
}
