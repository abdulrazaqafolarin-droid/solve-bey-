package com.squareup.moshi;

import java.io.EOFException;
import java.io.IOException;
import java.math.BigDecimal;
import javax.annotation.Nullable;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
final class JsonUtf8Reader extends JsonReader {
    public static final ByteString o = ByteString.encodeUtf8("'\\");
    public static final ByteString p = ByteString.encodeUtf8("\"\\");
    public static final ByteString q = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
    public static final ByteString r = ByteString.encodeUtf8("\n\r");
    public static final ByteString s = ByteString.encodeUtf8("*/");
    public final BufferedSource h;
    public final Buffer i;
    public int j;
    public long k;
    public int l;

    @Nullable
    public String m;

    @Nullable
    public JsonValueSource n;

    public JsonUtf8Reader(BufferedSource bufferedSource) {
        this.j = 0;
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.h = bufferedSource;
        this.i = bufferedSource.getBuffer();
        a(6);
    }

    @Override // com.squareup.moshi.JsonReader
    public void beginArray() throws IOException {
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 3) {
            a(1);
            this.d[this.a - 1] = 0;
            this.j = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + peek() + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.JsonReader
    public void beginObject() throws IOException {
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 1) {
            a(3);
            this.j = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + peek() + " at path " + getPath());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.j = 0;
        this.b[0] = 8;
        this.a = 1;
        this.i.clear();
        this.h.close();
    }

    public final void d() throws IOException {
        if (!this.e) {
            throw b("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    @Override // com.squareup.moshi.JsonReader
    public void endArray() throws IOException {
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        if (iH != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + peek() + " at path " + getPath());
        }
        int i = this.a;
        this.a = i - 1;
        int[] iArr = this.d;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.j = 0;
    }

    @Override // com.squareup.moshi.JsonReader
    public void endObject() throws IOException {
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        if (iH != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + peek() + " at path " + getPath());
        }
        int i = this.a;
        int i2 = i - 1;
        this.a = i2;
        this.c[i2] = null;
        int[] iArr = this.d;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.j = 0;
    }

    public final int h() throws IOException {
        int[] iArr = this.b;
        int i = this.a;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int iL = l(true);
            this.i.readByte();
            if (iL != 44) {
                if (iL != 59) {
                    if (iL != 93) {
                        throw b("Unterminated array");
                    }
                    this.j = 4;
                    return 4;
                }
                d();
            }
        } else {
            if (i2 == 3 || i2 == 5) {
                iArr[i - 1] = 4;
                if (i2 == 5) {
                    int iL2 = l(true);
                    this.i.readByte();
                    if (iL2 != 44) {
                        if (iL2 != 59) {
                            if (iL2 != 125) {
                                throw b("Unterminated object");
                            }
                            this.j = 2;
                            return 2;
                        }
                        d();
                    }
                }
                int iL3 = l(true);
                if (iL3 == 34) {
                    this.i.readByte();
                    this.j = 13;
                    return 13;
                }
                if (iL3 == 39) {
                    this.i.readByte();
                    d();
                    this.j = 12;
                    return 12;
                }
                if (iL3 != 125) {
                    d();
                    if (!k((char) iL3)) {
                        throw b("Expected name");
                    }
                    this.j = 14;
                    return 14;
                }
                if (i2 == 5) {
                    throw b("Expected name");
                }
                this.i.readByte();
                this.j = 2;
                return 2;
            }
            if (i2 == 4) {
                iArr[i - 1] = 5;
                int iL4 = l(true);
                this.i.readByte();
                if (iL4 != 58) {
                    if (iL4 != 61) {
                        throw b("Expected ':'");
                    }
                    d();
                    if (this.h.request(1L) && this.i.getByte(0L) == 62) {
                        this.i.readByte();
                    }
                }
            } else if (i2 == 6) {
                iArr[i - 1] = 7;
            } else if (i2 == 7) {
                if (l(false) == -1) {
                    this.j = 18;
                    return 18;
                }
                d();
            } else {
                if (i2 == 9) {
                    this.n.h();
                    this.n = null;
                    this.a--;
                    return h();
                }
                if (i2 == 8) {
                    throw new IllegalStateException("JsonReader is closed");
                }
            }
        }
        int iL5 = l(true);
        if (iL5 == 34) {
            this.i.readByte();
            this.j = 9;
            return 9;
        }
        if (iL5 == 39) {
            d();
            this.i.readByte();
            this.j = 8;
            return 8;
        }
        if (iL5 != 44 && iL5 != 59) {
            if (iL5 == 91) {
                this.i.readByte();
                this.j = 3;
                return 3;
            }
            if (iL5 != 93) {
                if (iL5 == 123) {
                    this.i.readByte();
                    this.j = 1;
                    return 1;
                }
                int iO = o();
                if (iO != 0) {
                    return iO;
                }
                int iP = p();
                if (iP != 0) {
                    return iP;
                }
                if (!k(this.i.getByte(0L))) {
                    throw b("Expected value");
                }
                d();
                this.j = 10;
                return 10;
            }
            if (i2 == 1) {
                this.i.readByte();
                this.j = 4;
                return 4;
            }
        }
        if (i2 != 1 && i2 != 2) {
            throw b("Unexpected value");
        }
        d();
        this.j = 7;
        return 7;
    }

