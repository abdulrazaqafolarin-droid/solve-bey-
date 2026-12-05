package com.azure.json.implementation.jackson.core.json;

import com.azure.json.implementation.jackson.core.Base64Variant;
import com.azure.json.implementation.jackson.core.JsonLocation;
import com.azure.json.implementation.jackson.core.JsonParseException;
import com.azure.json.implementation.jackson.core.JsonParser;
import com.azure.json.implementation.jackson.core.JsonToken;
import com.azure.json.implementation.jackson.core.ObjectCodec;
import com.azure.json.implementation.jackson.core.StreamReadCapability;
import com.azure.json.implementation.jackson.core.base.ParserBase;
import com.azure.json.implementation.jackson.core.io.CharTypes;
import com.azure.json.implementation.jackson.core.io.IOContext;
import com.azure.json.implementation.jackson.core.sym.ByteQuadsCanonicalizer;
import com.azure.json.implementation.jackson.core.util.ByteArrayBuilder;
import com.azure.json.implementation.jackson.core.util.JacksonFeatureSet;
import com.facebook.internal.ServerProtocol;
import java.io.DataInput;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class UTF8DataInputJsonParser extends ParserBase {
    protected DataInput _inputData;
    protected int _nextByte;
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

    public UTF8DataInputJsonParser(IOContext iOContext, int i2, DataInput dataInput, ObjectCodec objectCodec, ByteQuadsCanonicalizer byteQuadsCanonicalizer, int i3) {
        super(iOContext, i2);
        this._quadBuffer = new int[16];
        this._objectCodec = objectCodec;
        this._symbols = byteQuadsCanonicalizer;
        this._inputData = dataInput;
        this._nextByte = i3;
    }

    private final int B() throws IOException {
        int unsignedByte = this._nextByte;
        if (unsignedByte < 0) {
            try {
                unsignedByte = this._inputData.readUnsignedByte();
            } catch (EOFException unused) {
                return _eofAsNextChar();
            }
        } else {
            this._nextByte = -1;
        }
        while (unsignedByte <= 32) {
            if (unsignedByte == 13 || unsignedByte == 10) {
                this._currInputRow++;
            }
            try {
                unsignedByte = this._inputData.readUnsignedByte();
            } catch (EOFException unused2) {
                return _eofAsNextChar();
            }
        }
        return (unsignedByte == 47 || unsignedByte == 35) ? A(unsignedByte) : unsignedByte;
    }

    private final boolean C() throws IOException {
        if ((this._features & i) == 0) {
            return false;
        }
        v();
        return true;
    }

    public static final int J(int i2, int i3) {
        return i3 == 4 ? i2 : i2 | ((-1) << (i3 << 3));
    }

    private String _finishAndReturnString() throws IOException {
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = j;
        int length = cArrEmptyAndGetCurrentSegment.length;
        int i2 = 0;
        while (true) {
            int unsignedByte = this._inputData.readUnsignedByte();
            if (iArr[unsignedByte] != 0) {
                if (unsignedByte == 34) {
                    return this._textBuffer.setCurrentAndReturn(i2);
                }
                h(cArrEmptyAndGetCurrentSegment, i2, unsignedByte);
                return this._textBuffer.contentsAsString();
            }
            int i3 = i2 + 1;
            cArrEmptyAndGetCurrentSegment[i2] = (char) unsignedByte;
            if (i3 >= length) {
                h(cArrEmptyAndGetCurrentSegment, i3, this._inputData.readUnsignedByte());
                return this._textBuffer.contentsAsString();
            }
            i2 = i3;
        }
    }

    private void _reportInvalidOther(int i2) throws JsonParseException {
        _reportError("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i2));
    }

    private final void c(String str, int i2, int i3) throws IOException {
        char c_decodeCharForError = (char) _decodeCharForError(i3);
        if (Character.isJavaIdentifierPart(c_decodeCharForError)) {
            _reportInvalidToken(c_decodeCharForError, str.substring(0, i2));
        }
    }

    private void d(int i2) throws JsonParseException {
        if (i2 == 93) {
            if (!this._parsingContext.inArray()) {
                _reportMismatchedEndMarker(i2, '}');
            }
            this._parsingContext = this._parsingContext.clearAndGetParent();
            this._currToken = JsonToken.END_ARRAY;
        }
        if (i2 == 125) {
            if (!this._parsingContext.inObject()) {
                _reportMismatchedEndMarker(i2, ']');
            }
            this._parsingContext = this._parsingContext.clearAndGetParent();
            this._currToken = JsonToken.END_OBJECT;
        }
    }

    public static int[] i(int[] iArr, int i2) {
        return iArr == null ? new int[i2] : Arrays.copyOf(iArr, iArr.length + i2);
    }

    private final JsonToken l() {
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

    private final JsonToken m(int i2) throws IOException {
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
            _matchToken("false", 1);
            JsonToken jsonToken3 = JsonToken.VALUE_FALSE;
            this._currToken = jsonToken3;
            return jsonToken3;
        }
        if (i2 == 110) {
            _matchToken("null", 1);
            JsonToken jsonToken4 = JsonToken.VALUE_NULL;
            this._currToken = jsonToken4;
            return jsonToken4;
        }
        if (i2 == 116) {
            _matchToken(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE, 1);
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

    private final void r() throws IOException {
        int[] inputCodeComment = CharTypes.getInputCodeComment();
        int unsignedByte = this._inputData.readUnsignedByte();
        while (true) {
            int i2 = inputCodeComment[unsignedByte];
            if (i2 != 0) {
                if (i2 == 2) {
                    w();
                } else if (i2 == 3) {
                    x();
                } else if (i2 == 4) {
                    y();
                } else if (i2 == 10 || i2 == 13) {
                    this._currInputRow++;
                } else if (i2 != 42) {
                    _reportInvalidChar(unsignedByte);
                } else {
                    unsignedByte = this._inputData.readUnsignedByte();
                    if (unsignedByte == 47) {
                        return;
                    }
                }
            }
            unsignedByte = this._inputData.readUnsignedByte();
        }
    }

    private final int s() throws IOException {
        int unsignedByte = this._nextByte;
        if (unsignedByte < 0) {
            unsignedByte = this._inputData.readUnsignedByte();
        } else {
            this._nextByte = -1;
        }
        if (unsignedByte == 58) {
            int unsignedByte2 = this._inputData.readUnsignedByte();
            if (unsignedByte2 > 32) {
                return (unsignedByte2 == 47 || unsignedByte2 == 35) ? t(unsignedByte2, true) : unsignedByte2;
            }
            if ((unsignedByte2 == 32 || unsignedByte2 == 9) && (unsignedByte2 = this._inputData.readUnsignedByte()) > 32) {
                return (unsignedByte2 == 47 || unsignedByte2 == 35) ? t(unsignedByte2, true) : unsignedByte2;
            }
            return t(unsignedByte2, true);
        }
        if (unsignedByte == 32 || unsignedByte == 9) {
            unsignedByte = this._inputData.readUnsignedByte();
        }
        if (unsignedByte != 58) {
            return t(unsignedByte, false);
        }
        int unsignedByte3 = this._inputData.readUnsignedByte();
        if (unsignedByte3 > 32) {
            return (unsignedByte3 == 47 || unsignedByte3 == 35) ? t(unsignedByte3, true) : unsignedByte3;
        }
        if ((unsignedByte3 == 32 || unsignedByte3 == 9) && (unsignedByte3 = this._inputData.readUnsignedByte()) > 32) {
            return (unsignedByte3 == 47 || unsignedByte3 == 35) ? t(unsignedByte3, true) : unsignedByte3;
        }
        return t(unsignedByte3, true);
    }

    private final void u() throws IOException {
        if ((this._features & h) == 0) {
            _reportUnexpectedChar(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        int unsignedByte = this._inputData.readUnsignedByte();
        if (unsignedByte == 47) {
            v();
        } else if (unsignedByte == 42) {
            r();
        } else {
            _reportUnexpectedChar(unsignedByte, "was expecting either '*' or '/' for a comment");
        }
    }

    private final void v() throws IOException {
        int[] inputCodeComment = CharTypes.getInputCodeComment();
        while (true) {
            int unsignedByte = this._inputData.readUnsignedByte();
            int i2 = inputCodeComment[unsignedByte];
            if (i2 != 0) {
                if (i2 == 2) {
                    w();
                } else if (i2 == 3) {
                    x();
                } else if (i2 == 4) {
                    y();
                } else if (i2 == 10 || i2 == 13) {
                    break;
                } else if (i2 != 42 && i2 < 0) {
                    _reportInvalidChar(unsignedByte);
                }
            }
        }
        this._currInputRow++;
    }

    public final int A(int i2) throws IOException {
        while (true) {
            if (i2 > 32) {
                if (i2 == 47) {
                    u();
                } else if (i2 != 35 || !C()) {
                    break;
                }
            } else if (i2 == 13 || i2 == 10) {
                this._currInputRow++;
            }
            i2 = this._inputData.readUnsignedByte();
        }
        return i2;
    }

    public final void D() throws IOException {
        int i2 = this._nextByte;
        if (i2 > 32) {
            _reportMissingRootWS(i2);
            return;
        }
        this._nextByte = -1;
        if (i2 == 13 || i2 == 10) {
            this._currInputRow++;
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
    public final String E(int[] iArr, int i2, int i3) throws JsonParseException {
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

    public final String F(int i2, int i3) throws JsonParseException {
        int iJ = J(i2, i3);
        String strFindName = this._symbols.findName(iJ);
        if (strFindName != null) {
            return strFindName;
        }
        int[] iArr = this._quadBuffer;
        iArr[0] = iJ;
        return E(iArr, 1, i3);
    }

    public final String G(int i2, int i3, int i4) throws JsonParseException {
        int iJ = J(i3, i4);
        String strFindName = this._symbols.findName(i2, iJ);
        if (strFindName != null) {
            return strFindName;
        }
        int[] iArr = this._quadBuffer;
        iArr[0] = i2;
        iArr[1] = iJ;
        return E(iArr, 2, i4);
    }

    public final String H(int i2, int i3, int i4, int i5) throws JsonParseException {
        int iJ = J(i4, i5);
        String strFindName = this._symbols.findName(i2, i3, iJ);
        if (strFindName != null) {
            return strFindName;
        }
        int[] iArr = this._quadBuffer;
        iArr[0] = i2;
        iArr[1] = i3;
        iArr[2] = J(iJ, i5);
        return E(iArr, 3, i5);
    }

    public final String I(int[] iArr, int i2, int i3, int i4) throws JsonParseException {
        if (i2 >= iArr.length) {
            iArr = i(iArr, iArr.length);
            this._quadBuffer = iArr;
        }
        int i5 = i2 + 1;
        iArr[i2] = J(i3, i4);
        String strFindName = this._symbols.findName(iArr, i5);
        return strFindName == null ? E(iArr, i5, i4) : strFindName;
    }

    public final String K(int i2, int i3, int i4) throws IOException {
        return parseEscapedName(this._quadBuffer, 0, i2, i3, i4);
    }

    public final String L(int i2, int i3, int i4, int i5) throws IOException {
        int[] iArr = this._quadBuffer;
        iArr[0] = i2;
        return parseEscapedName(iArr, 1, i3, i4, i5);
    }

    public final String M(int i2, int i3, int i4, int i5, int i6) throws IOException {
        int[] iArr = this._quadBuffer;
        iArr[0] = i2;
        iArr[1] = i3;
        return parseEscapedName(iArr, 2, i4, i5, i6);
    }

    public final byte[] _decodeBase64(Base64Variant base64Variant) throws IOException {
        ByteArrayBuilder byteArrayBuilder_getByteArrayBuilder = _getByteArrayBuilder();
        while (true) {
            int unsignedByte = this._inputData.readUnsignedByte();
            if (unsignedByte > 32) {
                int iDecodeBase64Char = base64Variant.decodeBase64Char(unsignedByte);
                if (iDecodeBase64Char < 0) {
                    if (unsignedByte == 34) {
                        return byteArrayBuilder_getByteArrayBuilder.toByteArray();
                    }
                    iDecodeBase64Char = _decodeBase64Escape(base64Variant, unsignedByte, 0);
                    if (iDecodeBase64Char < 0) {
                        continue;
                    }
                }
                int unsignedByte2 = this._inputData.readUnsignedByte();
                int iDecodeBase64Char2 = base64Variant.decodeBase64Char(unsignedByte2);
                if (iDecodeBase64Char2 < 0) {
                    iDecodeBase64Char2 = _decodeBase64Escape(base64Variant, unsignedByte2, 1);
                }
                int i2 = (iDecodeBase64Char << 6) | iDecodeBase64Char2;
                int unsignedByte3 = this._inputData.readUnsignedByte();
                int iDecodeBase64Char3 = base64Variant.decodeBase64Char(unsignedByte3);
                if (iDecodeBase64Char3 < 0) {
                    if (iDecodeBase64Char3 != -2) {
                        if (unsignedByte3 == 34) {
                            byteArrayBuilder_getByteArrayBuilder.append(i2 >> 4);
                            if (base64Variant.usesPadding()) {
                                _handleBase64MissingPadding(base64Variant);
                            }
                            return byteArrayBuilder_getByteArrayBuilder.toByteArray();
                        }
                        iDecodeBase64Char3 = _decodeBase64Escape(base64Variant, unsignedByte3, 2);
                    }
                    if (iDecodeBase64Char3 == -2) {
                        int unsignedByte4 = this._inputData.readUnsignedByte();
                        if (!base64Variant.usesPaddingChar(unsignedByte4) && (unsignedByte4 != 92 || _decodeBase64Escape(base64Variant, unsignedByte4, 3) != -2)) {
                            throw reportInvalidBase64Char(base64Variant, unsignedByte4, 3, "expected padding character '" + base64Variant.getPaddingChar() + "'");
                        }
                        byteArrayBuilder_getByteArrayBuilder.append(i2 >> 4);
                    }
                }
                int i3 = (i2 << 6) | iDecodeBase64Char3;
                int unsignedByte5 = this._inputData.readUnsignedByte();
                int iDecodeBase64Char4 = base64Variant.decodeBase64Char(unsignedByte5);
                if (iDecodeBase64Char4 < 0) {
                    if (iDecodeBase64Char4 != -2) {
                        if (unsignedByte5 == 34) {
                            byteArrayBuilder_getByteArrayBuilder.appendTwoBytes(i3 >> 2);
                            if (base64Variant.usesPadding()) {
                                _handleBase64MissingPadding(base64Variant);
                            }
                            return byteArrayBuilder_getByteArrayBuilder.toByteArray();
                        }
                        iDecodeBase64Char4 = _decodeBase64Escape(base64Variant, unsignedByte5, 3);
                    }
                    if (iDecodeBase64Char4 == -2) {
                        byteArrayBuilder_getByteArrayBuilder.appendTwoBytes(i3 >> 2);
                    }
                }
                byteArrayBuilder_getByteArrayBuilder.appendThreeBytes((i3 << 6) | iDecodeBase64Char4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    public int _decodeCharForError(int i2) throws IOException {
        char c2;
        int unsignedByte;
        int i3;
        int unsignedByte2;
        int i4;
        int unsignedByte3;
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
            unsignedByte = this._inputData.readUnsignedByte();
            if ((unsignedByte & 192) != 128) {
                _reportInvalidOther(unsignedByte & 255);
            }
            i3 = (i5 << 6) | (unsignedByte & 63);
            if (c2 > 1) {
                return i3;
            }
            unsignedByte2 = this._inputData.readUnsignedByte();
            if ((unsignedByte2 & 192) != 128) {
                _reportInvalidOther(unsignedByte2 & 255);
            }
            i4 = (i3 << 6) | (unsignedByte2 & 63);
            if (c2 > 2) {
                return i4;
            }
            unsignedByte3 = this._inputData.readUnsignedByte();
            if ((unsignedByte3 & 192) != 128) {
                _reportInvalidOther(unsignedByte3 & 255);
            }
            return (i4 << 6) | (unsignedByte3 & 63);
        }
        i5 = i2 & 31;
        c2 = 1;
        unsignedByte = this._inputData.readUnsignedByte();
        if ((unsignedByte & 192) != 128) {
            _reportInvalidOther(unsignedByte & 255);
        }
        i3 = (i5 << 6) | (unsignedByte & 63);
        if (c2 > 1) {
            return i3;
        }
        unsignedByte2 = this._inputData.readUnsignedByte();
        if ((unsignedByte2 & 192) != 128) {
            _reportInvalidOther(unsignedByte2 & 255);
        }
        i4 = (i3 << 6) | (unsignedByte2 & 63);
        if (c2 > 2) {
            return i4;
        }
        unsignedByte3 = this._inputData.readUnsignedByte();
        if ((unsignedByte3 & 192) != 128) {
            _reportInvalidOther(unsignedByte3 & 255);
        }
        return (i4 << 6) | (unsignedByte3 & 63);
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserBase
    public char _decodeEscaped() throws IOException {
        int unsignedByte = this._inputData.readUnsignedByte();
        if (unsignedByte == 34 || unsignedByte == 47 || unsignedByte == 92) {
            return (char) unsignedByte;
        }
        if (unsignedByte == 98) {
            return '\b';
        }
        if (unsignedByte == 102) {
            return '\f';
        }
        if (unsignedByte == 110) {
            return '\n';
        }
        if (unsignedByte == 114) {
            return '\r';
        }
        if (unsignedByte == 116) {
            return '\t';
        }
        if (unsignedByte != 117) {
            return _handleUnrecognizedCharacterEscape((char) _decodeCharForError(unsignedByte));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            int unsignedByte2 = this._inputData.readUnsignedByte();
            int iCharToHex = CharTypes.charToHex(unsignedByte2);
            if (iCharToHex < 0) {
                _reportUnexpectedChar(unsignedByte2, "expected a hex-digit for character escape sequence");
            }
            i2 = (i2 << 4) | iCharToHex;
        }
        return (char) i2;
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserBase
    public void _finishString() throws IOException {
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = j;
        int length = cArrEmptyAndGetCurrentSegment.length;
        int i2 = 0;
        while (true) {
            int unsignedByte = this._inputData.readUnsignedByte();
            if (iArr[unsignedByte] != 0) {
                if (unsignedByte == 34) {
                    this._textBuffer.setCurrentLength(i2);
                    return;
                } else {
                    h(cArrEmptyAndGetCurrentSegment, i2, unsignedByte);
                    return;
                }
            }
            int i3 = i2 + 1;
            cArrEmptyAndGetCurrentSegment[i2] = (char) unsignedByte;
            if (i3 >= length) {
                h(cArrEmptyAndGetCurrentSegment, i3, this._inputData.readUnsignedByte());
                return;
            }
            i2 = i3;
        }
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
        int i2;
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = j;
        int i3 = 0;
        while (true) {
            int length = cArrEmptyAndGetCurrentSegment.length;
            if (i3 >= cArrEmptyAndGetCurrentSegment.length) {
                cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                length = cArrEmptyAndGetCurrentSegment.length;
                i3 = 0;
            }
            do {
                int unsignedByte = this._inputData.readUnsignedByte();
                if (unsignedByte != 39) {
                    int i4 = iArr[unsignedByte];
                    if (i4 != 0 && unsignedByte != 34) {
                        if (i4 == 1) {
                            unsignedByte = _decodeEscaped();
                        } else if (i4 == 2) {
                            unsignedByte = e(unsignedByte);
                        } else if (i4 == 3) {
                            unsignedByte = f(unsignedByte);
                        } else if (i4 != 4) {
                            if (unsignedByte < 32) {
                                _throwUnquotedSpace(unsignedByte, "string value");
                            }
                            _reportInvalidChar(unsignedByte);
                        } else {
                            int iG = g(unsignedByte);
                            int i5 = i3 + 1;
                            cArrEmptyAndGetCurrentSegment[i3] = (char) ((iG >> 10) | 55296);
                            if (i5 >= cArrEmptyAndGetCurrentSegment.length) {
                                cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                                i3 = 0;
                            } else {
                                i3 = i5;
                            }
                            unsignedByte = 56320 | (iG & 1023);
                        }
                        if (i3 >= cArrEmptyAndGetCurrentSegment.length) {
                            cArrEmptyAndGetCurrentSegment = this._textBuffer.finishCurrentSegment();
                            i3 = 0;
                        }
                        cArrEmptyAndGetCurrentSegment[i3] = (char) unsignedByte;
                        i3++;
                        break;
                    }
                    i2 = i3 + 1;
                    cArrEmptyAndGetCurrentSegment[i3] = (char) unsignedByte;
                    i3 = i2;
                } else {
                    this._textBuffer.setCurrentLength(i3);
                    return JsonToken.VALUE_STRING;
                }
            } while (i2 < length);
        }
    }

    public JsonToken _handleInvalidNumberStart(int i2, boolean z2) throws IOException {
        String str;
        while (i2 == 73) {
            i2 = this._inputData.readUnsignedByte();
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
            _reportError("Non-standard token '" + str + "': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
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
        int[] iArrI = this._quadBuffer;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        do {
            if (i3 < 4) {
                i3++;
                i5 = i2 | (i5 << 8);
            } else {
                if (i4 >= iArrI.length) {
                    iArrI = i(iArrI, iArrI.length);
                    this._quadBuffer = iArrI;
                }
                iArrI[i4] = i5;
                i5 = i2;
                i4++;
                i3 = 1;
            }
            i2 = this._inputData.readUnsignedByte();
        } while (inputCodeUtf8JsNames[i2] == 0);
        this._nextByte = i2;
        if (i3 > 0) {
            if (i4 >= iArrI.length) {
                iArrI = i(iArrI, iArrI.length);
                this._quadBuffer = iArrI;
            }
            iArrI[i4] = i5;
            i4++;
        }
        String strFindName = this._symbols.findName(iArrI, i4);
        return strFindName == null ? E(iArrI, i4, i3) : strFindName;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0086  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001b, code lost:
    
        if (r4 != 44) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0030, code lost:
    
        if (r3._parsingContext.inArray() == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0039, code lost:
    
        if (r3._parsingContext.inRoot() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0040, code lost:
    
        if ((r3._features & com.azure.json.implementation.jackson.core.json.UTF8DataInputJsonParser.e) == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0042, code lost:
    
        r3._nextByte = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0046, code lost:
    
        return com.azure.json.implementation.jackson.core.JsonToken.VALUE_NULL;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.azure.json.implementation.jackson.core.JsonToken _handleUnexpectedValue(int r4) throws java.io.IOException {
        /*
            r3 = this;
            r0 = 39
            if (r4 == r0) goto L7f
            r0 = 73
            r1 = 1
            if (r4 == r0) goto L66
            r0 = 78
            if (r4 == r0) goto L4d
            r0 = 93
            if (r4 == r0) goto L2a
            r0 = 125(0x7d, float:1.75E-43)
            if (r4 == r0) goto L47
            r0 = 43
            if (r4 == r0) goto L1e
            r0 = 44
            if (r4 == r0) goto L33
            goto L8b
        L1e:
            java.io.DataInput r4 = r3._inputData
            int r4 = r4.readUnsignedByte()
            r0 = 0
            com.azure.json.implementation.jackson.core.JsonToken r4 = r3._handleInvalidNumberStart(r4, r0)
            return r4
        L2a:
            com.azure.json.implementation.jackson.core.json.JsonReadContext r0 = r3._parsingContext
            boolean r0 = r0.inArray()
            if (r0 != 0) goto L33
            goto L8b
        L33:
            com.azure.json.implementation.jackson.core.json.JsonReadContext r0 = r3._parsingContext
            boolean r0 = r0.inRoot()
            if (r0 != 0) goto L47
            int r0 = r3._features
            int r1 = com.azure.json.implementation.jackson.core.json.UTF8DataInputJsonParser.e
            r0 = r0 & r1
            if (r0 == 0) goto L47
            r3._nextByte = r4
            com.azure.json.implementation.jackson.core.JsonToken r4 = com.azure.json.implementation.jackson.core.JsonToken.VALUE_NULL
            return r4
        L47:
            java.lang.String r0 = "expected a value"
            r3._reportUnexpectedChar(r4, r0)
            goto L7f
        L4d:
            java.lang.String r0 = "NaN"
            r3._matchToken(r0, r1)
            int r1 = r3._features
            int r2 = com.azure.json.implementation.jackson.core.json.UTF8DataInputJsonParser.d
            r1 = r1 & r2
            if (r1 == 0) goto L60
            r1 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            com.azure.json.implementation.jackson.core.JsonToken r4 = r3.resetAsNaN(r0, r1)
            return r4
        L60:
            java.lang.String r0 = "Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3._reportError(r0)
            goto L8b
        L66:
            java.lang.String r0 = "Infinity"
            r3._matchToken(r0, r1)
            int r1 = r3._features
            int r2 = com.azure.json.implementation.jackson.core.json.UTF8DataInputJsonParser.d
            r1 = r1 & r2
            if (r1 == 0) goto L79
            r1 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            com.azure.json.implementation.jackson.core.JsonToken r4 = r3.resetAsNaN(r0, r1)
            return r4
        L79:
            java.lang.String r0 = "Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3._reportError(r0)
            goto L8b
        L7f:
            int r0 = r3._features
            int r1 = com.azure.json.implementation.jackson.core.json.UTF8DataInputJsonParser.f
            r0 = r0 & r1
            if (r0 == 0) goto L8b
            com.azure.json.implementation.jackson.core.JsonToken r4 = r3._handleApos()
            return r4
        L8b:
            boolean r0 = java.lang.Character.isJavaIdentifierStart(r4)
            if (r0 == 0) goto Laa
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = ""
            r0.append(r1)
            char r1 = (char) r4
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r3._validJsonTokenList()
            r3._reportInvalidToken(r4, r0, r1)
        Laa:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "expected a valid value "
            r0.append(r1)
            java.lang.String r1 = r3._validJsonValueList()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3._reportUnexpectedChar(r4, r0)
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.azure.json.implementation.jackson.core.json.UTF8DataInputJsonParser._handleUnexpectedValue(int):com.azure.json.implementation.jackson.core.JsonToken");
    }

    public final void _matchToken(String str, int i2) throws IOException {
        int length = str.length();
        do {
            int unsignedByte = this._inputData.readUnsignedByte();
            if (unsignedByte != str.charAt(i2)) {
                _reportInvalidToken(unsignedByte, str.substring(0, i2));
            }
            i2++;
        } while (i2 < length);
        int unsignedByte2 = this._inputData.readUnsignedByte();
        if (unsignedByte2 >= 48 && unsignedByte2 != 93 && unsignedByte2 != 125) {
            c(str, i2, unsignedByte2);
        }
        this._nextByte = unsignedByte2;
    }

    public String _parseAposName() throws IOException {
        int unsignedByte = this._inputData.readUnsignedByte();
        if (unsignedByte == 39) {
            return "";
        }
        int[] iArrI = this._quadBuffer;
        int[] iArr = _icLatin1;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (unsignedByte != 39) {
            if (unsignedByte != 34 && iArr[unsignedByte] != 0) {
                if (unsignedByte != 92) {
                    _throwUnquotedSpace(unsignedByte, "name");
                } else {
                    unsignedByte = _decodeEscaped();
                }
                if (unsignedByte > 127) {
                    if (i2 >= 4) {
                        if (i3 >= iArrI.length) {
                            iArrI = i(iArrI, iArrI.length);
                            this._quadBuffer = iArrI;
                        }
                        iArrI[i3] = i4;
                        i4 = 0;
                        i3++;
                        i2 = 0;
                    }
                    if (unsignedByte < 2048) {
                        i4 = (i4 << 8) | (unsignedByte >> 6) | 192;
                        i2++;
                    } else {
                        int i5 = (i4 << 8) | (unsignedByte >> 12) | 224;
                        int i6 = i2 + 1;
                        if (i6 >= 4) {
                            if (i3 >= iArrI.length) {
                                iArrI = i(iArrI, iArrI.length);
                                this._quadBuffer = iArrI;
                            }
                            iArrI[i3] = i5;
                            i5 = 0;
                            i3++;
                            i6 = 0;
                        }
                        i4 = (i5 << 8) | ((unsignedByte >> 6) & 63) | 128;
                        i2 = i6 + 1;
                    }
                    unsignedByte = (unsignedByte & 63) | 128;
                }
            }
            if (i2 < 4) {
                i2++;
                i4 = unsignedByte | (i4 << 8);
            } else {
                if (i3 >= iArrI.length) {
                    iArrI = i(iArrI, iArrI.length);
                    this._quadBuffer = iArrI;
                }
                iArrI[i3] = i4;
                i4 = unsignedByte;
                i3++;
                i2 = 1;
            }
            unsignedByte = this._inputData.readUnsignedByte();
        }
        if (i2 > 0) {
            if (i3 >= iArrI.length) {
                iArrI = i(iArrI, iArrI.length);
                this._quadBuffer = iArrI;
            }
            iArrI[i3] = J(i4, i2);
            i3++;
        }
        String strFindName = this._symbols.findName(iArrI, i3);
        return strFindName == null ? E(iArrI, i3, i2) : strFindName;
    }

    public final JsonToken _parseFloatThatStartsWithPeriod() throws IOException {
        return !isEnabled(JsonReadFeature.ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS.mappedFeature()) ? _handleUnexpectedValue(46) : n(this._textBuffer.emptyAndGetCurrentSegment(), 0, 46, false, 0);
    }

    public final String _parseName(int i2) throws IOException {
        if (i2 != 34) {
            return _handleOddName(i2);
        }
        int[] iArr = _icLatin1;
        int unsignedByte = this._inputData.readUnsignedByte();
        if (iArr[unsignedByte] != 0) {
            return unsignedByte == 34 ? "" : K(0, unsignedByte, 0);
        }
        int unsignedByte2 = this._inputData.readUnsignedByte();
        if (iArr[unsignedByte2] != 0) {
            return unsignedByte2 == 34 ? F(unsignedByte, 1) : K(unsignedByte, unsignedByte2, 1);
        }
        int i3 = (unsignedByte << 8) | unsignedByte2;
        int unsignedByte3 = this._inputData.readUnsignedByte();
        if (iArr[unsignedByte3] != 0) {
            return unsignedByte3 == 34 ? F(i3, 2) : K(i3, unsignedByte3, 2);
        }
        int i4 = (i3 << 8) | unsignedByte3;
        int unsignedByte4 = this._inputData.readUnsignedByte();
        if (iArr[unsignedByte4] != 0) {
            return unsignedByte4 == 34 ? F(i4, 3) : K(i4, unsignedByte4, 3);
        }
        int i5 = (i4 << 8) | unsignedByte4;
        int unsignedByte5 = this._inputData.readUnsignedByte();
        if (iArr[unsignedByte5] != 0) {
            return unsignedByte5 == 34 ? F(i5, 4) : K(i5, unsignedByte5, 4);
        }
        this.a = i5;
        return p(unsignedByte5);
    }

    public JsonToken _parseNegNumber() throws IOException {
        int unsignedByte;
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        cArrEmptyAndGetCurrentSegment[0] = '-';
        int unsignedByte2 = this._inputData.readUnsignedByte();
        cArrEmptyAndGetCurrentSegment[1] = (char) unsignedByte2;
        if (unsignedByte2 <= 48) {
            if (unsignedByte2 != 48) {
                return _handleInvalidNumberStart(unsignedByte2, true);
            }
            unsignedByte = k();
        } else {
            if (unsignedByte2 > 57) {
                return _handleInvalidNumberStart(unsignedByte2, true);
            }
            unsignedByte = this._inputData.readUnsignedByte();
        }
        int i2 = 2;
        int i3 = 1;
        while (unsignedByte <= 57 && unsignedByte >= 48) {
            i3++;
            cArrEmptyAndGetCurrentSegment[i2] = (char) unsignedByte;
            unsignedByte = this._inputData.readUnsignedByte();
            i2++;
        }
        if (unsignedByte == 46 || unsignedByte == 101 || unsignedByte == 69) {
            return n(cArrEmptyAndGetCurrentSegment, i2, unsignedByte, true, i3);
        }
        this._textBuffer.setCurrentLength(i2);
        this._nextByte = unsignedByte;
        if (this._parsingContext.inRoot()) {
            D();
        }
        return resetInt(true, i3);
    }

    public JsonToken _parsePosNumber(int i2) throws IOException {
        int unsignedByte;
        char[] cArrEmptyAndGetCurrentSegment = this._textBuffer.emptyAndGetCurrentSegment();
        int i3 = 1;
        if (i2 == 48) {
            unsignedByte = k();
            if (unsignedByte > 57 || unsignedByte < 48) {
                cArrEmptyAndGetCurrentSegment[0] = '0';
            } else {
                i3 = 0;
            }
        } else {
            cArrEmptyAndGetCurrentSegment[0] = (char) i2;
            unsignedByte = this._inputData.readUnsignedByte();
        }
        int unsignedByte2 = unsignedByte;
        char[] cArrFinishCurrentSegment = cArrEmptyAndGetCurrentSegment;
        int i4 = i3;
        int i5 = i4;
        while (unsignedByte2 <= 57 && unsignedByte2 >= 48) {
            i5++;
            if (i4 >= cArrFinishCurrentSegment.length) {
                cArrFinishCurrentSegment = this._textBuffer.finishCurrentSegment();
                i4 = 0;
            }
            cArrFinishCurrentSegment[i4] = (char) unsignedByte2;
            unsignedByte2 = this._inputData.readUnsignedByte();
            i4++;
        }
        if (unsignedByte2 == 46 || unsignedByte2 == 101 || unsignedByte2 == 69) {
            return n(cArrFinishCurrentSegment, i4, unsignedByte2, false, i5);
        }
        this._textBuffer.setCurrentLength(i4);
        if (this._parsingContext.inRoot()) {
            D();
        } else {
            this._nextByte = unsignedByte2;
        }
        return resetInt(false, i5);
    }

    public int _readBinary(Base64Variant base64Variant, OutputStream outputStream, byte[] bArr) throws IOException {
        int length = bArr.length - 3;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int unsignedByte = this._inputData.readUnsignedByte();
            if (unsignedByte > 32) {
                int iDecodeBase64Char = base64Variant.decodeBase64Char(unsignedByte);
                if (iDecodeBase64Char < 0) {
                    if (unsignedByte == 34) {
                        break;
                    }
                    iDecodeBase64Char = _decodeBase64Escape(base64Variant, unsignedByte, 0);
                    if (iDecodeBase64Char < 0) {
                        continue;
                    }
                }
                if (i2 > length) {
                    i3 += i2;
                    outputStream.write(bArr, 0, i2);
                    i2 = 0;
                }
                int unsignedByte2 = this._inputData.readUnsignedByte();
                int iDecodeBase64Char2 = base64Variant.decodeBase64Char(unsignedByte2);
                if (iDecodeBase64Char2 < 0) {
                    iDecodeBase64Char2 = _decodeBase64Escape(base64Variant, unsignedByte2, 1);
                }
                int i4 = (iDecodeBase64Char << 6) | iDecodeBase64Char2;
                int unsignedByte3 = this._inputData.readUnsignedByte();
                int iDecodeBase64Char3 = base64Variant.decodeBase64Char(unsignedByte3);
                if (iDecodeBase64Char3 < 0) {
                    if (iDecodeBase64Char3 != -2) {
                        if (unsignedByte3 == 34) {
                            int i5 = i2 + 1;
                            bArr[i2] = (byte) (i4 >> 4);
                            if (base64Variant.usesPadding()) {
                                _handleBase64MissingPadding(base64Variant);
                            }
                            i2 = i5;
                            break;
                        }
                        iDecodeBase64Char3 = _decodeBase64Escape(base64Variant, unsignedByte3, 2);
                    }
                    if (iDecodeBase64Char3 == -2) {
                        int unsignedByte4 = this._inputData.readUnsignedByte();
                        if (!base64Variant.usesPaddingChar(unsignedByte4) && (unsignedByte4 != 92 || _decodeBase64Escape(base64Variant, unsignedByte4, 3) != -2)) {
                            throw reportInvalidBase64Char(base64Variant, unsignedByte4, 3, "expected padding character '" + base64Variant.getPaddingChar() + "'");
                        }
                        bArr[i2] = (byte) (i4 >> 4);
                        i2++;
                    }
                }
                int i6 = (i4 << 6) | iDecodeBase64Char3;
                int unsignedByte5 = this._inputData.readUnsignedByte();
                int iDecodeBase64Char4 = base64Variant.decodeBase64Char(unsignedByte5);
                if (iDecodeBase64Char4 < 0) {
                    if (iDecodeBase64Char4 != -2) {
                        if (unsignedByte5 == 34) {
                            int i7 = i2 + 1;
                            bArr[i2] = (byte) (i6 >> 10);
                            i2 += 2;
                            bArr[i7] = (byte) (i6 >> 2);
                            if (!base64Variant.usesPadding()) {
                                break;
                            }
                            _handleBase64MissingPadding(base64Variant);
                            break;
                        }
                        iDecodeBase64Char4 = _decodeBase64Escape(base64Variant, unsignedByte5, 3);
                    }
                    if (iDecodeBase64Char4 == -2) {
                        int i8 = i2 + 1;
                        bArr[i2] = (byte) (i6 >> 10);
                        i2 += 2;
                        bArr[i8] = (byte) (i6 >> 2);
                    }
                }
                int i9 = (i6 << 6) | iDecodeBase64Char4;
                bArr[i2] = (byte) (i9 >> 16);
                int i10 = i2 + 2;
                bArr[i2 + 1] = (byte) (i9 >> 8);
                i2 += 3;
                bArr[i10] = (byte) i9;
            }
        }
        this._tokenIncomplete = false;
        if (i2 <= 0) {
            return i3;
        }
        int i11 = i3 + i2;
        outputStream.write(bArr, 0, i2);
        return i11;
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserBase
    public void _releaseBuffers() throws IOException {
        super._releaseBuffers();
        this._symbols.release();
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

    public void _reportInvalidToken(int i2, String str) throws IOException {
        _reportInvalidToken(i2, str, _validJsonTokenList());
    }

    public void _skipString() throws IOException {
        this._tokenIncomplete = false;
        int[] iArr = j;
        while (true) {
            int unsignedByte = this._inputData.readUnsignedByte();
            int i2 = iArr[unsignedByte];
            if (i2 != 0) {
                if (unsignedByte == 34) {
                    return;
                }
                if (i2 == 1) {
                    _decodeEscaped();
                } else if (i2 == 2) {
                    w();
                } else if (i2 == 3) {
                    x();
                } else if (i2 == 4) {
                    y();
                } else if (unsignedByte < 32) {
                    _throwUnquotedSpace(unsignedByte, "string value");
                } else {
                    _reportInvalidChar(unsignedByte);
                }
            }
        }
    }

    public final int e(int i2) throws IOException {
        int unsignedByte = this._inputData.readUnsignedByte();
        if ((unsignedByte & 192) != 128) {
            _reportInvalidOther(unsignedByte & 255);
        }
        return ((i2 & 31) << 6) | (unsignedByte & 63);
    }

    public final int f(int i2) throws IOException {
        int i3 = i2 & 15;
        int unsignedByte = this._inputData.readUnsignedByte();
        if ((unsignedByte & 192) != 128) {
            _reportInvalidOther(unsignedByte & 255);
        }
        int i4 = (i3 << 6) | (unsignedByte & 63);
        int unsignedByte2 = this._inputData.readUnsignedByte();
        if ((unsignedByte2 & 192) != 128) {
            _reportInvalidOther(unsignedByte2 & 255);
        }
        return (i4 << 6) | (unsignedByte2 & 63);
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public void finishToken() throws IOException {
        if (this._tokenIncomplete) {
            this._tokenIncomplete = false;
            _finishString();
        }
    }

    public final int g(int i2) throws IOException {
        int unsignedByte = this._inputData.readUnsignedByte();
        if ((unsignedByte & 192) != 128) {
            _reportInvalidOther(unsignedByte & 255);
        }
        int i3 = ((i2 & 7) << 6) | (unsignedByte & 63);
        int unsignedByte2 = this._inputData.readUnsignedByte();
        if ((unsignedByte2 & 192) != 128) {
            _reportInvalidOther(unsignedByte2 & 255);
        }
        int i4 = (i3 << 6) | (unsignedByte2 & 63);
        int unsignedByte3 = this._inputData.readUnsignedByte();
        if ((unsignedByte3 & 192) != 128) {
            _reportInvalidOther(unsignedByte3 & 255);
        }
        return ((i4 << 6) | (unsignedByte3 & 63)) - 65536;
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
        return new JsonLocation(_contentReference(), -1L, -1L, this._currInputRow, -1);
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public Object getInputSource() {
        return this._inputData;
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
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (this._tokenIncomplete) {
                this._tokenIncomplete = false;
                _finishString();
            }
            return this._textBuffer.size();
        }
        if (jsonToken == JsonToken.FIELD_NAME) {
            return this._parsingContext.getCurrentName().length();
        }
        if (jsonToken != null) {
            return jsonToken.isNumeric() ? this._textBuffer.size() : this._currToken.asCharArray().length;
        }
        return 0;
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
        throw new UnsupportedOperationException("Method not decompiled: com.azure.json.implementation.jackson.core.json.UTF8DataInputJsonParser.getTextOffset():int");
    }

    @Override // com.azure.json.implementation.jackson.core.base.ParserBase, com.azure.json.implementation.jackson.core.JsonParser
    public JsonLocation getTokenLocation() {
        return new JsonLocation(_contentReference(), -1L, -1L, this._tokenInputRow, -1);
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

    public final void h(char[] cArr, int i2, int i3) throws IOException {
        int[] iArr = j;
        int length = cArr.length;
        while (true) {
            int i4 = iArr[i3];
            int i5 = 0;
            if (i4 == 0) {
                if (i2 >= length) {
                    cArr = this._textBuffer.finishCurrentSegment();
                    length = cArr.length;
                    i2 = 0;
                }
                cArr[i2] = (char) i3;
                i3 = this._inputData.readUnsignedByte();
                i2++;
            } else {
                if (i3 == 34) {
                    this._textBuffer.setCurrentLength(i2);
                    return;
                }
                if (i4 == 1) {
                    i3 = _decodeEscaped();
                } else if (i4 == 2) {
                    i3 = e(i3);
                } else if (i4 == 3) {
                    i3 = f(i3);
                } else if (i4 == 4) {
                    int iG = g(i3);
                    if (i2 >= cArr.length) {
                        cArr = this._textBuffer.finishCurrentSegment();
                        length = cArr.length;
                        i2 = 0;
                    }
                    cArr[i2] = (char) ((iG >> 10) | 55296);
                    i3 = 56320 | (iG & 1023);
                    i2++;
                } else if (i3 < 32) {
                    _throwUnquotedSpace(i3, "string value");
                } else {
                    _reportInvalidChar(i3);
                }
                if (i2 >= cArr.length) {
                    cArr = this._textBuffer.finishCurrentSegment();
                    length = cArr.length;
                } else {
                    i5 = i2;
                }
                i2 = i5 + 1;
                cArr[i5] = (char) i3;
                i3 = this._inputData.readUnsignedByte();
            }
        }
    }

    public final int k() throws IOException {
        int unsignedByte = this._inputData.readUnsignedByte();
        if (unsignedByte >= 48 && unsignedByte <= 57) {
            if ((this._features & c) == 0) {
                reportInvalidNumber("Leading zeroes not allowed");
            }
            while (unsignedByte == 48) {
                unsignedByte = this._inputData.readUnsignedByte();
            }
        }
        return unsignedByte;
    }

    public final JsonToken n(char[] cArr, int i2, int i3, boolean z2, int i4) throws IOException {
        int i5;
        int unsignedByte;
        int i6 = 0;
        if (i3 == 46) {
            cArr[i2] = (char) i3;
            i2++;
            int i7 = 0;
            while (true) {
                unsignedByte = this._inputData.readUnsignedByte();
                if (unsignedByte < 48 || unsignedByte > 57) {
                    break;
                }
                i7++;
                if (i2 >= cArr.length) {
                    cArr = this._textBuffer.finishCurrentSegment();
                    i2 = 0;
                }
                cArr[i2] = (char) unsignedByte;
                i2++;
            }
            if (i7 == 0) {
                reportUnexpectedNumberChar(unsignedByte, "Decimal point not followed by a digit");
            }
            i5 = i7;
            i3 = unsignedByte;
        } else {
            i5 = 0;
        }
        if (i3 == 101 || i3 == 69) {
            if (i2 >= cArr.length) {
                cArr = this._textBuffer.finishCurrentSegment();
                i2 = 0;
            }
            int i8 = i2 + 1;
            cArr[i2] = (char) i3;
            int unsignedByte2 = this._inputData.readUnsignedByte();
            if (unsignedByte2 == 45 || unsignedByte2 == 43) {
                if (i8 >= cArr.length) {
                    cArr = this._textBuffer.finishCurrentSegment();
                    i8 = 0;
                }
                cArr[i8] = (char) unsignedByte2;
                i3 = this._inputData.readUnsignedByte();
                i2 = i8 + 1;
            } else {
                i3 = unsignedByte2;
                i2 = i8;
            }
            while (i3 <= 57 && i3 >= 48) {
                i6++;
                if (i2 >= cArr.length) {
                    cArr = this._textBuffer.finishCurrentSegment();
                    i2 = 0;
                }
                cArr[i2] = (char) i3;
                i3 = this._inputData.readUnsignedByte();
                i2++;
            }
            if (i6 == 0) {
                reportUnexpectedNumberChar(i3, "Exponent indicator not followed by a digit");
            }
            i6 = i6;
        }
        this._nextByte = i3;
        if (this._parsingContext.inRoot()) {
            D();
        }
        this._textBuffer.setCurrentLength(i2);
        return resetFloat(z2, i4, i5, i6);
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
    public String nextFieldName() throws IOException {
        JsonToken jsonToken_parseNegNumber;
        this._numTypesValid = 0;
        JsonToken jsonToken = this._currToken;
        JsonToken jsonToken2 = JsonToken.FIELD_NAME;
        if (jsonToken == jsonToken2) {
            l();
            return null;
        }
        if (this._tokenIncomplete) {
            _skipString();
        }
        int iZ = z();
        this._binaryValue = null;
        this._tokenInputRow = this._currInputRow;
        if (iZ == 93 || iZ == 125) {
            d(iZ);
            return null;
        }
        if (this._parsingContext.expectComma()) {
            if (iZ != 44) {
                _reportUnexpectedChar(iZ, "was expecting comma to separate " + this._parsingContext.typeDesc() + " entries");
            }
            iZ = z();
            if ((this._features & b) != 0 && (iZ == 93 || iZ == 125)) {
                d(iZ);
                return null;
            }
        }
        if (!this._parsingContext.inObject()) {
            m(iZ);
            return null;
        }
        String str_parseName = _parseName(iZ);
        this._parsingContext.setCurrentName(str_parseName);
        this._currToken = jsonToken2;
        int iS = s();
        if (iS == 34) {
            this._tokenIncomplete = true;
            this._nextToken = JsonToken.VALUE_STRING;
            return str_parseName;
        }
        if (iS != 45) {
            if (iS == 46) {
                _parseFloatThatStartsWithPeriod();
            } else if (iS == 91) {
                jsonToken_parseNegNumber = JsonToken.START_ARRAY;
            } else if (iS == 102) {
                _matchToken("false", 1);
                jsonToken_parseNegNumber = JsonToken.VALUE_FALSE;
            } else if (iS == 110) {
                _matchToken("null", 1);
                jsonToken_parseNegNumber = JsonToken.VALUE_NULL;
            } else if (iS == 116) {
                _matchToken(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE, 1);
                jsonToken_parseNegNumber = JsonToken.VALUE_TRUE;
            } else if (iS != 123) {
                switch (iS) {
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
                        break;
                    default:
                        jsonToken_parseNegNumber = _handleUnexpectedValue(iS);
                        break;
                }
            } else {
                jsonToken_parseNegNumber = JsonToken.START_OBJECT;
            }
            jsonToken_parseNegNumber = _parsePosNumber(iS);
        } else {
            jsonToken_parseNegNumber = _parseNegNumber();
        }
        this._nextToken = jsonToken_parseNegNumber;
        return str_parseName;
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
        if (this._closed) {
            return null;
        }
        JsonToken jsonToken = this._currToken;
        JsonToken jsonToken2 = JsonToken.FIELD_NAME;
        if (jsonToken == jsonToken2) {
            return l();
        }
        this._numTypesValid = 0;
        if (this._tokenIncomplete) {
            _skipString();
        }
        int iB = B();
        if (iB < 0) {
            close();
            this._currToken = null;
            return null;
        }
        this._binaryValue = null;
        this._tokenInputRow = this._currInputRow;
        if (iB == 93 || iB == 125) {
            d(iB);
            return this._currToken;
        }
        if (this._parsingContext.expectComma()) {
            if (iB != 44) {
                _reportUnexpectedChar(iB, "was expecting comma to separate " + this._parsingContext.typeDesc() + " entries");
            }
            iB = z();
            if ((this._features & b) != 0 && (iB == 93 || iB == 125)) {
                d(iB);
                return this._currToken;
            }
        }
        if (!this._parsingContext.inObject()) {
            return m(iB);
        }
        this._parsingContext.setCurrentName(_parseName(iB));
        this._currToken = jsonToken2;
        int iS = s();
        if (iS == 34) {
            this._tokenIncomplete = true;
            this._nextToken = JsonToken.VALUE_STRING;
            return this._currToken;
        }
        if (iS == 45) {
            jsonToken_parseNegNumber = _parseNegNumber();
        } else if (iS == 46) {
            jsonToken_parseNegNumber = _parseFloatThatStartsWithPeriod();
        } else if (iS == 91) {
            jsonToken_parseNegNumber = JsonToken.START_ARRAY;
        } else if (iS == 102) {
            _matchToken("false", 1);
            jsonToken_parseNegNumber = JsonToken.VALUE_FALSE;
        } else if (iS == 110) {
            _matchToken("null", 1);
            jsonToken_parseNegNumber = JsonToken.VALUE_NULL;
        } else if (iS == 116) {
            _matchToken(ServerProtocol.DIALOG_RETURN_SCOPES_TRUE, 1);
            jsonToken_parseNegNumber = JsonToken.VALUE_TRUE;
        } else if (iS != 123) {
            switch (iS) {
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
                    jsonToken_parseNegNumber = _parsePosNumber(iS);
                    break;
                default:
                    jsonToken_parseNegNumber = _handleUnexpectedValue(iS);
                    break;
            }
        } else {
            jsonToken_parseNegNumber = JsonToken.START_OBJECT;
        }
        this._nextToken = jsonToken_parseNegNumber;
        return this._currToken;
    }

    public final String o(int i2, int i3, int i4) throws IOException {
        int[] iArr = this._quadBuffer;
        iArr[0] = this.a;
        iArr[1] = i3;
        iArr[2] = i4;
        int[] iArr2 = _icLatin1;
        int i5 = i2;
        int i6 = 3;
        while (true) {
            int unsignedByte = this._inputData.readUnsignedByte();
            if (iArr2[unsignedByte] != 0) {
                return unsignedByte == 34 ? I(this._quadBuffer, i6, i5, 1) : parseEscapedName(this._quadBuffer, i6, i5, unsignedByte, 1);
            }
            int i7 = (i5 << 8) | unsignedByte;
            int unsignedByte2 = this._inputData.readUnsignedByte();
            if (iArr2[unsignedByte2] != 0) {
                return unsignedByte2 == 34 ? I(this._quadBuffer, i6, i7, 2) : parseEscapedName(this._quadBuffer, i6, i7, unsignedByte2, 2);
            }
            int i8 = (i7 << 8) | unsignedByte2;
            int unsignedByte3 = this._inputData.readUnsignedByte();
            if (iArr2[unsignedByte3] != 0) {
                return unsignedByte3 == 34 ? I(this._quadBuffer, i6, i8, 3) : parseEscapedName(this._quadBuffer, i6, i8, unsignedByte3, 3);
            }
            int i9 = (i8 << 8) | unsignedByte3;
            int unsignedByte4 = this._inputData.readUnsignedByte();
            if (iArr2[unsignedByte4] != 0) {
                return unsignedByte4 == 34 ? I(this._quadBuffer, i6, i9, 4) : parseEscapedName(this._quadBuffer, i6, i9, unsignedByte4, 4);
            }
            int[] iArr3 = this._quadBuffer;
            if (i6 >= iArr3.length) {
                this._quadBuffer = i(iArr3, i6);
            }
            this._quadBuffer[i6] = i9;
            i6++;
            i5 = unsignedByte4;
        }
    }

    public final String p(int i2) throws IOException {
        int[] iArr = _icLatin1;
        int unsignedByte = this._inputData.readUnsignedByte();
        if (iArr[unsignedByte] != 0) {
            return unsignedByte == 34 ? G(this.a, i2, 1) : L(this.a, i2, unsignedByte, 1);
        }
        int i3 = (i2 << 8) | unsignedByte;
        int unsignedByte2 = this._inputData.readUnsignedByte();
        if (iArr[unsignedByte2] != 0) {
            return unsignedByte2 == 34 ? G(this.a, i3, 2) : L(this.a, i3, unsignedByte2, 2);
        }
        int i4 = (i3 << 8) | unsignedByte2;
        int unsignedByte3 = this._inputData.readUnsignedByte();
        if (iArr[unsignedByte3] != 0) {
            return unsignedByte3 == 34 ? G(this.a, i4, 3) : L(this.a, i4, unsignedByte3, 3);
        }
        int i5 = (i4 << 8) | unsignedByte3;
        int unsignedByte4 = this._inputData.readUnsignedByte();
        if (iArr[unsignedByte4] != 0) {
            return unsignedByte4 == 34 ? G(this.a, i5, 4) : L(this.a, i5, unsignedByte4, 4);
        }
        return q(unsignedByte4, i5);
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
                            iArr = i(iArr, iArr.length);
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
                                iArr = i(iArr, iArr.length);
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
                    iArr = i(iArr, iArr.length);
                    this._quadBuffer = iArr;
                }
                iArr[i2] = i3;
                i3 = i4;
                i2++;
                i5 = 1;
            }
            i4 = this._inputData.readUnsignedByte();
        }
        if (i5 > 0) {
            if (i2 >= iArr.length) {
                iArr = i(iArr, iArr.length);
                this._quadBuffer = iArr;
            }
            iArr[i2] = J(i3, i5);
            i2++;
        }
        String strFindName = this._symbols.findName(iArr, i2);
        return strFindName == null ? E(iArr, i2, i5) : strFindName;
    }

    public final String q(int i2, int i3) throws IOException {
        int[] iArr = _icLatin1;
        int unsignedByte = this._inputData.readUnsignedByte();
        if (iArr[unsignedByte] != 0) {
            return unsignedByte == 34 ? H(this.a, i3, i2, 1) : M(this.a, i3, i2, unsignedByte, 1);
        }
        int i4 = (i2 << 8) | unsignedByte;
        int unsignedByte2 = this._inputData.readUnsignedByte();
        if (iArr[unsignedByte2] != 0) {
            return unsignedByte2 == 34 ? H(this.a, i3, i4, 2) : M(this.a, i3, i4, unsignedByte2, 2);
        }
        int i5 = (i4 << 8) | unsignedByte2;
        int unsignedByte3 = this._inputData.readUnsignedByte();
        if (iArr[unsignedByte3] != 0) {
            return unsignedByte3 == 34 ? H(this.a, i3, i5, 3) : M(this.a, i3, i5, unsignedByte3, 3);
        }
        int i6 = (i5 << 8) | unsignedByte3;
        int unsignedByte4 = this._inputData.readUnsignedByte();
        if (iArr[unsignedByte4] != 0) {
            return unsignedByte4 == 34 ? H(this.a, i3, i6, 4) : M(this.a, i3, i6, unsignedByte4, 4);
        }
        return o(unsignedByte4, i3, i6);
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
        return 0;
    }

    @Override // com.azure.json.implementation.jackson.core.JsonParser
    public void setCodec(ObjectCodec objectCodec) {
        this._objectCodec = objectCodec;
    }

    public final int t(int i2, boolean z2) throws IOException {
        while (true) {
            if (i2 > 32) {
                if (i2 == 47) {
                    u();
                } else if (i2 != 35 || !C()) {
                    if (z2) {
                        return i2;
                    }
                    if (i2 != 58) {
                        _reportUnexpectedChar(i2, "was expecting a colon to separate field name and value");
                    }
                    z2 = true;
                }
            } else if (i2 == 13 || i2 == 10) {
                this._currInputRow++;
            }
            i2 = this._inputData.readUnsignedByte();
        }
    }

    public final void w() throws IOException {
        int unsignedByte = this._inputData.readUnsignedByte();
        if ((unsignedByte & 192) != 128) {
            _reportInvalidOther(unsignedByte & 255);
        }
    }

    public final void x() throws IOException {
        int unsignedByte = this._inputData.readUnsignedByte();
        if ((unsignedByte & 192) != 128) {
            _reportInvalidOther(unsignedByte & 255);
        }
        int unsignedByte2 = this._inputData.readUnsignedByte();
        if ((unsignedByte2 & 192) != 128) {
            _reportInvalidOther(unsignedByte2 & 255);
        }
    }

    public final void y() throws IOException {
        int unsignedByte = this._inputData.readUnsignedByte();
        if ((unsignedByte & 192) != 128) {
            _reportInvalidOther(unsignedByte & 255);
        }
        int unsignedByte2 = this._inputData.readUnsignedByte();
        if ((unsignedByte2 & 192) != 128) {
            _reportInvalidOther(unsignedByte2 & 255);
        }
        int unsignedByte3 = this._inputData.readUnsignedByte();
        if ((unsignedByte3 & 192) != 128) {
            _reportInvalidOther(unsignedByte3 & 255);
        }
    }

    public final int z() throws IOException {
        int unsignedByte = this._nextByte;
        if (unsignedByte < 0) {
            unsignedByte = this._inputData.readUnsignedByte();
        } else {
            this._nextByte = -1;
        }
        while (unsignedByte <= 32) {
            if (unsignedByte == 13 || unsignedByte == 10) {
                this._currInputRow++;
            }
            unsignedByte = this._inputData.readUnsignedByte();
        }
        return (unsignedByte == 47 || unsignedByte == 35) ? A(unsignedByte) : unsignedByte;
    }

    public void _reportInvalidToken(int i2, String str, String str2) throws IOException {
        StringBuilder sb = new StringBuilder(str);
        while (true) {
            char c_decodeCharForError = (char) _decodeCharForError(i2);
            if (!Character.isJavaIdentifierPart(c_decodeCharForError)) {
                _reportError("Unrecognized token '" + sb.toString() + "': was expecting " + str2);
                return;
            }
            sb.append(c_decodeCharForError);
            i2 = this._inputData.readUnsignedByte();
        }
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

    @Override // com.azure.json.implementation.jackson.core.base.ParserBase
    public void _closeInput() throws IOException {
    }
}
