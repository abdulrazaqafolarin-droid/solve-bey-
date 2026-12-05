package com.azure.json.implementation.jackson.core.json;

import com.azure.json.implementation.jackson.core.Base64Variant;
import com.azure.json.implementation.jackson.core.JsonLocation;
import com.azure.json.implementation.jackson.core.JsonParseException;
import com.azure.json.implementation.jackson.core.JsonParser;
import com.azure.json.implementation.jackson.core.JsonToken;
import com.azure.json.implementation.jackson.core.ObjectCodec;
import com.azure.json.implementation.jackson.core.SerializableString;
import com.azure.json.implementation.jackson.core.StreamReadCapability;
import com.azure.json.implementation.jackson.core.base.ParserBase;
import com.azure.json.implementation.jackson.core.base.ParserMinimalBase;
import com.azure.json.implementation.jackson.core.io.CharTypes;
import com.azure.json.implementation.jackson.core.io.IOContext;
import com.azure.json.implementation.jackson.core.sym.ByteQuadsCanonicalizer;
import com.azure.json.implementation.jackson.core.util.ByteArrayBuilder;
import com.azure.json.implementation.jackson.core.util.JacksonFeatureSet;
import com.facebook.internal.ServerProtocol;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class UTF8StreamJsonParser extends ParserBase {
    protected boolean _bufferRecyclable;
    protected byte[] _inputBuffer;
    protected InputStream _inputStream;
    protected int _nameStartCol;
    protected int _nameStartOffset;
    protected int _nameStartRow;
    protected ObjectCodec _objectCodec;
    protected int[] _quadBuffer;
    protected final ByteQuadsCanonicalizer _symbols;
    protected boolean _tokenIncomplete;
    public int a;
    public static final int b = JsonParser.Feature.ALLOW_TRAILING_COMMA.getMask();
    public static final int c = JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS.getMask();
    public static final int d = JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS.getMask();
    public static final int e = JsonParser.Feature.ALLOW_MISSING_VALUES.getMask();
    public static final int f = JsonParser.Feature.ALLOW_SINGLE_QUOTES.getMask();
    public static final int g = JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES.getMask();
    public static final int h = JsonParser.Feature.ALLOW_COMMENTS.getMask();
    public static final int i = JsonParser.Feature.ALLOW_YAML_COMMENTS.getMask();
    public static final int[] j = CharTypes.getInputCodeUtf8();
    protected static final int[] _icLatin1 = CharTypes.getInputCodeLatin1();

    @Deprecated
    public UTF8StreamJsonParser(IOContext iOContext, int i2, InputStream inputStream, ObjectCodec objectCodec, ByteQuadsCanonicalizer byteQuadsCanonicalizer, byte[] bArr, int i3, int i4, boolean z2) {
        this(iOContext, i2, inputStream, objectCodec, byteQuadsCanonicalizer, bArr, i3, i4, 0, z2);
    }

    private final void A() throws IOException {
        int[] inputCodeComment = CharTypes.getInputCodeComment();
        while (true) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                return;
            }
            byte[] bArr = this._inputBuffer;
            int i2 = this._inputPtr;
            int i3 = i2 + 1;
            this._inputPtr = i3;
            int i4 = bArr[i2] & 255;
            int i5 = inputCodeComment[i4];
            if (i5 != 0) {
                if (i5 == 2) {
                    B();
                } else if (i5 == 3) {
                    C();
                } else if (i5 == 4) {
                    D(i4);
                } else if (i5 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = i3;
                    return;
                } else if (i5 == 13) {
                    _skipCR();
                    return;
                } else if (i5 != 42 && i5 < 0) {
                    _reportInvalidChar(i4);
                }
            }
        }
    }

    private final void B() throws IOException {
        if (this._inputPtr >= this._inputEnd) {
            _loadMoreGuaranteed();
        }
        byte[] bArr = this._inputBuffer;
        int i2 = this._inputPtr;
        int i3 = i2 + 1;
        this._inputPtr = i3;
        byte b2 = bArr[i2];
        if ((b2 & 192) != 128) {
            _reportInvalidOther(b2 & 255, i3);
        }
    }

    private final void C() throws IOException {
        if (this._inputPtr >= this._inputEnd) {
            _loadMoreGuaranteed();
        }
        byte[] bArr = this._inputBuffer;
        int i2 = this._inputPtr;
        int i3 = i2 + 1;
        this._inputPtr = i3;
        byte b2 = bArr[i2];
        if ((b2 & 192) != 128) {
            _reportInvalidOther(b2 & 255, i3);
        }
        if (this._inputPtr >= this._inputEnd) {
            _loadMoreGuaranteed();
        }
        byte[] bArr2 = this._inputBuffer;
        int i4 = this._inputPtr;
        int i5 = i4 + 1;
        this._inputPtr = i5;
        byte b3 = bArr2[i4];
        if ((b3 & 192) != 128) {
            _reportInvalidOther(b3 & 255, i5);
        }
    }

    private final int E() throws IOException {
        while (true) {
            int i2 = this._inputPtr;
            if (i2 >= this._inputEnd) {
                return F();
            }
            byte[] bArr = this._inputBuffer;
            int i3 = i2 + 1;
            this._inputPtr = i3;
            int i4 = bArr[i2] & 255;
            if (i4 > 32) {
                if (i4 != 47 && i4 != 35) {
                    return i4;
                }
                this._inputPtr = i2;
                return F();
            }
            if (i4 != 32) {
                if (i4 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = i3;
                } else if (i4 == 13) {
                    _skipCR();
                } else if (i4 != 9) {
                    _throwInvalidSpace(i4);
                }
            }
        }
    }

    private final int G() throws IOException {
        if (this._inputPtr >= this._inputEnd && !_loadMore()) {
            return _eofAsNextChar();
        }
        byte[] bArr = this._inputBuffer;
        int i2 = this._inputPtr;
        int i3 = i2 + 1;
        this._inputPtr = i3;
        int i4 = bArr[i2] & 255;
        if (i4 > 32) {
            if (i4 != 47 && i4 != 35) {
                return i4;
            }
            this._inputPtr = i2;
            return H();
        }
        if (i4 != 32) {
            if (i4 == 10) {
                this._currInputRow++;
                this._currInputRowStart = i3;
            } else if (i4 == 13) {
                _skipCR();
            } else if (i4 != 9) {
                _throwInvalidSpace(i4);
            }
        }
        while (true) {
            int i5 = this._inputPtr;
            if (i5 >= this._inputEnd) {
                return H();
            }
            byte[] bArr2 = this._inputBuffer;
            int i6 = i5 + 1;
            this._inputPtr = i6;
            int i7 = bArr2[i5] & 255;
            if (i7 > 32) {
                if (i7 != 47 && i7 != 35) {
                    return i7;
                }
                this._inputPtr = i5;
                return H();
            }
            if (i7 != 32) {
                if (i7 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = i6;
                } else if (i7 == 13) {
                    _skipCR();
                } else if (i7 != 9) {
                    _throwInvalidSpace(i7);
                }
            }
        }
    }

    private final int H() throws IOException {
        while (true) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                return _eofAsNextChar();
            }
            byte[] bArr = this._inputBuffer;
            int i2 = this._inputPtr;
            int i3 = i2 + 1;
            this._inputPtr = i3;
            int i4 = bArr[i2] & 255;
            if (i4 > 32) {
                if (i4 == 47) {
                    z();
                } else if (i4 != 35 || !I()) {
                    return i4;
                }
            } else if (i4 != 32) {
                if (i4 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = i3;
                } else if (i4 == 13) {
                    _skipCR();
                } else if (i4 != 9) {
                    _throwInvalidSpace(i4);
                }
            }
        }
    }

    private final boolean I() throws IOException {
        if ((this._features & i) == 0) {
            return false;
        }
        A();
        return true;
    }

    private final void J() {
        this._tokenInputRow = this._currInputRow;
        int i2 = this._inputPtr;
        this._tokenInputTotal = this._currInputProcessed + ((long) i2);
        this._tokenInputCol = i2 - this._currInputRowStart;
    }

    private final void K() {
        this._nameStartRow = this._currInputRow;
        int i2 = this._inputPtr;
        this._nameStartOffset = i2;
        this._nameStartCol = i2 - this._currInputRowStart;
    }

    private final void M(int i2) throws IOException {
        int i3 = this._inputPtr + 1;
        this._inputPtr = i3;
        if (i2 != 9) {
            if (i2 == 10) {
                this._currInputRow++;
                this._currInputRowStart = i3;
            } else if (i2 == 13) {
                _skipCR();
            } else if (i2 != 32) {
                _reportMissingRootWS(i2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b9 A[PHI: r5 r14
  0x00b9: PHI (r5v17 int) = (r5v16 int), (r5v28 int) binds: [B:28:0x0082, B:37:0x00b4] A[DONT_GENERATE, DONT_INLINE]
  0x00b9: PHI (r14v6 int) = (r14v5 int), (r14v15 int) binds: [B:28:0x0082, B:37:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    private final String N(int[] iArr, int i2, int i3) throws JsonParseException {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13 = ((i2 << 2) - 4) + i3;
        if (i3 < 4) {
            int i14 = i2 - 1;
            i4 = iArr[i14];
            iArr[i14] = i4 << ((4 - i3) << 3);
        } else {
            i4 = 0;
        }
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int i15 = 0;
        int i16 = 0;
        while (i15 < i13) {
            int i17 = iArr[i15 >> 2] >> ((3 - (i15 & 3)) << 3);
            int i18 = i17 & 255;
            int i19 = i15 + 1;
            if (i18 > 127) {
                if ((i17 & 224) == 192) {
                    i5 = i17 & 31;
                } else {
                    if ((i17 & 240) == 224) {
                        i5 = i17 & 15;
                        i6 = 2;
                    } else if ((i17 & 248) == 240) {
                        i5 = i17 & 7;
                        i6 = 3;
                    } else {
                        _reportInvalidInitial(i18);
                        i5 = 1;
                    }
                    if (i19 + i6 > i13) {
                        _reportInvalidEOF(" in field name", JsonToken.FIELD_NAME);
                    }
                    i7 = iArr[i19 >> 2] >> ((3 - (i19 & 3)) << 3);
                    i19 = i15 + 2;
                    if ((i7 & 192) != 128) {
                        _reportInvalidOther(i7);
                    }
                    i8 = (i5 << 6) | (i7 & 63);
                    if (i6 > 1) {
                        i10 = iArr[i19 >> 2] >> ((3 - (i19 & 3)) << 3);
                        i19 = i15 + 3;
                        if ((i10 & 192) != 128) {
                            _reportInvalidOther(i10);
                        }
                        i11 = (i8 << 6) | (i10 & 63);
                        if (i6 > 2) {
                            i12 = iArr[i19 >> 2] >> ((3 - (i19 & 3)) << 3);
                            i19 = i15 + 4;
                            if ((i12 & 192) != 128) {
                                _reportInvalidOther(i12 & 255);
                            }
                            i8 = (i11 << 6) | (i12 & 63);
                            i18 = i8;
                            i9 = 2;
                        } else {
                            i18 = i11;
                            i9 = 2;
                        }
                    } else {
                        i18 = i8;
                        i9 = 2;
                    }
                    if (i6 > i9) {
                        int i20 = i18 - 65536;
                        if (i16 >= cArrEmptyAndGetCurrentSegment.length) {
                            cArrEmptyAndGetCurrentSegment = this._textBuffer.expandCurrentSegment();
                        }
                        cArrEmptyAndGetCurrentSegment[i16] = (char) ((i20 >> 10) + 55296);
                        i18 = (i20 & 1023) | 56320;
                        i16++;
                    }
                }
                i6 = 1;
                if (i19 + i6 > i13) {
                    _reportInvalidEOF(" in field name", JsonToken.FIELD_NAME);
                }
                i7 = iArr[i19 >> 2] >> ((3 - (i19 & 3)) << 3);
                i19 = i15 + 2;
                if ((i7 & 192) != 128) {
                    _reportInvalidOther(i7);
                }
                i8 = (i5 << 6) | (i7 & 63);
                if (i6 > 1) {
                    i10 = iArr[i19 >> 2] >> ((3 - (i19 & 3)) << 3);
                    i19 = i15 + 3;
                    if ((i10 & 192) != 128) {
                        _reportInvalidOther(i10);
                    }
                    i11 = (i8 << 6) | (i10 & 63);
                    if (i6 > 2) {
                        i12 = iArr[i19 >> 2] >> ((3 - (i19 & 3)) << 3);
                        i19 = i15 + 4;
                        if ((i12 & 192) != 128) {
                            _reportInvalidOther(i12 & 255);
                        }
                        i8 = (i11 << 6) | (i12 & 63);
                        i18 = i8;
                        i9 = 2;
                    } else {
                        i18 = i11;
                        i9 = 2;
                    }
                } else {
                    i18 = i8;
                    i9 = 2;
                }
                if (i6 > i9) {
                    int i21 = i18 - 65536;
                    if (i16 >= cArrEmptyAndGetCurrentSegment.length) {
                        cArrEmptyAndGetCurrentSegment = this._textBuffer.expandCurrentSegment();
                    }
                    cArrEmptyAndGetCurrentSegment[i16] = (char) ((i21 >> 10) + 55296);
                    i18 = (i21 & 1023) | 56320;
                    i16++;
                }
            }
            i15 = i19;
            if (i16 >= cArrEmptyAndGetCurrentSegment.length) {
                cArrEmptyAndGetCurrentSegment = this._textBuffer.expandCurrentSegment();
            }
            cArrEmptyAndGetCurrentSegment[i16] = (char) i18;
            i16++;
        }
        String str = new String(cArrEmptyAndGetCurrentSegment, 0, i16);
        if (i3 < 4) {
            iArr[i2 - 1] = i4;
        }
        return this._symbols.addName(str, iArr, i2);
    }

    private final String O(int i2, int i3) throws JsonParseException {
        int i_padLastQuad = _padLastQuad(i2, i3);
        String strFindName = this._symbols.findName(i_padLastQuad);
        if (strFindName != null) {
            return strFindName;
        }
        int[] iArr = this._quadBuffer;
        iArr[0] = i_padLastQuad;
        return N(iArr, 1, i3);
    }

    private final String P(int i2, int i3, int i4) throws JsonParseException {
        int i_padLastQuad = _padLastQuad(i3, i4);
        String strFindName = this._symbols.findName(i2, i_padLastQuad);
        if (strFindName != null) {
            return strFindName;
        }
        int[] iArr = this._quadBuffer;
        iArr[0] = i2;
        iArr[1] = i_padLastQuad;
        return N(iArr, 2, i4);
    }

    private final String Q(int i2, int i3, int i4, int i5) throws JsonParseException {
        int i_padLastQuad = _padLastQuad(i4, i5);
        String strFindName = this._symbols.findName(i2, i3, i_padLastQuad);
        if (strFindName != null) {
            return strFindName;
        }
        int[] iArr = this._quadBuffer;
        iArr[0] = i2;
        iArr[1] = i3;
        iArr[2] = _padLastQuad(i_padLastQuad, i5);
        return N(iArr, 3, i5);
    }

    private final String R(int[] iArr, int i2, int i3, int i4) throws JsonParseException {
        if (i2 >= iArr.length) {
            iArr = ParserBase.growArrayBy(iArr, iArr.length);
            this._quadBuffer = iArr;
        }
        int i5 = i2 + 1;
        iArr[i2] = _padLastQuad(i3, i4);
        String strFindName = this._symbols.findName(iArr, i5);
        return strFindName == null ? N(iArr, i5, i4) : strFindName;
    }

    private final String T(int i2, int i3, int i4) throws IOException {
        return parseEscapedName(this._quadBuffer, 0, i2, i3, i4);
    }

    private final String U(int i2, int i3, int i4, int i5) throws IOException {
        int[] iArr = this._quadBuffer;
        iArr[0] = i2;
        return parseEscapedName(iArr, 1, i3, i4, i5);
    }

    private final String V(int i2, int i3, int i4, int i5, int i6) throws IOException {
        int[] iArr = this._quadBuffer;
        iArr[0] = i2;
        iArr[1] = i3;
        return parseEscapedName(iArr, 2, i4, i5, i6);
    }

    private static final int _padLastQuad(int i2, int i3) {
        return i3 == 4 ? i2 : i2 | ((-1) << (i3 << 3));
    }

    private final void c(String str, int i2, int i3) throws IOException {
        if (Character.isJavaIdentifierPart((char) _decodeCharForError(i3))) {
            _reportInvalidToken(str.substring(0, i2));
        }
    }

    private final int j(int i2) throws IOException {
        if (this._inputPtr >= this._inputEnd) {
            _loadMoreGuaranteed();
        }
        byte[] bArr = this._inputBuffer;
        int i3 = this._inputPtr;
        int i4 = i3 + 1;
        this._inputPtr = i4;
        byte b2 = bArr[i3];
        if ((b2 & 192) != 128) {
            _reportInvalidOther(b2 & 255, i4);
        }
        return ((i2 & 31) << 6) | (b2 & 63);
    }

    private final int k(int i2) throws IOException {
        if (this._inputPtr >= this._inputEnd) {
            _loadMoreGuaranteed();
        }
        int i3 = i2 & 15;
        byte[] bArr = this._inputBuffer;
        int i4 = this._inputPtr;
        int i5 = i4 + 1;
        this._inputPtr = i5;
        byte b2 = bArr[i4];
        if ((b2 & 192) != 128) {
            _reportInvalidOther(b2 & 255, i5);
        }
        int i6 = (i3 << 6) | (b2 & 63);
        if (this._inputPtr >= this._inputEnd) {
            _loadMoreGuaranteed();
        }
        byte[] bArr2 = this._inputBuffer;
        int i7 = this._inputPtr;
        int i8 = i7 + 1;
        this._inputPtr = i8;
        byte b3 = bArr2[i7];
        if ((b3 & 192) != 128) {
            _reportInvalidOther(b3 & 255, i8);
        }
        return (i6 << 6) | (b3 & 63);
    }

    private final int m(int i2) throws IOException {
        if (this._inputPtr >= this._inputEnd) {
            _loadMoreGuaranteed();
        }
        byte[] bArr = this._inputBuffer;
        int i3 = this._inputPtr;
        int i4 = i3 + 1;
        this._inputPtr = i4;
        byte b2 = bArr[i3];
        if ((b2 & 192) != 128) {
            _reportInvalidOther(b2 & 255, i4);
        }
        int i5 = ((i2 & 7) << 6) | (b2 & 63);
        if (this._inputPtr >= this._inputEnd) {
            _loadMoreGuaranteed();
        }
        byte[] bArr2 = this._inputBuffer;
        int i6 = this._inputPtr;
        int i7 = i6 + 1;
        this._inputPtr = i7;
        byte b3 = bArr2[i6];
        if ((b3 & 192) != 128) {
            _reportInvalidOther(b3 & 255, i7);
        }
        int i8 = (i5 << 6) | (b3 & 63);
        if (this._inputPtr >= this._inputEnd) {
            _loadMoreGuaranteed();
        }
        byte[] bArr3 = this._inputBuffer;
        int i9 = this._inputPtr;
        int i10 = i9 + 1;
        this._inputPtr = i10;
        byte b4 = bArr3[i9];
        if ((b4 & 192) != 128) {
            _reportInvalidOther(b4 & 255, i10);
        }
        return ((i8 << 6) | (b4 & 63)) - 65536;
    }

    private final void p(int i2) throws IOException {
        this._currToken = JsonToken.FIELD_NAME;
        J();
        if (i2 == 34) {
            this._tokenIncomplete = true;
            this._nextToken = JsonToken.VALUE_STRING;
            return;
        }
        if (i2 == 91) {
            this._nextToken = JsonToken.START_ARRAY;
            return;
        }
        if (i2 == 102) {
            _matchFalse();
            this._nextToken = JsonToken.VALUE_FALSE;
            return;
        }
        if (i2 == 110) {
            _matchNull();
            this._nextToken = JsonToken.VALUE_NULL;
            return;
        }
        if (i2 == 116) {
            _matchTrue();
            this._nextToken = JsonToken.VALUE_TRUE;
            return;
        }
        if (i2 == 123) {
            this._nextToken = JsonToken.START_OBJECT;
            return;
        }
        if (i2 == 45) {
            this._nextToken = _parseNegNumber();
            return;
        }
        if (i2 == 46) {
            this._nextToken = _parseFloatThatStartsWithPeriod();
            return;
        }
        switch (i2) {
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
                this._nextToken = _parsePosNumber(i2);
                break;
            default:
                this._nextToken = _handleUnexpectedValue(i2);
                break;
        }
    }

    private final void q(String str, int i2) throws IOException {
        int i3;
        int i4;
        int length = str.length();
        do {
            if ((this._inputPtr >= this._inputEnd && !_loadMore()) || this._inputBuffer[this._inputPtr] != str.charAt(i2)) {
                _reportInvalidToken(str.substring(0, i2));
            }
            i3 = this._inputPtr + 1;
            this._inputPtr = i3;
            i2++;
        } while (i2 < length);
        if ((i3 < this._inputEnd || _loadMore()) && (i4 = this._inputBuffer[this._inputPtr] & 255) >= 48 && i4 != 93 && i4 != 125) {
            c(str, i2, i4);
        }
    }

    private final JsonToken r() {
        this._nameCopied = false;
        JsonToken jsonToken = this._nextToken;
        this._nextToken = null;
        if (jsonToken == JsonToken.START_ARRAY) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
        }
        this._currToken = jsonToken;
        return jsonToken;
    }

    private final JsonToken s(int i2) throws IOException {
        if (i2 == 34) {
            this._tokenIncomplete = true;
            JsonToken jsonToken = JsonToken.VALUE_STRING;
            this._currToken = jsonToken;
            return jsonToken;
        }
        if (i2 == 45) {
            JsonToken jsonToken_parseNegNumber = _parseNegNumber();
            this._currToken = jsonToken_parseNegNumber;
            return jsonToken_parseNegNumber;
        }
        if (i2 == 46) {
            JsonToken jsonToken_parseFloatThatStartsWithPeriod = _parseFloatThatStartsWithPeriod();
            this._currToken = jsonToken_parseFloatThatStartsWithPeriod;
            return jsonToken_parseFloatThatStartsWithPeriod;
        }
        if (i2 == 91) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
            JsonToken jsonToken2 = JsonToken.START_ARRAY;
            this._currToken = jsonToken2;
            return jsonToken2;
        }
        if (i2 == 102) {
            _matchFalse();
            JsonToken jsonToken3 = JsonToken.VALUE_FALSE;
            this._currToken = jsonToken3;
            return jsonToken3;
        }
        if (i2 == 110) {
            _matchNull();
            JsonToken jsonToken4 = JsonToken.VALUE_NULL;
            this._currToken = jsonToken4;
            return jsonToken4;
        }
        if (i2 == 116) {
            _matchTrue();
            JsonToken jsonToken5 = JsonToken.VALUE_TRUE;
            this._currToken = jsonToken5;
            return jsonToken5;
        }
        if (i2 == 123) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
            JsonToken jsonToken6 = JsonToken.START_OBJECT;
            this._currToken = jsonToken6;
            return jsonToken6;
        }
        switch (i2) {
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
                JsonToken jsonToken_parsePosNumber = _parsePosNumber(i2);
                this._currToken = jsonToken_parsePosNumber;
                return jsonToken_parsePosNumber;
            default:
                JsonToken jsonToken_handleUnexpectedValue = _handleUnexpectedValue(i2);
                this._currToken = jsonToken_handleUnexpectedValue;
                return jsonToken_handleUnexpectedValue;
        }
    }

    private final JsonToken t(char[] cArr, int i2, int i3, boolean z2, int i4) throws IOException {
        int i5;
        boolean z3;
        int i6 = 0;
        if (i3 == 46) {
            if (i2 >= cArr.length) {
                cArr = this._textBuffer.finishCurrentSegment();
                i2 = 0;
            }
            cArr[i2] = (char) i3;
            i2++;
            i5 = 0;
            while (true) {
                if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                    z3 = true;
                    break;
                }
                byte[] bArr = this._inputBuffer;
                int i7 = this._inputPtr;
                this._inputPtr = i7 + 1;
                i3 = bArr[i7] & 255;
                if (i3 < 48 || i3 > 57) {
                    z3 = false;
                    break;
                }
                i5++;
                if (i2 >= cArr.length) {
                    cArr = this._textBuffer.finishCurrentSegment();
                    i2 = 0;
                }
                cArr[i2] = (char) i3;
                i2++;
            }
            if (i5 == 0) {
                reportUnexpectedNumberChar(i3, "Decimal point not followed by a digit");
            }
        } else {
            i5 = 0;
            z3 = false;
        }
        if (i3 == 101 || i3 == 69) {
            if (i2 >= cArr.length) {
                cArr = this._textBuffer.finishCurrentSegment();
                i2 = 0;
            }
            int i8 = i2 + 1;
            cArr[i2] = (char) i3;
            if (this._inputPtr >= this._inputEnd) {
                _loadMoreGuaranteed();
            }
            byte[] bArr2 = this._inputBuffer;
            int i9 = this._inputPtr;
            this._inputPtr = i9 + 1;
            int i10 = bArr2[i9] & 255;
            if (i10 == 45 || i10 == 43) {
                if (i8 >= cArr.length) {
                    cArr = this._textBuffer.finishCurrentSegment();
                    i8 = 0;
                }
                int i11 = i8 + 1;
                cArr[i8] = (char) i10;
                if (this._inputPtr >= this._inputEnd) {
                    _loadMoreGuaranteed();
                }
                byte[] bArr3 = this._inputBuffer;
                int i12 = this._inputPtr;
                this._inputPtr = i12 + 1;
                i10 = bArr3[i12] & 255;
                i8 = i11;
            }
            i3 = i10;
            int i13 = 0;
            while (true) {
                if (i3 >= 48 && i3 <= 57) {
                    i13++;
                    if (i8 >= cArr.length) {
                        cArr = this._textBuffer.finishCurrentSegment();
                        i8 = 0;
                    }
                    int i14 = i8 + 1;
                    cArr[i8] = (char) i3;
                    if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                        i6 = i13;
                        z3 = true;
                        i2 = i14;
                        break;
                    }
                    byte[] bArr4 = this._inputBuffer;
                    int i15 = this._inputPtr;
                    this._inputPtr = i15 + 1;
                    i3 = bArr4[i15] & 255;
                    i8 = i14;
                } else {
                    i6 = i13;
                    i2 = i8;
                    break;
                }
            }
            if (i6 == 0) {
                reportUnexpectedNumberChar(i3, "Exponent indicator not followed by a digit");
            }
        }
        if (!z3) {
            this._inputPtr--;
            if (this._parsingContext.inRoot()) {
                M(i3);
            }
        }
        this._textBuffer.setCurrentLength(i2);
        return resetFloat(z2, i4, i5, i6);
    }

    private final void v() throws IOException {
        int[] inputCodeComment = CharTypes.getInputCodeComment();
        while (true) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                break;
            }
            byte[] bArr = this._inputBuffer;
            int i2 = this._inputPtr;
            int i3 = i2 + 1;
            this._inputPtr = i3;
            int i4 = bArr[i2] & 255;
            int i5 = inputCodeComment[i4];
            if (i5 != 0) {
                if (i5 == 2) {
                    B();
                } else if (i5 == 3) {
                    C();
                } else if (i5 == 4) {
                    D(i4);
                } else if (i5 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = i3;
                } else if (i5 == 13) {
                    _skipCR();
                } else if (i5 == 42) {
                    if (i3 >= this._inputEnd && !_loadMore()) {
                        break;
                    }
                    byte[] bArr2 = this._inputBuffer;
                    int i6 = this._inputPtr;
                    if (bArr2[i6] == 47) {
                        this._inputPtr = i6 + 1;
                        return;
                    }
                } else {
                    _reportInvalidChar(i4);
                }
            }
        }
        _reportInvalidEOF(" in a comment", null);
    }

    private final int w() throws IOException {
        int i2 = this._inputPtr;
        if (i2 + 4 >= this._inputEnd) {
            return x(false);
        }
        byte[] bArr = this._inputBuffer;
        byte b2 = bArr[i2];
        if (b2 == 58) {
            int i3 = i2 + 1;
            this._inputPtr = i3;
            byte b3 = bArr[i3];
            if (b3 > 32) {
                if (b3 == 47 || b3 == 35) {
                    return x(true);
                }
                this._inputPtr = i2 + 2;
                return b3;
            }
            if (b3 == 32 || b3 == 9) {
                int i4 = i2 + 2;
                this._inputPtr = i4;
                byte b4 = bArr[i4];
                if (b4 > 32) {
                    if (b4 == 47 || b4 == 35) {
                        return x(true);
                    }
                    this._inputPtr = i2 + 3;
                    return b4;
                }
            }
            return x(true);
        }
        if (b2 == 32 || b2 == 9) {
            int i5 = i2 + 1;
            this._inputPtr = i5;
            b2 = bArr[i5];
        }
        if (b2 != 58) {
            return x(false);
        }
        int i6 = this._inputPtr;
        int i7 = i6 + 1;
        this._inputPtr = i7;
        byte b5 = bArr[i7];
        if (b5 > 32) {
            if (b5 == 47 || b5 == 35) {
                return x(true);
            }
            this._inputPtr = i6 + 2;
            return b5;
        }
        if (b5 == 32 || b5 == 9) {
            int i8 = i6 + 2;
            this._inputPtr = i8;
            byte b6 = bArr[i8];
            if (b6 > 32) {
                if (b6 == 47 || b6 == 35) {
                    return x(true);
                }
                this._inputPtr = i6 + 3;
                return b6;
            }
        }
        return x(true);
    }

    private final int x(boolean z2) throws IOException {
        while (true) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                _reportInvalidEOF(" within/between " + this._parsingContext.typeDesc() + " entries", null);
                return -1;
            }
            byte[] bArr = this._inputBuffer;
            int i2 = this._inputPtr;
            int i3 = i2 + 1;
            this._inputPtr = i3;
            int i4 = bArr[i2] & 255;
            if (i4 > 32) {
                if (i4 == 47) {
                    z();
                } else if (i4 != 35 || !I()) {
                    if (z2) {
                        return i4;
                    }
                    if (i4 != 58) {
                        _reportUnexpectedChar(i4, "was expecting a colon to separate field name and value");
                    }
                    z2 = true;
                }
            } else if (i4 != 32) {
                if (i4 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = i3;
                } else if (i4 == 13) {
                    _skipCR();
                } else if (i4 != 9) {
                    _throwInvalidSpace(i4);
                }
            }
        }
    }

    private final int y(int i2) throws IOException {
        byte[] bArr = this._inputBuffer;
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 == 58) {
            int i4 = i2 + 2;
            byte b3 = bArr[i3];
            if (b3 > 32) {
                if (b3 != 47 && b3 != 35) {
                    this._inputPtr = i4;
                    return b3;
                }
            } else if (b3 == 32 || b3 == 9) {
                int i5 = i2 + 3;
                byte b4 = bArr[i4];
                if (b4 > 32 && b4 != 47 && b4 != 35) {
                    this._inputPtr = i5;
                    return b4;
                }
                i4 = i5;
            }
            this._inputPtr = i4 - 1;
            return x(true);
        }
        if (b2 == 32 || b2 == 9) {
            b2 = bArr[i3];
            i3 = i2 + 2;
        }
        if (b2 != 58) {
            this._inputPtr = i3 - 1;
            return x(false);
        }
        int i6 = i3 + 1;
        byte b5 = bArr[i3];
        if (b5 > 32) {
            if (b5 != 47 && b5 != 35) {
                this._inputPtr = i6;
                return b5;
            }
        } else if (b5 == 32 || b5 == 9) {
            int i7 = i3 + 2;
            byte b6 = bArr[i6];
            if (b6 > 32 && b6 != 47 && b6 != 35) {
                this._inputPtr = i7;
                return b6;
            }
            i6 = i7;
        }
        this._inputPtr = i6 - 1;
        return x(true);
    }

    private final void z() throws IOException {
        if ((this._features & h) == 0) {
            _reportUnexpectedChar(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this._inputPtr >= this._inputEnd && !_loadMore()) {
            _reportInvalidEOF(" in a comment", null);
        }
        byte[] bArr = this._inputBuffer;
        int i2 = this._inputPtr;
        this._inputPtr = i2 + 1;
        int i3 = bArr[i2] & 255;
        if (i3 == 47) {
            A();
        } else if (i3 == 42) {
            v();
        } else {
            _reportUnexpectedChar(i3, "was expecting either '*' or '/' for a comment");
        }
    }

    public final void D(int i2) throws IOException {
        if (this._inputPtr >= this._inputEnd) {
            _loadMoreGuaranteed();
        }
        byte[] bArr = this._inputBuffer;
        int i3 = this._inputPtr;
        int i4 = i3 + 1;
        this._inputPtr = i4;
        byte b2 = bArr[i3];
        if ((b2 & 192) != 128) {
            _reportInvalidOther(b2 & 255, i4);
        }
        if (this._inputPtr >= this._inputEnd) {
            _loadMoreGuaranteed();
        }
        byte[] bArr2 = this._inputBuffer;
        int i5 = this._inputPtr;
        int i6 = i5 + 1;
        this._inputPtr = i6;
        byte b3 = bArr2[i5];
        if ((b3 & 192) != 128) {
            _reportInvalidOther(b3 & 255, i6);
        }
        if (this._inputPtr >= this._inputEnd) {
            _loadMoreGuaranteed();
        }
        byte[] bArr3 = this._inputBuffer;
        int i7 = this._inputPtr;
        int i8 = i7 + 1;
        this._inputPtr = i8;
        byte b4 = bArr3[i7];
        if ((b4 & 192) != 128) {
            _reportInvalidOther(b4 & 255, i8);
        }
    }

    public final int F() throws IOException {
        while (true) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                throw _constructError("Unexpected end-of-input within/between " + this._parsingContext.typeDesc() + " entries");
            }
            byte[] bArr = this._inputBuffer;
            int i2 = this._inputPtr;
            int i3 = i2 + 1;
            this._inputPtr = i3;
            int i4 = bArr[i2] & 255;
            if (i4 > 32) {
                if (i4 == 47) {
                    z();
                } else if (i4 != 35 || !I()) {
                    return i4;
                }
            } else if (i4 != 32) {
                if (i4 == 10) {
                    this._currInputRow++;
                    this._currInputRowStart = i3;
                } else if (i4 == 13) {
                    _skipCR();
                } else if (i4 != 9) {
                    _throwInvalidSpace(i4);
                }
            }
        }
    }

    public final int L() throws IOException {
        int i2;
        if ((this._inputPtr >= this._inputEnd && !_loadMore()) || (i2 = this._inputBuffer[this._inputPtr] & 255) < 48 || i2 > 57) {
            return 48;
        }
        if ((this._features & c) == 0) {
            reportInvalidNumber("Leading zeroes not allowed");
        }
        this._inputPtr++;
        if (i2 == 48) {
            do {
                if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                    break;
                }
                byte[] bArr = this._inputBuffer;
                int i3 = this._inputPtr;
                i2 = bArr[i3] & 255;
                if (i2 < 48 || i2 > 57) {
                    return 48;
                }
                this._inputPtr = i3 + 1;
            } while (i2 == 48);
        }
        return i2;
    }

    public final int S() throws IOException {
        if (this._inputPtr >= this._inputEnd) {
            _loadMoreGuaranteed();
        }
        byte[] bArr = this._inputBuffer;
        int i2 = this._inputPtr;
        this._inputPtr = i2 + 1;
        return bArr[i2] & 255;
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserBase
    public void _closeInput() throws IOException {
        if (this._inputStream != null) {
            if (this._ioContext.isResourceManaged() || isEnabled(JsonParser.Feature.AUTO_CLOSE_SOURCE)) {
                this._inputStream.close();
            }
            this._inputStream = null;
        }
    }

    public final byte[] _decodeBase64(Base64Variant base64Variant) throws IOException {
        ByteArrayBuilder byteArrayBuilder_getByteArrayBuilder = _getByteArrayBuilder();
        while (true) {
            if (this._inputPtr >= this._inputEnd) {
                _loadMoreGuaranteed();
            }
            byte[] bArr = this._inputBuffer;
            int i2 = this._inputPtr;
            this._inputPtr = i2 + 1;
            int i3 = bArr[i2] & 255;
            if (i3 > 32) {
                int iDecodeBase64Char = base64Variant.decodeBase64Char(i3);
                if (iDecodeBase64Char < 0) {
                    if (i3 == 34) {
                        return byteArrayBuilder_getByteArrayBuilder.toByteArray();
                    }
                    iDecodeBase64Char = _decodeBase64Escape(base64Variant, i3, 0);
                    if (iDecodeBase64Char < 0) {
                        continue;
                    }
                }
                if (this._inputPtr >= this._inputEnd) {
                    _loadMoreGuaranteed();
                }
                byte[] bArr2 = this._inputBuffer;
                int i4 = this._inputPtr;
                this._inputPtr = i4 + 1;
                int i5 = bArr2[i4] & 255;
                int iDecodeBase64Char2 = base64Variant.decodeBase64Char(i5);
                if (iDecodeBase64Char2 < 0) {
                    iDecodeBase64Char2 = _decodeBase64Escape(base64Variant, i5, 1);
                }
                int i6 = (iDecodeBase64Char << 6) | iDecodeBase64Char2;
                if (this._inputPtr >= this._inputEnd) {
                    _loadMoreGuaranteed();
                }
                byte[] bArr3 = this._inputBuffer;
                int i7 = this._inputPtr;
                this._inputPtr = i7 + 1;
                int i8 = bArr3[i7] & 255;
                int iDecodeBase64Char3 = base64Variant.decodeBase64Char(i8);
                if (iDecodeBase64Char3 < 0) {
                    if (iDecodeBase64Char3 != -2) {
                        if (i8 == 34) {
                            byteArrayBuilder_getByteArrayBuilder.append(i6 >> 4);
                            if (base64Variant.usesPadding()) {
                                this._inputPtr--;
                                _handleBase64MissingPadding(base64Variant);
                            }
                            return byteArrayBuilder_getByteArrayBuilder.toByteArray();
                        }
                        iDecodeBase64Char3 = _decodeBase64Escape(base64Variant, i8, 2);
                    }
                    if (iDecodeBase64Char3 == -2) {
                        if (this._inputPtr >= this._inputEnd) {
                            _loadMoreGuaranteed();
                        }
                        byte[] bArr4 = this._inputBuffer;
                        int i9 = this._inputPtr;
                        this._inputPtr = i9 + 1;
                        int i10 = bArr4[i9] & 255;
                        if (!base64Variant.usesPaddingChar(i10) && _decodeBase64Escape(base64Variant, i10, 3) != -2) {
                            throw reportInvalidBase64Char(base64Variant, i10, 3, "expected padding character '" + base64Variant.getPaddingChar() + "'");
                        }
                        byteArrayBuilder_getByteArrayBuilder.append(i6 >> 4);
                    }
                }
                int i11 = (i6 << 6) | iDecodeBase64Char3;
                if (this._inputPtr >= this._inputEnd) {
                    _loadMoreGuaranteed();
                }
                byte[] bArr5 = this._inputBuffer;
                int i12 = this._inputPtr;
                this._inputPtr = i12 + 1;
                int i13 = bArr5[i12] & 255;
                int iDecodeBase64Char4 = base64Variant.decodeBase64Char(i13);
                if (iDecodeBase64Char4 < 0) {
                    if (iDecodeBase64Char4 != -2) {
                        if (i13 == 34) {
                            byteArrayBuilder_getByteArrayBuilder.appendTwoBytes(i11 >> 2);
                            if (base64Variant.usesPadding()) {
                                this._inputPtr--;
                                _handleBase64MissingPadding(base64Variant);
                            }
                            return byteArrayBuilder_getByteArrayBuilder.toByteArray();
                        }
                        iDecodeBase64Char4 = _decodeBase64Escape(base64Variant, i13, 3);
                    }
                    if (iDecodeBase64Char4 == -2) {
                        byteArrayBuilder_getByteArrayBuilder.appendTwoBytes(i11 >> 2);
                    }
                }
                byteArrayBuilder_getByteArrayBuilder.appendThreeBytes((i11 << 6) | iDecodeBase64Char4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    public int _decodeCharForError(int i2) throws IOException {
        char c2;
        int iS;
        int i3;
        int iS2;
        int i4;
        int iS3;
        int i5 = i2 & 255;
        if (i5 <= 127) {
            return i5;
        }
        if ((i2 & 224) != 192) {
            if ((i2 & 240) == 224) {
                i5 = i2 & 15;
                c2 = 2;
            } else if ((i2 & 248) == 240) {
                i5 = i2 & 7;
                c2 = 3;
            } else {
                _reportInvalidInitial(i2 & 255);
            }
            iS = S();
            if ((iS & 192) != 128) {
                _reportInvalidOther(iS & 255);
            }
            i3 = (i5 << 6) | (iS & 63);
            if (c2 > 1) {
                return i3;
            }
            iS2 = S();
            if ((iS2 & 192) != 128) {
                _reportInvalidOther(iS2 & 255);
            }
            i4 = (i3 << 6) | (iS2 & 63);
            if (c2 > 2) {
                return i4;
            }
            iS3 = S();
            if ((iS3 & 192) != 128) {
                _reportInvalidOther(iS3 & 255);
            }
            return (i4 << 6) | (iS3 & 63);
        }
        i5 = i2 & 31;
        c2 = 1;
        iS = S();
        if ((iS & 192) != 128) {
            _reportInvalidOther(iS & 255);
        }
        i3 = (i5 << 6) | (iS & 63);
        if (c2 > 1) {
            return i3;
        }
        iS2 = S();
        if ((iS2 & 192) != 128) {
            _reportInvalidOther(iS2 & 255);
        }
        i4 = (i3 << 6) | (iS2 & 63);
        if (c2 > 2) {
            return i4;
        }
        iS3 = S();
        if ((iS3 & 192) != 128) {
            _reportInvalidOther(iS3 & 255);
        }
        return (i4 << 6) | (iS3 & 63);
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserBase
    public char _decodeEscaped() throws IOException {
        if (this._inputPtr >= this._inputEnd && !_loadMore()) {
            _reportInvalidEOF(" in character escape sequence", JsonToken.VALUE_STRING);
        }
        byte[] bArr = this._inputBuffer;
        int i2 = this._inputPtr;
        this._inputPtr = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 == 34 || b2 == 47 || b2 == 92) {
            return (char) b2;
        }
        if (b2 == 98) {
            return '\b';
        }
        if (b2 == 102) {
            return '\f';
        }
        if (b2 == 110) {
            return '\n';
        }
        if (b2 == 114) {
            return '\r';
        }
        if (b2 == 116) {
            return '\t';
        }
        if (b2 != 117) {
            return _handleUnrecognizedCharacterEscape((char) _decodeCharForError(b2));
        }
        int i3 = 0;
        for (int i4 = 0; i4 < 4; i4++) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                _reportInvalidEOF(" in character escape sequence", JsonToken.VALUE_STRING);
            }
            byte[] bArr2 = this._inputBuffer;
            int i5 = this._inputPtr;
            this._inputPtr = i5 + 1;
            byte b3 = bArr2[i5];
            int iCharToHex = CharTypes.charToHex(b3);
            if (iCharToHex < 0) {
                _reportUnexpectedChar(b3 & 255, "expected a hex-digit for character escape sequence");
            }
            i3 = (i3 << 4) | iCharToHex;
        }
        return (char) i3;
    }

    public String _finishAndReturnString() throws IOException {
        int i2 = this._inputPtr;
        if (i2 >= this._inputEnd) {
            _loadMoreGuaranteed();
            i2 = this._inputPtr;
        }
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = j;
        int iMin = Math.min(this._inputEnd, cArrEmptyAndGetCurrentSegment.length + i2);
        byte[] bArr = this._inputBuffer;
        int i3 = 0;
        while (i2 < iMin) {
            int i4 = bArr[i2] & 255;
            if (iArr[i4] != 0) {
                if (i4 != 34) {
                    break;
                }
                this._inputPtr = i2 + 1;
                return this._textBuffer.setCurrentAndReturn(i3);
            }
            i2++;
            cArrEmptyAndGetCurrentSegment[i3] = (char) i4;
            i3++;
        }
        this._inputPtr = i2;
        n(cArrEmptyAndGetCurrentSegment, i3);
        return this._textBuffer.contentsAsString();
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserBase
    public void _finishString() throws IOException {
        int i2 = this._inputPtr;
        if (i2 >= this._inputEnd) {
            _loadMoreGuaranteed();
            i2 = this._inputPtr;
        }
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = j;
        int iMin = Math.min(this._inputEnd, cArrEmptyAndGetCurrentSegment.length + i2);
        byte[] bArr = this._inputBuffer;
        int i3 = 0;
        while (i2 < iMin) {
            int i4 = bArr[i2] & 255;
            if (iArr[i4] != 0) {
                if (i4 != 34) {
                    break;
                }
                this._inputPtr = i2 + 1;
                this._textBuffer.setCurrentLength(i3);
                return;
            }
            i2++;
            cArrEmptyAndGetCurrentSegment[i3] = (char) i4;
            i3++;
        }
        this._inputPtr = i2;
        n(cArrEmptyAndGetCurrentSegment, i3);
    }

    public final String _getText2(JsonToken jsonToken) {
        if (jsonToken == null) {
            return null;
        }
        int iId = jsonToken.id();
        if (iId != 5) {
            return (iId == 6 || iId == 7 || iId == 8) ? this._textBuffer.contentsAsString() : jsonToken.asString();
        }
        return this._parsingContext.getCurrentName();
    }

    public JsonToken _handleApos() throws IOException {
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = j;
        byte[] bArr = this._inputBuffer;
        int i2 = 0;
        while (true) {
            if (this._inputPtr >= this._inputEnd) {
                _loadMoreGuaranteed();
            }
            if (i2 >= cArrEmptyAndGetCurrentSegment.length) {
                cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                i2 = 0;
            }
            int i3 = this._inputEnd;
            int length = this._inputPtr + (cArrEmptyAndGetCurrentSegment.length - i2);
            if (length < i3) {
                i3 = length;
            }
            while (true) {
                int i4 = this._inputPtr;
                if (i4 >= i3) {
                    break;
                }
                int i5 = i4 + 1;
                this._inputPtr = i5;
                int i_decodeEscaped = bArr[i4] & 255;
                if (i_decodeEscaped != 39) {
                    int i6 = iArr[i_decodeEscaped];
                    if (i6 != 0 && i_decodeEscaped != 34) {
                        if (i6 == 1) {
                            i_decodeEscaped = _decodeEscaped();
                        } else if (i6 == 2) {
                            i_decodeEscaped = j(i_decodeEscaped);
                        } else if (i6 == 3) {
                            i_decodeEscaped = this._inputEnd - i5 >= 2 ? l(i_decodeEscaped) : k(i_decodeEscaped);
                        } else if (i6 != 4) {
                            if (i_decodeEscaped < 32) {
                                _throwUnquotedSpace(i_decodeEscaped, "string value");
                            }
                            _reportInvalidChar(i_decodeEscaped);
                        } else {
                            int iM = m(i_decodeEscaped);
                            int i7 = i2 + 1;
                            cArrEmptyAndGetCurrentSegment[i2] = (char) ((iM >> 10) | 55296);
                            if (i7 >= cArrEmptyAndGetCurrentSegment.length) {
                                cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                                i2 = 0;
                            } else {
                                i2 = i7;
                            }
                            i_decodeEscaped = 56320 | (iM & 1023);
                        }
                        if (i2 >= cArrEmptyAndGetCurrentSegment.length) {
                            cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                            i2 = 0;
                        }
                        cArrEmptyAndGetCurrentSegment[i2] = (char) i_decodeEscaped;
                        i2++;
                        break;
                    }
                    cArrEmptyAndGetCurrentSegment[i2] = (char) i_decodeEscaped;
                    i2++;
                } else {
                    this._textBuffer.setCurrentLength(i2);
                    return JsonToken.VALUE_STRING;
                }
            }
        }
    }

    public JsonToken _handleInvalidNumberStart(int i2, boolean z2) throws IOException {
        String str;
        while (i2 == 73) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                _reportInvalidEOFInValue(JsonToken.VALUE_NUMBER_FLOAT);
            }
            byte[] bArr = this._inputBuffer;
            int i3 = this._inputPtr;
            this._inputPtr = i3 + 1;
            i2 = bArr[i3];
            if (i2 != 78) {
                if (i2 != 110) {
                    break;
                }
                str = z2 ? "-Infinity" : "+Infinity";
            } else {
                str = z2 ? "-INF" : "+INF";
            }
            _matchToken(str, 3);
            if ((this._features & d) != 0) {
                return resetAsNaN(str, z2 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
            }
            _reportError("Non-standard token '%s': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow", str);
        }
        reportUnexpectedNumberChar(i2, "expected digit (0-9) to follow minus sign, for valid numeric value");
        return null;
    }

    public String _handleOddName(int i2) throws IOException {
        if (i2 == 39 && (this._features & f) != 0) {
            return _parseAposName();
        }
        if ((this._features & g) == 0) {
            _reportUnexpectedChar((char) _decodeCharForError(i2), "was expecting double-quote to start field name");
        }
        int[] inputCodeUtf8JsNames = CharTypes.getInputCodeUtf8JsNames();
        if (inputCodeUtf8JsNames[i2] != 0) {
            _reportUnexpectedChar(i2, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int[] iArrGrowArrayBy = this._quadBuffer;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i3 < 4) {
                i3++;
                i5 = i2 | (i5 << 8);
            } else {
                if (i4 >= iArrGrowArrayBy.length) {
                    iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                    this._quadBuffer = iArrGrowArrayBy;
                }
                iArrGrowArrayBy[i4] = i5;
                i5 = i2;
                i4++;
                i3 = 1;
            }
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                _reportInvalidEOF(" in field name", JsonToken.FIELD_NAME);
            }
            byte[] bArr = this._inputBuffer;
            int i6 = this._inputPtr;
            i2 = bArr[i6] & 255;
            if (inputCodeUtf8JsNames[i2] != 0) {
                break;
            }
            this._inputPtr = i6 + 1;
        }
        if (i3 > 0) {
            if (i4 >= iArrGrowArrayBy.length) {
                iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                this._quadBuffer = iArrGrowArrayBy;
            }
            iArrGrowArrayBy[i4] = i5;
            i4++;
        }
        String strFindName = this._symbols.findName(iArrGrowArrayBy, i4);
        return strFindName == null ? N(iArrGrowArrayBy, i4, i3) : strFindName;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a1  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001b, code lost:
    
        if (r4 != 44) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0048, code lost:
    
        if (r3._parsingContext.inArray() == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0051, code lost:
    
        if (r3._parsingContext.inRoot() != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0058, code lost:
    
        if ((r3._features & com.azure.json.implementation.jackson.core.json.UTF8StreamJsonParser.e) == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005a, code lost:
    
        r3._inputPtr--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0061, code lost:
    
        return com.azure.json.implementation.jackson.core.JsonToken.VALUE_NULL;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.azure.json.implementation.jackson.core.JsonToken _handleUnexpectedValue(int r4) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.azure.json.implementation.jackson.core.json.UTF8StreamJsonParser._handleUnexpectedValue(int):com.azure.json.implementation.jackson.core.JsonToken");
    }

    public final boolean _loadMore() throws IOException {
        byte[] bArr;
        int length;
        InputStream inputStream = this._inputStream;
        if (inputStream == null || (length = (bArr = this._inputBuffer).length) == 0) {
            return false;
        }
        int i2 = inputStream.read(bArr, 0, length);
        if (i2 > 0) {
            int i3 = this._inputEnd;
            this._currInputProcessed += (long) i3;
            this._currInputRowStart -= i3;
            this._nameStartOffset -= i3;
            this._inputPtr = 0;
            this._inputEnd = i2;
            return true;
        }
        _closeInput();
        if (i2 == 0) {
            throw new IOException("InputStream.read() returned 0 characters when trying to read " + this._inputBuffer.length + " bytes");
        }
        return false;
    }

    public void _loadMoreGuaranteed() throws IOException {
        if (_loadMore()) {
            return;
        }
        _reportInvalidEOF();
    }

    public final void _matchFalse() throws IOException {
        int i2;
        int i3 = this._inputPtr;
        if (i3 + 4 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i4 = i3 + 1;
            if (bArr[i3] == 97) {
                int i5 = i3 + 2;
                if (bArr[i4] == 108) {
                    int i6 = i3 + 3;
                    if (bArr[i5] == 115) {
                        int i7 = i3 + 4;
                        if (bArr[i6] == 101 && ((i2 = bArr[i7] & 255) < 48 || i2 == 93 || i2 == 125)) {
                            this._inputPtr = i7;
                            return;
                        }
                    }
                }
            }
        }
        q("false", 1);
    }

    public final void _matchNull() throws IOException {
        int i2;
        int i3 = this._inputPtr;
        if (i3 + 3 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i4 = i3 + 1;
            if (bArr[i3] == 117) {
                int i5 = i3 + 2;
                if (bArr[i4] == 108) {
                    int i6 = i3 + 3;
                    if (bArr[i5] == 108 && ((i2 = bArr[i6] & 255) < 48 || i2 == 93 || i2 == 125)) {
                        this._inputPtr = i6;
                        return;
                    }
                }
            }
        }
        q("null", 1);
    }

    public final void _matchToken(String str, int i2) throws IOException {
        int i3;
        int length = str.length();
        if (this._inputPtr + length >= this._inputEnd) {
            q(str, i2);
            return;
        }
        do {
            if (this._inputBuffer[this._inputPtr] != str.charAt(i2)) {
                _reportInvalidToken(str.substring(0, i2));
            }
            i3 = this._inputPtr + 1;
            this._inputPtr = i3;
            i2++;
        } while (i2 < length);
        int i4 = this._inputBuffer[i3] & 255;
        if (i4 < 48 || i4 == 93 || i4 == 125) {
            return;
        }
        c(str, i2, i4);
    }

    public final void _matchTrue() throws IOException {
        int i2;
        int i3 = this._inputPtr;
        if (i3 + 3 < this._inputEnd) {
            byte[] bArr = this._inputBuffer;
            int i4 = i3 + 1;
            if (bArr[i3] == 114) {
                int i5 = i3 + 2;
                if (bArr[i4] == 117) {
                    int i6 = i3 + 3;
                    if (bArr[i5] == 101 && ((i2 = bArr[i6] & 255) < 48 || i2 == 93 || i2 == 125)) {
                        this._inputPtr = i6;
                        return;
                    }
                }
            }
        }
        q(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE, 1);
    }

    public String _parseAposName() throws IOException {
        if (this._inputPtr >= this._inputEnd && !_loadMore()) {
            _reportInvalidEOF(": was expecting closing ''' for field name", JsonToken.FIELD_NAME);
        }
        byte[] bArr = this._inputBuffer;
        int i2 = this._inputPtr;
        this._inputPtr = i2 + 1;
        int i_decodeEscaped = bArr[i2] & 255;
        if (i_decodeEscaped == 39) {
            return "";
        }
        int[] iArrGrowArrayBy = this._quadBuffer;
        int[] iArr = _icLatin1;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i_decodeEscaped != 39) {
            if (iArr[i_decodeEscaped] != 0 && i_decodeEscaped != 34) {
                if (i_decodeEscaped != 92) {
                    _throwUnquotedSpace(i_decodeEscaped, "name");
                } else {
                    i_decodeEscaped = _decodeEscaped();
                }
                if (i_decodeEscaped > 127) {
                    if (i3 >= 4) {
                        if (i4 >= iArrGrowArrayBy.length) {
                            iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                            this._quadBuffer = iArrGrowArrayBy;
                        }
                        iArrGrowArrayBy[i4] = i5;
                        i5 = 0;
                        i4++;
                        i3 = 0;
                    }
                    if (i_decodeEscaped < 2048) {
                        i5 = (i5 << 8) | (i_decodeEscaped >> 6) | 192;
                        i3++;
                    } else {
                        int i6 = (i5 << 8) | (i_decodeEscaped >> 12) | 224;
                        int i7 = i3 + 1;
                        if (i7 >= 4) {
                            if (i4 >= iArrGrowArrayBy.length) {
                                iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                                this._quadBuffer = iArrGrowArrayBy;
                            }
                            iArrGrowArrayBy[i4] = i6;
                            i6 = 0;
                            i4++;
                            i7 = 0;
                        }
                        i5 = (i6 << 8) | ((i_decodeEscaped >> 6) & 63) | 128;
                        i3 = i7 + 1;
                    }
                    i_decodeEscaped = (i_decodeEscaped & 63) | 128;
                }
            }
            if (i3 < 4) {
                i3++;
                i5 = i_decodeEscaped | (i5 << 8);
            } else {
                if (i4 >= iArrGrowArrayBy.length) {
                    iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                    this._quadBuffer = iArrGrowArrayBy;
                }
                iArrGrowArrayBy[i4] = i5;
                i5 = i_decodeEscaped;
                i4++;
                i3 = 1;
            }
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                _reportInvalidEOF(" in field name", JsonToken.FIELD_NAME);
            }
            byte[] bArr2 = this._inputBuffer;
            int i8 = this._inputPtr;
            this._inputPtr = i8 + 1;
            i_decodeEscaped = bArr2[i8] & 255;
        }
        if (i3 > 0) {
            if (i4 >= iArrGrowArrayBy.length) {
                iArrGrowArrayBy = ParserBase.growArrayBy(iArrGrowArrayBy, iArrGrowArrayBy.length);
                this._quadBuffer = iArrGrowArrayBy;
            }
            iArrGrowArrayBy[i4] = _padLastQuad(i5, i3);
            i4++;
        }
        String strFindName = this._symbols.findName(iArrGrowArrayBy, i4);
        return strFindName == null ? N(iArrGrowArrayBy, i4, i3) : strFindName;
    }

    public final JsonToken _parseFloatThatStartsWithPeriod() throws IOException {
        return !isEnabled(JsonReadFeature.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.mappedFeature()) ? _handleUnexpectedValue(46) : t(this._textBuffer.emptyAndGetCurrentSegment(), 0, 46, false, 0);
    }

    public final String _parseName(int i2) throws IOException {
        if (i2 != 34) {
            return _handleOddName(i2);
        }
        int i3 = this._inputPtr;
        if (i3 + 13 > this._inputEnd) {
            return slowParseName();
        }
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i4 = i3 + 1;
        this._inputPtr = i4;
        int i5 = bArr[i3] & 255;
        if (iArr[i5] != 0) {
            return i5 == 34 ? "" : T(0, i5, 0);
        }
        int i6 = i3 + 2;
        this._inputPtr = i6;
        int i7 = bArr[i4] & 255;
        if (iArr[i7] != 0) {
            return i7 == 34 ? O(i5, 1) : T(i5, i7, 1);
        }
        int i8 = i7 | (i5 << 8);
        int i9 = i3 + 3;
        this._inputPtr = i9;
        int i10 = bArr[i6] & 255;
        if (iArr[i10] != 0) {
            return i10 == 34 ? O(i8, 2) : T(i8, i10, 2);
        }
        int i11 = (i8 << 8) | i10;
        int i12 = i3 + 4;
        this._inputPtr = i12;
        int i13 = bArr[i9] & 255;
        if (iArr[i13] != 0) {
            return i13 == 34 ? O(i11, 3) : T(i11, i13, 3);
        }
        int i14 = (i11 << 8) | i13;
        this._inputPtr = i3 + 5;
        int i15 = bArr[i12] & 255;
        if (iArr[i15] != 0) {
            return i15 == 34 ? O(i14, 4) : T(i14, i15, 4);
        }
        this.a = i14;
        return parseMediumName(i15);
    }

    public JsonToken _parseNegNumber() throws IOException {
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        cArrEmptyAndGetCurrentSegment[0] = '-';
        if (this._inputPtr >= this._inputEnd) {
            _loadMoreGuaranteed();
        }
        byte[] bArr = this._inputBuffer;
        int i2 = this._inputPtr;
        this._inputPtr = i2 + 1;
        int iL = bArr[i2] & 255;
        if (iL <= 48) {
            if (iL != 48) {
                return _handleInvalidNumberStart(iL, true);
            }
            iL = L();
        } else if (iL > 57) {
            return _handleInvalidNumberStart(iL, true);
        }
        cArrEmptyAndGetCurrentSegment[1] = (char) iL;
        int i3 = 2;
        int iMin = Math.min(this._inputEnd, (this._inputPtr + cArrEmptyAndGetCurrentSegment.length) - 2);
        int i4 = 1;
        while (true) {
            int i5 = this._inputPtr;
            if (i5 >= iMin) {
                return u(cArrEmptyAndGetCurrentSegment, i3, true, i4);
            }
            byte[] bArr2 = this._inputBuffer;
            this._inputPtr = i5 + 1;
            int i6 = bArr2[i5] & 255;
            if (i6 < 48 || i6 > 57) {
                if (i6 == 46 || i6 == 101 || i6 == 69) {
                    return t(cArrEmptyAndGetCurrentSegment, i3, i6, true, i4);
                }
                this._inputPtr = i5;
                this._textBuffer.setCurrentLength(i3);
                if (this._parsingContext.inRoot()) {
                    M(i6);
                }
                return resetInt(true, i4);
            }
            i4++;
            cArrEmptyAndGetCurrentSegment[i3] = (char) i6;
            i3++;
        }
    }

    public JsonToken _parsePosNumber(int i2) throws IOException {
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        if (i2 == 48) {
            i2 = L();
        }
        cArrEmptyAndGetCurrentSegment[0] = (char) i2;
        int iMin = Math.min(this._inputEnd, (this._inputPtr + cArrEmptyAndGetCurrentSegment.length) - 1);
        int i3 = 1;
        int i4 = 1;
        while (true) {
            int i5 = this._inputPtr;
            if (i5 >= iMin) {
                return u(cArrEmptyAndGetCurrentSegment, i3, false, i4);
            }
            byte[] bArr = this._inputBuffer;
            this._inputPtr = i5 + 1;
            int i6 = bArr[i5] & 255;
            if (i6 < 48 || i6 > 57) {
                if (i6 == 46 || i6 == 101 || i6 == 69) {
                    return t(cArrEmptyAndGetCurrentSegment, i3, i6, false, i4);
                }
                this._inputPtr = i5;
                this._textBuffer.setCurrentLength(i3);
                if (this._parsingContext.inRoot()) {
                    M(i6);
                }
                return resetInt(false, i4);
            }
            i4++;
            cArrEmptyAndGetCurrentSegment[i3] = (char) i6;
            i3++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c A[DONT_INVERT, PHI: r10
  0x003c: PHI (r10v4 int) = (r10v3 int), (r10v24 int) binds: [B:9:0x002d, B:13:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:52:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0125 A[EDGE_INSN: B:56:0x0125->B:57:0x012d BREAK  A[LOOP:0: B:3:0x000e->B:77:0x000e]] */
    /* JADX WARN: Code duplicated, block: B:61:0x0136  */
    /* JADX WARN: Code duplicated, block: B:62:0x013c  */
    /* JADX WARN: Code duplicated, block: B:64:0x013f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0150  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0112 A[SYNTHETIC] */
    public int _readBinary(Base64Variant base64Variant, OutputStream outputStream, byte[] bArr) throws IOException {
        int i2;
        int i3;
        int iDecodeBase64Char;
        int i4;
        int i5;
        int iDecodeBase64Char2;
        int i6;
        int i7;
        int iDecodeBase64Char3;
        int i8;
        int i9 = 3;
        int length = bArr.length - 3;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (this._inputPtr >= this._inputEnd) {
                _loadMoreGuaranteed();
            }
            byte[] bArr2 = this._inputBuffer;
            int i12 = this._inputPtr;
            this._inputPtr = i12 + 1;
            int i13 = bArr2[i12] & 255;
            if (i13 > 32) {
                int iDecodeBase64Char4 = base64Variant.decodeBase64Char(i13);
                if (iDecodeBase64Char4 < 0) {
                    if (i13 == 34) {
                        break;
                    }
                    iDecodeBase64Char4 = _decodeBase64Escape(base64Variant, i13, 0);
                    if (iDecodeBase64Char4 >= 0) {
                        if (i10 > length) {
                            i11 += i10;
                            outputStream.write(bArr, 0, i10);
                            i10 = 0;
                        }
                        if (this._inputPtr >= this._inputEnd) {
                            _loadMoreGuaranteed();
                        }
                        byte[] bArr3 = this._inputBuffer;
                        int i14 = this._inputPtr;
                        this._inputPtr = i14 + 1;
                        i3 = bArr3[i14] & 255;
                        iDecodeBase64Char = base64Variant.decodeBase64Char(i3);
                        if (iDecodeBase64Char < 0) {
                            iDecodeBase64Char = _decodeBase64Escape(base64Variant, i3, 1);
                        }
                        i4 = (iDecodeBase64Char4 << 6) | iDecodeBase64Char;
                        if (this._inputPtr >= this._inputEnd) {
                            _loadMoreGuaranteed();
                        }
                        byte[] bArr4 = this._inputBuffer;
                        int i15 = this._inputPtr;
                        this._inputPtr = i15 + 1;
                        i5 = bArr4[i15] & 255;
                        iDecodeBase64Char2 = base64Variant.decodeBase64Char(i5);
                        if (iDecodeBase64Char2 >= 0) {
                            if (iDecodeBase64Char2 != -2) {
                                if (i5 == 34) {
                                    int i16 = i10 + 1;
                                    bArr[i10] = (byte) (i4 >> 4);
                                    if (base64Variant.usesPadding()) {
                                        this._inputPtr--;
                                        _handleBase64MissingPadding(base64Variant);
                                    }
                                    i10 = i16;
                                    break;
                                }
                                iDecodeBase64Char2 = _decodeBase64Escape(base64Variant, i5, 2);
                            }
                            if (iDecodeBase64Char2 == -2) {
                                if (this._inputPtr >= this._inputEnd) {
                                    _loadMoreGuaranteed();
                                }
                                byte[] bArr5 = this._inputBuffer;
                                int i17 = this._inputPtr;
                                this._inputPtr = i17 + 1;
                                i8 = bArr5[i17] & 255;
                                if (base64Variant.usesPaddingChar(i8)) {
                                }
                                bArr[i10] = (byte) (i4 >> 4);
                                i10++;
                            }
                        }
                        i6 = (i4 << 6) | iDecodeBase64Char2;
                        if (this._inputPtr >= this._inputEnd) {
                            _loadMoreGuaranteed();
                        }
                        byte[] bArr6 = this._inputBuffer;
                        int i18 = this._inputPtr;
                        this._inputPtr = i18 + 1;
                        i7 = bArr6[i18] & 255;
                        iDecodeBase64Char3 = base64Variant.decodeBase64Char(i7);
                        if (iDecodeBase64Char3 < 0) {
                            if (iDecodeBase64Char3 != -2) {
                                i2 = 3;
                            } else {
                                if (i7 == 34) {
                                    int i19 = i10 + 1;
                                    bArr[i10] = (byte) (i6 >> 10);
                                    i10 += 2;
                                    bArr[i19] = (byte) (i6 >> 2);
                                    if (base64Variant.usesPadding()) {
                                        break;
                                    }
                                    this._inputPtr--;
                                    _handleBase64MissingPadding(base64Variant);
                                    break;
                                }
                                i2 = 3;
                                iDecodeBase64Char3 = _decodeBase64Escape(base64Variant, i7, 3);
                            }
                            if (iDecodeBase64Char3 == -2) {
                                int i20 = i10 + 1;
                                bArr[i10] = (byte) (i6 >> 10);
                                i10 += 2;
                                bArr[i20] = (byte) (i6 >> 2);
                            }
                            i9 = i2;
                        } else {
                            i2 = 3;
                        }
                        int i21 = (i6 << 6) | iDecodeBase64Char3;
                        bArr[i10] = (byte) (i21 >> 16);
                        int i22 = i10 + 2;
                        bArr[i10 + 1] = (byte) (i21 >> 8);
                        i10 += 3;
                        bArr[i22] = (byte) i21;
                        i9 = i2;
                    }
                } else {
                    if (i10 > length) {
                        i11 += i10;
                        outputStream.write(bArr, 0, i10);
                        i10 = 0;
                    }
                    if (this._inputPtr >= this._inputEnd) {
                        _loadMoreGuaranteed();
                    }
                    byte[] bArr7 = this._inputBuffer;
                    int i110 = this._inputPtr;
                    this._inputPtr = i110 + 1;
                    i3 = bArr7[i110] & 255;
                    iDecodeBase64Char = base64Variant.decodeBase64Char(i3);
                    if (iDecodeBase64Char < 0) {
                        iDecodeBase64Char = _decodeBase64Escape(base64Variant, i3, 1);
                    }
                    i4 = (iDecodeBase64Char4 << 6) | iDecodeBase64Char;
                    if (this._inputPtr >= this._inputEnd) {
                        _loadMoreGuaranteed();
                    }
                    byte[] bArr8 = this._inputBuffer;
                    int i111 = this._inputPtr;
                    this._inputPtr = i111 + 1;
                    i5 = bArr8[i111] & 255;
                    iDecodeBase64Char2 = base64Variant.decodeBase64Char(i5);
                    if (iDecodeBase64Char2 >= 0) {
                        if (iDecodeBase64Char2 != -2) {
                            if (i5 == 34) {
                                int i112 = i10 + 1;
                                bArr[i10] = (byte) (i4 >> 4);
                                if (base64Variant.usesPadding()) {
                                    this._inputPtr--;
                                    _handleBase64MissingPadding(base64Variant);
                                }
                                i10 = i112;
                                break;
                            }
                            iDecodeBase64Char2 = _decodeBase64Escape(base64Variant, i5, 2);
                        }
                        if (iDecodeBase64Char2 == -2) {
                            if (this._inputPtr >= this._inputEnd) {
                                _loadMoreGuaranteed();
                            }
                            byte[] bArr9 = this._inputBuffer;
                            int i113 = this._inputPtr;
                            this._inputPtr = i113 + 1;
                            i8 = bArr9[i113] & 255;
                            if (base64Variant.usesPaddingChar(i8) && _decodeBase64Escape(base64Variant, i8, i9) != -2) {
                                throw reportInvalidBase64Char(base64Variant, i8, i9, "expected padding character '" + base64Variant.getPaddingChar() + "'");
                            }
                            bArr[i10] = (byte) (i4 >> 4);
                            i10++;
                        }
                    }
                    i6 = (i4 << 6) | iDecodeBase64Char2;
                    if (this._inputPtr >= this._inputEnd) {
                        _loadMoreGuaranteed();
                    }
                    byte[] bArr10 = this._inputBuffer;
                    int i114 = this._inputPtr;
                    this._inputPtr = i114 + 1;
                    i7 = bArr10[i114] & 255;
                    iDecodeBase64Char3 = base64Variant.decodeBase64Char(i7);
                    if (iDecodeBase64Char3 < 0) {
                        if (iDecodeBase64Char3 != -2) {
                            i2 = 3;
                        } else {
                            if (i7 == 34) {
                                int i115 = i10 + 1;
                                bArr[i10] = (byte) (i6 >> 10);
                                i10 += 2;
                                bArr[i115] = (byte) (i6 >> 2);
                                if (base64Variant.usesPadding()) {
                                    break;
                                }
                                this._inputPtr--;
                                _handleBase64MissingPadding(base64Variant);
                                break;
                            }
                            i2 = 3;
                            iDecodeBase64Char3 = _decodeBase64Escape(base64Variant, i7, 3);
                        }
                        if (iDecodeBase64Char3 == -2) {
                            int i23 = i10 + 1;
                            bArr[i10] = (byte) (i6 >> 10);
                            i10 += 2;
                            bArr[i23] = (byte) (i6 >> 2);
                        }
                        i9 = i2;
                    } else {
                        i2 = 3;
                    }
                    int i24 = (i6 << 6) | iDecodeBase64Char3;
                    bArr[i10] = (byte) (i24 >> 16);
                    int i25 = i10 + 2;
                    bArr[i10 + 1] = (byte) (i24 >> 8);
                    i10 += 3;
                    bArr[i25] = (byte) i24;
                    i9 = i2;
                }
            }
            i2 = i9;
            i9 = i2;
        }
        this._tokenIncomplete = false;
        if (i10 <= 0) {
            return i11;
        }
        int i26 = i11 + i10;
        outputStream.write(bArr, 0, i10);
        return i26;
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserBase
    public void _releaseBuffers() throws IOException {
        byte[] bArr;
        byte[] bArr2;
        super._releaseBuffers();
        this._symbols.release();
        if (!this._bufferRecyclable || (bArr = this._inputBuffer) == null || bArr == (bArr2 = ParserMinimalBase.NO_BYTES)) {
            return;
        }
        this._inputBuffer = bArr2;
        this._ioContext.releaseReadIOBuffer(bArr);
    }

    public void _reportInvalidChar(int i2) throws JsonParseException {
        if (i2 < 32) {
            _throwInvalidSpace(i2);
        }
        _reportInvalidInitial(i2);
    }

    public void _reportInvalidInitial(int i2) throws JsonParseException {
        _reportError("Invalid UTF-8 start byte 0x" + Integer.toHexString(i2));
    }

    public void _reportInvalidOther(int i2) throws JsonParseException {
        _reportError("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i2));
    }

    public void _reportInvalidToken(String str, int i2) throws IOException {
        this._inputPtr = i2;
        _reportInvalidToken(str, _validJsonTokenList());
    }

    public final void _skipCR() throws IOException {
        if (this._inputPtr < this._inputEnd || _loadMore()) {
            byte[] bArr = this._inputBuffer;
            int i2 = this._inputPtr;
            if (bArr[i2] == 10) {
                this._inputPtr = i2 + 1;
            }
        }
        this._currInputRow++;
        this._currInputRowStart = this._inputPtr;
    }

    public void _skipString() throws IOException {
        this._tokenIncomplete = false;
        int[] iArr = j;
        byte[] bArr = this._inputBuffer;
        while (true) {
            int i2 = this._inputPtr;
            int i3 = this._inputEnd;
            if (i2 >= i3) {
                _loadMoreGuaranteed();
                i2 = this._inputPtr;
                i3 = this._inputEnd;
            }
            while (true) {
                if (i2 >= i3) {
                    this._inputPtr = i2;
                    break;
                }
                int i4 = i2 + 1;
                int i5 = bArr[i2] & 255;
                int i6 = iArr[i5];
                if (i6 != 0) {
                    this._inputPtr = i4;
                    if (i5 != 34) {
                        if (i6 == 1) {
                            _decodeEscaped();
                            break;
                        }
                        if (i6 == 2) {
                            B();
                            break;
                        }
                        if (i6 == 3) {
                            C();
                            break;
                        }
                        if (i6 == 4) {
                            D(i5);
                            break;
                        } else if (i5 >= 32) {
                            _reportInvalidChar(i5);
                            break;
                        } else {
                            _throwUnquotedSpace(i5, "string value");
                            break;
                        }
                    }
                    return;
                }
                i2 = i4;
            }
        }
    }

    public final void d() throws JsonParseException {
        J();
        if (!this._parsingContext.inArray()) {
            _reportMismatchedEndMarker(93, '}');
        }
        this._parsingContext = this._parsingContext.clearAndGetParent();
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public void finishToken() throws IOException {
        if (this._tokenIncomplete) {
            this._tokenIncomplete = false;
            _finishString();
        }
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserBase, com.azure.json.implementation.jackson.core.base.ParserMinimalBase, com.azure.json.implementation.jackson.core.JsonParser
    public byte[] getBinaryValue(Base64Variant base64Variant) throws IOException {
        JsonToken jsonToken = this._currToken;
        if (jsonToken != JsonToken.VALUE_STRING && (jsonToken != JsonToken.VALUE_EMBEDDED_OBJECT || this._binaryValue == null)) {
            _reportError("Current token (" + this._currToken + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this._tokenIncomplete) {
            try {
                this._binaryValue = _decodeBase64(base64Variant);
                this._tokenIncomplete = false;
            } catch (IllegalArgumentException e2) {
                throw _constructError("Failed to decode VALUE_STRING as base64 (" + base64Variant + "): " + e2.getMessage());
            }
        } else if (this._binaryValue == null) {
            ByteArrayBuilder byteArrayBuilder_getByteArrayBuilder = _getByteArrayBuilder();
            _decodeBase64(getText(), byteArrayBuilder_getByteArrayBuilder, base64Variant);
            this._binaryValue = byteArrayBuilder_getByteArrayBuilder.toByteArray();
        }
        return this._binaryValue;
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public ObjectCodec getCodec() {
        return this._objectCodec;
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserBase, com.azure.json.implementation.jackson.core.JsonParser
    public JsonLocation getCurrentLocation() {
        return new JsonLocation(_contentReference(), this._currInputProcessed + ((long) this._inputPtr), -1L, this._currInputRow, (this._inputPtr - this._currInputRowStart) + 1);
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public Object getInputSource() {
        return this._inputStream;
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public JacksonFeatureSet<StreamReadCapability> getReadCapabilities() {
        return ParserBase.JSON_READ_CAPABILITIES;
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserMinimalBase, com.azure.json.implementation.jackson.core.JsonParser
    public String getText() throws IOException {
        JsonToken jsonToken = this._currToken;
        if (jsonToken != JsonToken.VALUE_STRING) {
            return _getText2(jsonToken);
        }
        if (!this._tokenIncomplete) {
            return this._textBuffer.contentsAsString();
        }
        this._tokenIncomplete = false;
        return _finishAndReturnString();
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserMinimalBase, com.azure.json.implementation.jackson.core.JsonParser
    public char[] getTextCharacters() throws IOException {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == null) {
            return null;
        }
        int iId = jsonToken.id();
        if (iId != 5) {
            if (iId != 6) {
                if (iId != 7 && iId != 8) {
                    return this._currToken.asCharArray();
                }
            } else if (this._tokenIncomplete) {
                this._tokenIncomplete = false;
                _finishString();
            }
            return this._textBuffer.getTextBuffer();
        }
        if (!this._nameCopied) {
            String currentName = this._parsingContext.getCurrentName();
            int length = currentName.length();
            char[] cArr = this._nameCopyBuffer;
            if (cArr == null) {
                this._nameCopyBuffer = this._ioContext.allocNameCopyBuffer(length);
            } else if (cArr.length < length) {
                this._nameCopyBuffer = new char[length];
            }
            currentName.getChars(0, length, this._nameCopyBuffer, 0);
            this._nameCopied = true;
        }
        return this._nameCopyBuffer;
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserMinimalBase, com.azure.json.implementation.jackson.core.JsonParser
    public int getTextLength() throws IOException {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == null) {
            return 0;
        }
        int iId = jsonToken.id();
        if (iId == 5) {
            return this._parsingContext.getCurrentName().length();
        }
        if (iId != 6) {
            if (iId != 7 && iId != 8) {
                return this._currToken.asCharArray().length;
            }
        } else if (this._tokenIncomplete) {
            this._tokenIncomplete = false;
            _finishString();
        }
        return this._textBuffer.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0011, code lost:
    
        if (r0 != 8) goto L16;
     */
    @Override // com.azure.json.implementation.jackson.core.base.ParserMinimalBase, com.azure.json.implementation.jackson.core.JsonParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getTextOffset() throws java.io.IOException {
        /*
            r3 = this;
            com.azure.json.implementation.jackson.core.JsonToken r0 = r3._currToken
            r1 = 0
            if (r0 == 0) goto L24
            int r0 = r0.id()
            r2 = 6
            if (r0 == r2) goto L14
            r2 = 7
            if (r0 == r2) goto L1d
            r2 = 8
            if (r0 == r2) goto L1d
            goto L24
        L14:
            boolean r0 = r3._tokenIncomplete
            if (r0 == 0) goto L1d
            r3._tokenIncomplete = r1
            r3._finishString()
        L1d:
            com.azure.json.implementation.jackson.core.util.TextBuffer r0 = r3._textBuffer
            int r0 = r0.getTextOffset()
            return r0
        L24:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.azure.json.implementation.jackson.core.json.UTF8StreamJsonParser.getTextOffset():int");
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserBase, com.azure.json.implementation.jackson.core.JsonParser
    public JsonLocation getTokenLocation() {
        if (this._currToken != JsonToken.FIELD_NAME) {
            return new JsonLocation(_contentReference(), this._tokenInputTotal - 1, -1L, this._tokenInputRow, this._tokenInputCol);
        }
        return new JsonLocation(_contentReference(), this._currInputProcessed + ((long) (this._nameStartOffset - 1)), -1L, this._nameStartRow, this._nameStartCol);
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserMinimalBase, com.azure.json.implementation.jackson.core.JsonParser
    public int getValueAsInt() throws IOException {
        JsonToken jsonToken = this._currToken;
        if (jsonToken != JsonToken.VALUE_NUMBER_INT && jsonToken != JsonToken.VALUE_NUMBER_FLOAT) {
            return super.getValueAsInt(0);
        }
        int i2 = this._numTypesValid;
        if ((i2 & 1) == 0) {
            if (i2 == 0) {
                return _parseIntValue();
            }
            if ((i2 & 1) == 0) {
                convertNumberToInt();
            }
        }
        return this._numberInt;
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserMinimalBase, com.azure.json.implementation.jackson.core.JsonParser
    public String getValueAsString() throws IOException {
        JsonToken jsonToken = this._currToken;
        if (jsonToken != JsonToken.VALUE_STRING) {
            return jsonToken == JsonToken.FIELD_NAME ? getCurrentName() : super.getValueAsString(null);
        }
        if (!this._tokenIncomplete) {
            return this._textBuffer.contentsAsString();
        }
        this._tokenIncomplete = false;
        return _finishAndReturnString();
    }

    public final void h() throws JsonParseException {
        J();
        if (!this._parsingContext.inObject()) {
            _reportMismatchedEndMarker(125, ']');
        }
        this._parsingContext = this._parsingContext.clearAndGetParent();
    }

    public final JsonToken i(int i2) throws JsonParseException {
        if (i2 == 125) {
            h();
            JsonToken jsonToken = JsonToken.END_OBJECT;
            this._currToken = jsonToken;
            return jsonToken;
        }
        d();
        JsonToken jsonToken2 = JsonToken.END_ARRAY;
        this._currToken = jsonToken2;
        return jsonToken2;
    }

    public final int l(int i2) throws IOException {
        int i3 = i2 & 15;
        byte[] bArr = this._inputBuffer;
        int i4 = this._inputPtr;
        int i5 = i4 + 1;
        this._inputPtr = i5;
        byte b2 = bArr[i4];
        if ((b2 & 192) != 128) {
            _reportInvalidOther(b2 & 255, i5);
        }
        int i6 = (i3 << 6) | (b2 & 63);
        byte[] bArr2 = this._inputBuffer;
        int i7 = this._inputPtr;
        int i8 = i7 + 1;
        this._inputPtr = i8;
        byte b3 = bArr2[i7];
        if ((b3 & 192) != 128) {
            _reportInvalidOther(b3 & 255, i8);
        }
        return (i6 << 6) | (b3 & 63);
    }

    public final void n(char[] cArr, int i2) throws IOException {
        int[] iArr = j;
        byte[] bArr = this._inputBuffer;
        while (true) {
            int i3 = this._inputPtr;
            if (i3 >= this._inputEnd) {
                _loadMoreGuaranteed();
                i3 = this._inputPtr;
            }
            int i4 = 0;
            if (i2 >= cArr.length) {
                cArr = this._textBuffer.finishCurrentSegment();
                i2 = 0;
            }
            int iMin = Math.min(this._inputEnd, (cArr.length - i2) + i3);
            while (true) {
                if (i3 >= iMin) {
                    this._inputPtr = i3;
                    break;
                }
                int i5 = i3 + 1;
                int i_decodeEscaped = bArr[i3] & 255;
                int i6 = iArr[i_decodeEscaped];
                if (i6 != 0) {
                    this._inputPtr = i5;
                    if (i_decodeEscaped != 34) {
                        if (i6 == 1) {
                            i_decodeEscaped = _decodeEscaped();
                        } else if (i6 == 2) {
                            i_decodeEscaped = j(i_decodeEscaped);
                        } else if (i6 == 3) {
                            i_decodeEscaped = this._inputEnd - i5 >= 2 ? l(i_decodeEscaped) : k(i_decodeEscaped);
                        } else if (i6 == 4) {
                            int iM = m(i_decodeEscaped);
                            int i7 = i2 + 1;
                            cArr[i2] = (char) ((iM >> 10) | 55296);
                            if (i7 >= cArr.length) {
                                cArr = this._textBuffer.finishCurrentSegment();
                                i2 = 0;
                            } else {
                                i2 = i7;
                            }
                            i_decodeEscaped = (iM & 1023) | 56320;
                        } else if (i_decodeEscaped < 32) {
                            _throwUnquotedSpace(i_decodeEscaped, "string value");
                        } else {
                            _reportInvalidChar(i_decodeEscaped);
                        }
                        if (i2 >= cArr.length) {
                            cArr = this._textBuffer.finishCurrentSegment();
                        } else {
                            i4 = i2;
                        }
                        i2 = i4 + 1;
                        cArr[i4] = (char) i_decodeEscaped;
                        break;
                    }
                    this._textBuffer.setCurrentLength(i2);
                    return;
                }
                cArr[i2] = (char) i_decodeEscaped;
                i3 = i5;
                i2++;
            }
        }
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public Boolean nextBooleanValue() throws IOException {
        if (this._currToken != JsonToken.FIELD_NAME) {
            JsonToken jsonTokenNextToken = nextToken();
            if (jsonTokenNextToken == JsonToken.VALUE_TRUE) {
                return Boolean.TRUE;
            }
            if (jsonTokenNextToken == JsonToken.VALUE_FALSE) {
                return Boolean.FALSE;
            }
            return null;
        }
        this._nameCopied = false;
        JsonToken jsonToken = this._nextToken;
        this._nextToken = null;
        this._currToken = jsonToken;
        if (jsonToken == JsonToken.VALUE_TRUE) {
            return Boolean.TRUE;
        }
        if (jsonToken == JsonToken.VALUE_FALSE) {
            return Boolean.FALSE;
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
        }
        return null;
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public boolean nextFieldName(SerializableString serializableString) throws IOException {
        int i2 = 0;
        this._numTypesValid = 0;
        if (this._currToken == JsonToken.FIELD_NAME) {
            r();
            return false;
        }
        if (this._tokenIncomplete) {
            _skipString();
        }
        int iG = G();
        if (iG < 0) {
            close();
            this._currToken = null;
            return false;
        }
        this._binaryValue = null;
        if (iG == 93) {
            d();
            this._currToken = JsonToken.END_ARRAY;
            return false;
        }
        if (iG == 125) {
            h();
            this._currToken = JsonToken.END_OBJECT;
            return false;
        }
        if (this._parsingContext.expectComma()) {
            if (iG != 44) {
                _reportUnexpectedChar(iG, "was expecting comma to separate " + this._parsingContext.typeDesc() + " entries");
            }
            iG = E();
            if ((this._features & b) != 0 && (iG == 93 || iG == 125)) {
                i(iG);
                return false;
            }
        }
        if (!this._parsingContext.inObject()) {
            J();
            s(iG);
            return false;
        }
        K();
        if (iG == 34) {
            byte[] bArrAsQuotedUTF8 = serializableString.asQuotedUTF8();
            int length = bArrAsQuotedUTF8.length;
            int i3 = this._inputPtr;
            if (i3 + length + 4 < this._inputEnd) {
                int i4 = length + i3;
                if (this._inputBuffer[i4] == 34) {
                    while (i3 != i4) {
                        if (bArrAsQuotedUTF8[i2] == this._inputBuffer[i3]) {
                            i2++;
                            i3++;
                        }
                    }
                    this._parsingContext.setCurrentName(serializableString.getValue());
                    p(y(i3 + 1));
                    return true;
                }
            }
        }
        return o(iG, serializableString);
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public int nextIntValue(int i2) throws IOException {
        if (this._currToken != JsonToken.FIELD_NAME) {
            return nextToken() == JsonToken.VALUE_NUMBER_INT ? getIntValue() : i2;
        }
        this._nameCopied = false;
        JsonToken jsonToken = this._nextToken;
        this._nextToken = null;
        this._currToken = jsonToken;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT) {
            return getIntValue();
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
        }
        return i2;
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public long nextLongValue(long j2) throws IOException {
        if (this._currToken != JsonToken.FIELD_NAME) {
            return nextToken() == JsonToken.VALUE_NUMBER_INT ? getLongValue() : j2;
        }
        this._nameCopied = false;
        JsonToken jsonToken = this._nextToken;
        this._nextToken = null;
        this._currToken = jsonToken;
        if (jsonToken == JsonToken.VALUE_NUMBER_INT) {
            return getLongValue();
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
        }
        return j2;
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public String nextTextValue() throws IOException {
        if (this._currToken != JsonToken.FIELD_NAME) {
            if (nextToken() == JsonToken.VALUE_STRING) {
                return getText();
            }
            return null;
        }
        this._nameCopied = false;
        JsonToken jsonToken = this._nextToken;
        this._nextToken = null;
        this._currToken = jsonToken;
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (!this._tokenIncomplete) {
                return this._textBuffer.contentsAsString();
            }
            this._tokenIncomplete = false;
            return _finishAndReturnString();
        }
        if (jsonToken == JsonToken.START_ARRAY) {
            this._parsingContext = this._parsingContext.createChildArrayContext(this._tokenInputRow, this._tokenInputCol);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this._parsingContext = this._parsingContext.createChildObjectContext(this._tokenInputRow, this._tokenInputCol);
        }
        return null;
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserMinimalBase, com.azure.json.implementation.jackson.core.JsonParser
    public JsonToken nextToken() throws IOException {
        JsonToken jsonToken_parseNegNumber;
        JsonToken jsonToken = this._currToken;
        JsonToken jsonToken2 = JsonToken.FIELD_NAME;
        if (jsonToken == jsonToken2) {
            return r();
        }
        this._numTypesValid = 0;
        if (this._tokenIncomplete) {
            _skipString();
        }
        int iG = G();
        if (iG < 0) {
            close();
            this._currToken = null;
            return null;
        }
        this._binaryValue = null;
        if (iG == 93) {
            d();
            JsonToken jsonToken3 = JsonToken.END_ARRAY;
            this._currToken = jsonToken3;
            return jsonToken3;
        }
        if (iG == 125) {
            h();
            JsonToken jsonToken4 = JsonToken.END_OBJECT;
            this._currToken = jsonToken4;
            return jsonToken4;
        }
        if (this._parsingContext.expectComma()) {
            if (iG != 44) {
                _reportUnexpectedChar(iG, "was expecting comma to separate " + this._parsingContext.typeDesc() + " entries");
            }
            iG = E();
            if ((this._features & b) != 0 && (iG == 93 || iG == 125)) {
                return i(iG);
            }
        }
        if (!this._parsingContext.inObject()) {
            J();
            return s(iG);
        }
        K();
        this._parsingContext.setCurrentName(_parseName(iG));
        this._currToken = jsonToken2;
        int iW = w();
        J();
        if (iW == 34) {
            this._tokenIncomplete = true;
            this._nextToken = JsonToken.VALUE_STRING;
            return this._currToken;
        }
        if (iW == 45) {
            jsonToken_parseNegNumber = _parseNegNumber();
        } else if (iW == 46) {
            jsonToken_parseNegNumber = _parseFloatThatStartsWithPeriod();
        } else if (iW == 91) {
            jsonToken_parseNegNumber = JsonToken.START_ARRAY;
        } else if (iW == 102) {
            _matchFalse();
            jsonToken_parseNegNumber = JsonToken.VALUE_FALSE;
        } else if (iW == 110) {
            _matchNull();
            jsonToken_parseNegNumber = JsonToken.VALUE_NULL;
        } else if (iW == 116) {
            _matchTrue();
            jsonToken_parseNegNumber = JsonToken.VALUE_TRUE;
        } else if (iW != 123) {
            switch (iW) {
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    jsonToken_parseNegNumber = _parsePosNumber(iW);
                    break;
                default:
                    jsonToken_parseNegNumber = _handleUnexpectedValue(iW);
                    break;
            }
        } else {
            jsonToken_parseNegNumber = JsonToken.START_OBJECT;
        }
        this._nextToken = jsonToken_parseNegNumber;
        return this._currToken;
    }

    public final boolean o(int i2, SerializableString serializableString) throws IOException {
        JsonToken jsonToken_parseNegNumber;
        String str_parseName = _parseName(i2);
        this._parsingContext.setCurrentName(str_parseName);
        boolean zEquals = str_parseName.equals(serializableString.getValue());
        this._currToken = JsonToken.FIELD_NAME;
        int iW = w();
        J();
        if (iW == 34) {
            this._tokenIncomplete = true;
            this._nextToken = JsonToken.VALUE_STRING;
            return zEquals;
        }
        if (iW == 45) {
            jsonToken_parseNegNumber = _parseNegNumber();
        } else if (iW == 46) {
            jsonToken_parseNegNumber = _parseFloatThatStartsWithPeriod();
        } else if (iW == 91) {
            jsonToken_parseNegNumber = JsonToken.START_ARRAY;
        } else if (iW == 102) {
            _matchFalse();
            jsonToken_parseNegNumber = JsonToken.VALUE_FALSE;
        } else if (iW == 110) {
            _matchNull();
            jsonToken_parseNegNumber = JsonToken.VALUE_NULL;
        } else if (iW == 116) {
            _matchTrue();
            jsonToken_parseNegNumber = JsonToken.VALUE_TRUE;
        } else if (iW != 123) {
            switch (iW) {
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    jsonToken_parseNegNumber = _parsePosNumber(iW);
                    break;
                default:
                    jsonToken_parseNegNumber = _handleUnexpectedValue(iW);
                    break;
            }
        } else {
            jsonToken_parseNegNumber = JsonToken.START_OBJECT;
        }
        this._nextToken = jsonToken_parseNegNumber;
        return zEquals;
    }

    public final String parseEscapedName(int[] iArr, int i2, int i3, int i4, int i5) throws IOException {
        int[] iArr2 = _icLatin1;
        while (true) {
            if (iArr2[i4] != 0) {
                if (i4 == 34) {
                    break;
                }
                if (i4 != 92) {
                    _throwUnquotedSpace(i4, "name");
                } else {
                    i4 = _decodeEscaped();
                }
                if (i4 > 127) {
                    int i6 = 0;
                    if (i5 >= 4) {
                        if (i2 >= iArr.length) {
                            iArr = ParserBase.growArrayBy(iArr, iArr.length);
                            this._quadBuffer = iArr;
                        }
                        iArr[i2] = i3;
                        i2++;
                        i3 = 0;
                        i5 = 0;
                    }
                    if (i4 < 2048) {
                        i3 = (i3 << 8) | (i4 >> 6) | 192;
                        i5++;
                    } else {
                        int i7 = (i3 << 8) | (i4 >> 12) | 224;
                        int i8 = i5 + 1;
                        if (i8 >= 4) {
                            if (i2 >= iArr.length) {
                                iArr = ParserBase.growArrayBy(iArr, iArr.length);
                                this._quadBuffer = iArr;
                            }
                            iArr[i2] = i7;
                            i2++;
                            i8 = 0;
                        } else {
                            i6 = i7;
                        }
                        i3 = (i6 << 8) | ((i4 >> 6) & 63) | 128;
                        i5 = i8 + 1;
                    }
                    i4 = (i4 & 63) | 128;
                }
            }
            if (i5 < 4) {
                i5++;
                i3 = (i3 << 8) | i4;
            } else {
                if (i2 >= iArr.length) {
                    iArr = ParserBase.growArrayBy(iArr, iArr.length);
                    this._quadBuffer = iArr;
                }
                iArr[i2] = i3;
                i3 = i4;
                i2++;
                i5 = 1;
            }
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                _reportInvalidEOF(" in field name", JsonToken.FIELD_NAME);
            }
            byte[] bArr = this._inputBuffer;
            int i9 = this._inputPtr;
            this._inputPtr = i9 + 1;
            i4 = bArr[i9] & 255;
        }
        if (i5 > 0) {
            if (i2 >= iArr.length) {
                iArr = ParserBase.growArrayBy(iArr, iArr.length);
                this._quadBuffer = iArr;
            }
            iArr[i2] = _padLastQuad(i3, i5);
            i2++;
        }
        String strFindName = this._symbols.findName(iArr, i2);
        return strFindName == null ? N(iArr, i2, i5) : strFindName;
    }

    public final String parseLongName(int i2, int i3, int i4) throws IOException {
        int[] iArr = this._quadBuffer;
        iArr[0] = this.a;
        iArr[1] = i3;
        iArr[2] = i4;
        byte[] bArr = this._inputBuffer;
        int[] iArr2 = _icLatin1;
        int i5 = i2;
        int i6 = 3;
        while (true) {
            int i7 = this._inputPtr;
            if (i7 + 4 > this._inputEnd) {
                return parseEscapedName(this._quadBuffer, i6, 0, i5, 0);
            }
            int i8 = i7 + 1;
            this._inputPtr = i8;
            int i9 = bArr[i7] & 255;
            if (iArr2[i9] != 0) {
                return i9 == 34 ? R(this._quadBuffer, i6, i5, 1) : parseEscapedName(this._quadBuffer, i6, i5, i9, 1);
            }
            int i10 = (i5 << 8) | i9;
            int i11 = i7 + 2;
            this._inputPtr = i11;
            int i12 = bArr[i8] & 255;
            if (iArr2[i12] != 0) {
                return i12 == 34 ? R(this._quadBuffer, i6, i10, 2) : parseEscapedName(this._quadBuffer, i6, i10, i12, 2);
            }
            int i13 = (i10 << 8) | i12;
            int i14 = i7 + 3;
            this._inputPtr = i14;
            int i15 = bArr[i11] & 255;
            if (iArr2[i15] != 0) {
                return i15 == 34 ? R(this._quadBuffer, i6, i13, 3) : parseEscapedName(this._quadBuffer, i6, i13, i15, 3);
            }
            int i16 = (i13 << 8) | i15;
            this._inputPtr = i7 + 4;
            int i17 = bArr[i14] & 255;
            if (iArr2[i17] != 0) {
                return i17 == 34 ? R(this._quadBuffer, i6, i16, 4) : parseEscapedName(this._quadBuffer, i6, i16, i17, 4);
            }
            int[] iArr3 = this._quadBuffer;
            if (i6 >= iArr3.length) {
                this._quadBuffer = ParserBase.growArrayBy(iArr3, i6);
            }
            this._quadBuffer[i6] = i16;
            i5 = i17;
            i6++;
        }
    }

    public final String parseMediumName(int i2) throws IOException {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i3 = this._inputPtr;
        int i4 = i3 + 1;
        this._inputPtr = i4;
        int i5 = bArr[i3] & 255;
        if (iArr[i5] != 0) {
            return i5 == 34 ? P(this.a, i2, 1) : U(this.a, i2, i5, 1);
        }
        int i6 = (i2 << 8) | i5;
        int i7 = i3 + 2;
        this._inputPtr = i7;
        int i8 = bArr[i4] & 255;
        if (iArr[i8] != 0) {
            return i8 == 34 ? P(this.a, i6, 2) : U(this.a, i6, i8, 2);
        }
        int i9 = (i6 << 8) | i8;
        int i10 = i3 + 3;
        this._inputPtr = i10;
        int i11 = bArr[i7] & 255;
        if (iArr[i11] != 0) {
            return i11 == 34 ? P(this.a, i9, 3) : U(this.a, i9, i11, 3);
        }
        int i12 = (i9 << 8) | i11;
        this._inputPtr = i3 + 4;
        int i13 = bArr[i10] & 255;
        if (iArr[i13] != 0) {
            return i13 == 34 ? P(this.a, i12, 4) : U(this.a, i12, i13, 4);
        }
        return parseMediumName2(i13, i12);
    }

    public final String parseMediumName2(int i2, int i3) throws IOException {
        byte[] bArr = this._inputBuffer;
        int[] iArr = _icLatin1;
        int i4 = this._inputPtr;
        int i5 = i4 + 1;
        this._inputPtr = i5;
        int i6 = bArr[i4] & 255;
        if (iArr[i6] != 0) {
            return i6 == 34 ? Q(this.a, i3, i2, 1) : V(this.a, i3, i2, i6, 1);
        }
        int i7 = (i2 << 8) | i6;
        int i8 = i4 + 2;
        this._inputPtr = i8;
        int i9 = bArr[i5] & 255;
        if (iArr[i9] != 0) {
            return i9 == 34 ? Q(this.a, i3, i7, 2) : V(this.a, i3, i7, i9, 2);
        }
        int i10 = (i7 << 8) | i9;
        int i11 = i4 + 3;
        this._inputPtr = i11;
        int i12 = bArr[i8] & 255;
        if (iArr[i12] != 0) {
            return i12 == 34 ? Q(this.a, i3, i10, 3) : V(this.a, i3, i10, i12, 3);
        }
        int i13 = (i10 << 8) | i12;
        this._inputPtr = i4 + 4;
        int i14 = bArr[i11] & 255;
        if (iArr[i14] != 0) {
            return i14 == 34 ? Q(this.a, i3, i13, 4) : V(this.a, i3, i13, i14, 4);
        }
        return parseLongName(i14, i3, i13);
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public int readBinaryValue(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        if (!this._tokenIncomplete || this._currToken != JsonToken.VALUE_STRING) {
            byte[] binaryValue = getBinaryValue(base64Variant);
            outputStream.write(binaryValue);
            return binaryValue.length;
        }
        byte[] bArrAllocBase64Buffer = this._ioContext.allocBase64Buffer();
        try {
            return _readBinary(base64Variant, outputStream, bArrAllocBase64Buffer);
        } finally {
            this._ioContext.releaseBase64Buffer(bArrAllocBase64Buffer);
        }
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public int releaseBuffered(OutputStream outputStream) throws IOException {
        int i2 = this._inputEnd;
        int i3 = this._inputPtr;
        int i4 = i2 - i3;
        if (i4 < 1) {
            return 0;
        }
        this._inputPtr = i3 + i4;
        outputStream.write(this._inputBuffer, i3, i4);
        return i4;
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public void setCodec(ObjectCodec objectCodec) {
        this._objectCodec = objectCodec;
    }

    public String slowParseName() throws IOException {
        if (this._inputPtr >= this._inputEnd && !_loadMore()) {
            _reportInvalidEOF(": was expecting closing '\"' for name", JsonToken.FIELD_NAME);
        }
        byte[] bArr = this._inputBuffer;
        int i2 = this._inputPtr;
        this._inputPtr = i2 + 1;
        int i3 = bArr[i2] & 255;
        return i3 == 34 ? "" : parseEscapedName(this._quadBuffer, 0, 0, i3, 0);
    }

    public final JsonToken u(char[] cArr, int i2, boolean z2, int i3) throws IOException {
        char[] cArrFinishCurrentSegment = cArr;
        int i4 = i2;
        int i5 = i3;
        while (true) {
            if (this._inputPtr >= this._inputEnd && !_loadMore()) {
                this._textBuffer.setCurrentLength(i4);
                return resetInt(z2, i5);
            }
            byte[] bArr = this._inputBuffer;
            int i6 = this._inputPtr;
            this._inputPtr = i6 + 1;
            int i7 = bArr[i6] & 255;
            if (i7 > 57 || i7 < 48) {
                if (i7 == 46 || i7 == 101 || i7 == 69) {
                    return t(cArrFinishCurrentSegment, i4, i7, z2, i5);
                }
                this._inputPtr = i6;
                this._textBuffer.setCurrentLength(i4);
                if (this._parsingContext.inRoot()) {
                    M(this._inputBuffer[this._inputPtr] & 255);
                }
                return resetInt(z2, i5);
            }
            if (i4 >= cArrFinishCurrentSegment.length) {
                i4 = 0;
                cArrFinishCurrentSegment = this._textBuffer.finishCurrentSegment();
            }
            cArrFinishCurrentSegment[i4] = (char) i7;
            i5++;
            i4++;
        }
    }

    public UTF8StreamJsonParser(IOContext iOContext, int i2, InputStream inputStream, ObjectCodec objectCodec, ByteQuadsCanonicalizer byteQuadsCanonicalizer, byte[] bArr, int i3, int i4, int i5, boolean z2) {
        super(iOContext, i2);
        this._quadBuffer = new int[16];
        this._inputStream = inputStream;
        this._objectCodec = objectCodec;
        this._symbols = byteQuadsCanonicalizer;
        this._inputBuffer = bArr;
        this._inputPtr = i3;
        this._inputEnd = i4;
        this._currInputRowStart = i3 - i5;
        this._currInputProcessed = (-i3) + i5;
        this._bufferRecyclable = z2;
    }

    public void _reportInvalidOther(int i2, int i3) throws JsonParseException {
        this._inputPtr = i3;
        _reportInvalidOther(i2);
    }

    public void _reportInvalidToken(String str) throws IOException {
        _reportInvalidToken(str, _validJsonTokenList());
    }

    public void _reportInvalidToken(String str, String str2) throws IOException {
        StringBuilder sb = new StringBuilder(str);
        do {
            if (this._inputPtr < this._inputEnd || _loadMore()) {
                byte[] bArr = this._inputBuffer;
                int i2 = this._inputPtr;
                this._inputPtr = i2 + 1;
                char c_decodeCharForError = (char) _decodeCharForError(bArr[i2]);
                if (Character.isJavaIdentifierPart(c_decodeCharForError)) {
                    sb.append(c_decodeCharForError);
                }
            }
            _reportError("Unrecognized token '%s': was expecting %s", sb, str2);
        } while (sb.length() < 256);
        sb.append("...");
        _reportError("Unrecognized token '%s': was expecting %s", sb, str2);
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public int getText(Writer writer) throws IOException {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (this._tokenIncomplete) {
                this._tokenIncomplete = false;
                _finishString();
            }
            return this._textBuffer.contentsToWriter(writer);
        }
        if (jsonToken == JsonToken.FIELD_NAME) {
            String currentName = this._parsingContext.getCurrentName();
            writer.write(currentName);
            return currentName.length();
        }
        if (jsonToken == null) {
            return 0;
        }
        if (jsonToken.isNumeric()) {
            return this._textBuffer.contentsToWriter(writer);
        }
        char[] cArrAsCharArray = jsonToken.asCharArray();
        writer.write(cArrAsCharArray);
        return cArrAsCharArray.length;
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserMinimalBase, com.azure.json.implementation.jackson.core.JsonParser
    public int getValueAsInt(int i2) throws IOException {
        JsonToken jsonToken = this._currToken;
        if (jsonToken != JsonToken.VALUE_NUMBER_INT && jsonToken != JsonToken.VALUE_NUMBER_FLOAT) {
            return super.getValueAsInt(i2);
        }
        int i3 = this._numTypesValid;
        if ((i3 & 1) == 0) {
            if (i3 == 0) {
                return _parseIntValue();
            }
            if ((i3 & 1) == 0) {
                convertNumberToInt();
            }
        }
        return this._numberInt;
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserMinimalBase, com.azure.json.implementation.jackson.core.JsonParser
    public String getValueAsString(String str) throws IOException {
        JsonToken jsonToken = this._currToken;
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (this._tokenIncomplete) {
                this._tokenIncomplete = false;
                return _finishAndReturnString();
            }
            return this._textBuffer.contentsAsString();
        }
        if (jsonToken == JsonToken.FIELD_NAME) {
            return getCurrentName();
        }
        return super.getValueAsString(str);
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public String nextFieldName() throws IOException {
        JsonToken jsonToken_parseNegNumber;
        this._numTypesValid = 0;
        JsonToken jsonToken = this._currToken;
        JsonToken jsonToken2 = JsonToken.FIELD_NAME;
        if (jsonToken == jsonToken2) {
            r();
            return null;
        }
        if (this._tokenIncomplete) {
            _skipString();
        }
        int iG = G();
        if (iG < 0) {
            close();
            this._currToken = null;
            return null;
        }
        this._binaryValue = null;
        if (iG == 93) {
            d();
            this._currToken = JsonToken.END_ARRAY;
            return null;
        }
        if (iG == 125) {
            h();
            this._currToken = JsonToken.END_OBJECT;
            return null;
        }
        if (this._parsingContext.expectComma()) {
            if (iG != 44) {
                _reportUnexpectedChar(iG, "was expecting comma to separate " + this._parsingContext.typeDesc() + " entries");
            }
            iG = E();
            if ((this._features & b) != 0 && (iG == 93 || iG == 125)) {
                i(iG);
                return null;
            }
        }
        if (!this._parsingContext.inObject()) {
            J();
            s(iG);
            return null;
        }
        K();
        String str_parseName = _parseName(iG);
        this._parsingContext.setCurrentName(str_parseName);
        this._currToken = jsonToken2;
        int iW = w();
        J();
        if (iW == 34) {
            this._tokenIncomplete = true;
            this._nextToken = JsonToken.VALUE_STRING;
            return str_parseName;
        }
        if (iW == 45) {
            jsonToken_parseNegNumber = _parseNegNumber();
        } else if (iW == 46) {
            jsonToken_parseNegNumber = _parseFloatThatStartsWithPeriod();
        } else if (iW == 91) {
            jsonToken_parseNegNumber = JsonToken.START_ARRAY;
        } else if (iW == 102) {
            _matchFalse();
            jsonToken_parseNegNumber = JsonToken.VALUE_FALSE;
        } else if (iW == 110) {
            _matchNull();
            jsonToken_parseNegNumber = JsonToken.VALUE_NULL;
        } else if (iW == 116) {
            _matchTrue();
            jsonToken_parseNegNumber = JsonToken.VALUE_TRUE;
        } else if (iW != 123) {
            switch (iW) {
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                    jsonToken_parseNegNumber = _parsePosNumber(iW);
                    break;
                default:
                    jsonToken_parseNegNumber = _handleUnexpectedValue(iW);
                    break;
            }
        } else {
            jsonToken_parseNegNumber = JsonToken.START_OBJECT;
        }
        this._nextToken = jsonToken_parseNegNumber;
        return str_parseName;
    }
}
