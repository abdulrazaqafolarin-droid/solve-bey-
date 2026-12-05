package com.azure.json.implementation.jackson.core.json;

import com.azure.json.implementation.jackson.core.JsonEncoding;
import com.azure.json.implementation.jackson.core.JsonFactory;
import com.azure.json.implementation.jackson.core.JsonParser;
import com.azure.json.implementation.jackson.core.ObjectCodec;
import com.azure.json.implementation.jackson.core.format.InputAccessor;
import com.azure.json.implementation.jackson.core.format.MatchStrength;
import com.azure.json.implementation.jackson.core.io.IOContext;
import com.azure.json.implementation.jackson.core.io.MergedStream;
import com.azure.json.implementation.jackson.core.io.UTF32Reader;
import com.azure.json.implementation.jackson.core.sym.ByteQuadsCanonicalizer;
import com.azure.json.implementation.jackson.core.sym.CharsToNameCanonicalizer;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.DataInput;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class ByteSourceJsonBootstrapper {
    public static final byte UTF8_BOM_1 = -17;
    public static final byte UTF8_BOM_2 = -69;
    public static final byte UTF8_BOM_3 = -65;
    public final IOContext a;
    public final InputStream b;
    public final byte[] c;
    public int d;
    public int e;
    public final boolean f;
    public boolean g;
    public int h;

    public ByteSourceJsonBootstrapper(IOContext iOContext, InputStream inputStream) {
        this.g = true;
        this.a = iOContext;
        this.b = inputStream;
        this.c = iOContext.allocReadIOBuffer();
        this.d = 0;
        this.e = 0;
        this.f = true;
    }

    public static int e(InputAccessor inputAccessor) throws IOException {
        if (inputAccessor.hasMoreBytes()) {
            return f(inputAccessor, inputAccessor.nextByte());
        }
        return -1;
    }

    public static int f(InputAccessor inputAccessor, byte b) throws IOException {
        while (true) {
            int i = b & 255;
            if (i != 32 && i != 13 && i != 10 && i != 9) {
                return i;
            }
            if (!inputAccessor.hasMoreBytes()) {
                return -1;
            }
            b = inputAccessor.nextByte();
        }
    }

    public static MatchStrength g(InputAccessor inputAccessor, String str, MatchStrength matchStrength) throws IOException {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!inputAccessor.hasMoreBytes()) {
                return MatchStrength.INCONCLUSIVE;
            }
            if (inputAccessor.nextByte() != str.charAt(i)) {
                return MatchStrength.NO_MATCH;
            }
        }
        return matchStrength;
    }

    public static MatchStrength hasJSONFormat(InputAccessor inputAccessor) throws IOException {
        if (!inputAccessor.hasMoreBytes()) {
            return MatchStrength.INCONCLUSIVE;
        }
        byte bNextByte = inputAccessor.nextByte();
        if (bNextByte == -17) {
            if (!inputAccessor.hasMoreBytes()) {
                return MatchStrength.INCONCLUSIVE;
            }
            if (inputAccessor.nextByte() != -69) {
                return MatchStrength.NO_MATCH;
            }
            if (!inputAccessor.hasMoreBytes()) {
                return MatchStrength.INCONCLUSIVE;
            }
            if (inputAccessor.nextByte() != -65) {
                return MatchStrength.NO_MATCH;
            }
            if (!inputAccessor.hasMoreBytes()) {
                return MatchStrength.INCONCLUSIVE;
            }
            bNextByte = inputAccessor.nextByte();
        }
        int iF = f(inputAccessor, bNextByte);
        if (iF < 0) {
            return MatchStrength.INCONCLUSIVE;
        }
        if (iF == 123) {
            int iE = e(inputAccessor);
            if (iE < 0) {
                return MatchStrength.INCONCLUSIVE;
            }
            return (iE == 34 || iE == 125) ? MatchStrength.SOLID_MATCH : MatchStrength.NO_MATCH;
        }
        if (iF == 91) {
            int iE2 = e(inputAccessor);
            if (iE2 < 0) {
                return MatchStrength.INCONCLUSIVE;
            }
            return (iE2 == 93 || iE2 == 91) ? MatchStrength.SOLID_MATCH : MatchStrength.SOLID_MATCH;
        }
        MatchStrength matchStrength = MatchStrength.WEAK_MATCH;
        if (iF == 34) {
            return matchStrength;
        }
        if (iF <= 57 && iF >= 48) {
            return matchStrength;
        }
        if (iF == 45) {
            int iE3 = e(inputAccessor);
            if (iE3 < 0) {
                return MatchStrength.INCONCLUSIVE;
            }
            return (iE3 > 57 || iE3 < 48) ? MatchStrength.NO_MATCH : matchStrength;
        }
        if (iF == 110) {
            return g(inputAccessor, "ull", matchStrength);
        }
        if (iF == 116) {
            return g(inputAccessor, "rue", matchStrength);
        }
        return iF == 102 ? g(inputAccessor, "alse", matchStrength) : MatchStrength.NO_MATCH;
    }

    public static int skipUTF8BOM(DataInput dataInput) throws IOException {
        int unsignedByte = dataInput.readUnsignedByte();
        if (unsignedByte != 239) {
            return unsignedByte;
        }
        int unsignedByte2 = dataInput.readUnsignedByte();
        if (unsignedByte2 != 187) {
            throw new IOException("Unexpected byte 0x" + Integer.toHexString(unsignedByte2) + " following 0xEF; should get 0xBB as part of UTF-8 BOM");
        }
        int unsignedByte3 = dataInput.readUnsignedByte();
        if (unsignedByte3 == 191) {
            return dataInput.readUnsignedByte();
        }
        throw new IOException("Unexpected byte 0x" + Integer.toHexString(unsignedByte3) + " following 0xEF 0xBB; should get 0xBF as part of UTF-8 BOM");
    }

    public final boolean a(int i) {
        if ((65280 & i) == 0) {
            this.g = true;
        } else {
            if ((i & 255) != 0) {
                return false;
            }
            this.g = false;
        }
        this.h = 2;
        return true;
    }

    public final boolean b(int i) throws IOException {
        if ((i >> 8) == 0) {
            this.g = true;
        } else if ((16777215 & i) == 0) {
            this.g = false;
        } else if (((-16711681) & i) == 0) {
            d("3412");
        } else {
            if ((i & (-65281)) != 0) {
                return false;
            }
            d("2143");
        }
        this.h = 4;
        return true;
    }

    public final boolean c(int i) throws IOException {
        if (i == -16842752) {
            d("3412");
        } else {
            if (i == -131072) {
                this.d += 4;
                this.h = 4;
                this.g = false;
                return true;
            }
            if (i == 65279) {
                this.g = true;
                this.d += 4;
                this.h = 4;
                return true;
            }
            if (i == 65534) {
                d("2143");
            }
        }
        int i2 = i >>> 16;
        if (i2 == 65279) {
            this.d += 2;
            this.h = 2;
            this.g = true;
            return true;
        }
        if (i2 == 65534) {
            this.d += 2;
            this.h = 2;
            this.g = false;
            return true;
        }
        if ((i >>> 8) != 15711167) {
            return false;
        }
        this.d += 3;
        this.h = 1;
        this.g = true;
        return true;
    }

    public JsonParser constructParser(int i, ObjectCodec objectCodec, ByteQuadsCanonicalizer byteQuadsCanonicalizer, CharsToNameCanonicalizer charsToNameCanonicalizer, int i2) throws IOException {
        int i3 = this.d;
        JsonEncoding jsonEncodingDetectEncoding = detectEncoding();
        int i4 = this.d - i3;
        if (jsonEncodingDetectEncoding != JsonEncoding.UTF8 || !JsonFactory.Feature.CANONICALIZE_FIELD_NAMES.enabledIn(i2)) {
            return new ReaderBasedJsonParser(this.a, i, constructReader(), objectCodec, charsToNameCanonicalizer.makeChild(i2));
        }
        return new UTF8StreamJsonParser(this.a, i, this.b, objectCodec, byteQuadsCanonicalizer.makeChild(i2), this.c, this.d, this.e, i4, this.f);
    }

    public Reader constructReader() throws IOException {
        JsonEncoding encoding = this.a.getEncoding();
        int iBits = encoding.bits();
        if (iBits != 8 && iBits != 16) {
            if (iBits != 32) {
                throw new RuntimeException("Internal error");
            }
            IOContext iOContext = this.a;
            return new UTF32Reader(iOContext, this.b, this.c, this.d, this.e, iOContext.getEncoding().isBigEndian());
        }
        InputStream mergedStream = this.b;
        if (mergedStream == null) {
            mergedStream = new ByteArrayInputStream(this.c, this.d, this.e);
        } else if (this.d < this.e) {
            mergedStream = new MergedStream(this.a, mergedStream, this.c, this.d, this.e);
        }
        return new InputStreamReader(mergedStream, encoding.getJavaName());
    }

    public final void d(String str) throws IOException {
        throw new CharConversionException("Unsupported UCS-4 endianness (" + str + ") detected");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    public JsonEncoding detectEncoding() throws IOException {
        int i;
        JsonEncoding jsonEncoding;
        if (ensureLoaded(4)) {
            byte[] bArr = this.c;
            int i2 = this.d;
            int i3 = (bArr[i2 + 3] & 255) | (bArr[i2] << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
            if (c(i3) || b(i3) || a(i3 >>> 16)) {
                i = this.h;
                if (i != 1) {
                    jsonEncoding = JsonEncoding.UTF8;
                } else if (i != 2) {
                    if (i == 4) {
                        throw new RuntimeException("Internal error");
                    }
                    if (this.g) {
                        jsonEncoding = JsonEncoding.UTF32_BE;
                    } else {
                        jsonEncoding = JsonEncoding.UTF32_LE;
                    }
                } else if (this.g) {
                    jsonEncoding = JsonEncoding.UTF16_BE;
                } else {
                    jsonEncoding = JsonEncoding.UTF16_LE;
                }
            } else {
                jsonEncoding = JsonEncoding.UTF8;
            }
        } else {
            if (ensureLoaded(2)) {
                byte[] bArr2 = this.c;
                int i4 = this.d;
                if (a((bArr2[i4 + 1] & 255) | ((bArr2[i4] & 255) << 8))) {
                    i = this.h;
                    if (i != 1) {
                        jsonEncoding = JsonEncoding.UTF8;
                    } else if (i != 2) {
                        if (i == 4) {
                            throw new RuntimeException("Internal error");
                        }
                        if (this.g) {
                            jsonEncoding = JsonEncoding.UTF32_BE;
                        } else {
                            jsonEncoding = JsonEncoding.UTF32_LE;
                        }
                    } else if (this.g) {
                        jsonEncoding = JsonEncoding.UTF16_BE;
                    } else {
                        jsonEncoding = JsonEncoding.UTF16_LE;
                    }
                }
            }
            jsonEncoding = JsonEncoding.UTF8;
        }
        this.a.setEncoding(jsonEncoding);
        return jsonEncoding;
    }

    public boolean ensureLoaded(int i) throws IOException {
        int i2;
        int i3 = this.e - this.d;
        while (i3 < i) {
            InputStream inputStream = this.b;
            if (inputStream == null) {
                i2 = -1;
            } else {
                byte[] bArr = this.c;
                int i4 = this.e;
                i2 = inputStream.read(bArr, i4, bArr.length - i4);
            }
            if (i2 < 1) {
                return false;
            }
            this.e += i2;
            i3 += i2;
        }
        return true;
    }

    public ByteSourceJsonBootstrapper(IOContext iOContext, byte[] bArr, int i, int i2) {
        this.g = true;
        this.a = iOContext;
        this.b = null;
        this.c = bArr;
        this.d = i;
        this.e = i + i2;
        this.f = false;
    }
}