    @Override // com.squareup.moshi.JsonReader
    public boolean hasNext() throws IOException {
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        return (iH == 2 || iH == 4 || iH == 18) ? false : true;
    }

    public final int i(String str, JsonReader.Options options) {
        int length = options.a.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(options.a[i])) {
                this.j = 0;
                this.c[this.a - 1] = str;
                return i;
            }
        }
        return -1;
    }

    public final int j(String str, JsonReader.Options options) {
        int length = options.a.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(options.a[i])) {
                this.j = 0;
                int[] iArr = this.d;
                int i2 = this.a - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
        }
        return -1;
    }

    public final boolean k(int i) throws IOException {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        d();
        return false;
    }

    public final int l(boolean z) throws IOException {
        byte b;
        while (true) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (!this.h.request(i2)) {
                    if (z) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                b = this.i.getByte(i);
                if (b == 10 || b == 32 || b == 13 || b == 9) {
                    i = i2;
                }
            }
            this.i.skip(i);
            if (b == 47) {
                if (!this.h.request(2L)) {
                    return b;
                }
                d();
                byte b3 = this.i.getByte(1L);
                if (b3 == 42) {
                    this.i.readByte();
                    this.i.readByte();
                    if (!s()) {
                        throw b("Unterminated comment");
                    }
                } else {
                    if (b3 != 47) {
                        return b;
                    }
                    this.i.readByte();
                    this.i.readByte();
                    t();
                }
            } else {
                if (b != 35) {
                    return b;
                }
                d();
                t();
            }
        }
    }

    public final String m(ByteString byteString) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jIndexOfElement = this.h.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw b("Unterminated string");
            }
            if (this.i.getByte(jIndexOfElement) != 92) {
                if (sb == null) {
                    String utf8 = this.i.readUtf8(jIndexOfElement);
                    this.i.readByte();
                    return utf8;
                }
                sb.append(this.i.readUtf8(jIndexOfElement));
                this.i.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.i.readUtf8(jIndexOfElement));
            this.i.readByte();
            sb.append(q());
        }
    }

    public final String n() throws IOException {
        long jIndexOfElement = this.h.indexOfElement(q);
        return jIndexOfElement != -1 ? this.i.readUtf8(jIndexOfElement) : this.i.readUtf8();
    }

    @Override // com.squareup.moshi.JsonReader
    public boolean nextBoolean() throws IOException {
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 5) {
            this.j = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iH == 6) {
            this.j = 0;
            int[] iArr2 = this.d;
            int i2 = this.a - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + peek() + " at path " + getPath());
    }

    @Override // com.squareup.moshi.JsonReader
    public double nextDouble() throws IOException {
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 16) {
            this.j = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return this.k;
        }
        if (iH == 17) {
            this.m = this.i.readUtf8(this.l);
        } else if (iH == 9) {
            this.m = m(p);
        } else if (iH == 8) {
            this.m = m(o);
        } else if (iH == 10) {
            this.m = n();
        } else if (iH != 11) {
            throw new JsonDataException("Expected a double but was " + peek() + " at path " + getPath());
        }
        this.j = 11;
        try {
            double d = Double.parseDouble(this.m);
            if (this.e || !(Double.isNaN(d) || Double.isInfinite(d))) {
                this.m = null;
                this.j = 0;
                int[] iArr2 = this.d;
                int i2 = this.a - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return d;
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.m + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.JsonReader
    public int nextInt() throws IOException {
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 16) {
            long j = this.k;
            int i = (int) j;
            if (j == i) {
                this.j = 0;
                int[] iArr = this.d;
                int i2 = this.a - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new JsonDataException("Expected an int but was " + this.k + " at path " + getPath());
        }
        if (iH == 17) {
            this.m = this.i.readUtf8(this.l);
        } else if (iH == 9 || iH == 8) {
            String strM = iH == 9 ? m(p) : m(o);
            this.m = strM;
            try {
                int i3 = Integer.parseInt(strM);
                this.j = 0;
                int[] iArr2 = this.d;
                int i4 = this.a - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iH != 11) {
            throw new JsonDataException("Expected an int but was " + peek() + " at path " + getPath());
        }
        this.j = 11;
        try {
            double d = Double.parseDouble(this.m);
            int i5 = (int) d;
            if (i5 == d) {
                this.m = null;
                this.j = 0;
                int[] iArr3 = this.d;
                int i6 = this.a - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new JsonDataException("Expected an int but was " + this.m + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.m + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.JsonReader
    public long nextLong() throws IOException {
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 16) {
            this.j = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return this.k;
        }
        if (iH == 17) {
            this.m = this.i.readUtf8(this.l);
        } else if (iH == 9 || iH == 8) {
            String strM = iH == 9 ? m(p) : m(o);
            this.m = strM;
            try {
                long j = Long.parseLong(strM);
                this.j = 0;
                int[] iArr2 = this.d;
                int i2 = this.a - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        } else if (iH != 11) {
            throw new JsonDataException("Expected a long but was " + peek() + " at path " + getPath());
        }
        this.j = 11;
        try {
            long jLongValueExact = new BigDecimal(this.m).longValueExact();
            this.m = null;
            this.j = 0;
            int[] iArr3 = this.d;
            int i3 = this.a - 1;
            iArr3[i3] = iArr3[i3] + 1;
            return jLongValueExact;
        } catch (ArithmeticException | NumberFormatException unused2) {
            throw new JsonDataException("Expected a long but was " + this.m + " at path " + getPath());
        }
    }

    @Override // com.squareup.moshi.JsonReader
    public String nextName() throws IOException {
        String strM;
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 14) {
            strM = n();
        } else if (iH == 13) {
            strM = m(p);
        } else if (iH == 12) {
            strM = m(o);
        } else {
            if (iH != 15) {
                throw new JsonDataException("Expected a name but was " + peek() + " at path " + getPath());
            }
            strM = this.m;
            this.m = null;
        }
        this.j = 0;
        this.c[this.a - 1] = strM;
        return strM;
    }

    @Override // com.squareup.moshi.JsonReader
    @Nullable
    public <T> T nextNull() throws IOException {
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 7) {
            this.j = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return null;
        }
        throw new JsonDataException("Expected null but was " + peek() + " at path " + getPath());
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00bd  */
    @Override // com.squareup.moshi.JsonReader
    public BufferedSource nextSource() throws IOException {
        int i;
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        Buffer buffer = new Buffer();
        ByteString byteString = JsonValueSource.m;
        if (iH != 3) {
            if (iH == 1) {
                buffer.writeUtf8("{");
                byteString = JsonValueSource.h;
            } else {
                if (iH == 9) {
                    buffer.writeUtf8("\"");
                    byteString = JsonValueSource.j;
                } else if (iH == 8) {
                    buffer.writeUtf8("'");
                    byteString = JsonValueSource.i;
                } else if (iH == 17 || iH == 16 || iH == 10) {
                    buffer.writeUtf8(nextString());
                } else if (iH == 5) {
                    buffer.writeUtf8("true");
                } else if (iH == 6) {
                    buffer.writeUtf8("false");
                } else if (iH == 7) {
                    buffer.writeUtf8("null");
                } else {
                    if (iH != 11) {
                        throw new JsonDataException("Expected a value but was " + peek() + " at path " + getPath());
                    }
                    String strNextString = nextString();
                    JsonWriter jsonWriterOf = JsonWriter.of(buffer);
                    try {
                        jsonWriterOf.value(strNextString);
                        jsonWriterOf.close();
                    } catch (Throwable th) {
                        if (jsonWriterOf != null) {
                            try {
                                jsonWriterOf.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                i = 0;
            }
            if (this.j != 0) {
                int[] iArr = this.d;
                int i2 = this.a - 1;
                iArr[i2] = iArr[i2] + 1;
                this.j = 0;
            }
            this.n = new JsonValueSource(this.h, buffer, byteString, i);
            a(9);
            return Okio.buffer(this.n);
        }
        buffer.writeUtf8("[");
        byteString = JsonValueSource.h;
        i = 1;
        if (this.j != 0) {
            int[] iArr2 = this.d;
            int i3 = this.a - 1;
            iArr2[i3] = iArr2[i3] + 1;
            this.j = 0;
        }
        this.n = new JsonValueSource(this.h, buffer, byteString, i);
        a(9);
        return Okio.buffer(this.n);
    }

    @Override // com.squareup.moshi.JsonReader
    public String nextString() throws IOException {
        String utf8;
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 10) {
            utf8 = n();
        } else if (iH == 9) {
            utf8 = m(p);
        } else if (iH == 8) {
            utf8 = m(o);
        } else if (iH == 11) {
            utf8 = this.m;
            this.m = null;
        } else if (iH == 16) {
            utf8 = Long.toString(this.k);
        } else {
            if (iH != 17) {
                throw new JsonDataException("Expected a string but was " + peek() + " at path " + getPath());
            }
            utf8 = this.i.readUtf8(this.l);
        }
        this.j = 0;
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return utf8;
    }

    public final int o() throws IOException {
        String str;
        String str2;
        int i;
        byte b = this.i.getByte(0L);
        if (b == 116 || b == 84) {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (b == 102 || b == 70) {
            str = "false";
            str2 = "FALSE";
            i = 6;
        } else {
            if (b != 110 && b != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        int i2 = 1;
        while (i2 < length) {
            int i3 = i2 + 1;
            if (!this.h.request(i3)) {
                return 0;
            }
            char c = this.i.getByte(i2);
            if (c != str.charAt(i2) && c != str2.charAt(i2)) {
                return 0;
            }
            i2 = i3;
        }
        if (this.h.request(length + 1) && k(this.i.getByte(length))) {
            return 0;
        }
        this.i.skip(length);
        this.j = i;
        return i;
    }

    public final int p() throws IOException {
        char c;
        boolean z = true;
        long j = 0;
        int i = 0;
        char c3 = 0;
        boolean z2 = false;
        boolean z3 = true;
        while (true) {
            int i2 = i + 1;
            if (!this.h.request(i2)) {
                break;
            }
            byte b = this.i.getByte(i);
            if (b != 43) {
                if (b == 69 || b == 101) {
                    if (c3 != 2 && c3 != 4) {
                        return 0;
                    }
                    c3 = 5;
                } else if (b == 45) {
                    c = 6;
                    if (c3 == 0) {
                        c3 = 1;
                        z2 = true;
                    } else if (c3 != 5) {
                        return 0;
                    }
                } else if (b != 46) {
                    if (b < 48 || b > 57) {
                        if (!k(b)) {
                            break;
                        }
                        return 0;
                    }
                    if (c3 == z || c3 == 0) {
                        j = -(b - 48);
                        c3 = 2;
                    } else if (c3 == 2) {
                        if (j == 0) {
                            return 0;
                        }
                        long j2 = (10 * j) - ((long) (b - 48));
                        z3 &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                        j = j2;
                    } else if (c3 == 3) {
                        c3 = 4;
                    } else if (c3 == 5 || c3 == 6) {
                        c3 = 7;
                    }
                } else {
                    if (c3 != 2) {
                        return 0;
                    }
                    c3 = 3;
                }
                i = i2;
                z = true;
            } else {
                c = 6;
                if (c3 != 5) {
                    return 0;
                }
            }
            c3 = c;
            i = i2;
            z = true;
        }
        if (c3 == 2 && z3 && ((j != Long.MIN_VALUE || z2) && (j != 0 || !z2))) {
            if (!z2) {
                j = -j;
            }
            this.k = j;
            this.i.skip(i);
            this.j = 16;
            return 16;
        }
        if (c3 != 2 && c3 != 4 && c3 != 7) {
            return 0;
        }
        this.l = i;
        this.j = 17;
        return 17;
    }

    @Override // com.squareup.moshi.JsonReader
    public JsonReader.Token peek() throws IOException {
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        switch (iH) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // com.squareup.moshi.JsonReader
    public JsonReader peekJson() {
        return new JsonUtf8Reader(this);
    }

    @Override // com.squareup.moshi.JsonReader
    public void promoteNameToValue() throws IOException {
        if (hasNext()) {
            this.m = nextName();
            this.j = 11;
        }
    }

    public final char q() throws IOException {
        int i;
        if (!this.h.request(1L)) {
            throw b("Unterminated escape sequence");
        }
        byte b = this.i.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            if (this.e) {
                return (char) b;
            }
            throw b("Invalid escape sequence: \\" + ((char) b));
        }
        if (!this.h.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte b3 = this.i.getByte(i2);
            char c3 = (char) (c << 4);
            if (b3 >= 48 && b3 <= 57) {
                i = b3 - 48;
            } else if (b3 >= 97 && b3 <= 102) {
                i = b3 - 87;
            } else {
                if (b3 < 65 || b3 > 70) {
                    throw b("\\u" + this.i.readUtf8(4L));
                }
                i = b3 - 55;
            }
            c = (char) (c3 + i);
        }
        this.i.skip(4L);
        return c;
    }

    public final void r(ByteString byteString) throws IOException {
        while (true) {
            long jIndexOfElement = this.h.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw b("Unterminated string");
            }
            if (this.i.getByte(jIndexOfElement) != 92) {
                this.i.skip(jIndexOfElement + 1);
                return;
            } else {
                this.i.skip(jIndexOfElement + 1);
                q();
            }
        }
    }

    public final boolean s() throws IOException {
        BufferedSource bufferedSource = this.h;
        ByteString byteString = s;
        long jIndexOf = bufferedSource.indexOf(byteString);
        boolean z = jIndexOf != -1;
        Buffer buffer = this.i;
        buffer.skip(z ? jIndexOf + ((long) byteString.size()) : buffer.size());
        return z;
    }

    @Override // com.squareup.moshi.JsonReader
    public int selectName(JsonReader.Options options) throws IOException {
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        if (iH < 12 || iH > 15) {
            return -1;
        }
        if (iH == 15) {
            return i(this.m, options);
        }
        int iSelect = this.h.select(options.b);
        if (iSelect != -1) {
            this.j = 0;
            this.c[this.a - 1] = options.a[iSelect];
            return iSelect;
        }
        String str = this.c[this.a - 1];
        String strNextName = nextName();
        int i = i(strNextName, options);
        if (i == -1) {
            this.j = 15;
            this.m = strNextName;
            this.c[this.a - 1] = str;
        }
        return i;
    }

    @Override // com.squareup.moshi.JsonReader
    public int selectString(JsonReader.Options options) throws IOException {
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        if (iH < 8 || iH > 11) {
            return -1;
        }
        if (iH == 11) {
            return j(this.m, options);
        }
        int iSelect = this.h.select(options.b);
        if (iSelect != -1) {
            this.j = 0;
            int[] iArr = this.d;
            int i = this.a - 1;
            iArr[i] = iArr[i] + 1;
            return iSelect;
        }
        String strNextString = nextString();
        int iJ = j(strNextString, options);
        if (iJ == -1) {
            this.j = 11;
            this.m = strNextString;
            int[] iArr2 = this.d;
            int i2 = this.a - 1;
            iArr2[i2] = iArr2[i2] - 1;
        }
        return iJ;
    }

    @Override // com.squareup.moshi.JsonReader
    public void skipName() throws IOException {
        if (this.f) {
            JsonReader.Token tokenPeek = peek();
            nextName();
            throw new JsonDataException("Cannot skip unexpected " + tokenPeek + " at " + getPath());
        }
        int iH = this.j;
        if (iH == 0) {
            iH = h();
        }
        if (iH == 14) {
            u();
        } else if (iH == 13) {
            r(p);
        } else if (iH == 12) {
            r(o);
        } else if (iH != 15) {
            throw new JsonDataException("Expected a name but was " + peek() + " at path " + getPath());
        }
        this.j = 0;
        this.c[this.a - 1] = "null";
    }

    @Override // com.squareup.moshi.JsonReader
    public void skipValue() throws IOException {
        if (this.f) {
            throw new JsonDataException("Cannot skip unexpected " + peek() + " at " + getPath());
        }
        int i = 0;
        do {
            int iH = this.j;
            if (iH == 0) {
                iH = h();
            }
            if (iH == 3) {
                a(1);
            } else {
                if (iH == 1) {
                    a(3);
                } else if (iH == 4) {
                    i--;
                    if (i < 0) {
                        throw new JsonDataException("Expected a value but was " + peek() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iH == 2) {
                    i--;
                    if (i < 0) {
                        throw new JsonDataException("Expected a value but was " + peek() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iH == 14 || iH == 10) {
                    u();
                } else if (iH == 9 || iH == 13) {
                    r(p);
                } else if (iH == 8 || iH == 12) {
                    r(o);
                } else if (iH == 17) {
                    this.i.skip(this.l);
                } else if (iH == 18) {
                    throw new JsonDataException("Expected a value but was " + peek() + " at path " + getPath());
                }
                this.j = 0;
            }
            i++;
            this.j = 0;
        } while (i != 0);
        int[] iArr = this.d;
        int i2 = this.a;
        int i3 = i2 - 1;
        iArr[i3] = iArr[i3] + 1;
        this.c[i2 - 1] = "null";
    }

    public final void t() throws IOException {
        long jIndexOfElement = this.h.indexOfElement(r);
        Buffer buffer = this.i;
        buffer.skip(jIndexOfElement != -1 ? jIndexOfElement + 1 : buffer.size());
    }

    public String toString() {
        return "JsonReader(" + this.h + ")";
    }

    public final void u() throws IOException {
        long jIndexOfElement = this.h.indexOfElement(q);
        Buffer buffer = this.i;
        if (jIndexOfElement == -1) {
            jIndexOfElement = buffer.size();
        }
        buffer.skip(jIndexOfElement);
    }

    public JsonUtf8Reader(JsonUtf8Reader jsonUtf8Reader) {
        super(jsonUtf8Reader);
        this.j = 0;
        BufferedSource bufferedSourcePeek = jsonUtf8Reader.h.peek();
        this.h = bufferedSourcePeek;
        this.i = bufferedSourcePeek.getBuffer();
        this.j = jsonUtf8Reader.j;
        this.k = jsonUtf8Reader.k;
        this.l = jsonUtf8Reader.l;
        this.m = jsonUtf8Reader.m;
        try {
            bufferedSourcePeek.require(jsonUtf8Reader.i.size());
        } catch (IOException unused) {
            throw new AssertionError();
        }
    }
}
