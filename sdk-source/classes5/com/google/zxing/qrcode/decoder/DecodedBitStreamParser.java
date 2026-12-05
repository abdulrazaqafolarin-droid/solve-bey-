package com.google.zxing.qrcode.decoder;

import com.google.firebase.perf.util.Constants;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitSource;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class DecodedBitStreamParser {
    public static final char[] a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* JADX INFO: renamed from: com.google.zxing.qrcode.decoder.DecodedBitStreamParser$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Mode.values().length];
            a = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Mode.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Mode.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[Mode.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[Mode.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[Mode.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[Mode.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:41:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0105  */
    /* JADX WARN: Code duplicated, block: B:43:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0109  */
    /* JADX WARN: Code duplicated, block: B:46:0x010c  */
    /* JADX WARN: Code duplicated, block: B:47:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0111  */
    /* JADX WARN: Code duplicated, block: B:49:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0116  */
    /* JADX WARN: Code duplicated, block: B:51:0x0118  */
    /* JADX WARN: Code duplicated, block: B:54:0x0125  */
    /* JADX WARN: Code duplicated, block: B:55:0x0127  */
    /* JADX WARN: Code duplicated, block: B:57:0x012a  */
    /* JADX WARN: Code duplicated, block: B:58:0x012c  */
    /* JADX WARN: Code duplicated, block: B:61:0x013d A[LOOP:0: B:64:0x0021->B:61:0x013d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:68:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [int] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    public static DecoderResult a(byte[] bArr, Version version, ErrorCorrectionLevel errorCorrectionLevel, Map<DecodeHintType, ?> map) throws FormatException {
        boolean z;
        ?? r15;
        char c;
        ArrayList arrayList;
        String string;
        BitSource bitSource = new BitSource(bArr);
        StringBuilder sb = new StringBuilder(50);
        boolean z2 = true;
        ArrayList arrayList2 = new ArrayList(1);
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        int i = -1;
        int bits = -1;
        CharacterSetECI characterSetECIByValue = null;
        while (true) {
            try {
                char c2 = 4;
                Mode modeForBits = bitSource.available() < 4 ? Mode.TERMINATOR : Mode.forBits(bitSource.readBits(4));
                int[] iArr = AnonymousClass1.a;
                char c3 = 3;
                char c4 = 2;
                switch (iArr[modeForBits.ordinal()]) {
                    case 5:
                        c4 = 2;
                        c3 = 3;
                        modeForBits = modeForBits;
                        z = z2;
                        c2 = 4;
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z4) {
                                    r15 = c2;
                                } else if (z5) {
                                    c = 6;
                                    r15 = c;
                                } else {
                                    r15 = c4;
                                }
                            } else if (z4) {
                                r15 = c3;
                            } else if (z5) {
                                c = 5;
                                r15 = c;
                            } else {
                                r15 = z;
                            }
                            String string2 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            if (errorCorrectionLevel == null) {
                                string = null;
                            } else {
                                string = errorCorrectionLevel.toString();
                            }
                            return new DecoderResult(bArr, string2, arrayList, string, i, bits, r15);
                        }
                        z2 = z;
                        break;
                    case 6:
                        c4 = 2;
                        c3 = 3;
                        modeForBits = modeForBits;
                        z = z2;
                        c2 = 4;
                        z3 = z;
                        z4 = z3;
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z4) {
                                    r15 = c2;
                                } else if (z5) {
                                    c = 6;
                                    r15 = c;
                                } else {
                                    r15 = c4;
                                }
                            } else if (z4) {
                                r15 = c3;
                            } else if (z5) {
                                c = 5;
                                r15 = c;
                            } else {
                                r15 = z;
                            }
                            String string3 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            if (errorCorrectionLevel == null) {
                                string = null;
                            } else {
                                string = errorCorrectionLevel.toString();
                            }
                            return new DecoderResult(bArr, string3, arrayList, string, i, bits, r15);
                        }
                        z2 = z;
                        break;
                    case 7:
                        c4 = 2;
                        c3 = 3;
                        modeForBits = modeForBits;
                        z = z2;
                        c2 = 4;
                        z3 = z;
                        z5 = z3;
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z4) {
                                    r15 = c2;
                                } else if (z5) {
                                    c = 6;
                                    r15 = c;
                                } else {
                                    r15 = c4;
                                }
                            } else if (z4) {
                                r15 = c3;
                            } else if (z5) {
                                c = 5;
                                r15 = c;
                            } else {
                                r15 = z;
                            }
                            String string4 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            if (errorCorrectionLevel == null) {
                                string = null;
                            } else {
                                string = errorCorrectionLevel.toString();
                            }
                            return new DecoderResult(bArr, string4, arrayList, string, i, bits, r15);
                        }
                        z2 = z;
                        break;
                    case 8:
                        c4 = 2;
                        c3 = 3;
                        modeForBits = modeForBits;
                        z = z2;
                        c2 = 4;
                        if (bitSource.available() < 16) {
                            throw FormatException.getFormatInstance();
                        }
                        int bits2 = bitSource.readBits(8);
                        bits = bitSource.readBits(8);
                        i = bits2;
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z4) {
                                    r15 = c2;
                                } else if (z5) {
                                    c = 6;
                                    r15 = c;
                                } else {
                                    r15 = c4;
                                }
                            } else if (z4) {
                                r15 = c3;
                            } else if (z5) {
                                c = 5;
                                r15 = c;
                            } else {
                                r15 = z;
                            }
                            String string5 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            if (errorCorrectionLevel == null) {
                                string = null;
                            } else {
                                string = errorCorrectionLevel.toString();
                            }
                            return new DecoderResult(bArr, string5, arrayList, string, i, bits, r15);
                        }
                        z2 = z;
                        break;
                        break;
                    case 9:
                        c4 = 2;
                        c3 = 3;
                        modeForBits = modeForBits;
                        z = z2;
                        c2 = 4;
                        characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(g(bitSource));
                        if (characterSetECIByValue == null) {
                            throw FormatException.getFormatInstance();
                        }
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z4) {
                                    r15 = c2;
                                } else if (z5) {
                                    c = 6;
                                    r15 = c;
                                } else {
                                    r15 = c4;
                                }
                            } else if (z4) {
                                r15 = c3;
                            } else if (z5) {
                                c = 5;
                                r15 = c;
                            } else {
                                r15 = z;
                            }
                            String string6 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            if (errorCorrectionLevel == null) {
                                string = null;
                            } else {
                                string = errorCorrectionLevel.toString();
                            }
                            return new DecoderResult(bArr, string6, arrayList, string, i, bits, r15);
                        }
                        z2 = z;
                        break;
                        break;
                    case 10:
                        c4 = 2;
                        c3 = 3;
                        modeForBits = modeForBits;
                        c2 = 4;
                        int bits3 = bitSource.readBits(4);
                        int bits4 = bitSource.readBits(modeForBits.getCharacterCountBits(version));
                        z = true;
                        if (bits3 == 1) {
                            d(bitSource, sb, bits4);
                        }
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z4) {
                                    r15 = c2;
                                } else if (z5) {
                                    c = 6;
                                    r15 = c;
                                } else {
                                    r15 = c4;
                                }
                            } else if (z4) {
                                r15 = c3;
                            } else if (z5) {
                                c = 5;
                                r15 = c;
                            } else {
                                r15 = z;
                            }
                            String string7 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            if (errorCorrectionLevel == null) {
                                string = null;
                            } else {
                                string = errorCorrectionLevel.toString();
                            }
                            return new DecoderResult(bArr, string7, arrayList, string, i, bits, r15);
                        }
                        z2 = z;
                        break;
                    default:
                        int bits5 = bitSource.readBits(modeForBits.getCharacterCountBits(version));
                        int i2 = iArr[modeForBits.ordinal()];
                        if (i2 == z2) {
                            f(bitSource, sb, bits5);
                        } else if (i2 == 2) {
                            b(bitSource, sb, bits5, z3);
                        } else if (i2 == 3) {
                            c(bitSource, sb, bits5, characterSetECIByValue, arrayList2, map);
                        } else {
                            if (i2 != 4) {
                                throw FormatException.getFormatInstance();
                            }
                            e(bitSource, sb, bits5);
                            c4 = 2;
                            c3 = 3;
                            modeForBits = modeForBits;
                            z = z2;
                            c2 = 4;
                            if (modeForBits == Mode.TERMINATOR) {
                                if (characterSetECIByValue != null) {
                                    if (z4) {
                                        r15 = c2;
                                    } else if (z5) {
                                        c = 6;
                                        r15 = c;
                                    } else {
                                        r15 = c4;
                                    }
                                } else if (z4) {
                                    r15 = c3;
                                } else if (z5) {
                                    c = 5;
                                    r15 = c;
                                } else {
                                    r15 = z;
                                }
                                String string8 = sb.toString();
                                if (arrayList2.isEmpty()) {
                                    arrayList = null;
                                } else {
                                    arrayList = arrayList2;
                                }
                                if (errorCorrectionLevel == null) {
                                    string = null;
                                } else {
                                    string = errorCorrectionLevel.toString();
                                }
                                return new DecoderResult(bArr, string8, arrayList, string, i, bits, r15);
                            }
                            z2 = z;
                        }
                        z = true;
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECIByValue != null) {
                                if (z4) {
                                    r15 = c2;
                                } else if (z5) {
                                    c = 6;
                                    r15 = c;
                                } else {
                                    r15 = c4;
                                }
                            } else if (z4) {
                                r15 = c3;
                            } else if (z5) {
                                c = 5;
                                r15 = c;
                            } else {
                                r15 = z;
                            }
                            String string9 = sb.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            if (errorCorrectionLevel == null) {
                                string = null;
                            } else {
                                string = errorCorrectionLevel.toString();
                            }
                            return new DecoderResult(bArr, string9, arrayList, string, i, bits, r15);
                        }
                        z2 = z;
                        break;
                }
            } catch (IllegalArgumentException unused) {
                throw FormatException.getFormatInstance();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    public static void b(BitSource bitSource, StringBuilder sb, int i, boolean z) throws FormatException {
        while (i > 1) {
            if (bitSource.available() < 11) {
                throw FormatException.getFormatInstance();
            }
            int bits = bitSource.readBits(11);
            sb.append(h(bits / 45));
            sb.append(h(bits % 45));
            i -= 2;
        }
        if (i == 1) {
            if (bitSource.available() < 6) {
                throw FormatException.getFormatInstance();
            }
            sb.append(h(bitSource.readBits(6)));
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        } else {
                            sb.setCharAt(length, (char) 29);
                        }
                    } else {
                        sb.setCharAt(length, (char) 29);
                    }
                }
            }
        }
    }

    public static void c(BitSource bitSource, StringBuilder sb, int i, CharacterSetECI characterSetECI, Collection<byte[]> collection, Map<DecodeHintType, ?> map) throws FormatException {
        if (i * 8 > bitSource.available()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) bitSource.readBits(8);
        }
        sb.append(new String(bArr, characterSetECI == null ? StringUtils.guessCharset(bArr, map) : characterSetECI.getCharset()));
        collection.add(bArr);
    }

    public static void d(BitSource bitSource, StringBuilder sb, int i) throws FormatException {
        if (StringUtils.GB2312_CHARSET == null) {
            throw FormatException.getFormatInstance();
        }
        if (i * 13 > bitSource.available()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int bits = bitSource.readBits(13);
            int i3 = (bits % 96) | ((bits / 96) << 8);
            int i4 = i3 + (i3 < 2560 ? 41377 : 42657);
            bArr[i2] = (byte) ((i4 >> 8) & Constants.MAX_HOST_LENGTH);
            bArr[i2 + 1] = (byte) (i4 & Constants.MAX_HOST_LENGTH);
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, StringUtils.GB2312_CHARSET));
    }

    public static void e(BitSource bitSource, StringBuilder sb, int i) throws FormatException {
        if (StringUtils.SHIFT_JIS_CHARSET == null) {
            throw FormatException.getFormatInstance();
        }
        if (i * 13 > bitSource.available()) {
            throw FormatException.getFormatInstance();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int bits = bitSource.readBits(13);
            int i3 = (bits % 192) | ((bits / 192) << 8);
            int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
            bArr[i2] = (byte) (i4 >> 8);
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, StringUtils.SHIFT_JIS_CHARSET));
    }

    public static void f(BitSource bitSource, StringBuilder sb, int i) throws FormatException {
        while (i >= 3) {
            if (bitSource.available() < 10) {
                throw FormatException.getFormatInstance();
            }
            int bits = bitSource.readBits(10);
            if (bits >= 1000) {
                throw FormatException.getFormatInstance();
            }
            sb.append(h(bits / 100));
            sb.append(h((bits / 10) % 10));
            sb.append(h(bits % 10));
            i -= 3;
        }
        if (i == 2) {
            if (bitSource.available() < 7) {
                throw FormatException.getFormatInstance();
            }
            int bits2 = bitSource.readBits(7);
            if (bits2 >= 100) {
                throw FormatException.getFormatInstance();
            }
            sb.append(h(bits2 / 10));
            sb.append(h(bits2 % 10));
            return;
        }
        if (i == 1) {
            if (bitSource.available() < 4) {
                throw FormatException.getFormatInstance();
            }
            int bits3 = bitSource.readBits(4);
            if (bits3 >= 10) {
                throw FormatException.getFormatInstance();
            }
            sb.append(h(bits3));
        }
    }

    public static int g(BitSource bitSource) throws FormatException {
        int bits = bitSource.readBits(8);
        if ((bits & 128) == 0) {
            return bits & 127;
        }
        if ((bits & 192) == 128) {
            return bitSource.readBits(8) | ((bits & 63) << 8);
        }
        if ((bits & 224) == 192) {
            return bitSource.readBits(16) | ((bits & 31) << 16);
        }
        throw FormatException.getFormatInstance();
    }

    public static char h(int i) throws FormatException {
        char[] cArr = a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw FormatException.getFormatInstance();
    }
}
