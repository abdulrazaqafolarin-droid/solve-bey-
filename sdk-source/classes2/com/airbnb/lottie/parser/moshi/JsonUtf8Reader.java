package com.airbnb.lottie.parser.moshi;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class JsonUtf8Reader extends JsonReader {
    public static final ByteString n = ByteString.encodeUtf8("'\\");
    public static final ByteString o = ByteString.encodeUtf8("\"\\");
    public static final ByteString p = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
    public static final ByteString q = ByteString.encodeUtf8("\n\r");
    public static final ByteString r = ByteString.encodeUtf8("*/");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BufferedSource f605h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Buffer f606i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f607j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f608k;
    public int l;

    @Nullable
    public String m;

    public JsonUtf8Reader(BufferedSource bufferedSource) {
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.f605h = bufferedSource;
        this.f606i = bufferedSource.buffer();
        b(6);
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void beginArray() throws IOException {
        int iK = this.f607j;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 3) {
            b(1);
            this.d[this.a - 1] = 0;
            this.f607j = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + peek() + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void beginObject() throws IOException {
        int iK = this.f607j;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 1) {
            b(3);
            this.f607j = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + peek() + " at path " + getPath());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f607j = 0;
        this.b[0] = 8;
        this.a = 1;
        this.f606i.clear();
        this.f605h.close();
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void endArray() throws IOException {
        int iK = this.f607j;
        if (iK == 0) {
            iK = k();
        }
        if (iK != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + peek() + " at path " + getPath());
        }
        int i2 = this.a;
        this.a = i2 - 1;
        int[] iArr = this.d;
        int i3 = i2 - 2;
        iArr[i3] = iArr[i3] + 1;
        this.f607j = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void endObject() throws IOException {
        int iK = this.f607j;
        if (iK == 0) {
            iK = k();
        }
        if (iK != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + peek() + " at path " + getPath());
        }
        int i2 = this.a;
        int i3 = i2 - 1;
        this.a = i3;
        this.c[i3] = null;
        int[] iArr = this.d;
        int i4 = i2 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.f607j = 0;
    }

    public final void h() throws IOException {
        if (!this.e) {
            throw d("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public boolean hasNext() throws IOException {
        int iK = this.f607j;
        if (iK == 0) {
            iK = k();
        }
        return (iK == 2 || iK == 4 || iK == 18) ? false : true;
    }

    public final int k() throws IOException {
        int[] iArr = this.b;
        int i2 = this.a;
        int i3 = iArr[i2 - 1];
        if (i3 == 1) {
            iArr[i2 - 1] = 2;
        } else if (i3 == 2) {
            int iN = n(true);
            this.f606i.readByte();
            if (iN != 44) {
                if (iN != 59) {
                    if (iN != 93) {
                        throw d("Unterminated array");
                    }
                    this.f607j = 4;
                    return 4;
                }
                h();
            }
        } else {
            if (i3 == 3 || i3 == 5) {
                iArr[i2 - 1] = 4;
                if (i3 == 5) {
                    int iN2 = n(true);
                    this.f606i.readByte();
                    if (iN2 != 44) {
                        if (iN2 != 59) {
                            if (iN2 != 125) {
                                throw d("Unterminated object");
                            }
                            this.f607j = 2;
                            return 2;
                        }
                        h();
                    }
                }
                int iN3 = n(true);
                if (iN3 == 34) {
                    this.f606i.readByte();
                    this.f607j = 13;
                    return 13;
                }
                if (iN3 == 39) {
                    this.f606i.readByte();
                    h();
                    this.f607j = 12;
                    return 12;
                }
                if (iN3 != 125) {
                    h();
                    if (!m((char) iN3)) {
                        throw d("Expected name");
                    }
                    this.f607j = 14;
                    return 14;
                }
                if (i3 == 5) {
                    throw d("Expected name");
                }
                this.f606i.readByte();
                this.f607j = 2;
                return 2;
            }
            if (i3 == 4) {
                iArr[i2 - 1] = 5;
                int iN4 = n(true);
                this.f606i.readByte();
                if (iN4 != 58) {
                    if (iN4 != 61) {
                        throw d("Expected ':'");
                    }
                    h();
                    if (this.f605h.request(1L) && this.f606i.getByte(0L) == 62) {
                        this.f606i.readByte();
                    }
                }
            } else if (i3 == 6) {
                iArr[i2 - 1] = 7;
            } else if (i3 == 7) {
                if (n(false) == -1) {
                    this.f607j = 18;
                    return 18;
                }
                h();
            } else if (i3 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iN5 = n(true);
        if (iN5 == 34) {
            this.f606i.readByte();
            this.f607j = 9;
            return 9;
        }
        if (iN5 == 39) {
            h();
            this.f606i.readByte();
            this.f607j = 8;
            return 8;
        }
        if (iN5 != 44 && iN5 != 59) {
            if (iN5 == 91) {
                this.f606i.readByte();
                this.f607j = 3;
                return 3;
            }
            if (iN5 != 93) {
                if (iN5 == 123) {
                    this.f606i.readByte();
                    this.f607j = 1;
                    return 1;
                }
                int iQ = q();
                if (iQ != 0) {
                    return iQ;
                }
                int iR = r();
                if (iR != 0) {
                    return iR;
                }
                if (!m(this.f606i.getByte(0L))) {
                    throw d("Expected value");
                }
                h();
                this.f607j = 10;
                return 10;
            }
            if (i3 == 1) {
                this.f606i.readByte();
                this.f607j = 4;
                return 4;
            }
        }
        if (i3 != 1 && i3 != 2) {
            throw d("Unexpected value");
        }
        h();
        this.f607j = 7;
        return 7;
    }

    public final int l(String str, JsonReader.Options options) {
        int length = options.a.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(options.a[i2])) {
                this.f607j = 0;
                this.c[this.a - 1] = str;
                return i2;
            }
        }
        return -1;
    }

    public final boolean m(int i2) throws IOException {
        if (i2 == 9 || i2 == 10 || i2 == 12 || i2 == 13 || i2 == 32) {
            return false;
        }
        if (i2 != 35) {
            if (i2 == 44) {
                return false;
            }
            if (i2 != 47 && i2 != 61) {
                if (i2 == 123 || i2 == 125 || i2 == 58) {
                    return false;
                }
                if (i2 != 59) {
                    switch (i2) {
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
        h();
        return false;
    }

    public final int n(boolean z) throws IOException {
        byte b;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (!this.f605h.request(i3)) {
                    if (z) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                b = this.f606i.getByte(i2);
                if (b == 10 || b == 32 || b == 13 || b == 9) {
                    i2 = i3;
                }
            }
            this.f606i.skip(i2);
            if (b == 47) {
                if (!this.f605h.request(2L)) {
                    return b;
                }
                h();
                byte b2 = this.f606i.getByte(1L);
                if (b2 == 42) {
                    this.f606i.readByte();
                    this.f606i.readByte();
                    if (!u()) {
                        throw d("Unterminated comment");
                    }
                } else {
                    if (b2 != 47) {
                        return b;
                    }
                    this.f606i.readByte();
                    this.f606i.readByte();
                    v();
                }
            } else {
                if (b != 35) {
                    return b;
                }
                h();
                v();
            }
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public boolean nextBoolean() throws IOException {
        int iK = this.f607j;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 5) {
            this.f607j = 0;
            int[] iArr = this.d;
            int i2 = this.a - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        }
        if (iK == 6) {
            this.f607j = 0;
            int[] iArr2 = this.d;
            int i3 = this.a - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + peek() + " at path " + getPath());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public double nextDouble() throws IOException {
        int iK = this.f607j;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 16) {
            this.f607j = 0;
            int[] iArr = this.d;
            int i2 = this.a - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f608k;
        }
        if (iK == 17) {
            this.m = this.f606i.readUtf8(this.l);
        } else if (iK == 9) {
            this.m = o(o);
        } else if (iK == 8) {
            this.m = o(n);
        } else if (iK == 10) {
            this.m = p();
        } else if (iK != 11) {
            throw new JsonDataException("Expected a double but was " + peek() + " at path " + getPath());
        }
        this.f607j = 11;
        try {
            double d = Double.parseDouble(this.m);
            if (this.e || !(Double.isNaN(d) || Double.isInfinite(d))) {
                this.m = null;
                this.f607j = 0;
                int[] iArr2 = this.d;
                int i3 = this.a - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return d;
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.m + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public int nextInt() throws IOException {
        int iK = this.f607j;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 16) {
            long j2 = this.f608k;
            int i2 = (int) j2;
            if (j2 == i2) {
                this.f607j = 0;
                int[] iArr = this.d;
                int i3 = this.a - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new JsonDataException("Expected an int but was " + this.f608k + " at path " + getPath());
        }
        if (iK == 17) {
            this.m = this.f606i.readUtf8(this.l);
        } else if (iK == 9 || iK == 8) {
            String strO = iK == 9 ? o(o) : o(n);
            this.m = strO;
            try {
                int i4 = Integer.parseInt(strO);
                this.f607j = 0;
                int[] iArr2 = this.d;
                int i5 = this.a - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return i4;
            } catch (NumberFormatException unused) {
            }
        } else if (iK != 11) {
            throw new JsonDataException("Expected an int but was " + peek() + " at path " + getPath());
        }
        this.f607j = 11;
        try {
            double d = Double.parseDouble(this.m);
            int i6 = (int) d;
            if (i6 == d) {
                this.m = null;
                this.f607j = 0;
                int[] iArr3 = this.d;
                int i7 = this.a - 1;
                iArr3[i7] = iArr3[i7] + 1;
                return i6;
            }
            throw new JsonDataException("Expected an int but was " + this.m + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.m + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public String nextName() throws IOException {
        String strO;
        int iK = this.f607j;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 14) {
            strO = p();
        } else if (iK == 13) {
            strO = o(o);
        } else if (iK == 12) {
            strO = o(n);
        } else {
            if (iK != 15) {
                throw new JsonDataException("Expected a name but was " + peek() + " at path " + getPath());
            }
            strO = this.m;
        }
        this.f607j = 0;
        this.c[this.a - 1] = strO;
        return strO;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public String nextString() throws IOException {
        String utf8;
        int iK = this.f607j;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 10) {
            utf8 = p();
        } else if (iK == 9) {
            utf8 = o(o);
        } else if (iK == 8) {
            utf8 = o(n);
        } else if (iK == 11) {
            utf8 = this.m;
            this.m = null;
        } else if (iK == 16) {
            utf8 = Long.toString(this.f608k);
        } else {
            if (iK != 17) {
                throw new JsonDataException("Expected a string but was " + peek() + " at path " + getPath());
            }
            utf8 = this.f606i.readUtf8(this.l);
        }
        this.f607j = 0;
        int[] iArr = this.d;
        int i2 = this.a - 1;
        iArr[i2] = iArr[i2] + 1;
        return utf8;
    }

    public final String o(ByteString byteString) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jIndexOfElement = this.f605h.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw d("Unterminated string");
            }
            if (this.f606i.getByte(jIndexOfElement) != 92) {
                if (sb == null) {
                    String utf8 = this.f606i.readUtf8(jIndexOfElement);
                    this.f606i.readByte();
                    return utf8;
                }
                sb.append(this.f606i.readUtf8(jIndexOfElement));
                this.f606i.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.f606i.readUtf8(jIndexOfElement));
            this.f606i.readByte();
            sb.append(s());
        }
    }

    public final String p() throws IOException {
        long jIndexOfElement = this.f605h.indexOfElement(p);
        return jIndexOfElement != -1 ? this.f606i.readUtf8(jIndexOfElement) : this.f606i.readUtf8();
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public JsonReader.Token peek() throws IOException {
        int iK = this.f607j;
        if (iK == 0) {
            iK = k();
        }
        switch (iK) {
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

    public final int q() throws IOException {
        String str;
        String str2;
        int i2;
        byte b = this.f606i.getByte(0L);
        if (b == 116 || b == 84) {
            str = "true";
            str2 = "TRUE";
            i2 = 5;
        } else if (b == 102 || b == 70) {
            str = "false";
            str2 = "FALSE";
            i2 = 6;
        } else {
            if (b != 110 && b != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i2 = 7;
        }
        int length = str.length();
        int i3 = 1;
        while (i3 < length) {
            int i4 = i3 + 1;
            if (!this.f605h.request(i4)) {
                return 0;
            }
            char c = this.f606i.getByte(i3);
            if (c != str.charAt(i3) && c != str2.charAt(i3)) {
                return 0;
            }
            i3 = i4;
        }
        if (this.f605h.request(length + 1) && m(this.f606i.getByte(length))) {
            return 0;
        }
        this.f606i.skip(length);
        this.f607j = i2;
        return i2;
    }

    public final int r() throws IOException {
        char c;
        boolean z = true;
        long j2 = 0;
        int i2 = 0;
        char c2 = 0;
        boolean z2 = false;
        boolean z3 = true;
        while (true) {
            int i3 = i2 + 1;
            if (!this.f605h.request(i3)) {
                break;
            }
            byte b = this.f606i.getByte(i2);
            if (b != 43) {
                if (b == 69 || b == 101) {
                    if (c2 != 2 && c2 != 4) {
                        return 0;
                    }
                    c2 = 5;
                } else if (b == 45) {
                    c = 6;
                    if (c2 == 0) {
                        c2 = 1;
                        z2 = true;
                    } else if (c2 != 5) {
                        return 0;
                    }
                } else if (b != 46) {
                    if (b < 48 || b > 57) {
                        if (!m(b)) {
                            break;
                        }
                        return 0;
                    }
                    if (c2 == z || c2 == 0) {
                        j2 = -(b - 48);
                        c2 = 2;
                    } else if (c2 == 2) {
                        if (j2 == 0) {
                            return 0;
                        }
                        long j3 = (10 * j2) - ((long) (b - 48));
                        z3 &= j2 > com.applovin.shadow.okio.internal.Buffer.OVERFLOW_ZONE || (j2 == com.applovin.shadow.okio.internal.Buffer.OVERFLOW_ZONE && j3 < j2);
                        j2 = j3;
                    } else if (c2 == 3) {
                        c2 = 4;
                    } else if (c2 == 5 || c2 == 6) {
                        c2 = 7;
                    }
                } else {
                    if (c2 != 2) {
                        return 0;
                    }
                    c2 = 3;
                }
                i2 = i3;
                z = true;
            } else {
                c = 6;
                if (c2 != 5) {
                    return 0;
                }
            }
            c2 = c;
            i2 = i3;
            z = true;
        }
        if (c2 == 2 && z3 && ((j2 != Long.MIN_VALUE || z2) && (j2 != 0 || !z2))) {
            if (!z2) {
                j2 = -j2;
            }
            this.f608k = j2;
            this.f606i.skip(i2);
            this.f607j = 16;
            return 16;
        }
        if (c2 != 2 && c2 != 4 && c2 != 7) {
            return 0;
        }
        this.l = i2;
        this.f607j = 17;
        return 17;
    }

    public final char s() throws IOException {
        int i2;
        if (!this.f605h.request(1L)) {
            throw d("Unterminated escape sequence");
        }
        byte b = this.f606i.readByte();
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
            throw d("Invalid escape sequence: \\" + ((char) b));
        }
        if (!this.f605h.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            byte b2 = this.f606i.getByte(i3);
            char c2 = (char) (c << 4);
            if (b2 >= 48 && b2 <= 57) {
                i2 = b2 - 48;
            } else if (b2 >= 97 && b2 <= 102) {
                i2 = b2 - 87;
            } else {
                if (b2 < 65 || b2 > 70) {
                    throw d("\\u" + this.f606i.readUtf8(4L));
                }
                i2 = b2 - 55;
            }
            c = (char) (c2 + i2);
        }
        this.f606i.skip(4L);
        return c;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public int selectName(JsonReader.Options options) throws IOException {
        int iK = this.f607j;
        if (iK == 0) {
            iK = k();
        }
        if (iK < 12 || iK > 15) {
            return -1;
        }
        if (iK == 15) {
            return l(this.m, options);
        }
        int iSelect = this.f605h.select(options.b);
        if (iSelect != -1) {
            this.f607j = 0;
            this.c[this.a - 1] = options.a[iSelect];
            return iSelect;
        }
        String str = this.c[this.a - 1];
        String strNextName = nextName();
        int iL = l(strNextName, options);
        if (iL == -1) {
            this.f607j = 15;
            this.m = strNextName;
            this.c[this.a - 1] = str;
        }
        return iL;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void skipName() throws IOException {
        if (this.f) {
            throw new JsonDataException("Cannot skip unexpected " + peek() + " at " + getPath());
        }
        int iK = this.f607j;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 14) {
            w();
        } else if (iK == 13) {
            t(o);
        } else if (iK == 12) {
            t(n);
        } else if (iK != 15) {
            throw new JsonDataException("Expected a name but was " + peek() + " at path " + getPath());
        }
        this.f607j = 0;
        this.c[this.a - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    public void skipValue() throws IOException {
        if (this.f) {
            throw new JsonDataException("Cannot skip unexpected " + peek() + " at " + getPath());
        }
        int i2 = 0;
        do {
            int iK = this.f607j;
            if (iK == 0) {
                iK = k();
            }
            if (iK == 3) {
                b(1);
            } else {
                if (iK == 1) {
                    b(3);
                } else if (iK == 4) {
                    i2--;
                    if (i2 < 0) {
                        throw new JsonDataException("Expected a value but was " + peek() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iK == 2) {
                    i2--;
                    if (i2 < 0) {
                        throw new JsonDataException("Expected a value but was " + peek() + " at path " + getPath());
                    }
                    this.a--;
                } else if (iK == 14 || iK == 10) {
                    w();
                } else if (iK == 9 || iK == 13) {
                    t(o);
                } else if (iK == 8 || iK == 12) {
                    t(n);
                } else if (iK == 17) {
                    this.f606i.skip(this.l);
                } else if (iK == 18) {
                    throw new JsonDataException("Expected a value but was " + peek() + " at path " + getPath());
                }
                this.f607j = 0;
            }
            i2++;
            this.f607j = 0;
        } while (i2 != 0);
        int[] iArr = this.d;
        int i3 = this.a;
        int i4 = i3 - 1;
        iArr[i4] = iArr[i4] + 1;
        this.c[i3 - 1] = "null";
    }

    public final void t(ByteString byteString) throws IOException {
        while (true) {
            long jIndexOfElement = this.f605h.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                throw d("Unterminated string");
            }
            if (this.f606i.getByte(jIndexOfElement) != 92) {
                this.f606i.skip(jIndexOfElement + 1);
                return;
            } else {
                this.f606i.skip(jIndexOfElement + 1);
                s();
            }
        }
    }

    public String toString() {
        return "JsonReader(" + this.f605h + ")";
    }

    public final boolean u() throws IOException {
        BufferedSource bufferedSource = this.f605h;
        ByteString byteString = r;
        long jIndexOf = bufferedSource.indexOf(byteString);
        boolean z = jIndexOf != -1;
        Buffer buffer = this.f606i;
        buffer.skip(z ? jIndexOf + ((long) byteString.size()) : buffer.size());
        return z;
    }

    public final void v() throws IOException {
        long jIndexOfElement = this.f605h.indexOfElement(q);
        Buffer buffer = this.f606i;
        buffer.skip(jIndexOfElement != -1 ? jIndexOfElement + 1 : buffer.size());
    }

    public final void w() throws IOException {
        long jIndexOfElement = this.f605h.indexOfElement(p);
        Buffer buffer = this.f606i;
        if (jIndexOfElement == -1) {
            jIndexOfElement = buffer.size();
        }
        buffer.skip(jIndexOfElement);
    }
}
