package com.squareup.moshi;

import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
final class JsonValueSource implements Source {
    public static final ByteString h = ByteString.encodeUtf8("[]{}\"'/#");
    public static final ByteString i = ByteString.encodeUtf8("'\\");
    public static final ByteString j = ByteString.encodeUtf8("\"\\");
    public static final ByteString k = ByteString.encodeUtf8("\r\n");
    public static final ByteString l = ByteString.encodeUtf8("*");
    public static final ByteString m = ByteString.EMPTY;
    public final BufferedSource a;
    public final Buffer b;
    public final Buffer c;
    public ByteString d;
    public int e;
    public long f = 0;
    public boolean g = false;

    public JsonValueSource(BufferedSource bufferedSource, Buffer buffer, ByteString byteString, int i2) {
        this.a = bufferedSource;
        this.b = bufferedSource.getBuffer();
        this.c = buffer;
        this.d = byteString;
        this.e = i2;
    }

    public void close() throws IOException {
        this.g = true;
    }

    public final void f(long j2) throws IOException {
        while (true) {
            long j3 = this.f;
            if (j3 >= j2) {
                return;
            }
            ByteString byteString = this.d;
            ByteString byteString2 = m;
            if (byteString == byteString2) {
                return;
            }
            if (j3 == this.b.size()) {
                if (this.f > 0) {
                    return;
                } else {
                    this.a.require(1L);
                }
            }
            long jIndexOfElement = this.b.indexOfElement(this.d, this.f);
            if (jIndexOfElement == -1) {
                this.f = this.b.size();
            } else {
                byte b = this.b.getByte(jIndexOfElement);
                ByteString byteString3 = this.d;
                ByteString byteString4 = h;
                if (byteString3 == byteString4) {
                    if (b == 34) {
                        this.d = j;
                        this.f = jIndexOfElement + 1;
                    } else if (b == 35) {
                        this.d = k;
                        this.f = jIndexOfElement + 1;
                    } else if (b == 39) {
                        this.d = i;
                        this.f = jIndexOfElement + 1;
                    } else if (b != 47) {
                        if (b != 91) {
                            if (b != 93) {
                                if (b != 123) {
                                    if (b != 125) {
                                    }
                                }
                            }
                            int i2 = this.e - 1;
                            this.e = i2;
                            if (i2 == 0) {
                                this.d = byteString2;
                            }
                            this.f = jIndexOfElement + 1;
                        }
                        this.e++;
                        this.f = jIndexOfElement + 1;
                    } else {
                        long j4 = 2 + jIndexOfElement;
                        this.a.require(j4);
                        long j5 = jIndexOfElement + 1;
                        byte b3 = this.b.getByte(j5);
                        if (b3 == 47) {
                            this.d = k;
                            this.f = j4;
                        } else if (b3 == 42) {
                            this.d = l;
                            this.f = j4;
                        } else {
                            this.f = j5;
                        }
                    }
                } else if (byteString3 == i || byteString3 == j) {
                    if (b == 92) {
                        long j6 = jIndexOfElement + 2;
                        this.a.require(j6);
                        this.f = j6;
                    } else {
                        if (this.e > 0) {
                            byteString2 = byteString4;
                        }
                        this.d = byteString2;
                        this.f = jIndexOfElement + 1;
                    }
                } else if (byteString3 == l) {
                    long j7 = 2 + jIndexOfElement;
                    this.a.require(j7);
                    long j8 = jIndexOfElement + 1;
                    if (this.b.getByte(j8) == 47) {
                        this.f = j7;
                        this.d = byteString4;
                    } else {
                        this.f = j8;
                    }
                } else {
                    if (byteString3 != k) {
                        throw new AssertionError();
                    }
                    this.f = jIndexOfElement + 1;
                    this.d = byteString4;
                }
            }
        }
    }

    public void h() throws IOException {
        this.g = true;
        while (this.d != m) {
            f(8192L);
            this.a.skip(this.f);
        }
    }

    public long read(Buffer buffer, long j2) throws IOException {
        if (this.g) {
            throw new IllegalStateException("closed");
        }
        if (j2 == 0) {
            return 0L;
        }
        if (!this.c.exhausted()) {
            long j3 = this.c.read(buffer, j2);
            long j4 = j2 - j3;
            if (this.b.exhausted()) {
                return j3;
            }
            long j5 = read(buffer, j4);
            return j5 != -1 ? j3 + j5 : j3;
        }
        f(j2);
        long j6 = this.f;
        if (j6 == 0) {
            if (this.d == m) {
                return -1L;
            }
            throw new AssertionError();
        }
        long jMin = Math.min(j2, j6);
        buffer.write(this.b, jMin);
        this.f -= jMin;
        return jMin;
    }

    public Timeout timeout() {
        return this.a.timeout();
    }
}
