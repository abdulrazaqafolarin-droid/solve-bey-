package com.bytedance.sdk.component.csi.bob.kq.kq;

import com.facebook.internal.Utility;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class bob implements Closeable {
    private byte[] bob;
    private int csi;
    private int fou;
    private final InputStream kq;
    private final Charset oq;

    public bob(InputStream inputStream, Charset charset) {
        this(inputStream, Utility.DEFAULT_STREAM_BUFFER_SIZE, charset);
    }

    private void bob() throws IOException {
        InputStream inputStream = this.kq;
        byte[] bArr = this.bob;
        int i = inputStream.read(bArr, 0, bArr.length);
        if (i == -1) {
            throw new EOFException();
        }
        this.fou = 0;
        this.csi = i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.kq) {
            try {
                if (this.bob != null) {
                    this.bob = null;
                    this.kq.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean oq() {
        return this.csi == -1;
    }

    public bob(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(fou.kq)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.kq = inputStream;
        this.oq = charset;
        this.bob = new byte[i];
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public String kq() throws IOException {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.kq) {
            try {
                if (this.bob == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.fou >= this.csi) {
                    bob();
                }
                for (int i3 = this.fou; i3 != this.csi; i3++) {
                    byte[] bArr2 = this.bob;
                    if (bArr2[i3] == 10) {
                        int i4 = this.fou;
                        if (i3 != i4) {
                            i2 = i3 - 1;
                            if (bArr2[i2] != 13) {
                                i2 = i3;
                            }
                        } else {
                            i2 = i3;
                        }
                        String str = new String(bArr2, i4, i2 - i4, this.oq.name());
                        this.fou = i3 + 1;
                        return str;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.csi - this.fou) + 80) { // from class: com.bytedance.sdk.component.csi.bob.kq.kq.bob.1
                    @Override // java.io.ByteArrayOutputStream
                    public String toString() {
                        int i5 = ((ByteArrayOutputStream) this).count;
                        if (i5 > 0 && ((ByteArrayOutputStream) this).buf[i5 - 1] == 13) {
                            i5--;
                        }
                        try {
                            return new String(((ByteArrayOutputStream) this).buf, 0, i5, bob.this.oq.name());
                        } catch (UnsupportedEncodingException e) {
                            throw new AssertionError(e);
                        }
                    }
                };
                loop1: while (true) {
                    byte[] bArr3 = this.bob;
                    int i5 = this.fou;
                    byteArrayOutputStream.write(bArr3, i5, this.csi - i5);
                    this.csi = -1;
                    bob();
                    i = this.fou;
                    while (i != this.csi) {
                        bArr = this.bob;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.fou;
                if (i != i6) {
                    byteArrayOutputStream.write(bArr, i6, i - i6);
                }
                this.fou = i + 1;
                return byteArrayOutputStream.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
