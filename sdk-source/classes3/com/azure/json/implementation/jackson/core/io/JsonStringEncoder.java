package com.azure.json.implementation.jackson.core.io;

import com.azure.json.implementation.jackson.core.util.ByteArrayBuilder;
import com.azure.json.implementation.jackson.core.util.TextBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class JsonStringEncoder {
    public static final char[] a = CharTypes.copyHexChars();
    public static final byte[] b = CharTypes.copyHexBytes();
    public static final JsonStringEncoder c = new JsonStringEncoder();

    public static int d(int i, int i2) {
        if (i2 >= 56320 && i2 <= 57343) {
            return ((i - 55296) << 10) + 65536 + (i2 - 56320);
        }
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i) + ", second 0x" + Integer.toHexString(i2) + "; illegal combination");
    }

    public static void e(int i) {
        throw new IllegalArgumentException(UTF8Writer.illegalSurrogateDesc(i));
    }

    public static int f(int i) {
        return Math.min(Math.max(24, i + 6 + (i >> 1)), 32000);
    }

    public static int g(int i) {
        return Math.min(Math.max(16, i + Math.min((i >> 3) + 6, 1000)), 32000);
    }

    public static JsonStringEncoder getInstance() {
        return c;
    }

    public final int a(int i, int i2, ByteArrayBuilder byteArrayBuilder, int i3) {
        byteArrayBuilder.setCurrentSegmentLength(i3);
        byteArrayBuilder.append(92);
        if (i2 < 0) {
            byteArrayBuilder.append(117);
            if (i > 255) {
                byte[] bArr = b;
                byteArrayBuilder.append(bArr[i >> 12]);
                byteArrayBuilder.append(bArr[(i >> 8) & 15]);
                i &= 255;
            } else {
                byteArrayBuilder.append(48);
                byteArrayBuilder.append(48);
            }
            byte[] bArr2 = b;
            byteArrayBuilder.append(bArr2[i >> 4]);
            byteArrayBuilder.append(bArr2[i & 15]);
        } else {
            byteArrayBuilder.append((byte) i2);
        }
        return byteArrayBuilder.getCurrentSegmentLength();
    }

    public final int b(int i, char[] cArr) {
        cArr[1] = (char) i;
        return 2;
    }

    public final int c(int i, char[] cArr) {
        cArr[1] = 'u';
        char[] cArr2 = a;
        cArr[4] = cArr2[i >> 4];
        cArr[5] = cArr2[i & 15];
        return 6;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e8 A[SYNTHETIC] */
    public byte[] encodeAsUTF8(String str) {
        int i;
        int i2;
        int length = str.length();
        int iF = f(length);
        byte[] bArrFinishCurrentSegment = new byte[iF];
        ByteArrayBuilder byteArrayBuilderFromInitial = null;
        int i3 = 0;
        int i4 = 0;
        loop0: while (i3 < length) {
            int i5 = i3 + 1;
            char cCharAt = str.charAt(i3);
            while (cCharAt <= 127) {
                if (i4 >= iF) {
                    if (byteArrayBuilderFromInitial == null) {
                        byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, i4);
                    }
                    byte[] bArrFinishCurrentSegment2 = byteArrayBuilderFromInitial.finishCurrentSegment();
                    i4 = 0;
                    bArrFinishCurrentSegment = bArrFinishCurrentSegment2;
                    iF = bArrFinishCurrentSegment2.length;
                }
                int i6 = i4 + 1;
                bArrFinishCurrentSegment[i4] = (byte) cCharAt;
                if (i5 >= length) {
                    i4 = i6;
                    break loop0;
                }
                char cCharAt2 = str.charAt(i5);
                i5++;
                cCharAt = cCharAt2;
                i4 = i6;
            }
            if (byteArrayBuilderFromInitial == null) {
                byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, i4);
            }
            if (i4 >= iF) {
                bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                iF = bArrFinishCurrentSegment.length;
                i4 = 0;
            }
            if (cCharAt < 2048) {
                i = i4 + 1;
                bArrFinishCurrentSegment[i4] = (byte) ((cCharAt >> 6) | 192);
            } else {
                if (cCharAt < 55296 || cCharAt > 57343) {
                    int i7 = i4 + 1;
                    bArrFinishCurrentSegment[i4] = (byte) ((cCharAt >> '\f') | 224);
                    if (i7 >= iF) {
                        bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                        iF = bArrFinishCurrentSegment.length;
                        i7 = 0;
                    }
                    bArrFinishCurrentSegment[i7] = (byte) (((cCharAt >> 6) & 63) | 128);
                    i = i7 + 1;
                } else {
                    if (cCharAt > 56319) {
                        e(cCharAt);
                    }
                    if (i5 >= length) {
                        e(cCharAt);
                    }
                    int i8 = i5 + 1;
                    int iD = d(cCharAt, str.charAt(i5));
                    if (iD > 1114111) {
                        e(iD);
                    }
                    int i9 = i4 + 1;
                    bArrFinishCurrentSegment[i4] = (byte) ((iD >> 18) | 240);
                    if (i9 >= iF) {
                        bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                        iF = bArrFinishCurrentSegment.length;
                        i9 = 0;
                    }
                    int i10 = i9 + 1;
                    bArrFinishCurrentSegment[i9] = (byte) (((iD >> 12) & 63) | 128);
                    if (i10 >= iF) {
                        byte[] bArrFinishCurrentSegment3 = byteArrayBuilderFromInitial.finishCurrentSegment();
                        i10 = 0;
                        bArrFinishCurrentSegment = bArrFinishCurrentSegment3;
                        iF = bArrFinishCurrentSegment3.length;
                    }
                    int i11 = i10 + 1;
                    bArrFinishCurrentSegment[i10] = (byte) (((iD >> 6) & 63) | 128);
                    i2 = iD;
                    i3 = i8;
                    i = i11;
                }
                if (i >= iF) {
                    byte[] bArrFinishCurrentSegment4 = byteArrayBuilderFromInitial.finishCurrentSegment();
                    i = 0;
                    bArrFinishCurrentSegment = bArrFinishCurrentSegment4;
                    iF = bArrFinishCurrentSegment4.length;
                }
                bArrFinishCurrentSegment[i] = (byte) ((i2 & 63) | 128);
                i4 = i + 1;
            }
            i2 = cCharAt;
            i3 = i5;
            if (i >= iF) {
                byte[] bArrFinishCurrentSegment5 = byteArrayBuilderFromInitial.finishCurrentSegment();
                i = 0;
                bArrFinishCurrentSegment = bArrFinishCurrentSegment5;
                iF = bArrFinishCurrentSegment5.length;
            }
            bArrFinishCurrentSegment[i] = (byte) ((i2 & 63) | 128);
            i4 = i + 1;
        }
        return byteArrayBuilderFromInitial == null ? Arrays.copyOfRange(bArrFinishCurrentSegment, 0, i4) : byteArrayBuilderFromInitial.completeAndCoalesce(i4);
    }

    public final char[] h() {
        return new char[]{'\\', 0, '0', '0', 0, 0};
    }

    public char[] quoteAsString(String str) {
        int length = str.length();
        char[] cArrFinishCurrentSegment = new char[g(length)];
        int[] iArr = CharTypes.get7BitOutputEscapes();
        int length2 = iArr.length;
        TextBuffer textBufferFromInitial = null;
        int i = 0;
        int i2 = 0;
        char[] cArrH = null;
        loop0: while (i < length) {
            while (true) {
                char cCharAt = str.charAt(i);
                if (cCharAt >= length2 || iArr[cCharAt] == 0) {
                    if (i2 >= cArrFinishCurrentSegment.length) {
                        if (textBufferFromInitial == null) {
                            textBufferFromInitial = TextBuffer.fromInitial(cArrFinishCurrentSegment);
                        }
                        cArrFinishCurrentSegment = textBufferFromInitial.finishCurrentSegment();
                        i2 = 0;
                    }
                    int i3 = i2 + 1;
                    cArrFinishCurrentSegment[i2] = cCharAt;
                    i++;
                    if (i >= length) {
                        i2 = i3;
                        break loop0;
                    }
                    i2 = i3;
                }
            }
            if (cArrH == null) {
                cArrH = h();
            }
            int i4 = i + 1;
            char cCharAt2 = str.charAt(i);
            int i5 = iArr[cCharAt2];
            int iC = i5 < 0 ? c(cCharAt2, cArrH) : b(i5, cArrH);
            int i6 = i2 + iC;
            if (i6 > cArrFinishCurrentSegment.length) {
                int length3 = cArrFinishCurrentSegment.length - i2;
                if (length3 > 0) {
                    System.arraycopy(cArrH, 0, cArrFinishCurrentSegment, i2, length3);
                }
                if (textBufferFromInitial == null) {
                    textBufferFromInitial = TextBuffer.fromInitial(cArrFinishCurrentSegment);
                }
                cArrFinishCurrentSegment = textBufferFromInitial.finishCurrentSegment();
                int i7 = iC - length3;
                System.arraycopy(cArrH, length3, cArrFinishCurrentSegment, 0, i7);
                i2 = i7;
            } else {
                System.arraycopy(cArrH, 0, cArrFinishCurrentSegment, i2, iC);
                i2 = i6;
            }
            i = i4;
        }
        if (textBufferFromInitial == null) {
            return Arrays.copyOfRange(cArrFinishCurrentSegment, 0, i2);
        }
        textBufferFromInitial.setCurrentLength(i2);
        return textBufferFromInitial.contentsAsArray();
    }

    public byte[] quoteAsUTF8(String str) {
        int i;
        int i2;
        int i3;
        int length = str.length();
        byte[] bArrFinishCurrentSegment = new byte[f(length)];
        ByteArrayBuilder byteArrayBuilderFromInitial = null;
        int i4 = 0;
        int iA = 0;
        loop0: while (i4 < length) {
            int[] iArr = CharTypes.get7BitOutputEscapes();
            while (true) {
                char cCharAt = str.charAt(i4);
                if (cCharAt > 127 || iArr[cCharAt] != 0) {
                    break;
                }
                if (iA >= bArrFinishCurrentSegment.length) {
                    if (byteArrayBuilderFromInitial == null) {
                        byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, iA);
                    }
                    bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                    iA = 0;
                }
                int i5 = iA + 1;
                bArrFinishCurrentSegment[iA] = (byte) cCharAt;
                i4++;
                if (i4 >= length) {
                    iA = i5;
                    break loop0;
                }
                iA = i5;
            }
            if (byteArrayBuilderFromInitial == null) {
                byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, iA);
            }
            if (iA >= bArrFinishCurrentSegment.length) {
                bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                iA = 0;
            }
            int i6 = i4 + 1;
            char cCharAt2 = str.charAt(i4);
            if (cCharAt2 <= 127) {
                iA = a(cCharAt2, iArr[cCharAt2], byteArrayBuilderFromInitial, iA);
                bArrFinishCurrentSegment = byteArrayBuilderFromInitial.getCurrentSegment();
            } else {
                if (cCharAt2 <= 2047) {
                    i3 = iA + 1;
                    bArrFinishCurrentSegment[iA] = (byte) ((cCharAt2 >> 6) | 192);
                    i2 = (cCharAt2 & '?') | 128;
                } else {
                    if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                        int i7 = iA + 1;
                        bArrFinishCurrentSegment[iA] = (byte) ((cCharAt2 >> '\f') | 224);
                        if (i7 >= bArrFinishCurrentSegment.length) {
                            bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                            i7 = 0;
                        }
                        bArrFinishCurrentSegment[i7] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                        i = i7 + 1;
                        i2 = (cCharAt2 & '?') | 128;
                    } else {
                        if (cCharAt2 > 56319) {
                            e(cCharAt2);
                        }
                        if (i6 >= length) {
                            e(cCharAt2);
                        }
                        int i8 = i4 + 2;
                        int iD = d(cCharAt2, str.charAt(i6));
                        if (iD > 1114111) {
                            e(iD);
                        }
                        int i9 = iA + 1;
                        bArrFinishCurrentSegment[iA] = (byte) ((iD >> 18) | 240);
                        if (i9 >= bArrFinishCurrentSegment.length) {
                            bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                            i9 = 0;
                        }
                        int i10 = i9 + 1;
                        bArrFinishCurrentSegment[i9] = (byte) (((iD >> 12) & 63) | 128);
                        if (i10 >= bArrFinishCurrentSegment.length) {
                            bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                            i10 = 0;
                        }
                        int i11 = i10 + 1;
                        bArrFinishCurrentSegment[i10] = (byte) (((iD >> 6) & 63) | 128);
                        i2 = (iD & 63) | 128;
                        i = i11;
                        i6 = i8;
                    }
                    i3 = i;
                }
                if (i3 >= bArrFinishCurrentSegment.length) {
                    bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                    i3 = 0;
                }
                bArrFinishCurrentSegment[i3] = (byte) i2;
                iA = i3 + 1;
            }
            i4 = i6;
        }
        return byteArrayBuilderFromInitial == null ? Arrays.copyOfRange(bArrFinishCurrentSegment, 0, iA) : byteArrayBuilderFromInitial.completeAndCoalesce(iA);
    }

    public char[] quoteAsString(CharSequence charSequence) {
        int iB;
        if (charSequence instanceof String) {
            return quoteAsString((String) charSequence);
        }
        int length = charSequence.length();
        char[] cArrFinishCurrentSegment = new char[g(length)];
        int[] iArr = CharTypes.get7BitOutputEscapes();
        int length2 = iArr.length;
        TextBuffer textBufferFromInitial = null;
        char[] cArrH = null;
        int i = 0;
        int i2 = 0;
        loop0: while (i < length) {
            while (true) {
                char cCharAt = charSequence.charAt(i);
                if (cCharAt >= length2 || iArr[cCharAt] == 0) {
                    if (i2 >= cArrFinishCurrentSegment.length) {
                        if (textBufferFromInitial == null) {
                            textBufferFromInitial = TextBuffer.fromInitial(cArrFinishCurrentSegment);
                        }
                        cArrFinishCurrentSegment = textBufferFromInitial.finishCurrentSegment();
                        i2 = 0;
                    }
                    int i3 = i2 + 1;
                    cArrFinishCurrentSegment[i2] = cCharAt;
                    i++;
                    if (i >= length) {
                        i2 = i3;
                        break loop0;
                    }
                    i2 = i3;
                }
            }
            if (cArrH == null) {
                cArrH = h();
            }
            int i4 = i + 1;
            char cCharAt2 = charSequence.charAt(i);
            int i5 = iArr[cCharAt2];
            if (i5 < 0) {
                iB = c(cCharAt2, cArrH);
            } else {
                iB = b(i5, cArrH);
            }
            int i6 = i2 + iB;
            if (i6 > cArrFinishCurrentSegment.length) {
                int length3 = cArrFinishCurrentSegment.length - i2;
                if (length3 > 0) {
                    System.arraycopy(cArrH, 0, cArrFinishCurrentSegment, i2, length3);
                }
                if (textBufferFromInitial == null) {
                    textBufferFromInitial = TextBuffer.fromInitial(cArrFinishCurrentSegment);
                }
                cArrFinishCurrentSegment = textBufferFromInitial.finishCurrentSegment();
                int i7 = iB - length3;
                System.arraycopy(cArrH, length3, cArrFinishCurrentSegment, 0, i7);
                i2 = i7;
            } else {
                System.arraycopy(cArrH, 0, cArrFinishCurrentSegment, i2, iB);
                i2 = i6;
            }
            i = i4;
        }
        if (textBufferFromInitial == null) {
            return Arrays.copyOfRange(cArrFinishCurrentSegment, 0, i2);
        }
        textBufferFromInitial.setCurrentLength(i2);
        return textBufferFromInitial.contentsAsArray();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e8 A[SYNTHETIC] */
    public byte[] encodeAsUTF8(CharSequence charSequence) {
        int i;
        int i2;
        int length = charSequence.length();
        int iF = f(length);
        byte[] bArrFinishCurrentSegment = new byte[iF];
        ByteArrayBuilder byteArrayBuilderFromInitial = null;
        int i3 = 0;
        int i4 = 0;
        loop0: while (i3 < length) {
            int i5 = i3 + 1;
            char cCharAt = charSequence.charAt(i3);
            while (cCharAt <= 127) {
                if (i4 >= iF) {
                    if (byteArrayBuilderFromInitial == null) {
                        byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, i4);
                    }
                    byte[] bArrFinishCurrentSegment2 = byteArrayBuilderFromInitial.finishCurrentSegment();
                    i4 = 0;
                    bArrFinishCurrentSegment = bArrFinishCurrentSegment2;
                    iF = bArrFinishCurrentSegment2.length;
                }
                int i6 = i4 + 1;
                bArrFinishCurrentSegment[i4] = (byte) cCharAt;
                if (i5 >= length) {
                    i4 = i6;
                    break loop0;
                }
                char cCharAt2 = charSequence.charAt(i5);
                i5++;
                cCharAt = cCharAt2;
                i4 = i6;
            }
            if (byteArrayBuilderFromInitial == null) {
                byteArrayBuilderFromInitial = ByteArrayBuilder.fromInitial(bArrFinishCurrentSegment, i4);
            }
            if (i4 >= iF) {
                bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                iF = bArrFinishCurrentSegment.length;
                i4 = 0;
            }
            if (cCharAt < 2048) {
                i = i4 + 1;
                bArrFinishCurrentSegment[i4] = (byte) ((cCharAt >> 6) | 192);
            } else {
                if (cCharAt >= 55296 && cCharAt <= 57343) {
                    if (cCharAt > 56319) {
                        e(cCharAt);
                    }
                    if (i5 >= length) {
                        e(cCharAt);
                    }
                    int i7 = i5 + 1;
                    int iD = d(cCharAt, charSequence.charAt(i5));
                    if (iD > 1114111) {
                        e(iD);
                    }
                    int i8 = i4 + 1;
                    bArrFinishCurrentSegment[i4] = (byte) ((iD >> 18) | 240);
                    if (i8 >= iF) {
                        bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                        iF = bArrFinishCurrentSegment.length;
                        i8 = 0;
                    }
                    int i9 = i8 + 1;
                    bArrFinishCurrentSegment[i8] = (byte) (((iD >> 12) & 63) | 128);
                    if (i9 >= iF) {
                        byte[] bArrFinishCurrentSegment3 = byteArrayBuilderFromInitial.finishCurrentSegment();
                        i9 = 0;
                        bArrFinishCurrentSegment = bArrFinishCurrentSegment3;
                        iF = bArrFinishCurrentSegment3.length;
                    }
                    int i10 = i9 + 1;
                    bArrFinishCurrentSegment[i9] = (byte) (((iD >> 6) & 63) | 128);
                    i2 = iD;
                    i3 = i7;
                    i = i10;
                } else {
                    int i11 = i4 + 1;
                    bArrFinishCurrentSegment[i4] = (byte) ((cCharAt >> '\f') | 224);
                    if (i11 >= iF) {
                        bArrFinishCurrentSegment = byteArrayBuilderFromInitial.finishCurrentSegment();
                        iF = bArrFinishCurrentSegment.length;
                        i11 = 0;
                    }
                    bArrFinishCurrentSegment[i11] = (byte) (((cCharAt >> 6) & 63) | 128);
                    i = i11 + 1;
                }
                if (i >= iF) {
                    byte[] bArrFinishCurrentSegment4 = byteArrayBuilderFromInitial.finishCurrentSegment();
                    i = 0;
                    bArrFinishCurrentSegment = bArrFinishCurrentSegment4;
                    iF = bArrFinishCurrentSegment4.length;
                }
                bArrFinishCurrentSegment[i] = (byte) ((i2 & 63) | 128);
                i4 = i + 1;
            }
            i2 = cCharAt;
            i3 = i5;
            if (i >= iF) {
                byte[] bArrFinishCurrentSegment5 = byteArrayBuilderFromInitial.finishCurrentSegment();
                i = 0;
                bArrFinishCurrentSegment = bArrFinishCurrentSegment5;
                iF = bArrFinishCurrentSegment5.length;
            }
            bArrFinishCurrentSegment[i] = (byte) ((i2 & 63) | 128);
            i4 = i + 1;
        }
        if (byteArrayBuilderFromInitial == null) {
            return Arrays.copyOfRange(bArrFinishCurrentSegment, 0, i4);
        }
        return byteArrayBuilderFromInitial.completeAndCoalesce(i4);
    }

    public void quoteAsString(CharSequence charSequence, StringBuilder sb) {
        int iB;
        int[] iArr = CharTypes.get7BitOutputEscapes();
        int length = iArr.length;
        int length2 = charSequence.length();
        char[] cArrH = null;
        int i = 0;
        while (i < length2) {
            do {
                char cCharAt = charSequence.charAt(i);
                if (cCharAt < length && iArr[cCharAt] != 0) {
                    if (cArrH == null) {
                        cArrH = h();
                    }
                    int i2 = i + 1;
                    char cCharAt2 = charSequence.charAt(i);
                    int i3 = iArr[cCharAt2];
                    if (i3 < 0) {
                        iB = c(cCharAt2, cArrH);
                    } else {
                        iB = b(i3, cArrH);
                    }
                    sb.append(cArrH, 0, iB);
                    i = i2;
                } else {
                    sb.append(cCharAt);
                    i++;
                }
            } while (i < length2);
            return;
        }
    }
}
